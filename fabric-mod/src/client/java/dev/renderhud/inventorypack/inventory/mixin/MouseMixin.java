package dev.renderhud.inventorypack.inventory.mixin;

import dev.renderhud.inventorypack.inventory.InventoryHooks;
import net.minecraft.client.Mouse;
import net.minecraft.client.util.InputUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
abstract class MouseMixin {
    @Shadow private double x;
    @Shadow private double y;
    @Unique private boolean inventorypack$preserve;
    @Unique private double inventorypack$previousX;
    @Unique private double inventorypack$previousY;

    @Inject(method = "onMouseButton(JIII)V", at = @At("HEAD"), cancellable = true)
    private void inventorypack$mouse(long window, int button, int action, int modifiers, CallbackInfo ci) {
        if (InventoryHooks.mouse(window, button, action, modifiers)) ci.cancel();
    }

    @Inject(method = {"lockCursor()V", "unlockCursor()V"}, at = @At("HEAD"))
    private void inventorypack$rememberPosition(CallbackInfo ci) {
        inventorypack$preserve = InventoryHooks.preserveCursor();
        inventorypack$previousX = x;
        inventorypack$previousY = y;
    }

    @Redirect(method = {"lockCursor()V", "unlockCursor()V"}, require = 2,
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/util/InputUtil;setCursorParameters(JIDD)V"))
    private void inventorypack$cursorPosition(long window, int mode, double nativeX, double nativeY) {
        if (inventorypack$preserve) {
            x = nativeX = inventorypack$previousX;
            y = nativeY = inventorypack$previousY;
        }
        InputUtil.setCursorParameters(window, mode, nativeX, nativeY);
    }
}
