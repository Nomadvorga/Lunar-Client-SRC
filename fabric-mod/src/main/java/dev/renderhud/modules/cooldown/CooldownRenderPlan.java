package dev.renderhud.modules.cooldown;

import dev.renderhud.core.LocalHudRenderData;
import dev.renderhud.core.LocalHudSettings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Pure layout and draw data for Lunar's cooldown HUD element and its entries. */
public final class CooldownRenderPlan {
    public enum Mode { VERTICAL, HORIZONTAL }
    public enum TextPosition { LEFT, RIGHT, ABOVE, BELOW }

    static final String WIDEST_TEXT = "23h59m";
    static final float CIRCLE_SIZE = 42.0f;
    static final float GAP = 4.0f;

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

    /**
     * One entry. {@code originX/Y} is where the icon square starts (one pixel inside the
     * slot, shifted past the text for LEFT/ABOVE); the circle centre is 20px further.
     */
    public record Item(String name, String iconId, float x, float y, float width, float height,
                       long durationMillis, long remainingMillis, int circleStart, int circleEnd,
                       int circleEdge, int textColor, String text, float originX, float originY,
                       float textX, float textY) {
        public float circleCenterX() { return originX + 20.0f; }
        public float circleCenterY() { return originY + 20.0f; }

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

    /** Lunar's per-entry slot size for a text position, before {@code Math.ceil}. */
    public static float[] slotSize(TextPosition position, TextMetrics metrics) {
        float text = metrics.width.width(WIDEST_TEXT);
        return switch (position) {
            case LEFT, RIGHT -> new float[]{46.0f + text, CIRCLE_SIZE};
            case ABOVE, BELOW -> new float[]{Math.max(CIRCLE_SIZE, text), 46.0f + metrics.fontHeight};
        };
    }

    public static CooldownRenderPlan build(Map<String, CooldownEntry> entries, Mode mode,
                                           TextPosition textPosition, TextMetrics metrics,
                                           Colors defaults, long nowMillis) {
        Objects.requireNonNull(entries, "entries");
        Objects.requireNonNull(mode, "mode");
        Objects.requireNonNull(textPosition, "textPosition");
        Objects.requireNonNull(metrics, "metrics");
        Objects.requireNonNull(defaults, "defaults");
        float[] slot = slotSize(textPosition, metrics);
        int slotWidth = (int) Math.ceil(slot[0]);
        int slotHeight = (int) Math.ceil(slot[1]);
        List<Item> items = new ArrayList<>();
        int index = 0;
        // Lunar keeps entries in a HashMap keyed by name, so they draw in hash order.
        for (CooldownEntry entry : new HashMap<>(entries).values()) {
            long remaining = entry.remainingMillis(nowMillis);
            if (remaining <= 0) continue;
            float x = mode == Mode.VERTICAL ? 0 : index * (slotWidth + GAP);
            float y = mode == Mode.VERTICAL ? index * (slotHeight + GAP) : 0;
            ApolloCooldownStyle style = entry.style();
            int start = style != null && style.circleStartColor() != null ? style.circleStartColor() : defaults.circleStart;
            int end = style != null && style.circleEndColor() != null ? style.circleEndColor() : defaults.circleEnd;
            int edge = style != null && style.circleEdgeColor() != null ? style.circleEdgeColor() : defaults.circleEdge;
            int textColor = style != null && style.textColor() != null ? style.textColor() : defaults.text;
            float originX = x + 1.0f;
            float originY = y + 1.0f;
            if (textPosition == TextPosition.LEFT) originX = x + metrics.width.width(WIDEST_TEXT) + 4.0f + 1.0f;
            if (textPosition == TextPosition.ABOVE) originY = y + metrics.fontHeight + 4.0f + 1.0f;
            String text = LocalHudRenderData.formatPlaytime(remaining, LocalHudSettings.PlaytimeDisplayOption.COMPACT_DYNAMIC);
            float textWidth = metrics.width.width(text);
            float centerX = originX + 20.0f;
            float middleY = originY + 20.0f - metrics.fontHeight / 2.0f;
            float textX = switch (textPosition) {
                case LEFT -> x;
                case RIGHT -> x + CIRCLE_SIZE + GAP;
                case ABOVE, BELOW -> centerX - textWidth / 2.0f;
            };
            float textY = switch (textPosition) {
                case LEFT, RIGHT -> middleY;
                case ABOVE -> y;
                case BELOW -> y + CIRCLE_SIZE + GAP;
            };
            items.add(new Item(entry.name(), entry.iconId(), x, y, slotWidth, slotHeight,
                    entry.durationMillis(), remaining, start, end, edge, textColor, text,
                    originX, originY, textX, textY));
            index++;
        }
        int count = items.size();
        float width = mode == Mode.VERTICAL ? slotWidth : count * slotWidth + (count - 1) * GAP;
        float height = mode == Mode.VERTICAL ? count * slotHeight + (count - 1) * GAP : slotHeight;
        return new CooldownRenderPlan(mode, textPosition, items, Math.max(0, width), Math.max(0, height));
    }

    public Mode mode() { return mode; }
    public TextPosition textPosition() { return textPosition; }
    public List<Item> items() { return items; }
    public float width() { return width; }
    public float height() { return height; }
}
