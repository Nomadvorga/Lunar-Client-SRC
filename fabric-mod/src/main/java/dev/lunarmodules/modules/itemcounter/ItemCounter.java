package dev.lunarmodules.modules.itemcounter;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.HudColor;
import dev.lunarmodules.core.HudPlacement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/** ItemCounter, its dynamic children, the C_03058 painter and four descriptor matchers. */
public final class ItemCounter {
    public static final String ID = "ITEM_COUNTER";
    public enum TextSide { NONE, TOP, BOTTOM, LEFT, RIGHT }
    public enum Anchor { TOP_LEFT, TOP_CENTER, TOP_RIGHT, MIDDLE_LEFT, MIDDLE_CENTER, MIDDLE_RIGHT,
        BOTTOM_LEFT, BOTTOM_CENTER_L, BOTTOM_CENTER_R, BOTTOM_RIGHT }
    public static final class Placement {
        public float x, y, scale = 1, width, height;
        public Anchor anchor;
        private float absoluteX, absoluteY;
        public Placement(float x, float y, Anchor anchor) { this.x = x; this.y = y; this.anchor = anchor; }
        void resolve(int vw, int vh, float actualScale, float pixelRatio) {
            HudPlacement p = HudPlacement.calculate(dev.lunarmodules.core.Anchor.valueOf(anchor.name()),
                    vw, vh, width, height, x, y, actualScale).pixelAligned(pixelRatio);
            absoluteX = p.x(); absoluteY = p.y();
        }
        public float absoluteX() { return absoluteX; }
        public float absoluteY() { return absoluteY; }
    }
    public static final class Settings {
        public boolean enabled;
        public float childScale = 1;
        public boolean itemCounterGrouped, background = true, border;
        public int backgroundColor = 1862270976, borderColor = 1862270976;
        public HudColor backgroundColorEffect, borderColorEffect;
        public float borderThickness = .5f;
        public final Placement placement = new Placement(16, 16, Anchor.TOP_LEFT);
        private final Set<String> countedItems = new LinkedHashSet<>();
        public Set<String> itemCounterCountedItems() { return Collections.unmodifiableSet(countedItems); }
    }
    public static final class ChildSettings {
        public boolean enabled, renderItemIcon = true, background, border;
        public TextSide textSide = TextSide.NONE;
        public int backgroundColor = 1862270976, borderColor = 1862270976;
        public HudColor backgroundColorEffect, borderColorEffect;
        public float borderThickness = .5f;
        public final Placement placement = new Placement(16, 16, Anchor.TOP_CENTER);
    }
    /** Registry names represent canonical registered item identity, as bridge$getItem does. */
    public record Item(String registryName, boolean potion) {
        public Item { Objects.requireNonNull(registryName); }
    }
    public record Stack(Item item, int damage, int count, String displayName, String potionType) {
        public Stack { Objects.requireNonNull(item); Objects.requireNonNull(displayName); }
    }
    public record Inventory(List<Stack> main, List<Stack> armor, List<Stack> offhand) {
        public Inventory { main = snapshot(main); armor = snapshot(armor); offhand = snapshot(offhand); }
        private static List<Stack> snapshot(List<Stack> items) { return Collections.unmodifiableList(new ArrayList<>(items)); }
    }
    @FunctionalInterface public interface InventoryProvider { Inventory inventory(); }
    public interface RegistryProvider {
        Collection<Item> items();
        Collection<String> potionTypes();
        Stack createStack(String itemId, int damage, String potionType);
        String translatePotionSuffix(String key);
        boolean modernRegistry();
        boolean legacyPotionFormat();
    }
    public interface Canvas extends HudCanvas {
        float textWidth(String text);
        float fontHeight();
        void push(float x, float y, float scale);
        void pushDepth(float z);
        void pop();
        void fill(float x, float y, float width, float height, int argb);
        void text(String text, float x, float y, int argb, boolean shadow);
        void colorWhite();
        float itemDepth();
        void itemDepth(float value);
        void beginItemLighting();
        void endItemLighting();
        void item(Stack stack, int x, int y);
    }
    public enum Match { ITEM, DAMAGE, MODERN_POTION, LEGACY_POTION }
    public record Descriptor(String key, String label, Stack icon, Match match) {
        public Descriptor { Objects.requireNonNull(key); Objects.requireNonNull(label); Objects.requireNonNull(icon); Objects.requireNonNull(match); }
        public boolean matches(Stack stack) {
            if (stack == null) return false;
            return switch (match) {
                case ITEM -> stack.item.registryName.equals(icon.item.registryName);
                case DAMAGE -> stack.item.registryName.equals(icon.item.registryName) && stack.damage == icon.damage;
                case MODERN_POTION -> icon.item.potion && stack.item.potion
                        && stack.item.registryName.equals(icon.item.registryName) && Objects.equals(stack.potionType, icon.potionType);
                case LEGACY_POTION -> stack.item.potion
                        && LegacyCatalog.basePotion(icon.damage).equals(LegacyCatalog.basePotion(stack.damage))
                        && LegacyCatalog.potionFlagsMatch(icon.damage, stack.damage);
            };
        }
    }
    public record Size(float width, float height) {}
    public record Bounds(float x, float y, float width, float height) {}
    public record RenderResult(boolean visible, boolean capturedBounds, Size size) {}
    public final class Child {
        public final Descriptor descriptor;
        public final ChildSettings settings = new ChildSettings();
        private long count;
        private Child(Descriptor descriptor) { this.descriptor = descriptor; }
        public String getId() { return "ITEM_COUNTER_" + upperSnake(descriptor.key.replace("minecraft:", "")) + "_CHILD"; }
        public long count() { return count; }
        public void setEnabled(boolean enabled) { settings.enabled = enabled; if (enabled) dirty = true; }
        public float scale() { return settings.placement.scale == 1 ? ItemCounter.this.settings.childScale : settings.placement.scale; }
        public Size measure(Canvas canvas) {
            TextSide side = settings.textSide;
            boolean icon = settings.renderItemIcon;
            if (side == TextSide.NONE) return icon ? new Size(20, 20) : new Size(0, 0);
            String value = icon ? descriptor.label : count + " " + descriptor.label;
            float w = icon ? 18 : 0, h;
            if (side != TextSide.LEFT && side != TextSide.RIGHT) {
                w = canvas.textWidth(value); h = icon ? 16 + canvas.fontHeight() : canvas.fontHeight();
            } else {
                if (icon) w += 2;
                w += canvas.textWidth(value); h = icon ? 16 : canvas.fontHeight();
            }
            return new Size(w + 4, h + 4);
        }
        private boolean visible() { return settings.background || settings.textSide != TextSide.NONE || settings.renderItemIcon; }
        private void update(Inventory inventory) {
            count = 0;
            if (inventory != null) {
                for (List<Stack> list : List.of(inventory.main, inventory.armor, inventory.offhand))
                    for (Stack stack : list) if (descriptor.matches(stack)) count += stack.count;
            }
        }
        private void paintContent(Canvas c, float x, float y) {
            c.colorWhite();
            float depth = c.itemDepth();
            try {
                float ix = x, iy = y;
                boolean icon = settings.renderItemIcon;
                TextSide side = settings.textSide;
                if (side != TextSide.NONE) {
                    float tx = x, ty = y + 16, font = c.fontHeight();
                    String value = icon ? descriptor.label : count + " " + descriptor.label;
                    if (icon) {
                        switch (side) {
                            case BOTTOM -> ix = x + c.textWidth(value) / 2 - 8;
                            case TOP -> { ix = x + c.textWidth(value) / 2 - 8; iy = y + font; ty = y; }
                            case LEFT -> { ix = x + c.textWidth(value) + 2; ty = y + 8 - font / 2; }
                            case RIGHT -> { tx = x + 18; ty = y + 8 - font / 2; }
                            default -> throw new IllegalStateException("Unknown text side " + side);
                        }
                    } else { tx = x + 1; ty = y + 1; }
                    c.text(value, 2 + tx, 2 + ty, -1, false);
                }
                if (icon) {
                    int px = (int) (ix + 1), py = (int) (iy + 1);
                    c.beginItemLighting();
                    try { c.item(descriptor.icon, px, py); } finally { c.endItemLighting(); }
                    c.pushDepth(500);
                    try {
                        String number = String.valueOf(count);
                        c.text(number, px + 17 - c.textWidth(number), py + 9, count == 0 ? -65536 : -1, true);
                    } finally { c.pop(); }
                }
            } finally { c.colorWhite(); c.itemDepth(depth); }
        }
    }
    public final Settings settings = new Settings();
    private final Map<String, Descriptor> catalog;
    private final Map<String, Child> children = new HashMap<>();
    private boolean dirty = true, wasGrouped;
    private Bounds groupedBounds;

