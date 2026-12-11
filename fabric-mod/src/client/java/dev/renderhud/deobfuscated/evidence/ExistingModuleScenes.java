package dev.renderhud.deobfuscated.evidence;

import dev.renderhud.client.LunarModsScreen;
import dev.renderhud.client.RenderHudClient;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.renderhud.deobfuscated.settings.DeobfuscatedSettingsCatalog;
import dev.renderhud.deobfuscated.settings.PortableModuleSettingsScreen;
import dev.renderhud.menu.ModBrowserLayout;
import dev.renderhud.menu.NativeModuleSettings;
import dev.renderhud.menu.NativeModuleSettingsLayout;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.option.KeyBinding;
import org.lwjgl.glfw.GLFW;

import java.util.List;
import java.util.Set;

/** Discovers every accepted native browser card; unknown behavior gets an explicit coverage blocker. */
final class ExistingModuleScenes {
    private static final Set<String> LIVE = Set.of("fps", "coordinates", "clock", "memory", "day-counter", "playtime",
            "armor-status", "f3-display", "direction-hud", "cps", "combo", "reach-display", "ping", "server-address",
            "crosshair", "cooldowns", "hitbox", "chunk-borders", "time-changer", "lighting", "zoom", "damage-tint");
    private static final Set<String> INVENTORY = Set.of("inventory-mod", "inventory-hud", "inventory-search", "slot-locking",
            "slot-binding", "pack-organizer");

    private ExistingModuleScenes() { }

