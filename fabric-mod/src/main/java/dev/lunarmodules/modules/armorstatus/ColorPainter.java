package dev.lunarmodules.modules.armorstatus;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.HudColor;

/** C_02748.m_12796: absolute-position color sampling and actual font-returned advances. */
final class ColorPainter {
    private ColorPainter() {}

    static void text(HudCanvas canvas, String value, float x, float y, int fallback, HudColor effect, boolean shadow) {
        if (value == null) return;
        if (effect == null || !effect.animated()) {
            canvas.drawText(value, x, y, alpha(effect == null ? fallback : effect.at(x + y)), shadow);
            return;
        }
        float cursor = x;
        for (char ch : value.replaceAll("(?i)§[0-9a-fklmnor]", "").toCharArray()) {
            cursor = canvas.drawText(String.valueOf(ch), cursor, y, alpha(effect.at(cursor + y)), shadow);
            if (shadow) cursor--;
        }
    }

    private static int alpha(int color) {
        return color >>> 24 < 4 ? color & 0xffffff | 4 << 24 : color;
    }
}
