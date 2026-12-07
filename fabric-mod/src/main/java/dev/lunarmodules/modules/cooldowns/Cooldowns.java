package dev.lunarmodules.modules.cooldowns;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudColor;
import dev.lunarmodules.core.HudPlacement;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/** Portable implementation of Cooldowns2 and its entry implementations. Time is milliseconds. */
public final class Cooldowns {
    public static final String ID = "COOLDOWNS";
    public enum Mode { VERTICAL, HORIZONTAL }
    public enum TextPosition { LEFT, RIGHT, ABOVE, BELOW }
    public static final class Settings {
        public boolean enabled = true;
        public float x, y, scale = 1;
        public Anchor position = Anchor.BOTTOM_CENTER_L;
        public Mode mode = Mode.VERTICAL;
        public TextPosition cooldownTextPosition = TextPosition.RIGHT;
        public int cooldownCircleStartColor = -1722197671;
        public int cooldownCircleEndColor = -1710619;
        public int cooldownEdgeColor = -12566464;
        public int textColor = -1;
        public HudColor circleStartEffect, circleEndEffect, edgeEffect, textEffect;
    }

    /** Null fields retain the module color, matching Apollo's hasColor checks. */
    public record Style(Integer circleStartColor, Integer circleEndColor,
                        Integer circleEdgeColor, Integer textColor) {}
    public record Item(String identity, Object nativeHandle) {
        public Item { Objects.requireNonNull(identity); }
    }
    public sealed interface Icon permits SimpleIcon, AdvancedIcon { String resource(); }
    public record SimpleIcon(String resource, float size) implements Icon {}
    public record AdvancedIcon(String resource, float width, float height,
                               float minU, float minV, float maxU, float maxV) implements Icon {}
    public interface ItemRegistry {
        /** Return null for an unknown original numeric item id. */
        Item byId(int id);
        /** Original fallback identities are golden_sword and ender_pearl. */
        Item byName(String name);
    }
    public interface RenderServices {
        /** Must draw the actual item/effects at size 16, scaled 1.4, with z level -200. */
        void item(HudCanvas canvas, Item item, float x, float y, float scale, float zLevel);
        void texture(HudCanvas canvas, String resource, float x, float y, float width, float height,
                     float minU, float minV, float maxU, float maxV, int argb);
        /** Six vertices, as the original batched triangle pipeline. */
        void triangles(HudCanvas canvas, double[] xy, int argb);
        /** Four vertices, preserving the original quad pipeline and winding. */
        void quad(HudCanvas canvas, double[] xy, int argb);
    }
    public sealed interface Visual permits ItemVisual, TextureVisual {}
    public record ItemVisual(Item item) implements Visual {
        public ItemVisual { Objects.requireNonNull(item); }
    }
    public record TextureVisual(Icon icon) implements Visual {
        public TextureVisual { Objects.requireNonNull(icon); }
    }
    public record Entry(String name, long length, long startTime, Visual visual, Style style) {
        public Entry { Objects.requireNonNull(name); Objects.requireNonNull(visual); }
        public long remaining(long now) { return length - (now - startTime); }
        // Equality is intentionally retained for one tick; rendering hides the expired timer.
        public boolean expired(long now) { return startTime < now - length; }
    }
    public record Size(float width, float height) {}
    /** Actual anchor resolution and size used by one invocation of the source painter. */
    public record Layout(HudPlacement placement, Size size) {}
    public final Settings settings = new Settings();
    private static final Map<String,Entry> GLOBAL_ENTRIES = new HashMap<>();
    private final Map<String, Entry> active;
    private final Map<String, Entry> examples = new HashMap<>();
    private Size previousSize = new Size(0, 0);

