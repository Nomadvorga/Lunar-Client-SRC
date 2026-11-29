package dev.renderhud.core;

import java.util.List;
import java.util.Objects;

/** Immutable, ordered render input produced by {@link CoordinatesHudRenderDataBuilder}. */
public record CoordinatesHudRenderData(
        CoordinatesHudLayout.Layout layout,
        List<Child> children,
        CoordinatesChildPlacementState placementState,
        boolean individual) {
    public CoordinatesHudRenderData {
        Objects.requireNonNull(layout, "layout");
        children = List.copyOf(children);
        Objects.requireNonNull(placementState, "placementState");
    }

    public record Child(CoordinatesHudLayout.Entry entry, HudPlacement.Offsets offset) {
        public Child {
            Objects.requireNonNull(entry, "entry");
            Objects.requireNonNull(offset, "offset");
        }

        public CoordinatesHudLayout.Row row() {
            return entry.row();
        }

        public String text() {
            return entry.text();
        }

        public float x() {
            return entry.x();
        }

        public float y() {
            return entry.y();
        }

        public float width() {
            return entry.width();
        }
    }
}
