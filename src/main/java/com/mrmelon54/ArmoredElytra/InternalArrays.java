package com.mrmelon54.ArmoredElytra;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

import java.util.List;

public class InternalArrays {
    // Order matters: index + 1 is the threshold used in assets/minecraft/items/elytra.json
    public static final List<Item> CHESTPLATES = List.of(
            Items.NETHERITE_CHESTPLATE,
            Items.DIAMOND_CHESTPLATE,
            Items.GOLDEN_CHESTPLATE,
            Items.IRON_CHESTPLATE,
            Items.CHAINMAIL_CHESTPLATE,
            Items.LEATHER_CHESTPLATE
    );

    public static int chestplateToArmoredElytraId(Item chestplate) {
        return CHESTPLATES.indexOf(chestplate);
    }

    public static boolean isItemChestplate(Item chestplate) {
        return CHESTPLATES.contains(chestplate);
    }
}
