// JDK 17+ source launcher; compiles and invokes only synthetic class fixtures.
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;
import javax.tools.ToolProvider;

/**
 * Differential regression test and small benchmark for RecoveredClassVerifier.
 * The baseline is made from the checked-in source with the JSON escaping
 * implementation restored to its pre-optimization String.format form.
 */
public final class RecoveredClassVerifierDifferentialBenchmark {
    private static volatile long sink;

    private record Run(int exit, byte[] stdout, byte[] stderr, byte[] report) {}

    private static final class JsonReader {
        final String text;
        int p;
        JsonReader(byte[] bytes) { text = new String(bytes, StandardCharsets.UTF_8).strip(); }
        Object read() {
            Object value = value();
            require(p == text.length(), "trailing JSON data in report");
            return value;
        }
        Object value() {
            require(p < text.length(), "truncated JSON report");
            char c = text.charAt(p);
            if (c == '"') return string();
            if (c == '[') {
                p++; List<Object> list = new ArrayList<>();
                if (take(']')) return list;
                do { list.add(value()); } while (take(','));
                require(take(']'), "invalid JSON array"); return list;
            }
            if (c == '{') {
                p++; Map<String, Object> map = new HashMap<>();
                if (take('}')) return map;
                do {
                    require(p < text.length() && text.charAt(p) == '"', "invalid JSON object key");
                    String key = string(); require(take(':'), "missing JSON colon");
                    require(map.put(key, value()) == null, "duplicate JSON key");
                } while (take(','));
                require(take('}'), "invalid JSON object"); return map;
            }
            if (text.startsWith("true", p)) { p += 4; return Boolean.TRUE; }
            if (text.startsWith("false", p)) { p += 5; return Boolean.FALSE; }
            if (text.startsWith("null", p)) { p += 4; return null; }
            int start = p;
            if (c == '-') p++;
            while (p < text.length() && Character.isDigit(text.charAt(p))) p++;
            require(p > start, "invalid JSON value");
            return Long.parseLong(text.substring(start, p));
        }
        String string() {
            require(take('"'), "invalid JSON string"); StringBuilder b = new StringBuilder();
            while (p < text.length()) {
                char c = text.charAt(p++);
                if (c == '"') return b.toString();
                if (c != '\\') { b.append(c); continue; }
                require(p < text.length(), "truncated JSON escape");
                c = text.charAt(p++);
                switch (c) {
                    case '"', '\\', '/' -> b.append(c);
                    case 'b' -> b.append('\b'); case 'f' -> b.append('\f'); case 'n' -> b.append('\n');
                    case 'r' -> b.append('\r'); case 't' -> b.append('\t');
                    case 'u' -> {
                        require(p + 4 <= text.length(), "truncated JSON unicode escape");
                        b.append((char)Integer.parseInt(text.substring(p, p + 4), 16)); p += 4;
                    }
                    default -> throw new AssertionError("invalid JSON escape");
                }
            }
            throw new AssertionError("unterminated JSON string");
        }
        boolean take(char c) {
            if (p < text.length() && text.charAt(p) == c) { p++; return true; }
            return false;
        }
    }

