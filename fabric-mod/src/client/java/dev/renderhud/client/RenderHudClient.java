package dev.renderhud.client;

import dev.renderhud.core.FpsHudLayout;
import dev.renderhud.core.FpsHudPainter;
import dev.renderhud.core.HudConfigStore;
import dev.renderhud.core.HudSettings;
import dev.renderhud.core.HudScaleConfigStore;
import dev.renderhud.core.LunarTranslations;
import dev.renderhud.core.HudScalePolicy;
import dev.renderhud.core.HudScaleSettings;
import dev.renderhud.core.LocalHudModule;
import dev.renderhud.core.LocalHudSettings;
import dev.renderhud.core.LocalHudState;
import dev.renderhud.core.LocalHudStateConfigStore;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.EnumSet;
import java.util.EnumMap;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalDouble;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.minecraft.client.gui.screen.Screen;
import dev.renderhud.modules.timechanger.TimeChangerClientAdapter;
import dev.renderhud.modules.timechanger.TimeChangerConfigStore;
import dev.renderhud.modules.timechanger.TimeChangerSettings;
import dev.renderhud.modules.zoom.ZoomConfigStore;
import dev.renderhud.modules.zoom.ZoomSettings;
import dev.renderhud.modules.hitbox.HitboxClient;
import dev.renderhud.modules.chunkborders.ChunkBordersRuntime;
import dev.renderhud.modules.lighting.LightingClientRuntime;
import dev.renderhud.modules.lighting.LightingConfigStore;
import dev.renderhud.modules.lighting.LightingSettings;
import dev.renderhud.modules.crosshair.CrosshairConfigStore;
import dev.renderhud.modules.crosshair.CrosshairRenderer;
import dev.renderhud.modules.crosshair.CrosshairSettings;
import dev.renderhud.modules.cooldown.CooldownConfigStore;
import dev.renderhud.modules.cooldown.CooldownRenderPlan;
import dev.renderhud.modules.cooldown.CooldownSettings;
import dev.renderhud.modules.cooldown.CooldownStore;
import dev.renderhud.modules.chunkborders.ChunkBordersConfigStore;
import dev.renderhud.modules.chunkborders.ChunkBordersSettings;
import dev.renderhud.modules.hitbox.HitboxConfigStore;
import dev.renderhud.modules.hitbox.HitboxSettings;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.renderhud.deobfuscated.settings.DeobfuscatedSettingsCatalog;
import dev.renderhud.deobfuscated.settings.RecoveredModuleSettingsPages;

public final class RenderHudClient implements ClientModInitializer {
    private static RenderHudClient instance;
    private static final Logger LOGGER = LoggerFactory.getLogger("renderhud");
    private final FpsHudPainter painter = new FpsHudPainter();
    private final dev.renderhud.core.CoordinatesHudPainter coordinatesPainter = new dev.renderhud.core.CoordinatesHudPainter();
    private HudSettings settings = new HudSettings();
    private dev.renderhud.core.CoordinatesSettings coordinates = new dev.renderhud.core.CoordinatesSettings();
    private dev.renderhud.core.CoordinatesChildPlacementState coordinatesPlacement =
            dev.renderhud.core.CoordinatesChildPlacementState.defaults();
    private dev.renderhud.core.F3DisplayState f3State = dev.renderhud.core.F3DisplayState.defaults();
    private dev.renderhud.core.DirectionHudState directionState = dev.renderhud.core.DirectionHudState.defaults();
    private dev.renderhud.core.ArmorStatusState armorState = dev.renderhud.core.ArmorStatusState.defaults();
    private TimeChangerSettings timeChangerSettings = new TimeChangerSettings();
    private TimeChangerConfigStore timeChangerStore;
    private TimeChangerClientAdapter timeChangerAdapter;
    private ZoomSettings zoomSettings = new ZoomSettings();
    private ZoomConfigStore zoomStore;
    private ZoomRuntime zoomRuntime;
    private LightingSettings lightingSettings = new LightingSettings();
    private LightingConfigStore lightingStore;
    private LightingClientRuntime lightingRuntime;
    private CrosshairSettings crosshairSettings = new CrosshairSettings();
    private CrosshairConfigStore crosshairStore;
    private CrosshairRenderer crosshairRenderer;
    private CooldownSettings cooldownSettings = new CooldownSettings();
    private CooldownConfigStore cooldownStore;
    private final CooldownStore cooldownEntries = new CooldownStore();
    private ChunkBordersConfigStore chunkBordersStore;
    private HitboxConfigStore hitboxStore;
    private KeyBinding zoomKey;
    private net.minecraft.client.gui.screen.Screen zoomScreen;
    private KeyBinding timeIncreaseKey;
    private KeyBinding timeDecreaseKey;
    private boolean timeChangerDirty;
    private final EnumMap<LocalHudModule, LocalHudState> localHudStates = new EnumMap<>(LocalHudModule.class);
    private final EnumMap<LocalHudModule, LocalHudStateConfigStore> localHudStores = new EnumMap<>(LocalHudModule.class);
    private final long playtimeStartMillis = System.currentTimeMillis();
    private final LocalHudClientRuntime localHudRuntime = new LocalHudClientRuntime();
    private HudConfigStore store;
    private dev.renderhud.core.CoordinatesConfigStore coordinatesStore;
    private dev.renderhud.core.CoordinatesStateConfigStore coordinatesStateStore;
    private HudScaleConfigStore scaleStore;
    private MinecraftHudScaleRuntime scaleRuntime;
    private Path f3StatePath;
    private Path directionStatePath;
    private Path armorStatePath;
    private MenuController menus;
    private boolean webKeybindsAllowed = true;

