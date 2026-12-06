package dev.renderhud.client.mixin;

import dev.renderhud.client.RenderHudClient;
import dev.renderhud.deobfuscated.legacy.LegacyCameraModules;
import dev.renderhud.deobfuscated.legacy.LegacyModules;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
abstract class ZoomGameRendererMixin {
    @Inject(method = "getFov", at = @At("RETURN"), cancellable = true)
    private void renderhud$zoomFov(Camera camera, float tickDelta, boolean changingFov,
                                   CallbackInfoReturnable<Float> callback) {
        // The hand pass (changingFov == false) must not advance the once-per-frame zoom state.
        if (!changingFov) return;
        if (LegacyModules.replaces("zoom")) {
            callback.setReturnValue(LegacyCameraModules.fov(callback.getReturnValueF(), tickDelta));
            return;
        }
        RenderHudClient mod = RenderHudClient.instance();
        if (mod != null) callback.setReturnValue(mod.zoomFov(callback.getReturnValueF(), tickDelta));
    }
}
