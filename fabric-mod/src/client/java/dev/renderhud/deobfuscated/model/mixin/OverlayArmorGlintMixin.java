package dev.renderhud.deobfuscated.model.mixin;

import dev.renderhud.deobfuscated.model.ModelModules;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.ItemRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemRenderer.class)
abstract class OverlayArmorGlintMixin {
    @Inject(method = "getArmorGlintConsumer(Lnet/minecraft/client/render/VertexConsumerProvider;Lnet/minecraft/client/render/RenderLayer;Z)Lnet/minecraft/client/render/VertexConsumer;", at = @At("HEAD"), cancellable = true)
    private static void model$armorGlint(VertexConsumerProvider buffers, RenderLayer layer, boolean glint, CallbackInfoReturnable<VertexConsumer> cir) {
        if (glint && ModelModules.OVERLAY.cancelGlint(false)) cir.setReturnValue(buffers.getBuffer(layer));
    }
}
