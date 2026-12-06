package dev.lunarmodules.modules.threedskins;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

/** C_03407/C_03412: unit voxel faces, including the source's degenerate corner quads. */
public final class VoxelCube {
    public record Vertex(float x, float y, float z, float u, float v) {
        Vertex uv(float u, float v) { return new Vertex(x, y, z, u, v); }
    }
    public record Quad(List<Vertex> vertices, float normalX, float normalY, float normalZ, Direction face) {
        public Quad { vertices = List.copyOf(vertices); }
    }
    private final List<Quad> quads;
    public List<Quad> quads() { return quads; }

    public VoxelCube(int u, int v, float x, float y, float z, float size,
                     boolean mirror, int textureWidth, int textureHeight,
                     Set<Direction> omitted, Iterable<Direction[]> corners) {
        // Keep the original float additions/subtractions, even with zero expansion.
        float maxX = x + size, maxY = y + size, maxZ = z + size;
        x -= 0.0F; y -= 0.0F; z -= 0.0F;
        maxX += 0.0F; maxY += 0.0F; maxZ += 0.0F;
        if (mirror) { float swap = maxX; maxX = x; x = swap; }
        Vertex a = new Vertex(x, y, z, 0, 0);
        Vertex b = new Vertex(maxX, y, z, 0, 8);
        Vertex c = new Vertex(maxX, maxY, z, 8, 8);
        Vertex d = new Vertex(x, maxY, z, 8, 0);
        Vertex e = new Vertex(x, y, maxZ, 0, 0);
        Vertex f = new Vertex(maxX, y, maxZ, 0, 8);
        Vertex g = new Vertex(maxX, maxY, maxZ, 8, 8);
        Vertex h = new Vertex(x, maxY, maxZ, 8, 0);
        HashMap<Direction.Axis, Direction[]> cornerByAxis = new HashMap<>();
        for (Direction[] corner : corners) {
            outer: for (Direction.Axis axis : Direction.Axis.values()) {
                for (Direction side : corner) if (side.axis == axis) continue outer;
                cornerByAxis.put(axis, corner);
                break;
            }
        }
        ArrayList<Quad> result = new ArrayList<>();
        for (Direction face : Direction.values()) {
            if (omitted.contains(face)) continue;
            Vertex[] vertices = switch (face) {
                case DOWN -> new Vertex[]{f, e, a, b};
                case UP -> new Vertex[]{c, d, h, g};
                case NORTH -> new Vertex[]{b, a, d, c};
                case SOUTH -> new Vertex[]{e, f, g, h};
                case WEST -> new Vertex[]{a, e, h, d};
                case EAST -> new Vertex[]{f, b, c, g};
            };
            reduceCorner(vertices, cornerByAxis.get(face.axis));
            float u1 = u + 1.0F, v1 = v + 1.0F;
            float insetU = 0.0F / textureWidth, insetV = 0.0F / textureHeight;
            vertices[0] = vertices[0].uv(u1 / textureWidth - insetU, (float)v / textureHeight + insetV);
            vertices[1] = vertices[1].uv((float)u / textureWidth + insetU, (float)v / textureHeight + insetV);
            vertices[2] = vertices[2].uv((float)u / textureWidth + insetU, v1 / textureHeight - insetV);
            vertices[3] = vertices[3].uv(u1 / textureWidth - insetU, v1 / textureHeight - insetV);
            if (mirror) {
                for (int i = 0; i < vertices.length / 2; i++) {
                    Vertex swap = vertices[i]; vertices[i] = vertices[vertices.length - 1 - i]; vertices[vertices.length - 1 - i] = swap;
                }
            }
            float nx = face.stepX(), ny = face.stepY(), nz = face.stepZ();
            if (mirror) { nx *= -1.0F; ny *= 1.0F; nz *= 1.0F; }
            result.add(new Quad(List.of(vertices), nx, ny, nz, face));
        }
        quads = List.copyOf(result);
    }

    private static void reduceCorner(Vertex[] vertices, Direction[] corner) {
        if (corner == null) return;
        Vertex removed = vertices[0];
        for (int i = 1; i < 4; i++) removed = choose(removed, vertices[i], corner);
        int next = 0;
        for (int i = 0; i < 4; i++) if (vertices[i] != removed) vertices[next++] = vertices[i];
        vertices[3] = vertices[2];
    }

    private static Vertex choose(Vertex a, Vertex b, Direction[] corner) {
        for (Direction side : corner) {
            // Subtraction is float, then widened before axis selection and multiplication.
            double delta = side.axis.choose(a.x - b.x, a.y - b.y, a.z - b.z) * side.sign;
            if (delta > 0.0) return a;
            if (delta < 0.0) return b;
        }
        return a;
    }
}
