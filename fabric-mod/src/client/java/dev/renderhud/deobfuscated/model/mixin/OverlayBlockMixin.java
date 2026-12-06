package dev.renderhud.deobfuscated.model.mixin;

import dev.renderhud.deobfuscated.model.OverlayNative;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockRenderView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BlockRenderManager.class)
abstract class OverlayBlockMixin {
    @Inject(method = "renderBlock(Lnet/minecraft/block/BlockState;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/world/BlockRenderView;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumer;ZLnet/minecraft/util/math/random/Random;)V", at = @At("HEAD"), cancellable = true)
    private void model$foliage(BlockState state, BlockPos pos, BlockRenderView world, MatrixStack stack, VertexConsumer vertices, boolean cull, Random random, CallbackInfo ci) {
        if (OverlayNative.foliage(state)) ci.cancel();
    }
}
