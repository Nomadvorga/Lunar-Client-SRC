package dev.renderhud.deobfuscated.navigation;

import dev.lunarmodules.modules.tntcountdown.TntCountdownModule;
import dev.lunarmodules.modules.waypoints.Waypoints;
import dev.lunarmodules.modules.worldeditcui.WorldeditCui;
import dev.renderhud.inventorypack.render.PortableDrawContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import org.joml.Quaternionf;

import java.util.List;

/** Primitive backend with independent poses and explicit per-layer depth/write policy. */
final class NavigationWorldCanvas implements AutoCloseable, Waypoints.Backend, WorldeditCui.Backend, TntCountdownModule.WorldCanvas {
    private final MinecraftClient client;
    private final MatrixStack poses;
    private final VertexConsumerProvider.Immediate consumers;
    private final PortableDrawContext hud;
    private int pushes, lineColor = -1;
    private String evidenceModule;
    private RenderLayer batch = NavigationLayers.TRIANGLES, lines;

    NavigationWorldCanvas(MinecraftClient client, WorldRenderContext context) {
        this.client = client; hud = null;
        poses = new MatrixStack();
        poses.multiplyPositionMatrix(context.positionMatrix());
        consumers = client.getBufferBuilders().getEntityVertexConsumers();
    }
    NavigationWorldCanvas(MinecraftClient client, DrawContext context) {
        this.client = client; hud = new PortableDrawContext(context); poses = null; consumers = null;
    }
    public void push() { if (hud != null) hud.push(); else { poses.push(); pushes++; } }
    void evidence(String module) { evidenceModule = module; }
    public void pop() { if (hud != null) hud.pop(); else { poses.pop(); pushes--; } }
    public void translate(double x, double y, double z) { if (hud != null) hud.translate(x, y, z); else poses.translate(x, y, z); }
    public void translate(float x, float y, float z) { translate((double) x, y, z); }
    public void scale(float x, float y, float z) { if (hud != null) hud.scale(x, y, z); else poses.scale(x, y, z); }
    public void rotate(float degrees, float x, float y, float z) {
        if (hud != null) hud.rotate(degrees, x, y, z);
        else poses.multiply(new Quaternionf().rotationAxis((float) Math.toRadians(degrees), x, y, z));
    }
    private void flush() { if (hud != null) hud.flush(); else consumers.draw(); }
    public void state(Waypoints.State state) { flush(); }
    public void state(WorldeditCui.State state) { flush(); }
    public void basicShader(boolean push) { throw new UnsupportedOperationException("External shader integration unavailable"); }
    public void beacon(boolean begin) { throw new UnsupportedOperationException("External beacon integration unavailable"); }
    public void select(Waypoints.Batch value) { batch = value == Waypoints.Batch.BEACON_F_00762 ? NavigationLayers.TRIANGLES : NavigationLayers.BLOCKS; }
    public void begin() { flush(); }
    public void vertex(double x, double y, double z, float r, float g, float b, float a) { packedVertex(x, y, z, argb(r, g, b, a)); }
    public void packedVertex(double x, double y, double z, int argb) {
        consumers.getBuffer(batch).vertex(poses.peek().getPositionMatrix(), (float) x, (float) y, (float) z).color(argb);
        NavigationEvidence.drawn(evidenceModule);
    }
    public void endBatched() { consumers.draw(batch); }
    public void beginLines(float width, boolean throughWalls) { flush(); lines = NavigationLayers.lines(width, throughWalls); }
    public void lineColor(int argb) { lineColor = argb; }
    public void line(double x, double y, double z, double x2, double y2, double z2) {
        double dx = x2 - x, dy = y2 - y, dz = z2 - z;
        double length = Math.sqrt(dx * dx + dy * dy + dz * dz);
        if (length == 0 || !Double.isFinite(length)) return;
        var out = consumers.getBuffer(lines);
        var pose = poses.peek();
        out.vertex(pose.getPositionMatrix(), (float) x, (float) y, (float) z).color(lineColor)
                .normal(pose, (float) (dx / length), (float) (dy / length), (float) (dz / length));
        out.vertex(pose.getPositionMatrix(), (float) x2, (float) y2, (float) z2).color(lineColor)
                .normal(pose, (float) (dx / length), (float) (dy / length), (float) (dz / length));
        NavigationEvidence.drawn(evidenceModule);
    }
    public void endLines() { consumers.draw(lines); }
    public float textWidth(String text) { return client.textRenderer.getWidth(text); }
    public float currentUiScale() { return 1; }
    public float drawText(String text, float x, float y, int argb, boolean shadow) {
        float end = hud.drawText(text, x, y, argb, shadow); NavigationEvidence.text(evidenceModule, text); return end;
    }
    public void rectangle(float x, float y, float width, float height, int argb) { hud.fill(x, y, width, height, argb); }
    public boolean modern() { return true; }
    public void depthMask(boolean enabled) { throw new UnsupportedOperationException("Legacy rendering path unavailable"); }
    public void pushBasicShader() { throw new UnsupportedOperationException("External shader integration unavailable"); }
    public void popShader() { throw new UnsupportedOperationException("External shader integration unavailable"); }
    public void white(float r, float g, float b, float a) { lineColor = argb(r, g, b, a); }
    public void color(float r, float g, float b, float a) { lineColor = argb(r, g, b, a); }
    public float textWidth(List<TntCountdownModule.Span> spans) { return client.textRenderer.getWidth(text(spans)); }
    public void normal(float x, float y, float z) { throw new UnsupportedOperationException("Legacy normals unavailable"); }
    public void background(float left, float top, float right, float bottom, float z, float r, float g, float b, float a) {
        var out = consumers.getBuffer(NavigationLayers.BACKGROUND);
        var pose = poses.peek().getPositionMatrix();
        int color = argb(r, g, b, a);
        out.vertex(pose, left, bottom, z).color(color); out.vertex(pose, right, bottom, z).color(color);
        out.vertex(pose, right, top, z).color(color); out.vertex(pose, left, top, z).color(color);
    }
    public void text(List<TntCountdownModule.Span> spans, float x, float y, int argb, boolean shadow) {
        client.textRenderer.draw(text(spans), x, y, argb, shadow, poses.peek().getPositionMatrix(), consumers,
                TextRenderer.TextLayerType.NORMAL, 0, 0xf000f0);
        NavigationEvidence.text(evidenceModule, text(spans).getString());
    }
    private static Text text(List<TntCountdownModule.Span> spans) {
        var text = Text.empty();
        for (var span : spans) text.append(Text.literal(span.text()).styled(style -> style.withColor(span.rgb())));
        return text;
    }
    public void resetColor() { flush(); }
    private static int argb(float r, float g, float b, float a) {
        return Math.round(a * 255) << 24 | Math.round(r * 255) << 16 | Math.round(g * 255) << 8 | Math.round(b * 255);
    }
    public void close() {
        try { flush(); }
        finally { if (hud != null) hud.close(); else while (pushes > 0) pop(); }
    }
}
