package dev.renderhud.deobfuscated.model.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.renderhud.deobfuscated.model.ModelModules;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntityRenderer.class)
abstract class OverlayLivingMixin {
    @WrapMethod(method = "setupTransforms(Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;FF)V")
    private void model$death(LivingEntityRenderState state, MatrixStack matrices, float bodyYaw, float baseHeight, Operation<Void> original) {
        float saved = state.deathTime;
        if (ModelModules.OVERLAY.cancelDeathAnimation(true, saved)) state.deathTime = 0;
        try { original.call(state, matrices, bodyYaw, baseHeight); }
        finally { state.deathTime = saved; }
    }
    @Inject(method = "getOverlay(Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;F)I", at = @At("RETURN"), cancellable = true)
    private static void model$damage(LivingEntityRenderState state, float white, CallbackInfoReturnable<Integer> cir) {
        if (ModelModules.OVERLAY.disableDamageOverlay()) cir.setReturnValue(OverlayTexture.packUv(OverlayTexture.getU(white), OverlayTexture.getV(false)));
    }
}
