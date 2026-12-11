package dev.renderhud.cosmetics.elytra;

import java.util.Arrays;
import java.util.Objects;

/** Immutable, row-major, straight-alpha pixels. ARGB ints are 0xAARRGGBB; RGBA bytes are R,G,B,A. */
public final class ElytraImage {
    private final int width;
    private final int height;
    private final int[] pixels;

    public ElytraImage(int width, int height, int[] argb) {
        this(width, height, argb, true);
    }

    private ElytraImage(int width, int height, int[] argb, boolean copy) {
        if (width <= 0 || height <= 0 || (long)width * height > Integer.MAX_VALUE)
            throw new IllegalArgumentException("Invalid image dimensions");
        if (Objects.requireNonNull(argb, "argb").length != width * height)
            throw new IllegalArgumentException("ARGB length does not match image dimensions");
        this.width = width;
        this.height = height;
        pixels = copy ? argb.clone() : argb;
    }

    static ElytraImage owned(int width, int height, int[] pixels) {
        return new ElytraImage(width, height, pixels, false);
    }

    public static ElytraImage fromRgba(int width, int height, byte[] rgba) {
        Objects.requireNonNull(rgba, "rgba");
        if (width <= 0 || height <= 0 || (long)width * height * 4 != rgba.length)
            throw new IllegalArgumentException("RGBA length does not match image dimensions");
        int[] pixels = new int[rgba.length / 4];
        for (int i = 0, p = 0; i < pixels.length; i++, p += 4)
            pixels[i] = (rgba[p + 3] & 255) << 24 | (rgba[p] & 255) << 16
                    | (rgba[p + 1] & 255) << 8 | rgba[p + 2] & 255;
        return owned(width, height, pixels);
    }

    public int width() { return width; }
    public int height() { return height; }
    public int[] argb() { return pixels.clone(); }

    public int pixel(int x, int y) {
        if (x < 0 || x >= width || y < 0 || y >= height) throw new IndexOutOfBoundsException("Pixel outside image");
        return pixels[y * width + x];
    }

    public byte[] rgba() {
        byte[] result = new byte[Math.multiplyExact(pixels.length, 4)];
        for (int i = 0, p = 0; i < pixels.length; i++, p += 4) {
            int color = pixels[i];
            result[p] = (byte)(color >>> 16); result[p + 1] = (byte)(color >>> 8);
            result[p + 2] = (byte)color; result[p + 3] = (byte)(color >>> 24);
        }
        return result;
    }

    public ElytraImage rows(int firstRow, int rowCount) {
        if (firstRow < 0 || rowCount <= 0 || (long)firstRow + rowCount > height)
            throw new IndexOutOfBoundsException("Rows outside image");
        return owned(width, rowCount, Arrays.copyOfRange(pixels, firstRow * width, (firstRow + rowCount) * width));
    }
}
