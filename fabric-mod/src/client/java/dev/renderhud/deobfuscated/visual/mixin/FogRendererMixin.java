package dev.renderhud.deobfuscated.visual.mixin;

import dev.renderhud.deobfuscated.visual.VisualCamera;
import net.minecraft.client.render.BackgroundRenderer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.Fog;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BackgroundRenderer.class)
abstract class FogRendererMixin {
    @Inject(method = "applyFog", at = @At("RETURN"), cancellable = true)
    private static void renderhud$portableFog(Camera camera, BackgroundRenderer.FogType fogType, Vector4f color,
                                               float distance, boolean thick, float delta, CallbackInfoReturnable<Fog> cir) {
        cir.setReturnValue(VisualCamera.fog(camera, distance, thick, cir.getReturnValue()));
    }
}
