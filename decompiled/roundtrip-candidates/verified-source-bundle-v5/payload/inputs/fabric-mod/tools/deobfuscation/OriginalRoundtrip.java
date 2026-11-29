/* Bounded original-name source -> javac -> unchanged strict class verifier. JDK 17+. */
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.jar.*;
import javax.tools.ToolProvider;

public final class OriginalRoundtrip {
    private static final String SCHEMA = "original-roundtrip-batch-v1";
    private static final String VERIFIER = "fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java";
    private static final String COMPILER_WORKER = "fabric-mod/tools/deobfuscation/OriginalSourceCompiler.java";
    private static final boolean WINDOWS = System.getProperty("os.name").startsWith("Windows");

    public static void main(String[] args) {
        try {
            Map<String, String> options = options(args);
            Path workspace = Path.of(options.getOrDefault("--workspace-root", "..")).toRealPath();
            if (options.containsKey("--self-test")) {
                selfTest(workspace);
                return;
            }
            Path manifest = requiredPath(options, "--manifest");
            Path output = requiredPath(options, "--output");
            Path javac = Path.of(options.getOrDefault("--javac", executable("javac").toString())).toRealPath();
            int timeout = Integer.parseInt(options.getOrDefault("--timeout-seconds", "180"));
            require(timeout >= 1 && timeout <= 900, "timeout must be between 1 and 900 seconds");
            Map<String, Object> result = run(workspace, manifest, output, javac, timeout);
            System.out.println(result.get("batch") + ": " + result.get("status"));
            System.exit("STRUCTURAL_MATCH".equals(result.get("status")) ? 0 : 1);
        } catch (Exception e) {
            System.err.println("OriginalRoundtrip: " + e.getMessage());
            System.exit(2);
        }
    }

    private static Map<String, String> options(String[] args) {
        Set<String> allowed = Set.of("--workspace-root", "--manifest", "--output", "--javac", "--timeout-seconds", "--self-test");
        Map<String, String> result = new LinkedHashMap<>();
        for (int i = 0; i < args.length; i++) {
            String key = args[i];
            require(allowed.contains(key), "unknown option: " + key);
            String value = key.equals("--self-test") ? "true" : (++i < args.length ? args[i] : null);
            require(value != null && !value.startsWith("--"), "missing value: " + key);
            require(result.putIfAbsent(key, value) == null, "duplicate option: " + key);
        }
        return result;
    }

    private static Path requiredPath(Map<String, String> args, String key) {
        require(args.containsKey(key), "required: " + key);
        return Path.of(args.get(key)).toAbsolutePath().normalize();
    }

