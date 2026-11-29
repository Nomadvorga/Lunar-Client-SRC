package dev.renderhud.core;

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

/** Atomic, recoverable persistence for one local HUD module. */
public final class LocalHudStateConfigStore {
    private final Path path;
    private final LocalHudModule module;

    public LocalHudStateConfigStore(Path path, LocalHudModule module) {
        this.path = Objects.requireNonNull(path, "path").toAbsolutePath().normalize();
        this.module = Objects.requireNonNull(module, "module");
        if (this.path.getFileName() == null) throw new IllegalArgumentException("Config path must name a file");
    }

    public LocalHudState load() throws IOException {
        try {
            LocalHudState loaded = LocalHudStateConfig.load(Files.readString(path, StandardCharsets.UTF_8), module).state();
            if (loaded.lifecycle().dirty()) {
                loaded = loaded.reduce(new HudLifecycleReducer.Save());
                save(loaded);
            }
            return loaded;
        } catch (NoSuchFileException missing) {
            LocalHudState defaults = LocalHudState.defaults(module);
            save(defaults);
            return defaults;
        } catch (IllegalArgumentException invalid) {
            Path backup = path.resolveSibling(path.getFileName() + ".invalid-" + UUID.randomUUID() + ".json");
            Files.copy(path, backup);
            LocalHudState defaults = LocalHudState.defaults(module);
            save(defaults);
            return defaults;
        }
    }

    public void save(LocalHudState state) throws IOException {
        Objects.requireNonNull(state, "state");
        if (state.module() != module) throw new IllegalArgumentException("State module does not match store");
        String json = new LocalHudStateConfig(LocalHudStateConfig.CURRENT_VERSION, state).save();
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
