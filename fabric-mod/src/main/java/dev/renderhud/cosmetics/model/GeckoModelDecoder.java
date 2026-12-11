package dev.renderhud.cosmetics.model;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.renderhud.cosmetics.model.CosmeticModel.*;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

import static dev.renderhud.cosmetics.model.ModelJson.*;

/** Recovered default Gecko cube/hierarchy conversion; see SOURCE-EVIDENCE.md for class and line anchors. */
public final class GeckoModelDecoder {
    private GeckoModelDecoder() {}
    public static CosmeticModel decode(String json) { return decode(object(JsonParser.parseString(json), "geometry")); }

    public static CosmeticModel decode(JsonObject document) {
        JsonArray geometries = array(document.get("minecraft:geometry"), "minecraft:geometry");
        if (geometries.isEmpty()) throw new IllegalArgumentException("Empty minecraft:geometry");
        JsonObject geometry = object(geometries.get(0), "geometry[0]");
        JsonObject description = object(geometry.get("description"), "description");
        int width = dimension(description, "texture_width"), height = dimension(description, "texture_height");
        JsonArray entries = array(geometry.get("bones"), "bones");
        if (entries.size() > 4096) throw new IllegalArgumentException("Too many bones");
        Map<String, JsonObject> raw = new LinkedHashMap<>();
        Map<String, List<String>> children = new LinkedHashMap<>();
        List<String> unsupported = new ArrayList<>();
        if (geometries.size() > 1) unsupported.add("Additional minecraft:geometry entries ignored by original default loader");
        for (JsonElement entry : entries) {
            JsonObject bone = object(entry, "bone");
            String name = text(bone, "name", null);
            if (name == null || name.isEmpty()) throw new IllegalArgumentException("Missing bone name");
            if (raw.putIfAbsent(name, bone) != null) throw new IllegalArgumentException("Duplicate bone: " + name);
            children.put(name, new ArrayList<>());
            for (String key : List.of("poly_mesh", "texture_meshes", "locators"))
                if (bone.has(key)) unsupported.add(name + ": " + key + " retained in source but not built by recovered default cube factory");
        }
        List<String> roots = new ArrayList<>();
        for (Map.Entry<String, JsonObject> entry : raw.entrySet()) {
            String parent = text(entry.getValue(), "parent", null);
            if (parent == null) roots.add(entry.getKey());
            else {
                if (!raw.containsKey(parent)) throw new IllegalArgumentException("Unknown parent: " + parent);
                children.get(parent).add(entry.getKey());
            }
        }
        Map<String, Bone> built = new LinkedHashMap<>();
        for (String name : raw.keySet()) build(name, raw, children, built, new HashSet<>(), width, height, 0, unsupported);
        List<Bone> rootBones = roots.stream().map(built::get).toList();
        // Keep input order for consumers even though recursive construction finishes children first.
        Map<String, Bone> ordered = new LinkedHashMap<>(); raw.keySet().forEach(name -> ordered.put(name, built.get(name)));
        return new CosmeticModel(text(description, "identifier", ""), width, height, rootBones, ordered, unsupported);
    }

    private static Bone build(String name, Map<String, JsonObject> raw, Map<String, List<String>> children,
                              Map<String, Bone> built, Set<String> active, int width, int height, int depth, List<String> unsupported) {
        if (built.containsKey(name)) return built.get(name);
        if (!active.add(name)) throw new IllegalArgumentException("Invalid parenting cycle in geo.json: " + name);
        if (depth > 512) throw new IllegalArgumentException("Bone hierarchy too deep");
        JsonObject value = raw.get(name);
        Double inflate = value.has("inflate") ? number(value.get("inflate"), "inflate") : null;
        Boolean mirror = optionalBoolean(value, "mirror");
        List<Cube> cubes = new ArrayList<>();
        if (value.has("cubes")) {
            JsonArray array = array(value.get("cubes"), "cubes");
            if (array.size() > 65536) throw new IllegalArgumentException("Too many cubes");
            for (JsonElement cube : array) cubes.add(cube(object(cube, "cube"), inflate, mirror, width, height, name, unsupported));
        }
        List<Bone> childBones = new ArrayList<>();
        for (String child : children.get(name)) childBones.add(build(child, raw, children, built, active, width, height, depth + 1, unsupported));
        Bone result = new Bone(name, text(value,"parent",null), reflectedPivot(vector(value.get("pivot"),Vec3.ZERO,"pivot")),
                rotation(vector(value.get("rotation"),Vec3.ZERO,"rotation")),
                vector(value.get("bind_pose_rotation"), null, "bind_pose_rotation"), inflate, mirror,
                Boolean.TRUE.equals(optionalBoolean(value,"neverRender")), cubes, childBones);
        active.remove(name); built.put(name, result); return result;
    }

