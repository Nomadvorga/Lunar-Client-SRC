package dev.renderhud.core;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Geometry of Lunar's Ping HUD widget: an optional five-bar signal icon drawn at 2x above the
 * text, an optional prefix, and the coloured ping value with its spike suffix.
 */
public final class PingHudLayout {
    private PingHudLayout() {
    }

    public record Rect(float x, float y, float width, float height, int color) {
    }

    public record Segment(String text, float x, float y, int color) {
    }

    public record Layout(HudPlacement placement, float width, float height, List<Rect> bars,
                         List<Segment> segments) {
        public Layout {
            Objects.requireNonNull(placement, "placement");
            bars = List.copyOf(bars);
            segments = List.copyOf(segments);
        }

        public Layout withPlacement(HudPlacement next) {
            return new Layout(next, width, height, bars, segments);
        }
    }

    public static Layout measure(LocalHudSettings settings, HudWidgetPlacement configuredPlacement, int ping,
                                 int spike, LocalHudLayout.TextMetrics metrics, int screenWidth, int screenHeight) {
        Objects.requireNonNull(settings, "settings");
        Objects.requireNonNull(configuredPlacement, "configuredPlacement");
        Objects.requireNonNull(metrics, "metrics");
        float height = settings.iconMode ? 28.0f : settings.background ? 18.0f : 10.0f;
        float width = 0.0f;
        float textY;
        if (settings.iconMode) {
            width += settings.background ? 4.0f : 8.0f;
            textY = 18.0f;
        } else if (settings.background) {
            width += 4.0f;
            textY = 5.0f;
        } else {
            textY = 1.0f;
        }
        String number = (ping < 0 ? "..." : Integer.toString(ping))
                + (settings.pingShowMs ? LunarTranslations.translate("shared_info", "ms") : "");
        int numberColor = settings.overridePingTextColor ? settings.pingTextColor : pingColor(settings, ping);
        String spikeText = null;
        int spikeColor = 0;
        if (spike != -1 && settings.pingSpikeDetection) {
            spikeText = " (" + (spike > 0 ? "+" : "") + spike + "%)";
            spikeColor = Math.abs(spike) >= settings.largeSpikeThreshold
                    ? settings.largeSpikeColor : settings.mediumSpikeColor;
        }
        boolean prefix = settings.showPingPrefix;
        boolean brackets = !settings.background && settings.brackets;
        float valueWidth = metrics.width(number) + (spikeText == null ? 0 : metrics.width(spikeText));
        float prefixWidth = prefix ? metrics.width(settings.pingPrefix) : 0.0f;
        if (brackets) {
            if (prefix) prefixWidth += metrics.width("[");
            else valueWidth += metrics.width("[");
            valueWidth += metrics.width("]");
        }
        width += prefixWidth + valueWidth;
        width += brackets || settings.background ? 4.0f : 1.0f;
        float textX = settings.background || settings.iconMode ? 4.0f : 0.0f;

        List<Segment> segments = new ArrayList<>();
        float x = textX;
        if (prefix) {
            if (brackets) x = add(segments, metrics, "[", x, textY, settings.bracketColor);
            add(segments, metrics, settings.pingPrefix, x, textY, settings.pingPrefixColor);
        }
        x = textX + prefixWidth;
        if (brackets && !prefix) x = add(segments, metrics, "[", x, textY, settings.bracketColor);
        x = add(segments, metrics, number, x, textY, numberColor);
        if (spikeText != null) x = add(segments, metrics, spikeText, x, textY, spikeColor);
        if (brackets) add(segments, metrics, "]", x, textY, settings.bracketColor);

        List<Rect> bars = new ArrayList<>();
        if (settings.iconMode) {
            int color = settings.dynamicIconColor ? pingColor(settings, ping) : settings.pingIconColor;
            int filled = ping < 0 ? 0 : ping < 150 ? 5 : ping < 300 ? 4 : ping < 600 ? 3 : ping < 1000 ? 2 : 1;
            for (int i = 0; i < 5; i++) {
                int barColor = i < filled ? color : settings.pingIconBackgroundColor;
                float barX = width / 2.0f + (i * 2 - 5) * 2.0f;
                float barY = (5 - i) * 2.0f;
                float barHeight = (2 + i) * 2.0f;
                if (settings.iconShadow) bars.add(new Rect(barX + 2.0f, barY + 2.0f, 2.0f, barHeight, shadow(barColor)));
                bars.add(new Rect(barX, barY, 2.0f, barHeight, barColor));
            }
        }
        HudPlacement placement = HudPlacement.calculate(configuredPlacement.anchor(),
                Math.max(0, screenWidth), Math.max(0, screenHeight), width, height,
                configuredPlacement.x(), configuredPlacement.y(), configuredPlacement.scale());
        return new Layout(placement, width, height, bars, segments);
    }

    private static float add(List<Segment> segments, LocalHudLayout.TextMetrics metrics, String text,
                             float x, float y, int color) {
        segments.add(new Segment(text, x, y, color));
        return x + metrics.width(text);
    }

    public static int pingColor(LocalHudSettings settings, int ping) {
        if (ping < 0 || !settings.dynamicPingColor) return settings.pingNumberColor;
        if (ping < 65) return settings.lowPingNumberColor;
        if (ping < 120) return settings.mediumPingNumberColor;
        if (ping < 250) return settings.highPingNumberColor;
        return settings.extremePingNumberColor;
    }

    static int shadow(int color) {
        return (color & 0xFCFCFC) >> 2 | color & 0xFF000000;
    }
}
