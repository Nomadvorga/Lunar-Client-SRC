package dev.renderhud.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Lunar's CFont atlas for native screens outside the mods browser: glyphs rasterised with AWT at
 * the face size and drawn at half scale. Legacy section codes switch colour like the source renderer.
 */
final class LunarUiFont {
    private static final Logger LOGGER = LoggerFactory.getLogger("renderhud-font");
    private static final Map<Face, LunarUiFont> FONTS = new EnumMap<>(Face.class);
    private static final int SIZE = 1048;
    private static final char[] EXTRA = extraCharacters();

    enum Face {
        ROBOTO_LIGHT_22("roboto-light.ttf", 22), ROBOTO_LIGHT_16("roboto-light.ttf", 16),
        ROBOTO_MEDIUM_13("roboto-medium.ttf", 13),
        RALEWAY_EXTRABOLD_22("raleway-extrabold.ttf", 22), RALEWAY_LIGHT_22("raleway-light.ttf", 22);

        final String file;
        final float size;

        Face(String file, float size) {
            this.file = file;
            this.size = size;
        }
    }

    private final Identifier id;
    private final Glyph[] glyphs = new Glyph[256];
    private final Map<Character, Glyph> extra = new HashMap<>();
    private final int height;

    private LunarUiFont(Face face, Font font) {
        id = Identifier.of("renderhud", "dynamic/ui-font/" + face.name().toLowerCase(Locale.ROOT));
        BufferedImage bitmap = new BufferedImage(SIZE, SIZE, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graphics = bitmap.createGraphics();
        int maxHeight = 0;
        try {
            graphics.setFont(font);
            graphics.setColor(Color.WHITE);
            graphics.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
            graphics.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            var metrics = graphics.getFontMetrics();
            int x = 0;
            int y = 1;
            int rowHeight = 0;
            for (int i = 0; i < glyphs.length + EXTRA.length; i++) {
                char c = i < glyphs.length ? (char) i : EXTRA[i - glyphs.length];
                if (i >= glyphs.length && !font.canDisplay(c)) continue;
                String character = String.valueOf(c);
                var bounds = metrics.getStringBounds(character, graphics).getBounds();
                int w = bounds.width + 8;
                int h = bounds.height;
                if (x + w >= SIZE) {
                    x = 0;
                    y += rowHeight;
                    rowHeight = 0;
                }
                if (y + h > SIZE) break;
                rowHeight = Math.max(rowHeight, h);
                maxHeight = Math.max(maxHeight, h);
                Glyph glyph = new Glyph(x, y, w, h);
                if (i < glyphs.length) glyphs[i] = glyph;
                else extra.put(c, glyph);
                graphics.drawString(character, x + 2, y + metrics.getAscent());
                x += w;
            }
        } finally {
            graphics.dispose();
        }
        height = (maxHeight - 8) / 2;
        NativeImage image = new NativeImage(SIZE, SIZE, true);
        for (int y = 0; y < SIZE; y++) for (int x = 0; x < SIZE; x++) image.setColorArgb(x, y, bitmap.getRGB(x, y));
        NativeImageBackedTexture texture = new NativeImageBackedTexture(image);
        texture.setFilter(true, false);
        texture.setClamp(true);
        MinecraftClient.getInstance().getTextureManager().registerTexture(id, texture);
        texture.upload();
    }

    /** Null when the recovered font resource is unavailable. */
    static LunarUiFont get(Face face) {
        if (FONTS.containsKey(face)) return FONTS.get(face);
        LunarUiFont loaded = null;
        var resource = MinecraftClient.getInstance().getResourceManager()
                .getResource(Identifier.of("renderhud", "lunar-ui/fonts/" + face.file));
        if (resource.isPresent()) {
            try (var input = resource.get().getInputStream()) {
                loaded = new LunarUiFont(face, Font.createFont(Font.TRUETYPE_FONT, input).deriveFont(face.size));
            } catch (IOException | java.awt.FontFormatException failure) {
                LOGGER.warn("Cannot load recovered UI font {}", face.file, failure);
            }
        }
        FONTS.put(face, loaded);
        return loaded;
    }

    private static char[] extraCharacters() {
        StringBuilder characters = new StringBuilder();
        for (char c = '\u0400'; c <= '\u045F'; c++) characters.append(c);
        characters.append("\u0490\u0491\u2013\u2014\u2018\u2019\u201C\u201D\u201E\u2026\u2116");
        return characters.toString().toCharArray();
    }

    int height() {
        return height;
    }

    private Glyph glyph(char c) {
        if (c < glyphs.length && glyphs[c] != null) return glyphs[c];
        return extra.getOrDefault(c, glyphs['?']);
    }

    double width(String text) {
        double width = 0;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '\u00a7' && i + 1 < text.length()) {
                i++;
                continue;
            }
            width += (glyph(c).width - 8) / 2.0;
        }
        return width;
    }

    /** Draws at (x, y) and returns the end x, like the source string renderer. */
    double draw(DrawContext context, String text, double x, double y, int color) {
        int current = color;
        context.getMatrices().push();
        try {
            context.getMatrices().translate(x - 1, y, 0);
            context.getMatrices().scale(.5f, .5f, 1);
            int advance = 0;
            for (int i = 0; i < text.length(); i++) {
                char character = text.charAt(i);
                if (character == '\u00a7' && i + 1 < text.length()) {
                    current = formatColor(text.charAt(++i), color);
                    continue;
                }
                Glyph g = glyph(character);
                context.drawTexture(RenderLayer::getGuiTextured, id, advance, 0, g.x, g.y, g.width, g.height,
                        SIZE, SIZE, current);
                advance += g.width - 8;
            }
            return x + advance / 2.0;
        } finally {
            context.getMatrices().pop();
        }
    }

    private static int formatColor(char code, int base) {
        int alpha = base & 0xFF000000;
        return switch (Character.toLowerCase(code)) {
            case 'b' -> alpha | 0x55FFFF;
            case 'r' -> base;
            default -> base;
        };
    }

    private record Glyph(int x, int y, int width, int height) {
    }
}
