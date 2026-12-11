package dev.renderhud.deobfuscated.hud;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import dev.lunarmodules.core.HudSettings;
import dev.lunarmodules.core.TextAlignment;
import dev.lunarmodules.modules.stopwatch.StopwatchModule;

import java.util.Map;

/** Preserve the shared painter's alignment alongside the original stopwatch codec. */
public final class StopwatchSettingsCodec {
    private static final Gson GSON = new Gson();
    private StopwatchSettingsCodec() {}

    public static JsonObject save(StopwatchModule module) {
        JsonObject result = GSON.toJsonTree(module.save()).getAsJsonObject();
        module.timers().forEach((id, timer) -> saveAlignment(result, id, timer.settings().hud, timer.persistent()));
        module.stopwatches().forEach((id, stopwatch) -> saveAlignment(result, id, stopwatch.settings().hud, stopwatch.persistent()));
        return result;
    }

    public static void load(StopwatchModule module, JsonObject values) {
        module.load(GSON.fromJson(values, new TypeToken<Map<String, Object>>() {}.getType()));
        module.timers().forEach((id, timer) -> loadAlignment(values, id, timer.settings().hud));
        module.stopwatches().forEach((id, stopwatch) -> loadAlignment(values, id, stopwatch.settings().hud));
    }

    private static void saveAlignment(JsonObject root, String id, HudSettings hud, boolean persistent) {
        if (!persistent || hud.textAlignment == TextAlignment.CENTER) return;
        JsonObject child = root.has(id) ? root.getAsJsonObject(id) : new JsonObject();
        JsonObject options = child.has("options") ? child.getAsJsonObject("options") : new JsonObject();
        options.addProperty("textAlignment", hud.textAlignment.name());
        child.add("options", options); root.add(id, child);
    }

    private static void loadAlignment(JsonObject root, String id, HudSettings hud) {
        if (!root.has(id) || !root.getAsJsonObject(id).has("options")) return;
        JsonObject options = root.getAsJsonObject(id).getAsJsonObject("options");
        if (!options.has("textAlignment")) return;
        try { hud.textAlignment = TextAlignment.valueOf(options.get("textAlignment").getAsString()); }
        catch (IllegalArgumentException invalid) { /* Retain the source default for unknown enum values. */ }
    }
}
