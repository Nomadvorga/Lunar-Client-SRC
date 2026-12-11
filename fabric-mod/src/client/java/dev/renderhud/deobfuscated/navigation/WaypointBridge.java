package dev.renderhud.deobfuscated.navigation;

import dev.lunarmodules.modules.waypoints.ColorOption;
import dev.lunarmodules.modules.waypoints.Projection;
import dev.lunarmodules.modules.waypoints.Waypoint;
import dev.lunarmodules.modules.waypoints.WaypointManager;
import dev.lunarmodules.modules.waypoints.WaypointImporters;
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
import java.nio.file.StandardOpenOption;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.time.Clock;
import java.util.Random;
import java.util.List;
import java.util.ArrayList;
import java.util.zip.ZipFile;

final class WaypointBridge extends NavigationBridge implements WaypointCatalogModel.Host {
    private final WaypointFileStore storage;
    private boolean loading = true, dead;
    private Object world, player;
    String identity = "";
    final WaypointManager manager;
    final Waypoints owner;
    private boolean projected;
    private String mutationWorld;

    WaypointBridge() { this(FabricLoader.getInstance().getConfigDir().resolve("renderhud-portable/navigation")); }
    WaypointBridge(Path root) {
        super("waypoints", Waypoints.ID);
        storage = new WaypointFileStore(root);
        manager = new WaypointManager(new Services()); owner = new Waypoints(manager);
        try {
            manager.loadFile();
            try { manager.loadPatterns(); }
            catch (RuntimeException failure) { new Services().failure("load waypoint-patterns.json", failure); }
        } finally { loading = false; }
    }
    public Waypoints.Settings settings() { return owner.settings; }
    public java.util.List<Action> actions() { return java.util.List.of(new Action("Add waypoint", () -> NavigationModules.openWaypoint(MinecraftClient.getInstance().currentScreen)),
            new Action("Manage waypoints", () -> dev.renderhud.client.LunarWaypointScreenOpener.open(MinecraftClient.getInstance().currentScreen, LunarWaypointPages.catalog()))); }
    public boolean enabled() { return owner.settings.enabled; }
    public void enabled(boolean value) { owner.settings.enabled = value; projected = false; }
    public String limitations() { return "Saved waypoints, death markers, beams, block highlights, labels and native CRUD/import/export pages. Connections use the local save path or server address with a separate dimension. Proxy subservers, Apollo/SkyBlock/replay identity and chat component links require their original integrations. The compressed Badlion importer remains unfinished in the recovered source."; }
    public void changed() {
        owner.maximumDeaths(Math.max(1, Math.min(20, owner.settings.maxDeathWaypoints)));
        owner.settings.labelScale = Math.max(.1f, Math.min(2, owner.settings.labelScale));
        owner.settings.boxPadding = Math.max(1, Math.min(8, owner.settings.boxPadding));
        owner.settings.highlightWaypointBlockLineWidth = Math.max(1.5f, Math.min(7.5f, owner.settings.highlightWaypointBlockLineWidth));
        owner.settings.iconScale = Math.max(.1f, Math.min(3, owner.settings.iconScale));
        if (!loading) {
            storage.beginSave(); manager.saveFile(); storage.checkSave();
        }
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
            var existing = java.util.Set.copyOf(manager.waypoints);
            owner.death(context, identity, "Death ", false, System::currentTimeMillis, new Random());
            // Portable death colors preserve the default alpha (zero). Local native waypoints
            // explicitly select opaque colors so new death markers remain usable.
            manager.waypoints.stream().filter(w -> !existing.contains(w) && w.deathWaypoint && w.world.equals(identity))
                    .forEach(w -> { w.renderConfig.color.value |= 0xff000000; w.customDimensionKey = client.world.getRegistryKey().getValue().toString(); });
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
        // Fabric 1.21.4 exposes GameRenderer's camera-rotation position matrix
        // separately from its projection matrix. Projection.project receives
        // absolute waypoint coordinates and makes them camera-relative once.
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
        return add(value);
    }
    void remove(Waypoint value) { if (manager.remove(value)) manager.saveFile(); }