    /** Share this map between adapters when the original process-wide static store is needed. */
    public Cooldowns(Map<String, Entry> processEntries) { active = Objects.requireNonNull(processEntries); }
    public Cooldowns() { this(GLOBAL_ENTRIES); }
    public Map<String, Entry> activeEntries() { return active; }
    public Map<String, Entry> exampleEntries() { return examples; }
    public void add(Entry entry) { active.put(entry.name(), entry); }
    public void add(String name, long length, int itemId, long now, ItemRegistry registry) {
        Item item = registry.byId(itemId);
        if (item != null) add(new Entry(name, length, now, new ItemVisual(item), null));
    }
    public void remove(String name) { active.remove(name); }
    public void clear() { active.clear(); }
    public void tick(long now) {
        active.values().removeIf(entry -> entry.expired(now));
        examples.values().removeIf(entry -> entry.expired(now));
    }
    public boolean visible(boolean editing) { return editing || !active.isEmpty(); }

    /** C_04309 resolves the anchor using the dimensions retained from the last draw. */
    public Size renderAtViewport(HudCanvas canvas, RenderServices services, ItemRegistry registry,
                                 long now, boolean editing, double viewportWidth, double viewportHeight,
                                 double pixelGridFactor) {
        return renderAtViewportLayout(canvas, services, registry, now, editing, viewportWidth, viewportHeight,
                pixelGridFactor).size();
    }

    public Layout renderAtViewportLayout(HudCanvas canvas, RenderServices services, ItemRegistry registry,
                                         long now, boolean editing, double viewportWidth, double viewportHeight,
                                         double pixelGridFactor) {
        HudPlacement placement = HudPlacement.calculate(settings.position, viewportWidth, viewportHeight,
            previousSize.width(), previousSize.height(), settings.x, settings.y, settings.scale).pixelAligned(pixelGridFactor);
        Size size = render(canvas, services, registry, now, editing, placement.x(), placement.y());
        return new Layout(new HudPlacement(placement.x(), placement.y(), placement.scale(), size.width(), size.height()), size);
    }

    public static Size entrySize(HudCanvas canvas, TextPosition position) {
        float width = canvas.textWidth("23h59m");
        return switch (position) {
            case LEFT, RIGHT -> new Size(46 + width, 42);
            case ABOVE, BELOW -> new Size(Math.max(42, width), 46 + canvas.fontHeight());
        };
    }

    /** x/y are the shared HUD adapter's resolved BOTTOM_CENTER_L coordinates. */
    public Size render(HudCanvas canvas, RenderServices services, ItemRegistry registry,
                       long now, boolean editing, float x, float y) {
        Objects.requireNonNull(canvas); Objects.requireNonNull(services);
        if (!settings.enabled || !visible(editing)) return new Size(0, 0);
        Map<String, Entry> entries;
        if (!editing && !active.isEmpty()) entries = active;
        else {
            if (examples.isEmpty()) {
                Item sword = Objects.requireNonNull(registry.byName("golden_sword"), "golden_sword registry entry");
                Item pearl = Objects.requireNonNull(registry.byName("ender_pearl"), "ender_pearl registry entry");
                examples.put("CombatTag", new Entry("CombatTag", 30000, now, new ItemVisual(sword), null));
                examples.put("EnderPearl", new Entry("EnderPearl", 12000, now, new ItemVisual(pearl), null));
            }
            entries = examples;
        }
        Size cell = entrySize(canvas, settings.cooldownTextPosition);
        int width = (int)Math.ceil(cell.width()), height = (int)Math.ceil(cell.height());
        boolean vertical = settings.mode == Mode.VERTICAL;
        int count = entries.size();
        Size size = new Size(vertical ? width : count * width + (count - 1) * 4,
                             vertical ? count * height + (count - 1) * 4 : height);
        previousSize = size;
        int start = sample(settings.circleStartEffect,settings.cooldownCircleStartColor);
        int end = sample(settings.circleEndEffect,settings.cooldownCircleEndColor);
        int edge = sample(settings.edgeEffect,settings.cooldownEdgeColor);
        int text = sample(settings.textEffect,settings.textColor);
        // C_04309 scales only; C_03287.m_17210 passes absolute unscaled entry origins.
        canvas.push(0, 0, settings.scale);
        try {
            int index = 0;
            for (Entry entry : entries.values()) {
                drawEntry(canvas, services, entry, vertical ? x : x + index * (width + 4),
                          vertical ? y + index * (height + 4) : y, now, start, end, edge, text);
                index++;
            }
        } finally { canvas.pop(); }
        return size;
    }

