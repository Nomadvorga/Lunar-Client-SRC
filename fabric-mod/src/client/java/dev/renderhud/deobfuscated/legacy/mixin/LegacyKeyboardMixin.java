package dev.renderhud.deobfuscated.legacy.mixin;

import dev.renderhud.deobfuscated.legacy.LegacyCameraModules;
import net.minecraft.client.Keyboard;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Keyboard.class)
abstract class LegacyKeyboardMixin {
    @Inject(method = "onKey", at = @At("HEAD"))
    private void renderhud$legacyKey(long window, int key, int scanCode, int action, int modifiers, CallbackInfo ci) {
        if (window == MinecraftClient.getInstance().getWindow().getHandle()) LegacyCameraModules.key(key, action);
    }
}
