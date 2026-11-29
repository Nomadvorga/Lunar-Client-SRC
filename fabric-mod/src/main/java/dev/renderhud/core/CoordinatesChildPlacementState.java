package dev.renderhud.core;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;

/**
 * Immutable placement deltas for the Coordinates aggregate and its children.
 *
 * <p>The aggregate offset is the existing Coordinates HUD origin, relative to
 * its aggregate anchor (source default TOP_LEFT). Child offsets are additive
 * deltas and intentionally default to zero; no child position is guessed from
 * a provider or from a font measurement. When individual movement is enabled,
 * a child is therefore rendered at the aggregate offset plus its own
 * explicitly stored delta.</p>
 */
public final class CoordinatesChildPlacementState {
    public static final HudAnchor DEFAULT_AGGREGATE_ANCHOR = HudAnchor.TOP_LEFT;
    public static final HudPlacement.Offsets DEFAULT_AGGREGATE_OFFSET =
            new HudPlacement.Offsets(10.0f, 24.0f);
    public static final HudPlacement.Offsets DEFAULT_CHILD_OFFSET =
            new HudPlacement.Offsets(0.0f, 0.0f);

    private final HudAnchor aggregateAnchor;
    private final HudPlacement.Offsets aggregateOffset;
    private final Map<CoordinatesHudLayout.Row, HudPlacement.Offsets> childOffsets;

    public CoordinatesChildPlacementState(HudPlacement.Offsets aggregateOffset,
                                           Map<CoordinatesHudLayout.Row, HudPlacement.Offsets> childOffsets) {
        this(DEFAULT_AGGREGATE_ANCHOR, aggregateOffset, childOffsets);
    }

    public CoordinatesChildPlacementState(HudAnchor aggregateAnchor, HudPlacement.Offsets aggregateOffset,
                                           Map<CoordinatesHudLayout.Row, HudPlacement.Offsets> childOffsets) {
        this.aggregateAnchor = Objects.requireNonNull(aggregateAnchor, "aggregateAnchor");
        this.aggregateOffset = Objects.requireNonNull(aggregateOffset, "aggregateOffset");
        Objects.requireNonNull(childOffsets, "childOffsets");
        EnumMap<CoordinatesHudLayout.Row, HudPlacement.Offsets> copy =
                new EnumMap<>(CoordinatesHudLayout.Row.class);
        childOffsets.forEach((row, offset) -> copy.put(
                Objects.requireNonNull(row, "childOffsets row"),
                Objects.requireNonNull(offset, "childOffsets offset")));
        this.childOffsets = Map.copyOf(copy);
    }

    public static CoordinatesChildPlacementState defaults() {
        return new CoordinatesChildPlacementState(DEFAULT_AGGREGATE_ANCHOR, DEFAULT_AGGREGATE_OFFSET, Map.of());
    }

    public HudAnchor aggregateAnchor() {
        return aggregateAnchor;
    }

    public HudPlacement.Offsets aggregateOffset() {
        return aggregateOffset;
    }

    /** Returns only explicitly stored child deltas; omitted children use zero. */
    public Map<CoordinatesHudLayout.Row, HudPlacement.Offsets> childOffsets() {
        return childOffsets;
    }

    public HudPlacement.Offsets childOffset(CoordinatesHudLayout.Row row) {
        return childOffsets.getOrDefault(Objects.requireNonNull(row, "row"), DEFAULT_CHILD_OFFSET);
    }

    /**
     * Resolves the offset used by a render child without changing this state.
     * Aggregate mode ignores child deltas; individual mode adds them.
     */
    public HudPlacement.Offsets effectiveOffset(CoordinatesHudLayout.Row row, boolean individual) {
        Objects.requireNonNull(row, "row");
        if (!individual) return aggregateOffset;
        HudPlacement.Offsets child = childOffset(row);
        return new HudPlacement.Offsets(
                aggregateOffset.x() + child.x(), aggregateOffset.y() + child.y());
    }

    public CoordinatesChildPlacementState withAggregateOffset(HudPlacement.Offsets offset) {
        return new CoordinatesChildPlacementState(aggregateAnchor, offset, childOffsets);
    }

    public CoordinatesChildPlacementState withAggregate(HudAnchor anchor, HudPlacement.Offsets offset) {
        return new CoordinatesChildPlacementState(anchor, offset, childOffsets);
    }

    /** Stores a non-default delta, or removes the entry when reset to zero. */
    public CoordinatesChildPlacementState withChildOffset(CoordinatesHudLayout.Row row,
                                                           HudPlacement.Offsets offset) {
        Objects.requireNonNull(row, "row");
        Objects.requireNonNull(offset, "offset");
        EnumMap<CoordinatesHudLayout.Row, HudPlacement.Offsets> next =
                new EnumMap<>(CoordinatesHudLayout.Row.class);
        next.putAll(childOffsets);
        if (offset.equals(DEFAULT_CHILD_OFFSET)) next.remove(row);
        else next.put(row, offset);
        return new CoordinatesChildPlacementState(aggregateAnchor, aggregateOffset, next);
    }

    public CoordinatesChildPlacementState resetAggregate() {
        return withAggregate(DEFAULT_AGGREGATE_ANCHOR, DEFAULT_AGGREGATE_OFFSET);
    }

    public CoordinatesChildPlacementState resetChild(CoordinatesHudLayout.Row row) {
        Objects.requireNonNull(row, "row");
        if (!childOffsets.containsKey(row)) return this;
        EnumMap<CoordinatesHudLayout.Row, HudPlacement.Offsets> next =
                new EnumMap<>(CoordinatesHudLayout.Row.class);
        next.putAll(childOffsets);
        next.remove(row);
        return new CoordinatesChildPlacementState(aggregateAnchor, aggregateOffset, next);
    }

    public CoordinatesChildPlacementState reset() {
        return defaults();
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof CoordinatesChildPlacementState that)) return false;
        return aggregateAnchor == that.aggregateAnchor
                && aggregateOffset.equals(that.aggregateOffset)
                && childOffsets.equals(that.childOffsets);
    }

    @Override
    public int hashCode() {
        return Objects.hash(aggregateAnchor, aggregateOffset, childOffsets);
    }

    @Override
    public String toString() {
        return "CoordinatesChildPlacementState[aggregateAnchor=" + aggregateAnchor
                + ", aggregateOffset=" + aggregateOffset + ", childOffsets=" + childOffsets + "]";
    }
}
