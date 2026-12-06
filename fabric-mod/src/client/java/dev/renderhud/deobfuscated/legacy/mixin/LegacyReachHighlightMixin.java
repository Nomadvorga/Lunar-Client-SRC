package dev.renderhud.deobfuscated.legacy.mixin;

import dev.renderhud.deobfuscated.legacy.LegacyPlayerRenderHooks;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Compose with the native model tint before vanilla applies its visibility alpha. */
@Mixin(LivingEntityRenderer.class)
abstract class LegacyReachHighlightMixin {
    @Inject(method = "getMixColor(Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;)I", at = @At("RETURN"), cancellable = true)
    private void renderhud$legacyReachTint(LivingEntityRenderState state, CallbackInfoReturnable<Integer> callback) {
        int original = callback.getReturnValue();
        int color = LegacyPlayerRenderHooks.mixColor(state, original);
        if (color != original) callback.setReturnValue(color);
    }
}
