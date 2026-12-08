package com.mrmelon54.ArmoredElytra;

import com.mrmelon54.ArmoredElytra.items.*;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.DyedItemColor;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.function.Function;

public interface ChestplateWithElytraItem {
    List<Function<ItemStack, @NotNull ChestplateWithElytraItem>> decodeItemStack = List.of(
            VanillaTweaksArmoredElytraItem::new,
            VoodooTweaksPlatedElytraItem::new,
            TheIllusiveC4ColytraItem::new,
            Pim16aap2SpigotArmoredElytraItem::new,
            ValorlessHavenElytraItem::new,
            TeaksTweaksArmoredElytraItem::new
    );

    static ChestplateWithElytraItem fromItemStack(ItemStack stack) {
        if (stack == null || stack.isEmpty()) return null;
        for (Function<ItemStack, @NotNull ChestplateWithElytraItem> i : decodeItemStack) {
            ChestplateWithElytraItem item = i.apply(stack);
            if (item.isArmoredElytra()) return item;
        }
        return null;
    }

    default boolean isArmoredElytra() {
        ItemStack elytra = getElytra();
        ItemStack chestplate = getChestplate();
        return elytra != null && !elytra.isEmpty() && elytra.is(Items.ELYTRA)
                && chestplate != null && !chestplate.isEmpty() && InternalArrays.isItemChestplate(chestplate.getItem());
    }

    /** RGB colour of a leather chestplate, or -1 when the chestplate isn't leather. */
    default int getLeatherChestplateColor() {
        ItemStack leatherChestplate = getChestplate();
        if (leatherChestplate == null || !leatherChestplate.is(Items.LEATHER_CHESTPLATE)) return -1;
        DyedItemColor dyed = leatherChestplate.get(DataComponents.DYED_COLOR);
        return dyed == null ? ArmoredElytra.DEFAULT_LEATHER_COLOR : dyed.rgb();
    }

    ItemStack getElytra();

    ItemStack getChestplate();
}
