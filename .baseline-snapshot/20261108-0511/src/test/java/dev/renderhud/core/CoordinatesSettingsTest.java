package dev.renderhud.core;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CoordinatesSettingsTest {
    @Test
    void defaultsMatchReadableModCoordinates() {
        CoordinatesSettings settings = new CoordinatesSettings();

        assertAll(
                () -> assertTrue(settings.enabled),
                () -> assertEquals(1.0, settings.scale),
                () -> assertTrue(settings.textShadow),
                () -> assertTrue(settings.showWhileTyping),
                () -> assertTrue(settings.background),
                () -> assertFalse(settings.border),
                () -> assertEquals(0.5f, settings.borderThickness),
                () -> assertFalse(settings.decimalCoordinates),
                () -> assertFalse(settings.moveChildrenIndividually),
                () -> assertEquals(0x6F000000, settings.backgroundColor),
                () -> assertEquals(0x9F000000, settings.borderColor));
    }

    @ParameterizedTest
    @CsvSource({"-1, 0.25", "0.25, 0.25", "1.75, 1.75", "5, 5", "6, 5"})
    void scaleUsesTheReadableSourceRange(double configured, double expected) {
        CoordinatesSettings settings = new CoordinatesSettings();
        settings.scale = configured;

        settings.normalize();

        assertEquals(expected, settings.scale);
    }

    @ParameterizedTest
    @ValueSource(doubles = {Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY})
    void nonfiniteScaleReturnsToItsSourceDefault(double configured) {
        CoordinatesSettings settings = new CoordinatesSettings();
        settings.scale = configured;

        settings.normalize();

        assertEquals(1.0, settings.scale);
    }

    @Test
    void borderThicknessUsesTheReadableRangeAndDoesNotChangeOtherOptions() {
        CoordinatesSettings settings = new CoordinatesSettings();
        settings.borderThickness = 99.0f;
        settings.enabled = false;
        settings.decimalCoordinates = true;
        settings.backgroundColor = 0x12345678;

        settings.normalize();

        assertAll(
                () -> assertEquals(3.0f, settings.borderThickness),
                () -> assertFalse(settings.enabled),
                () -> assertTrue(settings.decimalCoordinates),
                () -> assertEquals(0x12345678, settings.backgroundColor));
    }

    @Test
    void nonfiniteBorderThicknessReturnsToItsSourceDefault() {
        CoordinatesSettings settings = new CoordinatesSettings();
        settings.borderThickness = Float.NaN;

        settings.normalize();

        assertEquals(0.5f, settings.borderThickness);
    }
}
