package dev.lunarmodules.modules.zoom;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.BooleanSupplier;
import java.util.function.LongSupplier;
import dev.lunarmodules.modules.zoom.CameraInput.Key;

/** Portable ZOOM owner and its recovered recording/playback consumers. */
public final class ZoomModule {
    public static final String ID = "ZOOM";
    public static final List<String> OPTION_ORDER = List.of("zoomKeybind", "toggleKeyZoom", "smoothCamera",
            "smoothZoom", "variableZoom", "zoomScrollSpeed", "zoomDivisor", "cameraSensitivity");
    public static final class Settings {
        public boolean enabled = true;
        public Key zoomKeybind = Key.KEY_C;
        public boolean smoothCamera = true;
        public boolean smoothZoom = true;
        public boolean variableZoom;
        public boolean toggleKeyZoom;
        private float zoomScrollSpeed = 1.0F;
        private int zoomDivisor = 4;
        private float cameraSensitivity = 1.0F;
        public float zoomScrollSpeed() { return zoomScrollSpeed; }
        public int zoomDivisor() { return zoomDivisor; }
        public float cameraSensitivity() { return cameraSensitivity; }
        /** UI/programmatic setters clamp; config decoding below rejects out-of-range values. */
        public void setZoomScrollSpeed(float value) { zoomScrollSpeed = clampOption(value, 0.25F, 5.0F); }
        public void setZoomDivisor(int value) { zoomDivisor = Math.max(2, Math.min(value, 10)); }
        public void setZoomDivisor(double value) { setZoomDivisor((int) Math.round(value)); }
        public void setCameraSensitivity(float value) { cameraSensitivity = clampOption(value, 0.1F, 2.0F); }
        private static float clampOption(float value, float min, float max) {
            if (Float.compare(value, min) < 0) value = min;
            if (Float.compare(value, max) > 0) value = max;
            return value;
        }
    }

    /** Native optional key identity is never replaced with a fabricated zoom key. */
    public interface NativeKey { boolean isDown(); void setPressed(boolean pressed); }
    public interface CameraBackend {
        boolean smoothCamera();
        void setSmoothCamera(boolean enabled);
        void requestFullChunkRenderUpdate();
        Optional<NativeKey> nativeZoomKey();
    }
    /** externalZooming is the exact optional C_00646.getConfig().isZooming query. */
    public record Context(boolean screenOpen, boolean replaying, BooleanSupplier externalZooming) {
        public Context { Objects.requireNonNull(externalZooming); }
        public boolean permitsFovAndScroll() { return !screenOpen || replaying; }
    }
    /** Retains C_04466's complete payload while mutating only its FOV member. */
    public static final class FovEvent {
        private float fov;
        private final float partialTicks;
        private final float handFovPrevious;
        private final float handFov;
        public FovEvent(float fov, float partialTicks, float handFovPrevious, float handFov) {
            this.fov = fov; this.partialTicks = partialTicks;
            this.handFovPrevious = handFovPrevious; this.handFov = handFov;
        }
        public float fov() { return fov; }
        public float partialTicks() { return partialTicks; }
        public float handFovPrevious() { return handFovPrevious; }
        public float handFov() { return handFov; }
        public void setFov(float value) { fov = value; }
    }
    public record State(boolean active, boolean applied, float scrollMultiplier, float previousSmoothed,
                        float smoothed, boolean savedSmoothCamera, boolean finalRenderUpdateSent) {}
    public record RecordedZoom(long tick, boolean down) {}

    private final Settings settings;
    private final CameraBackend camera;
    private final LongSupplier milliseconds;
    private final LongSupplier nanoseconds;
    private final CameraInput.Binding binding = new CameraInput.Binding();
    private final List<CameraInput.Callback> callbacks = new ArrayList<>();
    private boolean effectiveEnabled;
    private float scrollMultiplier = 1.0F;
    // These fields really begin at zero, not one. Their first tick is observable.
    private float smoothed;
    private float previousSmoothed;
    private boolean applied;
    private boolean savedSmoothCamera;
    private boolean finalRenderUpdateSent;
    private boolean active;
    private boolean recordedZoomDown;

    public ZoomModule(Settings settings, CameraBackend camera, LongSupplier milliseconds, LongSupplier nanoseconds) {
        this.settings = Objects.requireNonNull(settings);
        this.camera = Objects.requireNonNull(camera);
        this.milliseconds = Objects.requireNonNull(milliseconds);
        this.nanoseconds = Objects.requireNonNull(nanoseconds);
        effectiveEnabled = settings.enabled;
    }
    public Settings settings() { return settings; }
    public boolean isEnabled() { return effectiveEnabled; }
    public boolean isActive() { return active; }
    /** Generated source setter: no enable, key-dispatch or interpolation side effects. */
    public void setActive(boolean value) { active = value; }
    public void setEnabled(boolean value) { settings.enabled = value; effectiveEnabled = value; }
    public void setEffectiveEnabled(boolean value) { effectiveEnabled = value; }
    public CameraInput.Binding keyState() { return binding; }
    public State state() { return new State(active, applied, scrollMultiplier, previousSmoothed,
            smoothed, savedSmoothCamera, finalRenderUpdateSent); }

