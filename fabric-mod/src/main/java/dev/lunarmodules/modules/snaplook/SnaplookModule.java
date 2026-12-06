package dev.lunarmodules.modules.snaplook;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.LongSupplier;
import java.util.function.BooleanSupplier;
import dev.lunarmodules.modules.snaplook.CameraInput.Key;

/** SNAPLOOK's two key callbacks and complete perspective state machine. */
public final class SnaplookModule {
    public static final String ID = "SNAPLOOK";
    public static final List<String> OPTION_ORDER = List.of("thirdPersonKey", "forwardPersonKey",
            "smoothCamera", "snaplookToggleMode");
    public enum Mode {
        THIRD("thirdPerson", 1), FORWARD("forward", 2);
        private final String translationKey;
        private final int perspective;
        Mode(String key, int perspective) { translationKey = key; this.perspective = perspective; }
        public String translationKey() { return translationKey; }
        public int perspective() { return perspective; }
    }
    public static final class Settings {
        public boolean enabled;
        public Key thirdPersonKey = Key.KEY_LMENU;
        public Key forwardPersonKey = Key.KEY_NONE;
        public boolean smoothCamera = true;
        public boolean snaplookToggleMode;
    }
    public interface CameraBackend {
        int perspective();
        void setPerspective(int perspective);
        void requestFullChunkRenderUpdate();
    }
    /** Portable shared C_02037 instance, implemented locally in CameraTransition. */
    public interface Transition { void start(); void stop(); }
    public record Context(boolean freelookEnabled, Key freelookKey, boolean replaying, boolean fixedToPlayer) {
        public Context { Objects.requireNonNull(freelookKey); }
        public boolean detachedReplay() { return replaying && !fixedToPlayer; }
    }
    public record State(boolean active, int savedPerspective) {}
    private final Settings settings;
    private final CameraBackend camera;
    private final Transition transition;
    private final LongSupplier milliseconds;
    private final LongSupplier nanoseconds;
    private final CameraInput.Binding thirdKey = new CameraInput.Binding();
    private final CameraInput.Binding forwardKey = new CameraInput.Binding();
    private final List<CameraInput.Callback> callbacks = new ArrayList<>();
    private boolean effectiveEnabled;
    private boolean active;
    private int savedPerspective;

    public SnaplookModule(Settings settings, CameraBackend camera, Transition sharedTransition,
                          LongSupplier milliseconds, LongSupplier nanoseconds) {
        this.settings = Objects.requireNonNull(settings);
        this.camera = Objects.requireNonNull(camera);
        transition = Objects.requireNonNull(sharedTransition, "shared Freelook C_02037 transition");
        this.milliseconds = Objects.requireNonNull(milliseconds);
        this.nanoseconds = Objects.requireNonNull(nanoseconds);
        effectiveEnabled = settings.enabled;
    }
    public Settings settings() { return settings; }
    public State state() { return new State(active, savedPerspective); }
    public boolean isEnabled() { return effectiveEnabled; }
    public void setEnabled(boolean value) { settings.enabled = value; effectiveEnabled = value; }
    /** No synthetic restore: the original owner has no disable/close callback. */
    public void setEffectiveEnabled(boolean value) { effectiveEnabled = value; }
    public CameraInput.Binding thirdKeyState() { return thirdKey; }
    public CameraInput.Binding forwardKeyState() { return forwardKey; }

    /** Registration order is third-person first, forward-person second, including equal bindings. */
    public int onKey(Key key, boolean pressed, CameraInput.Snapshot input, Context context) {
        int count = 0;
        if (thirdKey.dispatch(settings.thirdPersonKey, key, pressed, input, effectiveEnabled, true,
                milliseconds, nanoseconds,
                () -> pressed(Mode.THIRD, context),
                quick -> released(Mode.THIRD, quick, () -> input.physicalKeyDown().test(settings.forwardPersonKey)))) count++;
        if (forwardKey.dispatch(settings.forwardPersonKey, key, pressed, input, effectiveEnabled, true,
                milliseconds, nanoseconds,
                () -> pressed(Mode.FORWARD, context),
                quick -> released(Mode.FORWARD, quick, () -> input.physicalKeyDown().test(settings.thirdPersonKey)))) count++;
        return count;
    }
    private void pressed(Mode mode, Context context) {
        activate(mode, context);
        callbacks.add(new CameraInput.Callback(ID, optionKey(mode), true, false));
    }
    private void released(Mode mode, boolean quickRelease, BooleanSupplier otherPhysicalKeyDown) {
        if (!settings.snaplookToggleMode && !otherPhysicalKeyDown.getAsBoolean()) restore();
        callbacks.add(new CameraInput.Callback(ID, optionKey(mode), false, quickRelease));
    }
    private static String optionKey(Mode mode) { return mode == Mode.THIRD ? "thirdPersonKey" : "forwardPersonKey"; }
    public void replayKeyCallback(Mode mode, boolean press, boolean quickRelease,
                                  Context context, boolean otherPhysicalKeyDown) {
        if (press) pressed(mode, context); else released(mode, quickRelease, () -> otherPhysicalKeyDown);
    }
    public List<CameraInput.Callback> drainKeyCallbacks() {
        List<CameraInput.Callback> result = List.copyOf(callbacks); callbacks.clear(); return result;
    }

