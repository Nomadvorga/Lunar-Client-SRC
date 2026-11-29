/* Executes only a recovered JDK-only method in a fixture, with a local logger
 * substitute. Does not load the original importer, JAR, profiles, or client. */
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URLClassLoader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.Comparator;
import java.util.HexFormat;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import javax.tools.ToolProvider;

public final class WaypointBodyChecks {
    private static final String METHOD = "CRHICOOOCRHRIIHHOHHCRHICHIHROC";
    private static final String LOGGER = "com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC";
    private static int assertions;

    public static void main(String[] args) throws Exception {
        if (args.length != 2 || !args[0].equals("--source")) {
            throw new IllegalArgumentException("Usage: java tools/deobfuscation/WaypointBodyChecks.java --source <recovered-importer.java>");
        }
        Path input = Path.of(args[1]).toRealPath();
        String text = Files.readString(input, StandardCharsets.UTF_8);
        String anchor = "    private String " + METHOD + "(";
        int start = text.indexOf(anchor);
        int end = text.indexOf("\n    @Override", start);
        check(start >= 0 && text.indexOf(anchor, start + 1) < 0 && end > start, "unique recovered method boundary");
        String body = text.substring(start, end);
        check(!body.contains("Decompilation failed"), "fallback body removed");
        Path output = Path.of("build/deobfuscation/waypoint-body");
        Files.createDirectories(output);
        Path fixture = Files.createTempDirectory(output, "fixture-");
        try {
            Path classes = fixture.resolve("classes");
            Files.createDirectories(classes);
            Path wrapper = fixture.resolve("RecoveredWaypointFixture.java");
            Files.writeString(wrapper, "import java.io.*; import java.util.zip.*;\npublic class RecoveredWaypointFixture {\n" + body + "\n}\n");
            Path loggerFile = fixture.resolve(LOGGER.replace('.', '/') + ".java");
            Files.createDirectories(loggerFile.getParent());
            Files.writeString(loggerFile, """
                    package com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR;
                    public final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
                        public static int calls;
                        public static String category;
                        public static Object message;
                        public static Object[] arguments;
                        public static boolean fail;
                        public static void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(String c, Object m, Object... a) {
                            calls++; category=c; message=m; arguments=a;
                            if (fail) throw new IllegalStateException("fixture logger failure");
                        }
                    }
                    """);
            var compiler = ToolProvider.getSystemJavaCompiler();
            if (compiler == null) throw new IllegalStateException("Full JDK required");
            int code = compiler.run(null, null, null, "--release", "21", "-encoding", "UTF-8", "-proc:none",
                    "-classpath", classes.toString(), "-sourcepath", fixture.toString(), "-d", classes.toString(),
                    wrapper.toString(), loggerFile.toString());
            check(code == 0, "extracted method compiles without client dependencies");
            // Platform parent prevents accidental resolution through any client/application classpath.
            try (var loader = new URLClassLoader(new java.net.URL[]{classes.toUri().toURL()}, ClassLoader.getPlatformClassLoader())) {
                Class<?> type = loader.loadClass("RecoveredWaypointFixture");
                Class<?> logger = loader.loadClass(LOGGER);
                Object reader = type.getConstructor().newInstance();
                Method method = type.getDeclaredMethod(METHOD, File.class);
                method.setAccessible(true);
                Path multiline = fixture.resolve("multiline.zip");
                zip(multiline, "data.json", "{\r\n\"value\":1\n}\r\n");
                check("{\"value\":1}".equals(call(method, reader, multiline.toFile())), "line separators are removed without added whitespace");
                Path moved = fixture.resolve("closed.zip");
                Files.move(multiline, moved);
                check(Files.exists(moved), "successful read releases the ZIP handle (Windows fixture)");
                Path missingEntry = fixture.resolve("missing-entry.zip");
                zip(missingEntry, "other.json", "ignored");
                check(call(method, reader, missingEntry.toFile()) == null, "missing data.json returns null");
                Files.move(missingEntry, fixture.resolve("missing-entry-closed.zip"));
                check((int)logger.getField("calls").get(null) == 0, "absent entry is not logged as an IOException");
                Path empty = fixture.resolve("empty.zip");
                zip(empty, "data.json", "");
                check("".equals(call(method, reader, empty.toFile())), "empty data.json yields empty string");
                Path nested = fixture.resolve("nested.zip");
                zip(nested, "nested/data.json", "not the requested entry");
                check(call(method, reader, nested.toFile()) == null, "entry lookup is exact and root-relative");
                Path encoded = fixture.resolve("encoded.zip");
                zip(encoded, "data.json", "caf\u00e9");
                check("caf\u00e9".equals(call(method, reader, encoded.toFile())), "InputStreamReader uses the platform default charset");
                Path large = fixture.resolve("large.zip");
                String longLine = "x".repeat(20000);
                zip(large, "data.json", longLine);
                check(longLine.equals(call(method, reader, large.toFile())), "long lines survive reader buffer boundaries");
                Path invalid = fixture.resolve("invalid.zip");
                Files.writeString(invalid, "fixture is not a ZIP");
                check(call(method, reader, invalid.toFile()) == null, "invalid ZIP IOException returns null");
                check((int)logger.getField("calls").get(null) == 1
                        && "Waypoints".equals(logger.getField("category").get(null))
                        && ("Failed to extract JSON from zip file: " + invalid.toFile().getPath()).equals(logger.getField("message").get(null)),
                        "original category and bootstrap-concat message are preserved");
                Object[] values = (Object[])logger.getField("arguments").get(null);
                check(values.length == 1 && values[0] instanceof IOException, "caught IOException is the sole logger vararg");
                check(call(method, reader, fixture.resolve("does-not-exist.zip").toFile()) == null
                        && (int)logger.getField("calls").get(null) == 2, "open failure follows the same IOException branch");
                expect(NullPointerException.class, () -> call(method, reader, null));
                check((int)logger.getField("calls").get(null) == 2, "unchecked null-file failure is not caught/logged");
                logger.getField("fail").set(null, true);
                expect(IllegalStateException.class, () -> call(method, reader, invalid.toFile()));
            }
            String report = "{\n  \"schema\":\"waypoint-body-check-v1\",\n"
                    + "  \"passed\":true,\n  \"assertions\":" + assertions + ",\n"
                    + "  \"fullRecoveredSourceSha256\":\"" + sha(Files.readAllBytes(input)) + "\",\n"
                    + "  \"testedMethodSourceSha256\":\"" + sha(body.getBytes(StandardCharsets.UTF_8)) + "\",\n"
                    + "  \"originalClientClassesLoadedOrExecuted\":false,\n"
                    + "  \"wholeClassCompilationOrEquivalenceVerified\":false,\n"
                    + "  \"fixtureChanges\":[\"method placed unchanged in a JDK-only wrapper\",\"local logger substitute only\"],\n"
                    + "  \"limits\":[\"No original importer execution or whole-class type attribution\",\"Suppressed-close failure order checked statically against exception table, not injected dynamically\"]\n}\n";
            Files.writeString(output.resolve("result.json"), report);
            check(Files.readString(output.resolve("result.json")).equals(report), "report read-back");
            System.out.println("WaypointBodyChecks: PASS (" + assertions + " assertions; recovered method compiled and executed only in fixture)");
        } finally {
            // Delete only this invocation's uniquely-created, artificial fixture directory.
            try (var paths = Files.walk(fixture)) {
                for (Path path : paths.sorted(Comparator.reverseOrder()).toList()) Files.delete(path);
            }
        }
    }

    private static Object call(Method method, Object reader, File file) throws Exception {
        try { return method.invoke(reader, file); }
        catch (InvocationTargetException e) {
            if (e.getCause() instanceof Exception cause) throw cause;
            throw e;
        }
    }
    private static void zip(Path path, String name, String text) throws IOException {
        try (ZipOutputStream out = new ZipOutputStream(Files.newOutputStream(path))) {
            out.putNextEntry(new ZipEntry(name));
            out.write(text.getBytes(Charset.defaultCharset()));
            out.closeEntry();
        }
    }
    private static String sha(byte[] bytes) throws Exception {
        return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes));
    }
    private static void check(boolean pass, String label) {
        if (!pass) throw new AssertionError(label);
        assertions++;
    }
    @FunctionalInterface private interface Action { void run() throws Exception; }
    private static void expect(Class<? extends Exception> type, Action action) throws Exception {
        boolean matched = false;
        try { action.run(); } catch (Exception e) { if (!type.isInstance(e)) throw e; matched = true; }
        check(matched, "expected uncaught " + type.getSimpleName());
    }
}
      