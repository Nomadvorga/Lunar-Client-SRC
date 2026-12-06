package dev.renderhud.deobfuscated.model.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.lunarmodules.modules.onesevenvisuals.ModernItems;
import dev.renderhud.deobfuscated.model.NativeItemRendering;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.render.model.json.Transformation;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ItemRenderState.LayerRenderState.class)
abstract class ItemLayerMixin {
    @Shadow private ItemRenderState.Glint glint;
    @WrapMethod(method = "render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;II)V")
    private void model$glint(MatrixStack stack, VertexConsumerProvider buffers, int light, int overlay, Operation<Void> original) {
        var saved = glint;
        if (NativeItemRendering.cancelGlint()) glint = ItemRenderState.Glint.NONE;
        try { original.call(stack, buffers, light, overlay); }
        finally { glint = saved; }
    }
    @Redirect(method = "render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;II)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/model/json/Transformation;apply(ZLnet/minecraft/client/util/math/MatrixStack;)V"))
    private void model$transform(Transformation transform, boolean left, MatrixStack stack) {
        NativeItemRendering.transform(stack, ModernItems.Phase.BEFORE_TRANSFORMS);
        transform.apply(left, stack);
        NativeItemRendering.transform(stack, ModernItems.Phase.AFTER_TRANSFORMS);
    }
}
