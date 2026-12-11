package dev.renderhud.cosmetics.model;

import java.util.List;
import java.util.Map;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Objects;

/** Portable decoded geometry. No native player, texture, buffer or GL state is synthesized. */
public record CosmeticModel(String identifier, int textureWidth, int textureHeight, List<Bone> roots,
                            Map<String, Bone> bones, List<String> unsupportedFeatures) {
    public CosmeticModel {
        Objects.requireNonNull(identifier);
        if (textureWidth <= 0 || textureHeight <= 0) throw new IllegalArgumentException("Invalid texture size");
        roots = List.copyOf(roots);
        bones = Collections.unmodifiableMap(new LinkedHashMap<>(bones));
        unsupportedFeatures = List.copyOf(unsupportedFeatures);
    }

    public record Vec3(double x, double y, double z) {
        public static final Vec3 ZERO = new Vec3(0, 0, 0);
        public static final Vec3 ONE = new Vec3(1, 1, 1);
        public Vec3 {
            if (!Double.isFinite(x) || !Double.isFinite(y) || !Double.isFinite(z))
                throw new IllegalArgumentException("Non-finite vector");
        }
        public Vec3 add(Vec3 other) { return new Vec3(x + other.x, y + other.y, z + other.z); }
        public Vec3 subtract(Vec3 other) { return new Vec3(x - other.x, y - other.y, z - other.z); }
        public Vec3 multiply(double factor) { return new Vec3(x * factor, y * factor, z * factor); }
        public Vec3 cross(Vec3 other) { return new Vec3(y * other.z - z * other.y, z * other.x - x * other.z, x * other.y - y * other.x); }
        public Vec3 normalized() {
            double length = Math.sqrt(x * x + y * y + z * z);
            if (length == 0) throw new IllegalArgumentException("Zero-length normal");
            return multiply(1 / length);
        }
    }

    public enum Face {
        WEST(-1, 0, 0), EAST(1, 0, 0), NORTH(0, 0, -1), SOUTH(0, 0, 1), UP(0, 1, 0), DOWN(0, -1, 0);
        private final Vec3 normal;
        Face(double x, double y, double z) { normal = new Vec3(x, y, z); }
        public Vec3 normal() { return normal; }
    }

    public record Vertex(Vec3 position, double u, double v) {
        public Vertex {
            Objects.requireNonNull(position);
            if (!Double.isFinite(u) || !Double.isFinite(v)) throw new IllegalArgumentException("Non-finite UV");
        }
    }

    /** Original Gecko face order is WEST, EAST, NORTH, SOUTH, UP, DOWN, omitting absent faces. */
    public record Quad(Face face, List<Vertex> vertices, Vec3 normal) {
        public Quad {
            Objects.requireNonNull(face); Objects.requireNonNull(normal);
            vertices = List.copyOf(vertices);
            if (vertices.size() != 4) throw new IllegalArgumentException("A quad needs four vertices");
        }
    }

    /** Quad positions/inflate are blocks, pivot is reflected model pixels, rotation is converted radians. */
    public record Cube(Vec3 pivotPixels, Vec3 rotationRadians, Vec3 sizePixels, double inflateBlocks,
                       Boolean mirror, List<Quad> quads) {
        public Cube { quads = List.copyOf(quads); }
    }

    /** Bind-pose rotation is retained as evidence; the recovered default builder only applies rotation. */
    public record Bone(String name, String parent, Vec3 pivotPixels, Vec3 rotationRadians,
                       Vec3 bindPoseRotationDegrees, Double inflatePixels, Boolean mirror,
                       boolean declaredNeverRender, List<Cube> cubes, List<Bone> children) {
        public Bone {
            Objects.requireNonNull(name); Objects.requireNonNull(pivotPixels); Objects.requireNonNull(rotationRadians);
            cubes = List.copyOf(cubes); children = List.copyOf(children);
        }
    }
}
