package dev.renderhud.cosmetics.model;

import dev.renderhud.cosmetics.model.CosmeticModel.Bone;
import dev.renderhud.cosmetics.model.CosmeticModel.Vec3;
import dev.renderhud.cosmetics.model.GeckoAnimationDecoder.Animation;
import dev.renderhud.cosmetics.model.GeckoAnimationDecoder.BoneAnimation;
import dev.renderhud.cosmetics.model.GeckoAnimationDecoder.Track;
import dev.renderhud.cosmetics.model.GeckoStateMachine.Clip;
import dev.renderhud.cosmetics.model.GeckoStateMachine.Controller;
import dev.renderhud.cosmetics.model.GeckoStateMachine.State;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Stateful portable recovery of single/molang Gecko controllers, sampled once per observed render tick.
 * Keep one instance per cosmetic/player/preview/model. See RUNTIME-API.md for timing and boundaries.
 * No native biped attachment, texture upload, particle spawning or timeline execution occurs here.
 */
public final class GeckoAnimationRuntime {
    public enum Phase { STOPPED, TRANSITIONING, RUNNING }
    /** Rotation is final radians including the initial bone rotation; position remains model pixels. */
    public record Pose(Vec3 positionPixels, Vec3 rotationRadians, Vec3 scale) {
        public ModelTransform transform(Bone bone) { return ModelTransform.bone(bone, positionPixels, rotationRadians, scale); }
        public ModelTransform normalTransform() { return ModelTransform.boneNormal(rotationRadians, scale); }
    }
    public record ControllerFrame(String name, String animation, Phase phase, double animationTick,
                                  double transitionTick, double transitionLengthTicks) {}
    public record Frame(double lifeTick, Map<String, Pose> poses, List<ControllerFrame> controllers,
                        Set<String> ignoredAnimationBones, List<String> boundaries) {
        public Frame {
            poses = Collections.unmodifiableMap(new LinkedHashMap<>(poses)); controllers = List.copyOf(controllers);
            ignoredAnimationBones = Collections.unmodifiableSet(new LinkedHashSet<>(ignoredAnimationBones));
            boundaries = List.copyOf(boundaries);
        }
        public Pose pose(Bone bone) {
            Pose pose = poses.get(bone.name());
            if (pose == null) throw new IllegalArgumentException("Bone not in this runtime: " + bone.name());
            return pose;
        }
        public ModelTransform transform(Bone bone) { return pose(bone).transform(bone); }
        public ModelTransform normalTransform(Bone bone) { return pose(bone).normalTransform(); }
    }

    private static final Track EMPTY = new Track(List.of());
    private static final BoneAnimation NO_CHANNELS = new BoneAnimation(EMPTY, EMPTY, EMPTY);
    private final CosmeticModel model;
    private final GeckoAnimationSampler sampler = new GeckoAnimationSampler();
    private final Map<String, Animation> clips;
    private final GeckoStateMachine.Program program;
    private final List<Playback> controllers;
    private final Map<String, Saved> saved = new LinkedHashMap<>();
    private final MolangExpression.Session expressionSession = new MolangExpression.Session(MolangExpression.Queries.of(Map.of()));
    private Frame lastFrame;
    private double resetSpeedTicks = 1; // Embedded AnimationData default.

    public GeckoAnimationRuntime(CosmeticModel model, Map<String, Animation> animations, GeckoStateMachine machine) {
        this(model, animations, new GeckoStateMachine.Program(machine));
    }

    public GeckoAnimationRuntime(CosmeticModel model, Map<String, Animation> animations, GeckoStateMachine.Program program) {
        this.program = program;
        GeckoStateMachine machine = program.machine();
        this.model = model; this.clips = Map.copyOf(animations);
        Set<String> requested = new LinkedHashSet<>();
        for (Controller controller : machine.controllers()) for (State state : controller.states())
            for (Clip clip : program.queue(state)) requested.add(clip.name());
        for (String name : requested) {
            Animation animation = animations.get(name);
            if (animation == null) throw new IllegalArgumentException("Missing selected animation: " + name);
            for (String feature : animation.unsupportedFeatures())
                if ((feature.startsWith("loop:") && !feature.contains("\"hold_on_last_frame\""))
                        || feature.startsWith("anim_time_update:") || feature.startsWith("blend_weight:"))
                    throw new UnsupportedOperationException(feature);
            for (BoneAnimation bone : animation.bones().values()) {
                sampler.validate(bone.rotation()); sampler.validate(bone.position()); sampler.validate(bone.scale());
            }
        }
        controllers = machine.controllers().stream().map(Playback::new).toList();
        reset();
    }

