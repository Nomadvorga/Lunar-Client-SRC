package dev.renderhud.deobfuscated.visual;

import dev.lunarmodules.modules.twoditems.TwoDimensionalItems;
import dev.renderhud.deobfuscated.visual.mixin.ItemRenderStateAccess;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.render.*;
import net.minecraft.client.render.entity.state.ItemEntityRenderState;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.ModelTransformationMode;
import net.minecraft.util.math.random.Random;

/** New Fabric compositor behind the recovered enabled/skip/ItemPhysics dispatch policy. */
public final class VisualTwoDimensional implements TwoDimensionalItems.VersionRenderer {
    private static final TwoDimensionalItems POLICY = new TwoDimensionalItems(new VisualTwoDimensional());
    private VisualTwoDimensional() {}
    public static TwoDimensionalItems policy() { return POLICY; }
    public static boolean active(ItemEntity entity) {
        return entity != null && POLICY.isEnabled() && !VisualModules.PHYSICS.save().enabled();
    }
    private record NativeMatrix(MatrixStack matrices) implements TwoDimensionalItems.Matrix {
        public TwoDimensionalItems.MatrixPath path() { return TwoDimensionalItems.MatrixPath.MODERN; }
        public void push() { matrices.push(); }
        public void pop() { matrices.pop(); }
    }
    private record Consumers(VertexConsumerProvider nativeConsumers, int light) implements TwoDimensionalItems.ModernVertexConsumers {}
    private record Observation(ItemEntity entity, ItemRenderState model) implements TwoDimensionalItems.ItemEntity {}
    public static boolean render(ItemEntityRenderState state, ItemModelManager models, MatrixStack matrices,
                                 VertexConsumerProvider consumers, int light) {
        var observed = (ItemEntityObservation) state;
        var entity = observed.renderhud$entity();
        if (!active(entity)) return false;
        ItemRenderState model = new ItemRenderState();
        models.updateForNonLivingEntity(model, entity.getStack(), ModelTransformationMode.GUI, entity);
        if (model.isEmpty()) return false;
        // The native item renderer already supplies entity position and bobbing in these matrices.
        var event = new TwoDimensionalItems.RenderEvent(new NativeMatrix(matrices), new Consumers(consumers, light),
                new Observation(entity, model), 0, 0, 0, false, observed.renderhud$delta());
        return POLICY.render(event, VisualModules.PHYSICS.save().enabled());
    }
    @Override public void modern(TwoDimensionalItems.Matrix matrix, TwoDimensionalItems.ModernVertexConsumers consumers,
                                  TwoDimensionalItems.ItemEntity entity, double x, double y, double z) {
        MatrixStack matrices = ((NativeMatrix) matrix).matrices;
        var context = (Consumers) consumers;
        var observation = (Observation) entity;
        matrices.push();
        try {
            matrices.translate(x, y, z);
            matrices.multiply(MinecraftClient.getInstance().getEntityRenderDispatcher().getRotation());
            matrices.scale(.5f, .5f, .5f);
            if (POLICY.renderingOptions() == TwoDimensionalItems.RenderingOptions.MODEL) {
                // Keep the resource pack's GUI model, layers, tints and special renderer, flattening its depth.
                matrices.scale(1, 1, .001f);
                observation.model.render(matrices, context.nativeConsumers, context.light, OverlayTexture.DEFAULT_UV);
                receipt(observation.entity);
                return;
            }
            var sprite = observation.model.getParticleSprite(Random.create(42));
            if (sprite == null) {
                matrices.scale(1, 1, .001f);
                observation.model.render(matrices, context.nativeConsumers, context.light, OverlayTexture.DEFAULT_UV);
                receipt(observation.entity);
                return;
            }
            var access = (ItemRenderStateAccess) observation.model;
            // Match getParticleSprite's deterministic layer choice so its tint belongs to that sprite.
            var layer = access.renderhud$layers()[Random.create(42).nextInt(access.renderhud$layerCount())];
            int[] tints = ((dev.renderhud.deobfuscated.visual.mixin.ItemLayerTintAccessor) layer).renderhud$tints();
            int color = tints.length == 0 ? -1 : tints[0];
            if (((PotionObservation) observation.model).renderhud$potion()
                    && VisualPotionLayers.renderSprite(layer, sprite, matrices, context.nativeConsumers,
                            base -> sprite(matrices, base, sprite, color, context.light, false))) {
                receipt(observation.entity);
                return;
            }
            sprite(matrices, context.nativeConsumers, sprite, color, context.light, observation.entity.getStack().hasGlint());
            receipt(observation.entity);
        } finally { matrices.pop(); }
    }
    private static void receipt(ItemEntity entity) {
        if (VisualEvidence.watches("2d-items") && VisualEvidence.fixture(entity))
            VisualEvidence.receipt("2d-items", new VisualEvidence.BillboardDraw(entity.getUuid(), POLICY.renderingOptions()));
    }
    private static void sprite(MatrixStack matrices, VertexConsumerProvider consumers, net.minecraft.client.texture.Sprite sprite,
                               int color, int light, boolean glint) {
        var out = ItemRenderer.getItemGlintConsumer(consumers,
                RenderLayer.getEntityCutoutNoCull(sprite.getAtlasId()), true, glint);
        var pose = matrices.peek();
        out.vertex(pose, -.5f, -.5f, 0).color(color).texture(sprite.getMinU(), sprite.getMaxV())
                .overlay(OverlayTexture.DEFAULT_UV).light(light).normal(pose, 0, 0, 1);
        out.vertex(pose, .5f, -.5f, 0).color(color).texture(sprite.getMaxU(), sprite.getMaxV())
                .overlay(OverlayTexture.DEFAULT_UV).light(light).normal(pose, 0, 0, 1);
        out.vertex(pose, .5f, .5f, 0).color(color).texture(sprite.getMaxU(), sprite.getMinV())
                .overlay(OverlayTexture.DEFAULT_UV).light(light).normal(pose, 0, 0, 1);
        out.vertex(pose, -.5f, .5f, 0).color(color).texture(sprite.getMinU(), sprite.getMinV())
                .overlay(OverlayTexture.DEFAULT_UV).light(light).normal(pose, 0, 0, 1);
    }
    @Override public void legacy(TwoDimensionalItems.ItemEntity entity, double x, double y, double z, float delta) {
        throw new UnsupportedOperationException("Fabric 1.21.4 supplies the modern matrix path");
    }
}
