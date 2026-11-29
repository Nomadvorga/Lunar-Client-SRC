package dev.renderhud.core;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.function.Supplier;

/** Explicit provider input for Direction HUD; all world values are optional. */
public record DirectionHudInput(OptionalDouble yawDegrees, boolean tabVisible,
                                Optional<ViewPosition> viewPosition, List<Marker> markers) {
    public DirectionHudInput {
        Objects.requireNonNull(yawDegrees, "yawDegrees");
        Objects.requireNonNull(viewPosition, "viewPosition");
        Objects.requireNonNull(markers, "markers");
        markers = List.copyOf(markers);
        if (yawDegrees.isPresent() && !Double.isFinite(yawDegrees.getAsDouble())) {
            throw new IllegalArgumentException("yawDegrees must be finite");
        }
    }

    public static DirectionHudInput empty() {
        return new DirectionHudInput(OptionalDouble.empty(), false, Optional.empty(), List.of());
    }

    public record ViewPosition(double x, double z) {
        public ViewPosition {
            finite(x, "x");
            finite(z, "z");
        }
    }

    public record TargetPosition(double x, double z) {
        public TargetPosition {
            finite(x, "x");
            finite(z, "z");
        }
    }

    public record Marker(MarkerType type, String label, Optional<String> value,
                         OptionalDouble yawDegrees, Optional<TargetPosition> target) {
        public Marker {
            Objects.requireNonNull(type, "type");
            Objects.requireNonNull(label, "label");
            Objects.requireNonNull(value, "value");
            Objects.requireNonNull(yawDegrees, "yawDegrees");
            Objects.requireNonNull(target, "target");
            if (label.isBlank()) throw new IllegalArgumentException("marker label must not be blank");
            if (yawDegrees.isPresent() && !Double.isFinite(yawDegrees.getAsDouble())) {
                throw new IllegalArgumentException("marker yaw must be finite");
            }
        }

        public static Marker directional(MarkerType type, String label, double yawDegrees) {
            return new Marker(type, label, Optional.empty(), OptionalDouble.of(yawDegrees), Optional.empty());
        }

        public static Marker compass(MarkerType type, String label, TargetPosition target) {
            return new Marker(type, label, Optional.empty(), OptionalDouble.empty(), Optional.of(target));
        }
    }

    public enum MarkerType {
        TEAMMATE,
        WAYPOINT,
        EXTERNAL
    }

    /** Adapter-owned supplier wrapper; missing values remain in the input optionals. */
    public record Provider(Supplier<DirectionHudInput> source) {
        public Provider {
            Objects.requireNonNull(source, "source");
        }

        public DirectionHudInput snapshot() {
            return Objects.requireNonNull(source.get(), "provider snapshot");
        }
    }

    private static void finite(double value, String name) {
        if (!Double.isFinite(value)) throw new IllegalArgumentException(name + " must be finite");
    }
}
