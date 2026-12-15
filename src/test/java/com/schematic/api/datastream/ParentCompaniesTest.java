package com.schematic.api.datastream;

import static com.schematic.api.datastream.ParentCompanyFixtures.CHILD_ID;
import static com.schematic.api.datastream.ParentCompanyFixtures.CHILD_KEYS;
import static com.schematic.api.datastream.ParentCompanyFixtures.CREDIT_ID;
import static com.schematic.api.datastream.ParentCompanyFixtures.FLAG_KEY;
import static com.schematic.api.datastream.ParentCompanyFixtures.MAPPER;
import static com.schematic.api.datastream.ParentCompanyFixtures.OTHER_PARENT_ID;
import static com.schematic.api.datastream.ParentCompanyFixtures.OTHER_PARENT_ID_KEYS;
import static com.schematic.api.datastream.ParentCompanyFixtures.PARENT_ID;
import static com.schematic.api.datastream.ParentCompanyFixtures.PARENT_ID_KEYS;
import static com.schematic.api.datastream.ParentCompanyFixtures.RATE;
import static com.schematic.api.datastream.ParentCompanyFixtures.child;
import static com.schematic.api.datastream.ParentCompanyFixtures.companyError;
import static com.schematic.api.datastream.ParentCompanyFixtures.companyNode;
import static com.schematic.api.datastream.ParentCompanyFixtures.full;
import static com.schematic.api.datastream.ParentCompanyFixtures.parent;
import static com.schematic.api.datastream.ParentCompanyFixtures.partial;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.contains;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.fasterxml.jackson.databind.node.ObjectNode;
import com.schematic.api.Schematic;
import com.schematic.api.credits.PrewarmCompanyResolver;
import com.schematic.api.datastream.ParentCompanyFixtures.Harness;
import com.schematic.api.logger.SchematicLogger;
import com.schematic.api.resources.features.FeaturesClient;
import com.schematic.api.resources.features.types.CheckFlagResponse;
import com.schematic.api.types.CheckFlagRequestBody;
import com.schematic.api.types.CheckFlagResponseData;
import com.schematic.api.types.RulesengineCheckFlagResult;
import com.schematic.api.types.RulesengineCompany;
import com.schematic.api.types.RulesengineFlag;
import com.schematic.api.types.RulesengineUser;
import java.lang.reflect.Field;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.Test;

class ParentCompaniesTest {

    static final class Call {
        final RulesengineCompany company;
        final RulesengineCompany parent;
        final boolean pooled;

        Call(RulesengineCompany company, RulesengineCompany parent, boolean pooled) {
            this.company = company;
            this.parent = parent;
            this.pooled = pooled;
        }
    }

    static final class RecordingEngine implements RulesEngine {
        final boolean canMerge;
        final List<Call> calls = Collections.synchronizedList(new ArrayList<>());

        RecordingEngine(boolean canMerge) {
            this.canMerge = canMerge;
        }

        @Override
        public boolean isInitialized() {
            return true;
        }

        @Override
        public String getVersionKey() {
            return "test";
        }

        @Override
        public boolean canMergeParent() {
            return canMerge;
        }

        @Override
        public RulesengineCheckFlagResult checkFlag(
                RulesengineFlag flag, RulesengineCompany company, RulesengineUser user) {
            calls.add(new Call(company, null, false));
            return result(flag, balance(company));
        }

        @Override
        public RulesengineCheckFlagResult checkFlag(
                RulesengineFlag flag,
                RulesengineCompany company,
                RulesengineUser user,
                CheckFlagOptions options,
                RulesengineCompany parent)
                throws Exception {
            if (!canMerge) {
                return RulesEngine.super.checkFlag(flag, company, user, options, parent);
            }
            calls.add(new Call(company, parent, true));
            return result(flag, balance(company) + balance(parent));
        }

        @Override
        public RulesengineCompany mergeParent(RulesengineCompany company, RulesengineCompany parent) throws Exception {
            if (!canMerge) {
                return RulesEngine.super.mergeParent(company, parent);
            }
            Map<String, Double> balances = new HashMap<>(company.getCreditBalances());
            balances.merge(CREDIT_ID, balance(parent), Double::sum);
            return RulesengineCompany.builder()
                    .from(company)
                    .parentId(Optional.empty())
                    .creditBalances(balances)
                    .build();
        }

