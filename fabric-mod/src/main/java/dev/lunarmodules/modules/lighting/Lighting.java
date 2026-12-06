package dev.lunarmodules.modules.lighting;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Gamma override lifecycle and shader conflict flow recovered from Lighting and its consumers. */
public final class Lighting {
    public static final String ID = "LIGHTING";
    public static final float DEFAULT_BRIGHTNESS_BOOST = 1.0f, MIN_BRIGHTNESS_BOOST = 1.0f,
            MAX_BRIGHTNESS_BOOST = 10.0f, FULL_BRIGHT_GAMMA_OVERRIDE = 100.0f;

    /** Original enum names, not platform key codes; the native input service resolves these identities. */
    public enum Key {
        KEY_NONE, KEY_0, KEY_1, KEY_2, KEY_3, KEY_4, KEY_5, KEY_6, KEY_7, KEY_8, KEY_9,
        KEY_A, KEY_B, KEY_C, KEY_D, KEY_E, KEY_F, KEY_G, KEY_H, KEY_I, KEY_J, KEY_K, KEY_L,
        KEY_M, KEY_N, KEY_O, KEY_P, KEY_Q, KEY_R, KEY_S, KEY_T, KEY_U, KEY_V, KEY_W, KEY_X, KEY_Y, KEY_Z,
        KEY_RSHIFT, KEY_LSHIFT, KEY_FUNCTION, KEY_LCONTROL, KEY_RCONTROL, KEY_LCOMMAND, KEY_RCOMMAND,
        KEY_LWINDOWS, KEY_RWINDOWS, KEY_CLEAR, KEY_LMENU, KEY_RMENU, KEY_RETURN, KEY_ESCAPE, KEY_GRAVE,
        KEY_TAB, KEY_UP, KEY_BACK, KEY_LEFT, KEY_RIGHT, KEY_HOME, KEY_PGUP, KEY_PGDOWN, KEY_PG,
        KEY_END, KEY_DELETE, KEY_F1, KEY_F2, KEY_F3, KEY_F4, KEY_F5, KEY_F6, KEY_F7, KEY_F8,
        KEY_F9, KEY_F10, KEY_F11, KEY_F12, KEY_DOWN, KEY_SPACE,
        KEY_MOUSE1, KEY_MOUSE2, KEY_MOUSE3, KEY_MOUSE4, KEY_MOUSE5, KEY_MOUSE6, KEY_MOUSE7, KEY_MOUSE8,
        KEY_MOUSE9, KEY_MOUSE10, KEY_MOUSE11, KEY_MOUSE12, KEY_MOUSE13, KEY_MOUSE14, KEY_MOUSE15, KEY_MOUSE16,
        KEY_MINUS, KEY_EQUALS, KEY_LBRACKET, KEY_RBRACKET, KEY_SEMICOLON, KEY_APOSTROPHE, KEY_BACKSLASH,
        KEY_COMMA, KEY_PERIOD, KEY_SLASH, KEY_MULTIPLY, KEY_CAPITAL, KEY_NUMLOCK, KEY_SCROLL, KEY_PRINTSC,
        KEY_NUMPAD7, KEY_NUMPAD8, KEY_NUMPAD9, KEY_SUBTRACT, KEY_NUMPAD4, KEY_NUMPAD5, KEY_NUMPAD6,
        KEY_ADD, KEY_NUMPAD1, KEY_NUMPAD2, KEY_NUMPAD3, KEY_NUMPAD0, KEY_DECIMAL,
        KEY_F13, KEY_F14, KEY_F15, KEY_F16, KEY_F17, KEY_F18, KEY_F19, KEY_NUMPADEQUALS,
        KEY_NUMPADENTER, KEY_DIVIDE, KEY_PAUSE, KEY_INSERT
    }

