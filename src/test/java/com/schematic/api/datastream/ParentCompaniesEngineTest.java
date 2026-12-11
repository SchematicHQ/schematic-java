package com.schematic.api.datastream;

import static com.schematic.api.datastream.ParentCompanyFixtures.CHILD_KEYS;
import static com.schematic.api.datastream.ParentCompanyFixtures.CREDIT_ID;
import static com.schematic.api.datastream.ParentCompanyFixtures.FLAG_KEY;
import static com.schematic.api.datastream.ParentCompanyFixtures.MAPPER;
import static com.schematic.api.datastream.ParentCompanyFixtures.PARENT_ID;
import static com.schematic.api.datastream.ParentCompanyFixtures.child;
import static com.schematic.api.datastream.ParentCompanyFixtures.company;
import static com.schematic.api.datastream.ParentCompanyFixtures.companyNode;
import static com.schematic.api.datastream.ParentCompanyFixtures.creditFlagNode;
import static com.schematic.api.datastream.ParentCompanyFixtures.eventually;
import static com.schematic.api.datastream.ParentCompanyFixtures.full;
import static com.schematic.api.datastream.ParentCompanyFixtures.parent;
import static com.schematic.api.datastream.ParentCompanyFixtures.partial;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeFalse;
import static org.junit.jupiter.api.Assumptions.assumeTrue;
import static org.mockito.Mockito.mock;

import com.fasterxml.jackson.databind.node.ObjectNode;
import com.schematic.api.datastream.ParentCompanyFixtures.Harness;
import com.schematic.api.logger.SchematicLogger;
import com.schematic.api.types.RulesengineCompany;
import com.schematic.api.types.RulesengineFlag;
import java.util.Collections;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class ParentCompaniesEngineTest {

    private static WasmRulesEngine engine;

    @BeforeAll
    static void loadEngine() {
        engine = new WasmRulesEngine(mock(SchematicLogger.class));
        engine.initialize();
    }

    private static void assumeEngineMergesParents() {
        assumeTrue(engine.canMergeParent(), "the bundled rules engine does not export mergeParentCombined");
    }

    private static RulesengineFlag creditFlag() throws Exception {
        return MAPPER.treeToValue(creditFlagNode(), RulesengineFlag.class);
    }

    private static double balance(RulesengineCompany company) {
        return company.getCreditBalances().get(CREDIT_ID);
    }

    private static double remaining(RulesengineCompany company) {
        return company.getEntitlements().get().get(0).getCreditRemaining().get();
    }

    @Test
    void engineWithoutTheExportRefusesAParent() throws Exception {
        assumeFalse(engine.canMergeParent(), "the bundled rules engine exports mergeParentCombined");
        RulesengineCompany child = company(child(2));
        RulesengineCompany parent = company(parent(100));

        assertThrows(
                UnsupportedOperationException.class, () -> engine.checkFlag(creditFlag(), child, null, null, parent));
        assertThrows(UnsupportedOperationException.class, () -> engine.mergeParent(child, parent));
        assertFalse(engine.checkFlag(creditFlag(), child, null).getValue());
    }

    @Test
    void pooledCheckPassesWhereTheChildAloneFails() throws Exception {
        assumeEngineMergesParents();
        RulesengineCompany child = company(child(2));
        RulesengineCompany parent = company(parent(100));

        assertFalse(engine.checkFlag(creditFlag(), child, null).getValue());
        assertTrue(engine.checkFlag(creditFlag(), child, null, null, parent).getValue());
    }

    @Test
    void parentThatIsNotTheChildsParentFailsTheCheck() throws Exception {
        assumeEngineMergesParents();
        RulesengineCompany child = company(child(2));
        RulesengineCompany stranger =
                company(companyNode("comp_stranger", Collections.singletonMap("company_id", "stranger"), null, 100));

        assertThrows(Exception.class, () -> engine.checkFlag(creditFlag(), child, null, null, stranger));
        assertThrows(Exception.class, () -> engine.mergeParent(child, stranger));
    }

    @Test
    void mergedCompanyIsPooledAndMergingItAgainChangesNothing() throws Exception {
        assumeEngineMergesParents();
        RulesengineCompany child = company(child(2));
        RulesengineCompany parent = company(parent(100));

        RulesengineCompany merged = engine.mergeParent(child, parent);
        RulesengineCompany again = engine.mergeParent(merged, parent);

        assertEquals(102.0, balance(merged));
        assertEquals(102.0, remaining(merged));
        assertEquals(CHILD_KEYS, merged.getKeys());
        assertNull(DataStreamClient.parentId(merged));
        assertEquals(merged, again);
        assertEquals(2.0, balance(child));
        assertEquals(PARENT_ID, DataStreamClient.parentId(child));
        assertTrue(engine.checkFlag(creditFlag(), merged, null).getValue());
    }

    @Test
    void parentHoldingOnlyPacksPools() throws Exception {
        assumeEngineMergesParents();
        ObjectNode parentNode = parent(100);
        parentNode
                .putObject("subscription")
                .put("id", "sub_parent")
                .put("period_start", "2026-12-01T00:00:00Z")
                .put("period_end", "2027-01-01T00:00:00Z");
        try (Harness h = new Harness(engine)) {
            h.push(full(child(2)));
            h.awaitRequest(ParentCompanyFixtures.PARENT_ID_KEYS);
            h.push(full(parentNode));
            h.awaitCached(ParentCompanyFixtures.PARENT_ID_KEYS);

            assertTrue(h.check());
        }
    }

    @Test
    void cachedChildKeepsItsOwnCreditsAfterAPooledCheck() throws Exception {
        assumeEngineMergesParents();
        try (Harness h = new Harness(engine)) {
            h.pushChildAndParent(2, 100);

            assertTrue(h.check());

            RulesengineCompany pooled = h.client.getCompany(CHILD_KEYS);
            assertEquals(102.0, balance(pooled));
            assertEquals(102.0, remaining(pooled));
            RulesengineCompany stored = h.client.getCachedCompanyWithoutParent(CHILD_KEYS);
            assertEquals(2.0, balance(stored));
            assertEquals(2.0, remaining(stored));
        }
    }

    @Test
    void parentUpdateChangesTheNextCheck() throws Exception {
        assumeEngineMergesParents();
        try (Harness h = new Harness(engine)) {
            h.pushChildAndParent(2, 100);
            assertTrue(h.check());

            ObjectNode update = MAPPER.createObjectNode();
            update.putObject("credit_balances").put(CREDIT_ID, 1);
            h.push(partial(PARENT_ID, update));

            eventually(() -> !h.check());
            assertEquals(3.0, balance(h.client.getCompany(CHILD_KEYS)));
        }
    }

    @Test
    void replicatorModePoolsACachedParent() throws Exception {
        assumeEngineMergesParents();
        DatastreamOptions options = DatastreamOptions.builder()
                .withReplicatorMode("http://127.0.0.1:1/ready")
                .build();
        try (DataStreamClient client = new DataStreamClient(
                options, "test-api-key", "https://api.schematichq.com", mock(SchematicLogger.class), engine)) {
            client.handleMessage(ParentCompanyFixtures.creditFlag());
            client.handleMessage(full(child(2)));
            client.handleMessage(full(parent(100)));

            assertTrue(client.checkFlag(FLAG_KEY, CHILD_KEYS, null).getValue());
            assertEquals(102.0, balance(client.getCachedCompany(CHILD_KEYS)));
        }
    }
}