    public static void main(String[] args) throws Exception {
        Path source = verifierSource();
        String candidate = Files.readString(source, StandardCharsets.UTF_8);
        String marker = "else if (c < 32 || c >= 127) {";
        int start = candidate.indexOf(marker), end = candidate.indexOf("\n                }", start);
        require(start >= 0 && end >= 0 && candidate.contains("HEX.charAt(c & 15)"), "optimized escaping block not found");
        end += "\n                }".length();
        String legacy = "else if (c < 32 || c >= 127) b.append(String.format(Locale.ROOT, \"" +
                "\\\\" + "u%04x\", (int)c));";
        String baseline = candidate.substring(0, start) + legacy + candidate.substring(end);

        Path work = Files.createTempDirectory("recovered-verifier-differential-");
        Path candidateClasses = compileVerifier(work.resolve("candidate"), "RecoveredClassVerifier.java", candidate);
        Path baselineClasses = compileVerifier(work.resolve("baseline"), "RecoveredClassVerifier.java", baseline);
        Fixtures fixtures = makeFixtures(work.resolve("fixtures"));

        compare("match-directory", candidateClasses, "RecoveredClassVerifier", baselineClasses,
                "RecoveredClassVerifier", fixtures.original, fixtures.match, work.resolve("reports"));
        compare("mismatch-directory", candidateClasses, "RecoveredClassVerifier", baselineClasses,
                "RecoveredClassVerifier", fixtures.original, fixtures.mismatch, work.resolve("reports"));
        compare("original-missing", candidateClasses, "RecoveredClassVerifier", baselineClasses,
                "RecoveredClassVerifier", fixtures.empty, fixtures.match, work.resolve("reports"));
        compare("unresolved-original", candidateClasses, "RecoveredClassVerifier", baselineClasses,
                "RecoveredClassVerifier", fixtures.badOriginal, fixtures.match, work.resolve("reports"));
        compare("match-jar-with-original-only", candidateClasses, "RecoveredClassVerifier", baselineClasses,
                "RecoveredClassVerifier", fixtures.jar, fixtures.match, work.resolve("reports"));
        compareInvocation("invalid-invocation", candidateClasses, "RecoveredClassVerifier", baselineClasses,
                "RecoveredClassVerifier", new String[]{"--not-an-option", "value"});
        System.out.println("differential: PASS (all selected results, JSON and diagnostics identical)");

        benchmarkEscaping();
        benchmarkVerifier(candidateClasses, "RecoveredClassVerifier", baselineClasses, "RecoveredClassVerifier",
                fixtures.original, fixtures.match, work.resolve("benchmark"));
        System.out.println("fixtures: " + work);
    }

    private static Path verifierSource() {
        Path direct = Path.of("tools/deobfuscation/RecoveredClassVerifier.java");
        if (Files.isRegularFile(direct)) return direct;
        Path nested = Path.of("fabric-mod/tools/deobfuscation/RecoveredClassVerifier.java");
        if (Files.isRegularFile(nested)) return nested;
        throw new IllegalStateException("cannot locate RecoveredClassVerifier.java");
    }

    private static Path compileVerifier(Path root, String fileName, String source) throws IOException {
        Path src = root.resolve(fileName);
        Path classes = root.resolve("classes");
        Files.createDirectories(classes);
        Files.writeString(src, source, StandardCharsets.UTF_8);
        ByteArrayOutputStream log = new ByteArrayOutputStream();
        var compiler = ToolProvider.getSystemJavaCompiler();
        require(compiler != null, "differential test requires a JDK compiler");
        int exit = compiler.run(null, log, log, "-d", classes.toString(), src.toString());
        require(exit == 0, "verifier compilation failed: " + log.toString(StandardCharsets.UTF_8));
        return classes;
    }

    private record Fixtures(Path original, Path match, Path mismatch, Path empty, Path badOriginal, Path jar) {}

    private static Fixtures makeFixtures(Path root) throws Exception {
        String originalSource = """
                package fixture;
                public class Sample {
                    public static final String TEXT = "café☃";
                    public int f(int x) { return x < 0 ? -1 : x + 7; }
                    public String text() { return TEXT; }
                }
                """;
        String mismatchSource = originalSource.replace("x + 7", "x + 8").replace("café☃", "cafe☃");
        Path original = compileFixture(root, "original", originalSource);
        Path match = compileFixture(root, "match", originalSource);
        Path mismatch = compileFixture(root, "mismatch", mismatchSource);
        Path empty = Files.createDirectories(root.resolve("empty"));

        Path badOriginal = Files.createDirectories(root.resolve("bad-original/fixture"));
        Files.write(badOriginal.resolve("Sample.class"), new byte[]{0, 1, 2, 3, 4});

        Path jar = root.resolve("original.jar");
        try (ZipOutputStream out = new ZipOutputStream(Files.newOutputStream(jar))) {
            out.putNextEntry(new ZipEntry("fixture/Sample.class"));
            out.write(Files.readAllBytes(match.resolve("fixture/Sample.class")));
            out.closeEntry();
            out.putNextEntry(new ZipEntry("extra/OriginalOnly.class"));
            out.write(new byte[]{0});
            out.closeEntry();
        }
        return new Fixtures(original, match, mismatch, empty, badOriginal.getParent(), jar);
    }

