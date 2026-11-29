package dev.renderhud.core;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CoordinatesRuntimeSliceTest {
    private static final CoordinatesHudLayout.TextMetrics MONOSPACE =
            new CoordinatesHudLayout.TextMetrics(String::length, 9.0f);

    @Test
    void missingProvidersAreOmittedInsteadOfBecomingFabricatedRows() {
        CoordinatesSnapshotProviders providers = CoordinatesSnapshotProviders.of(
                () -> new CoordinatesSnapshotProviders.Position(
                        OptionalDouble.of(12.0), OptionalDouble.empty(), OptionalDouble.of(-3.0)),
                null, null, null, null, null);

        CoordinatesHudRenderData data = new CoordinatesHudRenderDataBuilder().build(
                providers, new CoordinatesSettings(), CoordinatesHudLayout.Rows.all(),
                CoordinatesHudLayout.Orientation.VERTICAL, MONOSPACE);

        assertEquals(List.of(CoordinatesHudLayout.Row.X, CoordinatesHudLayout.Row.Z),
                data.children().stream().map(CoordinatesHudRenderData.Child::row).toList());
        assertEquals(List.of("X: 12", "Z: -3"),
                data.children().stream().map(CoordinatesHudRenderData.Child::text).toList());
        assertFalse(data.children().stream().anyMatch(child ->
                child.row() == CoordinatesHudLayout.Row.C
                        || child.row() == CoordinatesHudLayout.Row.BIOME
                        || child.row() == CoordinatesHudLayout.Row.WAYPOINT
                        || child.row() == CoordinatesHudLayout.Row.TEAMMATE));
    }

    @Test
    void optionalBranchesUseOnlyProviderTextAndHaveStableSourceOrder() {
        CoordinatesSnapshotProviders providers = CoordinatesSnapshotProviders.of(
                () -> CoordinatesSnapshotProviders.Position.of(1.0, 2.0, 3.0),
                () -> OptionalDouble.of(0.0),
                () -> Optional.of(new CoordinatesHudLayout.Snapshot.RenderCounts(7, 42)),
                () -> Optional.of("Plains"),
                () -> Optional.of("Waypoint supplied by adapter"),
                () -> Optional.of("Teammate supplied by adapter"));
        CoordinatesHudLayout.Rows rows = CoordinatesHudLayout.Rows.withBiomeLabel(
                "Biome", CoordinatesHudLayout.Row.values());
        CoordinatesHudRenderDataBuilder builder = new CoordinatesHudRenderDataBuilder();

        CoordinatesHudRenderData first = builder.build(providers, new CoordinatesSettings(), rows,
                CoordinatesHudLayout.Orientation.VERTICAL, MONOSPACE);
        CoordinatesHudRenderData second = builder.build(providers, new CoordinatesSettings(), rows,
                CoordinatesHudLayout.Orientation.VERTICAL, MONOSPACE);

        assertEquals(List.of(CoordinatesHudLayout.Row.X, CoordinatesHudLayout.Row.Y,
                        CoordinatesHudLayout.Row.Z, CoordinatesHudLayout.Row.C,
                        CoordinatesHudLayout.Row.BIOME, CoordinatesHudLayout.Row.DIRECTION,
                        CoordinatesHudLayout.Row.WAYPOINT, CoordinatesHudLayout.Row.TEAMMATE),
                first.children().stream().map(CoordinatesHudRenderData.Child::row).toList());
        assertEquals(List.of("X: 1", "Y: 2", "Z: 3", "C: 7/42", "Biome: Plains", "S",
                        "Waypoint supplied by adapter", "Teammate supplied by adapter"),
                first.children().stream().map(CoordinatesHudRenderData.Child::text).toList());
        assertEquals(first, second);
    }

    @Test
    void aggregateAndIndividualPlacementArePureAndUseZeroChildDefaults() {
        CoordinatesChildPlacementState defaults = CoordinatesChildPlacementState.defaults();
        CoordinatesChildPlacementState moved = defaults.withChildOffset(
                CoordinatesHudLayout.Row.X, new HudPlacement.Offsets(7.0f, -2.0f));
        CoordinatesSettings settings = new CoordinatesSettings();
        CoordinatesHudLayout.Rows rows = CoordinatesHudLayout.Rows.of(CoordinatesHudLayout.Row.X);
        CoordinatesHudRenderDataBuilder builder = new CoordinatesHudRenderDataBuilder();
        CoordinatesSnapshotProviders providers = CoordinatesSnapshotProviders.of(
                () -> CoordinatesSnapshotProviders.Position.of(1.0, 2.0, 3.0),
                null, null, null, null, null);

        CoordinatesHudRenderData aggregate = builder.build(providers, settings, rows,
                CoordinatesHudLayout.Orientation.VERTICAL, MONOSPACE, moved);
        settings.moveChildrenIndividually = true;
        CoordinatesHudRenderData individual = builder.build(providers, settings, rows,
                CoordinatesHudLayout.Orientation.VERTICAL, MONOSPACE, moved);

        assertEquals(new HudPlacement.Offsets(10.0f, 24.0f), aggregate.children().get(0).offset());
        assertEquals(new HudPlacement.Offsets(17.0f, 22.0f), individual.children().get(0).offset());
        assertEquals(CoordinatesChildPlacementState.DEFAULT_CHILD_OFFSET, defaults.childOffset(
                CoordinatesHudLayout.Row.X));
        assertEquals(CoordinatesChildPlacementState.DEFAULT_AGGREGATE_OFFSET, defaults.aggregateOffset());
        assertNotSame(defaults, moved);
    }

    @Test
    void stateModelResetsMigratesAndRoundTripsWithoutTouchingCoordinatesConfigStore() {
        CoordinatesChildPlacementState placement = CoordinatesChildPlacementState.defaults()
                .withAggregateOffset(new HudPlacement.Offsets(-4.5f, 8.25f))
                .withChildOffset(CoordinatesHudLayout.Row.DIRECTION,
                        new HudPlacement.Offsets(3.0f, 6.0f));
        CoordinatesStateConfig configured = CoordinatesStateConfig.defaults().withPlacement(placement);

        CoordinatesStateConfig loaded = CoordinatesStateConfig.load(configured.save());

        assertEquals(CoordinatesStateConfig.CURRENT_VERSION, loaded.version());
        assertEquals(placement, loaded.placement());
        assertEquals(CoordinatesStateConfig.defaults(), configured.reset());
        assertEquals(CoordinatesChildPlacementState.DEFAULT_AGGREGATE_OFFSET,
                CoordinatesStateConfig.load("{\"version\":0}").placement().aggregateOffset());
        assertEquals(new HudPlacement.Offsets(11.0f, 12.0f), CoordinatesStateConfig.load(
                "{\"version\":0,\"aggregate\":{\"x\":11,\"y\":12},\"unknown\":true}")
                .placement().aggregateOffset());
        assertThrows(IllegalArgumentException.class, () -> CoordinatesStateConfig.load(
                "{\"version\":99}"));
    }
}
