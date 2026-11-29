package dev.renderhud.modules.lighting;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.google.gson.Strictness;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.UUID;

/** Atomic persistence for the isolated lighting module. */
public final class LightingConfigStore {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting()
            .setStrictness(Strictness.STRICT).create();
    private final Path path;

    public LightingConfigStore(Path path) {
        this.path = path.toAbsolutePath().normalize();
        if (this.path.getFileName() == null) throw new IllegalArgumentException("Config path must name a file");
    }

    public synchronized LightingSettings load() throws IOException {
        try {
            return decode(Files.readString(path, StandardCharsets.UTF_8));
        } catch (NoSuchFileException missing) {
            LightingSettings defaults = new LightingSettings();
            save(defaults);
            return defaults;
        } catch (RuntimeException invalid) {
            Path backup = path.resolveSibling(path.getFileName() + ".invalid-" + UUID.randomUUID() + ".json");
            Files.copy(path, backup);
            LightingSettings defaults = new LightingSettings();
            save(defaults);
            return defaults;
        }
    }

    public synchronized void save(LightingSettings settings) throws IOException {
        settings = settings.copy();
        settings.normalize();
        Files.createDirectories(path.getParent());
        Path temporary = Files.createTempFile(path.getParent(), "." + path.getFileName() + ".", ".tmp");
        try {
            Files.writeString(temporary, GSON.toJson(settings) + "\n", StandardCharsets.UTF_8,
                    StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING);
            try {
                Files.move(temporary, path, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException unsupported) {
                Files.move(temporary, path, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException | RuntimeException | Error failure) {
            try { Files.deleteIfExists(temporary); } catch (IOException cleanup) { failure.addSuppressed(cleanup); }
            throw failure;
        }
    }

    private static LightingSettings decode(String json) {
        JsonElement parsed = JsonParser.parseString(json);
        if (!parsed.isJsonObject()) throw new JsonParseException("Lighting config must be an object");
        JsonObject object = parsed.getAsJsonObject();
        LightingSettings settings = new LightingSettings();
        settings.enabled = bool(object, "enabled", settings.enabled);
        settings.fullBright = bool(object, "fullBright", settings.fullBright);
        settings.brightnessBoost = number(object, "brightnessBoost", settings.brightnessBoost);
        settings.normalize();
        return settings;
    }

    private static boolean bool(JsonObject object, String name, boolean fallback) {
        if (!object.has(name)) return fallback;
        JsonPrimitive value = primitive(object, name);
        if (!value.isBoolean()) throw new JsonParseException(name + " must be boolean");
        return value.getAsBoolean();
    }

    private static float number(JsonObject object, String name, float fallback) {
        if (!object.has(name)) return fallback;
        JsonPrimitive value = primitive(object, name);
        if (!value.isNumber()) throw new JsonParseException(name + " must be numeric");
        return value.getAsFloat();
    }

    private static JsonPrimitive primitive(JsonObject object, String name) {
        JsonElement value = object.get(name);
        if (value == null || !value.isJsonPrimitive()) throw new JsonParseException(name + " must be a primitive");
        return value.getAsJsonPrimitive();
    }
}