    private static Map<String, Object> run(Path workspace, Path manifestPath, Path outputPath,
                                            Path javac, int timeout) throws Exception {
        workspace = workspace.toRealPath();
        Path manifest = inside(workspace, manifestPath, true);
        require(Files.isRegularFile(manifest), "manifest is not a regular file");
        Map<String, Object> batch = object(new Json(Files.readString(manifest)).parse());
        require(SCHEMA.equals(batch.get("schema")), "unexpected manifest schema");
        String id = string(batch.get("id"));
        require(id.matches("[a-z][a-z0-9-]{0,63}"), "invalid batch id");
        int release = integer(batch.get("release"));
        require(release >= 7 && release <= Runtime.version().feature(), "unsupported Java release");
        Path sourceRoot = relative(workspace, string(batch.get("sourceRoot")), true);
        require(Files.isDirectory(sourceRoot), "sourceRoot is not a directory");
        List<String> sourceNames = strings(batch.get("sources"));
        require(!sourceNames.isEmpty() && sourceNames.size() <= 512, "select 1..512 explicit sources");
        Path original = relative(workspace, "lunar-original.jar", true);
        Path verifier = relative(workspace, VERIFIER, true);
        List<Path> sources = new ArrayList<>();
        Set<Path> seen = new HashSet<>();
        for (String source : sourceNames) {
            Path file = relative(sourceRoot, source, true);
            require(file.toString().endsWith(".java") && Files.isRegularFile(file), "not a Java source: " + source);
            require(seen.add(file), "duplicate source: " + source);
            sources.add(file);
        }
        List<Path> classpath = new ArrayList<>();
        for (String value : strings(batch.get("classpath"))) {
            Path file = relative(workspace, value, true);
            require(Files.isRegularFile(file) && file.toString().endsWith(".jar"), "classpath requires existing JARs: " + value);
            require(!classpath.contains(file), "duplicate classpath entry: " + value);
            classpath.add(file);
        }
        require(classpath.contains(original), "classpath must explicitly include lunar-original.jar");
        List<String> hidden = batch.containsKey("hiddenClasspathClasses") ? strings(batch.get("hiddenClasspathClasses")) : List.of();
        require(hidden.size() <= 128 && new HashSet<>(hidden).size() == hidden.size(), "duplicate or excessive classpath exclusions");
        try (JarFile jar = new JarFile(original.toFile())) {
            for (String name : hidden) {
                require(name.matches("[A-Za-z_$][A-Za-z0-9_$]*(\\.[A-Za-z_$][A-Za-z0-9_$]*)*"), "invalid excluded binary name: " + name);
                require(jar.getJarEntry(name.replace('.', '/') + ".class") != null, "excluded class is absent from original JAR: " + name);
            }
        }
        require(Files.isRegularFile(javac), "javac is not a regular file");
        Path output = inside(workspace, outputPath, false);
        Path build = workspace.resolve("fabric-mod/build").normalize();
        require(output.startsWith(build) && !output.equals(build), "output must be a new directory below fabric-mod/build");
        List<Path> inputs = new ArrayList<>(List.of(manifest, original, verifier));
        inputs.addAll(sources);
        inputs.addAll(classpath);
        Path worker = null;
        if (!hidden.isEmpty()) {
            worker = relative(workspace, COMPILER_WORKER, true);
            inputs.add(worker);
        }
        for (Path input : inputs) require(!input.startsWith(output) && !output.startsWith(input), "output overlaps input: " + input);
        require(!sourceRoot.startsWith(output) && !output.startsWith(sourceRoot), "output overlaps source tree");
        if (Files.exists(output)) {
            require(Files.isDirectory(output), "output exists and is not a directory");
            try (var children = Files.list(output)) {
                require(children.findAny().isEmpty(), "output must be empty; choose a fresh directory");
            }
        }
        Map<Path, String> hashes = new LinkedHashMap<>();
        for (Path input : inputs) hashes.putIfAbsent(input, sha256(input));
        String compilerHash = sha256(javac);
        Files.createDirectories(output);
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("schema", "original-roundtrip-result-v1");
        result.put("batch", id);
        result.put("release", release);
        result.put("status", "TOOL_ERROR");
        result.put("whole_client_parity", false);
        result.put("source_text_identity_proven", false);
        result.put("runtime_tested", false);
        result.put("hidden_classpath_classes", hidden);
        result.put("classfile_rewriting", false);
        result.put("original_jar_sha256", hashes.get(original));
        result.put("compiler_launcher_sha256", compilerHash);
        Path reportRoot = workspace;
        result.put("inputs", hashes.entrySet().stream().map(e -> Map.of("path", slash(reportRoot.relativize(e.getKey())), "sha256", e.getValue())).toList());
        try {
            int versionExit = process(List.of(javac.toString(), "-version"), workspace, output.resolve("javac-version.log"), timeout);
            String version = Files.readString(output.resolve("javac-version.log")).trim();
            result.put("compiler_version", version);
            require(versionExit == 0, "cannot determine compiler version");
            String number = version.replaceFirst("(?s)^.*?javac\\s+", "").split("[.\\s+-]", 2)[0];
            int major = number.equals("1") ? 8 : Integer.parseInt(number);
            require(major >= release && major >= 8, "compiler cannot target requested release");
            Path classes = Files.createDirectory(output.resolve("classes"));
            Path emptySource = Files.createDirectory(output.resolve("empty-sourcepath"));
            List<String> compilerArgs = new ArrayList<>(List.of("-J-Xmx768m", "-proc:none", "-implicit:none", "-encoding", "UTF-8", "-g:none"));
            if (major == 8) compilerArgs.addAll(List.of("-source", Integer.toString(release), "-target", Integer.toString(release)));
            else compilerArgs.addAll(List.of("--release", Integer.toString(release)));
            compilerArgs.addAll(List.of("-sourcepath", emptySource.toString(), "-classpath", String.join(File.pathSeparator, classpath.stream().map(Path::toString).toList()), "-d", classes.toString()));
            compilerArgs.addAll(sources.stream().map(Path::toString).toList());
            // Launcher flags cannot go in javac argument files.
            compilerArgs.remove(0);
            Path argfile = output.resolve("compiler.args");
            Files.writeString(argfile, String.join(System.lineSeparator(), compilerArgs.stream().map(OriginalRoundtrip::argument).toList()) + System.lineSeparator());
            List<String> compile;
            if (hidden.isEmpty()) compile = List.of(javac.toString(), "-J-Xmx768m", "@" + argfile);
            else {
                Path workerClasses = Files.createDirectory(output.resolve("compiler-worker-classes"));
                int workerExit;
                try (OutputStream log = Files.newOutputStream(output.resolve("compiler-worker-build.log"))) {
                    workerExit = ToolProvider.getSystemJavaCompiler().run(null, log, log, "--release", "8", "-proc:none", "-implicit:none", "-encoding", "UTF-8", "-d", workerClasses.toString(), worker.toString());
                }
                require(workerExit == 0, "compiler worker did not compile");
                Path rawArguments = output.resolve("compiler-worker.args");
                Files.writeString(rawArguments, String.join(String.valueOf((char)0), compilerArgs), StandardCharsets.UTF_8);
                Path compilerJava = javac.resolveSibling("java" + (WINDOWS ? ".exe" : ""));
                require(Files.isRegularFile(compilerJava), "java launcher missing beside selected javac");
                result.put("compiler_java_launcher_sha256", sha256(compilerJava));
                compile = List.of(compilerJava.toString(), "-Xmx768m", "-cp", workerClasses.toString(), "OriginalSourceCompiler", "--arguments", rawArguments.toString(), "--source-count", Integer.toString(sources.size()), "--hidden-classes", String.join(",", hidden));
            }
            result.put("compiler_command", compile);
            int compileExit = process(compile, workspace, output.resolve("compile.log"), timeout);
            result.put("compile_exit", compileExit);
            List<String> generated;
            try (var paths = Files.walk(classes)) {
                generated = paths.filter(p -> Files.isRegularFile(p) && p.toString().endsWith(".class")).map(p -> slash(classes.relativize(p))).sorted().toList();
            }
            result.put("generated_class_entries", generated);
            if (compileExit != 0) result.put("status", "COMPILE_FAILED");
            else {
                Path verifierClasses = Files.createDirectory(output.resolve("verifier-classes"));
                var compiler = ToolProvider.getSystemJavaCompiler();
                require(compiler != null, "a full JDK is required for the strict verifier");
                int verifierCompile;
                try (OutputStream log = Files.newOutputStream(output.resolve("verifier-compile.log"))) {
                    verifierCompile = compiler.run(null, log, log, "-proc:none", "-implicit:none", "-encoding", "UTF-8", "-d", verifierClasses.toString(), verifier.toString());
                }
                require(verifierCompile == 0, "strict verifier did not compile; see verifier-compile.log");
                List<String> compare = List.of(executable("java").toString(), "-Xmx768m", "-cp", verifierClasses.toString(), "RecoveredClassVerifier", "--original", original.toString(), "--recompiled", classes.toString(), "--output", output.resolve("class-equivalence.json").toString());
                result.put("verifier_command", compare);
                int compareExit = process(compare, workspace, output.resolve("class-equivalence.log"), timeout);
                result.put("verification_exit", compareExit);
                Path comparison = output.resolve("class-equivalence.json");
                if (Files.isRegularFile(comparison)) {
                    Map<String, Object> strict = object(new Json(Files.readString(comparison)).parse());
                    for (String key : List.of("policy", "selected", "matched", "mismatched", "original_missing", "unresolved", "original_only_count", "selected_scope_matches", "errors")) {
                        if (strict.containsKey(key)) result.put(key, strict.get(key));
                    }
                    require(hashes.get(original).equals(strict.get("original_jar_sha256")), "strict verifier used another original JAR");
                    boolean matches = compareExit == 0 && Boolean.TRUE.equals(strict.get("selected_scope_matches")) && !generated.isEmpty();
                    result.put("status", matches ? "STRUCTURAL_MATCH" : "VERIFICATION_FAILED");
                } else result.put("status", "VERIFICATION_FAILED");
            }
            for (var entry : hashes.entrySet()) {
                if (!entry.getValue().equals(sha256(entry.getKey()))) {
                    result.put("status", "INPUT_CHANGED");
                    result.put("changed_input", slash(workspace.relativize(entry.getKey())));
                    break;
                }
            }
            require(compilerHash.equals(sha256(javac)), "compiler launcher changed during run");
        } catch (Exception e) {
            result.put("status", "TOOL_ERROR");
            result.put("error", e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        Files.writeString(output.resolve("report.json"), json(result) + "\n", StandardCharsets.UTF_8);
        return result;
    }

    private static String slash(Path value) { return value.toString().replace('\\', '/'); }
    private static Path executable(String name) { return Path.of(System.getProperty("java.home"), "bin", name + (WINDOWS ? ".exe" : "")); }
    private static String argument(String value) { return "\"" + value.replace("\\", "\\\\").replace("\"", "\\\"") + "\""; }
    private static int process(List<String> command, Path directory, Path log, int timeout) throws Exception {
        Process process = new ProcessBuilder(command).directory(directory.toFile()).redirectErrorStream(true).redirectOutput(log.toFile()).start();
        if (!process.waitFor(timeout, TimeUnit.SECONDS)) {
            process.descendants().forEach(ProcessHandle::destroyForcibly);
            process.destroyForcibly();
            process.waitFor();
            throw new IOException("process timed out: " + command.get(0));
        }
        return process.exitValue();
    }
    private static Path relative(Path root, String name, boolean mustExist) throws IOException {
        require(!name.isBlank() && !Path.of(name).isAbsolute(), "expected a relative path: " + name);
        for (Path part : Path.of(name)) require(!part.toString().equals(".."), "parent traversal is forbidden: " + name);
        return inside(root, root.resolve(name), mustExist);
    }
    private static Path inside(Path root, Path value, boolean mustExist) throws IOException {
        Path path = value.toAbsolutePath().normalize();
        require(path.startsWith(root), "path escapes root: " + value);
        for (Path cursor = path; cursor != null && cursor.startsWith(root); cursor = cursor.getParent())
            require(!Files.isSymbolicLink(cursor), "symbolic links are forbidden: " + cursor);
        if (mustExist) require(Files.exists(path) && path.toRealPath().startsWith(root), "missing or escaping path: " + value);
        return path;
    }
    private static String sha256(Path file) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        try (InputStream input = Files.newInputStream(file)) {
            byte[] buffer = new byte[65536];
            for (int n; (n = input.read(buffer)) != -1;) digest.update(buffer, 0, n);
        }
        return HexFormat.of().formatHex(digest.digest());
    }
    private static void require(boolean value, String message) { if (!value) throw new IllegalArgumentException(message); }
    private static String string(Object value) { require(value instanceof String, "expected JSON string"); return (String) value; }
    private static int integer(Object value) { require(value instanceof Long && (Long)value >= Integer.MIN_VALUE && (Long)value <= Integer.MAX_VALUE, "expected JSON integer"); return ((Long)value).intValue(); }
    @SuppressWarnings("unchecked") private static Map<String, Object> object(Object value) { require(value instanceof Map, "expected JSON object"); return (Map<String, Object>)value; }
    private static List<String> strings(Object value) {
        require(value instanceof List, "expected JSON string array");
        return ((List<?>)value).stream().map(OriginalRoundtrip::string).toList();
    }
    private static String json(Object value) {
        if (value == null) return "null";
        if (value instanceof String s) {
            StringBuilder out = new StringBuilder("\"");
            for (char c : s.toCharArray()) switch (c) {
                case '"' -> out.append("\\\""); case '\\' -> out.append("\\\\");
                case '\n' -> out.append("\\n"); case '\r' -> out.append("\\r"); case '\t' -> out.append("\\t");
                default -> { if (c < 32) out.append(String.format("\\u%04x", (int)c)); else out.append(c); }
            }
            return out.append('"').toString();
        }
        if (value instanceof Number || value instanceof Boolean) return value.toString();
        if (value instanceof Map<?, ?> map) return "{" + String.join(",", map.entrySet().stream().map(e -> json(e.getKey().toString()) + ":" + json(e.getValue())).toList()) + "}";
        if (value instanceof Collection<?> list) return "[" + String.join(",", list.stream().map(OriginalRoundtrip::json).toList()) + "]";
        throw new IllegalArgumentException("unsupported JSON value");
    }
    private static final class Json {
        final String text; int at;
        Json(String text) { this.text = text.startsWith("\ufeff") ? text.substring(1) : text; }
        Object parse() { Object value = value(); whitespace(); require(at == text.length(), "trailing JSON input"); return value; }
        void whitespace() { while (at < text.length() && " \r\n\t".indexOf(text.charAt(at)) >= 0) at++; }
        char take() { require(at < text.length(), "truncated JSON"); return text.charAt(at++); }
        boolean accept(char c) { whitespace(); if (at < text.length() && text.charAt(at) == c) { at++; return true; } return false; }
        Object value() {
            whitespace(); require(at < text.length(), "missing JSON value");
            char c = text.charAt(at);
            if (c == '"') return quoted();
            if (c == '{') {
                at++; Map<String, Object> map = new LinkedHashMap<>();
                if (accept('}')) return map;
                do { whitespace(); String key = quoted(); require(accept(':'), "missing JSON colon"); require(!map.containsKey(key), "duplicate JSON key: " + key); map.put(key, value()); } while (accept(','));
                require(accept('}'), "missing JSON object end"); return map;
            }
            if (c == '[') {
                at++; List<Object> list = new ArrayList<>(); if (accept(']')) return list;
                do { list.add(value()); } while (accept(',')); require(accept(']'), "missing JSON array end"); return list;
            }
            for (String literal : List.of("true", "false", "null")) if (text.startsWith(literal, at)) { at += literal.length(); return literal.equals("null") ? null : Boolean.valueOf(literal); }
            int start = at;
            if (c == '-') at++;
            if (at < text.length() && text.charAt(at) == '0') at++;
            else { require(at < text.length() && text.charAt(at) >= '1' && text.charAt(at) <= '9', "invalid JSON number"); while (at < text.length() && Character.isDigit(text.charAt(at))) at++; }
            boolean decimal = false;
            if (at < text.length() && text.charAt(at) == '.') { decimal = true; at++; int digits = at; while (at < text.length() && Character.isDigit(text.charAt(at))) at++; require(at > digits, "invalid JSON fraction"); }
            if (at < text.length() && "eE".indexOf(text.charAt(at)) >= 0) { decimal = true; at++; if (at < text.length() && "+-".indexOf(text.charAt(at)) >= 0) at++; int digits = at; while (at < text.length() && Character.isDigit(text.charAt(at))) at++; require(at > digits, "invalid JSON exponent"); }
            String number = text.substring(start, at);
            if (decimal) return Double.valueOf(number);
            return Long.valueOf(number);
        }
        String quoted() {
            require(take() == '"', "expected JSON quoted string"); StringBuilder out = new StringBuilder();
            while (true) {
                char c = take(); if (c == '"') return out.toString(); require(c >= 32, "control character in JSON string");
                if (c != '\\') { out.append(c); continue; }
                switch (take()) {
                    case '"' -> out.append('"'); case '\\' -> out.append('\\'); case '/' -> out.append('/');
                    case 'b' -> out.append('\b'); case 'f' -> out.append('\f'); case 'n' -> out.append('\n'); case 'r' -> out.append('\r'); case 't' -> out.append('\t');
                    case 'u' -> { require(at + 4 <= text.length(), "truncated JSON unicode escape"); out.append((char)Integer.parseInt(text.substring(at, at + 4), 16)); at += 4; }
                    default -> throw new IllegalArgumentException("invalid JSON escape");
                }
            }
        }
    }

    private static void selfTest(Path repository) throws Exception {
        Path parent = repository.resolve("fabric-mod/build/deobfuscation");
        Files.createDirectories(parent);
        Path workspace = Files.createTempDirectory(parent, "roundtrip-self-test-");
        Path verifier = workspace.resolve(VERIFIER);
        Files.createDirectories(verifier.getParent());
        Files.copy(repository.resolve(VERIFIER), verifier);
        Path originalSource = workspace.resolve("fixture-original/fixture/Value.java");
        Files.createDirectories(originalSource.getParent());
        String body = "package fixture; public class Value { public static int answer() { return 7; } }\n";
        Files.writeString(originalSource, body);
        Path originalClasses = workspace.resolve("fixture-classes");
        Files.createDirectories(originalClasses);
        require(ToolProvider.getSystemJavaCompiler().run(null, null, null, "--release", "8", "-proc:none", "-d", originalClasses.toString(), originalSource.toString()) == 0, "fixture compile failed");
        try (JarOutputStream jar = new JarOutputStream(Files.newOutputStream(workspace.resolve("lunar-original.jar")))) {
            jar.putNextEntry(new JarEntry("fixture/Value.class"));
            Files.copy(originalClasses.resolve("fixture/Value.class"), jar);
            jar.closeEntry();
        }
        Path sourceRoot = workspace.resolve("decompiled/roundtrip-candidates/fixture/sources");
        Path source = sourceRoot.resolve("fixture/Value.java");
        Files.createDirectories(source.getParent()); Files.writeString(source, "// rebuilt fixture\n" + body);
        Map<String, Object> batch = new LinkedHashMap<>();
        batch.put("schema", SCHEMA); batch.put("id", "fixture"); batch.put("release", 8L);
        batch.put("sourceRoot", slash(workspace.relativize(sourceRoot))); batch.put("sources", List.of("fixture/Value.java")); batch.put("classpath", List.of("lunar-original.jar"));
        Path manifest = workspace.resolve("batch.json"); Files.writeString(manifest, json(batch));
        Path build = workspace.resolve("fabric-mod/build/tests");
        Path javac = executable("javac").toRealPath();
        int passed = 0;
        Map<String, Object> match = run(workspace, manifest, build.resolve("match"), javac, 60);
        require("STRUCTURAL_MATCH".equals(match.get("status")), "matching fixture rejected: " + match); passed++;
        Files.writeString(source, body.replace("return 7", "return 8"));
        require("VERIFICATION_FAILED".equals(run(workspace, manifest, build.resolve("different"), javac, 60).get("status")), "changed constant accepted"); passed++;
        Files.writeString(source, "package fixture; class Value { broken syntax }\n");
        require("COMPILE_FAILED".equals(run(workspace, manifest, build.resolve("broken"), javac, 60).get("status")), "compile failure accepted"); passed++;
        Files.writeString(source, "package fixture;\n");
        require("VERIFICATION_FAILED".equals(run(workspace, manifest, build.resolve("empty"), javac, 60).get("status")), "empty compiled scope accepted"); passed++;
        Files.writeString(source, "package fixture; class Extra {}\n");
        require("VERIFICATION_FAILED".equals(run(workspace, manifest, build.resolve("unknown"), javac, 60).get("status")), "unknown owner accepted"); passed++;
        Files.writeString(source, body);
        expectFailure(() -> run(workspace, manifest, build.resolve("match"), javac, 60), "populated output accepted"); passed++;
        batch.put("sources", List.of("../Value.java")); Files.writeString(manifest, json(batch));
        expectFailure(() -> run(workspace, manifest, build.resolve("escape"), javac, 60), "source traversal accepted"); passed++;
        batch.put("sources", List.of("fixture/Value.java")); Files.writeString(manifest, json(batch));
        expectFailure(() -> run(workspace, manifest, sourceRoot.resolve("output"), javac, 60), "input overlap accepted"); passed++;
        expectFailure(() -> new Json("{\"x\":null,\"x\":1}").parse(), "duplicate null key accepted"); passed++;
        expectFailure(() -> new Json("{\"x\":01}").parse(), "invalid JSON integer accepted"); passed++;
        passed += collisionTests(repository, workspace.resolve("collision-workspace"), javac);
        Files.writeString(workspace.resolve("self-test.json"), json(Map.of("passed", passed, "whole_client_parity", false)) + "\n");
        System.out.println("OriginalRoundtrip self-test: " + passed + " passed; " + workspace);
    }
    private static int collisionTests(Path repository, Path workspace, Path javac) throws Exception {
        for (String tool : List.of(VERIFIER, COMPILER_WORKER)) {
            Path target = workspace.resolve(tool); Files.createDirectories(target.getParent());
            Files.copy(repository.resolve(tool), target);
        }
        Path parentSource = workspace.resolve("parent-source/fixture/Collision.java");
        Path childSource = workspace.resolve("child-source/fixture/Collision/Child.java");
        Files.createDirectories(parentSource.getParent()); Files.createDirectories(childSource.getParent());
        Files.writeString(parentSource, "package fixture; public class Collision {}\n");
        String child = "package fixture.Collision; public class Child { public int answer() { return 7; } }\n";
        Files.writeString(childSource, child);
        Path parentClasses = Files.createDirectories(workspace.resolve("parent-classes"));
        Path childClasses = Files.createDirectories(workspace.resolve("child-classes"));
        var compiler = ToolProvider.getSystemJavaCompiler();
        require(compiler.run(null, null, null, "--release", "8", "-proc:none", "-d", parentClasses.toString(), parentSource.toString()) == 0, "parent fixture compile failed");
        require(compiler.run(null, null, null, "--release", "8", "-proc:none", "-d", childClasses.toString(), childSource.toString()) == 0, "child fixture compile failed");
        try (JarOutputStream jar = new JarOutputStream(Files.newOutputStream(workspace.resolve("lunar-original.jar")))) {
            for (Path file : List.of(parentClasses.resolve("fixture/Collision.class"), childClasses.resolve("fixture/Collision/Child.class"))) {
                Path root = file.startsWith(parentClasses) ? parentClasses : childClasses;
                jar.putNextEntry(new JarEntry(slash(root.relativize(file)))); Files.copy(file, jar); jar.closeEntry();
            }
        }
        Path sourceRoot = workspace.resolve("decompiled/roundtrip-candidates/collision/sources");
        Path candidate = sourceRoot.resolve("fixture/Collision/Child.java");
        Files.createDirectories(candidate.getParent()); Files.writeString(candidate, child);
        Map<String, Object> batch = new LinkedHashMap<>();
        batch.put("schema", SCHEMA); batch.put("id", "collision"); batch.put("release", 8L);
        batch.put("sourceRoot", slash(workspace.relativize(sourceRoot))); batch.put("sources", List.of("fixture/Collision/Child.java")); batch.put("classpath", List.of("lunar-original.jar"));
        Path manifest = workspace.resolve("batch.json"); Files.writeString(manifest, json(batch));
        Path outputs = workspace.resolve("fabric-mod/build/collision-checks");
        require("COMPILE_FAILED".equals(run(workspace, manifest, outputs.resolve("plain"), javac, 60).get("status")), "collision fixture did not reproduce javac failure");
        batch.put("hiddenClasspathClasses", List.of("fixture.Collision")); Files.writeString(manifest, json(batch));
        Map<String, Object> match = run(workspace, manifest, outputs.resolve("filtered"), javac, 60);
        require("STRUCTURAL_MATCH".equals(match.get("status")), "lookup-only exclusion did not produce strict match: " + match);
        batch.put("hiddenClasspathClasses", List.of("fixture.Missing")); Files.writeString(manifest, json(batch));
        expectFailure(() -> run(workspace, manifest, outputs.resolve("invalid"), javac, 60), "unknown excluded class accepted");
        return 3;
    }
    @FunctionalInterface private interface Checked { Object run() throws Exception; }
    private static void expectFailure(Checked body, String message) throws Exception {
        try { body.run(); } catch (IllegalArgumentException e) { return; }
        throw new IllegalStateException(message);
    }
}
