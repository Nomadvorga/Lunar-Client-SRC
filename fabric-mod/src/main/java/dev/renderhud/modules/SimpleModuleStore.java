package dev.renderhud.modules;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Supplier;

/**
 * Atomic JSON persistence for one {@link SimpleModuleSettings} type. Missing files are created
 * with defaults; unreadable files are backed up and replaced with defaults.
 */
public final class SimpleModuleStore<T extends SimpleModuleSettings> {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private final Path path;
    private final Class<T> type;
    private final Supplier<T> defaults;

    public SimpleModuleStore(Path path, Class<T> type, Supplier<T> defaults) {
        this.path = path.toAbsolutePath().normalize();
        this.type = Objects.requireNonNull(type, "type");
        this.defaults = Objects.requireNonNull(defaults, "defaults");
    }

    public synchronized T load() throws IOException {
        try {
            T settings = GSON.fromJson(Files.readString(path, StandardCharsets.UTF_8), type);
            if (settings == null) throw new IllegalArgumentException("null settings");
            settings.normalize();
            return settings;
        } catch (NoSuchFileException missing) {
            T settings = defaults.get();
            save(settings);
            return settings;
        } catch (RuntimeException invalid) {
            Path backup = path.resolveSibling(path.getFileName() + ".invalid-" + UUID.randomUUID() + ".json");
            Files.copy(path, backup, StandardCopyOption.REPLACE_EXISTING);
            T settings = defaults.get();
            save(settings);
            return settings;
        }
    }

    public synchronized void save(T settings) throws IOException {
        T copy = copy(settings, type);
        copy.normalize();
        Files.createDirectories(path.getParent());
        Path temp = Files.createTempFile(path.getParent(), ".module-", ".tmp");
        try {
            Files.writeString(temp, GSON.toJson(copy) + "\n", StandardCharsets.UTF_8);
            try {
                Files.move(temp, path, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException unsupported) {
                Files.move(temp, path, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException | RuntimeException | Error failure) {
            Files.deleteIfExists(temp);
            throw failure;
        }
    }

    public static <T extends SimpleModuleSettings> T copy(T settings, Class<T> type) {
        return GSON.fromJson(GSON.toJsonTree(settings), type);
    }
}
