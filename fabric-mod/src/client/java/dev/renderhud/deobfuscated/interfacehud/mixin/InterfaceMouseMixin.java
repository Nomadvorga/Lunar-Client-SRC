package dev.renderhud.deobfuscated.interfacehud.mixin;

import dev.renderhud.deobfuscated.interfacehud.InterfaceNameHooks;
import net.minecraft.client.Mouse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
abstract class InterfaceMouseMixin {
    @Inject(method = "onMouseButton(JIII)V", at = @At("HEAD"))
    private void interfacehud$button(long window, int button, int action, int modifiers, CallbackInfo ci) { InterfaceNameHooks.key(window, button, 0, action, modifiers, true); }
}
