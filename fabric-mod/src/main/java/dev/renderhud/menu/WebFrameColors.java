package dev.renderhud.menu;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.function.IntUnaryOperator;

/** Original WebOSR uses premultiplied BGRA; NativeImage.setColorArgb uses straight ARGB. */
public final class WebFrameColors {
    // The same rounded/clamped integer result as division, including malformed c > alpha.
    // At 256 KiB this replaces three integer divisions per translucent pixel.
    private static final int[] STRAIGHT_CHANNEL = channels();

    private WebFrameColors() {}

    public static int straightArgb(int color) {
        int a = color >>> 24;
        if (a == 0) return 0;
        if (a == 255) return color;
        int offset = a << 8;
        int r = STRAIGHT_CHANNEL[offset | ((color >>> 16) & 255)];
        int g = STRAIGHT_CHANNEL[offset | ((color >>> 8) & 255)];
        int b = STRAIGHT_CHANNEL[offset | (color & 255)];
        return a << 24 | r << 16 | g << 8 | b;
    }

    /**
     * Replacement pixels in row order for NativeImage.apply, which checks the image once and
     * writes through its native IntBuffer. The input's position, limit and byte order are preserved.
     * The returned operator is consumed exactly width * height times, synchronously.
     */
    public static IntUnaryOperator argbPixels(ByteBuffer bgra, int width, int height, int rowBytes) {
        if (width <= 0 || height <= 0 || rowBytes < (long) width * 4
                || (long) (height - 1) * rowBytes + (long) width * 4 > bgra.capacity())
            throw new IllegalArgumentException("Invalid WebOSR frame dimensions / stride");
        ByteBuffer input = bgra.duplicate().clear().order(ByteOrder.LITTLE_ENDIAN);
        return new IntUnaryOperator() {
            private int column;
            private int offset;

            @Override public int applyAsInt(int ignored) {
                int color = straightArgb(input.getInt(offset));
                offset += 4;
                if (++column == width) {
                    column = 0;
                    offset += rowBytes - width * 4;
                }
                return color;
            }
        };
    }

    private static int[] channels() {
        int[] table = new int[256 * 256];
        for (int alpha = 1; alpha < 256; alpha++)
            for (int channel = 0; channel < 256; channel++)
                table[alpha << 8 | channel] = Math.min(255, (channel * 255 + alpha / 2) / alpha);
        return table;
    }
}
