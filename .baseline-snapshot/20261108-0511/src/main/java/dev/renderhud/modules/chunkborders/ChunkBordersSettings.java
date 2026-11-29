package dev.renderhud.modules.chunkborders;

/** Settings recovered from Lunar's CHUNK_BORDERS owner. */
public final class ChunkBordersSettings {
    public static final int DEFAULT_GRID_COLOR = 0xFFFFFF00;
    public static final int DEFAULT_INNER_COLOR = 0xFF0000FF;
    public static final int DEFAULT_OUTER_COLOR = 0xFFFF0000;

    public boolean enabled;
    public boolean grid = true;
    public float gridSize = 1.0f;
    public float gridLineThickness = 1.0f;
    public int gridColor = DEFAULT_GRID_COLOR;
    public boolean innerCorners = true;
    public float innerCornerThickness = 1.0f;
    public int innerChunkCornerColor = DEFAULT_INNER_COLOR;
    public boolean outerCorners = true;
    public float outerCornerThickness = 1.0f;
    public int outerChunkCornerColor = DEFAULT_OUTER_COLOR;

    public ChunkBordersSettings copy() {
        ChunkBordersSettings copy = new ChunkBordersSettings();
        copy.enabled = enabled;
        copy.grid = grid;
        copy.gridSize = gridSize;
        copy.gridLineThickness = gridLineThickness;
        copy.gridColor = gridColor;
        copy.innerCorners = innerCorners;
        copy.innerCornerThickness = innerCornerThickness;
        copy.innerChunkCornerColor = innerChunkCornerColor;
        copy.outerCorners = outerCorners;
        copy.outerCornerThickness = outerCornerThickness;
        copy.outerChunkCornerColor = outerChunkCornerColor;
        return copy;
    }

    public void normalize() {
        gridSize = clamp(gridSize, 1.0f, 5.0f);
        gridLineThickness = clamp(gridLineThickness, 1.0f, 5.0f);
        innerCornerThickness = clamp(innerCornerThickness, 1.0f, 5.0f);
        outerCornerThickness = clamp(outerCornerThickness, 1.0f, 5.0f);
    }

    private static float clamp(float value, float min, float max) {
        return Float.isFinite(value) ? Math.clamp(value, min, max) : min;
    }
}
