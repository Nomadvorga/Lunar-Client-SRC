import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.URI;
import java.net.URL;
import java.net.URLClassLoader;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.tools.JavaCompiler;
import javax.tools.ToolProvider;

/**
 * Starts the deobfuscator from source: fetches the pinned third-party JARs on first use, compiles
 * the tool when its sources changed, and runs it. Needs only a JDK 17 or newer.
 */
public final class Launcher {
    private static final String CENTRAL = "https://repo1.maven.org/maven2/";

    /** File name, path under Maven Central, SHA-256. */
    private static final String[][] LIBRARIES = {
        {"asm-9.11.1.jar", "org/ow2/asm/asm/9.11.1/", "ae4e6e10d59d0a1500317764b21881ad883f8550e33c66e6142f7032c6fb566c"},
        {"asm-tree-9.11.1.jar", "org/ow2/asm/asm-tree/9.11.1/", "2b15c3c1b288a9fad3bb2cd6d988ba9521554914ed1f2a2029141fa3f483154a"},
        {"asm-commons-9.11.1.jar", "org/ow2/asm/asm-commons/9.11.1/", "6a5095ec53726156a78b2cd2efd45bc4e877754eca7c234f61224a53d6bfa661"},
        {"asm-util-9.11.1.jar", "org/ow2/asm/asm-util/9.11.1/", "23fdffacdfc38f447cbd8b80e058f462451fa5d4709e437067d530fa6513579d"},
        {"asm-analysis-9.11.1.jar", "org/ow2/asm/asm-analysis/9.11.1/", "3a91769287d0a186333d6e384e5d4eec37e4b8f705dcf920ff4aea4cc452fac2"},
        {"vineflower-1.12.0.jar", "org/vineflower/vineflower/1.12.0/", "1dfcfe974395734fa467ce620661c7623d05ba83670de0529b1fbd63ff548b9d"},
        {"cfr-0.152.jar", "org/benf/cfr/0.152/", "f686e8f3ded377d7bc87d216a90e9e9512df4156e75b06c655a16648ae8765b2"},
    };

    public static void main(String[] args) throws Exception {
        if (Runtime.version().feature() < 17) {
            System.err.println("This tool needs JDK 17 or newer; this is Java " + Runtime.version().feature() + ".");
            System.exit(1);
        }
        String configured = System.getProperty("deobf.home");
        Path home = Path.of(configured == null ? "." : configured).toAbsolutePath().normalize();
        if (!Files.isDirectory(home.resolve("src"))) {
            System.err.println("Start the tool with deobf.cmd or deobf.sh; " + home + " is not its folder.");
            System.exit(1);
        }
        System.setProperty("deobf.home", home.toString());
        Path lib = home.resolve("lib");
        fetchLibraries(lib);
        Path classes = home.resolve("build").resolve("classes");
        compile(home, lib, classes);
        List<URL> urls = new ArrayList<>();
        urls.add(classes.toUri().toURL());
        for (String[] library : LIBRARIES) {
            if (library[0].startsWith("asm")) {
                urls.add(lib.resolve(library[0]).toUri().toURL());
            }
        }
        URLClassLoader loader = new URLClassLoader(urls.toArray(new URL[0]), Launcher.class.getClassLoader());
        Thread.currentThread().setContextClassLoader(loader);
        try {
            loader.loadClass("lunardeobf.Main").getMethod("main", String[].class).invoke(null, (Object) args);
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (cause instanceof Exception) {
                throw (Exception) cause;
            }
            throw e;
        }
    }

    private static void fetchLibraries(Path lib) throws Exception {
        Files.createDirectories(lib);
        HttpClient client = null;
        for (String[] library : LIBRARIES) {
            Path target = lib.resolve(library[0]);
            if (Files.isRegularFile(target)) {
                continue;
            }
            if (client == null) {
                client = HttpClient.newBuilder().followRedirects(HttpClient.Redirect.NORMAL)
                        .connectTimeout(Duration.ofSeconds(20)).build();
                System.out.println("First start: downloading the decompilers and ASM into " + lib);
            }
            Path part = lib.resolve(library[0] + ".part");
            String url = CENTRAL + library[1] + library[0];
            HttpResponse<Path> response;
            try {
                response = client.send(HttpRequest.newBuilder(URI.create(url)).timeout(Duration.ofMinutes(5)).build(),
                        HttpResponse.BodyHandlers.ofFile(part));
            } catch (IOException e) {
                throw new IOException("Could not download " + url + " (" + e.getMessage()
                        + "). Download it by hand into " + lib + " and start again.");
            }
            if (response.statusCode() != 200) {
                Files.deleteIfExists(part);
                throw new IOException("Could not download " + url + ": HTTP " + response.statusCode());
            }
            String actual = sha256(part);
            if (!actual.equals(library[2])) {
                Files.deleteIfExists(part);
                throw new IOException(library[0] + " has an unexpected checksum " + actual + "; refusing to use it.");
            }
            Files.move(part, target, StandardCopyOption.REPLACE_EXISTING);
        }
    }

    private static String sha256(Path file) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        try (InputStream in = Files.newInputStream(file)) {
            byte[] buffer = new byte[1 << 16];
            for (int n; (n = in.read(buffer)) > 0;) {
                digest.update(buffer, 0, n);
            }
        }
        StringBuilder hex = new StringBuilder();
        for (byte b : digest.digest()) {
            hex.append(String.format("%02x", b));
        }
        return hex.toString();
    }

    private static void compile(Path home, Path lib, Path classes) throws Exception {
        List<Path> sources;
        try (Stream<Path> walk = Files.walk(home.resolve("src"))) {
            sources = walk.filter(p -> p.toString().endsWith(".java")).sorted().collect(Collectors.toList());
        }
        Path stamp = classes.resolve(".built");
        long newest = 0;
        for (Path source : sources) {
            newest = Math.max(newest, Files.getLastModifiedTime(source).toMillis());
        }
        if (Files.isRegularFile(stamp) && Files.getLastModifiedTime(stamp).toMillis() >= newest) {
            return;
        }
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        if (compiler == null) {
            throw new IOException("This Java installation has no compiler. Install a full JDK 17 or newer, not a JRE.");
        }
        if (Files.isDirectory(classes)) {
            try (Stream<Path> walk = Files.walk(classes)) {
                for (Path path : walk.sorted(java.util.Comparator.reverseOrder()).collect(Collectors.toList())) {
                    Files.deleteIfExists(path);
                }
            }
        }
        Files.createDirectories(classes);
        List<String> arguments = new ArrayList<>(List.of("-nowarn", "-Xlint:none", "--release", "17", "-encoding", "UTF-8",
                "-d", classes.toString(), "-cp"));
        StringBuilder classpath = new StringBuilder();
        for (String[] library : LIBRARIES) {
            if (library[0].startsWith("asm")) {
                classpath.append(classpath.length() == 0 ? "" : File.pathSeparator).append(lib.resolve(library[0]));
            }
        }
        arguments.add(classpath.toString());
        for (Path source : sources) {
            arguments.add(source.toString());
        }
        if (compiler.run(null, null, null, arguments.toArray(new String[0])) != 0) {
            throw new IOException("The tool's own sources did not compile; see the messages above.");
        }
        Files.writeString(stamp, "");
    }
}
