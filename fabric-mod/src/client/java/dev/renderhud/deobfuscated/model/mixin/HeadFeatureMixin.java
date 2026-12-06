package dev.renderhud.deobfuscated.model.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.renderhud.deobfuscated.model.ModelModules;
import dev.renderhud.deobfuscated.model.OverlayNative;
import dev.renderhud.deobfuscated.model.SkullNative;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.feature.HeadFeatureRenderer;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EquipmentSlot;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(HeadFeatureRenderer.class)
abstract class HeadFeatureMixin {
    @WrapMethod(method = "render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;ILnet/minecraft/client/render/entity/state/LivingEntityRenderState;FF)V")
    private void model$head(MatrixStack stack, VertexConsumerProvider buffers, int light, LivingEntityRenderState state, float yaw, float pitch, Operation<Void> original) {
        if (OverlayNative.hideArmor(EquipmentSlot.HEAD, state) || state.wearingSkullType != null && ModelModules.OVERLAY.hideSkulls()) return;
        SkullNative.wearer(state);
        try { original.call(stack, buffers, light, state, yaw, pitch); }
        finally { SkullNative.wearer(null); }
    }
}
