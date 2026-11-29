package dev.renderhud.core;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Pure, style-specific draw commands for Direction HUD.
 *
 * <p>The client adapter owns Minecraft textures and matrices; this class owns
 * the recovered geometry, atlas coordinates and text decisions so they can be
 * tested without starting Minecraft.</p>
 */
public record DirectionHudRenderPlan(List<Command> commands) {
    public DirectionHudRenderPlan {
        Objects.requireNonNull(commands, "commands");
        commands = List.copyOf(commands);
    }

    public sealed interface Command permits Text, Texture, GradientTexture, RotatedTexture, MarkerDot,
            MarkerTriangle {
    }

    public record Text(String value, float x, float y, int color, boolean shadow, boolean bold)
            implements Command {
        public Text {
            Objects.requireNonNull(value, "value");
            if (!Float.isFinite(x) || !Float.isFinite(y)) throw new IllegalArgumentException("text coordinates must be finite");
        }
    }

    public record Texture(String asset, int x, int y, int u, int v, int width, int height,
                          int textureWidth, int textureHeight, int color) implements Command {
        public Texture {
            Objects.requireNonNull(asset, "asset");
            if (width <= 0 || height <= 0 || textureWidth <= 0 || textureHeight <= 0) {
                throw new IllegalArgumentException("texture dimensions must be positive");
            }
        }
    }

    /** Textured quad with source-equivalent per-vertex ARGB fades. */
    public record GradientTexture(String asset, int x, int y, int u, int v, int width, int height,
                                  int textureWidth, int textureHeight,
                                  int topLeft, int topRight, int bottomLeft, int bottomRight)
            implements Command {
        public GradientTexture {
            Objects.requireNonNull(asset, "asset");
            if (width <= 0 || height <= 0 || textureWidth <= 0 || textureHeight <= 0) {
                throw new IllegalArgumentException("texture dimensions must be positive");
            }
        }
    }

    public record RotatedTexture(String asset, int x, int y, int width, int height,
                                 int textureWidth, int textureHeight, float rotationDegrees,
                                 int color) implements Command {
        public RotatedTexture {
            Objects.requireNonNull(asset, "asset");
            if (width <= 0 || height <= 0 || textureWidth <= 0 || textureHeight <= 0) {
                throw new IllegalArgumentException("texture dimensions must be positive");
            }
            if (!Float.isFinite(rotationDegrees)) throw new IllegalArgumentException("rotation must be finite");
        }
    }

    public record MarkerDot(float x, float y, DirectionHudInput.MarkerType type, int color)
            implements Command {
        public MarkerDot {
            if (!Float.isFinite(x) || !Float.isFinite(y)) throw new IllegalArgumentException("marker coordinates must be finite");
            Objects.requireNonNull(type, "type");
        }
    }

    /** Downward triangle: top edge from {@code x - size/2} to {@code x + size/2} at {@code y}, tip at {@code y + size/1.5}. */
    public record MarkerTriangle(float x, float y, float size, int color) implements Command {
        public MarkerTriangle {
            if (!Float.isFinite(x) || !Float.isFinite(y) || !Float.isFinite(size) || size <= 0.0f) {
                throw new IllegalArgumentException("marker triangle geometry must be finite");
            }
        }
    }

    public interface TextMetrics {
        int width(String value);
        int height();
    }

    public static DirectionHudRenderPlan build(DirectionHudLayout.Layout layout,
                                               DirectionHudSettings settings,
                                               TextMetrics metrics) {
        Objects.requireNonNull(layout, "layout");
        Objects.requireNonNull(settings, "settings");
        Objects.requireNonNull(metrics, "metrics");

        DirectionHudSettings normalized = settings.copy();
        normalized.normalize();
        List<Command> commands = new ArrayList<>();
        layout.heading().ifPresent(heading -> {
            switch (layout.style()) {
                case NORMAL -> normal(commands, layout, heading, normalized, metrics);
                case LEGACY -> legacy(commands, heading, normalized);
                case SIMPLE -> simple(commands, layout, heading, normalized, metrics);
                case COMPASS -> compass(commands, layout, heading, normalized);
            }
        });
        return new DirectionHudRenderPlan(commands);
    }