    public boolean onKey(Key key, boolean pressed, CameraInput.Snapshot input) {
        return binding.dispatch(settings.zoomKeybind, key, pressed, input, effectiveEnabled, false,
                milliseconds, nanoseconds, this::keyPressed, this::keyReleased);
    }
    private void keyPressed() {
        if (!active) active = true; else binding.clearPressTimestamp();
        callbacks.add(new CameraInput.Callback(ID, "zoomKeybind", true, false));
    }
    private void keyReleased(boolean quickRelease) {
        if (!settings.toggleKeyZoom || !quickRelease) active = false;
        callbacks.add(new CameraInput.Callback(ID, "zoomKeybind", false, quickRelease));
    }
    public void replayKeyCallback(boolean press, boolean quickRelease) {
        if (press) keyPressed(); else keyReleased(quickRelease);
    }
    public List<CameraInput.Callback> drainKeyCallbacks() {
        List<CameraInput.Callback> result = List.copyOf(callbacks); callbacks.clear(); return result;
    }

    /** C_04508 tick; the target follows applied state, not the requested key state. */
    public void onTick() {
        if (!effectiveEnabled || !settings.smoothZoom) return;
        float target = 1.0F;
        double inverseDivisor = 1.0 / effectiveDivisor();
        if (applied) target = (float) inverseDivisor;
        previousSmoothed = smoothed;
        smoothed = smoothed + (target - smoothed) * 0.75F;
    }
    /** C_04429.C_04430 clears only the requested state. */
    public void onScreenLifecycleEvent() { if (effectiveEnabled) active = false; }
    /** C_04410: do not reset previousSmoothed, applied, or the scroll multiplier. */
    public void onScreenChanged() { if (effectiveEnabled && applied && !active) smoothed = 1.0F; }
    /** C_04468 suppresses an existing native key even while a GUI is open. */
    public void onBeforeFov() {
        if (effectiveEnabled) camera.nativeZoomKey().ifPresent(key -> key.setPressed(false));
    }

    /** C_04467: native camera state mutations stay in their original order. */
    public void onFov(FovEvent event, Context context) {
        if (!effectiveEnabled || !context.permitsFovAndScroll()) return;
        boolean external = context.externalZooming().getAsBoolean();
        if (active) {
            if (!applied) {
                applied = true;
                finalRenderUpdateSent = false;
                if (!external) savedSmoothCamera = camera.smoothCamera();
                camera.requestFullChunkRenderUpdate();
            }
            if (settings.smoothCamera && !external) camera.setSmoothCamera(true);
            float fov = event.fov();
            // Original repeats this query rather than reusing the saved entry predicate.
            if (context.externalZooming().getAsBoolean()) fov *= 4.0F;
            if (settings.smoothZoom) fov *= lerp(previousSmoothed, smoothed, event.partialTicks());
            else fov /= effectiveDivisor();
            event.setFov(fov);
        } else {
            if (applied) {
                applied = false;
                if (!external) camera.setSmoothCamera(savedSmoothCamera);
                camera.requestFullChunkRenderUpdate();
                scrollMultiplier = 1.0F;
            }
            if (settings.smoothZoom) {
                if (smoothed != 1.0F) {
                    event.setFov(event.fov() * lerp(previousSmoothed, smoothed, event.partialTicks()));
                    camera.requestFullChunkRenderUpdate();
                } else if (!finalRenderUpdateSent) {
                    camera.requestFullChunkRenderUpdate();
                    finalRenderUpdateSent = true;
                }
            }
        }
    }

    /** Returns the C_04451 cancellation decision; zero and NaN scroll both take the positive branch. */
    public boolean onScroll(double wheelDelta, Context context) {
        if (!effectiveEnabled || !applied || !settings.variableZoom || !context.permitsFovAndScroll()) return false;
        float step = wheelDelta < 0.0 ? -1.0F : 1.0F;
        step *= settings.zoomScrollSpeed();
        scrollMultiplier = (float) Math.max(1.4 / settings.zoomDivisor(),
                Math.min(scrollMultiplier + step * 0.5, 10.0));
        camera.requestFullChunkRenderUpdate();
        return true;
    }
    public float effectiveDivisor() { return settings.zoomDivisor() * (settings.variableZoom ? scrollMultiplier : 1.0F); }
    /** m_17897: deliberately ignores the exit interpolation when active is false. */
    public float scaleFactor(float partialTicks, BooleanSupplier externalZooming) {
        float factor = 1.0F;
        if (active) {
            if (settings.smoothZoom) factor = lerp(previousSmoothed, smoothed, partialTicks);
            else factor /= effectiveDivisor();
        }
        if (externalZooming.getAsBoolean()) factor *= 4.0F;
        return factor;
    }
    /** Raw source getter; the unavailable native consumer determines mouse application. */
    public float cameraSensitivity() { return settings.cameraSensitivity(); }
    public static float lerp(float previous, float current, float alpha) {
        return alpha >= 1.0F ? current : (alpha <= 0.0F ? previous : previous + (current - previous) * alpha);
    }