        Call lastCall() {
            assertFalse(calls.isEmpty(), "the engine was never called");
            return calls.get(calls.size() - 1);
        }

        private static double balance(RulesengineCompany company) {
            return company == null ? 0 : company.getCreditBalances().getOrDefault(CREDIT_ID, 0.0);
        }

        private static RulesengineCheckFlagResult result(RulesengineFlag flag, double balance) {
            return RulesengineCheckFlagResult.builder()
                    .flagKey(flag.getKey())
                    .reason("recorded")
                    .value(balance >= RATE)
                    .build();
        }
    }

    private static double ownBalance(RulesengineCompany company) {
        return company.getCreditBalances().get(CREDIT_ID);
    }

    @Test
    void childSubscribesToParentById() {
        try (Harness h = new Harness(new RecordingEngine(true))) {
            h.push(full(child(2)));

            h.awaitRequest(PARENT_ID_KEYS);
        }
    }

    @Test
    void siblingsShareOneParentRequest() throws Exception {
        try (Harness h = new Harness(new RecordingEngine(true))) {
            h.push(full(child(2)));
            h.push(full(companyNode("comp_sibling", Collections.singletonMap("company_id", "sibling"), PARENT_ID, 3)));
            h.push(full(companyNode("comp_cousin", Collections.singletonMap("company_id", "cousin"), PARENT_ID, 4)));

            assertEquals(1, h.countRequests(PARENT_ID_KEYS, 300));
        }
    }

    @Test
    void messageThreadDoesNotWaitForTheParent() {
        try (Harness h = new Harness(new RecordingEngine(true))) {
            assertTimeoutPreemptively(Duration.ofMillis(500), () -> h.push(full(child(2))));

            h.awaitRequest(PARENT_ID_KEYS);
        }
    }

    @Test
    void cachedParentIsNotRequestedAgain() throws Exception {
        try (Harness h = new Harness(new RecordingEngine(true))) {
            h.push(full(parent(100)));
            h.push(full(child(2)));

            assertEquals(0, h.countRequests(PARENT_ID_KEYS, 300));
            assertTrue(h.check());
        }
    }

    @Test
    void checkPassesTheCachedParentAndKeepsTheChildsOwnFigures() {
        RecordingEngine engine = new RecordingEngine(true);
        try (Harness h = new Harness(engine)) {
            h.pushChildAndParent(2, 100);

            assertTrue(h.check());

            Call call = engine.lastCall();
            assertTrue(call.pooled);
            assertEquals(2.0, ownBalance(call.company));
            assertEquals(PARENT_ID, call.parent.getId());
            assertEquals(100.0, ownBalance(call.parent));
            assertEquals(2.0, ownBalance(h.client.getCachedCompanyWithoutParent(CHILD_KEYS)));
            assertEquals(PARENT_ID, DataStreamClient.parentId(h.client.getCachedCompanyWithoutParent(CHILD_KEYS)));
        }
    }

    @Test
    void parentThatArrivesWhileTheCheckWaitsIsPooled() throws Exception {
        RecordingEngine engine = new RecordingEngine(true);
        try (Harness h = new Harness(engine)) {
            h.answer = keys -> keys.equals(PARENT_ID_KEYS) ? full(parent(100)) : null;
            h.push(full(child(2)));

            assertTrue(h.check());
            assertEquals(PARENT_ID, engine.lastCall().parent.getId());
        }
    }

