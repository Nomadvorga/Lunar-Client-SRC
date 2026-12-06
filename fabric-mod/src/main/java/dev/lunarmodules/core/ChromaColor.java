package dev.lunarmodules.core;

import java.awt.Color;
import java.util.Objects;
import java.util.function.LongSupplier;

/** Exact WAVE/SHIFT arithmetic from C_02748.C_02750; time is the source nanosecond clock. */
public final class ChromaColor implements HudColor {
    public enum Type { WAVE, SHIFT }
    private final Type type;
    private final int speed;
    private final float alpha, saturation, brightness, resolutionSum;
    private final LongSupplier nanos;

    public ChromaColor(Type type, int speed, float alpha, float saturation, float brightness,
                       float scaledWidth, float scaledHeight, LongSupplier nanos) {
        this.type = Objects.requireNonNull(type);
        this.speed = speed;
        this.alpha = alpha;
        this.saturation = saturation;
        this.brightness = brightness;
        this.resolutionSum = scaledWidth + scaledHeight;
        this.nanos = Objects.requireNonNull(nanos);
    }

    @Override public boolean animated() { return true; }
    @Override public int at(float position) {
        float hue;
        if (type == Type.WAVE) {
            double period = (101.0f - speed) / 100.0f;
            double spatial = 2.0E7 * period;
            double temporal = 1.0E10 * period;
            hue = (float) ((nanos.getAsLong() + (resolutionSum - position) * spatial) / temporal % 1.0);
        } else {
            float period = (101.0f - speed) / 100.0f;
            float temporal = 1.0E10f * period;
            hue = (float) nanos.getAsLong() / temporal % 1.0f;
        }
        return (int) (alpha * 255.0f) << 24 | Color.HSBtoRGB(hue, saturation, brightness) & 0xFFFFFF;
    }
}
