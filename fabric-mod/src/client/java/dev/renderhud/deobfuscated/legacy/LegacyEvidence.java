package dev.renderhud.deobfuscated.legacy;

import com.google.gson.JsonObject;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudSettings;
import dev.lunarmodules.modules.armorstatus.Armorstatus;
import dev.lunarmodules.modules.coordinates.Coordinates;
import dev.lunarmodules.modules.cooldowns.Cooldowns;
import dev.lunarmodules.modules.crosshair.Crosshair;
import dev.lunarmodules.modules.directionhud.DirectionHud;
import dev.lunarmodules.modules.memory.MemoryModule;
import dev.lunarmodules.modules.playtime.PlaytimeModule;
import dev.lunarmodules.modules.zoom.CameraInput;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.renderhud.deobfuscated.PortableSettings;
import dev.renderhud.deobfuscated.evidence.EvidenceWorld;
import dev.renderhud.deobfuscated.evidence.ModuleEvidence;
import dev.renderhud.deobfuscated.legacy.mixin.LegacyPieChartAccess;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.Perspective;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

/** Opt-in observations of real native frames. This contributor never paints an evidence overlay. */
final class LegacyEvidence {
    private static final List<String> IDS = List.of("fps", "clock", "memory", "day-counter", "playtime", "cps",
            "combo", "reach-display", "momentum", "ping", "server-address", "coordinates", "direction-hud",
            "armor-status", "cooldowns", "crosshair", "f3-display", "time-changer", "lighting", "zoom");
    private static final List<String> SCALARS = IDS.subList(0, 11);
    private static final Set<String> CAMERAS = Set.of("time-changer", "lighting", "zoom");
    private static final Map<String, RenderProbe> FRAMES = new LinkedHashMap<>();
    private static Set<String> watching = Set.of();
    private static int fovCalls, gammaCalls, timeCalls;
    private static float nativeBaseFov, nativeFov;
    private static Float nativeGamma;
    private static Long nativeTime;
    private static boolean installed;

    private LegacyEvidence() {}

    static void install() {
        if (installed || !ModuleEvidence.enabled()) return;
        installed = true;
        ModuleEvidence.register(LegacyEvidence::contribute);
    }

    private static void watch(List<String> ids) {
        watching = Set.copyOf(ids); FRAMES.clear();
        fovCalls = gammaCalls = timeCalls = 0;
        nativeBaseFov = nativeFov = 0; nativeGamma = null; nativeTime = null;
    }

    static RenderProbe beginFrame(String id, int width, int height) {
        return watching.contains(id) ? new RenderProbe(id, width, height) : null;
    }

    static void fovRead(float base, float value) {
        if (watching.contains("zoom")) { fovCalls++; nativeBaseFov = base; nativeFov = value; }
    }
    static void gammaRead(Float value) {
        if (watching.contains("lighting")) { gammaCalls++; nativeGamma = value; }
    }
    static void timeRead(long value) {
        if (watching.contains("time-changer")) { timeCalls++; nativeTime = value; }
    }

    /** A frame is published only when the native canvas has flushed successfully. */
    static final class RenderProbe {
        final String id;
        final int width, height;
        final List<String> text = new ArrayList<>();
        final Set<String> textures = new LinkedHashSet<>();
        int draws, items, frames;
        boolean finite = true;
        float minX = Float.POSITIVE_INFINITY, minY = Float.POSITIVE_INFINITY;
        float maxX = Float.NEGATIVE_INFINITY, maxY = Float.NEGATIVE_INFINITY;
        long completed;
        RenderProbe(String id, int width, int height) { this.id = id; this.width = width; this.height = height; }
        void draw() { draws++; }
        void text(String value) { draw(); if (text.size() < 256) text.add(value); }
        void texture(String resource) { draw(); textures.add(resource); }
        void item() { draw(); items++; }
        void point(float x, float y) {
            finite &= Float.isFinite(x) && Float.isFinite(y);
            minX = Math.min(minX, x); minY = Math.min(minY, y); maxX = Math.max(maxX, x); maxY = Math.max(maxY, y);
        }
        void complete() {
            if (!watching.contains(id)) return;
            var previous = FRAMES.get(id);
            frames = previous == null ? 1 : previous.frames + 1;
            completed = System.nanoTime(); FRAMES.put(id, this);
        }
        boolean visible() {
            return finite && draws > 0 && maxX > minX && maxY > minY
                    && minX < width && minY < height && maxX > 0 && maxY > 0;
        }
        boolean contained() { return visible() && minX >= -1 && minY >= -1 && maxX <= width + 1 && maxY <= height + 1; }
        boolean fresh() { return frames >= 2 && System.nanoTime() - completed < 2_000_000_000L; }
        String text() { return String.join("", text); }
        String detail() { return draws + " native draws, " + items + " items; GUI bounds " + minX + "," + minY + " .. " + maxX + "," + maxY; }
    }

