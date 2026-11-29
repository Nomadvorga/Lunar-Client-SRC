package dev.renderhud.core;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FpsHudPainterTest {
    private final FpsHudPainter painter = new FpsHudPainter();
    private final HudSettings settings = new HudSettings();
    private final RecordingCanvas canvas = new RecordingCanvas();

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3, 4, 6})
    void paintAndReturnedEditorBoundsUseTheSameExplicitGrid(int grid) {
        settings.scale = 1.3;
        settings.x = 71;
        settings.y = -49;
        canvas.grid = grid;
        var layout = painter.paint(canvas, settings, 123, 320, 180, false);
        float expectedX = (float) (Math.round((double) (2f + 71f / 1.3f) * grid) / (double) grid);
        float expectedY = (float) (Math.round((double) (2f - 49f / 1.3f) * grid) / (double) grid);
        assertEquals(expectedX, layout.x());
        assertEquals(expectedY, layout.y());
        assertEquals(expectedX, canvas.x);
        assertEquals(expectedY, canvas.y);
        assertEquals(71, settings.x);
        assertEquals(-49, settings.y);
        assertEquals(1.3, settings.scale);
        assertEquals(0, canvas.depth);
    }

    @Test
    void originalDefaultBackgroundIsDrawnBeforePlainShadowedText() {
        var layout = painter.paint(canvas, settings, 123, 320, 240, false);
        assertEquals(List.of("push", "fill", "text:123 FPS", "pop"), canvas.calls);
        assertEquals(new Fill(0, 0, 56, 18, 0x6F000000), canvas.fills.getFirst());
        assertEquals(0xFFFFFFFF, canvas.texts.getFirst().color());
        assertTrue(canvas.texts.getFirst().shadow());
        assertEquals(72, layout.x());
        assertEquals(48, layout.y());
        assertEquals(0, canvas.depth);
    }

    @Test
    void disabledHudDoesNotIssueDrawCommandsButPreviewStillWorks() {
        settings.enabled = false;
        painter.paint(canvas, settings, 123, 320, 240, false);
        assertTrue(canvas.calls.isEmpty());
        painter.paint(canvas, settings, 123, 320, 240, true);
        assertFalse(canvas.calls.isEmpty());
    }

    @Test
    void bracketsHaveIndependentColorAndContiguousPlacementWhenBackgroundIsOff() {
        settings.background = false;
        settings.bracketColor = 0xFF00FF00;
        settings.textColor = 0xFFABCDEF;
        painter.paint(canvas, settings, 123, 320, 240, false);
        assertTrue(canvas.fills.isEmpty());
        assertEquals(List.of("[", "123 FPS", "]"), canvas.texts.stream().map(Label::value).toList());
        assertEquals(0xFF00FF00, canvas.texts.get(0).color());
        assertEquals(0xFFABCDEF, canvas.texts.get(1).color());
        assertEquals(0xFF00FF00, canvas.texts.get(2).color());
        assertEquals(canvas.texts.get(0).x() + 6, canvas.texts.get(1).x());
        assertEquals(canvas.texts.get(1).x() + 42, canvas.texts.get(2).x());
    }

    @Test
    void borderUsesFourStripsWithoutDoubleBlendedCorners() {
        settings.border = true;
        painter.paint(canvas, settings, 1, 320, 240, false);
        assertEquals(5, canvas.fills.size());
        assertEquals(new Fill(0, 0, 56, 0.5f, 0x9F000000), canvas.fills.get(1));
        assertEquals(new Fill(0, 0.5f, 0.5f, 17, 0x9F000000), canvas.fills.get(3));
    }

    @Test
    void matrixStackIsRestoredIfADrawFails() {
        canvas.failOnText = true;
        assertThrows(IllegalStateException.class,
                () -> painter.paint(canvas, settings, 123, 320, 240, false));
        assertEquals(0, canvas.depth);
        assertEquals("pop", canvas.calls.getLast());
    }

    private record Fill(float x, float y, float width, float height, int color) { }
    private record Label(String value, float x, float y, int color, boolean shadow) { }

    private static final class RecordingCanvas implements HudCanvas {
        final List<String> calls = new ArrayList<>();
        final List<Fill> fills = new ArrayList<>();
        final List<Label> texts = new ArrayList<>();
        int depth;
        boolean failOnText;
        int grid;
        float x;
        float y;

        public int textWidth(String text) { return text.length() * 6; }
        public int fontHeight() { return 9; }
        public HudPlacement align(HudPlacement placement) {
            return grid == 0 ? placement : placement.pixelAligned(grid);
        }
        public void push(float x, float y, float scale) {
            this.x = x; this.y = y; depth++; calls.add("push");
        }
        public void pop() { depth--; calls.add("pop"); }
        public void fill(float x, float y, float w, float h, int color) {
            calls.add("fill");
            fills.add(new Fill(x, y, w, h, color));
        }
        public void text(String text, float x, float y, int color, boolean shadow) {
            if (failOnText) { throw new IllegalStateException("simulated draw failure"); }
            calls.add("text:" + text);
            texts.add(new Label(text, x, y, color, shadow));
        }
    }
}