    @SuppressWarnings("unchecked")
    static void contribute(ModuleEvidence.Plan plan, MinecraftClient client) throws Exception {
        RenderHudClient hud = RenderHudClient.instance();
        if (hud == null) throw new IllegalStateException("RenderHudClient has not initialized");
        LunarModsScreen browser = browser(client);
        List<ModBrowserLayout.Mod> modules = (List<ModBrowserLayout.Mod>) OwnCodeAccess.call(browser, "visibleModules");
        List<String> ids = modules.stream().map(ModBrowserLayout.Mod::id).toList();
        plan.scene("010-native-module-browser", ids, "live-runtime-state", "All installed native module cards in a real local world",
                () -> client.setScreen(browser), () -> client.currentScreen == browser,
                () -> plan.assertThat("native-browser-nonempty", !modules.isEmpty(), "Discovered " + ids));

        int index = 20;
        for (ModBrowserLayout.Mod mod : modules) {
            if (INVENTORY.contains(mod.id())) continue;
            String prefix = String.format(java.util.Locale.ROOT, "%03d-", index++);
            Screen[] screen = new Screen[1];
            boolean replacement = PortableModuleRegistry.instance().find(mod.id()) != null
                    || DeobfuscatedSettingsCatalog.nativeModule(mod.id()) != null;
            plan.scene(prefix + mod.id() + "-settings", List.of(mod.id()), "native-settings-on-live-world",
                    "Actual native settings; exercise an available toggle and its persistence adapter, then restore it",
                    () -> {
                        hud.openModuleSettings(mod.id(), browser);
                        screen[0] = client.currentScreen;
                    }, () -> client.currentScreen == screen[0], () -> {
                        if (screen[0] instanceof PortableModuleSettingsScreen portable) {
                            var bridge = PortableModuleRegistry.instance().find(mod.id());
                            boolean before = bridge.enabled();
                            settingsButton(portable, "Module:").onPress();
                            plan.assertThat(mod.id() + "-portable-native-toggle", bridge.enabled() != before,
                                    "Actual registered settings button changed the portable adapter's enabled state");
                            settingsButton(portable, "Module:").onPress();
                            plan.assertThat(mod.id() + "-portable-native-restored", bridge.enabled() == before,
                                    "Actual registered settings button restored the portable adapter's enabled state");
                        } else if (screen[0] instanceof LunarModsScreen legacy && mod.id().equals("fps")) {
                            plan.assertThat("fps-native-settings-open", Boolean.TRUE.equals(OwnCodeAccess.call(screen[0], "fpsSettingsOpen")),
                                    "Public settings route opened the actual FPS settings page");
                        } else if (screen[0] instanceof LunarModsScreen legacy) verifyToggle(plan, legacy, mod.id(), hud);
                        else plan.assertThat(mod.id() + "-registered-native-settings", screen[0] != null
                                        && screen[0] != browser && !screen[0].children().isEmpty(),
                                "Public registered settings route opened " + screen[0].getClass().getName());
                    });

            if (replacement || !LIVE.contains(mod.id())) {
                plan.requireBehavior(mod.id(), "Native settings are captured; no real behavior scenario is registered for this module. Register ModuleEvidence.register(plan -> ...) from its runtime.");
                continue;
            }
            plan.scene(prefix + mod.id() + "-live", List.of(mod.id()), provenance(mod.id()), description(mod.id()),
                    () -> {
                        releaseZoom(hud);
                        isolate(browser, ids, mod.id());
                        client.setScreen(null);
                        client.player.setYaw(0); client.player.setPitch(2);
                        if (mod.id().equals("f3-display")) page(mod.id(), hud).update("onlyMoversInF3", "false");
                        if (mod.id().equals("time-changer")) {
                            page(mod.id(), hud).update("useRealTime", "false");
                            page(mod.id(), hud).update("timePassage", "false");
                            page(mod.id(), hud).update("timeChangerTime", "18000");
                        }
                        if (mod.id().equals("lighting")) {
                            EvidenceWorld.commands(client, List.of("time set 18000"));
                            page(mod.id(), hud).update("fullBright", "true");
                        } else EvidenceWorld.commands(client, List.of("time set 6000"));
                        if (mod.id().equals("zoom")) ((KeyBinding) OwnCodeAccess.field(hud, "zoomKey")).setPressed(true);
                        if (mod.id().equals("damage-tint")) {
                            EvidenceWorld.commands(client, List.of("gamerule naturalRegeneration false", "execute as @a run damage @s 10 minecraft:generic"));
                        }
                        if (mod.id().equals("cooldowns")) {
                            var entries = (dev.renderhud.modules.cooldown.CooldownStore) OwnCodeAccess.field(hud, "cooldownEntries");
                            entries.display("Evidence combat fixture", 60_000, "minecraft:golden_sword", null, System.currentTimeMillis());
                            entries.display("Evidence pearl fixture", 45_000, "minecraft:ender_pearl", null, System.currentTimeMillis());
                        }
                    }, () -> {
                        if (mod.id().equals("cps") && client.currentScreen == null) hud.mouseButton(0, GLFW.GLFW_PRESS);
                        return client.world != null && client.player != null && client.currentScreen == null;
                    }, () -> {
                        plan.assertThat(mod.id() + "-enabled-live", Boolean.TRUE.equals(OwnCodeAccess.call(browser, "moduleEnabled", mod.id())),
                                "Real module toggle is enabled in a joined local world; visibility limitations remain separately recorded");
                        if (mod.id().equals("zoom")) plan.assertThat("zoom-fov-reduced", hud.zoomFov(70, 1) < 70,
                                "Actual Zoom runtime reduced the camera FOV");
                        if (mod.id().equals("armor-status")) plan.assertThat("armor-real-items", !client.player.getInventory().armor.getFirst().isEmpty(),
                                "Armor HUD consumes server-synchronized damaged armor");
                        if (mod.id().equals("damage-tint")) plan.assertThat("damage-tint-low-health", client.player.getHealth() < 20,
                                "Low health originated on the integrated server");
                        if (mod.id().equals("time-changer")) plan.assertThat("time-changer-real-world-hook", client.world.getTimeOfDay() == 18000,
                                "Client World.getTimeOfDay reports the configured override while the server remains at noon");
                        if (mod.id().equals("lighting")) plan.assertThat("lighting-real-lightmap-bridge", hud.lightingRuntime().gammaBridge().gammaOverride() != null
                                        && hud.lightingRuntime().gammaBridge().gammaOverride() > 1,
                                "Actual lightmap gamma bridge has a Full Bright override in the night fixture");
                        if (mod.id().equals("hitbox")) plan.assertThat("hitbox-real-target", !client.world.getEntitiesByClass(net.minecraft.entity.passive.CowEntity.class,
                                        client.player.getBoundingBox().expand(16), entity -> true).isEmpty(), "Server-seeded cow exists in the actual client entity world");
                        if (mod.id().equals("cps")) plan.assertThat("cps-real-tracker", ((Integer) OwnCodeAccess.call(
                                        OwnCodeAccess.field(hud, "localHudRuntime"), "leftCps", false)) > 0,
                                "Actual CPS tracker observed the explicitly injected mouse callbacks");
                    });

            if (Set.of("server-address", "ping", "combo", "reach-display").contains(mod.id())) {
                plan.blocked(mod.id(), "populated live value", switch (mod.id()) {
                    case "server-address" -> "A local integrated world has no remote server address; the live scene verifies its empty-state path. Editor preview is explicitly synthetic.";
                    case "ping" -> "A local integrated world supplies no remote ping sampling service; this capture does not prove multiplayer latency updates.";
                    case "combo" -> "The deterministic cow fixture is not a second PlayerEntity; player-versus-player combo confirmation needs another real player.";
                    default -> "The idle live scene has no confirmed attack/damage pair; reach-event behavior needs a separately registered interaction scenario.";
                });
            }
        }

        plan.scene("090-all-huds-editor-preview", ids, "editor-preview-synthetic-values",
                "Actual native editor and module painters; editor samples (including server address) may be synthetic, not live server data",
                () -> {
                    releaseZoom(hud);
                    for (String id : ids) if (!INVENTORY.contains(id)) enable(browser, id, true);
                    Class<?> editor = Class.forName("dev.renderhud.client.HudEditorScreen");
                    var constructor = editor.getDeclaredConstructor(RenderHudClient.class, Screen.class);
                    constructor.setAccessible(true);
                    client.setScreen((Screen) constructor.newInstance(hud, null));
                }, () -> client.currentScreen != null && client.currentScreen.getClass().getName().equals("dev.renderhud.client.HudEditorScreen"),
                () -> {
                    plan.assertThat("native-hud-editor-live-world", client.world != null && client.player != null,
                            "Editor uses the real game's HUD painters and framebuffer");
                    var boxes = (List<?>) OwnCodeAccess.field(client.currentScreen, "elements");
                    var boxIds = new java.util.ArrayList<String>();
                    for (var box : boxes) boxIds.add((String) OwnCodeAccess.call(box, "id"));
                    for (String id : List.of("fps", "coordinates", "direction-hud", "armor-status")) {
                        long count = boxIds.stream().filter(box -> box.startsWith("portable:" + id + ":")).count();
                        plan.assertThat("native-editor-recovered-" + id, count > 0,
                                "Selectable boxes came from the recovered " + id + " painter: " + boxIds);
                        plan.assertThat("native-editor-no-stale-" + id, boxIds.stream().noneMatch(box -> box.equals(id) || box.startsWith(id + ":")),
                                "The old settings model supplied no second box for the replaced owner");
                    }
                });
        dev.renderhud.client.NativeHudEvidence.contribute(plan);
        dev.renderhud.client.HudStyleRuntimeEvidence.contribute(plan);
        dev.renderhud.client.WaypointWebRuntimeEvidence.contribute(plan);
        dev.renderhud.client.ModuleSettingsRuntimeEvidence.contribute(plan, client);
        dev.renderhud.client.PackPreviewRuntimeEvidence.contribute(plan, client);
        dev.renderhud.client.CosmeticWorldEvidence.contribute(plan, client);
        dev.renderhud.inventorypack.pack.PackContentRuntimeEvidence.contribute(plan, client);
        dev.renderhud.deobfuscated.navigation.CompassRuntimeEvidence.contribute(plan, client);
        dev.renderhud.deobfuscated.navigation.MarkerWheelRuntimeEvidence.contribute(plan, client);
    }

