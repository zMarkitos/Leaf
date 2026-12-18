package org.dreeam.leaf.config.modules.opt;

import org.dreeam.leaf.config.ConfigModule;
import org.dreeam.leaf.config.ConfigCategory;

public class DontSaveEntity extends ConfigModule {

    public String basePath() {
        return ConfigCategory.PERF.basePath() + ".dont-save-entity";
    }

    public static boolean dontSavePrimedTNT = false;
    public static boolean dontSaveFallingBlock = false;
    public static boolean dontSaveSnowballs = true;
    public static boolean dontSaveFireworks = true;

    @Override
    public void onLoaded() {
        dontSavePrimedTNT = globalConfig.getBoolean(basePath() + ".dont-save-primed-tnt", dontSavePrimedTNT,
            globalConfig.pickStringRegionBased("""
                    Disable save primed tnt on chunk unloads.
                    Useful for redstone/technical servers, can prevent machines from being exploded by TNT,
                    when player disconnected caused by Internet issue.""",
                """
                    Disable save primed tnt on chunk unloads.
                    Useful for redstone/technical servers, can prevent machines from being exploded by TNT,
                    when player disconnected caused by Internet issue."""));
        String fallingComment = "Disable saving falling block entities on chunk unloads.";
        dontSaveFallingBlock = globalConfig.getBoolean(basePath() + ".dont-save-falling-block", dontSaveFallingBlock,
            globalConfig.pickStringRegionBased(fallingComment, fallingComment));
        String snowballComment = "Disable saving snowball entities. Patches common snowball lag machines.";
        dontSaveSnowballs = globalConfig.getBoolean(basePath() + ".dont-save-snowballs", dontSaveSnowballs,
            globalConfig.pickStringRegionBased(snowballComment, snowballComment));
        String fireworkComment = "Disable saving firework entities. Patches common firework lag machines.";
        dontSaveFireworks = globalConfig.getBoolean(basePath() + ".dont-save-fireworks", dontSaveFireworks,
            globalConfig.pickStringRegionBased(fireworkComment, fireworkComment));
    }
}
