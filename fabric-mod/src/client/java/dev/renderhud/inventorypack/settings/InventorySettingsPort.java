package dev.renderhud.inventorypack.settings;

import dev.lunarmodules.modules.inventorymod.Input;
import dev.lunarmodules.modules.inventorymod.InventoryControls;
import dev.lunarmodules.modules.inventorymod.InventorySettingsScreen;
import dev.renderhud.inventorypack.render.PortableTextures;
import dev.renderhud.inventorypack.inventory.InventoryNativeInput;
import dev.renderhud.menu.LunarShapeGeometry;
import dev.renderhud.menu.ModBrowserLayout.Rect;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;
import org.lwjgl.glfw.GLFW;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

/** Native drawing/input observations only. Layout and control mutation stay portable. */
final class InventorySettingsPort implements InventoryControls.Port, AutoCloseable {
    private final MinecraftClient client = MinecraftClient.getInstance();
    private final InventoryNativeInput physical = new InventoryNativeInput(client, null);
    private final Supplier<InventorySettingsScreen> current;
    private final Runnable reinitialize;
    private final Map<Identifier, int[]> textureSizes = new HashMap<>();
    private final Map<Identifier, NativeImageBackedTexture> dynamic = new HashMap<>();
    private final ArrayDeque<int[]> clips = new ArrayDeque<>();
    private DrawContext draw;
    private float screenScale = 1, partial;
    private boolean selection;

    InventorySettingsPort(Supplier<InventorySettingsScreen> current, Runnable reinitialize) {
        this.current = current;
        this.reinitialize = reinitialize;
    }

    void begin(DrawContext context, double left, double top, float scale, float delta) {
        draw = context; screenScale = scale; partial = delta;
    }
    void end() { while (!clips.isEmpty()) clearClip(); draw = null; }
    @Override public long millis() { return System.currentTimeMillis(); }
    @Override public long nanos() { return System.nanoTime(); }
    @Override public float scale() { return (float) client.getWindow().getScaleFactor() * screenScale; }
    @Override public float partialTick() { return partial; }
    @Override public boolean mouseDown(int button) {
        return button >= 0 && button <= GLFW.GLFW_MOUSE_BUTTON_LAST
                && GLFW.glfwGetMouseButton(client.getWindow().getHandle(), button) == GLFW.GLFW_PRESS;
    }
    @Override public boolean down(Input.Key key) {
        return physical.down(key);
    }
    @Override public boolean control() {
        return physical.control();
    }

    // The host currently uses Minecraft's Unicode font at recovered logical sizes.
    // This preserves usable text input and geometry; it is not original font/pixel parity.
    private float fontScale(InventoryControls.Font font) {
        return switch (font) {
            case F13891, F13893, F07357 -> 6f / client.textRenderer.fontHeight;
            case F13892 -> 7f / client.textRenderer.fontHeight;
            case F13894 -> 7f / client.textRenderer.fontHeight;
            case F13896, F13901, F07358 -> 8f / client.textRenderer.fontHeight;
            case F13900 -> 11f / client.textRenderer.fontHeight;
            case F07363 -> 6.5f / client.textRenderer.fontHeight;
            default -> 9f / client.textRenderer.fontHeight;
        };
    }
    @Override public float textWidth(InventoryControls.Font font, String text) { return client.textRenderer.getWidth(text) * fontScale(font); }
    @Override public int fontHeight(InventoryControls.Font font) { return Math.round(client.textRenderer.fontHeight * fontScale(font)); }
    @Override public void text(InventoryControls.Font font, String text, float x, float y, int color, boolean centered) {
        if (draw == null || color >>> 24 == 0) return;
        if (centered) x -= textWidth(font, text) / 2;
        push();
        translate(x, y, 0);
        float scale = fontScale(font);
        draw.getMatrices().scale(scale, scale, 1);
        draw.drawText(client.textRenderer, text, 0, 0, color, false);
        pop();
    }
    @Override public float textEnd(InventoryControls.Font font, String text, float x, float y, int color) {
        text(font, text, x, y, color, false); return x + textWidth(font, text);
    }