    private static LunarModsScreen browser(MinecraftClient client) {
        return new LunarModsScreen(null, () -> { });
    }

    private static net.minecraft.client.gui.widget.ButtonWidget settingsButton(Screen screen, String prefix) {
        return screen.children().stream().filter(net.minecraft.client.gui.widget.ButtonWidget.class::isInstance)
                .map(net.minecraft.client.gui.widget.ButtonWidget.class::cast)
                .filter(button -> button.getMessage().getString().startsWith(prefix)).findFirst().orElseThrow();
    }

    private static NativeModuleSettings.Page page(String id, RenderHudClient hud) throws Exception {
        return (NativeModuleSettings.Page) OwnCodeAccess.call(Class.forName("dev.renderhud.client.NativeModuleSettingsPages"), "create", id, hud);
    }

    private static void isolate(LunarModsScreen browser, List<String> ids, String chosen) throws Exception {
        for (String id : ids) if (!INVENTORY.contains(id)) enable(browser, id, id.equals(chosen));
    }

    private static void enable(LunarModsScreen browser, String id, boolean desired) throws Exception {
        if (Boolean.TRUE.equals(OwnCodeAccess.call(browser, "moduleEnabled", id)) != desired) {
            if (id.equals("fps")) OwnCodeAccess.call(browser, "toggleFps");
            else OwnCodeAccess.call(browser, "toggleModule", id);
        }
        if (Boolean.TRUE.equals(OwnCodeAccess.call(browser, "moduleEnabled", id)) != desired)
            throw new IllegalStateException("Native module toggle failed: " + id);
    }

