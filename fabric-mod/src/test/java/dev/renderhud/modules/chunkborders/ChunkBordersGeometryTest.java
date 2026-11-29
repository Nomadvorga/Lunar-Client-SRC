package dev.renderhud.modules.chunkborders;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ChunkBordersGeometryTest {
    private static List<ChunkBordersGeometry.Line> only(ChunkBordersSettings settings, ChunkBordersGeometry.Kind kind,
                                                        int chunkX, int chunkZ, int min, int max, double renderY) {
        return ChunkBordersGeometry.build(chunkX, chunkZ, min, max, renderY, true, settings).stream()
                .filter(line -> line.kind() == kind).toList();
    }

    @Test
    void gridHasEdgeVerticalsAtHalfGridSizeAndRingsColouredAtChunkHeights() {
        ChunkBordersSettings settings = new ChunkBordersSettings();
        settings.gridSize = 2.0f;
        List<ChunkBordersGeometry.Line> grid = only(settings, ChunkBordersGeometry.Kind.GRID, 3, -2, -64, 320, 5.0);

        // d = 1..15 gives 15 offsets with eight split verticals each, then 384 rings of four edges.
        assertEquals(15 * 8 + 384 * 4, grid.size());
        ChunkBordersGeometry.Line first = grid.getFirst();
        assertEquals(49.0, first.x1());
        assertEquals(-32.0, first.z1());
        assertEquals(5.0, first.y2());
        assertEquals(ChunkBordersSettings.DEFAULT_GRID_COLOR, first.color());
        ChunkBordersGeometry.Line ring = grid.get(15 * 8);
        assertEquals(-64.0, ring.y1());
        assertEquals(ChunkBordersSettings.DEFAULT_INNER_COLOR, ring.color());
        assertEquals(ChunkBordersSettings.DEFAULT_GRID_COLOR, grid.get(15 * 8 + 4).color());
    }

    @Test
    void outerCornersArePostsOfTheEightNeighbourChunks() {
        ChunkBordersSettings settings = new ChunkBordersSettings();
        List<ChunkBordersGeometry.Line> outer = only(settings, ChunkBordersGeometry.Kind.OUTER_CORNER, 0, 0, 0, 32, 10.0);

        assertEquals(8 * 8, outer.size());
        assertTrue(outer.stream().allMatch(line -> line.x1() == line.x2() && line.z1() == line.z2()));
        assertEquals(-16.0, outer.getFirst().x1());
        assertEquals(-16.0, outer.getFirst().z1());
        assertEquals(ChunkBordersSettings.DEFAULT_OUTER_COLOR, outer.getFirst().color());
    }

    @Test
    void innerCornersAreTheCurrentChunkPostsWithoutASplitOutsideTheBuildRange() {
        ChunkBordersSettings settings = new ChunkBordersSettings();
        List<ChunkBordersGeometry.Line> inner = only(settings, ChunkBordersGeometry.Kind.INNER_CORNER, 2, 5, -64, 320, 400.0);

        assertEquals(4, inner.size());
        assertEquals(32.0, inner.getFirst().x1());
        assertEquals(80.0, inner.getFirst().z1());
        assertEquals(-64.0, inner.getFirst().y1());
        assertEquals(320.0, inner.getFirst().y2());
        assertEquals(ChunkBordersSettings.DEFAULT_INNER_COLOR, inner.getFirst().color());
    }
}
