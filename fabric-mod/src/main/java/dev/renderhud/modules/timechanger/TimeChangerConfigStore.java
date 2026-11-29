package dev.renderhud.modules.timechanger;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.google.gson.Strictness;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.Objects;
import java.util.UUID;

/** Atomic local persistence for the isolated Time Changer module. */
public final class TimeChangerConfigStore {
    private static final Gson GSON = new GsonBuilder()
            .setPrettyPrinting()
            .setStrictness(Strictness.STRICT)
            .create();

    private final Path path;

    public TimeChangerConfigStore(Path path) {
        this.path = Objects.requireNonNull(path, "path").toAbsolutePath().normalize();
        if (this.path.getFileName() == null) {
            throw new IllegalArgumentException("Config path must name a file");
        }
    }

    public synchronized TimeChangerSettings load() throws IOException {
        String json;
        try {
            json = Files.readString(path, StandardCharsets.UTF_8);
        } catch (NoSuchFileException missing) {
            TimeChangerSettings defaults = new TimeChangerSettings();
            save(defaults);
            return defaults;
        }

        try {
            return decode(json);
        } catch (RuntimeException invalid) {
            return recoverDefaults();
        }
    }

    public synchronized void save(TimeChangerSettings source) throws IOException {
        Objects.requireNonNull(source, "source").normalize();
        String json = GSON.toJson(source) + "\n";
        Files.createDirectories(path.getParent());
        Path temporary = Files.createTempFile(path.getParent(), "." + path.getFileName() + ".", ".tmp");
        try {
            Files.writeString(temporary, json, StandardCharsets.UTF_8,
                    StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING);
            try {
                Files.move(temporary, path, StandardCopyOption.ATOMIC_MOVE,
                        StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException unsupported) {
                Files.move(temporary, path, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException | RuntimeException | Error failure) {
            try {
                Files.deleteIfExists(temporary);
            } catch (IOException cleanupFailure) {
                failure.addSuppressed(cleanupFailure);
            }
            throw failure;
        }
    }

    private static TimeChangerSettings decode(String json) {
        JsonElement parsed = JsonParser.parseString(json);
        if (!parsed.isJsonObject()) throw new JsonParseException("Time Changer config must be an object");
        JsonObject object = parsed.getAsJsonObject();
        TimeChangerSettings settings = new TimeChangerSettings();
        settings.enabled = booleanValue(object, "enabled", settings.enabled);
        settings.timeChangerTime = integerValue(object, "timeChangerTime", settings.timeChangerTime);
        settings.horizonYLevel = integerValue(object, "horizonYLevel", settings.horizonYLevel);
        settings.useRealTime = booleanValue(object, "useRealTime", settings.useRealTime);
        settings.timePassage = booleanValue(object, "timePassage", settings.timePassage);
        settings.speed = integerValue(object, "speed", settings.speed);
        if (object.has("overworldSky")) {
            JsonPrimitive sky = primitive(object, "overworldSky");
            if (!sky.isString()) throw new JsonParseException("overworldSky must be a string");
            settings.overworldSky = TimeChangerSettings.OverworldSky.fromId(sky.getAsString());
        }
        settings.normalize();
        return settings;
    }

    private static boolean booleanValue(JsonObject object, String name, boolean fallback) {
        if (!object.has(name)) return fallback;
        JsonPrimitive primitive = primitive(object, name);
        if (!primitive.isBoolean()) throw new JsonParseException(name + " must be boolean");
        return primitive.getAsBoolean();
    }

    private static int integerValue(JsonObject object, String name, int fallback) {
        if (!object.has(name)) return fallback;
        JsonPrimitive primitive = primitive(object, name);
        if (!primitive.isNumber()) throw new JsonParseException(name + " must be an integer");
        try {
            return new BigDecimal(primitive.getAsString()).intValueExact();
        } catch (ArithmeticException | NumberFormatException invalid) {
            throw new JsonParseException(name + " must be an integer", invalid);
        }
    }

    private static JsonPrimitive primitive(JsonObject object, String name) {
        JsonElement value = object.get(name);
        if (value == null || !value.isJsonPrimitive()) {
            throw new JsonParseException(name + " must be a primitive");
        }
        return value.getAsJsonPrimitive();
    }

    private TimeChangerSettings recoverDefaults() throws IOException {
        Path backup = path.resolveSibling(path.getFileName() + ".invalid-" + UUID.randomUUID() + ".json");
        Files.copy(path, backup);
        TimeChangerSettings defaults = new TimeChangerSettings();
        save(defaults);
        return defaults;
    }
}