    public void reset() {
        lastFrame = null; saved.clear(); expressionSession.clear();
        for (Bone bone : model.bones().values()) saved.put(bone.name(), new Saved(rest(bone)));
        for (Playback playback : controllers) playback.reset();
    }
    public void setResetSpeedTicks(double ticks) {
        if (!Double.isFinite(ticks) || ticks < 0) throw new IllegalArgumentException("Invalid reset speed");
        resetSpeedTicks = ticks;
    }

    /**
     * lifeTick is the original monotonically increasing animation/render tick, including fractional ticks.
     * The runtime supplies query.life_time and query.anim_time in seconds; all other queries come from caller.
     * Repeated calls at the same tick return the same frame, matching Gecko's per-entity render-pass guard.
     */
    public Frame advance(double lifeTick, MolangExpression.Queries queries) {
        if (!Double.isFinite(lifeTick) || lifeTick < 0) throw new IllegalArgumentException("Invalid life tick");
        if (lastFrame != null) {
            if (lifeTick < lastFrame.lifeTick()) throw new IllegalArgumentException("Clock moved backwards; reset the cosmetic runtime");
            if (lifeTick == lastFrame.lifeTick()) return lastFrame;
        }
        expressionSession.inputs(queries);
        Map<String, Pose> output = new LinkedHashMap<>();
        for (var entry : saved.entrySet()) output.put(entry.getKey(), entry.getValue().pose());
        Map<String, boolean[]> dirty = new LinkedHashMap<>();
        model.bones().keySet().forEach(name -> dirty.put(name, new boolean[3]));
        Set<String> ignored = new LinkedHashSet<>();
        List<String> boundaries = new ArrayList<>();
        List<ControllerFrame> statuses = new ArrayList<>();
        for (Playback playback : controllers) {
            playback.advance(lifeTick, expressionSession, output, dirty, ignored, boundaries);
            statuses.add(new ControllerFrame(playback.definition.name(), playback.clip == null ? null : playback.clip.name(),
                    playback.phase, playback.phase == Phase.RUNNING ? playback.localTick : 0,
                    playback.phase == Phase.TRANSITIONING ? playback.localTick : 0, playback.transitionLength));
        }
        for (Bone bone : model.bones().values()) {
            Saved snapshot = saved.get(bone.name());
            Pose pose = output.get(bone.name()), rest = rest(bone);
            Vec3[] values = {pose.rotationRadians(), pose.positionPixels(), pose.scale()};
            Vec3[] defaults = {rest.rotationRadians(), rest.positionPixels(), rest.scale()};
            Vec3[] prior = {snapshot.rotation, snapshot.position, snapshot.scale};
            for (int channel = 0; channel < 3; channel++) {
                if (dirty.get(bone.name())[channel]) {
                    snapshot.running[channel] = true;
                    snapshot.set(channel, values[channel]);
                } else {
                    if (snapshot.running[channel]) { snapshot.resetTick[channel] = (float)lifeTick; snapshot.running[channel] = false; }
                    double amount = resetSpeedTicks == 0 ? 1 : Math.min((lifeTick - snapshot.resetTick[channel]) / resetSpeedTicks, 1);
                    values[channel] = blend(prior[channel], defaults[channel], amount);
                    if (amount >= 1) snapshot.set(channel, values[channel]);
                }
            }
            output.put(bone.name(), new Pose(values[1], values[0], values[2]));
        }
        lastFrame = new Frame(lifeTick, output, statuses, ignored, boundaries);
        return lastFrame;
    }

