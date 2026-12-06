package dev.renderhud.deobfuscated.movement.mixin;

import dev.renderhud.deobfuscated.movement.MovementModules;
import net.minecraft.client.Keyboard;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Keyboard.class, priority = 900)
abstract class MovementKeyboardMixin {
    @Inject(method = "onKey(JIIII)V", at = @At("HEAD"), cancellable = true)
    private void movement$key(long window, int key, int scan, int action, int modifiers, CallbackInfo ci) {
        if (MovementModules.key(window, key, scan, action)) ci.cancel();
    }
}
