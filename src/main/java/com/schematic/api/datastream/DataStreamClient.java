package com.schematic.api.datastream;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.schematic.api.cache.CacheProvider;
import com.schematic.api.core.ObjectMappers;
import com.schematic.api.datastream.DataStreamMessages.Action;
import com.schematic.api.datastream.DataStreamMessages.DataStreamBaseReq;
import com.schematic.api.datastream.DataStreamMessages.DataStreamReq;
import com.schematic.api.datastream.DataStreamMessages.DataStreamResp;
import com.schematic.api.datastream.DataStreamMessages.EntityType;
import com.schematic.api.datastream.DataStreamMessages.MessageType;
import com.schematic.api.logger.SchematicLogger;
import com.schematic.api.types.EventBodyTrack;
import com.schematic.api.types.RulesengineCheckFlagResult;
import com.schematic.api.types.RulesengineCompany;
import com.schematic.api.types.RulesengineCompanyMetric;
import com.schematic.api.types.RulesengineFlag;
import com.schematic.api.types.RulesengineUser;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import redis.clients.jedis.JedisPooled;

/**
 * High-level DataStream client that manages WebSocket connections (or replicator mode),
 * caches entities (flags, companies, users), and provides flag checking.
 *
 * <p>Entities are cached as typed objects ({@link RulesengineFlag}, {@link RulesengineCompany},
 * {@link RulesengineUser}).
 */
public class DataStreamClient implements Closeable {

    // Cache key prefixes. Must match the replicator and other SDKs: both
    // ID-based and (key, value)-based lookups share the same resource prefix
    // (`company:` / `user:`) and are disambiguated by the trailing segments.
    static final String FLAG_PREFIX = "flags:";
    static final String COMPANY_PREFIX = "company:";
    static final String USER_PREFIX = "user:";

    // Timeout for waiting on entity responses from WebSocket
    private static final long RESOURCE_TIMEOUT_MS = 2_000;

    // The server resolves keys of exactly {"id": "comp_..."} by company id, with no entity-key
    // lookup, so a parent is subscribed to and read from the cache this way.
    private static final String COMPANY_ID_KEY = "id";
    private static final String COMPANY_ID_PREFIX = "comp_";
    // The generated company model has no parent_id yet, so it rides in additionalProperties.
    // Regeneration should add the field.
    private static final String PARENT_ID_PROPERTY = "parent_id";

    private final DatastreamOptions options;
    private final String apiKey;
    private final String apiUrl;
    private final String sdkVersion;
    private final SchematicLogger logger;
    private final ObjectMapper objectMapper;
    private final RulesEngine rulesEngine;
    private final JedisPooled redisClient;
    private final String redisKeyPrefix;

    // Typed entity caches
    private final CacheProvider<RulesengineFlag> flagCache;
    private final CacheProvider<RulesengineCompany> companyCache;
    private final CacheProvider<RulesengineUser> userCache;
    // Key-based lookup caches: map `{resource}:{version}:{key}:{value}` -> entity ID.
    // The entity object itself lives in the corresponding ID cache above.
    private final CacheProvider<String> companyKeyCache;
    private final CacheProvider<String> userKeyCache;

    // Pending entity requests: cache key -> list of futures waiting for that entity.
    private final ConcurrentHashMap<String, List<CompletableFuture<RulesengineCompany>>> pendingCompanyRequests =
            new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, List<CompletableFuture<RulesengineUser>>> pendingUserRequests =
            new ConcurrentHashMap<>();
    // Parent ids with a subscription in flight, so a burst of siblings starts one fetch.
    private final ConcurrentHashMap<String, Boolean> pendingParentFetches = new ConcurrentHashMap<>();
    private final ExecutorService parentFetcher = Executors.newCachedThreadPool(r -> {
        Thread t = new Thread(r, "schematic-ds-parent");
        t.setDaemon(true);
        return t;
    });

    // WebSocket client (direct mode only)
    private volatile DataStreamWebSocketClient wsClient;

    // Replicator mode state
    private final AtomicBoolean replicatorReady = new AtomicBoolean(false);
    private final AtomicBoolean flagsLoaded = new AtomicBoolean(false);
    // Whether the last health poll failed, so a run of failed polls warns once rather than every
    // interval.
    private volatile boolean replicatorHealthFailing;
    private volatile String replicatorCacheVersion;
    private volatile ScheduledExecutorService healthCheckScheduler;
    private volatile ScheduledFuture<?> healthCheckTask;
    private final OkHttpClient httpClient;

    private final AtomicBoolean closed = new AtomicBoolean(false);

    public DataStreamClient(DatastreamOptions options, String apiKey, String apiUrl, SchematicLogger logger) {
        this(options, apiKey, apiUrl, logger, null, null);
    }

    public DataStreamClient(
            DatastreamOptions options, String apiKey, String apiUrl, SchematicLogger logger, RulesEngine rulesEngine) {
        this(options, apiKey, apiUrl, logger, rulesEngine, null);
    }

    public DataStreamClient(
            DatastreamOptions options,
            String apiKey,
            String apiUrl,
            SchematicLogger logger,
            RulesEngine rulesEngine,
            String sdkVersion) {
        this.options = options;
        this.apiKey = apiKey;
        this.apiUrl = apiUrl;
        this.sdkVersion = sdkVersion;
        this.logger = logger;
        this.objectMapper = ObjectMappers.JSON_MAPPER;
        this.rulesEngine = rulesEngine;

        // Build cache providers via factory: custom > Redis > local
        JedisPooled redisClient = DataStreamCacheFactory.buildRedisClient(options.getRedisCacheConfig());
        String keyPrefix = options.getRedisCacheConfig() != null
                ? options.getRedisCacheConfig().getKeyPrefix()
                : "schematic:";
        this.redisClient = redisClient;
        this.redisKeyPrefix = keyPrefix;
        this.flagCache = DataStreamCacheFactory.buildFlagCache(options, redisClient, keyPrefix);
        this.companyCache = DataStreamCacheFactory.buildCompanyCache(options, redisClient, keyPrefix);
        this.userCache = DataStreamCacheFactory.buildUserCache(options, redisClient, keyPrefix);
        this.companyKeyCache = DataStreamCacheFactory.buildKeyLookupCache(options, redisClient, keyPrefix);
        this.userKeyCache = DataStreamCacheFactory.buildKeyLookupCache(options, redisClient, keyPrefix);

        this.httpClient = new OkHttpClient.Builder()
                .connectTimeout(5, TimeUnit.SECONDS)
                .readTimeout(5, TimeUnit.SECONDS)
                .build();
    }

