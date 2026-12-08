package com.mrmelon54.ArmoredElytra.items;

import com.mrmelon54.ArmoredElytra.ArmoredElytra;
import com.mrmelon54.ArmoredElytra.ChestplateWithElytraItem;
import com.mrmelon54.ArmoredElytra.StackData;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.DyedItemColor;

public record Pim16aap2SpigotArmoredElytraItem(ItemStack stack) implements ChestplateWithElytraItem {
    public ItemStack getElytra() {
        return stack;
    }

    public ItemStack getChestplate() {
        // Paper stores the Bukkit persistent data container inside minecraft:custom_data
        CompoundTag pbv = StackData.customDataCompound(stack, "PublicBukkitValues");
        if (pbv == null) return null;

        Item chestplateType;
        int color = ArmoredElytra.DEFAULT_LEATHER_COLOR;
        switch (pbv.getIntOr("armoredelytra:armor_tier_level", 0)) {
            case 1 -> {
                chestplateType = Items.LEATHER_CHESTPLATE;
                color = pbv.getIntOr("armoredelytra:armored_elytra_color", color);
            }
            case 2 -> chestplateType = Items.GOLDEN_CHESTPLATE;
            case 3 -> chestplateType = Items.CHAINMAIL_CHESTPLATE;
            case 4 -> chestplateType = Items.IRON_CHESTPLATE;
            case 5 -> chestplateType = Items.DIAMOND_CHESTPLATE;
            case 6 -> chestplateType = Items.NETHERITE_CHESTPLATE;
            default -> {
                return null;
            }
        }
        ItemStack chestplateStack = new ItemStack(chestplateType);
        if (chestplateType == Items.LEATHER_CHESTPLATE)
            chestplateStack.set(DataComponents.DYED_COLOR, new DyedItemColor(color));
        return chestplateStack;
    }
}
