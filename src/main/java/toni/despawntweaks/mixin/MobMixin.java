package toni.despawntweaks.mixin;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.structure.Structure;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import toni.despawntweaks.foundation.DespawnRules;
import toni.despawntweaks.foundation.IDespawnTweaksMob;
import toni.despawntweaks.foundation.PickedItems;
import toni.despawntweaks.foundation.config.AllConfigs;

import java.util.Set;

@Mixin(Mob.class)
public abstract class MobMixin extends LivingEntity implements IDespawnTweaksMob {
    @Shadow private boolean persistenceRequired;

    @Unique private static final EquipmentSlot[] despawntweaks$SLOTS = EquipmentSlot.values();
    @Unique private Set<Structure> despawntweaks$spawnStructures = null;

    protected MobMixin(EntityType<? extends LivingEntity> type, Level level) {
        super(type, level);
    }

    /** A mob that picked something up is persistent in vanilla: let it despawn, and drop the item when it does. */
    @Inject(method = "setItemSlotAndDropWhenKilled", at = @At("TAIL"))
    private void despawntweaks$onPickUp(EquipmentSlot slot, ItemStack picked, CallbackInfo ci) {
        if (!AllConfigs.common().ENABLE_LET_ME_DESPAWN_OPTIMIZATION.get()) return;
        PickedItems.mark(this.getItemBySlot(slot));
        this.addTag(DespawnRules.PICKED_TAG);
        this.persistenceRequired = this.hasCustomName();
    }

    //? if >=26.3 {
    /** From 26.3 on the mob is made persistent after the item is set, in equipItemIfPossible. */
    @Inject(method = "equipItemIfPossible", at = @At(value = "FIELD", target = "Lnet/minecraft/world/entity/Mob;persistenceRequired:Z", opcode = Opcodes.PUTFIELD, shift = At.Shift.AFTER))
    private void despawntweaks$afterPickUp(CallbackInfoReturnable<ItemStack> cir) {
        if (!AllConfigs.common().ENABLE_LET_ME_DESPAWN_OPTIMIZATION.get()) return;
        this.persistenceRequired = this.hasCustomName();
    }
    //?}

    @Inject(method = "checkDespawn", at = @At("HEAD"), cancellable = true)
    private void despawntweaks$onCheckDespawn(CallbackInfo ci) {
        if (!DespawnRules.mayDespawn((Mob) (Object) this)) {
            this.setNoActionTime(0);
            ci.cancel();
        }
    }

    @Inject(method = "checkDespawn", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Mob;discard()V", shift = At.Shift.AFTER))
    private void despawntweaks$onDespawn(CallbackInfo ci) {
        if (!AllConfigs.common().ENABLE_LET_ME_DESPAWN_OPTIMIZATION.get()) return;
        if (!AllConfigs.common().ALLOW_EQUIPMENT_DROPS.get()) return;
        if (!this.entityTags().contains(DespawnRules.PICKED_TAG)) return;
        if (!(this.level() instanceof ServerLevel serverLevel)) return;
        for (EquipmentSlot slot : despawntweaks$SLOTS) {
            ItemStack stack = this.getItemBySlot(slot);
            if (stack.isEmpty() || PickedItems.vanishes(stack)) continue;
            PickedItems.unmark(stack);
            //? if >=26.1 {
            this.spawnAtLocation(serverLevel, stack);
            //?} else {
            /*this.spawnAtLocation(stack);
            *///?}
            this.setItemSlot(slot, ItemStack.EMPTY);
        }
    }

    /** The mark must not stay on what the mob drops when it dies. */
    @Inject(method = {"dropFromLootTable", "dropCustomDeathLoot"}, at = @At("HEAD"))
    private void despawntweaks$onDeathLoot(CallbackInfo ci) {
        if (!this.entityTags().contains(DespawnRules.PICKED_TAG)) return;
        for (EquipmentSlot slot : despawntweaks$SLOTS) PickedItems.unmark(this.getItemBySlot(slot));
    }

    @Override
    public Set<Structure> despawnTweaker$getSpawnStructures() {
        return this.despawntweaks$spawnStructures;
    }

    @Override
    public void despawnTweaker$setSpawnStructures(Set<Structure> structures) {
        this.despawntweaks$spawnStructures = structures;
    }
}
