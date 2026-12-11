package dev.renderhud.client;

import com.google.gson.JsonObject;
import dev.renderhud.core.HudScaleConfigStore;
import dev.renderhud.core.HudScalePolicy;
import dev.renderhud.core.HudScaleSettings;
import dev.renderhud.core.HudSettings;
import dev.renderhud.core.LocalHudModule;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.renderhud.deobfuscated.settings.RecoveredModuleSettingsPages;
import dev.renderhud.menu.LunarGlobalSettingsCatalog;
import dev.renderhud.menu.LunarGlobalSettingsCatalog.Setting;
import dev.renderhud.menu.LunarGlobalSettingsStore;
import dev.renderhud.menu.NativeModuleSettings;
import dev.renderhud.menu.NativeModuleSettingsLayout;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Supplier;

/** Native SETTINGS tab and its three recovered global category pages. */
public final class LunarGlobalSettingsPage implements NativeModuleSettings.Page {
    private static Owner liveOwner;
    private final Owner owner;
    private final String category;
    private String capturing;

    private LunarGlobalSettingsPage(Owner owner, String category) {
        this.owner = owner;
        this.category = category;
    }

    /** All category pages share the same live settings owner. Opening a page does not save defaults. */
    public static NativeModuleSettings.Page create() { return new LunarGlobalSettingsPage(owner(), null); }

    private static synchronized Owner owner() {
        if (liveOwner == null) {
            liveOwner = new Owner(MinecraftClient.getInstance());
            Owner installed = liveOwner;
            ClientTickEvents.END_CLIENT_TICK.register(installed::tick);
        }
        return liveOwner;
    }

    /**
     * Optional shell/runtime bindings for recovered controls owned outside this file.
     * A binding must read live state and apply AND persist through that owner's save path.
     * Unbound controls stay disabled; no writable stand-in service is created.
     */
    public static void bindLiveSetting(String id, Supplier<Object> read, Consumer<Object> applyAndSave) {
        LunarGlobalSettingsCatalog.setting(id);
        owner().bindings.put(id, new Binding(Objects.requireNonNull(read), Objects.requireNonNull(applyAndSave)));
    }

    /** The native wardrobe renderer consumes the same persisted values as Locker and SETTINGS. */
    static void bindCosmeticRuntime(dev.renderhud.cosmetics.render.CosmeticRenderRuntime runtime) {
        Owner settings = owner();
        Runnable apply = () -> runtime.settings(new dev.renderhud.cosmetics.cloth.CosmeticRenderPolicy.GlobalSettings(
                Boolean.TRUE.equals(settings.local.get("renderClothCloaks")),
                Boolean.TRUE.equals(settings.local.get("showCloakOnElytra")),
                Boolean.TRUE.equals(settings.local.get("scaleHatWithSkinLayer"))),
                Boolean.TRUE.equals(settings.local.get("renderCosmeticParticles")),
                (String) settings.local.get("cosmeticRenderMode"));
        for (String id : List.of("renderClothCloaks", "showCloakOnElytra", "renderCosmeticParticles", "cosmeticRenderMode")) {
            settings.bindings.put(id, new Binding(() -> settings.local.get(id), value -> {
                settings.saveLocal(id, value);
                apply.run();
            }));
        }
        apply.run();
    }

