import com.sun.source.util.JavacTask;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.List;
import javax.tools.Diagnostic;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaFileObject;
import javax.tools.ToolProvider;

/** Parse only: no analyze(), generate(), class loading, or original client execution. */
class Group0Parse {
    public static void main(String[] args) throws Exception {
        var compiler = ToolProvider.getSystemJavaCompiler();
        int failures = 0;
        System.out.println("java=" + System.getProperty("java.version") + "; mode=JavacTask.parse; release=21; attribution=false");
        for (String arg : args) {
            var diagnostics = new DiagnosticCollector<JavaFileObject>();
            try (var manager = compiler.getStandardFileManager(diagnostics, null, StandardCharsets.UTF_8)) {
                var sources = manager.getJavaFileObjectsFromPaths(List.of(Path.of(arg)));
                var task = (JavacTask) compiler.getTask(null, manager, diagnostics,
                        List.of("-proc:none", "--release", "21"), null, sources);
                int trees = 0;
                for (var ignored : task.parse()) trees++;
                long errors = diagnostics.getDiagnostics().stream().filter(d -> d.getKind() == Diagnostic.Kind.ERROR).count();
                System.out.println((errors == 0 && trees == 1 ? "PARSED" : "ERROR") + "\t" + arg.replace('\\', '/') + "\terrors=" + errors + "\ttrees=" + trees);
                for (var d : diagnostics.getDiagnostics()) {
                    if (d.getKind() == Diagnostic.Kind.ERROR) System.out.println("  " + d.getLineNumber() + ":" + d.getColumnNumber() + " " + d.getCode() + " " + d.getMessage(null));
                }
                if (errors != 0 || trees != 1) failures++;
            }
        }
        if (failures != 0) System.exit(1);
    }
}
