package com.mrmelon54.ArmoredElytra.models;

import com.mojang.serialization.MapCodec;
import com.mrmelon54.ArmoredElytra.ChestplateWithElytraItem;
import com.mrmelon54.ArmoredElytra.InternalArrays;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

/**
 * Range-dispatch property "armored_elytra:type".
 * 0 = not an armored elytra, otherwise 1..6 (netherite, diamond, golden, iron, chainmail, leather).
 */
public record ArmoredElytraTypeProperty() implements RangeSelectItemModelProperty {
    public static final MapCodec<ArmoredElytraTypeProperty> MAP_CODEC = MapCodec.unit(new ArmoredElytraTypeProperty());

    @Override
    public float get(ItemStack stack, @Nullable ClientLevel level, @Nullable ItemOwner owner, int seed) {
        ChestplateWithElytraItem item = ChestplateWithElytraItem.fromItemStack(stack);
        if (item == null) return 0;
        int id = InternalArrays.chestplateToArmoredElytraId(item.getChestplate().getItem());
        return id < 0 ? 0 : id + 1;
    }

    @Override
    public MapCodec<ArmoredElytraTypeProperty> type() {
        return MAP_CODEC;
    }
}
