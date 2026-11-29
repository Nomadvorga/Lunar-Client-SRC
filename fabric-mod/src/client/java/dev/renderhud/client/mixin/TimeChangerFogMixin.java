package dev.renderhud.client.mixin;

import dev.renderhud.modules.timechanger.TimeChangerRenderOverride;
import net.minecraft.client.render.BackgroundRenderer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.world.World;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Lunar replaces the fog colour for every fog type, but only in the Overworld. */
@Mixin(BackgroundRenderer.class)
abstract class TimeChangerFogMixin {
    @Inject(method = "getFogColor", at = @At("RETURN"), cancellable = true)
    private static void renderhud$overworldSky(Camera camera, float tickDelta, ClientWorld world, int viewDistance,
                                               float skyDarkness, CallbackInfoReturnable<Vector4f> callback) {
        float[] fog = TimeChangerRenderOverride.fogColor();
        if (fog == null || world.getRegistryKey() != World.OVERWORLD) return;
        callback.setReturnValue(new Vector4f(fog[0], fog[1], fog[2], callback.getReturnValue().w));
    }
}
