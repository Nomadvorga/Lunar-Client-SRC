package dev.renderhud.inventorypack.inventory.mixin;

import dev.renderhud.inventorypack.inventory.InventoryHooks;
import net.minecraft.client.Keyboard;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Keyboard.class)
abstract class KeyboardMixin {
    @Inject(method = "onKey(JIIII)V", at = @At("HEAD"), cancellable = true)
    private void inventorypack$key(long window, int key, int scan, int action, int modifiers, CallbackInfo ci) {
        if (InventoryHooks.key(window, key, scan, action, modifiers)) ci.cancel();
    }

    @Inject(method = "onChar(JII)V", at = @At("HEAD"), cancellable = true)
    private void inventorypack$character(long window, int codePoint, int modifiers, CallbackInfo ci) {
        if (InventoryHooks.character(window, codePoint, modifiers)) ci.cancel();
    }
}
