package dev.renderhud.core;

import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

/** Six children installed by the recovered F3 factory, in source order. */
public enum F3DisplayChild {
    GAME_INFO("game_info", "Game Info", HudWidgetPlacement.of(0.0f, 0.0f, HudAnchor.TOP_LEFT), -1504700,
            EnumSet.of(F3DisplayElement.MINECRAFT_VERSION, F3DisplayElement.FPS, F3DisplayElement.SERVER_INFO)),
    PLAYER_INFO("player_info", "Player Info", HudWidgetPlacement.of(0.0f, 36.0f, HudAnchor.TOP_LEFT), -14036200,
            EnumSet.of(F3DisplayElement.BIOME, F3DisplayElement.POSITION, F3DisplayElement.LIGHT_LEVEL,
                    F3DisplayElement.CHUNK_POSITION)),
    WORLD_INFO("world_info", "World Info", HudWidgetPlacement.of(0.0f, 117.0f, HudAnchor.TOP_LEFT), -16742145,
            EnumSet.of(F3DisplayElement.ENTITIES, F3DisplayElement.SOUNDS, F3DisplayElement.PARTICLES,
                    F3DisplayElement.DAY, F3DisplayElement.RENDER_DISTANCE)),
    SYSTEM_SPECS("system_specs", "System Specs", HudWidgetPlacement.of(0.0f, 0.0f, HudAnchor.TOP_RIGHT), -7263271,
            EnumSet.of(F3DisplayElement.GPU_UTILIZATION, F3DisplayElement.MEMORY_USAGE,
                    F3DisplayElement.HARDWARE_INFO)),
    TARGET_INFO("target_info", "Target Info", HudWidgetPlacement.of(0.0f, 81.0f, HudAnchor.TOP_RIGHT), -284416,
            EnumSet.of(F3DisplayElement.TARGET_BLOCK, F3DisplayElement.TARGET_FLUID,
                    F3DisplayElement.TARGET_ENTITY)),
    PIE_CHART("pie_chart", "Pie Chart", new HudWidgetPlacement(0.0f, -67.5f, HudAnchor.BOTTOM_RIGHT, 0.5f), -9078785,
            EnumSet.of(F3DisplayElement.PIE_CHART));

    private final String id;
    private final String displayName;
    private final HudWidgetPlacement defaultPlacement;
    private final int labelColor;
    private final Set<F3DisplayElement> elements;

    F3DisplayChild(String id, String displayName, HudWidgetPlacement defaultPlacement, int labelColor,
                   EnumSet<F3DisplayElement> elements) {
        this.id = id;
        this.displayName = displayName;
        this.defaultPlacement = defaultPlacement;
        this.labelColor = labelColor;
        this.elements = Collections.unmodifiableSet(elements);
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

    /** Elements iterate in {@link F3DisplayElement} declaration order, like the original EnumSet. */
    public Set<F3DisplayElement> elements() {
        return elements;
    }

    /** The child's own display options installed by the factory (overrideDisplayOptions = true). */
    public F3DisplayStyle defaultStyle() {
        return new F3DisplayStyle(true, true, 0x55000000, labelColor, F3DisplayStyle.matchColors(labelColor));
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
