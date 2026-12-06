package dev.renderhud.deobfuscated.model.mixin;

import dev.renderhud.deobfuscated.model.SkinNative;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(PlayerEntityRenderer.class)
abstract class PlayerArmMixin {
    @Redirect(method = "renderArm(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;ILnet/minecraft/util/Identifier;Lnet/minecraft/client/model/ModelPart;Z)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/model/ModelPart;render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumer;II)V"))
    private void model$arm(ModelPart arm, MatrixStack matrices, VertexConsumer consumer, int light, int overlay,
                           MatrixStack originalStack, VertexConsumerProvider buffers, int originalLight, Identifier texture, ModelPart originalArm, boolean sleeve) {
        var model = ((PlayerEntityRenderer) (Object) this).getModel();
        var outer = arm == model.leftArm ? model.leftSleeve : model.rightSleeve;
        boolean visible = outer.visible;
        if (SkinNative.firstPersonReady(arm == model.leftArm, sleeve)) outer.visible = false;
        try { arm.render(matrices, consumer, light, overlay); SkinNative.firstPerson(model, arm, sleeve, matrices, buffers, light, texture); }
        finally { outer.visible = visible; }
    }
}