    public WaypointManager manager() { return manager; }
    public String currentServer() {
        var client = MinecraftClient.getInstance();
        return client.world == null ? "" : NavigationIdentity.server(client);
    }
    public Waypoint playerLocation() {
        var client = MinecraftClient.getInstance();
        if (client.world == null || client.player == null) return null;
        String server = NavigationIdentity.server(client);
        Waypoint value = new Waypoint("Waypoint", new Waypoint.Vec3(client.player.getX(), client.player.getY(), client.player.getZ()), server, server, System.currentTimeMillis());
        value.dimension = NavigationIdentity.dimension(client.world);
        value.customDimensionKey = client.world.getRegistryKey().getValue().toString();
        value.handledByServer = false;
        value.renderConfig = new Waypoint.RenderConfig(); value.renderConfig.color.value = 0xff5ed9cb;
        value.renderConfig.showBeam = owner.settings.waypointBeams;
        value.renderConfig.highlightBlock = owner.settings.highlightWaypointBlock;
        value.renderConfig.showDistance = owner.settings.waypointShowDistance;
        return value;
    }
    public void requireWritable() {
        storage.requireWritable();
    }
    public boolean add(Waypoint value) {
        requireWritable(); WaypointCatalogModel.validate(value);
        if (WaypointCatalogModel.duplicate(manager.waypoints, value, null)) return false;
        WaypointCatalogModel.validateDimension(manager, value, null);
        // C_02902's world matcher is scoped to the edited/imported identity at the title screen.
        mutationWorld = value.world;
        try { return manager.add(value); }
        finally { mutationWorld = null; }
    }
    public void persistWaypoints() {
        requireWritable(); storage.beginSave(); manager.saveFile(); storage.checkSave();
        manager.publish(); projected = false;
    }
    public void waypointRenamed(Waypoint original, String server, String world, String name) {
        storage.waypointRenamed(original.server, original.world, original.name, server, world, name);
    }
    public void settingsChanged() {
        NavigationModules.waypointKeysChanged();
        dev.renderhud.deobfuscated.PortableModuleRegistry.instance().save(this);
    }
    public String clipboard() { return MinecraftClient.getInstance().keyboard.getClipboard(); }
    public void clipboard(String text) { MinecraftClient.getInstance().keyboard.setClipboard(text); }
    private Path userPath(String path) {
        Path value = Path.of(path.strip());
        return value.isAbsolute() ? value : FabricLoader.getInstance().getGameDir().resolve(value).normalize();
    }
    public String read(String path) {
        try { return Files.readString(userPath(path), StandardCharsets.UTF_8); }
        catch (IOException failure) { throw new UncheckedIOException("Cannot read " + path, failure); }
    }
    public void export(String path, String text) {
        if (path.isBlank()) throw new IllegalArgumentException("Enter an export file path");
        try {
            Path target = userPath(path); Files.createDirectories(target.toAbsolutePath().getParent());
            Files.writeString(target, text, StandardCharsets.UTF_8, StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE);
        } catch (IOException failure) { throw new UncheckedIOException("Cannot export to " + path + "; choose a new file name", failure); }
    }
    public List<Waypoint> external(WaypointImporters.Format format, String path, String context) {
        var diagnostics = new ArrayList<String>();
        var importer = new WaypointImporters(currentServer(), System::currentTimeMillis, new Random(),
                (message, failure) -> diagnostics.add(message + (failure == null ? "" : ": " + failure.getMessage())));
        try {
            List<Waypoint> result;
            if (!path.isBlank() && Files.isDirectory(userPath(path))) {
                String base = userPath(path).toString();
                result = importer.all(format, importer.discover(format, base.endsWith("/") || base.endsWith("\\") ? base : base + "/", new ImportFiles()));
            } else {
                if ((format == WaypointImporters.Format.JOURNEYMAP || format == WaypointImporters.Format.XAERO || format == WaypointImporters.Format.VOXELMAP) && context.isBlank())
                    throw new IllegalArgumentException("Enter the original source identity/name for this format");
                String data = path.isBlank() ? clipboard() : read(path);
                result = importer.decode(format, context, data);
            }
            if (!diagnostics.isEmpty()) throw new IllegalArgumentException(String.join("; ", diagnostics));
            return result;
        } catch (IOException failure) { throw new UncheckedIOException("Cannot decode waypoint import", failure); }
        catch (RuntimeException failure) { throw failure; }
        catch (Exception failure) { throw new IllegalStateException("Cannot discover waypoint imports", failure); }
    }

    private static final class ImportFiles implements WaypointImporters.Files {
        public List<WaypointImporters.Node> children(String path) {
            try (var files = Files.list(Path.of(path))) {
                return files.sorted().map(p -> new WaypointImporters.Node(p.toString(), p.getFileName().toString(), Files.isRegularFile(p), Files.isDirectory(p))).toList();
            } catch (IOException failure) { throw new UncheckedIOException(failure); }
        }
        public boolean file(String path) { return Files.isRegularFile(Path.of(path)); }
        public boolean directory(String path) { return Files.isDirectory(Path.of(path)); }
        public String text(String path) throws IOException { return Files.readString(Path.of(path), StandardCharsets.UTF_8); }
        public boolean validZip(String path) { try (var zip = new ZipFile(path)) { return true; } catch (IOException ignored) { return false; } }
        public String zipText(String path, String entry) throws IOException {
            try (var zip = new ZipFile(path)) {
                var item = zip.getEntry(entry); if (item == null) return null;
                try (var input = zip.getInputStream(item)) { return new String(input.readAllBytes(), StandardCharsets.UTF_8); }
            }
        }
    }

    private final class Services implements WaypointManager.Services {
        public String read(String path) throws Exception {
            return storage.read(path);
        }
        public boolean exists(String path) { return storage.exists(path); }
        public boolean create(String path) throws Exception { return storage.create(path); }
        public void write(String path, String json) throws Exception {
            storage.write(path, json);
        }
        public boolean saveBlocked() { return loading || storage.blocked(); }
        public boolean worldMatches(String value) { return value.isEmpty() || value.equals(mutationWorld == null ? identity : mutationWorld); }
        public void publish(String property, Object value) { /* Native screens read the live manager instead of a WebOSR transport. */ }
        public void failure(String operation, Exception failure) {
            storage.failure(operation, failure);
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
