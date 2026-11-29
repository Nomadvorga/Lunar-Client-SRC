package dev.renderhud.core;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class CoordinatesAnchorTest {
    @Test
    void aggregateAnchorRoundTripsAndDefaultIsOmitted() {
        var moved = CoordinatesChildPlacementState.defaults()
                .withAggregate(HudAnchor.BOTTOM_RIGHT, new HudPlacement.Offsets(-4.0f, -6.0f));
        var loaded = CoordinatesStateConfig.load(CoordinatesStateConfig.defaults().withPlacement(moved).save());

        assertEquals(moved, loaded.placement());
        assertFalse(CoordinatesStateConfig.defaults().save().contains("aggregateAnchor"));
        assertEquals(HudAnchor.TOP_LEFT, CoordinatesStateConfig.load(
                "{\"version\":1,\"aggregateOffset\":{\"x\":1,\"y\":2}}").placement().aggregateAnchor());
    }

    @Test
    void painterPlacesTheAggregateAgainstItsAnchor() {
        List<HudPlacement> drawn = new ArrayList<>();
        var placement = CoordinatesChildPlacementState.defaults()
                .withAggregate(HudAnchor.BOTTOM_RIGHT, new HudPlacement.Offsets(0.0f, 0.0f));
        new CoordinatesHudPainter().paint(new MonospaceCanvas(), new CoordinatesSettings(),
                CoordinatesHudLayout.Snapshot.of(1, 2, 3, 0, 0, 0),
                CoordinatesHudLayout.Rows.of(CoordinatesHudLayout.Row.X),
                CoordinatesHudLayout.Orientation.VERTICAL, false, placement, 200, 100, drawn::add);

        HudPlacement painted = drawn.getFirst();
        assertEquals(200.0f - 2.0f, painted.screenX() + painted.screenWidth());
        assertEquals(100.0f - 2.0f, painted.screenY() + painted.screenHeight());
    }

    private static final class MonospaceCanvas implements HudCanvas {
        public int textWidth(String text) { return text.length(); }
        public int fontHeight() { return 9; }
        public HudPlacement align(HudPlacement placement) { return placement; }
        public void push(float x, float y, float scale) { }
        public void pop() { }
        public void fill(float x, float y, float width, float height, int color) { }
        public void text(String text, float x, float y, int color, boolean shadow) { }
    }
}
