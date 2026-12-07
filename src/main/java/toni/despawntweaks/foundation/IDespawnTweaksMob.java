package toni.despawntweaks.foundation;

import net.minecraft.world.level.levelgen.structure.Structure;

import java.util.Set;

public interface IDespawnTweaksMob {
    /** The structures of the chunk the mob was spawned in, or null when not known (yet). */
    Set<Structure> despawnTweaker$getSpawnStructures();

    void despawnTweaker$setSpawnStructures(Set<Structure> structures);
}
