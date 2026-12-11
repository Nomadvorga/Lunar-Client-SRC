import com.sun.source.util.JavacTask;
import javax.tools.Diagnostic;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaFileObject;
import javax.tools.ToolProvider;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Path;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

/** Parse the runner, or optionally type check it against cached dependencies, without Gradle/game. */
public final class CheckSource {
    public static void main(String[] args) throws Exception {
        boolean typecheck = args.length > 0 && args[0].equals("--typecheck");
        boolean jsonTests = args.length > 0 && args[0].equals("--json-tests");
        boolean compile = typecheck || jsonTests;
        Path source = Path.of(args.length == 0 || compile
                ? "fabric-mod/src/client/java/dev/renderhud/client/ModuleSettingsRuntimeEvidence.java" : args[0]);
        var diagnostics = new DiagnosticCollector<JavaFileObject>();
        var compiler = ToolProvider.getSystemJavaCompiler();
        if (compiler == null) throw new IllegalStateException("A JDK is required");
        try (var manager = compiler.getStandardFileManager(diagnostics, null, null)) {
            if (compile) {
                List<String> paths = classpath();
                Path output = Files.createTempDirectory(Path.of(System.getenv("LOCALAPPDATA"), "Temp", "opencode"), "settings-matrix-check-");
                List<String> options = new ArrayList<>(List.of("--release", "21", "-proc:none", "-implicit:none", "-sourcepath",
                        Path.of("fabric-mod/src/main/java").toAbsolutePath() + java.io.File.pathSeparator
                                + Path.of("fabric-mod/src/client/java").toAbsolutePath(), "-classpath",
                        String.join(java.io.File.pathSeparator, paths), "-d", output.toString()));
                boolean passed = compiler.getTask(null, manager, diagnostics, options, null, manager.getJavaFileObjects(source)).call();
                if (!passed) {
                    diagnostics.getDiagnostics().forEach(System.out::println);
                    throw new AssertionError("Type check against existing compiled project/classes and cached jars failed");
                }
                if (jsonTests) runJsonEquivalenceChecks(output, paths);
                System.out.println("Runner type checked against existing classes and cached jars; output=" + output);
                System.out.println("No Gradle/Minecraft/build executed and no runtime receipt was generated.");
            } else {
                var task = (JavacTask) compiler.getTask(null, manager, diagnostics,
                        List.of("--release", "21", "-proc:none"), null, manager.getJavaFileObjects(source));
                task.parse().forEach(tree -> { });
            }
        }
        for (var diagnostic : diagnostics.getDiagnostics()) System.out.println(diagnostic);
        if (diagnostics.getDiagnostics().stream().anyMatch(item -> item.getKind() == Diagnostic.Kind.ERROR))
            throw new AssertionError("Runner syntax failed");
        if (!compile) System.out.println("Runner parsed as Java 21. This is not a type check or runtime receipt.");
    }

    private static List<String> classpath() throws Exception {
        List<String> paths = new ArrayList<>();
        paths.add(Path.of("fabric-mod/build/classes/java/main").toAbsolutePath().toString());
        paths.add(Path.of("fabric-mod/build/classes/java/client").toAbsolutePath().toString());
        for (Path root : List.of(Path.of("fabric-mod/.gradle/loom-cache"),
                Path.of(System.getProperty("user.home"), ".gradle/caches/modules-2/files-2.1"))) {
            if (!Files.isDirectory(root)) continue;
            try (var files = Files.walk(root)) {
                files.filter(file -> file.toString().endsWith(".jar"))
                        .filter(file -> !file.toString().endsWith("-sources.jar") && !file.toString().endsWith("-javadoc.jar"))
                        .forEach(file -> paths.add(file.toAbsolutePath().toString()));
            }
        }
        return paths;
    }