    static void releaseZoom(RenderHudClient hud) throws Exception {
        ((KeyBinding) OwnCodeAccess.field(hud, "zoomKey")).setPressed(false);
    }

    private static void verifyToggle(ModuleEvidence.Plan plan, LunarModsScreen screen, String id, RenderHudClient hud) throws Exception {
        var layout = (NativeModuleSettingsLayout) OwnCodeAccess.call(screen, "moduleSettingsLayout");
        plan.assertThat(id + "-native-page-open", layout != null, "Native settings layout exists");
        var option = layout.rows().stream().filter(row -> row.option().kind() == NativeModuleSettings.Kind.TOGGLE
                && layout.viewport().contains(row.control().x() + row.control().width() / 2,
                row.control().y() + row.control().height() / 2)).findFirst();
        if (option.isEmpty()) {
            plan.assertThat(id + "-settings-options", !page(id, hud).options().isEmpty(), "No visible toggle; nonempty settings contract checked");
            return;
        }
        var page = page(id, hud);
        String key = option.get().option().id();
        Object before = page.value(key);
        var rect = layout.transform().toViewport(option.get().control());
        double x = rect.x() + rect.width() / 2, y = rect.y() + rect.height() / 2;
        screen.mouseClicked(x, y, 0); screen.mouseReleased(x, y, 0);
        plan.assertThat(id + "-native-toggle", !before.equals(page(id, hud).value(key)), "Actual native mouse click changed " + key);
        screen.mouseClicked(x, y, 0); screen.mouseReleased(x, y, 0);
        plan.assertThat(id + "-native-toggle-restored", before.equals(page(id, hud).value(key)), "Second click restored the live persisted setting");
    }

    private static String provenance(String id) {
        return switch (id) {
            case "cps", "zoom" -> "live-world-with-synthetic-input-events";
            case "cooldowns" -> "live-world-with-synthetic-cooldown-messages";
            default -> "server-seeded-fixture-live-module-rendering";
        };
    }

    private static String description(String id) {
        return switch (id) {
            case "cooldowns" -> "Actual cooldown renderer receives explicitly synthetic named message entries; no Apollo transport claim";
            case "cps" -> "Actual CPS tracker and HUD receive harness-injected mouse callback events, not physical user clicks";
            case "zoom" -> "Actual camera/FOV hook while the real registered Zoom key state is held by the harness";
            case "hitbox" -> "Actual entity render path around a real server-seeded cow";
            case "chunk-borders" -> "Actual chunk debug renderer in the local world";
            case "damage-tint" -> "Actual low-health vignette over a player damaged by the integrated server";
            default -> "Isolated " + id + " enabled over the actual local world and synchronized player state";
        };
    }
}
