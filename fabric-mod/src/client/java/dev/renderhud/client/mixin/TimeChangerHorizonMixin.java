package dev.renderhud.client.mixin;

import dev.renderhud.modules.timechanger.TimeChangerRenderOverride;
import dev.renderhud.deobfuscated.legacy.LegacyCameraModules;
import dev.renderhud.deobfuscated.legacy.LegacyModules;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.world.HeightLimitView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientWorld.Properties.class)
abstract class TimeChangerHorizonMixin {
    @Inject(method = "getSkyDarknessHeight", at = @At("HEAD"), cancellable = true)
    private void renderhud$timeChangerHorizon(HeightLimitView world, CallbackInfoReturnable<Double> callback) {
        Double override = LegacyModules.replaces("time-changer") ? LegacyCameraModules.horizonOverride() : TimeChangerRenderOverride.horizonHeight();
        if (override != null) callback.setReturnValue(override);
    }
}
