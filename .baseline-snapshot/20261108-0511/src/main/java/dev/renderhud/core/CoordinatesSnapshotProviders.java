package dev.renderhud.core;

import java.util.Objects;
import java.util.Optional;
import java.util.OptionalDouble;

/**
 * Optional, Minecraft-independent contracts for collecting one Coordinates
 * snapshot. Providers return only values they can prove; an absent provider
 * or an empty provider result remains absent in the resulting snapshot.
 */
public record CoordinatesSnapshotProviders(
        Optional<PositionProvider> position,
        Optional<DirectionProvider> direction,
        Optional<RenderCountsProvider> renderCounts,
        Optional<BiomeProvider> biome,
        Optional<WaypointProvider> waypoint,
        Optional<TeammateProvider> teammate) {

    public CoordinatesSnapshotProviders {
        Objects.requireNonNull(position, "position");
        Objects.requireNonNull(direction, "direction");
        Objects.requireNonNull(renderCounts, "renderCounts");
        Objects.requireNonNull(biome, "biome");
        Objects.requireNonNull(waypoint, "waypoint");
        Objects.requireNonNull(teammate, "teammate");
    }

    public static CoordinatesSnapshotProviders empty() {
        return new CoordinatesSnapshotProviders(Optional.empty(), Optional.empty(), Optional.empty(),
                Optional.empty(), Optional.empty(), Optional.empty());
    }

    /** Convenience factory that treats a null provider as unavailable. */
    public static CoordinatesSnapshotProviders of(PositionProvider position,
                                                   DirectionProvider direction,
                                                   RenderCountsProvider renderCounts,
                                                   BiomeProvider biome,
                                                   WaypointProvider waypoint,
                                                   TeammateProvider teammate) {
        return new CoordinatesSnapshotProviders(Optional.ofNullable(position),
                Optional.ofNullable(direction), Optional.ofNullable(renderCounts),
                Optional.ofNullable(biome), Optional.ofNullable(waypoint),
                Optional.ofNullable(teammate));
    }

    /** Collects each provider once and never supplies a fallback value. */
    public CoordinatesHudLayout.Snapshot snapshot() {
        Position capturedPosition = position.map(provider ->
                Objects.requireNonNull(provider.position(), "position provider result"))
                .orElseGet(Position::empty);
        OptionalDouble yaw = direction.map(provider ->
                Objects.requireNonNull(provider.yawDegrees(), "direction provider result"))
                .orElseGet(OptionalDouble::empty);
        Optional<CoordinatesHudLayout.Snapshot.RenderCounts> counts = renderCounts.map(provider ->
                Objects.requireNonNull(provider.renderCounts(), "render-count provider result"))
                .orElseGet(Optional::empty);
        Optional<String> biomeValue = text(biome, "biome provider result");
        Optional<String> waypointValue = text(waypoint, "waypoint provider result");
        Optional<String> teammateValue = text(teammate, "teammate provider result");
        return new CoordinatesHudLayout.Snapshot(finite(capturedPosition.x()),
                finite(capturedPosition.minimumY()), finite(capturedPosition.z()), counts,
                biomeValue, finite(yaw), waypointValue, teammateValue);
    }

    private static OptionalDouble finite(OptionalDouble value) {
        if (value.isEmpty() || Double.isFinite(value.getAsDouble())) return value;
        return OptionalDouble.empty();
    }

    private static <T> Optional<T> text(Optional<? extends TextProvider<T>> provider, String name) {
        if (provider.isEmpty()) return Optional.empty();
        return Objects.requireNonNull(provider.get().value(), name);
    }

    public record Position(OptionalDouble x, OptionalDouble minimumY, OptionalDouble z) {
        public Position {
            Objects.requireNonNull(x, "x");
            Objects.requireNonNull(minimumY, "minimumY");
            Objects.requireNonNull(z, "z");
        }

        public static Position empty() {
            return new Position(OptionalDouble.empty(), OptionalDouble.empty(), OptionalDouble.empty());
        }

        public static Position of(double x, double minimumY, double z) {
            return new Position(OptionalDouble.of(x), OptionalDouble.of(minimumY), OptionalDouble.of(z));
        }
    }

    @FunctionalInterface
    public interface PositionProvider {
        Position position();
    }

    @FunctionalInterface
    public interface DirectionProvider {
        OptionalDouble yawDegrees();
    }

    @FunctionalInterface
    public interface RenderCountsProvider {
        Optional<CoordinatesHudLayout.Snapshot.RenderCounts> renderCounts();
    }

    @FunctionalInterface
    public interface BiomeProvider extends TextProvider<String> {
        Optional<String> biome();

        @Override
        default Optional<String> value() {
            return biome();
        }
    }

    @FunctionalInterface
    public interface WaypointProvider extends TextProvider<String> {
        Optional<String> waypoint();

        @Override
        default Optional<String> value() {
            return waypoint();
        }
    }

    @FunctionalInterface
    public interface TeammateProvider extends TextProvider<String> {
        Optional<String> teammate();

        @Override
        default Optional<String> value() {
            return teammate();
        }
    }

    public interface TextProvider<T> {
        Optional<T> value();
    }
}
