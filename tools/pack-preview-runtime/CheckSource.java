import com.sun.source.util.JavacTask;
import javax.tools.Diagnostic;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaFileObject;
import javax.tools.ToolProvider;
import java.nio.file.Path;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

/** Parse/analyze only. Never generates classes, builds the mod, or starts Minecraft/Gradle. */
public final class CheckSource {
    public static void main(String[] args) throws Exception {
        boolean analyze = args.length > 0 && args[0].equals("--typecheck");
        Path source = Path.of("fabric-mod/src/client/java/dev/renderhud/client/PackPreviewRuntimeEvidence.java");
        var diagnostics = new DiagnosticCollector<JavaFileObject>();
        var compiler = ToolProvider.getSystemJavaCompiler();
        if (compiler == null) throw new IllegalStateException("JDK 21 is required");
        try (var manager = compiler.getStandardFileManager(diagnostics, null, null)) {
            List<String> options = new ArrayList<>(List.of("--release", "21", "-proc:none", "-implicit:none"));
            if (analyze) {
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
                options.addAll(List.of("-sourcepath", Path.of("fabric-mod/src/main/java").toAbsolutePath()
                                + java.io.File.pathSeparator + Path.of("fabric-mod/src/client/java").toAbsolutePath(),
                        "-classpath", String.join(java.io.File.pathSeparator, paths)));
            }
            var task = (JavacTask) compiler.getTask(null, manager, diagnostics, options, null, manager.getJavaFileObjects(source));
            task.parse().forEach(tree -> { });
            if (analyze) task.analyze().forEach(element -> { });
        }
        for (var diagnostic : diagnostics.getDiagnostics()) System.out.println(diagnostic);
        if (diagnostics.getDiagnostics().stream().anyMatch(item -> item.getKind() == Diagnostic.Kind.ERROR))
            throw new AssertionError("Pack preview source check failed");
        System.out.println(analyze ? "Pack preview Java 21 syntax and type analysis passed against source/cached dependencies."
                : "Pack preview Java 21 syntax passed; no type analysis requested.");
        System.out.println("No mod classes generated, build/Gradle/Minecraft/install executed, or runtime/GPU proof claimed.");
    }
}
