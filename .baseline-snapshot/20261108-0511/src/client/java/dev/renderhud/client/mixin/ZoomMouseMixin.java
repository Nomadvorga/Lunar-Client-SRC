package dev.renderhud.client.mixin;

import dev.renderhud.client.RenderHudClient;
import net.minecraft.client.Mouse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
abstract class ZoomMouseMixin {
    @Inject(method = "onMouseScroll", at = @At("HEAD"))
    private void renderhud$zoomScroll(long window, double horizontal, double vertical, CallbackInfo callback) {
        RenderHudClient mod = RenderHudClient.instance();
        if (mod != null) mod.zoomScroll(vertical);
    }
}