    private void drawEntry(HudCanvas canvas, RenderServices services, Entry entry, float x, float y, long now,
                           int defaultStart, int defaultEnd, int defaultEdge, int defaultText) {
        TextPosition position = settings.cooldownTextPosition;
        float iconX = x + 1, iconY = y + 1;
        if (position == TextPosition.LEFT) iconX = x + canvas.textWidth("23h59m") + 5;
        if (position == TextPosition.ABOVE) iconY = y + canvas.fontHeight() + 5;
        if (entry.visual() instanceof ItemVisual item) {
            services.item(canvas, item.item(), iconX + (40 - 22.4f) / 2,
                          iconY + (40 - 22.4f) / 2, 1.4f, -200);
        } else if (entry.visual() instanceof TextureVisual texture) {
            Icon icon = texture.icon();
            // The original helper intentionally skips SVG resources.
            if (!icon.resource().endsWith(".svg")) {
                if (icon instanceof AdvancedIcon advanced) {
                    services.texture(canvas, icon.resource(), iconX + (40 - advanced.width()) / 2,
                        iconY + (40 - advanced.height()) / 2, advanced.width(), advanced.height(),
                        advanced.minU(), advanced.minV(), advanced.maxU(), advanced.maxV(), -1);
                } else if (icon instanceof SimpleIcon simple) {
                    services.texture(canvas, icon.resource(), iconX + (40 - simple.size()) / 2,
                        iconY + (40 - simple.size()) / 2, simple.size(), simple.size(), 0, 0, 1, 1, -1);
                }
            }
        }
        double remaining = entry.remaining(now);
        if (remaining <= 0) return;
        Style style = entry.style();
        int start = style != null && style.circleStartColor() != null ? style.circleStartColor() : defaultStart;
        int end = style != null && style.circleEndColor() != null ? style.circleEndColor() : defaultEnd;
        int edge = style != null && style.circleEdgeColor() != null ? style.circleEdgeColor() : defaultEdge;
        int text = style != null && style.textColor() != null ? style.textColor() : defaultText;
        double cx = iconX + 20f, cy = iconY + 20f;
        float offset = (float)entry.length() / 3.95f;
        partialRing(canvas, services, cx, cy, 20, 0, offset, (int)entry.length(), remaining, 872415231);
        partialRing(canvas, services, cx, cy, 20, 0, offset, (int)entry.length(), remaining, 855638016);
        ring(canvas, services, cx, cy, 20.3, 16.7, end);
        partialRing(canvas, services, cx, cy, 20.3, 16.7, offset, (int)entry.length(), remaining, start);
        ring(canvas, services, cx, cy, 21, 20, edge);
        ring(canvas, services, cx, cy, 17, 16, edge);
        String value = format((long)remaining);
        float textX, textY;
        switch (position) {
            case LEFT -> { textX = x; textY = (float)cy - canvas.fontHeight() / 2; }
            case RIGHT -> { textX = x + 46; textY = (float)cy - canvas.fontHeight() / 2; }
            case ABOVE -> { textX = (float)cx - canvas.textWidth(value) / 2; textY = y; }
            case BELOW -> { textX = (float)cx - canvas.textWidth(value) / 2; textY = y + 46; }
            default -> throw new AssertionError(position);
        }
        canvas.text(value, textX, textY, text, true);
    }

