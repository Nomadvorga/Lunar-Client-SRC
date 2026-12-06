package dev.renderhud.deobfuscated.navigation;

import com.google.gson.JsonParser;
import dev.lunarmodules.modules.itemtracker.ItemTracker;
import dev.lunarmodules.modules.markers.MarkerMappings;
import dev.lunarmodules.modules.markers.Markers;
import dev.lunarmodules.modules.tntcountdown.TntCountdownModule;
import dev.lunarmodules.modules.waila.Waila;
import dev.lunarmodules.modules.waypoints.Waypoint;
import dev.renderhud.deobfuscated.PortableSettings;
import io.netty.buffer.Unpooled;
import net.minecraft.Bootstrap;
import net.minecraft.SharedConstants;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/** Standalone adapter checks; bootstraps registries without launching a client or touching GL. */
public final class NavigationAdapterCheck {
    private static int checks;
    private static void check(boolean value, String message) { checks++; if (!value) throw new AssertionError(message); }
    public static void main(String[] args) throws Exception {
        try {
            SharedConstants.createGameVersion(); Bootstrap.initialize();
            identities(); registryMappings(); components(); mapConfigAndAssets(); tracker(); tnt(); selections(); waypoints();
            new java.io.PrintStream(new java.io.FileOutputStream(java.io.FileDescriptor.out)).println("NavigationAdapterCheck PASS: " + checks + " assertions (registries, components, identity, deferred GPU configuration, native tint resources, inventory conversion/state, live-fuse attachment, WECUI codec and waypoint files).");
        } catch (Throwable failure) {
            // Vanilla Bootstrap redirects System.err into its logger. Keep standalone
            // check failures visible even without a launcher's logging configuration.
            failure.printStackTrace(new java.io.PrintStream(new java.io.FileOutputStream(java.io.FileDescriptor.err)));
            System.exit(1);
        }
    }
    private static void identities() {
        check(NavigationIdentity.dimension("minecraft:overworld") == 0, "overworld");
        check(NavigationIdentity.dimension("minecraft:the_nether") == -1, "nether");
        check(NavigationIdentity.dimension("minecraft:the_end") == 1, "end");
        int custom = NavigationIdentity.dimension("example:caverns");
        check(custom > 1 && custom == NavigationIdentity.dimension("example:caverns"), "stable custom dimension");
        String key = NavigationIdentity.directory("mp:example.org:25565");
        check(key.matches("[0-9a-f]{64}"), "safe map directory");
        check(!key.equals(NavigationIdentity.directory("mp:example.org:25566")), "ports isolate maps");
        check(!key.equals(NavigationIdentity.directory("sp:example.org:25565")), "local/remote maps isolate");
    }
    private static void registryMappings() {
        var ports = new NativeMarkerPorts();
        var mappings = new MarkerMappings(NavigationModules.MODERN_CAPABILITIES, ports);
        for (String name : List.of("red_wool", "spruce_log", "diamond_sword", "blue_banner", "zombie_spawn_egg", "oak_sign", "player_head")) {
            var item = ports.item("minecraft:" + name);
            check(item != null && !item.bridge$isEmpty(), "native item " + name);
            var key = mappings.itemKey(item).orElseThrow();
            var roundtrip = mappings.item(key, NavigationModules.MODERN_CAPABILITIES).orElseThrow();
            check(item.bridge$getItemRegistryName().equals(roundtrip.bridge$getItemRegistryName()), "item mapping roundtrip " + name);
        }
        check(ports.item("example:absent") == null, "absent registry item stays absent");
        check(ports.item("INVALID SPACE") == null, "invalid identifier stays absent");
        var tag = ports.tag(); var child = ports.tag(); child.bridge$putString("id", "minecraft:zombie"); tag.bridge$putCompound("EntityTag", child);
        var stack = ports.item("minecraft:diamond_sword"); stack.bridge$setTagCompound(tag);
        check(stack.bridge$getTagCompound().bridge$contains("EntityTag", 10), "NBT compound type");
        check(stack.bridge$getTagCompound().bridge$getCompoundTag("EntityTag").bridge$getString("id").equals("minecraft:zombie"), "native custom-data roundtrip");
        var banner = ports.item("minecraft:blue_banner"); banner.bridge$setBannerColor("red");
        check(banner.bridge$getItemRegistryName().equals("minecraft:red_banner"), "native modern banner variant");
    }
    private static void components() {
        var nativeName = Text.literal("Alice").formatted(Formatting.AQUA, Formatting.BOLD);
        var graph = new Markers.Joined(List.of(new Markers.Literal("Owner: "), new NativeMarkerPorts.NativeText(nativeName)));
        Text result = NativeMarkerPorts.text(graph);
        check(result.getString().equals("Owner: Alice"), "rich marker graph content");
        check(result.getSiblings().get(1).getStyle().isBold(), "native marker style retained");
        String legacy = NativeMarkerPorts.legacy(nativeName);
        Text decoded = NativeMarkerPorts.fromLegacy(legacy);
        check(decoded.getString().equals("Alice"), "legacy name content");
        check(decoded.getSiblings().stream().anyMatch(t -> t.getStyle().isBold()), "legacy name formatting");
        Text waila = WailaBridge.text(new Waila.Joined(new Waila.Literal("Name: "), new WailaBridge.Component(nativeName)));
        check(waila.getString().equals("Name: Alice"), "WAILA rich joins");
        check(waila.getSiblings().get(1).getStyle().isBold(), "WAILA native style retained");
    }
    private static void mapConfigAndAssets() {
        var bridge = new MinimapBridge();
        bridge.load(JsonParser.parseString("{\"enabled\":true,\"mapWidth\":99,\"mapZoom\":1.5,\"mapShape\":\"circle\",\"scale\":2}").getAsJsonObject());
        check(bridge.enabled(), "map desired enablement loaded");
        check(!bridge.owner.enabled() && !bridge.engine.stats().allocated(), "map load defers all GPU allocation");
        check(bridge.owner.settings().mapWidth == 16, "portable map range enforcement");
        check(bridge.save().get("enabled").getAsBoolean(), "deferred map enablement persists");
        var reloaded = new MinimapBridge(); reloaded.load(bridge.save());
        check(reloaded.owner.settings().mapShape == dev.lunarmodules.modules.minimap.Minimap.Shape.CIRCLE && reloaded.owner.hud().scale == 2, "map settings roundtrip");
        try (var stream = NavigationAdapterCheck.class.getResourceAsStream("/assets/minecraft/items/zombie_spawn_egg.json")) {
            check(stream != null, "native spawn egg resource exists");
            var json = JsonParser.parseString(new String(stream.readAllBytes(), StandardCharsets.UTF_8)).getAsJsonObject();
            int[] colors = NativeMapAssets.colors(json);
            check(colors[0] == json.getAsJsonObject("model").getAsJsonArray("tints").get(0).getAsJsonObject().get("value").getAsInt(), "primary color from native model");
            check(colors[1] == json.getAsJsonObject("model").getAsJsonArray("tints").get(1).getAsJsonObject().get("value").getAsInt(), "secondary color from native model");
        } catch (Exception failure) { throw new AssertionError(failure); }
        check(Arrays.equals(NativeMapAssets.colors(new com.google.gson.JsonObject()), new int[]{-1, -1}), "absent tint stays absent");
    }
    private static ItemTracker.Inventory inventory(int main, int offhand, int helmet) {
        var slots = new ArrayList<ItemStack>(); for (int n = 0; n < 36; n++) slots.add(ItemStack.EMPTY);
        if (main > 0) { var stack = new ItemStack(Items.STONE, main); stack.set(DataComponentTypes.CUSTOM_NAME, Text.literal("Named stone").formatted(Formatting.GREEN)); slots.set(0, stack); }
        return new ItemTracker.Inventory(TrackerBridge.stacks(slots), TrackerBridge.stacks(List.of(offhand == 0 ? ItemStack.EMPTY : new ItemStack(Items.DIAMOND, offhand))),
                TrackerBridge.stacks(List.of(ItemStack.EMPTY, ItemStack.EMPTY, ItemStack.EMPTY, helmet == 0 ? ItemStack.EMPTY : new ItemStack(Items.IRON_HELMET, helmet))));
    }
    private static void advance(ItemTracker module, ItemTracker.Inventory inventory, boolean screen) {
        module.inventoryChanged(); module.tick(new ItemTracker.Tick(true, screen, false, false, inventory));
    }
    private static void tracker() {
        var bridge = new TrackerBridge(); bridge.enabled(true);
        var initial = inventory(2, 1, 1);
        check(initial.main().size() == 36 && initial.main().get(1) == null, "empty slots preserve slot numbering");
        check(initial.main().get(0).rawDisplayName().equals("Named stone"), "raw native display name key");
        check(initial.offhand().get(0).count() == 1 && initial.armor().get(3).count() == 1, "offhand/armor native order");
        for (int i = 0; i <= 20; i++) advance(bridge.owner, initial, false);
        advance(bridge.owner, inventory(5, 3, 1), true);
        check(bridge.owner.deltas().isEmpty() && bridge.owner.dirty(), "screen defers native inventory comparison");
        advance(bridge.owner, inventory(5, 3, 1), false);
        check(bridge.owner.deltas().get("named stone").amount() == 3, "native main inventory gain");
        check(bridge.owner.deltas().get("diamond").amount() == 2, "native offhand gain");
        bridge.owner.settings().setPopupDurationSec(7.25f); bridge.owner.settings().addBlacklist("diamond"); bridge.owner.settings().addIgnoreSlot("offhand");
        var reloaded = new TrackerBridge(); reloaded.load(bridge.save());
        check(reloaded.owner.durationTicks() == 145, "duration survives State transport");
        check(reloaded.owner.settings().itemBlacklist().equals(List.of("diamond")), "private blacklist persists");
        check(reloaded.owner.ignored(37), "private ignored slot persists");
        var baseline = inventory(1, 1, 1); for (int i = 0; i <= 20; i++) advance(reloaded.owner, baseline, false);
        advance(reloaded.owner, inventory(1, 5, 1), false);
        check(reloaded.owner.deltas().isEmpty(), "native offhand respects persisted slot 37 exclusion");
    }
    private static final class LiveObservation implements TntCountdownModule.TntEntity {
        final UUID uuid = UUID.randomUUID(); int remaining = 37, maximum = 80, writes;
        boolean removed;
        public TntCountdownModule.EntitySnapshot snapshot() { return new TntCountdownModule.EntitySnapshot(uuid, 42, 1, 2, 3, remaining, maximum, removed); }
        public void setMaximumFuse(int ticks) { maximum = ticks; }
        public void setFuse(int ticks) { writes++; remaining = ticks; }
    }
    private static void tnt() {
        var owner = new TntCountdownModule(new TntCountdownModule.Settings(), Locale.ROOT, () -> "observed-tnt"); owner.setEnabled(true);
        var entity = new LiveObservation(); var environment = new TntCountdownModule.Environment(NavigationModules.MODERN_CAPABILITIES, null, false, TntCountdownModule.SOLID_COLORS);
        TntBridge.observe(owner, entity, environment);
        check(entity.remaining == 37 && entity.maximum == 37, "late TNT observation never resets the fuse to 80");
        check(owner.defaultFuse() == 80, "temporary spawn baseline restored");
        check(owner.labels().get("observed-tnt").plainText().equals("1.85"), "late TNT label uses current fuse");
        entity.remaining = 36; owner.onTick(environment);
        check(entity.remaining == 36 && entity.writes == 1, "TNT tick never decrements or rewrites game state");
        entity.removed = true; owner.onTick(environment);
        check(owner.labels().isEmpty() && owner.trackedEntityCount() == 0, "TNT removal clears labels and references");
        var bridge = new TntBridge(); PortableSettings.change(bridge.settings(), "fuse.adjustFuseTime", "12"); bridge.changed();
        var reloaded = new TntBridge(); reloaded.load(bridge.save());
        check(reloaded.owner.settings().adjustFuseTime() == 12, "private fuse adjustment routes through native facade and persists");
    }
    private static void selections() {
        byte[] bytes = "p|0|1|2|3|1".getBytes(StandardCharsets.UTF_8);
        var buf = new RegistryByteBuf(Unpooled.buffer(), DynamicRegistryManager.EMPTY);
        try {
            CuiBridge.Payload.CODEC.encode(buf, new CuiBridge.Payload(bytes));
            check(Arrays.equals(CuiBridge.Payload.CODEC.decode(buf).bytes(), bytes), "WECUI codec preserves raw bytes without a string prefix");
            buf.clear(); buf.writeBytes(new byte[8193]); boolean rejected = false;
            try { CuiBridge.Payload.CODEC.decode(buf); } catch (IllegalArgumentException expected) { rejected = true; }
            check(rejected, "oversized WECUI packet rejected");
        } finally { buf.release(); }
        var bridge = new CuiBridge(); bridge.enabled(true); bridge.owner.receive("worldedit:cui", bytes);
        check(bridge.owner.selection().points.size() == 1 && bridge.owner.selection().points.get(0).x() == 1, "modern WECUI receive uses portable parser");
        bridge.localPoint(1, new net.minecraft.util.math.BlockPos(4, 5, 6));
        check(bridge.owner.selection().points.size() == 2, "local selection preview uses portable points");
        bridge.disconnected(); check(bridge.owner.selection().points.isEmpty(), "disconnect clears CUI selection");
    }
    private static Waypoint waypoint(String name) {
        var w = new Waypoint(name, new Waypoint.Vec3(-8.5, 72, 19), "mp:test", "mp:test", 123456);
        w.handledByServer = false; w.dimension = 0; w.renderConfig = new Waypoint.RenderConfig(); w.renderConfig.color.value = 0xff55aacc;
        return w;
    }
    private static void waypoints() throws Exception {
        Path directory = Files.createTempDirectory(Path.of(System.getenv("LOCALAPPDATA"), "Temp", "opencode"), "navigation-waypoints-");
        var bridge = new WaypointBridge(directory); bridge.identity = "mp:test";
        var w = waypoint("Home"); check(bridge.manager.add(w), "local waypoint added");
        Path file = directory.resolve("waypoints.json"); String before = Files.readString(file);
        check(before.contains("Home"), "native JDK waypoint file written");
        check(!bridge.manager.add(waypoint("Home")), "same-world duplicate blocked");
        var reloaded = new WaypointBridge(directory); var loaded = reloaded.manager.find("mp:test", "mp:test", "Home").orElseThrow();
        check(!loaded.handledByServer && loaded.location.x() == -8.5 && loaded.renderConfig.color.value == 0xff55aacc, "native waypoint file reload retains local ownership, coordinates and color");
        check(Files.readString(file).equals(before), "loading does not rewrite partially loaded files");
        reloaded.remove(loaded); check(new WaypointBridge(directory).manager.waypoints.isEmpty(), "delete persists");
        // Expected error is logged by production code; verify invalid user data is preserved.
        Files.writeString(file, "{broken"); var broken = new WaypointBridge(directory); broken.manager.add(waypoint("Recovery")); broken.disconnected();
        check(Files.readString(file).equals("{broken"), "invalid waypoint source is preserved for repair");
        Files.delete(file); Files.deleteIfExists(directory.resolve("waypoints.json.tmp")); Files.delete(directory);
    }
}