    @Test
    void getCompanyPoolsTheParentAndGetCachedCompanyPoolsOnlyACachedOne() {
        try (Harness h = new Harness(new RecordingEngine(true))) {
            h.push(full(child(2)));
            h.awaitRequest(PARENT_ID_KEYS);

            assertEquals(2.0, ownBalance(h.client.getCachedCompany(CHILD_KEYS)));

            h.push(full(parent(100)));
            h.awaitCached(PARENT_ID_KEYS);

            RulesengineCompany pooled = h.client.getCompany(CHILD_KEYS);
            assertEquals(102.0, ownBalance(pooled));
            assertNull(DataStreamClient.parentId(pooled));
            assertEquals(102.0, ownBalance(h.client.getCachedCompany(CHILD_KEYS)));
            assertEquals(2.0, ownBalance(h.client.getCachedCompanyWithoutParent(CHILD_KEYS)));
        }
    }

    @Test
    void fullMessageMovingToAnotherParentPoolsTheNewParent() {
        RecordingEngine engine = new RecordingEngine(true);
        try (Harness h = new Harness(engine)) {
            h.pushChildAndParent(2, 100);
            assertTrue(h.check());

            h.push(full(companyNode(CHILD_ID, CHILD_KEYS, OTHER_PARENT_ID, 2)));
            h.awaitRequest(OTHER_PARENT_ID_KEYS);
            h.push(full(companyNode(OTHER_PARENT_ID, Collections.singletonMap("company_id", "parent-2"), null, 1)));
            h.awaitCached(OTHER_PARENT_ID_KEYS);

            assertFalse(h.check());
            assertEquals(OTHER_PARENT_ID, engine.lastCall().parent.getId());
        }
    }

    @Test
    void fullMessageDroppingItsParentEvaluatesOwnCredits() {
        RecordingEngine engine = new RecordingEngine(true);
        try (Harness h = new Harness(engine)) {
            h.pushChildAndParent(2, 100);
            assertTrue(h.check());

            h.push(full(companyNode(CHILD_ID, CHILD_KEYS, null, 2)));

            assertFalse(h.check());
            assertFalse(engine.lastCall().pooled);
            assertNull(engine.lastCall().parent);
            assertNull(DataStreamClient.parentId(h.client.getCompany(CHILD_KEYS)));
        }
    }

    @Test
    void partialMessagesSetChangeAndClearTheParent() {
        RecordingEngine engine = new RecordingEngine(true);
        try (Harness h = new Harness(engine)) {
            h.push(full(companyNode(CHILD_ID, CHILD_KEYS, null, 2)));
            h.push(full(parent(100)));
            assertFalse(h.check());

            h.push(partial(CHILD_ID, MAPPER.createObjectNode().put("parent_id", PARENT_ID)));
            assertTrue(h.check());
            assertEquals(PARENT_ID, engine.lastCall().parent.getId());

            h.push(partial(CHILD_ID, MAPPER.createObjectNode().put("parent_id", OTHER_PARENT_ID)));
            h.awaitRequest(OTHER_PARENT_ID_KEYS);
            h.push(full(companyNode(OTHER_PARENT_ID, Collections.singletonMap("company_id", "parent-2"), null, 50)));
            h.awaitCached(OTHER_PARENT_ID_KEYS);
            assertTrue(h.check());
            assertEquals(OTHER_PARENT_ID, engine.lastCall().parent.getId());

            h.push(partial(CHILD_ID, MAPPER.createObjectNode().putNull("parent_id")));
            assertFalse(h.check());
            assertNull(engine.lastCall().parent);
        }
    }

    @Test
    void partialMessageKeepsTheParent() {
        RecordingEngine engine = new RecordingEngine(true);
        try (Harness h = new Harness(engine)) {
            h.pushChildAndParent(2, 100);

            ObjectNode balances = MAPPER.createObjectNode();
            balances.putObject("credit_balances").put(CREDIT_ID, 3);
            h.push(partial(CHILD_ID, balances));

            assertTrue(h.check());
            assertEquals(3.0, ownBalance(engine.lastCall().company));
            assertEquals(PARENT_ID, engine.lastCall().parent.getId());
        }
    }

    @Test
    void parentThatNeverArrivesFailsTheCheck() {
        try (Harness h = new Harness(new RecordingEngine(true))) {
            h.push(full(child(2)));
            h.awaitCached(CHILD_KEYS);

            DataStreamException e = assertThrows(DataStreamException.class, h::check);
            assertTrue(e.getMessage().contains(PARENT_ID));
            assertThrows(DataStreamException.class, () -> h.client.getCompany(CHILD_KEYS));
        }
    }

