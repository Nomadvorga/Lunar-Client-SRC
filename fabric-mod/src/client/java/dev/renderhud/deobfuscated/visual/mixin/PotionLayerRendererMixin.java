package dev.renderhud.deobfuscated.visual.mixin;

import dev.renderhud.deobfuscated.visual.PotionObservation;
import dev.renderhud.deobfuscated.visual.VisualPotionLayers;
import net.minecraft.client.render.*;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.render.model.BakedModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ModelTransformationMode;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ItemRenderState.LayerRenderState.class)
abstract class PotionLayerRendererMixin {
    @Shadow @Final private ItemRenderState field_55345;
    @Redirect(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/item/ItemRenderer;renderItem(Lnet/minecraft/item/ModelTransformationMode;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;II[ILnet/minecraft/client/render/model/BakedModel;Lnet/minecraft/client/render/RenderLayer;Lnet/minecraft/client/render/item/ItemRenderState$Glint;)V"))
    private void renderhud$shinyPotion(ModelTransformationMode mode, MatrixStack matrices, VertexConsumerProvider consumers,
                                      int light, int overlay, int[] tints, BakedModel model, RenderLayer layer, ItemRenderState.Glint glint) {
        if (!((PotionObservation) field_55345).renderhud$potion()
                || !VisualPotionLayers.render((ItemRenderState.LayerRenderState) (Object) this,
                        mode, matrices, consumers, light, overlay, tints, model, layer))
            ItemRenderer.renderItem(mode, matrices, consumers, light, overlay, tints, model, layer, glint);
    }
}
