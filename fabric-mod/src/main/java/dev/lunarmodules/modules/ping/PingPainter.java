package dev.lunarmodules.modules.ping;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.HudColor;
import dev.lunarmodules.core.HudPlacement;
import dev.lunarmodules.core.HudSettings;

/** C_02748 rectangle/bar color sampling in the original coordinate spaces. */
final class PingPainter {
    private PingPainter() {}
    private static int color(HudColor effect, int fallback, float position) {
        return effect == null ? fallback : effect.at(position);
    }
    private static int darken(int color) { return (color & 16579836) >> 2 | color & 0xff000000; }

    static void bar(HudCanvas canvas, int index, int fallback, HudColor effect, boolean shadow) {
        float x = index * 2;
        float height = 2 + index;
        float y = 7 - height;
        // m_12800 receives (index*2, 7, 1, -(2+index)) before the 2x matrix.
        if (shadow) {
            int left = darken(color(effect, fallback, index * 2 + 10));
            int right = darken(color(effect, fallback, index + 7));
            canvas.gradient(x + 1, y + 1, 1, height, left, right, right, left);
        }
        int left = color(effect, fallback, index * 2 + 8);
        int right = color(effect, fallback, index + 5);
        canvas.gradient(x, y, 1, height, left, right, right, left);
    }

    static void background(HudCanvas canvas, HudSettings settings, HudPlacement p) {
        if (!settings.background) return;
        int left = color(settings.backgroundColorEffect, settings.backgroundColor, p.x() + p.width() + p.y());
        int right = color(settings.backgroundColorEffect, settings.backgroundColor, p.x() + (p.y() + p.width()));
        canvas.gradient(p.x(), p.y(), p.width(), p.height(), left, right, right, left);
    }

    static void border(HudCanvas canvas, HudSettings settings, HudPlacement p) {
        float width = p.width(), height = p.height(), t = settings.borderThickness * 2;
        // m_09606 constructs these endpoints before drawing or interpolating colors.
        float x0 = p.x() - t, x1 = p.x(), x2 = p.x() + width, x3 = p.x() + width + t;
        float y0 = p.y() - t, y1 = p.y(), y2 = p.y() + height, y3 = p.y() + height + t;
        if (settings.borderColorEffect == null || !settings.borderColorEffect.animated()) {
            int argb = color(settings.borderColorEffect, settings.borderColor, p.x() + p.y());
            canvas.fill(x0, y0, x3 - x0, y1 - y0, argb);
            canvas.fill(x0, y2, x3 - x0, y3 - y2, argb);
            canvas.fill(x0, y1, x1 - x0, y2 - y1, argb);
            canvas.fill(x2, y1, x3 - x2, y2 - y1, argb);
        } else {
            float border = settings.borderThickness;
            float sampleX0 = p.x() - border, sampleY0 = p.y() - border;
            float sampleX1 = p.x() + width + border, sampleY1 = p.y() + height + border;
            int tl = settings.borderColorEffect.at(sampleX0 + sampleY1);
            int tr = settings.borderColorEffect.at(sampleX1 + sampleY1);
            int br = settings.borderColorEffect.at(sampleX1 + sampleY0);
            int bl = settings.borderColorEffect.at(sampleX0 + sampleY0);
            quad(canvas, x0, y0, x3, y1, p, tl, tr, br, bl);
            quad(canvas, x0, y2, x3, y3, p, tl, tr, br, bl);
            quad(canvas, x0, y1, x1, y2, p, tl, tr, br, bl);
            quad(canvas, x2, y1, x3, y2, p, tl, tr, br, bl);
        }
    }
    private static void quad(HudCanvas canvas, float x0, float y0, float x1, float y1,
                             HudPlacement base, int tl, int tr, int br, int bl) {
        float u0 = (x0 - base.x()) / base.width(), u1 = (x1 - base.x()) / base.width();
        float v0 = (y0 - base.y()) / base.height(), v1 = (y1 - base.y()) / base.height();
        canvas.gradient(x0, y0, x1 - x0, y1 - y0,
                bilinear(tl, tr, br, bl, u0, v0), bilinear(tl, tr, br, bl, u1, v0),
                bilinear(tl, tr, br, bl, u1, v1), bilinear(tl, tr, br, bl, u0, v1));
    }
    private static int bilinear(int tl, int tr, int br, int bl, float x, float y) {
        return lerp(lerp(tl, tr, x), lerp(bl, br, x), y);
    }
    private static int lerp(int from, int to, float amount) {
        int result = 0;
        for (int shift = 0; shift < 32; shift += 8) {
            float a = (from >>> shift & 255) * 0.003921569f;
            float b = (to >>> shift & 255) * 0.003921569f;
            float value = amount >= 1 ? b : amount <= 0 ? a : a + (b - a) * amount;
            result |= ((int) (value * 255 + 0.5f) & 255) << shift;
        }
        return result;
    }
}
