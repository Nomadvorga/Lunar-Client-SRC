package dev.renderhud.core;

/** Minimal draw boundary: geometry and text use local GUI coordinates, colors use ARGB. */
public interface HudCanvas {
    int textWidth(String text);
    int fontHeight();
    /** Explicit renderer-position policy. Pure/offscreen canvases may leave placement unrounded. */
    default HudPlacement align(HudPlacement placement) { return placement; }
    /**
     * Applies the common global HUD transform and an optional renderer
     * compensation hook before alignment. Pure canvases keep the placement
     * unchanged; platform canvases may supply the original scale decision.
     */
    default HudPlacement transform(HudPlacement placement) { return placement; }
    /** Pushes scale first, then translates by the unscaled anchor coordinates x/y. */
    void push(float x, float y, float scale);
    void pop();
    void fill(float x, float y, float width, float height, int argb);
    void text(String text, float x, float y, int argb, boolean shadow);
}
