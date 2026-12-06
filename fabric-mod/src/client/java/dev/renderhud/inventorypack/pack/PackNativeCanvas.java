package dev.renderhud.inventorypack.pack;

import dev.lunarmodules.modules.packorganizer.PackSettingsScreen;
import dev.lunarmodules.modules.packorganizer.SettingControl;
import dev.renderhud.inventorypack.render.PortableDrawContext;
import dev.renderhud.menu.LunarShapeGeometry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;

/**
 * Native raster primitives for PackSettingsScreen. The portable host owns geometry,
 * animation, search and scrolling. Shared native shapes/textures/scissors come from
 * PortableDrawContext; font sizes are a new vanilla-font projection.
 * This is not a reconstruction of the original font renderer or its pixels.
 */
final class PackNativeCanvas extends PortableDrawContext implements PackSettingsScreen.Canvas {
    private static final long IBEAM = GLFW.glfwCreateStandardCursor(GLFW.GLFW_IBEAM_CURSOR);
    private boolean ibeam;

    PackNativeCanvas(MinecraftClient client, DrawContext draw) {
        super(client, draw);
    }

    static float hostScale(PackSettingsScreen.Font font) {
        return switch (font) {
            case TITLE -> 0.85f;
            case DESCRIPTION, SEARCH -> 0.75f;
            case CATEGORY -> 0.8f;
        };
    }

    private static float controlScale(SettingControl.Font font) {
        return switch (font) {
            case LABEL -> 0.8f;
            case MEDIUM_LABEL -> 0.72f;
            case SMALL_LABEL -> 0.65f;
            case TINY -> 0.65f;
            case TOOLTIP -> 0.75f;
        };
    }

    static List<String> wrap(TextRenderer renderer, String text, double width, float scale) {
        List<String> lines = new ArrayList<>();
        int available = Math.max(1, (int) (width / scale));
        for (String paragraph : text.split("\n", -1)) {
            String remaining = paragraph;
            if (remaining.isEmpty()) lines.add("");
            while (!remaining.isEmpty()) {
                String line = renderer.trimToWidth(remaining, available);
                if (line.isEmpty()) line = remaining.substring(0, Character.charCount(remaining.codePointAt(0)));
                if (line.length() < remaining.length()) {
                    int space = line.lastIndexOf(' ');
                    if (space > 0) line = line.substring(0, space);
                }
                lines.add(line);
                remaining = remaining.substring(line.length());
                while (remaining.startsWith(" ")) remaining = remaining.substring(1);
            }
        }
        return lines;
    }

    @Override public float width(SettingControl.Font font, String text) { return this.font.getWidth(text) * controlScale(font); }
    @Override public List<String> wrap(SettingControl.Font font, String text, double width) {
        return wrap(this.font, text, width, controlScale(font));
    }
    @Override public void text(SettingControl.Font font, String text, float x, float y, int color, boolean centered) {
        float scale = controlScale(font);
        if (centered) x -= this.font.getWidth(text) * scale / 2;
        drawText(text, x, y, color, scale);
    }
    @Override public float hostText(PackSettingsScreen.Font font, String text, float x, float y, int color) {
        float scale = hostScale(font);
        drawText(text, x, y, color, scale);
        return x + this.font.getWidth(text) * scale;
    }
    @Override public float hostWidth(PackSettingsScreen.Font font, String text) { return this.font.getWidth(text) * hostScale(font); }
    @Override public int hostFontHeight(PackSettingsScreen.Font font) { return Math.round(this.font.fontHeight * hostScale(font)); }

    private void drawText(String text, float x, float y, int color, float scale) {
        if ((color >>> 24) == 0) return;
        push();
        try {
            translate(x, y, 0);
            scale(scale, scale, 1);
            flush();
            context.drawText(font, text, 0, 0, color, false);
            flush();
        } finally { pop(); }
    }

    @Override public void roundedFill(float x, float y, float width, float height, float diameter, int color) {
        rounded(x, y, width, height, diameter, color);
    }
    @Override public void panel(float x, float y, float width, float height, float radius, int color) {
        rounded(x, y, width, height, radius, color);
    }
    @Override public void tooltipBackground(float x, float y, float width, float height, float radius, int color) {
        panel(x, y, width, height, radius, color);
    }
    @Override public void hostPanel(float x, float y, float width, float height, float radius, int color,
                                    boolean topLeft, boolean topRight, boolean bottomLeft, boolean bottomRight) {
        int corners = (topLeft ? LunarShapeGeometry.TOP_LEFT : 0)
                | (topRight ? LunarShapeGeometry.TOP_RIGHT : 0)
                | (bottomLeft ? LunarShapeGeometry.BOTTOM_LEFT : 0)
                | (bottomRight ? LunarShapeGeometry.BOTTOM_RIGHT : 0);
        rounded(x, y, width, height, radius, color, corners);
    }
    @Override public void icon(String location, float scale, float x, float y, int color) {
        // These are the only icon observations in the concrete Pack host. The
        // original image-wrapper raster primitive has no recovered native renderer.
        float size = location.equals(PackSettingsScreen.BACK_ICON) ? 14 : 5;
        texture(location, x, y, size, size, color);
    }
    @Override public void searchBackground(float x, float y, float width, float height, float radius,
                                           int background, int border, int color) {
        panel(x, y, width, height, radius, background);
        roundedOutline(x, y, width, height, radius, border);
    }
    @Override public void cursorRectangle(float left, float top, float right, float bottom, int color) {
        fill(left, top, right - left, bottom - top, color);
    }
    @Override public void selectionBegin() { flush(); }
    @Override public void selectionEnd() { flush(); }
    @Override public void ibeam() { ibeam = true; }

    @Override public void endBatch() { flush(); }
    @Override public int version() { return 29; }
    @Override public boolean scissorActive() { return PackUiState.CLIPS.active(); }
    @Override public int[] saveScissor() { return PackUiState.CLIPS.pop(this); }
    @Override public void restoreScissor(int[] state) { PackUiState.CLIPS.restore(this, state); }
    @Override public void scissor(int x, int y, int width, int height) {
        int factor = Math.max(1, (int) client.getWindow().getScaleFactor());
        // Scaled height is rounded up by vanilla; account for the fractional last GUI pixel.
        y += client.getWindow().getFramebufferHeight() - client.getWindow().getScaledHeight() * factor;
        super.scissor(x, y, width, height);
    }

    void finish() {
        try {
            while (PackUiState.CLIPS.active()) PackUiState.CLIPS.pop(this);
        } finally {
            close();
            GLFW.glfwSetCursor(client.getWindow().getHandle(), ibeam ? IBEAM : 0);
        }
    }

    static void resetCursor(MinecraftClient client) { GLFW.glfwSetCursor(client.getWindow().getHandle(), 0); }
}
