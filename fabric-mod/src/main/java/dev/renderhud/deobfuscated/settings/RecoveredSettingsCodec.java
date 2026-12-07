package dev.renderhud.deobfuscated.settings;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

/** Paths retain JSON object boundaries, including property names containing literal dots. */
public final class RecoveredSettingsCodec {
    private RecoveredSettingsCodec() { }

    public static String escape(String key) { return key.replace("%", "%25").replace(".", "%2E"); }
    public static String unescape(String key) { return key.replace("%2E", ".").replace("%25", "%"); }

    public static JsonElement get(JsonElement root, String path) {
        JsonElement current = root;
        for (String part : path.split("\\.")) {
            if (current == null || current.isJsonNull()) return null;
            current = current.isJsonArray() ? at(current.getAsJsonArray(), part)
                    : current.isJsonObject() ? current.getAsJsonObject().get(unescape(part)) : null;
        }
        return current;
    }

    private static JsonElement at(JsonArray array, String part) {
        int index = Integer.parseInt(part);
        return index >= 0 && index < array.size() ? array.get(index) : null;
    }

    public static void put(JsonObject root, String path, JsonElement value) {
        int separator = path.lastIndexOf('.');
        JsonElement owner = separator < 0 ? root : get(root, path.substring(0, separator));
        String key = path.substring(separator + 1);
        if (owner == null) throw new IllegalArgumentException("Setting is no longer available: " + path);
        if (owner.isJsonArray()) owner.getAsJsonArray().set(Integer.parseInt(key), value);
        else owner.getAsJsonObject().add(unescape(key), value);
    }

    /** Replace a child, not its siblings. Properties children are flattened literal-dot keys. */
    public static JsonObject resetScope(JsonObject current, JsonObject defaults, String scope) {
        return resetScope(current, defaults, scope, null);
    }

    /** Replace a scoped member using a recovered source fallback when sparse defaults omit it. */
    public static JsonObject resetScope(JsonObject current, JsonObject defaults, String scope, JsonElement sourceFallback) {
        JsonObject updated = current.deepCopy();
        boolean flattened = get(current, scope) == null && get(defaults, scope) == null
                && (current.keySet().stream().anyMatch(key -> key.startsWith(unescape(scope) + "."))
                || defaults.keySet().stream().anyMatch(key -> key.startsWith(unescape(scope) + ".")));
        if (flattened) {
            String prefix = unescape(scope) + ".";
            updated.keySet().removeIf(key -> key.startsWith(prefix));
            defaults.entrySet().stream().filter(entry -> entry.getKey().startsWith(prefix))
                    .forEach(entry -> updated.add(entry.getKey(), entry.getValue().deepCopy()));
        } else {
            JsonElement replacement = get(defaults, scope);
            if (replacement == null && scope.startsWith("CUSTOM_HELD_ITEMS.individualConfigs."))
                replacement = get(defaults, "CUSTOM_HELD_ITEMS.individualConfigs.global");
            if (replacement == null) replacement = sourceFallback;
            if (replacement == null) throw new IllegalArgumentException("No source defaults for child: " + scope);
            put(updated, scope, replacement.deepCopy());
        }
        return updated;
    }
}
