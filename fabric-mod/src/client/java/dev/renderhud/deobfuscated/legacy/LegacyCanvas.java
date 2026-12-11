package dev.renderhud.deobfuscated.legacy;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.modules.armorstatus.Armorstatus;
import dev.lunarmodules.modules.cooldowns.Cooldowns;
import dev.lunarmodules.modules.directionhud.DirectionHud;
import dev.lunarmodules.modules.f3display.F3Display;
import dev.lunarmodules.modules.keystrokes.KeyAnimations;
import dev.lunarmodules.modules.ping.PingHud;
import dev.lunarmodules.modules.serveraddress.ServerAddressModule;
import dev.renderhud.inventorypack.render.PortableDrawContext;
import dev.renderhud.inventorypack.render.PortableTextures;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.item.ItemStack;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.List;

/** Primitives shared by the real portable painters; no module values or layout are reconstructed here. */
final class LegacyCanvas extends PortableDrawContext implements PingHud.IconCanvas, ServerAddressModule.TextureCanvas,
        DirectionHud.CompassCanvas, Armorstatus.Canvas, F3Display.DebugCanvas, KeyAnimations.RenderServices,
        Cooldowns.RenderServices {
    private float itemDepth;
    private boolean painted;
    private final LegacyEvidence.RenderProbe evidence;
    LegacyCanvas(DrawContext context, String moduleId) {
        super(context);
        evidence = LegacyEvidence.beginFrame(moduleId, context.getScaledWindowWidth(), context.getScaledWindowHeight());
    }
    private void evidencePoint(float x, float y) {
        if (evidence == null) return;
        var point = context.getMatrices().peek().getPositionMatrix().transformPosition(new Vector3f(x, y, 0));
        evidence.point(point.x(), point.y());
    }
    private void evidenceRect(float x, float y, float width, float height) {
        evidencePoint(x, y); evidencePoint(x + width, y); evidencePoint(x + width, y + height); evidencePoint(x, y + height);
    }
    @Override public float drawText(String text, float x, float y, int argb, boolean shadow) {
        if (evidence != null && text != null && !text.isEmpty() && (argb >>> 24) != 0) {
            evidence.text(text); evidenceRect(x, y, textWidth(text), fontHeight());
        }
        return super.drawText(text, x, y, argb, shadow);
    }
    @Override public void colorQuad(List<ColorVertex> vertices) {
        if (evidence != null && vertices.stream().anyMatch(vertex -> (vertex.argb() >>> 24) != 0)) {
            evidence.draw();
            for (var vertex : vertices) evidencePoint((float) vertex.x(), (float) vertex.y());
        }
        super.colorQuad(vertices);
    }
    @Override public void texturedQuad(String resource, List<TextureVertex> vertices) {
        if (evidence != null && vertices.stream().anyMatch(vertex -> (vertex.argb() >>> 24) != 0)) {
            evidence.texture(resource);
            for (var vertex : vertices) evidencePoint((float) vertex.x(), (float) vertex.y());
        }
        super.texturedQuad(resource, vertices);
    }
    @Override public void close() {
        super.close();
        if (evidence != null && painted) evidence.complete();
    }
    void painted() { painted = true; }
    @Override public void pushPingBars(float centerX, float y) { push(); translate(centerX, y, 0); scale(2, 2, 1); translate(-5, 0, 0); }
    @Override public void texture(ServerAddressModule.TextureId texture, float x, float y, float w, float h, int argb) {
        texture(texture.namespace() + ":" + texture.path(), x, y, w, h, argb);
    }
    @Override public void texture(DirectionHud.Texture value) {
        float tw = value.atlasWidth() == 0 ? 256 : value.atlasWidth(), th = value.atlasHeight() == 0 ? 256 : value.atlasHeight();
        float x = value.x(), y = value.y(), w = value.width(), h = value.height();
        float u0 = value.u() / tw, v0 = value.v() / th, u1 = (value.u() + w) / tw, v1 = (value.v() + h) / th;
        texturedQuad(value.resource(), List.of(new TextureVertex(x, y + h, 0, u0, v1, value.bottomLeft()),
                new TextureVertex(x + w, y + h, 0, u1, v1, value.bottomRight()),
                new TextureVertex(x + w, y, 0, u1, v0, value.topRight()), new TextureVertex(x, y, 0, u0, v0, value.topLeft())));
    }
    @Override public void rotate(float degrees) { rotate(degrees, 0, 0, 1); }
    @Override public void triangle(float centerX, float y, float size, int argb) { triangle(this, centerX - size / 2, y, centerX + size / 2, y, centerX, y + size, argb); }
    @Override public void circle(float x, float y, double radius, int color) {
        for (int i = 0; i < 30; i++) {
            double a = Math.PI * 2 * i / 30, b = Math.PI * 2 * (i + 1) / 30;
            triangle(this, x, y, x + (float) (DirectionHud.fastCos(a) * radius),
                    y + (float) (DirectionHud.fastCos(a - Math.PI / 2) * radius),
                    x + (float) (DirectionHud.fastCos(b) * radius), y + (float) (DirectionHud.fastCos(b - Math.PI / 2) * radius), color);
        }
    }
    @Override public void avatar(String userId, String skin, float x, float y, int color, boolean remote) {
        if (skin != null) textureRegion(skin, x, y, 8, 8, .125f, .125f, .25f, .25f, color);
    }
    @Override public void externalIcon(String icon, float x, float y, float radius, int color) { texture(icon, x - radius, y - radius, radius * 2, radius * 2, color); }
    @Override public void pushDepth(float z) { push(); translate(0, 0, z); }
    @Override public void durabilityFill(float x, float y, float w, float h, int argb, boolean modern) { fill(x, y, w, h, argb); }
    @Override public void colorWhite() { flush(); RenderSystem.setShaderColor(1, 1, 1, 1); }
    @Override public float itemDepth() { return itemDepth; }
    @Override public void itemDepth(float value) { itemDepth = value; }
    // DrawContext.drawItem supplies the modern GUI item lighting/render layer boundary.
    @Override public void beginItemLighting() { flush(); }
    @Override public void endItemLighting() { flush(); }
    @Override public void legacyDurabilityState(boolean entering) { flush(); }
    @Override public void item(Armorstatus.Stack stack, int x, int y) { nativeItem(LegacyDisplayModules.nativeStack(stack), x, y, 1, itemDepth); }
    private void nativeItem(ItemStack stack, float x, float y, float scale, float depth) {
        if (stack.isEmpty()) return;
        flush(); push();
        try {
            translate(x, y, depth); scale(scale, scale, 1);
            if (evidence != null) { evidence.item(); evidenceRect(0, 0, 16, 16); }
            context.drawItem(stack, 0, 0); flush();
        }
        finally { pop(); }
    }
    @Override public void triangle(HudCanvas canvas, float x1, float y1, float x2, float y2, float x3, float y3, int argb) {
        // The native GUI layer culls back faces. Portable triangles may arrive in either
        // winding; retain their positions while facing them toward the GUI camera.
        if ((x2 - x1) * (y3 - y1) - (y2 - y1) * (x3 - x1) > 0) {
            float swapX = x2, swapY = y2; x2 = x3; y2 = y3; x3 = swapX; y3 = swapY;
        }
        colorQuad(List.of(new ColorVertex(x1, y1, 0, argb), new ColorVertex(x2, y2, 0, argb),
                new ColorVertex(x3, y3, 0, argb), new ColorVertex(x3, y3, 0, argb)));
    }
    @Override public void rounded(HudCanvas canvas, float x, float y, float w, float h, float radius, int argb) { rounded(x, y, w, h, radius * 2, argb); }
    @Override public String skin() { return client.player == null ? null : client.player.getSkinTextures().texture().toString(); }
    @Override public boolean showHat() { return client.player != null && client.player.isPartVisible(net.minecraft.entity.player.PlayerModelPart.HAT); }
    @Override public void texture(HudCanvas canvas, String resource, float x, float y, float w, float h, float u0, float v0, float u1, float v1) {
        textureRegion(resource, x, y, w, h, u0, v0, u1, v1, -1);
    }
    @Override public void item(HudCanvas canvas, Cooldowns.Item item, float x, float y, float scale, float z) {
        nativeItem(item.nativeHandle() instanceof ItemStack stack ? stack : ItemStack.EMPTY, x, y, scale, z);
    }
    @Override public void texture(HudCanvas canvas, String resource, float x, float y, float w, float h, float u0, float v0, float u1, float v1, int argb) {
        textureRegion(resource, x, y, w, h, u0, v0, u1, v1, argb);
    }
    @Override public void triangles(HudCanvas canvas, double[] xy, int argb) {
        for (int i = 0; i + 5 < xy.length; i += 6) triangle(canvas, (float) xy[i], (float) xy[i + 1],
                (float) xy[i + 2], (float) xy[i + 3], (float) xy[i + 4], (float) xy[i + 5], argb);
    }
    @Override public void quad(HudCanvas canvas, double[] xy, int argb) {
        if (xy.length != 8) throw new IllegalArgumentException("Four vertices required");
        var vertices = new ArrayList<ColorVertex>();
        for (int i = 0; i < 8; i += 2) vertices.add(new ColorVertex(xy[i], xy[i + 1], 0, argb));
        colorQuad(vertices);
    }
    @Override public void pie(float x, float y, float radius, double[] percentages, int[] palette, Integer firstColor) {
        double angle = 0;
        for (int slice = 0; slice < percentages.length; slice++) {
            double next = angle + percentages[slice] / 100 * Math.PI * 2;
            int color = slice == 0 && firstColor != null ? firstColor : 0xff000000 | palette[slice % palette.length];
            int segments = Math.max(1, (int) Math.ceil((next - angle) * 30));
            for (int i = 0; i < segments; i++) {
                double a = angle + (next - angle) * i / segments, b = angle + (next - angle) * (i + 1) / segments;
                triangle(this, x, y, x + (float) Math.sin(a) * radius, y - (float) Math.cos(a) * radius,
                        x + (float) Math.sin(b) * radius, y - (float) Math.cos(b) * radius, color);
            }
            angle = next;
        }
    }
    @Override public void histogram(int x, float y, int barWidth, int height, int argb, int[] values, int maximum) {
        if (maximum <= 0) return;
        for (int value : values) { float h = Math.min(height, Math.max(0, (float) value / maximum * height)); fill(x, y + height - h, barWidth, h, argb); x += barWidth; }
    }
    void crosshairTexture(String resource, float x, float y, float width, float height, int argb, boolean invert) {
        if (!invert) { texture(resource, x, y, width, height, argb); return; }
        if (evidence != null) { evidence.texture(resource); evidenceRect(x, y, width, height); }
        flush();
        context.draw(consumers -> {
            var out = consumers.getBuffer(RenderLayer.getCrosshair(PortableTextures.resolve(resource)));
            var pose = context.getMatrices().peek().getPositionMatrix();
            out.vertex(pose, x, y + height, 0).texture(0, 1).color(argb);
            out.vertex(pose, x + width, y + height, 0).texture(1, 1).color(argb);
            out.vertex(pose, x + width, y, 0).texture(1, 0).color(argb);
            out.vertex(pose, x, y, 0).texture(0, 0).color(argb);
        });
        flush();
    }
}
