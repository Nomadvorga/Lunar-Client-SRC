import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HexFormat;
import java.util.List;
import java.util.Set;
import java.util.jar.JarEntry;
import java.util.jar.JarOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/** JDK-only, allowlisted extraction of the original application rendering runtime. */
public final class ExtractRuntime {
    private static final Set<String> DLLS = Set.of(
            "WebOSR-Binding.dll", "Ultralight.dll", "UltralightCore.dll", "WebCore.dll",
            "msvcp140.dll", "msvcp140_2.dll", "msvcp140_atomic_wait.dll",
            "msvcp140_codecvt_ids.dll", "vcruntime140.dll", "vcruntime140_1.dll");
    private static final Set<String> RESOURCES = Set.of("resources/cacert.pem", "resources/icudt67l.dat",
            "resources/mediaControls.css", "resources/mediaControls.js",
            "resources/mediaControlsLocalizedStrings.js");

    public static void main(String[] args) throws Exception {
        if (args.length < 2 || args.length > 4) {
            throw new IllegalArgumentException("Usage: java ExtractRuntime.java <multiver> <output> [canonical-ui] [static-lang-root]");
        }
        Path source = Path.of(args[0]).toRealPath();
        Path output = Path.of(args[1]).toAbsolutePath().normalize();
        Files.createDirectories(output);
        List<String> manifest = new ArrayList<>();
        Path jar = source.resolve("lunar.jar");
        manifest.add("source lunar.jar " + hash(jar));
        try (ZipFile zip = new ZipFile(jar.toFile());
             JarOutputStream target = new JarOutputStream(Files.newOutputStream(output.resolve("webosr.jar")))) {
            List<? extends ZipEntry> classes = zip.stream()
                    .filter(e -> !e.isDirectory() && e.getName().startsWith("com/moonsworth/webosr/")
                            && e.getName().endsWith(".class"))
                    .sorted(Comparator.comparing(ZipEntry::getName)).toList();
            if (classes.size() != 37) throw new IOException("Unexpected WebOSR class count: " + classes.size());
            for (ZipEntry entry : classes) {
                JarEntry copy = new JarEntry(entry.getName());
                copy.setTimeLocal(java.time.LocalDateTime.of(2000, 1, 1, 0, 0));
                target.putNextEntry(copy);
                try (InputStream in = zip.getInputStream(entry)) { in.transferTo(target); }
                target.closeEntry();
            }
            System.out.println("Extracted " + classes.size() + " original WebOSR classes (no Lunar client classes)");
        }
        Set<String> found = new java.util.HashSet<>();
        for (String archive : List.of("webosr-natives-x86-win.zip", "ul-natives-x86-win.zip", "ul-resources.zip")) {
            Path input = source.resolve(archive);
            manifest.add("source " + archive + " " + hash(input));
            try (ZipFile zip = new ZipFile(input.toFile())) {
                for (ZipEntry entry : zip.stream().sorted(Comparator.comparing(ZipEntry::getName)).toList()) {
                    String name = entry.getName();
                    if (entry.isDirectory()) continue;
                    // PE imports confirm this archive extra is not in the rendering DLL dependency closure.
                    if (name.equals("msvcp140_1.dll")) continue;
                    if (!DLLS.contains(name) && !RESOURCES.contains(name)) {
                        throw new IOException("Archive contains unexpected entry: " + archive + ":" + name);
                    }
                    if (!found.add(name)) throw new IOException("Duplicate runtime entry: " + name);
                    Path target = output.resolve(DLLS.contains(name) ? "natives/" + name : name);
                    Files.createDirectories(target.getParent());
                    try (InputStream in = zip.getInputStream(entry)) {
                        Files.copy(in, target, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                    }
                }
            }
        }
        if (found.size() != DLLS.size() + RESOURCES.size()) throw new IOException("Incomplete runtime archives");
        Files.deleteIfExists(output.resolve("natives/msvcp140_1.dll"));
        if (args.length >= 3) copyUi(Path.of(args[2]).toRealPath(), output.resolve("ui"));
        if (args.length == 4) {
            Files.createDirectories(output.resolve("translations"));
            for (String language : List.of("en_US.json", "ru_RU.json"))
                Files.copy(Path.of(args[3]).resolve(language), output.resolve("translations").resolve(language),
                        java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        }
        try (var files = Files.walk(output)) {
            for (Path file : files.filter(Files::isRegularFile).sorted(Comparator.comparing(
                    p -> output.relativize(p).toString().replace('\\', '/'))).toList()) {
                String relative = output.relativize(file).toString().replace('\\', '/');
                if (!relative.equals("SHA256SUMS")) manifest.add(hash(file) + "  " + relative);
            }
        }
        Files.writeString(output.resolve("SHA256SUMS"), String.join("\n", manifest) + "\n", StandardCharsets.UTF_8);
        System.out.println("Isolated runtime ready; SHA256SUMS records sources and output files.");
    }

    private static void copyUi(Path source, Path target) throws IOException {
        if (!Files.isRegularFile(source.resolve("index.html"))
                || !Files.isRegularFile(source.resolve("static/index.js"))) {
            throw new IOException("UI root must contain index.html and static/index.js");
        }
        try (var files = Files.walk(source)) {
            for (Path file : files.sorted().toList()) {
                if (Files.isSymbolicLink(file)) throw new IOException("UI symlink rejected: " + file);
                Path destination = target.resolve(source.relativize(file));
                if (Files.isDirectory(file, LinkOption.NOFOLLOW_LINKS)) Files.createDirectories(destination);
                else Files.copy(file, destination, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            }
        }
    }

    private static String hash(Path path) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        try (InputStream in = Files.newInputStream(path)) {
            byte[] buffer = new byte[65536];
            for (int n; (n = in.read(buffer)) >= 0;) digest.update(buffer, 0, n);
        }
        return HexFormat.of().formatHex(digest.digest());
    }
}
