package dev.renderhud.menu;

/** Original WebOSR uses premultiplied BGRA; NativeImage.setColorArgb uses straight ARGB. */
public final class WebFrameColors {
    private WebFrameColors() {}
    public static int straightArgb(int color) {
        int a = color >>> 24;
        if (a == 0) return 0;
        if (a == 255) return color;
        int r = Math.min(255, (((color >>> 16) & 255) * 255 + a / 2) / a);
        int g = Math.min(255, (((color >>> 8) & 255) * 255 + a / 2) / a);
        int b = Math.min(255, ((color & 255) * 255 + a / 2) / a);
        return a << 24 | r << 16 | g << 8 | b;
    }
}
