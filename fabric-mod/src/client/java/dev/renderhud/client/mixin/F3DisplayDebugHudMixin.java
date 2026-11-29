package dev.renderhud.client.mixin;

import dev.renderhud.client.RenderHudClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.DebugHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** F3 Display replaces the vanilla debug text columns while it is enabled. */
@Mixin(DebugHud.class)
abstract class F3DisplayDebugHudMixin {
    @Inject(method = {"drawLeftText", "drawRightText"}, at = @At("HEAD"), cancellable = true)
    private void renderhud$replaceDebugText(DrawContext context, CallbackInfo callback) {
        RenderHudClient hud = RenderHudClient.instance();
        if (hud != null && hud.f3Enabled()) callback.cancel();
    }
}
