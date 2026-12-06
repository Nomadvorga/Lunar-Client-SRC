package dev.renderhud.deobfuscated.postprocessing.world.mixin;

import dev.renderhud.deobfuscated.postprocessing.world.RecoveredWorldModules;
import net.minecraft.client.Keyboard;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Keyboard.class)
abstract class KeyboardMixin {
    @Inject(method = "onKey", at = @At("HEAD"))
    private void renderhud$chunkVisibility(long window, int key, int scanCode, int action, int modifiers, CallbackInfo ci) {
        RecoveredWorldModules.keyPressed(window, key, action, modifiers);
    }
}
