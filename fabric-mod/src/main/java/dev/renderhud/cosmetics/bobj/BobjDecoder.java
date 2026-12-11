package dev.renderhud.cosmetics.bobj;

import java.io.ByteArrayInputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static dev.renderhud.cosmetics.bobj.BobjModel.*;

/** Source-recovered BOBJ text parser, based on the original BOBJLoader.readData bytecode. */
public final class BobjDecoder {
    private static final int MAX_BYTES = 64 * 1024 * 1024;
    private BobjDecoder() {}

    /** Does not close the caller's stream. */
    public static BobjModel decode(String sourceId, InputStream input) throws IOException {
        byte[] bytes = input.readNBytes(MAX_BYTES + 1);
        if (bytes.length > MAX_BYTES) throw new IOException("BOBJ exceeds 64 MiB: " + sourceId);
        return decode(sourceId, bytes);
    }
    public static BobjModel decode(String sourceId, String text) {
        return decode(sourceId, text.getBytes(StandardCharsets.UTF_8));
    }
    public static BobjModel decode(String sourceId, byte[] bytes) {
        if (bytes.length > MAX_BYTES) throw new IllegalArgumentException("BOBJ exceeds 64 MiB");
        for (byte value : bytes) if (value == 0) throw new IllegalArgumentException("Binary/NUL input is not recovered BOBJ text: " + sourceId);
        Parser parser = new Parser(sourceId);
        var charset = StandardCharsets.UTF_8.newDecoder().onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT);
        try (var reader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bytes), charset))) {
            String line;
            while ((line = reader.readLine()) != null) {
                parser.line++;
                try { parser.record(line); }
                catch (IllegalArgumentException | IllegalStateException ex) {
                    throw new IllegalArgumentException(sourceId + ":" + parser.line + ": " + ex.getMessage(), ex);
                }
            }
        } catch (IOException ex) { throw new IllegalArgumentException("Invalid UTF-8 BOBJ: " + sourceId, ex); }
        return parser.finish(new Source(sourceId, sha256(bytes), bytes.length));
    }
    private static String sha256(byte[] bytes) {
        try { return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes)); }
        catch (NoSuchAlgorithmException ex) { throw new AssertionError(ex); }
    }
    private static final class MutableVertex {
        final Vec3 position;
        final List<Weight> raw = new ArrayList<>(), weights = new ArrayList<>();
        MutableVertex(Vec3 value) { position = value; }
        void prune() {
            // Original uses a double 0.05 comparison against promoted floats.
            weights.removeIf(weight -> weight.factor() < 0.05);
            float total = 0;
            for (Weight weight : weights) total += weight.factor();
            if (!weights.isEmpty() && total < 1) {
                int last = weights.size() - 1;
                Weight weight = weights.get(last);
                weights.set(last, new Weight(weight.bone(), weight.factor() + (1 - total)));
            }
        }
        Vertex freeze() { return new Vertex(position, raw, weights); }
    }
    private static final class MutableMesh {
        final String name; String armature = "";
        final List<Triangle> triangles = new ArrayList<>();
        MutableMesh(String name) { this.name = name; }
        Mesh freeze() { return new Mesh(name, armature, triangles); }
    }
    private static final class MutableBone {
        final int index; final String name, parent; final Vec3 tail; final BobjMatrix bind;
        final List<Ik> modifiers = new ArrayList<>();
        MutableBone(int index, String name, String parent, Vec3 tail, BobjMatrix bind) {
            this.index = index; this.name = name; this.parent = parent; this.tail = tail; this.bind = bind;
        }
        Bone freeze() { return new Bone(index, name, parent, tail, bind, modifiers); }
    }
    private static final class MutableArmature {
        final String name; String action = ""; final List<MutableBone> bones = new ArrayList<>();
        MutableArmature(String name) { this.name = name; }
        Armature freeze() { return new Armature(name, action, bones.stream().map(MutableBone::freeze).toList()); }
    }
    private static final class MutableChannel {
        final String path; final int axis; final List<Keyframe> keys = new ArrayList<>();
        MutableChannel(String path, int axis) { this.path = path; this.axis = axis; }
        Channel freeze() { return new Channel(path, axis, keys); }
    }
    private static final class MutableGroup {
        final String name; final List<MutableChannel> channels = new ArrayList<>();
        MutableGroup(String name) { this.name = name; }
        Group freeze() { return new Group(name, channels.stream().map(MutableChannel::freeze).toList()); }
    }
    private static final class MutableAction {
        final String name; final Map<String, MutableGroup> groups = new LinkedHashMap<>();
        MutableAction(String name) { this.name = name; }
        Action freeze() {
            Map<String, Group> result = new LinkedHashMap<>(); groups.forEach((key, value) -> result.put(key, value.freeze()));
            return new Action(name, result);
        }
    }
    private static final class Parser {
        final String sourceId;
        final List<MutableVertex> vertices = new ArrayList<>();
        final List<Vec2> textures = new ArrayList<>(); final List<Vec3> normals = new ArrayList<>();
        final List<MutableMesh> meshes = new ArrayList<>();
        final Map<String, MutableArmature> armatures = new LinkedHashMap<>();
        final Map<String, MutableAction> actions = new LinkedHashMap<>();
        final Map<String, Integer> counts = new LinkedHashMap<>();
        MutableVertex vertex; MutableMesh mesh; MutableArmature armature; MutableBone bone;
        MutableAction action; MutableGroup group; MutableChannel channel; int line;
        Parser(String sourceId) { this.sourceId = sourceId; }

        void record(String text) {
            if (text.isBlank() || text.stripLeading().startsWith("#")) return;
            // Do NOT collapse the empty root-parent field: "arm_bone root  x y z ...".
            String[] p = text.startsWith("arm_bone ") || text.startsWith("arm_bone\t")
                    ? text.split("\\s") : text.strip().split("\\s+");
            counts.merge(p[0], 1, Integer::sum);
            switch (p[0]) {
                case "o" -> {
                    count(p, 2); mesh = new MutableMesh(p[1]); meshes.add(mesh);
                    // Original resets this pointer without pruning the preceding object's last vertex.
                    armature = null; vertex = null;
                }
                case "o_arm" -> { count(p, 2); require(mesh, "o_arm before o"); mesh.armature = p[1]; }
                case "v" -> {
                    count(p, 4); if (vertex != null) vertex.prune();
                    vertex = new MutableVertex(vec3(p, 1)); vertices.add(vertex);
                }
                case "vw" -> {
                    count(p, 3); require(vertex, "vw before v"); Weight weight = new Weight(p[1], number(p[2]));
                    vertex.raw.add(weight); if (weight.factor() != 0) vertex.weights.add(weight);
                }
                case "vt" -> { count(p, 3); textures.add(new Vec2(number(p[1]), number(p[2]))); }
                case "vn" -> { count(p, 4); normals.add(vec3(p, 1)); }
                case "f" -> {
                    count(p, 4); require(mesh, "f before o");
                    mesh.triangles.add(new Triangle(corner(p[1]), corner(p[2]), corner(p[3])));
                }
                case "arm_name" -> {
                    count(p, 2); armature = new MutableArmature(p[1]); bone = null;
                    if (armatures.putIfAbsent(p[1], armature) != null) throw new IllegalArgumentException("Duplicate armature " + p[1]);
                }
                case "arm_action" -> { count(p, 2); require(armature, "arm_action before arm_name"); armature.action = p[1]; }
                case "arm_bone" -> {
                    count(p, 22); require(armature, "arm_bone before arm_name");
                    float[] matrix = new float[16]; for (int i = 0; i < 16; i++) matrix[i] = number(p[i + 6]);
                    if (armature.bones.stream().anyMatch(value -> value.name.equals(p[1]))) throw new IllegalArgumentException("Duplicate bone " + p[1]);
                    bone = new MutableBone(armature.bones.size(), p[1], p[2], vec3(p, 3), new BobjMatrix(matrix));
                    armature.bones.add(bone);
                }
                case "arm_ik" -> {
                    if (p.length < 2 || p.length > 4) throw new IllegalArgumentException("Invalid arm_ik fields");
                    require(armature, "arm_ik before arm_name"); require(bone, "arm_ik before arm_bone");
                    bone.modifiers.add(new Ik(p[1], p.length >= 3 ? Integer.parseInt(p[2]) : 1, p.length >= 4 && p[3].equals("true")));
                }
                case "an" -> { count(p, 2); action = new MutableAction(p[1]); actions.put(p[1], action); group = null; channel = null; }
                case "ao" -> { count(p, 2); require(action, "ao before an"); group = new MutableGroup(p[1]); action.groups.put(p[1], group); channel = null; }
                case "ag" -> { count(p, 3); require(group, "ag before ao"); channel = new MutableChannel(p[1], Integer.parseInt(p[2])); group.channels.add(channel); }
                case "kf" -> {
                    require(channel, "kf before ag");
                    if (p.length != 3 && p.length != 4 && p.length != 8) throw new IllegalArgumentException("Invalid keyframe fields");
                    String label = p.length >= 4 ? p[3] : "LINEAR";
                    Interpolation interpolation = switch (label) { case "CONSTANT" -> Interpolation.CONSTANT; case "BEZIER" -> Interpolation.BEZIER; default -> Interpolation.LINEAR; };
                    Keyframe key = new Keyframe(number(p[1]), number(p[2]), label, interpolation,
                            p.length == 8 ? number(p[4]) : 0, p.length == 8 ? number(p[5]) : 0,
                            p.length == 8 ? number(p[6]) : 0, p.length == 8 ? number(p[7]) : 0);
                    if (!channel.keys.isEmpty() && key.frame() < channel.keys.get(channel.keys.size() - 1).frame()) throw new IllegalArgumentException("Unordered keyframes");
                    channel.keys.add(key);
                }
                default -> throw new IllegalArgumentException("Unrecovered BOBJ directive: " + p[0]);
            }
        }

        BobjModel finish(Source source) {
            if (vertex != null) vertex.prune();
            List<Mesh> immutableMeshes = meshes.stream().map(MutableMesh::freeze).toList();
            for (Mesh mesh : immutableMeshes) for (Triangle triangle : mesh.triangles()) for (Corner corner : triangle.corners()) {
                index(corner.position(), vertices.size(), false); index(corner.texture(), textures.size(), true); index(corner.normal(), normals.size(), true);
            }
            Map<String, Armature> immutableArmatures = new LinkedHashMap<>();
            armatures.forEach((key, value) -> immutableArmatures.put(key, value.freeze()));
            for (Armature arm : immutableArmatures.values()) for (Bone bone : arm.bones()) {
                if (!bone.parent().isEmpty() && arm.bone(bone.parent()) == null) throw new IllegalArgumentException(sourceId + ": missing parent " + bone.parent());
                Bone parent = bone;
                for (int i = 0; parent != null; i++) {
                    if (i >= arm.bones().size()) throw new IllegalArgumentException(sourceId + ": bone hierarchy cycle");
                    parent = parent.parent().isEmpty() ? null : arm.bone(parent.parent());
                }
            }
            Map<String, Action> immutableActions = new LinkedHashMap<>(); actions.forEach((key, value) -> immutableActions.put(key, value.freeze()));
            return new BobjModel(source, vertices.stream().map(MutableVertex::freeze).toList(), textures, normals,
                    immutableMeshes, immutableArmatures, immutableActions, counts);
        }
        private void index(int value, int size, boolean optional) {
            if (value == -1 && optional) return;
            if (value < 0 || value >= size) throw new IllegalArgumentException(sourceId + ": face index outside source table");
        }
        private static void count(String[] fields, int expected) {
            if (fields.length != expected) throw new IllegalArgumentException(fields[0] + " expects " + (expected - 1) + " fields, got " + (fields.length - 1));
        }
        private static void require(Object value, String error) { if (value == null) throw new IllegalStateException(error); }
        private static float number(String text) {
            float result = Float.parseFloat(text);
            if (!Float.isFinite(result)) throw new IllegalArgumentException("Nonfinite number");
            return result;
        }
        private static Vec3 vec3(String[] fields, int start) { return new Vec3(number(fields[start]), number(fields[start + 1]), number(fields[start + 2])); }
        private static Corner corner(String text) {
            String[] p = text.split("/", -1);
            if (p.length > 3 || p.length == 0) throw new IllegalArgumentException("Invalid face corner");
            int position = positiveIndex(p[0]);
            int texture = p.length >= 2 && !p[1].isEmpty() ? positiveIndex(p[1]) : -1;
            int normal = p.length == 3 && !p[2].isEmpty() ? positiveIndex(p[2]) : -1;
            return new Corner(position, texture, normal);
        }
        private static int positiveIndex(String value) {
            int result = Integer.parseInt(value);
            if (result <= 0) throw new IllegalArgumentException("Only original positive absolute face indices are supported");
            return result - 1;
        }
    }
}
