package dev.renderhud.core;

/**
 * Pure formatting rules recovered from the Coordinates renderer.
 *
 * <p>Non-decimal coordinates use the shared source formatter, which is a
 * floor operation (including for negative values). Decimal coordinates use
 * the renderer's {@code (int) (value * 100)} operation, so they truncate
 * toward zero rather than round.</p>
 */
public final class CoordinatesFormatter {
    private static final String[] DIRECTIONS = {"N", "NE", "E", "SE", "S", "SW", "W", "NW"};

    private CoordinatesFormatter() {
    }

    /** Formats one X/Y/Z value using the exact decimal/non-decimal branches. */
    public static String coordinate(double value, boolean decimalCoordinates) {
        if (decimalCoordinates) {
            int truncatedHundredths = (int) (value * 100.0);
            return String.valueOf((double) truncatedHundredths / 100.0);
        }
        return String.valueOf(sourceFloorToInt(value));
    }

    /** Formats the renderer's unculled/max render-count row. */
    public static String renderCounts(CoordinatesHudLayout.Snapshot.RenderCounts counts) {
        return counts.unculled() + "/" + counts.maximum();
    }

    /**
     * Maps the source yaw to eight compass sectors. The source first wraps yaw
     * to [-180, 180), adds 180, then adds 22.5 and wraps at 360 before taking
     * the floor of the 45-degree sector.
     */
    public static String direction(double yawDegrees) {
        double wrapped = yawDegrees % 360.0;
        if (wrapped >= 180.0) {
            wrapped -= 360.0;
        }
        if (wrapped < -180.0) {
            wrapped += 360.0;
        }

        double sectorDegrees = (wrapped + 180.0 + 22.5) % 360.0;
        int sector = sourceFloorToInt(sectorDegrees / 45.0);
        return DIRECTIONS[sector];
    }

    private static int sourceFloorToInt(double value) {
        int truncated = (int) value;
        return value < truncated ? truncated - 1 : truncated;
    }
}
