package dev.renderhud.deobfuscated.hud.mixin;

import dev.renderhud.deobfuscated.hud.AdditionalHudModules;
import net.minecraft.client.Keyboard;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Keyboard.class)
abstract class HudKeyboardMixin {
    @Inject(method = "onKey(JIIII)V", at = @At("TAIL"))
    private void portable$key(long window, int key, int scan, int action, int modifiers, CallbackInfo ci) {
        AdditionalHudModules.key(key, scan, action, modifiers);
    }
}
