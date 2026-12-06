package dev.lunarmodules.core;

/** Original C_04337 IDs, including the two distinct bottom-center anchors. */
public enum Anchor {
    TOP_LEFT("topLeft"), TOP_CENTER("topCenter"), TOP_RIGHT("topRight"),
    MIDDLE_LEFT("middleLeft"), MIDDLE_CENTER("middleCenter"), MIDDLE_RIGHT("middleRight"),
    BOTTOM_LEFT("bottomLeft"), BOTTOM_CENTER_L("bottomCenterLeft"),
    BOTTOM_CENTER_R("bottomCenterRight"), BOTTOM_RIGHT("bottomRight");

    private final String id;
    Anchor(String id) { this.id = id; }
    public String id() { return id; }
    public static Anchor fromId(String id) {
        for (Anchor anchor : values()) if (anchor.id.equals(id)) return anchor;
        return null;
    }
}
