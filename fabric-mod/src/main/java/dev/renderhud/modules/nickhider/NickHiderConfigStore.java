package dev.renderhud.modules.nickhider;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Objects;

/** Atomic persistence for the recovered Nick Hider settings. */
public final class NickHiderConfigStore {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private final Path path;

    public NickHiderConfigStore(Path path) {
        this.path = Objects.requireNonNull(path).toAbsolutePath().normalize();
    }

    public synchronized NickHiderSettings load() throws IOException {
        if (Files.notExists(path)) {
            NickHiderSettings defaults = new NickHiderSettings();
            save(defaults);
            return defaults;
        }
        try {
            NickHiderSettings settings = GSON.fromJson(Files.readString(path, StandardCharsets.UTF_8), NickHiderSettings.class);
            if (settings == null) throw new IllegalArgumentException("null Nick Hider settings");
            settings.normalize();
            return settings;
        } catch (RuntimeException invalid) {
            Path backup = path.resolveSibling(path.getFileName() + ".invalid-" + System.nanoTime() + ".json");
            Files.move(path, backup, StandardCopyOption.REPLACE_EXISTING);
            NickHiderSettings defaults = new NickHiderSettings();
            save(defaults);
            return defaults;
        }
    }

    public synchronized void save(NickHiderSettings source) throws IOException {
        NickHiderSettings copy = Objects.requireNonNull(source).copy();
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
