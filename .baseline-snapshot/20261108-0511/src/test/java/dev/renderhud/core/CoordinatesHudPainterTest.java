package dev.renderhud.core;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CoordinatesHudPainterTest {
    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3, 4, 6})
    void coordinatesApplyExplicitGridBeforeTheCanvasScale(int grid) {
        CoordinatesSettings settings = new CoordinatesSettings();
        settings.scale = 1.3;
        RecordingCanvas canvas = new RecordingCanvas();
        canvas.grid = grid;
        new CoordinatesHudPainter().paint(canvas, settings,
                CoordinatesHudLayout.Snapshot.of(12, 64, -3, 7, 42, 0),
                CoordinatesHudLayout.Rows.of(CoordinatesHudLayout.Row.X),
                CoordinatesHudLayout.Orientation.VERTICAL, false);
        assertEquals((float) (Math.round((double) (2f + 10f / 1.3f) * grid) / (double) grid), canvas.x);
        assertEquals((float) (Math.round((double) (2f + 24f / 1.3f) * grid) / (double) grid), canvas.y);
        assertEquals(1.3, settings.scale);
        assertEquals("pop", canvas.calls.getLast());
    }

    @Test
    void painterUsesSourceAnchorAndDrawOrderWithoutMutatingSettings() {
        CoordinatesSettings settings = new CoordinatesSettings();
        settings.border = true;
        RecordingCanvas canvas = new RecordingCanvas();
        CoordinatesHudPainter painter = new CoordinatesHudPainter();

        var layout = painter.paint(canvas, settings,
                CoordinatesHudLayout.Snapshot.of(12, 64, -3, 7, 42, 0),
                CoordinatesHudLayout.Rows.of(CoordinatesHudLayout.Row.X, CoordinatesHudLayout.Row.Y),
                CoordinatesHudLayout.Orientation.VERTICAL, false);

        assertEquals(12.0f, canvas.x);
        assertEquals(26.0f, canvas.y);
        assertEquals(5, canvas.fills.size());
        assertEquals(List.of("push", "fill", "fill", "fill", "fill", "fill", "text:X: 12", "text:Y: 64", "pop"), canvas.calls);
        assertEquals(2, layout.lines().size());
        assertEquals(1.0, settings.scale);
    }

    @ParameterizedTest
    @ValueSource(floats = {0.25f, 1, 1.3f, 2.5f, 5})
    void painterUsesSharedPreScalePlacement(float scale) {
        CoordinatesSettings settings = new CoordinatesSettings();
        settings.scale = scale;
        RecordingCanvas canvas = new RecordingCanvas();
        new CoordinatesHudPainter().paint(canvas, settings,
                CoordinatesHudLayout.Snapshot.of(12, 64, -3, 7, 42, 0),
                CoordinatesHudLayout.Rows.of(CoordinatesHudLayout.Row.X),
                CoordinatesHudLayout.Orientation.VERTICAL, false);
        assertEquals(2.0f + 10.0f / scale, canvas.x);
        assertEquals(2.0f + 24.0f / scale, canvas.y);
        assertEquals(10 + 2 * scale, canvas.x * canvas.scale, 0.00001f);
        assertEquals(24 + 2 * scale, canvas.y * canvas.scale, 0.00001f);
        assertEquals("pop", canvas.calls.getLast());
    }

    @Test
    void coordinatesRestoresTransformIfTextDrawingFails() {
        RecordingCanvas canvas = new RecordingCanvas();
        canvas.failOnText = true;
        assertThrows(IllegalStateException.class, () -> new CoordinatesHudPainter().paint(canvas,
                new CoordinatesSettings(), CoordinatesHudLayout.Snapshot.of(1, 2, 3, 0, 0, 0),
                CoordinatesHudLayout.Rows.of(CoordinatesHudLayout.Row.X),
                CoordinatesHudLayout.Orientation.VERTICAL, false));
        assertEquals("pop", canvas.calls.getLast());
    }

    @Test
    void individualChildrenKeepPackedRowPositionsBeforeApplyingTheirDeltas() {
        CoordinatesSettings settings = new CoordinatesSettings();
        settings.moveChildrenIndividually = true;
        RecordingCanvas canvas = new RecordingCanvas();

        new CoordinatesHudPainter().paint(canvas, settings,
                CoordinatesHudLayout.Snapshot.of(12, 64, -3, 7, 42, 0),
                CoordinatesHudLayout.Rows.of(CoordinatesHudLayout.Row.X, CoordinatesHudLayout.Row.Y),
                CoordinatesHudLayout.Orientation.VERTICAL, false,
                CoordinatesChildPlacementState.defaults());

        assertEquals(List.of("push", "fill", "text:X: 12", "pop",
                "push", "fill", "text:Y: 64", "pop"), canvas.calls);
        assertEquals(12.0f, canvas.pushes.get(0).x());
        assertEquals(26.0f, canvas.pushes.get(0).y());
        assertEquals(12.0f, canvas.pushes.get(1).x());
        assertEquals(37.0f, canvas.pushes.get(1).y());
    }

    private static final class RecordingCanvas implements HudCanvas {
        final List<String> calls = new ArrayList<>();
        final List<Integer> fills = new ArrayList<>();
        final List<Push> pushes = new ArrayList<>();
        float x;
        float y;
        float scale;
        boolean failOnText;
        int grid;

        public int textWidth(String text) { return text.length(); }
        public int fontHeight() { return 9; }
        public HudPlacement align(HudPlacement placement) {
            return grid == 0 ? placement : placement.pixelAligned(grid);
        }
        public void push(float x, float y, float scale) {
            this.x = x; this.y = y; this.scale = scale; calls.add("push");
            pushes.add(new Push(x, y, scale));
        }
        public void pop() { calls.add("pop"); }
        public void fill(float x, float y, float width, float height, int color) { fills.add(color); calls.add("fill"); }
        public void text(String text, float x, float y, int color, boolean shadow) {
            if (failOnText) throw new IllegalStateException("simulated text draw failure");
            calls.add("text:" + text);
        }

        private record Push(float x, float y, float scale) { }
    }
}
