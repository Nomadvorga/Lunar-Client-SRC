package dev.renderhud.deobfuscated.visual.mixin;

import dev.renderhud.deobfuscated.visual.VisualCamera;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(GameRenderer.class)
abstract class FovRendererMixin {
    @Shadow private float lastFovMultiplier;
    @Shadow private float fovMultiplier;
    // STORE 1 is the options FOV, before multiplier/death/submersion and the existing Zoom return hook.
    @ModifyVariable(method = "getFov", at = @At(value = "STORE", ordinal = 1), index = 4)
    private float renderhud$portableBase(float value, Camera camera, float delta, boolean changingFov) {
        return changingFov ? VisualCamera.base(value, delta, lastFovMultiplier, fovMultiplier) : value;
    }
}
