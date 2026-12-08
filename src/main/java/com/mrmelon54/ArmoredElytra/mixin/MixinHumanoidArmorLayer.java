package com.mrmelon54.ArmoredElytra.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mrmelon54.ArmoredElytra.ChestplateWithElytraItem;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = HumanoidArmorLayer.class, priority = 999)
public abstract class MixinHumanoidArmorLayer<S extends HumanoidRenderState, M extends HumanoidModel<S>, A extends HumanoidModel<S>> extends RenderLayer<S, M> {
    @Shadow
    protected abstract void renderArmorPiece(PoseStack poseStack, SubmitNodeCollector collector, ItemStack stack, EquipmentSlot slot, int light, S renderState);

    public MixinHumanoidArmorLayer(RenderLayerParent<S, M> parent) {
        super(parent);
    }

    /**
     * Since 1.21.2 layers only get a render state, not the entity, so there is no need for the old
     * per-tick entity cache: the chest item is already on the state. After the normal armor pass,
     * draw the chestplate hidden inside the armored elytra as a second chest piece.
     */
    @Inject(
            method = "submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/HumanoidRenderState;FF)V",
            at = @At("TAIL")
    )
    private void armored_elytra$renderChestplate(PoseStack poseStack, SubmitNodeCollector collector, int light, S renderState, float yRot, float xRot, CallbackInfo ci) {
        ItemStack chest = renderState.chestEquipment;
        if (chest == null || chest.isEmpty()) return;

        ChestplateWithElytraItem item = ChestplateWithElytraItem.fromItemStack(chest);
        if (item == null) return;

        ItemStack chestplate = item.getChestplate();
        if (chestplate == null || chestplate.isEmpty()) return;

        this.renderArmorPiece(poseStack, collector, chestplate, EquipmentSlot.CHEST, light, renderState);
    }
}
