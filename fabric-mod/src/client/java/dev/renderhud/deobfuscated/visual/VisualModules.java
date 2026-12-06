package dev.renderhud.deobfuscated.visual;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import dev.lunarmodules.modules.fov.Fov;
import dev.lunarmodules.modules.fog.Fog;
import dev.lunarmodules.modules.weatherchanger.WeatherChanger;
import dev.lunarmodules.modules.itemphysics.ItemPhysics;
import dev.lunarmodules.modules.hitcolor.HitColor;
import dev.lunarmodules.modules.glintcolorizer.GlintColorizer;
import dev.lunarmodules.modules.blockoutline.BlockOutline;
import dev.lunarmodules.modules.shinypots.ShinyPotsModule;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import net.minecraft.client.MinecraftClient;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Supplier;

/** Version 28 native policy owners. Installation is called by the shared client coordinator. */
public final class VisualModules {
    public static final int VERSION = 28;
    public static final Fov FOV = new Fov();
    public static final Fog FOG = new Fog(new Fog.Version(VERSION));
    public static final WeatherChanger WEATHER = new WeatherChanger();
    public static final ItemPhysics PHYSICS = new ItemPhysics(VERSION, null);
    public static final HitColor HIT_COLOR = new HitColor();
    public static final BlockOutline OUTLINE = new BlockOutline();
    public static final GlintColorizer GLINT = new GlintColorizer(
            new GlintColorizer.Version(VERSION, false), new GlintColorizer.TextureState());
    public static final ShinyPotsModule SHINY_POTS = new ShinyPotsModule();
    private static final Gson JSON = new Gson();
    private static boolean installed;
    private static final Map<String, ModuleBridge> registered = new LinkedHashMap<>();

    private VisualModules() {}

    /** All twelve policies now have native consumers; individual coverage remains qualified per bridge. */
    public static Map<String, String> unsupported() {
        return Map.of();
    }

