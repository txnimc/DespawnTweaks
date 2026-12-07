package toni.despawntweaks;

import toni.despawntweaks.platform.Platform;
import toni.despawntweaks.playtest.PlaytestChecks;

/** Client-only setup, called by each loader's client entry after {@link DespawnTweaks#init}. Never runs on a dedicated server. */
public final class DespawnTweaksClient {
    private DespawnTweaksClient() {
    }

    public static void init() {
        // Checks a playtest script can run with `java <name>` (dev/playtest/README.md). Registering is free; they only
        // run during a playtest. Add one for each feature you want checked from inside the game.
        PlaytestChecks.register("mod_loaded", () -> PlaytestChecks.result(Platform.get() != null,
            "platform " + (Platform.get() == null ? "missing" : Platform.get().loader())));
        DespawnTweaks.LOG.info("{} client ready", DespawnTweaks.NAME);
    }
}