    /**
     * Starts the DataStream client. In direct mode, connects via WebSocket.
     * In replicator mode, starts periodic health checks.
     */
    public void start() {
        if (closed.get()) {
            throw new IllegalStateException("DataStreamClient has been closed");
        }

        if (options.isReplicatorMode()) {
            startReplicatorMode();
        } else {
            startDirectMode();
        }
    }

    /**
     * The Redis client the caches were configured with, or null when they are local. Credit leases
     * reuse it so an existing Redis setup gates them across pods with no second client to wire up.
     */
    public JedisPooled getRedisClient() {
        return redisClient;
    }

    /** The key prefix the caches were configured with, which credit lease keys are built under. */
    public String getRedisKeyPrefix() {
        return redisKeyPrefix;
    }

    /**
     * Returns whether the datastream is connected and ready for flag checks.
     *
     * <p>In direct WebSocket mode this reports whether the WebSocket is connected and
     * initialized. In replicator mode it reports replicator readiness (the {@code ready}
     * field of the replicator's health response), which is the same value
     * {@link #isCacheReady()} returns. Prefer {@link #isCacheReady()} when the question is
     * whether flag checks can be served from the replicator cache.
     */
    public boolean isConnected() {
        if (options.isReplicatorMode()) {
            return replicatorReady.get();
        }
        return wsClient != null && wsClient.isReady();
    }

    /**
     * Returns whether a rules engine is loaded and able to evaluate locally. False when the WASM
     * engine failed to load, where every local evaluation throws and checks fall back to the API.
     */
    public boolean hasRulesEngine() {
        return rulesEngine != null && rulesEngine.isInitialized();
    }

    /**
     * Returns whether the cache holds the full flag set. In WebSocket mode this is true once the
     * bulk flags message for the current connection has been cached, and false while
     * disconnected or after a reconnect until the flags arrive again. In replicator mode it is
     * replicator readiness. Flag checks do not read this.
     */
    public boolean isFlagsLoaded() {
        if (options.isReplicatorMode()) {
            return replicatorReady.get();
        }
        return flagsLoaded.get() && wsClient != null && wsClient.isReady();
    }

    /**
     * Returns whether flag checks may be evaluated from the cache.
     *
     * <p>In replicator mode this is the readiness from the replicator's last answer to a health
     * poll: true once it reports {@code ready: true}, meaning its cache is complete for the
     * current cache version, and false before its first answer or once it reports
     * {@code ready: false}. A failed poll (connection error, timeout, unparseable body) changes
     * nothing. While it is false, flag checks do not read the cache and are answered by the
     * Schematic API.
     *
     * <p>Outside replicator mode the SDK fills its own cache over the WebSocket and fetches
     * what it lacks on demand, so there is nothing to wait for and this returns true. Flag
     * checks in that mode still require {@link #isConnected()}, as before.
     */
    public boolean isCacheReady() {
        if (options.isReplicatorMode()) {
            return replicatorReady.get();
        }
        return true;
    }

    /**
     * Returns whether this client is running in replicator mode.
     */
    public boolean isReplicatorMode() {
        return options.isReplicatorMode();
    }

    /**
     * Checks a flag using cached datastream data and the rules engine.
     */
    public RulesengineCheckFlagResult checkFlag(String flagKey, Map<String, String> company, Map<String, String> user) {
        return checkFlag(flagKey, company, user, null);
    }

    /**
     * Checks a flag using cached datastream data and the rules engine, with a preflight: what the
     * call being gated is about to cost, before it has been recorded.
     *
     * @param preflight the preflight, or null for none
     */
    public RulesengineCheckFlagResult checkFlag(
            String flagKey, Map<String, String> company, Map<String, String> user, CheckFlagOptions preflight) {
        // Step 1: Get flag from cache
        RulesengineFlag flag = flagCache.get(flagCacheKey(flagKey));
        if (flag == null) {
            throw new DataStreamException("Flag not found in cache: " + flagKey);
        }

        // Step 2: Try to get company/user from cache
        boolean needsCompany = company != null && !company.isEmpty();
        boolean needsUser = user != null && !user.isEmpty();

        RulesengineCompany cachedCompany = null;
        RulesengineUser cachedUser = null;

        try {
            if (needsCompany) {
                cachedCompany = getCachedCompanyWithoutParent(company);
                log("debug", "Company " + (cachedCompany != null ? "found in cache" : "not found in cache"));
            }
            if (needsUser) {
                cachedUser = getCachedUser(user);
                log("debug", "User " + (cachedUser != null ? "found in cache" : "not found in cache"));
            }
        } catch (DataStreamException.KeyConflict e) {
            log("warn", "Key conflict for flag " + flagKey + ": " + e.getMessage());
            return RulesengineCheckFlagResult.builder()
                    .flagKey(flagKey)
                    .reason("key conflict")
                    .value(flag.getDefaultValue())
                    .flagId(flag.getId())
                    .err(e.getMessage())
                    .build();
        }

        // Step 3: Replicator mode - evaluate with whatever we have
        if (options.isReplicatorMode()) {
            return evaluateFlag(flag, cachedCompany, cachedUser, preflight, parentFor(cachedCompany));
        }

        // Step 4: Direct mode - if all needed data is cached, evaluate immediately
        if ((!needsCompany || cachedCompany != null) && (!needsUser || cachedUser != null)) {
            log("debug", "All required resources found in cache for flag " + flagKey);
            return evaluateFlag(flag, cachedCompany, cachedUser, preflight, parentFor(cachedCompany));
        }

        // Step 5: Direct mode - fetch missing entities via datastream and wait for response
        if (!isConnected()) {
            throw new DataStreamException("Datastream not connected and required entities not in cache");
        }

        // Evaluating without an entity the caller named would skip its targeted rules and report
        // the result as authoritative, so a failed fetch throws and the caller falls back to the API.
        if (needsCompany && cachedCompany == null) {
            cachedCompany = getCompanyWithoutParent(company);
            if (cachedCompany == null) {
                throw new DataStreamException("Company could not be fetched from datastream");
            }
        }
        if (needsUser && cachedUser == null) {
            cachedUser = getUser(user);
            if (cachedUser == null) {
                throw new DataStreamException("User could not be fetched from datastream");
            }
        }

        return evaluateFlag(flag, cachedCompany, cachedUser, preflight, parentFor(cachedCompany));
    }

