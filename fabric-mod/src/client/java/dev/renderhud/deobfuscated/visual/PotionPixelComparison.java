package dev.renderhud.deobfuscated.visual;

/** Compares the same native 18px slot crop; no rendering or receipt can substitute for changed pixels. */
final class PotionPixelComparison {
    static final int SIZE = 18;
    record Change(int icon, int border, int corners, long redGain, long greenGain, long blueGain) {
        boolean visible() {
            // Require both area and contrast; a faint shader contribution is insufficient.
            return icon >= 8 && Math.max(redGain, Math.max(greenGain, blueGain)) >= icon * 24L;
        }
    }
    private PotionPixelComparison() {}

    static Change compare(int[] before, int[] after) {
        if (before.length != SIZE * SIZE || after.length != before.length)
            throw new IllegalArgumentException("Expected two complete 18px native slot crops");
        int icon = 0, border = 0, corners = 0;
        long red = 0, green = 0, blue = 0;
        for (int y = 0; y < SIZE; y++) for (int x = 0; x < SIZE; x++) {
            int index = y * SIZE + x;
            int r = (after[index] >> 16 & 255) - (before[index] >> 16 & 255);
            int g = (after[index] >> 8 & 255) - (before[index] >> 8 & 255);
            int b = (after[index] & 255) - (before[index] & 255);
            if (Math.abs(r) + Math.abs(g) + Math.abs(b) < 6) continue;
            if (x == 0 || y == 0 || x == SIZE - 1 || y == SIZE - 1) border++;
            else {
                icon++;
                if ((x <= 3 || x >= 14) && (y <= 3 || y >= 14)) corners++;
                red += Math.max(0, r); green += Math.max(0, g); blue += Math.max(0, b);
            }
        }
        return new Change(icon, border, corners, red, green, blue);
    }
}
