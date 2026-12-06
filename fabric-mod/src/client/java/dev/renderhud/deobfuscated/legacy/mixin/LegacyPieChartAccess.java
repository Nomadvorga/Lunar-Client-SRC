package dev.renderhud.deobfuscated.legacy.mixin;

import net.minecraft.client.gui.hud.debug.PieChart;
import net.minecraft.util.profiler.ProfileResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(PieChart.class)
public interface LegacyPieChartAccess {
    @Accessor("profileResult") ProfileResult renderhud$legacyProfileResult();
    @Accessor("currentPath") String renderhud$legacyProfilePath();
}
