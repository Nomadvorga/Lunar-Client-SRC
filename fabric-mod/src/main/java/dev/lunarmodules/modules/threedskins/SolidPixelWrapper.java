package dev.lunarmodules.modules.threedskins;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.function.Consumer;

/** Portable C_03411.m_18036–m_18044; no image extrusion is delegated to a renderer. */
public final class SolidPixelWrapper {
    private SolidPixelWrapper() {}
    public record Dimensions(int width, int height, int depth) {}
    public record UV(int u, int v) {}
    public record Position(int x, int y, int z) {}

    public static MeshPart wrap(SkinImage image, int width, int height, int depth,
                                int textureU, int textureV, boolean topPivot, float yOffset,
                                Consumer<Exception> errors) {
        ArrayList<VoxelCube> cubes = new ArrayList<>();
        float originX = -width / 2.0F;
        float originY = topPivot ? yOffset : -height + yOffset;
        float originZ = -depth / 2.0F;
        Dimensions dims = new Dimensions(width, height, depth);
        UV base = new UV(textureU, textureV);
        try {
            for (Direction face : Direction.values()) {
                UV size = faceSize(dims, face);
                for (int u = 0; u < size.u; u++) {
                    for (int v = 0; v < size.v; v++) {
                        addPixel(image, cubes, originX, originY, originZ, face, dims, new UV(u, v), base, size);
                    }
                }
            }
        } catch (Exception exception) {
            errors.accept(exception);
            return new MeshPart(List.of()); // Source discards the partially generated mesh.
        }
        return new MeshPart(cubes);
    }

    public static UV faceSize(Dimensions d, Direction f) {
        return switch (f) {
            case DOWN, UP -> new UV(d.width, d.depth);
            case NORTH, SOUTH -> new UV(d.width, d.height);
            case WEST, EAST -> new UV(d.depth, d.height);
        };
    }
    public static UV textureUV(UV base, UV local, Dimensions d, Direction f) {
        return switch (f) {
            case DOWN -> new UV(base.u + d.depth + local.u, base.v + local.v);
            case UP -> new UV(base.u + d.width + d.depth + local.u, base.v + local.v);
            case NORTH -> new UV(base.u + d.depth + local.u, base.v + d.depth + local.v);
            case SOUTH -> new UV(base.u + d.depth + d.width + d.depth + local.u, base.v + d.depth + local.v);
            case WEST -> new UV(base.u + local.u, base.v + d.depth + local.v);
            case EAST -> new UV(base.u + d.depth + d.width + local.u, base.v + d.depth + local.v);
        };
    }
    public static Position voxel(UV uv, Dimensions d, Direction f) {
        return switch (f) {
            case DOWN -> new Position(uv.u, 0, d.depth - 1 - uv.v);
            case UP -> new Position(uv.u, d.height - 1, d.depth - 1 - uv.v);
            case NORTH -> new Position(uv.u + 0, uv.v, 0);
            case SOUTH -> new Position(d.width - 1 - uv.u, uv.v, d.depth - 1);
            case WEST -> new Position(0, uv.v, d.depth - 1 - uv.u);
            case EAST -> new Position(d.width - 1, uv.v, uv.u + 0);
        };
    }
    public static UV faceUV(Position p, Dimensions d, Direction f) {
        return switch (f) {
            case DOWN, UP -> new UV(p.x, d.depth - 1 - p.z);
            case NORTH -> new UV(p.x + 0, p.y);
            case SOUTH -> new UV(d.width - 1 - p.x, p.y);
            case WEST -> new UV(d.depth - 1 - p.z, p.y);
            case EAST -> new UV(p.z + 0, p.y);
        };
    }
    private static boolean inside(UV p, UV size) { return p.u >= 0 && p.u < size.u && p.v >= 0 && p.v < size.v; }
    private static boolean present(SkinImage image, UV p) { return image.present(p.u, p.v); }
    private static boolean opaque(SkinImage image, UV p) { return image.opaque(p.u, p.v); }

    private static void addPixel(SkinImage image, List<VoxelCube> cubes,
                                 float ox, float oy, float oz, Direction face,
                                 Dimensions dims, UV local, UV base, UV size) {
        UV pixel = textureUV(base, local, dims, face);
        if (!present(image, pixel)) return;
        Position p = voxel(local, dims, face);
        float x = ox + p.x, y = oy + p.y, z = oz + p.z;
        boolean solid = opaque(image, pixel);
        HashSet<Direction> omitted = new HashSet<>();
        // Identity-based array set mirrors the original; see README re corner tie ordering.
        HashSet<Direction[]> corners = new HashSet<>();
        boolean edge = false, connected = false;
        for (Direction neighbor : Direction.values()) {
            if (neighbor.axis == face.axis) continue;
            Position next = new Position(p.x + neighbor.stepX(), p.y + neighbor.stepY(), p.z + neighbor.stepZ());
            UV nextUV = faceUV(next, dims, face);
            if (inside(nextUV, size)) {
                if (present(image, textureUV(base, nextUV, dims, face))) {
                    if (!solid || opaque(image, textureUV(base, nextUV, dims, face))) omitted.add(neighbor);
                } else {
                    Position after = new Position(next.x + neighbor.stepX(), next.y + neighbor.stepY(), next.z + neighbor.stepZ());
                    UV afterUV = faceUV(after, dims, face);
                    if (!inside(afterUV, size)) {
                        afterUV = faceUV(after, dims, neighbor);
                        if (present(image, textureUV(base, afterUV, dims, neighbor))
                                && (!solid || opaque(image, textureUV(base, afterUV, dims, neighbor)))) omitted.add(neighbor);
                    }
                }
            } else {
                edge = true;
                nextUV = faceUV(p, dims, neighbor);
                if (present(image, textureUV(base, nextUV, dims, neighbor))) {
                    connected = true;
                    omitted.add(neighbor);
                    corners.add(new Direction[]{face.opposite(), neighbor});
                } else {
                    UV behindUV = faceUV(new Position(p.x - face.stepX(), p.y - face.stepY(), p.z - face.stepZ()), dims, neighbor);
                    if (present(image, textureUV(base, behindUV, dims, neighbor))) connected = true;
                }
            }
        }
        if (!edge || connected) omitted.add(face.opposite());
        cubes.add(new VoxelCube(pixel.u, pixel.v, x, y, z, 1.0F, false, image.width(), image.height(), omitted, corners));
    }

    /** C_03413: left/right legs, left/right sleeves, jacket, in that order. */
    public static MeshPart[] body(SkinImage image, boolean slim, Consumer<Exception> errors) {
        return new MeshPart[]{
                wrap(image, 4, 12, 4, 0, 48, true, 0.0F, errors),
                wrap(image, 4, 12, 4, 0, 32, true, 0.0F, errors),
                wrap(image, slim ? 3 : 4, 12, 4, 48, 48, true, -2.5F, errors),
                wrap(image, slim ? 3 : 4, 12, 4, 40, 32, true, -2.5F, errors),
                wrap(image, 8, 12, 4, 16, 32, true, -0.8F, errors)};
    }
    public static MeshPart head(SkinImage image, Consumer<Exception> errors) {
        return wrap(image, 8, 8, 8, 32, 0, false, 0.6F, errors);
    }
    /** C_03404: only the 32..63 by 0..15 hat rectangle on exactly 64x64. */
    public static boolean hasHatPixels(SkinImage image) {
        if (image.height() == 64 && image.width() == 64) {
            for (int x = 32; x < 64; x++) for (int y = 0; y < 16; y++) if (image.present(x, y)) return true;
        }
        return false;
    }
}