    public record KeyBinding(Key value, boolean alt, boolean shift, boolean control) {
        public static final KeyBinding DEFAULT = new KeyBinding(Key.KEY_NONE, false, false, false);
        public KeyBinding { Objects.requireNonNull(value); }
    }
    /** Unlabelled original version predicate is intentionally retained verbatim. */
    public record VersionPredicates(boolean OIHOHIIHIRICCOIIHICHCHRRHRCIRR) { }
    public record Context(boolean worldPresent, VersionPredicates version, boolean replayPlayback,
                          boolean notificationsAvailable) {
        public Context { Objects.requireNonNull(version); }
    }
    public record ShaderPackState(boolean enabledInConfig, String shaderPack) { }
    public enum ShaderTarget { EXTERNAL_CONFIG, SHADER_INTEGRATION }
    public record Confirmation(long sequence, ShaderTarget target, String translationPath) { }
    public enum Message {
        DISABLE_IN_WORLD("disable_in_world_warning", 5000),
        DISABLE_FULL_BRIGHT_IN_WORLD("disable_full_bright_in_world_warning", 5000),
        DISABLED_AUTOMATICALLY("disabled_automatically", 3000);
        public final String translationKey;
        public final long durationMillis;
        Message(String key, long duration) { translationKey = key; durationMillis = duration; }
        public String translationPath() { return "gui.lightingMod"; }
    }
    public interface GammaOverrides {
        void setGammaOverride(float gamma);
        /** Remove the override layer, exposing the current underlying setting; do not set a guessed gamma. */
        void removeGammaOverride();
    }
    public interface Shaders {
        Optional<Boolean> externalHasShaders();
        Optional<ShaderPackState> integrationState();
        void setExternalShaderPack(String pack);
        void toggleIntegrationShaders(boolean enabled);
    }
    public interface Notification { void setDurationMillis(long duration); }
    public interface UserInterface {
        void displayLightingConfirmation(Confirmation confirmation);
        void closeScreen();
        /** May return null only on the source's null-checked automatic-disable branch. */
        Notification notify(Message message);
    }
    public record NativeServices(GammaOverrides gamma, Shaders shaders, UserInterface ui) {
        public NativeServices { Objects.requireNonNull(gamma); Objects.requireNonNull(shaders); Objects.requireNonNull(ui); }
    }
    public record Configuration(boolean enabled, boolean fullBright, float brightnessBoost, KeyBinding fullBrightToggle) {
        public Configuration { Objects.requireNonNull(fullBrightToggle); }
    }
    public record KeyInput(Key key, boolean pressed, boolean boundKeyDown, boolean shiftDown,
                           boolean controlDown, boolean altDown, boolean screenOpen, long wallClockMillis) {
        public KeyInput { Objects.requireNonNull(key); }
    }
    public record KeyState(boolean down, long lastPressMillis, Optional<Boolean> lastShortRelease) { }

    private final NativeServices services;
    private boolean enabled = true, fullBright = true, eventDeliveryAllowed = true, optionsInitialized;
    private float brightnessBoost = DEFAULT_BRIGHTNESS_BOOST;
    private KeyBinding fullBrightToggle = KeyBinding.DEFAULT;
    private Confirmation pending;
    private boolean confirmationAnswered;
    private long confirmationSequence, lastKeyPress;
    private boolean keyDown;
    private Optional<Boolean> shortRelease = Optional.empty();

    public Lighting(NativeServices services) { this.services = Objects.requireNonNull(services); }
    public boolean isEnabled() { return enabled; }
    /** C_16353: native fullbright query; independent of event subscription state. */
    public boolean isFullBrightActive() { return enabled && fullBright; }
    public boolean fullBright() { return fullBright; }
    public float brightnessBoost() { return brightnessBoost; }
    public KeyBinding fullBrightToggle() { return fullBrightToggle; }
    public Optional<Confirmation> pendingConfirmation() { return Optional.ofNullable(pending); }
    public KeyState keyState() { return new KeyState(keyDown, lastKeyPress, shortRelease); }
    public void setEventDeliveryAllowed(boolean value) { eventDeliveryAllowed = value; }

