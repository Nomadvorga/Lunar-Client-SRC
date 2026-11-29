package dev.renderhud.core;

import java.util.Objects;

/** Source-derived F3 Display options; no Minecraft state is read here. */
public final class F3DisplaySettings {
    public static final double ANIMATION_MIN = 0.0;
    public static final double ANIMATION_MAX = 1.0;

    public boolean enabled = false;
    public boolean background = false;
    public int backgroundColor = 0x55000000;
    public double enterAnimationDuration = 0.25;
    public double exitAnimationDuration = 0.05;
    public int labelColor = 0xFFFFFFFF;
    public boolean onlyMoversInF3 = true;
    public boolean textShadow = true;
    public int valueColor = 0xFFFFFFFF;

    public static F3DisplaySettings defaults() {
        return new F3DisplaySettings();
    }

    public F3DisplaySettings copy() {
        F3DisplaySettings copy = new F3DisplaySettings();
        copy.enabled = enabled;
        copy.background = background;
        copy.backgroundColor = backgroundColor;
        copy.enterAnimationDuration = enterAnimationDuration;
        copy.exitAnimationDuration = exitAnimationDuration;
        copy.labelColor = labelColor;
        copy.onlyMoversInF3 = onlyMoversInF3;
        copy.textShadow = textShadow;
        copy.valueColor = valueColor;
        return copy;
    }

    public void normalize() {
        enterAnimationDuration = normalizedDuration(enterAnimationDuration);
        exitAnimationDuration = normalizedDuration(exitAnimationDuration);
    }

    private static double normalizedDuration(double value) {
        return Double.isFinite(value) ? Math.clamp(value, ANIMATION_MIN, ANIMATION_MAX) : 0.0;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof F3DisplaySettings that)) return false;
        return enabled == that.enabled && background == that.background
                && backgroundColor == that.backgroundColor
                && Double.compare(enterAnimationDuration, that.enterAnimationDuration) == 0
                && Double.compare(exitAnimationDuration, that.exitAnimationDuration) == 0
                && labelColor == that.labelColor && onlyMoversInF3 == that.onlyMoversInF3
                && textShadow == that.textShadow && valueColor == that.valueColor;
    }

    @Override
    public int hashCode() {
        return Objects.hash(enabled, background, backgroundColor, enterAnimationDuration,
                exitAnimationDuration, labelColor, onlyMoversInF3, textShadow, valueColor);
    }
}
