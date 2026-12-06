package dev.renderhud.deobfuscated.model.mixin;

import dev.renderhud.deobfuscated.model.ModelModules;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.ExperienceOrbEntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ExperienceOrbEntityRenderer.class)
abstract class OverlayXpMixin {
    @Redirect(method = "vertex(Lnet/minecraft/client/render/VertexConsumer;Lnet/minecraft/client/util/math/MatrixStack$Entry;FFIIIFFI)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/VertexConsumer;color(IIII)Lnet/minecraft/client/render/VertexConsumer;"))
    private static VertexConsumer model$color(VertexConsumer vertices, int r, int g, int b, int a) {
        if (ModelModules.OVERLAY.overrideXpOrbColor()) {
            int color = ModelModules.OVERLAY.settings.xpOrbColor.get();
            return vertices.color(color >> 16 & 255, color >> 8 & 255, color & 255, color >>> 24);
        }
        return vertices.color(r, g, b, a);
    }
}
