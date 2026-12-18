package dev.hariporter.smoothcreeper;

import net.minecraft.core.RegistryAccess;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.neoforged.fml.common.Mod;

@Mod(SmoothCreeper.ID)
public final class SmoothCreeper {
    public static final String ID="smoothcreeper";
    public static ItemStack nativeLootTool(RegistryAccess registries) {
        // Private ephemeral loot context only. Do not keep a world's registry globally
        // or share a mutable ItemStack between worlds, engines or other loot callbacks.
        var stack=Items.DIAMOND_PICKAXE.getDefaultInstance();
        var e=new ItemEnchantments.Mutable(ItemEnchantments.EMPTY);
        e.set(registries.lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.SILK_TOUCH),1);
        stack.set(DataComponents.ENCHANTMENTS,e.toImmutable());
        return stack;
    }
}
