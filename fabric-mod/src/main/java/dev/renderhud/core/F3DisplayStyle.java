package dev.renderhud.core;

import java.awt.Color;

/** One F3 child's effective display options. */
public record F3DisplayStyle(boolean textShadow, boolean background, int backgroundColor,
                             int labelColor, int valueColor) {
    public enum Alignment { LEFT, CENTER, RIGHT }

    /** Lunar's "matchColors" action: value colour derived from the label colour in HSB space. */
    public static int matchColors(int labelColor) {
        Color color = new Color(labelColor);
        float[] hsb = Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), null);
        hsb[0] = hsb[0] + 0.03f;
        hsb[1] = hsb[1] * 0.625f;
        hsb[2] = hsb[2] * 1.176f;
        if (hsb[2] > 1.0f) hsb[2] = 1.0f;
        return Color.getHSBColor(hsb[0], hsb[1], hsb[2]).getRGB();
    }

    /** With autoAlign enabled, text follows the horizontal side of the child's anchor. */
    public static Alignment autoAlignment(HudAnchor anchor) {
        return switch (anchor) {
            case TOP_RIGHT, MIDDLE_RIGHT, BOTTOM_RIGHT -> Alignment.RIGHT;
            case TOP_CENTER, MIDDLE_CENTER, BOTTOM_CENTER_L, BOTTOM_CENTER_R -> Alignment.CENTER;
            default -> Alignment.LEFT;
        };
    }
}
