package dev.renderhud.cosmetics.model;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.renderhud.cosmetics.model.CosmeticModel.Vec3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static dev.renderhud.cosmetics.model.ModelJson.*;

/** Original timestamp/sign conversion with an intentionally limited numeric sampler; no Molang runtime. */
public final class GeckoAnimationDecoder {
    public static final double TICKS_PER_SECOND = 20;
    private GeckoAnimationDecoder() {}

    /** Exactly one of constant/expression is populated. Expressions are not substituted with zero. */
    public record Value(Double constant, String expression) {
        public Value {
            if ((constant == null) == (expression == null)) throw new IllegalArgumentException("Expected constant or expression");
            if (constant != null && !Double.isFinite(constant)) throw new IllegalArgumentException("Non-finite animation value");
        }
        public double numeric() {
            if (constant == null) throw new UnsupportedOperationException("Molang evaluator required: " + expression);
            return constant;
        }
    }
    public record VectorValue(Value x, Value y, Value z) {
        public Vec3 numeric() { return new Vec3(x.numeric(), y.numeric(), z.numeric()); }
    }
    /** Easing belongs to the segment ending at this keyframe, matching original KeyFrame construction. */
    public record Keyframe(double tick, double durationTicks, VectorValue value, String easing, List<Value> easingArgs,
                           String unsupportedJson) {
        public Keyframe {
            easingArgs = List.copyOf(easingArgs);
            if ((value == null) == (unsupportedJson == null)) throw new IllegalArgumentException("Expected vector or unsupported keyframe payload");
        }
        public Keyframe(double tick, double durationTicks, VectorValue value, String easing, List<Value> easingArgs) {
            this(tick, durationTicks, value, easing, easingArgs, null);
        }
    }
    public record Track(List<Keyframe> keyframes) {
        public Track { keyframes = List.copyOf(keyframes); }
        public double lastTick() { return keyframes.isEmpty() ? 0 : keyframes.get(keyframes.size() - 1).tick(); }

        /** Caller owns looping, controller blending, initial bone pose, and animation selection. */
        public Optional<Vec3> sample(double tick) {
            if (!Double.isFinite(tick)) throw new IllegalArgumentException("Non-finite sample tick");
            if (keyframes.isEmpty()) return Optional.empty();
            double previous = 0;
            for (Keyframe frame : keyframes) {
                if (frame.unsupportedJson() != null) throw new UnsupportedOperationException("Unsupported pre/post or spline keyframe: " + frame.unsupportedJson());
                if (frame.tick() < previous) throw new UnsupportedOperationException("Out-of-order timestamps retained from source");
                previous = frame.tick();
            }
            Keyframe from = keyframes.get(0);
            if (tick <= from.tick()) return Optional.of(from.value().numeric());
            for (int i = 1; i < keyframes.size(); i++) {
                Keyframe to = keyframes.get(i);
                if (tick <= to.tick()) {
                    if (!to.easingArgs().isEmpty()) throw new UnsupportedOperationException("Easing arguments require original easing runtime");
                    Vec3 start = from.value().numeric(), end = to.value().numeric();
                    if (tick == to.tick()) return Optional.of(end);
                    double amount = (tick - from.tick()) / to.durationTicks();
                    if (to.easing().equalsIgnoreCase("step")) amount = 0;
                    else if (!to.easing().equalsIgnoreCase("linear"))
                        throw new UnsupportedOperationException("Unsupported easing: " + to.easing());
                    return Optional.of(start.add(end.subtract(start).multiply(amount)));
                }
                from = to;
            }
            return Optional.of(from.value().numeric());
        }
    }
    public record BoneAnimation(Track rotation, Track position, Track scale) {}
    /** Payload JSON is retained, not executed or dispatched. */
    public record Event(String type, double tick, String payloadJson) {}
    public record Animation(String name, double lengthTicks, boolean loop, Map<String, BoneAnimation> bones,
                            List<Event> events, List<String> unsupportedFeatures) {
        public Animation {
            bones = Collections.unmodifiableMap(new LinkedHashMap<>(bones));
            events = List.copyOf(events); unsupportedFeatures = List.copyOf(unsupportedFeatures);
        }
    }

    public static Map<String, Animation> decode(String json) {
        return decode(object(JsonParser.parseString(json), "animation document"));
    }
    public static Map<String, Animation> decode(JsonObject document) {
        Map<String, Animation> animations = new LinkedHashMap<>();
        for (Map.Entry<String, JsonElement> entry : object(document.get("animations"), "animations").entrySet()) {
            JsonObject value = object(entry.getValue(), entry.getKey());
            List<String> unsupported = new ArrayList<>();
            Map<String, BoneAnimation> bones = new LinkedHashMap<>();
            double inferredLength = 0;
            if (value.has("bones")) for (Map.Entry<String, JsonElement> bone : object(value.get("bones"), "bones").entrySet()) {
                JsonObject channels = object(bone.getValue(), bone.getKey());
                Track rotation = track(channels.get("rotation"), true, bone.getKey()+".rotation", unsupported);
                Track position = track(channels.get("position"), false, bone.getKey()+".position", unsupported);
                Track scale = track(channels.get("scale"), false, bone.getKey()+".scale", unsupported);
                bones.put(bone.getKey(), new BoneAnimation(rotation, position, scale));
                inferredLength = Math.max(inferredLength, Math.max(rotation.lastTick(), Math.max(position.lastTick(), scale.lastTick())));
            }
            double length = value.has("animation_length") ? number(value.get("animation_length"), "animation_length")*TICKS_PER_SECOND
                    : inferredLength == 0 ? Double.MAX_VALUE : inferredLength;
            if (!Double.isFinite(length) || length < 0) throw new IllegalArgumentException("Invalid animation length");
            boolean loop = false;
            if (value.has("loop")) {
                JsonElement flag = value.get("loop");
                if (flag.isJsonPrimitive() && flag.getAsJsonPrimitive().isBoolean()) loop = flag.getAsBoolean();
                else unsupported.add("loop: non-boolean mode " + flag + " requires caller policy");
            }
            List<Event> events = new ArrayList<>();
            for (String type : List.of("sound_effects", "particle_effects", "timeline")) if (value.has(type)) {
                for (Map.Entry<String, JsonElement> event : object(value.get(type), type).entrySet())
                    events.add(new Event(type, tick(event.getKey()), event.getValue().toString()));
                unsupported.add(type + ": event dispatch is a caller boundary");
            }
            for (String key : List.of("anim_time_update", "blend_weight", "override_previous_animation"))
                if (value.has(key)) unsupported.add(key + ": controller policy is not evaluated");
            animations.put(entry.getKey(), new Animation(entry.getKey(), length, loop, bones, events, unsupported));
        }
        return Collections.unmodifiableMap(animations);
    }

