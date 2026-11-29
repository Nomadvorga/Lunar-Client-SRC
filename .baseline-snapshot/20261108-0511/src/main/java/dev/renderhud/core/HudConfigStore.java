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

/** UTF-8 JSON persistence with recoverable invalid files and sibling atomic writes. */
public final class HudConfigStore {
    private static final Gson GSON = new GsonBuilder()
            .setPrettyPrinting()
            .setStrictness(Strictness.STRICT)
            .create();

    private final Path path;

    public HudConfigStore(Path path) {
        this.path = Objects.requireNonNull(path, "path").toAbsolutePath().normalize();
        if (this.path.getFileName() == null) {
            throw new IllegalArgumentException("Config path must name a file");
        }
    }

    /**
     * Loads and normalizes settings. Missing files are created; invalid JSON is
     * preserved as {@code <filename>.invalid-<uuid>.json} before defaults are saved.
     * Filesystem failures propagate without being treated as malformed JSON.
     */
    public HudSettings load() throws IOException {
        String json;
        try {
            // Read separately: Gson can otherwise wrap a reader's IOException in
            // JsonParseException, which must not trigger corrupt-file recovery.
            json = Files.readString(path, StandardCharsets.UTF_8);
        } catch (NoSuchFileException missing) {
            return createDefaults();
        }

        HudSettings settings;
        try {
            settings = GSON.fromJson(json, HudSettings.class);
        } catch (JsonParseException | NumberFormatException | IllegalStateException invalid) {
            return recoverDefaults();
        }
        if (settings == null) {
            return recoverDefaults();
        }
        settings.normalize();
        return settings;
    }

    /** Normalizes the supplied settings and replaces the config using a sibling temporary file. */
    public void save(HudSettings settings) throws IOException {
        Objects.requireNonNull(settings, "settings").normalize();
        String json = GSON.toJson(settings) + "\n";
        Files.createDirectories(path.getParent());
        Path temporary = Files.createTempFile(path.getParent(), "." + path.getFileName() + ".", ".tmp");
        try {
            Files.writeString(temporary, json, StandardCharsets.UTF_8,
                    StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING);
            try {
                Files.move(temporary, path,
                        StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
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

    private HudSettings createDefaults() throws IOException {
        HudSettings defaults = new HudSettings();
        save(defaults);
        return defaults;
    }

    private HudSettings recoverDefaults() throws IOException {
        Path backup = path.resolveSibling(path.getFileName() + ".invalid-" + UUID.randomUUID() + ".json");
        // Copy first so a failed backup or replacement leaves the original in place.
        Files.copy(path, backup);
        return createDefaults();
    }
}
