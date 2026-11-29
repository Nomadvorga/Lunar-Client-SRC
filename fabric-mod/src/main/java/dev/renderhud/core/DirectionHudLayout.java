package dev.renderhud.core;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/** Recovered style dimensions and marker geometry for Direction HUD. */
public final class DirectionHudLayout {
    private static final String[] SIMPLE_LABELS = {"S", "SW", "W", "NW", "N", "NE", "E", "SE"};
    private static final double TWO_PI = Math.PI * 2.0;

    private DirectionHudLayout() {
    }

    public enum Style {
        NORMAL("normal"),
        LEGACY("legacy"),
        SIMPLE("simple"),
        COMPASS("realCompass");

        private final String id;

        Style(String id) {
            this.id = id;
        }

        public String id() {
            return id;
        }

        public static Style fromId(String id) {
            for (Style value : values()) {
                if (value.id.equals(id) || value.name().equals(id)) return value;
            }
            return null;
        }
    }

    public enum MarkerSide {
        ABOVE,
        BELOW
    }

    public record Dimensions(float width, float height) {
        public Dimensions {
            if (!Float.isFinite(width) || width < 0.0f || !Float.isFinite(height) || height < 0.0f) {
                throw new IllegalArgumentException("dimensions must be finite and non-negative");
            }
        }
    }

    public record Heading(String label, double normalizedYaw, int simpleIndex) {
        public Heading {
            Objects.requireNonNull(label, "label");
            if (!Double.isFinite(normalizedYaw)) throw new IllegalArgumentException("normalizedYaw must be finite");
            if (simpleIndex < 0 || simpleIndex >= SIMPLE_LABELS.length) {
                throw new IllegalArgumentException("simpleIndex out of bounds");
            }
        }
    }

    public record Marker(String label, Optional<String> value, DirectionHudInput.MarkerType type,
                         float x, float y, MarkerSide side) {
        public Marker {
            Objects.requireNonNull(label, "label");
            Objects.requireNonNull(value, "value");
            Objects.requireNonNull(type, "type");
            Objects.requireNonNull(side, "side");
            if (!Float.isFinite(x) || !Float.isFinite(y)) throw new IllegalArgumentException("marker coordinates must be finite");
        }
    }

    public record Layout(Style style, Dimensions dimensions, Optional<Heading> heading,
                         List<Marker> markers) {
        public Layout {
            Objects.requireNonNull(style, "style");
            Objects.requireNonNull(dimensions, "dimensions");
            Objects.requireNonNull(heading, "heading");
            markers = List.copyOf(markers);
        }
    }

    public static Layout measure(DirectionHudInput input, DirectionHudSettings settings) {
        Objects.requireNonNull(input, "input");
        Objects.requireNonNull(settings, "settings");
        DirectionHudSettings normalized = settings.copy();
        normalized.normalize();
        Style style = normalized.style;
        Dimensions dimensions = dimensions(style, normalized.width);
        Optional<Heading> heading = input.yawDegrees().isPresent()
                ? Optional.of(heading(input.yawDegrees().getAsDouble())) : Optional.empty();
        if (heading.isEmpty() || !normalized.showMarker) {
            return new Layout(style, dimensions, heading, List.of());
        }

        List<Marker> markers = new ArrayList<>();
        for (DirectionHudInput.Marker marker : input.markers()) {
            if (!allowed(marker.type(), normalized)) continue;
            MarkerSide side = side(marker.type(), normalized);
            Optional<String> value = normalized.showMarkerValue ? marker.value() : Optional.empty();
            switch (style) {
                case NORMAL -> marker.yawDegrees().ifPresent(markerYaw -> markers.add(new Marker(
                        marker.label(), value, marker.type(),
                        normalizedRelativePosition(markerYaw, heading.get().normalizedYaw(), dimensions.width()),
                        normalY(marker.type(), side), side)));
                case LEGACY -> {
                    // The recovered legacy renderer only draws the compass
                    // atlas and its optional shadow bars; it has no marker
                    // provider branch.
                }
                case SIMPLE -> {
                    // The recovered SIMPLE renderer is text-only; it has no marker branch.
                }
                case COMPASS -> {
                    if (input.viewPosition().isEmpty() || marker.target().isEmpty()) continue;
                    Point point = compassPoint(dimensions, input.viewPosition().get(), marker.target().get());
                    markers.add(new Marker(marker.label(), value, marker.type(), point.x(), point.y(), side));
                }
            }
        }
        return new Layout(style, dimensions, heading, markers);
    }

