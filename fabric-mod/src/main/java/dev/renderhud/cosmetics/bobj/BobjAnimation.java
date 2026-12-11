package dev.renderhud.cosmetics.bobj;

import java.util.LinkedHashMap;
import java.util.Map;

import static dev.renderhud.cosmetics.bobj.BobjModel.*;

/** Recovered channel sampling and non-IK bind/pose matrices. Scheduling and emote callbacks remain caller-owned. */
public final class BobjAnimation {
    private BobjAnimation() {}
    public record Transform(Vec3 location, Vec3 rotation, Vec3 scale) {
        public static Transform identity() { return new Transform(new Vec3(0, 0, 0), new Vec3(0, 0, 0), new Vec3(1, 1, 1)); }
    }
    public record BonePose(Bone bone, Transform transform, BobjMatrix global, BobjMatrix skin) {}
    public record Pose(String armature, float frame, Map<String, BonePose> bones) {
        public Pose { bones = BobjModel.immutableMap(bones); }
    }

    public static float sample(Channel channel, float frame) {
        if (!Float.isFinite(frame)) throw new IllegalArgumentException("Nonfinite BOBJ sample frame");
        var keys = channel.keyframes();
        int size = keys.size();
        if (size == 0) return 0;
        if (size == 1 || keys.get(0).frame() > frame) return keys.get(0).value();
        Keyframe current = keys.get(0);
        for (int i = 0; i < size; i++) {
            current = keys.get(i);
            if (current.frame() > frame && i != 0) {
                Keyframe previous = keys.get(i - 1);
                return interpolate(previous, (frame - previous.frame()) / (current.frame() - previous.frame()), current);
            }
        }
        return current.value();
    }

    private static float interpolate(Keyframe left, float t, Keyframe right) {
        return switch (left.interpolation()) {
            case CONSTANT -> left.value();
            case LINEAR -> lerp(left.value(), right.value(), t);
            case BEZIER -> {
                if (t <= 0) yield left.value();
                if (t >= 1) yield right.value();
                float frames = right.frame() - left.frame(), values = right.value() - left.value();
                if (values == 0) values = 1.0E-5F;
                float x1 = clamp((left.rightX() - left.frame()) / frames);
                float y1 = (left.rightY() - left.value()) / values;
                float x2 = clamp((right.leftX() - left.frame()) / frames);
                float y2 = (right.leftY() - left.value()) / values;
                float epsilon = Math.max(Math.min(5.0E-4F, 1.0F / values * 5.0E-4F), 1.0E-5F);
                yield bezier(0, y1, y2, 1, bezierX(x1, x2, t, epsilon)) * values + left.value();
            }
        };
    }
    private static float clamp(float value) { return value < 0 ? 0 : value > 1 ? 1 : value; }
    private static float lerp(float a, float b, float t) { return a + (b - a) * t; }
    private static float bezier(float a, float b, float c, float d, float t) {
        float ab = lerp(a, b, t), bc = lerp(b, c, t), cd = lerp(c, d, t);
        return lerp(lerp(ab, bc, t), lerp(bc, cd, t), t);
    }
    private static float bezierX(float x1, float x2, float x, float epsilon) {
        float t = x, value = bezier(0, x1, x2, 1, x), step = Math.copySign(0.1F, x - value);
        // Original Interpolations.bezierX uses this stepping algorithm with no
        // iteration guard. Reject nonconvergence rather than hanging the game.
        for (int iteration = 0; Math.abs(x - value) > epsilon; iteration++) {
            if (iteration == 10000) throw new IllegalArgumentException("Original BOBJ Bezier solver did not converge");
            float previous = step;
            t += step; value = bezier(0, x1, x2, 1, t);
            if (Math.copySign(step, x - value) != previous) step *= -0.25F;
        }
        return t;
    }

    public static Transform sample(Group group, float frame) {
        float[] location = {0, 0, 0}, rotation = {0, 0, 0}, scale = {1, 1, 1};
        for (Channel channel : group.channels()) {
            if (channel.axis() < 0 || channel.axis() > 2) throw new UnsupportedOperationException("Unrecovered BOBJ channel axis " + channel.axis());
            float[] target = switch (channel.path()) {
                case "location" -> location; case "rotation" -> rotation; case "scale" -> scale;
                default -> throw new UnsupportedOperationException("Unrecovered BOBJ pose channel " + channel.path());
            };
            target[channel.axis()] = sample(channel, frame);
        }
        return new Transform(new Vec3(location[0], location[1], location[2]), new Vec3(rotation[0], rotation[1], rotation[2]), new Vec3(scale[0], scale[1], scale[2]));
    }

    /** Translation/scale/Z-Y-X radians after the relative bind, then parent global; skin = global * inverse(bind). */
    public static Pose pose(Armature armature, Action action, float frame) {
        if (!Float.isFinite(frame)) throw new IllegalArgumentException("Nonfinite BOBJ pose frame");
        Map<String, BonePose> result = new LinkedHashMap<>();
        for (Bone bone : armature.bones()) {
            if (!bone.modifiers().isEmpty()) throw new UnsupportedOperationException("BOBJ IK modifier evaluation is not implemented: " + bone.name());
            Group group = action == null ? null : action.groups().get(bone.name());
            Transform transform = group == null ? Transform.identity() : sample(group, frame);
            Bone parent = bone.parent().isEmpty() ? null : armature.bone(bone.parent());
            if (!bone.parent().isEmpty() && parent == null) throw new IllegalArgumentException("Missing BOBJ parent " + bone.parent());
            BobjMatrix relative = parent == null ? bone.bind() : parent.bind().inverse().multiply(bone.bind());
            BobjMatrix local = relative.multiply(BobjMatrix.transform(transform));
            if (parent != null && !result.containsKey(parent.name())) {
                // The original computes in declared index order and reads parent.mat;
                // preserve this requirement instead of quietly inventing another order.
                throw new UnsupportedOperationException("BOBJ parent must precede child: " + bone.name());
            }
            BobjMatrix global = parent == null ? local : result.get(parent.name()).global().multiply(local);
            result.put(bone.name(), new BonePose(bone, transform, global, global.multiply(bone.bind().inverse())));
        }
        return new Pose(armature.name(), frame, result);
    }
}