    private static void normal(List<Command> commands, DirectionHudLayout.Layout layout,
                               DirectionHudLayout.Heading heading, DirectionHudSettings settings,
                               TextMetrics metrics) {
        float width = layout.dimensions().width();
        int quarter = Math.max(1, Math.round(width * 0.25f));
        int middle = Math.max(1, Math.round(width) - quarter * 2);
        int atlasU = (int) Math.floor(map(heading.normalizedYaw(), 0.0, 360.0, 218.0, 966.0)
                - (width - width * 0.25f - width * 0.25f) / 2.0f - width * 0.25f) + 1;
        if (settings.showMarkerValue) {
            String degrees = Integer.toString((int) heading.normalizedYaw());
            commands.add(new Text(degrees, width / 2.0f - metrics.width(degrees) / 2.0f,
                    -metrics.height() - 7.0f, settings.markerColor, settings.textShadow, false));
        }
        if (settings.showMarker) {
            commands.add(new MarkerTriangle(width / 2.0f, -6.0f, 6.0f, settings.markerColor));
        }
        int atlasV = settings.boldDirections ? 23 : 69;
        if (settings.textShadow) atlasV -= 23;
        commands.add(new GradientTexture("compass-modern.png", 0, 3, atlasU, atlasV,
                quarter, 23, 1186, 122, 0x00FFFFFF, 0xFFFFFFFF, 0x00FFFFFF, 0xFFFFFFFF));
        commands.add(new GradientTexture("compass-modern.png", quarter + middle, 3,
                atlasU + quarter + middle, atlasV, quarter, 23, 1186, 122,
                0xFFFFFFFF, 0x00FFFFFF, 0xFFFFFFFF, 0x00FFFFFF));
        commands.add(new GradientTexture("compass-modern.png", quarter, 3, atlasU + quarter,
                atlasV, middle, 23, 1186, 122, 0xFFFFFFFF, 0xFFFFFFFF, 0xFFFFFFFF, 0xFFFFFFFF));

        for (DirectionHudLayout.Marker marker : layout.markers()) {
            String value = marker.value().map(v -> marker.label() + " " + v).orElse(marker.label());
            commands.add(new Text(value, marker.x(), marker.y(), settings.markerColor,
                    settings.textShadow, false));
        }
    }

    private static void legacy(List<Command> commands, DirectionHudLayout.Heading heading,
                               DirectionHudSettings settings) {
        int frame = (int) Math.floor(heading.normalizedYaw() * 256.0 / 360.0 + 0.5) & 0xFF;
        int u = frame < 128 ? frame : frame - 128;
        int v = frame < 128 ? 0 : 12;
        commands.add(new Texture("compass.png", 0, 0, u, v, 65, 12, 256, 256, 0xFFFFFFFF));
        int tint = (settings.directionColor & 0xFFFFFF) | 0xFF000000;
        commands.add(new Texture("compass.png", 0, 0, u, v + 24, 65, 12, 256, 256, tint));
        if (settings.textShadow) {
            commands.add(new Text("|", 32.0f, 1.0f, settings.directionColor, true, false));
            commands.add(new Text("|", 32.0f, 5.0f, settings.directionColor, true, false));
        }
    }

    private static void simple(List<Command> commands, DirectionHudLayout.Layout layout,
                               DirectionHudLayout.Heading heading, DirectionHudSettings settings,
                               TextMetrics metrics) {
        String value = heading.label();
        commands.add(new Text(value,
                (layout.dimensions().width() - metrics.width(value)) / 2.0f,
                layout.dimensions().height() / 2.0f - metrics.height() / 2.0f + 1.0f,
                settings.directionColor, settings.textShadow, settings.boldDirections));
    }

    private static void compass(List<Command> commands, DirectionHudLayout.Layout layout,
                                DirectionHudLayout.Heading heading, DirectionHudSettings settings) {
        int width = Math.round(layout.dimensions().width());
        int height = Math.round(layout.dimensions().height());
        commands.add(new Texture("round-compass.png", 0, 0, 0, 0, width, height,
                1255, 1255, 0xFFFFFFFF));
        commands.add(new RotatedTexture("round-compass-pointer.png", 0, 0, width, height,
                1255, 1255, (float) heading.normalizedYaw(), 0xFFFFFFFF));
        for (DirectionHudLayout.Marker marker : layout.markers()) {
            commands.add(new MarkerDot(marker.x(), marker.y(), marker.type(), settings.markerColor));
        }
    }

    private static double map(double value, double fromMin, double fromMax,
                              double toMin, double toMax) {
        return toMin + (value - fromMin) / (fromMax - fromMin) * (toMax - toMin);
    }
}
