package dev.renderhud.profiles;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.regex.Pattern;
import java.util.stream.Stream;

/**
 * Safe, local-only persistence for named profile payloads.
 *
 * <p>The payload is opaque to this class. It is wrapped in a small local
 * envelope so truncated or otherwise damaged profile files can be detected
 * without interpreting the supplied configuration as JSON.</p>
 */
public final class LocalProfiles {
    public static final String CONFIG_FILE_NAME = "config.bin";
    public static final int MAX_NAME_LENGTH = 64;
    public static final int MAX_CONFIG_BYTES = 16 * 1024 * 1024;

    private static final byte[] MAGIC = new byte[]{'R', 'H', 'L', 'P', 'R', 'O', 'F', '1'};
    private static final int FORMAT_VERSION = 1;
    private static final int DIGEST_LENGTH = 32;
    private static final int HEADER_LENGTH = MAGIC.length + Integer.BYTES + Integer.BYTES + DIGEST_LENGTH;
    private static final int MAX_STORED_BYTES = HEADER_LENGTH + MAX_CONFIG_BYTES;
    private static final Pattern NAME_PATTERN = Pattern.compile("[A-Za-z0-9][A-Za-z0-9_-]{0,63}");

    private final Path root;

    /**
     * Creates a store rooted at a local profiles directory. The directory is
     * created on the first save, not by the constructor.
     */
    public LocalProfiles(Path root) {
        this.root = Objects.requireNonNull(root, "root").toAbsolutePath().normalize();
        if (this.root.getFileName() == null) {
            throw new IllegalArgumentException("Profiles root must name a directory");
        }
    }

    /** Returns whether {@code name} is a stable, single-directory profile name. */
    public static boolean isValidName(String name) {
        return name != null
                && name.length() <= MAX_NAME_LENGTH
                && NAME_PATTERN.matcher(name).matches();
    }

    /**
     * Lists local profile directories in stable lexical order. Missing roots
     * are treated as an empty local profile store.
     */
    public synchronized List<String> list() throws IOException {
        ensureRoot(false);
        if (!Files.isDirectory(root, LinkOption.NOFOLLOW_LINKS)) {
            return List.of();
        }

        List<String> names = new ArrayList<>();
        try (Stream<Path> children = Files.list(root)) {
            children.forEach(child -> {
                if (Files.isSymbolicLink(child)
                        || !Files.isDirectory(child, LinkOption.NOFOLLOW_LINKS)) {
                    return;
                }
                String name = child.getFileName().toString();
                if (isValidName(name)) {
                    names.add(name);
                }
            });
        }
        names.sort(Comparator.naturalOrder());
        return List.copyOf(names);
    }

    /**
     * Saves an exact copy of the supplied bytes under {@code name}. The local
     * envelope is replaced atomically where supported; the fallback keeps a
     * rollback sibling until the replacement has completed.
     */
    public synchronized void save(String name, byte[] configBytes) throws IOException {
        requireName(name);
        Objects.requireNonNull(configBytes, "configBytes");
        if (configBytes.length > MAX_CONFIG_BYTES) {
            throw new IllegalArgumentException("Configuration payload is too large");
        }

        Path profile = ensureProfile(name, true);
        Path config = profile.resolve(CONFIG_FILE_NAME);
        ensureConfigTarget(config);

        byte[] envelope = encode(configBytes);
        Path temporary = Files.createTempFile(profile, "." + CONFIG_FILE_NAME + ".", ".tmp");
        try {
            writeAndForce(temporary, envelope);
            replaceConfig(temporary, config);
        } catch (IOException | RuntimeException | Error failure) {
            deleteQuietly(temporary, failure);
            throw failure;
        }
    }

    /**
     * Loads the exact bytes supplied to {@link #save(String, byte[])}.
     * Missing profiles are reported as missing files. A damaged envelope is
     * quarantined beside the profile and reported without exposing its bytes.
     */
    public synchronized byte[] load(String name) throws IOException {
        requireName(name);
        Path profile = ensureProfile(name, false);
        if (!Files.isDirectory(profile, LinkOption.NOFOLLOW_LINKS)) {
            throw new NoSuchFileException(profile.toString());
        }

        Path config = profile.resolve(CONFIG_FILE_NAME);
        ensureConfigTarget(config);
        if (!Files.isRegularFile(config, LinkOption.NOFOLLOW_LINKS)) {
            throw new NoSuchFileException(config.toString());
        }

        byte[] stored = readBounded(config);
        try {
            return decode(stored);
        } catch (InvalidEnvelope invalid) {
            CorruptProfileException corrupt = new CorruptProfileException();
            try {
                quarantine(config);
            } catch (IOException quarantineFailure) {
                corrupt.addSuppressed(quarantineFailure);
            }
            throw corrupt;
        }
    }

