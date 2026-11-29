package dev.renderhud.client.mixin;

import dev.renderhud.modules.timechanger.TimeChangerRenderOverride;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Keeps Time Changer render-local: the world state itself is never mutated. */
@Mixin(World.class)
abstract class TimeChangerWorldMixin {
    @Inject(method = "getTimeOfDay", at = @At("HEAD"), cancellable = true)
    private void renderhud$timeChangerTime(CallbackInfoReturnable<Long> callback) {
        Long override = TimeChangerRenderOverride.value();
        if (override != null) callback.setReturnValue(override);
    }
}
