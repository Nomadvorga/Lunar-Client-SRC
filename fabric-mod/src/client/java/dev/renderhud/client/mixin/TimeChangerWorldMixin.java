package dev.renderhud.client.mixin;

import dev.renderhud.modules.timechanger.TimeChangerRenderOverride;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Lunar sets the client world's time; the integrated server's worlds are never affected. */
@Mixin(World.class)
abstract class TimeChangerWorldMixin {
    @Inject(method = "getTimeOfDay", at = @At("HEAD"), cancellable = true)
    private void renderhud$timeChangerTime(CallbackInfoReturnable<Long> callback) {
        if (!((Object) this instanceof ClientWorld)) return;
        Long override = TimeChangerRenderOverride.value();
        if (override != null) callback.setReturnValue(override);
    }
}
