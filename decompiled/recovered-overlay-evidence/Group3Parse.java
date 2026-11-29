import com.sun.source.util.JavacTask;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.List;
import javax.tools.Diagnostic;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaCompiler;
import javax.tools.JavaFileObject;
import javax.tools.StandardJavaFileManager;
import javax.tools.ToolProvider;

/** Parse only; never attributes, compiles, loads, or executes original classes. */
class Group3Parse {
    private static String quote(String text) {
        return "\"" + text.replace("\\", "\\\\").replace("\"", "\\\"")
                .replace("\r", "\\r").replace("\n", "\\n").replace("\t", "\\t") + "\"";
    }

    public static void main(String[] args) throws Exception {
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        boolean failed = false;
        for (String argument : args) {
            DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
            try (StandardJavaFileManager manager = compiler.getStandardFileManager(diagnostics, null, StandardCharsets.UTF_8)) {
                JavacTask task = (JavacTask) compiler.getTask(null, manager, diagnostics,
                        List.of("-proc:none", "--release", "25"), null,
                        manager.getJavaFileObjectsFromPaths(List.of(Path.of(argument))));
                int trees = 0;
                for (var tree : task.parse()) trees++;
                long errors = diagnostics.getDiagnostics().stream()
                        .filter(diagnostic -> diagnostic.getKind() == Diagnostic.Kind.ERROR).count();
                failed |= errors != 0 || trees != 1;
                StringBuilder result = new StringBuilder("{\"source\":").append(quote(argument.replace('\\', '/')))
                        .append(",\"trees\":").append(trees).append(",\"errors\":").append(errors)
                        .append(",\"parseStatus\":").append(quote(errors == 0 && trees == 1 ? "PARSED" : "PARSED_WITH_ERRORS"))
                        .append(",\"diagnostics\":[");
                boolean first = true;
                for (var diagnostic : diagnostics.getDiagnostics()) {
                    if (!first) result.append(',');
                    first = false;
                    result.append("{\"kind\":").append(quote(diagnostic.getKind().name()))
                            .append(",\"code\":").append(quote(diagnostic.getCode()))
                            .append(",\"line\":").append(diagnostic.getLineNumber())
                            .append(",\"column\":").append(diagnostic.getColumnNumber()).append('}');
                }
                System.out.println(result.append("]}"));
            }
        }
        if (failed) System.exit(1);
    }
}
