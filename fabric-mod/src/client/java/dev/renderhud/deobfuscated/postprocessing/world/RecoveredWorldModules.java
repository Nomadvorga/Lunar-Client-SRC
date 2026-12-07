package dev.renderhud.deobfuscated.postprocessing.world;

import com.google.gson.JsonObject;
import dev.lunarmodules.core.ChromaColor;
import dev.lunarmodules.core.HudColor;
import dev.lunarmodules.modules.chunkborders.ChunkBorders;
import dev.lunarmodules.modules.damagetint.DamageTint;
import dev.lunarmodules.modules.hitbox.Hitbox;
import dev.lunarmodules.modules.hurtcam.HurtCam;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.renderhud.deobfuscated.postprocessing.world.mixin.DebugRendererAccessor;
import dev.renderhud.deobfuscated.visual.CodecSettings;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;
import org.slf4j.LoggerFactory;

import java.awt.Color;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Supplier;

/** Recovered policy owners; install is invoked by PostProcessingModules.install(). */
public final class RecoveredWorldModules {
    static final HurtCam HURT = new HurtCam();
    static final DamageTint DAMAGE = new DamageTint(new DamageTint.State());
    static final ChunkBorders CHUNKS = new ChunkBorders();
    static final Hitbox HITBOX = new Hitbox();
    static final Map<String, String> failures = new LinkedHashMap<>();
    private static final Map<String, ModuleBridge> installed = new LinkedHashMap<>();
    private static boolean callbacks;
    private static Boolean pendingVanillaChunks, pendingHitboxEnabled;
    static long hurtCalls, yawCalls, damageTicks, damageDraws, heartbeatSounds, chunkFrames, chunkLines, hitboxCalls, hitboxDraws, hitboxLines;
    static String lastHitboxType = "";
    static float lastHurtIntensity;
    static float lastNativeTiltYaw, lastAppliedTiltYaw;
    static int lastDamageArgb;

    private RecoveredWorldModules() {}

    public static synchronized void install() {
        register(new Bridge("hurt-cam", HurtCam.ID, () -> props(HURT.settings.save()), values -> {
            HurtCam candidate = new HurtCam(); candidate.settings.load(properties(values));
            HURT.settings.load(candidate.settings.save());
        }, () -> HURT.settings.enabled, value -> HURT.settings.enabled = value,
                "Recovered intensity clamp/disable and raw old-camera option; native consumer applies old tilt only while enabled."));
        register(new Bridge("damage-tint", DamageTint.ID, () -> props(DAMAGE.save()), values -> {
            DamageTint candidate = new DamageTint(new DamageTint.State()); candidate.load(properties(values));
            DAMAGE.load(candidate.save());
        }, DAMAGE::enabled, DAMAGE::setEnabled,
                "Source cached tick-health ratio, threshold/complement color, quad vertices and heartbeat cadence. Native vignette texture and existing renderhud heartbeat event; no legacy-client pixel claim.") {
            @Override public void tick(MinecraftClient client) { tickDamage(client); }
        });
        register(new Bridge("chunk-borders", ChunkBorders.ID, RecoveredWorldModules::chunkOptions, RecoveredWorldModules::loadChunks,
                CHUNKS::isEnabled, value -> CHUNKS.setEnabled(value, RecoveredWorldModules::vanillaChunks),
                "Source chunk/build-height lookup, ordered outer/grid/inner passes, half-grid spacing and camera-Y split. Native depth-tested line backend; unresolved source capability IDs mapped explicitly. F3+G remains root-owned."));
        register(new Bridge("hitbox", Hitbox.ID, RecoveredWorldModules::hitboxOptions, RecoveredWorldModules::loadHitboxes,
                HITBOX::isEnabled, value -> HITBOX.setEnabled(value, dispatcher()),
                "Source ordered classification, local-player integer/block distance, 14 family settings and dispatcher synchronization. New native AABB/look/pattern renderer: original injected geometry consumer is absent from recovered source.") {
            @Override public void tick(MinecraftClient client) {
                HITBOX.synchronizeFromDispatcher(dispatcher(), value -> {
                    HITBOX.setEnabled(value, dispatcher()); invalidateEditor();
                    PortableModuleRegistry.instance().save(this);
                });
            }
        });
        if (!callbacks) {
            callbacks = true;
            // Fabric entrypoints run before Minecraft constructs its debug renderers.
            // Apply the latest saved state once those native owners exist.
            ClientLifecycleEvents.CLIENT_STARTED.register(client -> {
                if (pendingVanillaChunks != null) vanillaChunks(pendingVanillaChunks);
                if (pendingHitboxEnabled != null) dispatcher().setDebugBoundingBox(pendingHitboxEnabled);
            });
            WorldRenderEvents.AFTER_TRANSLUCENT.register(NativeWorldBackend::renderChunks);
            RecoveredWorldEvidence.install();
        }
    }