    @Override public void rectangle(float x, float y, float w, float h, int color) {
        if (w < 0) { x += w; w = -w; }
        if (h < 0) { y += h; h = -h; }
        if (draw == null || w <= 0 || h <= 0 || color >>> 24 == 0) return;
        if (selection) color = 0x884F78FF;
        float right = x + w, bottom = y + h, finalX = x, finalY = y;
        int fill = color;
        var matrix = draw.getMatrices().peek().getPositionMatrix();
        draw.draw(consumers -> {
            var vertices = consumers.getBuffer(RenderLayer.getGui());
            vertices.vertex(matrix, finalX, bottom, 0).color(fill);
            vertices.vertex(matrix, right, bottom, 0).color(fill);
            vertices.vertex(matrix, right, finalY, 0).color(fill);
            vertices.vertex(matrix, finalX, finalY, 0).color(fill);
        });
    }
    private void mesh(List<LunarShapeGeometry.Quad> mesh, int color) {
        if (draw == null || mesh.isEmpty() || color >>> 24 == 0) return;
        var matrix = draw.getMatrices().peek().getPositionMatrix();
        draw.draw(consumers -> {
            var vertices = consumers.getBuffer(RenderLayer.getGui());
            for (var q : mesh) for (var v : new LunarShapeGeometry.Vertex[]{q.a(), q.b(), q.c(), q.d()})
                vertices.vertex(matrix, (float) v.x(), (float) v.y(), 0).color(color);
        });
    }
    @Override public void rounded(float x, float y, float w, float h, float radius, int color) {
        mesh(LunarShapeGeometry.fillQuads(new Rect(x, y, w, h), radius, 15), color);
    }
    @Override public void roundedOutline(float x, float y, float w, float h, float radius, int color) {
        mesh(LunarShapeGeometry.outlineQuads(new Rect(x, y, w, h), radius, 15), color);
    }
    @Override public void circle(float x, float y, float radius, int color) { mesh(LunarShapeGeometry.circleQuads(x, y, radius), color); }
    @Override public void ring(float x, float y, float outer, float inner, double start, int segments, double end, int color) {
        if (outer <= 0) return;
        int count = Math.max(32, segments);
        // Concrete Inventory callers pass (1, 1, 1) for a complete outline.
        double from = start == end ? 0 : start * Math.PI * 2;
        double to = start == end ? Math.PI * 2 : end * Math.PI * 2;
        var quads = new java.util.ArrayList<LunarShapeGeometry.Quad>(count);
        for (int n = 0; n < count; n++) {
            double a = from + (to - from) * n / count, b = from + (to - from) * (n + 1) / count;
            var p = new LunarShapeGeometry.Vertex(x + Math.cos(a) * inner, y + Math.sin(a) * inner);
            var q = new LunarShapeGeometry.Vertex(x + Math.cos(a) * outer, y + Math.sin(a) * outer);
            var r = new LunarShapeGeometry.Vertex(x + Math.cos(b) * outer, y + Math.sin(b) * outer);
            var s = new LunarShapeGeometry.Vertex(x + Math.cos(b) * inner, y + Math.sin(b) * inner);
            quads.add(new LunarShapeGeometry.Quad(p, q, r, s));
        }
        mesh(quads, color);
    }
    @Override public void triangle(float x, float y, float size, int color) {
        var a = new LunarShapeGeometry.Vertex(x, y);
        var b = new LunarShapeGeometry.Vertex(x + size, y + size / 2);
        var c = new LunarShapeGeometry.Vertex(x, y + size);
        mesh(List.of(new LunarShapeGeometry.Quad(a, b, c, c)), color);
    }

