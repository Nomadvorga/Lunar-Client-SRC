package dev.renderhud.cosmetics.model;

import dev.renderhud.cosmetics.model.CosmeticModel.Vec3;
import dev.renderhud.cosmetics.model.GeckoAnimationDecoder.Keyframe;
import dev.renderhud.cosmetics.model.GeckoAnimationDecoder.Track;
import dev.renderhud.cosmetics.model.GeckoAnimationDecoder.Value;
import dev.renderhud.cosmetics.model.GeckoAnimationDecoder.VectorValue;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Runtime companion; preserves the decoder's numeric-only Track.sample API. Not thread safe. */
public final class GeckoAnimationSampler {
    private final Map<String, MolangExpression> expressions = new HashMap<>();
    private record Segment(Keyframe frame, VectorValue start, double currentTick) {}

    public double evaluate(Value value, MolangExpression.Queries queries) {
        return value.constant() != null ? value.constant()
                : expressions.computeIfAbsent(value.expression(), MolangExpression::compile).evaluate(queries);
    }

    public void validate(Track track) {
        segment(track, 0);
        for (Keyframe frame : track.keyframes()) {
            GeckoEasing.validate(frame.easing());
            for (Value value : List.of(frame.value().x(), frame.value().y(), frame.value().z()))
                if (value.expression() != null) expressions.computeIfAbsent(value.expression(), MolangExpression::compile);
            for (Value value : frame.easingArgs())
                if (value.expression() != null) throw new UnsupportedOperationException("Original Gecko easing arguments require constants");
        }
    }

    public Optional<Vec3> sample(Track track, double tick, boolean rotation, MolangExpression.Queries queries) {
        return sample(track, tick, rotation, queries, List.of());
    }

    /** The state predicate can override keyframe easing arguments even outside transitions. */
    public Optional<Vec3> sample(Track track, double tick, boolean rotation, MolangExpression.Queries queries,
                                 List<Double> easingArgsOverride) {
        Segment segment = segment(track, tick);
        if (segment == null) return Optional.empty();
        Keyframe frame = segment.frame();
        Vec3 end = vector(frame.value(), rotation, queries);
        if (segment.currentTick() >= frame.durationTicks()) return Optional.of(floats(end));
        Vec3 start = vector(segment.start(), rotation, queries);
        List<Double> args = easingArgsOverride.isEmpty() ? frame.easingArgs().stream().map(v -> evaluate(v, queries)).toList() : easingArgsOverride;
        double amount = GeckoEasing.ease(frame.easing(), segment.currentTick() / frame.durationTicks(), args);
        return Optional.of(floats(start.add(end.subtract(start).multiply(amount))));
    }

    /** Original transition target uses the current segment's START value, evaluated on this frame. */
    public Optional<Vec3> transitionTarget(Track track, double tick, boolean rotation, MolangExpression.Queries queries) {
        Segment segment = segment(track, tick);
        return segment == null ? Optional.empty() : Optional.of(vector(segment.start(), rotation, queries));
    }

    private Vec3 vector(VectorValue value, boolean rotation, MolangExpression.Queries queries) {
        return new Vec3(component(value.x(), rotation ? -1 : 0, queries), component(value.y(), rotation ? -1 : 0, queries),
                component(value.z(), rotation ? 1 : 0, queries));
    }
    private double component(Value value, int sign, MolangExpression.Queries queries) {
        double result = evaluate(value, queries);
        // Constants were already converted by the decoder. Only expressions still contain degrees.
        return sign != 0 && value.expression() != null ? Math.toRadians(result) * sign : result;
    }
    static Vec3 floats(Vec3 value) { return new Vec3((float)value.x(), (float)value.y(), (float)value.z()); }

    private Segment segment(Track track, double tick) {
        if (!Double.isFinite(tick) || tick < 0) throw new IllegalArgumentException("Invalid animation tick");
        if (track.keyframes().isEmpty()) return null;
        double end = 0;
        for (Keyframe frame : track.keyframes()) {
            if (frame.unsupportedJson() != null) throw new UnsupportedOperationException("Unsupported Gecko spline/pre-post payload: " + frame.unsupportedJson());
            if (frame.durationTicks() < 0) throw new UnsupportedOperationException("Out-of-order Gecko keyframes");
        }
        VectorValue previous = track.keyframes().get(0).value();
        for (Keyframe frame : track.keyframes()) {
            end += frame.durationTicks();
            if (end > tick) return new Segment(frame, previous, tick - (end - frame.durationTicks()));
            previous = frame.value();
        }
        Keyframe last = track.keyframes().get(track.keyframes().size() - 1);
        VectorValue start = track.keyframes().size() == 1 ? last.value() : track.keyframes().get(track.keyframes().size() - 2).value();
        return new Segment(last, start, tick);
    }
}
