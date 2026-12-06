package dev.renderhud.deobfuscated.model;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import dev.lunarmodules.modules.onesevenvisuals.OneSevenVisuals;
import dev.lunarmodules.modules.overlaymod.OverlayMod;
import dev.lunarmodules.modules.shields.Shields;
import dev.lunarmodules.modules.shulkerpreview.ShulkerPreview;
import dev.lunarmodules.modules.threedskins.ThreeDSkinsModule;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.renderhud.deobfuscated.visual.VisualEnvironment;
import dev.lunarmodules.modules.hitcolor.HitColor;
import net.minecraft.client.MinecraftClient;
import org.slf4j.LoggerFactory;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Supplier;

/** Version 28 / Yarn 1.21.4 native owners. Called once by DeobfuscatedModulesClient. */
public final class ModelModules {
    public static final int VERSION = 28;
    public static final ThreeDSkinsModule SKINS = new ThreeDSkinsModule(SkinNative::texture, VERSION,
            e -> LoggerFactory.getLogger("renderhud-model").warn("Skin mesh construction failed", e),
            e -> LoggerFactory.getLogger("renderhud-model").warn("Skin content unavailable", e));
    public static final OneSevenVisuals VISUALS = new OneSevenVisuals(VERSION, true);
    public static final OverlayMod OVERLAY = new OverlayMod(VERSION, new OverlayNative.Services(), (name, path) -> java.util.Optional.empty());
    public static final Shields SHIELDS = new Shields(VERSION, true, Math::random);
    public static final ShulkerPreview SHULKERS = new ShulkerPreview();
    private static final Gson JSON = new Gson();
    private static boolean installed;

    private ModelModules() {}

    public static synchronized void install() {
        if (installed) return;
        register(new Bridge("3d-skins", "3D_SKINS", () -> SKINS.settings, () -> SKINS.settings.enabled,
                v -> SKINS.settings.enabled = v, () -> properties(SKINS.settings.save()), p -> SKINS.settings.load(properties(p)),
                "Native player/head/body/first-person/skull voxel rendering. No Lunar suits/emotes or external cosmetic stack; original corner-join ambiguity remains.") {
            public void tick(MinecraftClient client) { SkinNative.tick(client); }
            public void disconnected() { SkinNative.disconnected(); }
            public List<Action> actions() { return List.of(new Action("Voxel sizes and distance", () -> ModelOptionsScreen.open(id()))); }
        });
        register(new Bridge("one-seven-visuals", "ONE_SEVEN_VISUALS", VISUALS::save, VISUALS::enabled, VISUALS::enabled,
                () -> JSON.toJsonTree(VISUALS.save()).getAsJsonObject(), p -> VISUALS.load(JSON.fromJson(p, OneSevenVisuals.Configuration.class)),
                "Version-28 modern child transforms, attack swing and native eye-height easing. Child defaults remain disabled. Legacy GL glint listener applies only to versions 1/5, not 28.") {
            public void tick(MinecraftClient client) { OldVisualsNative.tick(client); }
            public List<Action> actions() { return List.of(new Action("Modern items and animations", () -> ModelOptionsScreen.open(id()))); }
        });
        register(new Bridge("overlay-mod", "OVERLAY_MOD", () -> OVERLAY.settings, OVERLAY::isEnabled, OVERLAY::setEnabled,
                () -> { JsonObject p = JSON.toJsonTree(OVERLAY.settings.save()).getAsJsonObject(); p.addProperty("enabled", OVERLAY.isEnabled()); return p; },
                p -> { OVERLAY.settings.load(map(p)); OVERLAY.setEnabled(p.has("enabled") && p.get("enabled").getAsBoolean()); },
                "Native sprite processing and render consumers. Texture changes reload the active resource packs. OptiFine CTM metadata, missing Lunar barrier image and external Turbo cache are unavailable.") {
            public void tick(MinecraftClient client) { OVERLAY.tick(client.world != null); OverlayNative.tick(client); }
            public List<Action> actions() { return List.of(new Action("Textures and render policies", () -> ModelOptionsScreen.open(id()))); }
        });
        register(new Bridge("shields", "SHIELDS", SHIELDS::save, SHIELDS::enabled,
                v -> { JsonObject p = JSON.toJsonTree(SHIELDS.save()).getAsJsonObject(); p.addProperty("enabled", v); SHIELDS.load(JSON.fromJson(p, Shields.Configuration.class)); },
                () -> JSON.toJsonTree(SHIELDS.save()).getAsJsonObject(), p -> SHIELDS.load(JSON.fromJson(p, Shields.Configuration.class)),
                "Recovered remote shield use/countdowns/status/sounds and tint on the native held shield. Source MISMATCH/code-length retained. Original cosmetic mesh/Molang and canShieldBeAttacked are absent; pre-attack/area synthesis is not registered.") {
            public void tick(MinecraftClient client) { ShieldNative.tick(); }
            public List<Action> actions() { return List.of(new Action("Shield colors and blocking", () -> ModelOptionsScreen.open(id()))); }
        });
        register(new Bridge("shulker-preview", "SHULKER_PREVIEW", () -> SHULKERS.settings, () -> SHULKERS.settings.enabled,
                v -> SHULKERS.settings.enabled = v, () -> JSON.toJsonTree(SHULKERS.settings).getAsJsonObject(), p -> {
                    ShulkerPreview.Settings s = JSON.fromJson(p, ShulkerPreview.Settings.class);
                    SHULKERS.settings.enabled = s.enabled; SHULKERS.settings.alwaysPreview = s.alwaysPreview;
                    SHULKERS.settings.coloredShulkerPreview = s.coloredShulkerPreview; SHULKERS.settings.previewKey = s.previewKey;
                }, "Native container component, tooltip cancellation, texture/title/item rendering. Uses 1.21.4 GUI item depth instead of the removed global item-renderer z field.") {
            public void disconnected() { SHULKERS.onContainerEvent(); }
        });
        SkinNative.install();
        VisualEnvironment.overlayState(() -> new HitColor.OverlayState(OVERLAY.isEnabled(), OVERLAY.disableDamageOverlay()));
        VisualEnvironment.hiddenFoliage(OVERLAY::hideFoliage);
        ModelEvidence.install();
        installed = true;
    }