    private final class Playback {
        final Controller definition;
        Phase phase;
        Clip clip;
        Animation animation, previous;
        Map<String, Pose> snapshots;
        double offset, localTick, transitionLength;
        boolean initializing, stopped;
        List<Clip> builder = List.of();
        int nextClip;
        boolean resetPending;

        Playback(Controller definition) { this.definition = definition; }
        void reset() {
            phase = Phase.STOPPED; clip = null; animation = previous = null; snapshots = Map.of();
            offset = localTick = 0; transitionLength = definition.defaultTransitionTicks(); initializing = true; stopped = false;
            builder = List.of(); nextClip = 0; resetPending = false;
        }
        void advance(double lifeTick, MolangExpression.Queries caller, Map<String, Pose> output,
                     Map<String, boolean[]> dirty, Set<String> ignored, List<String> boundaries) {
            if (animation != null) previous = animation;
            localTick = Math.max(lifeTick - offset, 0);
            if (resetPending) { offset = lifeTick; localTick = 0; resetPending = false; }
            if (phase == Phase.TRANSITIONING && (localTick >= transitionLength || initializing)) {
                phase = Phase.RUNNING; offset = lifeTick; localTick = 0; initializing = false;
            }
            MolangExpression.Queries predicateQueries = clock(caller, lifeTick, localTick);
            State state = definition.select(predicateQueries).orElse(null);
            transitionLength = state != null && state.transitionTicks() != null
                    ? state.transitionTicks().evaluate(predicateQueries) : definition.defaultTransitionTicks();
            if (!Double.isFinite(transitionLength) || transitionLength < 0) throw new IllegalArgumentException("Invalid evaluated transition duration");
            if (state == null || state.clip() == null) { phase = Phase.STOPPED; stopped = true; return; }
            List<Clip> selected = program.queue(state);
            if (!selected.equals(builder)) {
                builder = selected; nextClip = 1;
                clip = builder.get(0); animation = clips.get(clip.name());
                snapshots = new LinkedHashMap<>(output);
                phase = Phase.TRANSITIONING; offset = lifeTick; localTick = 0; stopped = false;
            } else if (stopped) {
                // Predicate STOP can resume the same builder on its existing clock. A completed
                // nonlooping clip immediately stops again below; it is not implicitly restarted.
                phase = Phase.RUNNING; stopped = false;
            }
            if (phase == Phase.STOPPED) return;
            if (phase == Phase.TRANSITIONING && localTick == 0 && nextClip < builder.size()
                    && clip == builder.get(nextClip)) {
                nextClip++;
                snapshots = new LinkedHashMap<>(output);
            }
            boolean sampleRunning = phase == Phase.RUNNING;
            if (phase == Phase.RUNNING && localTick >= animation.lengthTicks()) {
                boolean loop = clip.loopOverride() != null ? clip.loopOverride() : animation.loop();
                if (!loop) {
                    if (nextClip >= builder.size()) { phase = Phase.STOPPED; stopped = true; return; }
                    // Original switches to the queue head and samples it at the OLD tick on this frame.
                    // The next observed frame resets the clock and polls/snapshots only if transitioning.
                    previous = animation; clip = builder.get(nextClip); animation = clips.get(clip.name());
                    phase = Phase.TRANSITIONING; resetPending = true;
                } else {
                // Gecko resets to the current observed tick; overshoot is discarded, not modulo duration.
                offset = lifeTick; localTick = 0;
                }
            }
            MolangExpression.Queries context = clock(caller, lifeTick, localTick);
            for (String name : animation.bones().keySet()) if (!model.bones().containsKey(name)) ignored.add(name);
            if (!animation.events().isEmpty()) boundaries.add(definition.name() + ": sound/particle/timeline events are retained, not dispatched");
            for (String feature : animation.unsupportedFeatures())
                if (feature.startsWith("loop:") || feature.startsWith("override_previous_animation:"))
                    boundaries.add(definition.name() + ": original loader coerces loop strings to boolean and ignores override_previous_animation: " + feature);
            for (Bone bone : model.bones().values()) {
                BoneAnimation channels = animation.bones().getOrDefault(bone.name(), NO_CHANNELS);
                BoneAnimation old = previous == null ? NO_CHANNELS : previous.bones().getOrDefault(bone.name(), NO_CHANNELS);
                Track[] tracks = {channels.rotation(), channels.position(), channels.scale()};
                Track[] oldTracks = {old.rotation(), old.position(), old.scale()};
                Pose pose = output.get(bone.name()), rest = rest(bone), snapshot = snapshots.getOrDefault(bone.name(), pose);
                Vec3[] values = {pose.rotationRadians(), pose.positionPixels(), pose.scale()};
                Vec3[] defaults = {rest.rotationRadians(), rest.positionPixels(), rest.scale()};
                Vec3[] starts = {snapshot.rotationRadians(), snapshot.positionPixels(), snapshot.scale()};
                for (int channel = 0; channel < 3; channel++) {
                    if (!sampleRunning) {
                        if (!tracks[channel].keyframes().isEmpty()) {
                            Vec3 target = sampler.transitionTarget(tracks[channel], localTick, channel == 0, context).orElseThrow();
                            Vec3 start = channel == 0 ? starts[channel].subtract(defaults[channel]) : starts[channel];
                            double amount = localTick >= transitionLength ? 1 : GeckoEasing.ease(state.transitionEasing(),
                                    localTick / transitionLength, state.transitionArgs());
                            values[channel] = blend(start, target, amount);
                        } else if (!oldTracks[channel].keyframes().isEmpty()) {
                            double amount = localTick >= transitionLength ? 1 : GeckoEasing.ease(state.transitionEasing(),
                                    localTick / transitionLength, state.transitionArgs());
                            values[channel] = blend(starts[channel], defaults[channel], amount);
                        } else continue;
                    } else {
                        if (tracks[channel].keyframes().isEmpty()) continue;
                        values[channel] = sampler.sample(tracks[channel], localTick, channel == 0, context, state.transitionArgs()).orElseThrow();
                    }
                    if (channel == 0) values[channel] = values[channel].add(defaults[channel]);
                    dirty.get(bone.name())[channel] = true;
                }
                output.put(bone.name(), new Pose(values[1], values[0], values[2]));
            }
        }
    }