    @Test
    void errorReplyForTheParentFailsTheCheckWithoutWaitingOutTheTimeout() throws Exception {
        try (Harness h = new Harness(new RecordingEngine(true))) {
            h.push(full(child(2)));
            h.awaitRequest(PARENT_ID_KEYS);

            CompletableFuture<Boolean> check = CompletableFuture.supplyAsync(h::check);
            Thread.sleep(100);
            h.push(companyError(PARENT_ID_KEYS));

            ExecutionException e = assertThrows(ExecutionException.class, () -> check.get(1, TimeUnit.SECONDS));
            assertTrue(e.getCause() instanceof DataStreamException);
            assertTrue(e.getCause().getMessage().contains(PARENT_ID));
        }
    }

    @Test
    void disconnectedWithTheParentUncachedFailsTheCheck() {
        try (Harness h = new Harness(new RecordingEngine(true))) {
            h.connected.set(false);
            h.push(full(child(2)));

            DataStreamException e = assertThrows(DataStreamException.class, h::check);
            assertTrue(e.getMessage().contains("not connected"));
        }
    }

    @Test
    void schematicFallsBackToTheApiWhenTheParentCannotBeFetched() throws Exception {
        try (Harness h = new Harness(new RecordingEngine(true))) {
            h.push(full(child(2)));
            h.awaitCached(CHILD_KEYS);

            assertTrue(checkThroughSchematic(h.client));
        }
    }

    @Test
    void schematicFallsBackToTheApiWhenTheEngineCannotPool() throws Exception {
        RecordingEngine engine = new RecordingEngine(false);
        try (Harness h = new Harness(engine)) {
            h.push(full(parent(100)));
            h.push(full(child(2)));

            assertTrue(checkThroughSchematic(h.client));
            assertTrue(engine.calls.isEmpty());
        }
    }

    private static boolean checkThroughSchematic(DataStreamClient dataStream) throws Exception {
        SchematicLogger logger = mock(SchematicLogger.class);
        try (Schematic schematic =
                Schematic.builder().apiKey("test_api_key").logger(logger).build()) {
            Schematic spied = spy(schematic);
            FeaturesClient features = mock(FeaturesClient.class);
            when(spied.features()).thenReturn(features);
            when(features.checkFlag(eq(FLAG_KEY), any(CheckFlagRequestBody.class)))
                    .thenReturn(CheckFlagResponse.builder()
                            .data(CheckFlagResponseData.builder()
                                    .flag(FLAG_KEY)
                                    .reason("api")
                                    .value(true)
                                    .build())
                            .build());
            Field field = Schematic.class.getDeclaredField("dataStreamClient");
            field.setAccessible(true);
            field.set(spied, dataStream);
            try {
                boolean value = spied.checkFlag(FLAG_KEY, CHILD_KEYS, null);
                verify(features).checkFlag(eq(FLAG_KEY), any(CheckFlagRequestBody.class));
                return value;
            } finally {
                field.set(spied, null);
            }
        }
    }

    @Test
    void idOnlyKeysReadTheCacheById() {
        try (Harness h = new Harness(new RecordingEngine(true))) {
            ObjectNode keyless = companyNode("comp_keyless", Collections.emptyMap(), null, 1);
            h.push(full(keyless));

            RulesengineCompany cached = h.client.getCachedCompany(Collections.singletonMap("id", "comp_keyless"));
            assertNotNull(cached);
            assertEquals("comp_keyless", cached.getId());
            assertNull(h.client.getCachedCompany(Collections.singletonMap("id", "keyless")));
        }
    }

    @Test
    void fetchByIdResolvesWhenTheCompanyArrives() {
        try (Harness h = new Harness(new RecordingEngine(true))) {
            h.answer = keys -> keys.equals(PARENT_ID_KEYS) ? full(parent(100)) : null;

            RulesengineCompany fetched = assertTimeoutPreemptively(
                    Duration.ofMillis(1000), () -> h.client.getCompanyWithoutParent(PARENT_ID_KEYS));

            assertNotNull(fetched);
            assertEquals(PARENT_ID, fetched.getId());
        }
    }