    @Override
    public void onInitializeClient() {
        instance = this;
        dev.renderhud.cosmetics.render.CosmeticRenderRuntime.install();
        DeobfuscatedSettingsCatalog.install();
        HitboxClient.initialize();
        ChunkBordersRuntime.install(next -> {
            try { applyChunkBordersAndSave(next); }
            catch (UncheckedIOException failure) { LOGGER.error("Cannot save renderhud-chunk-borders.json", failure); }
        });
        store = new HudConfigStore(FabricLoader.getInstance().getConfigDir().resolve("renderhud.json"));
        coordinatesStore = new dev.renderhud.core.CoordinatesConfigStore(
                FabricLoader.getInstance().getConfigDir().resolve("renderhud-coordinates.json"));
        coordinatesStateStore = new dev.renderhud.core.CoordinatesStateConfigStore(
                FabricLoader.getInstance().getConfigDir().resolve("renderhud-coordinates-state.json"));
        scaleStore = new HudScaleConfigStore(
                FabricLoader.getInstance().getConfigDir().resolve("renderhud-scale.json"));
        Path configDir = FabricLoader.getInstance().getConfigDir();
        f3StatePath = configDir.resolve("renderhud-f3-display.json");
        directionStatePath = configDir.resolve("renderhud-direction-hud.json");
        armorStatePath = configDir.resolve("renderhud-armor-status.json");
        timeChangerStore = new TimeChangerConfigStore(configDir.resolve("renderhud-time-changer.json"));
        zoomStore = new ZoomConfigStore(configDir.resolve("renderhud-zoom.json"));
        lightingStore = new LightingConfigStore(configDir.resolve("renderhud-lighting.json"));
        crosshairStore = new CrosshairConfigStore(configDir.resolve("renderhud-crosshair.json"));
        cooldownStore = new CooldownConfigStore(configDir.resolve("renderhud-cooldowns.json"));
        chunkBordersStore = new ChunkBordersConfigStore(configDir.resolve("renderhud-chunk-borders.json"));
        hitboxStore = new HitboxConfigStore(configDir.resolve("renderhud-hitbox.json"));
        for (LocalHudModule module : LocalHudModule.values()) {
            localHudStores.put(module, new LocalHudStateConfigStore(
                    configDir.resolve("renderhud-" + module.id() + ".json"), module));
            localHudStates.put(module, LocalHudState.defaults(module));
        }
        SimpleModules.load(configDir);
        try {
            settings = store.load();
        } catch (IOException failure) {
            LOGGER.error("Cannot read renderhud.json; using in-memory defaults", failure);
        }
        try {
            coordinates = coordinatesStore.load();
        } catch (IOException failure) {
            LOGGER.error("Cannot read renderhud-coordinates.json; using in-memory defaults", failure);
        }
        try {
            coordinatesPlacement = coordinatesStateStore.load();
        } catch (IOException failure) {
            LOGGER.error("Cannot read renderhud-coordinates-state.json; using default movers", failure);
        }
        HudScaleSettings scaleSettings;
        try {
            scaleSettings = scaleStore.load();
        } catch (IOException failure) {
            LOGGER.error("Cannot read renderhud-scale.json; using original defaults", failure);
            scaleSettings = new HudScaleSettings();
        }
        scaleRuntime = new MinecraftHudScaleRuntime(scaleSettings);
        timeChangerAdapter = new TimeChangerClientAdapter();
        zoomRuntime = new ZoomRuntime(new ZoomRuntime.Host() {
            @Override public boolean smoothCamera() { return MinecraftClient.getInstance().options.smoothCameraEnabled; }
            @Override public void setSmoothCamera(boolean enabled) { MinecraftClient.getInstance().options.smoothCameraEnabled = enabled; }
            @Override public void scheduleTerrainUpdate() {
                MinecraftClient client = MinecraftClient.getInstance();
                if (client.worldRenderer != null) client.worldRenderer.scheduleTerrainUpdate();
            }
        });
        loadModuleStates();
        try {
            lightingSettings = lightingStore.load();
        } catch (IOException failure) {
            LOGGER.error("Cannot read renderhud-lighting.json; using defaults", failure);
            lightingSettings = new LightingSettings();
        }
        lightingRuntime = new LightingClientRuntime(MinecraftClient.getInstance(), lightingSettings,
                dev.renderhud.modules.lighting.LightingShaderIntegration::active);
        lightingRuntime.updateSettings(lightingSettings);
        try { crosshairSettings = crosshairStore.load(); }
        catch (IOException failure) { LOGGER.error("Cannot read renderhud-crosshair.json; using defaults", failure); }
        crosshairRenderer = new CrosshairRenderer(MinecraftClient.getInstance());
        crosshairRenderer.apply(crosshairSettings);
        try { cooldownSettings = cooldownStore.load(); }
        catch (IOException failure) { LOGGER.error("Cannot read renderhud-cooldowns.json; using defaults", failure); }
        try { ChunkBordersRuntime.updateSettings(chunkBordersStore.load()); }
        catch (IOException failure) { LOGGER.error("Cannot read renderhud-chunk-borders.json; using defaults", failure); }
        try { dev.renderhud.modules.hitbox.HitboxRuntime.updateSettings(hitboxStore.load()); }
        catch (IOException failure) { LOGGER.error("Cannot read renderhud-hitbox.json; using defaults", failure); }
        timeChangerAdapter.updateSettings(timeChangerSettings);
        zoomRuntime.updateSettings(zoomSettings);
        KeyBinding toggle = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.renderhud.toggle", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_F8, "key.categories.renderhud"));
        KeyBinding menu = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.renderhud.menu", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, "key.categories.renderhud"));
        KeyBinding coordinatesSettings = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.renderhud.coordinates_settings", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_F7,
                "key.categories.renderhud"));
        zoomKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.renderhud.zoom", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_C, "key.categories.renderhud"));
        timeIncreaseKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.renderhud.time_increase", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_BRACKET, "key.categories.renderhud"));
        timeDecreaseKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.renderhud.time_decrease", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_LEFT_BRACKET, "key.categories.renderhud"));
        KeyBinding fullBrightKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.renderhud.full_bright", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_UNKNOWN, "key.categories.renderhud"));
        localHudRuntime.register();
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            LunarModsScreen.resumeNestedSettings(client);
            if (!portableOwns("ping")) localHudRuntime.tick(client, localHudState(LocalHudModule.PING).settings());
            if (!portableOwns("damage-tint")) DamageTintClient.tick(client);
            // Opt-in evidence starts from the client lifecycle without a menu key press.
            if (menus == null && (Boolean.getBoolean("renderhud.gameSmoke")
                    || !System.getProperty(WebRestorationEvidence.OUTPUT_PROPERTY, "").isBlank()))
                menus = new MenuController(this);
            if (menus != null) {
                menus.smokeTick();
                WebRestorationEvidence.tick(client, menus);
            }
            LunarTranslations.setMinecraftLanguage(client.options.language);
            scaleRuntime.refresh(client);
            if (!portableOwns("zoom") && client.currentScreen != zoomScreen) {
                if (client.currentScreen != null) zoomRuntime.screenOpened();
                zoomRuntime.screenChanged();
                zoomScreen = client.currentScreen;
            }
            if (!portableOwns("zoom")) {
                zoomRuntime.key(zoomKey.isPressed(), System.currentTimeMillis());
                zoomRuntime.tick();
            }
            if (!portableOwns("time-changer")) tickTimeChanger(client);
            while (fullBrightKey.wasPressed()) {
                if (!webKeybindsAllowed()) continue;
                if (portableOwns("lighting")) continue;
                if (!lightingSettings.enabled) continue;
                LightingSettings next = lightingSettings.copy();
                next.toggleFullBright();
                try { applyLightingAndSave(next); }
                catch (UncheckedIOException failure) { LOGGER.error("Cannot save renderhud-lighting.json", failure); }
            }
            while (toggle.wasPressed()) {
                if (client.world != null && client.currentScreen == null) {
                    var portable = PortableModuleRegistry.instance().find("fps");
                    if (portable != null) { portable.enabled(!portable.enabled()); PortableModuleRegistry.instance().save(portable); }
                    else { settings.enabled = !settings.enabled; save(); }
                }
            }
            while (menu.wasPressed()) {
                if (webKeybindsAllowed() && client.world != null && client.currentScreen == null) openHudEditor();
            }
            while (coordinatesSettings.wasPressed()) {
                if (client.world != null && client.currentScreen == null) openModuleSettings("coordinates");
            }
            NativeGuiEvidence.tick(client);
        });
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> {
            if (timeChangerDirty) saveTimeChanger();
            if (menus != null) menus.close();
            if (scaleRuntime != null) scaleRuntime.stop();
            if (lightingRuntime != null) lightingRuntime.disableNow();
            if (crosshairRenderer != null) crosshairRenderer.close();
        });
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            boolean chatOpen = client.currentScreen instanceof ChatScreen;
            if (client.world == null || client.player == null || client.options.hudHidden
                    || (client.currentScreen != null && !chatOpen)) {
                return;
            }
            renderHuds(context, false);
        });
        LOGGER.info("Render HUD with original web menu loaded (Right Shift HUD editor, MODS settings, F8 HUD, F10 vanilla escape)");
    }

    /** Draws every enabled HUD; {@code preview} is the movement editor, which shows them under any screen. */
    void renderHuds(DrawContext context, boolean preview) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world == null || client.player == null) return;
        boolean chatOpen = client.currentScreen instanceof ChatScreen;
        boolean idle = preview || client.currentScreen == null;
        if (!portableOwns("fps") && idle && settings.enabled) {
            HudEditorFrame.report(HudEditorElements.FPS, render(context, preview).placement());
        }
        if (!portableOwns("cooldowns") && !preview && client.currentScreen == null && cooldownSettings.enabled) {
            var plan = CooldownRenderPlan.build(cooldownEntries.active(false, System.currentTimeMillis()),
                    cooldownSettings.mode, cooldownSettings.textPosition,
                    new CooldownRenderPlan.TextMetrics(client.textRenderer.fontHeight, client.textRenderer::getWidth),
                    new CooldownRenderPlan.Colors(cooldownSettings.circleStartColor, cooldownSettings.circleEndColor,
                            cooldownSettings.edgeColor, cooldownSettings.textColor), System.currentTimeMillis());
            context.getMatrices().push();
            try {
                var placement = dev.renderhud.core.HudPlacement.calculate(dev.renderhud.core.HudAnchor.BOTTOM_CENTER_L,
                        context.getScaledWindowWidth(), context.getScaledWindowHeight(),
                        plan.width(), plan.height(), 0.0f, 0.0f, cooldownSettings.scale);
                context.getMatrices().scale(placement.scale(), placement.scale(), 1.0f);
                context.getMatrices().translate(placement.x(), placement.y(), 0);
                CooldownHudRenderer.render(context, client, plan);
            } finally {
                context.getMatrices().pop();
            }
        }
        if (!portableOwns("coordinates") && (preview || !chatOpen || coordinates.showWhileTyping) && coordinates.enabled)
            renderCoordinates(context, preview);
        if (!portableOwns("f3-display") && idle && f3State.settings().enabled)
            MinecraftHudModuleRenderer.renderF3(context, client, f3State, scaleRuntime.decision());
        if (!portableOwns("direction-hud") && (idle || directionState.settings().showWithTab) && directionState.settings().enabled)
            MinecraftHudModuleRenderer.renderDirection(context, client, directionState, scaleRuntime.decision());
        if (!portableOwns("armor-status") && (idle || armorState.settings().showWhileTyping) && armorState.settings().enabled)
            MinecraftHudModuleRenderer.renderArmor(context, client, armorState, scaleRuntime.decision(), preview);
        if (idle) {
            for (LocalHudModule module : LocalHudModule.values()) {
                LocalHudState state = localHudStates.get(module);
                if (!portableOwns(module.id()) && state != null && state.settings().enabled) {
                    MinecraftHudModuleRenderer.renderLocal(context, client, state,
                            scaleRuntime.decision(), playtimeStartMillis, localHudRuntime, preview);
                }
            }
        }
    }

    public static RenderHudClient instance() { return instance; }
    public static boolean portableOwns(String id) { return PortableModuleRegistry.instance().find(id) != null; }
    public void mouseButton(int button, int action) { localHudRuntime.mouseButton(button, action); }
    public void entityDamaged(net.minecraft.entity.Entity entity) { localHudRuntime.entityDamaged(entity); }
    public LightingClientRuntime lightingRuntime() { return lightingRuntime; }
    private MenuController menus() {
        if (menus == null) menus = new MenuController(this);
        return menus;
    }
    MenuController menuController() { return menus(); }
    public Screen newMainMenu() { return new LunarMenuScreen(menus(), true); }
    /** The menu key first opens Lunar's movement editor; MODS opens the tabbed browser from there. */
    public void openHudEditor() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (!(client.currentScreen instanceof HudEditorScreen))
            client.setScreen(new HudEditorScreen(this, client.currentScreen));
    }
    public void openModBrowser() {
        menus().openModBrowser();
    }
    public void openModuleSettings(String id) { openModuleSettings(id, MinecraftClient.getInstance().currentScreen); }

    /** Module cards and settings share the previous translucent Lunar MODS screen. */
    public void openModuleSettings(String id, Screen parent) {
        openNativeModuleSettings(id, parent);
    }

    /** Native canvas/widget editors must return here directly rather than re-entering the web route. */
    public void openNativeModuleSettings(String id, Screen parent) {
        MinecraftClient client = MinecraftClient.getInstance();
        var page = RecoveredModuleSettingsPages.create(id);
        if (page == null && !id.equals("fps")) page = NativeModuleSettingsPages.create(id, this);
        if (page == null && !id.equals("fps")) return;
        LunarModsScreen browser = parent instanceof LunarModsScreen existing ? existing : newModBrowser(parent);
        if (client.currentScreen != browser) client.setScreen(browser);
        if (page == null) browser.openLocalFpsSettings(); else browser.openModuleSettings(page);
    }

    public void openSettingsCatalog(Screen parent) {
        openNativeSettingsCatalog(parent);
    }

    public void openNativeSettingsCatalog(Screen parent) {
        MinecraftClient client = MinecraftClient.getInstance();
        LunarModsScreen browser = parent instanceof LunarModsScreen existing ? existing : newModBrowser(parent);
        if (client.currentScreen != browser) client.setScreen(browser);
        browser.showModuleCatalog();
    }

    private LunarModsScreen newModBrowser(Screen parent) {
        MinecraftClient client = MinecraftClient.getInstance();
        LunarModsScreen[] browser = new LunarModsScreen[1];
        browser[0] = new LunarModsScreen(parent, () -> client.setScreen(parent instanceof HudEditorScreen
                        ? parent : new HudEditorScreen(this, browser[0])),
                next -> openNativeModuleSettings(next, browser[0]));
        return browser[0];
    }

    void setWebKeybindsAllowed(boolean allowed) { webKeybindsAllowed = allowed; }
    boolean webKeybindsAllowed() {
        return !(MinecraftClient.getInstance().currentScreen instanceof LunarMenuScreen) || webKeybindsAllowed;
    }

    /** Actual legacy pages, plus live registered screens; keeps package-private SimpleModules behind this facade. */
    public java.util.List<dev.renderhud.menu.LocalModuleRegistry.Entry> nativeSettingsModules() {
        return dev.renderhud.menu.LocalModuleRegistry.installed(settings.enabled, true,
                LunarModsScreen.implementedModuleIds());
    }
    public Screen newLanguageMenu() { return LunarMenuScreen.language(menus(), MinecraftClient.getInstance().world == null); }

    /** Updates the time override from the client tick callback. */
    private void tickTimeChanger(MinecraftClient client) {
        boolean increase = webKeybindsAllowed() && timeIncreaseKey.isPressed();
        boolean decrease = webKeybindsAllowed() && timeDecreaseKey.isPressed();
        if (timeChangerAdapter.tick(increase, decrease, client.world != null)) {
            timeChangerSettings.timeChangerTime = timeChangerAdapter.readback().timeChangerTime;
            timeChangerDirty = true;
        }
        if (timeChangerDirty && !increase && !decrease && !timeChangerSettings.timePassage) saveTimeChanger();
    }

    private void saveTimeChanger() {
        try {
            timeChangerStore.save(timeChangerSettings.copy());
            timeChangerDirty = false;
        } catch (IOException failure) {
            LOGGER.error("Cannot save renderhud-timechanger settings", failure);
        }
    }

    void applyAndSave(HudSettings next) {
        try { store.save(next); settings = next; }
        catch (IOException failure) { throw new UncheckedIOException(failure); }
    }

    FpsHudLayout.Layout render(DrawContext context, boolean preview) {
        MinecraftClient client = MinecraftClient.getInstance();
        HudScalePolicy.Decision decision = scaleRuntime.refresh(client);
        var resolution = scaleRuntime.resolution().orElse(null);
        int width = resolution == null ? context.getScaledWindowWidth() : resolution.scaledWidth();
        int height = resolution == null ? context.getScaledWindowHeight() : resolution.scaledHeight();
        return painter.paint(new MinecraftHudCanvas(context, client.textRenderer, decision, false), settings,
                client.getCurrentFps(), width, height, preview);
    }

    private dev.renderhud.core.CoordinatesHudLayout.Layout renderCoordinates(DrawContext context, boolean preview) {
        MinecraftClient client = MinecraftClient.getInstance();
        HudScalePolicy.Decision decision = scaleRuntime.refresh(client);
        var player = client.player;
        var view = client.getCameraEntity() == null ? player : client.getCameraEntity();
        var box = player.getBoundingBox();
        var providers = dev.renderhud.core.CoordinatesSnapshotProviders.of(
                () -> dev.renderhud.core.CoordinatesSnapshotProviders.Position.of(
                        player.getX(), box.minY, player.getZ()),
                () -> OptionalDouble.of(view.getYaw()),
                null,
                () -> biomeName(client),
                null,
                null);
        var snapshot = providers.snapshot();
        var rows = EnumSet.of(
                dev.renderhud.core.CoordinatesHudLayout.Row.X,
                dev.renderhud.core.CoordinatesHudLayout.Row.Y,
                dev.renderhud.core.CoordinatesHudLayout.Row.Z,
                dev.renderhud.core.CoordinatesHudLayout.Row.DIRECTION);
        if (snapshot.biome().isPresent()) rows.add(dev.renderhud.core.CoordinatesHudLayout.Row.BIOME);
        return coordinatesPainter.paint(new MinecraftHudCanvas(context, client.textRenderer, decision, false),
                coordinates, snapshot,
                new dev.renderhud.core.CoordinatesHudLayout.Rows(rows,
                        snapshot.biome().map(ignored -> LunarTranslations.feature("COORDINATES", "biome"))),
                dev.renderhud.core.CoordinatesHudLayout.Orientation.VERTICAL, preview,
                coordinatesPlacement, context.getScaledWindowWidth(), context.getScaledWindowHeight(),
                drawn -> HudEditorFrame.report(HudEditorElements.COORDINATES, drawn));
    }

    private static Optional<String> biomeName(MinecraftClient client) {
        try {
            Object entry = client.world.getBiome(client.player.getBlockPos());
            Method getKey = entry.getClass().getMethod("getKey");
            Object encoded = getKey.invoke(entry);
            if (!(encoded instanceof Optional<?> key) || key.isEmpty()) return Optional.empty();
            Object registryKey = key.get();
            Object identifier = registryKey.getClass().getMethod("getValue").invoke(registryKey);
            String translationKey = "biome." + String.valueOf(identifier).replace(':', '.');
            return Optional.of(Text.translatable(translationKey).getString());
        } catch (ReflectiveOperationException | RuntimeException failure) {
            return Optional.empty();
        }
    }

    private void loadModuleStates() {
        String f3Defaults = dev.renderhud.core.F3DisplayStateConfig.defaults().save();
        String directionDefaults = dev.renderhud.core.DirectionHudStateConfig.defaults().save();
        String armorDefaults = dev.renderhud.core.ArmorStatusStateConfig.defaults().save();
        try {
            f3State = dev.renderhud.core.F3DisplayStateConfig.load(readState(f3StatePath, f3Defaults)).state();
        } catch (IOException | IllegalArgumentException failure) {
            LOGGER.error("Cannot read renderhud-f3-display.json; restoring defaults", failure);
            recoverState(f3StatePath, f3Defaults);
            f3State = dev.renderhud.core.F3DisplayState.defaults();
        }
        try {
            directionState = dev.renderhud.core.DirectionHudStateConfig.load(
                    readState(directionStatePath, directionDefaults)).state();
        } catch (IOException | IllegalArgumentException failure) {
            LOGGER.error("Cannot read renderhud-direction-hud.json; restoring defaults", failure);
            recoverState(directionStatePath, directionDefaults);
            directionState = dev.renderhud.core.DirectionHudState.defaults();
        }
        try {
            armorState = dev.renderhud.core.ArmorStatusStateConfig.load(
                    readState(armorStatePath, armorDefaults)).state();
        } catch (IOException | IllegalArgumentException failure) {
            LOGGER.error("Cannot read renderhud-armor-status.json; restoring defaults", failure);
            recoverState(armorStatePath, armorDefaults);
            armorState = dev.renderhud.core.ArmorStatusState.defaults();
        }
        try {
            timeChangerSettings = timeChangerStore.load();
        } catch (IOException failure) {
            LOGGER.error("Cannot read renderhud-time-changer.json; using defaults", failure);
            timeChangerSettings = new TimeChangerSettings();
        }
        try {
            zoomSettings = zoomStore.load();
        } catch (IOException failure) {
            LOGGER.error("Cannot read renderhud-zoom.json; using defaults", failure);
            zoomSettings = new ZoomSettings();
        }
        for (LocalHudModule module : LocalHudModule.values()) {
            try {
                localHudStates.put(module, localHudStores.get(module).load());
            } catch (IOException failure) {
                LOGGER.error("Cannot read renderhud-{}.json; using defaults", module.id(), failure);
                localHudStates.put(module, LocalHudState.defaults(module));
            }
        }
    }

    private String readState(Path path, String defaults) throws IOException {
        if (Files.notExists(path)) {
            writeState(path, defaults);
            return defaults;
        }
        return Files.readString(path, StandardCharsets.UTF_8);
    }

    private void recoverState(Path path, String defaults) {
        try {
            if (Files.exists(path)) {
                Path backup = path.resolveSibling(path.getFileName() + ".invalid-"
                        + java.util.UUID.randomUUID() + ".json");
                Files.move(path, backup, StandardCopyOption.REPLACE_EXISTING);
            }
            writeState(path, defaults);
        } catch (IOException recoveryFailure) {
            LOGGER.error("Cannot recover module state {}", path, recoveryFailure);
        }
    }

    private void saveModuleStates() throws IOException {
        writeState(f3StatePath, new dev.renderhud.core.F3DisplayStateConfig(
                dev.renderhud.core.F3DisplayStateConfig.CURRENT_VERSION, f3State).save());
        writeState(directionStatePath, new dev.renderhud.core.DirectionHudStateConfig(
                dev.renderhud.core.DirectionHudStateConfig.CURRENT_VERSION, directionState).save());
        writeState(armorStatePath, new dev.renderhud.core.ArmorStatusStateConfig(
                dev.renderhud.core.ArmorStatusStateConfig.CURRENT_VERSION, armorState).save());
        timeChangerStore.save(timeChangerSettings);
        zoomStore.save(zoomSettings);
        for (LocalHudModule module : LocalHudModule.values()) {
            localHudStores.get(module).save(localHudStates.get(module));
        }
    }

    private static void writeState(Path path, String json) throws IOException {
        Objects.requireNonNull(path, "path");
        Files.createDirectories(path.getParent());
        Path temporary = Files.createTempFile(path.getParent(), "." + path.getFileName() + ".", ".tmp");
        try {
            Files.writeString(temporary, json, StandardCharsets.UTF_8);
            try {
                Files.move(temporary, path, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (java.nio.file.AtomicMoveNotSupportedException unsupported) {
                Files.move(temporary, path, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException | RuntimeException | Error failure) {
            try { Files.deleteIfExists(temporary); } catch (IOException cleanup) { failure.addSuppressed(cleanup); }
            throw failure;
        }
    }

    HudSettings settings() {
        return settings;
    }

    dev.renderhud.core.CoordinatesSettings coordinatesSettings() {
        return coordinates;
    }

    void copyCoordinates() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.currentScreen instanceof ChatScreen || client.player == null) return;
        String text = String.format(java.util.Locale.ROOT, "X: %d Y: %d Z: %d",
                (int) client.player.getX(), (int) client.player.getY(), (int) client.player.getZ());
        client.keyboard.setClipboard(text);
        LOGGER.info("Copied coordinates to clipboard: {}", text);
    }

    boolean coordinatesEnabled() {
        return coordinates.enabled;
    }

    boolean armorEnabled() {
        return armorState.settings().enabled;
    }

    boolean timeChangerEnabled() {
        return timeChangerSettings.enabled;
    }

    boolean zoomEnabled() {
        return zoomSettings.enabled;
    }

    ZoomSettings zoomSettings() {
        return zoomSettings.copy();
    }

    public LightingSettings lightingSettings() {
        return lightingSettings.copy();
    }

    public CrosshairSettings crosshairSettings() { return crosshairSettings.copy(); }
    public CooldownSettings cooldownSettings() { return cooldownSettings.copy(); }
    public ChunkBordersSettings chunkBordersSettings() { return ChunkBordersRuntime.settings().copy(); }
    public HitboxSettings hitboxSettings() { return dev.renderhud.modules.hitbox.HitboxRuntime.settings().copy(); }

    public void applyCrosshairAndSave(CrosshairSettings nextSettings) {
        Objects.requireNonNull(nextSettings, "nextSettings");
        nextSettings.normalize();
        try {
            crosshairStore.save(nextSettings);
            crosshairSettings = nextSettings.copy();
            if (crosshairRenderer != null) crosshairRenderer.apply(crosshairSettings);
        } catch (IOException failure) { throw new UncheckedIOException(failure); }
    }

    /** Called from the head of {@code InGameHud.renderCrosshair}. */
    public void renderCrosshair(DrawContext context, float tickDelta) {
        if (portableOwns("crosshair") || crosshairRenderer == null) return;
        crosshairRenderer.render(context, tickDelta, MinecraftClient.getInstance().currentScreen instanceof HudEditorScreen);
    }

    public boolean crosshairReplacesVanilla() {
        return !portableOwns("crosshair") && crosshairRenderer != null && crosshairRenderer.replacesVanilla();
    }

    public void applyCooldownsAndSave(CooldownSettings nextSettings) {
        Objects.requireNonNull(nextSettings, "nextSettings");
        nextSettings.normalize();
        try { cooldownStore.save(nextSettings); cooldownSettings = nextSettings.copy(); }
        catch (IOException failure) { throw new UncheckedIOException(failure); }
    }

    public void applyChunkBordersAndSave(ChunkBordersSettings nextSettings) {
        Objects.requireNonNull(nextSettings, "nextSettings");
        nextSettings.normalize();
        try { chunkBordersStore.save(nextSettings); ChunkBordersRuntime.updateSettings(nextSettings); }
        catch (IOException failure) { throw new UncheckedIOException(failure); }
    }

    public void applyHitboxAndSave(HitboxSettings nextSettings) {
        Objects.requireNonNull(nextSettings, "nextSettings");
        nextSettings.normalize();
        try { hitboxStore.save(nextSettings); dev.renderhud.modules.hitbox.HitboxRuntime.updateSettings(nextSettings); }
        catch (IOException failure) { throw new UncheckedIOException(failure); }
    }

    public void applyLightingAndSave(LightingSettings nextSettings) {
        Objects.requireNonNull(nextSettings, "nextSettings");
        nextSettings.normalize();
        try {
            lightingStore.save(nextSettings);
            lightingSettings = nextSettings.copy();
            if (lightingRuntime != null) lightingRuntime.updateSettings(lightingSettings);
        } catch (IOException failure) {
            throw new UncheckedIOException(failure);
        }
    }

    void applyZoomAndSave(ZoomSettings nextSettings) {
        Objects.requireNonNull(nextSettings, "nextSettings");
        nextSettings.normalize();
        try {
            zoomStore.save(nextSettings);
            zoomSettings = nextSettings.copy();
            zoomRuntime.updateSettings(zoomSettings);
        } catch (IOException failure) {
            throw new UncheckedIOException(failure);
        }
    }

    public float zoomFov(float original, float tickDelta) {
        return portableOwns("zoom") || zoomRuntime == null ? original
                : zoomRuntime.fov(original, tickDelta, MinecraftClient.getInstance().currentScreen != null);
    }

    public boolean zoomScroll(double amount) {
        return !portableOwns("zoom") && zoomRuntime != null
                && zoomRuntime.scroll(amount, MinecraftClient.getInstance().currentScreen != null);
    }

    public double zoomSensitivity() {
        return portableOwns("zoom") || zoomRuntime == null ? 1.0 : zoomRuntime.sensitivity();
    }

    TimeChangerSettings timeChangerSettings() {
        return timeChangerSettings.copy();
    }

    void applyTimeChangerAndSave(TimeChangerSettings nextSettings) {
        Objects.requireNonNull(nextSettings, "nextSettings");
        nextSettings.normalize();
        try {
            timeChangerStore.save(nextSettings);
            timeChangerSettings = nextSettings.copy();
            timeChangerAdapter.updateSettings(timeChangerSettings);
        } catch (IOException failure) {
            throw new UncheckedIOException(failure);
        }
    }

    public boolean f3Enabled() {
        return f3State.settings().enabled;
    }

    dev.renderhud.core.F3DisplayState f3State() {
        return f3State;
    }

    void applyF3AndSave(dev.renderhud.core.F3DisplaySettings nextSettings) {
        Objects.requireNonNull(nextSettings, "nextSettings");
        nextSettings.normalize();
        var nextState = f3State.withSettings(nextSettings);
        try {
            writeState(f3StatePath, new dev.renderhud.core.F3DisplayStateConfig(
                    dev.renderhud.core.F3DisplayStateConfig.CURRENT_VERSION, nextState).save());
            f3State = nextState;
        } catch (IOException failure) {
            throw new UncheckedIOException(failure);
        }
    }

    boolean directionEnabled() {
        return directionState.settings().enabled;
    }

    dev.renderhud.core.DirectionHudState directionState() {
        return directionState;
    }

    void applyDirectionAndSave(dev.renderhud.core.DirectionHudSettings nextSettings) {
        Objects.requireNonNull(nextSettings, "nextSettings");
        nextSettings.normalize();
        var nextState = directionState.withSettings(nextSettings);
        try {
            writeState(directionStatePath, new dev.renderhud.core.DirectionHudStateConfig(
                    dev.renderhud.core.DirectionHudStateConfig.CURRENT_VERSION, nextState).save());
            directionState = nextState;
        } catch (IOException failure) {
            throw new UncheckedIOException(failure);
        }
    }

    dev.renderhud.core.ArmorStatusState armorState() {
        return armorState;
    }

    void applyArmorAndSave(dev.renderhud.core.ArmorStatusSettings nextSettings) {
        Objects.requireNonNull(nextSettings, "nextSettings");
        nextSettings.normalize();
        var nextState = armorState.withSettings(nextSettings);
        try {
            writeState(armorStatePath, new dev.renderhud.core.ArmorStatusStateConfig(
                    dev.renderhud.core.ArmorStatusStateConfig.CURRENT_VERSION, nextState).save());
            armorState = nextState;
        } catch (IOException failure) {
            throw new UncheckedIOException(failure);
        }
    }

    LocalHudState localHudState(LocalHudModule module) {
        Objects.requireNonNull(module, "module");
        return localHudStates.getOrDefault(module, LocalHudState.defaults(module));
    }

    boolean localHudEnabled(LocalHudModule module) {
        return localHudState(module).settings().enabled;
    }

    void applyLocalHudAndSave(LocalHudModule module, LocalHudSettings nextSettings) {
        Objects.requireNonNull(module, "module");
        Objects.requireNonNull(nextSettings, "nextSettings");
        LocalHudState previous = localHudState(module);
        LocalHudState nextState = previous.withSettings(nextSettings);
        try {
            localHudStores.get(module).save(nextState);
            localHudStates.put(module, nextState);
            if (module == LocalHudModule.CPS && previous.settings().rightClick != nextState.settings().rightClick)
                localHudRuntime.clearRightClicks();
        } catch (IOException failure) {
            throw new UncheckedIOException(failure);
        }
    }

    dev.renderhud.core.CoordinatesChildPlacementState coordinatesPlacement() {
        return coordinatesPlacement;
    }

    // In-memory editor writes; the editor persists them with save() on release, like the source.
    void editCoordinatesPlacement(dev.renderhud.core.CoordinatesChildPlacementState next) {
        coordinatesPlacement = Objects.requireNonNull(next, "next");
    }

    void editDirectionState(dev.renderhud.core.DirectionHudState next) {
        directionState = Objects.requireNonNull(next, "next");
    }

    void editArmorState(dev.renderhud.core.ArmorStatusState next) {
        armorState = Objects.requireNonNull(next, "next");
    }

    void editF3State(dev.renderhud.core.F3DisplayState next) {
        f3State = Objects.requireNonNull(next, "next");
    }

    void editLocalHudState(LocalHudModule module, LocalHudState next) {
        localHudStates.put(Objects.requireNonNull(module, "module"), Objects.requireNonNull(next, "next"));
    }

    void applyCoordinatesAndSave(dev.renderhud.core.CoordinatesSettings next) {
        try {
            next.normalize();
            coordinatesStore.save(next);
            coordinates = next;
        } catch (IOException failure) {
            throw new UncheckedIOException(failure);
        }
    }

    void nudgeCoordinatesChild(dev.renderhud.core.CoordinatesHudLayout.Row row,
                               float deltaX, float deltaY) {
        var current = coordinatesPlacement.childOffset(row);
        coordinatesPlacement = coordinatesPlacement.withChildOffset(row,
                new dev.renderhud.core.HudPlacement.Offsets(current.x() + deltaX, current.y() + deltaY));
        try {
            coordinatesStateStore.save(coordinatesPlacement);
        } catch (IOException failure) {
            throw new UncheckedIOException(failure);
        }
    }

    void resetCoordinatesChild(dev.renderhud.core.CoordinatesHudLayout.Row row) {
        coordinatesPlacement = coordinatesPlacement.resetChild(row);
        try {
            coordinatesStateStore.save(coordinatesPlacement);
        } catch (IOException failure) {
            throw new UncheckedIOException(failure);
        }
    }

    void reset() {
        settings = new HudSettings();
        coordinates = new dev.renderhud.core.CoordinatesSettings();
        coordinatesPlacement = dev.renderhud.core.CoordinatesChildPlacementState.defaults();
        f3State = dev.renderhud.core.F3DisplayState.defaults();
        directionState = dev.renderhud.core.DirectionHudState.defaults();
        armorState = dev.renderhud.core.ArmorStatusState.defaults();
        timeChangerSettings = new TimeChangerSettings();
        if (timeChangerAdapter != null) timeChangerAdapter.updateSettings(timeChangerSettings);
        zoomSettings = new ZoomSettings();
        if (zoomRuntime != null) zoomRuntime.updateSettings(zoomSettings);
        lightingSettings = new LightingSettings();
        if (lightingRuntime != null) lightingRuntime.updateSettings(lightingSettings);
        crosshairSettings = new CrosshairSettings();
        if (crosshairRenderer != null) crosshairRenderer.apply(crosshairSettings);
        cooldownSettings = new CooldownSettings();
        ChunkBordersRuntime.updateSettings(new ChunkBordersSettings());
        dev.renderhud.modules.hitbox.HitboxRuntime.updateSettings(new HitboxSettings());
        localHudStates.clear();
        for (LocalHudModule module : LocalHudModule.values()) {
            localHudStates.put(module, LocalHudState.defaults(module));
        }
    }

    void resetFps() {
        settings = new HudSettings();
    }

    boolean save() {
        try {
            store.save(settings);
            coordinatesStore.save(coordinates);
            coordinatesStateStore.save(coordinatesPlacement);
            saveModuleStates();
            lightingStore.save(lightingSettings);
            crosshairStore.save(crosshairSettings);
            cooldownStore.save(cooldownSettings);
            chunkBordersStore.save(ChunkBordersRuntime.settings());
            hitboxStore.save(dev.renderhud.modules.hitbox.HitboxRuntime.settings());
            return true;
        } catch (IOException failure) {
            LOGGER.error("Cannot save renderhud.json", failure);
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player != null) {
                client.player.sendMessage(Text.translatable("screen.renderhud.save_failed"), false);
            }
            return false;
        }
    }
}
