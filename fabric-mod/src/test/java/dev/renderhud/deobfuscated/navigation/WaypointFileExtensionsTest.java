package dev.renderhud.deobfuscated.navigation;

import dev.lunarmodules.modules.waypoints.Json;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class WaypointFileExtensionsTest {
    @TempDir Path directory;
    @Test void editsRenameAndRemovalPreserveOnlySurvivingEntriesUnknownFields() throws Exception {
        Map<String, Object> waypoint = Json.map("location", Json.map("x", 1, "y", 70, "z", 3, "proxyExtra", "location-extension"),
                "renderConfig", Json.map("showText", true, "icon", "PI_MAP_PIN_SOLID", "unknownRender", "kept",
                        "color", Json.map("value", -1, "unknownColor", 99)), "dimension", 0,
                "skyBlockLocation", "future-unrecognized-island", "isSkyBlockWaypoint", true,
                "futureApolloIdentity", Json.map("server", "opaque-proxy-id"), "groupId", "removed-group");
        var document = Json.map("version", 26, "futureRoot", "retained", "groups", Json.map(),
                "waypoints", Json.map("server", Json.map("world", Json.map("Old", waypoint, "Deleted", waypoint))));
        Files.writeString(directory.resolve("waypoints.json"), Json.write(document));
        var store = new WaypointFileStore(directory); store.read("waypoints.json");
        store.waypointRenamed("server", "world", "Old", "server", "world", "New");
        var updated = Json.map("location", Json.map("x", 8, "y", 80, "z", 3), "renderConfig", Json.map("showText", false),
                "dimension", 0, "skyBlockLocation", "None", "isSkyBlockWaypoint", false);
        store.write("waypoints.json", Json.write(Json.map("version", 26, "groups", Json.map(),
                "waypoints", Json.map("server", Json.map("world", Json.map("New", updated))))));
        var saved = Json.object(Json.parse(Files.readString(directory.resolve("waypoints.json"))));
        assertEquals("retained", saved.get("futureRoot"));
        var names = Json.object(Json.object(Json.object(saved.get("waypoints")).get("server")).get("world"));
        assertEquals(java.util.Set.of("New"), names.keySet());
        var result = Json.object(names.get("New"));
        assertFalse(result.containsKey("groupId"));
        assertEquals("opaque-proxy-id", Json.object(result.get("futureApolloIdentity")).get("server"));
        assertEquals("future-unrecognized-island", result.get("skyBlockLocation"));
        assertEquals("location-extension", Json.object(result.get("location")).get("proxyExtra"));
        var render = Json.object(result.get("renderConfig"));
        assertEquals(false, render.get("showText")); assertEquals("kept", render.get("unknownRender"));
        assertEquals(99d, Json.number(Json.object(render.get("color")).get("unknownColor")));
        assertFalse(Json.object(render.get("color")).containsKey("value"));
    }
}
