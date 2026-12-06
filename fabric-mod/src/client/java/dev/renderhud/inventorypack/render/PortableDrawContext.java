package dev.renderhud.inventorypack.render;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.lunarmodules.api.HudCanvas;
import dev.renderhud.menu.LunarShapeGeometry;
import dev.renderhud.menu.ModBrowserLayout;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.item.ItemStack;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.lwjgl.opengl.GL11;

import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Render-thread, frame-scoped native primitives shared by portable modules.
 * Coordinates remain fractional until native vertex/font emission. Callers own
 * layout, color sampling, clipping intersections and draw order.
 *
 * <p>Use with try-with-resources. Closing drains pending native vertices and
 * restores the incoming pose and GPU scissor, including on a portable failure.
 * DrawContext's own scissor stack is changed only by nativeClip/nativeClipEnd.
 */
public class PortableDrawContext implements HudCanvas, AutoCloseable {
    public record ColorVertex(double x, double y, double z, int argb) {}
    public record TextureVertex(double x, double y, double z, float u, float v, int argb) {}

    protected final MinecraftClient client;
    protected final DrawContext context;
    protected final TextRenderer font;
    private final int[] incomingScissor;
    private int pushes;
    private int nativeClips;
    private boolean closed;

    public PortableDrawContext(DrawContext context) {
        this(MinecraftClient.getInstance(), context);
    }

    public PortableDrawContext(MinecraftClient client, DrawContext context) {
        this.client = Objects.requireNonNull(client, "client");
        this.context = Objects.requireNonNull(context, "context");
        this.font = client.textRenderer;
        context.draw();
        incomingScissor = readScissor();
        context.getMatrices().push();
    }

    public DrawContext drawContext() { return context; }
    public TextRenderer textRenderer() { return font; }
    public int matrixDepth() { return pushes; }

    /** A reusable scaled native font bridge; scale belongs to the host's font mapping. */
    public float textWidth(String text, float fontScale) { return textWidth(text) * fontScale; }
    public float fontHeight(float fontScale) { return fontHeight() * fontScale; }

    public float text(String text, float x, float y, int argb, boolean shadow, float fontScale) {
        if (!(fontScale > 0)) return x;
        push();
        try {
            translate(x, y, 0);
            scale(fontScale, fontScale, 1);
            return x + drawText(text, 0, 0, argb, shadow) * fontScale;
        } finally {
            pop();
        }
    }

    public void push() {
        context.getMatrices().push();
        pushes++;
    }

    @Override
    public void push(float x, float y, float scale) {
        push();
        scale(scale, scale, 1);
        translate(x, y, 0);
    }

    @Override
    public void pop() {
        if (pushes == 0) throw new IllegalStateException("Portable pose stack underflow");
        context.getMatrices().pop();
        pushes--;
    }

    public void translate(double x, double y, double z) { context.getMatrices().translate(x, y, z); }
    public void scale(float x, float y, float z) { context.getMatrices().scale(x, y, z); }
    public void rotate(float degrees, float x, float y, float z) {
        float length = (float) Math.sqrt(x * x + y * y + z * z);
        if (length != 0) context.getMatrices().multiply(new Quaternionf().rotationAxis(
                (float) Math.toRadians(degrees), x / length, y / length, z / length));
    }

    @Override public float textWidth(String text) { return font.getWidth(text); }
    @Override public float fontHeight() { return font.fontHeight; }

    @Override
    public void text(String text, float x, float y, int argb, boolean shadow) {
        drawText(text, x, y, argb, shadow);
    }

    @Override
    public float drawText(String text, float x, float y, int argb, boolean shadow) {
        if (text == null || text.isEmpty()) return x;
        // Keep zero alpha invisible: vanilla otherwise promotes very low alpha.
        if ((argb >>> 24) == 0) return x + textWidth(text) + (shadow ? 1 : 0);
        flush();
        push();
        try {
            translate(x, y, 0);
            float end = x + context.drawText(font, text, 0, 0, argb, shadow);
            flush();
            return end;
        } finally {
            pop();
        }
    }

    @Override
    public void fill(float x, float y, float width, float height, int argb) {
        gradient(x, y, width, height, argb, argb, argb, argb);
    }

    @Override
    public void gradient(float x, float y, float width, float height,
                         int topLeft, int topRight, int bottomRight, int bottomLeft) {
        if (width == 0 || height == 0) return;
        colorQuad(List.of(new ColorVertex(x, y + height, 0, bottomLeft),
                new ColorVertex(x + width, y + height, 0, bottomRight),
                new ColorVertex(x + width, y, 0, topRight), new ColorVertex(x, y, 0, topLeft)));
    }

