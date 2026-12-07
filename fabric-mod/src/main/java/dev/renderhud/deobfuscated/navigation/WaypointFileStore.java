package dev.renderhud.deobfuscated.navigation;

import dev.lunarmodules.modules.waypoints.Json;
import dev.lunarmodules.modules.waypoints.WaypointManager;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Map;

/** Native storage boundary. An invalid load latches write protection for the original waypoint file. */
public final class WaypointFileStore {
    private final Path root;
    private boolean blocked;
    private RuntimeException saveFailure;

    public WaypointFileStore(Path root) { this.root = root; }
    public boolean blocked() { return blocked; }
    public void requireWritable() {
        if (blocked) throw new IllegalStateException("The saved waypoint file could not be loaded. Its original contents are preserved; repair it before saving.");
    }
    public boolean exists(String path) { return Files.exists(root.resolve(path)); }
    public boolean create(String path) throws IOException { requireWritable(); Files.createDirectories(root); return true; }
    public String read(String path) throws IOException {
        try {
            String data = Files.readString(root.resolve(path), StandardCharsets.UTF_8);
            if (path.equals("waypoints.json")) validateDocument(data);
            return data;
        } catch (IOException | RuntimeException failure) {
            if (path.equals("waypoints.json")) blocked = true;
            throw failure;
        }
    }
    private static void validateDocument(String data) {
        Map<String, Object> document = Json.object(Json.parse(data));
        if (document.containsKey("version")) {
            int version = new java.math.BigDecimal(document.get("version").toString()).intValueExact();
            if (version > WaypointManager.VERSION || version < 0) throw new IllegalArgumentException("Unsupported waypoint file version");
            if (!document.containsKey("waypoints")) throw new IllegalArgumentException("Missing waypoint data");
        }
        if (document.containsKey("waypoints")) {
            for (var server : Json.object(document.get("waypoints")).entrySet()) {
                String serverKey = server.getKey();
                if (!serverKey.isEmpty() && serverKey.chars().anyMatch(Character::isISOControl)) throw new IllegalArgumentException("Invalid connection key");
                for (var world : Json.object(server.getValue()).entrySet()) {
                    String worldKey = world.getKey();
                    if (worldKey.chars().anyMatch(Character::isISOControl)) throw new IllegalArgumentException("Invalid world key");
                    for (var item : Json.object(world.getValue()).entrySet()) {
                        if (item.getKey().isBlank() || item.getKey().chars().anyMatch(Character::isISOControl)) throw new IllegalArgumentException("Invalid waypoint name");
                        var waypoint = Json.object(item.getValue()); var location = Json.object(waypoint.get("location"));
                        for (String coordinate : java.util.List.of("x", "y", "z"))
                            if (!Double.isFinite(Json.number(location.get(coordinate)))) throw new IllegalArgumentException("Nonfinite waypoint coordinate");
                        if (waypoint.get("dimensionKey") != null) {
                            String key = Json.text(waypoint.get("dimensionKey"));
                            if (!key.matches("[a-z0-9_.-]+:[a-z0-9_./-]+")) throw new IllegalArgumentException("Invalid waypoint dimension key");
                        }
                    }
                }
            }
        }
    }
    public void write(String path, String json) throws IOException {
        requireWritable(); Files.createDirectories(root);
        Path file = root.resolve(path), staging = file.resolveSibling(file.getFileName() + ".tmp");
        Files.writeString(staging, json, StandardCharsets.UTF_8);
        try { Files.move(staging, file, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE); }
        catch (AtomicMoveNotSupportedException unsupported) { Files.move(staging, file, StandardCopyOption.REPLACE_EXISTING); }
    }
    public void failure(String operation, Exception failure) {
        if (operation.startsWith("load") && !operation.equals("load waypoint-patterns.json") || operation.startsWith("waypoint migration")) blocked = true;
        if (operation.startsWith("save")) saveFailure = new IllegalStateException(operation + ": " + failure.getMessage(), failure);
    }
    public void beginSave() { saveFailure = null; }
    public void checkSave() { if (saveFailure != null) throw saveFailure; }
}
