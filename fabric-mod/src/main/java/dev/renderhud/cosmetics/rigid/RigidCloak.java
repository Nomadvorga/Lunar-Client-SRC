package dev.renderhud.cosmetics.rigid;

import java.util.Objects;
import static dev.renderhud.cosmetics.rigid.RigidTransform.*;

/** The rigid cloak helper: a 10 x 16 x 1 pixel cuboid, independent of the cloth option. */
public final class RigidCloak {
    private RigidCloak() {}
    public enum Layout {
        COMPACT_22_17(22, 17), CLASSIC_64_32(64, 32);
        private final int width, height;
        Layout(int width, int height) { this.width = width; this.height = height; }
        public int width() { return width; }
        public int height() { return height; }
    }
    private static final RigidMesh COMPACT = build(Layout.COMPACT_22_17);
    private static final RigidMesh CLASSIC = build(Layout.CLASSIC_64_32);
    private static RigidMesh build(Layout layout) {
        return RigidMesh.box(0, 0, -5, 0, -1, 10, 16, 1, 0, false, layout.width, layout.height);
    }
    public static RigidMesh mesh(Layout layout) {
        return switch (Objects.requireNonNull(layout)) { case COMPACT_22_17 -> COMPACT; case CLASSIC_64_32 -> CLASSIC; };
    }
    /** Select using the animation cell, never the full animated atlas dimensions. */
    public static Layout layoutForFrame(int width, int height) {
        if (width <= 0 || height <= 0) throw new IllegalArgumentException("Positive frame dimensions required");
        if ((long) width * 17 == (long) height * 22) return Layout.COMPACT_22_17;
        if ((long) width * 32 == (long) height * 64) return Layout.CLASSIC_64_32;
        throw new IllegalArgumentException("Unsubstantiated rigid cloak frame shape: " + width + "x" + height);
    }

    /** Exact copied native cape pose; transforms already use model units, mesh positions still need /16. */
    public static RigidTransform copiedPose(ModelPartPose pose) { return Objects.requireNonNull(pose).transform(); }

    /** 1.21.4 CapeFeatureRenderer equipment offset, applied before the posed body transform. */
    public static RigidTransform equipmentOffset(boolean hasHumanoidEquipmentLayer) {
        return hasHumanoidEquipmentLayer ? of(new Translate(0, -0.053125f, 0.06875f)) : IDENTITY;
    }

    /** Vanilla 1.21.4 render-state channels: vertical swing, forward lean, sideways lean, in degrees. */
    public record Motion(float vertical, float forward, float sideways) {
        public static final Motion STILL = new Motion(0, 0, 0);
    }

    /** Interpolated cape minus player displacement, plus already interpolated gait/yaw and native gliding progress. */
    public static Motion motion(double deltaX, double deltaY, double deltaZ, float bodyYawDegrees,
                                float strideDistance, float distanceMoved, float glidingProgress) {
        float radians = bodyYawDegrees * ((float) Math.PI / 180.0f);
        double sin = minecraftSin(radians), minusCos = -minecraftCos(radians);
        float vertical = clamp((float) deltaY * 10.0f, -6.0f, 32.0f);
        float forward = (float) (deltaX * sin + deltaZ * minusCos) * 100.0f;
        forward = forward * (1.0f - glidingProgress);
        forward = clamp(forward, 0.0f, 150.0f);
        float sideways = (float) (deltaX * minusCos - deltaZ * sin) * 100.0f;
        sideways = clamp(sideways, -20.0f, 20.0f);
        vertical = vertical + minecraftSin(distanceMoved * 6.0f) * 32.0f * strideDistance;
        return new Motion(vertical, forward, sideways);
    }

    /**
     * Local 1.21.4 cape attachment after the caller's posed body transform and equipment offset.
     * Equivalent ordered rotation product from PlayerCapeModel; copiedPose is the exact native pose path.
     */
    public static RigidTransform modernAttachment(Motion motion) {
        Objects.requireNonNull(motion);
        float toRadians = (float) (Math.PI / 180.0);
        return of(new Translate(0, 0, 2.0f / 16.0f),
                radians(Axis.Y, (float) Math.PI), radians(Axis.Y, (float) -Math.PI),
                radians(Axis.X, (6.0f + motion.forward / 2.0f + motion.vertical) * toRadians),
                radians(Axis.Z, motion.sideways / 2.0f * toRadians),
                radians(Axis.Y, (180.0f - motion.sideways / 2.0f) * toRadians));
    }

    private static float clamp(float value, float min, float max) { return value < min ? min : Math.min(value, max); }
    private static final float[] SINE = new float[65536];
    static { for (int i = 0; i < SINE.length; i++) SINE[i] = (float) Math.sin(i * Math.PI * 2.0 / 65536.0); }
    private static float minecraftSin(float angle) { return SINE[(int) (angle * 10430.378f) & 65535]; }
    private static float minecraftCos(float angle) { return SINE[(int) (angle * 10430.378f + 16384.0f) & 65535]; }
}
