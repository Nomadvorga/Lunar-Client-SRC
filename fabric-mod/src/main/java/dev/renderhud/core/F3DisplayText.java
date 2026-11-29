package dev.renderhud.core;

/** Pure value formatting used by Lunar's F3 Display providers. */
public final class F3DisplayText {
    private static final String[] DIRECTIONS =
            {"North", "Northeast", "East", "Southeast", "South", "Southwest", "West", "Northwest"};
    private static final String[] AXES = {"-Z", "+X -Z", "+X", "+X +Z", "+Z", "-X +Z", "-X", "-X -Z"};

    private F3DisplayText() {
    }

    /** Truncating fixed-point formatter; trailing zero digits are kept. */
    public static String decimal(double value, int places) {
        if (places <= 0) return Long.toString((long) value);
        boolean negative = value < 0.0;
        if (negative) value = -value;
        long scale = 1L;
        for (int i = 0; i < places; i++) scale *= 10L;
        long scaled = (long) (value * (double) scale);
        long whole = scaled / scale;
        long fraction = scaled % scale;
        StringBuilder result = new StringBuilder(32);
        if (negative && (whole != 0L || fraction != 0L)) result.append('-');
        result.append(whole).append('.');
        for (long digit = scale / 10L; digit > 0L && fraction < digit; digit /= 10L) result.append('0');
        if (fraction > 0L) result.append(fraction);
        return result.toString();
    }

    public static String position(double x, double y, double z) {
        return decimal(x, 3) + "  " + decimal(y, 5) + "  " + decimal(z, 3);
    }

    public static String facing(float yaw, float pitch) {
        return DIRECTIONS[sector(yaw)] + " " + AXES[sector(yaw)] + " ("
                + decimal(wrapDegrees(yaw), 1) + " / " + decimal(wrapDegrees(pitch), 1) + ")";
    }

    private static int sector(float yaw) {
        double value = (double) wrapDegrees(yaw) + 180.0;
        value += 22.5;
        value %= 360.0;
        return (int) Math.floor(value / 45.0);
    }

    /** Minecraft's float wrapDegrees: result in [-180, 180). */
    public static float wrapDegrees(float degrees) {
        float wrapped = degrees % 360.0f;
        if (wrapped >= 180.0f) wrapped -= 360.0f;
        if (wrapped < -180.0f) wrapped += 360.0f;
        return wrapped;
    }

    public static String light(int packedLight) {
        int block = packedLight >> 4 & 0xF;
        int sky = packedLight >> 20 & 0xF;
        return Math.max(block, sky) + " (" + sky + " sky, " + block + " block)";
    }

    public static String chunk(int blockX, int blockY, int blockZ) {
        return (blockX >> 4) + " " + (blockY >> 4) + " " + (blockZ >> 4);
    }

    public static String regionFile(int blockX, int blockZ) {
        int chunkX = blockX >> 4;
        int chunkZ = blockZ >> 4;
        return "[" + (chunkX & 0x1F) + " " + (chunkZ & 0x1F) + " in r." + (chunkX >> 5) + "." + (chunkZ >> 5) + ".mca]";
    }

    public static String sectionRelative(int blockX, int blockY, int blockZ) {
        return (blockX & 0xF) + " " + (blockY & 0xF) + " " + (blockZ & 0xF);
    }

    public static String gpu(float utilization) {
        return utilization > 100.0f ? "100%" : Math.round(utilization) + "%";
    }
}
