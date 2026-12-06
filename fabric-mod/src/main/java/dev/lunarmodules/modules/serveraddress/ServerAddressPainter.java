package dev.lunarmodules.modules.serveraddress;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.HudColor;
import dev.lunarmodules.core.HudPlacement;
import dev.lunarmodules.core.HudSettings;

/** C_02748 string/gradient operations for the custom icon-and-string HUD. */
final class ServerAddressPainter {
    private ServerAddressPainter() {}
    private static int color(HudColor effect, int fallback, float x, float y) {
        return effect == null ? fallback : effect.at(x + y);
    }
    private static int textAlpha(int argb) { return (argb >>> 24) < 4 ? argb & 0xffffff | 0x04000000 : argb; }

    static void text(HudCanvas canvas, HudSettings settings, String displayed, float x, float y) {
        boolean brackets = settings.effectiveBrackets();
        boolean animated = settings.textColorEffect != null && settings.textColorEffect.animated();
        if (!brackets && !animated) {
            canvas.text(displayed, x, y, textAlpha(color(settings.textColorEffect, settings.textColor, x, y)), settings.textShadow);
            return;
        }
        if (brackets && settings.textColorEffect != null && settings.textColorEffect == settings.bracketColorEffect) {
            canvas.text(displayed, x, y, textAlpha(settings.textColorEffect.at(x + y)), settings.textShadow);
            return;
        }
        String plain = displayed.replaceAll("(?i)§[0-9A-FK-OR]", "");
        float cursor = x;
        for (int i = 0; i < plain.length(); i++) {
            boolean bracket = brackets && (i == 0 || i == plain.length() - 1);
            String part;
            if (brackets && !bracket && !animated) {
                part = displayed.substring(1, displayed.length() - 1);
                i += plain.length() - 3;
            } else part = String.valueOf(plain.charAt(i));
            int argb = bracket ? color(settings.bracketColorEffect, settings.bracketColor, cursor, y)
                    : color(settings.textColorEffect, settings.textColor, cursor, y);
            cursor = canvas.drawText(part, cursor, y, textAlpha(argb), settings.textShadow);
            if (settings.textShadow) cursor--;
        }
    }

    static void background(HudCanvas canvas, HudSettings settings, HudPlacement p, float x, float width) {
        float y = p.y(), height = p.height();
        int a = color(settings.backgroundColorEffect, settings.backgroundColor, x + width, y);
        int b = color(settings.backgroundColorEffect, settings.backgroundColor, x, y + width);
        canvas.gradient(x, y, width, height, a, b, b, a);
        if (!settings.border) return;
        float t = settings.borderThickness * 2;
        // Geometry uses m_15191's icon-adjusted bounds; color samples use the HUD owner's bounds.
        float x0 = x - t, x1 = x, x2 = x + width, x3 = x + width + t;
        float y0 = y - t, y1 = y, y2 = y + height, y3 = y + height + t;
        if (settings.borderColorEffect == null || !settings.borderColorEffect.animated()) {
            int argb = color(settings.borderColorEffect, settings.borderColor, p.x(), p.y());
            canvas.fill(x0, y0, x3 - x0, y1 - y0, argb);
            canvas.fill(x0, y2, x3 - x0, y3 - y2, argb);
            canvas.fill(x0, y1, x1 - x0, y2 - y1, argb);
            canvas.fill(x2, y1, x3 - x2, y2 - y1, argb);
        } else {
            float border = settings.borderThickness;
            float sampleX0 = p.x() - border, sampleY0 = p.y() - border;
            float sampleX1 = p.x() + p.width() + border, sampleY1 = p.y() + height + border;
            int tl = settings.borderColorEffect.at(sampleX0 + sampleY1);
            int tr = settings.borderColorEffect.at(sampleX1 + sampleY1);
            int br = settings.borderColorEffect.at(sampleX1 + sampleY0);
            int bl = settings.borderColorEffect.at(sampleX0 + sampleY0);
            HudPlacement bounds = new HudPlacement(x, y, p.scale(), width, height);
            quad(canvas, x0, y0, x3, y1, bounds, tl, tr, br, bl);
            quad(canvas, x0, y2, x3, y3, bounds, tl, tr, br, bl);
            quad(canvas, x0, y1, x1, y2, bounds, tl, tr, br, bl);
            quad(canvas, x2, y1, x3, y2, bounds, tl, tr, br, bl);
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
