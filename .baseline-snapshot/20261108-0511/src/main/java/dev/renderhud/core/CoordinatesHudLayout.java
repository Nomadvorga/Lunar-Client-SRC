package dev.renderhud.core;

import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Set;
import java.util.function.ToDoubleFunction;

/**
 * Minecraft-independent text and bounds model for the Coordinates HUD.
 *
 * <p>The model consumes an explicit {@link Snapshot}; it never queries a
 * Minecraft object and never supplies values for an unavailable provider. X
 * and Z are the player's positions, Y is the bounding-box minimum Y, and C is
 * {@code unculled/max} render counts because those are the values used by the
 * decompiled renderer. Biome is optional because its provider/translation is
 * outside this core contract. Direction is derived only when the adapter
 * supplies the source yaw.</p>
 *
 * <p>Source-proven layout constants retained here are the five-unit content
 * inset/bounds extension, the three-unit horizontal background text offset,
 * five-unit vertical starting baseline, two-unit row spacing, and the final
 * two/eight-unit background/no-background bottom spacing. The renderer's
 * marker/waypoint annotations, localization and exact font implementation are
 * intentionally left to adapters.</p>
 */
public final class CoordinatesHudLayout {
    public static final float CONTENT_PADDING = 5.0f;
    public static final float HORIZONTAL_BACKGROUND_OFFSET = 3.0f;
    public static final float VERTICAL_START = 5.0f;
    public static final float ROW_SPACING = 2.0f;
    public static final float BACKGROUND_END_SPACING = 2.0f;
    public static final float NO_BACKGROUND_END_SPACING = 8.0f;

    private static final List<Row> SOURCE_ORDER = List.of(Row.X, Row.Y, Row.Z, Row.C,
            Row.BIOME, Row.DIRECTION, Row.WAYPOINT, Row.TEAMMATE);

    private CoordinatesHudLayout() {
    }

    /** The two modes present in the source renderer; its source default is vertical. */
    public enum Orientation {
        HORIZONTAL,
        VERTICAL
    }

    /** Source child rows in their registered/rendered order. */
    public enum Row {
        X,
        Y,
        Z,
        C,
        BIOME,
        DIRECTION,
        WAYPOINT,
        TEAMMATE
    }

    /**
     * Explicit child visibility and the caller-supplied localized biome label.
     * A missing biome label is intentional: the source localization value is
     * not proven by the renderer trace, so a BIOME row is omitted without it.
     */
    public record Rows(Set<Row> enabled, Optional<String> biomeLabel) {
        public Rows {
            Objects.requireNonNull(enabled, "enabled");
            Objects.requireNonNull(biomeLabel, "biomeLabel");
            EnumSet<Row> copy = EnumSet.noneOf(Row.class);
            copy.addAll(enabled);
            enabled = Set.copyOf(copy);
        }

        public Rows(Set<Row> enabled) {
            this(enabled, Optional.empty());
        }

        public static Rows of(Row... rows) {
            return new Rows(Set.of(rows));
        }

        public static Rows withBiomeLabel(String label, Row... rows) {
            return new Rows(Set.of(rows), Optional.of(label));
        }

        public static Rows all() {
            return new Rows(EnumSet.allOf(Row.class));
        }

        public boolean enabled(Row row) {
            return enabled.contains(row);
        }
    }

