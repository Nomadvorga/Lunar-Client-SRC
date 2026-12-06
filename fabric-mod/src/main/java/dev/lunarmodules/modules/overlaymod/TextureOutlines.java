package dev.lunarmodules.modules.overlaymod;

/** C_03188 edge/corner masks and exact image-space outline operands. */
public final class TextureOutlines {
    private TextureOutlines() {}
    public enum Method { CTM, OVERLAY_CTM, CTM_COMPACT, HORIZONTAL, VERTICAL,
        HORIZONTAL_VERTICAL, VERTICAL_HORIZONTAL, OVERLAY, OTHER }
    private static final int[] CTM = {240,208,80,112,193,98,133,67,11,14,5,3,224,192,64,96,
        148,56,28,42,7,13,12,10,160,128,0,32,132,65,129,66,1,2,9,6,176,144,16,48,24,34,20,40,4,8,15};
    public static int mask(Method method, int tile) {
        int[] table = switch (method) {
            case CTM, OVERLAY_CTM -> CTM;
            case CTM_COMPACT -> new int[]{240,0,160,80,15};
            case HORIZONTAL -> new int[]{208,80,112,240};
            case VERTICAL -> new int[]{176,160,224,240};
            case HORIZONTAL_VERTICAL -> new int[]{208,80,112,240,176,160,224};
            case VERTICAL_HORIZONTAL -> new int[]{176,160,224,240,208,80,112};
            case OVERLAY -> new int[]{1,16,2,48,144,176,208,32,240,128,96,192,112,224,4,64,8};
            case OTHER -> null;
        };
        return table == null ? 240 : tile >= 0 && tile < table.length ? table[tile] : 0;
    }
    public static int brighten(int component) { return Math.min((int)(component / 0.9), 255); }
    public static void outline(TextureImage image, int thickness, int color, int mask, boolean shiny) {
        SeededShine noise = shiny ? new SeededShine(image.name()) : null;
        int width = image.width(), height = image.height();
        if (width != height && height % width == 0) {
            int frames = height / width;
            do { frame(image, frames - 1, width, thickness, color, mask, noise); } while (--frames > 0);
        } else frame(image, 0, width, thickness, color, mask, noise);
    }
    static void frame(TextureImage image, int frame, int size, int thickness, int color, int mask, SeededShine noise) {
        if ((mask & 255) == 0) return;
        boolean edges = (mask & 240) != 0, left = (mask & 128) != 0, right = (mask & 32) != 0;
        boolean top = (mask & 64) != 0, bottom = (mask & 16) != 0;
        boolean tl = !top && (mask & 8) != 0, tr = !top && (mask & 4) != 0;
        boolean bl = !bottom && (mask & 2) != 0, br = !bottom && (mask & 1) != 0;
        int pixels = Math.max(1, size / 16) * thickness, offset = frame * size;
        for (int i = 0; i < pixels; i++) {
            if (tl || tr || bl || br) for (int j = 0; j < pixels; j++) {
                if (tl) pixel(image, i, j, offset, color, noise);
                if (tr) pixel(image, size - 1 - i, j, offset, color, noise);
                if (bl) pixel(image, i, size - 1 - j, offset, color, noise);
                if (br) pixel(image, size - 1 - i, size - 1 - j, offset, color, noise);
            }
            if (edges) for (int j = 0; j < size; j++) {
                if (left) pixel(image, i, j, offset, color, noise);
                if (right) pixel(image, size - 1 - i, j, offset, color, noise);
                if (top) pixel(image, j, i, offset, color, noise);
                if (bottom) pixel(image, j, size - 1 - i, offset, color, noise);
            }
        }
    }
    private static void pixel(TextureImage image, int x, int y, int offset, int color, SeededShine noise) {
        if (noise != null) {
            float factor = 0.4f + noise.noise(x / 8.0f, y / 8.0f);
            int r = (int)((color >> 16 & 255) * factor), g = (int)((color >> 8 & 255) * factor), b = (int)((color & 255) * factor);
            color = color & 0xff000000 | (Math.min(r,255) & 255) << 16 | (Math.min(g,255) & 255) << 8 | Math.min(b,255) & 255;
        }
        image.set(x, y + offset, color);
    }
    /** C_04929.m_26617: straight-alpha source over, retaining float division/truncation. */
    public static int sourceOver(int under, int over) {
        float a = (under >>> 24) * 0.003921569f, b = (over >>> 24) * 0.003921569f;
        float inverse = 1.0f - b, alpha = b + a * inverse;
        if (alpha == 0) return 0;
        int r = (int)((((over >> 16 & 255) * 0.003921569f) * b + ((under >> 16 & 255) * 0.003921569f) * a * inverse) / alpha * 255.0f);
        int g = (int)((((over >> 8 & 255) * 0.003921569f) * b + ((under >> 8 & 255) * 0.003921569f) * a * inverse) / alpha * 255.0f);
        int c = (int)((((over & 255) * 0.003921569f) * b + ((under & 255) * 0.003921569f) * a * inverse) / alpha * 255.0f);
        return (int)(alpha * 255.0f) << 24 | r << 16 | g << 8 | c;
    }
}
