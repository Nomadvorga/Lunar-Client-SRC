package dev.lunarmodules.modules.freelook;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.LongSupplier;
import dev.lunarmodules.modules.freelook.CameraInput.Key;

/** Recovered FREELOOK owner; see evidence/source/Freelook.java and original javap. */
public final class FreelookModule {
    public static final String ID = "FREELOOK";
    public static final List<String> OPTION_ORDER = List.of("mode", "invertPitch", "invertYaw",
            "toggleKeyFreelook", "smoothCamera", "freelook");

    public enum Mode {
        THIRD("thirdPerson", 1), FORWARD("forward", 2), FIRST("firstPerson", 0);
        private final String translationKey;
        private final int perspective;
        Mode(String key, int perspective) { this.translationKey = key; this.perspective = perspective; }
        public String translationKey() { return translationKey; }
        public int perspective() { return perspective; }
    }

    public static final class Settings {
        public boolean enabled = true;
        public Mode mode = Mode.THIRD;
        public boolean invertYaw;
        public boolean invertPitch;
        public boolean toggleKeyFreelook;
        public boolean smoothCamera = true;
        public Key freelook = Key.KEY_LMENU;
    }

    /** Only actual game settings and renderer invalidation cross this boundary. */
    public interface CameraBackend {
        int perspective();
        void setPerspective(int perspective);
        void requestFullChunkRenderUpdate();
    }

    public record Player(double yaw, double pitch, boolean emoteOwnsPerspective,
                         boolean emoteForcedThirdPerson) {}
    public record Replay(boolean replaying, boolean fixedToPlayer) {
        public boolean detached() { return replaying && !fixedToPlayer; }
    }
    /** Keep the unidentified original version predicate as an explicit input. */
    public record Version(boolean predicateOICOHIHIOROHRIRIIHCHOCOHHCCHOH) {}
    public record State(boolean active, float yaw, float pitch, int savedPerspective) {}

    private final Settings settings;
    private final CameraBackend camera;
    private final CameraTransition transition;
    private final LongSupplier milliseconds;
    private final LongSupplier nanoseconds;
    private final CameraInput.Binding binding = new CameraInput.Binding();
    private final List<CameraInput.Callback> callbacks = new ArrayList<>();
    private boolean effectiveEnabled;
    private boolean active;
    private float yaw;
    private float pitch;
    private int savedPerspective;

    public FreelookModule(Settings settings, CameraBackend camera, CameraTransition sharedTransition,
                          LongSupplier milliseconds, LongSupplier nanoseconds) {
        this.settings = Objects.requireNonNull(settings);
        this.camera = Objects.requireNonNull(camera);
        transition = Objects.requireNonNull(sharedTransition, "shared 650 ms transition");
        this.milliseconds = Objects.requireNonNull(milliseconds);
        this.nanoseconds = Objects.requireNonNull(nanoseconds);
        effectiveEnabled = settings.enabled;
    }
    public Settings settings() { return settings; }
    public State state() { return new State(active, yaw, pitch, savedPerspective); }
    public boolean isActive() { return active; }
    public boolean isEnabled() { return effectiveEnabled; }
    public CameraTransition transition() { return transition; }
    public CameraInput.Binding keyState() { return binding; }
    /** Base listener enablement has no owner cleanup callback. Do not silently stop here. */
    public void setEffectiveEnabled(boolean enabled) { effectiveEnabled = enabled; }
    public void setEnabled(boolean enabled) { settings.enabled = enabled; effectiveEnabled = enabled; }

    public boolean onKey(Key key, boolean pressed, CameraInput.Snapshot input, Player player, Replay replay) {
        return binding.dispatch(settings.freelook, key, pressed, input, effectiveEnabled, true,
                milliseconds, nanoseconds,
                () -> keyPressed(player, replay), this::keyReleased);
    }

    private void keyPressed(Player player, Replay replay) {
        if (!active) start(player, replay); else binding.clearPressTimestamp();
        callbacks.add(new CameraInput.Callback(ID, "freelook", true, false));
    }
    private void keyReleased(boolean quickRelease) {
        if (!settings.toggleKeyFreelook || !quickRelease) stop();
        callbacks.add(new CameraInput.Callback(ID, "freelook", false, quickRelease));
    }
    /** C_03455 replays callbacks directly, even when the module is disabled. */
    public void replayKeyCallback(boolean press, boolean quickRelease, Player player, Replay replay) {
        if (press) keyPressed(player, replay); else keyReleased(quickRelease);
    }
    /** Callback payloads for the shared recording layer; draining does not alter key state. */
    public List<CameraInput.Callback> drainKeyCallbacks() {
        List<CameraInput.Callback> result = List.copyOf(callbacks); callbacks.clear(); return result;
    }