    @Test
    void prewarmResolvesAChildWhoseParentNeverArrives() {
        try (Harness h = new Harness(new RecordingEngine(true))) {
            h.answer = keys -> keys.equals(CHILD_KEYS) ? full(child(2)) : null;

            String id = assertTimeoutPreemptively(
                    Duration.ofMillis(1500),
                    () -> PrewarmCompanyResolver.resolve(
                            CHILD_KEYS,
                            h.client::getCachedCompanyWithoutParent,
                            h.client::getCompanyWithoutParent,
                            Duration.ofSeconds(5),
                            Duration.ofMillis(10),
                            () -> false,
                            error -> null));

            assertEquals(CHILD_ID, id);
        }
    }

    @Test
    void engineWithoutTheExportRefusesAChildWithAParent() {
        RecordingEngine engine = new RecordingEngine(false);
        try (Harness h = new Harness(engine)) {
            h.push(full(parent(100)));
            h.push(full(child(2)));

            assertThrows(DataStreamException.class, h::check);
            assertThrows(DataStreamException.class, () -> h.client.getCompany(CHILD_KEYS));
            assertEquals(2.0, ownBalance(h.client.getCachedCompany(CHILD_KEYS)));
            assertTrue(engine.calls.isEmpty());
        }
    }

    @Test
    void companyWithoutAParentTakesTheOldPath() throws Exception {
        RecordingEngine engine = new RecordingEngine(true);
        try (Harness h = new Harness(engine)) {
            h.push(full(companyNode(CHILD_ID, CHILD_KEYS, null, 10)));

            assertTrue(h.check());
            assertFalse(engine.lastCall().pooled);
            assertNull(engine.lastCall().parent);
            assertEquals(0, h.requests.size());
            assertSame(h.client.getCachedCompanyWithoutParent(CHILD_KEYS), h.client.getCompany(CHILD_KEYS));
            assertSame(h.client.getCachedCompanyWithoutParent(CHILD_KEYS), h.client.getCachedCompany(CHILD_KEYS));
        }
    }

    private static DataStreamClient replicatorClient(RulesEngine engine, SchematicLogger logger) {
        DatastreamOptions options = DatastreamOptions.builder()
                .withReplicatorMode("http://127.0.0.1:1/ready")
                .build();
        DataStreamClient client =
                new DataStreamClient(options, "test-api-key", "https://api.schematichq.com", logger, engine);
        client.handleMessage(ParentCompanyFixtures.creditFlag());
        return client;
    }

    @Test
    void replicatorModePoolsACachedParent() {
        RecordingEngine engine = new RecordingEngine(true);
        try (DataStreamClient client = replicatorClient(engine, mock(SchematicLogger.class))) {
            client.handleMessage(full(child(2)));
            client.handleMessage(full(parent(100)));

            assertTrue(client.checkFlag(FLAG_KEY, CHILD_KEYS, null).getValue());
            assertEquals(PARENT_ID, engine.lastCall().parent.getId());
            assertEquals(102.0, ownBalance(client.getCachedCompany(CHILD_KEYS)));
        }
    }

    @Test
    void replicatorModeKeepsOwnCreditsWithoutACachedParent() {
        RecordingEngine engine = new RecordingEngine(true);
        SchematicLogger logger = mock(SchematicLogger.class);
        try (DataStreamClient client = replicatorClient(engine, logger)) {
            client.handleMessage(full(child(2)));

            assertFalse(client.checkFlag(FLAG_KEY, CHILD_KEYS, null).getValue());
            assertFalse(engine.lastCall().pooled);
            assertEquals(2.0, ownBalance(client.getCachedCompany(CHILD_KEYS)));
            verify(logger).debug(contains("Parent company " + PARENT_ID + " is not cached"));
            verify(logger, never()).warn(contains("Cannot request entity"));
            verify(logger, never()).debug(contains("Cannot request entities"));
            verify(logger, never()).error(anyString());
        }
    }
}