    @Override public String id() { return category == null ? "global-settings" : "global-settings:" + category; }
    @Override public String title() { return category == null ? "Settings" : switch (category) {
        case "general" -> "General";
        case "performance" -> "Performance";
        case "controls" -> "Controls";
        default -> throw new IllegalStateException(category);
    }; }
    @Override public String description() {
        if (capturing != null) return "Press a key or mouse button. Backspace clears; Escape cancels.";
        if (!owner.notice.isBlank()) return owner.notice;
        if (category == null) return "General, performance, and controls settings.";
        return category.equals("general") ? "Global appearance changes apply to all compatible installed modules."
                : category.equals("performance") ? "Client performance and frame limits."
                : "Change the live bindings used by the installed modules.";
    }
    private List<Setting> settings() {
        return LunarGlobalSettingsCatalog.settings().stream()
                .filter(setting -> category == null || category.equals(setting.category())).toList();
    }
    @Override public List<NativeModuleSettings.Option> options() {
        return category == null ? List.of() : settings().stream().map(Setting::option).toList();
    }
    @Override public boolean structured() { return true; }
    @Override public List<NativeModuleSettings.Node> nodes() {
        if (category == null) return List.of(new NativeModuleSettings.Action("general", "General"),
                new NativeModuleSettings.Action("performance", "Performance"), new NativeModuleSettings.Action("controls", "Controls"));
        Map<String, List<NativeModuleSettings.Node>> sections = new LinkedHashMap<>();
        for (Setting setting : settings()) {
            NativeModuleSettings.Item item = new NativeModuleSettings.Item(setting.option(), page ->
                    !setting.id().equals("spraySnapKeybind") || Boolean.FALSE.equals(page.value("sprayAlwaysSnap")));
            sections.computeIfAbsent(setting.section(), ignored -> new ArrayList<>()).add(item);
        }
        List<NativeModuleSettings.Node> result = new ArrayList<>();
        sections.forEach((section, items) -> result.add(new NativeModuleSettings.Group(
                NativeModuleSettingsLayout.SECTION_PREFIX + category + ":" + section, section, items, true)));
        return List.copyOf(result);
    }
    @Override public NativeModuleSettings.Page childPage(String actionId) {
        return category == null && List.of("general", "performance", "controls").contains(actionId)
                ? new LunarGlobalSettingsPage(owner, actionId) : null;
    }
    @Override public Object value(String id) {
        if (id.equals(capturing)) return "Press a key...";
        Setting setting = LunarGlobalSettingsCatalog.setting(id);
        Binding binding = owner.binding(id);
        return binding == null ? setting.defaults() : binding.read().get();
    }
    @Override public Object defaultValue(String id) { return LunarGlobalSettingsCatalog.setting(id).defaults(); }
    @Override public boolean enabled(String id) {
        if (category == null) return List.of("general", "performance", "controls").contains(id);
        return owner.binding(id) != null;
    }
    @Override public boolean canReset(String id) { return category != null && enabled(id); }
    @Override public void update(String id, String encoded) {
        Setting setting = LunarGlobalSettingsCatalog.setting(id);
        Binding binding = owner.binding(id);
        if (binding == null) throw new IllegalStateException(setting.option().label() + " requires an unavailable runtime owner");
        Object decoded = setting.decode(encoded);
        binding.write().accept(decoded);
        owner.notice = "";
    }
    @Override public void reset(String id) {
        if (canReset(id)) update(id, LunarGlobalSettingsCatalog.setting(id).encode(defaultValue(id)));
    }
    @Override public void resetAll() {
        // Source category reset must not reset another category or module enable/placement state.
        for (Setting setting : settings()) if (owner.binding(setting.id()) != null) {
            owner.binding(setting.id()).write().accept(setting.defaults());
        }
        owner.notice = "";
    }
    @Override public void performAction(String id) {
        if (enabled(id) && LunarGlobalSettingsCatalog.setting(id).option().kind() == NativeModuleSettings.Kind.KEYBIND)
            capturing = id;
        else throw new IllegalArgumentException("Unsupported global action: " + id);
    }
    @Override public boolean keyPressed(int key, int scanCode, int modifiers) {
        if (capturing == null) return false;
        if (key == GLFW.GLFW_KEY_ESCAPE) { capturing = null; return true; }
        String id = capturing;
        InputUtil.Key selected = key == GLFW.GLFW_KEY_BACKSPACE || key == GLFW.GLFW_KEY_DELETE
                ? InputUtil.UNKNOWN_KEY : InputUtil.fromKeyCode(key, scanCode);
        update(id, selected.getTranslationKey());
        capturing = null;
        return true;
    }
    @Override public boolean mousePressed(int button) {
        if (capturing == null) return false;
        update(capturing, InputUtil.Type.MOUSE.createFromCode(button).getTranslationKey());
        capturing = null;
        return true;
    }

