package dev.renderhud.deobfuscated.model.mixin;

import dev.renderhud.deobfuscated.model.ModelModules;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.world.WorldView;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderDispatcher.class)
abstract class OverlayEntityMixin {
    @Inject(method = "render(Lnet/minecraft/entity/Entity;DDDFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V", at = @At("HEAD"), cancellable = true)
    private void model$groundArrows(Entity entity, double x, double y, double z, float delta, MatrixStack matrices, VertexConsumerProvider buffers, int light, CallbackInfo ci) {
        if (!ModelModules.OVERLAY.groundArrows() && entity instanceof PersistentProjectileEntity && ((ProjectileGroundAccess) entity).model$inGround()) ci.cancel();
    }
    @Inject(method = "renderShadow(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;Lnet/minecraft/client/render/entity/state/EntityRenderState;FFLnet/minecraft/world/WorldView;F)V", at = @At("HEAD"), cancellable = true)
    private static void model$shadow(MatrixStack stack, VertexConsumerProvider buffers, EntityRenderState state, float opacity, float delta, WorldView world, float radius, CallbackInfo ci) { if (!ModelModules.OVERLAY.entityShadow()) ci.cancel(); }
}
