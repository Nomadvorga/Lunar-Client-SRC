package dev.renderhud.core;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.function.ToDoubleFunction;

/** Deterministic Armor item measurements, damage text and aggregate recurrence. */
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

    public record Item(ArmorStatusSlot slot, String id, Optional<String> name, Optional<String> count,
                       Optional<String> durability, OptionalInt damageColor, float width, float height) {
        public Item {
            Objects.requireNonNull(slot, "slot");
            Objects.requireNonNull(id, "id");
            Objects.requireNonNull(name, "name");
            Objects.requireNonNull(count, "count");
            Objects.requireNonNull(durability, "durability");
            Objects.requireNonNull(damageColor, "damageColor");
            if (!Float.isFinite(width) || width < 0.0f || !Float.isFinite(height) || height < 0.0f) {
                throw new IllegalArgumentException("item dimensions must be finite and non-negative");
            }
        }
    }

    public record Aggregate(List<Item> items, ArmorStatusSettings.ListMode mode,
                            float width, float height) {
        public Aggregate {
            items = List.copyOf(items);
            Objects.requireNonNull(mode, "mode");
        }
    }

    public record Layout(Optional<Aggregate> aggregate, List<Item> individual) {
        public Layout {
            Objects.requireNonNull(aggregate, "aggregate");
            individual = List.copyOf(individual);
        }
    }

    public static Layout measure(ArmorStatusInput input, ArmorStatusSettings settings,
                                 TextMetrics metrics) {
        Objects.requireNonNull(input, "input");
        Objects.requireNonNull(settings, "settings");
        Objects.requireNonNull(metrics, "metrics");
        ArmorStatusSettings normalized = settings.copy();
        normalized.normalize();
        List<Item> items = new ArrayList<>();
        for (ArmorStatusSlot slot : ArmorStatusSlot.values()) {
            input.item(slot).map(item -> measureItem(slot, item, normalized, metrics)).ifPresent(items::add);
        }
        Optional<Aggregate> aggregate = normalized.moveArmorIndividually
                ? Optional.empty() : Optional.of(aggregate(items, normalized));
        return new Layout(aggregate, normalized.moveArmorIndividually ? items : List.of());
    }

    public static Item measureItem(ArmorStatusSlot slot, ArmorStatusInput.ItemData item,
                                   ArmorStatusSettings settings, TextMetrics metrics) {
        Optional<String> name = settings.itemName ? item.displayName() : Optional.empty();
        Optional<String> count = settings.itemCount && item.count() > 1
                ? Optional.of(Integer.toString(item.count())) : Optional.empty();
        Optional<String> durability = durabilityText(slot, item, settings);
        float damageWidth = durability.map(metrics::width).orElse(0.0f);
        float baseWidth = PADDING + ICON_WIDTH + PADDING;
        float width = baseWidth + damageWidth;
        if (name.isPresent()) width = baseWidth + Math.max(metrics.width(name.get()), damageWidth);
        float height = Math.max(metrics.fontHeight() * (name.isPresent() ? 2.0f : 1.0f), ICON_HEIGHT);
        if (durability.isPresent()) {
            height = switch (settings.durabilityPosition) {
                case TOP -> Math.max(height, 2.0f + ICON_HEIGHT + 2.0f);
                case BOTTOM -> Math.max(height, ICON_HEIGHT + 2.0f + metrics.fontHeight());
                case LEFT, RIGHT -> height;
            };
        }
        OptionalInt damageColor = durability.isPresent() && item.damage().isPresent()
                ? OptionalInt.of(damageColor(item.damage().get(), settings)) : OptionalInt.empty();
        return new Item(slot, item.id(), name, count, durability, damageColor, width, height);
    }

    public static int damageColor(ArmorStatusInput.Damage damage, ArmorStatusSettings settings) {
        Objects.requireNonNull(damage, "damage");
        Objects.requireNonNull(settings, "settings");
        double fraction = damage.remainingFraction();
        int[] colors = {settings.lowestColor, settings.lowColor, settings.mediumLowColor,
                settings.mediumColor, settings.highColor, settings.highestColor};
        if (settings.staticDamageColors) {
            int index = (int) Math.floor(fraction * colors.length);
            return colors[Math.clamp(index, 0, colors.length - 1)];
        }
        double scaled = fraction * (colors.length - 1);
        int lower = Math.clamp((int) Math.floor(scaled), 0, colors.length - 1);
        int upper = Math.min(colors.length - 1, lower + 1);
        return blend(colors[lower], colors[upper], scaled - lower);
    }

    private static Aggregate aggregate(List<Item> items, ArmorStatusSettings settings) {
        if (settings.listMode == ArmorStatusSettings.ListMode.HORIZONTAL) {
            int advance = 0;
            int height = 0;
            for (Item item : items) {
                advance += item.width();
                if (item.height() > height) height += (int) item.height();
            }
            return new Aggregate(items, settings.listMode, advance, height);
        }

        float advance = 0.0f;
        float width = 0.0f;
        for (Item item : items) {
            advance += settings.itemName ? 18.0f : 16.0f;
            if ((item.durability().isPresent() && settings.durabilityPosition
                    == ArmorStatusSettings.DurabilityPosition.BOTTOM)
                    || settings.durabilityPosition == ArmorStatusSettings.DurabilityPosition.TOP) {
                advance += 11.0f;
            }
            if (item.width() > width) {
                width = item.width();
                if (!settings.itemName && (settings.durabilityPosition == ArmorStatusSettings.DurabilityPosition.TOP
                        || settings.durabilityPosition == ArmorStatusSettings.DurabilityPosition.BOTTOM)) {
                    width -= 19.0f;
                }
            }
        }
        if (settings.durabilityPosition == ArmorStatusSettings.DurabilityPosition.TOP && !items.isEmpty()) {
            advance -= 11.0f;
        }
        return new Aggregate(items, settings.listMode, width, advance);
    }

    private static Optional<String> durabilityText(ArmorStatusSlot slot, ArmorStatusInput.ItemData item,
                                                   ArmorStatusSettings settings) {
        boolean enabled = isArmor(slot) ? settings.armorDamage : settings.itemDamage;
        if (!enabled || !item.damageable() || item.damage().isEmpty()
                || (item.unbreakable() && settings.hideUnbreakableDurability)) return Optional.empty();
        ArmorStatusInput.Damage damage = item.damage().get();
        return Optional.of(settings.damageDisplay == ArmorStatusSettings.DamageDisplay.PERCENT
                ? Math.round(damage.remainingFraction() * 100.0) + "%"
                : settings.maxDamage ? damage.remaining() + "/" + damage.maxDamage() : Integer.toString(damage.remaining()));
    }

    private static boolean isArmor(ArmorStatusSlot slot) {
        return slot != ArmorStatusSlot.HELD_ITEM && slot != ArmorStatusSlot.OFF_HAND_HELD_ITEM;
    }

    private static int blend(int first, int second, double amount) {
        int a = channel(first, 24) + (int) Math.round((channel(second, 24) - channel(first, 24)) * amount);
        int r = channel(first, 16) + (int) Math.round((channel(second, 16) - channel(first, 16)) * amount);
        int g = channel(first, 8) + (int) Math.round((channel(second, 8) - channel(first, 8)) * amount);
        int b = channel(first, 0) + (int) Math.round((channel(second, 0) - channel(first, 0)) * amount);
        return (Math.clamp(a, 0, 255) << 24) | (Math.clamp(r, 0, 255) << 16)
                | (Math.clamp(g, 0, 255) << 8) | Math.clamp(b, 0, 255);
    }

    private static int channel(int color, int shift) {
        return (color >>> shift) & 0xFF;
    }

    private static String stripFormatting(String text) {
        return text.replaceAll("§.", "");
    }
}
