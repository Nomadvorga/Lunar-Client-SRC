package dev.renderhud.deobfuscated.navigation;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import dev.lunarmodules.core.HudColor;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudPlacement;
import dev.lunarmodules.modules.minimap.*;
import dev.renderhud.deobfuscated.evidence.ModuleEvidence;
import dev.renderhud.deobfuscated.editor.PortableHudEditor;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.passive.PassiveEntity;
import org.slf4j.LoggerFactory;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

final class MinimapBridge extends NavigationBridge {
    private final ArrayDeque<Runnable> work = new ArrayDeque<>();
    private final java.util.Set<Long> changed = new java.util.LinkedHashSet<>();
    private final NativeMapTarget targets = new NativeMapTarget();
    private NativeMapWorld world;
    private String identity = "";
    private boolean desired;
    private int cursor;
    private long submittedWork, completedWork;
    private final Gson gson = new Gson();
    final Minimap owner;
    final MapEngine engine;
    MinimapBridge() {
        super("minimap", Minimap.ID);
        engine = new MapEngine(new NativeMapTextures(), task -> { work.addLast(task); submittedWork++; }, () -> world,
                () -> MinecraftClient.getInstance().isPaused(), () -> NavigationModules.MODERN_CAPABILITIES,
                (maximum, expiry, unit) -> {
                    Cache<Long, MapSampler.Tile> cache = CacheBuilder.newBuilder().maximumSize(maximum).expireAfterAccess(expiry, unit).build();
                    return new MapEngine.TileCache() {
                        public MapSampler.Tile getIfPresent(long key) { return cache.getIfPresent(key); }
                        public void put(long key, MapSampler.Tile tile) { cache.put(key, tile); }
                        public void invalidateAll() { cache.invalidateAll(); }
                        public long size() { return cache.size(); }
                    };
                }, failure -> LoggerFactory.getLogger("renderhud-navigation").error("Minimap compute/storage", failure));
        owner = new Minimap(engine, new MapMask(targets), MinimapBridge::translate,
                failure -> LoggerFactory.getLogger("renderhud-navigation").error("Minimap", failure));
        owner.hud().x = -8; owner.hud().y = 8;
    }
    static String translate(String key, Object... args) {
        return switch (key) {
            case "worldTime" -> "Day " + args[0] + " " + args[1];
            case "waypointTooltip" -> String.valueOf(args[0]);
            case "mapCenter" -> "Map center";
            case "addWaypoint" -> "Add waypoint";
            default -> key;
        };
    }
    public Object settings() { return Map.of("options", owner.settings(), "hud", owner.hud()); }
    public List<Action> actions() { return List.of(new Action("Open full map", () -> NavigationModules.openMap(MinecraftClient.getInstance().currentScreen)),
            new Action("Open navigation", () -> NavigationModules.open(MinecraftClient.getInstance().currentScreen))); }
    public boolean enabled() { return desired; }
    public void enabled(boolean value) { desired = value; }
    public JsonObject save() {
        var result = gson.toJsonTree(owner.save()).getAsJsonObject(); result.addProperty("enabled", desired); return result;
    }
    public void load(JsonObject values) {
        var data = gson.<Map<String, Object>>fromJson(values, new TypeToken<Map<String, Object>>() {}.getType());
        desired = Boolean.TRUE.equals(data.put("enabled", false)); owner.load(data); changed();
    }
    public String limitations() { return "Loaded-client-chunk terrain, portable height/fluid shading, Guava cache, per-connection/dimension region storage, square/circle HUD and pan/zoom full map with local waypoints. Sampling runs in a queued client-thread worker; full refresh jobs may cost frame time. Fabric chunk events and the navigation block-write mixin supply changes, with round-robin refresh as fallback. Proxy subserver identity, server permission negotiation, original fonts/pipelines and pixel parity are unproved. Entity overlay follows the portable multiplayer gate."; }
    public void changed() {
        var settings = owner.settings();
        settings.setMapWidth(settings.mapWidth); settings.setMapHeight(settings.mapHeight); settings.setMapZoom(settings.mapZoom);
        settings.setBorderThickness(settings.borderThickness); settings.setPlayerMarkerSize(settings.playerMarkerSize);
        settings.setEntityMarkerSize(settings.entityMarkerSize); settings.setEntityMarkerOpacity(settings.entityMarkerOpacity);
        owner.hud().scale = Math.max(.25f, Math.min(4, owner.hud().scale));
    }
    public void tick(MinecraftClient client) {
        String nextIdentity = client.world == null ? "" : NavigationIdentity.server(client);
        if ((world == null ? null : world.nativeWorld) != client.world || !nextIdentity.equals(identity)) {
            closeWorld(); identity = nextIdentity;
            world = client.world == null ? null : new NativeMapWorld(client.world);
        }
        if (world == null || client.player == null) return;
        if (owner.enabled() != desired) {
            if (!desired) closeStorage();
            work.clear(); changed.clear(); owner.setEnabled(desired);
            if (desired) openStorage(client);
        }
        if (!desired) return;
        if (!engine.storageOpen()) openStorage(client);
        owner.tickTime(client.world.getTimeOfDay());
        // Source compute reads chunks. Run it on the client thread to keep Minecraft
        // observations coherent; one full batch and bounded neighbor jobs per tick.
        int budget = Math.min(4, work.size());
        for (int i = 0; i < budget; i++) { work.removeFirst().run(); completedWork++; }
        var dirty = changed.iterator();
        for (int n = 0; n < 4 && dirty.hasNext() && work.size() < 8; n++) {
            long key = dirty.next(); dirty.remove();
            owner.blockChanged(world, MapSampler.unpackX(key) << 4, 0, MapSampler.unpackZ(key) << 4);
        }
        List<Long> visible = engine.visibleChunks();
        if (!visible.isEmpty() && work.size() < 8) {
            long key = visible.get(Math.floorMod(cursor++, visible.size()));
            engine.changed(world.chunk(MapSampler.unpackX(key), MapSampler.unpackZ(key)));
        }
        owner.renderTick();
    }
    private void openStorage(MinecraftClient client) {
        var directory = FabricLoader.getInstance().getConfigDir().resolve("renderhud-portable/navigation/maps")
                .resolve(NavigationIdentity.directory(identity)).resolve(NavigationIdentity.directory(world.nativeWorld.getRegistryKey().getValue().toString()));
        owner.profileOpened(new RegionCodec.FileStorage(directory.toFile()));
        int beforeReset = engine.visibleChunks().size();
        owner.dimensionChanged(world);
        int afterReset = engine.visibleChunks().size();
        // Source reset clears visible chunks but retains center/radius. A stationary view
        // cannot repopulate them via move(false), and an unchanged radius cannot resize.
        // Replace obsolete pre-reset jobs with one forced native-view initialization.
        work.clear();
        var view = client.getCameraEntity() == null ? client.player : client.getCameraEntity();
        engine.move(MapEngine.floor(view.getX()), MapEngine.floor(view.getZ()), true);
        if (ModuleEvidence.enabled()) System.out.println("MODULE_EVIDENCE_MAP_INGEST stage=profile-open visibleBeforeReset=" + beforeReset
                + " visibleAfterReset=" + afterReset + " " + ingestionDiagnostics(client));
    }
    String ingestionDiagnostics(MinecraftClient client) {
        var visible = engine.visibleChunks(); var stats = engine.stats();
        var playerChunk = client.player == null ? null : client.player.getChunkPos();
        boolean playerVisible = playerChunk != null && visible.contains(MapSampler.pack(playerChunk.x, playerChunk.z));
        boolean nativeLoaded = world != null && playerChunk != null && world.chunk(playerChunk.x, playerChunk.z).loaded();
        String gate = world == null ? "no-native-world" : client.player == null ? "no-local-player"
                : !desired ? "disabled" : !owner.enabled() ? "owner-disabled" : !engine.storageOpen() ? "no-storage"
                : visible.isEmpty() ? "empty-visible-set" : !playerVisible ? "player-outside-visible-set"
                : !nativeLoaded ? "native-player-chunk-unloaded" : stats.cachedTiles() == 0 ? "cache-empty"
                : client.isPaused() ? "paused-flush" : !stats.allocated() ? "texture-unallocated" : "none";
        return "firstPendingGate=" + gate + " visibleChunks=" + visible.size() + " playerVisible=" + playerVisible
                + " nativePlayerChunkLoaded=" + nativeLoaded + " workerQueued=" + work.size()
                + " workerSubmitted=" + submittedWork + " workerCompleted=" + completedWork + " changedChunks=" + changed.size()
                + " paused=" + client.isPaused() + " ownerEnabled=" + owner.enabled() + " storageOpen=" + engine.storageOpen();
    }
    private void closeStorage() { if (owner.enabled() && engine.storageOpen()) owner.profileClosed(); }
    private void closeWorld() {
        closeStorage(); work.clear(); changed.clear();
        if (owner.enabled()) owner.setEnabled(false);
        owner.mask().close();
        world = null; cursor = 0;
    }
    public void disconnected() { closeWorld(); identity = ""; }
    void chunkChanged(net.minecraft.client.world.ClientWorld nativeWorld, int x, int z) {
        if (owner.enabled() && world != null && world.nativeWorld == nativeWorld) changed.add(MapSampler.pack(x, z));
    }
    void chunkUnloaded(net.minecraft.client.world.ClientWorld nativeWorld, int x, int z) {
        if (owner.enabled() && world != null && world.nativeWorld == nativeWorld) {
            changed.remove(MapSampler.pack(x, z)); owner.chunkUnloaded(world.chunk(x, z));
        }
    }

