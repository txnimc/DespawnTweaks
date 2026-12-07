package toni.despawntweaks.foundation.config;

import toni.despawntweaks.DespawnTweaks;
import toni.lib.config.ConfigBase;
import toni.lib.config.ConfigType;

/** config/despawntweaks-common.toml, read and written by TxniLib's ConfigBase. */
public class AllConfigs {
    private static CCommon common;

    public static CCommon common() {
        return common;
    }

    public static void register() {
        if (common == null) common = ConfigBase.register(DespawnTweaks.MOD_ID, ConfigType.COMMON, CCommon::new);
    }
}
