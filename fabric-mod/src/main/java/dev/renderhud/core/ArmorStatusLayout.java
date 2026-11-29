package dev.renderhud.core;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.ToDoubleFunction;

/**
 * Armor Status geometry ported from Lunar's item helper (metrics, durability text, colour
 * thresholds, overlay bar and per-side text placement), its aggregate list renderer and the
 * individually placed child renderer.
 */
public final class ArmorStatusLayout {
    public static final int ICON_WIDTH = 16;
    public static final int ICON_HEIGHT = 16;
    public static final int PADDING = 2;

    private ArmorStatusLayout() {
    }

    public record TextMetrics(ToDoubleFunction<String> textWidth, float fontHeight) {
        public TextMetrics {
            Objects.requireNonNull(textWidth, "textWidth");
            if (!Float.isFinite(fontHeight) || fontHeight < 0.0f) {
                throw new IllegalArgumentException("fontHeight must be finite and non-negative");
            }
        }

        public float width(String text) {
            double width = textWidth.applyAsDouble(stripFormatting(text));
            if (!Double.isFinite(width) || width < 0.0) {
                throw new IllegalArgumentException("textWidth must return finite non-negative values");
            }
            return (float) width;
        }
    }

    /** Vanilla-style durability bar: a 13x2 black strip, a 12x1 shade and the remaining-durability fill. */
    public record DamageBar(int width, int color, int backgroundColor) {
    }

    public record Item(ArmorStatusSlot slot, String id, boolean armor, String name, int nameWidth,
                       String durability, int durabilityWidth, int damageColor, boolean hasDurability,
                       Optional<DamageBar> bar, Optional<String> count, int countWidth,
                       int width, int height) {
        public Item {
            Objects.requireNonNull(slot, "slot");
            Objects.requireNonNull(id, "id");
            Objects.requireNonNull(name, "name");
            Objects.requireNonNull(durability, "durability");
            Objects.requireNonNull(bar, "bar");
            Objects.requireNonNull(count, "count");
        }

        public Optional<String> durabilityText() {
            return hasDurability ? Optional.of(durability) : Optional.empty();
        }
    }

    /** One item helper draw call with every position it produces. */
    public record Draw(Item item, ArmorStatusSettings.DurabilityPosition side, int iconX, int iconY,
                       float nameX, float nameY, float durabilityX, float durabilityY,
                       float countX, float countY) {
        public Draw {
            Objects.requireNonNull(item, "item");
            Objects.requireNonNull(side, "side");
        }
    }

    public record Aggregate(List<Draw> draws, ArmorStatusSettings.ListMode mode,
                            float width, float height) {
        public Aggregate {
            draws = List.copyOf(draws);
            Objects.requireNonNull(mode, "mode");
        }

        public List<Item> items() {
            return draws.stream().map(Draw::item).toList();
        }
    }

    /** An individually moved child: its draw relative to the child origin and its published size. */
    public record Child(Draw draw, float width, float height) {
        public Child {
            Objects.requireNonNull(draw, "draw");
        }

        public ArmorStatusSlot slot() {
            return draw.item().slot();
        }

        public Item item() {
            return draw.item();
        }
    }

    public record Layout(Optional<Aggregate> aggregate, List<Child> individual) {
        public Layout {
            Objects.requireNonNull(aggregate, "aggregate");
            individual = List.copyOf(individual);
        }
    }

    public static Layout measure(ArmorStatusInput input, ArmorStatusSettings settings,
                                 TextMetrics metrics) {
        return measure(input, settings, metrics, HudAnchor.BOTTOM_RIGHT);
    }

    /** {@code aggregateAnchor} decides the horizontal list direction, as in the source renderer. */
    public static Layout measure(ArmorStatusInput input, ArmorStatusSettings settings,
                                 TextMetrics metrics, HudAnchor aggregateAnchor) {
        Objects.requireNonNull(input, "input");
        Objects.requireNonNull(settings, "settings");
        Objects.requireNonNull(metrics, "metrics");
        Objects.requireNonNull(aggregateAnchor, "aggregateAnchor");
        ArmorStatusSettings normalized = settings.copy();
        normalized.normalize();
        Map<ArmorStatusSlot, Item> items = new EnumMap<>(ArmorStatusSlot.class);
        for (ArmorStatusSlot slot : ArmorStatusSlot.values()) {
            input.item(slot).ifPresent(item -> items.put(slot, measureItem(slot, item, normalized, metrics)));
        }
        if (normalized.moveArmorIndividually) {
            List<Child> children = new ArrayList<>();
            for (Item item : items.values()) children.add(child(item, normalized, metrics));
            return new Layout(Optional.empty(), children);
        }
        return new Layout(Optional.of(aggregate(items, normalized, metrics, aggregateAnchor)), List.of());
    }

