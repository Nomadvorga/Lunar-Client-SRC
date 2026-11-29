package dev.renderhud.core;

import java.util.List;
import java.util.Objects;

/** Draws the recovered Coordinates layout through the existing HUD canvas contract. */
public final class CoordinatesHudPainter {
    private static final float POSITION_X = 10.0f;
    private static final float POSITION_Y = 24.0f;

    /** Pure provider-backed data path using the canvas only for font metrics. */
    public CoordinatesHudRenderData renderData(
            HudCanvas canvas,
            CoordinatesSettings settings,
            CoordinatesSnapshotProviders providers,
            CoordinatesHudLayout.Rows rows,
            CoordinatesHudLayout.Orientation orientation,
            CoordinatesChildPlacementState placementState) {
        Objects.requireNonNull(canvas, "canvas");
        return new CoordinatesHudRenderDataBuilder().build(providers, settings, rows, orientation,
                new CoordinatesHudLayout.TextMetrics(canvas::textWidth, canvas.fontHeight()), placementState);
    }

    public CoordinatesHudLayout.Layout paint(
            HudCanvas canvas,
            CoordinatesSettings settings,
            CoordinatesHudLayout.Snapshot snapshot,
            CoordinatesHudLayout.Rows rows,
            CoordinatesHudLayout.Orientation orientation,
            boolean preview) {
        return paint(canvas, settings, snapshot, rows, orientation, preview,
                CoordinatesChildPlacementState.defaults());
    }

    /** Paints the same layout while honoring aggregate and individual child movers. */
    public CoordinatesHudLayout.Layout paint(
            HudCanvas canvas,
            CoordinatesSettings settings,
            CoordinatesHudLayout.Snapshot snapshot,
            CoordinatesHudLayout.Rows rows,
            CoordinatesHudLayout.Orientation orientation,
            boolean preview,
            CoordinatesChildPlacementState placementState) {
        Objects.requireNonNull(canvas, "canvas");
        Objects.requireNonNull(settings, "settings");
        Objects.requireNonNull(placementState, "placementState");
        CoordinatesHudLayout.Layout layout = CoordinatesHudLayout.measure(
                snapshot, settings, rows, orientation,
                new CoordinatesHudLayout.TextMetrics(canvas::textWidth, canvas.fontHeight()));
        if ((!settings.enabled && !preview) || layout.lines().isEmpty()) return layout;

        float scale = (float) CoordinatesSettings.normalizedScale(settings.scale);
        if (!settings.moveChildrenIndividually) {
            HudPlacement placement = HudPlacement.calculate(HudAnchor.TOP_LEFT, 0, 0,
                    layout.width(), layout.height(), placementState.aggregateOffset().x(),
                    placementState.aggregateOffset().y(), scale);
            paintBlock(canvas, settings, layout, placement, scale);
            return layout;
        }

        for (CoordinatesHudLayout.Line line : layout.lines()) {
            for (CoordinatesHudLayout.Entry entry : line.entries()) {
                float childWidth = entry.width() + CoordinatesHudLayout.CONTENT_PADDING * 2;
                float childHeight = canvas.fontHeight()
                        + (settings.background ? CoordinatesHudLayout.BACKGROUND_END_SPACING
                        : CoordinatesHudLayout.NO_BACKGROUND_END_SPACING)
                        + CoordinatesHudLayout.VERTICAL_START;
                var configuredOffset = placementState.effectiveOffset(entry.row(), true);
                // Individual movers store deltas, not replacement positions. Keep
                // the source-packed row position and apply the user delta on top;
                // otherwise every vertical child starts at the same origin.
                var offset = new HudPlacement.Offsets(
                        configuredOffset.x() + entry.x() - CoordinatesHudLayout.CONTENT_PADDING,
                        configuredOffset.y() + entry.y() - CoordinatesHudLayout.VERTICAL_START);
                HudPlacement placement = HudPlacement.calculate(HudAnchor.TOP_LEFT, 0, 0,
                        childWidth, childHeight, offset.x(), offset.y(), scale);
                placement = canvas.align(canvas.transform(placement));
                canvas.push(placement.x(), placement.y(), placement.scale());
                try {
                    if (settings.background) {
                        canvas.fill(0, 0, childWidth, childHeight, settings.backgroundColor);
                        if (settings.border) drawBorder(canvas, childWidth, childHeight, settings);
                    }
                    canvas.text(entry.text(), CoordinatesHudLayout.CONTENT_PADDING,
                            CoordinatesHudLayout.VERTICAL_START, 0xFFFFFFFF, settings.textShadow);
                } finally {
                    canvas.pop();
                }
            }
        }
        return layout;
    }

    private static void paintBlock(HudCanvas canvas, CoordinatesSettings settings,
                                   CoordinatesHudLayout.Layout layout, HudPlacement placement,
                                   float scale) {
        placement = canvas.align(canvas.transform(placement));
        canvas.push(placement.x(), placement.y(), placement.scale());
        try {
            if (settings.background) {
                canvas.fill(0, 0, layout.width(), layout.height(), settings.backgroundColor);
                if (settings.border) drawBorder(canvas, layout.width(), layout.height(), settings);
            }
            for (CoordinatesHudLayout.Line line : layout.lines()) {
                List<CoordinatesHudLayout.Entry> entries = line.entries();
                for (int index = 0; index < entries.size(); index++) {
                    CoordinatesHudLayout.Entry entry = entries.get(index);
                    canvas.text(entry.text(), entry.x(), entry.y(), 0xFFFFFFFF, settings.textShadow);
                    if (index + 1 < entries.size()) {
                        canvas.text(", ", entry.x() + entry.width(), entry.y(),
                                0xFFFFFFFF, settings.textShadow);
                    }
                }
            }
        } finally {
            canvas.pop();
        }
    }

    private static void drawBorder(HudCanvas canvas, float width, float height, CoordinatesSettings settings) {
        float thickness = Float.isFinite(settings.borderThickness)
                ? Math.clamp(settings.borderThickness, 0.5f, 3.0f) : 0.5f;
        canvas.fill(0, 0, width, thickness, settings.borderColor);
        canvas.fill(0, height - thickness, width, thickness, settings.borderColor);
        canvas.fill(0, thickness, thickness, height - 2 * thickness, settings.borderColor);
        canvas.fill(width - thickness, thickness, thickness, height - 2 * thickness, settings.borderColor);
    }
}
