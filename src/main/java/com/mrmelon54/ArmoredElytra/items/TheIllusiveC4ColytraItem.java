package com.mrmelon54.ArmoredElytra.items;

import com.mrmelon54.ArmoredElytra.ChestplateWithElytraItem;
import com.mrmelon54.ArmoredElytra.StackData;
import net.minecraft.world.item.ItemStack;

public record TheIllusiveC4ColytraItem(ItemStack stack) implements ChestplateWithElytraItem {
    private static final String COLYTRA_TAG = "colytra:ElytraUpgrade";

    public ItemStack getElytra() {
        return StackData.parseItem(StackData.customDataCompound(stack, COLYTRA_TAG));
    }

    public ItemStack getChestplate() {
        return stack;
    }
}
