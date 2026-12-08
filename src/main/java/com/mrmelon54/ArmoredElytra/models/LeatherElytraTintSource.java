package com.mrmelon54.ArmoredElytra.models;

import com.mojang.serialization.MapCodec;
import com.mrmelon54.ArmoredElytra.ChestplateWithElytraItem;
import net.minecraft.client.color.item.ItemTintSource;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.util.ARGB;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

/** Tint source "armored_elytra:leather": the dye colour of the leather chestplate. */
public record LeatherElytraTintSource() implements ItemTintSource {
    public static final MapCodec<LeatherElytraTintSource> MAP_CODEC = MapCodec.unit(new LeatherElytraTintSource());

    @Override
    public int calculate(ItemStack stack, @Nullable ClientLevel level, @Nullable LivingEntity entity) {
        ChestplateWithElytraItem item = ChestplateWithElytraItem.fromItemStack(stack);
        if (item == null) return -1;
        int color = item.getLeatherChestplateColor();
        return color == -1 ? -1 : ARGB.opaque(color);
    }

    @Override
    public MapCodec<LeatherElytraTintSource> type() {
        return MAP_CODEC;
    }
}
