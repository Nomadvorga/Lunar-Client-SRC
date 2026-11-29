package dev.renderhud.modules.cooldown;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

/** Atomic persistence for cooldown layout and colors. */
public final class CooldownConfigStore {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private final Path path;

    public CooldownConfigStore(Path path) { this.path = path.toAbsolutePath().normalize(); }

    public synchronized CooldownSettings load() throws IOException {
        try {
            CooldownSettings settings = GSON.fromJson(Files.readString(path, StandardCharsets.UTF_8), CooldownSettings.class);
            if (settings == null) throw new IllegalArgumentException("null cooldown settings");
            settings.normalize();
            return settings;
        } catch (java.nio.file.NoSuchFileException missing) {
            CooldownSettings defaults = new CooldownSettings(); save(defaults); return defaults;
        } catch (RuntimeException invalid) {
            Path backup = path.resolveSibling(path.getFileName() + ".invalid-" + UUID.randomUUID() + ".json");
            Files.copy(path, backup, StandardCopyOption.REPLACE_EXISTING);
            CooldownSettings defaults = new CooldownSettings(); save(defaults); return defaults;
        }
    }

    public synchronized void save(CooldownSettings settings) throws IOException {
        settings = settings.copy(); settings.normalize();
        Files.createDirectories(path.getParent());
        Path temp = Files.createTempFile(path.getParent(), ".cooldowns-", ".tmp");
        try {
            Files.writeString(temp, GSON.toJson(settings) + "\n", StandardCharsets.UTF_8);
            try { Files.move(temp, path, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING); }
            catch (java.nio.file.AtomicMoveNotSupportedException unsupported) { Files.move(temp, path, StandardCopyOption.REPLACE_EXISTING); }
        } catch (IOException | RuntimeException | Error failure) { Files.deleteIfExists(temp); throw failure; }
    }
}
