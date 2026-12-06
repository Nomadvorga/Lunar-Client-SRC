package dev.lunarmodules.modules.threedskins;

import java.nio.IntBuffer;
import java.util.Objects;

/** C_00448. Pixel tests are deliberately separate from color/texture sampling. */
public interface SkinImage {
    int width();
    int height();
    boolean present(int x, int y);
    boolean opaque(int x, int y);

    /** C_00448.m_01537: the native RGBA8 readback stores alpha in the low byte. */
    static SkinImage rgba8(int width, int height, IntBuffer pixels) {
        Objects.requireNonNull(pixels);
        return new SkinImage() {
            public int width() { return width; }
            public int height() { return height; }
            public boolean present(int x, int y) { return (pixels.get(width * y + x) & 255) != 0; }
            public boolean opaque(int x, int y) { return (pixels.get(width * y + x) & 255) == 255; }
        };
    }

    /** Explicit conversion for JDK image data; never treat ARGB as native RGBA8. */
    static SkinImage argb(int width, int height, int[] pixels) {
        Objects.requireNonNull(pixels);
        return new SkinImage() {
            private int alpha(int x, int y) {
                if (x < 0 || y < 0 || x >= width || y >= height) throw new IndexOutOfBoundsException(x + "," + y);
                return pixels[width * y + x] >>> 24;
            }
            public int width() { return width; }
            public int height() { return height; }
            public boolean present(int x, int y) { return alpha(x, y) != 0; }
            public boolean opaque(int x, int y) { return alpha(x, y) == 255; }
        };
    }
}