    private static void register(ModuleBridge bridge) {
        if (installed.containsKey(bridge.id())) return;
        PortableModuleRegistry.instance().register(bridge); installed.put(bridge.id(), bridge);
    }
    public static String backendFailure(String id) { return failures.getOrDefault(id, ""); }
    static void failed(String id, RuntimeException failure) {
        if (failures.putIfAbsent(id, failure.toString()) == null)
            LoggerFactory.getLogger("renderhud-recovered-world").error("Native {} suspended until settings change or Retry native renderer", id, failure);
    }

    /** Matches the vanilla option read inside tiltViewWhenHurt, preserving the user's accessibility multiplier. */
    public static Object hurtStrength(Object nativeValue) {
        if (!installed.containsKey("hurt-cam")) return nativeValue;
        hurtCalls++; lastHurtIntensity = HURT.intensity();
        return nativeValue instanceof Double value ? value * lastHurtIntensity : nativeValue;
    }
    public static float damageTiltYaw(float nativeYaw) {
        if (!installed.containsKey("hurt-cam")) return nativeYaw;
        yawCalls++;
        lastNativeTiltYaw = nativeYaw;
        lastAppliedTiltYaw = HURT.settings.enabled && HURT.oldCameraTiltOption() ? 0 : nativeYaw;
        return lastAppliedTiltYaw;
    }

    static DamageTint.Player player(MinecraftClient client) {
        return client.player == null ? null : new DamageTint.Player(client.player.getHealth(), client.player.getMaxHealth(),
                client.player.getAbilities().creativeMode, client.player.isSpectator());
    }
    private static void tickDamage(MinecraftClient client) {
        if (failures.containsKey("damage-tint")) return;
        try {
            damageTicks++;
            DAMAGE.onTick(player(client), client.isPaused(), (resource, repeat, volume) -> {
                if (!DamageTint.HEARTBEAT.equals(resource) || repeat) throw new IllegalArgumentException("Unsupported recovered sound request: " + resource);
                client.getSoundManager().play(PositionedSoundInstance.master(SoundEvent.of(Identifier.of("renderhud", "heartbeat")), 1, volume));
                heartbeatSounds++;
            });
        } catch (RuntimeException failure) { failed("damage-tint", failure); }
    }
    public static void renderDamageTint(DrawContext context) {
        if (!installed.containsKey("damage-tint") || failures.containsKey("damage-tint")) return;
        MinecraftClient client = MinecraftClient.getInstance();
        try {
            int width = context.getScaledWindowWidth(), height = context.getScaledWindowHeight();
            if (DAMAGE.render(new DamageTint.Frame(player(client), client.world != null, 28, width, height, null,
                    width, height, System::nanoTime), new NativeWorldBackend.Vignette(context))) damageDraws++;
        } catch (RuntimeException failure) { failed("damage-tint", failure); }
    }

