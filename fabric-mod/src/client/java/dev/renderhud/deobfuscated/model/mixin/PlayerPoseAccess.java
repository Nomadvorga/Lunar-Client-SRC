package dev.renderhud.deobfuscated.model.mixin;

import net.minecraft.entity.EntityPose;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(PlayerEntity.class)
public interface PlayerPoseAccess {
    @Invoker("canChangeIntoPose") boolean model$canChangeIntoPose(EntityPose pose);
}
