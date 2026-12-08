package com.mrmelon54.ArmoredElytra.items;

import com.mrmelon54.ArmoredElytra.ChestplateWithElytraItem;
import com.mrmelon54.ArmoredElytra.StackData;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtAccounter;
import net.minecraft.nbt.NbtIo;
import net.minecraft.world.item.ItemStack;

import java.io.ByteArrayInputStream;
import java.io.IOException;

public record TeaksTweaksArmoredElytraItem(ItemStack stack) implements ChestplateWithElytraItem {
    @Override
    public ItemStack getElytra() {
        return stack;
    }

    @Override
    public ItemStack getChestplate() {
        CompoundTag pbv = StackData.customDataCompound(stack, "PublicBukkitValues");
        if (pbv == null) return null;
        if (pbv.getString("teakstweaks:armored_elytra").isEmpty()) return null;

        byte[] bytes = pbv.getByteArray("teakstweaks:chestplate_storage").orElse(null);
        if (bytes == null) return null;
        try {
            CompoundTag tag = NbtIo.readCompressed(new ByteArrayInputStream(bytes), NbtAccounter.unlimitedHeap());
            return StackData.parseItem(tag);
        } catch (IOException e) {
            return null;
        }
    }
}
