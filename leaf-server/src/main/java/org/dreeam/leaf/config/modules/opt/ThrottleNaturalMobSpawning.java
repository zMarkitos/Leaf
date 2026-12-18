package org.dreeam.leaf.config.modules.opt;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.NaturalSpawner;
import org.dreeam.leaf.config.ConfigModule;
import org.dreeam.leaf.config.ConfigCategory;

public class ThrottleNaturalMobSpawning extends ConfigModule {
    public String basePath() {
        return ConfigCategory.PERF.basePath() + ".throttle-mob-spawning";
    }

    public static boolean enabled = true;
    public static long[] failedAttempts;
    public static int[] spawnChance;

    @Override
    public void onLoaded() {
        String comment = """
            Skip mob spawning for chunks with repeated failures at least `min-failed`.
            Valid range for `spawn-chance` is 0.0 to 100.0.
            Failure counter does not increment when reach spawn limits.""";
        globalConfig.addCommentRegionBased(basePath(), comment, comment);
        String enabledComment = """
            Skip a portion of natural mob spawning attempts for chunks that repeatedly fail to spawn.
            Recommended for busy servers with many players.""";
        enabled = globalConfig.getBoolean(basePath() + ".enabled", enabled,
            globalConfig.pickStringRegionBased(enabledComment, enabledComment));
        MobCategory[] categories = NaturalSpawner.SPAWNING_CATEGORIES;
        failedAttempts = new long[categories.length];
        spawnChance = new int[categories.length];
        for (int i = 0; i < categories.length; i++) {
            String category = basePath() + "." + categories[i].getSerializedName();
            long attempts = globalConfig.getLong(category + ".min-failed", 8);
            double chance = globalConfig.getDouble(category + ".spawn-chance", 25.0);

            failedAttempts[i] = Math.max(-1, attempts);
            chance = Math.clamp(chance, 0.0, 100.0) / 100.0;
            spawnChance[i] = Math.toIntExact(Math.round((chance * Integer.MAX_VALUE)));
        }
    }
}
