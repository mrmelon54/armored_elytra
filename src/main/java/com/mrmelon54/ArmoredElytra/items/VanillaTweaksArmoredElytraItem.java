package com.mrmelon54.ArmoredElytra.items;

import com.mrmelon54.ArmoredElytra.ChestplateWithElytraItem;
import com.mrmelon54.ArmoredElytra.StackData;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;

public record VanillaTweaksArmoredElytraItem(ItemStack stack) implements ChestplateWithElytraItem {
    private static final String ARM_ELY_DATA = "armElyData";

    public ItemStack getElytra() {
        CompoundTag data = StackData.customDataCompound(stack, ARM_ELY_DATA);
        return data == null ? null : StackData.parseItem(data.getCompoundOrEmpty("elytra"));
    }

    public ItemStack getChestplate() {
        CompoundTag data = StackData.customDataCompound(stack, ARM_ELY_DATA);
        return data == null ? null : StackData.parseItem(data.getCompoundOrEmpty("chestplate"));
    }
}
