package lunardeobf;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** An installed JDK whose javac can rebuild classes. */
final class Jdk {
    final Path home;
    final int feature;

    private Jdk(Path home, int feature) {
        this.home = home;
        this.feature = feature;
    }

    private static final boolean WINDOWS = System.getProperty("os.name", "").toLowerCase().contains("win");

    Path java() {
        return home.resolve("bin").resolve(WINDOWS ? "java.exe" : "java");
    }

    Path javac() {
        return home.resolve("bin").resolve(WINDOWS ? "javac.exe" : "javac");
    }

    /** Whether this JDK's javac can target the given Java release. */
    boolean supports(int release) {
        if (release > feature) {
            return false;
        }
        if (feature <= 8) {
            return release >= 2;
        }
        if (feature <= 11) {
            return release >= 6;
        }
        if (feature <= 19) {
            return release >= 7;
        }
        return release >= 8;
    }

    /**
     * JDKs of one generation compile the same source to the same instructions; each step marks a
     * change in what javac emits: invokedynamic string concatenation (9), nest mates (11), the enum
     * $values() helper (15), interface owners for Object methods (18).
     */
    int generation() {
        return feature < 9 ? 0 : feature < 11 ? 1 : feature < 15 ? 2 : feature < 18 ? 3 : 4;
    }

    @Override public String toString() {
        return "JDK " + feature + " (" + home + ")";
    }

    static Jdk probe(Path home) {
        try {
            Path real = home.toRealPath();
            if (!Files.isRegularFile(real.resolve("bin").resolve(WINDOWS ? "javac.exe" : "javac"))) {
                return null;
            }
            Path release = real.resolve("release");
            if (!Files.isRegularFile(release)) {
                return null;
            }
            Matcher m = Pattern.compile("JAVA_VERSION=\"?([0-9]+)(?:\\.([0-9]+))?").matcher(Files.readString(release));
            if (!m.find()) {
                return null;
            }
            int first = Integer.parseInt(m.group(1));
            int feature = first == 1 && m.group(2) != null ? Integer.parseInt(m.group(2)) : first;
            return feature >= 8 ? new Jdk(real, feature) : null;
        } catch (IOException | RuntimeException e) {
            return null;
        }
    }

    static Jdk current() {
        Jdk jdk = probe(Path.of(System.getProperty("java.home")));
        if (jdk == null) {
            throw new IllegalStateException("This tool must run on a full JDK 17 or newer, not a JRE: "
                    + System.getProperty("java.home"));
        }
        return jdk;
    }

    /** Configured homes first, then the running JDK, JAVA_HOME and the usual install locations. */
    static List<Jdk> discover(List<String> configured) {
        List<Path> candidates = new ArrayList<>();
        for (String entry : configured) {
            if (!entry.isBlank()) {
                candidates.add(Path.of(entry.trim()));
            }
        }
        candidates.add(Path.of(System.getProperty("java.home")));
        String javaHome = System.getenv("JAVA_HOME");
        if (javaHome != null && !javaHome.isBlank()) {
            candidates.add(Path.of(javaHome));
        }
        String user = System.getProperty("user.home", "");
        List<String> roots = new ArrayList<>(List.of(
                user + "/.jdks", user + "/.gradle/jdks", user + "/.sdkman/candidates/java"));
        if (WINDOWS) {
            for (String base : new String[] {System.getenv("ProgramFiles"), System.getenv("ProgramFiles(x86)")}) {
                if (base != null) {
                    for (String vendor : new String[] {"Eclipse Adoptium", "Java", "Zulu", "Microsoft",
                            "Amazon Corretto", "BellSoft", "OpenJDK", "Eclipse Foundation", "AdoptOpenJDK"}) {
                        roots.add(base + "\\" + vendor);
                    }
                }
            }
        } else {
            roots.add("/Library/Java/JavaVirtualMachines");
            roots.add(user + "/Library/Java/JavaVirtualMachines");
            roots.add("/usr/lib/jvm");
            roots.add("/opt/homebrew/opt");
            roots.add("/usr/local/opt");
        }
        for (String root : roots) {
            Path dir = Path.of(root);
            if (!Files.isDirectory(dir)) {
                continue;
            }
            try (DirectoryStream<Path> children = Files.newDirectoryStream(dir)) {
                for (Path child : children) {
                    candidates.add(child);
                    candidates.add(child.resolve("Contents/Home"));
                    candidates.add(child.resolve("libexec/openjdk.jdk/Contents/Home"));
                }
            } catch (IOException ignored) {
                // An unreadable install directory only means fewer compilers to choose from.
            }
        }
        Map<Integer, Jdk> byFeature = new TreeMap<>();
        for (Path candidate : candidates) {
            Jdk jdk = probe(candidate);
            if (jdk != null) {
                byFeature.putIfAbsent(jdk.feature, jdk);
            }
        }
        return new ArrayList<>(byFeature.values());
    }

    /**
     * Compilers to try for a class of the given release, most likely original first: the oldest JDK
     * that can target it, then newer ones.
     */
    static List<Jdk> candidatesFor(List<Jdk> jdks, int release) {
        List<Jdk> out = new ArrayList<>();
        for (Jdk jdk : jdks) {
            if (jdk.supports(release)) {
                out.add(jdk);
            }
        }
        return out;
    }
}