    /**
     * Fetches a company via the datastream WebSocket, waiting for the response with a timeout.
     * Deduplicates concurrent requests for the same entity. Returns null when the entity never
     * arrives.
     *
     * <p>A child company comes back with its parent's credits pooled in, fetching the parent if it
     * is not cached. In replicator mode a parent the cache lacks leaves the child with its own
     * figures.
     *
     * @throws DataStreamException if the child names a parent that cannot be fetched or pooled
     */
    public RulesengineCompany getCompany(Map<String, String> keys) {
        RulesengineCompany company = getCompanyWithoutParent(keys);
        RulesengineCompany parent = parentFor(company);
        if (parent == null) {
            return company;
        }
        try {
            return rulesEngine.mergeParent(company, parent);
        } catch (Exception e) {
            throw new DataStreamException("Failed to pool parent company " + parent.getId() + " into " + company.getId()
                    + ": " + e.getMessage());
        }
    }

    /**
     * Fetches a company the way {@link #getCompany} does but returns a child with its own credit
     * figures, so it never waits on or fails with the child's parent.
     */
    public RulesengineCompany getCompanyWithoutParent(Map<String, String> keys) {
        // Check cache first
        RulesengineCompany cached = getCachedCompanyWithoutParent(keys);
        if (cached != null) {
            return cached;
        }

        CompletableFuture<RulesengineCompany> future = new CompletableFuture<>();
        boolean shouldSendRequest = registerPendingCompanyRequest(keys, future);

        if (shouldSendRequest) {
            requestEntity(EntityType.COMPANY, keys);
        }

        try {
            return future.get(RESOURCE_TIMEOUT_MS, TimeUnit.MILLISECONDS);
        } catch (TimeoutException e) {
            log("warn", "Timeout waiting for company data");
        } catch (Exception e) {
            log("warn", "Error waiting for company data: " + e.getMessage());
        } finally {
            cleanupPendingCompanyRequests(keys, future);
        }

        return null;
    }

    /**
     * Fetches a user via the datastream WebSocket, waiting for the response with a timeout.
     * Deduplicates concurrent requests for the same entity.
     */
    public RulesengineUser getUser(Map<String, String> keys) {
        // Check cache first
        RulesengineUser cached = getCachedUser(keys);
        if (cached != null) {
            return cached;
        }

        CompletableFuture<RulesengineUser> future = new CompletableFuture<>();
        boolean shouldSendRequest = registerPendingUserRequest(keys, future);

        if (shouldSendRequest) {
            requestEntity(EntityType.USER, keys);
        }

        try {
            return future.get(RESOURCE_TIMEOUT_MS, TimeUnit.MILLISECONDS);
        } catch (TimeoutException e) {
            log("warn", "Timeout waiting for user data");
        } catch (Exception e) {
            log("warn", "Error waiting for user data: " + e.getMessage());
        } finally {
            cleanupPendingUserRequests(keys, future);
        }

        return null;
    }

    /**
     * Registers a future for a pending company request. Returns true if this is the
     * first request for this entity (meaning the caller should send the WebSocket message).
     */
    private boolean registerPendingCompanyRequest(
            Map<String, String> keys, CompletableFuture<RulesengineCompany> future) {
        boolean shouldSend = true;
        for (Map.Entry<String, String> entry : keys.entrySet()) {
            String cacheKey = companyCacheKey(entry.getKey(), entry.getValue());
            synchronized (pendingCompanyRequests) {
                List<CompletableFuture<RulesengineCompany>> existing = pendingCompanyRequests.get(cacheKey);
                if (existing != null) {
                    // Another thread already requested this entity
                    existing.add(future);
                    shouldSend = false;
                } else {
                    List<CompletableFuture<RulesengineCompany>> futures = new ArrayList<>();
                    futures.add(future);
                    pendingCompanyRequests.put(cacheKey, futures);
                }
            }
        }
        return shouldSend;
    }

    /**
     * Registers a future for a pending user request. Returns true if this is the
     * first request for this entity (meaning the caller should send the WebSocket message).
     */
    private boolean registerPendingUserRequest(Map<String, String> keys, CompletableFuture<RulesengineUser> future) {
        boolean shouldSend = true;
        for (Map.Entry<String, String> entry : keys.entrySet()) {
            String cacheKey = userCacheKey(entry.getKey(), entry.getValue());
            synchronized (pendingUserRequests) {
                List<CompletableFuture<RulesengineUser>> existing = pendingUserRequests.get(cacheKey);
                if (existing != null) {
                    existing.add(future);
                    shouldSend = false;
                } else {
                    List<CompletableFuture<RulesengineUser>> futures = new ArrayList<>();
                    futures.add(future);
                    pendingUserRequests.put(cacheKey, futures);
                }
            }
        }
        return shouldSend;
    }

