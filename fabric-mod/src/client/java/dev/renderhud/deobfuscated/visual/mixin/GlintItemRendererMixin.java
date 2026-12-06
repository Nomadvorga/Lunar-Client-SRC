package dev.renderhud.deobfuscated.visual.mixin;

import dev.lunarmodules.modules.glintcolorizer.GlintColorizer;
import dev.renderhud.deobfuscated.visual.VisualGlint;
import net.minecraft.client.render.*;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemRenderer.class)
abstract class GlintItemRendererMixin {
    @Inject(method = "getArmorGlintConsumer", at = @At("HEAD"), cancellable = true)
    private static void renderhud$armor(VertexConsumerProvider provider, RenderLayer layer, boolean glint, CallbackInfoReturnable<VertexConsumer> cir) {
        if (glint && VisualGlint.armorCancelled()) cir.setReturnValue(provider.getBuffer(layer));
    }
    @Inject(method = "getItemGlintConsumer", at = @At("HEAD"), cancellable = true)
    private static void renderhud$item(VertexConsumerProvider provider, RenderLayer layer, boolean solid, boolean glint, CallbackInfoReturnable<VertexConsumer> cir) {
        if (glint && VisualGlint.hidden(GlintColorizer.Kind.ITEM)) cir.setReturnValue(provider.getBuffer(layer));
    }
    @Inject(method = "getDynamicDisplayGlintConsumer", at = @At("HEAD"), cancellable = true)
    private static void renderhud$dynamic(VertexConsumerProvider provider, RenderLayer layer, MatrixStack.Entry entry, CallbackInfoReturnable<VertexConsumer> cir) {
        if (VisualGlint.hidden(GlintColorizer.Kind.ITEM)) cir.setReturnValue(provider.getBuffer(layer));
    }
    @Redirect(method = {"getArmorGlintConsumer", "getItemGlintConsumer", "getDynamicDisplayGlintConsumer"},
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/VertexConsumerProvider;getBuffer(Lnet/minecraft/client/render/RenderLayer;)Lnet/minecraft/client/render/VertexConsumer;"))
    private static VertexConsumer renderhud$tint(VertexConsumerProvider provider, RenderLayer layer) {
        return layer == RenderLayer.getGlint() || layer == RenderLayer.getEntityGlint()
                || layer == RenderLayer.getGlintTranslucent() || layer == RenderLayer.getArmorEntityGlint()
                ? provider.getBuffer(VisualGlint.color(layer)) : provider.getBuffer(layer);
    }
}
