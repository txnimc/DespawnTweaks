package toni.despawntweaks.mixin;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BaseSpawner;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import toni.despawntweaks.foundation.DespawnRules;

@Mixin(BaseSpawner.class)
public abstract class BaseSpawnerMixin {
    @ModifyArg(method = "serverTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerLevel;tryAddFreshEntityWithPassengers(Lnet/minecraft/world/entity/Entity;)Z"))
    private Entity despawntweaks$onSpawnerSpawn(Entity entity) {
        DespawnRules.onSpawnerSpawn(entity);
        return entity;
    }
}