    /**
     * Notifies all pending futures waiting for a company with the given keys.
     */
    private void notifyPendingCompanyRequests(Map<String, String> keys, RulesengineCompany company) {
        List<String> cacheKeys = new ArrayList<>();
        for (Map.Entry<String, String> entry : keys.entrySet()) {
            cacheKeys.add(companyCacheKey(entry.getKey(), entry.getValue()));
        }
        // A company's keys never include its id, so a request made by id would otherwise wait
        // out its timeout.
        if (company != null) {
            cacheKeys.add(companyCacheKey(COMPANY_ID_KEY, company.getId()));
        }
        synchronized (pendingCompanyRequests) {
            for (String cacheKey : cacheKeys) {
                List<CompletableFuture<RulesengineCompany>> futures = pendingCompanyRequests.remove(cacheKey);
                if (futures != null) {
                    for (CompletableFuture<RulesengineCompany> future : futures) {
                        future.complete(company);
                    }
                }
            }
        }
    }

    /**
     * Notifies all pending futures waiting for a user with the given keys.
     */
    private void notifyPendingUserRequests(Map<String, String> keys, RulesengineUser user) {
        synchronized (pendingUserRequests) {
            for (Map.Entry<String, String> entry : keys.entrySet()) {
                String cacheKey = userCacheKey(entry.getKey(), entry.getValue());
                List<CompletableFuture<RulesengineUser>> futures = pendingUserRequests.remove(cacheKey);
                if (futures != null) {
                    for (CompletableFuture<RulesengineUser> future : futures) {
                        future.complete(user);
                    }
                }
            }
        }
    }

    private void cleanupPendingCompanyRequests(Map<String, String> keys, CompletableFuture<RulesengineCompany> future) {
        synchronized (pendingCompanyRequests) {
            for (Map.Entry<String, String> entry : keys.entrySet()) {
                String cacheKey = companyCacheKey(entry.getKey(), entry.getValue());
                List<CompletableFuture<RulesengineCompany>> futures = pendingCompanyRequests.get(cacheKey);
                if (futures != null) {
                    futures.remove(future);
                    if (futures.isEmpty()) {
                        pendingCompanyRequests.remove(cacheKey);
                    }
                }
            }
        }
    }

    private void cleanupPendingUserRequests(Map<String, String> keys, CompletableFuture<RulesengineUser> future) {
        synchronized (pendingUserRequests) {
            for (Map.Entry<String, String> entry : keys.entrySet()) {
                String cacheKey = userCacheKey(entry.getKey(), entry.getValue());
                List<CompletableFuture<RulesengineUser>> futures = pendingUserRequests.get(cacheKey);
                if (futures != null) {
                    futures.remove(future);
                    if (futures.isEmpty()) {
                        pendingUserRequests.remove(cacheKey);
                    }
                }
            }
        }
    }

    /**
     * Evaluates a flag with a preflight, propagating a failure instead of substituting the flag's
     * default value. A credit-gated check needs that difference: a default returned as a verdict
     * would leave the hold it took standing on an evaluation that never ran.
     *
     * @param preflight the preflight, or null for none
     */
    public RulesengineCheckFlagResult evaluateFlagWithOptions(
            RulesengineFlag flag, RulesengineCompany company, RulesengineUser user, CheckFlagOptions preflight)
            throws Exception {
        if (rulesEngine == null || !rulesEngine.isInitialized()) {
            throw new DataStreamException("Rules engine not available for flag " + flag.getKey());
        }
        RulesengineCheckFlagResult result = evaluate(flag, company, user, preflight, parentFor(company));
        return RulesengineCheckFlagResult.builder()
                .from(result)
                .companyId(result.getCompanyId().orElse(company != null ? company.getId() : null))
                .userId(result.getUserId().orElse(user != null ? user.getId() : null))
                .build();
    }

    /**
     * Calls the rules engine, taking the preflight-free entry point when there is no preflight, so
     * an engine that implements only that one still answers.
     */
    private RulesengineCheckFlagResult evaluate(
            RulesengineFlag flag,
            RulesengineCompany company,
            RulesengineUser user,
            CheckFlagOptions preflight,
            RulesengineCompany parent)
            throws Exception {
        if (parent != null) {
            return rulesEngine.checkFlag(flag, company, user, preflight, parent);
        }
        if (preflight == null) {
            return rulesEngine.checkFlag(flag, company, user);
        }
        return rulesEngine.checkFlag(flag, company, user, preflight);
    }

    /**
     * Evaluates a flag using the rules engine. Falls back to the flag's default value
     * if the rules engine is not available.
     */
    RulesengineCheckFlagResult evaluateFlag(RulesengineFlag flag, RulesengineCompany company, RulesengineUser user) {
        return evaluateFlag(flag, company, user, null);
    }

    RulesengineCheckFlagResult evaluateFlag(
            RulesengineFlag flag, RulesengineCompany company, RulesengineUser user, CheckFlagOptions preflight) {
        return evaluateFlag(flag, company, user, preflight, null);
    }

    private RulesengineCheckFlagResult evaluateFlag(
            RulesengineFlag flag,
            RulesengineCompany company,
            RulesengineUser user,
            CheckFlagOptions preflight,
            RulesengineCompany parent) {
        boolean defaultValue = flag.getDefaultValue();
        String flagKey = flag.getKey();
        String flagId = flag.getId();
        String companyId = company != null ? company.getId() : null;
        String userId = user != null ? user.getId() : null;

        if (rulesEngine != null && rulesEngine.isInitialized()) {
            try {
                RulesengineCheckFlagResult result = evaluate(flag, company, user, preflight, parent);
                // The WASM engine returns a complete result — use it directly,
                // enriching with IDs from context if the engine didn't set them
                return RulesengineCheckFlagResult.builder()
                        .from(result)
                        .companyId(result.getCompanyId().orElse(companyId))
                        .userId(result.getUserId().orElse(userId))
                        .build();
            } catch (Exception e) {
                log("error", "Rules engine evaluation failed for flag " + flagKey + ": " + e.getMessage());
                return RulesengineCheckFlagResult.builder()
                        .flagKey(flagKey)
                        .reason("RULES_ENGINE_ERROR")
                        .value(defaultValue)
                        .flagId(flagId)
                        .companyId(companyId)
                        .userId(userId)
                        .err(e.getMessage())
                        .build();
            }
        }

        log("debug", "Rules engine not available, returning default for flag " + flagKey);
        return RulesengineCheckFlagResult.builder()
                .flagKey(flagKey)
                .reason("RULES_ENGINE_UNAVAILABLE")
                .value(defaultValue)
                .flagId(flagId)
                .companyId(companyId)
                .userId(userId)
                .build();
    }