    Minimap.Frame frame(MinecraftClient client, float partial) {
        Minimap.Frame frame = new Minimap.Frame();
        var view = client.getCameraEntity(); var player = client.player;
        frame.view = view == null ? null : new MapEngine.ViewEntity(view.prevX, view.prevZ, view.getX(), view.getY(), view.getZ(), view.getYaw());
        frame.player = player == null ? null : new MapEngine.ViewEntity(player.prevX, player.prevZ, player.getX(), player.getY(), player.getZ(), player.getYaw());
        frame.playerSkin = player == null ? null : player.getSkinTextures().texture().toString();
        frame.renderDistance = client.options.getViewDistance().getValue(); frame.partialTicks = partial;
        frame.mcVersion = NavigationModules.MODERN_CAPABILITIES;
        frame.serverDataPresent = client.getCurrentServerEntry() != null;
        if (client.world != null && player != null) {
            var biome = client.world.getBiome(player.getBlockPos());
            String name = biome.getKey().map(key -> net.minecraft.text.Text.translatable("biome." + key.getValue().getNamespace() + "." + key.getValue().getPath()).getString()).orElse("Unknown biome");
            frame.biome = new Minimap.Biome(name, biome.value().getSkyColor() | 0xff000000);
            List<MapMarkers.Entity> entities = new ArrayList<>();
            for (var entity : client.world.getEntities()) if (entity instanceof LivingEntity living) {
                String type = net.minecraft.registry.Registries.ENTITY_TYPE.getId(entity.getType()).getPath();
                String skin = entity instanceof net.minecraft.client.network.AbstractClientPlayerEntity p ? p.getSkinTextures().texture().toString() : null;
                int[] colors = NativeMapAssets.colors(entity.getType());
                if (skin == null && client.getResourceManager().getResource(net.minecraft.util.Identifier.of("lunar:mobs/" + type + ".png")).isEmpty()) type = null;
                entities.add(new MapMarkers.Entity(entity.getX(), entity.getY(), entity.getZ(), entity.getYaw(), entity == player,
                        entity.isInvisibleTo(player), entity.isRemoved(), entity.age, true, false, skin != null,
                        type, skin, colors[0], colors[1], (x, y, z) -> entity.squaredDistanceTo(x, y, z)));
            }
            frame.entities = entities;
            var waypointContext = NavigationModules.waypoints.context(client);
            frame.waypoints = NavigationModules.waypoints.manager.waypoints.stream().map(w -> new MapMarkers.Waypoint(w.name, w.label(),
                    w.location.x(), w.location.y(), w.location.z(), w.visible,
                    NavigationModules.waypoints.owner.shouldRender(w, waypointContext), w.effectiveConfig().color.at(0, waypointContext.colors()),
                    HudColor.constant(w.effectiveConfig().color.at(0, waypointContext.colors())), w.server, w.world)).toList();
            frame.waypointsEnabled = NavigationModules.waypoints.enabled() && NavigationModules.waypoints.owner.visible;
            var markers = NavigationModules.markers.owner;
            frame.markers = markers.markers().stream().map(m -> new MapMarkers.Marker(m.pos.x(), m.pos.z(), MapMarkers.Flag.valueOf(m.description.flag().name()),
                    0, false, false, 1, 1, markers.settings.markerColor, markers.settings.dangerMarkerColor, markers.settings.infoMarkerColor,
                    markers.settings.interestMarkerColor, List.of(m.ownerName))).toList();
            frame.markersEnabled = markers.settings.enabled;
        }
        return frame;
    }
    MapMask.Resolution resolution(MinecraftClient client) {
        var window = client.getWindow();
        return new MapMask.Resolution(window.getFramebufferWidth(), window.getFramebufferHeight(),
                window.getFramebufferWidth() / window.getScaleFactor(), window.getFramebufferHeight() / window.getScaleFactor(), 1);
    }
    public void render(MinecraftClient client, DrawContext context, RenderTickCounter counter) {
        if (!desired || !owner.enabled() || world == null || client.player == null || client.currentScreen instanceof NavigationMapScreen) return;
        try (var canvas = new NavigationMapCanvas(context)) {
            owner.render(canvas, context.getScaledWindowWidth(), context.getScaledWindowHeight(), false,
                    frame(client, counter.getTickDelta(false)), resolution(client));
        }
    }
    @Override public PortableHudEditor hudEditor() {
        var hud = owner.hud();
        var binding = PortableHudEditor.binding(
                () -> new PortableHudEditor.State(hud.anchor, hud.x, hud.y, hud.scale, desired),
                (anchor, x, y) -> { hud.anchor = anchor; hud.x = x; hud.y = y; },
                value -> hud.scale = value, this::enabled);
        return (client, context, counter) -> {
            if (!desired || !owner.enabled() || world == null || client.player == null) return java.util.List.of();
            try (var canvas = new NavigationMapCanvas(context)) {
                HudPlacement placement = owner.render(canvas, context.getScaledWindowWidth(), context.getScaledWindowHeight(), true,
                        frame(client, counter.getTickDelta(false)), resolution(client));
                return PortableHudEditor.painted("hud", placement, binding);
            }
        };
    }
}
