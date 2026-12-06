package dev.renderhud.client.mixin;

import dev.renderhud.client.RenderHudClient;
import dev.renderhud.deobfuscated.legacy.LegacyDebugBridge;
import dev.renderhud.deobfuscated.legacy.LegacyModules;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.DebugHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** F3 Display replaces the vanilla debug text columns while it is enabled. */
@Mixin(DebugHud.class)
abstract class F3DisplayDebugHudMixin {
    @Inject(method = {"drawLeftText", "drawRightText"}, at = @At("HEAD"), cancellable = true)
    private void renderhud$replaceDebugText(DrawContext context, CallbackInfo callback) {
        if (LegacyModules.replaces("f3-display")) {
            if (LegacyDebugBridge.replacesVanilla()) callback.cancel();
            return;
        }
        RenderHudClient hud = RenderHudClient.instance();
        if (hud != null && hud.f3Enabled()) callback.cancel();
    }

    @Inject(method = "shouldShowRenderingChart", at = @At("RETURN"), cancellable = true)
    private void renderhud$portableProfilerDemand(CallbackInfoReturnable<Boolean> callback) {
        if (LegacyDebugBridge.replacesVanilla() && LegacyDebugBridge.display().capturesPie()) callback.setReturnValue(true);
    }
}
