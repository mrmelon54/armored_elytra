package com.mrmelon54.ArmoredElytra.items;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mrmelon54.ArmoredElytra.ArmoredElytra;
import com.mrmelon54.ArmoredElytra.ChestplateWithElytraItem;
import com.mrmelon54.ArmoredElytra.StackData;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.DyedItemColor;

public record ValorlessHavenElytraItem(ItemStack stack) implements ChestplateWithElytraItem {
    public ItemStack getElytra() {
        return stack;
    }

    public ItemStack getChestplate() {
        if (!StackData.hasCustomDataKey(stack, "elytra-chestplate-type")) return null;
        CompoundTag root = StackData.customData(stack);
        if (root == null) return null;

        Item chestplateType = switch (root.getStringOr("elytra-chestplate-type", "")) {
            case "LEATHER_CHESTPLATE" -> Items.LEATHER_CHESTPLATE;
            case "CHAINMAIL_CHESTPLATE" -> Items.CHAINMAIL_CHESTPLATE;
            case "IRON_CHESTPLATE" -> Items.IRON_CHESTPLATE;
            case "GOLDEN_CHESTPLATE" -> Items.GOLDEN_CHESTPLATE;
            case "DIAMOND_CHESTPLATE" -> Items.DIAMOND_CHESTPLATE;
            case "NETHERITE_CHESTPLATE" -> Items.NETHERITE_CHESTPLATE;
            default -> null;
        };
        if (chestplateType == null) return null;

        ItemStack chestplate = new ItemStack(chestplateType);
        if (chestplateType == Items.LEATHER_CHESTPLATE)
            applyLeatherColor(chestplate, root.getStringOr("elytra-chestplate-meta", ""));
        return chestplate;
    }

    private static void applyLeatherColor(ItemStack chestplate, String metaJson) {
        try {
            JsonElement parsed = JsonParser.parseString(metaJson);
            if (!parsed.isJsonObject()) return;
            JsonObject meta = parsed.getAsJsonObject();
            if (!meta.has("color")) return;
            JsonObject c = meta.getAsJsonObject("color");
            int color = (c.get("RED").getAsInt() << 16) | (c.get("GREEN").getAsInt() << 8) | c.get("BLUE").getAsInt();
            // Only store the colour when it isn't the default leather colour
            if (color != ArmoredElytra.DEFAULT_LEATHER_COLOR)
                chestplate.set(DataComponents.DYED_COLOR, new DyedItemColor(color));
        } catch (RuntimeException ignored) {
            // malformed metadata: fall back to the default leather colour
        }
    }
}
