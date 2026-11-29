package dev.renderhud.core;

import java.util.Objects;

/** The ten source HUD anchors; the two bottom-center anchors are not interchangeable. */
public enum HudAnchor {
    TOP_LEFT("topLeft"),
    TOP_CENTER("topCenter"),
    TOP_RIGHT("topRight"),
    MIDDLE_LEFT("middleLeft"),
    MIDDLE_CENTER("middleCenter"),
    MIDDLE_RIGHT("middleRight"),
    BOTTOM_LEFT("bottomLeft"),
    BOTTOM_CENTER_L("bottomCenterLeft"),
    BOTTOM_CENTER_R("bottomCenterRight"),
    BOTTOM_RIGHT("bottomRight");

    private final String id;

    HudAnchor(String id) {
        this.id = id;
    }

    public String id() {
        return id;
    }

    /** Source lookup is case-sensitive and returns null for an unknown identifier. */
    public static HudAnchor fromId(String id) {
        Objects.requireNonNull(id, "id");
        for (HudAnchor anchor : values()) {
            if (id.equals(anchor.id)) return anchor;
        }
        return null;
    }

    @Override
    public String toString() {
        return id;
    }
}
