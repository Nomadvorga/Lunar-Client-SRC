package dev.renderhud.cosmetics.rigid;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Ordered post-multiplications for a caller-owned matrix stack. No matrix library or renderer dependency. */
public record RigidTransform(List<Operation> operations) {
    public RigidTransform { operations = List.copyOf(operations); }
    public static final RigidTransform IDENTITY = new RigidTransform(List.of());

    public sealed interface Operation permits Translate, Scale, Rotate, ModelPartRotation {}
    public record Translate(double x, double y, double z) implements Operation {}
    public record Scale(float x, float y, float z) implements Operation {}
    public enum Axis { X, Y, Z }
    public enum Unit { DEGREES, RADIANS }
    public record Rotate(Axis axis, Unit unit, float angle) implements Operation {
        public Rotate { Objects.requireNonNull(axis); Objects.requireNonNull(unit); }
    }
    /** One Quaternionf.rotationZYX(roll, yaw, pitch), matching modern ModelPart.rotate. */
    public record ModelPartRotation(float pitch, float yaw, float roll) implements Operation {}

    public RigidTransform then(RigidTransform next) {
        var result = new ArrayList<>(operations);
        result.addAll(next.operations);
        return new RigidTransform(result);
    }
    public static RigidTransform of(Operation... operations) { return new RigidTransform(List.of(operations)); }
    public static Rotate degrees(Axis axis, float angle) { return new Rotate(axis, Unit.DEGREES, angle); }
    public static Rotate radians(Axis axis, float angle) { return new Rotate(axis, Unit.RADIANS, angle); }

    /** Pivot is in pixels, angles in radians. Scale is applied after rotation. */
    public record ModelPartPose(float pivotX, float pivotY, float pivotZ, float pitch, float yaw, float roll,
                                float scaleX, float scaleY, float scaleZ) {
        public static final ModelPartPose IDENTITY = new ModelPartPose(0, 0, 0, 0, 0, 0, 1, 1, 1);
        public RigidTransform transform() {
            var result = new ArrayList<Operation>();
            result.add(new Translate(pivotX / 16.0f, pivotY / 16.0f, pivotZ / 16.0f));
            if (pitch != 0 || yaw != 0 || roll != 0) result.add(new ModelPartRotation(pitch, yaw, roll));
            if (scaleX != 1 || scaleY != 1 || scaleZ != 1) result.add(new Scale(scaleX, scaleY, scaleZ));
            return new RigidTransform(result);
        }
    }
}
