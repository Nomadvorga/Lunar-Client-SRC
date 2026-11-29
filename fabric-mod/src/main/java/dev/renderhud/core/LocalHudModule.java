package dev.renderhud.core;

import java.util.Objects;

/** Local-only text HUD modules with complete provider and persistence flows. */
public enum LocalHudModule {
    CLOCK("clock", "Clock", new HudWidgetPlacement(-10.0f, 10.0f, HudAnchor.TOP_RIGHT, 1.0f),
            46, 56, 62, true),
    MEMORY("memory", "Memory", new HudWidgetPlacement(-10.0f, 50.0f, HudAnchor.TOP_RIGHT, 1.0f),
            46, 56, 62, false),
    DAY_COUNTER("day-counter", "Day Counter", new HudWidgetPlacement(0.0f, 0.0f, HudAnchor.TOP_CENTER, 1.0f),
            46, 56, 62, false),
    PLAYTIME("playtime", "Playtime", new HudWidgetPlacement(90.0f, 46.0f, HudAnchor.TOP_LEFT, 1.0f),
            60, 80, 120, false),
    CPS("cps", "CPS", new HudWidgetPlacement(10.0f, 103.0f, HudAnchor.TOP_LEFT, 1.0f),
            40, 56, 62, true),
    COMBO("combo", "Combo Counter", new HudWidgetPlacement(-10.0f, 90.0f, HudAnchor.TOP_RIGHT, 1.0f),
            46, 56, 62, false),
    REACH_DISPLAY("reach-display", "Reach Display", new HudWidgetPlacement(70.0f, 106.0f, HudAnchor.TOP_LEFT, 1.0f),
            40, 65, 72, false),
    SERVER_ADDRESS("server-address", "Server Address", new HudWidgetPlacement(70.0f, 66.0f, HudAnchor.TOP_LEFT, 1.0f),
            40, 56, 62, false),
    PING("ping", "Ping", new HudWidgetPlacement(70.0f, 86.0f, HudAnchor.TOP_LEFT, 1.0f),
            40, 56, 62, false);

    private final String id;
    private final String displayName;
    private final HudWidgetPlacement defaultPlacement;
    private final int minBackgroundWidth;
    private final int defaultBackgroundWidth;
    private final int maxBackgroundWidth;
    private final boolean staticBackgroundWidthAvailable;

    LocalHudModule(String id, String displayName, HudWidgetPlacement defaultPlacement,
                   int minBackgroundWidth, int defaultBackgroundWidth, int maxBackgroundWidth,
                   boolean staticBackgroundWidthAvailable) {
        this.id = Objects.requireNonNull(id, "id");
        this.displayName = Objects.requireNonNull(displayName, "displayName");
        this.defaultPlacement = Objects.requireNonNull(defaultPlacement, "defaultPlacement");
        this.minBackgroundWidth = minBackgroundWidth;
        this.defaultBackgroundWidth = defaultBackgroundWidth;
        this.maxBackgroundWidth = maxBackgroundWidth;
        this.staticBackgroundWidthAvailable = staticBackgroundWidthAvailable;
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

    public int minBackgroundWidth() {
        return minBackgroundWidth;
    }

    public int defaultBackgroundWidth() {
        return defaultBackgroundWidth;
    }

    public int maxBackgroundWidth() {
        return maxBackgroundWidth;
    }

    /**
     * Subclassed Lunar text widgets (Clock, CPS) keep the default style; widgets built through the
     * simple factory or with a custom style (Memory, Combo, Reach, Server Address) force a dynamic width.
     */
    public boolean staticBackgroundWidthAvailable() {
        return staticBackgroundWidthAvailable;
    }

    public static LocalHudModule fromId(String id) {
        Objects.requireNonNull(id, "id");
        for (LocalHudModule module : values()) {
            if (module.id.equals(id)) return module;
        }
        return null;
    }
}