    /** Vertices are passed through in source order, four per QUADS primitive. */
    public void colorQuad(List<ColorVertex> vertices) {
        if (vertices.isEmpty()) return;
        if (vertices.size() % 4 != 0) throw new IllegalArgumentException("QUADS needs groups of four");
        submit(RenderLayer.getGui(), out -> {
            Matrix4f pose = context.getMatrices().peek().getPositionMatrix();
            for (ColorVertex vertex : vertices) out.vertex(pose, (float) vertex.x(),
                    (float) vertex.y(), (float) vertex.z()).color(vertex.argb());
        });
    }

    public void texturedQuad(String resource, List<TextureVertex> vertices) {
        if (vertices.isEmpty()) return;
        if (vertices.size() % 4 != 0) throw new IllegalArgumentException("QUADS needs groups of four");
        submit(RenderLayer.getGuiTextured(PortableTextures.resolve(resource)), out -> {
            Matrix4f pose = context.getMatrices().peek().getPositionMatrix();
            for (TextureVertex vertex : vertices) out.vertex(pose, (float) vertex.x(),
                    (float) vertex.y(), (float) vertex.z()).texture(vertex.u(), vertex.v()).color(vertex.argb());
        });
    }

    /** Full image, normalized UVs. This also works for dynamic texture identifiers. */
    public void texture(String resource, float x, float y, float width, float height, int argb) {
        textureRegion(resource, x, y, width, height, 0, 0, 1, 1, argb);
    }

    public void textureRegion(String resource, float x, float y, float width, float height,
                              float u0, float v0, float u1, float v1, int argb) {
        if (width == 0 || height == 0 || (argb >>> 24) == 0) return;
        texturedQuad(resource, List.of(new TextureVertex(x, y + height, 0, u0, v1, argb),
                new TextureVertex(x + width, y + height, 0, u1, v1, argb),
                new TextureVertex(x + width, y, 0, u1, v0, argb),
                new TextureVertex(x, y, 0, u0, v0, argb)));
    }

    public void line(float x1, float y1, float x2, float y2, float thickness, int argb) {
        double dx = x2 - x1, dy = y2 - y1, length = Math.hypot(dx, dy);
        if (length == 0 || thickness <= 0) return;
        double ox = -dy / length * thickness / 2, oy = dx / length * thickness / 2;
        colorQuad(List.of(new ColorVertex(x1 + ox, y1 + oy, 0, argb),
                new ColorVertex(x2 + ox, y2 + oy, 0, argb),
                new ColorVertex(x2 - ox, y2 - oy, 0, argb),
                new ColorVertex(x1 - ox, y1 - oy, 0, argb)));
    }

    /** Uses the already-recovered source mesh, including fill diameter semantics. */
    public void rounded(float x, float y, float width, float height, float diameter, int argb) {
        rounded(x, y, width, height, diameter, argb, LunarShapeGeometry.ALL_CORNERS);
    }

    public void rounded(float x, float y, float width, float height, float diameter, int argb, int corners) {
        shape(LunarShapeGeometry.fillQuads(new ModBrowserLayout.Rect(x, y, width, height), diameter, corners), argb);
    }

    /** Source outline radius is not halved; its one-unit stroke grows outward. */
    public void roundedOutline(float x, float y, float width, float height, float radius, int argb) {
        shape(LunarShapeGeometry.outlineQuads(new ModBrowserLayout.Rect(x, y, width, height),
                radius, LunarShapeGeometry.ALL_CORNERS), argb);
    }

    public void circle(float x, float y, float radius, int argb) {
        shape(LunarShapeGeometry.circleQuads(x, y, radius), argb);
    }

    private void shape(List<LunarShapeGeometry.Quad> quads, int argb) {
        if (quads.isEmpty() || (argb >>> 24) == 0) return;
        submit(RenderLayer.getGui(), out -> {
            Matrix4f pose = context.getMatrices().peek().getPositionMatrix();
            for (LunarShapeGeometry.Quad q : quads) {
                shapeVertex(out, pose, q.a(), argb); shapeVertex(out, pose, q.b(), argb);
                shapeVertex(out, pose, q.c(), argb); shapeVertex(out, pose, q.d(), argb);
            }
        });
    }

    private static void shapeVertex(VertexConsumer out, Matrix4f pose, LunarShapeGeometry.Vertex v, int color) {
        out.vertex(pose, (float) v.x(), (float) v.y(), 0).color(color);
    }

    /** Source selection uses Minecraft's native text highlight layer. */
    public void selectionRectangle(float x, float y, float width, float height, int argb) {
        submit(RenderLayer.getGuiTextHighlight(), out -> {
            Matrix4f pose = context.getMatrices().peek().getPositionMatrix();
            out.vertex(pose, x, y + height, 0).color(argb);
            out.vertex(pose, x + width, y + height, 0).color(argb);
            out.vertex(pose, x + width, y, 0).color(argb);
            out.vertex(pose, x, y, 0).color(argb);
        });
    }

