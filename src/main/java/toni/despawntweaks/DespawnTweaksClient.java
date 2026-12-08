package toni.despawntweaks;

import toni.despawntweaks.platform.Platform;

/** Client-only setup, called by each loader's client entry after {@link DespawnTweaks#init}. Never runs on a dedicated server. */
public final class DespawnTweaksClient {
    private DespawnTweaksClient() {
    }

    public static void init() {
        DespawnTweaks.LOG.info("{} client ready", DespawnTweaks.NAME);
    }
}
