package dev.renderhud.core;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;

/** Immutable Armor settings, aggregate/child placements and lifecycle state. */
public record ArmorStatusState(ArmorStatusSettings settings, HudWidgetPlacement aggregatePlacement,
                               Map<ArmorStatusSlot, HudWidgetPlacement> placements,
                               HudLifecycleReducer.State lifecycle) {
    /** Version 2: Lunar's load-time LEFT durability side for right-anchored aggregates. */
    public static final int CURRENT_VERSION = 2;

    public ArmorStatusState {
        Objects.requireNonNull(settings, "settings");
        Objects.requireNonNull(aggregatePlacement, "aggregatePlacement");
        Objects.requireNonNull(placements, "placements");
        Objects.requireNonNull(lifecycle, "lifecycle");
        EnumMap<ArmorStatusSlot, HudWidgetPlacement> copy = new EnumMap<>(ArmorStatusSlot.class);
        placements.forEach((slot, placement) -> copy.put(Objects.requireNonNull(slot, "placement slot"),
                Objects.requireNonNull(placement, "placement")));
        placements = Map.copyOf(copy);
    }

    public static ArmorStatusState defaults() {
        ArmorStatusSettings settings = ArmorStatusSettings.defaults();
        HudWidgetPlacement aggregate = HudWidgetPlacement.of(0.0f, 0.0f, HudAnchor.BOTTOM_RIGHT);
        // A fresh profile loads without "durabilityPosition", so the source flips it for right anchors.
        settings.durabilityPosition = ArmorStatusSettings.DurabilityPosition.LEFT;
        // A fresh Lunar profile loads without "durabilityPosition"; the right-aligned default anchor flips it.
        settings.durabilityPosition = ArmorStatusSettings.DurabilityPosition.LEFT;
        EnumMap<ArmorStatusSlot, HudWidgetPlacement> placements = new EnumMap<>(ArmorStatusSlot.class);
        for (ArmorStatusSlot slot : ArmorStatusSlot.values()) {
            placements.put(slot, new HudWidgetPlacement(0.0f, -slot.defaultPosOffset(), HudAnchor.BOTTOM_RIGHT, 1.0f));
        }
        return new ArmorStatusState(settings, aggregate, placements,
                HudLifecycleReducer.State.defaults(settings.enabled, CURRENT_VERSION));
    }

    public ArmorStatusState reduce(HudLifecycleReducer.Action action) {
        Objects.requireNonNull(action, "action");
        if (action instanceof HudLifecycleReducer.Reset reset) {
            ArmorStatusState defaults = defaults();
            return new ArmorStatusState(defaults.settings(), defaults.aggregatePlacement(), defaults.placements(),
                    HudLifecycleReducer.reduce(lifecycle, reset));
        }
        ArmorStatusSettings nextSettings = settings.copy();
        if (action instanceof HudLifecycleReducer.Enable) nextSettings.enabled = true;
        if (action instanceof HudLifecycleReducer.Disable) nextSettings.enabled = false;
        if (action instanceof HudLifecycleReducer.Load load) nextSettings.enabled = load.enabled();
        return new ArmorStatusState(nextSettings, aggregatePlacement, placements,
                HudLifecycleReducer.reduce(lifecycle, action));
    }

    public ArmorStatusState withSettings(ArmorStatusSettings nextSettings) {
        return new ArmorStatusState(nextSettings.copy(), aggregatePlacement, placements, lifecycle);
    }

    public ArmorStatusState withAggregatePlacement(HudWidgetPlacement placement) {
        return new ArmorStatusState(settings.copy(), placement, placements, lifecycle);
    }

    public ArmorStatusState withPlacement(ArmorStatusSlot slot, HudWidgetPlacement placement) {
        EnumMap<ArmorStatusSlot, HudWidgetPlacement> next = new EnumMap<>(ArmorStatusSlot.class);
        next.putAll(placements);
        next.put(Objects.requireNonNull(slot, "slot"), Objects.requireNonNull(placement, "placement"));
        return new ArmorStatusState(settings.copy(), aggregatePlacement, next, lifecycle);
    }
}