    /** Zoom branch of C_03687.m_19751, called in the native C_04468 phase. */
    public void applyRecordedZoom(boolean fixedToPlayer, boolean recordedDown) {
        boolean down = fixedToPlayer && recordedDown;
        if (effectiveEnabled) active = down;
        else camera.nativeZoomKey().ifPresent(key -> key.setPressed(down));
    }
    /** Zoom branch of C_03631: initial/forced packet or state change, with a persistent cache. */
    public Optional<RecordedZoom> recordZoomKey(long tick, boolean forceFrame) {
        boolean down = effectiveEnabled ? active : camera.nativeZoomKey().map(NativeKey::isDown).orElse(false);
        if (forceFrame || down != recordedZoomDown) {
            recordedZoomDown = down;
            return Optional.of(new RecordedZoom(tick, down));
        }
        return Optional.empty();
    }

    public Map<String, Object> save() {
        Map<String, Object> options = new LinkedHashMap<>();
        if (settings.zoomKeybind != Key.KEY_C) options.put("zoomKeybind", settings.zoomKeybind.name());
        if (settings.toggleKeyZoom) options.put("toggleKeyZoom", true);
        if (!settings.smoothCamera) options.put("smoothCamera", false);
        if (!settings.smoothZoom) options.put("smoothZoom", false);
        if (settings.variableZoom) options.put("variableZoom", true);
        if (settings.zoomScrollSpeed() != 1.0F) options.put("zoomScrollSpeed", settings.zoomScrollSpeed());
        if (settings.zoomDivisor() != 4) options.put("zoomDivisor", settings.zoomDivisor());
        if (settings.cameraSensitivity() != 1.0F) options.put("cameraSensitivity", settings.cameraSensitivity());
        Map<String, Object> root = new LinkedHashMap<>();
        if (!settings.enabled) root.put("enabled", false);
        if (!options.isEmpty()) root.put("options", options);
        return root;
    }
    public List<String> load(Map<String, ?> root) {
        Objects.requireNonNull(root);
        List<String> errors = new ArrayList<>();
        settings.enabled = bool(root, "enabled", true, settings.enabled, errors);
        effectiveEnabled = settings.enabled;
        Map<?, ?> options = root.get("options") instanceof Map<?, ?> map ? map : Map.of();
        Object key = options.get("zoomKeybind");
        if (key == null) settings.zoomKeybind = Key.KEY_C;
        else try { settings.zoomKeybind = Key.parse((String) key); } catch (RuntimeException ex) { errors.add("zoomKeybind"); }
        settings.toggleKeyZoom = bool(options, "toggleKeyZoom", false, settings.toggleKeyZoom, errors);
        settings.smoothCamera = bool(options, "smoothCamera", true, settings.smoothCamera, errors);
        settings.smoothZoom = bool(options, "smoothZoom", true, settings.smoothZoom, errors);
        settings.variableZoom = bool(options, "variableZoom", false, settings.variableZoom, errors);
        settings.zoomScrollSpeed = floating(options, "zoomScrollSpeed", 1.0F, 0.25F, 5.0F, settings.zoomScrollSpeed(), errors);
        settings.zoomDivisor = integer(options, "zoomDivisor", 4, 2, 10, settings.zoomDivisor(), errors);
        settings.cameraSensitivity = floating(options, "cameraSensitivity", 1.0F, 0.1F, 2.0F, settings.cameraSensitivity(), errors);
        return List.copyOf(errors);
    }
    public void resetSettings() { load(Map.of()); }
    private static boolean bool(Map<?, ?> map, String key, boolean fallback, boolean current, List<String> errors) {
        Object value = map.get(key);
        if (value == null) return fallback;
        if (value instanceof Boolean b) return b;
        errors.add(key); return current;
    }
    private static float floating(Map<?, ?> map, String key, float fallback, float min, float max,
                                  float current, List<String> errors) {
        Object value = map.get(key);
        if (value == null) return fallback;
        if (value instanceof Number number) {
            float f = number.floatValue();
            if (f >= min && f <= max) return f;
        }
        errors.add(key); return current;
    }
    private static int integer(Map<?, ?> map, String key, int fallback, int min, int max,
                               int current, List<String> errors) {
        Object value = map.get(key);
        if (value == null) return fallback;
        if (value instanceof Number number) {
            int i = number.intValue();
            if (i >= min && i <= max) return i;
        }
        errors.add(key); return current;
    }
}
