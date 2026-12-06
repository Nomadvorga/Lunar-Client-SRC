package dev.renderhud.deobfuscated.interfacehud.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import dev.renderhud.deobfuscated.interfacehud.InterfaceHudModules;
import dev.renderhud.deobfuscated.interfacehud.InterfaceNameHooks;
import dev.renderhud.deobfuscated.interfacehud.LabelEntity;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.text.Text;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderer.class)
abstract class EntityLabelMixin {
    @Inject(method = "updateRenderState(Lnet/minecraft/entity/Entity;Lnet/minecraft/client/render/entity/state/EntityRenderState;F)V", at = @At("TAIL"))
    private void interfacehud$identity(Entity entity, EntityRenderState state, float delta, CallbackInfo ci) { ((LabelEntity)state).interfacehud$entity(entity); }
    @Inject(method = "renderLabelIfPresent(Lnet/minecraft/client/render/entity/state/EntityRenderState;Lnet/minecraft/text/Text;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V", at = @At("HEAD"), cancellable = true)
    private void interfacehud$lines(EntityRenderState state, Text text, MatrixStack matrices, VertexConsumerProvider vertices, int light, CallbackInfo ci,
                                    @Share("interfacehud$lines") LocalRef<InterfaceNameHooks.Lines> shared) {
        if (!InterfaceHudModules.installed()) return;
        var lines = InterfaceNameHooks.compose(state, text); shared.set(lines); if (lines.cancelled()) ci.cancel();
    }
    @WrapOperation(method = "renderLabelIfPresent(Lnet/minecraft/client/render/entity/state/EntityRenderState;Lnet/minecraft/text/Text;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/font/TextRenderer;draw(Lnet/minecraft/text/Text;FFIZLorg/joml/Matrix4f;Lnet/minecraft/client/render/VertexConsumerProvider;Lnet/minecraft/client/font/TextRenderer$TextLayerType;II)I"), require = 2)
    private int interfacehud$drawLines(TextRenderer font, Text originalText, float x, float y, int color, boolean shadow, Matrix4f pose,
                                      VertexConsumerProvider vertices, TextRenderer.TextLayerType layer, int background, int light, Operation<Integer> original,
                                      EntityRenderState state, Text text, MatrixStack matrices, VertexConsumerProvider enclosingVertices, int enclosingLight,
                                      @Share("interfacehud$lines") LocalRef<InterfaceNameHooks.Lines> shared) {
        var lines = shared.get();
        if (lines == null) return original.call(font, originalText, x, y, color, shadow, pose, vertices, layer, background, light);
        int end = 0; float originalWidth = font.getWidth(originalText);
        // The native player renderer has already reserved 1.15 font rows below its main name.
        float belowName = state instanceof PlayerEntityRenderState player && player.playerName != null && originalText == state.displayName
                ? font.fontHeight * 1.15f : 0;
        for (int i = 0; i < lines.values().size(); i++) {
            var line = lines.values().get(i);
            end = original.call(font, line, x + (originalWidth - font.getWidth(line)) / 2,
                    y + (i - lines.mainIndex()) * font.fontHeight + (i > lines.mainIndex() ? belowName : 0), color, InterfaceHudModules.nametag().shadow(shadow), pose, vertices, layer,
                    InterfaceHudModules.nametag().background(background), light);
        }
        InterfaceNameHooks.labelDrawn(state, lines, InterfaceHudModules.nametag().shadow(shadow));
        return end;
    }
}