    public static Item measureItem(ArmorStatusSlot slot, ArmorStatusInput.ItemData item,
                                   ArmorStatusSettings settings, TextMetrics metrics) {
        Objects.requireNonNull(slot, "slot");
        Objects.requireNonNull(item, "item");
        int fontHeight = (int) metrics.fontHeight();
        int height = settings.itemName ? Math.max(fontHeight * 2, ICON_HEIGHT) : Math.max(fontHeight, ICON_HEIGHT);
        boolean armor = isArmor(slot);
        int damageColor = damageColor(100, settings);
        String durability = "";
        boolean damageEnabled = armor ? settings.armorDamage : settings.itemDamage;
        if (damageEnabled && item.damageable() && !item.unbreakable() && item.damage().isPresent()) {
            ArmorStatusInput.Damage damage = item.damage().get();
            int max = damage.maxDamage();
            int remaining = max - damage.damageTaken();
            damageColor = damageColor(remaining * 100 / max, settings);
            durability = settings.damageDisplay == ArmorStatusSettings.DamageDisplay.PERCENT
                    ? remaining * 100 / max + "%"
                    : remaining + (settings.maxDamage ? "/" + max : "");
        }
        int durabilityWidth = (int) metrics.width(durability);
        int width = PADDING + ICON_WIDTH + PADDING + durabilityWidth;
        String name = "";
        if (settings.itemName) {
            name = item.displayName().orElse("");
            width = (int) ((float) (PADDING + ICON_WIDTH + PADDING)
                    + Math.max(metrics.width(name), (float) durabilityWidth));
        }
        int nameWidth = (int) metrics.width(name);
        boolean hasDurability = !durability.isEmpty()
                && (item.damageable() || !settings.hideUnbreakableDurability);
        Optional<DamageBar> bar = Optional.empty();
        if (settings.damageOverlay && item.damageable() && item.damage().isPresent()
                && item.damage().get().damageTaken() > 0) {
            ArmorStatusInput.Damage damage = item.damage().get();
            int barWidth = (int) Math.round(13.0 - (double) damage.damageTaken() * 13.0 / (double) damage.maxDamage());
            int green = (int) Math.round(255.0 - (double) damage.damageTaken() * 255.0 / (double) damage.maxDamage());
            int color = 0xFF000000 | (255 - green) << 16 | green << 8;
            int background = 0xFF000000 | (255 - green) / 4 << 16 | 0x3F00;
            bar = Optional.of(new DamageBar(barWidth, color, background));
        }
        Optional<String> count = settings.itemCount && item.count() > 1
                ? Optional.of(Integer.toString(item.count())) : Optional.empty();
        int countWidth = count.map(value -> (int) metrics.width(value)).orElse(0);
        return new Item(slot, item.id(), armor, name, nameWidth, durability, durabilityWidth, damageColor,
                hasDurability, bar, count, countWidth, width, height);
    }

    /** Source thresholds; values above 80 percent use the highest colour. */
    public static int damageColor(int percent, ArmorStatusSettings settings) {
        Objects.requireNonNull(settings, "settings");
        if (settings.staticDamageColors) return settings.highestColor;
        if (percent <= 10) return settings.lowestColor;
        if (percent <= 25) return settings.lowColor;
        if (percent <= 40) return settings.mediumLowColor;
        if (percent <= 60) return settings.mediumColor;
        if (percent <= 80) return settings.highColor;
        return settings.highestColor;
    }

    public static int damageColor(ArmorStatusInput.Damage damage, ArmorStatusSettings settings) {
        Objects.requireNonNull(damage, "damage");
        return damageColor(damage.remaining() * 100 / damage.maxDamage(), settings);
    }

    /** The item helper's draw: icon, overlay, name and durability positions for one side. */
    public static Draw draw(Item item, float x, float y, ArmorStatusSettings.DurabilityPosition side,
                            ArmorStatusSettings settings) {
        int textInset = PADDING + ICON_WIDTH + PADDING;
        int iconX;
        int iconY;
        float nameX;
        float nameY;
        float durabilityX;
        float durabilityY;
        if (side == ArmorStatusSettings.DurabilityPosition.LEFT) {
            iconX = (int) (x - (float) (ICON_WIDTH + PADDING));
            iconY = (int) y;
            nameX = x - (float) textInset - (float) item.nameWidth();
            nameY = y;
            durabilityX = x - (float) textInset - (float) item.durabilityWidth();
            durabilityY = y + (float) (settings.itemName ? item.height() / 2 : item.height() / 4);
        } else {
            iconX = (int) x;
            iconY = (int) y;
            if (!item.hasDurability() && side == ArmorStatusSettings.DurabilityPosition.TOP) y += 1.0f;
            boolean vertical = side == ArmorStatusSettings.DurabilityPosition.BOTTOM
                    || side == ArmorStatusSettings.DurabilityPosition.TOP;
            nameX = x + (float) ICON_WIDTH + (float) PADDING;
            nameY = y + (float) (vertical ? 4 : 0);
            durabilityX = x + (float) ICON_WIDTH + (float) PADDING;
            durabilityY = y + (float) (settings.itemName ? item.height() / 2 : item.height() / 4);
            if (side == ArmorStatusSettings.DurabilityPosition.BOTTOM) {
                durabilityY += 8.0f;
                if (!settings.itemName) durabilityY += 5.0f;
                durabilityX = x;
                if (!settings.itemName && settings.maxDamage) {
                    durabilityX -= (float) (item.durabilityWidth() / 4 + 3);
                }
            } else if (side == ArmorStatusSettings.DurabilityPosition.TOP) {
                durabilityY -= (float) (item.height() - 1);
                durabilityX = x;
                if (!settings.itemName && settings.maxDamage) {
                    durabilityX -= (float) (item.durabilityWidth() / 4 + 3);
                }
            }
        }
        float countX = (float) (iconX + 19 - 2) - (float) item.countWidth();
        float countY = (float) (iconY + 6 + 3);
        return new Draw(item, side, iconX, iconY, nameX, nameY, durabilityX, durabilityY, countX, countY);
    }

