package dev.renderhud.cosmetics.elytra;

import java.util.Arrays;
import java.util.Objects;

/** Original cloak image factory's clear/copy operation and animated LOW-quality postprocess. */
public final class CloakElytraConverter {
    private CloakElytraConverter() {}

    // Inclusive endpoints in cloak units, as in the original factory's clear helper.
    private static final int[][] CLEAR = {
            {0,10,0,16}, {1,12,1,16}, {2,14,2,16}, {1,16,4,16}, {1,0,7,0},
            {7,1,10,1}, {8,2,10,2}, {9,3,10,5}, {10,1,10,9}
    };
    // Source min/max are half-open. The final two values are ADDITIVE destination offsets.
    private static final int[][] COPY = {
            {0,1,1,9,35,1}, {1,1,11,17,35,1}, {8,0,11,1,23,0}, {12,10,13,16,10,1}
    };

    public record Atlas(ElytraImage image, int frameCount, int sourceScale, boolean animated) {
        public Atlas {
            Objects.requireNonNull(image, "image");
            if (frameCount <= 0 || sourceScale <= 0 || image.height() % frameCount != 0)
                throw new IllegalArgumentException("Invalid elytra atlas");
        }
        public int frameWidth() { return image.width(); }
        public int frameHeight() { return image.height() / frameCount; }
        public ElytraImage frame(int index) {
            if (index < 0 || index >= frameCount) throw new IndexOutOfBoundsException("Elytra frame " + index);
            return image.rows(index * frameHeight(), frameHeight());
        }
        /** Matches AsyncTexture's frame-array lookup for a metadata animator's physical frame index. */
        public ElytraImage frameForAnimation(int physicalFrameIndex) {
            if (physicalFrameIndex < 0) throw new IndexOutOfBoundsException("Negative animation frame");
            return frame(physicalFrameIndex % frameCount);
        }
    }

    /** Uses the original float aspect test: [1.9,2.1] divides width by 64, otherwise by 22. */
    public static Atlas convertStatic(ElytraImage cloak) {
        Objects.requireNonNull(cloak, "cloak");
        float aspect = (float)cloak.width() / (float)cloak.height();
        return convert(cloak, 1, cloak.width() / ((double)aspect < 1.9 || (double)aspect > 2.1 ? 22 : 64), false);
    }

    /** frameCount is the original source animator's getFrameCount(), not an inferred square tile count. */
    public static Atlas convertAnimated(ElytraImage cloak, int frameCount) {
        Objects.requireNonNull(cloak, "cloak");
        return convert(cloak, frameCount, cloak.width() / 22, true);
    }

    private static Atlas convert(ElytraImage cloak, int count, int scale, boolean animated) {
        if (count <= 0 || scale <= 0) throw new IllegalArgumentException("Empty or undersized cloak atlas");
        int stride = cloak.height() / count;
        if ((long)stride < 17L * scale || (long)cloak.width() < 13L * scale)
            throw new IllegalArgumentException("Cloak frame cannot contain original clear/copy regions");
        int width = Math.multiplyExact(64, scale);
        int frameHeight = Math.multiplyExact(32, scale);
        int height = Math.multiplyExact(frameHeight, count);
        int[] source = cloak.argb();
        // Original draws onto a blank TYPE_INT_ARGB image before modifying any pixels.
        for (int i = 0; i < source.length; i++) source[i] = drawOnTransparent(source[i]);
        int[] result = new int[Math.multiplyExact(width, height)];
        for (int frame = 0; frame < count; frame++) {
            int sourceY = frame * stride, destinationY = frame * frameHeight;
            for (int[] region : CLEAR)
                for (int y = region[1] * scale; y < (region[3] + 1) * scale; y++)
                    Arrays.fill(source, (sourceY + y) * cloak.width() + region[0] * scale,
                            (sourceY + y) * cloak.width() + (region[2] + 1) * scale, 0);
            for (int[] region : COPY)
                for (int y = region[1] * scale; y < region[3] * scale; y++)
                    System.arraycopy(source, (sourceY + y) * cloak.width() + region[0] * scale,
                            result, (destinationY + y + region[5] * scale) * width + (region[0] + region[4]) * scale,
                            (region[2] - region[0]) * scale);
        }
        ElytraImage image = ElytraImage.owned(width, height, result);
        // The animated factory forces LOW. The shared helper takes a fixed resolution parameter of 32.
        if (animated && width > 17 * 32) image = resizeLow(image);
        return new Atlas(image, count, scale, animated);
    }

    private static ElytraImage resizeLow(ElytraImage source) {
        int width = 22 * 32;
        int height = Math.toIntExact(((long)source.height() * width + source.width() - 1) / source.width());
        int[] pixels = new int[Math.multiplyExact(width, height)];
        // Java2D nearest-neighbor TransformHelper uses 32-bit fractional source coordinates.
        double inverseX = 1.0 / ((double)width / source.width());
        double inverseY = 1.0 / ((double)height / source.height());
        long incrementX = (long)(inverseX * 0x1.0p32), incrementY = (long)(inverseY * 0x1.0p32);
        long firstX = (long)(inverseX * 0x1.0p31), firstY = (long)(inverseY * 0x1.0p31);
        for (int y = 0; y < height; y++) {
            int sourceY = (int)((firstY + y * incrementY) >> 32);
            for (int x = 0; x < width; x++) {
                int sourceX = (int)((firstX + x * incrementX) >> 32);
                pixels[y * width + x] = drawOnTransparent(source.pixel(sourceX, sourceY));
            }
        }
        return ElytraImage.owned(width, height, pixels);
    }

    private static int drawOnTransparent(int argb) {
        int alpha = argb >>> 24;
        if (alpha == 0) return 0;
        if (alpha == 255) return argb;
        return alpha << 24 | alphaRound(argb >>> 16 & 255, alpha) << 16
                | alphaRound(argb >>> 8 & 255, alpha) << 8 | alphaRound(argb & 255, alpha);
    }

    private static int alphaRound(int channel, int alpha) {
        // Java2D's 24-bit fixed-point MUL8/DIV8 tables, including their tie rounding.
        long multiplicationIncrement = alpha * 65793L;
        int premultiplied = (int)((channel * multiplicationIncrement + (1L << 23)) >>> 24);
        if (premultiplied >= alpha) return 255;
        long divisionIncrement = ((255L << 24) + alpha / 2) / alpha;
        return (int)(((1L << 23) + premultiplied * divisionIncrement) >>> 24);
    }
}
