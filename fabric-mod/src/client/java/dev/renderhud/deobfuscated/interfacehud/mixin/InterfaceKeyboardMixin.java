package dev.renderhud.deobfuscated.interfacehud.mixin;

import dev.renderhud.deobfuscated.interfacehud.InterfaceNameHooks;
import net.minecraft.client.Keyboard;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Keyboard.class)
abstract class InterfaceKeyboardMixin {
    @Inject(method = "onKey(JIIII)V", at = @At("HEAD"))
    private void interfacehud$key(long window, int key, int scan, int action, int modifiers, CallbackInfo ci) { InterfaceNameHooks.key(window, key, scan, action, modifiers, false); }
}
