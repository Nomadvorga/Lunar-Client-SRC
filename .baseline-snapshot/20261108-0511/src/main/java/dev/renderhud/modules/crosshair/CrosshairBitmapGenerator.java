package dev.renderhud.modules.crosshair;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

/** Exact SIMPLE/PRESET/CUSTOM bitmap and outline construction from the readable Lunar source. */
public final class CrosshairBitmapGenerator {
    public static final int SIMPLE_BITMAP_SIZE = 111;
    public static final int CUSTOM_BITMAP_SIZE = 37;
    public static final int OUTLINE_SCALE = 25;
    public static final int OUTLINE_SIZE = 39 * OUTLINE_SCALE;

    private CrosshairBitmapGenerator() { }

    public static BufferedImage bitmap(CrosshairSettings settings) {
        settings.normalize();
        if (settings.mode != CrosshairSettings.Mode.SIMPLE) {
            BufferedImage image = new BufferedImage(CUSTOM_BITMAP_SIZE, CUSTOM_BITMAP_SIZE, BufferedImage.TYPE_INT_ARGB);
            for (int i = 0; i < settings.customBitmap.length; i++) {
                if (settings.customBitmap[i]) image.setRGB(i % CUSTOM_BITMAP_SIZE, i / CUSTOM_BITMAP_SIZE, 0xFFFFFFFF);
            }
            return image;
        }
        BufferedImage image = new BufferedImage(SIMPLE_BITMAP_SIZE, SIMPLE_BITMAP_SIZE, BufferedImage.TYPE_INT_ARGB);
        int ceilHalf = (int) Math.ceil(settings.thickness * 3 / 2.0f - .5f);
        int floorHalf = (int) Math.floor(settings.thickness * 3 / 2.0f - .5f);
        if (settings.dot) {
            if (settings.dotSize == 1) {
                set(image, 0, 0);
            } else {
                int dotCeil = (int) Math.ceil(settings.dotSize / 2.0f - .5f);
                int dotFloor = (int) Math.floor(settings.dotSize / 2.0f - .5f);
                for (int x = -dotCeil; x <= dotFloor; x++) {
                    for (int y = -dotCeil; y <= dotFloor; y++) set(image, x, y);
                }
            }
        }
        for (int y = -floorHalf; y <= ceilHalf; y++) {
            int gap = settings.gap * 3;
            for (int x = 1; x <= settings.width * 3; x++) {
                set(image, -x - gap - floorHalf, y);
                set(image, x + gap + ceilHalf, y);
            }
            for (int x = 1; x <= settings.height * 3; x++) {
                set(image, y, -x - gap - floorHalf);
                set(image, y, x + gap + ceilHalf);
            }
        }
        return image;
    }

    public static BufferedImage outline(CrosshairSettings settings) {
        if (!settings.outline || settings.outlineThickness <= 0) return null;
        BufferedImage source = bitmap(settings);
        float f = settings.outlineThickness * .8f + .2f;
        int n = 25, size = 39 * n, inner = 37 * n;
        int low = (int) Math.ceil((1 - f) * n), high = n + (int) Math.floor(f * n);
        BufferedImage expanded = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = expanded.createGraphics();
        try {
            g.drawImage(source, low, low, inner + low, inner + low, 0, 0, source.getWidth(), source.getHeight(), null);
            g.drawImage(source, low, high, inner + low, inner + high, 0, 0, source.getWidth(), source.getHeight(), null);
            g.drawImage(source, high, low, inner + high, inner + low, 0, 0, source.getWidth(), source.getHeight(), null);
            g.drawImage(source, high, high, inner + high, inner + high, 0, 0, source.getWidth(), source.getHeight(), null);
            g.drawImage(source, n, low, inner + n, inner + low, 0, 0, source.getWidth(), source.getHeight(), null);
            g.drawImage(source, n, high, inner + n, inner + high, 0, 0, source.getWidth(), source.getHeight(), null);
            g.drawImage(source, low, n, inner + low, inner + n, 0, 0, source.getWidth(), source.getHeight(), null);
            g.drawImage(source, high, n, inner + high, inner + n, 0, 0, source.getWidth(), source.getHeight(), null);
        } finally { g.dispose(); }
        BufferedImage center = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        g = center.createGraphics();
        try { g.drawImage(source, n, n, inner + n, inner + n, 0, 0, source.getWidth(), source.getHeight(), null); }
        finally { g.dispose(); }
        for (int x = 0; x < size; x++) for (int y = 0; y < size; y++) {
            if (center.getRGB(x, y) != 0xFFFFFFFF) expanded.setRGB(x, y, 0);
        }
        return expanded;
    }

    private static void set(BufferedImage image, int x, int y) {
        int center = SIMPLE_BITMAP_SIZE / 2;
        x += center; y += center;
        if (x >= 0 && x < SIMPLE_BITMAP_SIZE && y >= 0 && y < SIMPLE_BITMAP_SIZE) image.setRGB(x, y, 0xFFFFFFFF);
    }
}