    private record Binding(Supplier<Object> read, Consumer<Object> write) { }

    private static final class Owner {
        private static final List<String> GLOBAL_STYLES = List.of("textColor", "borderColor", "bracketColor",
                "backgroundColor", "backgroundHeight", "backgroundWidth", "borderThickness", "background", "brackets", "border", "textShadow");
        private final MinecraftClient client;
        private final LunarGlobalSettingsStore store;
        private final Map<String, Binding> bindings = new LinkedHashMap<>();
        private final Map<String, Object> local = new LinkedHashMap<>();
        private String notice = "";

        Owner(MinecraftClient client) {
            this.client = Objects.requireNonNull(client);
            store = new LunarGlobalSettingsStore(FabricLoader.getInstance().getConfigDir().resolve("renderhud-global-settings.json"));
            for (Setting setting : LunarGlobalSettingsCatalog.settings()) local.put(setting.id(), setting.defaults());
            try {
                JsonObject loaded = store.load();
                for (Setting setting : LunarGlobalSettingsCatalog.settings()) if (loaded.has(setting.id())) {
                    local.put(setting.id(), setting.option().kind() == NativeModuleSettings.Kind.COLOR
                            ? loaded.get(setting.id()).getAsInt() : setting.decode(loaded.get(setting.id()).getAsString()));
                }
            } catch (IOException invalid) { notice = invalid.getMessage(); }
            bindings.put("rawMouseInput", new Binding(() -> client.options.getRawMouseInput().getValue(), value -> {
                client.options.getRawMouseInput().setValue((Boolean) value);
                client.getWindow().setRawMouseMotion((Boolean) value);
                client.options.write();
            }));
            for (String id : List.of("shouldLimitUnfocusedFps", "limitFps", "menuFpsLimit")) localBinding(id);
            bindings.put("tutorialHints", new Binding(() -> local.get("tutorialHints"), value -> {
                saveLocal("tutorialHints", value);
                if ((Boolean) value) client.getTutorialManager().createHandler();
                else client.getTutorialManager().destroyHandler();
            }));
            for (String id : GLOBAL_STYLES) bindings.put(id, new Binding(() -> local.get(id), value -> {
                applyToAll(id, value);
                saveLocal(id, value);
            }));
        }

        private void localBinding(String id) { bindings.put(id, new Binding(() -> local.get(id), value -> saveLocal(id, value))); }
        private void saveLocal(String id, Object value) {
            try { store.save(Map.of(id, value)); }
            catch (IOException failure) { throw new UncheckedIOException(failure); }
            local.put(id, value);
        }
        private Binding binding(String id) {
            if (bindings.containsKey(id)) return bindings.get(id);
            KeyBinding key = key(id);
            if (key != null) return new Binding(key::getBoundKeyTranslationKey, value -> {
                InputUtil.Key selected = InputUtil.fromTranslationKey((String) value);
                key.setBoundKey(selected);
                KeyBinding.updateKeysByCode();
                client.options.write();
            });
            if ((id.equals("useMinecraftScale") || id.equals("highDPIScale")) && scaleRuntime() != null)
                return new Binding(() -> id.equals("useMinecraftScale") ? scaleRuntime().settings().mode.name()
                        : scaleRuntime().settings().highDpiScale, value -> {
                    MinecraftHudScaleRuntime runtime = scaleRuntime();
                    HudScaleSettings next = runtime.settings().copy();
                    if (id.equals("useMinecraftScale")) next.mode = HudScalePolicy.Mode.valueOf((String) value);
                    else next.highDpiScale = (Boolean) value;
                    try { new HudScaleConfigStore(FabricLoader.getInstance().getConfigDir().resolve("renderhud-scale.json")).save(next); }
                    catch (IOException failure) { throw new UncheckedIOException(failure); }
                    runtime.replaceSettings(next);
                    runtime.refresh(client);
                });
            return null;
        }
        private KeyBinding key(String id) {
            String translation = switch (id) {
                case "modMenu" -> "key.renderhud.menu";
                // NavigationModules registers the recovered M toggle owner under this literal translation key.
                case "waypointsKeybind" -> "Navigation: toggle waypoints";
                default -> null;
            };
            if (translation == null) return null;
            for (KeyBinding key : client.options.allKeys) if (key.getTranslationKey().equals(translation)) return key;
            return null;
        }
        private MinecraftHudScaleRuntime scaleRuntime() {
            // Local application class/field, unaffected by Minecraft production name remapping.
            RenderHudClient hud = RenderHudClient.instance();
            if (hud == null) return null;
            try {
                Field field = RenderHudClient.class.getDeclaredField("scaleRuntime");
                if (!field.trySetAccessible()) return null;
                return (MinecraftHudScaleRuntime) field.get(hud);
            } catch (ReflectiveOperationException unavailable) { return null; }
        }
        private void tick(MinecraftClient current) {
            int cap = current.options.getMaxFps().getValue();
            if (current.world == null) cap = Math.min(cap, ((Number) local.get("menuFpsLimit")).intValue());
            if (!current.isWindowFocused() && Boolean.TRUE.equals(local.get("shouldLimitUnfocusedFps")))
                cap = Math.min(cap, ((Number) local.get("limitFps")).intValue());
            // Separate transient cap: options.txt retains the user's configured world FPS limit.
            current.getInactivityFpsLimiter().setMaxFps(cap);
            if (Boolean.FALSE.equals(local.get("tutorialHints"))) current.getTutorialManager().destroyHandler();
        }

