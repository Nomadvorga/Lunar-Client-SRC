package dev.renderhud.client.web;

import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/** Original TextureHandler contract: upload(id, full bitmap, x, y, width, height, rowBytes). */
final class SoftwareTextures {
    private final Map<Integer, Surface> textures = new HashMap<>();
    private int nextId = 1;
    private long sequence;

    Object proxy(WebOsrRuntime runtime) {
        return runtime.proxy("TextureHandler", (p, method, a) -> {
            synchronized (this) {
                return switch (method.getName()) {
                    case "createTexture" -> create((int) a[0], (int) a[1]);
                    case "resizeTexture" -> {
                        textures.put((int) a[0], new Surface((int) a[1], (int) a[2]));
                        yield null;
                    }
                    case "uploadTexture" -> {
                        upload((int) a[0], (ByteBuffer) a[1], (int) a[2], (int) a[3],
                                (int) a[4], (int) a[5], (int) a[6]);
                        yield null;
                    }
                    case "readTexture" -> {
                        read((int) a[0], (ByteBuffer) a[1], (int) a[2], (int) a[3], (int) a[4]);
                        yield null;
                    }
                    case "deleteTexture" -> { textures.remove((int) a[0]); yield null; }
                    default -> throw new UnsupportedOperationException(method.toString());
                };
            }
        });
    }

    synchronized int create(int width, int height) {
        int id = nextId++;
        textures.put(id, new Surface(width, height));
        return id;
    }

    synchronized void upload(int id, ByteBuffer source, int x, int y, int width, int height, int rowBytes) {
        Surface surface = require(id);
        if (width == 0 || height == 0) return;
        if (x < 0 || y < 0 || width < 0 || height < 0 || x + (long) width > surface.width
                || y + (long) height > surface.height || rowBytes < (x + (long) width) * 4
                || (y + (long) height - 1) * rowBytes + (x + (long) width) * 4 > source.capacity()) {
            throw new IllegalArgumentException("Invalid original WebOSR dirty rectangle / stride");
        }
        ByteBuffer input = source.duplicate().clear();
        for (int row = 0; row < height; row++) {
            input.get((y + row) * rowBytes + x * 4, surface.pixels,
                    ((y + row) * surface.width + x) * 4, width * 4);
        }
        surface.sequence = ++sequence;
    }

    private void read(int id, ByteBuffer target, int width, int height, int rowBytes) {
        Surface surface = require(id);
        if (width != surface.width || height != surface.height || rowBytes < width * 4
                || (long) rowBytes * height > target.capacity()) {
            throw new IllegalArgumentException("Invalid WebOSR readTexture dimensions");
        }
        ByteBuffer output = target.duplicate().clear();
        for (int row = 0; row < height; row++) output.put(row * rowBytes, surface.pixels, row * width * 4, width * 4);
    }

    synchronized Optional<WebOsrBackend.PixelFrame> copy(int id) {
        Surface surface = textures.get(id);
        if (surface == null || surface.sequence == 0) return Optional.empty();
        return Optional.of(new WebOsrBackend.PixelFrame(surface.width, surface.height, surface.width * 4,
                surface.sequence, ByteBuffer.wrap(surface.pixels.clone()).asReadOnlyBuffer()));
    }

    synchronized void clear() { textures.clear(); }

    private Surface require(int id) {
        Surface surface = textures.get(id);
        if (surface == null) throw new IllegalArgumentException("Unknown WebOSR software texture: " + id);
        return surface;
    }

    private static final class Surface {
        final int width;
        final int height;
        final byte[] pixels;
        long sequence;

        Surface(int width, int height) {
            WebOsrBackend.checkSize(width, height);
            this.width = width;
            this.height = height;
            pixels = new byte[Math.multiplyExact(Math.multiplyExact(width, height), 4)];
        }
    }
}
