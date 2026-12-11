package dev.renderhud.cosmetics.elytra;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

/** Test-only AWT reference transcribed from the hashed source; no original class is loaded or run. */
final class OriginalElytraReference {
    private OriginalElytraReference() {}

    static BufferedImage convert(ElytraImage image, int scale, int count, boolean animated) {
        BufferedImage original = buffered(image);
        BufferedImage source = new BufferedImage(image.width(), image.height(), BufferedImage.TYPE_INT_ARGB);
        Graphics graphics = source.getGraphics();
        graphics.drawImage(original, 0, 0, null);
        graphics.dispose();
        BufferedImage result = new BufferedImage(64 * scale, 32 * scale * count, BufferedImage.TYPE_INT_ARGB);
        // Reference uses inverse destination regions, independently of production's clear/copy loops.
        for (int frame = 0; frame < count; frame++) {
            int sourceBase = frame * (image.height() / count), destinationBase = frame * 32 * scale;
            for (int y = 0; y < 32 * scale; y++) for (int x = 0; x < 64 * scale; x++) {
                int sourceX, sourceY;
                if ((x >= 35 * scale && x < 36 * scale && y >= 2 * scale && y < 10 * scale)
                        || (x >= 36 * scale && x < 46 * scale && y >= 2 * scale && y < 18 * scale)) {
                    sourceX = x - 35 * scale; sourceY = y - scale;
                } else if (x >= 31 * scale && x < 34 * scale && y < scale) {
                    sourceX = x - 23 * scale; sourceY = y;
                } else if (x >= 22 * scale && x < 23 * scale && y >= 11 * scale && y < 17 * scale) {
                    sourceX = x - 10 * scale; sourceY = y - scale;
                } else continue;
                int u = sourceX / scale, v = sourceY / scale;
                boolean clear = (u == 0 && v >= 10 && v <= 16) || (u == 1 && v >= 12 && v <= 16)
                        || (u == 2 && v >= 14 && v <= 16) || (u >= 1 && u <= 4 && v == 16)
                        || (u >= 1 && u <= 7 && v == 0) || (u >= 7 && u <= 10 && v == 1)
                        || (u >= 8 && u <= 10 && v == 2) || (u >= 9 && u <= 10 && v >= 3 && v <= 5)
                        || (u == 10 && v >= 1 && v <= 9);
                result.setRGB(x, y + destinationBase, clear ? 0 : source.getRGB(sourceX, sourceY + sourceBase));
            }
        }
        if (animated && result.getWidth() > 17 * 32) {
            int width = 22 * 32;
            int height = (int)(((long)result.getHeight() * width + result.getWidth() - 1) / result.getWidth());
            BufferedImage low = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
            graphics = low.getGraphics();
            graphics.drawImage(result, 0, 0, width, height, null);
            graphics.dispose();
            result = low;
        }
        return result;
    }

    static BufferedImage buffered(ElytraImage image) {
        BufferedImage result = new BufferedImage(image.width(), image.height(), BufferedImage.TYPE_INT_ARGB);
        result.setRGB(0, 0, image.width(), image.height(), image.argb(), 0, image.width());
        return result;
    }

    static ElytraImage pixels(BufferedImage image) {
        return new ElytraImage(image.getWidth(), image.getHeight(),
                image.getRGB(0, 0, image.getWidth(), image.getHeight(), null, 0, image.getWidth()));
    }
}