    private static Path compileFixture(Path root, String label, String source) throws IOException {
        Path dir = root.resolve(label), src = dir.resolve("src/fixture/Sample.java"), classes = dir.resolve("classes");
        Files.createDirectories(src.getParent()); Files.createDirectories(classes);
        Files.writeString(src, source, StandardCharsets.UTF_8);
        var compiler = ToolProvider.getSystemJavaCompiler();
        require(compiler != null, "fixture compilation requires a JDK compiler");
        ByteArrayOutputStream log = new ByteArrayOutputStream();
        int exit = compiler.run(null, log, log, "--release", "17", "-g:none", "-proc:none", "-implicit:none",
                "-encoding", "UTF-8", "-d", classes.toString(), src.toString());
        require(exit == 0, "fixture compilation failed: " + log.toString(StandardCharsets.UTF_8));
        return classes;
    }

    private static void compare(String label, Path candidateClasses, String candidateMain, Path baselineClasses,
                                String baselineMain, Path original, Path recompiled, Path reports) throws Exception {
        Files.createDirectories(reports);
        Run candidate = run(candidateClasses, candidateMain, original, recompiled, reports.resolve(label + "-candidate.json"));
        Run baseline = run(baselineClasses, baselineMain, original, recompiled, reports.resolve(label + "-baseline.json"));
        same(label, candidate, baseline);
    }

    private static void compareInvocation(String label, Path candidateClasses, String candidateMain,
                                          Path baselineClasses, String baselineMain, String[] args) throws Exception {
        Run candidate = run(candidateClasses, candidateMain, args);
        Run baseline = run(baselineClasses, baselineMain, args);
        same(label, candidate, baseline);
    }

    private static void same(String label, Run candidate, Run baseline) {
        require(candidate.exit == baseline.exit, label + ": exit changed");
        require(Arrays.equals(candidate.stdout, baseline.stdout), label + ": stdout changed");
        require(Arrays.equals(candidate.stderr, baseline.stderr), label + ": stderr/diagnostic changed");
        if (candidate.report.length != 0 || baseline.report.length != 0) {
            require(Objects.equals(new JsonReader(candidate.report).read(), new JsonReader(baseline.report).read()),
                    label + ": report/results changed");
        }
        System.out.println("PASS " + label);
    }

    private static Run run(Path classes, String main, Path original, Path recompiled, Path report) throws Exception {
        return run(classes, main, new String[]{"--original", original.toAbsolutePath().toString(),
                "--recompiled", recompiled.toAbsolutePath().toString(), "--output", report.toAbsolutePath().toString()});
    }

    private static Run run(Path classes, String main, String[] args) throws Exception {
        List<String> command = new ArrayList<>();
        command.add(javaExecutable()); command.add("-cp"); command.add(classes.toString()); command.add(main);
        command.addAll(List.of(args));
        Process process = new ProcessBuilder(command).start();
        byte[] stdout, stderr;
        try (InputStream in = process.getInputStream(); InputStream err = process.getErrorStream()) {
            stdout = in.readAllBytes(); stderr = err.readAllBytes();
        }
        int exit = process.waitFor();
        Path report = null;
        for (int i = 0; i + 1 < args.length; i++) if (args[i].equals("--output")) report = Path.of(args[i + 1]);
        return new Run(exit, stdout, stderr, report == null ? new byte[0] : Files.readAllBytes(report));
    }

