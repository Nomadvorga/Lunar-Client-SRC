package dev.renderhud.cosmetics.render;

import dev.renderhud.cosmetics.catalog.CosmeticCatalog;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL21;

import java.io.IOException;
import java.util.HashMap;
import java.util.HexFormat;
import java.util.Map;
import com.google.gson.JsonParser;

/** Only selected/visible frames are uploaded; original atlases are decoded lazily and bounded separately. */
public final class NativeCosmeticTextures implements AutoCloseable {
    public record Texture(Identifier id, int width, int height) {}
    private record Loaded(Texture texture, long bytes, long touched) {}
    private record Atlas(NativeImage image, CosmeticTextureFrames frames, long bytes, long touched) {}
    private static final long MAX_BYTES = 128L * 1024 * 1024;
    private final CosmeticCatalog catalog;
    private final Map<String, Loaded> loaded = new HashMap<>();
    private final Map<String, Atlas> atlases = new HashMap<>();
    private long allocated;
    private long atlasBytes;

    public NativeCosmeticTextures(CosmeticCatalog catalog) { this.catalog = java.util.Objects.requireNonNull(catalog); }

    public Texture resolve(String resource) throws IOException {
        return resolve(resource, 0, false);
    }

    public Texture resolve(String resource, double ticks, boolean animated) throws IOException {
        com.mojang.blaze3d.systems.RenderSystem.assertOnRenderThread();
        long now = System.nanoTime();
        Atlas atlas = atlas(resource, now);
        var sample = atlas.frames().sample(animated ? ticks : 0);
        int frame = sample.frame();
        String key = resource + "#" + frame + ":" + sample.nextFrame() + ":" + sample.blend();
        int width = atlas.frames().width(), height = atlas.frames().height();
        return upload(key, width, height, image -> {
            atlas.image().copyRect(image, atlas.frames().x(frame), atlas.frames().y(frame), 0, 0, width, height, false, false);
            if (sample.blend() > 0 && sample.nextFrame() != frame) {
                int nextX = atlas.frames().x(sample.nextFrame()), nextY = atlas.frames().y(sample.nextFrame());
                for (int y = 0; y < height; y++) for (int x = 0; x < width; x++) {
                    int current = image.getColorArgb(x, y), next = atlas.image().getColorArgb(nextX + x, nextY + y);
                    // Minecraft interpolates RGB at the source dimensions and retains current-frame alpha.
                    int color = current & 0xff000000;
                    for (int shift = 0; shift <= 16; shift += 8)
                        color |= (int) (((current >>> shift) & 255) * (1 - sample.blend())
                                + ((next >>> shift) & 255) * sample.blend()) << shift;
                    image.setColorArgb(x, y, color);
                }
            }
        });
    }

    /** Converted elytra frames share the existing selected-texture GPU budget and batch lifetime. */
    Texture upload(String key, int width, int height, java.util.function.Consumer<NativeImage> fill) throws IOException {
        com.mojang.blaze3d.systems.RenderSystem.assertOnRenderThread();
        long now = System.nanoTime();
        Loaded prior = loaded.get(key);
        if (prior != null) {
            loaded.put(key, new Loaded(prior.texture(), prior.bytes(), now));
            return prior.texture();
        }
        long bytes = (long) width * height * 4;
        if (bytes > MAX_BYTES || width > com.mojang.blaze3d.systems.RenderSystem.maxSupportedTextureSize()
                || height > com.mojang.blaze3d.systems.RenderSystem.maxSupportedTextureSize())
            throw new IOException("Selected frame exceeds native texture budget: " + key);
        prune(now, bytes);
        if (allocated + bytes > MAX_BYTES) throw new IOException("Selected texture budget is in use this frame: " + key);
        NativeImage image = new NativeImage(width, height, false);
        NativeImageBackedTexture nativeTexture = null;
        try {
            fill.accept(image);
            Identifier id = Identifier.of("renderhud", "cosmetics/selected/" + HexFormat.of().formatHex(key.getBytes(java.nio.charset.StandardCharsets.UTF_8)));
            try (var incoming = new UploadState()) {
                nativeTexture = new NativeImageBackedTexture(image);
                nativeTexture.setFilter(false, false);
                MinecraftClient.getInstance().getTextureManager().registerTexture(id, nativeTexture);
            }
            var result = new Texture(id, width, height);
            loaded.put(key, new Loaded(result, bytes, now)); allocated += bytes;
            return result;
        } catch (RuntimeException | Error failure) {
            if (nativeTexture == null) image.close(); else nativeTexture.close();
            throw failure;
        }
    }