    private void start(Player player, Replay replay) {
        if (player == null || replay.detached()) return;
        active = true;
        yaw = (float) player.yaw();
        pitch = (float) player.pitch();
        savedPerspective = camera.perspective();
        if (player.emoteOwnsPerspective() && player.emoteForcedThirdPerson()) savedPerspective = 0;
        camera.setPerspective(settings.mode.perspective());
        if (settings.smoothCamera) transition.start();
    }
    private void stop() {
        camera.setPerspective(savedPerspective);
        active = false;
        camera.requestFullChunkRenderUpdate();
        transition.stop();
    }
    /** Exact C_04429.C_04430 hook; its native emission point is external. */
    public void onScreenLifecycleEvent() { if (effectiveEnabled && active) stop(); }

    /** Returns whether to cancel the original C_04549 rotation event. */
    public boolean onRotationInput(float deltaYaw, float deltaPitch, Version version, Replay replay) {
        if (!effectiveEnabled || !active || replay.detached()) return false;
        yaw = yaw + deltaYaw * (settings.invertYaw ? -1 : 1) / 8.0F;
        if (version.predicateOICOHIHIOROHRIRIIHCHOCOHHCCHOH()) {
            pitch = pitch + deltaPitch * (settings.invertPitch ? -1 : 1) / 8.0F;
        } else {
            pitch = pitch + deltaPitch * (settings.invertPitch ? 1 : -1) / 8.0F;
        }
        if (Math.abs(pitch) > 90.0F) pitch = pitch > 0.0F ? 90.0F : -90.0F;
        camera.requestFullChunkRenderUpdate();
        yaw = wrapYaw(yaw);
        return true;
    }
    /** C_04450 is cancelled while active, independently of the replay predicate. */
    public boolean cancelSecondaryInput() { return effectiveEnabled && active; }
    public static float wrapYaw(float value) {
        // Retain repeated float additions/subtractions; % would change rounding and the 360 endpoint.
        if (value < 0.0F) while (value < 0.0F) value += 360.0F;
        else if (value > 360.0F) while (value > 360.0F) value -= 360.0F;
        return value;
    }

    /** Native emote consumer C_01842.m_08177, after its player/ownership checks. */
    public boolean shouldRestoreEmoteFirstPerson() { return !active; }

    /** Structured option values; caller supplies the original translated/capitalized enum IDs. */
    public Map<String, Object> save(Function<Mode, String> modeIdentifiers) {
        Map<String, Object> options = new LinkedHashMap<>();
        if (settings.mode != Mode.THIRD) options.put("mode", Objects.requireNonNull(modeIdentifiers.apply(settings.mode)));
        if (settings.invertPitch) options.put("invertPitch", true);
        if (settings.invertYaw) options.put("invertYaw", true);
        if (settings.toggleKeyFreelook) options.put("toggleKeyFreelook", true);
        if (!settings.smoothCamera) options.put("smoothCamera", false);
        if (settings.freelook != Key.KEY_LMENU) options.put("freelook", settings.freelook.name());
        Map<String, Object> root = new LinkedHashMap<>();
        if (!settings.enabled) root.put("enabled", false);
        if (!options.isEmpty()) root.put("options", options);
        return root;
    }

    public List<String> load(Map<String, ?> root, Function<Mode, String> modeIdentifiers) {
        Objects.requireNonNull(root); Objects.requireNonNull(modeIdentifiers);
        List<String> errors = new ArrayList<>();
        settings.enabled = bool(root, "enabled", true, settings.enabled, errors);
        effectiveEnabled = settings.enabled;
        Map<?, ?> options = root.get("options") instanceof Map<?, ?> map ? map : Map.of();
        Object mode = options.get("mode");
        if (mode == null) settings.mode = Mode.THIRD;
        else {
            Mode decoded = null;
            for (Mode candidate : Mode.values()) if (Objects.equals(modeIdentifiers.apply(candidate), mode)) decoded = candidate;
            if (decoded == null) errors.add("mode"); else settings.mode = decoded;
        }
        settings.invertPitch = bool(options, "invertPitch", false, settings.invertPitch, errors);
        settings.invertYaw = bool(options, "invertYaw", false, settings.invertYaw, errors);
        settings.toggleKeyFreelook = bool(options, "toggleKeyFreelook", false, settings.toggleKeyFreelook, errors);
        settings.smoothCamera = bool(options, "smoothCamera", true, settings.smoothCamera, errors);
        Object key = options.get("freelook");
        if (key == null) settings.freelook = Key.KEY_LMENU;
        else try { settings.freelook = Key.parse((String) key); } catch (RuntimeException ex) { errors.add("freelook"); }
        return List.copyOf(errors);
    }
    public void resetSettings() { load(Map.of(), Mode::translationKey); }
    private static boolean bool(Map<?, ?> map, String key, boolean fallback, boolean current, List<String> errors) {
        Object value = map.get(key);
        if (value == null) return fallback;
        if (value instanceof Boolean b) return b;
        errors.add(key); return current;
    }
}
