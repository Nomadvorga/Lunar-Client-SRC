package dev.renderhud.core;

import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.OptionalDouble;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CoordinatesHudLayoutTest {
    private static final CoordinatesHudLayout.TextMetrics MONOSPACE =
            new CoordinatesHudLayout.TextMetrics(text -> text.length(), 9.0f);

    @Test
    void verticalPackingKeepsSourceOrderAndTwoUnitRowSpacing() {
        CoordinatesHudLayout.Snapshot snapshot = new CoordinatesHudLayout.Snapshot(
                OptionalDouble.of(12.345), OptionalDouble.of(64.75), OptionalDouble.of(-3.21),
                Optional.of(new CoordinatesHudLayout.Snapshot.RenderCounts(7, 42)),
                Optional.of("Plains"), OptionalDouble.of(0.0));
        CoordinatesHudLayout.Rows rows = CoordinatesHudLayout.Rows.withBiomeLabel(
                "Biome", CoordinatesHudLayout.Row.values());

        CoordinatesHudLayout.Layout layout = CoordinatesHudLayout.measure(
                snapshot, new CoordinatesSettings(), rows, MONOSPACE);

        assertAll(
                () -> assertEquals(CoordinatesHudLayout.Orientation.VERTICAL, layout.orientation()),
                () -> assertEquals(6, layout.lines().size()),
                () -> assertEquals(5.0f, layout.lines().get(0).entries().get(0).x()),
                () -> assertEquals(5.0f, layout.lines().get(0).entries().get(0).y()),
                () -> assertEquals(16.0f, layout.lines().get(1).entries().get(0).y()),
                () -> assertEquals(27.0f, layout.lines().get(2).entries().get(0).y()),
                () -> assertEquals(38.0f, layout.lines().get(3).entries().get(0).y()),
                () -> assertEquals(49.0f, layout.lines().get(4).entries().get(0).y()),
                () -> assertEquals("X: 12", layout.lines().get(0).entries().get(0).text()),
                () -> assertEquals("Y: 64", layout.lines().get(1).entries().get(0).text()),
                () -> assertEquals("Z: -4", layout.lines().get(2).entries().get(0).text()),
                () -> assertEquals("C: 7/42", layout.lines().get(3).entries().get(0).text()),
                () -> assertEquals("Biome: Plains", layout.lines().get(4).entries().get(0).text()),
                // Direction sits in the 20-unit column on the Y row, centred in 12 units.
                () -> assertEquals("S", layout.lines().get(5).entries().get(0).text()),
                () -> assertEquals(34.5f, layout.lines().get(5).entries().get(0).x()),
                () -> assertEquals(16.0f, layout.lines().get(5).entries().get(0).y()),
                // South is +Z: a right-aligned marker on the Z row only.
                () -> assertEquals(java.util.List.of(new CoordinatesHudLayout.Annotation("+", 37.0f, 27.0f)),
                        layout.annotations()),
                // 5 baseline + five (font height + 2) advances + 2 background spacing.
                () -> assertEquals(62.0f, layout.height()),
                // widest row end 18 + direction column 20 + 5.
                () -> assertEquals(43.0f, layout.width()));
    }

    @Test
    void directionBetweenXAndZWithoutYShiftsLeftOfTheMarkers() {
        CoordinatesHudLayout.Layout layout = CoordinatesHudLayout.measure(
                CoordinatesHudLayout.Snapshot.of(1.0, 2.0, 3.0, 4, 5, 90.0), new CoordinatesSettings(),
                CoordinatesHudLayout.Rows.of(CoordinatesHudLayout.Row.X, CoordinatesHudLayout.Row.Z,
                        CoordinatesHudLayout.Row.DIRECTION), MONOSPACE);
        var direction = layout.lines().get(2).entries().get(0);

        assertAll(
                () -> assertEquals("W", direction.text()),
                () -> assertEquals(10.5f, direction.y()),
                // column (9 + 20) - 12 + 3, shifted 9 left, centred: (12 - 1) / 2.
                () -> assertEquals(16.5f, direction.x()),
                () -> assertEquals(java.util.List.of(new CoordinatesHudLayout.Annotation("-", 28.0f, 5.0f)),
                        layout.annotations()),
                () -> assertEquals(34.0f, layout.width()),
                () -> assertEquals(29.0f, layout.height()));
    }

    @Test
    void directionAloneUsesItsOwnWidthAtThreeUnits() {
        CoordinatesHudLayout.Layout layout = CoordinatesHudLayout.measure(
                CoordinatesHudLayout.Snapshot.of(1.0, 2.0, 3.0, 4, 5, 180.0), new CoordinatesSettings(),
                CoordinatesHudLayout.Rows.of(CoordinatesHudLayout.Row.DIRECTION), MONOSPACE);
        var direction = layout.lines().get(0).entries().get(0);

        assertAll(
                () -> assertEquals("N", direction.text()),
                () -> assertEquals(3.0f, direction.x()),
                () -> assertEquals(3.0f, direction.y()),
                () -> assertEquals(6.0f, layout.width()),
                () -> assertEquals(14.0f, layout.height()));
    }

    @Test
    void horizontalPackingUsesSeparatorsAndOmitsTheVerticalOnlyBiomeRow() {
        CoordinatesHudLayout.Snapshot snapshot = new CoordinatesHudLayout.Snapshot(
                OptionalDouble.of(12.0), OptionalDouble.of(64.0), OptionalDouble.of(-3.0),
                Optional.of(new CoordinatesHudLayout.Snapshot.RenderCounts(7, 42)),
                Optional.of("Plains"), OptionalDouble.of(0.0));
        CoordinatesHudLayout.Rows rows = CoordinatesHudLayout.Rows.withBiomeLabel(
                "Biome", CoordinatesHudLayout.Row.values());

        CoordinatesHudLayout.Layout layout = CoordinatesHudLayout.measure(
                snapshot, new CoordinatesSettings(), rows,
                CoordinatesHudLayout.Orientation.HORIZONTAL, MONOSPACE);
        var entries = layout.lines().get(0).entries();

        assertAll(
                () -> assertEquals(5, entries.size()),
                () -> assertEquals("X: 12", entries.get(0).text()),
                () -> assertEquals("Y: 64", entries.get(1).text()),
                () -> assertEquals("Z: -3", entries.get(2).text()),
                () -> assertEquals("C: 7/42", entries.get(3).text()),
                () -> assertEquals("S", entries.get(4).text()),
                () -> assertEquals(5.0f, entries.get(0).x()),
                () -> assertEquals(12.0f, entries.get(1).x()),
                () -> assertEquals(19.0f, entries.get(2).x()),
                () -> assertEquals(30.0f, entries.get(3).x()),
                () -> assertEquals(38.0f, entries.get(4).x()),
                () -> assertEquals(3.0f, entries.get(0).y()),
                () -> assertEquals(java.util.List.of(
                        new CoordinatesHudLayout.Annotation(", ", 10.0f, 3.0f),
                        new CoordinatesHudLayout.Annotation(", ", 17.0f, 3.0f),
                        new CoordinatesHudLayout.Annotation(" (+)", 24.0f, 3.0f),
                        new CoordinatesHudLayout.Annotation(", ", 28.0f, 3.0f)), layout.annotations()),
                () -> assertEquals(44.0f, layout.width()),
                // font height + 4 with background.
                () -> assertEquals(13.0f, layout.height()));
    }

    @Test
    void horizontalWithoutBackgroundWrapsCoordinatesInParentheses() {
        CoordinatesSettings settings = new CoordinatesSettings();
        settings.background = false;
        CoordinatesHudLayout.Layout layout = CoordinatesHudLayout.measure(
                CoordinatesHudLayout.Snapshot.of(1.0, 2.0, 3.0, 4, 5, 0.0), settings,
                CoordinatesHudLayout.Rows.of(CoordinatesHudLayout.Row.X),
                CoordinatesHudLayout.Orientation.HORIZONTAL, MONOSPACE);

        assertAll(
                () -> assertEquals(6.0f, layout.lines().get(0).entries().get(0).x()),
                () -> assertEquals(0.0f, layout.lines().get(0).entries().get(0).y()),
                () -> assertEquals(java.util.List.of(
                        new CoordinatesHudLayout.Annotation("(", 5.0f, 0.0f),
                        new CoordinatesHudLayout.Annotation(")", 10.0f, 0.0f)), layout.annotations()),
                () -> assertEquals(16.0f, layout.width()),
                () -> assertEquals(9.0f, layout.height()));
    }

    @Test
    void unavailableRowsAreNotInventedAndAnEmptySelectionHasZeroBounds() {
        CoordinatesHudLayout.Snapshot unavailable = CoordinatesHudLayout.Snapshot.empty();
        CoordinatesHudLayout.Layout layout = CoordinatesHudLayout.measure(
                unavailable, new CoordinatesSettings(), CoordinatesHudLayout.Rows.all(), MONOSPACE);

        assertAll(
                () -> assertTrue(layout.lines().isEmpty()),
                () -> assertEquals(0.0f, layout.width()),
                () -> assertEquals(0.0f, layout.height()));
    }

    @Test
    void layoutDoesNotNormalizeOrMutateSettingsSnapshotOrRowSelection() {
        CoordinatesSettings settings = new CoordinatesSettings();
        settings.scale = Double.NaN;
        settings.borderThickness = 99.0f;
        settings.background = false;
        CoordinatesHudLayout.Snapshot snapshot = CoordinatesHudLayout.Snapshot.of(
                12.345, 64.75, -3.21, 7, 42, 0.0);
        CoordinatesHudLayout.Rows rows = CoordinatesHudLayout.Rows.of(
                CoordinatesHudLayout.Row.X, CoordinatesHudLayout.Row.Y);

        CoordinatesHudLayout.measure(snapshot, settings, rows,
                CoordinatesHudLayout.Orientation.VERTICAL, MONOSPACE);

        assertAll(
                () -> assertTrue(Double.isNaN(settings.scale)),
                () -> assertEquals(99.0f, settings.borderThickness),
                () -> assertTrue(!settings.background),
                () -> assertEquals(OptionalDouble.of(12.345), snapshot.x()),
                () -> assertEquals(OptionalDouble.of(64.75), snapshot.y()),
                () -> assertEquals(OptionalDouble.of(-3.21), snapshot.z()),
                () -> assertEquals(Optional.of(new CoordinatesHudLayout.Snapshot.RenderCounts(7, 42)),
                        snapshot.renderCounts()),
                () -> assertEquals(java.util.Set.of(CoordinatesHudLayout.Row.X,
                                CoordinatesHudLayout.Row.Y), rows.enabled()));
    }

    @Test
    void noBackgroundUsesTheProvenEightUnitEndSpacing() {
        CoordinatesSettings settings = new CoordinatesSettings();
        settings.background = false;
        CoordinatesHudLayout.Layout layout = CoordinatesHudLayout.measure(
                CoordinatesHudLayout.Snapshot.of(1.0, 2.0, 3.0, 4, 5, 0.0), settings,
                CoordinatesHudLayout.Rows.of(CoordinatesHudLayout.Row.X), MONOSPACE);

        // 5 start + (9 font + 2 row advance) + 8 no-background end spacing.
        assertEquals(24.0f, layout.height());
    }
}
