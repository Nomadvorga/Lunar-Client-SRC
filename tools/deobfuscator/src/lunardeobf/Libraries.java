package lunardeobf;

import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.net.http.HttpClient;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.objectweb.asm.tree.ClassNode;

/**
 * Confirms bundled third-party classes without decompiling them: a class that equals the class of
 * the same name in a published release is that library's code, and its real source is public.
 *
 * <p>Releases come from the META-INF/maven entries the JAR still carries and from libraries.txt in
 * the tool directory (one group:artifact:version per line) for libraries bundled without them. The
 * comparison is the same one used for rebuilt classes.
 */
final class Libraries {
    private Libraries() {
    }

    static void match(Pipeline p) throws IOException {
        Map<String, String> coordinates = new LinkedHashMap<>();
        try (ZipFile zip = new ZipFile(p.config.jar.toFile())) {
            for (Enumeration<? extends ZipEntry> e = zip.entries(); e.hasMoreElements();) {
                ZipEntry entry = e.nextElement();
                if (entry.getName().startsWith("META-INF/maven/") && entry.getName().endsWith("/pom.properties")) {
                    Properties pom = new Properties();
                    try (InputStream in = zip.getInputStream(entry)) {
                        pom.load(new StringReader(new String(in.readAllBytes(), StandardCharsets.UTF_8)));
                    }
                    String group = pom.getProperty("groupId");
                    String artifact = pom.getProperty("artifactId");
                    String version = pom.getProperty("version");
                    if (group != null && artifact != null && version != null) {
                        coordinates.put(group.trim() + ":" + artifact.trim() + ":" + version.trim(), "https://repo1.maven.org/maven2");
                    }
                }
            }
        }
        Path extra = p.config.toolDir.resolve("libraries.txt");
        if (Files.isRegularFile(extra)) {
            for (String line : Files.readAllLines(extra, StandardCharsets.UTF_8)) {
                String[] parts = line.trim().split("\\s+");
                if (!line.isBlank() && !line.startsWith("#") && parts[0].split(":").length == 3) {
                    coordinates.put(parts[0], parts.length > 1 ? parts[1] : "https://repo1.maven.org/maven2");
                }
            }
        }
        p.out.accept("Comparing bundled classes with " + coordinates.size() + " published library releases...");
        HttpClient client = HttpClient.newBuilder().followRedirects(HttpClient.Redirect.NORMAL)
                .connectTimeout(Duration.ofSeconds(15)).build();
        Path cache = p.config.work.resolve("maven");
        /** Original class name to the library release it equals. */
        Map<String, String> identical = new HashMap<>();
        for (Map.Entry<String, String> coordinate : coordinates.entrySet()) {
            String[] gav = coordinate.getKey().split(":");
            String fileName = gav[1] + "-" + gav[2] + ".jar";
            Path jar = cache.resolve(fileName);
            if (!Files.isRegularFile(jar)) {
                String url = coordinate.getValue() + "/" + gav[0].replace('.', '/') + "/" + gav[1] + "/" + gav[2] + "/" + fileName;
                try {
                    Deps.fetch(client, url, jar);
                } catch (IOException e) {
                    p.out.accept(String.format("  %-58s not available (%s)", coordinate.getKey(), e.getMessage()));
                    continue;
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new IOException("interrupted");
                }
            }
            int present = 0;
            int same = 0;
            try (ZipFile zip = new ZipFile(jar.toFile())) {
                for (Enumeration<? extends ZipEntry> e = zip.entries(); e.hasMoreElements();) {
                    ZipEntry entry = e.nextElement();
                    String name = entry.getName();
                    if (!name.endsWith(".class") || name.startsWith("META-INF/")) {
                        continue;
                    }
                    String className = name.substring(0, name.length() - 6);
                    byte[] bundled = p.index.bytes(className);
                    if (bundled == null) {
                        continue;
                    }
                    present++;
                    try (InputStream in = zip.getInputStream(entry)) {
                        ClassNode a = ClassDiff.read(bundled);
                        ClassNode b = ClassDiff.read(in.readAllBytes());
                        if (ClassDiff.compare(Map.of(a.name, a), Map.of(b.name, b), p.lax).matches()) {
                            same++;
                            identical.putIfAbsent(className, coordinate.getKey());
                        }
                    } catch (RuntimeException bad) {
                        // A class file ASM cannot read is simply not confirmed.
                    }
                }
            }
            p.out.accept(String.format("  %-58s %,5d of %,5d bundled classes identical", coordinate.getKey(), same, present));
        }
        int units = 0;
        int classes = 0;
        for (Ledger.Entry entry : p.ledger.entries.values()) {
            if (entry.status == Ledger.Status.VERIFIED) {
                continue;
            }
            List<String> members = p.units.get(entry.unit);
            String release = identical.get(members.get(0));
            boolean all = release != null;
            for (String member : members) {
                all &= release != null && release.equals(identical.get(member));
            }
            if (all) {
                entry.status = Ledger.Status.LIBRARY;
                entry.source = release;
                entry.compiler = entry.tolerated = entry.reason = entry.detail = "";
                units++;
                classes += entry.classes;
            }
        }
        p.ledger.save(p.ledgerFile());
        List<String> lines = new ArrayList<>();
        lines.add(String.format("%,d classes in %,d units are identical to published library code.", classes, units));
        lines.forEach(p.out);
    }
}
