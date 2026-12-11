package dev.renderhud.cosmetics.cloth;

import dev.renderhud.cosmetics.cloth.ClothCloakSimulation.Snapshot;
import dev.renderhud.cosmetics.cloth.ClothCloakSimulation.Vec3;
import java.util.ArrayList;
import java.util.List;

/** Original cloth triangle strips in solver coordinates, before player/model transforms. */
public final class ClothCloakMesh {
    public static final float THICKNESS = 0.03125f;
    public enum Layout { VANILLA_64_32, COMPACT_22_17 }
    public enum Face { FRONT, BACK, LEFT, RIGHT, BOTTOM, TOP }
    public record Vertex(Vec3 position, float u, float v, Vec3 normal) {}
    public record Strip(Face face, List<Vertex> vertices) {
        public Strip { vertices = List.copyOf(vertices); }
    }
    private record Uv(float minU, float maxU, float minV, float maxV) {}

    private ClothCloakMesh() {}

    /**
     * UVs refer to one current animation frame, not the full sprite atlas.
     * The caller maps them into that frame's atlas rectangle or uploads the frame alone.
     */
    public static List<Strip> build(Snapshot state, Layout layout) {
        boolean compact = layout == Layout.COMPACT_22_17;
        Uv top = compact ? new Uv(0.045454547f, 0.5f, 0, 0.05882353f)
                : new Uv(0.015625f, 0.171875f, 0, 0.03125f);
        Uv bottom = compact ? new Uv(0.5f, 0.95454544f, 0, 0.05882353f)
                : new Uv(0.171875f, 0.328125f, 0, 0.03125f);
        Uv left = compact ? new Uv(0, 0.045454547f, 0.05882353f, 1)
                : new Uv(0, 0.015625f, 0.03125f, 0.53125f);
        Uv front = compact ? new Uv(0.045454547f, 0.5f, 0.05882353f, 1)
                : new Uv(0.015625f, 0.171875f, 0.03125f, 0.53125f);
        Uv right = compact ? new Uv(0.5f, 0.54545456f, 0.05882353f, 1)
                : new Uv(0.171875f, 0.1875f, 0.03125f, 0.53125f);
        Uv back = compact ? new Uv(1, 0.54545456f, 0.05882353f, 1)
                : new Uv(0.34375f, 0.1875f, 0.03125f, 0.53125f);
        List<Strip> result = new ArrayList<>(18);
        surface(result, state, front, true);
        surface(result, state, back, false);
        side(result, state, left, true);
        side(result, state, right, false);
        horizontal(result, state, bottom, false);
        horizontal(result, state, top, true);
        return List.copyOf(result);
    }

    private static void surface(List<Strip> result, Snapshot state, Uv uv, boolean front) {
        for (int row = 0; row < 7; row++) {
            List<Vertex> vertices = new ArrayList<>(10);
            for (int column = 0; column < 5; column++) {
                int x = 4 - column;
                float u = map(column, 4, uv.minU, uv.maxU);
                Vertex a = vertex(state, x, row, u, map(row, 7, uv.minV, uv.maxV), front, 0, 0, front ? 1 : -1);
                Vertex b = vertex(state, x, row + 1, u, map(row + 1, 7, uv.minV, uv.maxV), front, 0, 0, front ? 1 : -1);
                if (front) { vertices.add(b); vertices.add(a); }
                else { vertices.add(a); vertices.add(b); }
            }
            result.add(new Strip(front ? Face.FRONT : Face.BACK, vertices));
        }
    }

    private static void side(List<Strip> result, Snapshot state, Uv uv, boolean left) {
        List<Vertex> vertices = new ArrayList<>(16);
        for (int row = 0; row < 8; row++) {
            int column = left ? 4 : 0;
            float v = map(row, 7, uv.minV, uv.maxV);
            vertices.add(vertex(state, column, row, uv.minU, v, !left, left ? 1 : -1, 0, 0));
            vertices.add(vertex(state, column, row, uv.maxU, v, left, left ? 1 : -1, 0, 0));
        }
        result.add(new Strip(left ? Face.LEFT : Face.RIGHT, vertices));
    }

    private static void horizontal(List<Strip> result, Snapshot state, Uv uv, boolean top) {
        List<Vertex> vertices = new ArrayList<>(10);
        for (int column = 0; column < 5; column++) {
            int row = top ? 0 : 7;
            float u = map(column, 4, uv.maxU, uv.minU);
            vertices.add(vertex(state, column, row, u, uv.minV, !top, 0, top ? -1 : 1, 0));
            vertices.add(vertex(state, column, row, u, uv.maxV, top, 0, top ? -1 : 1, 0));
        }
        result.add(new Strip(top ? Face.TOP : Face.BOTTOM, vertices));
    }

    private static Vertex vertex(Snapshot state, int column, int row, float u, float v,
                                 boolean extruded, float nx, float ny, float nz) {
        var particle = state.particle(column, row);
        Vec3 p = particle.position(), n = particle.normal();
        Vec3 position = extruded ? new Vec3(p.x() + n.x() * THICKNESS,
                p.y() + n.y() * THICKNESS, p.z() + n.z() * THICKNESS) : p;
        float x = nx + (n.x() - nx) * 0.5f;
        float y = ny + (n.y() - ny) * 0.5f;
        float z = nz + (n.z() - nz) * 0.5f;
        float squared = x * x + (y * y + z * z);
        // Original normalize() produces NaNs for exactly opposed normals on a flat cape.
        // Keep that one singular case renderable by using the face's base normal.
        Vec3 normal;
        if (squared == 0) normal = new Vec3(nx, ny, nz);
        else {
            float inverse = 1.0f / (float) Math.sqrt(squared);
            normal = new Vec3(x * inverse, y * inverse, z * inverse);
        }
        return new Vertex(position, u, v, normal);
    }

    private static float map(int value, float maximum, float min, float max) {
        return min + (value / maximum) * (max - min);
    }
}
