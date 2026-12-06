package dev.lunarmodules.modules.overlaymod;

import java.util.Objects;

/** Portable ARGB image corresponding to C_02837.C_02838, including animated strips. */
public final class TextureImage {
    private final String name, resourcePath;
    private final int width, height;
    private final int[] pixels;
    public TextureImage(String name, String resourcePath, int width, int height, int[] argb) {
        this.name = Objects.requireNonNull(name);
        this.resourcePath = Objects.requireNonNull(resourcePath);
        if (width <= 0 || height <= 0 || Math.multiplyExact(width, height) != argb.length)
            throw new IllegalArgumentException("Invalid image dimensions");
        this.width = width; this.height = height; this.pixels = argb.clone();
    }
    public String name() { return name; }
    public String resourcePath() { return resourcePath; }
    public int width() { return width; }
    public int height() { return height; }
    public int get(int x, int y) { return pixels[index(x, y)]; }
    public void set(int x, int y, int argb) { pixels[index(x, y)] = argb; }
    public int[] pixels() { return pixels.clone(); }
    private int index(int x, int y) {
        if (x < 0 || y < 0 || x >= width || y >= height) throw new IndexOutOfBoundsException(x + "," + y);
        return y * width + x;
    }
}
