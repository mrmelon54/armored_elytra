package com.mrmelon54.ArmoredElytra;

import com.mrmelon54.ArmoredElytra.models.ArmoredElytraTypeProperty;
import com.mrmelon54.ArmoredElytra.models.LeatherElytraTintSource;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.color.item.ItemTintSources;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperties;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public class ArmoredElytra implements ClientModInitializer {
    public static final String MOD_ID = "armored_elytra";
    public static final int DEFAULT_LEATHER_COLOR = 10511680;

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitializeClient() {
        // Used by assets/minecraft/items/elytra.json
        RangeSelectItemModelProperties.ID_MAPPER.put(id("type"), ArmoredElytraTypeProperty.MAP_CODEC);
        ItemTintSources.ID_MAPPER.put(id("leather"), LeatherElytraTintSource.MAP_CODEC);

        ItemTooltipCallback.EVENT.register(ArmoredElytra::appendChestplateTooltip);
    }

    private static void appendChestplateTooltip(ItemStack stack, Item.TooltipContext context, TooltipFlag flag, List<Component> lines) {
        ChestplateWithElytraItem item = ChestplateWithElytraItem.fromItemStack(stack);
        if (item == null) return;
        ItemStack chestplate = item.getChestplate();
        if (chestplate == null) return;

        List<Component> tooltipLines = chestplate.getTooltipLines(context, Minecraft.getInstance().player, flag);
        int i = lines.indexOf(CommonComponents.EMPTY);
        int j = tooltipLines.indexOf(CommonComponents.EMPTY);
        if (i == -1 || j < 1) return;
        lines.addAll(i, tooltipLines.subList(1, j));
    }
}
