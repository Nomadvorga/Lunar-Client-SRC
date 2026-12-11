package dev.renderhud.cosmetics.indexed;

import java.util.List;

/** Immutable ordered matrix post-multiplications. OBJ positions already use model units. */
public record IndexedTransform(List<Operation> operations) {
    public IndexedTransform { operations=List.copyOf(operations); }
    public sealed interface Operation permits Translate, Scale, Rotate {}
    public record Translate(float x,float y,float z) implements Operation {}
    public record Scale(float x,float y,float z) implements Operation {
        public Scale(float uniform) { this(uniform,uniform,uniform); }
    }
    public enum Axis { X,Y,Z }
    public enum RotationForm { AXIS_MATRIX, AXIS_QUATERNION }
    /** Radians. The two source profiles use different JOML rotation arithmetic. */
    public record Rotate(Axis axis,float radians,RotationForm form) implements Operation {
        public Rotate(Axis axis,float radians) { this(axis,radians,RotationForm.AXIS_MATRIX); }
    }
}
