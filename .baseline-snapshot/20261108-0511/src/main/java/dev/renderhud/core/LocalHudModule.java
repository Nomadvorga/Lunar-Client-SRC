package dev.renderhud.core;

import java.util.Objects;

/** The first local-only HUD modules with complete provider and persistence flows. */
public enum LocalHudModule {
    CLOCK("clock", "Clock", new HudWidgetPlacement(-10.0f, 10.0f, HudAnchor.TOP_RIGHT, 1.0f), 56),
    MEMORY("memory", "Memory", new HudWidgetPlacement(-10.0f, 50.0f, HudAnchor.TOP_RIGHT, 1.0f), 56),
    DAY_COUNTER("day-counter", "Day Counter", new HudWidgetPlacement(0.0f, 0.0f, HudAnchor.TOP_CENTER, 1.0f), 56),
    PLAYTIME("playtime", "Playtime", new HudWidgetPlacement(90.0f, 46.0f, HudAnchor.TOP_LEFT, 1.0f), 80);

    private final String id;
    private final String displayName;
    private final HudWidgetPlacement defaultPlacement;
    private final int defaultBackgroundWidth;

    LocalHudModule(String id, String displayName, HudWidgetPlacement defaultPlacement,
                   int defaultBackgroundWidth) {
        this.id = Objects.requireNonNull(id, "id");
        this.displayName = Objects.requireNonNull(displayName, "displayName");
        this.defaultPlacement = Objects.requireNonNull(defaultPlacement, "defaultPlacement");
        this.defaultBackgroundWidth = defaultBackgroundWidth;
    }

    public String id() {
        return id;
    }

    public String displayName() {
        return displayName;
    }

    public HudWidgetPlacement defaultPlacement() {
        return defaultPlacement;
    }

    public int defaultBackgroundWidth() {
        return defaultBackgroundWidth;
    }

    public static LocalHudModule fromId(String id) {
        Objects.requireNonNull(id, "id");
        for (LocalHudModule module : values()) {
            if (module.id.equals(id)) return module;
        }
        return null;
    }
}