    private static int dimension(JsonObject object, String key) {
        double result = number(object.get(key), key);
        if (result <= 0 || result > 65536 || result != Math.floor(result)) throw new IllegalArgumentException("Invalid " + key);
        return (int) result;
    }

    private record Uv(double u, double v, double width, double height) {}

    private static Cube cube(JsonObject value, Double inheritedInflate, Boolean inheritedMirror, int width, int height,
                             String bone, List<String> unsupported) {
        Vec3 size = vector(value.get("size"),Vec3.ONE,"size"), origin = vector(value.get("origin"),Vec3.ZERO,"origin");
        double inflate = (value.has("inflate") ? number(value.get("inflate"),"inflate") : inheritedInflate==null?0:inheritedInflate)/16;
        Boolean mirror = optionalBoolean(value,"mirror");
        double x = -(origin.x()+size.x())/16, y=origin.y()/16, z=origin.z()/16;
        double sx=size.x()/16, sy=size.y()/16, sz=size.z()/16;
        Vec3[] points = {new Vec3(x-inflate,y-inflate,z-inflate), new Vec3(x-inflate,y-inflate,z+sz+inflate),
                new Vec3(x-inflate,y+sy+inflate,z-inflate),new Vec3(x-inflate,y+sy+inflate,z+sz+inflate),
                new Vec3(x+sx+inflate,y-inflate,z-inflate),new Vec3(x+sx+inflate,y-inflate,z+sz+inflate),
                new Vec3(x+sx+inflate,y+sy+inflate,z-inflate),new Vec3(x+sx+inflate,y+sy+inflate,z+sz+inflate)};
        Map<Face,Uv> uv = new EnumMap<>(Face.class);
        JsonElement texture = value.get("uv");
        if (texture == null) throw new IllegalArgumentException("Cube is missing uv");
        if (texture.isJsonArray()) {
            JsonArray box = array(texture,"uv");
            if (box.size()!=2) throw new IllegalArgumentException("Expected box uv pair");
            double u=number(box.get(0),"uv"), v=number(box.get(1),"uv");
            double a=Math.floor(size.x()), b=Math.floor(size.y()), c=Math.floor(size.z());
            uv.put(Face.WEST,new Uv(u+c+a,v+c,c,b)); uv.put(Face.EAST,new Uv(u,v+c,c,b));
            uv.put(Face.NORTH,new Uv(u+c,v+c,a,b)); uv.put(Face.SOUTH,new Uv(u+c+a+c,v+c,a,b));
            uv.put(Face.UP,new Uv(u+c,v,a,c)); uv.put(Face.DOWN,new Uv(u+c+a,v+c,a,-c));
        } else {
            JsonObject faces = object(texture,"uv");
            for (Face face : Face.values()) {
                String key=face.name().toLowerCase(Locale.ROOT);
                if (!faces.has(key)) continue;
                JsonObject faceUv=object(faces.get(key),key);
                JsonArray offset=array(faceUv.get("uv"),key+".uv"), extent=array(faceUv.get("uv_size"),key+".uv_size");
                if (offset.size()!=2 || extent.size()!=2) throw new IllegalArgumentException("Expected face UV pairs");
                uv.put(face,new Uv(number(offset.get(0),key),number(offset.get(1),key),number(extent.get(0),key),number(extent.get(1),key)));
                if (faceUv.has("uv_rotation")) unsupported.add(bone + "." + key + ": uv_rotation=" + faceUv.get("uv_rotation")
                        + " is ignored by recovered original face factory");
            }
        }
        boolean swapSides=Boolean.TRUE.equals(mirror)||Boolean.TRUE.equals(inheritedMirror);
        int[][] indices={{3,2,0,1},{6,7,5,4},{2,6,4,0},{7,3,1,5},{3,7,6,2},{0,4,5,1}};
        List<Quad> quads = new ArrayList<>();
        for (Face face : Face.values()) {
            Uv region=uv.get(face); if(region==null)continue;
            int index=face.ordinal();
            if (swapSides && index<2) index=1-index;
            double u0=(float)region.u/width,u1=((float)region.u+(float)region.width)/width;
            double v0=(float)region.v/height,v1=((float)region.v+(float)region.height)/height;
            boolean flip=Boolean.TRUE.equals(mirror);
            double[] us=flip?new double[]{u0,u1,u1,u0}:new double[]{u1,u0,u0,u1};
            List<Vertex> vertices=new ArrayList<>();
            for(int i=0;i<4;i++) vertices.add(new Vertex(points[indices[index][i]],us[i],i<2?v0:v1));
            Vec3 normal=face.normal(); if(flip)normal=new Vec3(-normal.x(),normal.y(),normal.z());
            quads.add(new Quad(face,vertices,normal));
        }
        return new Cube(reflectedPivot(vector(value.get("pivot"),Vec3.ZERO,"pivot")),rotation(vector(value.get("rotation"),Vec3.ZERO,"rotation")),size,inflate,mirror,quads);
    }
}
