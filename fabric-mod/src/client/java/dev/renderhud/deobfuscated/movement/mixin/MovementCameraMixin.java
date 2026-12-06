package dev.renderhud.deobfuscated.movement.mixin;

import dev.renderhud.deobfuscated.movement.MovementModules;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Camera.class)
abstract class MovementCameraMixin {
    @Shadow private Entity focusedEntity;

    @Redirect(method = "update(Lnet/minecraft/world/BlockView;Lnet/minecraft/entity/Entity;ZZF)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;getYaw(F)F"), require = 2)
    private float movement$yaw(Entity entity, float delta) {
        return MovementModules.ownsCamera(entity) ? MovementModules.freelook().state().yaw() : entity.getYaw(delta);
    }
    @Redirect(method = "update(Lnet/minecraft/world/BlockView;Lnet/minecraft/entity/Entity;ZZF)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;getPitch(F)F"), require = 2)
    private float movement$pitch(Entity entity, float delta) {
        return MovementModules.ownsCamera(entity) ? MovementModules.freelook().state().pitch() : entity.getPitch(delta);
    }
    @ModifyArg(method = "update(Lnet/minecraft/world/BlockView;Lnet/minecraft/entity/Entity;ZZF)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/Camera;clipToSpace(F)F"), index = 0)
    private float movement$distance(float distance) {
        return MovementModules.cameraDistance(focusedEntity, distance);
    }
}
