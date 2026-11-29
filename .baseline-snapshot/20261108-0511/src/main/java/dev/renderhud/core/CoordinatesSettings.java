package dev.renderhud.core;

/**
 * Minecraft-independent Coordinates HUD options copied from the readable
 * {@code ModCoordinates} option declarations.
 *
 * <p>Position, row visibility, biome providers and other editor state are
 * deliberately not part of this class: none of them is an option declared by
 * that source class. Colors are packed ARGB integers.</p>
 */
public final class CoordinatesSettings {
    public boolean enabled = true;
    public double scale = 1.0;
    public boolean textShadow = true;
    public boolean showWhileTyping = true;
    public boolean background = true;
    public boolean border = false;
    public float borderThickness = 0.5f;
    public boolean decimalCoordinates = false;
    public boolean moveChildrenIndividually = false;
    public int backgroundColor = 0x6F000000;
    public int borderColor = 0x9F000000;

    /** Clamps only the two numeric options that have source ranges. */
    public void normalize() {
        scale = normalizedScale(scale);
        borderThickness = Float.isFinite(borderThickness)
                ? Math.clamp(borderThickness, 0.5f, 3.0f) : 0.5f;
    }

    static double normalizedScale(double value) {
        return Double.isFinite(value) ? Math.clamp(value, 0.25, 5.0) : 1.0;
    }
}
