package dev.renderhud.cosmetics.bobj;

import java.util.List;
import java.util.Map;

import static dev.renderhud.cosmetics.bobj.BobjModel.*;

/** Focused portable checks. No original JAR, Gson, game, or test framework needed. */
public final class BobjCheck {
    private static int checks;
    private static final String IDENTITY = "1 0 0 0 0 1 0 0 0 0 1 0 0 0 0 1";
    private static void check(boolean value, String message) {
        checks++; if (!value) throw new AssertionError(message);
    }
    private static void near(float actual, float expected, String message) { check(Math.abs(actual - expected) < 1.0E-5F, message + ": " + actual); }
    private static void fails(Class<? extends Throwable> type, Runnable action, String message) {
        try { action.run(); } catch (Throwable error) { check(type.isInstance(error), message + ": " + error); return; }
        throw new AssertionError("Expected rejection: " + message);
    }
    private static BobjModel decode(String text) { return BobjDecoder.decode("fixture.bobj", text); }
    private static void parsingAndBuffers() {
        BobjModel model = decode("""
                # Source fixture of recovered records
                o body
                o_arm Armature
                v 1 2 3
                vw tiny 0.01
                vw root 0.6
                vw child 0.3
                vw zero 0
                v 4 5 6
                vw root 1
                v 7 8 9
                vw root 1
                vt .25 .75
                vn 0 1 0
                f 1/1/1 2//1 3
                arm_name Armature
                arm_bone root  0 1 0 %s
                arm_bone child root 0 2 0 %s
                arm_action rest
                an rest
                ao root
                ag location 0
                kf 0 0 LINEAR
                kf 10 2 LINEAR
                """.formatted(IDENTITY, IDENTITY));
        check(model.vertices().get(0).rawWeights().size() == 4, "source zero/tiny weights retained");
        check(model.vertices().get(0).weights().size() == 2, "tiny/zero pruned for original buffers");
        near(model.vertices().get(0).weights().get(1).factor(), .4F, "deficit added to last retained weight");
        Armature armature = model.armatures().get("Armature");
        check(armature.bones().get(0).parent().isEmpty(), "empty parent field preserved");
        check(armature.bones().get(1).parent().equals("root"), "child parent preserved");
        check(armature.action().equals("rest"), "default action");
        var mesh = BobjMeshes.compile(model).get(0);
        near(mesh.textures()[0], .25F, "compiled U"); near(mesh.textures()[1], .25F, "compiled V flipped");
        near(mesh.textures()[2], 0, "missing UV zero"); near(mesh.normals()[7], 0, "missing normal zero");
        near(mesh.positions()[3], 1, "position w"); near(mesh.weights()[2], -1, "unused weight sentinel");
        check(mesh.boneIndices()[0] == 0 && mesh.boneIndices()[1] == 1, "declared bone indices");
        check(mesh.indices()[2] == 2, "expanded sequential indices");
        float[] values = mesh.positions(); values[0] = 500;
        near(mesh.positions()[0], 1, "buffer snapshots immutable");
        float[] matrix = armature.bones().get(0).bind().rowMajor(); matrix[0] = 500;
        near(armature.bones().get(0).bind().get(0, 0), 1, "matrix snapshots immutable");
        fails(UnsupportedOperationException.class, () -> model.vertices().clear(), "immutable vertex table");
        fails(UnsupportedOperationException.class, () -> model.actions().clear(), "immutable action table");
        var pose = BobjAnimation.pose(armature, model.actions().get("rest"), 5);
        near(pose.bones().get("root").global().get(0, 3), 1, "sampled root translation");
        near(pose.bones().get("child").global().get(0, 3), 1, "parent translation inherited");
        check(model.actions().get("rest").duration() == 10, "action duration");
    }
    private static void weightsAndExternalSkeleton() {
        BobjModel data = decode("""
                o first
                o_arm Armature
                v 0 0 0
                vw tiny 0.01
                o second
                o_arm Armature
                v 0 0 0
                vw root .5
                vw b .2
                vw c .1
                vw d .1
                vw e .1
                f 1 2 2
                """);
        check(data.vertices().get(0).weights().size() == 1, "original object-reset pruning quirk");
        check(data.vertices().get(1).weights().size() == 5, "source retains more than four influences");
        fails(IllegalArgumentException.class, () -> BobjMeshes.compile(data), "missing external skeleton rejected");
        var bones = List.of(new Bone(0, "root", "", new Vec3(0, 1, 0), BobjMatrix.identity(), List.of()));
        var armature = new Armature("Armature", "", bones);
        var compiled = BobjMeshes.compile(data, Map.of("Armature", armature)).get(1);
        check(compiled.missingBones().equals(List.of("tiny", "b", "c", "d")), "only first four influences resolved in source order");
        near(compiled.weights()[0], 0, "missing named bone has zero weight");
        check(compiled.boneIndices()[0] == -1, "missing named bone sentinel");
        near(compiled.weights()[4], .5F, "weights not silently normalized after four-influence truncation");
    }
    private static void channels() {
        BobjModel data = decode("""
                an test
                ao root
                ag location 0
                kf 0 2 CONSTANT
                kf 10 8 LINEAR
                ag location 1
                kf 0 2 SINE 0 2 3.333333 4
                kf 10 8 SINE 6.666667 6 10 8
                ag location 2
                kf 0 0 BEZIER 0 0 3.333333 3.333333
                kf 10 10 BEZIER 6.666667 6.666667 10 10
                ag scale 0
                kf 0 2
                """);
        var channels = data.actions().get("test").groups().get("root").channels();
        near(channels.get(0).sample(5), 2, "constant interpolation");
        near(channels.get(0).sample(10), 8, "constant switches on exact endpoint");
        near(channels.get(1).sample(5), 5, "SINE is original linear fallback");
        check(channels.get(1).keyframes().get(0).sourceInterpolation().equals("SINE"), "unknown label retained");
        near(channels.get(2).sample(5), 5, "Bezier handles evaluated");
        near(channels.get(2).sample(-5), 0, "clamp before first"); near(channels.get(2).sample(50), 10, "clamp after last");
        near(channels.get(3).sample(50), 2, "single/default linear key");
        near(new Channel("location", 0, List.of()).sample(1), 0, "empty channel");
        fails(IllegalArgumentException.class, () -> channels.get(0).sample(Float.NaN), "nonfinite sample");
    }
    private static void matricesAndBoundaries() {
        var translated = new BobjMatrix(1, 0, 0, 5, 0, 1, 0, 6, 0, 0, 1, 7, 0, 0, 0, 1);
        Vec3 origin = translated.inverse().position(new Vec3(5, 6, 7));
        near(origin.x(), 0, "bind inversion X"); near(origin.y(), 0, "bind inversion Y"); near(origin.z(), 0, "bind inversion Z");
        var root = new Bone(0, "root", "", new Vec3(5, 7, 7), translated, List.of());
        var rest = BobjAnimation.pose(new Armature("Armature", "", List.of(root)), null, 0).bones().get("root");
        near(rest.global().get(0, 3), 5, "rest global retains bind"); near(rest.skin().get(0, 3), 0, "rest skin identity");
        var rotated = BobjMatrix.transform(new BobjAnimation.Transform(new Vec3(0, 0, 0), new Vec3(0, 0, (float) Math.PI / 2), new Vec3(1, 1, 1)));
        Vec3 turn = rotated.position(new Vec3(1, 0, 0)); near(turn.x(), 0, "radians rotation X"); near(turn.y(), 1, "radians rotation Y");
        BobjModel ik = decode("arm_name A\narm_bone root  0 1 0 " + IDENTITY + "\narm_ik root 1 true\n");
        check(ik.armatures().get("A").bones().get(0).modifiers().get(0).stick(), "IK structure preserved");
        fails(UnsupportedOperationException.class, () -> BobjAnimation.pose(ik.armatures().get("A"), null, 0), "unsupported IK explicit");
        fails(IllegalArgumentException.class, () -> decode("\0binary"), "binary input");
        fails(IllegalArgumentException.class, () -> decode("unknown directive\n"), "unknown directive");
        fails(IllegalArgumentException.class, () -> decode("vw root 1\n"), "invalid record order");
        fails(IllegalArgumentException.class, () -> decode("o a\nf 1 2 3 4\n"), "no polygon truncation");
        fails(IllegalArgumentException.class, () -> decode("o a\nv 0 0 0\nf -1 -1 -1\n"), "negative face indices");
        fails(IllegalArgumentException.class, () -> decode("o a\nv NaN 0 0\n"), "nonfinite positions");
        fails(IllegalArgumentException.class, () -> decode("o a\nv 0 0 0\nf 2 2 2\n"), "bounds check");
        fails(IllegalArgumentException.class, () -> decode("arm_name A\narm_bone root missing 0 1 0 " + IDENTITY), "missing parent");
        fails(IllegalArgumentException.class, () -> decode("arm_name A\narm_bone root root 0 1 0 " + IDENTITY), "cyclic hierarchy");
        fails(IllegalArgumentException.class, () -> decode("an a\nao root\nag location 0\nkf 5 1\nkf 1 1\n"), "unordered keys");
    }
    public static void main(String[] args) {
        parsingAndBuffers(); weightsAndExternalSkeleton(); channels(); matricesAndBoundaries();
        System.out.println("BobjCheck passed: " + checks + " assertions");
    }
}
