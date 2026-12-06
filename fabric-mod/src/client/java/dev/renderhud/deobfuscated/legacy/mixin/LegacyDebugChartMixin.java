package dev.renderhud.deobfuscated.legacy.mixin;

import dev.renderhud.deobfuscated.legacy.LegacyDebugBridge;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.debug.DebugChart;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Suppresses the inherited vanilla chart painter while retaining its sample collection. */
@Mixin(DebugChart.class)
abstract class LegacyDebugChartMixin {
    @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;II)V", at = @At("HEAD"), cancellable = true)
    private void renderhud$portableCharts(DrawContext context, int x, int width, CallbackInfo ci) {
        if (LegacyDebugBridge.replacesVanilla()) ci.cancel();
    }
}
