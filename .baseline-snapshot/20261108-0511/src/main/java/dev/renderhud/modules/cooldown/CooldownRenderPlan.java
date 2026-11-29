package dev.renderhud.modules.cooldown;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/** Pure layout and draw data for the owner cooldown renderer. */
public final class CooldownRenderPlan {
    public enum Mode { VERTICAL, HORIZONTAL }
    public enum TextPosition { LEFT, RIGHT, ABOVE, BELOW }

    public record TextMetrics(int fontHeight, Width width) {
        public TextMetrics {
            Objects.requireNonNull(width, "width");
            if (fontHeight <= 0) throw new IllegalArgumentException("fontHeight must be positive");
        }
        public interface Width { int width(String text); }
    }

    public record Colors(int circleStart, int circleEnd, int circleEdge, int text) {
        public static Colors defaults() {
            ApolloCooldownStyle style = ApolloCooldownStyle.defaults();
            return new Colors(style.circleStartColor(), style.circleEndColor(),
                    style.circleEdgeColor(), style.textColor());
        }
    }

    public record Item(String name, String iconId, float x, float y, float width, float height,
                       long durationMillis, long remainingMillis, int circleStart, int circleEnd,
                       int circleEdge, int textColor, String text, float circleCenterX,
                       float circleCenterY, float radius) {
        public double progress() {
            return durationMillis <= 0 ? 0.0 : Math.clamp((double) remainingMillis / durationMillis, 0.0, 1.0);
        }
    }

    private final Mode mode;
    private final TextPosition textPosition;
    private final List<Item> items;
    private final float width;
    private final float height;

    private CooldownRenderPlan(Mode mode, TextPosition textPosition, List<Item> items,
                               float width, float height) {
        this.mode = mode;
        this.textPosition = textPosition;
        this.items = List.copyOf(items);
        this.width = width;
        this.height = height;
    }

    public static CooldownRenderPlan build(Map<String, CooldownEntry> entries, Mode mode,
                                           TextPosition textPosition, TextMetrics metrics,
                                           Colors defaults, long nowMillis) {
        Objects.requireNonNull(entries, "entries");
        Objects.requireNonNull(mode, "mode");
        Objects.requireNonNull(textPosition, "textPosition");
        Objects.requireNonNull(metrics, "metrics");
        Objects.requireNonNull(defaults, "defaults");
        List<Item> items = new ArrayList<>();
        float itemWidth = textPosition == TextPosition.LEFT || textPosition == TextPosition.RIGHT
                ? 46.0f + metrics.width.width("23h59m") : Math.max(42.0f, metrics.width.width("23h59m"));
        float itemHeight = textPosition == TextPosition.LEFT || textPosition == TextPosition.RIGHT
                ? 42.0f : 46.0f + metrics.fontHeight;
        int index = 0;
        for (CooldownEntry entry : entries.values()) {
            long remaining = entry.remainingMillis(nowMillis);
            if (remaining <= 0) continue;
            float x = mode == Mode.VERTICAL ? 0 : index * (itemWidth + 4.0f);
            float y = mode == Mode.VERTICAL ? index * (itemHeight + 4.0f) : 0;
            ApolloCooldownStyle style = entry.style();
            int start = style != null && style.circleStartColor() != null ? style.circleStartColor() : defaults.circleStart;
            int end = style != null && style.circleEndColor() != null ? style.circleEndColor() : defaults.circleEnd;
            int edge = style != null && style.circleEdgeColor() != null ? style.circleEdgeColor() : defaults.circleEdge;
            int text = style != null && style.textColor() != null ? style.textColor() : defaults.text;
            float circleX = x + (textPosition == TextPosition.LEFT ? metrics.width.width("23h59m") + 26.0f : 21.0f);
            float circleY = y + (textPosition == TextPosition.ABOVE ? metrics.fontHeight + 26.0f : 21.0f);
            items.add(new Item(entry.name(), entry.iconId(), x, y, itemWidth, itemHeight,
                    entry.durationMillis(), remaining, start, end, edge, text,
                    compactDynamic(remaining), circleX, circleY, 20.0f));
            index++;
        }
        float width = mode == Mode.VERTICAL ? itemWidth : items.isEmpty() ? 0 : items.size() * itemWidth + (items.size() - 1) * 4;
        float height = mode == Mode.VERTICAL ? items.isEmpty() ? 0 : items.size() * itemHeight + (items.size() - 1) * 4 : itemHeight;
        return new CooldownRenderPlan(mode, textPosition, items, width, height);
    }

    public static String compactDynamic(long millis) {
        long value = Math.max(0L, millis);
        long days = value / 86_400_000L;
        long hours = value / 3_600_000L % 24L;
        long minutes = value / 60_000L % 60L;
        long seconds = value / 1_000L % 60L;
        if (days > 0) return String.format(Locale.ROOT, "%dd%dh", days, hours);
        if (hours > 0) return String.format(Locale.ROOT, "%dh%dm", hours, minutes);
        return String.format(Locale.ROOT, "%dm%ds", minutes, seconds);
    }

    public Mode mode() { return mode; }
    public TextPosition textPosition() { return textPosition; }
    public List<Item> items() { return items; }
    public float width() { return width; }
    public float height() { return height; }
}
