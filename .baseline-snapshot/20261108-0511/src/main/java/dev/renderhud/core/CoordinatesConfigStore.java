package dev.renderhud.core;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import com.google.gson.Strictness;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.Objects;
import java.util.UUID;

/** Separate local persistence for the source-derived Coordinates module. */
public final class CoordinatesConfigStore {
    private static final Gson GSON = new GsonBuilder()
            .setPrettyPrinting()
            .setStrictness(Strictness.STRICT)
            .create();

    private final Path path;

    public CoordinatesConfigStore(Path path) {
        this.path = Objects.requireNonNull(path, "path").toAbsolutePath().normalize();
        if (this.path.getFileName() == null) {
            throw new IllegalArgumentException("Config path must name a file");
        }
    }

    public CoordinatesSettings load() throws IOException {
        String json;
        try {
            json = Files.readString(path, StandardCharsets.UTF_8);
        } catch (NoSuchFileException missing) {
            return createDefaults();
        }
        CoordinatesSettings settings;
        try {
            settings = GSON.fromJson(json, CoordinatesSettings.class);
        } catch (JsonParseException invalid) {
            return recoverDefaults();
        }
        if (settings == null) return recoverDefaults();
        settings.normalize();
        return settings;
    }

    public void save(CoordinatesSettings settings) throws IOException {
        Objects.requireNonNull(settings, "settings").normalize();
        String json = GSON.toJson(settings) + "\n";
        Files.createDirectories(path.getParent());
        Path temporary = Files.createTempFile(path.getParent(), "." + path.getFileName() + ".", ".tmp");
        try {
            Files.writeString(temporary, json, StandardCharsets.UTF_8,
                    StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING);
            try {
                Files.move(temporary, path, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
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

    private CoordinatesSettings createDefaults() throws IOException {
        CoordinatesSettings defaults = new CoordinatesSettings();
        save(defaults);
        return defaults;
    }

    private CoordinatesSettings recoverDefaults() throws IOException {
        Path backup = path.resolveSibling(path.getFileName() + ".invalid-" + UUID.randomUUID() + ".json");
        Files.copy(path, backup);
        return createDefaults();
    }
}
