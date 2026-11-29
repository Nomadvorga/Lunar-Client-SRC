package dev.renderhud.core;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CoordinatesFormatterTest {
    @ParameterizedTest
    @CsvSource({
            "12.349, true, 12.34",
            "-12.349, true, -12.34",
            "12.999, true, 12.99",
            "-0.009, true, 0.0",
            "12.9, false, 12",
            "-12.1, false, -13",
            "-0.2, false, -1"
    })
    void coordinateFormattingMatchesTruncationAndSharedFloor(
            double value, boolean decimal, String expected) {
        assertEquals(expected, CoordinatesFormatter.coordinate(value, decimal));
    }

    @Test
    void renderCountsKeepSourceUnculledThenMaximumOrdering() {
        assertEquals("7/42", CoordinatesFormatter.renderCounts(
                new CoordinatesHudLayout.Snapshot.RenderCounts(7, 42)));
    }

    @ParameterizedTest
    @CsvSource({
            "-180, N",
            "-157.5, NE",
            "-112.5, E",
            "-67.5, SE",
            "-22.5, S",
            "22.5, SW",
            "67.5, W",
            "112.5, NW",
            "157.5, N",
            "517.5, N"
    })
    void directionUsesTheEightSourceSectorsAtTheirBoundaries(
            double yaw, String expected) {
        assertEquals(expected, CoordinatesFormatter.direction(yaw));
    }
}
