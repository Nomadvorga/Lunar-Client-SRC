package dev.renderhud.modules.hitbox;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

/** Atomic persistence for the recovered hitbox option tree. */
public final class HitboxConfigStore {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private final Path path;
    public HitboxConfigStore(Path path) { this.path = path.toAbsolutePath().normalize(); }
    public synchronized HitboxSettings load() throws IOException {
        try {
            HitboxSettings settings = GSON.fromJson(Files.readString(path, StandardCharsets.UTF_8), HitboxSettings.class);
            if (settings == null) throw new IllegalArgumentException("null hitbox settings");
            settings.normalize(); return settings;
        } catch (java.nio.file.NoSuchFileException missing) {
            HitboxSettings defaults = new HitboxSettings(); save(defaults); return defaults;
        } catch (RuntimeException invalid) {
            Path backup = path.resolveSibling(path.getFileName() + ".invalid-" + UUID.randomUUID() + ".json");
            Files.copy(path, backup, StandardCopyOption.REPLACE_EXISTING);
            HitboxSettings defaults = new HitboxSettings(); save(defaults); return defaults;
        }
    }
    public synchronized void save(HitboxSettings settings) throws IOException {
        settings = settings.copy(); settings.normalize(); Files.createDirectories(path.getParent());
        Path temp = Files.createTempFile(path.getParent(), ".hitbox-", ".tmp");
        try {
            Files.writeString(temp, GSON.toJson(settings) + "\n", StandardCharsets.UTF_8);
            try { Files.move(temp, path, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING); }
            catch (java.nio.file.AtomicMoveNotSupportedException unsupported) { Files.move(temp, path, StandardCopyOption.REPLACE_EXISTING); }
        } catch (IOException | RuntimeException | Error failure) { Files.deleteIfExists(temp); throw failure; }
    }
}