    private static void register(ModuleBridge bridge) { PortableModuleRegistry.instance().register(bridge); }
    private static Map<String, Object> map(JsonObject p) { return JSON.fromJson(p, new TypeToken<LinkedHashMap<String, Object>>() {}.getType()); }
    private static JsonObject properties(Properties p) {
        JsonObject j = new JsonObject(); p.stringPropertyNames().stream().sorted().forEach(k -> j.addProperty(k, p.getProperty(k))); return j;
    }
    private static Properties properties(JsonObject j) {
        Properties p = new Properties(); j.entrySet().forEach(e -> p.setProperty(e.getKey(), e.getValue().getAsString())); return p;
    }
    private static JsonObject merge(JsonObject current, JsonObject supplied) {
        JsonObject complete = current.deepCopy();
        supplied.entrySet().forEach(entry -> {
            if (entry.getValue().isJsonNull()) throw new IllegalArgumentException("Null setting: " + entry.getKey());
            var old = complete.get(entry.getKey());
            complete.add(entry.getKey(), old != null && old.isJsonObject() && entry.getValue().isJsonObject()
                    ? merge(old.getAsJsonObject(), entry.getValue().getAsJsonObject()) : entry.getValue().deepCopy());
        });
        return complete;
    }
    private static class Bridge implements ModuleBridge {
        private final String id, source, limits;
        private final Supplier<Object> settings;
        private final BooleanSupplier enabled;
        private final Consumer<Boolean> enable;
        private final Supplier<JsonObject> save;
        private final Consumer<JsonObject> load;
        Bridge(String id, String source, Supplier<Object> settings, BooleanSupplier enabled, Consumer<Boolean> enable,
               Supplier<JsonObject> save, Consumer<JsonObject> load, String limits) {
            this.id = id; this.source = source; this.settings = settings; this.enabled = enabled;
            this.enable = enable; this.save = save; this.load = load; this.limits = limits;
        }
        public String id() { return id; }
        public String sourceId() { return source; }
        public Object settings() { return settings.get(); }
        public boolean enabled() { return enabled.getAsBoolean(); }
        public void enabled(boolean value) { enable.accept(value); }
        public JsonObject save() { return save.get(); }
        public void load(JsonObject p) { load.accept(merge(save.get(), p)); }
        public String limitations() { return limits; }
    }
}
