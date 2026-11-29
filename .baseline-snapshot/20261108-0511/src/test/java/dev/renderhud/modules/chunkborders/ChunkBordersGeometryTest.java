package dev.renderhud.modules.chunkborders;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ChunkBordersGeometryTest {
    @Test
    void gridUsesHalfGridSizeSpacingAndInnerColorAtChunkHeights() {
        ChunkBordersSettings settings = new ChunkBordersSettings();
        settings.gridSize = 2.0f;
        settings.innerCorners = true;
        List<ChunkBordersGeometry.Line> lines = ChunkBordersGeometry.build(
                3, -2, -64, 320, 5.0, true, settings);

        List<ChunkBordersGeometry.Line> grid = lines.stream()
                .filter(line -> line.kind() == ChunkBordersGeometry.Kind.GRID).toList();
        assertEquals(1544, grid.size()); // 384 horizontal rings + 8 split verticals
        assertEquals(0xFF0000FF, grid.get(0).color());
        assertEquals(-64.0, grid.get(0).y1());
        assertEquals(-63.0, grid.get(4).y1());
    }

    @Test
    void innerCornersAreAnEightChunkRingAndCurrentHeightSplitsVerticals() {
        ChunkBordersSettings settings = new ChunkBordersSettings();
        settings.grid = false;
        settings.outerCorners = false;
        List<ChunkBordersGeometry.Line> lines = ChunkBordersGeometry.build(
                0, 0, 0, 32, 10.0, true, settings);

        // Eight boxes: four verticals split at render Y and eight horizontal edges per box.
        assertEquals(8 * (8 + 8), lines.size());
        assertEquals(0xFF0000FF, lines.get(0).color());
        assertTrue(lines.stream().anyMatch(line -> line.y2() == 10.0 && line.x1() == line.x2()));
    }

    @Test
    void outerCornersUseGridSizeOverTwoAndFourCornerSides() {
        ChunkBordersSettings settings = new ChunkBordersSettings();
        settings.grid = false;
        settings.innerCorners = false;
        settings.gridSize = 4.0f;
        List<ChunkBordersGeometry.Line> lines = ChunkBordersGeometry.build(
                2, 5, -64, 320, 0.0, true, settings);

        // d = 2,4,...,14 gives 7 offsets, four split lines at each offset.
        assertEquals(56, lines.size());
        assertEquals(0xFFFF0000, lines.get(0).color());
        assertEquals(34.0, lines.get(0).x1());
        assertEquals(80.0, lines.get(0).z1());
    }
}
