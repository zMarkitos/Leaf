package org.dreeam.leaf.config.modules.async;

import org.dreeam.leaf.config.ConfigModule;
import org.dreeam.leaf.config.ConfigCategory;

public class AsyncPlayerDataSave extends ConfigModule {

    public String basePath() {
        return ConfigCategory.ASYNC.basePath() + ".async-playerdata-save";
    }

    public static boolean enabled = true;
    public static int threads = 2;

    @Override
    public void onLoaded() {
        String comment = "Make PlayerData saving asynchronously.";
        globalConfig.addCommentRegionBased(basePath(), comment, comment);
        String threadsComment = """
                Number of worker threads used to write player data and level.dat.
                Per-player writes are still serialized, so different players can be saved concurrently.
                0 = auto (available processors / 4, clamped to 1-4).""";
        globalConfig.addCommentRegionBased(basePath() + ".threads", threadsComment, threadsComment);

        enabled = globalConfig.getBoolean(basePath() + ".enabled", enabled);
        threads = globalConfig.getInt(basePath() + ".threads", threads);
        if (threads <= 0) {
            threads = Math.max(1, Math.min(4, Runtime.getRuntime().availableProcessors() / 4));
        }
        threads = Math.max(1, Math.min(16, threads));

        if (enabled) {
            org.dreeam.leaf.async.AsyncPlayerDataSaving.init();
            org.dreeam.leaf.config.LeafConfig.LOGGER.info("Using {} threads for Async Player Data Saving", threads);
        }
    }
}