    /** Return true to cancel vanilla's owned debug callback, including hidden/out-of-range families. */
    public static boolean renderHitbox(MatrixStack matrices, Entity entity, float tickDelta) {
        if (!installed.containsKey("hitbox") || !HITBOX.isEnabled()) return false;
        hitboxCalls++;
        if (failures.containsKey("hitbox")) return true;
        try { NativeWorldBackend.renderHitbox(matrices, entity, tickDelta); }
        catch (RuntimeException failure) { failed("hitbox", failure); }
        return true;
    }

    /** Only the source's optional visibility key is consumed here; root owns F3+G. */
    public static void keyPressed(long window, int key, int action, int modifiers) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (!CHUNKS.isEnabled() || client.currentScreen != null || window != client.getWindow().getHandle() || action != GLFW.GLFW_PRESS) return;
        ChunkBorders.Keybind binding = CHUNKS.settings().toggleChunkBorders;
        if (binding.keyCode() == 0 || key != binding.keyCode()) return;
        if (binding.shift() != ((modifiers & GLFW.GLFW_MOD_SHIFT) != 0)
                || binding.control() != ((modifiers & GLFW.GLFW_MOD_CONTROL) != 0)
                || binding.alt() != ((modifiers & GLFW.GLFW_MOD_ALT) != 0)) return;
        CHUNKS.onToggleKeybind();
    }
    private static void vanillaChunks(boolean value) {
        pendingVanillaChunks = value;
        var renderer = MinecraftClient.getInstance().debugRenderer;
        if (renderer == null) return;
        ((DebugRendererAccessor) renderer).renderhud$setChunkBorder(value);
        pendingVanillaChunks = null;
    }
    static Hitbox.DebugBoundingBoxes dispatcher() {
        return new Hitbox.DebugBoundingBoxes() {
            public boolean showDebugBoundingBox() {
                var dispatcher = MinecraftClient.getInstance().getEntityRenderDispatcher();
                return dispatcher == null ? HITBOX.isEnabled() : dispatcher.shouldRenderHitboxes();
            }
            public void setDebugBoundingBox(boolean value) {
                pendingHitboxEnabled = value;
                var dispatcher = MinecraftClient.getInstance().getEntityRenderDispatcher();
                if (dispatcher == null) return;
                dispatcher.setRenderHitboxes(value);
                pendingHitboxEnabled = null;
            }
        };
    }

    static JsonObject chunkOptions() {
        var s = CHUNKS.settings(); JsonObject out = new JsonObject();
        out.addProperty("enabled", CHUNKS.isEnabled()); out.addProperty("grid", s.grid);
        out.addProperty("gridSize", s.gridSize); out.addProperty("gridLineThickness", s.gridLineThickness);
        color(out, "gridColor", s.gridColor); out.addProperty("innerCorners", s.innerCorners);
        out.addProperty("innerCornerThickness", s.innerCornerThickness); color(out, "innerChunkCornerColor", s.innerChunkCornerColor);
        out.addProperty("outerCorners", s.outerCorners); out.addProperty("outerCornerThickness", s.outerCornerThickness);
        color(out, "outerChunkCornerColor", s.outerChunkCornerColor);
        out.addProperty("toggleChunkBorders", s.toggleChunkBorders.keyCode()); out.addProperty("toggleShift", s.toggleChunkBorders.shift());
        out.addProperty("toggleControl", s.toggleChunkBorders.control()); out.addProperty("toggleAlt", s.toggleChunkBorders.alt());
        return out;
    }

    // HudColor is a supplier. Keep editable color identities separately instead of serializing its sampled output.
    private static final Map<String, ColorSpec> colors = new LinkedHashMap<>();
    private record ColorSpec(int argb, boolean chroma, int speed, ChromaColor.Type type) {
        HudColor source() {
            if (!chroma) return HudColor.constant(argb);
            return position -> {
                var window = MinecraftClient.getInstance().getWindow();
                float[] hsb = Color.RGBtoHSB(argb >> 16 & 255, argb >> 8 & 255, argb & 255, null);
                return new ChromaColor(type, speed, (argb >>> 24) / 255f, hsb[1], hsb[2],
                        window.getScaledWidth(), window.getScaledHeight(), System::nanoTime).at(position);
            };
        }
    }
    private static void color(JsonObject out, String key, HudColor value) {
        ColorSpec spec = colors.getOrDefault(key, new ColorSpec(value.at(0), false, 40, ChromaColor.Type.WAVE));
        out.addProperty(key, spec.argb); out.addProperty(key + ".chroma", spec.chroma);
        out.addProperty(key + ".chromaSpeed", spec.speed); out.addProperty(key + ".chromaType", spec.type.name());
    }
    private static ColorSpec parseColor(JsonObject values, String key) {
        int speed = integer(values, key + ".chromaSpeed");
        if (speed < 1 || speed > 100) throw new IllegalArgumentException(key + ".chromaSpeed: 1..100");
        return new ColorSpec(integer(values, key), bool(values, key + ".chroma"), speed,
                ChromaColor.Type.valueOf(text(values, key + ".chromaType").toUpperCase(Locale.ROOT)));
    }
    private static void loadChunks(JsonObject values) {
        JsonObject v = merged(chunkOptions(), values);
        boolean enabled = bool(v, "enabled");
        var candidate = new ChunkBorders.Settings();
        candidate.grid = bool(v, "grid"); candidate.setGridSize(decimal(v, "gridSize"));
        candidate.setGridLineThickness(decimal(v, "gridLineThickness")); candidate.innerCorners = bool(v, "innerCorners");
        candidate.setInnerCornerThickness(decimal(v, "innerCornerThickness")); candidate.outerCorners = bool(v, "outerCorners");
        candidate.setOuterCornerThickness(decimal(v, "outerCornerThickness"));
        Map<String, ColorSpec> parsed = new LinkedHashMap<>();
        for (String key : List.of("gridColor", "innerChunkCornerColor", "outerChunkCornerColor")) parsed.put(key, parseColor(v, key));
        int keyCode = integer(v, "toggleChunkBorders");
        if (keyCode < 0 || keyCode > GLFW.GLFW_KEY_LAST) throw new IllegalArgumentException("toggleChunkBorders: source KEY_NONE=0 or GLFW key code");
        candidate.toggleChunkBorders = new ChunkBorders.Keybind(keyCode, bool(v, "toggleShift"), bool(v, "toggleControl"), bool(v, "toggleAlt"));
        var s = CHUNKS.settings(); s.grid = candidate.grid; s.gridSize = candidate.gridSize;
        s.gridLineThickness = candidate.gridLineThickness; s.innerCorners = candidate.innerCorners;
        s.innerCornerThickness = candidate.innerCornerThickness; s.outerCorners = candidate.outerCorners; s.outerCornerThickness = candidate.outerCornerThickness;
        colors.putAll(parsed); s.gridColor = parsed.get("gridColor").source(); s.innerChunkCornerColor = parsed.get("innerChunkCornerColor").source();
        s.outerChunkCornerColor = parsed.get("outerChunkCornerColor").source(); s.toggleChunkBorders = candidate.toggleChunkBorders;
        CHUNKS.setEnabled(enabled, RecoveredWorldModules::vanillaChunks);
    }

    static JsonObject hitboxOptions() {
        JsonObject out = new JsonObject(); var s = HITBOX.settings();
        out.addProperty("enabled", HITBOX.isEnabled()); out.addProperty("hitboxLinePattern", s.hitboxLinePattern.name());
        out.addProperty("maxDistanceToggle", s.maxDistanceToggle); out.addProperty("maxDistance", s.maxDistance);
        for (Hitbox.Config c : allConfigs()) {
            out.addProperty(c.lineWidthKey(), c.lineWidth); color(out, c.lineColorKey(), c.lineColor);
            out.addProperty(c.lookVectorKey(), c.lookVector); out.addProperty(c.showKey(), c.show);
        }
        return out;
    }
    private static List<Hitbox.Config> allConfigs() {
        var list = new java.util.ArrayList<>(HITBOX.configs()); list.add(HITBOX.mobConfig()); return list;
    }
    private static void loadHitboxes(JsonObject values) {
        JsonObject v = merged(hitboxOptions(), values);
        var pattern = Hitbox.LinePattern.valueOf(text(v, "hitboxLinePattern").toUpperCase(Locale.ROOT));
        int distance = integer(v, "maxDistance"); boolean limit = bool(v, "maxDistanceToggle"), enabled = bool(v, "enabled");
        Map<String, ColorSpec> parsed = new LinkedHashMap<>();
        for (Hitbox.Config c : allConfigs()) {
            decimal(v, c.lineWidthKey()); bool(v, c.lookVectorKey()); bool(v, c.showKey()); parsed.put(c.lineColorKey(), parseColor(v, c.lineColorKey()));
        }
        HITBOX.settings().hitboxLinePattern = pattern; HITBOX.settings().setMaxDistance(distance); HITBOX.settings().maxDistanceToggle = limit;
        colors.putAll(parsed);
        for (Hitbox.Config c : allConfigs()) {
            c.setLineWidth(decimal(v, c.lineWidthKey())); c.lineColor = parsed.get(c.lineColorKey()).source();
            c.lookVector = bool(v, c.lookVectorKey()); c.show = bool(v, c.showKey());
        }
        HITBOX.setEnabled(enabled, dispatcher());
    }

    private static JsonObject merged(JsonObject old, JsonObject changes) { changes.entrySet().forEach(e -> old.add(e.getKey(), e.getValue().deepCopy())); return old; }
    private static boolean bool(JsonObject v, String key) {
        String text = text(v, key);
        if (!text.equals("true") && !text.equals("false")) throw new IllegalArgumentException(key + ": boolean required");
        return Boolean.parseBoolean(text);
    }
    private static String text(JsonObject v, String key) { return Objects.requireNonNull(v.get(key), key).getAsString(); }
    private static int integer(JsonObject v, String key) { return Integer.parseInt(text(v, key)); }
    private static float decimal(JsonObject v, String key) {
        float value = Float.parseFloat(text(v, key));
        if (!Float.isFinite(value)) throw new IllegalArgumentException(key + ": finite value required");
        return value;
    }
    private static JsonObject props(Properties p) { JsonObject v = new JsonObject(); p.stringPropertyNames().stream().sorted().forEach(k -> v.addProperty(k, p.getProperty(k))); return v; }
    private static Properties properties(JsonObject v) { Properties p = new Properties(); v.entrySet().forEach(e -> p.setProperty(e.getKey(), e.getValue().getAsString())); return p; }

    private static class Bridge implements ModuleBridge {
        final String id, sourceId, limitations;
        final Supplier<JsonObject> serialize;
        final Consumer<JsonObject> deserialize;
        final BooleanSupplier enabled;
        final Consumer<Boolean> enable;
        CodecSettings editor;
        Bridge(String id, String sourceId, Supplier<JsonObject> save, Consumer<JsonObject> load,
               BooleanSupplier enabled, Consumer<Boolean> enable, String limitations) {
            this.id = id; this.sourceId = sourceId; this.serialize = save; this.deserialize = load;
            this.enabled = enabled; this.enable = enable; this.limitations = limitations;
        }
        public String id() { return id; }
        public String sourceId() { return sourceId; }
        public boolean enabled() { return enabled.getAsBoolean(); }
        public void enabled(boolean value) { enable.accept(value); editor = null; failures.remove(id); }
        public JsonObject save() { return serialize.get(); }
        public void load(JsonObject values) { deserialize.accept(values); editor = null; failures.remove(id); }
        public Object settings() { if (editor == null) editor = new CodecSettings(save()); return editor.settings(); }
        final void invalidateEditor() { editor = null; }
        public void changed() {
            if (editor == null) return;
            try { load(editor.values()); } finally { editor = null; }
        }
        public List<Action> actions() { return List.of(new Action("Retry native renderer", () -> failures.remove(id))); }
        public String limitations() { return limitations + (failures.containsKey(id) ? " Backend suspended: " + failures.get(id) : ""); }
    }
}
