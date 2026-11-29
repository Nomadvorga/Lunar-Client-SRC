package dev.renderhud.core;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

/** Explicit equipment provider boundary. No Minecraft ItemStack is referenced. */
public record ArmorStatusInput(Map<ArmorStatusSlot, Optional<ItemData>> items,
                               boolean typing) {
    public ArmorStatusInput {
        Objects.requireNonNull(items, "items");
        EnumMap<ArmorStatusSlot, Optional<ItemData>> copy = new EnumMap<>(ArmorStatusSlot.class);
        items.forEach((slot, item) -> copy.put(Objects.requireNonNull(slot, "item slot"),
                Objects.requireNonNull(item, "item optional")));
        items = Map.copyOf(copy);
    }

    public static ArmorStatusInput empty() {
        return new ArmorStatusInput(Map.of(), false);
    }

    public Optional<ItemData> item(ArmorStatusSlot slot) {
        return items.getOrDefault(Objects.requireNonNull(slot, "slot"), Optional.empty());
    }

    public record ItemData(String id, Optional<String> displayName, int count,
                           Optional<Damage> damage, boolean damageable, boolean unbreakable) {
        public ItemData {
            Objects.requireNonNull(id, "id");
            Objects.requireNonNull(displayName, "displayName");
            Objects.requireNonNull(damage, "damage");
            if (id.isBlank()) throw new IllegalArgumentException("item id must not be blank");
            if (count < 0) throw new IllegalArgumentException("item count must be non-negative");
        }

        public static ItemData named(String id, String name, int count, Damage damage) {
            return new ItemData(id, Optional.of(name), count, Optional.ofNullable(damage),
                    damage != null, false);
        }

        public static ItemData of(String id, int count, Damage damage, boolean damageable,
                                  boolean unbreakable) {
            return new ItemData(id, Optional.empty(), count, Optional.ofNullable(damage),
                    damageable, unbreakable);
        }
    }

    /** damageTaken is the source item damage value; maxDamage is the source maximum. */
    public record Damage(int damageTaken, int maxDamage) {
        public Damage {
            if (maxDamage <= 0) throw new IllegalArgumentException("maxDamage must be positive");
            if (damageTaken < 0 || damageTaken > maxDamage) {
                throw new IllegalArgumentException("damageTaken must be within maxDamage");
            }
        }

        public double remainingFraction() {
            return (double) (maxDamage - damageTaken) / maxDamage;
        }

        public int remaining() {
            return maxDamage - damageTaken;
        }
    }

    /** Adapter-owned supplier wrapper; an absent item is never synthesized. */
    public record Provider(Supplier<ArmorStatusInput> source) {
        public Provider {
            Objects.requireNonNull(source, "source");
        }

        public ArmorStatusInput snapshot() {
            return Objects.requireNonNull(source.get(), "provider snapshot");
        }
    }
}
