package dev.renderhud.inventorypack.render;

import dev.lunarmodules.modules.inventorymod.Rect;
import dev.lunarmodules.modules.inventorymod.SearchCanvas;
import dev.lunarmodules.modules.inventorymod.SearchDrag;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

import java.util.ArrayList;
import java.util.List;

/** Native primitives only; SearchCanvas/SearchContext retain the UI algorithms. */
public final class MinecraftSearchBackend extends PortableDrawContext implements SearchCanvas.Backend {
    /** Original mask fields have no recovered Java consumer; a host may supply one. */
    @FunctionalInterface
    public interface PanelMaskConsumer {
        void apply(Rect scaledBounds, boolean sourceF16005, boolean sourceF16007);
    }

    private final PanelMaskConsumer panelMasks;
    private final List<Runnable> deferred = new ArrayList<>();
    private Rect panelBounds;
    private boolean panelFirst = true;
    private boolean panelSecond;

    public MinecraftSearchBackend(MinecraftClient client, DrawContext context) {
        this(client, context, (bounds, first, second) -> {});
    }

    public MinecraftSearchBackend(MinecraftClient client, DrawContext context, PanelMaskConsumer panelMasks) {
        super(client, context);
        this.panelMasks = java.util.Objects.requireNonNull(panelMasks, "panelMasks");
    }

    /** Source ordinals through 29 retain legacy batching, clips and depth. */
    public SearchCanvas canvas(int sourceVersion) {
        return canvas(sourceVersion <= 29 ? SearchCanvas.Primitive.LEGACY_BUFFER
                : SearchCanvas.Primitive.NATIVE_GUI, sourceVersion);
    }

    public SearchCanvas canvas(SearchCanvas.Primitive primitive, int sourceVersion) {
        int[] initial = incomingScissor();
        List<SearchCanvas.Scissor> parents = initial[4] == 0 ? List.of() : List.of(
                new SearchCanvas.Scissor(initial[0], initial[1], initial[2], initial[3]));
        return new SearchCanvas(this, primitive, sourceVersion,
                (float) client.getWindow().getScaleFactor(), context.getScaledWindowWidth(),
                context.getScaledWindowHeight(), parents);
    }

    @Override public void scale(float x, float y) { super.scale(x, y, 1); }
    @Override public void scale3(float x, float y, float z) { super.scale(x, y, z); }
    @Override public void translate(float x, float y) { super.translate(x, y, 0); }
    @Override public void translateZ(float amount) { super.translate(0, 0, amount); }
    @Override public void sourceDepthBarrier() { flush(); }
    @Override public float stringWidth(String text) { return textWidth(text); }
    @Override public void text(String text, int x, int y, int color, boolean shadow) {
        super.text(text, x, y, color, shadow);
    }

    @Override
    public void scissor(SearchCanvas.Scissor rect) {
        super.scissor(rect.x(), rect.y(), rect.width(), rect.height());
    }

    @Override
    public void nativeFill(int left, int top, int right, int bottom, int argb) {
        // The endpoint form accepts signed selection rectangles, like DrawContext.fill.
        flush();
        context.fill(left, top, right, bottom, argb);
        flush();
    }

    @Override
    public void state(SearchCanvas.State state) {
        // Native GUI layers carry shader/blend/cull state, including per-vertex
        // color interpolation. Fixed-function GL_SMOOTH has no modern equivalent.
        flush();
    }

    @Override
    public void quad(List<SearchCanvas.Vertex> vertices, String pipeline, String drawMode) {
        colorQuad(vertices.stream().map(v -> new ColorVertex(v.x(), v.y(), v.z(), v.argb())).toList());
    }

    @Override
    public void sourcePanelMask(Rect scaledBounds, boolean first, boolean second) {
        flush();
        panelBounds = scaledBounds;
        panelFirst = first;
        panelSecond = second;
        panelMasks.apply(scaledBounds, first, second);
    }

    public Rect panelBounds() { return panelBounds; }
    public boolean panelFirstFlag() { return panelFirst; }
    public boolean panelSecondFlag() { return panelSecond; }

    @Override public void deferredTooltipLines(List<?> lines, int x, int y) {
        List<?> copied = List.copyOf(lines);
        deferred.add(() -> tooltip(copied, x, y));
    }
    @Override public void deferredTooltipItem(Object item, int x, int y) {
        deferred.add(() -> itemTooltip(item, x, y));
    }
    @Override public void renderDeferred(int x, int y) {
        for (Runnable operation : deferred) operation.run();
        deferred.clear();
        flush();
    }

    @Override public void item(SearchDrag.Stack stack, int x, int y) {
        // SearchItems/SearchGrid own count labels, durability and pose.
        super.item(stack, x, y, false);
    }
    @Override public void legacyItemLighting() {
        // Native DrawContext.drawItem configures the selected model's GUI light.
        flush();
    }
    @Override public void icon(String resource, int x, int y, int width, int height, int argb) {
        texture(resource, x, y, width, height, argb);
    }
}
