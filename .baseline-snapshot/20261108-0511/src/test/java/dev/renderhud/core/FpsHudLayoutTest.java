package dev.renderhud.core;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FpsHudLayoutTest {
    private static final float EPSILON = 0.00001f;

    @ParameterizedTest
    @CsvSource({
            "true, true, false, 123 FPS",
            "true, false, false, 123 FPS",
            "false, true, false, [123 FPS]",
            "false, false, false, 123 FPS",
            "true, true, true, FPS 123",
            "true, false, true, FPS 123",
            "false, true, true, [FPS 123]",
            "false, false, true, FPS 123"
    })
    void bracketsAreActuallySuppressedByBackgroundInBothOrders(
            boolean background, boolean brackets, boolean reverseOrder, String expected) {
        HudSettings settings = new HudSettings();
        settings.background = background;
        settings.brackets = brackets;
        settings.reverseOrder = reverseOrder;

        assertEquals(expected, FpsHudLayout.text(123, settings));
    }

    @Test
    void fpsCannotBeNegativeAndLargeValuesAreNotTruncated() {
        HudSettings settings = new HudSettings();
        settings.background = false;

        assertEquals("[0 FPS]", FpsHudLayout.text(Integer.MIN_VALUE, settings));
        assertEquals("[2147483647 FPS]", FpsHudLayout.text(Integer.MAX_VALUE, settings));
        settings.reverseOrder = true;
        assertEquals("[FPS 0]", FpsHudLayout.text(-1, settings));
    }

    @Test
    void defaultLayoutUsesTheOriginalAnchorAndNonSymmetricVerticalFormula() {
        FpsHudLayout.Layout layout = FpsHudLayout.measure(new HudSettings(), 40, 9, 320, 180);

        assertAll(
                () -> assertEquals(72.0f, layout.x()),
                () -> assertEquals(48.0f, layout.y()),
                () -> assertEquals(1.0f, layout.scale()),
                () -> assertEquals(56.0f, layout.width()),
                () -> assertEquals(18.0f, layout.height()),
                () -> assertEquals(8.0f, layout.textX()),
                // 18 / 1.88 - 9 / 2 + 0.5, rather than symmetric centering.
                () -> assertEquals(5.574468f, layout.textY(), EPSILON));
    }

    @ParameterizedTest
    @CsvSource({
            "true, true, 62, 22, 16, 7.702128",
            "true, false, 62, 17, 16, 5.042553",
            "false, true, 38, 22, 4, 7.702128",
            "false, false, 38, 17, 4, 5.042553"
    })
    void staticDimensionsAreIndependentAndDynamicDimensionsHaveEightTotalPixelsOfPadding(
            boolean staticWidth, boolean staticHeight, float width, float height,
            float textX, float textY) {
        HudSettings settings = new HudSettings();
        settings.staticBackgroundWidth = staticWidth;
        settings.staticBackgroundHeight = staticHeight;
        settings.backgroundWidth = 62;
        settings.backgroundHeight = 22;

        FpsHudLayout.Layout layout = FpsHudLayout.measure(settings, 30, 9, 320, 180);

        assertAll(
                () -> assertEquals(width, layout.width()),
                () -> assertEquals(height, layout.height()),
                () -> assertEquals(textX, layout.textX()),
                () -> assertEquals(textY, layout.textY(), EPSILON));
    }

    @Test
    void noBackgroundMeansNoPaddingOrStaticDimensions() {
        HudSettings settings = new HudSettings();
        settings.background = false;
        settings.backgroundWidth = 62;
        settings.backgroundHeight = 22;

        FpsHudLayout.Layout layout = FpsHudLayout.measure(settings, 31, 9, 320, 180);

        assertAll(
                () -> assertEquals(31.0f, layout.width()),
                () -> assertEquals(9.0f, layout.height()),
                () -> assertEquals(0.0f, layout.textX()),
                () -> assertEquals(0.787234f, layout.textY(), EPSILON));
    }

    @Test
    void sourceAnchorDividesConfiguredPositionByScaleWithoutViewportClamping() {
        HudSettings settings = new HudSettings();
        settings.x = 170;
        settings.y = 90;
        settings.scale = 2.5;

        FpsHudLayout.Layout small = FpsHudLayout.measure(settings, 40, 9, 160, 100);
        FpsHudLayout.Layout large = FpsHudLayout.measure(settings, 40, 9, 1000, 500);
        FpsHudLayout.Layout tiny = FpsHudLayout.measure(settings, 40, 9, 1, 1);

        assertAll(
                () -> assertEquals(70.0f, small.x()),
                () -> assertEquals(38.0f, small.y()),
                () -> assertEquals(2.5f, small.scale()),
                () -> assertEquals(56.0f, small.width()),
                () -> assertEquals(18.0f, small.height()),
                () -> assertEquals(8.0f, small.textX()),
                () -> assertEquals(5.574468f, small.textY(), EPSILON),
                () -> assertEquals(70.0f, large.x()),
                () -> assertEquals(38.0f, large.y()),
                () -> assertEquals(70.0f, tiny.x()),
                () -> assertEquals(38.0f, tiny.y()),
                () -> assertEquals(170, settings.x),
                () -> assertEquals(90, settings.y));
    }

    @Test
    void fractionalScaleKeepsFractionalViewportLimits() {
        HudSettings settings = new HudSettings();
        settings.scale = 0.25;

        FpsHudLayout.Layout layout = FpsHudLayout.measure(settings, 40, 9, 20, 10);

        assertEquals(282.0f, layout.x());
        assertEquals(186.0f, layout.y());
    }

    @Test
    void longTextDoesNotSilentlyExpandAStaticBackground() {
        FpsHudLayout.Layout layout = FpsHudLayout.measure(new HudSettings(), 100, 9, 320, 180);

        assertEquals(56.0f, layout.width());
        assertEquals(-22.0f, layout.textX());
    }

    @Test
    void extremeDynamicMeasurementsStayFiniteAndDoNotOverflowPaddingOrViewportMath() {
        HudSettings settings = new HudSettings();
        settings.staticBackgroundWidth = false;
        settings.staticBackgroundHeight = false;
        settings.x = Integer.MAX_VALUE;
        settings.y = Integer.MAX_VALUE;
        settings.scale = 5.0;

        FpsHudLayout.Layout layout = FpsHudLayout.measure(settings,
                Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);

        assertAll(
                () -> assertTrue(Float.isFinite(layout.width()) && layout.width() > 0),
                () -> assertTrue(Float.isFinite(layout.height()) && layout.height() > 0),
                () -> assertTrue(Float.isFinite(layout.textX())),
                () -> assertTrue(Float.isFinite(layout.textY())),
                () -> assertTrue(Float.isFinite(layout.x()) && layout.x() > 0),
                () -> assertTrue(Float.isFinite(layout.y()) && layout.y() > 0),
                () -> assertEquals(Integer.MAX_VALUE, settings.x),
                () -> assertEquals(Integer.MAX_VALUE, settings.y));
    }

    @Test
    void extremeViewportDoesNotChangeTheSourceAnchor() {
        HudSettings settings = new HudSettings();
        settings.x = Integer.MAX_VALUE;
        settings.y = Integer.MAX_VALUE;
        settings.scale = 0.25;

        FpsHudLayout.Layout layout = FpsHudLayout.measure(settings,
                40, 9, Integer.MAX_VALUE, Integer.MAX_VALUE);

        assertAll(
                () -> assertTrue(Float.isFinite(layout.x()) && layout.x() > 0),
                () -> assertTrue(Float.isFinite(layout.y()) && layout.y() > 0));
    }

    @Test
    void invalidLiveValuesAreHandledWithoutMutatingSettings() {
        HudSettings settings = new HudSettings();
        settings.background = false;
        settings.scale = Double.NaN;
        settings.x = -20;
        settings.y = -30;

        FpsHudLayout.Layout layout = FpsHudLayout.measure(settings,
                Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

        assertAll(
                () -> assertEquals(-18.0f, layout.x()),
                () -> assertEquals(-28.0f, layout.y()),
                () -> assertEquals(1.0f, layout.scale()),
                () -> assertEquals(0.0f, layout.width()),
                () -> assertEquals(0.0f, layout.height()),
                () -> assertEquals(0.0f, layout.textX()),
                () -> assertEquals(0.5f, layout.textY()),
                () -> assertTrue(Double.isNaN(settings.scale)),
                () -> assertEquals(-20, settings.x),
                () -> assertEquals(-30, settings.y));
    }
}
