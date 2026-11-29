package dev.renderhud.modules.crosshair;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;

import java.awt.image.BufferedImage;
import java.util.Locale;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * Lunar's lazy {@code lunar:custom_crosshair_<id>} texture: built on first use after a reload; the async
 * variant (outline) waits for 500 ms of quiet before rebuilding off-thread.
 */
public final class CrosshairTextureLifecycle implements AutoCloseable {
    private static final long ASYNC_DEBOUNCE_MS = 500L;

    private final MinecraftClient client;
    private final Identifier id;
    private final Supplier<BufferedImage> source;
    private final boolean async;
    private volatile BufferedImage image;
    private boolean loaded;
    private boolean pending = true;
    private boolean building;
    private long reloadedAt = -1L;

    public CrosshairTextureLifecycle(MinecraftClient client, String id, Supplier<BufferedImage> source, boolean async) {
        this.client = client;
        this.id = Identifier.of("lunar", "custom_crosshair_" + id.toLowerCase(Locale.ROOT));
        this.source = source;
        this.async = async;
    }

    public Identifier id() { return id; }

    public void reload() {
        reloadedAt = System.currentTimeMillis();
        settle();
    }

    /** Drops the texture; the next {@link #texture()} rebuilds it. */
    public void destroy() {
        reloadedAt = -1L;
        pending = true;
        building = false;
        image = null;
        if (loaded) {
            client.getTextureManager().destroyTexture(id);
            loaded = false;
        }
    }

    public Optional<Identifier> texture() {
        return ready() ? Optional.of(id) : Optional.empty();
    }

    private void settle() {
        if (reloadedAt == -1L || building) return;
        if (!async || System.currentTimeMillis() - reloadedAt >= ASYNC_DEBOUNCE_MS) {
            reloadedAt = -1L;
            pending = true;
        }
    }

    private boolean ready() {
        if (!building) {
            settle();
            if (pending) {
                pending = false;
                building = true;
                if (async) {
                    Util.getMainWorkerExecutor().execute(() -> {
                        image = source.get();
                        client.execute(this::upload);
                    });
                } else {
                    image = source.get();
                    upload();
                }
            }
        }
        return loaded && !building && reloadedAt == -1L;
    }

    private void upload() {
        if (!building) return;
        try {
            if (loaded) {
                client.getTextureManager().destroyTexture(id);
                loaded = false;
            }
            BufferedImage built = image;
            if (built == null) return;
            NativeImage nativeImage = new NativeImage(built.getWidth(), built.getHeight(), true);
            for (int y = 0; y < built.getHeight(); y++) {
                for (int x = 0; x < built.getWidth(); x++) nativeImage.setColorArgb(x, y, built.getRGB(x, y));
            }
            NativeImageBackedTexture texture = new NativeImageBackedTexture(nativeImage);
            texture.setFilter(false, false);
            client.getTextureManager().registerTexture(id, texture);
            loaded = true;
        } finally {
            image = null;
            building = false;
        }
    }

    @Override public void close() { destroy(); }
}
