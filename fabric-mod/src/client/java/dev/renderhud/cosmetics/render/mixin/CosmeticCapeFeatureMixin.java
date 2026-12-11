package dev.renderhud.cosmetics.render.mixin;

import dev.renderhud.cosmetics.render.CosmeticRenderRuntime;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.feature.CapeFeatureRenderer;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CapeFeatureRenderer.class)
public abstract class CosmeticCapeFeatureMixin {
    @Inject(method = "render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;ILnet/minecraft/client/render/entity/state/PlayerEntityRenderState;FF)V", at = @At("HEAD"), cancellable = true)
    private void renderhud$selectedCloak(MatrixStack matrices, VertexConsumerProvider buffers, int light,
                                        PlayerEntityRenderState state, float yaw, float pitch, CallbackInfo callback) {
        if (CosmeticRenderRuntime.replacesCape(state)) callback.cancel();
    }
}
