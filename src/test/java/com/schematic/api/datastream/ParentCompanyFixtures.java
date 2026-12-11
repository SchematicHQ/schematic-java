package com.schematic.api.datastream;

import static org.junit.jupiter.api.Assertions.fail;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.schematic.api.core.ObjectMappers;
import com.schematic.api.datastream.DataStreamMessages.DataStreamBaseReq;
import com.schematic.api.datastream.DataStreamMessages.DataStreamResp;
import com.schematic.api.datastream.DataStreamMessages.EntityType;
import com.schematic.api.datastream.DataStreamMessages.MessageType;
import com.schematic.api.logger.SchematicLogger;
import com.schematic.api.types.RulesengineCompany;
import java.lang.reflect.Field;
import java.time.Duration;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import java.util.function.Supplier;

final class ParentCompanyFixtures {

    static final ObjectMapper MAPPER = ObjectMappers.JSON_MAPPER;

    static final String CHILD_ID = "comp_child";
    static final String PARENT_ID = "comp_parent";
    static final String OTHER_PARENT_ID = "comp_parent_2";
    static final String CREDIT_ID = "credit-pooled";
    static final String FLAG_KEY = "pooled-credit-flag";
    static final double RATE = 5.0;

    static final Map<String, String> CHILD_KEYS = Collections.singletonMap("company_id", "child");
    static final Map<String, String> PARENT_KEYS = Collections.singletonMap("company_id", "parent");
    static final Map<String, String> PARENT_ID_KEYS = Collections.singletonMap("id", PARENT_ID);
    static final Map<String, String> OTHER_PARENT_ID_KEYS = Collections.singletonMap("id", OTHER_PARENT_ID);

    private ParentCompanyFixtures() {}

    static ObjectNode companyNode(String id, Map<String, String> keys, String parentId, double balance) {
        ObjectNode node = MAPPER.createObjectNode()
                .put("id", id)
                .put("account_id", "acc_1")
                .put("environment_id", "env_1");
        node.set("keys", MAPPER.valueToTree(keys));
        node.putObject("credit_balances").put(CREDIT_ID, balance);
        node.putArray("entitlements")
                .addObject()
                .put("feature_id", "feat_pooled")
                .put("feature_key", FLAG_KEY)
                .put("value_type", "credit")
                .put("credit_id", CREDIT_ID)
                .put("credit_remaining", balance);
        node.putArray("billing_product_ids");
        node.putArray("plan_ids");
        node.putArray("plan_version_ids");
        node.putArray("metrics");
        node.putArray("traits");
        node.putArray("rules");
        if (parentId != null) {
            node.put("parent_id", parentId);
        }
        return node;
    }

    static ObjectNode child(double balance) {
        return companyNode(CHILD_ID, CHILD_KEYS, PARENT_ID, balance);
    }

    static ObjectNode parent(double balance) {
        return companyNode(PARENT_ID, PARENT_KEYS, null, balance);
    }

    static ObjectNode creditFlagNode() {
        ObjectNode condition = MAPPER.createObjectNode()
                .put("id", "cond_credit")
                .put("account_id", "acc_1")
                .put("environment_id", "env_1")
                .put("condition_type", "credit")
                .put("operator", "lt")
                .put("trait_value", "")
                .put("credit_id", CREDIT_ID)
                .put("consumption_rate", RATE);
        condition.putArray("resource_ids");
        ObjectNode rule = MAPPER.createObjectNode()
                .put("id", "rule_credit")
                .put("account_id", "acc_1")
                .put("environment_id", "env_1")
                .put("name", "credit balance")
                .put("rule_type", "standard")
                .put("priority", 1)
                .put("value", true);
        rule.putArray("conditions").add(condition);
        rule.putArray("condition_groups");
        ObjectNode flag = MAPPER.createObjectNode()
                .put("id", "flag_" + FLAG_KEY)
                .put("account_id", "acc_1")
                .put("environment_id", "env_1")
                .put("key", FLAG_KEY)
                .put("default_value", false);
        flag.putArray("rules").add(rule);
        return flag;
    }

