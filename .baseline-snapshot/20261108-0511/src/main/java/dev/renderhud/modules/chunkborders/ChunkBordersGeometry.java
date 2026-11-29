package dev.renderhud.modules.chunkborders;

import java.util.ArrayList;
import java.util.List;

/**
 * Pure geometry for Lunar's chunk-borders renderer.  The ordering and split
 * rules mirror the recovered owner instead of collapsing the feature into a
 * single bounding-box draw.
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
        List<Line> lines = new ArrayList<>();
        if (settings.outerCorners) outerCorners(lines, chunkX, chunkZ, minBuildHeight,
                maxBuildHeight, renderPosY, modernBuildHeightSplit, settings);
        if (settings.grid) grid(lines, chunkX, chunkZ, minBuildHeight, maxBuildHeight,
                renderPosY, modernBuildHeightSplit, settings);
        if (settings.innerCorners) innerCorners(lines, chunkX, chunkZ, minBuildHeight,
                maxBuildHeight, renderPosY, modernBuildHeightSplit, settings);
        return List.copyOf(lines);
    }

    private static void grid(List<Line> lines, int chunkX, int chunkZ, int min, int max,
                             double renderY, boolean modern, ChunkBordersSettings s) {
        double x = chunkX * 16.0;
        double z = chunkZ * 16.0;
        double halfSpacing = s.gridSize / 2.0;
        for (double y = min; y < max; y += halfSpacing) {
            int color = y % 16.0 == 0.0 && s.innerCorners ? s.innerChunkCornerColor : s.gridColor;
            lines.add(new Line(x, y, z, x + 16, y, z, s.gridLineThickness, color, Kind.GRID));
            lines.add(new Line(x + 16, y, z, x + 16, y, z + 16, s.gridLineThickness, color, Kind.GRID));
            lines.add(new Line(x + 16, y, z + 16, x, y, z + 16, s.gridLineThickness, color, Kind.GRID));
            lines.add(new Line(x, y, z + 16, x, y, z, s.gridLineThickness, color, Kind.GRID));
        }
        addVerticals(lines, x, z, min, max, renderY, modern,
                s.gridLineThickness, s.gridColor, Kind.GRID);
    }

    private static void innerCorners(List<Line> lines, int chunkX, int chunkZ, int min, int max,
                                     double renderY, boolean modern, ChunkBordersSettings s) {
        for (int i = 0; i <= 2; i++) {
            for (int j = 0; j <= 2; j++) {
                if (i == 1 && j == 1) continue;
                addBox(lines, (chunkX - 1 + i) * 16.0, (chunkZ - 1 + j) * 16.0,
                        min, max, renderY, modern, s.innerCornerThickness,
                        s.innerChunkCornerColor, Kind.INNER_CORNER);
            }
        }
    }

    private static void outerCorners(List<Line> lines, int chunkX, int chunkZ, int min, int max,
                                     double renderY, boolean modern, ChunkBordersSettings s) {
        double x = chunkX * 16.0;
        double z = chunkZ * 16.0;
        double spacing = s.gridSize / 2.0;
        for (double d = spacing; d < 16.0; d += spacing) {
            addVertical(lines, x + d, z, min, max, renderY, modern, s);
            addVertical(lines, x, z + d, min, max, renderY, modern, s);
            addVertical(lines, x + 16, z + d, min, max, renderY, modern, s);
            addVertical(lines, x + d, z + 16, min, max, renderY, modern, s);
        }
    }

    private static void addVertical(List<Line> lines, double x, double z, int min, int max,
                                    double renderY, boolean modern, ChunkBordersSettings s) {
        if (modern && renderY < max && renderY > min) {
            add(lines, x, min, z, x, renderY, z, s.outerCornerThickness,
                    s.outerChunkCornerColor, Kind.OUTER_CORNER);
            add(lines, x, renderY, z, x, max, z, s.outerCornerThickness,
                    s.outerChunkCornerColor, Kind.OUTER_CORNER);
        } else {
            add(lines, x, min, z, x, max, z, s.outerCornerThickness,
                    s.outerChunkCornerColor, Kind.OUTER_CORNER);
        }
    }

    private static void addBox(List<Line> lines, double x, double z, int min, int max,
                               double renderY, boolean modern, float thickness, int color, Kind kind) {
        addVerticals(lines, x, z, min, max, renderY, modern, thickness, color, kind);
        add(lines, x, min, z, x + 16, min, z, thickness, color, kind);
        add(lines, x + 16, min, z, x + 16, min, z + 16, thickness, color, kind);
        add(lines, x + 16, min, z + 16, x, min, z + 16, thickness, color, kind);
        add(lines, x, min, z + 16, x, min, z, thickness, color, kind);
        add(lines, x, max, z, x + 16, max, z, thickness, color, kind);
        add(lines, x + 16, max, z, x + 16, max, z + 16, thickness, color, kind);
        add(lines, x + 16, max, z + 16, x, max, z + 16, thickness, color, kind);
        add(lines, x, max, z + 16, x, max, z, thickness, color, kind);
    }

    private static void addVerticals(List<Line> lines, double x, double z, int min, int max,
                                     double renderY, boolean modern, float thickness, int color,
                                     Kind kind) {
        if (modern && renderY < max && renderY > min) {
            addVerticals(lines, x, z, min, renderY, thickness, color, kind);
            addVerticals(lines, x, z, renderY, max, thickness, color, kind);
        } else {
            addVerticals(lines, x, z, min, max, thickness, color, kind);
        }
    }

    private static void addVerticals(List<Line> lines, double x, double z, double min, double max,
                                     float thickness, int color, Kind kind) {
        add(lines, x, min, z, x, max, z, thickness, color, kind);
        add(lines, x + 16, min, z, x + 16, max, z, thickness, color, kind);
        add(lines, x + 16, min, z + 16, x + 16, max, z + 16, thickness, color, kind);
        add(lines, x, min, z + 16, x, max, z + 16, thickness, color, kind);
    }

    private static void add(List<Line> lines, double x1, double y1, double z1,
                            double x2, double y2, double z2, float thickness, int color, Kind kind) {
        lines.add(new Line(x1, y1, z1, x2, y2, z2, thickness, color, kind));
    }
}
