package dev.renderhud.deobfuscated.evidence;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.HashSet;
import java.util.Set;

/** Keeps the full catalog visible while requiring only the accepted source-import membership. */
final class CatalogCoverage {
    private CatalogCoverage() { }

    static JsonObject inspect(ModuleEvidence.Plan plan) throws Exception {
        JsonObject coverage = new JsonObject();
        String configured = System.getProperty("renderhud.evidence.catalog");
        String membershipPath = System.getProperty("renderhud.evidence.membership");
        if (configured == null || configured.isBlank() || membershipPath == null || membershipPath.isBlank()) {
            coverage.addProperty("loaded", false);
            plan.blocked("all-modules", "source-import coverage", "Set renderhud.evidence.catalog and renderhud.evidence.membership to the frozen source catalog and tools/inventory-pack/MODULE-MEMBERSHIP.json");
            return coverage;
        }
        Path file = Path.of(configured).toAbsolutePath().normalize();
        byte[] bytes = Files.readAllBytes(file);
        JsonObject catalog = JsonParser.parseString(new String(bytes, java.nio.charset.StandardCharsets.UTF_8)).getAsJsonObject();
        Path membershipFile = Path.of(membershipPath).toAbsolutePath().normalize();
        byte[] membershipBytes = Files.readAllBytes(membershipFile);
        JsonObject membership = JsonParser.parseString(new String(membershipBytes, java.nio.charset.StandardCharsets.UTF_8)).getAsJsonObject();
        var imported = new LinkedHashMap<String, JsonObject>();
        for (var element : membership.getAsJsonArray("modules")) {
            var module = element.getAsJsonObject();
            String id = module.get("moduleId").getAsString();
            if (!module.get("sourceImported").getAsBoolean() || imported.putIfAbsent(id, module) != null)
                throw new IllegalArgumentException("Invalid or duplicate source-import member: " + id);
        }
        if (imported.size() != membership.get("moduleCount").getAsInt() || imported.isEmpty())
            throw new IllegalArgumentException("Source-import membership count does not match its rows");
        var exclusions = membership.getAsJsonObject("excluded");
        for (String id : exclusions.keySet()) if (imported.containsKey(id))
            throw new IllegalArgumentException("Source-import member is also excluded: " + id);
        coverage.addProperty("loaded", true);
        coverage.addProperty("path", file.toString());
        coverage.addProperty("sha256", HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes)));
        coverage.addProperty("membershipPath", membershipFile.toString());
        coverage.addProperty("membershipSha256", HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(membershipBytes)));
        coverage.addProperty("requiredModules", imported.size());
        coverage.addProperty("countingRule", membership.get("countingRule").getAsString());
        coverage.addProperty("limit", "Planned scene coverage is distinct from passed assertions, source acceptance, and original-runtime equivalence");
        JsonArray modules = new JsonArray();
        Set<String> seen = new HashSet<>(), requiredBrowserIds = new HashSet<>();
        int excludedCount = 0;
        for (var element : catalog.getAsJsonArray("modules")) {
            JsonObject module = element.getAsJsonObject();
            String id = module.get("moduleId").getAsString();
            if (!seen.add(id)) throw new IllegalArgumentException("Duplicate source catalog module: " + id);
            String browserId = id.equals("armorstatus") ? "armor-status" : module.has("fabricBrowserId") && !module.get("fabricBrowserId").isJsonNull()
                    ? module.get("fabricBrowserId").getAsString() : id;
            boolean required = imported.containsKey(id);
            if (required) requiredBrowserIds.add(browserId);
            String status = module.getAsJsonObject("portable").get("status").getAsString();
            var scenes = plan.scenesFor(browserId);
            JsonObject row = new JsonObject();
            row.addProperty("module", id); row.addProperty("fabricBrowserId", browserId);
            row.addProperty("required", required);
            row.addProperty("sourceImported", required);
            if (!required) {
                excludedCount++;
                row.addProperty("exclusionReason", exclusions.has(id) ? exclusions.get(id).getAsString() : "Outside the accepted source-import membership");
            }
            row.addProperty("portableStatus", status); row.add("plannedScenes", new Gson().toJsonTree(scenes));
            row.addProperty("hasPlannedScene", !scenes.isEmpty()); modules.add(row);
            if (required && scenes.isEmpty()) plan.blocked(id, "native behavior and screenshots",
                    "Current source status: " + status + "; no runtime contributor registered a real scene for " + browserId
                            + ". Source presence is not in-game functionality.");
        }
        for (String id : imported.keySet()) if (!seen.contains(id))
            plan.blocked(id, "source-catalog membership", "Accepted source-import member is absent from the attached catalog");
        plan.coverageModules = Set.copyOf(requiredBrowserIds);
        coverage.add("modules", modules);
        coverage.addProperty("catalogModules", modules.size());
        coverage.addProperty("excludedModules", excludedCount);
        return coverage;
    }
}
