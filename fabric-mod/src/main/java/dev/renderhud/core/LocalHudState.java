package dev.renderhud.core;

import java.util.Objects;

/** Immutable state boundary for one local HUD module. */
public record LocalHudState(LocalHudModule module, LocalHudSettings settings,
                            HudWidgetPlacement placement, HudLifecycleReducer.State lifecycle) {
    public static final int CURRENT_VERSION = 1;

    public LocalHudState {
        Objects.requireNonNull(module, "module");
        Objects.requireNonNull(settings, "settings");
        Objects.requireNonNull(placement, "placement");
        Objects.requireNonNull(lifecycle, "lifecycle");
    }

    public static LocalHudState defaults(LocalHudModule module) {
        LocalHudSettings settings = LocalHudSettings.defaults(module);
        return new LocalHudState(module, settings, module.defaultPlacement(),
                HudLifecycleReducer.State.defaults(settings.enabled, CURRENT_VERSION));
    }

    public LocalHudState reduce(HudLifecycleReducer.Action action) {
        Objects.requireNonNull(action, "action");
        if (action instanceof HudLifecycleReducer.Reset reset) {
            LocalHudState defaults = defaults(module);
            return new LocalHudState(module, defaults.settings(), defaults.placement(),
                    HudLifecycleReducer.reduce(lifecycle, reset));
        }
        LocalHudSettings next = settings.copy();
        if (action instanceof HudLifecycleReducer.Enable) next.enabled = true;
        if (action instanceof HudLifecycleReducer.Disable) next.enabled = false;
        if (action instanceof HudLifecycleReducer.Load load) next.enabled = load.enabled();
        next.normalize(module);
        return new LocalHudState(module, next, placement,
                HudLifecycleReducer.reduce(lifecycle, action));
    }

    public LocalHudState withSettings(LocalHudSettings nextSettings) {
        LocalHudSettings copy = Objects.requireNonNull(nextSettings, "nextSettings").copy();
        copy.normalize(module);
        return new LocalHudState(module, copy, placement, lifecycle);
    }

    public LocalHudState withPlacement(HudWidgetPlacement nextPlacement) {
        return new LocalHudState(module, settings.copy(),
                Objects.requireNonNull(nextPlacement, "nextPlacement"), lifecycle);
    }
}
