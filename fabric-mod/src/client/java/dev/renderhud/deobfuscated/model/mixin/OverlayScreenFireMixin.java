package dev.renderhud.deobfuscated.model.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.renderhud.deobfuscated.model.ModelModules;
import net.minecraft.client.gui.hud.InGameOverlayRenderer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(InGameOverlayRenderer.class)
abstract class OverlayScreenFireMixin {
    @WrapMethod(method = "renderFireOverlay(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;)V")
    private static void model$fire(MatrixStack matrices, VertexConsumerProvider buffers, Operation<Void> original) {
        var owner = ModelModules.OVERLAY;
        if (owner.disableFireOverlay() || owner.fireHeight() == 0) return;
        matrices.push();
        try { matrices.translate(0, owner.fireHeight() - 1, 0); original.call(matrices, buffers); }
        finally { matrices.pop(); }
    }
}
