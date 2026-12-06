package dev.renderhud.deobfuscated.evidence;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.renderhud.deobfuscated.settings.DeobfuscatedSettingsCatalog;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Evidence-only inventory of actual owners; a settings catalog row cannot stand in for a bridge. */
public final class RuntimeModuleCoverage {
    private static final Map<String, String> CHILDREN = Map.ofEntries(
            Map.entry("slot-locking", "inventory-mod"), Map.entry("slot-binding", "inventory-mod"),
            Map.entry("inventory-hud", "inventory-mod"), Map.entry("inventory-search", "inventory-mod"),
            Map.entry("pvp-info-melee", "pvp-info"), Map.entry("pvp-info-health", "pvp-info"),
            Map.entry("pvp-info-projectile", "pvp-info"), Map.entry("hypixel-tps", "hypixel-mod"),
            Map.entry("hypixel-bedwars-stats", "hypixel-bedwars"), Map.entry("hypixel-bedwars-height-limit", "hypixel-bedwars"),
            Map.entry("hypixel-bedwars-resources", "hypixel-bedwars"), Map.entry("hypixel-bedwars-upgrades", "hypixel-bedwars"),
            Map.entry("hypixel-bedwars-team", "hypixel-bedwars"), Map.entry("hypixel-bedwars-timers", "hypixel-bedwars"));
    private RuntimeModuleCoverage() { }

    public static void install() {
        if (!ModuleEvidence.enabled()) return;
        ModuleEvidence.register(plan -> plan.scene("002-runtime-module-owners", List.of(), "live-native-registry",
                "Accepted import IDs must each have one native owner; source metadata is excluded from the count",
                () -> { }, () -> true, () -> verify(plan)));
    }

    private static void verify(ModuleEvidence.Plan plan) throws Exception {
        JsonObject membership = JsonParser.parseString(Files.readString(Path.of(
                System.getProperty("renderhud.evidence.membership")))).getAsJsonObject();
        Set<String> required = new LinkedHashSet<>();
        for (var member : membership.getAsJsonArray("modules")) {
            String id = member.getAsJsonObject().get("moduleId").getAsString();
            required.add(id.equals("armorstatus") ? "armor-status" : id);
        }
        Set<String> owned = new LinkedHashSet<>();
        JsonArray rows = new JsonArray();
        Set<String> duplicate = new LinkedHashSet<>();
        for (var bridge : PortableModuleRegistry.instance().entries()) {
            if (!owned.add(bridge.id())) duplicate.add(bridge.id());
            JsonObject row = new JsonObject();
            row.addProperty("id", bridge.id());
            row.addProperty("owner", bridge.getClass().getName());
            row.addProperty("sourceId", bridge.sourceId());
            row.addProperty("boundary", bridge.limitations());
            row.addProperty("actions", bridge.actions().size());
            rows.add(row);
        }
        for (var nativeModule : DeobfuscatedSettingsCatalog.nativeModules()) {
            if (!owned.add(nativeModule.id())) duplicate.add(nativeModule.id());
            JsonObject row = new JsonObject();
            row.addProperty("id", nativeModule.id());
            row.addProperty("owner", "InventoryPackRuntime");
            rows.add(row);
        }
        Set<String> missing = new LinkedHashSet<>(required);
        missing.removeAll(owned);
        Set<String> unexpected = new LinkedHashSet<>(owned);
        unexpected.removeAll(required);
        unexpected.removeIf(id -> CHILDREN.containsKey(id) && required.contains(CHILDREN.get(id)));
        JsonObject receipt = new JsonObject();
        receipt.addProperty("required", required.size());
        receipt.addProperty("nativeOwners", owned.size());
        receipt.addProperty("importedOwners", required.size() - missing.size());
        receipt.add("additionalChildParents", new com.google.gson.Gson().toJsonTree(CHILDREN));
        receipt.add("owners", rows);
        var gson = new GsonBuilder().setPrettyPrinting().create();
        receipt.add("missing", gson.toJsonTree(missing));
        receipt.add("unexpected", gson.toJsonTree(unexpected));
        receipt.add("duplicate", gson.toJsonTree(duplicate));
        receipt.addProperty("limit", "Owner registration is distinct from executed behavior and original-runtime equivalence");
        Files.writeString(Path.of(System.getProperty("renderhud.evidence.output")).resolve("runtime-owners.json"),
                gson.toJson(receipt) + "\n");
        plan.assertThat("runtime-accepted-import-count", required.size() == 85,
                "The frozen import membership contains 85 IDs after the armor-status alias");
        plan.assertThat("runtime-each-import-has-owner", missing.isEmpty(), "Missing native owners: " + missing);
        plan.assertThat("runtime-no-duplicate-owners", duplicate.isEmpty(), "Duplicate native owners: " + duplicate);
        plan.assertThat("runtime-no-out-of-scope-owners", unexpected.isEmpty(), "Unexpected native owners: " + unexpected);
    }
}
