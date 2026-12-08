package com.mrmelon54.ArmoredElytra.items;

import com.mrmelon54.ArmoredElytra.ChestplateWithElytraItem;
import com.mrmelon54.ArmoredElytra.StackData;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.DyedItemColor;

public record VoodooTweaksPlatedElytraItem(ItemStack stack) implements ChestplateWithElytraItem {
    public ItemStack getElytra() {
        return stack.is(Items.ELYTRA) ? stack : null;
    }

    public ItemStack getChestplate() {
        if (!StackData.hasCustomDataKey(stack, "Plate")) return null;
        CompoundTag root = StackData.customData(stack);
        if (root == null) return null;

        Item chestplateType = switch (root.getStringOr("Plate", "")) {
            case "netherite" -> Items.NETHERITE_CHESTPLATE;
            case "diamond" -> Items.DIAMOND_CHESTPLATE;
            case "golden" -> Items.GOLDEN_CHESTPLATE;
            case "iron" -> Items.IRON_CHESTPLATE;
            case "chainmail" -> Items.CHAINMAIL_CHESTPLATE;
            case "leather" -> Items.LEATHER_CHESTPLATE;
            default -> null;
        };
        if (chestplateType == null) return null;

        CompoundTag original = root.getCompoundOrEmpty("OriginalChestplate");
        if (!original.isEmpty()) {
            // Newer versions of the datapack may store the full item stack
            ItemStack parsed = StackData.parseItem(original);
            if (parsed != null && parsed.is(chestplateType)) return parsed;

            // Older style data: display.color
            if (chestplateType == Items.LEATHER_CHESTPLATE) {
                int color = original.getCompoundOrEmpty("display").getIntOr("color", -1);
                if (color >= 0) {
                    ItemStack leather = new ItemStack(chestplateType);
                    leather.set(DataComponents.DYED_COLOR, new DyedItemColor(color));
                    return leather;
                }
            }
        }
        return new ItemStack(chestplateType);
    }
}
