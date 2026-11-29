package dev.renderhud.modules.chunkborders;

import java.util.ArrayList;
import java.util.List;

/**
 * Pure geometry for Lunar's chunk-borders renderer, in its draw order: outer corners
 * (the eight neighbour chunks' corner posts), the grid of the current chunk, then the
 * current chunk's own corner posts. On modern versions every vertical is split at the
 * camera height while the camera is inside the build range.
 */
public final class ChunkBordersGeometry {
    private ChunkBordersGeometry() { }

    public record Line(double x1, double y1, double z1, double x2, double y2, double z2,
                       float thickness, int color, Kind kind) { }

    public enum Kind { GRID, INNER_CORNER, OUTER_CORNER }

    public static List<Line> build(int chunkX, int chunkZ, int minBuildHeight, int maxBuildHeight,
                                   double renderPosY, boolean modernBuildHeightSplit,
                                   ChunkBordersSettings source) {
        ChunkBordersSettings settings = source.copy();
        settings.normalize();
        boolean split = modernBuildHeightSplit && renderPosY < maxBuildHeight && renderPosY > minBuildHeight;
        List<Line> lines = new ArrayList<>();
        if (settings.outerCorners) {
            for (int i = 0; i <= 2; i++) {
                for (int j = 0; j <= 2; j++) {
                    if (i == 1 && j == 1) continue;
                    corners(lines, (chunkX - 1 + i) << 4, (chunkZ - 1 + j) << 4, minBuildHeight, maxBuildHeight,
                            renderPosY, split, settings.outerCornerThickness, settings.outerChunkCornerColor,
                            Kind.OUTER_CORNER);
                }
            }
        }
        if (settings.grid) grid(lines, chunkX, chunkZ, minBuildHeight, maxBuildHeight, renderPosY, split, settings);
        if (settings.innerCorners) {
            corners(lines, chunkX << 4, chunkZ << 4, minBuildHeight, maxBuildHeight, renderPosY, split,
                    settings.innerCornerThickness, settings.innerChunkCornerColor, Kind.INNER_CORNER);
        }
        return List.copyOf(lines);
    }

    private static void grid(List<Line> lines, int chunkX, int chunkZ, int min, int max,
                             double renderY, boolean split, ChunkBordersSettings s) {
        int x = (chunkX - 1) * 16 + 16;
        int z = (chunkZ - 1) * 16 + 16;
        double spacing = s.gridSize / 2.0f;
        float width = s.gridLineThickness;
        for (double d = spacing; d < 16.0; d += spacing) {
            if (split) {
                add(lines, x + d, min, z, x + d, renderY, z, width, s.gridColor, Kind.GRID);
                add(lines, x, min, z + d, x, renderY, z + d, width, s.gridColor, Kind.GRID);
                add(lines, x + 16, min, z + d, x + 16, renderY, z + d, width, s.gridColor, Kind.GRID);
                add(lines, x + d, min, z + 16, x + d, renderY, z + 16, width, s.gridColor, Kind.GRID);
                add(lines, x + d, renderY, z, x + d, max, z, width, s.gridColor, Kind.GRID);
                add(lines, x, renderY, z + d, x, max, z + d, width, s.gridColor, Kind.GRID);
                add(lines, x + 16, renderY, z + d, x + 16, max, z + d, width, s.gridColor, Kind.GRID);
                add(lines, x + d, renderY, z + 16, x + d, max, z + 16, width, s.gridColor, Kind.GRID);
            } else {
                add(lines, x + d, min, z, x + d, max, z, width, s.gridColor, Kind.GRID);
                add(lines, x, min, z + d, x, max, z + d, width, s.gridColor, Kind.GRID);
                add(lines, x + 16, min, z + d, x + 16, max, z + d, width, s.gridColor, Kind.GRID);
                add(lines, x + d, min, z + 16, x + d, max, z + 16, width, s.gridColor, Kind.GRID);
            }
        }
        for (double y = min; y < max; y += spacing) {
            int color = y % 16.0 == 0.0 && s.innerCorners ? s.innerChunkCornerColor : s.gridColor;
            add(lines, x, y, z, x + 16, y, z, width, color, Kind.GRID);
            add(lines, x, y, z, x, y, z + 16, width, color, Kind.GRID);
            add(lines, x + 16, y, z, x + 16, y, z + 16, width, color, Kind.GRID);
            add(lines, x, y, z + 16, x + 16, y, z + 16, width, color, Kind.GRID);
        }
    }

    private static void corners(List<Line> lines, int x, int z, int min, int max, double renderY,
                                boolean split, float thickness, int color, Kind kind) {
        if (split) {
            posts(lines, x, z, min, renderY, thickness, color, kind);
            posts(lines, x, z, renderY, max, thickness, color, kind);
        } else {
            posts(lines, x, z, min, max, thickness, color, kind);
        }
    }

    private static void posts(List<Line> lines, int x, int z, double from, double to,
                              float thickness, int color, Kind kind) {
        add(lines, x, from, z, x, to, z, thickness, color, kind);
        add(lines, x + 16, from, z, x + 16, to, z, thickness, color, kind);
        add(lines, x + 16, from, z + 16, x + 16, to, z + 16, thickness, color, kind);
        add(lines, x, from, z + 16, x, to, z + 16, thickness, color, kind);
    }

    private static void add(List<Line> lines, double x1, double y1, double z1,
                            double x2, double y2, double z2, float thickness, int color, Kind kind) {
        lines.add(new Line(x1, y1, z1, x2, y2, z2, thickness, color, kind));
    }
}
