import javax.tools.ToolProvider;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.JarOutputStream;

/** JDK 21-only launcher. Run from the project root; no Gradle/Loom launch configuration is used. */
public final class ProductionSmoke {
    private final Path project = Path.of("").toAbsolutePath().normalize();
    private final Path home = project.resolve("tools/production-smoke");
    private final Path cache = project.resolve(".gradle-user/caches");
    private final HttpClient http = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(30))
            .followRedirects(HttpClient.Redirect.NORMAL).build();
    private boolean offline;

    public static void main(String[] args) throws Exception {
        if (Runtime.version().feature() != 21) throw new IllegalStateException("Use JDK 21 (project .java-version)");
        ProductionSmoke smoke = new ProductionSmoke();
        if (Arrays.equals(args, new String[]{"--self-test"})) { smoke.selfTest(); return; }
        if (args.length == 0 || Arrays.asList(args).contains("--help")) {
            System.out.println("From project root: java tools/production-smoke/ProductionSmoke.java --jar build/libs/<remapped>.jar"
                    + " [--loader 0.19.5|0.16.10] [--mode transform|full] [--offline] [--timeout seconds] [--run-directory path]");
            return;
        }
        smoke.run(args);
    }

    private void run(String[] args) throws Exception {
        Map<String, String> options = new LinkedHashMap<>();
        for (int i = 0; i < args.length; i++) {
            if (args[i].equals("--offline")) { offline = true; continue; }
            if (!List.of("--jar", "--loader", "--mode", "--timeout", "--run-directory").contains(args[i]) || i + 1 == args.length)
                throw new IllegalArgumentException("Unknown or incomplete option: " + args[i]);
            if (options.put(args[i], args[++i]) != null) throw new IllegalArgumentException("Repeated option: " + args[i - 1]);
        }
        String mode = options.getOrDefault("--mode", "transform");
        require(List.of("transform", "full").contains(mode), "Mode must be transform or full");
        String loader = options.getOrDefault("--loader", "0.19.5");
        Map<String, Object> lock = object(Json.parse(Files.readString(home.resolve("inputs.lock.json"))));
        Map<String, Object> loaders = object(lock.get("loaders"));
        require(loaders.containsKey(loader), "Loader version is not pinned: " + loader);
        require(options.containsKey("--jar"), "Specify the remapped installing JAR with --jar");
        Path sourceJar = project.resolve(options.get("--jar")).normalize();
        checkArtifact(sourceJar);
        int timeout = timeoutSeconds(mode, options.get("--timeout"));

        Path run = options.containsKey("--run-directory") ? project.resolve(options.get("--run-directory")).normalize()
                : home.resolve("run/" + loader + "/" + mode);
        if (options.containsKey("--run-directory")) {
            require(run.startsWith(home.resolve("run")), "Custom smoke run must stay inside tools/production-smoke/run");
            require(!Files.exists(run), "Custom smoke run already exists; choose a fresh directory: " + run);
        }
        Path game = run.resolve("game");
        Files.createDirectories(run);
        // This exact, synthetic directory is the only directory ever recursively removed.
        deleteTree(game);
        Files.createDirectories(game.resolve("mods"));
        Files.deleteIfExists(run.resolve("transform-result.json"));
        Files.deleteIfExists(run.resolve("result.json"));
        Path installed = game.resolve("mods/renderhud.jar");
        Files.copy(sourceJar, installed);
        String sha256 = hash(installed, "SHA-256");
        System.out.println("Installed " + sourceJar.getFileName() + " SHA-256=" + sha256);

        Map<String, Object> minecraftLock = object(lock.get("minecraft"));
        Path metadata = obtain(home.resolve("metadata/1.21.4.json"), text(minecraftLock, "url"),
                text(minecraftLock, "sha1"), List.of(cache.resolve("fabric-loom/1.21.4/mojang_minecraft_info.json")));
        Map<String, Object> minecraft = object(Json.parse(Files.readString(metadata)));
        require("1.21.4".equals(text(minecraft, "id")), "Wrong Minecraft metadata");
        List<Path> classpath = new ArrayList<>();
        List<String> fabricProvided = array(loaders.get(loader)).stream()
                .map(entry -> mavenIdentity(text(object(entry), "name"))).toList();
        Path loaderJar = null;
        for (Object entry : array(loaders.get(loader))) {
            Map<String, Object> lib = object(entry);
            Path jar = fabricLibrary(lib);
            classpath.add(jar);
            if (text(lib, "name").startsWith("net.fabricmc:fabric-loader:")) loaderJar = jar;
        }
        classpath.add(fabricLibrary(object(lock.get("intermediary"))));
        Path api = fabricLibrary(object(lock.get("fabricApi")));
        Files.copy(api, game.resolve("mods/fabric-api.jar"));
        for (Object entry : array(minecraft.get("libraries"))) {
            Map<String, Object> lib = object(entry);
            if (!allowed(lib)) continue;
            // Fabric's launcher profile overrides Mojang's older ASM; never include both versions.
            if (fabricProvided.contains(mavenIdentity(text(lib, "name")))) continue;
            Map<String, Object> artifact = object(object(lib.get("downloads")).get("artifact"));
            String relative = text(artifact, "path");
            classpath.add(obtain(libraryPath(relative), text(artifact, "url"), text(artifact, "sha1"),
                    moduleCandidates(text(lib, "name"))));
        }
        Map<String, Object> client = object(object(minecraft.get("downloads")).get("client"));
        Path official = obtain(libraryPath("com/mojang/minecraft/1.21.4/client.jar"), text(client, "url"),
                text(client, "sha1"), List.of(cache.resolve("fabric-loom/1.21.4/minecraft-client.jar")));
        try (JarFile jar = new JarFile(official.toFile())) {
            require(jar.getEntry("net/minecraft/client/main/Main.class") != null, "Not a Minecraft client JAR");
            require(jar.getEntry("net/minecraft/class_310.class") == null
                    && jar.getEntry("net/minecraft/client/MinecraftClient.class") == null, "Minecraft input must be official, not Loom remapped");
        }
        classpath.add(official);
        require(loaderJar != null, "Fabric Loader input missing");
        compileProbe(classpath, run, game.resolve("mods/production-smoke-probe.jar"));
        Path assets = home.resolve("libraries/assets");
        if (mode.equals("full")) provisionAssets(minecraft, assets);
        LocalAuthServices services = mode.equals("full") ? new LocalAuthServices() : null;
        try {
            List<String> launch = launchArguments(classpath, run, game, assets, installed, loader, mode, sha256,
                    text(object(minecraft.get("assetIndex")), "id"), services == null ? -1 : services.port());
            Files.writeString(run.resolve("launch.args"), String.join("\n", launch.stream().map(ProductionSmoke::argfileQuote).toList()) + "\n");
            Files.writeString(run.resolve("classpath.txt"), String.join("\n", classpath.stream().map(Path::toString).toList()) + "\n");
            Files.writeString(run.resolve("artifact.json"), Json.write(Map.of("source", sourceJar.toString(), "sha256", sha256,
                    "loader", loader, "minecraft", "1.21.4", "mode", mode)) + "\n");
            execute(run, game, mode, sha256, timeout);
        } finally {
            if (services != null) services.close();
        }
    }

    private Path fabricLibrary(Map<String, Object> lib) throws Exception {
        String relative = mavenPath(text(lib, "name"));
        return obtain(libraryPath(relative), "https://maven.fabricmc.net/" + relative,
                text(lib, "sha1"), moduleCandidates(text(lib, "name")));
    }

    private Path libraryPath(String relative) {
        Path libraries = home.resolve("libraries");
        Path path = libraries.resolve(relative).normalize();
        require(path.startsWith(libraries), "Library path escapes tools/production-smoke/libraries");
        return path;
    }

    private static String mavenPath(String coordinate) {
        String[] parts = coordinate.split(":");
        require(parts.length == 3 || parts.length == 4, "Invalid Maven coordinate: " + coordinate);
        return parts[0].replace('.', '/') + "/" + parts[1] + "/" + parts[2] + "/"
                + parts[1] + "-" + parts[2] + (parts.length == 4 ? "-" + parts[3] : "") + ".jar";
    }

    private static String mavenIdentity(String coordinate) {
        String[] parts = coordinate.split(":");
        return parts[0] + ":" + parts[1] + (parts.length == 4 ? ":" + parts[3] : "");
    }

    private List<Path> moduleCandidates(String coordinate) throws IOException {
        String[] parts = coordinate.split(":");
        Path version = cache.resolve("modules-2/files-2.1").resolve(parts[0]).resolve(parts[1]).resolve(parts[2]);
        String filename = Path.of(mavenPath(coordinate)).getFileName().toString();
        if (!Files.isDirectory(version)) return List.of();
        try (var dirs = Files.list(version)) {
            return dirs.sorted().map(dir -> dir.resolve(filename)).filter(Files::isRegularFile).toList();
        }
    }

    private Path obtain(Path destination, String url, String sha1, List<Path> candidates) throws Exception {
        require(sha1.matches("[0-9a-f]{40}"), "Missing/invalid pinned SHA-1 for " + url);
        if (Files.isRegularFile(destination) && hash(destination, "SHA-1").equals(sha1)) return destination;
        Files.createDirectories(destination.getParent());
        for (Path candidate : candidates) {
            if (Files.isRegularFile(candidate) && hash(candidate, "SHA-1").equals(sha1)) {
                Files.copy(candidate, destination, StandardCopyOption.REPLACE_EXISTING);
                return destination;
            }
        }
        if (offline) throw new IOException("Offline input missing or corrupt: " + destination + " (" + url + ")");
        require(URI.create(url).getScheme().equals("https"), "Downloads must use HTTPS");
        System.out.println("Download " + url);
        Path temporary = destination.resolveSibling(destination.getFileName() + ".part");
        try {
            var response = http.send(HttpRequest.newBuilder(URI.create(url)).timeout(Duration.ofMinutes(3))
                    .header("User-Agent", "RenderHUD-ProductionSmoke/1").GET().build(),
                    HttpResponse.BodyHandlers.ofFile(temporary));
            require(response.statusCode() == 200, "HTTP " + response.statusCode() + " for " + url);
            require(hash(temporary, "SHA-1").equals(sha1), "Checksum mismatch for " + url);
            Files.move(temporary, destination, StandardCopyOption.REPLACE_EXISTING);
        } finally { Files.deleteIfExists(temporary); }
        return destination;
    }

    private void provisionAssets(Map<String, Object> minecraft, Path assets) throws Exception {
        Map<String, Object> index = object(minecraft.get("assetIndex"));
        String id = text(index, "id");
        Path cachedIndexes = cache.resolve("fabric-loom/assets/indexes");
        Path file = obtain(assets.resolve("indexes/" + id + ".json"), text(index, "url"), text(index, "sha1"),
                List.of(cachedIndexes.resolve(id + ".json"), cachedIndexes.resolve("1.21.4-" + id + ".json")));
        Map<String, Object> objects = object(object(Json.parse(Files.readString(file))).get("objects"));
        for (Object value : objects.values()) {
            String hash = text(object(value), "hash");
            String relative = "objects/" + hash.substring(0, 2) + "/" + hash;
            obtain(assets.resolve(relative), "https://resources.download.minecraft.net/" + hash.substring(0, 2) + "/" + hash,
                    hash, List.of(cache.resolve("fabric-loom/assets/" + relative)));
        }
    }

    private void compileProbe(List<Path> classpath, Path run, Path output) throws Exception {
        Path classes = run.resolve("probe-classes");
        deleteTree(classes);
        Files.createDirectories(classes);
        int status = ToolProvider.getSystemJavaCompiler().run(null, null, null, "--release", "21", "-proc:none",
                "-classpath", String.join(File.pathSeparator, classpath.stream().map(Path::toString).toList()),
                "-d", classes.toString(), home.resolve("Probe.java").toString());
        require(status == 0, "Cannot compile production pre-launch probe");
        try (JarOutputStream jar = new JarOutputStream(Files.newOutputStream(output))) {
            jar.putNextEntry(new JarEntry("fabric.mod.json"));
            jar.write(("{\"schemaVersion\":1,\"id\":\"production_smoke_probe\",\"version\":\"1.0.0\","
                    + "\"environment\":\"client\",\"entrypoints\":{\"preLaunch\":[\"dev.renderhud.production.smoke.Probe\"]}}")
                    .getBytes(StandardCharsets.UTF_8));
            jar.closeEntry();
            jar.putNextEntry(new JarEntry("dev/renderhud/production/smoke/Probe.class"));
            Files.copy(classes.resolve("dev/renderhud/production/smoke/Probe.class"), jar);
            jar.closeEntry();
        }
    }

    private List<String> launchArguments(List<Path> classpath, Path run, Path game, Path assets, Path installed,
                                         String loader, String mode, String sha256, String assetIndex,
                                         int servicesPort) throws IOException {
        Path natives = run.resolve("natives");
        Files.createDirectories(natives);
        List<String> args = new ArrayList<>(List.of("-Xmx2G", "-XX:-CreateCoredumpOnCrash", "-Dfile.encoding=UTF-8",
                "-Dfabric.development=false", "-Dfabric.gameVersion=1.21.4", "-Dmixin.debug.verbose=true",
                "-Dproduction.smoke.mode=" + mode, "-Dproduction.smoke.loader=" + loader,
                "-Dproduction.smoke.artifact=" + installed, "-Dproduction.smoke.sha256=" + sha256,
                "-Dproduction.smoke.result=" + run.resolve("transform-result.json"),
                "-Djava.library.path=" + natives, "-Dorg.lwjgl.system.SharedLibraryExtractPath=" + natives,
                "-Djna.tmpdir=" + natives, "-Dio.netty.native.workdir=" + natives));
        if (mode.equals("full")) args.add("-Drenderhud.gameSmoke=true");
        if (osName().equals("osx")) args.add("-XstartOnFirstThread");
        args.addAll(List.of("-cp", String.join(File.pathSeparator, classpath.stream().map(Path::toString).toList()),
                "net.fabricmc.loader.impl.launch.knot.KnotClient"));
        if (servicesPort > 0) {
            // Keep the game smoke deterministic and local. Authlib otherwise
            // waits for Mojang session/key services before the local WebOSR menu
            // can be initialized.
            args.addAll(List.of("-Dminecraft.api.session.host=http://127.0.0.1:" + servicesPort,
                    "-Dminecraft.api.services.host=http://127.0.0.1:" + servicesPort));
        }
        args.addAll(List.of("--username", "MenuSmoke", "--version", "1.21.4",
                "--gameDir", game.toString(), "--assetsDir", assets.toString(), "--assetIndex", assetIndex,
                "--uuid", UUID.nameUUIDFromBytes("OfflinePlayer:MenuSmoke".getBytes(StandardCharsets.UTF_8)).toString(),
                "--accessToken", "0", "--userType", "legacy", "--versionType", "release", "--width", "1440", "--height", "900"));
        return args;
    }

    private void execute(Path run, Path game, String mode, String sha256, int timeout) throws Exception {
        Path log = run.resolve("console.log");
        String java = Path.of(System.getProperty("java.home"), "bin", osName().equals("windows") ? "java.exe" : "java").toString();
        ProcessBuilder builder = new ProcessBuilder(java, "@" + run.resolve("launch.args"));
        // A caller's dev launch flags must not silently turn this into a Loom/named launch.
        for (String key : List.of("JAVA_TOOL_OPTIONS", "JDK_JAVA_OPTIONS", "_JAVA_OPTIONS", "CLASSPATH"))
            builder.environment().remove(key);
        builder.directory(game.toFile()).redirectErrorStream(true).redirectOutput(log.toFile());
        System.out.println("Starting production Fabric " + mode + "; timeout=" + timeout
                + "s; log: " + project.relativize(log));
        Process process = builder.start();
        boolean exited;
        try { exited = process.waitFor(timeout, TimeUnit.SECONDS); }
        catch (InterruptedException interrupted) { stop(process); Thread.currentThread().interrupt(); throw interrupted; }
        if (!exited) {
            dumpThreads(process, run.resolve("thread-dump.txt"));
            stop(process);
        }
        boolean transformed = passed(run.resolve("transform-result.json"));
        boolean menu = !mode.equals("full") || menuPassed(game.resolve("menu-smoke"));
        boolean success = exited && process.exitValue() == 0 && transformed && menu;
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("passed", success);
        result.put("mode", mode);
        result.put("timeoutSeconds", timeout);
        result.put("artifactSha256", sha256);
        result.put("timedOut", !exited);
        result.put("exitCode", process.exitValue());
        result.put("productionTransformPassed", transformed);
        if (mode.equals("full")) result.put("menuSmokePassed", menu);
        Files.writeString(run.resolve("result.json"), Json.write(result) + "\n");
        System.out.println("PRODUCTION_SMOKE " + Json.write(result));
        if (!success) {
            List<String> lines = Files.readAllLines(log);
            lines.subList(Math.max(0, lines.size() - 70), lines.size()).forEach(System.out::println);
            throw new AssertionError("Production smoke failed; inspect " + project.relativize(log));
        }
    }

    private static void stop(Process process) throws InterruptedException {
        process.descendants().forEach(ProcessHandle::destroyForcibly);
        process.destroyForcibly();
        process.waitFor();
    }

    private static void dumpThreads(Process process, Path output) {
        try {
            Path jcmd = Path.of(System.getProperty("java.home"), "bin",
                    osName().equals("windows") ? "jcmd.exe" : "jcmd");
            Process dump = new ProcessBuilder(jcmd.toString(), Long.toString(process.pid()), "Thread.print", "-l")
                    .redirectErrorStream(true).redirectOutput(output.toFile()).start();
            dump.waitFor(15, TimeUnit.SECONDS);
            if (dump.isAlive()) dump.destroyForcibly();
        } catch (Exception failure) {
            try { Files.writeString(output, "Unable to collect thread dump: " + failure + "\n"); }
            catch (IOException ignored) { }
        }
    }

    /** Local auth/session responses keep the full smoke independent of Mojang services. */
    private static final class LocalAuthServices implements AutoCloseable {
        private final ServerSocket server;
        private final Thread acceptor;

        private LocalAuthServices() throws IOException {
            server = new ServerSocket(0, 16, InetAddress.getByName("127.0.0.1"));
            acceptor = new Thread(this::acceptLoop, "production-smoke-auth-services");
            acceptor.setDaemon(true);
            acceptor.start();
        }

        private int port() {
            return server.getLocalPort();
        }

        private void acceptLoop() {
            while (!server.isClosed()) {
                try (Socket socket = server.accept()) {
                    socket.setSoTimeout(2000);
                    respond(socket);
                } catch (IOException ignored) {
                    if (!server.isClosed()) {
                        // The child may close a connection before completing the
                        // handshake; the next request is still rejected locally.
                    }
                }
            }
        }

        private static void respond(Socket socket) throws IOException {
            InputStream input = socket.getInputStream();
            OutputStream output = socket.getOutputStream();
            String request = new String(readHeaders(input), StandardCharsets.ISO_8859_1);
            String line = request.lines().findFirst().orElse("");
            String target = line.startsWith("GET ") || line.startsWith("POST ")
                    ? line.substring(line.indexOf(' ') + 1, line.lastIndexOf(' ')) : "";
            boolean publicKeys = target.contains("/publickeys");
            boolean profile = target.contains("/session/minecraft/profile/");
            String body;
            if (publicKeys) {
                body = "{\"profilePropertyKeys\":[],\"playerCertificateKeys\":[]}";
            } else if (profile) {
                String id = target.substring(target.indexOf("/session/minecraft/profile/")
                        + "/session/minecraft/profile/".length());
                int query = id.indexOf('?');
                if (query >= 0) id = id.substring(0, query);
                body = "{\"id\":\"" + id + "\",\"name\":\"MenuSmoke\",\"properties\":[]}";
            } else {
                body = "{}";
            }
            byte[] payload = body.getBytes(StandardCharsets.UTF_8);
            String headers = "HTTP/1.1 200 OK\r\nContent-Type: application/json\r\nContent-Length: "
                    + payload.length + "\r\nConnection: close\r\n\r\n";
            output.write(headers.getBytes(StandardCharsets.ISO_8859_1));
            output.write(payload);
            output.flush();
        }

        private static byte[] readHeaders(InputStream input) throws IOException {
            var bytes = new java.io.ByteArrayOutputStream();
            int previous = -1;
            int current;
            while ((current = input.read()) >= 0) {
                bytes.write(current);
                if (previous == '\r' && current == '\n' && bytes.size() >= 4) {
                    byte[] data = bytes.toByteArray();
                    int size = data.length;
                    if (size >= 4 && data[size - 4] == '\r' && data[size - 3] == '\n') return data;
                }
                previous = current;
                if (bytes.size() > 16_384) throw new IOException("Oversized HTTP headers");
            }
            throw new IOException("Incomplete HTTP request");
        }

        @Override
        public void close() throws IOException {
            server.close();
            try {
                acceptor.join(1000);
            } catch (InterruptedException interrupted) {
                Thread.currentThread().interrupt();
            }
        }
    }

    private static boolean passed(Path result) throws IOException {
        return Files.isRegularFile(result) && Boolean.TRUE.equals(object(Json.parse(Files.readString(result))).get("passed"));
    }

    private static boolean menuPassed(Path output) throws IOException {
        if (!passed(output.resolve("result.json"))) return false;
        Map<String, Object> result = object(Json.parse(Files.readString(output.resolve("result.json"))));
        if (array(result.get("checks")).isEmpty()) return false;
        for (String name : List.of("01-main-menu.png", "02-language.png", "03-native-mods.png", "04-fps-settings.png",
                "06-editor.png", "07-editor-reopen.png")) {
            if (!Files.isRegularFile(output.resolve(name)) || Files.size(output.resolve(name)) == 0) return false;
        }
        return true;
    }

    private static void checkArtifact(Path artifact) throws IOException {
        require(Files.isRegularFile(artifact), "Installing JAR is missing: " + artifact);
        require(!artifact.getFileName().toString().endsWith("-sources.jar"), "Use remapJar output, not sources");
        try (JarFile jar = new JarFile(artifact.toFile())) {
            require(jar.getEntry("fabric.mod.json") != null, "No fabric.mod.json in artifact");
            Map<String, Object> mod = object(Json.parse(new String(jar.getInputStream(jar.getEntry("fabric.mod.json"))
                    .readAllBytes(), StandardCharsets.UTF_8)));
            require("renderhud".equals(text(mod, "id")), "Expected the renderhud installing JAR");
            JarEntry mixin = jar.getJarEntry("dev/renderhud/client/mixin/TitleScreenMixin.class");
            require(mixin != null, "TitleScreenMixin is missing from artifact");
            String bytecode = new String(jar.getInputStream(mixin).readAllBytes(), StandardCharsets.ISO_8859_1);
            require(bytecode.contains("net/minecraft/class_310")
                    && !bytecode.contains("net/minecraft/client/MinecraftClient"), "Artifact is named/dev bytecode; use remapJar output");
        }
    }

    private static String hash(Path path, String algorithm) throws Exception {
        MessageDigest digest = MessageDigest.getInstance(algorithm);
        try (var input = Files.newInputStream(path)) {
            byte[] buffer = new byte[65536];
            for (int count; (count = input.read(buffer)) != -1;) digest.update(buffer, 0, count);
        }
        return HexFormat.of().formatHex(digest.digest());
    }

    private static boolean allowed(Map<String, Object> library) {
        if (!library.containsKey("rules")) return true;
        boolean allowed = false;
        for (Object value : array(library.get("rules"))) {
            Map<String, Object> rule = object(value);
            // No optional launcher features (demo/quick play) are enabled in this instance.
            boolean matches = !rule.containsKey("features");
            if (rule.containsKey("os")) {
                Map<String, Object> os = object(rule.get("os"));
                if (os.containsKey("name")) matches &= osName().equals(text(os, "name"));
                if (os.containsKey("arch")) matches &= System.getProperty("os.arch").matches(text(os, "arch"));
                if (os.containsKey("version")) matches &= System.getProperty("os.version").matches(text(os, "version"));
            }
            if (matches) allowed = "allow".equals(text(rule, "action"));
        }
        return allowed;
    }

    private static String osName() {
        String name = System.getProperty("os.name").toLowerCase(Locale.ROOT);
        return name.contains("win") ? "windows" : name.contains("mac") ? "osx" : "linux";
    }

    private static String argfileQuote(String arg) {
        return "\"" + arg.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "\\r") + "\"";
    }

    private static int timeoutSeconds(String mode, String override) {
        if (override == null) return mode.equals("full") ? 300 : 120;
        try {
            int timeout = Integer.parseInt(override);
            require(timeout > 0, "Timeout must be a positive integer number of seconds");
            return timeout;
        } catch (NumberFormatException invalid) {
            throw new IllegalArgumentException("Timeout must be a positive integer number of seconds", invalid);
        }
    }

    private static void deleteTree(Path root) throws IOException {
        if (!Files.exists(root)) return;
        try (var paths = Files.walk(root)) {
            for (Path path : paths.sorted(Comparator.reverseOrder()).toList()) Files.delete(path);
        }
    }

    private static void require(boolean condition, String message) {
        if (!condition) throw new IllegalArgumentException(message);
    }

    @SuppressWarnings("unchecked")
    private static Map<String, Object> object(Object value) {
        require(value instanceof Map, "Expected a JSON object");
        return (Map<String, Object>) value;
    }

    @SuppressWarnings("unchecked")
    private static List<Object> array(Object value) {
        require(value instanceof List, "Expected a JSON array");
        return (List<Object>) value;
    }

    private static String text(Map<String, Object> value, String key) {
        require(value.get(key) instanceof String, "Missing string field: " + key);
        return (String) value.get(key);
    }

    private void selfTest() throws Exception {
        offline = true;
        Path root = home.resolve("self-test");
        deleteTree(root);
        Files.createDirectories(root);
        require(timeoutSeconds("transform", null) == 120, "Transform timeout default changed");
        require(timeoutSeconds("full", null) == 300, "Full timeout default changed");
        require(timeoutSeconds("full", "600") == 600 && timeoutSeconds("transform", "1") == 1,
                "Explicit timeout override ignored");
        for (String invalid : List.of("0", "-1", "", "abc", "1.5", "2147483648")) {
            boolean invalidTimeout = false;
            try { timeoutSeconds("full", invalid); }
            catch (IllegalArgumentException expected) { invalidTimeout = true; }
            require(invalidTimeout, "Invalid timeout accepted: " + invalid);
        }
        Map<String, Object> sample = object(Json.parse("{\"path\":\"space \\\\ \\\" \\u0041\",\"ok\":true,\"n\":null,\"a\":[1,-2.5e2]}"));
        require(object(Json.parse(Json.write(sample))).equals(sample), "JSON round trip failed");
        boolean rejected = false;
        try { Json.parse("{} garbage"); } catch (IllegalArgumentException expected) { rejected = true; }
        require(rejected, "JSON parser accepted trailing input");
        require(allowed(Map.of()), "Unconditional library rejected");
        require(!allowed(Map.of("rules", List.of(Map.of("action", "allow"), Map.of("action", "disallow")))), "Rules ignored final deny");
        require(allowed(Map.of("rules", List.of(Map.of("action", "disallow"), Map.of("action", "allow")))), "Rules ignored final allow");
        require(mavenPath("org.lwjgl:lwjgl:3.3.3:natives-linux").endsWith("lwjgl-3.3.3-natives-linux.jar"), "Classifier path failed");
        require(mavenIdentity("org.ow2.asm:asm:9.6").equals(mavenIdentity("org.ow2.asm:asm:9.10.1")), "Fabric ASM override failed");
        require(!mavenIdentity("org.lwjgl:lwjgl:3.3.3").equals(mavenIdentity("org.lwjgl:lwjgl:3.3.3:natives-linux")), "Natives lost to dependency override");
        Path candidate = root.resolve("cached.jar");
        Files.writeString(candidate, "known local input");
        var timestamp = Files.getLastModifiedTime(candidate);
        String checksum = hash(candidate, "SHA-1");
        Path copied = root.resolve("libraries/copy.jar");
        obtain(copied, "https://example.invalid/unused", checksum, List.of(candidate));
        require(hash(copied, "SHA-1").equals(checksum), "Offline copy failed");
        require(Files.getLastModifiedTime(candidate).equals(timestamp), "Original cache was modified");
        Files.writeString(copied, "corrupted");
        rejected = false;
        try { obtain(copied, "https://example.invalid/unused", checksum, List.of()); }
        catch (IOException expected) { rejected = true; }
        require(rejected, "Offline corrupt dependency accepted");
        // Exercise actual JDK argument-file decoding, including spaces, quotes, #, and backslashes.
        String property = "space # quoted \" and backslash \\ end";
        Path arguments = root.resolve("quoted args.txt");
        Files.writeString(arguments, argfileQuote("-Dproduction.test=" + property) + "\n-XshowSettings:properties\n-version\n");
        Path log = root.resolve("argfile.log");
        Process process = new ProcessBuilder(Path.of(System.getProperty("java.home"), "bin", "java").toString(), "@" + arguments)
                .redirectErrorStream(true).redirectOutput(log.toFile()).start();
        require(process.waitFor() == 0 && Files.readString(log).contains("production.test = " + property), "JDK argfile quoting failed");
        require(!passed(root.resolve("absent.json")), "Missing result was accepted");
        Files.writeString(root.resolve("result.json"), "{\"passed\":true,\"checks\":[\"test\"]}");
        require(!menuPassed(root), "Full smoke accepted missing screenshots");
        try (LocalAuthServices services = new LocalAuthServices();
             Socket socket = new Socket("127.0.0.1", services.port())) {
            socket.setSoTimeout(1000);
            socket.getOutputStream().write("GET /publickeys HTTP/1.1\r\nHost: localhost\r\n\r\n"
                    .getBytes(StandardCharsets.ISO_8859_1));
            require(new String(socket.getInputStream().readAllBytes(), StandardCharsets.ISO_8859_1)
                            .contains("profilePropertyKeys"),
                    "Local auth services response failed");
        }
        System.out.println("Production smoke helper self-tests passed (timeout defaults/overrides/bounds, JSON, OS rules, offline checksums/cache preservation, JDK argfile, result evidence, local auth services)");
    }

    /** Minimal JSON codec for public launcher metadata; no third-party/bootstrap dependency. */
    private static final class Json {
        private final String source;
        private int position;
        private Json(String source) { this.source = source; }

        static Object parse(String source) {
            Json parser = new Json(source);
            Object value = parser.value();
            parser.space();
            require(parser.position == source.length(), "Trailing JSON input");
            return value;
        }

        private void space() {
            while (position < source.length() && Character.isWhitespace(source.charAt(position))) position++;
        }

        private char take() {
            require(position < source.length(), "Unexpected end of JSON");
            return source.charAt(position++);
        }

        private Object value() {
            space();
            char token = take();
            if (token == '"') return string();
            if (token == '{') {
                Map<String, Object> map = new LinkedHashMap<>();
                space();
                if (source.charAt(position) == '}') { position++; return map; }
                do {
                    space(); require(take() == '"', "Expected JSON key");
                    String key = string(); space(); require(take() == ':', "Expected colon");
                    map.put(key, value()); space(); token = take();
                } while (token == ',');
                require(token == '}', "Expected closing object");
                return map;
            }
            if (token == '[') {
                List<Object> list = new ArrayList<>();
                space();
                if (source.charAt(position) == ']') { position++; return list; }
                do { list.add(value()); space(); token = take(); } while (token == ',');
                require(token == ']', "Expected closing array");
                return list;
            }
            for (String literal : List.of("true", "false", "null")) {
                if (token == literal.charAt(0)) {
                    require(source.startsWith(literal, position - 1), "Invalid literal");
                    position += literal.length() - 1;
                    return literal.equals("null") ? null : Boolean.valueOf(literal);
                }
            }
            int start = position - 1;
            while (position < source.length() && "0123456789.eE+-".indexOf(source.charAt(position)) >= 0) position++;
            return Double.valueOf(source.substring(start, position));
        }

        private String string() {
            StringBuilder value = new StringBuilder();
            for (char token; (token = take()) != '"';) {
                if (token != '\\') { value.append(token); continue; }
                char escape = take();
                value.append(switch (escape) {
                    case '"', '\\', '/' -> escape;
                    case 'b' -> '\b'; case 'f' -> '\f'; case 'n' -> '\n'; case 'r' -> '\r'; case 't' -> '\t';
                    case 'u' -> { char unicode = (char) Integer.parseInt(source.substring(position, position + 4), 16); position += 4; yield unicode; }
                    default -> throw new IllegalArgumentException("Invalid JSON escape");
                });
            }
            return value.toString();
        }

        static String write(Object value) {
            if (value == null) return "null";
            if (value instanceof String string) return "\"" + string.replace("\\", "\\\\").replace("\"", "\\\"")
                    .replace("\n", "\\n").replace("\r", "\\r").replace("\t", "\\t") + "\"";
            if (value instanceof Map<?, ?> map) return "{" + String.join(",", map.entrySet().stream()
                    .map(entry -> write(entry.getKey().toString()) + ":" + write(entry.getValue())).toList()) + "}";
            if (value instanceof List<?> list) return "[" + String.join(",", list.stream().map(Json::write).toList()) + "]";
            return value.toString();
        }
    }
}
