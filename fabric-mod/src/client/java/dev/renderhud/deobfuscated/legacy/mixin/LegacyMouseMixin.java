package dev.renderhud.deobfuscated.legacy.mixin;

import dev.renderhud.deobfuscated.legacy.LegacyCameraModules;
import dev.renderhud.deobfuscated.legacy.LegacyHudModules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
abstract class LegacyMouseMixin {
    @Inject(method = "onMouseButton", at = @At("HEAD"))
    private void renderhud$legacyMouse(long window, int button, int action, int modifiers, CallbackInfo ci) {
        if (window != MinecraftClient.getInstance().getWindow().getHandle()) return;
        LegacyHudModules.mouseButton(button, action, modifiers);
        LegacyCameraModules.mouseKey(button, action);
    }
}
