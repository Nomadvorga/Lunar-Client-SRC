package dev.renderhud.deobfuscated.communication;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import dev.lunarmodules.modules.autotexthotkey.AutoTextHotkey;

import java.util.Map;

/** Host profiles retain row positions omitted by the original sparse option codec. */
public final class HotkeySettingsCodec {
    private static final Gson GSON = new Gson();
    private HotkeySettingsCodec() { }

    public static JsonObject save(AutoTextHotkey owner) {
        JsonObject data = GSON.toJsonTree(owner.save()).getAsJsonObject();
        JsonObject options = data.has("options") ? data.getAsJsonObject("options") : new JsonObject();
        for (var entry : owner.entries()) if (!options.has(entry.id())) options.add(entry.id(), new JsonObject());
        data.add("options", options);
        return data;
    }

    public static void load(AutoTextHotkey owner, JsonObject data) {
        JsonObject complete = data.deepCopy();
        JsonObject options = complete.has("options") ? complete.getAsJsonObject("options") : new JsonObject();
        int count = AutoTextHotkey.MINIMUM;
        for (String key : options.keySet()) if (key.matches("[1-9][0-9]*hotkey")) {
            int index = Integer.parseInt(key.substring(0, key.length() - "hotkey".length()));
            if (index > AutoTextHotkey.MAXIMUM) throw new IllegalArgumentException("Hotkey index exceeds 50");
            count = Math.max(count, index);
        }
        for (int index = 1; index <= count; index++) {
            String id = index + "hotkey";
            if (!options.has(id)) options.add(id, new JsonObject());
        }
        complete.add("options", options);
        complete.addProperty("version", 26);
        Map<String, Object> values = GSON.fromJson(complete, new TypeToken<Map<String, Object>>() { }.getType());
        owner.load(values);
    }
}
