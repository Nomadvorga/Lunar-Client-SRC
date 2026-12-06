package dev.lunarmodules.render;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.HudColor;
import dev.lunarmodules.core.HudPlacement;
import dev.lunarmodules.core.HudSettings;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/** String specialization of original C_04338, including its scalar/multiline differences. */
public final class TextHudRenderer {
    // Original placement is calculated BEFORE the draw updates width/height.
    // Each settings instance identifies one child HUD; access is on the render thread.
    private record Dimensions(float width, float height, long backgroundRevision) {}
    private final Map<HudSettings, Dimensions> previousDimensions = new WeakHashMap<>();
    public record Layout(HudPlacement placement, String text, float textX, float textY) {}
    public record LinesLayout(HudPlacement placement, List<String> lines, List<Float> textX, float firstY, float step) {}
    private record Measurement(Layout layout, float textWidth, boolean background) {}

    public Layout measure(HudCanvas canvas, HudSettings settings, String value, int viewportWidth, int viewportHeight) {
        Measurement measured = measureValue(canvas, settings, value, viewportWidth, viewportHeight);
        return measured == null ? null : measured.layout();
    }

    private Measurement measureValue(HudCanvas canvas, HudSettings settings, String value, int viewportWidth, int viewportHeight) {
        if (value == null || value.isEmpty()) return null;
        boolean background = settings.effectiveBackground();
        String displayed = settings.effectiveBrackets() ? "[" + value + "]" : value;
        float textWidth = canvas.textWidth(displayed);
        float textHeight = canvas.fontHeight();
        float width = width(settings, background, displayed, textWidth);
        float height = height(settings, background, textHeight);
        HudPlacement placement = placement(settings, viewportWidth, viewportHeight, width, height);
        return new Measurement(new Layout(placement, displayed, textX(settings, width, textWidth, background),
                height / 1.88f - textHeight / 2.0f + 0.5f), textWidth, background);
    }

    public Layout render(HudCanvas canvas, HudSettings settings, String value, int viewportWidth, int viewportHeight) {
        return render(canvas, settings, value, viewportWidth, viewportHeight, settings.textColor);
    }

    public Layout render(HudCanvas canvas, HudSettings settings, String value,
                         int viewportWidth, int viewportHeight, int textColor) {
        return render(canvas, settings, value, viewportWidth, viewportHeight, textColor, settings.textColorEffect);
    }

    /** Select a module-specific full color option without replacing its persistent HUD state. */
    public Layout render(HudCanvas canvas, HudSettings settings, String value,
                         int viewportWidth, int viewportHeight, int textColor, HudColor textColorEffect) {
        Measurement measured = measureValue(canvas, settings, value, viewportWidth, viewportHeight);
        if (measured == null) return null;
        Layout layout = measured.layout();
        HudPlacement p = framePlacement(settings, viewportWidth, viewportHeight,
                layout.placement().width(), layout.placement().height());
        layout = new Layout(p, layout.text(), layout.textX(), layout.textY());
        canvas.push(0, 0, p.scale());
        try {
            background(canvas, settings, p);
            float absoluteX = textX(settings, p.x(), p.width(), measured.textWidth(), measured.background());
            text(canvas, settings, layout.text(), absoluteX, p.y() + layout.textY(), textColor, textColorEffect);
        } finally {
            canvas.pop();
        }
        return layout;
    }

