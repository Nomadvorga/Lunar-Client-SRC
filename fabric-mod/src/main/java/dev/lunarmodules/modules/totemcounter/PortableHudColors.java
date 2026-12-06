package dev.lunarmodules.modules.totemcounter;

import dev.lunarmodules.core.HudColor;
import java.util.regex.Pattern;
import static dev.lunarmodules.modules.totemcounter.TotemCounterModule.*;

/**
 * The Totem HUD's C_02748 call paths, using shared portable color sampling.
 * Each nullable effect represents m_12771; configured ARGB remains get().
 * Rich component serialization/measurement and font drawing stay on Canvas.
 */
public final class PortableHudColors implements HudColors {
    private static final Pattern FORMATTING = Pattern.compile("(?i)§[0-9A-FK-OR]");
    private final HudColor background, border, iconCount, bracket;

    public PortableHudColors(HudColor background, HudColor border, HudColor iconCount, HudColor bracket) {
        this.background = background;
        this.border = border;
        this.iconCount = iconCount;
        this.bracket = bracket;
    }

    private static int sample(HudColor effect, int configuredArgb, float position) {
        return effect == null ? configuredArgb : effect.at(position);
    }

    private static int fontAlpha(int argb) {
        return (argb >>> 24) < 4 ? (argb & 0xffffff) | (4 << 24) : argb;
    }

    @Override public int bracketRgb(int configuredArgb) {
        // C_04338's component branch m_24464 samples each bracket at zero.
        return fontAlpha(sample(bracket, configuredArgb, 0)) & 0xffffff;
    }

    @Override public void background(Canvas canvas, int configuredArgb, float x, float y, float width, float height) {
        // m_12801 -> m_12802: y + WIDTH is intentional, even on a nonsquare HUD.
        // Keep both calls and their float association; the clock can advance between calls.
        int first = sample(background, configuredArgb, (x + width) + y);
        int second = sample(background, configuredArgb, x + (y + width));
        float left = Math.min(x, x + width), top = Math.min(y, y + height);
        // m_09605 emits BL/BR/TL, TL/BR/TR: the shared diagonal is TL -> BR.
        canvas.gradient(left, top, Math.max(x, x + width), Math.max(y, y + height),
                first, second, second, first, true);
    }

    @Override public void border(Canvas canvas, int configuredArgb, float x, float y,
                                 float width, float height, float thickness) {
        border(canvas, configuredArgb, x, y, width, height, thickness, new HudBounds(x, y, width, height));
    }

    @Override public void border(Canvas canvas, int configuredArgb, float x, float y, float width, float height,
                                 float thickness, HudBounds sourceBounds) {
        if (border == null || !border.animated()) {
            // m_12805 -> m_12806 -> m_12807 returns get(), without sampling m_12771.
            SOLID_HUD_COLORS.border(canvas, configuredArgb, x, y, width, height, thickness);
            return;
        }
        // m_12807's intermediate bounds come from C_03063, NOT the draw rectangle.
        float x0 = sourceBounds.x() - thickness, y0 = sourceBounds.y() - thickness;
        float x1 = sourceBounds.x() + sourceBounds.width() + thickness;
        float y1 = sourceBounds.y() + sourceBounds.height() + thickness;
        // m_12803 array order, as consumed (without reordering) by m_09607.
        int c0 = border.at(x0 + y1), c1 = border.at(x1 + y1);
        int c2 = border.at(x1 + y0), c3 = border.at(x0 + y0);
        float t = thickness * 2.0f; // m_09606's geometry expands by twice the option.
        float left = x - t, right = x + width + t;
        float top = y - t, bottom = y + height + t;
        // Every m_09606 strip emits TL/BL/BR, BR/TR/TL (the same TL -> BR diagonal).
        quad(canvas, left, top, right, y, x, y, width, height, c0, c1, c2, c3, true);
        quad(canvas, left, y + height, right, bottom, x, y, width, height, c0, c1, c2, c3, true);
        quad(canvas, left, y, x, y + height, x, y, width, height, c0, c1, c2, c3, true);
        quad(canvas, x + width, y, right, y + height, x, y, width, height, c0, c1, c2, c3, true);
    }

    private static void quad(Canvas canvas, float left, float top, float right, float bottom,
                             float baseX, float baseY, float baseWidth, float baseHeight,
                             int c0, int c1, int c2, int c3, boolean diagonalTopLeftToBottomRight) {
        canvas.gradient(left, top, right, bottom,
                vertex(c0, c1, c2, c3, (left - baseX) / baseWidth, (top - baseY) / baseHeight),
                vertex(c0, c1, c2, c3, (right - baseX) / baseWidth, (top - baseY) / baseHeight),
                vertex(c0, c1, c2, c3, (right - baseX) / baseWidth, (bottom - baseY) / baseHeight),
                vertex(c0, c1, c2, c3, (left - baseX) / baseWidth, (bottom - baseY) / baseHeight),
                diagonalTopLeftToBottomRight);
    }

    /** C_02046.m_09607: two clamped horizontal lerps, then a clamped vertical lerp. */
    private static int vertex(int c0, int c1, int c2, int c3, float x, float y) {
        return lerp(lerp(c0, c1, x), lerp(c3, c2, x), y);
    }

    /** C_04929.m_26627 -> m_26601: normalized float channels, round +.5, mask. */
    private static int lerp(int start, int end, float amount) {
        int result = 0;
        for (int shift = 0; shift < 32; shift += 8) {
            float a = (start >>> shift & 255) * 0.003921569f;
            float b = (end >>> shift & 255) * 0.003921569f;
            float value = amount >= 1 ? b : amount <= 0 ? a : a + (b - a) * amount;
            result |= ((int) (value * 255.0f + 0.5f) & 255) << shift;
        }
        return result;
    }

    @Override public void iconCount(Canvas canvas, Component value, float x, float y, int configuredArgb, boolean shadow) {
        drawIconText(canvas, canvas.legacyString(value), x, y, configuredArgb, shadow);
    }

    /** m_12797(..., null) -> m_12796; returns the actual final bridge endpoint. */
    public float drawIconText(Canvas canvas, String value, float x, float y, int configuredArgb, boolean shadow) {
        if (value == null) return x;
        if (iconCount == null || !iconCount.animated()) {
            return canvas.drawLegacyString(value, x, y,
                    fontAlpha(sample(iconCount, configuredArgb, x + y)), shadow);
        }
        float cursor = x;
        for (char character : FORMATTING.matcher(value).replaceAll("").toCharArray()) {
            cursor = canvas.drawLegacyString(String.valueOf(character), cursor, y,
                    fontAlpha(iconCount.at(cursor + y)), shadow);
            if (shadow) cursor--;
        }
        return cursor;
    }
}
