package dev.renderhud.deobfuscated.model.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.renderhud.deobfuscated.model.ModelModules;
import dev.renderhud.deobfuscated.model.ModelRenderLayers;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.FishingBobberEntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(FishingBobberEntityRenderer.class)
abstract class OverlayFishingMixin {
    @ModifyExpressionValue(method = "render(Lnet/minecraft/client/render/entity/state/FishingBobberEntityState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/RenderLayer;getLineStrip()Lnet/minecraft/client/render/RenderLayer;"))
    private RenderLayer model$width(RenderLayer original) {
        var owner = ModelModules.OVERLAY;
        return owner.customFishingLine() ? ModelRenderLayers.fishingLine(owner.fishingLineWidth(MinecraftClient.getInstance().getWindow().getWidth())) : original;
    }
    @Redirect(method = "renderFishingLine(FFFLnet/minecraft/client/render/VertexConsumer;Lnet/minecraft/client/util/math/MatrixStack$Entry;FF)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/VertexConsumer;color(I)Lnet/minecraft/client/render/VertexConsumer;"))
    private static VertexConsumer model$color(VertexConsumer vertices, int color) {
        return vertices.color(ModelModules.OVERLAY.customFishingLine() ? ModelModules.OVERLAY.settings.fishingLineColor.get() : color);
    }
}
