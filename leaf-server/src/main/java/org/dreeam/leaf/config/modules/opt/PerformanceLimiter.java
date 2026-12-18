package org.dreeam.leaf.config.modules.opt;

import org.dreeam.leaf.config.ConfigCategory;
import org.dreeam.leaf.config.ConfigModule;

/**
 * Global work budgets that keep pathological farms and lag machines from
 * monopolising the main thread when many players are online.
 */
public class PerformanceLimiter extends ConfigModule {

    public String basePath() {
        return ConfigCategory.PERF.basePath() + ".limiter";
    }

    public static int maxItemMergeAttemptsPerTick = 150;

    @Override
    public void onLoaded() {
        globalConfig.addCommentRegionBased(basePath(), """
                Hard limits for expensive per-tick work. These only kick in when the
                workload exceeds the configured budget, so normal gameplay is unaffected.""",
            """
                Hard limits for expensive per-tick work. These only kick in when the
                workload exceeds the configured budget, so normal gameplay is unaffected.""");

        String mergeComment = """
                Maximum number of item entities that may scan for nearby items to merge with
                per tick. 0 or a negative value disables the limit.
                Recommended value: 100-200.""";
        maxItemMergeAttemptsPerTick = globalConfig.getInt(
            basePath() + ".max-item-merge-attempts-per-tick",
            maxItemMergeAttemptsPerTick,
            globalConfig.pickStringRegionBased(mergeComment, mergeComment));
        if (maxItemMergeAttemptsPerTick < 0) {
            maxItemMergeAttemptsPerTick = 0;
        }
    }
}
