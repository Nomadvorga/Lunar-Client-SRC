package dev.renderhud.modules.chunkborders;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

/** Atomic persistence for chunk-border settings. */
public final class ChunkBordersConfigStore {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private final Path path;
    public ChunkBordersConfigStore(Path path) { this.path = path.toAbsolutePath().normalize(); }
    public synchronized ChunkBordersSettings load() throws IOException {
        try {
            ChunkBordersSettings settings = GSON.fromJson(Files.readString(path, StandardCharsets.UTF_8), ChunkBordersSettings.class);
            if (settings == null) throw new IllegalArgumentException("null chunk border settings");
            settings.normalize(); return settings;
        } catch (java.nio.file.NoSuchFileException missing) {
            ChunkBordersSettings defaults = new ChunkBordersSettings(); save(defaults); return defaults;
        } catch (RuntimeException invalid) {
            Path backup = path.resolveSibling(path.getFileName() + ".invalid-" + UUID.randomUUID() + ".json");
            Files.copy(path, backup, StandardCopyOption.REPLACE_EXISTING);
            ChunkBordersSettings defaults = new ChunkBordersSettings(); save(defaults); return defaults;
        }
    }
    public synchronized void save(ChunkBordersSettings settings) throws IOException {
        settings = settings.copy(); settings.normalize(); Files.createDirectories(path.getParent());
        Path temp = Files.createTempFile(path.getParent(), ".chunk-borders-", ".tmp");
        try {
            Files.writeString(temp, GSON.toJson(settings) + "\n", StandardCharsets.UTF_8);
            try { Files.move(temp, path, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING); }
            catch (java.nio.file.AtomicMoveNotSupportedException unsupported) { Files.move(temp, path, StandardCopyOption.REPLACE_EXISTING); }
        } catch (IOException | RuntimeException | Error failure) { Files.deleteIfExists(temp); throw failure; }
    }
}
