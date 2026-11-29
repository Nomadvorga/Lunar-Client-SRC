package dev.renderhud.core;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OriginalScaledResolutionTest {
    @Test
    void retainsRawDisplayDimensionsAndOriginalFactor() {
        var resolution = OriginalScaledResolution.resolve(
                new OriginalScaledResolution.Inputs(1920, 1080, 3, false, 7, false, 1));

        assertEquals(1920, resolution.rawDisplayWidth());
        assertEquals(1080, resolution.rawDisplayHeight());
        assertEquals(3, resolution.scaleFactor());
        assertEquals(640.0, resolution.logicalWidth());
        assertEquals(360.0, resolution.logicalHeight());
        assertEquals(640, resolution.scaledWidth());
        assertEquals(360, resolution.scaledHeight());
    }

    @Test
    void highDpiPreDivideChangesAdaptiveChoiceBeforeFactorIsReapplied() {
        var resolution = OriginalScaledResolution.resolve(
                new OriginalScaledResolution.Inputs(2560, 1440, 4, false, 7, true, 2));

        // 2560x1440 is first divided to 1280x720, which selects factor 3;
        // the source then reapplies DPI to the factor and restores raw pixels.
        assertEquals(6, resolution.scaleFactor());
        assertEquals(2560, resolution.rawDisplayWidth());
        assertEquals(1440, resolution.rawDisplayHeight());
        assertEquals(2560.0 / 6, resolution.logicalWidth());
        assertEquals(1440.0 / 6, resolution.logicalHeight());
        assertEquals(427, resolution.scaledWidth());
        assertEquals(240, resolution.scaledHeight());
    }

    @Test
    void zeroGuiScaleUsesAdaptiveLoopWith320By240Minimum() {
        var resolution = OriginalScaledResolution.resolve(
                new OriginalScaledResolution.Inputs(1920, 1080, 0, false, 7, false, 1));

        assertEquals(4, resolution.scaleFactor());
        assertEquals(480, resolution.scaledWidth());
        assertEquals(270, resolution.scaledHeight());
        // The next factor would produce 384x216 and must fail the height floor.

        var exactMinimum = OriginalScaledResolution.resolve(
                new OriginalScaledResolution.Inputs(1280, 960, 0, false, 7, false, 1));
        assertEquals(4, exactMinimum.scaleFactor());
        assertEquals(320, exactMinimum.scaledWidth());
        assertEquals(240, exactMinimum.scaledHeight());
    }

    @ParameterizedTest
    @CsvSource({
            "5, 2, 960, 540",
            "6, 4, 480, 270"
    })
    void unicodeOddFactorUsesTheVersionSpecificAdjustment(int version, int expectedFactor,
                                                           int expectedWidth, int expectedHeight) {
        var resolution = OriginalScaledResolution.resolve(
                new OriginalScaledResolution.Inputs(1920, 1080, 3, true, version, false, 1));

        assertEquals(expectedFactor, resolution.scaleFactor());
        assertEquals(expectedWidth, resolution.scaledWidth());
        assertEquals(expectedHeight, resolution.scaledHeight());
    }

    @Test
    void positiveLogicalDimensionsAreCeiledInsteadOfRounded() {
        var resolution = OriginalScaledResolution.resolve(
                new OriginalScaledResolution.Inputs(1000, 777, 3, false, 7, false, 1));

        assertEquals(1000.0 / 3, resolution.logicalWidth());
        assertEquals(777.0 / 3, resolution.logicalHeight());
        assertEquals(334, resolution.scaledWidth());
        assertEquals(259, resolution.scaledHeight());
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1})
    void rawDimensionsMustBePositive(int invalidDimension) {
        assertThrows(IllegalArgumentException.class,
                () -> new OriginalScaledResolution.Inputs(invalidDimension, 240, 1,
                        false, 7, false, 1));
        assertThrows(IllegalArgumentException.class,
                () -> new OriginalScaledResolution.Inputs(320, invalidDimension, 1,
                        false, 7, false, 1));
    }
}
