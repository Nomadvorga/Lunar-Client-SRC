package lunardeobf;

import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Properties;

/** Settings from deobf.properties in the tool directory, overridden by command-line options. */
final class Config {
    final Path toolDir;
    Path jar;
    final Path work;
    final int threads;
    final String obfPattern;
    final List<String> jdkHomes;
    final List<Path> depDirs;
    final List<Path> classpath;
    final List<String> decompilers;
    final boolean readableNames;
    final boolean keepClasses;
    /** Fetch a JDK 17 when the JAR has classes of that age and no JDK that old is installed. */
    final boolean downloadJdk;

    private Config(Path toolDir, Properties p) {
        this.toolDir = toolDir;
        this.work = resolve(toolDir, p.getProperty("work", "work"));
        String jarSetting = p.getProperty("jar", "");
        Path found = null;
        List<Path> candidates = new ArrayList<>();
        if (!jarSetting.isBlank()) {
            candidates.add(resolve(toolDir, jarSetting));
        } else {
            candidates.add(toolDir.resolve("../../lunar-original.jar").normalize());
            candidates.add(toolDir.resolve("lunar-original.jar"));
            candidates.add(Path.of("lunar-original.jar").toAbsolutePath());
        }
        // A real JAR anywhere beats a Git LFS pointer in a better place.
        for (Path candidate : candidates) {
            if (Files.isRegularFile(candidate) && !Lfs.isPointer(candidate)) {
                found = candidate;
                break;
            }
        }
        for (Path candidate : candidates) {
            if (found == null && Files.isRegularFile(candidate)) {
                found = candidate;
            }
        }
        this.jar = found != null ? found : candidates.get(0);
        int cores = Runtime.getRuntime().availableProcessors();
        String threadSetting = p.getProperty("threads", "auto").trim();
        this.threads = threadSetting.equals("auto") ? Math.max(1, cores - 1) : Math.max(1, Integer.parseInt(threadSetting));
        this.obfPattern = p.getProperty("obfPattern", Names.DEFAULT_OBF_PATTERN).trim();
        this.jdkHomes = split(p.getProperty("jdks", ""));
        this.depDirs = new ArrayList<>();
        for (String dir : split(p.getProperty("deps", ""))) {
            depDirs.add(resolve(toolDir, dir));
        }
        this.classpath = new ArrayList<>();
        for (String entry : split(p.getProperty("classpath", ""))) {
            classpath.add(resolve(toolDir, entry));
        }
        this.decompilers = split(p.getProperty("decompilers", "vineflower,cfr").replace(',', ';'));
        this.readableNames = !p.getProperty("names", "readable").trim().equalsIgnoreCase("plain");
        this.keepClasses = Boolean.parseBoolean(p.getProperty("keepClasses", "false").trim());
        this.downloadJdk = !p.getProperty("jdkDownload", "auto").trim().equalsIgnoreCase("off");
    }

    static Config load(Path toolDir, Map<String, String> overrides) throws IOException {
        Properties p = new Properties();
        Path file = toolDir.resolve("deobf.properties");
        if (Files.isRegularFile(file)) {
            try (Reader in = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
                p.load(in);
            }
        }
        overrides.forEach(p::setProperty);
        return new Config(toolDir, p);
    }

    /**
     * Fails with an explanation when the input JAR is absent. A Git LFS pointer is replaced by the
     * real file, downloaded once into the tool directory.
     */
    void requireJar() throws IOException {
        if (!Files.isRegularFile(jar)) {
            throw new IOException("Input JAR not found: " + jar
                    + "\nPass it with --jar <path> or set jar= in deobf.properties.");
        }
        if (Lfs.isPointer(jar)) {
            Path target = toolDir.resolve(jar.getFileName().toString());
            if (target.equals(jar)) {
                target = toolDir.resolve("input-" + jar.getFileName());
            }
            System.out.println(jar + " is a Git LFS pointer; downloading the JAR itself to " + target + " ...");
            try {
                Lfs.fetch(jar, target);
            } catch (IOException e) {
                throw new IOException(jar + " is a Git LFS pointer, not the JAR itself, and downloading it failed: "
                        + e.getMessage() + "\nRun `git lfs pull --include " + jar.getFileName()
                        + "` in the repository, or pass the JAR with --jar <path>.");
            }
            jar = target;
        }
    }

    private static Path resolve(Path base, String value) {
        String trimmed = value.trim();
        if (trimmed.startsWith("~")) {
            trimmed = System.getProperty("user.home") + trimmed.substring(1);
        }
        Path path = Path.of(trimmed);
        return (path.isAbsolute() ? path : base.resolve(path)).normalize();
    }

    private static List<String> split(String value) {
        List<String> out = new ArrayList<>();
        for (String part : value.split("[;\\n]")) {
            if (!part.isBlank()) {
                out.add(part.trim());
            }
        }
        return out;
    }
}
