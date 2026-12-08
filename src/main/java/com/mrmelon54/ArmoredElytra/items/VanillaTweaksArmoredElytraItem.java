package com.mrmelon54.ArmoredElytra.items;

import com.mrmelon54.ArmoredElytra.ChestplateWithElytraItem;
import com.mrmelon54.ArmoredElytra.InternalArrays;
import com.mrmelon54.ArmoredElytra.StackData;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.RegistryOps;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.IdentityHashMap;
import java.util.Map;

/**
 * Vanilla Tweaks armored elytra.
 * <p>
 * Current format (26.x): the elytra item carries {@code custom_data: {armored_elytra: {armored: 1b}}}
 * and the original chestplate and elytra are stored in the {@code bundle_contents} component.
 * Older format (kept as a fallback): {@code custom_data.armElyData.{elytra,chestplate}}.
 */
public record VanillaTweaksArmoredElytraItem(ItemStack stack) implements ChestplateWithElytraItem {
    private static final String LEGACY_DATA = "armElyData";

    // Decoding the bundle means encoding it to NBT and parsing it again, so remember the result.
    // Keyed by the (immutable) bundle component instance, which only changes when the item does.
    private static final Map<Object, ItemStack[]> BUNDLE_CACHE = new IdentityHashMap<>();

    public ItemStack getElytra() {
        ItemStack[] parts = bundleParts();
        if (parts != null) return parts[1];
        return legacyPart("elytra");
    }

    public ItemStack getChestplate() {
        ItemStack[] parts = bundleParts();
        if (parts != null) return parts[0];
        return legacyPart("chestplate");
    }

    private boolean isMarked() {
        CompoundTag marker = StackData.customDataCompound(stack, "armored_elytra");
        return marker != null && marker.getIntOr("armored", 0) != 0;
    }

    /** {chestplate, elytra} (either may be null), or null when this isn't a bundle-format armored elytra. */
    private ItemStack[] bundleParts() {
        if (!stack.is(Items.ELYTRA) || !isMarked()) return null;

        var contents = stack.get(DataComponents.BUNDLE_CONTENTS);
        if (contents == null) return null;

        ItemStack[] cached = BUNDLE_CACHE.get(contents);
        if (cached != null) return cached;

        RegistryOps<Tag> ops = StackData.ops();
        if (ops == null) return null; // no level yet: don't cache a miss

        Tag encoded = DataComponents.BUNDLE_CONTENTS.codecOrThrow().encodeStart(ops, contents).result().orElse(null);
        ListTag list = null;
        if (encoded instanceof ListTag l) list = l;
        else if (encoded instanceof CompoundTag c) list = c.getListOrEmpty("items");

        ItemStack[] parts = new ItemStack[2];
        if (list != null) {
            for (Tag entry : list) {
                if (!(entry instanceof CompoundTag entryTag)) continue;
                ItemStack parsed = StackData.parseItem(entryTag);
                if (parsed == null || parsed.isEmpty()) continue;
                if (parsed.is(Items.ELYTRA)) parts[1] = parsed;
                else if (InternalArrays.isItemChestplate(parsed.getItem())) parts[0] = parsed;
            }
        }

        if (BUNDLE_CACHE.size() > 128) BUNDLE_CACHE.clear();
        BUNDLE_CACHE.put(contents, parts);
        return parts;
    }

    private ItemStack legacyPart(String key) {
        CompoundTag data = StackData.customDataCompound(stack, LEGACY_DATA);
        return data == null ? null : StackData.parseItem(data.getCompoundOrEmpty(key));
    }
}
