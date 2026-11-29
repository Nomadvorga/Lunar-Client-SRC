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

/** Atomic persistence for Coordinates aggregate/child mover state. */
public final class CoordinatesStateConfigStore {
    private final Path path;

    public CoordinatesStateConfigStore(Path path) {
        this.path = Objects.requireNonNull(path, "path").toAbsolutePath().normalize();
        if (this.path.getFileName() == null) throw new IllegalArgumentException("Config path must name a file");
    }

    public CoordinatesChildPlacementState load() throws IOException {
        try {
            return CoordinatesStateConfig.load(Files.readString(path, StandardCharsets.UTF_8)).placement();
        } catch (NoSuchFileException missing) {
            CoordinatesChildPlacementState defaults = CoordinatesChildPlacementState.defaults();
            save(defaults);
            return defaults;
        } catch (IllegalArgumentException invalid) {
            Path backup = path.resolveSibling(path.getFileName() + ".invalid-" + UUID.randomUUID() + ".json");
            Files.copy(path, backup);
            CoordinatesChildPlacementState defaults = CoordinatesChildPlacementState.defaults();
            save(defaults);
            return defaults;
        }
    }

    public void save(CoordinatesChildPlacementState placement) throws IOException {
        Objects.requireNonNull(placement, "placement");
        String json = new CoordinatesStateConfig(CoordinatesStateConfig.CURRENT_VERSION, placement).save();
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
