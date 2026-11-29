package dev.renderhud.core;

import java.util.Objects;
import java.util.function.ToDoubleFunction;

/** Font-independent local HUD geometry using the shared placement transform. */
public final class LocalHudLayout {
    private LocalHudLayout() {
    }

    public static Layout measure(LocalHudModule module, LocalHudSettings settings,
                                 HudWidgetPlacement configuredPlacement, String text, int textWidth,
                                 int fontHeight, int screenWidth, int screenHeight) {
        Objects.requireNonNull(module, "module");
        Objects.requireNonNull(settings, "settings");
        Objects.requireNonNull(configuredPlacement, "configuredPlacement");
        Objects.requireNonNull(text, "text");
        int measuredTextWidth = Math.max(0, textWidth);
        int measuredFontHeight = Math.max(0, fontHeight);
        float padding = settings.background ? 8.0f : 0.0f;
        float width = settings.background && module.staticBackgroundWidthAvailable() && settings.staticBackgroundWidth
                ? Math.max(0, settings.backgroundWidth)
                : measuredTextWidth + padding;
        float height = settings.background && settings.staticBackgroundHeight
                ? Math.max(0, settings.backgroundHeight)
                : measuredFontHeight + padding;
        HudPlacement placement = HudPlacement.calculate(configuredPlacement.anchor(),
                Math.max(0, screenWidth), Math.max(0, screenHeight), width, height,
                configuredPlacement.x(), configuredPlacement.y(), configuredPlacement.scale());
        return new Layout(text, placement, width, height,
                (width - measuredTextWidth) / 2.0f,
                height / 1.88f - measuredFontHeight / 2.0f + 0.5f, 0.0f);
    }

    /**
     * Server Address sizes itself: text plus 8 even without a background, the configured
     * background height, and a height-sized server icon square left of the text.
     */
    public static Layout measureServerAddress(LocalHudSettings settings, HudWidgetPlacement configuredPlacement,
                                              String text, int textWidth, int fontHeight,
                                              int screenWidth, int screenHeight) {
        Objects.requireNonNull(settings, "settings");
        Objects.requireNonNull(configuredPlacement, "configuredPlacement");
        Objects.requireNonNull(text, "text");
        int measuredTextWidth = Math.max(0, textWidth);
        float height = Math.max(0, settings.backgroundHeight);
        float icon = settings.serverIcon ? height : 0.0f;
        float width = measuredTextWidth + 8.0f + icon;
        HudPlacement placement = HudPlacement.calculate(configuredPlacement.anchor(),
                Math.max(0, screenWidth), Math.max(0, screenHeight), width, height,
                configuredPlacement.x(), configuredPlacement.y(), configuredPlacement.scale());
        float textArea = width - icon;
        return new Layout(text, placement, width, height,
                icon + textArea / 2.0f - measuredTextWidth / 2.0f,
                height / 1.88f - Math.max(0, fontHeight) / 2.0f + 0.5f, icon);
    }

    public record TextMetrics(ToDoubleFunction<String> textWidth, float fontHeight) {
        public TextMetrics {
            Objects.requireNonNull(textWidth, "textWidth");
            if (!Float.isFinite(fontHeight) || fontHeight < 0.0f) {
                throw new IllegalArgumentException("fontHeight must be finite and non-negative");
            }
        }

        public int width(String text) {
            double width = textWidth.applyAsDouble(text);
            if (!Double.isFinite(width) || width < 0.0 || width > Integer.MAX_VALUE) {
                throw new IllegalArgumentException("textWidth must return a finite non-negative value");
            }
            return (int) width;
        }
    }

    /** {@code iconSize} is the side of the square icon drawn at the layout's local origin (0 for none). */
    public record Layout(String text, HudPlacement placement, float width, float height,
                         float textX, float textY, float iconSize) {
        public Layout {
            Objects.requireNonNull(text, "text");
            Objects.requireNonNull(placement, "placement");
        }

        public Layout withPlacement(HudPlacement nextPlacement) {
            return new Layout(text, nextPlacement, width, height, textX, textY, iconSize);
        }
    }
}
