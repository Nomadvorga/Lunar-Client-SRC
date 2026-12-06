package dev.renderhud.deobfuscated.movement.mixin;

import dev.renderhud.deobfuscated.movement.MovementModules;
import net.minecraft.client.Mouse;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Mouse.class, priority = 900)
abstract class MovementMouseMixin {
    @Inject(method = "onMouseButton(JIII)V", at = @At("HEAD"), cancellable = true)
    private void movement$button(long window, int button, int action, int modifiers, CallbackInfo ci) {
        if (MovementModules.mouse(window, button, action)) ci.cancel();
    }

    @Redirect(method = "updateMouse(D)V", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/network/ClientPlayerEntity;changeLookDirection(DD)V"))
    private void movement$rotation(ClientPlayerEntity player, double yaw, double pitch) {
        if (!MovementModules.rotate(player, yaw, pitch)) player.changeLookDirection(yaw, pitch);
    }
}
