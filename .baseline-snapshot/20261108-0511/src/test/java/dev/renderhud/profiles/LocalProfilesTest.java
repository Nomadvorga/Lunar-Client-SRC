package dev.renderhud.profiles;

import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LocalProfilesTest {
    @TempDir
    Path temporaryDirectory;

    @Test
    void savesAndLoadsExactOpaqueBytesAndSupportsRenameAndDelete() throws IOException {
        LocalProfiles profiles = new LocalProfiles(temporaryDirectory.resolve("profiles"));
        byte[] supplied = new byte[]{0, (byte) 0xFF, 1, 2, 3, (byte) 0x80};

        profiles.save("pvp_1", supplied);
        supplied[0] = 99;

        assertArrayEquals(new byte[]{0, (byte) 0xFF, 1, 2, 3, (byte) 0x80}, profiles.load("pvp_1"));
        assertEquals(List.of("pvp_1"), profiles.list());
        profiles.rename("pvp_1", "survival");
        assertEquals(List.of("survival"), profiles.list());
        assertArrayEquals(new byte[]{0, (byte) 0xFF, 1, 2, 3, (byte) 0x80}, profiles.load("survival"));
        assertTrue(profiles.delete("survival"));
        assertFalse(profiles.delete("survival"));
        assertEquals(List.of(), profiles.list());
    }

    @Test
    void rejectsUnstableNamesWithoutCreatingPathsOutsideTheRoot() throws IOException {
        LocalProfiles profiles = new LocalProfiles(temporaryDirectory.resolve("profiles"));
        byte[] bytes = {4, 5, 6};

        assertTrue(LocalProfiles.isValidName("Default_1"));
        assertFalse(LocalProfiles.isValidName(""));
        assertFalse(LocalProfiles.isValidName(".."));
        assertFalse(LocalProfiles.isValidName("../outside"));
        assertFalse(LocalProfiles.isValidName("inside/outside"));
        assertFalse(LocalProfiles.isValidName("inside\\outside"));
        assertThrows(IllegalArgumentException.class, () -> profiles.save("../outside", bytes));
        assertFalse(Files.exists(temporaryDirectory.resolve("outside")));
    }

    @Test
    void corruptEnvelopeIsQuarantinedWithoutReturningPayload() throws IOException {
        Path root = temporaryDirectory.resolve("profiles");
        LocalProfiles profiles = new LocalProfiles(root);
        profiles.save("default", new byte[]{7, 8, 9});
        Path config = root.resolve("default").resolve(LocalProfiles.CONFIG_FILE_NAME);
        byte[] corrupt = new byte[]{'n', 'o', 't', '-', 'a', '-', 'p', 'r', 'o', 'f', 'i', 'l', 'e'};
        Files.write(config, corrupt);

        assertThrows(LocalProfiles.CorruptProfileException.class, () -> profiles.load("default"));
        try (var children = Files.list(config.getParent())) {
            List<Path> invalid = children
                    .filter(path -> path.getFileName().toString().startsWith(".config.bin.invalid-"))
                    .toList();
            assertEquals(1, invalid.size());
            assertArrayEquals(corrupt, Files.readAllBytes(invalid.getFirst()));
        }
        assertThrows(IOException.class, () -> profiles.load("default"));
    }

    @Test
    void renameNeverReplacesAnExistingProfile() throws IOException {
        LocalProfiles profiles = new LocalProfiles(temporaryDirectory.resolve("profiles"));
        profiles.save("one", new byte[]{1});
        profiles.save("two", new byte[]{2});

        assertThrows(FileAlreadyExistsException.class, () -> profiles.rename("one", "two"));
        assertArrayEquals(new byte[]{1}, profiles.load("one"));
        assertArrayEquals(new byte[]{2}, profiles.load("two"));
    }

    @Test
    void refusesProfileDirectorySymlinksWhenSupportedByTheFilesystem() throws IOException {
        Path root = temporaryDirectory.resolve("profiles");
        Path outside = temporaryDirectory.resolve("outside");
        Files.createDirectories(outside);
        Path link = root.resolve("linked");
        Files.createDirectories(root);
        try {
            Files.createSymbolicLink(link, outside);
        } catch (UnsupportedOperationException | IOException | SecurityException unavailable) {
            Assumptions.assumeTrue(false, "Symbolic links are unavailable");
            return;
        }

        LocalProfiles profiles = new LocalProfiles(root);
        assertThrows(IOException.class, () -> profiles.save("linked", new byte[]{1}));
        assertFalse(Files.exists(outside.resolve(LocalProfiles.CONFIG_FILE_NAME)));
    }
}
