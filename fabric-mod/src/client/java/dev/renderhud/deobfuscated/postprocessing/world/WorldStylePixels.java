package dev.renderhud.deobfuscated.postprocessing.world;

import java.util.Arrays;

/** Pixel-only gates shared by the opt-in client scenes and standalone adversarial checks. */
final class WorldStylePixels {
    static final int COLOR_A = 0xffff00ff, COLOR_B = 0xff00ff80;
    record Frame(int width, int height, int[] pixels) {
        Frame {
            if (width <= 0 || height <= 0 || pixels.length != Math.multiplyExact(width, height))
                throw new IllegalArgumentException("Complete framebuffer required");
        }
    }
    record Area(int left, int top, int right, int bottom, int centerHole) {
        boolean contains(int x, int y, Frame frame) {
            return x >= left && x < right && y >= top && y < bottom
                    && (centerHole == 0 || Math.abs(x - frame.width / 2) > centerHole
                    || Math.abs(y - frame.height / 2) > centerHole);
        }
    }
    record ColorChange(int first, int second, int staleFirst, double retained, double backgroundChange) {
        boolean passes(int minimum) {
            return first >= minimum && second >= minimum && staleFirst <= Math.max(3, first / 12)
                    && second >= first * .65 && second <= first * 1.55
                    && retained >= .75 && backgroundChange <= .01;
        }
    }
    record WidthChange(int thin, int wide, int added, double retained, double nearby,
                       int horizontalGrowth, int verticalGrowth, double backgroundChange) {
        boolean thicker(int minimum) {
            return thin >= minimum && wide >= thin * 1.5 && wide <= thin * 4.5 && added >= thin / 3
                    && retained >= .9 && nearby >= .9 && backgroundChange <= .01;
        }
        boolean longer(int minimum, int minimumGrowth) {
            return thin >= minimum && wide >= thin * 1.35 && added >= minimum
                    && retained >= .9 && horizontalGrowth >= minimumGrowth && Math.abs(verticalGrowth) <= 4
                    && backgroundChange <= .01;
        }
    }
    private record Mask(Frame frame, boolean[] pixels, int count, int horizontalSpan, int verticalSpan) {}
    private WorldStylePixels() {}

    static int colored(Frame baseline, Frame frame, int color, Area area) { return mask(baseline, frame, color, area).count; }
    static ColorChange recolor(Frame baseline, Frame first, Frame second, Area area) {
        Mask a = mask(baseline, first, COLOR_A, area), b = mask(baseline, second, COLOR_B, area);
        return new ColorChange(a.count, b.count, mask(baseline, second, COLOR_A, area).count,
                Math.min(covered(a, b, 2), covered(b, a, 2)), backgroundChange(first, second, a, b, area));
    }
    static WidthChange width(Frame baseline, Frame thin, Frame wide, Area area) {
        Mask a = mask(baseline, thin, COLOR_B, area), b = mask(baseline, wide, COLOR_B, area);
        int added = 0;
        for (int i = 0; i < b.pixels.length; i++) if (b.pixels[i] && !a.pixels[i]) added++;
        return new WidthChange(a.count, b.count, added, covered(a, b, 2), covered(b, a, 6),
                b.horizontalSpan - a.horizontalSpan, b.verticalSpan - a.verticalSpan,
                backgroundChange(thin, wide, a, b, area));
    }
    private static Mask mask(Frame baseline, Frame frame, int color, Area area) {
        sameSize(baseline, frame);
        boolean[] mask = new boolean[frame.pixels.length];
        int count = 0, minX = frame.width, minY = frame.height, maxX = -1, maxY = -1;
        for (int y = 0; y < frame.height; y++) for (int x = 0; x < frame.width; x++) {
            if (!area.contains(x, y, frame)) continue;
            int i = y * frame.width + x, pixel = frame.pixels[i], old = baseline.pixels[i];
            // Tolerate fog/antialiasing, but require proximity to the requested RGB AND an
            // actual movement toward it from the disabled frame. Scenery alone cannot qualify.
            if (channelDistance(pixel, color) <= 56 && distance(pixel, old) >= 36
                    && distance(pixel, color) + 24 < distance(old, color)) {
                mask[i] = true; count++;
                minX = Math.min(minX, x); maxX = Math.max(maxX, x);
                minY = Math.min(minY, y); maxY = Math.max(maxY, y);
            }
        }
        return new Mask(frame, mask, count, count == 0 ? 0 : maxX - minX + 1, count == 0 ? 0 : maxY - minY + 1);
    }
    private static double covered(Mask from, Mask to, int radius) {
        if (from.count == 0) return 0;
        int matched = 0;
        for (int i = 0; i < from.pixels.length; i++) if (from.pixels[i]
                && near(to, i % from.frame.width, i / from.frame.width, radius)) matched++;
        return matched / (double) from.count;
    }
    private static boolean near(Mask mask, int x, int y, int radius) {
        for (int row = Math.max(0, y - radius); row <= Math.min(mask.frame.height - 1, y + radius); row++)
            for (int col = Math.max(0, x - radius); col <= Math.min(mask.frame.width - 1, x + radius); col++)
                if (mask.pixels[row * mask.frame.width + col]) return true;
        return false;
    }
    private static double backgroundChange(Frame first, Frame second, Mask a, Mask b, Area area) {
        boolean[] excluded = new boolean[first.pixels.length];
        for (int i = 0; i < excluded.length; i++) if (a.pixels[i] || b.pixels[i]) {
            int x = i % first.width, y = i / first.width;
            for (int row = Math.max(0, y - 4); row <= Math.min(first.height - 1, y + 4); row++)
                Arrays.fill(excluded, row * first.width + Math.max(0, x - 4),
                        row * first.width + Math.min(first.width, x + 5), true);
        }
        int checked = 0, changed = 0;
        for (int y = 0; y < first.height; y++) for (int x = 0; x < first.width; x++) {
            if (!area.contains(x, y, first) || excluded[y * first.width + x]) continue;
            checked++;
            int i = y * first.width + x;
            if (channelDistance(first.pixels[i], second.pixels[i]) > 20) changed++;
        }
        return checked == 0 ? 1 : changed / (double) checked;
    }
    private static int channelDistance(int a, int b) {
        return Math.max(Math.abs((a >> 16 & 255) - (b >> 16 & 255)),
                Math.max(Math.abs((a >> 8 & 255) - (b >> 8 & 255)), Math.abs((a & 255) - (b & 255))));
    }
    private static int distance(int a, int b) {
        return Math.abs((a >> 16 & 255) - (b >> 16 & 255))
                + Math.abs((a >> 8 & 255) - (b >> 8 & 255)) + Math.abs((a & 255) - (b & 255));
    }
    private static void sameSize(Frame a, Frame b) {
        if (a.width != b.width || a.height != b.height) throw new IllegalArgumentException("Framebuffer dimensions changed between paired captures");
    }
}