    private int[] dimensions(Identifier id) {
        return textureSizes.computeIfAbsent(id, texture -> {
            var resource = client.getResourceManager().getResource(texture);
            if (resource.isPresent()) try (var input = resource.get().getInputStream(); var image = NativeImage.read(input)) {
                return new int[]{image.getWidth(), image.getHeight()};
            } catch (IOException ignored) { }
            return new int[]{0, 0};
        });
    }
    @Override public void texture(String resource, float x, float y, float w, float h, int color) {
        Identifier id = PortableTextures.resolve(resource);
        int[] size = dimensions(id);
        if (size[0] == 0 || size[1] == 0) return;
        textureRegion(resource, x, y, 0, 0, size[0], size[1], size[0], size[1], color, w, h);
    }
    @Override public void textureRegion(String resource, float x, float y, float u, float v, int w, int h, float textureW, float textureH, int color) {
        textureRegion(resource, x, y, u, v, w, h, textureW, textureH, color, w, h);
    }
    private void textureRegion(String resource, float x, float y, float u, float v, int w, int h, float tw, float th, int color, float drawW, float drawH) {
        if (draw == null || w <= 0 || h <= 0) return;
        push(); translate(x, y, 0);
        draw.getMatrices().scale(drawW / w, drawH / h, 1);
        draw.drawTexture(RenderLayer::getGuiTextured, PortableTextures.resolve(resource), 0, 0, u, v, w, h, (int) tw, (int) th, color);
        pop();
    }
    @Override public void uploadTexture(String resource, int width, int height, int[] pixels) {
        Identifier id = PortableTextures.resolve(resource);
        NativeImageBackedTexture texture = dynamic.get(id);
        if (texture == null || texture.getImage().getWidth() != width || texture.getImage().getHeight() != height) {
            deleteTexture(resource);
            texture = new NativeImageBackedTexture(new NativeImage(width, height, true));
            texture.setFilter(true, false);
            client.getTextureManager().registerTexture(id, texture);
            dynamic.put(id, texture);
        }
        for (int y = 0; y < height; y++) for (int x = 0; x < width; x++) texture.getImage().setColorArgb(x, y, pixels[y * width + x]);
        texture.upload(); textureSizes.put(id, new int[]{width, height});
    }
    @Override public void deleteTexture(String resource) {
        Identifier id = PortableTextures.resolve(resource);
        if (dynamic.remove(id) != null) client.getTextureManager().destroyTexture(id);
        textureSizes.remove(id);
    }
    @Override public void push() { if (draw != null) draw.getMatrices().push(); }
    @Override public void pop() { if (draw != null) draw.getMatrices().pop(); }
    @Override public void translate(double x, double y, double z) { if (draw != null) draw.getMatrices().translate(x, y, z); }
    @Override public void rotate(float angle, float x, float y, float z) {
        if (draw != null) draw.getMatrices().multiply(RotationAxis.of(new org.joml.Vector3f(x, y, z)).rotationDegrees(angle));
    }
    @Override public boolean clipped() { return !clips.isEmpty(); }
    @Override public int[] suspendClip() {
        if (clips.isEmpty()) return null;
        int[] result = clips.removeLast(); draw.disableScissor(); return result;
    }
    @Override public void restoreClip(int[] clip) { if (clip != null) viewportClip(clip); }
    @Override public void clip(int x, int y, int right, int bottom) {
        if (draw == null) return;
        var matrix = draw.getMatrices().peek().getPositionMatrix();
        var start = new org.joml.Vector3f(x, y, 0).mulPosition(matrix);
        var end = new org.joml.Vector3f(right, bottom, 0).mulPosition(matrix);
        viewportClip(new int[]{(int) Math.floor(start.x()), (int) Math.floor(start.y()),
                (int) Math.ceil(end.x()), (int) Math.ceil(end.y())});
    }
    private void viewportClip(int[] clip) {
        clips.addLast(clip);
        // Store viewport bounds so suspending inside a scrolled group does not translate them twice.
        draw.getMatrices().push();
        draw.getMatrices().loadIdentity();
        try { draw.enableScissor(clip[0], clip[1], clip[2], clip[3]); }
        finally { draw.getMatrices().pop(); }
    }
    @Override public void clearClip() { if (!clips.isEmpty()) { clips.removeLast(); if (draw != null) draw.disableScissor(); } }
    @Override public boolean buffered() { return false; }
    @Override public void flush() { if (draw != null) draw.draw(); }
    @Override public void enableBlend() { /* GUI RenderLayer supplies blending. */ }
    @Override public void sound() { client.getSoundManager().play(PositionedSoundInstance.master(SoundEvents.UI_BUTTON_CLICK, 1)); }
    @Override public void repeatKeys(boolean value) { /* Minecraft already delivers GLFW repeat events. */ }
    @Override public void selectionMode(boolean value) { selection = value; }
    @Override public void cursorIBeam() { /* Keep Minecraft's managed cursor. */ }
    @Override public String clipboard() { return client.keyboard.getClipboard(); }
    @Override public void clipboard(String text) { client.keyboard.setClipboard(text); }
    @Override public void reinitializeScreen() { reinitialize.run(); }
    @Override public InventorySettingsScreen currentSettingsScreen() { return current.get(); }
    @Override public void close() {
        for (Identifier id : List.copyOf(dynamic.keySet())) client.getTextureManager().destroyTexture(id);
        dynamic.clear(); textureSizes.clear();
    }
}