    private static String javaExecutable() {
        String executable = System.getProperty("os.name").toLowerCase(Locale.ROOT).contains("win") ? "java.exe" : "java";
        return Path.of(System.getProperty("java.home"), "bin", executable).toString();
    }

    private static String legacyEscape(String text) {
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '"' || c == '\\') b.append('\\').append(c);
            else if (c < 32 || c >= 127) b.append(String.format(Locale.ROOT, "\\u%04x", (int)c));
            else b.append(c);
        }
        return b.toString();
    }

    private static String optimizedEscape(String text) {
        StringBuilder b = new StringBuilder();
        String hex = "0123456789abcdef";
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '"' || c == '\\') b.append('\\').append(c);
            else if (c < 32 || c >= 127) b.append("\\u")
                    .append(hex.charAt((c >>> 12) & 15)).append(hex.charAt((c >>> 8) & 15))
                    .append(hex.charAt((c >>> 4) & 15)).append(hex.charAt(c & 15));
            else b.append(c);
        }
        return b.toString();
    }

    private static void benchmarkEscaping() {
        List<String> corpus = List.of("plain ASCII", "quotes \" and slash \\", "control\u0000\u0001\u001f",
                "café☃漢字", "mixed: a\u0000é\\\"☃", "unpaired\ud800");
        for (String text : corpus) require(legacyEscape(text).equals(optimizedEscape(text)), "escaping semantics changed");
        for (int i = 0; i < 20_000; i++) for (String text : corpus) sink ^= legacyEscape(text).hashCode() ^ optimizedEscape(text).hashCode();
        long legacyNanos = measure(() -> { for (String text : corpus) sink ^= legacyEscape(text).hashCode(); });
        long optimizedNanos = measure(() -> { for (String text : corpus) sink ^= optimizedEscape(text).hashCode(); });
        double legacyNs = (double)legacyNanos / corpus.size();
        double optimizedNs = (double)optimizedNanos / corpus.size();
        System.out.printf(Locale.ROOT, "escape benchmark: legacy=%.1f ns/op optimized=%.1f ns/op speedup=%.2fx%n",
                legacyNs, optimizedNs, legacyNs / optimizedNs);
    }

    private static long measure(Runnable action) {
        long start = System.nanoTime(); action.run(); return System.nanoTime() - start;
    }

    private static void benchmarkVerifier(Path candidateClasses, String candidateMain, Path baselineClasses,
                                          String baselineMain, Path original, Path recompiled, Path root) throws Exception {
        Files.createDirectories(root);
        for (int i = 0; i < 2; i++) {
            run(candidateClasses, candidateMain, original, recompiled, root.resolve("warm-c" + i + ".json"));
            run(baselineClasses, baselineMain, original, recompiled, root.resolve("warm-b" + i + ".json"));
        }
        long[] candidate = new long[5], baseline = new long[5];
        for (int i = 0; i < candidate.length; i++) {
            Path c = root.resolve("c" + i + ".json"), b = root.resolve("b" + i + ".json");
            long start = System.nanoTime(); Run cr = run(candidateClasses, candidateMain, original, recompiled, c); candidate[i] = System.nanoTime() - start;
            long baseStart = System.nanoTime(); Run br = run(baselineClasses, baselineMain, original, recompiled, b); baseline[i] = System.nanoTime() - baseStart;
            same("benchmark differential " + i, cr, br);
        }
        Arrays.sort(candidate); Arrays.sort(baseline);
        System.out.printf(Locale.ROOT, "verifier benchmark (5-process median, includes I/O): baseline=%.2f ms optimized=%.2f ms speedup=%.2fx%n",
                baseline[2] / 1_000_000.0, candidate[2] / 1_000_000.0, (double)baseline[2] / candidate[2]);
    }

    private static void require(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}
