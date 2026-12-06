import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Pattern;

/** JDK-only source launcher. Audits local payload bytes without the original archive or game classes. */
public final class VerifyPortableImport {
    private static final Pattern FILE = Pattern.compile(
            "\\{\\s*\"source\"\\s*:\\s*\"([^\"]+)\",\\s*\"target\"\\s*:\\s*\"([^\"]+)\",\\s*\"sha256\"\\s*:\\s*\"([a-f0-9]{64})\",\\s*\"kind\"\\s*:\\s*\"(production|test|resource)\",\\s*\"module\"\\s*:\\s*\"([a-z0-9-]+)\"\\s*}");

    public static void main(String[] args) throws Exception {
        if (args.length != 1) throw new IllegalArgumentException("Expected Fabric project root");
        Path root = Path.of(args[0]).toAbsolutePath().normalize();
        Path imports = root.resolve("tools/inventory-pack/imports");
        Map<Path, String> verified = new LinkedHashMap<>();
        int manifests = 0;
        try (var paths = Files.list(imports)) {
            for (Path manifest : paths.filter(p -> p.toString().endsWith(".json")).sorted().toList()) {
                String json = Files.readString(manifest, StandardCharsets.UTF_8);
                if (!json.contains("\"sourcePayloadsModified\": false") || !json.contains("\"originalClassesIncluded\": false")) {
                    throw new IOException("Unqualified import declaration: " + manifest);
                }
                var matcher = FILE.matcher(json);
                int entries = 0;
                while (matcher.find()) {
                    String target = matcher.group(2), expected = matcher.group(3), kind = matcher.group(4);
                    if (target.contains("\\") || target.contains(":") || target.startsWith("/") || target.contains("../")) {
                        throw new IOException("Unsafe target: " + target);
                    }
                    if (kind.equals("production") && (!target.startsWith("src/main/java/dev/lunarmodules/") || !target.endsWith(".java"))) {
                        throw new IOException("Unexpected production input: " + target);
                    }
                    Path payload = root.resolve(target).normalize();
                    if (!payload.startsWith(root)) throw new IOException("Input leaves project: " + target);
                    String previous = verified.putIfAbsent(payload, expected);
                    if (previous != null && !previous.equals(expected)) throw new IOException("Conflicting import payload: " + target);
                    String actual = HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(payload)));
                    if (!actual.equals(expected)) throw new IOException("Imported payload SHA-256 mismatch: " + target);
                    entries++;
                }
                int declaredTargets = json.split("\"target\"\\s*:", -1).length - 1;
                if (entries == 0 || entries != declaredTargets) throw new IOException("Unparsed import entries: " + manifest);
                manifests++;
            }
        }
        if (manifests == 0) throw new IOException("No audited portable import manifests");
        try (var paths = Files.walk(root.resolve("src/main/java/dev/lunarmodules"))) {
            for (Path source : paths.filter(Files::isRegularFile).toList()) {
                if (!verified.containsKey(source)) throw new IOException("Unmanifested portable source: " + root.relativize(source));
            }
        }
        System.out.println("Portable import: " + manifests + " audited manifests, " + verified.size() + " byte-identical payloads PASS");
    }
}
