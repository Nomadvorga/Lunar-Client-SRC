package dev.renderhud.core;

import java.util.Objects;

/** Text and geometry from the original FPS HUD, independent of any rendering API. */
public final class FpsHudLayout {
    private FpsHudLayout() {
    }

    public static String text(int fps, HudSettings settings) {
        Objects.requireNonNull(settings, "settings");
        int nonnegativeFps = Math.max(0, fps);
        String text = settings.reverseOrder ? "FPS " + nonnegativeFps : nonnegativeFps + " FPS";
        return settings.brackets && !settings.background ? "[" + text + "]" : text;
    }

    /**
     * Measures unscaled dimensions and text offsets. The source renderer's
     * TOP_LEFT anchor is a two-unit inset plus the configured position divided by
     * the HUD scale. It does not clamp the runtime position to the viewport.
     * The viewport arguments remain in this API for compatibility with the earlier
     * port and for callers that use the same measurement signature.
     */
    public static Layout measure(HudSettings settings, int textWidth, int fontHeight,
                                 int screenWidth, int screenHeight) {
        Objects.requireNonNull(settings, "settings");
        int measuredTextWidth = Math.max(0, textWidth);
        int measuredFontHeight = Math.max(0, fontHeight);
        float scale = (float) HudSettings.normalizedScale(settings.scale);
        float padding = settings.background ? 8.0f : 0.0f;
        float width = settings.background && settings.staticBackgroundWidth
                ? HudSettings.clamp(settings.backgroundWidth, 50, 62)
                : measuredTextWidth + padding;
        float height = settings.background && settings.staticBackgroundHeight
                ? HudSettings.clamp(settings.backgroundHeight, 10, 22)
                : measuredFontHeight + padding;

        HudPlacement placement = HudPlacement.calculate(settings.anchor,
                Math.max(0, screenWidth), Math.max(0, screenHeight), width, height,
                (float) settings.x, (float) settings.y, scale);
        return new Layout(
                placement.x(), placement.y(),
                scale, width, height,
                (width - measuredTextWidth) / 2.0f,
                height / 1.88f - measuredFontHeight / 2.0f + 0.5f);
    }

    /** All positions and dimensions are before the HUD scale matrix, not screen origins. */
    public record Layout(float x, float y, float scale, float width, float height,
                         float textX, float textY) {
        public HudPlacement placement() {
            return new HudPlacement(x, y, scale, width, height);
        }

        Layout at(float alignedX, float alignedY) {
            return at(alignedX, alignedY, scale);
        }

        Layout at(float alignedX, float alignedY, float alignedScale) {
            return new Layout(alignedX, alignedY, alignedScale, width, height, textX, textY);
        }
    }
}