    /**
     * Updates cached company metrics locally when a track event is received.
     * Increments metric values matching the event name by the event quantity.
     */
    public void updateCompanyMetrics(EventBodyTrack event) {
        if (event == null) {
            return;
        }

        Map<String, String> keys = event.getCompany().orElse(null);
        if (keys == null || keys.isEmpty()) {
            return;
        }

        long quantity = event.getQuantity().orElse(1L);
        if (quantity == 0) {
            return;
        }

        RulesengineCompany company = getCachedCompanyWithoutParent(keys);
        if (company == null) {
            return;
        }

        String eventName = event.getEvent();

        List<RulesengineCompanyMetric> updatedMetrics = new ArrayList<>();
        boolean matched = false;
        for (RulesengineCompanyMetric metric : company.getMetrics()) {
            if (eventName.equals(metric.getEventSubtype())) {
                updatedMetrics.add(RulesengineCompanyMetric.builder()
                        .from(metric)
                        .value(metric.getValue() + quantity)
                        .build());
                matched = true;
            } else {
                updatedMetrics.add(metric);
            }
        }

        if (!matched) {
            return;
        }

        RulesengineCompany updated = RulesengineCompany.builder()
                .from(company)
                .metrics(updatedMetrics)
                .additionalProperties(company.getAdditionalProperties())
                .build();

        // The replicator owns these keys and sets their lifetime (no expiry by default), so the
        // rewrite keeps each key's TTL rather than applying ours.
        cacheCompanyObject(updated, options.isReplicatorMode());
    }

    /**
     * Retrieves a cached flag definition by key.
     */
    public RulesengineFlag getCachedFlag(String flagKey) {
        return flagCache.get(flagCacheKey(flagKey));
    }

    /**
     * Retrieves a cached company by its lookup keys, never over the wire. A child company comes
     * back with its parent's credits pooled in only when the parent is cached too and the rules
     * engine can pool it; otherwise it comes back with its own figures.
     */
    public RulesengineCompany getCachedCompany(Map<String, String> keys) {
        RulesengineCompany company = getCachedCompanyWithoutParent(keys);
        String parentId = parentId(company);
        if (parentId == null || !canMergeParent()) {
            return company;
        }
        RulesengineCompany parent = getCachedCompanyById(parentId);
        if (parent == null) {
            return company;
        }
        try {
            return rulesEngine.mergeParent(company, parent);
        } catch (Exception e) {
            log(
                    "warn",
                    "Failed to pool parent company " + parentId + " into " + company.getId() + ": " + e.getMessage());
            return company;
        }
    }

    /** Retrieves a cached company by its lookup keys, with a child's own credit figures. */
    public RulesengineCompany getCachedCompanyWithoutParent(Map<String, String> keys) {
        if (keys == null || keys.isEmpty()) {
            return null;
        }
        String idFromKeys = companyIdFromKeys(keys);
        if (idFromKeys != null) {
            return getCachedCompanyById(idFromKeys);
        }
        String matchedId = null;
        for (Map.Entry<String, String> entry : keys.entrySet()) {
            String id = companyKeyCache.get(companyCacheKey(entry.getKey(), entry.getValue()));
            if (id == null) {
                continue;
            }
            if (matchedId == null) {
                matchedId = id;
            } else if (!matchedId.equals(id)) {
                throw new DataStreamException.KeyConflict(
                        "Company keys match multiple entities: " + matchedId + " and " + id);
            }
        }
        if (matchedId == null) {
            return null;
        }
        return companyCache.get(companyIdCacheKey(matchedId));
    }

    /**
     * Retrieves a cached user by its lookup keys.
     */
    public RulesengineUser getCachedUser(Map<String, String> keys) {
        if (keys == null || keys.isEmpty()) {
            return null;
        }
        String matchedId = null;
        for (Map.Entry<String, String> entry : keys.entrySet()) {
            String id = userKeyCache.get(userCacheKey(entry.getKey(), entry.getValue()));
            if (id == null) {
                continue;
            }
            if (matchedId == null) {
                matchedId = id;
            } else if (!matchedId.equals(id)) {
                throw new DataStreamException.KeyConflict(
                        "User keys match multiple entities: " + matchedId + " and " + id);
            }
        }
        if (matchedId == null) {
            return null;
        }
        return userCache.get(userIdCacheKey(matchedId));
    }

    /**
     * Sends a request to the datastream to fetch a specific entity.
     * Only works in direct (WebSocket) mode.
     */
    public void requestEntity(EntityType entityType, Map<String, String> keys) {
        if (options.isReplicatorMode()) {
            log("debug", "Cannot request entities in replicator mode");
            return;
        }
        if (wsClient == null || !wsClient.isReady()) {
            log("warn", "Cannot request entity: WebSocket not ready");
            return;
        }

        DataStreamReq req = new DataStreamReq(Action.START, entityType, keys);
        DataStreamBaseReq baseReq = new DataStreamBaseReq(req);
        wsClient.sendMessage(baseReq);
    }

    @Override
    public void close() {
        if (!closed.compareAndSet(false, true)) {
            return;
        }

        log("info", "Closing DataStream client");

        if (healthCheckTask != null) {
            healthCheckTask.cancel(false);
        }
        if (healthCheckScheduler != null) {
            healthCheckScheduler.shutdownNow();
        }
        if (wsClient != null) {
            wsClient.close();
        }
        parentFetcher.shutdownNow();

        httpClient.dispatcher().executorService().shutdownNow();
        httpClient.connectionPool().evictAll();

        log("info", "DataStream client closed");
    }

    // --- Direct WebSocket mode ---

    private void startDirectMode() {
        log("info", "Starting DataStream client in direct mode");

        wsClient = DataStreamWebSocketClient.builder()
                .url(apiUrl)
                .apiKey(apiKey)
                .sdkVersion(sdkVersion)
                .messageHandler(this::handleMessage)
                .connectionReadyHandler(this::onConnectionReady)
                .logger(logger)
                .build();

        wsClient.start();
    }