    public ItemCounter(Map<String, Descriptor> catalog) { this.catalog = Collections.unmodifiableMap(new LinkedHashMap<>(catalog)); }
    public ItemCounter(RegistryProvider provider) { this(buildCatalog(provider)); }
    public String getId() { return ID; }
    public Map<String, Descriptor> catalog() { return catalog; }
    public Map<String, Child> children() { return Collections.unmodifiableMap(children); }
    public Bounds groupedBounds() { return groupedBounds; }
    public void select(String key, boolean selected) {
        if (selected) {
            settings.countedItems.add(key);
            Descriptor descriptor = catalog.get(key);
            if (descriptor != null) children.computeIfAbsent(key, k -> new Child(descriptor));
        } else { settings.countedItems.remove(key); children.remove(key); }
    }
    public void resetChildren() { children.clear(); }
    public void onInventoryChanged() { dirty = true; }
    public boolean dirty() { return dirty; }
    public void onTick(InventoryProvider provider) {
        if (!dirty) return;
        Inventory inventory = provider.inventory();
        for (Child child : children.values()) if (child.settings.enabled) child.update(inventory);
        dirty = false;
    }
    public void setGrouped(boolean grouped) {
        if (grouped == wasGrouped && grouped == settings.itemCounterGrouped) return;
        settings.itemCounterGrouped = grouped;
        transitionGroup(grouped);
    }
    private void transitionGroup(boolean grouped) {
        Placement group = settings.placement;
        if (grouped) groupedBounds = null;
        else if (groupedBounds != null) {
            for (Child child : children.values()) if (child.settings.enabled) {
                Placement p = child.settings.placement;
                float scale = child.scale();
                float x = p.absoluteX * scale - groupedBounds.x + group.absoluteX * group.scale;
                float y = p.absoluteY * scale - groupedBounds.y + group.absoluteY * group.scale;
                p.anchor = Anchor.TOP_LEFT; p.x = x - 2 * scale; p.y = y - 2 * scale;
            }
            groupedBounds = null; group.width = 0; group.height = 0;
        }
        wasGrouped = grouped;
    }
    public RenderResult render(Canvas c, int viewportWidth, int viewportHeight) { return render(c, viewportWidth, viewportHeight, 1); }
    public RenderResult render(Canvas c, int viewportWidth, int viewportHeight, float pixelRatio) {
        if (settings.itemCounterGrouped != wasGrouped) transitionGroup(settings.itemCounterGrouped);
        Placement group = settings.placement;
        if (!settings.enabled) return new RenderResult(false, false, new Size(group.width, group.height));
        if (!settings.itemCounterGrouped) {
            group.width = group.height = 0; groupedBounds = null;
            boolean visible = false;
            for (Child child : children.values()) if (child.settings.enabled && child.visible()) {
                visible = true;
                Placement p = child.settings.placement;
                float scale = child.scale();
                p.resolve(viewportWidth, viewportHeight, scale, pixelRatio);
                Size size = child.measure(c); p.width = size.width; p.height = size.height;
                c.push(0, 0, scale);
                try {
                    if (child.settings.background) {
                        ColorPainter.background(c, p.absoluteX, p.absoluteY, p.width, p.height,
                                child.settings.backgroundColor, child.settings.backgroundColorEffect);
                        if (child.settings.border) ColorPainter.border(c, p.absoluteX, p.absoluteY, p.width, p.height,
                                child.settings.borderThickness, child.settings.borderColor, child.settings.borderColorEffect,
                                p.absoluteX, p.absoluteY, p.width, p.height);
                    }
                    child.paintContent(c, p.absoluteX, p.absoluteY);
                } finally { c.pop(); }
            }
            return new RenderResult(visible, false, new Size(0, 0));
        }
        // Child shouldRender() sets these to zero while grouped; measure() still supplies content bounds.
        for (Child child : children.values()) if (child.settings.enabled) child.settings.placement.width = child.settings.placement.height = 0;
        if (groupedBounds != null && groupedBounds.x + groupedBounds.y + groupedBounds.width + groupedBounds.height == 0) {
            group.width = group.height = 0;
            return new RenderResult(false, false, new Size(0, 0));
        }
        group.resolve(viewportWidth, viewportHeight, group.scale, pixelRatio);
        if (groupedBounds == null) {
            float minX = Float.MAX_VALUE, maxX = 0, minY = Float.MAX_VALUE, maxY = 0;
            for (Child child : children.values()) if (child.settings.enabled) {
                Placement p = child.settings.placement;
                float scale = child.scale();
                p.resolve(viewportWidth, viewportHeight, scale, pixelRatio);
                Size size = child.measure(c);
                float x = p.absoluteX * scale, y = p.absoluteY * scale;
                minX = Math.min(minX, x); maxX = Math.max(maxX, x + size.width * scale);
                minY = Math.min(minY, y); maxY = Math.max(maxY, y + size.height * scale);
            }
            minX = Math.round(minX); minY = Math.round(minY); maxX = Math.round(maxX); maxY = Math.round(maxY);
            group.anchor = Anchor.TOP_LEFT; group.x = minX - 2; group.y = minY - 2;
            group.width = maxX - minX; group.height = maxY - minY;
            groupedBounds = new Bounds(minX, minY, group.width, group.height);
            return new RenderResult(true, true, new Size(group.width, group.height));
        }
        c.push(0, 0, group.scale);
        try {
            if (settings.background) {
                ColorPainter.background(c, group.absoluteX, group.absoluteY, group.width, group.height,
                        settings.backgroundColor, settings.backgroundColorEffect);
                if (settings.border) ColorPainter.border(c, group.absoluteX, group.absoluteY, group.width, group.height,
                        settings.borderThickness, settings.borderColor, settings.borderColorEffect,
                        group.absoluteX, group.absoluteY, group.width, group.height);
            }
            for (Child child : children.values()) if (child.settings.enabled) {
                Placement p = child.settings.placement;
                float scale = child.scale();
                float x = p.absoluteX * scale - groupedBounds.x + group.absoluteX;
                float y = p.absoluteY * scale - groupedBounds.y + group.absoluteY;
                // Source translates before scaling; HudCanvas.push scales before translating.
                c.push(x, y, 1);
                try {
                    c.push(0, 0, scale);
                    try { child.paintContent(c, 0, 0); } finally { c.pop(); }
                } finally { c.pop(); }
            }
        } finally { c.pop(); }
        return new RenderResult(true, false, new Size(group.width, group.height));
    }
    public static Map<String, Descriptor> buildCatalog(RegistryProvider provider) {
        Map<String, Descriptor> out = new LinkedHashMap<>();
        for (Item item : provider.items()) {
            String id = item.registryName;
            if (id.endsWith("potion") || id.equals("minecraft:water")) continue;
            Map<Integer, String> variants = provider.modernRegistry() ? Map.of() : LegacyCatalog.variants(id, provider.legacyPotionFormat());
            if (variants.isEmpty()) add(out, descriptor(provider, id, 0, null, id, Match.ITEM));
            else for (Map.Entry<Integer, String> variant : variants.entrySet())
                add(out, descriptor(provider, id, variant.getKey(), null, variant.getValue(), Match.DAMAGE));
        }
        if (provider.legacyPotionFormat()) {
            for (int damage : LegacyCatalog.POTION_DAMAGE) {
                addLegacyPotion(out, provider, damage);
                if (damage != 0 && damage != 16 && damage != 32 && damage != 64) addLegacyPotion(out, provider, damage & -8193 | 16384);
            }
        } else {
            for (String type : provider.potionTypes()) for (String item : List.of("minecraft:potion", "minecraft:splash_potion", "minecraft:lingering_potion")) {
                String key = type + (item.equals("minecraft:splash_potion") ? "_splash" : item.equals("minecraft:lingering_potion") ? "_lingering" : "");
                Stack icon = provider.createStack(item, 0, type);
                String suffix = type.contains("strong_") ? " " + provider.translatePotionSuffix("suffix_strong")
                        : type.contains("long_") ? " " + provider.translatePotionSuffix("suffix_long") : "";
                add(out, new Descriptor(key, icon.displayName + suffix, icon, Match.MODERN_POTION));
            }
        }
        return out;
    }
    private static void addLegacyPotion(Map<String, Descriptor> out, RegistryProvider provider, int damage) {
        Stack icon = provider.createStack("minecraft:potion", damage, null);
        String key = LegacyCatalog.potionName(damage) + ((damage & 16384) == 16384 ? "_splash " : "");
        String suffix = (damage & 32) == 32 ? " " + provider.translatePotionSuffix("suffix_strong")
                : (damage & 64) == 64 ? " " + provider.translatePotionSuffix("suffix_long") : "";
        add(out, new Descriptor(key, icon.displayName + suffix, icon, Match.LEGACY_POTION));
    }
    private static Descriptor descriptor(RegistryProvider provider, String id, int damage, String potion, String key, Match match) {
        Stack icon = provider.createStack(id, damage, potion);
        String prefix = icon.displayName.length() > 2 && icon.displayName.charAt(0) == 167 ? icon.displayName.substring(0, 2) : "";
        String value = key.split(":")[1].replace('_', ' ').toLowerCase(Locale.getDefault());
        StringBuilder label = new StringBuilder(); boolean capitalize = true;
        for (char ch : value.toCharArray()) { label.append(capitalize ? Character.toTitleCase(ch) : ch); capitalize = Character.isWhitespace(ch); }
        return new Descriptor(key, prefix + label, icon, match);
    }
    private static void add(Map<String, Descriptor> out, Descriptor descriptor) { out.put(descriptor.key, descriptor); }
    private static String upperSnake(String input) {
        input = input.replace('-', '_');
        StringBuilder value = new StringBuilder(String.valueOf(Character.toUpperCase(input.charAt(0))));
        boolean separated = false;
        for (int i = 1; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (ch == '_') { separated = true; value.append(ch); }
            else if (Character.isLowerCase(ch)) { separated = false; value.append(Character.toUpperCase(ch)); }
            else { if (!separated) value.append('_'); separated = true; value.append(ch); }
        }
        return value.toString();
    }
}
