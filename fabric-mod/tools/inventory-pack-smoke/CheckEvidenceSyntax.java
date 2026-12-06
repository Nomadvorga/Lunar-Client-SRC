import com.sun.source.util.JavacTask;
import javax.tools.Diagnostic;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaFileObject;
import javax.tools.ToolProvider;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** Parse only: does not attribute, compile, load Minecraft, use Gradle, or write class files. */
public final class CheckEvidenceSyntax {
    public static void main(String[] args) throws Exception {
        Path project = Path.of(args.length == 0 ? "." : args[0]).toAbsolutePath();
        List<Path> sources = new ArrayList<>();
        for (String relative : List.of("src/client/java/dev/renderhud/deobfuscated/evidence", "src/client/java/dev/renderhud/inventorypack/evidence")) {
            try (var paths = Files.walk(project.resolve(relative))) {
                sources.addAll(paths.filter(file -> file.toString().endsWith(".java")).toList());
            }
        }
        var diagnostics = new DiagnosticCollector<JavaFileObject>();
        var compiler = ToolProvider.getSystemJavaCompiler();
        try (var manager = compiler.getStandardFileManager(diagnostics, null, null)) {
            var task = (JavacTask) compiler.getTask(null, manager, diagnostics, List.of("--release", "21", "-proc:none"),
                    null, manager.getJavaFileObjectsFromPaths(sources));
            task.parse().forEach(tree -> { });
        }
        for (var diagnostic : diagnostics.getDiagnostics()) System.out.println(diagnostic);
        if (diagnostics.getDiagnostics().stream().anyMatch(item -> item.getKind() == Diagnostic.Kind.ERROR))
            throw new AssertionError("Evidence Java syntax failed");
        System.out.println("Parsed " + sources.size() + " evidence sources; no type checking, build, or game execution.");
    }
}