    private void onConnectionReady() {
        log("info", "DataStream connection established, requesting flags");
        flagsLoaded.set(false);
        DataStreamReq req = new DataStreamReq(Action.START, EntityType.FLAGS, null);
        DataStreamBaseReq baseReq = new DataStreamBaseReq(req);
        wsClient.sendMessage(baseReq);
    }

    // --- Replicator mode ---

    private void startReplicatorMode() {
        log("info", "Starting DataStream client in replicator mode");
        log("info", "Replicator health URL: " + options.getReplicatorHealthUrl());

        healthCheckScheduler = Executors.newSingleThreadScheduledExecutor(r -> {
            Thread t = new Thread(r, "schematic-replicator-health");
            t.setDaemon(true);
            return t;
        });

        long intervalMs = options.getReplicatorHealthCheckInterval().toMillis();
        healthCheckTask = healthCheckScheduler.scheduleAtFixedRate(
                this::checkReplicatorHealth, 0, intervalMs, TimeUnit.MILLISECONDS);
    }

    /**
     * Polls the replicator health endpoint once.
     *
     * <p>The JSON body is read whatever the HTTP status: while its cache is still loading the
     * replicator answers 503 with {@code ready: false} and a {@code cache_version}. Readiness
     * comes from the {@code ready} field, and the cache version is recorded from any response
     * that carries a non-empty one.
     *
     * <p>Only an explicit answer changes readiness. A failed poll (connection error, timeout,
     * a body that is missing, unparseable, or has no boolean {@code ready}) keeps the readiness
     * and cache version from the last answer: a replicator blip says nothing about whether the
     * cache is complete, and flipping every check to the API on one would send a burst of API
     * checks from every SDK instance. Before the first answer the cache is not ready.
     */
    void checkReplicatorHealth() {
        try {
            Request request = new Request.Builder()
                    .url(options.getReplicatorHealthUrl())
                    .get()
                    .build();

            try (Response response = httpClient.newCall(request).execute()) {
                JsonNode body = readHealthBody(response);
                JsonNode readyNode = body == null ? null : body.get("ready");
                if (readyNode == null || !readyNode.isBoolean()) {
                    logFailedHealthPoll("unparseable health response (status " + response.code() + ")");
                    return;
                }

                if (replicatorHealthFailing) {
                    replicatorHealthFailing = false;
                    log("info", "Replicator health check recovered");
                }
                updateReplicatorCacheVersion(body);

                boolean ready = readyNode.booleanValue();
                boolean wasReady = replicatorReady.getAndSet(ready);

                if (ready && !wasReady) {
                    log("info", "Replicator is now ready (cache_version: " + replicatorCacheVersion + ")");
                } else if (!ready && wasReady) {
                    log("warn", "Replicator is no longer ready (status: " + response.code() + ")");
                }
            }
        } catch (Exception e) {
            // Catch everything, not just IOException: an exception escaping this method would
            // cancel the scheduled health check for good.
            logFailedHealthPoll(e.getMessage());
        }
    }

    /**
     * Reads the health response body as a JSON object, or returns null if there is no body
     * or it is not a JSON object.
     */
    private JsonNode readHealthBody(Response response) {
        if (response.body() == null) {
            return null;
        }
        try {
            JsonNode body = objectMapper.readTree(response.body().string());
            return body != null && body.isObject() ? body : null;
        } catch (IOException e) {
            log("debug", "Failed to parse replicator health response: " + e.getMessage());
            return null;
        }
    }

    /**
     * Records the cache version from a health response body. Keeps the last known version
     * when the body reports none.
     */
    private void updateReplicatorCacheVersion(JsonNode body) {
        String newCacheVersion = null;
        if (body.hasNonNull("cache_version")) {
            newCacheVersion = body.get("cache_version").asText();
        } else if (body.hasNonNull("cacheVersion")) {
            newCacheVersion = body.get("cacheVersion").asText();
        }
        if (newCacheVersion != null && !newCacheVersion.isEmpty() && !newCacheVersion.equals(replicatorCacheVersion)) {
            String oldVersion = replicatorCacheVersion;
            replicatorCacheVersion = newCacheVersion;
            log(
                    "info",
                    "Replicator cache version changed from "
                            + (oldVersion == null ? "(null)" : oldVersion) + " to "
                            + newCacheVersion);
        }
    }

    /** Logs a failed health poll. Readiness and the cache version are left as they were. */
    private void logFailedHealthPoll(String reason) {
        if (!replicatorHealthFailing) {
            replicatorHealthFailing = true;
            log(
                    "warn",
                    "Replicator health check failed, keeping the last readiness ("
                            + (replicatorReady.get() ? "ready" : "not ready") + "): " + reason);
        }
        log("debug", "Replicator health check error: " + reason);
    }

    /**
     * Returns the last cache version reported by the replicator, or null if none has been
     * reported. Package-private for tests.
     */
    String getReplicatorCacheVersion() {
        return replicatorCacheVersion;
    }

    // --- Message handling ---

    void handleMessage(DataStreamResp message) {
        EntityType entityType = message.getEntityTypeEnum();
        MessageType messageType = message.getMessageTypeEnum();

        if (entityType == null) {
            log("warn", "Received message with unknown entity type: " + message.getEntityType());
            return;
        }

        if (messageType == MessageType.ERROR) {
            handleErrorMessage(message);
            return;
        }

        switch (entityType) {
            case FLAG:
            case FLAGS:
                handleFlagMessage(message, messageType);
                break;
            case COMPANY:
            case COMPANIES:
                handleCompanyMessage(message, messageType);
                break;
            case USER:
            case USERS:
                handleUserMessage(message, messageType);
                break;
            default:
                log("debug", "Unhandled entity type: " + entityType);
        }
    }

