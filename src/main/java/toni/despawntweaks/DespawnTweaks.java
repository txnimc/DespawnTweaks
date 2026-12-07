package toni.despawntweaks;

import toni.despawntweaks.foundation.config.AllConfigs;
import toni.despawntweaks.platform.Platform;
import toni.despawntweaks.playtest.PlaytestBoot;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Common entry point. Every loader's entry class (platform/<loader>) calls {@link #init} first, on the client and on
 * a dedicated server. Keep loader-specific code out of here: ask {@link Platform#get()} for what differs.
 */
public final class DespawnTweaks {
    public static final String MOD_ID = "despawntweaks";
    public static final String NAME = "Despawn Tweaks";
    public static final Logger LOG = LoggerFactory.getLogger(NAME);

    private DespawnTweaks() {
    }

    public static void init(Platform platform) {
        Platform.set(platform);
        AllConfigs.register();
        PlaytestBoot.init();
        LOG.info("{} loaded on {}", NAME, platform.loader());
    }
}
