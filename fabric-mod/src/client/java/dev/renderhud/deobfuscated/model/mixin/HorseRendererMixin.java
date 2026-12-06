package dev.renderhud.deobfuscated.model.mixin;

import dev.renderhud.deobfuscated.model.HorseObservation;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderer.class)
abstract class HorseRendererMixin {
    @Inject(method = "updateRenderState(Lnet/minecraft/entity/Entity;Lnet/minecraft/client/render/entity/state/EntityRenderState;F)V", at = @At("RETURN"))
    private void model$rider(Entity entity, EntityRenderState state, float delta, CallbackInfo ci) {
        var local = MinecraftClient.getInstance().player;
        ((HorseObservation) state).model$riddenByLocal(local != null && local.getVehicle() == entity);
    }
}