    private static MolangExpression.Queries clock(MolangExpression.Queries caller, double lifeTick, double animationTick) {
        return new MolangExpression.MutableQueries() {
            @Override public double lightLevel(boolean firstFlag, boolean secondFlag) { return caller.lightLevel(firstFlag, secondFlag); }
            @Override public double get(String name) {
                return switch (name) {
                    case "query.life_time" -> lifeTick / GeckoAnimationDecoder.TICKS_PER_SECOND;
                    case "query.anim_time" -> animationTick / GeckoAnimationDecoder.TICKS_PER_SECOND;
                    default -> caller.get(name);
                };
            }
            @Override public void assign(String name, double value) {
                if (!(caller instanceof MolangExpression.MutableQueries mutable))
                    throw new UnsupportedOperationException("Persistent Molang assignment requires Session: " + name);
                mutable.assign(name, value);
            }
            @Override public Double find(String name) {
                if (name.equals("query.life_time") || name.equals("query.anim_time")) return get(name);
                return caller.find(name);
            }
        };
    }
    private static Pose rest(Bone bone) { return new Pose(Vec3.ZERO, bone.rotationRadians(), Vec3.ONE); }
    private static Vec3 blend(Vec3 from, Vec3 to, double amount) {
        return GeckoAnimationSampler.floats(amount >= 1 ? to : from.add(to.subtract(from).multiply(amount)));
    }
    private static final class Saved {
        Vec3 rotation, position, scale;
        boolean[] running = {true, true, true};
        double[] resetTick = new double[3];
        Saved(Pose pose) { rotation = pose.rotationRadians(); position = pose.positionPixels(); scale = pose.scale(); }
        Pose pose() { return new Pose(position, rotation, scale); }
        void set(int channel, Vec3 value) {
            switch (channel) { case 0 -> rotation = value; case 1 -> position = value; case 2 -> scale = value; default -> throw new AssertionError(); }
        }
    }
}
