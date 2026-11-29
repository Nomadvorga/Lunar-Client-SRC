package dev.renderhud.core;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Builds deterministic, provider-backed Coordinates render data without drawing or I/O. */
public final class CoordinatesHudRenderDataBuilder {
    public CoordinatesHudRenderData build(
            CoordinatesSnapshotProviders providers,
            CoordinatesSettings settings,
            CoordinatesHudLayout.Rows rows,
            CoordinatesHudLayout.Orientation orientation,
            CoordinatesHudLayout.TextMetrics metrics,
            CoordinatesChildPlacementState placementState) {
        Objects.requireNonNull(providers, "providers");
        return build(providers.snapshot(), settings, rows, orientation, metrics, placementState);
    }

    public CoordinatesHudRenderData build(
            CoordinatesHudLayout.Snapshot snapshot,
            CoordinatesSettings settings,
            CoordinatesHudLayout.Rows rows,
            CoordinatesHudLayout.Orientation orientation,
            CoordinatesHudLayout.TextMetrics metrics,
            CoordinatesChildPlacementState placementState) {
        Objects.requireNonNull(snapshot, "snapshot");
        Objects.requireNonNull(settings, "settings");
        Objects.requireNonNull(rows, "rows");
        Objects.requireNonNull(orientation, "orientation");
        Objects.requireNonNull(metrics, "metrics");
        Objects.requireNonNull(placementState, "placementState");

        CoordinatesHudLayout.Layout layout = CoordinatesHudLayout.measure(
                snapshot, settings, rows, orientation, metrics);
        List<CoordinatesHudRenderData.Child> children = new ArrayList<>();
        for (CoordinatesHudLayout.Line line : layout.lines()) {
            for (CoordinatesHudLayout.Entry entry : line.entries()) {
                children.add(new CoordinatesHudRenderData.Child(entry,
                        placementState.effectiveOffset(entry.row(), settings.moveChildrenIndividually)));
            }
        }
        return new CoordinatesHudRenderData(layout, children, placementState,
                settings.moveChildrenIndividually);
    }

    public CoordinatesHudRenderData build(
            CoordinatesSnapshotProviders providers,
            CoordinatesSettings settings,
            CoordinatesHudLayout.Rows rows,
            CoordinatesHudLayout.Orientation orientation,
            CoordinatesHudLayout.TextMetrics metrics) {
        return build(providers, settings, rows, orientation, metrics,
                CoordinatesChildPlacementState.defaults());
    }

    public CoordinatesHudRenderData build(
            CoordinatesHudLayout.Snapshot snapshot,
            CoordinatesSettings settings,
            CoordinatesHudLayout.Rows rows,
            CoordinatesHudLayout.Orientation orientation,
            CoordinatesHudLayout.TextMetrics metrics) {
        return build(snapshot, settings, rows, orientation, metrics,
                CoordinatesChildPlacementState.defaults());
    }

    public CoordinatesHudRenderData build(
            CoordinatesSnapshotProviders providers,
            CoordinatesSettings settings,
            CoordinatesHudLayout.Rows rows,
            CoordinatesHudLayout.TextMetrics metrics,
            CoordinatesChildPlacementState placementState) {
        return build(providers, settings, rows, CoordinatesHudLayout.Orientation.VERTICAL,
                metrics, placementState);
    }

    public CoordinatesHudRenderData build(
            CoordinatesHudLayout.Snapshot snapshot,
            CoordinatesSettings settings,
            CoordinatesHudLayout.Rows rows,
            CoordinatesHudLayout.TextMetrics metrics,
            CoordinatesChildPlacementState placementState) {
        return build(snapshot, settings, rows, CoordinatesHudLayout.Orientation.VERTICAL,
                metrics, placementState);
    }
}
