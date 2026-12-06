// Parse only. No attribution, annotation processing, compilation, class output or client launch.
// Run from repo root: jshell --feedback concise fabric-mod/docs/deobfuscated-modules/communication/verify-syntax.jsh
import java.nio.file.*;
import javax.tools.*;
import com.sun.source.util.JavacTask;
var sourceRoot = Path.of("fabric-mod/src/client/java/dev/renderhud/deobfuscated/communication");
var compiler = ToolProvider.getSystemJavaCompiler();
var diagnostics = new DiagnosticCollector<JavaFileObject>();
var manager = compiler.getStandardFileManager(diagnostics, null, java.nio.charset.StandardCharsets.UTF_8);
var walk = Files.walk(sourceRoot);
var sources = walk.filter(path -> path.toString().endsWith(".java")).sorted().toList();
walk.close();
var task = (JavacTask)compiler.getTask(null, manager, diagnostics, java.util.List.of("-proc:none"), null, manager.getJavaFileObjectsFromPaths(sources));
var trees = task.parse();
int parsed = 0;
for (var tree : trees) parsed++;
var errors = diagnostics.getDiagnostics().stream().filter(item -> item.getKind() == Diagnostic.Kind.ERROR).toList();
for (var error : errors) System.err.println(error);
System.out.println("{\"status\":\"" + (errors.isEmpty() ? "PASS" : "FAIL") + "\",\"parsedSources\":" + parsed + ",\"syntaxErrors\":" + errors.size() + ",\"limits\":\"Parse only: no type resolution, compilation, AP or client verification\"}");
manager.close();
System.exit(errors.isEmpty() ? 0 : 1);
