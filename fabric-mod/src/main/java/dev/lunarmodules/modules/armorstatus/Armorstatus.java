package dev.lunarmodules.modules.armorstatus;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.HudColor;
import dev.lunarmodules.core.HudPlacement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.function.Predicate;

/** Armorstatus, C_03065 item elements and C_03067 independently placed children. */
public final class Armorstatus {
    public static final String ID = "ARMORSTATUS";
    public enum DurabilityPosition { TOP, BOTTOM, RIGHT, LEFT }
    public enum ListMode { VERTICAL, HORIZONTAL }
    public enum DamageDisplay { VALUE, PERCENT, NONE }
    public enum DamageThreshold { VALUE, PERCENT }
    public enum Anchor { TOP_LEFT, TOP_CENTER, TOP_RIGHT, MIDDLE_LEFT, MIDDLE_CENTER, MIDDLE_RIGHT,
        BOTTOM_LEFT, BOTTOM_CENTER_L, BOTTOM_CENTER_R, BOTTOM_RIGHT;
        public boolean right() { return this == TOP_RIGHT || this == MIDDLE_RIGHT || this == BOTTOM_RIGHT || this == BOTTOM_CENTER_L; }
    }
    public enum Slot {
        HELD_ITEM("held", -1, 0), HELMET("helmet", 3, 60), CHESTPLATE("chestplate", 2, 45),
        LEGGINGS("leggings", 1, 30), BOOTS("boots", 0, 15), OFF_HAND_HELD_ITEM("held_off_hand", -2, 75);
        public final String type;
        public final int slotId, defaultPosOffset;
        Slot(String type, int slotId, int offset) { this.type = type; this.slotId = slotId; defaultPosOffset = offset; }
        public boolean armor() { return slotId >= 0; }
    }
    public enum Material { DIAMOND, NETHERITE, LEATHER, COPPER, CHAIN, IRON, GOLD, TURTLE, TURTLE_SCUTE, ARMADILLO, UNKNOWN }
    public record Item(String registryName, boolean empty, boolean arrow, boolean bow, Material armorMaterial) {
        public Item { Objects.requireNonNull(registryName); }
    }
    public record Enchantment(boolean protection, int level) {}
    public record Stack(Item item, String displayName, int count, int damage, int maxDamage, int maxStackSize,
                        boolean damageableIgnoringUnbreakable, boolean damageable, boolean damaged,
                        float armorToughness, List<Enchantment> enchantments) {
        public Stack { Objects.requireNonNull(item); Objects.requireNonNull(displayName); enchantments = List.copyOf(enchantments); }
    }
    /** armor uses bridge inventory order; this module reverses slot indices from version 29. */
    public record Inventory(List<Stack> main, List<Stack> armor, List<Stack> offhand, Stack held) {
        public Inventory { main = copy(main); armor = copy(armor); offhand = copy(offhand); }
        private static List<Stack> copy(List<Stack> stacks) { return Collections.unmodifiableList(new ArrayList<>(stacks)); }
    }
    public interface ItemProvider {
        /** Null means there is no player; tick state then remains unchanged, as in m_15279. */
        Inventory inventory();
        /** Registry-sourced original preview items; offhand may be null when its bridge item is unavailable. */
        Stack previewItem(Slot slot);
    }
    public interface Metrics { float textWidth(String text); float fontHeight(); }
    /** Host must implement item lighting, z transforms and legacy GL transitions, not text placeholders. */
    public interface Canvas extends Metrics, HudCanvas {
        void push(float x, float y, float scale);
        void pushDepth(float z);
        void pop();
        void fill(float x, float y, float width, float height, int argb);
        void durabilityFill(float x, float y, float width, float height, int argb, boolean modernRectMode);
        void text(String text, float x, float y, int argb, boolean shadow);
        void colorWhite();
        float itemDepth();
        void itemDepth(float value);
        void beginItemLighting();
        void endItemLighting();
        void item(Stack stack, int x, int y);
        void legacyDurabilityState(boolean entering);
    }
    public static final class Placement {
        public float x, y, scale = 1, width, height;
        public Anchor anchor;
        public Placement(float x, float y, Anchor anchor) { this.x = x; this.y = y; this.anchor = anchor; }
        public Point resolve(int vw, int vh, float pixelRatio) {
            HudPlacement p = HudPlacement.calculate(dev.lunarmodules.core.Anchor.valueOf(anchor.name()),
                    vw, vh, width, height, x, y, scale).pixelAligned(pixelRatio);
            return new Point(p.x(), p.y());
        }
    }
    public static final class Settings {
        public boolean enabled = true, itemName, itemCount = true, showWhileTyping, moveArmorIndividually,
                textShadow = true, damageOverlay = true, itemDamage = true, armorDamage = true,
                maxDamage, hideUnbreakableDurability = true, staticDamageColors;
        public DurabilityPosition durabilityPosition = DurabilityPosition.RIGHT;
        public ListMode listMode = ListMode.VERTICAL;
        public DamageDisplay damageDisplay = DamageDisplay.VALUE;
        /** The original registers this setting but never reads it in C_03065 or m_15278. */
        public DamageThreshold damageThreshold = DamageThreshold.PERCENT;
        public int nameTextColor = -1, lowestColor = -5636096, lowColor = -43691, mediumLowColor = -22016,
                mediumColor = -171, highColor = -11141291, highestColor = -1;
        public HudColor nameTextColorEffect, lowestColorEffect, lowColorEffect, mediumLowColorEffect,
                mediumColorEffect, highColorEffect, highestColorEffect;
        public final Placement placement = new Placement(0, 0, Anchor.BOTTOM_RIGHT);
    }
    public static final class ChildSettings {
        public boolean enabled = true;
        public DurabilityPosition durabilityPosition = DurabilityPosition.RIGHT;
        public final Placement placement;
        private ChildSettings(Slot slot) { placement = new Placement(0, -slot.defaultPosOffset, Anchor.BOTTOM_RIGHT); }
        public String getId(Slot slot) { return "ARMORSTATUS_" + slot.name() + "_CHILD"; }
        public void migrateMissingDurabilityPosition(boolean keyPresent) {
            if (!keyPresent && placement.anchor.right()) durabilityPosition = DurabilityPosition.LEFT;
        }
    }
    public record Point(float x, float y) {}
    public record Size(float width, float height) {}
    public record Frame(boolean preview, boolean chatOpen) {}
    public record Rendered(Slot slot, Point origin, Size size) {}
    public record RenderResult(boolean visible, Size groupSize, List<Rendered> children) {}
    public final class Element {
        public final Stack stack;
        public final boolean armor;
        public final int width, height, nameWidth, durabilityWidth;
        public final String itemName, durability;
        public final int durabilityColor;
        private final int durabilityBand;
        private Element(Stack stack, boolean armor, Metrics metrics) {
            this.stack = stack; this.armor = armor;
            int font = (int) metrics.fontHeight();
            height = settings.itemName ? Math.max(font * 2, 16) : Math.max(font, 16);
            String damage = "";
            int band = damageBand(100);
            if ((armor && settings.armorDamage || !armor && settings.itemDamage) && stack.damageableIgnoringUnbreakable) {
                int max = stack.maxDamage, remaining = max - stack.damage;
                if (settings.damageDisplay == DamageDisplay.VALUE) {
                    band = damageBand(remaining * 100 / max);
                    damage = remaining + (settings.maxDamage ? "/" + max : "");
                } else if (settings.damageDisplay == DamageDisplay.PERCENT) {
                    band = damageBand(remaining * 100 / max); damage = remaining * 100 / max + "%";
                }
            }
            durability = damage; durabilityBand = band; durabilityColor = bandColor(band);
            durabilityWidth = (int) metrics.textWidth(stripFormatting(damage));
            itemName = settings.itemName ? stack.displayName : "";
            nameWidth = (int) metrics.textWidth(stripFormatting(itemName));
            width = settings.itemName ? (int) (20 + Math.max(metrics.textWidth(stripFormatting(itemName)), durabilityWidth)) : 20 + durabilityWidth;
        }
        public boolean hasDurability() { return !durability.isEmpty() && (stack.damageable || !settings.hideUnbreakableDurability); }
        public void render(Canvas c, Inventory inventory, float x, float y, DurabilityPosition position) {
            boolean left = position == DurabilityPosition.LEFT;
            int ix = (int) (left ? x - 18 : x), iy = (int) y;
            c.beginItemLighting();
            try { c.item(stack, ix, iy); overlay(c, inventory, stack, ix, iy); }
            finally { c.endItemLighting(); }
            if (left) {
                ColorPainter.text(c, itemName, x - 20 - nameWidth, y, settings.nameTextColor, settings.nameTextColorEffect, settings.textShadow);
                if (hasDurability()) ColorPainter.text(c, durability, x - 20 - durabilityWidth, y + (settings.itemName ? height / 2 : height / 4), bandColor(durabilityBand), bandEffect(durabilityBand), settings.textShadow);
            } else {
                if (!hasDurability() && position == DurabilityPosition.TOP) y++;
                ColorPainter.text(c, itemName, x + 18, y + (position == DurabilityPosition.TOP || position == DurabilityPosition.BOTTOM ? 4 : 0), settings.nameTextColor, settings.nameTextColorEffect, settings.textShadow);
                if (hasDurability()) {
                    float tx = x + 18, ty = y + (settings.itemName ? height / 2 : height / 4);
                    if (position == DurabilityPosition.BOTTOM) {
                        ty += 8; if (!settings.itemName) ty += 5;
                        tx = x;
                        if (!settings.itemName && settings.maxDamage) tx -= durabilityWidth / 4 + 3;
                    } else if (position == DurabilityPosition.TOP) {
                        ty -= height - 1; tx = x;
                        if (!settings.itemName && settings.maxDamage) tx -= durabilityWidth / 4 + 3;
                    }
                    ColorPainter.text(c, durability, tx, ty, bandColor(durabilityBand), bandEffect(durabilityBand), settings.textShadow);
                }
            }
        }
    }
    public final Settings settings = new Settings();
    public final ArmorProtection protection;
    private final int version;
    private final boolean legacyGlOverlay;
    private final Map<Slot, ChildSettings> children = new EnumMap<>(Slot.class);
    private final Map<Slot, Element> elements = new EnumMap<>(Slot.class), preview = new EnumMap<>(Slot.class);
    public Armorstatus(int version, boolean legacyGlOverlay) {
        this.version = version; this.legacyGlOverlay = legacyGlOverlay;
        for (Slot slot : Slot.values()) if (slot != Slot.OFF_HAND_HELD_ITEM || version >= 5) children.put(slot, new ChildSettings(slot));
        protection = new ArmorProtection(version);
    }
    public String getId() { return ID; }
    public Map<Slot, ChildSettings> children() { return Collections.unmodifiableMap(children); }
    public Map<Slot, Element> elements() { return Collections.unmodifiableMap(elements); }
    public Map<Slot, Element> previewElements() { return Collections.unmodifiableMap(preview); }
    public void migrateMissingDurabilityPosition(boolean present) {
        if (!present && settings.placement.anchor.right()) settings.durabilityPosition = DurabilityPosition.LEFT;
    }
    public int damageColor(int remaining) {
        return bandColor(damageBand(remaining));
    }
    private int damageBand(int remaining) {
        if (settings.staticDamageColors) return 5;
        return remaining <= 10 ? 0 : remaining <= 25 ? 1 : remaining <= 40 ? 2 : remaining <= 60 ? 3 : remaining <= 80 ? 4 : 5;
    }
    private int bandColor(int band) {
        return switch (band) {
            case 0 -> settings.lowestColor; case 1 -> settings.lowColor; case 2 -> settings.mediumLowColor;
            case 3 -> settings.mediumColor; case 4 -> settings.highColor; default -> settings.highestColor;
        };
    }
    private HudColor bandEffect(int band) {
        return switch (band) {
            case 0 -> settings.lowestColorEffect; case 1 -> settings.lowColorEffect; case 2 -> settings.mediumLowColorEffect;
            case 3 -> settings.mediumColorEffect; case 4 -> settings.highColorEffect; default -> settings.highestColorEffect;
        };
    }
    public static String stripFormatting(String text) { return text.replaceAll("(?i)§[0-9a-fklmnor]", ""); }
    public Stack equipped(Inventory inventory, Slot slot) {
        return switch (slot) {
            case HELD_ITEM -> inventory.held;
            case OFF_HAND_HELD_ITEM -> inventory.offhand.isEmpty() ? null : inventory.offhand.get(0);
            default -> inventory.armor.get(version >= 29 ? 3 - slot.slotId : slot.slotId);
        };
    }
    private static boolean usable(Stack stack) { return stack != null && !stack.item.empty; }
    public void onTick(ItemProvider provider, Metrics metrics) {
        Inventory inventory = provider.inventory();
        if (inventory == null) return;
        elements.clear();
        for (Map.Entry<Slot, ChildSettings> child : children.entrySet()) if (child.getValue().enabled) {
            Stack stack = equipped(inventory, child.getKey());
            if (usable(stack)) elements.put(child.getKey(), new Element(stack, child.getKey().armor(), metrics));
        }
    }
    public void onInventoryChanged(ItemProvider provider, Locale locale) { protection.update(provider.inventory(), locale); }
    public void preparePreview(ItemProvider provider, Metrics metrics) {
        preview.clear();
        Inventory inventory = provider.inventory();
        for (Map.Entry<Slot, ChildSettings> child : children.entrySet()) if (child.getValue().enabled) {
            Slot slot = child.getKey();
            Stack stack = !slot.armor() && inventory != null ? equipped(inventory, slot) : null;
            if (!usable(stack)) stack = provider.previewItem(slot);
            if (stack == null && slot != Slot.OFF_HAND_HELD_ITEM) throw new IllegalStateException("Original preview item required for " + slot);
            if (stack != null) preview.put(slot, new Element(stack, slot.armor(), metrics));
        }
    }
    public RenderResult render(Canvas c, ItemProvider provider, Frame frame, int vw, int vh) { return render(c, provider, frame, vw, vh, 1); }
    public RenderResult render(Canvas c, ItemProvider provider, Frame frame, int vw, int vh, float pixelRatio) {
        if (!settings.enabled) return new RenderResult(false, groupSize(), List.of());
        boolean protectionVisible = protection.render(c, frame.preview, vw, vh, pixelRatio);
        // Original grouped predicate always rebuilds editor elements, including when the group is hidden.
        if (frame.preview) preparePreview(provider, c);
        Map<Slot, Element> active = frame.preview ? preview : elements;
        if (!settings.showWhileTyping && frame.chatOpen) return new RenderResult(protectionVisible, groupSize(), List.of());
        Inventory inventory = provider.inventory();
        List<Rendered> rendered = new ArrayList<>();
        if (settings.moveArmorIndividually) {
            for (Map.Entry<Slot, ChildSettings> entry : children.entrySet()) {
                Element element = active.get(entry.getKey()); ChildSettings child = entry.getValue();
                if (!child.enabled || element == null) continue;
                Placement p = child.placement; Point origin = p.resolve(vw, vh, pixelRatio);
                c.push(0, 0, p.scale);
                float depth = c.itemDepth();
                try {
                    float shiftX = child.durabilityPosition == DurabilityPosition.LEFT ? p.width : 0;
                    float extraHeight = child.durabilityPosition == DurabilityPosition.TOP || child.durabilityPosition == DurabilityPosition.BOTTOM ? 12 : 0;
                    element.render(c, inventory, origin.x + shiftX, origin.y + (child.durabilityPosition == DurabilityPosition.TOP ? extraHeight : 0), child.durabilityPosition);
                    p.width = element.width; p.height = element.height + extraHeight;
                } finally { c.itemDepth(depth); c.pop(); }
                rendered.add(new Rendered(entry.getKey(), origin, new Size(p.width, p.height)));
            }
        } else if (!active.isEmpty()) {
            Placement p = settings.placement; Point origin = p.resolve(vw, vh, pixelRatio);
            c.push(0, 0, p.scale);
            try { renderGroupAt(c, inventory, active, origin.x, origin.y); } finally { c.pop(); }
            return new RenderResult(true, groupSize(), List.of());
        }
        return new RenderResult(protectionVisible || !rendered.isEmpty(), groupSize(), List.copyOf(rendered));
    }
    public Size groupSize() { return new Size(settings.placement.width, settings.placement.height); }
    /** Draws current tick elements at explicit unscaled coordinates; useful to embed in another HUD. */
    public Size renderGroupAt(Canvas c, ItemProvider provider, float x, float y, boolean editor) {
        if (editor) preparePreview(provider, c);
        return renderGroupAt(c, provider.inventory(), editor ? preview : elements, x, y);
    }
    private Size renderGroupAt(Canvas c, Inventory inventory, Map<Slot, Element> active, float x, float y) {
        c.colorWhite(); float depth = c.itemDepth();
        Placement p = settings.placement;
        try {
            if (settings.listMode == ListMode.VERTICAL) {
                int offset = 0, width = 0;
                DurabilityPosition position = settings.durabilityPosition;
                boolean firstTop = false;
                if (position == DurabilityPosition.TOP) {
                    Element first = active.get(Slot.HELD_ITEM);
                    if (first != null && first.hasDurability()) { firstTop = true; y += 12; }
                }
                for (Slot slot : Slot.values()) {
                    Element e = active.get(slot); if (e == null) continue;
                    float ex = x;
                    if (!settings.itemName && (position == DurabilityPosition.BOTTOM || position == DurabilityPosition.TOP))
                        ex += p.width / 2 - e.width / 4 + (settings.maxDamage ? 7 : 1);
                    e.render(c, inventory, ex + (position == DurabilityPosition.LEFT ? p.width : 0), y + offset, position);
                    offset += settings.itemName ? 18 : 16;
                    // Precedence in original: TOP always adds eleven, even without a durability label.
                    if (e.hasDurability() && position == DurabilityPosition.BOTTOM || position == DurabilityPosition.TOP) offset += 11;
                    if (e.width > width) {
                        width = e.width;
                        if (!settings.itemName && (position == DurabilityPosition.BOTTOM || position == DurabilityPosition.TOP)) width -= 19;
                    }
                }
                if (!firstTop && position == DurabilityPosition.TOP) offset -= 11;
                p.width = width; p.height = offset;
            } else {
                int offset = 0, height = 0;
                boolean right = p.anchor.right();
                for (Slot slot : Slot.values()) {
                    Element e = active.get(slot); if (e == null) continue;
                    if (right) offset += e.width;
                    e.render(c, inventory, x + offset, y, right ? DurabilityPosition.LEFT : DurabilityPosition.RIGHT);
                    if (!right) offset += e.width;
                    // The original adds the new greater height, rather than assigning it.
                    if (e.height > height) height += e.height;
                }
                p.width = offset; p.height = height;
            }
        } finally { c.colorWhite(); c.itemDepth(depth); }
        return groupSize();
    }
    public static int count(Inventory inventory, Predicate<Item> predicate, int damage) {
        if (inventory == null) return 0;
        int count = 0;
        for (Stack stack : inventory.main) if (stack != null && predicate.test(stack.item) && (damage == -1 || stack.damage == damage)) count += stack.count;
        Stack offhand = inventory.offhand.isEmpty() ? null : inventory.offhand.get(0);
        if (offhand != null && predicate.test(offhand.item) && (damage == -1 || offhand.damage == damage)) count += offhand.count;
        return count;
    }
    private void overlay(Canvas c, Inventory inventory, Stack stack, int x, int y) {
        if (!settings.damageOverlay && !settings.itemCount) return;
        c.pushDepth(500);
        try {
            if (stack.damaged && settings.damageOverlay) {
                int width = (int) Math.round(13.0 - stack.damage * 13.0 / stack.maxDamage);
                int green = (int) Math.round(255.0 - stack.damage * 255.0 / stack.maxDamage);
                int color = 255 - green << 16 | green << 8, backing = (255 - green) / 4 << 16 | 16128;
                if (legacyGlOverlay) c.legacyDurabilityState(true);
                try {
                    c.durabilityFill(x + 2, y + 14, 13, 2, -16777216, version >= 30);
                    c.durabilityFill(x + 2, y + 14, 12, 1, 0xff000000 | backing, version >= 30);
                    c.durabilityFill(x + 2, y + 14, width, 1, 0xff000000 | color, version >= 30);
                } finally { if (legacyGlOverlay) c.legacyDurabilityState(false); }
            }
            if (settings.itemCount) {
                int count = 0;
                if (stack.maxStackSize > 1) count = count(inventory, item -> item.registryName.equals(stack.item.registryName), stack.damage);
                else if (stack.item.bow) count = count(inventory, Item::arrow, -1);
                if (count > 1) {
                    String value = String.valueOf(count);
                    c.text(value, x + 17 - c.textWidth(value), y + 9, -1, true);
                }
            }
        } finally { c.pop(); }
    }
}
