package dev.renderhud.core;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HudSettingsTest {
    @Test
    void defaultsMatchTheOriginalVisualSettingsWithHudEnabled() {
        HudSettings settings = new HudSettings();

        assertAll(
                () -> assertTrue(settings.enabled),
                () -> assertEquals(70, settings.x),
                () -> assertEquals(46, settings.y),
                () -> assertEquals(1.0, settings.scale),
                () -> assertTrue(settings.background),
                () -> assertTrue(settings.staticBackgroundWidth),
                () -> assertTrue(settings.staticBackgroundHeight),
                () -> assertEquals(56, settings.backgroundWidth),
                () -> assertEquals(18, settings.backgroundHeight),
                () -> assertTrue(settings.brackets),
                () -> assertTrue(settings.textShadow),
                () -> assertFalse(settings.reverseOrder),
                () -> assertEquals(0xFFFFFFFF, settings.textColor),
                () -> assertEquals(0xFFFFFFFF, settings.bracketColor),
                () -> assertEquals(0x6F000000, settings.backgroundColor),
                () -> assertFalse(settings.border),
                () -> assertEquals(0.5f, settings.borderThickness),
                () -> assertEquals(0x9F000000, settings.borderColor));
    }

    @ParameterizedTest
    @CsvSource({"-100, 0.25", "0, 0.25", "0.25, 0.25", "1.75, 1.75", "5, 5", "100, 5"})
    void scaleIsClampedToItsOriginalRange(double configured, double expected) {
        HudSettings settings = new HudSettings();
        settings.scale = configured;

        settings.normalize();

        assertEquals(expected, settings.scale);
    }

    @ParameterizedTest
    @ValueSource(doubles = {Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY})
    void nonfiniteScaleReturnsToDefault(double configured) {
        HudSettings settings = new HudSettings();
        settings.scale = configured;

        settings.normalize();

        assertEquals(1.0, settings.scale);
    }

    @Test
    void dimensionsAndBorderHaveLowerBoundsButSourcePositionIsPreserved() {
        HudSettings settings = new HudSettings();
        settings.x = Integer.MIN_VALUE;
        settings.y = -1;
        settings.backgroundWidth = Integer.MIN_VALUE;
        settings.backgroundHeight = Integer.MIN_VALUE;
        settings.borderThickness = -100.0f;

        settings.normalize();

        assertAll(
                () -> assertEquals(Integer.MIN_VALUE, settings.x),
                () -> assertEquals(-1, settings.y),
                () -> assertEquals(50, settings.backgroundWidth),
                () -> assertEquals(10, settings.backgroundHeight),
                () -> assertEquals(0.5f, settings.borderThickness));
    }

    @Test
    void dimensionsAndBorderHaveUpperBoundsWithoutLimitingSavedPosition() {
        HudSettings settings = new HudSettings();
        settings.x = Integer.MAX_VALUE;
        settings.y = Integer.MAX_VALUE;
        settings.backgroundWidth = Integer.MAX_VALUE;
        settings.backgroundHeight = Integer.MAX_VALUE;
        settings.borderThickness = Float.MAX_VALUE;

        settings.normalize();

        assertAll(
                () -> assertEquals(Integer.MAX_VALUE, settings.x),
                () -> assertEquals(Integer.MAX_VALUE, settings.y),
                () -> assertEquals(62, settings.backgroundWidth),
                () -> assertEquals(22, settings.backgroundHeight),
                () -> assertEquals(3.0f, settings.borderThickness));
    }

    @ParameterizedTest
    @ValueSource(floats = {Float.NaN, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY})
    void nonfiniteBorderThicknessReturnsToDefault(float configured) {
        HudSettings settings = new HudSettings();
        settings.borderThickness = configured;

        settings.normalize();

        assertEquals(0.5f, settings.borderThickness);
    }

    @Test
    void validIntermediateValuesSurviveRepeatedNormalization() {
        HudSettings settings = new HudSettings();
        settings.x = 200;
        settings.y = 300;
        settings.scale = 1.75;
        settings.backgroundWidth = 60;
        settings.backgroundHeight = 20;
        settings.borderThickness = 1.25f;
        settings.textColor = 0x12345678;

        settings.normalize();
        settings.normalize();

        assertAll(
                () -> assertEquals(200, settings.x),
                () -> assertEquals(300, settings.y),
                () -> assertEquals(1.75, settings.scale),
                () -> assertEquals(60, settings.backgroundWidth),
                () -> assertEquals(20, settings.backgroundHeight),
                () -> assertEquals(1.25f, settings.borderThickness),
                () -> assertEquals(0x12345678, settings.textColor));
    }
}