    private static ModuleBridge bridge(String id) {
        var value = PortableModuleRegistry.instance().find(id);
        if (value == null || !LegacyModules.replaces(id)) throw new IllegalStateException("Missing legacy runtime: " + id);
        return value;
    }
    private static void option(String id, String path, String value) { PortableSettings.change(bridge(id).settings(), path, value); }
    private static boolean rendered(String id) {
        var frame = FRAMES.get(id); return frame != null && frame.fresh() && frame.visible();
    }
    private static RenderProbe assertFrame(ModuleEvidence.Plan plan, String id, boolean text) {
        var frame = FRAMES.get(id);
        plan.assertThat(id + "-source-native-frame", frame != null && frame.fresh() && frame.visible(),
                frame == null ? "Portable painter did not reach the native canvas" : frame.detail());
        if (text) plan.assertThat(id + "-source-text", !frame.text.isEmpty(), "Actual source text: " + frame.text());
        return frame;
    }
    private static void place(HudSettings hud, float x, float y) {
        hud.anchor = Anchor.TOP_LEFT; hud.x = x; hud.y = y; hud.scale = 1;
        hud.enabled = true; hud.background = true; hud.textColor = -1;
        hud.backgroundColor = 0x96000000;
        hud.staticBackgroundWidth = false; hud.backgroundHeight = 18;
    }
    private static void configureScalar(String id, float x, float y) {
        if (id.equals("ping")) {
            var ping = LegacyHudModules.ping();
            place(ping.hud.settings.hud, x, y); ping.hud.settings.iconMode = false;
            ping.settings.showPingPrefix = true; ping.settings.pingPrefix = "Ping: "; ping.clear();
        } else {
            option(id, "hud.anchor", "TOP_LEFT"); option(id, "hud.x", Float.toString(x)); option(id, "hud.y", Float.toString(y));
            option(id, "hud.scale", "1"); option(id, "hud.background", "true"); option(id, "hud.textColor", "-1");
            option(id, "hud.staticBackgroundWidth", "false");
        }
        switch (id) {
            case "day-counter" -> option(id, "useWorldType", "true");
            case "memory" -> option(id, "displayMode", MemoryModule.DisplayMode.MEGABYTES.name());
            case "playtime" -> option(id, "timeDisplayOption", PlaytimeModule.TimeDisplay.DEFAULT.name());
            case "reach-display" -> option(id, "hideZero", "false");
            case "momentum" -> option(id, "useAverageVelocity", "false");
            default -> { }
        }
        bridge(id).changed();
    }

