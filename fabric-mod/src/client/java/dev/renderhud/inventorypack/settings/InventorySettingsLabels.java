package dev.renderhud.inventorypack.settings;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.lunarmodules.modules.inventorymod.InventoryControls;
import dev.lunarmodules.modules.inventorymod.InventoryLifecycle;
import net.minecraft.client.MinecraftClient;

import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/** Reads the bundled translation data directly; no web runtime is initialized. */
public final class InventorySettingsLabels implements InventoryControls.Labels, InventoryLifecycle.Labels {
    private static final Map<String, JsonObject> BUNDLES = new HashMap<>();

    private static JsonObject bundle(String language) {
        return BUNDLES.computeIfAbsent(language, id -> {
            try (var input = InventorySettingsLabels.class.getResourceAsStream(
                    "/assets/renderhud/web/lang/" + id + ".json")) {
                if (input != null) return JsonParser.parseReader(new InputStreamReader(input,
                        StandardCharsets.UTF_8)).getAsJsonObject();
            } catch (java.io.IOException | RuntimeException ignored) {
                // A missing translation is displayed as its own key.
            }
            return new JsonObject();
        });
    }

    public static String translate(String path, String fallback) {
        // Fabric invokes client entrypoints before GameOptions is assigned in 1.21.4.
        var client = MinecraftClient.getInstance();
        String selected = client != null && client.options != null ? client.options.language : "en_us";
        String language = "ru_ru".equalsIgnoreCase(selected) ? "ru_RU" : "en_US";
        for (String id : new String[]{language, "en_US"}) {
            JsonElement entry = bundle(id);
            for (String part : path.split("\\.")) {
                if (entry == null || !entry.isJsonObject()) { entry = null; break; }
                entry = entry.getAsJsonObject().get(part);
            }
            if (entry != null && entry.isJsonPrimitive()) return entry.getAsString();
        }
        return fallback;
    }

    @Override public String setting(String key) {
        return translate("settings." + key, translate("settings." + key + ".name", key));
    }
    @Override public String component(String key) { return translate("gui.components." + key, key); }
    @Override public String feature(String id, String key) {
        return translate("features." + id + ".details." + key, key.equals("name") ? id.replace('_', ' ') : key);
    }
    @Override public String featureIcon(String id) { return "lunar:icons/features/" + id.toLowerCase(java.util.Locale.ROOT).replace('_', '-') + "-20x20.png"; }
}