    public static synchronized void install() {
        if (installed) return;
        // Successfully installed entries survive a retry if a later configuration fails to load.
        register(new Bridge("fov", "FOV", FOV::settings, FOV::isEnabled, FOV::setEnabled,
                () -> options(fovOptions(), FOV.isEnabled()),
                p -> { FOV.settings().loadOptions(map(p)); FOV.setEnabled(enabled(p)); },
                "Base degrees and native player multiplier, source smoothing. Replay and external-client option providers are unavailable."));
        register(new Bridge("fog", "FOG", FOG::settings, FOG::isEnabled, FOG::setEnabled,
                () -> options(fogOptions(), FOG.isEnabled()),
                p -> { FOG.settings().loadOptions(map(p)); FOG.setEnabled(enabled(p)); },
                "Version-28 distances and color; native thick fog does not distinguish boss from dimension fog."));
        register(new Bridge("weather-changer", "WEATHER_CHANGER", WEATHER::settings, WEATHER::enabled, WEATHER::setEnabled,
                () -> options(weatherOptions(), WEATHER.enabled()),
                p -> { WEATHER.loadOptions(map(p)); WEATHER.setEnabled(enabled(p)); },
                "Native precipitation mode, strength, color, particles and rain sound. Recovered source supplies no lightning scheduler or thunder synthesis."));
        register(new Bridge("2d-items", "2D_ITEMS", VisualTwoDimensional::policy,
                () -> VisualTwoDimensional.policy().isEnabled(), v -> VisualTwoDimensional.policy().setEnabled(v),
                () -> options(VisualTwoDimensional.policy().saveOptions(), VisualTwoDimensional.policy().isEnabled()),
                p -> { VisualTwoDimensional.policy().loadOptions(map(p)); VisualTwoDimensional.policy().setEnabled(enabled(p)); },
                "Recovered dispatch and ItemPhysics precedence; new Fabric camera-facing sprite / flattened GUI model compositor. Sprite uses the native particle sprite; one icon per stack."));
        register(new Bridge("item-physics", "ITEM_PHYSICS", PHYSICS::save,
                () -> PHYSICS.save().enabled(), PHYSICS::setEnabled,
                () -> JSON.toJsonTree(PHYSICS.save()).getAsJsonObject(),
                p -> { ItemPhysics.Configuration c = JSON.fromJson(p, ItemPhysics.Configuration.class);
                    if (!Float.isFinite(c.rotationSpeed()) || c.rotationSpeed() < .1f || c.rotationSpeed() > 4f)
                        throw new IllegalArgumentException("rotationSpeed");
                    PHYSICS.load(c); },
                "Source tick/rotation, half model spread. Height-offset exact-version/block predicates and original model renderSeed are unresolved.") {
            @Override public void tick(MinecraftClient client) { VisualItems.tick(client); }
            @Override public void disconnected() { VisualItems.disconnected(); }
        });
        register(new Bridge("hit-color", "HIT_COLOR", () -> HIT_COLOR.settings,
                () -> HIT_COLOR.settings.enabled, v -> HIT_COLOR.settings.enabled = v,
                () -> properties(HIT_COLOR.settings.save()), p -> HIT_COLOR.settings.load(properties(p)),
                "Native damage-overlay pixels and equipped armor glint cancellation. OverlayMod observation is supplied through overlayState()."));
        register(new Bridge("glint-colorizer", "GLINT_COLORIZER", GLINT::settings, GLINT::enabled, GLINT::setEnabled,
                () -> properties(GLINT.save()), p -> GLINT.load(properties(p)),
                "Version-28 native glint color and source showGlint cancellation. Legacy Lunar equation, texture passes and shader-mod integration are not implemented."));
        register(new Bridge("particle-changer", "PARTICLE_CHANGER", () -> VisualParticles.policy().settings(),
                () -> VisualParticles.policy().enabled(), v -> VisualParticles.policy().setEnabled(v),
                () -> properties(VisualParticles.policy().save()), p -> VisualParticles.policy().load(properties(p)),
                "Native spawn cancellation, amount, color/alpha/scale, duplicate jitter, block hiding and enchant attacks. Blood renderer/sound and non-emitter first-person sites are absent."));
        register(new Bridge("mob-size", "MOB_SIZE", () -> VisualMobs.policy().settings,
                () -> VisualMobs.policy().settings.enabled, v -> VisualMobs.policy().settings.enabled = v,
                () -> properties(VisualMobs.policy().save()), p -> VisualMobs.policy().load(properties(p)),
                "Exact vanilla runtime-class options, player/NPC scaling and label correction. Skyblock admission requires an external predicate; no turbo entity cache exists."));
        register(new Bridge("item-customizer", "ITEM_CUSTOMIZER", VisualItems::customizer,
                () -> VisualItems.customizer().enabled, v -> VisualItems.customizer().enabled = v,
                () -> JSON.toJsonTree(VisualItems.customizerOptions()).getAsJsonObject(),
                p -> VisualItems.customizer().load(map(p)),
                "Source held before/after transforms, empty arms and dropped-item scale. Maps and animation host consumers are not yet supplied.") {
            @Override public void tick(MinecraftClient client) { VisualItems.runDeferred(); }
            @Override public java.util.List<Action> actions() {
                return java.util.List.of(
                        new Action("Add main-hand held override", () -> { invalidateEditor(); VisualItems.selectHeld(true); }),
                        new Action("Remove main-hand held override", () -> { invalidateEditor(); VisualItems.selectHeld(false); }),
                        new Action("Add main-hand dropped scale", () -> { invalidateEditor(); VisualItems.selectDropped(true); }),
                        new Action("Remove main-hand dropped scale", () -> { invalidateEditor(); VisualItems.selectDropped(false); }));
            }
        });
        register(new Bridge("block-outline", "BLOCK_OUTLINE", () -> OUTLINE.settings,
                () -> OUTLINE.settings.enabled, v -> OUTLINE.settings.enabled = v,
                () -> properties(OUTLINE.settings.save()), p -> OUTLINE.settings.load(properties(p)),
                "Source modern outline/overlay geometry, colors, width and multi-block selection. Spectator selection remains subject to the vanilla host gate.") {
            @Override public void tick(MinecraftClient client) {
                if (client.world != null && !client.isPaused()) OUTLINE.onTraversalEvent();
            }
        });
        register(new Bridge("shiny-pots", "SHINY_POTS", () -> SHINY_POTS.settings,
                () -> SHINY_POTS.settings.enabled, v -> SHINY_POTS.settings.enabled = v,
                () -> properties(SHINY_POTS.save()), p -> SHINY_POTS.load(properties(p)),
                "Recovered version-28 layer tint/request with new Fabric square/bottle/18px GUI-slot glint passes. Bottle masks use native sprite alpha frame zero; special model renderers are not intercepted."));
        VisualEvidence.install();
        installed = true;
    }

