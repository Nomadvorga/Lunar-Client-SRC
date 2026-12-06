package dev.renderhud.deobfuscated.navigation;

import dev.lunarmodules.modules.minimap.MapDrawing;
import dev.renderhud.inventorypack.render.PortableDrawContext;
import dev.renderhud.inventorypack.render.PortableTextures;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/** Portable map meshes projected onto the shared native raster backend. */
final class NavigationMapCanvas implements MapDrawing.Canvas, AutoCloseable {
    final PortableDrawContext raster;
    private final DrawContext context;
    private final NativeMapTarget.FramebufferState incomingTarget;
    private boolean clipped;
    NavigationMapCanvas(DrawContext context) {
        this.context = context; raster = new MapRaster(context); incomingTarget = NativeMapTarget.FramebufferState.capture();
    }
    public void push() { raster.push(); }
    public void pop() { raster.pop(); }
    public void translate(double x, double y, double z) { raster.translate(x, y, z); }
    public void scale(float x, float y, float z) { raster.scale(x, y, z); }
    public void rotate(float degrees, float x, float y, float z) { raster.rotate(degrees, x, y, z); }
    public void state(MapDrawing.State state) { raster.flush(); }
    public void mesh(MapDrawing.Mesh mesh) {
        var p = mesh.pipeline();
        var vertices = mesh.vertices();
        if (p == MapDrawing.Pipeline.F00738 && !clipped && vertices.size() == 6) {
            // First mask rectangle establishes the exact GUI crop on the offscreen target.
            float minX = Float.POSITIVE_INFINITY, minY = Float.POSITIVE_INFINITY, maxX = Float.NEGATIVE_INFINITY, maxY = Float.NEGATIVE_INFINITY;
            for (var vertex : vertices) {
                minX = Math.min(minX, (float) vertex.x()); minY = Math.min(minY, (float) vertex.y());
                maxX = Math.max(maxX, (float) vertex.x()); maxY = Math.max(maxY, (float) vertex.y());
            }
            raster.nativeClip((int) Math.floor(minX), (int) Math.floor(minY), (int) Math.ceil(maxX), (int) Math.ceil(maxY)); clipped = true;
            return;
        }
        if (p == MapDrawing.Pipeline.F00741) return; // Source clears main target under composite; native alpha composite needs no underpaint.
        if (p == MapDrawing.Pipeline.F00771_MASK && clipped) { raster.nativeClipEnd(); clipped = false; }
        if (mesh.texture() != null) {
            raster.texturedQuad(mesh.texture(), vertices.stream().map(v -> new PortableDrawContext.TextureVertex(v.x(), v.y(), v.z(), v.u(), v.v(), v.color())).toList());
            if (dev.lunarmodules.modules.minimap.MapEngine.TEXTURE.equals(mesh.texture())) NavigationEvidence.drawn("minimap");
            if (dev.lunarmodules.modules.minimap.MapMask.TEXTURE.equals(mesh.texture())) NavigationEvidence.drawn("minimap-mask");
            return;
        }
        List<PortableDrawContext.ColorVertex> quads = new ArrayList<>();
        if (p == MapDrawing.Pipeline.F00746) for (var v : vertices) quads.add(color(v));
        else if (p == MapDrawing.Pipeline.F00748) {
            for (int i = 1; i + 1 < vertices.size(); i++) triangle(quads, vertices.get(0), vertices.get(i), vertices.get(i + 1));
        } else for (int i = 0; i + 2 < vertices.size(); i += 3) triangle(quads, vertices.get(i), vertices.get(i + 1), vertices.get(i + 2));
        if (p == MapDrawing.Pipeline.F00738) {
            // The circle's outside ring erases target alpha; the map is then composited.
            raster.flush();
            context.draw(consumers -> {
                var out = consumers.getBuffer(NavigationLayers.map(NavigationLayers.ERASE));
                var pose = context.getMatrices().peek().getPositionMatrix();
                for (var v : quads) out.vertex(pose, (float) v.x(), (float) v.y(), (float) v.z()).color(v.argb());
            });
            raster.flush();
        } else raster.colorQuad(quads);
    }
    private static PortableDrawContext.ColorVertex color(MapDrawing.Vertex v) { return new PortableDrawContext.ColorVertex(v.x(), v.y(), v.z(), v.color()); }
    private static void triangle(List<PortableDrawContext.ColorVertex> out, MapDrawing.Vertex a, MapDrawing.Vertex b, MapDrawing.Vertex c) {
        out.add(color(a)); out.add(color(b)); out.add(color(c)); out.add(color(c));
    }
    public void lines(float width, int color, double[] endpoints) {
        for (int i = 0; i + 5 < endpoints.length; i += 6)
            raster.line((float) endpoints[i], (float) endpoints[i + 1], (float) endpoints[i + 3], (float) endpoints[i + 4], width, color);
    }
    public float textWidth(String text) { return raster.textWidth(text); }
    public int fontHeight() { return (int) raster.fontHeight(); }
    public String unformatted(String text) { return net.minecraft.util.Formatting.strip(text); }
    public float text(String text, float x, float y, int argb, boolean shadow) { return raster.drawText(text, x, y, argb, shadow); }
    public float componentWidth(String text, Integer color) { return textWidth(text); }
    public float component(String text, Integer color, float x, float y, int argb, boolean shadow, boolean flag) {
        return raster.drawText(text, x, y, color == null ? argb : argb & 0xff000000 | color & 0xffffff, shadow);
    }
    public boolean buffered() { return true; }
    public void flushBatches() { raster.flush(); }
    public boolean circleEndBatchRequired() { return true; }
    public void endBatch(MapDrawing.Pipeline pipeline) { raster.flush(); }
    public void close() {
        try { if (clipped) raster.nativeClipEnd(); }
        finally {
            try { raster.close(); }
            finally { NativeMapTarget.endActiveMask(); incomingTarget.restore(); }
        }
    }
    /** Keep shared PortableDrawContext untouched; map-only routing covers geometry, skins and font layers. */
    private static final class MapRaster extends PortableDrawContext {
        MapRaster(DrawContext context) { super(context); }
        @Override public void colorQuad(List<ColorVertex> vertices) {
            if (!NativeMapTarget.maskActive()) { super.colorQuad(vertices); return; }
            if (vertices.isEmpty()) return;
            if (vertices.size() % 4 != 0) throw new IllegalArgumentException("QUADS needs groups of four");
            submit(RenderLayer.getGui(), out -> {
                var pose = context.getMatrices().peek().getPositionMatrix();
                for (var v : vertices) out.vertex(pose, (float)v.x(), (float)v.y(), (float)v.z()).color(v.argb());
            });
        }
        @Override public void texturedQuad(String resource, List<TextureVertex> vertices) {
            if (!NativeMapTarget.maskActive()) { super.texturedQuad(resource, vertices); return; }
            if (vertices.isEmpty()) return;
            if (vertices.size() % 4 != 0) throw new IllegalArgumentException("QUADS needs groups of four");
            submit(RenderLayer.getGuiTextured(PortableTextures.resolve(resource)), out -> {
                var pose = context.getMatrices().peek().getPositionMatrix();
                for (var v : vertices) out.vertex(pose, (float)v.x(), (float)v.y(), (float)v.z()).texture(v.u(), v.v()).color(v.argb());
            });
        }
        private void submit(RenderLayer layer, Consumer<VertexConsumer> emission) {
            flush(); context.draw(consumers -> emission.accept(consumers.getBuffer(NavigationLayers.map(layer))));
        }
        @Override public float drawText(String text, float x, float y, int argb, boolean shadow) {
            if (!NativeMapTarget.maskActive()) return super.drawText(text, x, y, argb, shadow);
            if (text == null || text.isEmpty()) return x;
            if ((argb >>> 24) == 0) return x + textWidth(text) + (shadow ? 1 : 0);
            flush(); push();
            try {
                translate(x, y, 0); int[] end = new int[1];
                context.draw(consumers -> end[0] = font.draw(text, 0, 0, argb, shadow,
                        context.getMatrices().peek().getPositionMatrix(), layer -> consumers.getBuffer(NavigationLayers.map(layer)),
                        TextRenderer.TextLayerType.NORMAL, 0, 15728880));
                return x + end[0];
            } finally { pop(); }
        }
    }
}