    private static Track track(JsonElement channel, boolean rotation, String context, List<String> unsupported) {
        if (channel == null) return new Track(List.of());
        Map<String, JsonElement> entries = new LinkedHashMap<>();
        if (channel.isJsonArray()) entries.put("0", channel);
        else if (channel.isJsonPrimitive()) {
            JsonArray repeated = new JsonArray(); repeated.add(channel); repeated.add(channel); repeated.add(channel);
            entries.put("0", repeated);
        } else {
            JsonObject object = object(channel, context);
            // Public format-v2 assets use {vector:[...]} for a constant channel. The original parser
            // treats the non-numeric "vector" entry as time zero; normalize that shape explicitly.
            if (object.has("vector")) entries.put("0", object);
            else entries.putAll(object.asMap());
        }
        List<Keyframe> frames = new ArrayList<>();
        double previous = 0;
        for (Map.Entry<String, JsonElement> entry : entries.entrySet()) {
            if (entry.getKey().equals("easing") || entry.getKey().equals("easingArgs")) {
                unsupported.add(context + ": channel-level " + entry.getKey() + " is not applied by original parser"); continue;
            }
            double tick = tick(entry.getKey());
            if (tick < previous) unsupported.add(context + ": out-of-order timestamp " + entry.getKey());
            JsonElement raw = entry.getValue();
            JsonObject options = raw.isJsonObject() ? raw.getAsJsonObject() : null;
            if (options != null && (options.has("pre") || options.has("post") || options.has("lerp_mode"))) {
                unsupported.add(context + ": pre/post or spline keyframe at " + entry.getKey() + " is retained but not sampled");
                frames.add(new Keyframe(tick, tick-previous, null, "unsupported", List.of(), raw.toString()));
                previous = tick; continue;
            }
            JsonArray vector = array(options == null ? raw : options.get("vector"), context+".vector");
            if (vector.size() < 3) throw new IllegalArgumentException(context + ": expected three components");
            Value x = value(vector.get(0), rotation ? -1 : 0, context, unsupported);
            Value y = value(vector.get(1), rotation ? -1 : 0, context, unsupported);
            Value z = value(vector.get(2), rotation ? 1 : 0, context, unsupported);
            String easing = options == null ? "linear" : text(options, "easing", "linear");
            List<Value> args = new ArrayList<>();
            if (options != null && options.has("easingArgs"))
                for (JsonElement arg : array(options.get("easingArgs"), "easingArgs")) args.add(value(arg, 0, context, unsupported));
            if (!easing.equalsIgnoreCase("linear") && !easing.equalsIgnoreCase("step"))
                unsupported.add(context + ": unsupported easing " + easing);
            if (!args.isEmpty()) unsupported.add(context + ": easing arguments require original easing runtime");
            frames.add(new Keyframe(tick, tick-previous, new VectorValue(x,y,z), easing, args));
            previous = tick;
        }
        return new Track(frames);
    }
    private static Value value(JsonElement raw, int rotationSign, String context, List<String> unsupported) {
        if (!raw.isJsonPrimitive()) throw new IllegalArgumentException(context + ": expected numeric value or expression");
        Double constant = null;
        String expression = null;
        if (raw.getAsJsonPrimitive().isNumber()) constant = number(raw, context);
        else if (raw.getAsJsonPrimitive().isString()) {
            expression = raw.getAsString();
            // Only lexical numeric constants are recognized, not constant-folded Molang expressions.
            if (expression.trim().matches("[+-]?(?:[0-9]+(?:\\.[0-9]*)?|\\.[0-9]+)(?:[eE][+-]?[0-9]+)?")) {
                constant = Double.parseDouble(expression.trim()); expression = null;
            } else unsupported.add(context + ": Molang evaluator required: " + expression);
        } else throw new IllegalArgumentException(context + ": boolean is not an animation value");
        if (constant != null && rotationSign != 0) constant = Math.toRadians(constant * rotationSign);
        return new Value(constant, expression);
    }
    private static double tick(String seconds) {
        double result;
        try { result = Double.parseDouble(seconds)*TICKS_PER_SECOND; }
        catch (NumberFormatException ex) { throw new IllegalArgumentException("Invalid timestamp: " + seconds, ex); }
        if (!Double.isFinite(result) || result < 0) throw new IllegalArgumentException("Invalid timestamp: " + seconds);
        return result;
    }
}
