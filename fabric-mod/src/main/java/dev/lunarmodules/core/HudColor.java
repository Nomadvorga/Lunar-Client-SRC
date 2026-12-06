package dev.lunarmodules.core;

/** Source color-value sampling at unscaled X+Y, with explicit clock/resolution ownership. */
@FunctionalInterface
public interface HudColor {
    int at(float position);
    default boolean animated() { return false; }
    static HudColor constant(int argb) { return position -> argb; }
}
