package dev.renderhud.deobfuscated.navigation;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderPhase;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import org.lwjgl.opengl.GL11;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.OptionalDouble;

/** Native 1.21.4 layer choices, not aliases for unproved historical pipeline identities. */
final class NavigationLayers extends RenderLayer {
    static final RenderLayer TRIANGLES = colored("navigation_beams", VertexFormat.DrawMode.TRIANGLES, true);
    static final RenderLayer BLOCKS = colored("navigation_blocks", VertexFormat.DrawMode.TRIANGLE_STRIP, true);
    static final RenderLayer BACKGROUND = colored("navigation_label_background", VertexFormat.DrawMode.QUADS, false);
    static final RenderLayer ERASE = new NavigationLayers("navigation_map_erase", VertexFormats.POSITION_COLOR,
            VertexFormat.DrawMode.QUADS, 256, POSITION_COLOR_PROGRAM, ALWAYS_DEPTH_TEST,
                    DISABLE_CULLING, COLOR_MASK, new Transparency("navigation_erase", () -> {
                        RenderSystem.enableBlend(); RenderSystem.blendFunc(GL11.GL_ZERO, GL11.GL_ZERO);
                    }, () -> { RenderSystem.defaultBlendFunc(); RenderSystem.disableBlend(); }));
    private static final Map<String, RenderLayer> LINES = new HashMap<>();
    private static final Map<RenderLayer, RenderLayer> MASK_LAYERS = new IdentityHashMap<>();
    private NavigationLayers(String name, VertexFormat format, VertexFormat.DrawMode mode, int size, RenderPhase... phases) {
        super(name, format, mode, size, false, true,
                () -> { for (var phase : phases) phase.startDrawing(); },
                () -> { for (var phase : phases) phase.endDrawing(); });
    }
    private static RenderLayer colored(String name, VertexFormat.DrawMode mode, boolean throughWalls) {
        return new NavigationLayers(name, VertexFormats.POSITION_COLOR, mode, 4096,
                POSITION_COLOR_PROGRAM, TRANSLUCENT_TRANSPARENCY, DISABLE_CULLING,
                throughWalls ? ALWAYS_DEPTH_TEST : LEQUAL_DEPTH_TEST, COLOR_MASK);
    }
    static RenderLayer map(RenderLayer original) {
        if (!NativeMapTarget.maskActive()) return original;
        return MASK_LAYERS.computeIfAbsent(original, layer -> {
            NativeMapTarget.FramebufferState[] previous = new NativeMapTarget.FramebufferState[1];
            return new RenderLayer("navigation_mask_" + MASK_LAYERS.size(), layer.getVertexFormat(), layer.getDrawMode(),
                    layer.getExpectedBufferSize(), layer.hasCrumbling(), layer.isTranslucent(), () -> {
                        previous[0] = NativeMapTarget.FramebufferState.capture();
                        try {
                            layer.startDrawing();
                            // Vanilla GUI/font phases can bind MAIN_TARGET. Select the mask AFTER them.
                            NativeMapTarget.bindMask();
                        } catch (RuntimeException | Error failure) {
                            previous[0].restore(); previous[0] = null; throw failure;
                        }
                    }, () -> {
                        try { layer.endDrawing(); }
                        finally {
                            if (previous[0] != null) { previous[0].restore(); previous[0] = null; }
                        }
                    }) {};
        });
    }
    static RenderLayer lines(float width, boolean throughWalls) {
        float safeWidth = Math.max(1, Math.min(8, width));
        String key = safeWidth + ":" + throughWalls;
        return LINES.computeIfAbsent(key, ignored -> new NavigationLayers("navigation_lines_" + key,
                VertexFormats.LINES, VertexFormat.DrawMode.LINES, 4096,
                LINES_PROGRAM, TRANSLUCENT_TRANSPARENCY, DISABLE_CULLING,
                throughWalls ? ALWAYS_DEPTH_TEST : LEQUAL_DEPTH_TEST, COLOR_MASK,
                new LineWidth(OptionalDouble.of(safeWidth))));
    }
}
