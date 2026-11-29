package dev.renderhud.core;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;

/** Immutable F3 settings, placement and lifecycle state. */
public record F3DisplayState(F3DisplaySettings settings,
                             Map<F3DisplayChild, HudWidgetPlacement> placements,
                             HudLifecycleReducer.State lifecycle) {
    public static final int CURRENT_VERSION = 1;

    public F3DisplayState {
        Objects.requireNonNull(settings, "settings");
        Objects.requireNonNull(placements, "placements");
        Objects.requireNonNull(lifecycle, "lifecycle");
        EnumMap<F3DisplayChild, HudWidgetPlacement> copy = new EnumMap<>(F3DisplayChild.class);
        placements.forEach((child, placement) -> copy.put(Objects.requireNonNull(child, "placement child"),
                Objects.requireNonNull(placement, "placement")));
        placements = Map.copyOf(copy);
    }

    public static F3DisplayState defaults() {
        EnumMap<F3DisplayChild, HudWidgetPlacement> placements = new EnumMap<>(F3DisplayChild.class);
        for (F3DisplayChild child : F3DisplayChild.values()) placements.put(child, child.defaultPlacement());
        F3DisplaySettings settings = F3DisplaySettings.defaults();
        return new F3DisplayState(settings, placements,
                HudLifecycleReducer.State.defaults(settings.enabled, CURRENT_VERSION));
    }

    public F3DisplayState reduce(HudLifecycleReducer.Action action) {
        Objects.requireNonNull(action, "action");
        if (action instanceof HudLifecycleReducer.Reset reset) {
            F3DisplayState defaults = defaults();
            return new F3DisplayState(defaults.settings(), defaults.placements(),
                    HudLifecycleReducer.reduce(lifecycle, reset));
        }
        F3DisplaySettings nextSettings = settings.copy();
        if (action instanceof HudLifecycleReducer.Enable) nextSettings.enabled = true;
        if (action instanceof HudLifecycleReducer.Disable) nextSettings.enabled = false;
        if (action instanceof HudLifecycleReducer.Load load) nextSettings.enabled = load.enabled();
        return new F3DisplayState(nextSettings, placements,
                HudLifecycleReducer.reduce(lifecycle, action));
    }

    public F3DisplayState withSettings(F3DisplaySettings nextSettings) {
        return new F3DisplayState(nextSettings.copy(), placements, lifecycle);
    }

    public F3DisplayState withPlacement(F3DisplayChild child, HudWidgetPlacement placement) {
        EnumMap<F3DisplayChild, HudWidgetPlacement> next = new EnumMap<>(F3DisplayChild.class);
        next.putAll(placements);
        next.put(Objects.requireNonNull(child, "child"), Objects.requireNonNull(placement, "placement"));
        return new F3DisplayState(settings.copy(), next, lifecycle);
    }
}
