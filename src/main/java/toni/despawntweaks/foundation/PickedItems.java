package toni.despawntweaks.foundation;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
//? if >=1.21 {
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;
//?}

/** The mark on an item a mob picked up: custom data from 1.21 on, an NBT key before. */
public final class PickedItems {
    public static final String KEY = "DespawnTweakerPicked";

    private PickedItems() {
    }

    public static void mark(ItemStack stack) {
        if (stack.isEmpty()) return;
        //? if >=1.21 {
        CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> tag.putBoolean(KEY, true));
        //?} else {
        /*stack.getOrCreateTag().putBoolean(KEY, true);
        *///?}
    }

    public static void unmark(ItemStack stack) {
        if (stack.isEmpty()) return;
        //? if >=1.21 {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        if (data == null) return;
        CompoundTag tag = data.copyTag();
        if (!tag.contains(KEY)) return;
        tag.remove(KEY);
        if (tag.isEmpty()) stack.remove(DataComponents.CUSTOM_DATA);
        else stack.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));
        //?} else {
        /*CompoundTag tag = stack.getTag();
        if (tag == null || !tag.contains(KEY)) return;
        stack.removeTagKey(KEY);
        *///?}
    }

    /** Curse of Vanishing: never dropped. */
    public static boolean vanishes(ItemStack stack) {
        //? if >=1.21 {
        return EnchantmentHelper.has(stack, EnchantmentEffectComponents.PREVENT_EQUIPMENT_DROP);
        //?} else {
        /*return EnchantmentHelper.hasVanishingCurse(stack);
        *///?}
    }
}
