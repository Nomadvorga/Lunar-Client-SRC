package dev.renderhud.deobfuscated.model.mixin;

import dev.renderhud.deobfuscated.model.ModelModules;
import dev.renderhud.deobfuscated.model.OldVisualsNative;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Camera.class)
abstract class ModelCameraMixin {
    @Shadow private Entity focusedEntity;
    @Shadow private float cameraY;
    @Shadow private float lastCameraY;
    @Inject(method = "updateEyeHeight()V", at = @At("HEAD"), cancellable = true)
    private void model$eye(CallbackInfo ci) {
        var c = MinecraftClient.getInstance();
        if (focusedEntity == null || focusedEntity != c.player) return;
        var result = OldVisualsNative.eye(focusedEntity.getStandingEyeHeight(), c.getRenderTickCounter().getTickDelta(false));
        if (result.changed()) { lastCameraY = cameraY; cameraY = result.height(); ci.cancel(); }
    }
}
