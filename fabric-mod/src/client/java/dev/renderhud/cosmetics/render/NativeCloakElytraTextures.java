package dev.renderhud.cosmetics.render;

import dev.renderhud.cosmetics.catalog.CosmeticCatalog;
import dev.renderhud.cosmetics.elytra.CloakElytraAnimation;
import dev.renderhud.cosmetics.elytra.CloakElytraConverter;
import dev.renderhud.cosmetics.elytra.ElytraImage;
import net.minecraft.client.texture.NativeImage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** One selected cloak, one CPU conversion at a time; no GL calls on the lazy worker thread. */
final class NativeCloakElytraTextures implements AutoCloseable {
    private static final long MAX_ATLAS_BYTES = 128L * 1024 * 1024;
    private static final long MAX_WORK_BYTES = 256L * 1024 * 1024;
    private record Converted(CloakElytraConverter.Atlas atlas, CloakElytraAnimation clock) {}
    private final CosmeticCatalog catalog;
    private ExecutorService executor;
    private CompletableFuture<Converted> pending;
    private String pendingKey, selectedKey, failedKey;
    private Converted selected;
    private long lastTextureTick = Long.MIN_VALUE;

    NativeCloakElytraTextures(CosmeticCatalog catalog) { this.catalog = catalog; }

    NativeCosmeticTextures.Texture resolve(CosmeticResources.Resolved cosmetic, NativeCosmeticTextures textures) throws IOException {
        String key = cosmetic.texture() + ":" + cosmetic.entry().animated();
        if (pending != null && pending.isDone()) {
            try {
                var result = pending.join();
                if (key.equals(pendingKey)) { selected = result; selectedKey = key; lastTextureTick = Long.MIN_VALUE; }
            } catch (CompletionException failure) {
                if (key.equals(pendingKey)) {
                    failedKey = key;
                    throw new IOException("Cloak-to-elytra conversion failed: " + cosmetic.texture(), failure.getCause());
                }
            } finally { pending = null; pendingKey = null; }
        }
        if (!key.equals(selectedKey)) {
            selected = null; selectedKey = null;
            if (pending == null && !key.equals(failedKey)) {
                if (executor == null) executor = Executors.newSingleThreadExecutor(task -> {
                    var thread = new Thread(task, "renderhud-cloak-elytra"); thread.setDaemon(true); return thread;
                });
                pendingKey = key;
                pending = CompletableFuture.supplyAsync(() -> {
                    try { return convert(cosmetic); }
                    catch (IOException failure) { throw new CompletionException(failure); }
                }, executor);
            }
            return null;
        }
        long now = System.currentTimeMillis(), tick = now / 50;
        if (selected.clock() != null && lastTextureTick != tick) {
            selected.clock().update(now); lastTextureTick = tick;
        }
        var atlas = selected.atlas();
        int frame = selected.clock() == null ? 0 : selected.clock().frame() % atlas.frameCount();
        int width = atlas.frameWidth(), height = atlas.frameHeight(), sourceY = frame * height;
        return textures.upload("elytra:" + key + "#" + frame, width, height, image -> {
            // The immutable atlas stays cached; no detached frame/pixel arrays are allocated per draw.
            for (int y = 0; y < height; y++) for (int x = 0; x < width; x++)
                image.setColorArgb(x, y, atlas.image().pixel(x, sourceY + y));
        });
    }

    private Converted convert(CosmeticResources.Resolved cosmetic) throws IOException {
        String resource = cosmetic.texture();
        catalog.readAsset(resource); // Verify unchanged original bytes as well as the PNG derivative.
        byte[] encoded = catalog.readTexture(resource);
        var header = ByteBuffer.wrap(encoded).order(ByteOrder.BIG_ENDIAN);
        if (encoded.length < 24 || header.getLong() != 0x89504e470d0a1a0aL || header.getInt() != 13
                || header.getInt() != 0x49484452) throw new IOException("Cloak-to-elytra source is not PNG");
        int width = header.getInt(), height = header.getInt();
        boolean animated = cosmetic.entry().animated();
        CloakElytraAnimation clock = null;
        if (animated) {
            String metadata = new String(catalog.readAsset(resource + ".mcmeta"), StandardCharsets.UTF_8);
            clock = new CloakElytraAnimation(CloakElytraAnimation.decodeVertical(metadata, width), height);
        }
        reserve(width, height, animated, clock == null ? 1 : clock.frameCount());
        try (var source = NativeImage.read(encoded)) {
            if (source.getWidth() != width || source.getHeight() != height) throw new IOException("Cloak PNG dimensions changed");
            var input = new ElytraImage(width, height, source.copyPixelsArgb());
            var atlas = animated ? CloakElytraConverter.convertAnimated(input, clock.frameCount())
                    : CloakElytraConverter.convertStatic(input);
            if ((long) atlas.image().width() * atlas.image().height() * 4 > MAX_ATLAS_BYTES)
                throw new IOException("Converted elytra atlas exceeds CPU budget");
            return new Converted(atlas, clock);
        }
    }

    /** Bound native decode, immutable input copies, converter working arrays and retained output. */
    static void reserve(int width, int height, boolean animated, int frames) throws IOException {
        if (width <= 0 || height <= 0 || frames <= 0) throw new IOException("Invalid cloak dimensions");
        long pixels = (long) width * height;
        if (pixels > MAX_ATLAS_BYTES / 4) throw new IOException("Cloak source exceeds decode budget");
        long sourceBytes = pixels * 4;
        float aspect = (float) width / height;
        int scale = width / (animated || (double) aspect < 1.9 || (double) aspect > 2.1 ? 22 : 64);
        if (scale <= 0) throw new IOException("Cloak source is undersized");
        if ((long) height / frames < 17L * scale || width < 13L * scale)
            throw new IOException("Cloak frame cannot contain the original conversion regions");
        long rawBytes = 64L * scale * 32 * scale * frames * 4;
        // LOW can create an additional output while raw and immutable source copies are alive.
        if (rawBytes > MAX_WORK_BYTES || 4 * sourceBytes + 2 * rawBytes > MAX_WORK_BYTES)
            throw new IOException("Cloak-to-elytra conversion exceeds working budget");
    }

    @Override public void close() {
        selected = null; selectedKey = failedKey = pendingKey = null;
        if (pending != null) pending.cancel(false);
        pending = null;
        if (executor != null) executor.shutdownNow();
        executor = null;
    }
}
