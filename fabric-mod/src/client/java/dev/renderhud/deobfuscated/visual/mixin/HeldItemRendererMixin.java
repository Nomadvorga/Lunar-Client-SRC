package dev.renderhud.deobfuscated.visual.mixin;

import dev.lunarmodules.modules.itemcustomizer.ItemCustomizer;
import dev.renderhud.deobfuscated.visual.VisualItems;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
abstract class HeldItemRendererMixin {
    @Inject(method = "renderFirstPersonItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/util/math/MatrixStack;push()V", shift = At.Shift.AFTER))
    private void renderhud$before(AbstractClientPlayerEntity player, float delta, float pitch, Hand hand, float swing,
                                  ItemStack stack, float equip, MatrixStack matrices, VertexConsumerProvider consumers, int light, CallbackInfo ci) {
        VisualItems.held(stack, right(player, hand), ItemCustomizer.Phase.BEFORE_TRANSFORMS, matrices);
    }
    @Inject(method = "renderFirstPersonItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/item/HeldItemRenderer;renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ModelTransformationMode;ZLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V"))
    private void renderhud$after(AbstractClientPlayerEntity player, float delta, float pitch, Hand hand, float swing,
                                 ItemStack stack, float equip, MatrixStack matrices, VertexConsumerProvider consumers, int light, CallbackInfo ci) {
        VisualItems.held(stack, right(player, hand), ItemCustomizer.Phase.AFTER_TRANSFORMS, matrices);
    }
    @Inject(method = "renderFirstPersonItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/item/HeldItemRenderer;renderArmHoldingItem(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;IFFLnet/minecraft/util/Arm;)V"))
    private void renderhud$empty(AbstractClientPlayerEntity player, float delta, float pitch, Hand hand, float swing,
                                 ItemStack stack, float equip, MatrixStack matrices, VertexConsumerProvider consumers, int light, CallbackInfo ci) {
        if (stack.isEmpty()) VisualItems.emptyArm(!right(player, hand), matrices);
    }
    @org.spongepowered.asm.mixin.Unique
    private static boolean right(AbstractClientPlayerEntity player, Hand hand) {
        return (hand == Hand.MAIN_HAND ? player.getMainArm() : player.getMainArm().getOpposite()) == Arm.RIGHT;
    }
}
