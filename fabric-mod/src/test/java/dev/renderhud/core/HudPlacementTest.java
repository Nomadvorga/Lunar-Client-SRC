package dev.renderhud.core;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class HudPlacementTest {
    @Test
    void quantizedScreenOriginMustNotReplaceTheGrabTimeStoredOffsets() {
        var stored = new HudPlacement.Offsets(71, -49);
        var rounded = HudPlacement.calculate(HudAnchor.TOP_LEFT, 320, 180,
                56, 18, stored.x(), stored.y(), 5).pixelAligned(1);
        var incorrectlyInverted = HudPlacement.offsetsForScreenOrigin(HudAnchor.TOP_LEFT, 320, 180,
                56, 18, 5, rounded.screenX(), rounded.screenY());
        // Regression: the previous inverse of the rounded origin changed both
        // persisted values even when the pointer had not moved.
        assertEquals(new HudPlacement.Offsets(70, -50), incorrectlyInverted);
        assertNotEquals(stored, incorrectlyInverted);
        assertEquals(stored, stored.translatedBy(0, 0));
        assertEquals(new HudPlacement.Offsets(81, -54), stored.translatedBy(10, -5));
    }

    @ParameterizedTest
    @ValueSource(floats = {0.25f, 1, 1.3f, 2.5f, 5})
    void draggingTranslatesStoredOffsetsWithoutQuantizedOriginDrift(float scale) {
        for (int grid : new int[]{1, 2, 3, 4, 6}) {
            var offsets = new HudPlacement.Offsets(71, -49);
            var aligned = HudPlacement.calculate(HudAnchor.TOP_LEFT, 320, 180,
                    56, 18, offsets.x(), offsets.y(), scale).pixelAligned(grid);
            assertEquals(offsets, offsets.translatedBy(0, 0));
            var moved = offsets.translatedBy(10, -5);
            assertEquals(81, moved.x());
            assertEquals(-54, moved.y());
            // Input handlers compute delta from the grab-time aligned origin.
            assertEquals(offsets, offsets.translatedBy(aligned.screenX() - aligned.screenX(),
                    aligned.screenY() - aligned.screenY()));
        }
    }

    @Test
    void dragTranslationRejectsNonfiniteInputInsteadOfCorruptingConfig() {
        var offsets = new HudPlacement.Offsets(71, -49);
        assertThrows(IllegalArgumentException.class, () -> offsets.translatedBy(Double.NaN, 0));
        assertThrows(IllegalArgumentException.class, () -> offsets.translatedBy(0, Double.POSITIVE_INFINITY));
    }

    @ParameterizedTest
    @CsvSource({
            "TOP_LEFT, topLeft, 7, -1",
            "TOP_CENTER, topCenter, 155, -1",
            "TOP_RIGHT, topRight, 303, -1",
            "MIDDLE_LEFT, middleLeft, 7, 137",
            "MIDDLE_CENTER, middleCenter, 155, 137",
            "MIDDLE_RIGHT, middleRight, 303, 137",
            "BOTTOM_LEFT, bottomLeft, 7, 275",
            "BOTTOM_CENTER_L, bottomCenterLeft, 135, 275",
            "BOTTOM_CENTER_R, bottomCenterRight, 175, 275",
            "BOTTOM_RIGHT, bottomRight, 303, 275"
    })
    void allTenSourceAnchorsKeepTheirIdentifiersAndDistinctGeometry(
            HudAnchor anchor, String id, float x, float y) {
        var placement = HudPlacement.calculate(anchor, 800, 600, 100, 20, 10, -6, 2);
        assertEquals(id, anchor.id());
        assertEquals(id, anchor.toString());
        assertSame(anchor, HudAnchor.fromId(id));
        assertEquals(x, placement.x());
        assertEquals(y, placement.y());
        assertEquals(x * 2, placement.screenX());
        assertEquals(y * 2, placement.screenY());
        assertEquals(200, placement.screenWidth());
        assertEquals(40, placement.screenHeight());
    }

    @Test
    void sourceLookupDoesNotInventAliasesOrFallbackAnchors() {
        assertEquals(10, HudAnchor.values().length);
        assertNull(HudAnchor.fromId("TOP_LEFT"));
        assertNull(HudAnchor.fromId("bottomCenter"));
        assertNull(HudAnchor.fromId(""));
        assertThrows(NullPointerException.class, () -> HudAnchor.fromId(null));
    }

    @ParameterizedTest
    @ValueSource(floats = {0.25f, 0.75f, 1, 1.3f, 2.5f, 5})
    void topLeftScreenOriginIncludesScaledInsetNotDividedConfiguredOffset(float scale) {
        var placement = HudPlacement.calculate(HudAnchor.TOP_LEFT, 320, 180, 56, 18, 70, 46, scale);
        assertEquals(2.0f + 70.0f / scale, placement.x());
        assertEquals(70 + 2 * scale, placement.screenX(), 0.00002f);
        assertEquals(46 + 2 * scale, placement.screenY(), 0.00002f);
    }

    @Test
    void rightAndBottomAnchorsFollowViewportButKeepOffsetSign() {
        var small = HudPlacement.calculate(HudAnchor.BOTTOM_RIGHT, 320, 180, 56, 18, 12, -4, 2);
        var large = HudPlacement.calculate(HudAnchor.BOTTOM_RIGHT, 640, 360, 56, 18, 12, -4, 2);
        assertEquals(216, small.screenX());
        assertEquals(136, small.screenY());
        assertEquals(320, large.screenX() - small.screenX());
        assertEquals(180, large.screenY() - small.screenY());
    }

    @Test
    void runtimeDoesNotClampNegativeOffsetsOrOversizedHud() {
        var placement = HudPlacement.calculate(HudAnchor.TOP_LEFT, 1, 1, 1000, 2000, -500, 1000, 2.5f);
        assertEquals(-198, placement.x());
        assertEquals(402, placement.y());
        assertEquals(-495, placement.screenX());
        assertEquals(1005, placement.screenY());
        var oversized = HudPlacement.calculate(HudAnchor.BOTTOM_RIGHT, 1, 1, 1000, 2000, 0, 0, 1);
        assertEquals(-1001, oversized.x());
        assertEquals(-2001, oversized.y());
    }

    @Test
    void explicitGridUsesDoubleMathRoundIncludingNegativeHalfTies() {
        var raw = new HudPlacement(-1.25f, 1.25f, 2.5f, 56, 18);
        var aligned = raw.pixelAligned(2);
        assertEquals(-1, aligned.x());
        assertEquals(1.5f, aligned.y());
        assertEquals(-2.5f, aligned.screenX());
        assertEquals(3.75f, aligned.screenY());
        assertEquals(-1.25f, raw.x());
        assertEquals(raw.width(), aligned.width());
        assertEquals(raw.height(), aligned.height());
    }

    @ParameterizedTest
    @EnumSource(HudAnchor.class)
    void dragInverseWorksForEveryAnchorAndScaleWithoutViewportClamping(HudAnchor anchor) {
        for (float scale : new float[]{0.25f, 0.75f, 1, 1.3f, 2.5f, 5}) {
            for (double target : new double[]{-500, 0, 123.5, 1000}) {
                var offsets = HudPlacement.offsetsForScreenOrigin(anchor, 320, 180, 56, 18,
                        scale, target, -target);
                var placement = HudPlacement.calculate(anchor, 320, 180, 56, 18,
                        offsets.x(), offsets.y(), scale);
                assertEquals(target, placement.screenX(), 0.0002);
                assertEquals(-target, placement.screenY(), 0.0002);
            }
        }
    }

    @Test
    void topLeftDraggingDoesNotAddInsetAgainAndCanReachScreenEdge() {
        var settings = new HudSettings();
        settings.scale = 2.5;
        var layout = FpsHudLayout.measure(settings, 40, 9, 320, 180);
        var placement = layout.placement();
        var same = HudPlacement.offsetsForScreenOrigin(HudAnchor.TOP_LEFT, 320, 180,
                layout.width(), layout.height(), layout.scale(), placement.screenX(), placement.screenY());
        assertEquals(settings.x, Math.round(same.x()));
        assertEquals(settings.y, Math.round(same.y()));
        var edge = HudPlacement.offsetsForScreenOrigin(HudAnchor.TOP_LEFT, 320, 180, 56, 18, 2.5f, 0, 0);
        assertEquals(-5, edge.x());
        assertEquals(-5, edge.y());
    }

    @Test
    void hitTestingUsesScreenBoundsAndExcludesRightAndBottomEdges() {
        var placement = new HudPlacement(30, 20, 2.5f, 56, 18);
        assertTrue(placement.contains(75, 50));
        assertTrue(placement.contains(214.999, 94.999));
        assertFalse(placement.contains(74.999, 50));
        assertFalse(placement.contains(75, 49.999));
        assertFalse(placement.contains(215, 50));
        assertFalse(placement.contains(75, 95));
        assertFalse(placement.contains(Double.NaN, 50));
        assertFalse(new HudPlacement(0, 0, 1, 0, 0).contains(0, 0));
    }

    @Test
    void invalidGeometryIsRejectedRatherThanGuessedOrClamped() {
        for (float scale : new float[]{0, -1, Float.NaN, Float.POSITIVE_INFINITY}) {
            assertThrows(IllegalArgumentException.class,
                    () -> HudPlacement.calculate(HudAnchor.TOP_LEFT, 320, 180, 56, 18, 0, 0, scale));
        }
        for (double grid : new double[]{0, -1, Double.NaN, Double.POSITIVE_INFINITY}) {
            assertThrows(IllegalArgumentException.class,
                    () -> new HudPlacement(0, 0, 1, 56, 18).pixelAligned(grid));
        }
        assertThrows(NullPointerException.class,
                () -> HudPlacement.calculate(null, 320, 180, 56, 18, 0, 0, 1));
        assertThrows(IllegalArgumentException.class,
                () -> HudPlacement.calculate(HudAnchor.TOP_LEFT, -1, 180, 56, 18, 0, 0, 1));
        assertThrows(IllegalArgumentException.class,
                () -> HudPlacement.calculate(HudAnchor.TOP_LEFT, 320, 180, -1, 18, 0, 0, 1));
        assertThrows(IllegalArgumentException.class,
                () -> HudPlacement.calculate(HudAnchor.TOP_LEFT, 320, 180, 56, 18, Float.NaN, 0, 1));
    }
}