    private static final class Fixture {
        final MinecraftClient client = MinecraftClient.getInstance();
        final Map<ModuleBridge, JsonObject> saved = new LinkedHashMap<>();
        final Map<ModuleBridge, Boolean> otherEnabled = new LinkedHashMap<>();
        final Map<String, Cooldowns.Entry> cooldowns = new LinkedHashMap<>();
        CompletableFuture<Void> commands = CompletableFuture.completedFuture(null);
        boolean debug;
        boolean zoomSmoothCamera;
        float yaw, pitch;
        double underlyingGamma;
        Perspective perspective;
        void start() {
            if (!saved.isEmpty()) return;
            for (var module : PortableModuleRegistry.instance().entries()) {
                if (LegacyModules.replaces(module.id())) saved.put(module, module.save().deepCopy());
                else if (module.enabled()) otherEnabled.put(module, true);
            }
            cooldowns.putAll(LegacyDisplayModules.cooldowns().activeEntries());
            debug = client.getDebugHud().shouldShowDebugHud(); yaw = client.player.getYaw(); pitch = client.player.getPitch();
            underlyingGamma = client.options.getGamma().getValue();
            perspective = client.options.getPerspective();
            otherEnabled.keySet().forEach(module -> module.enabled(false));
            commands = EvidenceWorld.commands(client, List.of("gamerule doDaylightCycle false", "time set 6000",
                    "gamemode survival @a", "tp @a 0.5 64 0.5 0 2"));
        }
        void isolate(String id) {
            start(); watch(List.of()); client.setScreen(null);
            saved.keySet().forEach(module -> module.enabled(false));
            if (client.getDebugHud().shouldShowDebugHud()) client.getDebugHud().toggleDebugHud();
            client.options.playerListKey.setPressed(false); client.options.attackKey.setPressed(false);
            client.options.setPerspective(Perspective.FIRST_PERSON);
            client.player.setYaw(0); client.player.setPitch(2);
            bridge(id).enabled(true); watch(List.of(id));
        }
        boolean live() {
            if (!commands.isDone()) return false;
            commands.join();
            return client.world != null && client.player != null && client.currentScreen == null;
        }
        void restore() {
            watch(List.of()); client.setScreen(null);
            saved.keySet().forEach(module -> module.enabled(false));
            saved.forEach(ModuleBridge::load);
            otherEnabled.forEach(ModuleBridge::enabled);
            LegacyDisplayModules.cooldowns().clear(); cooldowns.values().forEach(LegacyDisplayModules.cooldowns()::add);
            if (client.getDebugHud().shouldShowDebugHud() != debug) client.getDebugHud().toggleDebugHud();
            client.player.setYaw(yaw); client.player.setPitch(pitch);
            client.options.setPerspective(perspective);
        }
    }

