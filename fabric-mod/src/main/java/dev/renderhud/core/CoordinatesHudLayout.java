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

    /**
     * Packed content and source-derived widget bounds, all in unscaled local units.
     * {@code annotations} are the aggregate-only strings: direction +/- markers,
     * horizontal separators and the no-background parentheses.
     */
    public record Layout(Orientation orientation, List<Line> lines, List<Annotation> annotations,
                         float width, float height) {
        public Layout {
            Objects.requireNonNull(orientation, "orientation");
            lines = List.copyOf(lines);
            annotations = List.copyOf(annotations);
        }

        public Layout(Orientation orientation, List<Line> lines, float width, float height) {
            this(orientation, lines, List.of(), width, height);
        }
    }

    public record Annotation(String text, float x, float y) {
        public Annotation {
            Objects.requireNonNull(text, "text");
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
        Optional<String> direction = snapshot.yawDegrees().isPresent()
                ? Optional.of(CoordinatesFormatter.direction(snapshot.yawDegrees().getAsDouble()))
                : Optional.empty();
        return orientation == Orientation.HORIZONTAL
                ? horizontal(available, direction, settings, metrics)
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

    /**
     * Source horizontal branch: one baseline (3 with background, else 0), "(" and ")"
     * around the coordinates without background, " (+)"/" (-)" after X and Z from the
     * cardinal direction, ", " separators and a space-prefixed direction.
     */
    private static Layout horizontal(List<UnpositionedEntry> sourceRows, Optional<String> direction,
                                     CoordinatesSettings settings, TextMetrics metrics) {
        java.util.Map<Row, String> texts = new java.util.EnumMap<>(Row.class);
        for (UnpositionedEntry row : sourceRows) texts.put(row.row(), row.text());
        boolean x = texts.containsKey(Row.X);
        boolean y = texts.containsKey(Row.Y);
        boolean z = texts.containsKey(Row.Z);
        boolean c = texts.containsKey(Row.C);
        boolean coordinates = x || y || z || c;
        String cardinal = direction.orElse("");

        float baseline = settings.background ? HORIZONTAL_BACKGROUND_OFFSET : 0.0f;
        float cursor = CONTENT_PADDING;
        List<Entry> entries = new java.util.ArrayList<>();
        List<Annotation> annotations = new java.util.ArrayList<>();
        if (!settings.background && coordinates) cursor = annotate(annotations, "(", cursor, baseline, metrics);
        if (x) {
            cursor = place(entries, Row.X, texts.get(Row.X), cursor, baseline, metrics);
            if (cardinal.contains("W") || cardinal.contains("E")) {
                cursor = annotate(annotations, cardinal.contains("W") ? " (-)" : " (+)", cursor, baseline, metrics);
            }
            if (y || z || c) cursor = annotate(annotations, ", ", cursor, baseline, metrics);
        }
        if (y) {
            cursor = place(entries, Row.Y, texts.get(Row.Y), cursor, baseline, metrics);
            if (z || c) cursor = annotate(annotations, ", ", cursor, baseline, metrics);
        }
        if (z) {
            cursor = place(entries, Row.Z, texts.get(Row.Z), cursor, baseline, metrics);
            if (cardinal.contains("N") || cardinal.contains("S")) {
                cursor = annotate(annotations, cardinal.contains("N") ? " (-)" : " (+)", cursor, baseline, metrics);
            }
            if (c) cursor = annotate(annotations, ", ", cursor, baseline, metrics);
        }
        if (c) cursor = place(entries, Row.C, texts.get(Row.C), cursor, baseline, metrics);
        float height = 0.0f;
        if (!settings.background) {
            if (coordinates) cursor = annotate(annotations, ")", cursor, baseline, metrics);
        } else {
            height += 4.0f;
        }
        if (texts.containsKey(Row.DIRECTION)) {
            if (coordinates) cursor += metrics.width(" ");
            cursor = place(entries, Row.DIRECTION, texts.get(Row.DIRECTION), cursor, baseline, metrics);
        }
        height += metrics.fontHeight();
        return new Layout(Orientation.HORIZONTAL,
                List.of(new Line(entries, baseline, cursor - CONTENT_PADDING)), annotations,
                cursor + CONTENT_PADDING, height);
    }

    /**
     * Source vertical branch: rows at x 5 from baseline 5 stepping fontHeight + 2. With any row
     * shown the direction takes a 20-unit column on the Y row (or between X and Z), centred
     * in 12 units, and X/Z get a right-aligned +/- marker.
     */
    private static Layout vertical(List<UnpositionedEntry> sourceRows,
                                   CoordinatesSettings settings, TextMetrics metrics) {
        float y = VERTICAL_START;
        float maxX = 0.0f;
        List<Line> lines = new java.util.ArrayList<>(sourceRows.size());
        java.util.Map<Row, Float> baselines = new java.util.EnumMap<>(Row.class);
        String cardinal = null;
        for (UnpositionedEntry sourceRow : sourceRows) {
            if (sourceRow.row() == Row.DIRECTION) {
                cardinal = sourceRow.text();
                continue;
            }
            float width = metrics.width(sourceRow.text());
            Entry entry = new Entry(sourceRow.row(), sourceRow.text(), CONTENT_PADDING, y, width);
            lines.add(new Line(List.of(entry), y, width));
            baselines.put(sourceRow.row(), y);
            maxX = Math.max(maxX, CONTENT_PADDING + width);
            y += metrics.fontHeight() + ROW_SPACING;
        }

        List<Annotation> annotations = new java.util.ArrayList<>();
        if (cardinal != null) {
            boolean any = !baselines.isEmpty();
            boolean markers = true;
            float directionWidth = metrics.width(cardinal);
            if (any) {
                maxX += 20.0f;
            } else {
                maxX = directionWidth;
                y = metrics.fontHeight() + 3.0f;
            }
            float column = 12.0f;
            float directionX = maxX - column + 3.0f;
            float centring = any ? column - directionWidth : 0.0f;
            float directionY;
            Float xRow = baselines.get(Row.X);
            Float zRow = baselines.get(Row.Z);
            if (baselines.containsKey(Row.Y)) {
                directionY = baselines.get(Row.Y);
            } else if (xRow != null || zRow != null) {
                if (xRow != null && zRow != null) {
                    directionY = xRow + (zRow - xRow) / 2.0f;
                    directionX -= 9.0f;
                } else {
                    directionY = xRow != null ? xRow : zRow;
                    markers = false;
                }
            } else if (baselines.containsKey(Row.C)) {
                directionY = baselines.get(Row.C);
            } else if (baselines.containsKey(Row.BIOME)) {
                directionY = baselines.get(Row.BIOME);
            } else {
                directionY = 3.0f;
                directionX = 3.0f;
                markers = false;
            }
            float drawX = directionX + centring / 2.0f;
            Entry entry = new Entry(Row.DIRECTION, cardinal, drawX, directionY, directionWidth);
            lines.add(new Line(List.of(entry), directionY, directionWidth));
            if (markers) {
                float markerX = maxX - metrics.width("-");
                if (xRow != null && (cardinal.contains("W") || cardinal.contains("E"))) {
                    annotations.add(new Annotation(cardinal.contains("W") ? "-" : "+", markerX, xRow));
                }
                if (zRow != null && (cardinal.contains("N") || cardinal.contains("S"))) {
                    annotations.add(new Annotation(cardinal.contains("N") ? "-" : "+", markerX, zRow));
                }
            }
        }
        if (maxX == 0.0f) return new Layout(Orientation.VERTICAL, List.of(), 0.0f, 0.0f);
        y += settings.background ? BACKGROUND_END_SPACING : NO_BACKGROUND_END_SPACING;
        return new Layout(Orientation.VERTICAL, lines, annotations, maxX + CONTENT_PADDING, y);
    }

    private static float place(List<Entry> entries, Row row, String text, float x, float y,
                               TextMetrics metrics) {
        float width = metrics.width(text);
        entries.add(new Entry(row, text, x, y, width));
        return x + width;
    }

    private static float annotate(List<Annotation> annotations, String text, float x, float y,
                                  TextMetrics metrics) {
        annotations.add(new Annotation(text, x, y));
        return x + metrics.width(text);
    }

    private record UnpositionedEntry(Row row, String text) {
    }
}
