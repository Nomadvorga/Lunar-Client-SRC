package dev.renderhud.client;

import dev.renderhud.core.HudPlacement;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/** Aligned placements painted during one editor frame, keyed by editor element id. */
final class HudEditorFrame {
    private static final Map<String, HudPlacement> DRAWN = new HashMap<>();
    private static boolean recording;

    private HudEditorFrame() {
    }

    static void begin() {
        DRAWN.clear();
        recording = true;
    }

    static void end() {
        recording = false;
    }

    static void report(String id, HudPlacement placement) {
        if (recording && placement.width() > 0 && placement.height() > 0) DRAWN.put(id, placement);
    }

    static Optional<HudPlacement> drawn(String id) {
        return Optional.ofNullable(DRAWN.get(id));
    }
}
