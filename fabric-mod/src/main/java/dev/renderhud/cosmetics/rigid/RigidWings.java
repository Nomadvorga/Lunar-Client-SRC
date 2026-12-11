package dev.renderhud.cosmetics.rigid;

import java.util.List;
import java.util.Objects;
import static dev.renderhud.cosmetics.rigid.RigidTransform.*;

/** Recovered supplemental modern bridge wings; caller supplies the wall/replay clock explicitly. */
public final class RigidWings {
    private RigidWings() {}
    public static final int TEXTURE_WIDTH = 256, TEXTURE_HEIGHT = 256;
    public static final float WORN_SCALE = 0.13f;
    public record Angles(float rootX, float rootY, float rootZ, float tipZ) {}
    public record Animation(float phase, Angles positive, Angles negative) {}
    /** Transform runs before drawing this part. Mesh positions must be divided by 16 exactly once. */
    public record Part(String name, RigidMesh mesh, RigidTransform transform) {
        public Part { Objects.requireNonNull(name); Objects.requireNonNull(mesh); Objects.requireNonNull(transform); }
    }

    private static final RigidMesh POSITIVE_ROOT = wingMesh(0, true, false);
    private static final RigidMesh POSITIVE_TIP = wingMesh(0, true, true);
    private static final RigidMesh NEGATIVE_ROOT = wingMesh(-56, false, false);
    private static final RigidMesh NEGATIVE_TIP = wingMesh(-56, false, true);
    private static RigidMesh wingMesh(float x, boolean mirror, boolean tip) {
        float half = tip ? 2 : 4;
        var bone = RigidMesh.box(112, tip ? 136 : 88, x, -half, -half, 56, half * 2, half * 2,
                0, mirror, 256, 256);
        var skin = RigidMesh.box(-56, tip ? 144 : 88, x, 0, 2, 56, 0, 56, 0, mirror, 256, 256);
        var faces = new java.util.ArrayList<>(bone.quads());
        faces.addAll(skin.quads());
        return new RigidMesh(faces);
    }

    public static Animation animation(long timeMillis) {
        float phase = (timeMillis % 2000L) / 2000.0f * 3.1415927f * 2.0f;
        float x = (float) cosine(phase) * 0.2f;
        float y = -0.65f;
        float z = (float) (sine(phase) + 0.25d) * 0.65f;
        float tip = (float) (sine(phase + 2.0f) + 0.5d) * 0.55f;
        return new Animation(phase, new Angles(x, y, z, tip), new Angles(x, -y, -z, -tip));
    }

    /** Flat draw list in original positive-root/child, negative-root/child order; includes helper transforms. */
    public static List<Part> parts(long timeMillis, float scale) {
        var animation = animation(timeMillis);
        var common = of(new Scale(scale, scale, scale), new Translate(0, 0.75, 1));
        var positive = common.then(degreesXYZ(15, 12.5f, 150)).then(root(12, animation.positive));
        var negative = common.then(degreesXYZ(15, -6.5f, 205)).then(root(-12, animation.negative));
        return List.of(new Part("positive", POSITIVE_ROOT, positive),
                new Part("positive/wingtip", POSITIVE_TIP, positive.then(tip(56, animation.positive.tipZ))),
                new Part("negative", NEGATIVE_ROOT, negative),
                new Part("negative/wingtip", NEGATIVE_TIP, negative.then(tip(-56, animation.negative.tipZ))));
    }
    private static RigidTransform root(float pivotX, Angles angles) {
        return new ModelPartPose(pivotX, 5, 2, angles.rootX, angles.rootY, angles.rootZ, 1, 1, 1).transform();
    }
    private static RigidTransform tip(float pivotX, float z) {
        return new ModelPartPose(pivotX, 0, 0, 0, 0, z, 1, 1, 1).transform();
    }
    private static RigidTransform degreesXYZ(float x, float y, float z) {
        return of(degrees(Axis.X, x), degrees(Axis.Y, y), degrees(Axis.Z, z));
    }
    /** Outer original layer operations after a caller-supplied emote low_body matrix, before helper parts. */
    public static RigidTransform attachment(boolean emote, boolean visiblyCrouching) {
        var result = emote ? of(degrees(Axis.Z, 180), new Translate(0, -0.35, 0)) : IDENTITY;
        return visiblyCrouching ? result.then(of(new Translate(0, 0.2f, 0))) : result;
    }

    private static final double[] COSINE = new double[8192];
    static { for (int i = 0; i < COSINE.length; i++) COSINE[i] = Math.cos((double) (i / 8192.0f) * Math.PI); }
    private static double cosine(double angle) {
        int index = (int) (angle / (Math.PI * 2.0d) % 1.0d * 16384.0d);
        if (index < 0) index += 16384;
        return index >= 8192 ? -COSINE[index - 8192] : COSINE[index];
    }
    private static double sine(double angle) { return cosine(angle - Math.PI / 2.0d); }
}
