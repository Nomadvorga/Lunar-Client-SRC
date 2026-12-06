package dev.renderhud.deobfuscated.visual.mixin;

import dev.renderhud.deobfuscated.visual.ItemEntityObservation;
import dev.renderhud.deobfuscated.visual.VisualItems;
import dev.renderhud.deobfuscated.visual.VisualModules;
import dev.renderhud.deobfuscated.visual.VisualTwoDimensional;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.render.entity.ItemEntityRenderer;
import net.minecraft.client.render.entity.state.ItemEntityRenderState;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.ItemEntity;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemEntityRenderer.class)
abstract class ItemEntityRendererMixin {
    @Shadow @Final private ItemModelManager itemModelManager;
    @Inject(method = "updateRenderState(Lnet/minecraft/entity/ItemEntity;Lnet/minecraft/client/render/entity/state/ItemEntityRenderState;F)V", at = @At("RETURN"))
    private void renderhud$observe(ItemEntity entity, ItemEntityRenderState state, float delta, CallbackInfo ci) {
        ((ItemEntityObservation) state).renderhud$observe(entity, delta);
    }
    @Inject(method = "render(Lnet/minecraft/client/render/entity/state/ItemEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/util/math/MatrixStack;push()V", shift = At.Shift.AFTER))
    private void renderhud$customDropped(ItemEntityRenderState state, MatrixStack matrices, VertexConsumerProvider consumers, int light, CallbackInfo ci) {
        VisualItems.dropped(((ItemEntityObservation) state).renderhud$entity(), matrices);
    }
    @Redirect(method = "render(Lnet/minecraft/client/render/entity/state/ItemEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/util/math/MatrixStack;multiply(Lorg/joml/Quaternionf;)V"))
    private void renderhud$physics(MatrixStack matrices, Quaternionf rotation, ItemEntityRenderState state,
                                   MatrixStack argument, VertexConsumerProvider consumers, int light) {
        var observation = (ItemEntityObservation) state;
        if (VisualTwoDimensional.active(observation.renderhud$entity())) return;
        VisualItems.rotate(observation.renderhud$entity(), observation.renderhud$delta(), matrices, rotation);
    }
    @Redirect(method = "render(Lnet/minecraft/client/render/entity/state/ItemEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/entity/ItemEntityRenderer;renderStack(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;ILnet/minecraft/client/render/entity/state/ItemStackEntityRenderState;Lnet/minecraft/util/math/random/Random;)V"))
    private void renderhud$billboard(MatrixStack matrices, VertexConsumerProvider consumers, int light,
                                    net.minecraft.client.render.entity.state.ItemStackEntityRenderState state, net.minecraft.util.math.random.Random random) {
        if (!(state instanceof ItemEntityRenderState item) || !VisualTwoDimensional.render(item, itemModelManager, matrices, consumers, light))
            ItemEntityRenderer.renderStack(matrices, consumers, light, state, random);
    }
    @ModifyConstant(method = "renderStack", constant = @Constant(floatValue = .15f))
    private static float renderhud$spread(float original) {
        // No recovered renderSeed exists in the modern BakedModel API; only consume the recovered spread.
        return VisualModules.PHYSICS.modelParameters(0, original, 0).spread();
    }
}
