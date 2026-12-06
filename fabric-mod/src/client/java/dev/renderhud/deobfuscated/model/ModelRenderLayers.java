package dev.renderhud.deobfuscated.model;

import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderPhase;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import java.util.OptionalDouble;

/** Width belongs to the buffered layer's draw phase, never to transient GL state at enqueue time. */
public final class ModelRenderLayers {
    private static RenderLayer fishing;
    private static float fishingWidth;
    private ModelRenderLayers() {}
    public static RenderLayer fishingLine(float width) {
        if (fishing == null || fishingWidth != width) {
            fishingWidth = width;
            fishing = RenderLayer.of("renderhud_overlay_fishing_line", VertexFormats.LINES, VertexFormat.DrawMode.LINE_STRIP, 1536,
                    RenderLayer.MultiPhaseParameters.builder().program(RenderPhase.LINES_PROGRAM)
                            .lineWidth(new RenderPhase.LineWidth(OptionalDouble.of(width)))
                            .layering(RenderPhase.VIEW_OFFSET_Z_LAYERING).transparency(RenderPhase.TRANSLUCENT_TRANSPARENCY)
                            .target(RenderPhase.ITEM_ENTITY_TARGET).writeMaskState(RenderPhase.ALL_MASK)
                            .cull(RenderPhase.DISABLE_CULLING).build(false));
        }
        return fishing;
    }
}
