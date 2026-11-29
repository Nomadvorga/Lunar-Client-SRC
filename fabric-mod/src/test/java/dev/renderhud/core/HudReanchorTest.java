package dev.renderhud.core;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class HudReanchorTest {
    @ParameterizedTest
    @CsvSource({
            "10, 10, TOP_LEFT",
            "40, 10, TOP_CENTER",
            "90, 10, TOP_RIGHT",
            "10, 40, MIDDLE_LEFT",
            "40, 40, MIDDLE_CENTER",
            "90, 40, MIDDLE_RIGHT",
            "10, 80, BOTTOM_LEFT",
            "55, 80, BOTTOM_CENTER_L",
            "65, 80, BOTTOM_CENTER_R",
            "90, 80, BOTTOM_RIGHT"
    })
    void selectsTheTenSourceRegions(double centerX, double centerY, HudAnchor expected) {
        assertSame(expected, HudReanchor.selectRegionAnchor(centerX, centerY, 120, 90));
    }

    @Test
    void regionBoundariesKeepOriginalStrictOrderAndBottomCenterSplit() {
        double thirdWidth = 120.0 / 3.0;
        double thirdHeight = 90.0 / 3.0;
        double twoThirdsWidth = thirdWidth * 2.0;
        double twoThirdsHeight = thirdHeight * 2.0;
        double bottomCenterSplit = thirdWidth + 120.0 / 6.0;

        assertSame(HudAnchor.MIDDLE_CENTER,
                HudReanchor.selectRegionAnchor(thirdWidth, thirdHeight, 120, 90));
        assertSame(HudAnchor.MIDDLE_CENTER,
                HudReanchor.selectRegionAnchor(twoThirdsWidth, thirdHeight, 120, 90));
        assertSame(HudAnchor.BOTTOM_CENTER_L,
                HudReanchor.selectRegionAnchor(bottomCenterSplit, twoThirdsHeight, 120, 90));
        assertSame(HudAnchor.BOTTOM_CENTER_R,
                HudReanchor.selectRegionAnchor(Math.nextUp(bottomCenterSplit), twoThirdsHeight, 120, 90));
        assertSame(HudAnchor.BOTTOM_RIGHT,
                HudReanchor.selectRegionAnchor(twoThirdsWidth, twoThirdsHeight, 120, 90));
    }

    @Test
    void reanchorUsesOldOffsetMinusNewCalculatedPlusOldCalculatedAndFloatCasts() {
        HudAnchor oldAnchor = HudAnchor.TOP_RIGHT;
        HudAnchor newAnchor = HudAnchor.BOTTOM_CENTER_L;
        float oldX = -23.75f;
        float oldY = 41.125f;
        float scale = 1.3f;
        var oldPlacement = HudPlacement.calculate(oldAnchor, 113.75, 87.25,
                19.3f, 7.7f, oldX, oldY, scale);
        var newPlacement = HudPlacement.calculate(newAnchor, 113.75, 87.25,
                19.3f, 7.7f, oldX, oldY, scale);
        var expected = new HudPlacement.Offsets(
                (float) ((double) oldX - (double) newPlacement.x() * (double) scale
                        + (double) oldPlacement.x() * (double) scale),
                (float) ((double) oldY - (double) newPlacement.y() * (double) scale
                        + (double) oldPlacement.y() * (double) scale));

        assertEquals(expected, HudReanchor.reanchorOffsets(oldAnchor, newAnchor,
                113.75, 87.25, 19.3f, 7.7f, scale, oldX, oldY));
    }

    @Test
    void sameAnchorReturnsStoredOffsetsWithoutAReanchorRoundTrip() {
        var offsets = HudReanchor.reanchorOffsets(HudAnchor.BOTTOM_CENTER_R, HudAnchor.BOTTOM_CENTER_R,
                320, 180, 56, 18, 2.5f, -71.25f, 49.5f);
        assertEquals(new HudPlacement.Offsets(-71.25f, 49.5f), offsets);
    }

    @Test
    void invalidInputsAreRejectedAndRegionSelectionDoesNotGuess() {
        assertThrows(IllegalArgumentException.class,
                () -> HudReanchor.selectRegionAnchor(Double.NaN, 1, 120, 90));
        assertThrows(IllegalArgumentException.class,
                () -> HudReanchor.selectRegionAnchor(1, 1, -120, 90));
        assertThrows(IllegalArgumentException.class,
                () -> HudReanchor.reanchorOffsets(HudAnchor.TOP_LEFT, HudAnchor.TOP_RIGHT,
                        320, 180, 56, 18, 0, 0, 0));
        assertThrows(NullPointerException.class,
                () -> HudReanchor.reanchorOffsets(null, HudAnchor.TOP_LEFT,
                        320, 180, 56, 18, 1, 0, 0));
    }
}
