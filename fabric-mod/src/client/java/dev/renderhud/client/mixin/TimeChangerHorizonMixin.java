package dev.renderhud.client.mixin;

import dev.renderhud.modules.timechanger.TimeChangerRenderOverride;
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
        Double override = TimeChangerRenderOverride.horizonHeight();
        if (override != null) callback.setReturnValue(override);
    }
}
