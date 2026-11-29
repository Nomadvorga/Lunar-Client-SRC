package dev.renderhud.core;

import com.google.gson.JsonObject;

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

/** Atomic JSON persistence for the global scale settings and its migration boundary. */
public final class HudScaleConfigStore {
    private final Path path;

    public HudScaleConfigStore(Path path) {
        this.path = Objects.requireNonNull(path, "path").toAbsolutePath().normalize();
        if (this.path.getFileName() == null) throw new IllegalArgumentException("Config path must name a file");
    }

    public HudScaleSettings load() throws IOException {
        String json;
        try {
            json = Files.readString(path, StandardCharsets.UTF_8);
        } catch (NoSuchFileException missing) {
            HudScaleSettings defaults = new HudScaleSettings();
            save(defaults);
            return defaults;
        }

        try {
            JsonObject root = HudJson.object(json, "HUD scale settings");
            int version = HudJson.version(root);
            if (version > HudScaleSettings.CURRENT_VERSION) {
                throw new IllegalArgumentException("Unsupported HUD scale settings version: " + version);
            }
            HudScaleSettings settings = new HudScaleSettings();
            String mode = HudJson.text(root, "mode", settings.mode.name());
            try {
                settings.mode = HudScalePolicy.Mode.valueOf(mode.toUpperCase(java.util.Locale.ROOT));
            } catch (IllegalArgumentException invalid) {
                throw new IllegalArgumentException("Unknown HUD scale mode: " + mode, invalid);
            }
            settings.highDpiScale = HudJson.bool(root, "highDpiScale", settings.highDpiScale);
            settings.normalize();
            return settings;
        } catch (RuntimeException invalid) {
            Path backup = path.resolveSibling(path.getFileName() + ".invalid-" + UUID.randomUUID() + ".json");
            Files.copy(path, backup);
            HudScaleSettings defaults = new HudScaleSettings();
            save(defaults);
            return defaults;
        }
    }

    public void save(HudScaleSettings settings) throws IOException {
        Objects.requireNonNull(settings, "settings").normalize();
        JsonObject root = new JsonObject();
        root.addProperty("version", HudScaleSettings.CURRENT_VERSION);
        root.addProperty("mode", settings.mode.name());
        root.addProperty("highDpiScale", settings.highDpiScale);
        String json = HudJson.GSON.toJson(root) + "\n";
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
            try { Files.deleteIfExists(temporary); } catch (IOException cleanup) { failure.addSuppressed(cleanup); }
            throw failure;
        }
    }
}
