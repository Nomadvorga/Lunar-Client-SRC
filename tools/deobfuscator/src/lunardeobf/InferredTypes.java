package lunardeobf;

import com.sun.source.tree.BlockTree;
import com.sun.source.tree.CaseTree;
import com.sun.source.tree.CompilationUnitTree;
import com.sun.source.tree.EnhancedForLoopTree;
import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.ForLoopTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.MemberSelectTree;
import com.sun.source.tree.ParenthesizedTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.VariableTree;
import com.sun.source.util.JavacTask;
import com.sun.source.util.SourcePositions;
import com.sun.source.util.TreePathScanner;
import com.sun.source.util.Trees;
import java.io.IOException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.lang.model.type.DeclaredType;
import javax.lang.model.type.TypeKind;
import javax.lang.model.type.TypeMirror;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaCompiler;
import javax.tools.JavaFileObject;
import javax.tools.SimpleJavaFileObject;
import javax.tools.StandardJavaFileManager;
import javax.tools.StandardLocation;
import javax.tools.ToolProvider;

/**
 * Local variables a decompiler declared without type arguments, {@code Entry e} for
 * {@code Entry<String, Value> e}. Every use of such a variable then needs a cast the original
 * does not have. The type arguments follow from what the variable is set to, so the compiler is
 * asked: the declaration is read as {@code var}, and the type javac gives it is written out.
 */
final class InferredTypes {
    private final List<Path> classpath;
    private StandardJavaFileManager files;

    InferredTypes(List<Path> classpath) {
        this.classpath = classpath;
    }

    private static JavaFileObject file(String text) {
        return new SimpleJavaFileObject(URI.create("string:///Unit.java"), JavaFileObject.Kind.SOURCE) {
            @Override public CharSequence getCharContent(boolean ignoreEncodingErrors) {
                return text;
            }
        };
    }

    private static boolean inferable(ExpressionTree value) {
        while (value instanceof ParenthesizedTree wrapped) {
            value = wrapped.getExpression();
        }
        return switch (value.getKind()) {
            case NULL_LITERAL, LAMBDA_EXPRESSION, MEMBER_REFERENCE, NEW_ARRAY -> false;
            default -> true;
        };
    }

    /**
     * The source with the type arguments written on the raw local declarations inside the given
     * stretches ({start, end} each), or null when none of them gets any. The javac of this
     * program does the work, one source at a time.
     */
    synchronized String refine(String text, List<int[]> ranges) {
        return refine(text, ranges, false);
    }