    /** C_02712.m_12599 invokes each of the two registered refresh callbacks immediately. */
    public void initializeOptions() {
        if (optionsInitialized) throw new IllegalStateException("Options already initialized");
        optionsInitialized = true;
        refreshGamma();
        refreshGamma();
    }
    public void onGameSettingsEvent() { if (enabled && eventDeliveryAllowed) refreshGamma(); }
    private void refreshGamma() {
        if (enabled) services.gamma.setGammaOverride(fullBright ? FULL_BRIGHT_GAMMA_OVERRIDE : brightnessBoost);
    }

    /** Corresponds to m_14963 after the inherited controller has published effective enablement. */
    public Optional<Confirmation> onEnablementChanged(boolean value, Context context) {
        Objects.requireNonNull(context);
        enabled = value;
        if (value) {
            boolean external = services.shaders.externalHasShaders().orElse(false);
            boolean integration = services.shaders.integrationState()
                    .map(state -> state.enabledInConfig && !"(off)".equals(state.shaderPack)).orElse(false);
            if (external || integration) {
                pending = new Confirmation(++confirmationSequence,
                        external ? ShaderTarget.EXTERNAL_CONFIG : ShaderTarget.SHADER_INTEGRATION, "gui.lightingConfirm");
                services.ui.displayLightingConfirmation(pending);
                return Optional.of(pending);
            }
            refreshGamma();
        } else {
            if (context.worldPresent && fullBright && context.version.OIHOHIIHIRICCOIIHICHCHRRHRCIRR) {
                notifyRequired(Message.DISABLE_IN_WORLD);
            }
            services.gamma.removeGammaOverride();
        }
        return Optional.empty();
    }

    public void answerConfirmation(Confirmation confirmation, boolean accept, Context context) {
        requirePending(confirmation);
        confirmationAnswered = true;
        if (!accept) onEnablementChanged(false, context);
        else {
            if (confirmation.target == ShaderTarget.EXTERNAL_CONFIG) services.shaders.setExternalShaderPack("OFF");
            else services.shaders.toggleIntegrationShaders(false);
            refreshGamma();
        }
        services.ui.closeScreen();
        if (pending != null && pending.equals(confirmation)) onConfirmationClosed(confirmation, context);
    }
    /** Called for escape/external screen replacement as well as the answered close. */
    public void onConfirmationClosed(Confirmation confirmation, Context context) {
        requirePending(confirmation);
        if (!confirmationAnswered && enabled) onEnablementChanged(false, context);
        confirmationAnswered = false;
        pending = null;
    }
    private void requirePending(Confirmation confirmation) {
        if (pending == null || !pending.equals(confirmation)) throw new IllegalStateException("No matching lighting confirmation");
    }

    public void setFullBright(boolean value, Context context) {
        Objects.requireNonNull(context);
        if (fullBright == value) return;
        fullBright = value;
        if (!value && context.worldPresent && context.version.OIHOHIIHIRICCOIIHICHCHRRHRCIRR
                && context.notificationsAvailable && !context.replayPlayback) {
            notifyRequired(Message.DISABLE_FULL_BRIGHT_IN_WORLD);
        }
        refreshGamma();
    }
    public void setBrightnessBoost(float value) {
        if (Float.compare(value, MIN_BRIGHTNESS_BOOST) < 0) value = MIN_BRIGHTNESS_BOOST;
        if (Float.compare(value, MAX_BRIGHTNESS_BOOST) > 0) value = MAX_BRIGHTNESS_BOOST;
        if (Float.compare(brightnessBoost, value) != 0) { brightnessBoost = value; refreshGamma(); }
    }
    public void setFullBrightToggle(KeyBinding value) { fullBrightToggle = Objects.requireNonNull(value); }
    /** Silent option update bypasses the fullBright warning callback, then explicitly refreshes gamma. */
    public void onFullBrightTogglePressed() { fullBright = !fullBright; refreshGamma(); }

