package dev.renderhud.modules.weatherchanger;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Objects;

/** Atomic persistence for the recovered Weather Changer settings. */
public final class WeatherChangerConfigStore {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private final Path path;

    public WeatherChangerConfigStore(Path path) {
        this.path = Objects.requireNonNull(path).toAbsolutePath().normalize();
    }

    public synchronized WeatherChangerSettings load() throws IOException {
        if (Files.notExists(path)) {
            WeatherChangerSettings defaults = new WeatherChangerSettings();
            save(defaults);
            return defaults;
        }
        try {
            WeatherChangerSettings settings = GSON.fromJson(Files.readString(path, StandardCharsets.UTF_8), WeatherChangerSettings.class);
            if (settings == null) throw new IllegalArgumentException("null Weather Changer settings");
            settings.normalize();
            return settings;
        } catch (RuntimeException invalid) {
            Path backup = path.resolveSibling(path.getFileName() + ".invalid-" + System.nanoTime() + ".json");
            Files.move(path, backup, StandardCopyOption.REPLACE_EXISTING);
            WeatherChangerSettings defaults = new WeatherChangerSettings();
            save(defaults);
            return defaults;
        }
    }

    public synchronized void save(WeatherChangerSettings source) throws IOException {
        WeatherChangerSettings copy = Objects.requireNonNull(source).copy();
        copy.normalize();
        Files.createDirectories(path.getParent());
        Path temporary = Files.createTempFile(path.getParent(), "." + path.getFileName() + ".", ".tmp");
        try {
            Files.writeString(temporary, GSON.toJson(copy) + "\n", StandardCharsets.UTF_8);
            try {
                Files.move(temporary, path, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (java.nio.file.AtomicMoveNotSupportedException unsupported) {
                Files.move(temporary, path, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException | RuntimeException | Error failure) {
            Files.deleteIfExists(temporary);
            throw failure;
        }
    }
}