    /**
     * Renames a local profile without replacing an existing destination.
     * The filesystem's atomic directory move is used when available.
     */
    public synchronized void rename(String oldName, String newName) throws IOException {
        requireName(oldName);
        requireName(newName);

        Path source = ensureProfile(oldName, false);
        if (!Files.isDirectory(source, LinkOption.NOFOLLOW_LINKS)) {
            throw new NoSuchFileException(source.toString());
        }
        if (oldName.equals(newName)) {
            return;
        }

        Path destination = ensureProfile(newName, false);
        if (Files.exists(destination, LinkOption.NOFOLLOW_LINKS)) {
            throw new FileAlreadyExistsException(destination.toString());
        }
        assertNoSymlinksRecursively(source);
        moveWithoutReplacement(source, destination);
    }

    /** Deletes a local profile directory, returning false when it is absent. */
    public synchronized boolean delete(String name) throws IOException {
        requireName(name);
        Path profile = ensureProfile(name, false);
        if (!Files.exists(profile, LinkOption.NOFOLLOW_LINKS)) {
            return false;
        }
        if (!Files.isDirectory(profile, LinkOption.NOFOLLOW_LINKS)) {
            throw new IOException("Local profile path is not a directory");
        }

        List<Path> entries;
        try (Stream<Path> walk = Files.walk(profile)) {
            // Stream.toList() is intentionally immutable on Java 21; delete
            // needs a mutable copy to order children before the directory.
            entries = new ArrayList<>(walk.toList());
        }
        for (Path entry : entries) {
            if (Files.isSymbolicLink(entry)) {
                throw new IOException("Symbolic links are not allowed in local profiles");
            }
        }
        entries.sort(Comparator.comparingInt(Path::getNameCount).reversed());
        for (Path entry : entries) {
            Files.deleteIfExists(entry);
        }
        return true;
    }

    private Path ensureProfile(String name, boolean create) throws IOException {
        Path profile = root.resolve(name).normalize();
        if (!profile.getParent().equals(root)) {
            throw new IOException("Profile path escaped the local root");
        }
        ensureRoot(create);
        rejectSymbolicLinkComponents(profile);

        if (Files.exists(profile, LinkOption.NOFOLLOW_LINKS)) {
            if (!Files.isDirectory(profile, LinkOption.NOFOLLOW_LINKS)) {
                throw new IOException("Local profile path is not a directory");
            }
        } else if (create) {
            Files.createDirectory(profile);
            rejectSymbolicLinkComponents(profile);
        }
        return profile;
    }

    private void ensureRoot(boolean create) throws IOException {
        rejectSymbolicLinkComponents(root);
        if (Files.exists(root, LinkOption.NOFOLLOW_LINKS)) {
            if (!Files.isDirectory(root, LinkOption.NOFOLLOW_LINKS)) {
                throw new IOException("Profiles root is not a directory");
            }
            return;
        }
        if (!create) {
            return;
        }

        Files.createDirectories(root);
        rejectSymbolicLinkComponents(root);
        if (!Files.isDirectory(root, LinkOption.NOFOLLOW_LINKS)) {
            throw new IOException("Profiles root is not a directory");
        }
    }

    private static void ensureConfigTarget(Path config) throws IOException {
        rejectSymbolicLinkComponents(config);
        if (Files.exists(config, LinkOption.NOFOLLOW_LINKS)
                && !Files.isRegularFile(config, LinkOption.NOFOLLOW_LINKS)) {
            throw new IOException("Local profile configuration path is not a file");
        }
    }

    private static void rejectSymbolicLinkComponents(Path path) throws IOException {
        Path absolute = path.toAbsolutePath().normalize();
        Path current = absolute.getRoot();
        if (current == null) {
            throw new IOException("Local profile path must be absolute");
        }
        for (Path component : absolute) {
            current = current.resolve(component);
            if (Files.isSymbolicLink(current)) {
                throw new IOException("Symbolic links are not allowed in local profile paths");
            }
        }
    }

    private static void assertNoSymlinksRecursively(Path directory) throws IOException {
        try (Stream<Path> entries = Files.walk(directory)) {
            for (Path entry : entries.toList()) {
                if (Files.isSymbolicLink(entry)) {
                    throw new IOException("Symbolic links are not allowed in local profiles");
                }
            }
        }
    }

    private static byte[] encode(byte[] payload) {
        byte[] copy = Arrays.copyOf(payload, payload.length);
        byte[] digest = digest(copy);
        ByteBuffer output = ByteBuffer.allocate(HEADER_LENGTH + copy.length);
        output.put(MAGIC);
        output.putInt(FORMAT_VERSION);
        output.putInt(copy.length);
        output.put(digest);
        output.put(copy);
        return output.array();
    }