    private static Aggregate aggregate(Map<ArmorStatusSlot, Item> items, ArmorStatusSettings settings,
                                       TextMetrics metrics, HudAnchor anchor) {
        List<Draw> draws = new ArrayList<>();
        if (settings.listMode == ArmorStatusSettings.ListMode.HORIZONTAL) {
            boolean right = isRight(anchor);
            int advance = 0;
            int height = 0;
            for (ArmorStatusSlot slot : ArmorStatusSlot.values()) {
                Item item = items.get(slot);
                if (item == null) continue;
                if (right) advance += item.width();
                draws.add(draw(item, (float) advance, 0.0f, right
                        ? ArmorStatusSettings.DurabilityPosition.LEFT
                        : ArmorStatusSettings.DurabilityPosition.RIGHT, settings));
                if (!right) advance += item.width();
                if (item.height() > height) height += item.height();
            }
            return new Aggregate(draws, settings.listMode, advance, height);
        }

        ArmorStatusSettings.DurabilityPosition side = settings.durabilityPosition;
        boolean vertical = side == ArmorStatusSettings.DurabilityPosition.BOTTOM
                || side == ArmorStatusSettings.DurabilityPosition.TOP;
        // The source reads the width published by its previous frame; the steady-state width is used here.
        int width = 0;
        for (ArmorStatusSlot slot : ArmorStatusSlot.values()) {
            Item item = items.get(slot);
            if (item == null || item.width() <= width) continue;
            width = item.width();
            if (!settings.itemName && vertical) width -= 19;
        }
        float startY = 0.0f;
        boolean headroom = false;
        Item held = items.get(ArmorStatusSlot.HELD_ITEM);
        if (side == ArmorStatusSettings.DurabilityPosition.TOP && held != null && held.hasDurability()) {
            headroom = true;
            startY += 12.0f;
        }
        int advance = 0;
        for (ArmorStatusSlot slot : ArmorStatusSlot.values()) {
            Item item = items.get(slot);
            if (item == null) continue;
            float drawX = 0.0f;
            if (!settings.itemName && vertical) {
                drawX += (float) width / 2.0f - (float) (item.width() / 4) + (float) (settings.maxDamage ? 7 : 1);
            }
            draws.add(draw(item, drawX + (side == ArmorStatusSettings.DurabilityPosition.LEFT ? (float) width : 0.0f),
                    startY + (float) advance, side, settings));
            advance += settings.itemName ? 18 : 16;
            if (item.hasDurability() && side == ArmorStatusSettings.DurabilityPosition.BOTTOM
                    || side == ArmorStatusSettings.DurabilityPosition.TOP) {
                advance += 11;
            }
        }
        if (!headroom && side == ArmorStatusSettings.DurabilityPosition.TOP && !draws.isEmpty()) advance -= 11;
        return new Aggregate(draws, settings.listMode, width, advance);
    }

    private static Child child(Item item, ArmorStatusSettings settings, TextMetrics metrics) {
        ArmorStatusSettings.DurabilityPosition side = settings.durabilityPosition;
        float extra = side == ArmorStatusSettings.DurabilityPosition.TOP
                || side == ArmorStatusSettings.DurabilityPosition.BOTTOM ? 12.0f : 0.0f;
        float drawX = side == ArmorStatusSettings.DurabilityPosition.LEFT ? item.width() : 0.0f;
        float drawY = side == ArmorStatusSettings.DurabilityPosition.TOP ? extra : 0.0f;
        return new Child(draw(item, drawX, drawY, side, settings), item.width(), item.height() + extra);
    }

    private static boolean isArmor(ArmorStatusSlot slot) {
        return slot != ArmorStatusSlot.HELD_ITEM && slot != ArmorStatusSlot.OFF_HAND_HELD_ITEM;
    }

    private static boolean isRight(HudAnchor anchor) {
        return anchor == HudAnchor.TOP_RIGHT || anchor == HudAnchor.MIDDLE_RIGHT || anchor == HudAnchor.BOTTOM_RIGHT;
    }

    private static String stripFormatting(String text) {
        return text.replaceAll("(?i)\u00a7[0-9a-fklmnor]", "");
    }
}
