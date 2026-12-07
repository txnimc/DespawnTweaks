package toni.despawntweaks.foundation;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.structure.Structure;
import toni.despawntweaks.DespawnTweaks;
import toni.despawntweaks.foundation.config.AllConfigs;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Which mobs are kept from despawning: the ones a spawner made, when the config says so. */
public final class DespawnRules {
    public static final String NO_DESPAWN_TAG = DespawnTweaks.MOD_ID + ".shouldNotDespawn";
    public static final String PICKED_TAG = "despawnTweaker.pickedItems";

    private static List<? extends String> modsSource, structuresSource;
    private static Set<String> mods = Set.of(), structures = Set.of();

    private DespawnRules() {
    }

    /** Called for every entity a spawner block adds to the world. */
    public static void onSpawnerSpawn(Entity entity) {
        if (!(entity instanceof Mob mob)) return;
        if (AllConfigs.common().ALLOW_MOBS_SPAWNED_BY_SPAWNERS_TO_DESPAWN.get()) return;
        if (mob.level().isClientSide()) return;
        ((IDespawnTweaksMob) mob).despawnTweaker$setSpawnStructures(structuresAt(mob));
        mob.addTag(NO_DESPAWN_TAG);
    }

    /** False: the mob stays, whatever vanilla would do. */
    public static boolean mayDespawn(Mob mob) {
        Level level = mob.level();
        if (level.isClientSide() || !mob.entityTags().contains(NO_DESPAWN_TAG)) return true;
        if (!level.hasChunk(mob.blockPosition().getX() >> 4, mob.blockPosition().getZ() >> 4)) return true;

        refresh();
        if (mods.isEmpty() && structures.isEmpty()) return false;

        IDespawnTweaksMob tweaked = (IDespawnTweaksMob) mob;
        Set<Structure> spawnStructures = tweaked.despawnTweaker$getSpawnStructures();
        if (spawnStructures == null) {
            // not saved with the mob: after a reload, the structures of where it is now
            spawnStructures = structuresAt(mob);
            tweaked.despawnTweaker$setSpawnStructures(spawnStructures);
        }
        //? if >=26.1 {
        var registry = level.registryAccess().lookupOrThrow(Registries.STRUCTURE);
        //?} else {
        /*var registry = level.registryAccess().registryOrThrow(Registries.STRUCTURE);
        *///?}
        for (Structure structure : spawnStructures) {
            var name = registry.getKey(structure);
            if (name == null) continue;
            if (mods.contains(name.getNamespace()) || structures.contains(name.toString())) return false;
        }
        return true;
    }

    private static Set<Structure> structuresAt(Mob mob) {
        return new HashSet<>(mob.level().getChunkAt(mob.blockPosition()).getAllReferences().keySet());
    }

    private static void refresh() {
        List<? extends String> modList = AllConfigs.common().STRUCTURES_MODS.get();
        List<? extends String> structureList = AllConfigs.common().STRUCTURES.get();
        if (modList != modsSource) {
            modsSource = modList;
            mods = new HashSet<>(modList);
        }
        if (structureList != structuresSource) {
            structuresSource = structureList;
            structures = new HashSet<>(structureList);
        }
    }
}