    /**
     * Values captured by a platform adapter. Every field is optional so a
     * missing Minecraft/provider integration stays visibly unavailable rather
     * than being replaced by a fabricated biome, chunk or count.
     *
     * @param y the entity bounding-box minimum Y, not the player's eye Y
     * @param yawDegrees the render-view/player yaw selected by the adapter
     */
    public record Snapshot(OptionalDouble x, OptionalDouble y, OptionalDouble z,
                           Optional<RenderCounts> renderCounts,
                           Optional<String> biome,
                           OptionalDouble yawDegrees,
                           Optional<String> waypoint,
                           Optional<String> teammate) {
        public Snapshot {
            Objects.requireNonNull(x, "x");
            Objects.requireNonNull(y, "y");
            Objects.requireNonNull(z, "z");
            Objects.requireNonNull(renderCounts, "renderCounts");
            Objects.requireNonNull(biome, "biome");
            Objects.requireNonNull(yawDegrees, "yawDegrees");
            Objects.requireNonNull(waypoint, "waypoint");
            Objects.requireNonNull(teammate, "teammate");
        }

        public Snapshot(OptionalDouble x, OptionalDouble y, OptionalDouble z,
                        Optional<RenderCounts> renderCounts,
                        Optional<String> biome,
                        OptionalDouble yawDegrees) {
            this(x, y, z, renderCounts, biome, yawDegrees, Optional.empty(), Optional.empty());
        }

        public static Snapshot empty() {
            return new Snapshot(OptionalDouble.empty(), OptionalDouble.empty(), OptionalDouble.empty(),
                    Optional.empty(), Optional.empty(), OptionalDouble.empty(),
                    Optional.empty(), Optional.empty());
        }

        public static Snapshot of(double x, double minimumY, double z,
                                  int unculled, int maximum, double yawDegrees) {
            return new Snapshot(OptionalDouble.of(x), OptionalDouble.of(minimumY), OptionalDouble.of(z),
                    Optional.of(new RenderCounts(unculled, maximum)), Optional.empty(),
                    OptionalDouble.of(yawDegrees), Optional.empty(), Optional.empty());
        }

        public record RenderCounts(int unculled, int maximum) {
        }
    }

    /** Font-dependent measurements supplied by the eventual Minecraft adapter. */
    public record TextMetrics(ToDoubleFunction<String> textWidth, float fontHeight) {
        public TextMetrics {
            Objects.requireNonNull(textWidth, "textWidth");
            if (!Float.isFinite(fontHeight) || fontHeight < 0.0f) {
                throw new IllegalArgumentException("fontHeight must be finite and non-negative");
            }
        }

        public float width(String text) {
            double width = textWidth.applyAsDouble(text);
            if (!Double.isFinite(width) || width < 0.0) {
                throw new IllegalArgumentException("textWidth must return finite non-negative values");
            }
            return (float) width;
        }
    }

    /** One measured source row, with its local baseline position. */
    public record Entry(Row row, String text, float x, float y, float width) {
    }

    /** A packed line; vertical mode has one line per entry. */
    public record Line(List<Entry> entries, float y, float width) {
        public Line {
            entries = List.copyOf(entries);
        }
    }

    /** Packed content and source-derived widget bounds, all in unscaled local units. */
    public record Layout(Orientation orientation, List<Line> lines, float width, float height) {
        public Layout {
            Objects.requireNonNull(orientation, "orientation");
            lines = List.copyOf(lines);
        }
    }

    /** Uses the source renderer's default vertical mode. */
    public static Layout measure(Snapshot snapshot, CoordinatesSettings settings,
                                 Rows rows, TextMetrics metrics) {
        return measure(snapshot, settings, rows, Orientation.VERTICAL, metrics);
    }

    /**
     * Packs available rows without changing any input. Horizontal mode emits
     * X/Y/Z/C and direction in one line separated by the source ", " string;
     * the traced renderer emits the optional biome row only in vertical mode.
     */
    public static Layout measure(Snapshot snapshot, CoordinatesSettings settings,
                                 Rows rows, Orientation orientation, TextMetrics metrics) {
        Objects.requireNonNull(snapshot, "snapshot");
        Objects.requireNonNull(settings, "settings");
        Objects.requireNonNull(rows, "rows");
        Objects.requireNonNull(orientation, "orientation");
        Objects.requireNonNull(metrics, "metrics");

        List<UnpositionedEntry> available = availableRows(snapshot, settings, rows, orientation);
        if (available.isEmpty()) {
            return new Layout(orientation, List.of(), 0.0f, 0.0f);
        }
        return orientation == Orientation.HORIZONTAL
                ? horizontal(available, settings, metrics)
                : vertical(available, settings, metrics);
    }

    private static List<UnpositionedEntry> availableRows(Snapshot snapshot,
                                                          CoordinatesSettings settings,
                                                          Rows rows,
                                                          Orientation orientation) {
        return SOURCE_ORDER.stream()
                .filter(rows::enabled)
                .filter(row -> orientation != Orientation.HORIZONTAL || row != Row.BIOME)
                .map(row -> row(snapshot, settings, rows, row))
                .flatMap(Optional::stream)
                .toList();
    }

