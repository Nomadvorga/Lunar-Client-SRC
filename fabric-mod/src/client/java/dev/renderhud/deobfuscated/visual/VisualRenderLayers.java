package dev.renderhud.deobfuscated.visual;

import dev.lunarmodules.modules.blockoutline.BlockOutlineBoundary.Pipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.util.TriState;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.OptionalDouble;

/** Access protected vanilla phase factories through their native subclass boundary; no access widener. */
final class VisualRenderLayers extends RenderLayer {
    private VisualRenderLayers() {
        super("renderhud_phase_factory", VertexFormats.POSITION, VertexFormat.DrawMode.QUADS, 256,
                false, false, () -> {}, () -> {});
    }
    private static final Map<Float, RenderLayer> LINES = new HashMap<>();
    private static final Map<Pipeline, RenderLayer> QUADS = new EnumMap<>(Pipeline.class);
    private static RenderLayer potion;
    static RenderLayer outline(float width) {
        return LINES.computeIfAbsent(width, w -> of("renderhud_portable_outline_" + w,
                VertexFormats.LINES, VertexFormat.DrawMode.LINES, 256,
                MultiPhaseParameters.builder().program(LINES_PROGRAM)
                        .lineWidth(new LineWidth(OptionalDouble.of(w)))
                        .transparency(TRANSLUCENT_TRANSPARENCY).cull(DISABLE_CULLING)
                        .depthTest(LEQUAL_DEPTH_TEST).writeMaskState(COLOR_MASK)
                        .layering(VIEW_OFFSET_Z_LAYERING).build(false)));
    }
    static RenderLayer overlay(Pipeline pipeline) {
        return QUADS.computeIfAbsent(pipeline, p -> {
            Transparency blend = p == Pipeline.GENERIC ? TRANSLUCENT_TRANSPARENCY
                    : new Transparency(p.name, () -> {
                        RenderSystem.enableBlend();
                        RenderSystem.blendFunc(p == Pipeline.INVERTED ? 774 : 775, p == Pipeline.INVERTED ? 775 : 774);
                    }, () -> { RenderSystem.disableBlend(); RenderSystem.defaultBlendFunc(); });
            return of(p.name, VertexFormats.POSITION_COLOR, VertexFormat.DrawMode.QUADS, 256,
                    MultiPhaseParameters.builder().program(POSITION_COLOR_PROGRAM)
                            .transparency(blend).depthTest(LEQUAL_DEPTH_TEST).writeMaskState(COLOR_MASK)
                            .layering(VIEW_OFFSET_Z_LAYERING).build(false));
        });
    }
    static RenderLayer potion() {
        if (potion == null) potion = of("renderhud_shiny_potion", VertexFormats.POSITION_TEXTURE, VertexFormat.DrawMode.QUADS, 4096,
                MultiPhaseParameters.builder().program(GLINT_PROGRAM)
                        .texture(new Texture(ItemRenderer.ITEM_ENCHANTMENT_GLINT, TriState.FALSE, false))
                        .texturing(GLINT_TEXTURING).transparency(new Transparency("renderhud_potion_additive", () -> {
                            RenderSystem.enableBlend();
                            // Potion RGB is premultiplied by the recovered request's alpha at draw time.
                            // Vanilla SRC_COLOR/ONE glint ignores alpha and squares the requested color.
                            RenderSystem.blendFuncSeparate(1, 1, 0, 1);
                        }, () -> { RenderSystem.disableBlend(); RenderSystem.defaultBlendFunc(); }))
                        .depthTest(LEQUAL_DEPTH_TEST).writeMaskState(COLOR_MASK).cull(DISABLE_CULLING).build(false));
        return potion;
    }
}
