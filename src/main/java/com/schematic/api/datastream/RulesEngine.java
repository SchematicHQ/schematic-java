package com.schematic.api.datastream;

import com.schematic.api.types.RulesengineCheckFlagResult;
import com.schematic.api.types.RulesengineCompany;
import com.schematic.api.types.RulesengineFlag;
import com.schematic.api.types.RulesengineUser;

/**
 * Interface for local flag evaluation using a rules engine.
 *
 * <p>The WASM-based implementation evaluates flag rules locally using cached
 * flag definitions, company data, and user data from the DataStream.
 */
public interface RulesEngine {

    /**
     * Returns whether the rules engine has been initialized and is ready to evaluate flags.
     */
    boolean isInitialized();

    /**
     * Returns the version key of the rules engine, used for cache invalidation.
     * Returns null if the engine is not initialized or the version cannot be read.
     */
    String getVersionKey();

    /**
     * Evaluates a flag against the provided company and user context.
     *
     * @param flag the flag definition from the datastream cache
     * @param company the company data (may be null)
     * @param user the user data (may be null)
     * @return the evaluation result
     * @throws Exception if evaluation fails
     */
    RulesengineCheckFlagResult checkFlag(RulesengineFlag flag, RulesengineCompany company, RulesengineUser user)
            throws Exception;

    /**
     * Evaluates a flag with a preflight: what the call being gated is about to cost, before it has
     * been recorded. An engine that cannot answer a preflight evaluates without one, which is the
     * same verdict every caller got before preflights existed.
     *
     * @param options the preflight, or null for none
     */
    default RulesengineCheckFlagResult checkFlag(
            RulesengineFlag flag, RulesengineCompany company, RulesengineUser user, CheckFlagOptions options)
            throws Exception {
        return checkFlag(flag, company, user);
    }

    /**
     * Whether the engine can pool a parent company's credits into its child, through
     * {@link #checkFlag(RulesengineFlag, RulesengineCompany, RulesengineUser, CheckFlagOptions,
     * RulesengineCompany)} and {@link #mergeParent}.
     */
    default boolean canMergeParent() {
        return false;
    }

    /**
     * Evaluates a flag for a child company with its parent's credits pooled in. The child is not
     * changed. A null parent evaluates the company on its own.
     *
     * @param parent the company's parent, or null for none
     * @throws UnsupportedOperationException if a parent is given and the engine cannot pool it
     */
    default RulesengineCheckFlagResult checkFlag(
            RulesengineFlag flag,
            RulesengineCompany company,
            RulesengineUser user,
            CheckFlagOptions options,
            RulesengineCompany parent)
            throws Exception {
        if (parent != null) {
            throw new UnsupportedOperationException("This rules engine cannot pool parent company credits");
        }
        return options == null ? checkFlag(flag, company, user) : checkFlag(flag, company, user, options);
    }

    /**
     * Returns a copy of the child with its parent's credits pooled in and no parent id, so
     * merging it again changes nothing.
     *
     * @throws UnsupportedOperationException if the engine cannot pool a parent
     */
    default RulesengineCompany mergeParent(RulesengineCompany company, RulesengineCompany parent) throws Exception {
        throw new UnsupportedOperationException("This rules engine cannot pool parent company credits");
    }
}
