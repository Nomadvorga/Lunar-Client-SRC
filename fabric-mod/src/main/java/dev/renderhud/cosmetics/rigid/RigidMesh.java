package dev.renderhud.cosmetics.rigid;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Immutable face-local vertices. Positions are model pixels; UVs address one texture frame. */
public record RigidMesh(List<Quad> quads) {
    public RigidMesh { quads = List.copyOf(quads); }

    public record Vec3(float x, float y, float z) {}
    public record Vertex(Vec3 position, float u, float v, Vec3 normal) {
        public Vertex { Objects.requireNonNull(position); Objects.requireNonNull(normal); }
    }
    public enum Face { DOWN, UP, WEST, NORTH, EAST, SOUTH }
    public record Quad(Face face, List<Vertex> vertices) {
        public Quad {
            Objects.requireNonNull(face);
            vertices = List.copyOf(vertices);
            if (vertices.size() != 4) throw new IllegalArgumentException("A quad needs four vertices");
        }
    }
    public record Triangle(Vertex a, Vertex b, Vertex c) {}

    /** Conventional quad diagonal, preserving the original quad winding. */
    public List<Triangle> triangles() {
        var result = new ArrayList<Triangle>(quads.size() * 2);
        for (var quad : quads) {
            var v = quad.vertices();
            result.add(new Triangle(v.get(0), v.get(1), v.get(2)));
            result.add(new Triangle(v.get(0), v.get(2), v.get(3)));
        }
        return List.copyOf(result);
    }

    /** Source-backed Minecraft 1.21.4 cuboid emission, including zero-area faces and mirroring. */
    static RigidMesh box(int u, int v, float x, float y, float z, float dx, float dy, float dz,
                         float dilation, boolean mirror, float textureWidth, float textureHeight) {
        float x1 = x + dx, y1 = y + dy, z1 = z + dz;
        x -= dilation; y -= dilation; z -= dilation;
        x1 += dilation; y1 += dilation; z1 += dilation;
        if (mirror) { float swap = x1; x1 = x; x = swap; }
        Vec3[] p = {new Vec3(x, y, z), new Vec3(x1, y, z), new Vec3(x1, y1, z), new Vec3(x, y1, z),
                new Vec3(x, y, z1), new Vec3(x1, y, z1), new Vec3(x1, y1, z1), new Vec3(x, y1, z1)};
        float j = u, k = u + dz, l = u + dz + dx, m = u + dz + dx + dx;
        float n = u + dz + dx + dz, o = u + dz + dx + dz + dx;
        float top = v, middle = v + dz, bottom = v + dz + dy;
        var faces = new ArrayList<Quad>(6);
        faces.add(quad(Face.DOWN, p, new int[]{5, 4, 0, 1}, k, top, l, middle, textureWidth, textureHeight, mirror, 0, -1, 0));
        faces.add(quad(Face.UP, p, new int[]{2, 3, 7, 6}, l, middle, m, top, textureWidth, textureHeight, mirror, 0, 1, 0));
        faces.add(quad(Face.WEST, p, new int[]{0, 4, 7, 3}, j, middle, k, bottom, textureWidth, textureHeight, mirror, -1, 0, 0));
        faces.add(quad(Face.NORTH, p, new int[]{1, 0, 3, 2}, k, middle, l, bottom, textureWidth, textureHeight, mirror, 0, 0, -1));
        faces.add(quad(Face.EAST, p, new int[]{5, 1, 2, 6}, l, middle, n, bottom, textureWidth, textureHeight, mirror, 1, 0, 0));
        faces.add(quad(Face.SOUTH, p, new int[]{4, 5, 6, 7}, n, middle, o, bottom, textureWidth, textureHeight, mirror, 0, 0, 1));
        return new RigidMesh(faces);
    }

    private static Quad quad(Face face, Vec3[] p, int[] indices, float u0, float v0, float u1, float v1,
                             float width, float height, boolean mirror, float nx, float ny, float nz) {
        float zeroU = 0.0f / width, zeroV = 0.0f / height;
        float[] us = {u1 / width - zeroU, u0 / width + zeroU, u0 / width + zeroU, u1 / width - zeroU};
        float[] vs = {v0 / height + zeroV, v0 / height + zeroV, v1 / height - zeroV, v1 / height - zeroV};
        var normal = new Vec3(mirror ? nx * -1.0f : nx, ny, nz);
        var vertices = new ArrayList<Vertex>(4);
        for (int i = 0; i < 4; i++) {
            int source = mirror ? 3 - i : i;
            vertices.add(new Vertex(p[indices[source]], us[source], vs[source], normal));
        }
        return new Quad(face, vertices);
    }
}
