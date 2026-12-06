package dev.lunarmodules.modules.potioneffects;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.HudColor;

/** C_02748 text, background and border operations; coordinates precede any HUD scale. */
final class ColorPainter {
    private ColorPainter() {}

    static void text(HudCanvas c, String value, float x, float y, int fallback, HudColor effect, boolean shadow) {
        if (value == null) return;
        if (effect == null || !effect.animated()) {
            c.drawText(value, x, y, alpha(sample(effect, fallback, x + y)), shadow);
            return;
        }
        float cursor = x;
        for (char ch : value.replaceAll("(?i)§[0-9a-fklmnor]", "").toCharArray()) {
            cursor = c.drawText(String.valueOf(ch), cursor, y, alpha(effect.at(cursor + y)), shadow);
            if (shadow) cursor--;
        }
    }
    private static int alpha(int color) { return color >>> 24 < 4 ? color & 0xffffff | 4 << 24 : color; }

    static void background(HudCanvas c, float x, float y, float w, float h, int fallback, HudColor effect) {
        // Original m_12801 uses WIDTH for both endpoint offsets, even on a nonsquare HUD.
        int first = sample(effect, fallback, x + w + y), second = sample(effect, fallback, x + (y + w));
        c.gradient(x, y, w, h, first, second, second, first);
    }

    static void border(HudCanvas c, float x, float y, float w, float h, float thickness, int fallback,
                       HudColor effect, float sampleX, float sampleY, float sampleWidth, float sampleHeight) {
        float t = thickness * 2;
        if (effect == null || !effect.animated()) {
            int color = sample(effect, fallback, 0);
            c.fill(x - t, y - t, w + 2 * t, t, color); c.fill(x - t, y + h, w + 2 * t, t, color);
            c.fill(x - t, y, t, h, color); c.fill(x + w, y, t, h, color);
            return;
        }
        // Minimal tiles all use this frame's component origin and PREVIOUS component dimensions.
        float x0 = sampleX - thickness, y0 = sampleY - thickness;
        float x1 = sampleX + sampleWidth + thickness, y1 = sampleY + sampleHeight + thickness;
        int tl = effect.at(x0 + y1), tr = effect.at(x1 + y1);
        int br = effect.at(x1 + y0), bl = effect.at(x0 + y0);
        quad(c, x - t, y - t, w + 2 * t, t, x, y, w, h, tl, tr, br, bl);
        quad(c, x - t, y + h, w + 2 * t, t, x, y, w, h, tl, tr, br, bl);
        quad(c, x - t, y, t, h, x, y, w, h, tl, tr, br, bl);
        quad(c, x + w, y, t, h, x, y, w, h, tl, tr, br, bl);
    }

    private static int sample(HudColor effect, int fallback, float position) { return effect == null ? fallback : effect.at(position); }
    private static void quad(HudCanvas c, float x, float y, float w, float h, float bx, float by, float bw, float bh,
                             int tl, int tr, int br, int bl) {
        c.gradient(x, y, w, h,
                bilinear(tl, tr, br, bl, (x - bx) / bw, (y - by) / bh),
                bilinear(tl, tr, br, bl, (x + w - bx) / bw, (y - by) / bh),
                bilinear(tl, tr, br, bl, (x + w - bx) / bw, (y + h - by) / bh),
                bilinear(tl, tr, br, bl, (x - bx) / bw, (y + h - by) / bh));
    }
    private static int bilinear(int tl, int tr, int br, int bl, float x, float y) { return lerp(lerp(tl, tr, x), lerp(bl, br, x), y); }
    private static int lerp(int start, int end, float amount) {
        int result = 0;
        for (int shift = 0; shift < 32; shift += 8) {
            float a = (start >>> shift & 255) * .003921569f, b = (end >>> shift & 255) * .003921569f;
            float v = amount >= 1 ? b : amount <= 0 ? a : a + (b - a) * amount;
            result |= ((int) (v * 255 + .5f) & 255) << shift;
        }
        return result;
    }
}