    static RulesengineCompany company(JsonNode node) {
        try {
            return MAPPER.treeToValue(node, RulesengineCompany.class);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    static DataStreamResp resp(EntityType entityType, MessageType messageType, String entityId, JsonNode data) {
        ObjectNode node = MAPPER.createObjectNode()
                .put("entity_type", entityType.getValue())
                .put("message_type", messageType.getValue());
        if (entityId != null) {
            node.put("entity_id", entityId);
        }
        node.set("data", data);
        return MAPPER.convertValue(node, DataStreamResp.class);
    }

    static DataStreamResp full(JsonNode company) {
        return resp(EntityType.COMPANY, MessageType.FULL, company.get("id").asText(), company);
    }

    static DataStreamResp partial(String id, JsonNode fields) {
        return resp(EntityType.COMPANY, MessageType.PARTIAL, id, fields);
    }

    static DataStreamResp creditFlag() {
        return resp(EntityType.FLAG, MessageType.FULL, null, creditFlagNode());
    }

    static DataStreamResp companyError(Map<String, String> keys) {
        ObjectNode data = MAPPER.createObjectNode()
                .put("error", "company not found")
                .put("entity_type", EntityType.COMPANY.getValue());
        data.set("keys", MAPPER.valueToTree(keys));
        return resp(EntityType.COMPANY, MessageType.ERROR, null, data);
    }

    static void eventually(Supplier<Boolean> condition) {
        long deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(2);
        while (System.nanoTime() < deadline) {
            if (condition.get()) {
                return;
            }
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        fail("condition not met within 2s");
    }

    static final class Harness implements AutoCloseable {
        final DataStreamClient client;
        final SchematicLogger logger = mock(SchematicLogger.class);
        final BlockingQueue<Map<String, String>> requests = new LinkedBlockingQueue<>();
        final AtomicBoolean connected = new AtomicBoolean(true);
        volatile Function<Map<String, String>, DataStreamResp> answer;
        private final ExecutorService server = Executors.newSingleThreadExecutor();

        Harness(RulesEngine engine) {
            client = new DataStreamClient(
                    DatastreamOptions.builder().cacheTTL(Duration.ofMinutes(5)).build(),
                    "test-api-key",
                    "https://api.schematichq.com",
                    logger,
                    engine);
            DataStreamWebSocketClient ws = mock(DataStreamWebSocketClient.class);
            when(ws.isReady()).thenAnswer(invocation -> connected.get());
            when(ws.sendMessage(any())).thenAnswer(invocation -> {
                DataStreamBaseReq req = invocation.getArgument(0);
                if (EntityType.COMPANY.getValue().equals(req.getData().getEntityType())) {
                    Map<String, String> keys = req.getData().getKeys();
                    requests.add(keys);
                    Function<Map<String, String>, DataStreamResp> respond = answer;
                    if (respond != null) {
                        server.execute(() -> {
                            DataStreamResp resp = respond.apply(keys);
                            if (resp != null) {
                                client.handleMessage(resp);
                            }
                        });
                    }
                }
                return true;
            });
            try {
                Field field = DataStreamClient.class.getDeclaredField("wsClient");
                field.setAccessible(true);
                field.set(client, ws);
            } catch (ReflectiveOperationException e) {
                throw new IllegalStateException(e);
            }
            client.handleMessage(creditFlag());
        }

        void push(DataStreamResp resp) {
            client.handleMessage(resp);
        }

        void awaitRequest(Map<String, String> keys) {
            long deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(2);
            try {
                while (true) {
                    long remaining = deadline - System.nanoTime();
                    Map<String, String> got = remaining > 0 ? requests.poll(remaining, TimeUnit.NANOSECONDS) : null;
                    if (got == null) {
                        fail("no company request with keys " + keys);
                    }
                    if (got.equals(keys)) {
                        return;
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                fail("interrupted");
            }
        }

        int countRequests(Map<String, String> keys, long waitMillis) throws InterruptedException {
            Thread.sleep(waitMillis);
            int count = 0;
            for (Map<String, String> got : requests) {
                if (got.equals(keys)) {
                    count++;
                }
            }
            return count;
        }

        void awaitCached(Map<String, String> keys) {
            eventually(() -> client.getCachedCompanyWithoutParent(keys) != null);
        }

        void pushChildAndParent(double childBalance, double parentBalance) {
            push(full(child(childBalance)));
            awaitRequest(PARENT_ID_KEYS);
            push(full(parent(parentBalance)));
            awaitCached(PARENT_ID_KEYS);
        }

        boolean check() {
            return client.checkFlag(FLAG_KEY, CHILD_KEYS, null).getValue();
        }

        @Override
        public void close() {
            server.shutdownNow();
            client.close();
        }
    }
}
