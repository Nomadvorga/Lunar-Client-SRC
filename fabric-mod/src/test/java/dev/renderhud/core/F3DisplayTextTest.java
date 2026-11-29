package dev.renderhud.core;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class F3DisplayTextTest {
    @ParameterizedTest
    @CsvSource({
            "12.0, 3, 12.000",
            "12.005, 3, 12.005",
            "12.3456, 3, 12.345",
            "-0.0004, 3, 0.000",
            "-1.5, 1, -1.5",
            "64.0, 5, 64.00000",
            "7.9, 0, 7"
    })
    void decimalTruncatesAndKeepsTrailingZeros(double value, int places, String expected) {
        assertEquals(expected, F3DisplayText.decimal(value, places));
    }

    @Test
    void positionUsesThreeFiveThreePlacesAndDoubleSpaces() {
        assertEquals("1.500  64.00000  -2.250", F3DisplayText.position(1.5, 64.0, -2.25));
    }

    @ParameterizedTest
    @CsvSource(delimiter = '|', value = {
            "0|0|South +Z (0.0 / 0.0)",
            "90|10|West -X (90.0 / 10.0)",
            "180|0|North -Z (-180.0 / 0.0)",
            "-90|-45.5|East +X (-90.0 / -45.5)",
            "45|0|Southwest -X +Z (45.0 / 0.0)"
    })
    void facingUsesEightSectorsWithAxisHints(float yaw, float pitch, String expected) {
        assertEquals(expected, F3DisplayText.facing(yaw, pitch));
    }

    @Test
    void lightChunkRegionAndGpuStrings() {
        assertEquals("15 (15 sky, 3 block)", F3DisplayText.light((15 << 20) | (3 << 4)));
        assertEquals("-1 4 2", F3DisplayText.chunk(-1, 64, 40));
        assertEquals("[31 2 in r.-1.0.mca]", F3DisplayText.regionFile(-1, 40));
        assertEquals("15 0 8", F3DisplayText.sectionRelative(-1, 64, 40));
        assertEquals("100%", F3DisplayText.gpu(150.0f));
        assertEquals("42%", F3DisplayText.gpu(41.5f));
    }

    @Test
    void childElementsIterateInDeclarationOrderNotFactoryOrder() {
        assertEquals(List.of(F3DisplayElement.POSITION, F3DisplayElement.CHUNK_POSITION,
                        F3DisplayElement.BIOME, F3DisplayElement.LIGHT_LEVEL),
                List.copyOf(F3DisplayChild.PLAYER_INFO.elements()));
        assertEquals(List.of(F3DisplayElement.ENTITIES, F3DisplayElement.PARTICLES, F3DisplayElement.DAY,
                        F3DisplayElement.SOUNDS, F3DisplayElement.RENDER_DISTANCE),
                List.copyOf(F3DisplayChild.WORLD_INFO.elements()));
    }

    @Test
    void reducedDebugInfoKeepsOnlyAllowedElements() {
        assertTrue(F3DisplayElement.FPS.isAllowed(true, false));
        assertFalse(F3DisplayElement.POSITION.isAllowed(true, false));
        assertTrue(F3DisplayElement.PIE_CHART.isAllowed(true, true));
        assertTrue(F3DisplayElement.POSITION.isAllowed(false, false));
    }

    @Test
    void childStyleMatchesFactoryColours() {
        F3DisplayStyle style = F3DisplayChild.GAME_INFO.defaultStyle();
        assertTrue(style.background());
        assertTrue(style.textShadow());
        assertEquals(0x55000000, style.backgroundColor());
        assertEquals(-1504700, style.labelColor());
        assertEquals(F3DisplayStyle.matchColors(-1504700), style.valueColor());
        assertEquals(0xFF, style.valueColor() >>> 24);
        assertEquals(F3DisplayStyle.Alignment.RIGHT, F3DisplayStyle.autoAlignment(HudAnchor.TOP_RIGHT));
        assertEquals(F3DisplayStyle.Alignment.LEFT, F3DisplayStyle.autoAlignment(HudAnchor.TOP_LEFT));
    }

    @Test
    void labelledLinesMeasureAllSegmentsAndEmptyChildrenKeepMinimumBounds() {
        F3DisplayInput input = new F3DisplayInput(true, Map.of(
                F3DisplayChild.GAME_INFO, F3DisplayInput.Content.lines(List.of(
                        F3DisplayInput.Line.labelled("FPS: ", "60"))),
                F3DisplayChild.WORLD_INFO, F3DisplayInput.Content.lines(List.of())));
        F3DisplayLayout.Layout layout = F3DisplayLayout.measure(input, F3DisplaySettings.defaults(),
                new F3DisplayLayout.TextMetrics(String::length, 9.0f));
        assertEquals(7.0f, layout.child(F3DisplayChild.GAME_INFO).lines().getFirst().width());
        assertEquals(40.0f, layout.child(F3DisplayChild.WORLD_INFO).width());
        assertEquals(9.0f, layout.child(F3DisplayChild.WORLD_INFO).height());
    }
}