    private void submit(RenderLayer layer, Consumer<VertexConsumer> emission) {
        // Flush BEFORE selecting another layer: Immediate may group layers in a
        // different order. Portable painters own ordering across text/items/fills.
        flush();
        context.draw(consumers -> emission.accept(consumers.getBuffer(layer)));
    }

    public void flush() { context.draw(); }
    public boolean buffered() { return true; }
    public boolean needsFlush() { return true; }

    public void item(Object wrapper, int x, int y, boolean overlay) {
        ItemStack stack = NativeItemStack.unwrap(wrapper);
        if (stack.isEmpty()) return;
        flush();
        context.drawItem(stack, x, y);
        if (overlay) context.drawStackOverlay(font, stack, x, y);
        flush();
    }

    public void tooltip(List<?> lines, int x, int y) {
        List<OrderedText> nativeLines = lines.stream().map(line -> line instanceof OrderedText ordered ? ordered
                : line instanceof Text text ? text.asOrderedText() : Text.literal(String.valueOf(line)).asOrderedText()).toList();
        flush();
        context.drawOrderedTooltip(font, nativeLines, x, y);
        flush();
    }

    public void itemTooltip(Object wrapper, int x, int y) {
        ItemStack stack = NativeItemStack.unwrap(wrapper);
        if (stack.isEmpty()) return;
        flush();
        context.drawItemTooltip(font, stack, x, y);
        flush();
    }

    /** GUI coordinates transformed exactly once by DrawContext's native matrix. */
    public void nativeClip(int left, int top, int right, int bottom) {
        context.enableScissor(left, top, Math.max(left, right), Math.max(top, bottom));
        nativeClips++;
    }

    public void nativeClipEnd() {
        if (nativeClips == 0) throw new IllegalStateException("Portable native clip stack underflow");
        context.disableScissor();
        nativeClips--;
    }

    /** Framebuffer coordinates, bottom-left origin, already intersected by source. */
    public void scissor(int x, int y, int width, int height) {
        flush();
        RenderSystem.enableScissor(x, y, Math.max(0, width), Math.max(0, height));
    }

    public void scissorEnabled(boolean enabled) {
        flush();
        if (!enabled) restoreRawScissor(incomingScissor);
        // Source's enable is immediately followed by the actual rectangle.
    }

    public boolean clipped() { return GL11.glIsEnabled(GL11.GL_SCISSOR_TEST); }

    /** Actual incoming framebuffer clip for portable stacks to seed their parent. */
    public int[] incomingScissor() { return incomingScissor.clone(); }

    /** Suspends raster clipping without changing DrawContext's logical stack. */
    public int[] suspendClip() {
        flush();
        int[] saved = readScissor();
        RenderSystem.disableScissor();
        return saved;
    }

    public void restoreClip(int[] state) {
        flush();
        restoreRawScissor(state);
    }

    private static int[] readScissor() {
        int[] box = new int[4];
        GL11.glGetIntegerv(GL11.GL_SCISSOR_BOX, box);
        return new int[]{box[0], box[1], box[2], box[3], GL11.glIsEnabled(GL11.GL_SCISSOR_TEST) ? 1 : 0};
    }

    private static void restoreRawScissor(int[] state) {
        if (state == null || state.length < 4) throw new IllegalArgumentException("Invalid scissor snapshot");
        RenderSystem.enableScissor(state[0], state[1],
                Math.max(0, state[2]), Math.max(0, state[3]));
        if (state.length > 4 && state[4] == 0) RenderSystem.disableScissor();
    }

    /** Dynamic color-control pixels are ARGB, converted by NativeImage itself. */
    public void uploadTexture(String resource, int width, int height, int[] pixels) {
        if (width <= 0 || height <= 0 || (long) width * height != pixels.length)
            throw new IllegalArgumentException("Texture pixel count does not match dimensions");
        Identifier id = PortableTextures.resolve(resource);
        NativeImage image = new NativeImage(width, height, false);
        try {
            for (int y = 0; y < height; y++) for (int x = 0; x < width; x++)
                image.setColorArgb(x, y, pixels[y * width + x]);
            NativeImageBackedTexture texture = new NativeImageBackedTexture(image);
            client.getTextureManager().registerTexture(id, texture);
            texture.upload();
        } catch (RuntimeException | Error failure) {
            image.close();
            throw failure;
        }
    }

    public void deleteTexture(String resource) {
        flush();
        client.getTextureManager().destroyTexture(PortableTextures.resolve(resource));
    }

    @Override
    public void close() {
        if (closed) return;
        closed = true;
        try {
            flush();
        } finally {
            try {
                while (nativeClips > 0) nativeClipEnd();
            } finally {
                while (pushes > 0) pop();
                context.getMatrices().pop();
                restoreRawScissor(incomingScissor);
            }
        }
    }
}
