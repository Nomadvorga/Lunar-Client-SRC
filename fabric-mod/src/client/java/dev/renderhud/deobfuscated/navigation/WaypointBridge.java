package dev.renderhud.deobfuscated.navigation;

import dev.lunarmodules.modules.waypoints.ColorOption;
import dev.lunarmodules.modules.waypoints.Projection;
import dev.lunarmodules.modules.waypoints.Waypoint;
import dev.lunarmodules.modules.waypoints.WaypointManager;
import dev.lunarmodules.modules.waypoints.Waypoints;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.Entity;
import org.joml.Vector4f;
import org.slf4j.LoggerFactory;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Clock;
import java.util.Map;
import java.util.Random;

final class WaypointBridge extends NavigationBridge {
    private final Path root;
    private boolean loading = true, invalidFile, dead;
    private Object world, player;
    String identity = "";
    final WaypointManager manager;
    final Waypoints owner;
    private boolean projected;

    WaypointBridge() { this(FabricLoader.getInstance().getConfigDir().resolve("renderhud-portable/navigation")); }
    WaypointBridge(Path root) {
        super("waypoints", Waypoints.ID);
        this.root = root;
        manager = new WaypointManager(new Services()); owner = new Waypoints(manager);
        try { manager.init(); } finally { loading = false; }
    }
    public Object settings() { return owner.settings; }
    public java.util.List<Action> actions() { return java.util.List.of(new Action("Add waypoint", () -> NavigationModules.openWaypoint(MinecraftClient.getInstance().currentScreen)),
            new Action("Manage waypoints", () -> NavigationModules.open(MinecraftClient.getInstance().currentScreen))); }
    public boolean enabled() { return owner.settings.enabled; }
    public void enabled(boolean value) { owner.settings.enabled = value; projected = false; }
    public String limitations() { return "Local saved waypoints, death waypoints, world beams/blocks and projected labels. World identity uses the local save path or connection address plus dimension; proxy subservers are not identifiable. Apollo/Skyblock/replay identity, external stores and chat component links are unavailable. Native waypoint editor is available through J or /navigation."; }
    public void changed() {
        owner.maximumDeaths(Math.max(1, Math.min(20, owner.settings.maxDeathWaypoints)));
        owner.settings.labelScale = Math.max(.1f, Math.min(2, owner.settings.labelScale));
        owner.settings.boxPadding = Math.max(1, Math.min(8, owner.settings.boxPadding));
        owner.settings.highlightWaypointBlockLineWidth = Math.max(1.5f, Math.min(7.5f, owner.settings.highlightWaypointBlockLineWidth));
    }
    public void tick(MinecraftClient client) {
        NavigationModules.input(client);
        if (client.world == null || client.player == null) { projected = false; return; }
        String current = NavigationIdentity.server(client);
        if (world != client.world || !identity.equals(current)) {
            world = client.world; identity = current; projected = false; dead = false;
            manager.worldChanged(identity, identity, true, NavigationIdentity.dimension(client.world), client.world.getRegistryKey().getValue().toString());
        }
        if (player != client.player) { player = client.player; dead = false; }
        var context = context(client);
        owner.tick(context);
        boolean nowDead = client.player.isDead();
        if (nowDead && !dead && enabled()) {
            owner.death(context, identity, "Death ", false, System::currentTimeMillis, new Random());
            // Portable death colors preserve the default alpha (zero). Local native waypoints
            // explicitly select opaque colors so new death markers remain usable.
            manager.waypoints.stream().filter(w -> w.deathWaypoint && w.world.equals(identity))
                    .forEach(w -> w.renderConfig.color.value |= 0xff000000);
            manager.saveFile();
        }
        dead = nowDead;
    }
    Waypoints.Context context(MinecraftClient client) {
        var camera = client.gameRenderer.getCamera().getPos();
        return new Waypoints.Context(false, client.world != null,
                client.world == null ? 0 : NavigationIdentity.dimension(client.world), identity,
                w -> w.isEmpty() || w.equals(identity), false, Waypoint.SkyBlock.NONE,
                entity(client.getCameraEntity()), entity(client.player), new Waypoint.Vec3(camera.x, camera.y, camera.z),
                client.world == null ? -64 : client.world.getBottomY(), false, false,
                new ColorOption.Context(client.getWindow().getScaledWidth(), client.getWindow().getScaledHeight(), System::nanoTime));
    }
    static Waypoints.Entity entity(Entity entity) {
        return entity == null ? null : new Waypoints.Entity(entity.getX(), entity.getY(), entity.getZ(),
                entity.getStandingEyeHeight(), entity.getYaw(), entity.getPitch(), entity.getBoundingBox().minY);
    }
    void world(WorldRenderContext nativeContext, NavigationWorldCanvas canvas) {
        var client = MinecraftClient.getInstance();
        if (!enabled() || client.world != world) { projected = false; return; }
        var pos = nativeContext.camera().getPos();
        var projection = new Projection(v -> {
            var result = nativeContext.positionMatrix().transform(new Vector4f(v.x(), v.y(), v.z(), v.w()));
            return new Projection.Vec4(result.x, result.y, result.z, result.w);
        }, v -> {
            var result = nativeContext.projectionMatrix().transform(new Vector4f(v.x(), v.y(), v.z(), v.w()));
            return new Projection.Vec4(result.x, result.y, result.z, result.w);
        }, pos.x, pos.y, pos.z, client.getWindow().getScaledWidth(), client.getWindow().getScaledHeight());
        canvas.evidence(id() + "-world");
        owner.world(context(client), projection, canvas);
        owner.blocks(context(client), canvas);
        projected = true;
    }
    public void render(MinecraftClient client, DrawContext context, RenderTickCounter counter) {
        if (!enabled() || !owner.visible || !projected || client.world != world) return;
        try (var canvas = new NavigationWorldCanvas(client, context)) { canvas.evidence(id()); owner.overlay(context(client), client.getWindow().getScaleFactor(), canvas); }
    }
    public void disconnected() { manager.saveFile(); world = null; player = null; identity = ""; projected = false; dead = false; }

