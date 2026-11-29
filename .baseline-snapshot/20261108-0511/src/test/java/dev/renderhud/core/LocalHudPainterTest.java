package dev.renderhud.core;

import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LocalHudPainterTest {
    @Test
    void localPainterUsesSharedCanvasTransformAndIndependentBracketColor() {
        LocalHudSettings settings = LocalHudSettings.defaults(LocalHudModule.CLOCK);
        settings.enabled = true;
        settings.background = false;
        settings.bracketColor = 0xFF00FF00;
        settings.textColor = 0xFFABCDEF;
        LocalHudState state = LocalHudState.defaults(LocalHudModule.CLOCK).withSettings(settings);
        LocalHudRenderData data = LocalHudRenderData.clock(state, Instant.parse("2026-01-02T17:05:00Z"),
                ZoneId.of("UTC"), new LocalHudLayout.TextMetrics(String::length, 9), 320, 180);
        RecordingCanvas canvas = new RecordingCanvas();

        new LocalHudPainter().paint(canvas, data);

        assertEquals(List.of("[", "5:05 PM", "]"), canvas.labels.stream().map(Label::value).toList());
        assertEquals(List.of(0xFF00FF00, 0xFFABCDEF, 0xFF00FF00),
                canvas.labels.stream().map(Label::color).toList());
        assertEquals(0, canvas.depth);
        assertTrue(canvas.calls.contains("push"));
        assertTrue(canvas.calls.contains("pop"));
    }

    private record Label(String value, int color) { }

    private static final class RecordingCanvas implements HudCanvas {
        final List<String> calls = new ArrayList<>();
        final List<Label> labels = new ArrayList<>();
        int depth;

        @Override public int textWidth(String text) { return text.length(); }
        @Override public int fontHeight() { return 9; }
        @Override public void push(float x, float y, float scale) { depth++; calls.add("push"); }
        @Override public void pop() { depth--; calls.add("pop"); }
        @Override public void fill(float x, float y, float width, float height, int argb) { calls.add("fill"); }
        @Override public void text(String text, float x, float y, int argb, boolean shadow) {
            labels.add(new Label(text, argb)); calls.add("text");
        }
    }
}
