package dev.renderhud.deobfuscated.hud.mixin;

import dev.renderhud.deobfuscated.hud.KeystrokesBridge;
import net.minecraft.client.Mouse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
abstract class HudMouseMixin {
    @Inject(method = "onMouseButton(JIII)V", at = @At("TAIL"))
    private void portable$click(long window, int button, int action, int modifiers, CallbackInfo ci) {
        KeystrokesBridge.mouseButton(button, action);
    }
}
