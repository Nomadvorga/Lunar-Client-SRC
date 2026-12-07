package dev.renderhud.deobfuscated.navigation;

import com.google.gson.JsonObject;
import dev.lunarmodules.modules.itemtracker.ItemTracker;
import dev.lunarmodules.modules.markers.Markers;
import dev.lunarmodules.modules.minimap.MapSampler;
import dev.lunarmodules.modules.minimap.Minimap;
import dev.lunarmodules.modules.waypoints.Waypoint;
import dev.lunarmodules.modules.worldeditcui.WorldeditCui;
import dev.renderhud.deobfuscated.evidence.EvidenceWorld;
import dev.renderhud.deobfuscated.evidence.ModuleEvidence;
import net.minecraft.block.Blocks;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.Perspective;
import net.minecraft.entity.TntEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.util.Formatting;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

/** Opt-in behavior scenes. ModuleEvidence owns all framebuffer captures and result receipts. */
public final class NavigationEvidence {
    private static final String TAG = "renderhud_navigation_evidence";
    private static final Map<String, Integer> DRAWS = new HashMap<>();
    private static final Map<String, Set<String>> TEXT = new HashMap<>();
    private static Set<String> observing = Set.of();
    private static boolean installed;
    private static Scenes activeScenes;
    private static dev.lunarmodules.core.HudPlacement wailaChatPlacement;

    public static void resetWailaChat() { wailaChatPlacement = null; }
    public static dev.lunarmodules.core.HudPlacement wailaChatPlacement() { return wailaChatPlacement; }
    static void wailaChatPlacement(dev.lunarmodules.core.HudPlacement placement) {
        if (ModuleEvidence.enabled() && MinecraftClient.getInstance().currentScreen instanceof net.minecraft.client.gui.screen.ChatScreen)
            wailaChatPlacement = placement;
    }