    private static byte[] decode(byte[] stored) throws InvalidEnvelope {
        if (stored.length < HEADER_LENGTH || stored.length > MAX_STORED_BYTES) {
            throw new InvalidEnvelope();
        }

        ByteBuffer input = ByteBuffer.wrap(stored);
        byte[] magic = new byte[MAGIC.length];
        input.get(magic);
        if (!Arrays.equals(MAGIC, magic) || input.getInt() != FORMAT_VERSION) {
            throw new InvalidEnvelope();
        }

        int length = input.getInt();
        if (length < 0 || length > MAX_CONFIG_BYTES || stored.length != HEADER_LENGTH + (long) length) {
            throw new InvalidEnvelope();
        }
        byte[] expectedDigest = new byte[DIGEST_LENGTH];
        input.get(expectedDigest);
        byte[] payload = new byte[length];
        input.get(payload);
        if (!MessageDigest.isEqual(expectedDigest, digest(payload))) {
            throw new InvalidEnvelope();
        }
        return payload;
    }

    private static byte[] digest(byte[] bytes) {
        try {
            return MessageDigest.getInstance("SHA-256").digest(bytes);
        } catch (NoSuchAlgorithmException impossible) {
            throw new AssertionError(impossible);
        }
    }

    private static byte[] readBounded(Path config) throws IOException {
        try (InputStream input = Files.newInputStream(config, StandardOpenOption.READ, LinkOption.NOFOLLOW_LINKS)) {
            return input.readNBytes(MAX_STORED_BYTES + 1);
        }
    }

    private static void writeAndForce(Path temporary, byte[] bytes) throws IOException {
        try (FileChannel channel = FileChannel.open(temporary, StandardOpenOption.WRITE,
                StandardOpenOption.TRUNCATE_EXISTING)) {
            ByteBuffer input = ByteBuffer.wrap(bytes);
            while (input.hasRemaining()) {
                channel.write(input);
            }
            channel.force(true);
        }
    }

    private static void replaceConfig(Path temporary, Path config) throws IOException {
        try {
            Files.move(temporary, config, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (AtomicMoveNotSupportedException unsupported) {
            replaceWithRollback(temporary, config);
        }
    }

    private static void replaceWithRollback(Path temporary, Path config) throws IOException {
        Path backup = null;
        boolean oldMoved = false;
        boolean installed = false;
        try {
            if (Files.exists(config, LinkOption.NOFOLLOW_LINKS)) {
                ensureConfigTarget(config);
                backup = uniqueSibling(config, "." + CONFIG_FILE_NAME + ".rollback-", ".bak");
                moveWithoutReplacement(config, backup);
                oldMoved = true;
            }

            Files.move(temporary, config);
            installed = true;
            if (backup != null) {
                rejectSymbolicLinkComponents(backup);
                Files.deleteIfExists(backup);
                oldMoved = false;
            }
        } catch (IOException | RuntimeException | Error failure) {
            if (!installed || oldMoved) {
                rollbackReplacement(config, backup, oldMoved, installed, failure);
            }
            throw failure;
        }
    }

    private static void rollbackReplacement(Path config, Path backup, boolean oldMoved,
                                            boolean installed, Throwable failure) {
        if (installed) {
            try {
                Files.deleteIfExists(config);
            } catch (IOException | RuntimeException | Error rollbackFailure) {
                failure.addSuppressed(rollbackFailure);
                return;
            }
        }
        if (oldMoved && backup != null) {
            try {
                moveWithoutReplacement(backup, config);
            } catch (IOException | RuntimeException | Error rollbackFailure) {
                failure.addSuppressed(rollbackFailure);
            }
        }
    }

    private static void moveWithoutReplacement(Path source, Path destination) throws IOException {
        try {
            Files.move(source, destination, StandardCopyOption.ATOMIC_MOVE);
        } catch (AtomicMoveNotSupportedException unsupported) {
            Files.move(source, destination);
        }
    }

    private static Path uniqueSibling(Path path, String prefix, String suffix) throws IOException {
        for (int attempt = 0; attempt < 16; attempt++) {
            Path candidate = path.resolveSibling(prefix + UUID.randomUUID() + suffix);
            rejectSymbolicLinkComponents(candidate);
            if (!Files.exists(candidate, LinkOption.NOFOLLOW_LINKS)) {
                return candidate;
            }
        }
        throw new IOException("Could not allocate a local profile sibling");
    }

    private static void quarantine(Path config) throws IOException {
        Path invalid = uniqueSibling(config, "." + CONFIG_FILE_NAME + ".invalid-", ".bin");
        moveWithoutReplacement(config, invalid);
    }

    private static void deleteQuietly(Path path, Throwable failure) {
        try {
            Files.deleteIfExists(path);
        } catch (IOException | RuntimeException | Error cleanupFailure) {
            failure.addSuppressed(cleanupFailure);
        }
    }

    private static void requireName(String name) {
        if (!isValidName(name)) {
            throw new IllegalArgumentException("Invalid local profile name");
        }
    }

    /** Raised when a local profile envelope fails its structural or digest checks. */
    public static final class CorruptProfileException extends IOException {
        private static final long serialVersionUID = 1L;

        public CorruptProfileException() {
            super("Local profile configuration is corrupt");
        }
    }

    private static final class InvalidEnvelope extends Exception {
        private static final long serialVersionUID = 1L;
    }
}
