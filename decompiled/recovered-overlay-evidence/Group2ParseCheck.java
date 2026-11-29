import com.sun.source.util.JavacTask;
import java.util.*;
import javax.tools.*;

class Group2ParseCheck {
    private static String quote(String s) {
        return "\"" + s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\r", "\\r").replace("\n", "\\n").replace("\t", "\\t") + "\"";
    }
    public static void main(String[] args) throws Exception {
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        if (compiler == null) throw new IllegalStateException("Full JDK required");
        List<String> results = new ArrayList<>();
        for (String filename : args) {
            DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
            try (StandardJavaFileManager manager = compiler.getStandardFileManager(diagnostics, Locale.ROOT, null)) {
                JavacTask task = (JavacTask) compiler.getTask(null, manager, diagnostics, List.of("-proc:none", "--release", "25"), null, manager.getJavaFileObjects(filename));
                int trees = 0;
                for (var ignored : task.parse()) trees++;
                List<String> errors = new ArrayList<>();
                for (var diagnostic : diagnostics.getDiagnostics()) {
                    if (diagnostic.getKind() == Diagnostic.Kind.ERROR) errors.add("{\"code\":" + quote(diagnostic.getCode()) + ",\"line\":" + diagnostic.getLineNumber() + ",\"column\":" + diagnostic.getColumnNumber() + ",\"message\":" + quote(diagnostic.getMessage(Locale.ROOT)) + "}");
                }
                results.add("{\"source\":" + quote(filename.replace('\\', '/').replace("decompiled/recovered-overlay/", "")) + ",\"status\":" + quote(errors.isEmpty() ? "PARSED" : "PARSED_WITH_ERRORS") + ",\"treeCount\":" + trees + ",\"errors\":[" + String.join(",", errors) + "]}");
            }
        }
        System.out.println("{\"validation\":\"JavacTask.parse only; no attribution, compilation, original class execution, or parity claim\",\"javaVersion\":" + quote(System.getProperty("java.version")) + ",\"files\":[" + String.join(",", results) + "]}");
    }
}