    private void activate(Mode mode, Context context) {
        if (context.freelookEnabled() && (context.freelookKey() == settings.thirdPersonKey
                || context.freelookKey() == settings.forwardPersonKey)) return;
        if (context.detachedReplay()) return;
        if (settings.snaplookToggleMode) {
            if (active) {
                if (camera.perspective() != mode.perspective()) {
                    camera.setPerspective(mode.perspective());
                    camera.requestFullChunkRenderUpdate();
                } else restore();
            } else {
                active = true;
                savedPerspective = camera.perspective();
                camera.setPerspective(mode.perspective());
                camera.requestFullChunkRenderUpdate();
                if (settings.smoothCamera) transition.start();
            }
        } else {
            if (!active) { savedPerspective = camera.perspective(); active = true; }
            camera.setPerspective(mode.perspective());
            camera.requestFullChunkRenderUpdate();
            if (settings.smoothCamera) transition.start();
        }
    }
    private void restore() {
        active = false;
        camera.setPerspective(savedPerspective);
        camera.requestFullChunkRenderUpdate();
        transition.stop();
    }

    public Map<String, Object> save() {
        Map<String, Object> options = new LinkedHashMap<>();
        if (settings.thirdPersonKey != Key.KEY_LMENU) options.put("thirdPersonKey", settings.thirdPersonKey.name());
        if (settings.forwardPersonKey != Key.KEY_NONE) options.put("forwardPersonKey", settings.forwardPersonKey.name());
        if (!settings.smoothCamera) options.put("smoothCamera", false);
        if (settings.snaplookToggleMode) options.put("snaplookToggleMode", true);
        Map<String, Object> root = new LinkedHashMap<>();
        if (settings.enabled) root.put("enabled", true);
        if (!options.isEmpty()) root.put("options", options);
        return root;
    }
    /** C_02768 is migration index 11: only versions below 12 run it. */
    public static Map<String, Object> migrateLegacyOptions(int version, Map<String, ?> options) {
        Map<String, Object> result = new LinkedHashMap<>(options);
        if (version < 12 && options.get("snaplookKey") != null) {
            if (Objects.equals(options.get("mode"), "Forward")) {
                result.put("forwardPersonKey", options.get("snaplookKey"));
                result.put("thirdPersonKey", "KEY_NONE");
            } else {
                result.put("thirdPersonKey", options.get("snaplookKey"));
                result.put("forwardPersonKey", "KEY_NONE");
            }
        }
        return result;
    }
    public List<String> load(Map<String, ?> root) {
        Objects.requireNonNull(root);
        List<String> errors = new ArrayList<>();
        settings.enabled = bool(root, "enabled", false, settings.enabled, errors);
        effectiveEnabled = settings.enabled;
        Map<String, Object> options = new LinkedHashMap<>();
        if (root.get("options") instanceof Map<?, ?> map) for (var entry : map.entrySet()) {
            if (entry.getKey() instanceof String key) options.put(key, entry.getValue());
        }
        int version = root.get("version") instanceof Number n ? n.intValue() : 0;
        options = migrateLegacyOptions(version, options);
        settings.thirdPersonKey = key(options, "thirdPersonKey", Key.KEY_LMENU, settings.thirdPersonKey, errors);
        settings.forwardPersonKey = key(options, "forwardPersonKey", Key.KEY_NONE, settings.forwardPersonKey, errors);
        settings.smoothCamera = bool(options, "smoothCamera", true, settings.smoothCamera, errors);
        settings.snaplookToggleMode = bool(options, "snaplookToggleMode", false, settings.snaplookToggleMode, errors);
        return List.copyOf(errors);
    }
    public void resetSettings() { load(Map.of()); }
    private static Key key(Map<?, ?> map, String key, Key fallback, Key current, List<String> errors) {
        Object value = map.get(key);
        if (value == null) return fallback;
        try { return Key.parse((String) value); } catch (RuntimeException ex) { errors.add(key); return current; }
    }
    private static boolean bool(Map<?, ?> map, String key, boolean fallback, boolean current, List<String> errors) {
        Object value = map.get(key);
        if (value == null) return fallback;
        if (value instanceof Boolean b) return b;
        errors.add(key); return current;
    }
}