    private static final double[] COS = new double[8192];
    static {
        for (int i = 0; i < COS.length; i++) COS[i] = Math.cos(i / 8192.0f * Math.PI);
    }
    // The original 16384-step cosine lookup is observable in ring vertices.
    static double cos(double angle) {
        int index = (int)(angle / (Math.PI * 2) % 1.0 * 16384.0);
        if (index < 0) index += 16384;
        return index >= 8192 ? -COS[index - 8192] : COS[index];
    }
    private static double[] point(double cx, double cy, double radius, double radians) {
        return new double[]{cx + cos(radians) * radius, cy - cos(radians - Math.PI / 2) * radius};
    }
    private static void ring(HudCanvas canvas, RenderServices services, double cx, double cy,
                             double outer, double inner, int color) {
        for (int i = 0; i < 32; i++) {
            double a = -(360.0 * i / 32) * Math.PI / 180;
            double b = -(360.0 * (i + 1) / 32) * Math.PI / 180;
            double[] ia = point(cx, cy, inner, a), ib = point(cx, cy, inner, b);
            double[] oa = point(cx, cy, outer, a), ob = point(cx, cy, outer, b);
            services.triangles(canvas, new double[]{ia[0],ia[1],ib[0],ib[1],oa[0],oa[1],
                ib[0],ib[1],ob[0],ob[1],oa[0],oa[1]}, color);
        }
    }
    private static void partialRing(HudCanvas canvas, RenderServices services, double cx, double cy,
                                    double outer, double inner, double offset, int length,
                                    double remaining, int color) {
        offset = (offset + length) % length;
        for (double degrees = 360.0 / length * offset;
             degrees < 360.0 / length * (offset + remaining); degrees++) {
            double a = degrees * Math.PI / 180, b = (degrees - 1) * Math.PI / 180;
            double[] ia = point(cx, cy, inner, a), ib = point(cx, cy, inner, b);
            double[] oa = point(cx, cy, outer, a), ob = point(cx, cy, outer, b);
            services.quad(canvas, new double[]{ia[0],ia[1],ib[0],ib[1],ob[0],ob[1],oa[0],oa[1]}, color);
        }
    }
    public static String format(long millis) {
        double seconds = millis / 1000.0;
        if (seconds < 60) return Math.round(seconds * 10) / 10.0 + "s";
        long total = millis / 1000, sec = total % 60, min = total / 60 % 60;
        long hour = total / 3600 % 24, day = total / 86400;
        return day > 0 ? day + "d" + hour + "h" : hour > 0 ? hour + "h" + min + "m" : min + "m" + sec + "s";
    }
    private static int sample(HudColor effect,int configured) {return effect==null?configured:effect.at(0);}
    public Map<String,Object> save() {
        Map<String,Object> values=new LinkedHashMap<>();
        values.put("enabled",settings.enabled);values.put("x",settings.x);values.put("y",settings.y);
        values.put("scale",settings.scale);values.put("position",settings.position.id());
        values.put("mode",settings.mode.name().toLowerCase(java.util.Locale.ROOT));
        values.put("cooldownTextPosition",settings.cooldownTextPosition.name().toLowerCase(java.util.Locale.ROOT));
        values.put("cooldownCircleStartColor",settings.cooldownCircleStartColor);
        values.put("cooldownCircleEndColor",settings.cooldownCircleEndColor);
        values.put("cooldownEdgeColor",settings.cooldownEdgeColor);values.put("textColor",settings.textColor);
        return values;
    }
    public void load(Map<String,?> values) {
        if(values.get("enabled") instanceof Boolean value)settings.enabled=value;
        if(values.get("x") instanceof Number value)settings.x=value.floatValue();
        if(values.get("y") instanceof Number value)settings.y=value.floatValue();
        if(values.get("scale") instanceof Number value)settings.scale=value.floatValue();
        if(values.get("position") instanceof String value) {
            Anchor anchor=Anchor.fromId(value);if(anchor!=null)settings.position=anchor;
        }
        if(values.get("mode") instanceof String value)settings.mode=Mode.valueOf(value.toUpperCase(java.util.Locale.ROOT));
        if(values.get("cooldownTextPosition") instanceof String value)settings.cooldownTextPosition=TextPosition.valueOf(value.toUpperCase(java.util.Locale.ROOT));
        if(values.get("cooldownCircleStartColor") instanceof Number value)settings.cooldownCircleStartColor=value.intValue();
        if(values.get("cooldownCircleEndColor") instanceof Number value)settings.cooldownCircleEndColor=value.intValue();
        if(values.get("cooldownEdgeColor") instanceof Number value)settings.cooldownEdgeColor=value.intValue();
        if(values.get("textColor") instanceof Number value)settings.textColor=value.intValue();
    }
}
