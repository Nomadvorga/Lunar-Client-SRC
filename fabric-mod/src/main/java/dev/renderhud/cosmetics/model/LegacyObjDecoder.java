package dev.renderhud.cosmetics.model;

import dev.renderhud.cosmetics.model.CosmeticModel.Vec3;

import java.util.ArrayList;
import java.util.List;

/** Wavefront adapters with a recovered static BOBJLoader compilation mode; no skeletal/emote evaluator. */
public final class LegacyObjDecoder {
    private LegacyObjDecoder() {}
    /** OBJ UVs are passed through, with no assumed image origin or texture-size conversion. */
    public record Uv(double u, double v, double w) {}
    /** Missing UVs and normals remain null, so the renderer can make an explicit policy choice. */
    public record Vertex(Vec3 position, Uv uv, Vec3 normal) {}
    public record Polygon(String object, String group, String material, String smoothingGroup, List<Vertex> vertices) {
        public Polygon { vertices = List.copyOf(vertices); }
    }
    public record Mesh(List<Polygon> polygons, List<String> materialLibraries, List<String> unsupportedFeatures) {
        public Mesh {
            polygons = List.copyOf(polygons); materialLibraries = List.copyOf(materialLibraries);
            unsupportedFeatures = List.copyOf(unsupportedFeatures);
        }
    }

    /**
     * Recovered BOBJLoader.readData/loadMesh subset: first triangle per face, float positions/normals,
     * and (u, 1-v) texture coordinates. Unlike decode(), these UVs are ready for the original renderer.
     * Skeletal directives explicitly fail; use decode() only to inspect their uncompiled base geometry.
     */
    public static Mesh decodeOriginal(String text) {
        StringBuilder triangles = new StringBuilder();
        for (String line : text.split("\\R")) {
            String[] parts = line.strip().split("\\s+");
            String directive = parts[0];
            if (directive.equals("vw") || directive.equals("o_arm") || directive.startsWith("arm_")
                    || List.of("an","ao","ag","kf").contains(directive))
                throw new UnsupportedOperationException("Skeletal BOBJ directive requires original armature/action evaluator: " + directive);
            if (directive.equals("f") && parts.length >= 4)
                triangles.append("f ").append(parts[1]).append(' ').append(parts[2]).append(' ').append(parts[3]);
            else triangles.append(line);
            triangles.append('\n');
        }
        Mesh raw = decode(triangles.toString());
        List<Polygon> polygons = new ArrayList<>();
        for (Polygon polygon : raw.polygons()) {
            List<Vertex> vertices = new ArrayList<>();
            for (Vertex vertex : polygon.vertices()) {
                Vec3 p = vertex.position(), n = vertex.normal(); Uv uv = vertex.uv();
                vertices.add(new Vertex(new Vec3((float)p.x(),(float)p.y(),(float)p.z()),
                        uv == null ? new Uv(0,0,0) : new Uv((float)uv.u(),1.0f-(float)uv.v(),0),
                        n == null ? Vec3.ZERO : new Vec3((float)n.x(),(float)n.y(),(float)n.z())));
            }
            polygons.add(new Polygon(polygon.object(),polygon.group(),polygon.material(),polygon.smoothingGroup(),vertices));
        }
        return new Mesh(polygons,raw.materialLibraries(),raw.unsupportedFeatures());
    }

    public static Mesh decode(String text) {
        List<Vec3> positions = new ArrayList<>(), normals = new ArrayList<>();
        List<Uv> uvs = new ArrayList<>();
        List<Polygon> polygons = new ArrayList<>();
        List<String> libraries = new ArrayList<>(), unsupported = new ArrayList<>();
        String object = "", group = "", material = "", smoothing = "off";
        String[] lines = text.replace("\\\r\n", " ").replace("\\\n", " ").split("\\R");
        for (int line = 0; line < lines.length; line++) {
            String raw = lines[line];
            int comment = raw.indexOf('#'); if (comment >= 0) raw = raw.substring(0, comment);
            raw = raw.strip(); if (raw.isEmpty()) continue;
            String[] parts = raw.split("\\s+");
            String remainder = raw.substring(parts[0].length()).strip();
            try {
                switch (parts[0]) {
                    case "v" -> {
                        if (parts.length != 4 && parts.length != 5) throw new IllegalArgumentException("Expected x y z [w]");
                        double w = parts.length == 5 ? numeric(parts[4]) : 1;
                        if (w == 0) throw new IllegalArgumentException("Zero vertex weight");
                        positions.add(new Vec3(numeric(parts[1])/w, numeric(parts[2])/w, numeric(parts[3])/w));
                    }
                    case "vt" -> {
                        if (parts.length < 2 || parts.length > 4) throw new IllegalArgumentException("Expected u [v] [w]");
                        uvs.add(new Uv(numeric(parts[1]), parts.length > 2 ? numeric(parts[2]) : 0, parts.length > 3 ? numeric(parts[3]) : 0));
                    }
                    case "vn" -> {
                        if (parts.length != 4) throw new IllegalArgumentException("Expected normal x y z");
                        normals.add(new Vec3(numeric(parts[1]), numeric(parts[2]), numeric(parts[3])));
                    }
                    case "f" -> {
                        if (parts.length < 4) throw new IllegalArgumentException("Face needs at least three vertices");
                        List<Vertex> vertices = new ArrayList<>();
                        for (int i = 1; i < parts.length; i++) {
                            String[] indices = parts[i].split("/", -1);
                            if (indices.length > 3 || indices[0].isEmpty()) throw new IllegalArgumentException("Invalid face vertex");
                            Vec3 position = indexed(positions, indices[0]);
                            Uv uv = indices.length > 1 && !indices[1].isEmpty() ? indexed(uvs, indices[1]) : null;
                            Vec3 normal = indices.length > 2 && !indices[2].isEmpty() ? indexed(normals, indices[2]) : null;
                            vertices.add(new Vertex(position, uv, normal));
                        }
                        polygons.add(new Polygon(object, group, material, smoothing, vertices));
                        if (vertices.size() > 4) unsupported.add("Line " + (line+1) + ": polygon triangulation is a caller boundary");
                    }
                    case "o" -> object = remainder;
                    case "g" -> group = remainder;
                    case "usemtl" -> material = remainder;
                    case "s" -> smoothing = remainder;
                    case "mtllib" -> {
                        libraries.add(remainder);
                        unsupported.add("Line " + (line+1) + ": material library is recorded but not loaded");
                    }
                    default -> unsupported.add("Line " + (line+1) + ": unsupported OBJ directive " + parts[0]);
                }
            } catch (IllegalArgumentException ex) {
                throw new IllegalArgumentException("OBJ line " + (line+1) + ": " + ex.getMessage(), ex);
            }
        }
        return new Mesh(polygons, libraries, unsupported);
    }
    private static double numeric(String value) {
        double result = Double.parseDouble(value);
        if (!Double.isFinite(result)) throw new IllegalArgumentException("Non-finite number");
        return result;
    }
    private static <T> T indexed(List<T> values, String raw) {
        int index = Integer.parseInt(raw);
        if (index == 0 || index > values.size() || index < -values.size()) throw new IllegalArgumentException("Index outside defined values: " + raw);
        return values.get(index > 0 ? index-1 : values.size()+index);
    }
}
