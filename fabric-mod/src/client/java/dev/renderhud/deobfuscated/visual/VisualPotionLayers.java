package dev.renderhud.deobfuscated.visual;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.lunarmodules.modules.shinypots.ShinyPotsModule;
import dev.renderhud.deobfuscated.visual.mixin.ItemLayerTintAccessor;
import dev.lunarmodules.modules.glintcolorizer.GlintColorizer;
import net.minecraft.client.render.*;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.render.model.BakedModel;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ModelTransformationMode;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.WeakHashMap;
import java.util.function.Consumer;
import java.util.function.Supplier;

/** Version-28 recovered request policy with an explicitly new Fabric glint compositor. */
public final class VisualPotionLayers {
    private VisualPotionLayers() {}
    public static Optional<ShinyPotsModule.GlintRequest> request(ItemRenderState.LayerRenderState layer) {
        return VisualModules.SHINY_POTS.request(((ItemLayerTintAccessor) layer).renderhud$tints());
    }
    private record Strip(float minX, float minY, float maxX, float maxY) {}
    private static final Map<BakedModel, List<Strip>> MASKS = new WeakHashMap<>();
    private static final Map<Sprite, List<Strip>> SPRITE_MASKS = new WeakHashMap<>();
    private record LayerColor(int argb, boolean gui) {}
    private static final Map<LayerColor, RenderLayer> LAYERS = new LinkedHashMap<>(32, .75f, true) {
        @Override protected boolean removeEldestEntry(Map.Entry<LayerColor, RenderLayer> entry) { return size() > 128; }
    };
    public static boolean render(ItemRenderState.LayerRenderState state, ModelTransformationMode mode,
                                 MatrixStack matrices, VertexConsumerProvider previousConsumers, int light, int overlay,
                                 int[] tints, BakedModel model, RenderLayer baseLayer) {
        var optional = request(state);
        if (optional.isEmpty()) return false;
        var request = optional.get();
        compose(request, mode, previousConsumers,
                consumers -> ItemRenderer.renderItem(mode, matrices, consumers, light, overlay, tints, model, baseLayer, ItemRenderState.Glint.NONE),
                consumers -> emit(request, mode, () -> MASKS.computeIfAbsent(model, VisualPotionLayers::mask), matrices, consumers));
        if (VisualEvidence.watches("shiny-pots")) VisualEvidence.receipt("shiny-pots", new VisualEvidence.PotionDraw(request, tints.clone(), mode.name()));
        return true;
    }
    public static boolean renderSprite(ItemRenderState.LayerRenderState state, Sprite sprite, MatrixStack matrices,
                                       VertexConsumerProvider previousConsumers, Consumer<VertexConsumerProvider> baseDraw) {
        var optional = request(state);
        if (optional.isEmpty()) return false;
        var request = optional.get();
        compose(request, ModelTransformationMode.GROUND, previousConsumers, baseDraw, consumers -> {
            matrices.push();
            try {
                // The billboard is centered at zero; model-layer composition uses the native 0..1 cube.
                matrices.translate(-.5f, -.5f, -.5f);
                emit(request, ModelTransformationMode.GROUND,
                        () -> SPRITE_MASKS.computeIfAbsent(sprite, key -> maskSprites(List.of(key))), matrices, consumers);
            } finally { matrices.pop(); }
        });
        return true;
    }
    private static void compose(ShinyPotsModule.GlintRequest request, ModelTransformationMode mode,
                                VertexConsumerProvider previousConsumers, Consumer<VertexConsumerProvider> baseDraw,
                                Consumer<VertexConsumerProvider> glintDraw) {
        boolean hidden = VisualGlint.hidden(mode == ModelTransformationMode.GUI ? GlintColorizer.Kind.GUI : GlintColorizer.Kind.ITEM);
        // A private immediate buffer gives each requested pass a concrete draw order, including behind.
        // Glint writes color only; the ordinary native potion model still owns depth/lighting/tints.
        if (previousConsumers instanceof VertexConsumerProvider.Immediate immediate) {
            // GUI backgrounds and previously rendered icons can occupy fixed buffers, which
            // drawCurrentLayer() does not flush. They must precede our private ordered passes.
            if (mode == ModelTransformationMode.GUI) immediate.draw();
            else immediate.drawCurrentLayer();
        }
        try (BufferAllocator allocator = new BufferAllocator(4096)) {
            var consumers = VertexConsumerProvider.immediate(allocator);
            if (!hidden && request.renderBehindPotion()) { glintDraw.accept(consumers); consumers.draw(); }
            baseDraw.accept(consumers);
            consumers.draw();
            if (!hidden && !request.renderBehindPotion()) { glintDraw.accept(consumers); consumers.draw(); }
        }
    }
    private static void emit(ShinyPotsModule.GlintRequest request, ModelTransformationMode mode, Supplier<List<Strip>> mask,
                             MatrixStack matrices, VertexConsumerProvider consumers) {
        if ((request.color() >>> 24) == 0) return;
        var out = consumers.getBuffer(layer(request.color(), mode == ModelTransformationMode.GUI));
        float z = request.renderBehindPotion() ? .46f : .54f;
        if (request.entireSlot() && mode == ModelTransformationMode.GUI) {
            // Native item icons are 16 px; a slot including its one-pixel border is 18 px.
            quad(out, matrices, -1f / 16, -1f / 16, 17f / 16, 17f / 16, z);
        } else if (request.shape() == ShinyPotsModule.GlintShape.SQUARE) {
            quad(out, matrices, 0, 0, 1, 1, z);
        } else for (Strip strip : mask.get()) {
            quad(out, matrices, strip.minX, strip.minY, strip.maxX, strip.maxY, z);
        }
    }
    private static RenderLayer layer(int argb, boolean gui) {
        return LAYERS.computeIfAbsent(new LayerColor(argb, gui), key -> {
            var original = VisualRenderLayers.potion();
            float[][] previousColor = new float[1][];
            Fog[] previousFog = new Fog[1];
            return new RenderLayer("renderhud_potion_" + Integer.toHexString(argb) + (gui ? "_gui" : "_world"),
                    original.getVertexFormat(), original.getDrawMode(), original.getExpectedBufferSize(), false, false,
                    () -> {
                        previousColor[0] = RenderSystem.getShaderColor().clone();
                        previousFog[0] = RenderSystem.getShaderFog();
                        original.startDrawing();
                        float alpha = (argb >>> 24) / 255f;
                        // glint.fsh discards alpha < .1 and vanilla glint blending ignores alpha.
                        // Carry opacity in the additive RGB contribution, retaining even low alpha.
                        RenderSystem.setShaderColor((argb >> 16 & 255) / 255f * alpha,
                                (argb >> 8 & 255) / 255f * alpha, (argb & 255) / 255f * alpha, 1);
                        // Vanilla clears fog before the GUI. Isolate this pass too, since its
                        // screen-pixel positions are not world distances in other GUI hosts either.
                        if (gui) RenderSystem.setShaderFog(Fog.DUMMY);
                    }, () -> {
                        try { original.endDrawing(); }
                        finally {
                            float[] color = previousColor[0];
                            RenderSystem.setShaderColor(color[0], color[1], color[2], color[3]);
                            RenderSystem.setShaderFog(previousFog[0]);
                        }
                    }) {};
        });
    }
    private static void quad(VertexConsumer out, MatrixStack matrices, float x, float y, float X, float Y, float z) {
        var pose = matrices.peek();
        out.vertex(pose, x, y, z).texture(x, 1 - y);
        out.vertex(pose, X, y, z).texture(X, 1 - y);
        out.vertex(pose, X, Y, z).texture(X, 1 - Y);
        out.vertex(pose, x, Y, z).texture(x, 1 - Y);
    }
    private static List<Strip> mask(BakedModel model) {
        var sprites = new LinkedHashSet<Sprite>();
        Random random = Random.create(42);
        for (Direction side : Direction.values()) {
            random.setSeed(42);
            model.getQuads(null, side, random).forEach(quad -> sprites.add(quad.getSprite()));
        }
        random.setSeed(42);
        model.getQuads(null, null, random).forEach(quad -> sprites.add(quad.getSprite()));
        if (sprites.isEmpty() && model.getParticleSprite() != null) sprites.add(model.getParticleSprite());
        return maskSprites(List.copyOf(sprites));
    }
    private static List<Strip> maskSprites(List<Sprite> sprites) {
        int width = sprites.stream().mapToInt(sprite -> sprite.getContents().getWidth()).max().orElse(16);
        int height = sprites.stream().mapToInt(sprite -> sprite.getContents().getHeight()).max().orElse(16);
        var strips = new ArrayList<Strip>();
        // Union of real native sprite alpha, sampled on the largest source sprite's pixel grid.
        // Animation frame zero is intentional; resource reload creates a new baked-model cache key.
        for (int row = 0; row < height; row++) {
            int first = -1;
            for (int column = 0; column <= width; column++) {
                boolean opaque = false;
                if (column < width) for (Sprite sprite : sprites) {
                    var contents = sprite.getContents();
                    if (!contents.isPixelTransparent(0, column * contents.getWidth() / width, row * contents.getHeight() / height)) {
                        opaque = true; break;
                    }
                }
                if (opaque && first < 0) first = column;
                if (!opaque && first >= 0) {
                    strips.add(new Strip((float) first / width, 1f - (float) (row + 1) / height,
                            (float) column / width, 1f - (float) row / height));
                    first = -1;
                }
            }
        }
        return List.copyOf(strips);
    }
}