    private static void contribute(ModuleEvidence.Plan plan) {
        var fixture = new Fixture(); var client = fixture.client;
        for (String id : IDS) bridge(id);
        int index = 700;
        for (String id : SCALARS) {
            String provenance = id.equals("cps") ? "server-seeded-fixture-injected-native-mouse-callback"
                    : id.equals("momentum") ? "server-seeded-fixture-native-movement-key"
                    : Set.of("combo", "reach-display", "ping", "server-address").contains(id)
                    ? "server-seeded-fixture-local-empty-state" : "server-seeded-fixture-source-hud-live-frame";
            plan.scene(index++ + "-legacy-" + id, List.of(id), provenance,
                    "Isolated portable " + id + " over the server-synchronized local world; no editor sample or remote value injection",
                    () -> {
                        fixture.isolate(id); configureScalar(id, 18, 28);
                        if (id.equals("momentum")) {
                            fixture.commands = EvidenceWorld.commands(client, List.of("tp @a 0.5 64 0.5 180 2"));
                            client.options.forwardKey.setPressed(true);
                        }
                    },
                    () -> {
                        if (!fixture.live()) return false;
                        if (id.equals("cps")) LegacyHudModules.mouseButton(GLFW.GLFW_MOUSE_BUTTON_LEFT, GLFW.GLFW_PRESS, 0);
                        var frame = FRAMES.get(id);
                        return id.equals("server-address") ? frame != null && frame.fresh() : rendered(id);
                    }, () -> verifyScalar(plan, fixture, id));
        }
        plan.scene("711-legacy-coordinates", List.of("coordinates"), "server-seeded-fixture-source-hud-live-frame",
                "Portable coordinate children consume actual player coordinates, chunk counts and biome", () -> {
                    fixture.isolate("coordinates"); var settings = LegacyDisplayModules.coordinates().settings;
                    settings.moveChildrenIndividually = false; settings.decimalCoordinates = true; settings.mode = Coordinates.Mode.VERTICAL;
                    settings.placement.anchor = Anchor.TOP_LEFT; settings.placement.x = 18; settings.placement.y = 28; settings.placement.scale = 1;
                    settings.children.values().forEach(child -> child.enabled = true);
                }, () -> fixture.live() && rendered("coordinates"), () -> {
                    var frame = assertFrame(plan, "coordinates", true); var module = LegacyDisplayModules.coordinates();
                    plan.assertThat("coordinates-native-values", frame.text().contains(module.format(client.player.getX()))
                                    && frame.text().contains(module.format(client.player.getBoundingBox().minY))
                                    && frame.text().contains(LegacyDisplayModules.biome(client)),
                            "Rendered decimals/minY/biome came from the joined player and client world: " + frame.text());
                });
        for (var style : DirectionHud.Style.values()) {
            plan.scene("712-legacy-direction-" + style.name().toLowerCase(java.util.Locale.ROOT), List.of("direction-hud"),
                    "server-seeded-fixture-source-compass-live-frame", "Actual source compass style " + style + "; marker owners are absent", () -> {
                        fixture.isolate("direction-hud"); var settings = LegacyDisplayModules.direction().settings;
                        settings.hudStyle = style; settings.scale = 1; settings.anchor = Anchor.TOP_LEFT;
                        settings.x = 30; settings.y = 40; settings.width = 240; settings.showMarkerValue = true;
                    }, () -> fixture.live() && rendered("direction-hud"), () -> {
                        var frame = assertFrame(plan, "direction-hud", style == DirectionHud.Style.SIMPLE);
                        plan.assertThat("direction-" + style + "-native-data", style == DirectionHud.Style.SIMPLE
                                        ? frame.text().contains(DirectionHud.simpleDirection(client.getCameraEntity().getYaw()))
                                        : !frame.textures.isEmpty(),
                                "Native yaw feeds the source painter; actual texture resources=" + frame.textures);
                    });
        }
        plan.scene("713-legacy-armor-status", List.of("armor-status"), "server-seeded-fixture-component-items-live-frame",
                "Portable armor slots and durability use actual damaged equipment synchronized from the integrated server", () -> {
                    fixture.isolate("armor-status"); var settings = LegacyDisplayModules.armor().settings;
                    settings.moveArmorIndividually = false; settings.itemName = true; settings.armorDamage = true;
                    settings.damageDisplay = Armorstatus.DamageDisplay.VALUE;
                    settings.placement.anchor = Armorstatus.Anchor.TOP_LEFT; settings.placement.x = 24; settings.placement.y = 32; settings.placement.scale = 1;
                    LegacyDisplayModules.armor().children().values().forEach(child -> child.enabled = true);
                    fixture.commands = EvidenceWorld.commands(client, List.of(
                            "item replace entity @a armor.head with minecraft:diamond_helmet[minecraft:damage=50]",
                            "item replace entity @a armor.chest with minecraft:diamond_chestplate[minecraft:damage=120]",
                            "item replace entity @a armor.legs with minecraft:diamond_leggings[minecraft:damage=85]",
                            "item replace entity @a armor.feet with minecraft:diamond_boots[minecraft:damage=30]"));
                }, () -> {
                    var helmet = LegacyDisplayModules.armor().elements().get(Armorstatus.Slot.HELMET);
                    return fixture.live() && rendered("armor-status") && helmet != null && helmet.stack.damage() == 50;
                }, () -> {
                    var frame = assertFrame(plan, "armor-status", true);
                    var helmet = LegacyDisplayModules.armor().elements().get(Armorstatus.Slot.HELMET);
                    plan.assertThat("armor-native-components-drawn", frame.items >= 4 && helmet != null && helmet.stack.damage() == 50
                                    && helmet.stack.item().registryName().equals("minecraft:diamond_helmet"),
                            "Native item primitives and portable element retain the fixture's helmet identity and damage component");
                });
        plan.scene("714-legacy-cooldowns", List.of("cooldowns"), "server-seeded-fixture-explicit-local-cooldown-entries",
                "Explicit synthetic 60s/45s typed entries use real item primitives and source timer rings; no Apollo message is claimed", () -> {
                    fixture.isolate("cooldowns"); configureCooldowns(24, 32);
                }, () -> fixture.live() && rendered("cooldowns"), () -> {
                    var frame = assertFrame(plan, "cooldowns", true);
                    plan.assertThat("cooldowns-real-entry-painter", frame.items == 2 && frame.draws > 30
                                    && LegacyDisplayModules.cooldowns().activeEntries().size() == 2
                                    && LegacyDisplayModules.cooldowns().activeEntries().values().stream().allMatch(entry -> entry.remaining(System.currentTimeMillis()) > 0),
                            "Actual portable entry store, native item draws, timer text and ring geometry: " + frame.detail());
                });
        plan.scene("715-legacy-crosshair", List.of("crosshair"), "server-seeded-fixture-native-crosshair-hook",
                "Source normal crosshair texture is generated and painted through the existing InGameHud hook", () -> {
                    fixture.isolate("crosshair"); configureCrosshair();
                }, () -> fixture.live() && rendered("crosshair"), () -> {
                    var frame = assertFrame(plan, "crosshair", false);
                    plan.assertThat("crosshair-source-texture-and-vanilla-denial", LegacyDisplayModules.denyVanillaCrosshair()
                                    && frame.textures.contains("lunar:custom_crosshair_crosshair_normal"),
                            "Existing native hook reached portable texture generation and native invert blend; resources=" + frame.textures);
                });
        plan.scene("716-legacy-f3-display", List.of("f3-display"), "server-seeded-fixture-native-debug-and-profiler",
                "Vanilla debug visibility activates the portable F3 graph; vanilla profiler collection feeds its own pie painter", () -> {
                    fixture.isolate("f3-display"); LegacyDebugBridge.display().reset();
                    client.getDebugHud().toggleDebugHud();
                }, () -> fixture.live() && rendered("f3-display")
                        && ((LegacyPieChartAccess) client.getDebugHud().getPieChart()).renderhud$legacyProfileResult() != null, () -> {
                    var frame = assertFrame(plan, "f3-display", true);
                    plan.assertThat("f3-native-debug-data-and-pie", LegacyDebugBridge.replacesVanilla()
                                    && LegacyDebugBridge.display().capturesPie() && frame.text().contains(client.getGameVersion())
                                    && frame.text().contains("XYZ:"),
                            "Actual game version/player rows and a populated vanilla profiler result; no invented Lunar rows");
                });
        plan.scene("717-legacy-time-changer", List.of("time-changer"), "server-seeded-fixture-native-time-override",
                "Source option 0 maps to world time 18000; native world getter overrides a server fixed at 6000", () -> {
                    fixture.isolate("time-changer"); configureTime();
                    fixture.commands = EvidenceWorld.commands(client, List.of("time set 6000"));
                }, () -> {
                    if (!fixture.live()) return false;
                    long observedTime = client.world.getTimeOfDay();
                    return observedTime == 18000 && timeCalls > 0;
                }, () -> {
                    plan.assertThat("time-changer-native-getter", timeCalls > 0 && Long.valueOf(18000).equals(nativeTime)
                                    && client.world.getTimeOfDay() == 18000 && client.getServer().getOverworld().getTimeOfDay() == 6000,
                            "ClientWorld.getTimeOfDay uses the installed source owner; the integrated server retains noon");
                });
        plan.scene("718-legacy-lighting", List.of("lighting"), "server-seeded-fixture-native-lightmap-gamma",
                "Source Full Bright installs gamma 100 in the existing lightmap override layer without changing vanilla preferences", () -> {
                    fixture.isolate("lighting"); option("lighting", "fullBright", "true"); bridge("lighting").changed();
                    fixture.commands = EvidenceWorld.commands(client, List.of("time set 18000"));
                }, () -> fixture.live() && gammaCalls > 0 && nativeGamma != null && nativeGamma > 1, () -> {
                    plan.assertThat("lighting-native-gamma-layer", gammaCalls > 0 && Float.valueOf(100).equals(nativeGamma)
                                    && Float.valueOf(100).equals(LegacyCameraModules.gammaOverride())
                                    && client.options.getGamma().getValue() == fixture.underlyingGamma,
                            "Native lightmap read source gamma 100; underlying GameOptions gamma is unchanged");
                });
        plan.scene("719-legacy-lighting-disabled", List.of("lighting"), "server-seeded-fixture-native-gamma-release",
                "Disabling the source owner removes its gamma layer while replacement ownership remains installed", () -> {
                    bridge("lighting").enabled(false); watch(List.of("lighting"));
                }, () -> fixture.live() && gammaCalls > 0 && nativeGamma == null, () ->
                        plan.assertThat("lighting-disabled-no-old-fallback", LegacyModules.replaces("lighting") && !bridge("lighting").enabled()
                                        && LegacyCameraModules.gammaOverride() == null && client.options.getGamma().getValue() == fixture.underlyingGamma,
                                "Actual native lightmap getter exposes the unchanged vanilla setting after source disable"));
        plan.scene("720-legacy-zoom", List.of("zoom"), "server-seeded-fixture-explicit-source-key-input-native-fov",
                "Injected KEY_C press drives the real source binding; the installed native FOV hook observes a divisor of four", () -> {
                    fixture.isolate("zoom"); var zoom = LegacyCameraModules.zoom();
                    zoom.settings().zoomKeybind = CameraInput.Key.KEY_C; zoom.settings().toggleKeyZoom = false;
                    zoom.settings().smoothZoom = false; zoom.settings().variableZoom = true; zoom.settings().setZoomDivisor(4);
                    zoom.settings().setZoomScrollSpeed(1);
                    fixture.zoomSmoothCamera = client.options.smoothCameraEnabled;
                    zoom.onKey(CameraInput.Key.KEY_C, true, new CameraInput.Snapshot(false, 0, key -> key == CameraInput.Key.KEY_C));
                }, () -> fixture.live() && fovCalls > 0 && nativeBaseFov > 0 && Math.abs(nativeFov / nativeBaseFov - .25f) < .001f, () -> {
                    plan.assertThat("zoom-key-c-native-fov", LegacyCameraModules.zoom().keyState().isDown()
                                    && LegacyCameraModules.zoom().isActive() && Math.abs(nativeFov / nativeBaseFov - .25f) < .001f,
                            "Source KEY_C binding is down; native GameRenderer FOV=" + nativeFov + " from base=" + nativeBaseFov);
                });
        plan.scene("721-legacy-zoom-scroll", List.of("zoom"), "server-seeded-fixture-explicit-scroll-native-fov",
                "Injected scroll changes the active source divisor from four to six and the next native camera frame follows it", () -> {
                    if (!LegacyCameraModules.scroll(1)) throw new IllegalStateException("Active source Zoom rejected scroll");
                    watch(List.of("zoom"));
                }, () -> fixture.live() && fovCalls > 0 && nativeBaseFov > 0 && Math.abs(nativeFov / nativeBaseFov - 1f / 6) < .001f, () ->
                        plan.assertThat("zoom-scroll-native-fov", Math.abs(LegacyCameraModules.zoom().effectiveDivisor() - 6) < .001f
                                        && Math.abs(nativeFov / nativeBaseFov - 1f / 6) < .001f,
                                 "Actual source scroll transition and observed native FOV agree"));
        plan.scene("722-legacy-zoom-released", List.of("zoom"), "server-seeded-fixture-source-binding-release-native-fov",
                "Disabling Zoom releases the actual source binding and restores the native camera state", () -> {
                    bridge("zoom").enabled(false); watch(List.of("zoom"));
                }, () -> fixture.live() && fovCalls > 0 && nativeBaseFov > 0 && Math.abs(nativeFov - nativeBaseFov) < .001f, () ->
                        plan.assertThat("zoom-disabled-binding-and-camera-released", LegacyModules.replaces("zoom")
                                        && !LegacyCameraModules.zoom().keyState().isDown() && !LegacyCameraModules.zoom().isActive()
                                        && !LegacyCameraModules.zoom().state().applied() && !bridge("zoom").enabled()
                                        && client.options.smoothCameraEnabled == fixture.zoomSmoothCamera,
                                "Installed replacement remains the owner; source binding/applied state are released and native smooth camera is restored"));
        plan.scene("729-legacy-group-live-huds", IDS, "server-seeded-fixture-source-hud-group",
                "Legacy group on one actual world frame; local cooldown messages are explicit fixtures, ping is unknown, address is absent, combo/reach are unconfirmed", () -> {
                    fixture.isolate("fps");
                    for (String id : IDS) bridge(id).enabled(true);
                    float scale = Math.min(1, Math.min(client.getWindow().getScaledWidth() / 640f,
                            client.getWindow().getScaledHeight() / 360f));
                    if (scale < .25f) throw new IllegalStateException("Legacy group needs a GUI viewport of at least 160x90");
                    int row = 0;
                    for (String id : SCALARS) {
                        configureScalar(id, 12 * scale, (12 + row++ * 22) * scale);
                        if (id.equals("ping")) LegacyHudModules.ping().hud.settings.hud.scale = scale;
                        else option(id, "hud.scale", Float.toString(scale));
                    }
                    var coords = LegacyDisplayModules.coordinates().settings;
                    coords.placement.x = 180 * scale; coords.placement.y = 64 * scale; coords.placement.scale = scale;
                    var direction = LegacyDisplayModules.direction().settings;
                    direction.hudStyle = DirectionHud.Style.NORMAL; direction.anchor = Anchor.TOP_CENTER; direction.scale = scale;
                    direction.x = 0; direction.y = 24 * scale; direction.width = 200;
                    var armor = LegacyDisplayModules.armor().settings;
                    armor.itemName = false; armor.listMode = Armorstatus.ListMode.VERTICAL;
                    armor.durabilityPosition = Armorstatus.DurabilityPosition.RIGHT;
                    armor.placement.anchor = Armorstatus.Anchor.BOTTOM_RIGHT; armor.placement.scale = scale;
                    armor.placement.x = -12 * scale; armor.placement.y = -44 * scale;
                    LegacyDisplayModules.armor().protection.settings.enabled = false;
                    configureCooldowns(180 * scale, 210 * scale); LegacyDisplayModules.cooldowns().settings.scale = scale;
                    configureCrosshair(); configureTime();
                    option("lighting", "fullBright", "true"); bridge("lighting").changed();
                    LegacyDebugBridge.display().reset();
                    for (var child : LegacyDebugBridge.display().children()) {
                        child.enabled = child.id.equals("default_game_info"); child.alwaysShow = true;
                        child.anchor = Anchor.TOP_LEFT; child.x = 350 * scale; child.y = 70 * scale; child.scale = Math.max(.25f, .65f * scale);
                    }
                    watch(IDS);
                }, () -> {
                    if (!fixture.live()) return false;
                    LegacyHudModules.mouseButton(GLFW.GLFW_MOUSE_BUTTON_LEFT, GLFW.GLFW_PRESS, 0);
                    return IDS.stream().filter(id -> !CAMERAS.contains(id) && !id.equals("server-address")).allMatch(LegacyEvidence::rendered);
                }, () -> {
                    for (String id : IDS) if (!CAMERAS.contains(id) && !id.equals("server-address")) {
                        var frame = assertFrame(plan, id, false);
                        plan.assertThat(id + "-group-viewport-bounds", frame.contained(), frame.detail());
                    }
                    plan.assertThat("legacy-group-live-ownership", IDS.stream().allMatch(id -> LegacyModules.replaces(id) && bridge(id).enabled())
                                    && nativeTime != null && nativeGamma != null && fovCalls > 0,
                            "One real framebuffer includes all available legacy HUDs and installed native camera/world/lightmap consumers");
                });
        plan.scene("799-legacy-restore-fixture", List.of(), "fixture-cleanup", "Restore captured module preferences and local input state",
                fixture::restore, fixture::live, () -> {});
        plan.blocked("ping", "populated multiplayer latency and nametag", "Integrated world has no remote ServerInfo or second player; unknown-ping source HUD is covered. The primary-player PingNametag consumer is connected but its populated multiplayer path is unexecuted.");
        plan.blocked("server-address", "populated remote address/icon", "Integrated world has no remote address or favicon; native empty-state path is covered without editor samples.");
        plan.blocked("combo", "confirmed player combo", "Single-player fixture has no second PlayerEntity/status confirmation; source zero-state HUD is covered.");
        plan.blocked("reach-display", "confirmed attack/status pair and player tint", "Single-player fixture proves source zero-state HUD only; no second PlayerEntity/status-2 hit is fabricated. Native tint mixin calls source renderPlayerHighlight, but its selected-player path needs a real second player.");
        plan.blocked("direction-hud", "external marker providers", "Four source compass styles are covered; waypoint/team/external marker owners are absent.");
        plan.blocked("f3-display", "bandwidth and proprietary Lunar rows", "Native debug/profiler scene does not supply packet-byte accounting or proprietary Lunar Resources/Turbo/JIT services.");
    }

