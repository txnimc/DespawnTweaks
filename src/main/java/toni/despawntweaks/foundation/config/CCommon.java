package toni.despawntweaks.foundation.config;

import toni.lib.config.ConfigBase;

import java.util.ArrayList;

public class CCommon extends ConfigBase {

    public final ConfigBool ALLOW_MOBS_SPAWNED_BY_SPAWNERS_TO_DESPAWN = b(true, "allowMobsSpawnedBySpawnersToDespawn", "Turn this off to disable the despawn of mobs spawned by spawners");
    public final ConfigBool ENABLE_LET_ME_DESPAWN_OPTIMIZATION = b(true, "enableLetMeDespawnOptimization", "Turn this off to disable the despawn optimizations.");
    public final ConfigBool ALLOW_EQUIPMENT_DROPS = b(true, "allowEquipmentDrops", "Turn this off to disable the equipments drop on mobs despawn");

    public final ConfigStringList STRUCTURES_MODS = list(new ArrayList<>(), "StructuresMods", "If you add modIDs to this list, only mobs in the structures of the mods will be affected by DespawnTweaker.");
    public final ConfigStringList STRUCTURES = list(new ArrayList<>(), "Structures", "If you add structures registry names to list, only mobs in the structures will be affected by DespawnTweaker.");

    @Override
    public String getName() {
        return "common";
    }
}