    public LinesLayout renderLines(HudCanvas canvas, HudSettings settings, Iterable<String> values,
                                    int viewportWidth, int viewportHeight) {
        List<String> lines = new ArrayList<>();
        List<Float> widths = new ArrayList<>();
        float maximumWidth = 0.0f;
        String widest = null;
        boolean background = settings.effectiveBackground();
        boolean brackets = settings.effectiveBrackets();
        for (String value : values) {
            String displayed = brackets ? "[" + value + "]" : value;
            lines.add(displayed);
            float width = canvas.textWidth(displayed);
            widths.add(width);
            if (width > maximumWidth) { maximumWidth = width; widest = displayed; }
        }
        if (lines.isEmpty()) return null;
        float step = canvas.fontHeight() + 1.0f;
        float textHeight = 0.0f;
        for (int i = 0; i < lines.size(); i++) textHeight += step;
        float width = width(settings, background, widest, maximumWidth);
        float height = height(settings, background, textHeight);
        HudPlacement p = framePlacement(settings, viewportWidth, viewportHeight, width, height);
        float firstY = height / 2.0f - textHeight / 2.0f + 1.0f;
        List<Float> x = widths.stream().map(w -> textX(settings, width, w, background)).toList();
        canvas.push(0, 0, p.scale());
        try {
            background(canvas, settings, p);
            float y = p.y() + firstY;
            for (int i = 0; i < lines.size(); i++) {
                float absoluteX = textX(settings, p.x(), width, widths.get(i), background);
                text(canvas, settings, lines.get(i), absoluteX, y, settings.textColor, settings.textColorEffect);
                y += step;
            }
        } finally {
            canvas.pop();
        }
        return new LinesLayout(p, List.copyOf(lines), x, firstY, step);
    }

    private static float width(HudSettings settings, boolean background, String text, float measured) {
        return background && (text == null ? settings.staticBackgroundWidth : settings.effectiveStaticWidth(text))
                ? settings.backgroundWidth : measured + (background ? 8.0f : 0.0f);
    }
    private static float height(HudSettings settings, boolean background, float measured) {
        return background && settings.effectiveStaticHeight() ? settings.backgroundHeight : measured + (background ? 8.0f : 0.0f);
    }
    private static HudPlacement placement(HudSettings s, int vw, int vh, float width, float height) {
        HudPlacement p = HudPlacement.calculate(s.anchor, vw, vh, width, height, s.x, s.y, s.scale);
        return s.positionGridFactor > 0 ? p.pixelAligned(s.positionGridFactor) : p;
    }
    private HudPlacement framePlacement(HudSettings s, int vw, int vh, float width, float height) {
        Dimensions previous = previousDimensions.get(s);
        long revision = s.backgroundSizeRevision();
        boolean resized = previous == null ? revision != 0 : previous.backgroundRevision() != revision;
        float oldWidth = resized ? s.backgroundWidth : previous == null ? 0 : previous.width();
        float oldHeight = resized ? s.backgroundHeight : previous == null ? 0 : previous.height();
        HudPlacement position = placement(s, vw, vh, oldWidth, oldHeight);
        previousDimensions.put(s, new Dimensions(width, height, revision));
        return new HudPlacement(position.x(), position.y(), position.scale(), width, height);
    }
    private static float textX(HudSettings s, float width, float measured, boolean background) {
        return textX(s, 0, width, measured, background);
    }
    private static float textX(HudSettings s, float originX, float width, float measured, boolean background) {
        return switch (s.textAlignment) {
            case LEFT -> originX + (background ? 4.0f : 0.0f);
            case CENTER -> originX + width / 2.0f - measured / 2.0f;
            case RIGHT -> originX + width - (background ? 4.0f : 0.0f) - measured;
        };
    }

    private static int sample(HudColor effect, int fallback, float x, float y) {
        return effect == null ? fallback : effect.at(x + y);
    }
    private static int textAlpha(int color) {
        return (color >>> 24) < 4 ? color & 0xFFFFFF | 4 << 24 : color;
    }

    private static void text(HudCanvas canvas, HudSettings s, String displayed, float x, float y,
                             int color, HudColor textColorEffect) {
        boolean brackets = s.effectiveBrackets();
        boolean animated = textColorEffect != null && textColorEffect.animated();
        if (!brackets && !animated) {
            canvas.text(displayed, x, y, textAlpha(sample(textColorEffect, color, x, y)), s.textShadow);
            return;
        }
        if (brackets && textColorEffect != null && textColorEffect == s.bracketColorEffect) {
            canvas.text(displayed, x, y, textAlpha(sample(textColorEffect, color, x, y)), s.textShadow);
            return;
        }
        String plain = displayed.replaceAll("(?i)\u00a7[0-9A-FK-OR]", "");
        float cursor = x;
        for (int i = 0; i < plain.length(); i++) {
            boolean bracket = brackets && (i == 0 || i == plain.length() - 1);
            String part;
            if (brackets && !bracket && !animated) {
                // Preserve the original substring operation on the formatted input.
                part = displayed.substring(1, displayed.length() - 1);
                i += plain.length() - 3;
            } else {
                part = String.valueOf(plain.charAt(i));
            }
            int partColor = bracket ? sample(s.bracketColorEffect, s.bracketColor, cursor, y)
                    : sample(textColorEffect, color, cursor, y);
            cursor = canvas.drawText(part, cursor, y, textAlpha(partColor), s.textShadow);
            if (s.textShadow) cursor--;
        }
    }