    private static void configureTime() {
        option("time-changer", "timeChangerTime", "0"); option("time-changer", "useRealTime", "false");
        option("time-changer", "timePassage", "false"); bridge("time-changer").changed();
    }
    private static void configureCrosshair() {
        var module = LegacyDisplayModules.crosshair();
        module.child(Crosshair.State.NORMAL).settings.enabled = true;
        module.child(Crosshair.State.NORMAL).settings.crosshairMode = Crosshair.Mode.SIMPLE;
        module.child(Crosshair.State.NORMAL).settings.crosshairDot = true;
        module.child(Crosshair.State.NORMAL).settings.crosshairOutline = false;
        module.child(Crosshair.State.NORMAL).settings.crosshairColorVanilla = true;
        module.child(Crosshair.State.FRIENDLY).settings.enabled = false; module.child(Crosshair.State.ENEMY).settings.enabled = false;
        bridge("crosshair").changed();
    }
    private static void configureCooldowns(float x, float y) {
        var module = LegacyDisplayModules.cooldowns(); module.clear();
        module.settings.position = Anchor.TOP_LEFT; module.settings.x = x; module.settings.y = y; module.settings.scale = 1;
        module.settings.mode = Cooldowns.Mode.VERTICAL; module.settings.cooldownTextPosition = Cooldowns.TextPosition.RIGHT;
        long now = System.currentTimeMillis();
        module.add(new Cooldowns.Entry("Explicit local combat fixture", 60000, now,
                new Cooldowns.ItemVisual(new Cooldowns.Item("minecraft:golden_sword", new ItemStack(Items.GOLDEN_SWORD))), null));
        module.add(new Cooldowns.Entry("Explicit local pearl fixture", 45000, now,
                new Cooldowns.ItemVisual(new Cooldowns.Item("minecraft:ender_pearl", new ItemStack(Items.ENDER_PEARL))), null));
    }
    private static void verifyScalar(ModuleEvidence.Plan plan, Fixture fixture, String id) {
        var client = fixture.client;
        if (id.equals("server-address")) {
            var frame = FRAMES.get(id);
            plan.assertThat("server-address-local-empty", client.getCurrentServerEntry() == null && frame != null && frame.fresh() && frame.draws == 0,
                    "Actual source render returned an empty local-world address; no fake remote address was painted");
            return;
        }
        var frame = assertFrame(plan, id, true); String text = frame.text();
        boolean data = switch (id) {
            case "fps" -> LegacyHudModules.fps().lastFps() > 0 && text.contains(LegacyHudModules.fps().cachedValue());
            case "clock" -> !LegacyHudModules.clock().value().isEmpty() && text.contains(LegacyHudModules.clock().value())
                    && LegacyHudModules.clock().lastTimeMillis().isPresent()
                    && Math.abs(System.currentTimeMillis() - LegacyHudModules.clock().lastTimeMillis().getAsLong()) < 3000;
            case "memory" -> LegacyHudModules.memory().lastUsagePercentage() >= 0 && LegacyHudModules.memory().lastUsagePercentage() <= 100
                    && text.contains(LegacyHudModules.memory().cachedValue()) && text.contains("MB");
            case "day-counter" -> text.contains(LegacyHudModules.label("day_counter", client.world.getTimeOfDay() / 24000 == 1 ? "day" : "days", client.world.getTimeOfDay() / 24000));
            case "playtime" -> text.matches("(?s).*\\p{Nd}{1,2}:\\p{Nd}{2}:\\p{Nd}{2}.*");
            case "cps" -> LegacyHudModules.clicks().left(false) > 0 && text.chars().anyMatch(Character::isDigit);
            case "combo" -> client.world.getPlayers().size() == 1 && LegacyHudModules.combo().combo() == 0 && text.contains(LegacyHudModules.combo().text());
            case "reach-display" -> LegacyHudModules.reach().reach() == 0 && text.contains(LegacyHudModules.reach().value(() -> LegacyHudModules.label("shared_info", "blocks")));
            case "ping" -> client.getCurrentServerEntry() == null && LegacyHudModules.ping().displayedPing() == -1 && text.contains("...");
            case "momentum" -> client.options.forwardKey.isPressed() && text.matches("(?s).*[1-9].* m/s.*")
                    && Double.isFinite(LegacyHudModules.momentum().instantaneousVelocity(
                    new dev.lunarmodules.modules.momentum.MomentumModule.Input(new dev.lunarmodules.modules.momentum.MomentumModule.PlayerSnapshot(
                            client.player.getX(), client.player.getY(), client.player.getZ(), client.player.prevX, client.player.prevY, client.player.prevZ))));
            default -> false;
        };
        plan.assertThat(id + "-source-live-data", data, "Actual native-frame text=" + text + "; source/native input assertion for " + id);
    }
}