    /** C_02690/C_02754: this binding has no owning-module gate and is active while Lighting is disabled. */
    public boolean onKeyInput(KeyInput input) {
        Objects.requireNonNull(input);
        if (input.key != fullBrightToggle.value || input.screenOpen) return false;
        boolean modifiers = (!fullBrightToggle.shift || input.shiftDown)
                && (!fullBrightToggle.control || input.controlDown) && (!fullBrightToggle.alt || input.altDown);
        if (input.boundKeyDown && modifiers && input.pressed) {
            lastKeyPress = input.wallClockMillis; keyDown = true; shortRelease = Optional.empty();
            onFullBrightTogglePressed();
            return true;
        }
        if (keyDown && modifiers && !input.pressed) {
            keyDown = false; shortRelease = Optional.of(input.wallClockMillis - lastKeyPress <= 200L);
        }
        return false;
    }

    /** m_16355 is called by external hooks, not by the module's settings event. */
    public void onAutomaticDisableRequested(Context context) {
        Objects.requireNonNull(context);
        if (context.replayPlayback) return;
        if (enabled) {
            Notification notification = services.ui.notify(Message.DISABLED_AUTOMATICALLY);
            if (notification != null) notification.setDurationMillis(3000L);
            onEnablementChanged(false, context);
        }
    }
    private void notifyRequired(Message message) {
        Objects.requireNonNull(services.ui.notify(message), "Native notification unavailable: " + message.translationKey)
                .setDurationMillis(message.durationMillis);
    }

    public Configuration snapshot() { return new Configuration(enabled, fullBright, brightnessBoost, fullBrightToggle); }
    public Map<String, Object> saveOptions() {
        Map<String, Object> out = new LinkedHashMap<>();
        if (!fullBright) out.put("fullBright", false);
        if (brightnessBoost != DEFAULT_BRIGHTNESS_BOOST) out.put("brightnessBoost", brightnessBoost);
        if (!fullBrightToggle.equals(KeyBinding.DEFAULT)) {
            Map<String, Object> key = new LinkedHashMap<>(); key.put("value", fullBrightToggle.value.name());
            if (fullBrightToggle.alt) key.put("alt", true);
            if (fullBrightToggle.shift) key.put("shift", true);
            if (fullBrightToggle.control) key.put("control", true);
            out.put("fullBrightToggle", Map.copyOf(key));
        }
        return Map.copyOf(out);
    }
    /** Current options schema; enclosing configuration enablement is handled through onEnablementChanged. */
    public void loadOptions(Map<String, ?> options, Context context) {
        Objects.requireNonNull(options);
        boolean bright = options.get("fullBright") == null || (Boolean) options.get("fullBright");
        float boost = options.get("brightnessBoost") == null ? 1.0f : ((Number) options.get("brightnessBoost")).floatValue();
        if (!Float.isFinite(boost) || boost < 1.0f || boost > 10.0f) throw new IllegalArgumentException("brightnessBoost");
        KeyBinding binding = KeyBinding.DEFAULT;
        if (options.get("fullBrightToggle") != null) {
            Map<?, ?> map = (Map<?, ?>) options.get("fullBrightToggle");
            binding = new KeyBinding(Key.valueOf((String) map.get("value")), Boolean.TRUE.equals(map.get("alt")),
                    Boolean.TRUE.equals(map.get("shift")), Boolean.TRUE.equals(map.get("control")));
        }
        setFullBright(bright, context); setBrightnessBoost(boost); setFullBrightToggle(binding);
    }
    public void resetOptions(Context context) { loadOptions(Map.of(), context); }

    /** C_02780 migration before the current keybinding codec migration; returns a fresh options object. */
    public static Map<String, Object> migrateLegacyFullBrightKey(Map<String, ?> options) {
        Map<String, Object> out = new LinkedHashMap<>(options);
        Object candidate = out.get("fullBright");
        if (!(candidate instanceof String text)) return out;
        try { Key.valueOf(text); } catch (IllegalArgumentException invalid) { return out; }
        for (String suffix : new String[]{"", "Shift", "Control", "Alt"}) {
            String old = "fullBright" + suffix;
            if (out.containsKey(old)) out.put("fullBrightToggle" + suffix, out.remove(old));
        }
        return out;
    }
}