    private NavigationEvidence() {}
    public static void install() {
        if (installed || !ModuleEvidence.enabled()) return;
        installed = true;
        ModuleEvidence.register(plan -> {
            activeScenes = new Scenes(plan, MinecraftClient.getInstance()); activeScenes.contribute();
        });
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> {
            if (activeScenes != null && !activeScenes.settings.isEmpty() && !activeScenes.restored) {
                try { activeScenes.cleanup(); }
                catch (RuntimeException failure) { org.slf4j.LoggerFactory.getLogger("renderhud-navigation").error("Evidence shutdown cleanup", failure); }
            }
        });
    }
    static void drawn(String module) {
        if (module != null && observing.contains(module)) DRAWS.merge(module, 1, Integer::sum);
    }
    static void text(String module, String value) {
        if (module == null || !observing.contains(module)) return;
        drawn(module); TEXT.computeIfAbsent(module, key -> new HashSet<>()).add(Formatting.strip(value));
    }
    private static boolean rendered(String module) { return DRAWS.getOrDefault(module, 0) > 0; }
    private static boolean painted(String module, String value) { return TEXT.getOrDefault(module, Set.of()).stream().anyMatch(s -> s.contains(value)); }

    private static final class Scenes {
        private final ModuleEvidence.Plan plan;
        private final MinecraftClient client;
        private final List<NavigationBridge> bridges = List.of(NavigationModules.map, NavigationModules.waypoints,
                NavigationModules.markers, NavigationModules.waila, NavigationModules.tracker, NavigationModules.tnt, NavigationModules.cui);
        private final Map<NavigationBridge, JsonObject> settings = new LinkedHashMap<>();
        private CompletableFuture<Void> commands, inventoryChange;
        private CompletableFuture<java.util.UUID> tntIdentity;
        private Waypoint waypoint;
        private ItemStack originalHotbar;
        private int originalSlot, firstFuse;
        private boolean originalVisibility, restored;
        private Perspective originalPerspective;
        private float yaw, pitch;
        private long nextMapDiagnostic;
        private boolean mapReadyReported;
        private dev.lunarmodules.modules.waypoints.Projection.Screen waypointScreen;

        Scenes(ModuleEvidence.Plan plan, MinecraftClient client) { this.plan = plan; this.client = client; }
        private void contribute() {
            mapScene("300-navigation-map-square", Minimap.Shape.SQUARE);
            mapScene("301-navigation-map-circle", Minimap.Shape.CIRCLE);
            plan.scene("302-navigation-waila-target", List.of("waila"), "server-seeded-fixture-native-crosshair",
                    "Native crosshair ray hits the real server chest; WAILA paints its native item/name, coordinates and tool row",
                    () -> {
                        begin("waila"); NavigationModules.waila.owner.settings.alwaysShow = false;
                        NavigationModules.waila.owner.settings.showBlockCoords = true;
                        NavigationModules.waila.owner.settings.showCorrectTool = true;
                        move(2.5, -.5, 0, 23);
                    }, () -> ready() && chestTarget() && painted("waila", Blocks.CHEST.getName().getString()), () -> {
                        plan.assertThat("navigation-waila-real-crosshair", chestTarget(), "Vanilla BlockHitResult points to EvidenceWorld.CHEST; no target substitution");
                        plan.assertThat("navigation-waila-native-text", painted("waila", Blocks.CHEST.getName().getString()) && painted("waila", "(2, 64, 2)"),
                                "Observed native font calls from the portable layout: " + TEXT.get("waila"));
                    });
            plan.scene("303-navigation-item-tracker", List.of("item-tracker"), "server-inventory-change-with-synthetic-slot-input",
                    "Server replaces held bread 8 -> 11 after a real inventory baseline; native tracker paints +3, without editor samples",
                    () -> {
                        begin("item-tracker"); inventoryChange = null;
                        var bridge = NavigationModules.tracker; var state = bridge.owner.save();
                        bridge.owner.load(new ItemTracker.State(true, state.textShadow(), false, 30, List.of(), List.of(), state.position(), state.scale()));
                        move(.5, .5, 0, 2);
                        commands = EvidenceWorld.commands(client, List.of("item replace entity @a hotbar.0 with minecraft:bread 8"));
                    }, this::trackerReady, () -> {
                        var delta = NavigationModules.tracker.owner.deltas().get(Items.BREAD.getName().getString().toLowerCase(java.util.Locale.ROOT));
                        plan.assertThat("navigation-tracker-server-held-stack", client.player.getMainHandStack().isOf(Items.BREAD) && client.player.getMainHandStack().getCount() == 11,
                                "Held stack arrived through normal integrated-server inventory synchronization");
                        plan.assertThat("navigation-tracker-real-delta", delta != null && delta.amount() == 3 && painted("item-tracker", "3"),
                                "Native inventory comparison and actual HUD font calls: " + TEXT.get("item-tracker"));
                    });
            plan.scene("304-navigation-tnt-countdown", List.of("tnt-countdown"), "server-summoned-native-tnt-fixture",
                    "Actual server TNT with a deliberate 1200-tick fixture fuse; native countdown follows its live entity, then the tagged entity is removed",
                    () -> {
                        begin("tnt-countdown"); firstFuse = 0; move(2.5, -.5, -18, 2);
                        commands = EvidenceWorld.commands(client, List.of("summon minecraft:tnt 4.5 64 5.5 {fuse:1200s,NoGravity:1b,Tags:[\"" + TAG + "\"]}"));
                        tntIdentity = client.getServer().submit(() -> {
                            for (var entity : client.getServer().getOverworld().iterateEntities())
                                if (entity instanceof TntEntity && entity.getCommandTags().contains(TAG)) return entity.getUuid();
                            throw new IllegalStateException("Tagged server TNT fixture was not summoned");
                        });
                    }, () -> {
                        if (!ready()) return false;
                        TntEntity entity = fixtureTnt(); if (entity == null) return false;
                        if (firstFuse == 0) firstFuse = entity.getFuse();
                        return firstFuse > 80 && entity.getFuse() < firstFuse && rendered("tnt-countdown");
                    }, () -> {
                        TntEntity entity = fixtureTnt();
                        plan.assertThat("navigation-tnt-live-fuse", entity != null && entity.getFuse() > 80 && entity.getFuse() < firstFuse,
                                "Native client TNT fuse advanced from " + firstFuse + " to " + (entity == null ? "removed" : entity.getFuse()));
                        plan.assertThat("navigation-tnt-world-label", NavigationModules.tnt.owner.trackedEntityCount() > 0 && rendered("tnt-countdown"),
                                "Portable countdown emitted real world-font calls: " + TEXT.get("tnt-countdown"));
                    });
            plan.scene("305-navigation-local-waypoint", List.of("waypoints"), "local-waypoint-fixture-on-native-world",
                    "Deliberately added local waypoint, real world beam/block vertices and projected HUD label; fixture is removed after capture",
                    () -> {
                        begin("waypoints", "waypoints-world"); move(.5, .5, 0, 2);
                        var bridge = NavigationModules.waypoints; bridge.owner.visible = true;
                        bridge.owner.settings.onlyShowWhenLookingNear = false;
                        bridge.owner.settings.waypointBeams = true; bridge.owner.settings.highlightWaypointBlock = true;
                        String name = "Navigation evidence " + java.util.UUID.randomUUID().toString().substring(0, 6);
                        if (!bridge.add(name, 3.5, 64, 12.5, 0xff55ddff)) throw new IllegalStateException("Cannot add evidence waypoint");
                        waypoint = bridge.manager.waypoints.stream().filter(w -> w.name.equals(name)).findFirst().orElseThrow();
                        waypoint.renderConfig.highlightBlock = true;
                    }, () -> ready() && waypoint != null && painted("waypoints", waypoint.name), () -> {
                        var bridge = NavigationModules.waypoints;
                        plan.assertThat("navigation-waypoint-local-filter", !waypoint.handledByServer && bridge.owner.shouldRender(waypoint, bridge.context(client)),
                                "Local native identity/dimension passes the portable waypoint filter");
                        plan.assertThat("navigation-waypoint-projection-and-draw", bridge.owner.labels().stream().anyMatch(label -> label.waypoint() == waypoint)
                                        && rendered("waypoints-world") && painted("waypoints", waypoint.name),
                                 "Native world projection, vertices and HUD font calls ran for " + waypoint.name);
                        waypointScreen = bridge.owner.labels().stream().filter(label -> label.waypoint() == waypoint).findFirst().orElseThrow().position();
                    });
            plan.scene("305-navigation-rotated-waypoint", List.of("waypoints"), "native-camera-rotation-with-local-waypoint",
                    "Rotate the actual camera while retaining the same world waypoint and verify the projected label moves with the view",
                    () -> {
                        if (waypoint == null || waypointScreen == null) throw new IllegalStateException("Waypoint baseline scene must pass first");
                        DRAWS.clear(); TEXT.clear(); move(.5, .5, 20, -5);
                    }, () -> ready() && painted("waypoints", waypoint.name), () -> {
                        var screen = NavigationModules.waypoints.owner.labels().stream().filter(label -> label.waypoint() == waypoint)
                                .findFirst().orElseThrow().position();
                        plan.assertThat("navigation-waypoint-rotates-with-camera", screen.x() < waypointScreen.x() - 5
                                        && Double.isFinite(screen.y()) && rendered("waypoints-world"),
                                "Camera yaw 0 -> 20: projected label " + waypointScreen + " -> " + screen);
                    });
            plan.scene("306-navigation-local-marker", List.of("markers"), "native-raycast-with-synthetic-marker-input",
                    "Harness invokes local placement against the real chest using portable DDA/native block shapes; no peer or sharing transport claim",
                    () -> {
                        begin("markers"); move(2.5, -.5, 0, 23);
                        var s = NavigationModules.markers.owner.settings; s.animateMarker = false;
                        s.showDescription = Markers.Visibility.ALWAYS; s.showDistance = Markers.Visibility.ALWAYS;
                        s.dingVolumeSelf = 0; s.chatNotify = false; s.lunarNotify = false;
                    }, () -> {
                        if (!ready() || !chestTarget()) return false;
                        if (NavigationModules.markers.owner.markers().isEmpty()) NavigationModules.markers.place(Markers.Flag.NORMAL);
                        return rendered("markers");
                    }, () -> {
                        var bridge = NavigationModules.markers;
                        var marker = bridge.owner.markers().stream().filter(m -> m.owner.equals(client.player.getUuid())).findFirst().orElseThrow();
                        plan.assertThat("navigation-marker-native-selection", marker.description.type() == Markers.Type.BLOCK
                                        && bridge.owner.item(marker).bridge$getItemRegistryName().equals("minecraft:chest"),
                                "Local DDA selected a native chest item at " + marker.pos);
                        plan.assertThat("navigation-marker-projected-render", marker.renderer(bridge.owner).visible() && rendered("markers"),
                                "Actual marker painter emitted native HUD mesh vertices after native world projection");
                        plan.assertThat("navigation-marker-local-only", bridge.owner.receivers(bridge.session()).isEmpty() && !bridge.websocketPresent(), "No external peers or transport were fabricated");
                    });
            plan.scene("307-navigation-cui-synthetic", List.of("worldedit-cui"), "synthetic-local-wecui-payload-no-live-plugin",
                    "Supplied local s/p payload fixture through the accepted parser; actual native cuboid/point line rendering, no live plugin or handshake proof",
                    () -> {
                        begin("worldedit-cui"); move(.5, .5, 0, 2);
                        for (String message : List.of("s|cuboid", "p|0|-3|64|7|45", "p|1|3|66|12|126"))
                            NavigationModules.cui.owner.receive(WorldeditCui.CHANNEL, message.getBytes(StandardCharsets.UTF_8));
                    }, () -> ready() && rendered("worldedit-cui"), () -> {
                        var owner = NavigationModules.cui.owner;
                        plan.assertThat("navigation-cui-explicit-local-fixture", owner.shape() == WorldeditCui.Shape.CUBOID && owner.selection().points.size() == 2,
                                "Synthetic local protocol payloads; no server WorldEdit plugin advertised or exercised");
                        plan.assertThat("navigation-cui-native-lines", DRAWS.getOrDefault("worldedit-cui", 0) >= 36,
                                "Real world backend emitted cuboid and both point-box lines; framebuffer belongs to the real client");
                    });
            plan.scene("308-navigation-fixture-cleanup", List.of(), "navigation-fixture-cleanup",
                    "Remove tagged TNT/local marker/waypoint/CUI fixtures and restore navigation settings and the original server inventory slot",
                    this::cleanup, () -> completed(commands) && fixtureTnt() == null && NavigationModules.cui.owner.selection().points.isEmpty()
                            && NavigationModules.markers.owner.markers().isEmpty() && restoredInventory(), () -> {
                        plan.assertThat("navigation-fixtures-cleared", waypoint == null && NavigationModules.markers.owner.markers().isEmpty()
                                        && NavigationModules.cui.owner.selection().points.isEmpty() && fixtureTnt() == null, "Transient navigation fixtures cleared after their screenshots");
                        plan.assertThat("navigation-fixture-inventory-restored", restoredInventory(), "Original hotbar stack restored on server and synchronized back to client");
                        plan.assertThat("navigation-settings-restored", bridges.stream().allMatch(b -> b.save().equals(settings.get(b))), "All seven adapter settings restored without saving fixture preferences");
                    });
        }
        private void mapScene(String id, Minimap.Shape shape) {
            plan.scene(id, List.of("minimap"), "server-seeded-native-chunks-and-gpu-texture",
                    "Real loaded terrain sampled/shaded/uploaded through native textures into the " + shape + " HUD mask; no map image fixture",
                    () -> {
                        begin("minimap", "minimap-upload", "minimap-mask"); move(.5, .5, 0, 2);
                        var owner = NavigationModules.map.owner; owner.settings().mapShape = shape;
                        owner.settings().mapWidth = 8; owner.settings().mapHeight = 8;
                        nextMapDiagnostic = 0; mapReadyReported = false;
                    }, () -> mapReady(id), () -> {
                        plan.assertThat(id + "-native-world", client.world.getBlockState(new net.minecraft.util.math.BlockPos(0, 63, 0)).isOf(Blocks.STONE_BRICKS), "Root server fixture is visible in the actual client world");
                        plan.assertThat(id + "-sample-upload-render", tileBuilt() && rendered("minimap-upload") && rendered("minimap"),
                                "Built player-chunk tile, successful native texture upload and terrain draw; " + NavigationModules.map.engine.stats());
                        plan.assertThat(id + "-mask", NavigationModules.map.owner.settings().mapShape == shape && rendered("minimap-mask"),
                                "Actual " + shape + " offscreen mask; screenshot records its rendered appearance");
                    });
        }
        private boolean mapReady(String id) {
            boolean worldReady = ready(), terrain = rendered("minimap"), upload = rendered("minimap-upload");
            var chunk = client.player == null ? null : client.player.getChunkPos();
            var tile = chunk == null ? null : NavigationModules.map.engine.get(MapSampler.pack(chunk.x, chunk.z));
            long distinctColors = tile == null ? 0 : java.util.Arrays.stream(tile.colors()).distinct().count();
            boolean built = tile != null && tile.built();
            boolean result = worldReady && terrain && upload && built && distinctColors > 1;
            long now = System.nanoTime();
            if (now >= nextMapDiagnostic || result && !mapReadyReported) {
                System.out.println("MODULE_EVIDENCE_MAP_READY scene=" + id + " ready=" + result + " worldReady=" + worldReady
                        + " commandsDone=" + (commands != null && commands.isDone()) + " terrainDraws=" + DRAWS.getOrDefault("minimap", 0)
                        + " uploads=" + DRAWS.getOrDefault("minimap-upload", 0) + " maskDraws=" + DRAWS.getOrDefault("minimap-mask", 0)
                        + " playerChunk=" + chunk + " tilePresent=" + (tile != null) + " tileBuilt=" + built + " distinctColors=" + distinctColors
                        + " maskActive=" + NativeMapTarget.maskActive() + " engine=" + NavigationModules.map.engine.stats()
                        + " " + NavigationModules.map.ingestionDiagnostics(client));
                nextMapDiagnostic = now + 2_000_000_000L;
            }
            mapReadyReported |= result;
            return result;
        }
        private void begin(String... modules) {
            if (client.world == null || client.player == null || !client.isInSingleplayer() || client.getServer() == null)
                throw new IllegalStateException("Navigation evidence requires the harness integrated world");
            if (settings.isEmpty()) {
                bridges.forEach(b -> settings.put(b, b.save().deepCopy()));
                originalVisibility = NavigationModules.waypoints.owner.visible;
                originalHotbar = client.player.getInventory().getStack(0).copy(); originalSlot = client.player.getInventory().selectedSlot;
                originalPerspective = client.options.getPerspective();
            }
            // A later scene also clears fixtures if the preceding scene failed or timed out.
            clearLocal();
            for (var bridge : bridges) bridge.enabled(List.of(modules).contains(bridge.id()));
            observing = Set.of(modules); DRAWS.clear(); TEXT.clear();
            client.setScreen(null); client.options.hudHidden = false; client.options.setPerspective(Perspective.FIRST_PERSON);
            client.player.getInventory().selectedSlot = 0;
            client.getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(0));
            commands = EvidenceWorld.commands(client, List.of("kill @e[type=minecraft:tnt,tag=" + TAG + "]", "time set 6000", "effect give @a minecraft:instant_health 1 5 true"));
        }
        private void move(double x, double z, float yaw, float pitch) {
            this.yaw = yaw; this.pitch = pitch;
            // All server submissions use the same executor and retain this order.
            commands = EvidenceWorld.commands(client, List.of("tp @a " + x + " 64 " + z + " " + yaw + " " + pitch));
        }
        private boolean ready() {
            if (!completed(commands) || client.player == null || client.world == null || client.currentScreen != null) return false;
            client.player.setYaw(yaw); client.player.setPitch(pitch);
            return true;
        }
        private static boolean completed(CompletableFuture<Void> future) {
            if (future == null || !future.isDone()) return false;
            future.join(); return true;
        }
        private boolean tileBuilt() {
            var tile = NavigationModules.map.engine.get(MapSampler.pack(client.player.getChunkPos().x, client.player.getChunkPos().z));
            return tile != null && tile.built() && java.util.Arrays.stream(tile.colors()).distinct().limit(2).count() > 1;
        }
        private boolean chestTarget() {
            return client.crosshairTarget instanceof BlockHitResult hit && hit.getType() == HitResult.Type.BLOCK && hit.getBlockPos().equals(EvidenceWorld.CHEST);
        }
        private boolean trackerReady() {
            if (!ready()) return false;
            var owner = NavigationModules.tracker.owner;
            String key = Items.BREAD.getName().getString().toLowerCase(java.util.Locale.ROOT);
            var held = client.player.getMainHandStack();
            if (inventoryChange == null && held.isOf(Items.BREAD) && held.getCount() == 8 && owner.cooldown() == 0 && !owner.dirty() && owner.displayNames().containsKey(key))
                inventoryChange = EvidenceWorld.commands(client, List.of("item replace entity @a hotbar.0 with minecraft:bread 11"));
            var delta = owner.deltas().get(key);
            return completed(inventoryChange) && held.isOf(Items.BREAD) && held.getCount() == 11 && delta != null && delta.amount() == 3 && painted("item-tracker", "3");
        }
        private TntEntity fixtureTnt() {
            if (tntIdentity == null || !tntIdentity.isDone()) return null;
            var uuid = tntIdentity.join();
            if (client.world != null) for (var entity : client.world.getEntities())
                if (entity instanceof TntEntity tnt && !tnt.isRemoved() && tnt.getUuid().equals(uuid)) return tnt;
            return null;
        }
        private void clearLocal() {
            if (waypoint != null) { NavigationModules.waypoints.remove(waypoint); waypoint = null; }
            NavigationModules.markers.owner.clearKeyPressed(); NavigationModules.cui.owner.parse("s|cuboid");
        }
        private void cleanup() {
            observing = Set.of(); clearLocal(); client.setScreen(null);
            var server = client.getServer(); if (server == null || !client.isInSingleplayer()) throw new IllegalStateException("Evidence server disconnected before cleanup");
            var uuid = client.player.getUuid();
            EvidenceWorld.commands(client, List.of("kill @e[type=minecraft:tnt,tag=" + TAG + "]", "tp @a 0.5 64 0.5 0 2"));
            commands = server.submit(() -> {
                var player = server.getPlayerManager().getPlayer(uuid);
                if (player == null) throw new IllegalStateException("Evidence player disappeared");
                player.getInventory().setStack(0, originalHotbar.copy()); player.currentScreenHandler.sendContentUpdates();
            });
            bridges.forEach(b -> b.load(settings.get(b).deepCopy()));
            NavigationModules.waypoints.owner.visible = originalVisibility;
            client.options.setPerspective(originalPerspective); client.player.getInventory().selectedSlot = originalSlot;
            client.getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(originalSlot)); restored = true;
        }
        private boolean restoredInventory() { return restored && ItemStack.areEqual(client.player.getInventory().getStack(0), originalHotbar); }
    }
}