    private static void register(ModuleBridge bridge) {
        var registry = PortableModuleRegistry.instance();
        var previous = registered.get(bridge.id());
        if (previous != null && registry.find(bridge.id()) == previous) return;
        registry.register(bridge);
        registered.put(bridge.id(), bridge);
    }
    private static Map<String, Object> fovOptions() {
        Map<String, Object> out = new LinkedHashMap<>();
        for (Fov.Toggle option : Fov.Toggle.values()) out.put(option.key, FOV.settings().get(option));
        for (Fov.Degrees option : Fov.Degrees.values()) out.put(option.key, FOV.settings().get(option));
        for (Fov.Adjustment option : Fov.Adjustment.values()) out.put(option.key, FOV.settings().get(option));
        return out;
    }
    private static Map<String, Object> fogOptions() {
        Map<String, Object> out = new LinkedHashMap<>();
        for (Fog.DensityOption option : Fog.DensityOption.values()) out.put(option.key, FOG.settings().density(option));
        for (Fog.ColorOption option : Fog.ColorOption.values()) {
            var color = FOG.settings().color(option);
            out.put(option.toggleKey, color.enabled());
            out.put(option.key, Map.of("value", color.argb(), "chroma", color.chroma(), "chromaSpeed", color.chromaSpeed(),
                    "chromaType", color.chromaType().name().toLowerCase(java.util.Locale.ROOT)));
        }
        return out;
    }
    private static Map<String, Object> weatherOptions() {
        var settings = WEATHER.settings(); var color = settings.rainColor();
        Map<String, Object> out = new LinkedHashMap<>(WEATHER.saveOptions());
        out.put("weatherMode", settings.weatherMode().id()); out.put("rainStrength", settings.rainStrength());
        out.put("rainColor", Map.of("value", color.argb(), "chroma", color.chroma(), "chromaSpeed", color.chromaSpeed(),
                "chromaType", color.chromaType().name().toLowerCase(java.util.Locale.ROOT)));
        out.put("thunderStorm", settings.thunderStorm()); out.put("playThunderSound", settings.playThunderSound());
        out.put("lightningFreq", settings.lightningFreq()); out.put("lightningRadiusXZ", settings.lightningRadiusXZ());
        out.put("lightningOffsetY", settings.lightningOffsetY()); return out;
    }
    static JsonObject properties(Properties p) {
        JsonObject out = new JsonObject();
        p.stringPropertyNames().stream().sorted().forEach(k -> out.addProperty(k, p.getProperty(k)));
        return out;
    }
    static Properties properties(JsonObject json) {
        Properties out = new Properties();
        json.entrySet().forEach(e -> out.setProperty(e.getKey(), e.getValue().getAsString()));
        return out;
    }
    static Map<String, Object> map(JsonObject p) {
        return JSON.fromJson(p, new TypeToken<LinkedHashMap<String, Object>>() {}.getType());
    }
    private static JsonObject options(Map<String, ?> values, boolean enabled) {
        JsonObject out = JSON.toJsonTree(values).getAsJsonObject();
        out.addProperty("enabled", enabled); return out;
    }
    private static boolean enabled(JsonObject p) { return p.has("enabled") && p.get("enabled").getAsBoolean(); }

    private static class Bridge implements ModuleBridge {
        private final String id, sourceId, limitations;
        private final Supplier<Object> settings;
        private final BooleanSupplier enabled;
        private final Consumer<Boolean> enable;
        private final Supplier<JsonObject> save;
        private final Consumer<JsonObject> load;
        private CodecSettings editor;
        Bridge(String id, String sourceId, Supplier<Object> settings, BooleanSupplier enabled,
               Consumer<Boolean> enable, Supplier<JsonObject> save, Consumer<JsonObject> load, String limitations) {
            this.id = id; this.sourceId = sourceId; this.settings = settings; this.enabled = enabled;
            this.enable = enable; this.save = save; this.load = load; this.limitations = limitations;
        }
        public String id() { return id; }
        public String sourceId() { return sourceId; }
        public Object settings() {
            if (editor == null) editor = new CodecSettings(save.get());
            return editor.settings();
        }
        public boolean enabled() { return enabled.getAsBoolean(); }
        public void enabled(boolean value) { enable.accept(value); editor = null; }
        public JsonObject save() { return save.get(); }
        protected final void invalidateEditor() { editor = null; }
        public void load(JsonObject values) { load.accept(values); editor = null; }
        public void changed() {
            if (editor == null) return;
            JsonObject previous = save.get();
            try { load.accept(editor.values()); }
            catch (RuntimeException failure) { load.accept(previous); editor = null; throw failure; }
            editor = null;
        }
        public String limitations() { return limitations; }
    }
}
