package dev.renderhud.menu;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.Map;
import java.util.TreeMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/** Installs the embedded, content-addressed renderer without touching any Lunar installation. */
public final class BundledWebRuntime {
    private static final long MAX_BYTES = 512L * 1024 * 1024;
    private BundledWebRuntime() {}

    public static Path install(InputStream bundle, Path cache) throws IOException {
        if (bundle == null) throw new IOException("The mod has no bundled web runtime");
        Files.createDirectories(cache);
        Path archive = Files.createTempFile(cache, ".bundle-", ".zip");
        Path staging = null;
        try {
            try (bundle; var out = Files.newOutputStream(archive)) {
                byte[] bytes = new byte[65536];
                long total = 0;
                for (int n; (n = bundle.read(bytes)) != -1;) {
                    if ((total += n) > MAX_BYTES) throw new IOException("Oversized web bundle");
                    out.write(bytes, 0, n);
                }
            }
            String digest = hash(archive);
            Path target = cache.resolve(digest);
            if (Files.exists(target, LinkOption.NOFOLLOW_LINKS)) {
                verify(target);
                return target;
            }
            staging = Files.createTempDirectory(cache, ".unpack-");
            Map<String, String> entries = new TreeMap<>();
            try (ZipInputStream zip = new ZipInputStream(Files.newInputStream(archive))) {
                long total = 0;
                int count = 0;
                for (ZipEntry entry; (entry = zip.getNextEntry()) != null;) {
                    String name = entry.getName();
                    if (entry.isDirectory()) continue;
                    if (++count > 4096 || !safeName(name) || entries.containsKey(name))
                        throw new IOException("Invalid web bundle entry");
                    Path file = staging.resolve(name).normalize();
                    if (!file.startsWith(staging)) throw new IOException("Web bundle traversal");
                    Files.createDirectories(file.getParent());
                    try (var out = Files.newOutputStream(file)) {
                        byte[] bytes = new byte[65536];
                        for (int n; (n = zip.read(bytes)) != -1;) {
                            if ((total += n) > MAX_BYTES) throw new IOException("Oversized web bundle content");
                            out.write(bytes, 0, n);
                        }
                    }
                    entries.put(name, hash(file));
                }
            }
            if (!entries.containsKey("webosr.jar") || !entries.containsKey("ui/index.html")
                    || !entries.containsKey("ui/static/index.js") || !entries.containsKey("natives/WebOSR-Binding.dll"))
                throw new IOException("Incomplete web bundle");
            StringBuilder sums = new StringBuilder();
            entries.forEach((name, sha) -> sums.append(sha).append("  ").append(name).append('\n'));
            Files.writeString(staging.resolve(".installed-sha256"), sums);
            try { Files.move(staging, target, StandardCopyOption.ATOMIC_MOVE); }
            catch (java.nio.file.AtomicMoveNotSupportedException unsupported) { Files.move(staging, target); }
            staging = null;
            return target;
        } finally {
            Files.deleteIfExists(archive);
            if (staging != null) {
                try (var paths = Files.walk(staging)) {
                    for (Path path : paths.sorted(java.util.Comparator.reverseOrder()).toList()) Files.deleteIfExists(path);
                }
            }
        }
    }

    private static boolean safeName(String name) {
        if (name.isEmpty() || name.startsWith("/") || name.contains("\\") || name.contains(":")) return false;
        for (String part : name.split("/", -1)) if (part.isEmpty() || part.equals(".") || part.equals("..")) return false;
        return !name.equals(".installed-sha256");
    }

    private static void verify(Path root) throws IOException {
        if (Files.isSymbolicLink(root) || !Files.isDirectory(root)) throw new IOException("Invalid web cache root");
        Path real = root.toRealPath();
        Path manifest = root.resolve(".installed-sha256");
        if (!Files.isRegularFile(manifest, LinkOption.NOFOLLOW_LINKS)) throw new IOException("Web cache has no integrity record");
        java.util.Set<String> names = new java.util.HashSet<>();
        for (String line : Files.readAllLines(manifest)) {
            if (line.length() < 67 || !line.substring(0, 64).matches("[a-f0-9]{64}") || !line.substring(64, 66).equals("  "))
                throw new IOException("Invalid web integrity record");
            String name = line.substring(66);
            if (!safeName(name) || !names.add(name) || names.size() > 4096) throw new IOException("Invalid cached resource name");
            Path file = root.resolve(name);
            if (!Files.isRegularFile(file, LinkOption.NOFOLLOW_LINKS) || !file.toRealPath().startsWith(real)
                    || !hash(file).equals(line.substring(0, 64))) throw new IOException("Web cache integrity failed: " + name);
        }
        if (!names.containsAll(java.util.Set.of("webosr.jar", "ui/index.html", "ui/static/index.js", "natives/WebOSR-Binding.dll")))
            throw new IOException("Incomplete web integrity record");
    }

    private static String hash(Path file) throws IOException {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            try (InputStream in = Files.newInputStream(file)) {
                byte[] bytes = new byte[65536];
                for (int n; (n = in.read(bytes)) != -1;) digest.update(bytes, 0, n);
            }
            return HexFormat.of().formatHex(digest.digest());
        } catch (NoSuchAlgorithmException impossible) { throw new AssertionError(impossible); }
    }
}
