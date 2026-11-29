package dev.renderhud.client.mixin;

import dev.renderhud.client.RenderHudClient;
import net.minecraft.client.Mouse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
abstract class LocalHudMouseMixin {
    @Inject(method = "onMouseButton", at = @At("HEAD"))
    private void renderhud$countClick(long window, int button, int action, int mods, CallbackInfo callback) {
        RenderHudClient mod = RenderHudClient.instance();
        if (mod != null) mod.mouseButton(button, action);
    }
}
