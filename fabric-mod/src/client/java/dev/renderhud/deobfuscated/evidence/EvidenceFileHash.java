package dev.renderhud.deobfuscated.evidence;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

/** Hash production artifacts without allocating a copy of the complete cosmetic bundle. */
public final class EvidenceFileHash {
    private EvidenceFileHash() { }

    public static String sha256(Path path) throws IOException {
        final MessageDigest digest;
        try { digest = MessageDigest.getInstance("SHA-256"); }
        catch (NoSuchAlgorithmException unavailable) { throw new IllegalStateException(unavailable); }
        try (var input = Files.newInputStream(path)) {
            byte[] block = new byte[65536];
            for (int count; (count = input.read(block)) != -1;) digest.update(block, 0, count);
        }
        return HexFormat.of().formatHex(digest.digest());
    }
}
