package dev.renderhud.core;

import java.util.Objects;

/** Immutable Direction settings, common placement and lifecycle state. */
public record DirectionHudState(DirectionHudSettings settings, HudWidgetPlacement placement,
                               HudLifecycleReducer.State lifecycle) {
    public static final int CURRENT_VERSION = 1;

    public DirectionHudState {
        Objects.requireNonNull(settings, "settings");
        Objects.requireNonNull(placement, "placement");
        Objects.requireNonNull(lifecycle, "lifecycle");
    }

    public static DirectionHudState defaults() {
        DirectionHudSettings settings = DirectionHudSettings.defaults();
        return new DirectionHudState(settings,
                HudWidgetPlacement.of(0.0f, 17.0f, HudAnchor.TOP_CENTER),
                HudLifecycleReducer.State.defaults(settings.enabled, CURRENT_VERSION));
    }

    public DirectionHudState reduce(HudLifecycleReducer.Action action) {
        Objects.requireNonNull(action, "action");
        if (action instanceof HudLifecycleReducer.Reset reset) {
            DirectionHudState defaults = defaults();
            return new DirectionHudState(defaults.settings(), defaults.placement(),
                    HudLifecycleReducer.reduce(lifecycle, reset));
        }
        DirectionHudSettings nextSettings = settings.copy();
        if (action instanceof HudLifecycleReducer.Enable) nextSettings.enabled = true;
        if (action instanceof HudLifecycleReducer.Disable) nextSettings.enabled = false;
        if (action instanceof HudLifecycleReducer.Load load) nextSettings.enabled = load.enabled();
        return new DirectionHudState(nextSettings, placement,
                HudLifecycleReducer.reduce(lifecycle, action));
    }

    public DirectionHudState withSettings(DirectionHudSettings nextSettings) {
        return new DirectionHudState(nextSettings.copy(), placement, lifecycle);
    }

    public DirectionHudState withPlacement(HudWidgetPlacement nextPlacement) {
        return new DirectionHudState(settings.copy(), nextPlacement, lifecycle);
    }
}