    private static Optional<UnpositionedEntry> row(Snapshot snapshot,
                                                   CoordinatesSettings settings,
                                                   Rows rows,
                                                   Row row) {
        return switch (row) {
            case X -> snapshot.x().isPresent()
                    ? Optional.of(new UnpositionedEntry(row, "X: "
                    + CoordinatesFormatter.coordinate(snapshot.x().getAsDouble(), settings.decimalCoordinates)))
                    : Optional.empty();
            case Y -> snapshot.y().isPresent()
                    ? Optional.of(new UnpositionedEntry(row, "Y: "
                    + CoordinatesFormatter.coordinate(snapshot.y().getAsDouble(), settings.decimalCoordinates)))
                    : Optional.empty();
            case Z -> snapshot.z().isPresent()
                    ? Optional.of(new UnpositionedEntry(row, "Z: "
                    + CoordinatesFormatter.coordinate(snapshot.z().getAsDouble(), settings.decimalCoordinates)))
                    : Optional.empty();
            case C -> snapshot.renderCounts().map(counts ->
                    new UnpositionedEntry(row, "C: " + CoordinatesFormatter.renderCounts(counts)));
            case BIOME -> snapshot.biome().filter(value -> !value.isBlank()).flatMap(value -> rows.biomeLabel()
                    .map(label -> new UnpositionedEntry(row, label + ": " + value)));
            case DIRECTION -> snapshot.yawDegrees().isPresent()
                    ? Optional.of(new UnpositionedEntry(row,
                    CoordinatesFormatter.direction(snapshot.yawDegrees().getAsDouble())))
                    : Optional.empty();
            case WAYPOINT -> snapshot.waypoint()
                    .filter(value -> !value.isBlank())
                    .map(value -> new UnpositionedEntry(row, value));
            case TEAMMATE -> snapshot.teammate()
                    .filter(value -> !value.isBlank())
                    .map(value -> new UnpositionedEntry(row, value));
        };
    }

    private static Layout horizontal(List<UnpositionedEntry> sourceRows,
                                     CoordinatesSettings settings, TextMetrics metrics) {
        float x = CONTENT_PADDING;
        float y = settings.background ? HORIZONTAL_BACKGROUND_OFFSET : 0.0f;
        List<Entry> entries = new java.util.ArrayList<>(sourceRows.size());
        float separatorWidth = metrics.width(", ");
        for (int i = 0; i < sourceRows.size(); i++) {
            UnpositionedEntry sourceRow = sourceRows.get(i);
            float width = metrics.width(sourceRow.text());
            entries.add(new Entry(sourceRow.row(), sourceRow.text(), x, y, width));
            x += width;
            if (i + 1 < sourceRows.size()) {
                x += separatorWidth;
            }
        }
        float contentWidth = x - CONTENT_PADDING;
        float height = metrics.fontHeight()
                + (settings.background ? BACKGROUND_END_SPACING : NO_BACKGROUND_END_SPACING);
        return new Layout(Orientation.HORIZONTAL,
                List.of(new Line(entries, y, contentWidth)),
                x, height);
    }

    private static Layout vertical(List<UnpositionedEntry> sourceRows,
                                   CoordinatesSettings settings, TextMetrics metrics) {
        float y = VERTICAL_START;
        float maxWidth = 0.0f;
        List<Line> lines = new java.util.ArrayList<>(sourceRows.size());
        for (UnpositionedEntry sourceRow : sourceRows) {
            float width = metrics.width(sourceRow.text());
            Entry entry = new Entry(sourceRow.row(), sourceRow.text(), CONTENT_PADDING, y, width);
            lines.add(new Line(List.of(entry), y, width));
            maxWidth = Math.max(maxWidth, width);
            y += metrics.fontHeight() + ROW_SPACING;
        }
        float height = y + (settings.background ? BACKGROUND_END_SPACING : NO_BACKGROUND_END_SPACING);
        return new Layout(Orientation.VERTICAL, lines, maxWidth + CONTENT_PADDING, height);
    }

    private record UnpositionedEntry(Row row, String text) {
    }
}
