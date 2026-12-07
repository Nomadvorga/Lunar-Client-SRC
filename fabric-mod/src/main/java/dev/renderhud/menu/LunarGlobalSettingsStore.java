package dev.renderhud.menu;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Map;

/** Separate local global-settings file; preserves unrecognized data and never repairs files on read. */
public final class LunarGlobalSettingsStore {
    private final Path path;
    public LunarGlobalSettingsStore(Path path) { this.path = path.toAbsolutePath().normalize(); }

    public JsonObject load() throws IOException {
        if (Files.notExists(path)) return new JsonObject();
        if (Files.size(path) > 131072) throw new IOException("Global settings file is too large; original preserved");
        try {
            JsonElement data = JsonParser.parseString(Files.readString(path));
            if (!data.isJsonObject()) throw new IllegalArgumentException("Expected a JSON object");
            JsonObject object = data.getAsJsonObject();
            for (var definition : LunarGlobalSettingsCatalog.settings()) {
                if (!object.has(definition.id())) continue;
                JsonElement value = object.get(definition.id());
                if (!value.isJsonPrimitive()) throw new IllegalArgumentException("Invalid " + definition.id());
                if (definition.option().kind() == NativeModuleSettings.Kind.COLOR) {
                    if (!value.getAsJsonPrimitive().isNumber()) throw new IllegalArgumentException("Invalid color");
                    value.getAsBigDecimal().intValueExact();
                } else {
                    if (definition.option().kind() == NativeModuleSettings.Kind.TOGGLE && !value.getAsJsonPrimitive().isBoolean())
                        throw new IllegalArgumentException("Invalid boolean");
                    definition.decode(value.getAsString());
                }
            }
            return object;
        } catch (RuntimeException invalid) { throw new IOException("Invalid global settings; original preserved", invalid); }
    }

    /** Reload before merging so another writer's unrelated values are retained. */
    public void save(Map<String, Object> changed) throws IOException {
        JsonObject object = load();
        for (var entry : changed.entrySet()) {
            Object value = entry.getValue();
            var definition = LunarGlobalSettingsCatalog.setting(entry.getKey());
            definition.decode(definition.encode(value));
            if (value instanceof Boolean flag) object.addProperty(entry.getKey(), flag);
            else if (value instanceof Number number) object.addProperty(entry.getKey(), number);
            else object.addProperty(entry.getKey(), String.valueOf(value));
        }
        Files.createDirectories(path.getParent());
        Path temporary = Files.createTempFile(path.getParent(), ".lunar-global-", ".json");
        try {
            Files.writeString(temporary, object + "\n");
            try { Files.move(temporary, path, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE); }
            catch (AtomicMoveNotSupportedException unsupported) { Files.move(temporary, path, StandardCopyOption.REPLACE_EXISTING); }
        } finally { Files.deleteIfExists(temporary); }
    }
}
