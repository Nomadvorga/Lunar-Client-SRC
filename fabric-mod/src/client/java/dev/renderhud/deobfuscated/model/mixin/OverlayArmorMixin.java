package dev.renderhud.deobfuscated.model.mixin;

import dev.renderhud.deobfuscated.model.OverlayNative;
import dev.renderhud.deobfuscated.model.ModelEvidence;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.feature.ArmorFeatureRenderer;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ArmorFeatureRenderer.class)
abstract class OverlayArmorMixin {
    @Unique private BipedEntityRenderState model$state;
    @Inject(method = "render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;ILnet/minecraft/client/render/entity/state/BipedEntityRenderState;FF)V", at = @At("HEAD"))
    private void model$state(MatrixStack stack, VertexConsumerProvider buffers, int light, BipedEntityRenderState state, float yaw, float pitch, CallbackInfo ci) { model$state = state; }
    @Inject(method = "renderArmor(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;Lnet/minecraft/item/ItemStack;Lnet/minecraft/entity/EquipmentSlot;ILnet/minecraft/client/render/entity/model/BipedEntityModel;)V", at = @At("HEAD"), cancellable = true)
    private void model$armor(MatrixStack stack, VertexConsumerProvider buffers, ItemStack item, EquipmentSlot slot, int light, BipedEntityModel<?> model, CallbackInfo ci) {
        if (OverlayNative.hideArmor(slot, model$state)) { if (!item.isEmpty()) ModelEvidence.observe("armor-hidden"); ci.cancel(); }
    }
}
