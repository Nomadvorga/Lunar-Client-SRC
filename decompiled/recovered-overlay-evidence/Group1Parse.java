import com.sun.source.util.JavacTask;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import javax.tools.Diagnostic;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaCompiler;
import javax.tools.JavaFileObject;
import javax.tools.ToolProvider;

class Group1Parse {
    public static void main(String[] args) throws Exception {
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        int failed = 0;
        for (String file : args) {
            DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
            try (var manager = compiler.getStandardFileManager(diagnostics, Locale.ROOT, StandardCharsets.UTF_8)) {
                JavacTask task = (JavacTask) compiler.getTask(null, manager, diagnostics,
                    List.of("-proc:none", "--source", "25"), null,
                    manager.getJavaFileObjectsFromPaths(List.of(Path.of(file))));
                int trees = 0;
                for (var tree : task.parse()) trees++;
                long errors = diagnostics.getDiagnostics().stream()
                    .filter(d -> d.getKind() == Diagnostic.Kind.ERROR).count();
                System.out.println((errors == 0 ? "PASS" : "FAIL") + "\t" + file.replace('\\', '/')
                    + "\ttrees=" + trees + "\terrors=" + errors);
                for (var diagnostic : diagnostics.getDiagnostics()) {
                    if (diagnostic.getKind() == Diagnostic.Kind.ERROR)
                        System.out.println("ERROR\t" + diagnostic.getLineNumber() + ":" + diagnostic.getColumnNumber()
                            + "\t" + diagnostic.getCode() + "\t" + diagnostic.getMessage(Locale.ROOT));
                }
                if (errors != 0) failed++;
            }
        }
        if (failed != 0) System.exit(1);
    }
}