    private void handleFlagMessage(DataStreamResp message, MessageType messageType) {
        JsonNode data = message.getData();
        if (data == null) {
            return;
        }

        if (messageType == MessageType.FULL) {
            if (data.isArray()) {
                List<String> cacheKeys = new ArrayList<>();
                for (JsonNode flagData : data) {
                    cacheFlag(flagData);
                    String key = flagData.has("key") ? flagData.get("key").asText() : null;
                    if (key != null) {
                        cacheKeys.add(flagCacheKey(key));
                    }
                }
                flagCache.deleteMissing(cacheKeys, FLAG_PREFIX + "*");
                flagsLoaded.set(true);
            } else {
                cacheFlag(data);
            }
        } else if (messageType == MessageType.DELETE) {
            String flagKey = data.has("key") ? data.get("key").asText() : null;
            if (flagKey != null) {
                flagCache.delete(flagCacheKey(flagKey));
            }
        }
    }

    private void handleCompanyMessage(DataStreamResp message, MessageType messageType) {
        JsonNode data = message.getData();
        if (data == null) {
            return;
        }

        if (messageType == MessageType.FULL) {
            if (data.isArray()) {
                for (JsonNode companyData : data) {
                    cacheCompany(companyData);
                }
            } else {
                cacheCompany(data);
            }
        } else if (messageType == MessageType.PARTIAL) {
            String entityId = message.getEntityId();
            if (entityId != null) {
                RulesengineCompany existing = companyCache.get(companyIdCacheKey(entityId));
                if (existing != null) {
                    try {
                        RulesengineCompany merged = EntityMerge.partialCompany(existing, data);
                        cacheCompanyObject(merged);
                    } catch (Exception e) {
                        log("warn", "Failed to merge partial company update: " + e.getMessage());
                    }
                } else {
                    // No existing company — try to parse as full
                    cacheCompany(data);
                }
            }
        } else if (messageType == MessageType.DELETE) {
            String entityId = message.getEntityId();
            if (entityId != null) {
                // Clean up key-based cache entries before removing by ID
                RulesengineCompany existing = companyCache.get(companyIdCacheKey(entityId));
                if (existing != null) {
                    for (Map.Entry<String, String> entry : existing.getKeys().entrySet()) {
                        companyKeyCache.delete(companyCacheKey(entry.getKey(), entry.getValue()));
                    }
                }
                companyCache.delete(companyIdCacheKey(entityId));
            }
        }
    }

    private void handleUserMessage(DataStreamResp message, MessageType messageType) {
        JsonNode data = message.getData();
        if (data == null) {
            return;
        }

        if (messageType == MessageType.FULL) {
            if (data.isArray()) {
                for (JsonNode userData : data) {
                    cacheUser(userData);
                }
            } else {
                cacheUser(data);
            }
        } else if (messageType == MessageType.PARTIAL) {
            String entityId = message.getEntityId();
            if (entityId != null) {
                RulesengineUser existing = userCache.get(userIdCacheKey(entityId));
                if (existing != null) {
                    try {
                        RulesengineUser merged = EntityMerge.partialUser(existing, data);
                        cacheUserObject(merged);
                    } catch (Exception e) {
                        log("warn", "Failed to merge partial user update: " + e.getMessage());
                    }
                } else {
                    cacheUser(data);
                }
            }
        } else if (messageType == MessageType.DELETE) {
            String entityId = message.getEntityId();
            if (entityId != null) {
                // Clean up key-based cache entries before removing by ID
                RulesengineUser existing = userCache.get(userIdCacheKey(entityId));
                if (existing != null) {
                    for (Map.Entry<String, String> entry : existing.getKeys().entrySet()) {
                        userKeyCache.delete(userCacheKey(entry.getKey(), entry.getValue()));
                    }
                }
                userCache.delete(userIdCacheKey(entityId));
            }
        }
    }

    private void handleErrorMessage(DataStreamResp message) {
        JsonNode data = message.getData();
        if (data == null) {
            log("error", "DataStream error for entity " + message.getEntityType());
            return;
        }
        log("error", "DataStream error for entity " + message.getEntityType() + ": " + data.toString());

        DataStreamMessages.DataStreamError error;
        try {
            error = objectMapper.treeToValue(data, DataStreamMessages.DataStreamError.class);
        } catch (Exception e) {
            return;
        }
        Map<String, String> keys = error.getKeys();
        if (keys == null || keys.isEmpty() || error.getEntityType() == null) {
            return;
        }
        // Fail the requests waiting on this entity now rather than at their timeout.
        EntityType entityType = EntityType.fromString(error.getEntityType());
        if (entityType == EntityType.COMPANY) {
            notifyPendingCompanyRequests(keys, null);
        } else if (entityType == EntityType.USER) {
            notifyPendingUserRequests(keys, null);
        }
    }

    // --- Cache helpers: parse JSON once into typed objects ---

    private void cacheFlag(JsonNode data) {
        try {
            RulesengineFlag flag = objectMapper.treeToValue(data, RulesengineFlag.class);
            log("debug", "Caching flag: " + flag.getKey());
            flagCache.set(flagCacheKey(flag.getKey()), flag);
        } catch (Exception e) {
            log("warn", "Failed to parse flag from datastream: " + e.getMessage());
        }
    }

    private void cacheCompany(JsonNode data) {
        try {
            RulesengineCompany company = objectMapper.treeToValue(data, RulesengineCompany.class);
            cacheCompanyObject(company);
        } catch (Exception e) {
            log("warn", "Failed to parse company from datastream: " + e.getMessage());
        }
    }

    private void cacheCompanyObject(RulesengineCompany company) {
        cacheCompanyObject(company, false);
    }

    private void cacheCompanyObject(RulesengineCompany company, boolean keepTTL) {
        if (keepTTL) {
            companyCache.setKeepTTL(companyIdCacheKey(company.getId()), company);
        } else {
            companyCache.set(companyIdCacheKey(company.getId()), company);
        }
        for (Map.Entry<String, String> entry : company.getKeys().entrySet()) {
            String lookupKey = companyCacheKey(entry.getKey(), entry.getValue());
            if (keepTTL) {
                companyKeyCache.setKeepTTL(lookupKey, company.getId());
            } else {
                companyKeyCache.set(lookupKey, company.getId());
            }
        }
        // Notify any pending requests waiting for this company
        notifyPendingCompanyRequests(company.getKeys(), company);
        subscribeToParent(company);
    }

