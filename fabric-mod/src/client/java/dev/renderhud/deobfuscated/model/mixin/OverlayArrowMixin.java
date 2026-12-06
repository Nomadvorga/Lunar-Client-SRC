package dev.renderhud.deobfuscated.model.mixin;

import dev.renderhud.deobfuscated.model.ModelModules;
import net.minecraft.client.render.entity.feature.StuckArrowsFeatureRenderer;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(StuckArrowsFeatureRenderer.class)
abstract class OverlayArrowMixin {
    @Inject(method = "getObjectCount(Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;)I", at = @At("HEAD"), cancellable = true)
    private void model$arrows(PlayerEntityRenderState state, CallbackInfoReturnable<Integer> cir) { if (!ModelModules.OVERLAY.stuckArrows()) cir.setReturnValue(0); }
}
