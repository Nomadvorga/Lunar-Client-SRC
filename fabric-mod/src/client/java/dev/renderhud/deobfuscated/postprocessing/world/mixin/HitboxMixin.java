package dev.renderhud.deobfuscated.postprocessing.world.mixin;

import dev.renderhud.deobfuscated.postprocessing.world.RecoveredWorldModules;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderDispatcher.class)
abstract class HitboxMixin {
    @Inject(method = "renderHitbox", at = @At("HEAD"), cancellable = true)
    private static void renderhud$portableHitbox(MatrixStack matrices, VertexConsumer vertices, Entity entity,
                                                float tickDelta, float red, float green, float blue, CallbackInfo ci) {
        if (RecoveredWorldModules.renderHitbox(matrices, entity, tickDelta)) ci.cancel();
    }
}
