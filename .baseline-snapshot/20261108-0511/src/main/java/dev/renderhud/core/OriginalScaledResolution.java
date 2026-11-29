package dev.renderhud.core;

import java.util.Objects;

/**
 * Pure reproduction of the readable IICICH... scaled-resolution constructor.
 *
 * <p>The runtime-facing values are supplied as one immutable snapshot. This
 * class does not read a window, Minecraft settings, or any global version
 * state, so an adapter can capture those values without coupling this model to
 * a particular Minecraft API.</p>
 */
public final class OriginalScaledResolution {
    private static final int MIN_WIDTH = 320;
    private static final int MIN_HEIGHT = 240;
    private static final int AUTO_SCALE_LIMIT = 1000;
    private static final int UNICODE_SCALE_VERSION = 6;

    private final int rawDisplayWidth;
    private final int rawDisplayHeight;
    private final double logicalWidth;
    private final double logicalHeight;
    private final int scaledWidth;
    private final int scaledHeight;
    private final int scaleFactor;

    private OriginalScaledResolution(int rawDisplayWidth, int rawDisplayHeight,
                                     double logicalWidth, double logicalHeight,
                                     int scaledWidth, int scaledHeight, int scaleFactor) {
        this.rawDisplayWidth = rawDisplayWidth;
        this.rawDisplayHeight = rawDisplayHeight;
        this.logicalWidth = logicalWidth;
        this.logicalHeight = logicalHeight;
        this.scaledWidth = scaledWidth;
        this.scaledHeight = scaledHeight;
        this.scaleFactor = scaleFactor;
    }

    /**
     * All values that the original constructor reads from its runtime bridge.
     * {@code guiScale == 0} is the original adaptive setting; a nonzero value
     * is the requested upper bound for the factor loop.
     */
    public record Inputs(int rawDisplayWidth, int rawDisplayHeight, int guiScale,
                         boolean unicode, int mcVersion,
                         boolean highDpiActive, double deviceScale) {
        public Inputs {
            if (rawDisplayWidth <= 0 || rawDisplayHeight <= 0) {
                throw new IllegalArgumentException("Raw display dimensions must be positive");
            }
            if (guiScale < 0) {
                throw new IllegalArgumentException("GUI scale must be nonnegative");
            }
            if (!Double.isFinite(deviceScale) || deviceScale < 1) {
                throw new IllegalArgumentException("Device scale must be finite and at least one");
            }
        }
    }

    /** Evaluate one stable runtime snapshot. */
    public static OriginalScaledResolution resolve(Inputs input) {
        Objects.requireNonNull(input, "input");

        int rawWidth = input.rawDisplayWidth();
        int rawHeight = input.rawDisplayHeight();
        double dpi = input.highDpiActive() ? input.deviceScale() : 1.0;

        // The source performs this division before choosing the adaptive factor.
        int workingWidth = (int) ((double) rawWidth / dpi);
        int workingHeight = (int) ((double) rawHeight / dpi);
        int factor = 1;
        int requestedScale = input.guiScale() == 0 ? AUTO_SCALE_LIMIT : input.guiScale();

        // Keep integer division and the source's >= 320x240 minimum exactly.
        while (factor < requestedScale
                && workingWidth / (factor + 1) >= MIN_WIDTH
                && workingHeight / (factor + 1) >= MIN_HEIGHT) {
            factor++;
        }

        if (input.unicode() && factor % 2 != 0) {
            if (input.mcVersion() >= UNICODE_SCALE_VERSION) {
                factor++;
            } else if (factor != 1) {
                factor--;
            }
        }

        if (input.highDpiActive()) {
            // DPI is reapplied to the selected factor, while dimensions return
            // to raw display pixels before logical dimensions are calculated.
            factor = (int) ((double) factor * input.deviceScale());
            workingWidth = rawWidth;
            workingHeight = rawHeight;
        }

        double logicalWidth = (double) workingWidth / factor;
        double logicalHeight = (double) workingHeight / factor;
        int scaledWidth = ceilPositive(logicalWidth);
        int scaledHeight = ceilPositive(logicalHeight);

        return new OriginalScaledResolution(rawWidth, rawHeight, logicalWidth, logicalHeight,
                scaledWidth, scaledHeight, factor);
    }

    private static int ceilPositive(double value) {
        int truncated = (int) value;
        return value > truncated ? truncated + 1 : truncated;
    }

    /** Raw display width retained by the original object. */
    public int rawDisplayWidth() {
        return rawDisplayWidth;
    }

    /** Raw display height retained by the original object. */
    public int rawDisplayHeight() {
        return rawDisplayHeight;
    }

    /** Logical width before the source's positive ceil conversion. */
    public double logicalWidth() {
        return logicalWidth;
    }

    /** Logical height before the source's positive ceil conversion. */
    public double logicalHeight() {
        return logicalHeight;
    }

    public int scaledWidth() {
        return scaledWidth;
    }

    public int scaledHeight() {
        return scaledHeight;
    }

    /** The final original factor, including high-DPI reapplication. */
    public int scaleFactor() {
        return scaleFactor;
    }
}
