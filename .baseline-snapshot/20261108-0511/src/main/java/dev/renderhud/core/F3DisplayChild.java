package dev.renderhud.core;

import java.util.List;

/** Six children installed by the recovered F3 factory, in source order. */
public enum F3DisplayChild {
    GAME_INFO("game_info", HudWidgetPlacement.of(0.0f, 0.0f, HudAnchor.TOP_LEFT)),
    PLAYER_INFO("player_info", HudWidgetPlacement.of(0.0f, 36.0f, HudAnchor.TOP_LEFT)),
    WORLD_INFO("world_info", HudWidgetPlacement.of(0.0f, 117.0f, HudAnchor.TOP_LEFT)),
    SYSTEM_SPECS("system_specs", HudWidgetPlacement.of(0.0f, 0.0f, HudAnchor.TOP_RIGHT)),
    TARGET_INFO("target_info", HudWidgetPlacement.of(0.0f, 81.0f, HudAnchor.TOP_RIGHT)),
    PIE_CHART("pie_chart", new HudWidgetPlacement(0.0f, -67.5f, HudAnchor.BOTTOM_RIGHT, 0.5f));

    private final String id;
    private final HudWidgetPlacement defaultPlacement;

    F3DisplayChild(String id, HudWidgetPlacement defaultPlacement) {
        this.id = id;
        this.defaultPlacement = defaultPlacement;
    }

    public String id() {
        return id;
    }

    public HudWidgetPlacement defaultPlacement() {
        return defaultPlacement;
    }

    public static List<F3DisplayChild> sourceOrder() {
        return List.of(values());
    }

    public static F3DisplayChild fromId(String id) {
        for (F3DisplayChild child : values()) {
            if (child.id.equals(id) || child.name().equals(id)) return child;
        }
        return null;
    }
}
