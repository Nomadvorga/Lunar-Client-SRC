package dev.renderhud.cosmetics.bobj;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Immutable, portable Blockbuster OBJ data. No Minecraft, OpenGL, or vecmath dependency. */
public record BobjModel(Source source, List<Vertex> vertices, List<Vec2> textures, List<Vec3> normals,
                        List<Mesh> meshes, Map<String, Armature> armatures, Map<String, Action> actions,
                        Map<String, Integer> recordCounts) {
    public BobjModel {
        vertices = List.copyOf(vertices); textures = List.copyOf(textures); normals = List.copyOf(normals);
        meshes = List.copyOf(meshes); armatures = immutableMap(armatures); actions = immutableMap(actions);
        recordCounts = immutableMap(recordCounts);
    }

    static <K, V> Map<K, V> immutableMap(Map<K, V> value) {
        return Collections.unmodifiableMap(new LinkedHashMap<>(value));
    }

    public record Source(String id, String sha256, int bytes) {}
    public record Vec2(float x, float y) {}
    public record Vec3(float x, float y, float z) {}
    public record Weight(String bone, float factor) {}

    /** Raw weights retain zero/tiny entries; weights reproduce the original loader's pruning. */
    public record Vertex(Vec3 position, List<Weight> rawWeights, List<Weight> weights) {
        public Vertex { rawWeights = List.copyOf(rawWeights); weights = List.copyOf(weights); }
    }

    /** Zero-based global indices. Absent texture/normal indices use -1. */
    public record Corner(int position, int texture, int normal) {}
    public record Triangle(Corner a, Corner b, Corner c) {
        public List<Corner> corners() { return List.of(a, b, c); }
    }
    public record Mesh(String name, String armature, List<Triangle> triangles) {
        public Mesh { triangles = List.copyOf(triangles); }
    }
    public record Ik(String target, int chain, boolean stick) {}

    /** Matrix entries are row-major, matching javax.vecmath.Matrix4f.set(float[]). */
    public record Bone(int index, String name, String parent, Vec3 tail, BobjMatrix bind,
                       List<Ik> modifiers) {
        public Bone { modifiers = List.copyOf(modifiers); }
        public Vec3 head() { return new Vec3(bind.get(0, 3), bind.get(1, 3), bind.get(2, 3)); }
    }
    public record Armature(String name, String action, List<Bone> bones) {
        public Armature { bones = List.copyOf(bones); }
        public Bone bone(String name) {
            for (Bone bone : bones) if (bone.name().equals(name)) return bone;
            return null;
        }
    }

    public enum Interpolation { CONSTANT, LINEAR, BEZIER }
    public record Keyframe(float frame, float value, String sourceInterpolation, Interpolation interpolation,
                           float leftX, float leftY, float rightX, float rightY) {}
    public record Channel(String path, int axis, List<Keyframe> keyframes) {
        public Channel { keyframes = List.copyOf(keyframes); }
        /** Source frame/tick domain. Clamps to first/last key; does not loop. */
        public float sample(float frame) { return BobjAnimation.sample(this, frame); }
    }
    public record Group(String name, List<Channel> channels) {
        public Group { channels = List.copyOf(channels); }
    }
    public record Action(String name, Map<String, Group> groups) {
        public Action { groups = immutableMap(groups); }
        /** Original BOBJAction.getDuration(): maximum last frame, truncated to int. */
        public int duration() {
            int result = 0;
            for (Group group : groups.values()) for (Channel channel : group.channels()) {
                List<Keyframe> keys = channel.keyframes();
                if (!keys.isEmpty()) result = Math.max(result, (int) keys.get(keys.size() - 1).frame());
            }
            return result;
        }
    }
}