    /** Exercise the actual runner comparator after compiling the current source into a temp folder. */
    private static void runJsonEquivalenceChecks(Path output, List<String> paths) throws Exception {
        List<URL> urls = new ArrayList<>(); urls.add(output.toUri().toURL());
        for (String path : paths) urls.add(Path.of(path).toUri().toURL());
        try (var loader = new URLClassLoader(urls.toArray(URL[]::new), ClassLoader.getPlatformClassLoader())) {
            Class<?> element = Class.forName("com.google.gson.JsonElement", true, loader);
            Class<?> primitive = Class.forName("com.google.gson.JsonPrimitive", true, loader);
            Class<?> parser = Class.forName("com.google.gson.JsonParser", true, loader);
            Constructor<?> numberPrimitive = primitive.getConstructor(Number.class);
            Method parse = parser.getMethod("parseString", String.class);
            Method compare = Class.forName("dev.renderhud.client.ModuleSettingsRuntimeEvidence", true, loader)
                    .getDeclaredMethod("jsonEquivalent", element, element);
            compare.setAccessible(true);

            Object floatScale = numberPrimitive.newInstance(Float.valueOf(1.9125f));
            Object savedDecimal = parse.invoke(null, "1.9125");
            if (floatScale.equals(savedDecimal)) throw new AssertionError("Cached Gson did not reproduce the Float/parsed-decimal equals bug");
            for (String token : List.of("1.9125", "3.575", "4.15", "7.3", "2.1375", "3.275", "17.7", "25.4", "0.415", "0.73")) {
                Object ownerFloat = numberPrimitive.newInstance(Float.valueOf(token));
                expect(compare, true, ownerFloat, parse.invoke(null, token), "observed fractional payload " + token);
            }
            expect(compare, true, floatScale, savedDecimal, "Float JSON token matches parsed disk decimal");
            expect(compare, false, floatScale, parse.invoke(null, "1.9125000001"), "nearby changed decimal is rejected exactly");
            expect(compare, false, floatScale, numberPrimitive.newInstance(Math.nextUp(1.9125f)), "adjacent Float value remains distinct");
            expect(compare, false, floatScale, numberPrimitive.newInstance((double) 1.9125f), "widened binary Float differs from its serialized decimal token");
            expect(compare, true, parse.invoke(null, "1.00"), parse.invoke(null, "1e0"), "equal decimal spellings normalize numerically");
            expect(compare, false, parse.invoke(null, "9007199254740992"), parse.invoke(null, "9007199254740993"),
                    "adjacent integers above double precision remain distinct");
            expect(compare, false, parse.invoke(null, "true"), parse.invoke(null, "1"), "boolean and number remain distinct");
            expect(compare, false, parse.invoke(null, "\"1\""), parse.invoke(null, "1"), "string and number remain distinct");
            expect(compare, false, parse.invoke(null, "{\"scale\":1}"), parse.invoke(null, "{\"scale\":1,\"extra\":null}"),
                    "missing and explicit-null members remain distinct");
            expect(compare, false, parse.invoke(null, "[1,2]"), parse.invoke(null, "[2,1]"), "array ordering remains significant");
            expect(compare, false, parse.invoke(null, "[1]"), parse.invoke(null, "[1,2]"), "array length remains significant");
            expect(compare, false, parse.invoke(null, "{\"scale\":1}"), parse.invoke(null, "{\"scale\":2}"), "changed nested owner value remains distinct");
            expect(compare, true, parse.invoke(null, "{\"a\":1,\"b\":[null,true,1.0]}"), parse.invoke(null, "{\"b\":[null,true,1e0],\"a\":1.0}"),
                    "object key order is ignored and nested decimals normalize");
            expect(compare, true, parse.invoke(null, "null"), parse.invoke(null, "null"), "explicit null matches explicit null");
            expect(compare, false, null, parse.invoke(null, "null"), "missing value differs from explicit null");
            expect(compare, false, numberPrimitive.newInstance(Double.NaN), numberPrimitive.newInstance(Double.NaN), "NaN is never a valid JSON payload number");
            expect(compare, false, numberPrimitive.newInstance(Double.POSITIVE_INFINITY), numberPrimitive.newInstance(Double.POSITIVE_INFINITY),
                    "infinity is never a valid JSON payload number");

            Class<?> jsonObject = Class.forName("com.google.gson.JsonObject", true, loader);
            Object owner = jsonObject.getConstructor().newInstance();
            jsonObject.getMethod("add", String.class, element).invoke(owner, "scale", floatScale);
            Object nested = parse.invoke(null, "{\"scale\":1.9125}");
            expect(compare, true, owner, nested, "nested owner Float payload matches saved disk JSON");

            Method valueComparison = compare.getDeclaringClass().getDeclaredMethod("same", Object.class, Object.class);
            valueComparison.setAccessible(true);
            expect(valueComparison, true, Float.valueOf(1.9125f), new java.math.BigDecimal("1.9125"), "actual Float still validates the requested value");
            expect(valueComparison, false, Float.valueOf(3.575f), new java.math.BigDecimal("1.9125"), "incorrect actual numeric value still fails");
            expect(valueComparison, false, "CENTER", "RIGHT", "recorded Stopwatch alignment reload mismatch still fails");
            expect(valueComparison, false, "", "runtime-evidence-a", "recorded Keystrokes text reload mismatch still fails");
            expect(valueComparison, false, Boolean.TRUE, Boolean.FALSE, "incorrect actual toggle still fails");
            System.out.println("Exact JSON checks passed: reproduced old Gson equality failure, accepted 10 observed decimal payloads, rejected changed values/types/structure/non-finite numbers; actual-value checks remain enforced.");
        }
    }

    private static void expect(Method compare, boolean expected, Object left, Object right, String label) throws Exception {
        boolean actual = (boolean) compare.invoke(null, left, right);
        if (actual != expected) throw new AssertionError(label + ": expected=" + expected + ", actual=" + actual);
        System.out.println((expected ? "PASS " : "REJECT ") + label);
    }
}