    private Atlas atlas(String resource, long now) throws IOException {
        Atlas prior = atlases.get(resource);
        if (prior != null) {
            var touched = new Atlas(prior.image(), prior.frames(), prior.bytes(), now);
            atlases.put(resource, touched); return touched;
        }
        // Inspect the PNG header and reserve the whole decoded atlas before native allocation.
        byte[] encoded = catalog.readTexture(resource);
        var header = java.nio.ByteBuffer.wrap(encoded).order(java.nio.ByteOrder.BIG_ENDIAN);
        if (encoded.length < 24 || header.getLong() != 0x89504e470d0a1a0aL || header.getInt() != 13
                || header.getInt() != 0x49484452) throw new IOException("Selected texture is not a PNG: " + resource);
        int width = header.getInt(), height = header.getInt();
        if (width <= 0 || height <= 0 || (long) width * height > MAX_BYTES / 4)
            throw new IOException("Selected atlas exceeds decode budget: " + resource);
        long bytes = (long) width * height * 4;
        var ordered = atlases.entrySet().stream().sorted(java.util.Comparator.comparingLong(entry -> entry.getValue().touched())).toList();
        for (var entry : ordered) {
            if (atlasBytes + bytes <= MAX_BYTES) break;
            entry.getValue().image().close(); atlasBytes -= entry.getValue().bytes(); atlases.remove(entry.getKey());
        }
        CosmeticTextureFrames frames;
        try {
            com.google.gson.JsonObject metadata = catalog.asset(resource + ".mcmeta") == null ? null
                    : JsonParser.parseString(new String(catalog.readAsset(resource + ".mcmeta"), java.nio.charset.StandardCharsets.UTF_8)).getAsJsonObject();
            frames = CosmeticTextureFrames.read(metadata, width, height);
        } catch (RuntimeException invalid) { throw new IOException("Invalid selected texture metadata: " + resource, invalid); }
        NativeImage image = NativeImage.read(encoded);
        try {
            if (image.getWidth() != width || image.getHeight() != height) throw new IOException("PNG dimensions changed during decode");
            var result = new Atlas(image, frames, bytes, now);
            atlases.put(resource, result); atlasBytes += bytes; return result;
        } catch (IOException | RuntimeException | Error failure) { image.close(); throw failure; }
    }

    public void prune() {
        long now = System.nanoTime(); prune(now, 0);
        var iterator = atlases.entrySet().iterator();
        while (iterator.hasNext()) {
            Atlas atlas = iterator.next().getValue();
            if (now - atlas.touched() < 60_000_000_000L) continue;
            atlas.image().close(); atlasBytes -= atlas.bytes(); iterator.remove();
        }
    }
    private void prune(long now, long needed) {
        var ordered = loaded.entrySet().stream().sorted(java.util.Comparator.comparingLong(entry -> entry.getValue().touched())).toList();
        for (var entry : ordered) {
            if (allocated + needed <= MAX_BYTES && now - entry.getValue().touched() < 60_000_000_000L) continue;
            // A native buffer may still reference this texture until the caller finishes its batch.
            if (now - entry.getValue().touched() < 1_000_000_000L) continue;
            MinecraftClient.getInstance().getTextureManager().destroyTexture(entry.getValue().texture().id());
            loaded.remove(entry.getKey()); allocated -= entry.getValue().bytes();
        }
    }

    public int loadedCount() { return loaded.size(); }
    public long allocatedBytes() { return allocated; }
    @Override public void close() {
        var textures = java.util.List.copyOf(loaded.values());
        var images = java.util.List.copyOf(atlases.values());
        loaded.clear(); allocated = 0;
        atlases.clear(); atlasBytes = 0;
        var actions = new java.util.ArrayList<Runnable>();
        for (var texture : textures) actions.add(() -> MinecraftClient.getInstance().getTextureManager().destroyTexture(texture.texture().id()));
        for (var atlas : images) actions.add(() -> atlas.image().close());
        CosmeticCleanup.run(actions.toArray(Runnable[]::new));
    }

    /** Wear uploads can run outside a preview's state scope, including after WebOSR PBO use. */
    private static final class UploadState implements AutoCloseable {
        private final int active = GL11.glGetInteger(GL13.GL_ACTIVE_TEXTURE);
        private final int texture = GL11.glGetInteger(GL11.GL_TEXTURE_BINDING_2D);
        private final int buffer = GL11.glGetInteger(GL21.GL_PIXEL_UNPACK_BUFFER_BINDING);
        private final int[] names = {GL11.GL_UNPACK_ALIGNMENT, GL11.GL_UNPACK_ROW_LENGTH, GL11.GL_UNPACK_SKIP_ROWS, GL11.GL_UNPACK_SKIP_PIXELS};
        private final int[] values = new int[names.length];
        UploadState() {
            for (int i = 0; i < names.length; i++) values[i] = GL11.glGetInteger(names[i]);
            GlStateManager._glBindBuffer(GL21.GL_PIXEL_UNPACK_BUFFER, 0);
            for (int i = 0; i < names.length; i++) RenderSystem.pixelStore(names[i], i == 0 ? 1 : 0);
        }
        @Override public void close() {
            for (int i = 0; i < names.length; i++) RenderSystem.pixelStore(names[i], values[i]);
            GlStateManager._glBindBuffer(GL21.GL_PIXEL_UNPACK_BUFFER, buffer);
            RenderSystem.activeTexture(active); RenderSystem.bindTexture(texture);
        }
    }
}