    boolean add(String name, double x, double y, double z, int color) {
        var client = MinecraftClient.getInstance();
        if (client.world == null || name.isBlank() || !Double.isFinite(x) || !Double.isFinite(y) || !Double.isFinite(z)) return false;
        identity = NavigationIdentity.server(client);
        Waypoint value = new Waypoint(name.trim(), new Waypoint.Vec3(x, y, z), identity, identity, System.currentTimeMillis());
        value.dimension = NavigationIdentity.dimension(client.world);
        value.customDimensionKey = client.world.getRegistryKey().getValue().toString();
        value.handledByServer = false;
        value.renderConfig = new Waypoint.RenderConfig();
        value.renderConfig.color.value = color | 0xff000000;
        return manager.add(value);
    }
    void remove(Waypoint value) { if (manager.remove(value)) manager.saveFile(); }

    private final class Services implements WaypointManager.Services {
        private Path resolve(String relative) { return root.resolve(relative); }
        public String read(String path) throws Exception { return Files.readString(resolve(path), StandardCharsets.UTF_8); }
        public boolean exists(String path) { return Files.exists(resolve(path)); }
        public boolean create(String path) throws Exception { Files.createDirectories(root); return Files.exists(resolve(path)) || Files.createFile(resolve(path)) != null; }
        public void write(String path, String json) throws Exception {
            Files.createDirectories(root);
            Path file = resolve(path), temporary = file.resolveSibling(file.getFileName() + ".tmp");
            Files.writeString(temporary, json, StandardCharsets.UTF_8);
            Files.move(temporary, file, StandardCopyOption.REPLACE_EXISTING);
        }
        public boolean saveBlocked() { return loading || invalidFile; }
        public boolean worldMatches(String value) { return value.isEmpty() || value.equals(identity); }
        public void publish(String property, Object value) { /* Native screens read the live manager instead of a WebOSR transport. */ }
        public void failure(String operation, Exception failure) {
            if (operation.startsWith("load") && !operation.equals("load waypoint-patterns.json")) invalidFile = true;
            LoggerFactory.getLogger("renderhud-navigation").error(operation, failure);
        }
        public void openAddScreen(double x, double y, double z) {
            var client = MinecraftClient.getInstance();
            client.setScreen(new NavigationWaypointScreen(client.currentScreen, null, x, y, z));
        }
        public String relativeDate(String key, long days) { return key + " " + days; }
        public String dimensionName(String key) { return key; }
        public Clock clock() { return Clock.systemDefaultZone(); }
    }
}