    /**
     * @param objects also give locals declared as {@code Object} the type of what they are set
     *        to: for a source javac rejects because a value has lost its type on the way
     */
    synchronized String refine(String text, List<int[]> ranges, boolean objects) {
        if (ranges.isEmpty()) {
            return null;
        }
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        // A diagnostic listener is what makes javac record end positions.
        DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
        try {
            if (files == null) {
                files = compiler.getStandardFileManager(null, null, StandardCharsets.UTF_8);
                files.setLocationFromPaths(StandardLocation.CLASS_PATH, classpath);
            }
            // Which variable declarations, counted in reading order, to ask about: number to {start, end, declared name}.
            Map<Integer, Object[]> asked = new HashMap<>();
            JavacTask plain = (JavacTask) compiler.getTask(null, files, diagnostics, List.of("-proc:none"), null, List.of(file(text)));
            SourcePositions positions = Trees.instance(plain).getSourcePositions();
            for (CompilationUnitTree unit : plain.parse()) {
                new TreePathScanner<Void, Void>() {
                    private int count;

                    @Override public Void visitVariable(VariableTree variable, Void unused) {
                        int number = count++;
                        Tree parent = getCurrentPath().getParentPath().getLeaf();
                        Tree type = variable.getType();
                        boolean local = parent instanceof BlockTree || parent instanceof CaseTree || parent instanceof ForLoopTree;
                        boolean looped = parent instanceof EnhancedForLoopTree loop && loop.getVariable() == variable;
                        if ((type instanceof IdentifierTree || type instanceof MemberSelectTree)
                                && (looped || local && variable.getInitializer() != null && inferable(variable.getInitializer()))) {
                            int start = (int) positions.getStartPosition(unit, type);
                            int end = (int) positions.getEndPosition(unit, type);
                            String shown = start >= 0 && end > start ? text.substring(start, end) : "var";
                            for (int[] range : ranges) {
                                if (start >= range[0] && end <= range[1] && !shown.equals("var")) {
                                    asked.put(number, new Object[] {start, end, shown.substring(shown.lastIndexOf('.') + 1)});
                                    break;
                                }
                            }
                        }
                        return super.visitVariable(variable, unused);
                    }
                }.scan(unit, null);
            }
            if (asked.isEmpty()) {
                return null;
            }
            List<Object[]> spans = new ArrayList<>(asked.values());
            spans.sort((a, b) -> Integer.compare((int) b[0], (int) a[0]));
            StringBuilder open = new StringBuilder(text);
            for (Object[] span : spans) {
                open.replace((int) span[0], (int) span[1], "var");
            }
            // Types are wanted also where something else in the source is in error.
            JavacTask task = (JavacTask) compiler.getTask(null, files, diagnostics,
                    List.of("-proc:none", "-XDshould-stop.ifError=FLOW", "-Xlint:none", "-nowarn"), null, List.of(file(open.toString())));
            Trees trees = Trees.instance(task);
            Iterable<? extends CompilationUnitTree> units = task.parse();
            task.analyze();
            // {start, end, type}
            List<Object[]> edits = new ArrayList<>();
            for (CompilationUnitTree unit : units) {
                new TreePathScanner<Void, Void>() {
                    private int count;

                    @Override public Void visitVariable(VariableTree variable, Void unused) {
                        Object[] span = asked.get(count++);
                        TypeMirror type = span == null ? null : trees.getTypeMirror(getCurrentPath());
                        // Arguments that are all Object say less than no arguments: the raw type takes any value.
                        boolean typed = type != null && type.getKind() == TypeKind.DECLARED && !((DeclaredType) type).getTypeArguments().isEmpty()
                                && ((DeclaredType) type).asElement().getSimpleName().contentEquals((String) span[2])
                                && !((DeclaredType) type).getTypeArguments().stream().allMatch(one -> one.toString().equals("java.lang.Object"));
                        boolean found = objects && type != null && span[2].equals("Object")
                                && (type.getKind() == TypeKind.DECLARED || type.getKind() == TypeKind.TYPEVAR || type.getKind() == TypeKind.ARRAY)
                                && !type.toString().equals("java.lang.Object");
                        if (typed || found) {
                            String written = type.toString();
                            if (!written.contains("capture") && !written.contains("&") && !written.contains("@")
                                    && !written.contains("<any>") && !written.contains("<none>") && !written.contains("<anonymous")) {
                                edits.add(new Object[] {span[0], span[1], written});
                            }
                        }
                        return super.visitVariable(variable, unused);
                    }
                }.scan(unit, null);
            }
            if (edits.isEmpty()) {
                return null;
            }
            edits.sort((a, b) -> Integer.compare((int) b[0], (int) a[0]));
            StringBuilder out = new StringBuilder(text);
            for (Object[] edit : edits) {
                out.replace((int) edit[0], (int) edit[1], (String) edit[2]);
            }
            return out.toString();
        } catch (IOException | RuntimeException | AssertionError e) {
            return null;
        }
    }
    /**
     * The source without the casts inside the given stretches that change nothing: javac names
     * them itself when asked to ({@code -Xlint:cast}). A decompiler writes the cast a compiler
     * put in for a generic call, {@code (double[])this.read()}; javac 8 then checks an array
     * type twice, and any javac checks a type the value is already declared with.
     */
    synchronized String withoutRedundantCasts(String text, List<int[]> ranges) {
        if (ranges.isEmpty()) {
            return null;
        }
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
        try {
            if (files == null) {
                files = compiler.getStandardFileManager(null, null, StandardCharsets.UTF_8);
                files.setLocationFromPaths(StandardLocation.CLASS_PATH, classpath);
            }
            JavacTask task = (JavacTask) compiler.getTask(null, files, diagnostics,
                    List.of("-proc:none", "-XDshould-stop.ifError=FLOW", "-Xlint:cast"), null, List.of(file(text)));
            SourcePositions positions = Trees.instance(task).getSourcePositions();
            Iterable<? extends CompilationUnitTree> units = task.parse();
            task.analyze();
            List<Long> redundant = new ArrayList<>();
            for (javax.tools.Diagnostic<? extends JavaFileObject> diagnostic : diagnostics.getDiagnostics()) {
                if ("compiler.warn.redundant.cast".equals(diagnostic.getCode())) {
                    redundant.add(diagnostic.getPosition());
                }
            }
            Trees trees = Trees.instance(task);
            javax.lang.model.util.Types types = task.getTypes();
            // {start, end, the value alone}
            List<Object[]> edits = new ArrayList<>();
            for (CompilationUnitTree unit : units) {
                new TreePathScanner<Void, Void>() {
                    @Override public Void visitTypeCast(com.sun.source.tree.TypeCastTree cast, Void unused) {
                        int start = (int) positions.getStartPosition(unit, cast);
                        int end = (int) positions.getEndPosition(unit, cast);
                        int value = (int) positions.getStartPosition(unit, cast.getExpression());
                        int valueEnd = (int) positions.getEndPosition(unit, cast.getExpression());
                        if (start >= 0 && value > start && valueEnd == end) {
                            for (int[] range : ranges) {
                                if (start >= range[0] && end <= range[1]
                                        && (redundant.stream().anyMatch(at -> at >= start && at < value) || widens(cast))) {
                                    edits.add(new Object[] {start, end, text.substring(value, end)});
                                    break;
                                }
                            }
                        }
                        return super.visitTypeCast(cast, unused);
                    }

                    /** A cast to a supertype: javac needs none, and checks the type all the same when the value comes from a generic call. */
                    private boolean widens(com.sun.source.tree.TypeCastTree cast) {
                        try {
                            TypeMirror to = trees.getTypeMirror(new com.sun.source.util.TreePath(getCurrentPath(), cast.getType()));
                            TypeMirror from = trees.getTypeMirror(new com.sun.source.util.TreePath(getCurrentPath(), cast.getExpression()));
                            return to != null && from != null && to.getKind() == TypeKind.DECLARED && from.getKind() == TypeKind.DECLARED
                                    && types.isSubtype(from, to);
                        } catch (RuntimeException e) {
                            return false;
                        }
                    }
                }.scan(unit, null);
            }
            if (edits.isEmpty()) {
                return null;
            }
            // Of two casts one inside the other, the inner one goes; the outer one is for the next time.
            edits.sort((a, b) -> Integer.compare((int) b[0], (int) a[0]));
            StringBuilder out = new StringBuilder(text);
            int limit = Integer.MAX_VALUE;
            for (Object[] edit : edits) {
                if ((int) edit[1] <= limit) {
                    out.replace((int) edit[0], (int) edit[1], (String) edit[2]);
                    limit = (int) edit[0];
                }
            }
            return out.toString();
        } catch (IOException | RuntimeException | AssertionError e) {
            return null;
        }
    }
}