    private static void background(HudCanvas c, HudSettings s, HudPlacement p) {
        if (!s.effectiveBackground()) return;
        float w = p.width(), h = p.height();
        // C_02748.m_12801 passes width for BOTH endpoint offsets. Preserve this
        // source quirk: the two m_12802 samples are x+w+y and x+y+w.
        int left = sample(s.backgroundColorEffect, s.backgroundColor, p.x() + w, p.y());
        int right = sample(s.backgroundColorEffect, s.backgroundColor, p.x(), p.y() + w);
        c.gradient(p.x(), p.y(), w, h, left, right, right, left);
        if (!s.border) return;
        // Original m_09606 expands OUTSIDE the rectangle by thickness * 2.
        float t = s.borderThickness * 2.0f;
        if (s.borderColorEffect == null || !s.borderColorEffect.animated()) {
            int color = sample(s.borderColorEffect, s.borderColor, p.x(), p.y());
            c.fill(p.x() - t, p.y() - t, w + t * 2, t, color);
            c.fill(p.x() - t, p.y() + h, w + t * 2, t, color);
            c.fill(p.x() - t, p.y(), t, h, color);
            c.fill(p.x() + w, p.y(), t, h, color);
        } else {
            float b = s.borderThickness;
            // m_12803 array order is retained as consumed by m_09607.
            float x0 = p.x() - b, y0 = p.y() - b;
            float x1 = p.x() + w + b, y1 = p.y() + h + b;
            int tl = s.borderColorEffect.at(x0 + y1);
            int tr = s.borderColorEffect.at(x1 + y1);
            int br = s.borderColorEffect.at(x1 + y0);
            int bl = s.borderColorEffect.at(x0 + y0);
            borderGradient(c, p.x(), p.y(), w, h, t, tl, tr, br, bl);
        }
    }

    private static void borderGradient(HudCanvas c, float x, float y, float w, float h, float t, int tl, int tr, int br, int bl) {
        quad(c, x - t, y - t, w + 2 * t, t, x, y, w, h, tl, tr, br, bl);
        quad(c, x - t, y + h, w + 2 * t, t, x, y, w, h, tl, tr, br, bl);
        quad(c, x - t, y, t, h, x, y, w, h, tl, tr, br, bl);
        quad(c, x + w, y, t, h, x, y, w, h, tl, tr, br, bl);
    }
    private static void quad(HudCanvas c, float x, float y, float width, float height,
                             float baseX, float baseY, float baseWidth, float baseHeight, int tl, int tr, int br, int bl) {
        c.gradient(x, y, width, height,
                bilinear(tl, tr, br, bl, (x - baseX) / baseWidth, (y - baseY) / baseHeight),
                bilinear(tl, tr, br, bl, (x + width - baseX) / baseWidth, (y - baseY) / baseHeight),
                bilinear(tl, tr, br, bl, (x + width - baseX) / baseWidth, (y + height - baseY) / baseHeight),
                bilinear(tl, tr, br, bl, (x - baseX) / baseWidth, (y + height - baseY) / baseHeight));
    }
    private static int bilinear(int tl, int tr, int br, int bl, float x, float y) {
        return lerp(lerp(tl, tr, x), lerp(bl, br, x), y);
    }
    private static int lerp(int start, int end, float amount) {
        int result = 0;
        for (int shift = 0; shift < 32; shift += 8) {
            float a = (start >>> shift & 255) * 0.003921569f;
            float b = (end >>> shift & 255) * 0.003921569f;
            float interpolated = amount >= 1.0f ? b : amount <= 0.0f ? a : a + (b - a) * amount;
            int value = (int) (interpolated * 255.0f + 0.5f) & 255;
            result |= value << shift;
        }
        return result;
    }
}