    public static Dimensions dimensions(Style style, float configuredWidth) {
        return switch (style) {
            case NORMAL -> new Dimensions(configuredWidth, 29.0f);
            case LEGACY -> new Dimensions(65.0f, 12.0f);
            case SIMPLE -> new Dimensions(24.0f, 24.0f);
            case COMPASS -> new Dimensions(128.0f, 128.0f);
        };
    }

    public static Heading heading(double yawDegrees) {
        double normalized = normalizeYaw(yawDegrees);
        int index = ((int) Math.floor(normalized * 4.0 / 180.0 + 0.5)) & 7;
        return new Heading(SIMPLE_LABELS[index], normalized, index);
    }

    public static double normalizeYaw(double yawDegrees) {
        if (!Double.isFinite(yawDegrees)) throw new IllegalArgumentException("yawDegrees must be finite");
        double normalized = yawDegrees % 360.0;
        return normalized < 0.0 ? normalized + 360.0 : normalized;
    }

    private static boolean allowed(DirectionHudInput.MarkerType type, DirectionHudSettings settings) {
        return switch (type) {
            case TEAMMATE -> settings.showTeammates;
            case WAYPOINT -> settings.showWaypoints;
            case EXTERNAL -> settings.showExternalMarkers;
        };
    }

    private static MarkerSide side(DirectionHudInput.MarkerType type, DirectionHudSettings settings) {
        return switch (type) {
            case TEAMMATE -> settings.teammates;
            case WAYPOINT -> settings.waypoints;
            case EXTERNAL -> settings.externalMarkers;
        };
    }

    private static float normalizedRelativePosition(double markerYaw, double currentYaw, float width) {
        double delta = normalizeSigned(markerYaw - currentYaw);
        return (float) (width / 2.0 + delta / 360.0 * width);
    }

    private static float normalY(DirectionHudInput.MarkerType type, MarkerSide side) {
        return switch (type) {
            case TEAMMATE -> side == MarkerSide.ABOVE ? -10.0f : 29.0f;
            case WAYPOINT, EXTERNAL -> side == MarkerSide.ABOVE ? -4.0f : 33.0f;
        };
    }

    private static double normalizeSigned(double degrees) {
        double normalized = (degrees + 180.0) % 360.0;
        if (normalized < 0.0) normalized += 360.0;
        return normalized - 180.0;
    }

    private static Point compassPoint(Dimensions dimensions, DirectionHudInput.ViewPosition view,
                                      DirectionHudInput.TargetPosition target) {
        double rx = dimensions.width() / 2.0f - 2.0f;
        double ry = dimensions.height() / 2.0f - 2.0f;
        double dx = view.x() - target.x();
        double dz = view.z() - target.z();
        double theta = Math.atan2(dz, dx) - Math.PI / 2.0;
        return new Point((float) (dimensions.width() / 2.0f + rx * fastSin(theta)),
                (float) (dimensions.height() / 2.0f + ry * -fastCos(theta)));
    }

    /** Quantized lookup used by the recovered compass renderer. */
    private static double fastCos(double radians) {
        int index = (int) ((radians / TWO_PI) % 1.0 * 16384.0);
        if (index < 0) index += 16384;
        return index >= 8192
                ? -Math.cos((float) (index - 8192) / 8192.0f * Math.PI)
                : Math.cos((float) index / 8192.0f * Math.PI);
    }

    private static double fastSin(double radians) {
        return fastCos(radians - Math.PI / 2.0);
    }

    private record Point(float x, float y) {
    }
}