        private void applyToAll(String id, Object value) {
            RenderHudClient hud = RenderHudClient.instance();
            if (hud == null) throw new IllegalStateException("HUD modules are not initialized");
            Setting definition = LunarGlobalSettingsCatalog.setting(id);
            String encoded = definition.encode(value);
            List<String> failures = new ArrayList<>();
            // Every registered module retains its own validation and persistence callback.
            Map<String, NativeModuleSettings.Page> pages = new LinkedHashMap<>();
            for (var bridge : PortableModuleRegistry.instance().entries())
                pages.put(bridge.id(), RecoveredModuleSettingsPages.create(bridge.id()));
            List<String> localIds = new ArrayList<>(List.of("coordinates", "f3-display", "direction-hud", "armor-status"));
            for (LocalHudModule module : LocalHudModule.values()) if (!localIds.contains(module.id())) localIds.add(module.id());
            for (String module : localIds) if (!pages.containsKey(module)) pages.put(module, NativeModuleSettingsPages.create(module, hud));
            for (var page : pages.values()) for (var option : page.options()) {
                String path = option.id().replaceFirst("\\.hex$", "");
                if (!(path.equals(id) || path.endsWith("." + id))) continue;
                if (!page.enabled(option.id()) || option.kind() != definition.option().kind()) continue;
                try {
                    String next = encoded;
                    if (option.kind() == NativeModuleSettings.Kind.SLIDER) {
                        double number = ((Number) value).doubleValue();
                        next = Double.toString(Math.clamp(number, option.min(), option.max()));
                    }
                    page.update(option.id(), next);
                } catch (RuntimeException failure) { failures.add(page.title() + ": " + failure.getMessage()); }
            }
            // FPS has a dedicated editor and store; it is one recipient of the global operation.
            HudSettings fps = new com.google.gson.Gson().fromJson(new com.google.gson.Gson().toJson(hud.settings()), HudSettings.class);
            try {
                Field field = HudSettings.class.getField(id);
                if (field.getType() == float.class) field.setFloat(fps, ((Number) value).floatValue());
                else if (field.getType() == int.class) field.setInt(fps, ((Number) value).intValue());
                else field.set(fps, value);
                fps.normalize();
                hud.applyAndSave(fps);
            } catch (ReflectiveOperationException | RuntimeException failure) { failures.add("FPS: " + failure.getMessage()); }
            if (!failures.isEmpty()) throw new IllegalStateException("Some modules could not save: " + String.join("; ", failures));
        }
    }
}
