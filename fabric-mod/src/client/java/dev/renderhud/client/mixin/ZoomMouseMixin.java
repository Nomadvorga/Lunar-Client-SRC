package dev.renderhud.client.mixin;

import dev.renderhud.client.RenderHudClient;
import dev.renderhud.deobfuscated.legacy.LegacyCameraModules;
import dev.renderhud.deobfuscated.legacy.LegacyModules;
import net.minecraft.client.Mouse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
abstract class ZoomMouseMixin {
    @Inject(method = "onMouseScroll", at = @At("HEAD"), cancellable = true)
    private void renderhud$zoomScroll(long window, double horizontal, double vertical, CallbackInfo callback) {
        if (vertical == 0.0) return;
        if (LegacyModules.replaces("zoom")) {
            if (LegacyCameraModules.scroll(vertical)) callback.cancel();
            return;
        }
        RenderHudClient mod = RenderHudClient.instance();
        if (mod != null && mod.zoomScroll(vertical)) callback.cancel();
    }

    @ModifyArg(method = "updateMouse", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/network/ClientPlayerEntity;changeLookDirection(DD)V"), index = 0)
    private double renderhud$zoomYaw(double yaw) {
        if (LegacyModules.replaces("zoom")) return yaw * LegacyCameraModules.mouseSensitivity();
        RenderHudClient mod = RenderHudClient.instance();
        return mod == null ? yaw : yaw * mod.zoomSensitivity();
    }

    @ModifyArg(method = "updateMouse", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/network/ClientPlayerEntity;changeLookDirection(DD)V"), index = 1)
    private double renderhud$zoomPitch(double pitch) {
        if (LegacyModules.replaces("zoom")) return pitch * LegacyCameraModules.mouseSensitivity();
        RenderHudClient mod = RenderHudClient.instance();
        return mod == null ? pitch : pitch * mod.zoomSensitivity();
    }
}
