package lunardeobf;

import com.sun.source.tree.AssignmentTree;
import com.sun.source.tree.CompilationUnitTree;
import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.VariableTree;
import com.sun.source.util.JavacTask;
import com.sun.source.util.SourcePositions;
import com.sun.source.util.TreePath;
import com.sun.source.util.TreePathScanner;
import com.sun.source.util.Trees;
import java.io.IOException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import javax.lang.model.type.TypeMirror;
import javax.tools.Diagnostic;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaCompiler;
import javax.tools.JavaFileObject;
import javax.tools.SimpleJavaFileObject;
import javax.tools.StandardJavaFileManager;
import javax.tools.StandardLocation;
import javax.tools.ToolProvider;

/**
 * A value javac cannot infer the type arguments of from what it is assigned to or returned as,
 * {@code Constructor<Calendar> c = find(type)} with a {@code Class<? extends Calendar>}: the
 * original said what it wanted, with a cast or type arguments that left nothing in the bytecode.
 * The value is cast to the type of what it is assigned to, through the raw type where javac
 * takes no direct cast; neither costs an instruction when the value's class is that type already.
 */
final class TargetCasts {
    private final List<Path> classpath;
    private StandardJavaFileManager files;

    TargetCasts(List<Path> classpath) {
        this.classpath = classpath;
    }

    private static JavaFileObject file(String text) {
        return new SimpleJavaFileObject(URI.create("string:///Unit.java"), JavaFileObject.Kind.SOURCE) {
            @Override public CharSequence getCharContent(boolean ignoreEncodingErrors) {
                return text;
            }
        };
    }

    private static final List<String> OPTIONS = List.of("-proc:none", "-XDshould-stop.ifError=FLOW", "-Xlint:none", "-nowarn",
            "-Xmaxerrs", "1000");

    private int errors(JavaCompiler compiler, String text) throws IOException {
        DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
        JavacTask task = (JavacTask) compiler.getTask(null, files, diagnostics, OPTIONS, null, List.of(file(text)));
        task.parse();
        task.analyze();
        int count = 0;
        for (Diagnostic<? extends JavaFileObject> diagnostic : diagnostics.getDiagnostics()) {
            count += diagnostic.getKind() == Diagnostic.Kind.ERROR ? 1 : 0;
        }
        return count;
    }

    /** The source with such values cast, as long as each cast leaves javac with fewer errors; null when none does. */
    synchronized String cast(String text) {
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        try {
            if (files == null) {
                files = compiler.getStandardFileManager(null, null, StandardCharsets.UTF_8);
                files.setLocationFromPaths(StandardLocation.CLASS_PATH, classpath);
            }
            String current = text;
            for (int round = 0; round < 8; round++) {
                String next = castOne(compiler, current);
                if (next == null) {
                    break;
                }
                current = next;
            }
            return current.equals(text) ? null : current;
        } catch (IOException | RuntimeException | AssertionError e) {
            return null;
        }
    }

    private String castOne(JavaCompiler compiler, String text) throws IOException {
        DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
        JavacTask task = (JavacTask) compiler.getTask(null, files, diagnostics, OPTIONS, null, List.of(file(text)));
        Trees trees = Trees.instance(task);
        SourcePositions positions = trees.getSourcePositions();
        Iterable<? extends CompilationUnitTree> units = task.parse();
        task.analyze();
        int before = 0;
        List<Long> places = new ArrayList<>();
        for (Diagnostic<? extends JavaFileObject> diagnostic : diagnostics.getDiagnostics()) {
            if (diagnostic.getKind() != Diagnostic.Kind.ERROR) {
                continue;
            }
            before++;
            if ("compiler.err.prob.found.req".equals(diagnostic.getCode()) && diagnostic.getMessage(null).contains("inference variable")) {
                places.add(diagnostic.getPosition());
            }
        }
        // {start, end, target type} of the innermost assigned value around each place.
        List<Object[]> values = new ArrayList<>();
        for (CompilationUnitTree unit : units) {
            for (long place : places) {
                Object[] found = new Object[1];
                new TreePathScanner<Void, Void>() {
                    private void take(ExpressionTree value, String type) {
                        int start = (int) positions.getStartPosition(unit, value);
                        int end = (int) positions.getEndPosition(unit, value);
                        if (type != null && start >= 0 && start <= place && place < end) {
                            found[0] = new Object[] {start, end, type, value.getKind()};
                        }
                    }

                    @Override public Void visitVariable(VariableTree variable, Void unused) {
                        Tree type = variable.getType();
                        if (variable.getInitializer() != null && type != null) {
                            int start = (int) positions.getStartPosition(unit, type);
                            int end = (int) positions.getEndPosition(unit, type);
                            take(variable.getInitializer(), start >= 0 && end > start ? text.substring(start, end) : null);
                        }
                        return super.visitVariable(variable, unused);
                    }

                    @Override public Void visitReturn(com.sun.source.tree.ReturnTree returned, Void unused) {
                        TreePath around = getCurrentPath().getParentPath();
                        while (around != null && !(around.getLeaf() instanceof com.sun.source.tree.MethodTree)
                                && !(around.getLeaf() instanceof com.sun.source.tree.LambdaExpressionTree)
                                && !(around.getLeaf() instanceof com.sun.source.tree.ClassTree)) {
                            around = around.getParentPath();
                        }
                        Tree type = around != null && around.getLeaf() instanceof com.sun.source.tree.MethodTree method ? method.getReturnType() : null;
                        if (returned.getExpression() != null && type != null) {
                            int start = (int) positions.getStartPosition(unit, type);
                            int end = (int) positions.getEndPosition(unit, type);
                            take(returned.getExpression(), start >= 0 && end > start ? text.substring(start, end) : null);
                        }
                        return super.visitReturn(returned, unused);
                    }

                    @Override public Void visitAssignment(AssignmentTree assignment, Void unused) {
                        TypeMirror type = trees.getTypeMirror(new TreePath(getCurrentPath(), assignment.getVariable()));
                        take(assignment.getExpression(), type == null ? null : type.toString());
                        return super.visitAssignment(assignment, unused);
                    }
                }.scan(unit, null);
                if (found[0] != null) {
                    values.add((Object[]) found[0]);
                }
            }
        }
        for (Object[] value : values) {
            String type = (String) value[2];
            int generic = type.indexOf('<');
            if (generic <= 0 || type.equals("var") || type.contains("capture") || type.contains("&") || type.contains("@")
                    || type.contains("<any>") || type.contains("<none>") || type.contains("<anonymous")) {
                continue;
            }
            int start = (int) value[0];
            int end = (int) value[1];
            boolean whole = switch ((Tree.Kind) value[3]) {
                case METHOD_INVOCATION, NEW_CLASS, IDENTIFIER, MEMBER_SELECT, PARENTHESIZED -> true;
                default -> false;
            };
            String inner = whole ? text.substring(start, end) : "(" + text.substring(start, end) + ")";
            for (String cast : List.of("(" + type + ")", "(" + type + ")(" + type.substring(0, generic) + ")")) {
                String candidate = text.substring(0, start) + cast + inner + text.substring(end);
                if (errors(compiler, candidate) < before) {
                    return candidate;
                }
            }
        }
        return null;
    }
}
