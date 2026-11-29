package dev.renderhud.core;

/** Mutable, Minecraft-independent FPS HUD configuration. Colors are packed ARGB. */
public final class HudSettings {
    public boolean enabled = true;
    /** Editor-selected anchor; legacy configs default to the recovered TOP_LEFT. */
    public HudAnchor anchor = HudAnchor.TOP_LEFT;
    /** Source TOP_LEFT offsets: screen origin = configured offset + 2 * HUD scale. */
    public double x = 70.0;
    public double y = 46.0;
    public double scale = 1.0;
    public boolean background = true;
    public boolean staticBackgroundWidth = true;
    public boolean staticBackgroundHeight = true;
    public int backgroundWidth = 56;
    public int backgroundHeight = 18;
    public boolean brackets = true;
    public boolean textShadow = true;
    public boolean reverseOrder = false;
    public int textColor = 0xFFFFFFFF;
    public int bracketColor = 0xFFFFFFFF;
    public int backgroundColor = 0x6F000000;
    public boolean border = false;
    public float borderThickness = 0.5f;
    public int borderColor = 0x9F000000;

    /** Clamps option ranges; the source renderer intentionally does not clamp position. */
    public void normalize() {
        if (anchor == null) anchor = HudAnchor.TOP_LEFT;
        scale = normalizedScale(scale);
        backgroundWidth = clamp(backgroundWidth, 50, 62);
        backgroundHeight = clamp(backgroundHeight, 10, 22);
        borderThickness = Float.isFinite(borderThickness)
                ? Math.clamp(borderThickness, 0.5f, 3.0f) : 0.5f;
    }

    static double normalizedScale(double value) {
        return Double.isFinite(value) ? Math.clamp(value, 0.25, 5.0) : 1.0;
    }

    static int clamp(int value, int minimum, int maximum) {
        return Math.clamp(value, minimum, maximum);
    }
}
