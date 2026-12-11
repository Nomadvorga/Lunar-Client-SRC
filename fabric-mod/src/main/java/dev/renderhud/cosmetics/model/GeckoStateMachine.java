package dev.renderhud.cosmetics.model;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Optional;

import static dev.renderhud.cosmetics.model.ModelJson.*;

/** Recovered single/molang definitions and ordered resource providers; no resource IO or native pose. */
public record GeckoStateMachine(List<ModelChoice> models, String textureResource, String animationResource,
                                String attachedBone, boolean animatedTexture, List<Controller> controllers) {
    public GeckoStateMachine {
        models = List.copyOf(models);
        // AnimationData registers into a LinkedHashMap: the last same-named controller wins,
        // retaining the first insertion's position among the other controllers.
        var registered = new LinkedHashMap<String, Controller>();
        for (Controller controller : controllers) registered.put(controller.name(), controller);
        controllers = List.copyOf(registered.values());
        if (models.isEmpty()) throw new IllegalArgumentException("No Gecko model resources");
    }
    public record ModelChoice(String resource, MolangExpression when) {}
    public record Clip(String name, Boolean loopOverride) {}
    /** Additive queue sidecar keeps the existing machine/state/clip record signatures intact. */
    public record Program(GeckoStateMachine machine, java.util.Map<State, List<Clip>> queues) {
        public Program {
            var copy = new java.util.IdentityHashMap<State, List<Clip>>();
            queues.forEach((state, clips) -> copy.put(state, List.copyOf(clips)));
            queues = java.util.Collections.unmodifiableMap(copy);
        }
        public Program(GeckoStateMachine machine) { this(machine, java.util.Map.of()); }
        public List<Clip> queue(State state) {
            return queues.getOrDefault(state, state.clip() == null ? List.of() : List.of(state.clip()));
        }
    }
    public record State(Clip clip, MolangExpression playsWhen, MolangExpression transitionTicks,
                        String transitionEasing, List<Double> transitionArgs) {
        public State { transitionArgs = List.copyOf(transitionArgs); GeckoEasing.validate(transitionEasing); }
    }
    public record Controller(String name, double defaultTransitionTicks, List<State> states) {
        public Controller {
            if (!Double.isFinite(defaultTransitionTicks) || defaultTransitionTicks < 0)
                throw new IllegalArgumentException("Invalid transition duration");
            states = List.copyOf(states);
        }
        /** Original state predicate compares exactly to 1, not to any nonzero value. */
        public Optional<State> select(MolangExpression.Queries queries) {
            return states.stream().filter(state -> state.playsWhen().evaluate(queries) == 1).findFirst();
        }
    }

    /** Original resource provider selects the first exact-1 predicate, falling back to entry zero. */
    public String modelResource(MolangExpression.Queries queries) {
        for (ModelChoice model : models) if (model.when().evaluate(queries) == 1) return model.resource();
        return models.get(0).resource();
    }

    public static GeckoStateMachine decode(String definitionJson) {
        return decode(definitionJson, null);
    }

    public static Program decodeProgram(String definitionJson) {
        var queues = new java.util.IdentityHashMap<State, List<Clip>>();
        GeckoStateMachine machine = decode(definitionJson, queues);
        return new Program(machine, queues);
    }

    private static GeckoStateMachine decode(String definitionJson, java.util.Map<State, List<Clip>> queues) {
        JsonObject definition = object(JsonParser.parseString(definitionJson), "Gecko cosmetic definition");
        List<ModelChoice> models = new ArrayList<>();
        JsonElement rawModel = definition.get("model");
        if (rawModel != null && rawModel.isJsonPrimitive() && rawModel.getAsJsonPrimitive().isString())
            models.add(new ModelChoice(rawModel.getAsString(), MolangExpression.compile("1")));
        else for (var entry : object(rawModel, "model").entrySet())
            models.add(new ModelChoice(entry.getKey(), expression(entry.getValue(), "model condition")));

        JsonObject machine = object(definition.get("state_machine"), "state_machine");
        String type = text(machine, "name", "");
        List<Controller> controllers = new ArrayList<>();
        if (type.equals("single")) {
            State state = state(machine.get("anim"), MolangExpression.compile("1"), null, "none", List.of(), queues);
            controllers.add(new Controller("controller", scalar(machine.get("transition_tick_length"), 10), List.of(state)));
        } else if (type.equals("molang")) {
            for (JsonElement raw : array(machine.get("controllers"), "controllers")) {
                JsonObject controller = object(raw, "controller");
                List<State> states = new ArrayList<>();
                for (JsonElement item : array(controller.get("states"), "states")) {
                    JsonObject state = object(item, "state");
                    if (state.has("animation_speed"))
                        throw new UnsupportedOperationException("Molang animation_speed is not applied by the recovered predicate; requires separate policy");
                    List<Double> args = new ArrayList<>();
                    if (state.has("transition_args"))
                        for (JsonElement arg : array(state.get("transition_args"), "transition_args")) args.add(number(arg, "transition_args"));
                    states.add(state(state.get("anim"), expression(state.get("plays_when"), "plays_when"),
                            state.has("transition_ticks") ? expression(state.get("transition_ticks"), "transition_ticks") : null,
                            text(state, "transition_easing", "none"), args, queues));
                }
                controllers.add(new Controller(text(controller, "name", "controller"),
                        scalar(controller.get("default_transition_ticks"), 10), states));
            }
        } else throw new UnsupportedOperationException("Unsupported Gecko state machine: " + type);
        Boolean animated = optionalBoolean(definition, "animated_texture");
        return new GeckoStateMachine(models, text(definition, "texture", ""), text(definition, "animation", ""),
                text(definition, "attached_bone", "HEAD"), Boolean.TRUE.equals(animated), controllers);
    }

    private static State state(JsonElement raw, MolangExpression predicate, MolangExpression ticks,
                               String easing, List<Double> args, java.util.Map<State, List<Clip>> queues) {
        if (queues == null) return new State(clip(raw), predicate, ticks, easing, args);
        List<Clip> clips = new ArrayList<>();
        if (raw != null && raw.isJsonArray()) {
            for (JsonElement item : raw.getAsJsonArray()) {
                if (item.isJsonArray()) throw new UnsupportedOperationException("Nested Gecko animation queues are not supported");
                Clip clip = clip(item);
                if (clip == null) throw new IllegalArgumentException("Null animation in Gecko queue");
                clips.add(clip);
            }
        } else { Clip clip = clip(raw); if (clip != null) clips.add(clip); }
        State state = new State(clips.isEmpty() ? null : clips.get(0), predicate, ticks, easing, args);
        queues.put(state, clips);
        return state;
    }

    private static Clip clip(JsonElement raw) {
        if (raw == null || raw.isJsonNull()) return null;
        if (raw.isJsonPrimitive() && raw.getAsJsonPrimitive().isString())
            return new Clip(raw.getAsString(), true); // Original string AnimationBuilder explicitly forces looping.
        if (raw.isJsonArray()) {
            if (raw.getAsJsonArray().size() != 1) throw new UnsupportedOperationException("Queued Gecko animation builders are not supported");
            return clip(raw.getAsJsonArray().get(0));
        }
        JsonObject value = object(raw, "anim");
        if (!value.has("name")) throw new UnsupportedOperationException("Conditional animation providers are not supported");
        return new Clip(text(value, "name", ""), optionalBoolean(value, "loop"));
    }
    private static MolangExpression expression(JsonElement value, String context) {
        if (value == null || !value.isJsonPrimitive() || value.getAsJsonPrimitive().isBoolean())
            throw new IllegalArgumentException(context + ": expected numeric Molang or string");
        return MolangExpression.compile(value.getAsString());
    }
    private static double scalar(JsonElement value, double fallback) {
        if (value == null) return fallback;
        double result = Double.parseDouble(value.getAsString());
        if (!Double.isFinite(result) || result < 0) throw new IllegalArgumentException("Invalid transition duration");
        return result;
    }
}
