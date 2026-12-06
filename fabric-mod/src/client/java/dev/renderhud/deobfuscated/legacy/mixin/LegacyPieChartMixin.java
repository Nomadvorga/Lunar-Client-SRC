package dev.renderhud.deobfuscated.legacy.mixin;

import dev.renderhud.deobfuscated.legacy.LegacyDebugBridge;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.debug.PieChart;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Retain vanilla profiler collection while the portable owner paints its own pie. */
@Mixin(PieChart.class)
abstract class LegacyPieChartMixin {
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void renderhud$portablePie(DrawContext context, CallbackInfo ci) {
        if (LegacyDebugBridge.replacesVanilla()) ci.cancel();
    }
}
