package com.mrmelon54.ArmoredElytra;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.RegistryOps;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import org.jetbrains.annotations.Nullable;

/**
 * Helpers for reading the old "NBT tag" style data from data components (1.20.5+).
 * Datapacks and plugins now keep their data inside the minecraft:custom_data component.
 */
public final class StackData {
    private StackData() {
    }

    public static boolean hasCustomDataKey(@Nullable ItemStack stack, String key) {
        if (stack == null) return false;
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        return data != null && data.copyTag().contains(key);
    }

    /** A copy of the whole custom_data tag, or null when the stack has none. */
    @Nullable
    public static CompoundTag customData(@Nullable ItemStack stack) {
        if (stack == null) return null;
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        return data == null ? null : data.copyTag();
    }

    /** A non-empty compound stored under {@code key} in custom_data, or null. */
    @Nullable
    public static CompoundTag customDataCompound(@Nullable ItemStack stack, String key) {
        CompoundTag root = customData(stack);
        if (root == null) return null;
        return root.getCompound(key).filter(t -> !t.isEmpty()).orElse(null);
    }

    /** NBT ops with access to the current level's registries, or null when no level is loaded. */
    @Nullable
    public static RegistryOps<Tag> ops() {
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null) return null;
        return level.registryAccess().createSerializationContext(NbtOps.INSTANCE);
    }

    /** Parses a serialized item stack (id / count / components). Returns null if it can't be read. */
    @Nullable
    public static ItemStack parseItem(@Nullable CompoundTag tag) {
        if (tag == null || tag.isEmpty()) return null;
        RegistryOps<Tag> ops = ops();
        if (ops == null) return null;
        return ItemStack.CODEC.parse(ops, tag).result().orElse(null);
    }
}
