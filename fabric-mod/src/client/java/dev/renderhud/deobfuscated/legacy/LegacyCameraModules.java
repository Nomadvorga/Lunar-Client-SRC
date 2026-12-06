package dev.renderhud.deobfuscated.legacy;

import dev.lunarmodules.modules.inventorymod.Input;
import dev.lunarmodules.modules.lighting.Lighting;
import dev.lunarmodules.modules.timechanger.TimeChanger;
import dev.lunarmodules.modules.zoom.CameraInput;
import dev.lunarmodules.modules.zoom.ZoomModule;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.renderhud.inventorypack.inventory.InventoryNativeInput;
import dev.renderhud.modules.lighting.LightingShaderIntegration;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ConfirmScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.text.Text;
import net.minecraft.world.World;
import org.lwjgl.glfw.GLFW;

import java.util.Optional;

/** Native key, world, gamma and camera services for the accepted policy owners. */
public final class LegacyCameraModules {
    private static final TimeChanger TIME = new TimeChanger(LegacyModules.VERSION);
    private static final ZoomModule ZOOM = new ZoomModule(new ZoomModule.Settings(), new ZoomModule.CameraBackend() {
        public boolean smoothCamera() { return client().options.smoothCameraEnabled; }
        public void setSmoothCamera(boolean value) { client().options.smoothCameraEnabled = value; }
        public void requestFullChunkRenderUpdate() { if (client().worldRenderer != null) client().worldRenderer.scheduleTerrainUpdate(); }
        public Optional<ZoomModule.NativeKey> nativeZoomKey() { return Optional.empty(); } // Vanilla has no zoom key.
    }, System::currentTimeMillis, System::nanoTime);
    private static Float gamma;
    private static final Lighting LIGHTING = new Lighting(new Lighting.NativeServices(new Lighting.GammaOverrides() {
        public void setGammaOverride(float value) { gamma = value; }
        public void removeGammaOverride() { gamma = null; }
    }, new Lighting.Shaders() {
        public Optional<Boolean> externalHasShaders() { return Optional.empty(); }
        public Optional<Lighting.ShaderPackState> integrationState() {
            return Optional.of(new Lighting.ShaderPackState(LightingShaderIntegration.active(), "native"));
        }
        public void setExternalShaderPack(String pack) { throw new UnsupportedOperationException("No external shader-config service"); }
        public void toggleIntegrationShaders(boolean enabled) {
            if (enabled) throw new UnsupportedOperationException("Shader enabling is outside Lighting's disable flow");
            LightingShaderIntegration.disable();
            if (LightingShaderIntegration.active()) throw new IllegalStateException("Shader integration did not disable the shader pack");
        }
    }, new Lighting.UserInterface() {
        public void displayLightingConfirmation(Lighting.Confirmation confirmation) {
            Screen parent = client().currentScreen;
            client().setScreen(new ConfirmScreen(accept -> {
                try { LIGHTING.answerConfirmation(confirmation, accept, lightingContext()); }
                catch (RuntimeException failure) {
                    LIGHTING.onAutomaticDisableRequested(lightingContext());
                    LIGHTING.pendingConfirmation().ifPresent(value -> LIGHTING.onConfirmationClosed(value, lightingContext()));
                    client().setScreen(parent);
                }
            }, Text.literal("Lighting"), Text.literal("Disable the active shader pack to enable Lighting?")) {
                @Override public void close() {
                    LIGHTING.pendingConfirmation().ifPresent(value -> LIGHTING.onConfirmationClosed(value, lightingContext()));
                    client().setScreen(parent);
                }
                @Override public void removed() {
                    LIGHTING.pendingConfirmation().filter(confirmation::equals)
                            .ifPresent(value -> LIGHTING.onConfirmationClosed(value, lightingContext()));
                    super.removed();
                }
            });
        }
        public void closeScreen() { client().setScreen(null); }
        public Lighting.Notification notify(Lighting.Message message) {
            if (client().inGameHud != null) client().inGameHud.setOverlayMessage(Text.literal(
                    LegacyHudModules.label(message.translationPath(), message.translationKey)), false);
            return duration -> {}; // Vanilla actionbar has a fixed duration; no source notification manager exists.
        }
    }));
    private static final TimeBridge TIME_BRIDGE = new TimeBridge();
    private static final LightingBridge LIGHTING_BRIDGE = new LightingBridge();
    private static Screen previousScreen;
    private static boolean installed;
    private LegacyCameraModules() {}
    private static MinecraftClient client() { return MinecraftClient.getInstance(); }
    public static TimeChanger timeChanger() { return TIME; }
    public static ZoomModule zoom() { return ZOOM; }
    public static Lighting lighting() { return LIGHTING; }
    public static Float gammaOverride() {
        Float value = LegacyModules.replaces("lighting") ? gamma : null;
        LegacyEvidence.gammaRead(value);
        return value;
    }
    private static Lighting.Context lightingContext() {
        // The recovered warning predicate is unnamed; do not assign it a guessed version meaning.
        return new Lighting.Context(client().world != null, new Lighting.VersionPredicates(false), false, true);
    }
    static void install() {
        if (installed) return;
        LegacyModules.register(TIME_BRIDGE);
        LegacyModules.register(new ZoomBridge());
        LIGHTING.initializeOptions();
        LegacyModules.register(LIGHTING_BRIDGE);
        LIGHTING.onEnablementChanged(LIGHTING_BRIDGE.options.enabled, lightingContext());
        installed = true;
    }
    private static TimeChanger.World world() {
        ClientWorld nativeWorld = client().world;
        if (nativeWorld == null) return null;
        return new TimeChanger.World() {
            public int dimensionId() { return nativeWorld.getRegistryKey() == World.OVERWORLD ? 0 : nativeWorld.getRegistryKey() == World.NETHER ? -1 : 1; }
            public void setWorldTime(long value, boolean immediate) { nativeWorld.getLevelProperties().setTimeOfDay(value); }
            public void resetWorldTime() { /* Version 28 never requests the >=36 reset service. */ }
        };
    }
    private static InventoryNativeInput input() { return new InventoryNativeInput(client(), client().currentScreen); }
    private static boolean down(String name) {
        try { return input().down(Input.Key.valueOf(name)); }
        catch (IllegalArgumentException unknown) { return false; }
    }
    private static ZoomModule.Context zoomContext() { return new ZoomModule.Context(client().currentScreen != null, false, () -> false); }
    public static void key(int nativeCode, int action) {
        if (action == GLFW.GLFW_REPEAT) return;
        Input.Key key = InventoryNativeInput.key(nativeCode);
        if (key != Input.Key.KEY_NONE) dispatchKey(key.name(), action == GLFW.GLFW_PRESS);
    }
    public static void mouseKey(int button, int action) {
        if (button < 0 || button >= 16 || action == GLFW.GLFW_REPEAT) return;
        dispatchKey("KEY_MOUSE" + (button + 1), action == GLFW.GLFW_PRESS);
    }
    private static void dispatchKey(String name, boolean pressed) {
        if (LegacyModules.replaces("zoom")) {
            var key = CameraInput.Key.valueOf(name);
            ZOOM.onKey(key, pressed, new CameraInput.Snapshot(client().currentScreen != null, 0, value -> down(value.name())));
            ZOOM.drainKeyCallbacks(); // No Rewind recorder is installed.
        }
        if (LegacyModules.replaces("lighting")) {
            boolean changed = LIGHTING.onKeyInput(new Lighting.KeyInput(Lighting.Key.valueOf(name), pressed, down(name),
                    Screen.hasShiftDown(), Screen.hasControlDown(), Screen.hasAltDown(), client().currentScreen != null, System.currentTimeMillis()));
            if (changed) { LIGHTING_BRIDGE.pull(); LIGHTING_BRIDGE.dirty = true; }
        }
    }
    public static float fov(float base, float partialTick) {
        if (!LegacyModules.replaces("zoom")) return base;
        ZOOM.onBeforeFov();
        var event = new ZoomModule.FovEvent(base, partialTick, 0, 0);
        ZOOM.onFov(event, zoomContext());
        LegacyEvidence.fovRead(base, event.fov());
        return event.fov();
    }
    public static boolean scroll(double delta) { return LegacyModules.replaces("zoom") && ZOOM.onScroll(delta, zoomContext()); }
    /** Native mouse application is an adapter policy; the portable source exposes only this raw setting. */
    public static double mouseSensitivity() { return LegacyModules.replaces("zoom") && ZOOM.isEnabled() && ZOOM.isActive() ? ZOOM.cameraSensitivity() : 1; }
    public static Long worldTimeOverride() {
        if (!LegacyModules.replaces("time-changer") || !TIME.enabled()) return null;
        long value = TIME.effectiveSettings().useRealTime() ? TIME.realTime() : TIME.configuredWorldTime();
        LegacyEvidence.timeRead(value);
        return value;
    }
    public static Double horizonOverride() {
        if (!LegacyModules.replaces("time-changer") || !TIME.enabled()) return null;
        double[] value = {0}; TIME.onC04592(result -> value[0] = result); return value[0];
    }
    public static float[] fogOverride() {
        if (!LegacyModules.replaces("time-changer") || !TIME.enabled()) return null;
        float[][] value = {null}; TIME.onC04553(world(), (r, g, b) -> value[0] = new float[]{r, g, b}); return value[0];
    }
    static void close() {
        try {
            if (LegacyModules.replaces("time-changer") && TIME_BRIDGE.dirty) try { PortableModuleRegistry.instance().save(TIME_BRIDGE); }
            catch (RuntimeException failure) {
                org.slf4j.LoggerFactory.getLogger("renderhud-portable").warn("Cannot flush TimeChanger at shutdown", failure);
            }
            if (LegacyModules.replaces("lighting") && LIGHTING_BRIDGE.dirty) try { PortableModuleRegistry.instance().save(LIGHTING_BRIDGE); }
            catch (RuntimeException failure) {
                org.slf4j.LoggerFactory.getLogger("renderhud-portable").warn("Cannot flush Lighting at shutdown", failure);
            }
        } finally { releaseZoom(); gamma = null; }
    }
    private static void releaseZoom() {
        boolean enabled = ZOOM.isEnabled();
        ZOOM.setEffectiveEnabled(true);
        ZOOM.onKey(ZOOM.settings().zoomKeybind, false, new CameraInput.Snapshot(false, 0, key -> false));
        ZOOM.drainKeyCallbacks(); ZOOM.setActive(false);
        ZOOM.onFov(new ZoomModule.FovEvent(1, 1, 0, 0), new ZoomModule.Context(false, false, () -> false));
        ZOOM.setEffectiveEnabled(enabled);
    }
    public static final class TimeOptions {
        public boolean enabled, useRealTime, timePassage;
        public int timeChangerTime = 12000, horizonYLevel = 63, speed = 1;
        public TimeChanger.Sky overworldSky = TimeChanger.Sky.DEFAULT;
        public Input.Key increaseTime = Input.Key.KEY_RBRACKET, decreaseTime = Input.Key.KEY_LBRACKET;
        public boolean increaseAlt, increaseShift, increaseControl, decreaseAlt, decreaseShift, decreaseControl;
    }
    private static final class TimeBridge extends LegacyBridge<TimeOptions> {
        private boolean dirty;
        private long nextSave;
        TimeBridge() { super("time-changer", TimeChanger.ID, new TimeOptions()); }
        public boolean enabled() { return TIME.enabled(); }
        public void enabled(boolean value) { options.enabled = value; TIME.setEnabled(value, world()); }
        public void changed() {
            TIME.updateSettings(new TimeChanger.Settings(options.timeChangerTime, options.horizonYLevel, options.useRealTime,
                    new TimeChanger.Keybind(options.increaseAlt, options.increaseShift, options.increaseControl, new TimeChanger.Key(options.increaseTime.name())),
                    new TimeChanger.Keybind(options.decreaseAlt, options.decreaseShift, options.decreaseControl, new TimeChanger.Key(options.decreaseTime.name())),
                    options.timePassage, options.speed, options.overworldSky), world());
            TIME.setEnabled(options.enabled, world());
        }
        public void tick(MinecraftClient client) {
            int oldTime = TIME.settings().timeChangerTime();
            TIME.onC04508(world(), new TimeChanger.Keys() {
                public boolean down(TimeChanger.Key key) { return LegacyCameraModules.down(key.name()); }
                public boolean controlDown() { return Screen.hasControlDown(); }
                public boolean screenOpen() { return client.currentScreen != null; }
            });
            options.timeChangerTime = TIME.settings().timeChangerTime();
            dirty |= oldTime != options.timeChangerTime;
            long now = System.nanoTime() / 1_000_000L;
            if (dirty && now >= nextSave) {
                nextSave = now + 1000;
                try { PortableModuleRegistry.instance().save(this); dirty = false; }
                catch (RuntimeException failure) {
                    org.slf4j.LoggerFactory.getLogger("renderhud-portable").warn("Cannot persist changed TimeChanger time", failure);
                }
            }
        }
        public String limitations() { return "Portable tick/key/time/real-time/horizon/sky policies. Native client properties have no immediate/smoothed setter distinction. Version-28 disable leaves the last applied local time until vanilla advances or updates it; server game time is preserved."; }
    }
    private static final class ZoomBridge extends LegacyBridge<ZoomModule.Settings> {
        ZoomBridge() { super("zoom", ZoomModule.ID, ZOOM.settings()); }
        public boolean enabled() { return ZOOM.isEnabled(); }
        public void enabled(boolean value) { if (!value) releaseZoom(); ZOOM.setEnabled(value); }
        public void changed() { enabled(options.enabled); }
        public void tick(MinecraftClient client) {
            if (client.currentScreen != previousScreen) {
                if (client.currentScreen != null) ZOOM.onScreenLifecycleEvent();
                ZOOM.onScreenChanged(); previousScreen = client.currentScreen;
            }
            ZOOM.onTick();
        }
        public void disconnected() { releaseZoom(); }
        public com.google.gson.JsonObject save() {
            var value = super.save(); value.addProperty("zoomDivisor", options.zoomDivisor());
            value.addProperty("zoomScrollSpeed", options.zoomScrollSpeed()); value.addProperty("cameraSensitivity", options.cameraSensitivity()); return value;
        }
        public void load(com.google.gson.JsonObject value) {
            super.load(value);
            if (value.has("zoomDivisor")) options.setZoomDivisor(value.get("zoomDivisor").getAsInt());
            if (value.has("zoomScrollSpeed")) options.setZoomScrollSpeed(value.get("zoomScrollSpeed").getAsFloat());
            if (value.has("cameraSensitivity")) options.setCameraSensitivity(value.get("cameraSensitivity").getAsFloat());
        }
        public java.util.List<Action> actions() { return java.util.List.of(
                new Action("Next zoom divisor (2–10)", () -> options.setZoomDivisor(options.zoomDivisor() == 10 ? 2 : options.zoomDivisor() + 1)),
                new Action("Next scroll speed (0.25–5)", () -> options.setZoomScrollSpeed(options.zoomScrollSpeed() >= 5 ? .25f : options.zoomScrollSpeed() + .25f)),
                new Action("Next sensitivity (0.1–2)", () -> options.setCameraSensitivity(options.cameraSensitivity() >= 2 ? .1f : options.cameraSensitivity() + .1f))); }
        public String limitations() { return "Portable key/toggle/smoothing/FOV/scroll lifecycle. Vanilla has no native zoom key or external zoom owner. Applying cameraSensitivity to native mouse deltas is adapter policy; Rewind recording/playback is absent."; }
    }
    public static final class LightingOptions {
        public boolean enabled = true, fullBright = true;
        public float brightnessBoost = 1;
        public Lighting.Key fullBrightToggle = Lighting.Key.KEY_NONE;
        public boolean alt, shift, control;
    }
    private static final class LightingBridge extends LegacyBridge<LightingOptions> {
        private boolean dirty;
        private long nextSave;
        LightingBridge() { super("lighting", Lighting.ID, new LightingOptions()); }
        public boolean enabled() { return LIGHTING.isEnabled(); }
        public void enabled(boolean value) { options.enabled = value; LIGHTING.onEnablementChanged(value, lightingContext()); }
        public void load(com.google.gson.JsonObject value) {
            dev.renderhud.deobfuscated.PortableSettings.load(options, value);
            if (value.has("adapterEnabled")) options.enabled = value.get("adapterEnabled").getAsBoolean();
            changed();
        }
        public void changed() {
            LIGHTING.setBrightnessBoost(options.brightnessBoost); options.brightnessBoost = LIGHTING.brightnessBoost();
            LIGHTING.setFullBright(options.fullBright, lightingContext());
            LIGHTING.setFullBrightToggle(new Lighting.KeyBinding(options.fullBrightToggle, options.alt, options.shift, options.control));
            if (enabled() != options.enabled) LIGHTING.onEnablementChanged(options.enabled, lightingContext());
        }
        void pull() { options.enabled = enabled(); options.fullBright = LIGHTING.fullBright(); }
        public void tick(MinecraftClient client) {
            dirty |= options.enabled != enabled() || options.fullBright != LIGHTING.fullBright();
            pull();
            long now = System.nanoTime() / 1_000_000L;
            if (dirty && now >= nextSave) {
                nextSave = now + 1000;
                try { PortableModuleRegistry.instance().save(this); dirty = false; }
                catch (RuntimeException failure) {
                    org.slf4j.LoggerFactory.getLogger("renderhud-portable").warn("Cannot persist changed Lighting state", failure);
                }
            }
        }
        public String limitations() { return "Portable gamma/fullbright/key policy with a native lightmap override layer. Optional Iris status/disable uses the existing integration and verifies success. The unnamed recovered warning-version predicate is unsupplied; vanilla actionbar duration differs from the original notification manager."; }
    }
}
