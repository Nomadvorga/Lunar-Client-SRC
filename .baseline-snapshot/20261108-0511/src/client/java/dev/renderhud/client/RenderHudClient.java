package dev.renderhud.client;

import dev.renderhud.core.FpsHudLayout;
import dev.renderhud.core.FpsHudPainter;
import dev.renderhud.core.HudConfigStore;
import dev.renderhud.core.HudSettings;
import dev.renderhud.core.HudScaleConfigStore;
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
import dev.renderhud.modules.timechanger.TimeChangerLifecycle;
import dev.renderhud.modules.timechanger.TimeChangerRenderOverride;
import dev.renderhud.modules.timechanger.TimeChangerRenderHook;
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
import dev.renderhud.modules.crosshair.CrosshairTextureLifecycle;
import dev.renderhud.modules.cooldown.CooldownConfigStore;
import dev.renderhud.modules.cooldown.CooldownRenderPlan;
import dev.renderhud.modules.cooldown.CooldownSettings;
import dev.renderhud.modules.cooldown.CooldownStore;
import dev.renderhud.modules.chunkborders.ChunkBordersConfigStore;
import dev.renderhud.modules.chunkborders.ChunkBordersSettings;
import dev.renderhud.modules.hitbox.HitboxConfigStore;
import dev.renderhud.modules.hitbox.HitboxSettings;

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
    private CrosshairTextureLifecycle crosshairTexture;
    private CrosshairTextureLifecycle crosshairOutlineTexture;
    private CooldownSettings cooldownSettings = new CooldownSettings();
    private CooldownConfigStore cooldownStore;
    private final CooldownStore cooldownEntries = new CooldownStore();
    private ChunkBordersConfigStore chunkBordersStore;
    private HitboxConfigStore hitboxStore;
    private KeyBinding zoomKey;
    private final EnumMap<LocalHudModule, LocalHudState> localHudStates = new EnumMap<>(LocalHudModule.class);
    private final EnumMap<LocalHudModule, LocalHudStateConfigStore> localHudStores = new EnumMap<>(LocalHudModule.class);
    private final long playtimeStartMillis = System.currentTimeMillis();
    private HudConfigStore store;
    private dev.renderhud.core.CoordinatesConfigStore coordinatesStore;
    private dev.renderhud.core.CoordinatesStateConfigStore coordinatesStateStore;
    private HudScaleConfigStore scaleStore;
    private MinecraftHudScaleRuntime scaleRuntime;
    private Path f3StatePath;
    private Path directionStatePath;
    private Path armorStatePath;
    private MenuController menus;

    @Override
    public void onInitializeClient() {
        instance = this;
        HitboxClient.initialize();
        ChunkBordersRuntime.install();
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
        timeChangerAdapter = new TimeChangerClientAdapter(new TimeChangerRenderHook() {
            @Override public void applyRenderTime(long ticks) { TimeChangerRenderOverride.apply(ticks); }
            @Override public void restoreRenderTime() { TimeChangerRenderOverride.clear(); }
        });
        zoomRuntime = new ZoomRuntime();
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
        crosshairTexture = new CrosshairTextureLifecycle(MinecraftClient.getInstance(), "crosshair");
        crosshairOutlineTexture = new CrosshairTextureLifecycle(MinecraftClient.getInstance(), "crosshair_outline");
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
        KeyBinding editor = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.renderhud.edit", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_F9, "key.categories.renderhud"));
        KeyBinding menu = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.renderhud.menu", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, "key.categories.renderhud"));
        KeyBinding coordinatesSettings = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.renderhud.coordinates_settings", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_F7,
                "key.categories.renderhud"));
        zoomKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.renderhud.zoom", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_C, "key.categories.renderhud"));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            // The production smoke starts from the real client lifecycle but
            // does not synthesize a key press. Create its controller on the
            // first tick so it can open the same Lunar screen explicitly.
            if (menus == null && Boolean.getBoolean("renderhud.gameSmoke")) menus = new MenuController(this);
            if (menus != null) menus.smokeTick();
            scaleRuntime.refresh(client);
            zoomRuntime.tick(zoomKey);
            while (toggle.wasPressed()) {
                if (client.world != null && client.currentScreen == null) {
                    settings.enabled = !settings.enabled;
                    save();
                }
            }
            while (editor.wasPressed()) {
                if (client.world != null && client.currentScreen == null) {
                    client.setScreen(new HudEditorScreen(this));
                }
            }
            while (menu.wasPressed()) {
                if (client.currentScreen == null && MenuController.supported()) menus().openModBrowser();
            }
            while (coordinatesSettings.wasPressed()) {
                if (client.world != null && client.currentScreen == null && MenuController.supported())
                    menus().openModuleSettings("coordinates");
            }
        });
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> {
            if (menus != null) menus.close();
            if (scaleRuntime != null) scaleRuntime.stop();
            if (lightingRuntime != null) lightingRuntime.disableNow();
            if (crosshairTexture != null) crosshairTexture.close();
            if (crosshairOutlineTexture != null) crosshairOutlineTexture.close();
        });
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            boolean chatOpen = client.currentScreen instanceof ChatScreen;
            if (client.world == null || client.player == null || client.options.hudHidden
                    || (client.currentScreen != null && !chatOpen)) {
                return;
            }
            if (client.currentScreen == null && settings.enabled) render(context, false);
            if (client.currentScreen == null && crosshairSettings.enabled)
                CrosshairRenderer.render(context, client, crosshairSettings, crosshairTexture,
                        crosshairOutlineTexture, false, 1.0f, tickCounter.getTickDelta(false));
            if (client.currentScreen == null && cooldownSettings.enabled) {
                var plan = CooldownRenderPlan.build(cooldownEntries.active(false, System.currentTimeMillis()),
                        cooldownSettings.mode, cooldownSettings.textPosition,
                        new CooldownRenderPlan.TextMetrics(client.textRenderer.fontHeight, client.textRenderer::getWidth),
                        new CooldownRenderPlan.Colors(cooldownSettings.circleStartColor, cooldownSettings.circleEndColor,
                                cooldownSettings.edgeColor, cooldownSettings.textColor), System.currentTimeMillis());
                context.getMatrices().push();
                try {
                    float scale = cooldownSettings.scale;
                    float x = (context.getScaledWindowWidth() - plan.width() * scale) / 2.0f;
                    float y = context.getScaledWindowHeight() - plan.height() * scale - 4.0f;
                    context.getMatrices().translate(x, y, 0);
                    context.getMatrices().scale(scale, scale, 1.0f);
                    CooldownHudRenderer.render(context, client, plan);
                } finally {
                    context.getMatrices().pop();
                }
            }
            if ((!chatOpen || coordinates.showWhileTyping) && coordinates.enabled)
                renderCoordinates(context, false);
            if (client.currentScreen == null && f3State.settings().enabled)
                MinecraftHudModuleRenderer.renderF3(context, client, f3State, scaleRuntime.decision());
            if ((client.currentScreen == null || directionState.settings().showWithTab)
                    && directionState.settings().enabled)
                MinecraftHudModuleRenderer.renderDirection(context, client, directionState, scaleRuntime.decision());
            if ((client.currentScreen == null || armorState.settings().showWhileTyping)
                    && armorState.settings().enabled)
                MinecraftHudModuleRenderer.renderArmor(context, client, armorState, scaleRuntime.decision());
            if (client.currentScreen == null) {
                for (LocalHudModule module : LocalHudModule.values()) {
                    LocalHudState state = localHudStates.get(module);
                    if (state != null && state.settings().enabled) {
                        MinecraftHudModuleRenderer.renderLocal(context, client, state,
                                scaleRuntime.decision(), playtimeStartMillis);
                    }
                }
            }
        });
        LOGGER.info("Render HUD with original web menu loaded (Right Shift GUI, F8 HUD, F9 editor, F10 vanilla escape)");
    }

    public static RenderHudClient instance() { return instance; }
    public LightingClientRuntime lightingRuntime() { return lightingRuntime; }
    private MenuController menus() {
        if (menus == null) menus = new MenuController(this);
        return menus;
    }
    public Screen newMainMenu() { return new LunarMenuScreen(menus(), true); }

    /** Called by the WorldRenderer mixin for one render-local time scope. */
    public void beginTimeChangerRender() {
        if (timeChangerAdapter == null) return;
        MinecraftClient client = MinecraftClient.getInstance();
        timeChangerAdapter.onRender(new TimeChangerLifecycle.Context(true, client.world != null, 6));
    }

    /** Always clear the render-local override, including when the module is disabled. */
    public void endTimeChangerRender() {
        TimeChangerRenderOverride.clear();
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
                        snapshot.biome().map(ignored -> "Biome")),
                dev.renderhud.core.CoordinatesHudLayout.Orientation.VERTICAL, preview,
                coordinatesPlacement);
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
            if (crosshairTexture != null) crosshairTexture.reload();
            if (crosshairOutlineTexture != null) crosshairOutlineTexture.reload();
        } catch (IOException failure) { throw new UncheckedIOException(failure); }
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

    public double zoomFov(double original) {
        return zoomRuntime == null ? original : zoomRuntime.fov(original);
    }

    public void zoomScroll(double amount) {
        if (zoomRuntime != null) zoomRuntime.scroll(amount);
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

    boolean f3Enabled() {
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
        LocalHudState nextState = localHudState(module).withSettings(nextSettings);
        try {
            localHudStores.get(module).save(nextState);
            localHudStates.put(module, nextState);
        } catch (IOException failure) {
            throw new UncheckedIOException(failure);
        }
    }

    dev.renderhud.core.CoordinatesChildPlacementState coordinatesPlacement() {
        return coordinatesPlacement;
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
        if (crosshairTexture != null) crosshairTexture.reload();
        if (crosshairOutlineTexture != null) crosshairOutlineTexture.reload();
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