    /**
     * Requests a child's parent by id so the next check finds it cached. The fetch runs on its own
     * thread because the message worker calling this is the one that delivers the parent.
     */
    private void subscribeToParent(RulesengineCompany company) {
        if (options.isReplicatorMode() || closed.get()) {
            return;
        }
        String parentId = parentId(company);
        if (parentId == null || getCachedCompanyById(parentId) != null) {
            return;
        }
        if (pendingParentFetches.putIfAbsent(parentId, Boolean.TRUE) != null) {
            return;
        }
        try {
            parentFetcher.execute(() -> {
                try {
                    if (getCompanyWithoutParent(companyIdKeys(parentId)) == null) {
                        log("debug", "Parent company " + parentId + " did not arrive");
                    }
                } catch (RuntimeException e) {
                    log("debug", "Failed to subscribe to parent company " + parentId + ": " + e.getMessage());
                } finally {
                    pendingParentFetches.remove(parentId);
                }
            });
        } catch (RejectedExecutionException e) {
            pendingParentFetches.remove(parentId);
        }
    }

    /**
     * The parent to pool into a company's evaluation, or null to evaluate the company on its own:
     * it names no parent, or in replicator mode the shared cache lacks the parent.
     *
     * @throws DataStreamException if the parent cannot be fetched or the rules engine cannot pool it,
     *     so the caller falls back to the API, which serves the pooled view
     */
    private RulesengineCompany parentFor(RulesengineCompany company) {
        String parentId = parentId(company);
        if (parentId == null) {
            return null;
        }

        RulesengineCompany parent = getCachedCompanyById(parentId);
        if (parent == null && options.isReplicatorMode()) {
            log(
                    "debug",
                    "Parent company " + parentId + " is not cached; evaluating company " + company.getId()
                            + " with its own credits");
            return null;
        }
        if (!canMergeParent()) {
            throw new DataStreamException("Company " + company.getId() + " has parent company " + parentId
                    + ", which this rules engine cannot pool");
        }
        if (parent == null) {
            if (!isConnected()) {
                throw new DataStreamException(
                        "Parent company " + parentId + " is not cached and datastream is not connected");
            }
            parent = getCompanyWithoutParent(companyIdKeys(parentId));
        }
        if (parent == null || !parentId.equals(parent.getId())) {
            throw new DataStreamException("Parent company " + parentId + " could not be fetched from datastream");
        }
        return parent;
    }

    private boolean canMergeParent() {
        return rulesEngine != null && rulesEngine.isInitialized() && rulesEngine.canMergeParent();
    }

    private RulesengineCompany getCachedCompanyById(String id) {
        return companyCache.get(companyIdCacheKey(id));
    }

    static String parentId(RulesengineCompany company) {
        if (company == null) {
            return null;
        }
        Object parentId = company.getAdditionalProperties().get(PARENT_ID_PROPERTY);
        return parentId instanceof String && !((String) parentId).isEmpty() ? (String) parentId : null;
    }

    private static String companyIdFromKeys(Map<String, String> keys) {
        if (keys.size() != 1) {
            return null;
        }
        String id = keys.get(COMPANY_ID_KEY);
        return id != null && id.startsWith(COMPANY_ID_PREFIX) ? id : null;
    }

    private static Map<String, String> companyIdKeys(String id) {
        return Collections.singletonMap(COMPANY_ID_KEY, id);
    }

    private void cacheUser(JsonNode data) {
        try {
            RulesengineUser user = objectMapper.treeToValue(data, RulesengineUser.class);
            cacheUserObject(user);
        } catch (Exception e) {
            log("warn", "Failed to parse user from datastream: " + e.getMessage());
        }
    }

    private void cacheUserObject(RulesengineUser user) {
        userCache.set(userIdCacheKey(user.getId()), user);
        for (Map.Entry<String, String> entry : user.getKeys().entrySet()) {
            userKeyCache.set(userCacheKey(entry.getKey(), entry.getValue()), user.getId());
        }
        // Notify any pending requests waiting for this user
        notifyPendingUserRequests(user.getKeys(), user);
    }

    /**
     * Returns the version key used to namespace cache entries. Prefers the
     * replicator cache version (when in replicator mode and available),
     * otherwise falls back to the rules engine version key, or "1" if neither
     * is available.
     */
    private String versionKey() {
        String replicatorVersion = replicatorCacheVersion;
        if (options.isReplicatorMode() && replicatorVersion != null) {
            return replicatorVersion;
        }
        if (rulesEngine != null) {
            try {
                if (rulesEngine.isInitialized()) {
                    String v = rulesEngine.getVersionKey();
                    if (v != null) {
                        return v;
                    }
                }
            } catch (Exception e) {
                log("warn", "Failed to get rules engine version key: " + e.getMessage());
            }
        }
        return "1";
    }

    private String flagCacheKey(String flagKey) {
        return FLAG_PREFIX + versionKey() + ":" + flagKey.toLowerCase();
    }

    private String companyIdCacheKey(String id) {
        return COMPANY_PREFIX + versionKey() + ":" + id;
    }

    private String userIdCacheKey(String id) {
        return USER_PREFIX + versionKey() + ":" + id;
    }

    private String companyCacheKey(String key, String value) {
        return COMPANY_PREFIX + versionKey() + ":" + key.toLowerCase() + ":" + value.toLowerCase();
    }

    private String userCacheKey(String key, String value) {
        return USER_PREFIX + versionKey() + ":" + key.toLowerCase() + ":" + value.toLowerCase();
    }

    private void log(String level, String message) {
        if (logger == null) {
            return;
        }
        switch (level) {
            case "debug":
                logger.debug(message);
                break;
            case "info":
                logger.info(message);
                break;
            case "warn":
                logger.warn(message);
                break;
            case "error":
                logger.error(message);
                break;
            default:
                logger.debug(message);
                break;
        }
    }
}
