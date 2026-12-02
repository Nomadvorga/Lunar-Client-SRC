package lunardeobf;

import com.sun.source.tree.AssignmentTree;
import com.sun.source.tree.BlockTree;
import com.sun.source.tree.CaseTree;
import com.sun.source.tree.CompilationUnitTree;
import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.ForLoopTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.ParenthesizedTree;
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
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.lang.model.element.Element;
import javax.lang.model.element.ElementKind;
import javax.lang.model.element.TypeElement;
import javax.lang.model.type.DeclaredType;
import javax.lang.model.type.TypeKind;
import javax.lang.model.type.TypeMirror;
import javax.lang.model.util.Types;
import javax.tools.Diagnostic;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaCompiler;
import javax.tools.JavaFileObject;
import javax.tools.SimpleJavaFileObject;
import javax.tools.StandardJavaFileManager;
import javax.tools.StandardLocation;
import javax.tools.ToolProvider;

/**
 * A local a decompiler declared with the class of the first value it found for it, where the
 * original's local took values of two classes that only share a superclass:
 * {@code Leaf v = leaf(); .. v = other();} for {@code Node v}. No cast makes the second value fit,
 * so the declaration gets the nearest superclass both values have, and the uses javac then
 * rejects get the cast back to the class they need.
 */
final class WidenedLocals {
    private final List<Path> classpath;
    private StandardJavaFileManager files;

    WidenedLocals(List<Path> classpath) {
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

    /** One local: where its declared type stands, and what it is set to. */
    private static final class Local {
        int start;
        int end;
        TypeMirror declared;
        final List<TypeMirror> values = new ArrayList<>();
    }

    private static boolean plainClass(TypeMirror type) {
        if (type == null || type.getKind() != TypeKind.DECLARED) {
            return false;
        }
        ElementKind kind = ((DeclaredType) type).asElement().getKind();
        return kind == ElementKind.CLASS || kind == ElementKind.ENUM;
    }

    private static ExpressionTree bare(ExpressionTree value) {
        while (value instanceof ParenthesizedTree wrapped) {
            value = wrapped.getExpression();
        }
        return value;
    }

    /**
     * The type of a value; javac keeps none for a value it rejected where it stands, so what a
     * call, a variable or a creation is declared to give stands in for it. Null when unknown.
     */
    private static TypeMirror valueType(Trees trees, TreePath path) {
        TypeMirror type = trees.getTypeMirror(path);
        if (type != null && type.getKind() != TypeKind.ERROR) {
            return type;
        }
        Tree value = path.getLeaf();
        if (value instanceof com.sun.source.tree.MethodInvocationTree call) {
            Element method = trees.getElement(new TreePath(path, call.getMethodSelect()));
            return method instanceof javax.lang.model.element.ExecutableElement executable ? executable.getReturnType() : null;
        }
        if (value instanceof com.sun.source.tree.NewClassTree creation && creation.getClassBody() == null) {
            return trees.getTypeMirror(new TreePath(path, creation.getIdentifier()));
        }
        if (value instanceof IdentifierTree || value instanceof com.sun.source.tree.MemberSelectTree) {
            Element named = trees.getElement(path);
            return named instanceof javax.lang.model.element.VariableElement ? named.asType() : null;
        }
        return null;
    }

    /** How many errors javac finds in the source up to flow analysis. */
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

    /**
     * The source with such locals declared as the superclass, and their uses cast where javac
     * wants it; null when there is no such local or javac is no better off.
     */
    synchronized String widen(String text) {
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
        try {
            if (files == null) {
                files = compiler.getStandardFileManager(null, null, StandardCharsets.UTF_8);
                files.setLocationFromPaths(StandardLocation.CLASS_PATH, classpath);
            }
            JavacTask task = (JavacTask) compiler.getTask(null, files, diagnostics, OPTIONS, null, List.of(file(text)));
            Trees trees = Trees.instance(task);
            Types types = task.getTypes();
            SourcePositions positions = trees.getSourcePositions();
            Iterable<? extends CompilationUnitTree> units = task.parse();
            task.analyze();
            int before = 0;
            for (Diagnostic<? extends JavaFileObject> diagnostic : diagnostics.getDiagnostics()) {
                before += diagnostic.getKind() == Diagnostic.Kind.ERROR ? 1 : 0;
            }
            Map<Element, Local> locals = new LinkedHashMap<>();
            for (CompilationUnitTree unit : units) {
                new TreePathScanner<Void, Void>() {
                    @Override public Void visitVariable(VariableTree variable, Void unused) {
                        Tree parent = getCurrentPath().getParentPath().getLeaf();
                        Element element = trees.getElement(getCurrentPath());
                        Tree type = variable.getType();
                        if (element != null && type != null && (parent instanceof BlockTree || parent instanceof CaseTree || parent instanceof ForLoopTree)) {
                            Local local = new Local();
                            local.start = (int) positions.getStartPosition(unit, type);
                            local.end = (int) positions.getEndPosition(unit, type);
                            local.declared = trees.getTypeMirror(new TreePath(getCurrentPath(), type));
                            if (variable.getInitializer() != null) {
                                local.values.add(valueType(trees, new TreePath(getCurrentPath(), bare(variable.getInitializer()))));
                            }
                            locals.put(element, local);
                        }
                        return super.visitVariable(variable, unused);
                    }

                    @Override public Void visitAssignment(AssignmentTree assignment, Void unused) {
                        if (assignment.getVariable() instanceof IdentifierTree) {
                            Local local = locals.get(trees.getElement(new TreePath(getCurrentPath(), assignment.getVariable())));
                            if (local != null) {
                                local.values.add(valueType(trees, new TreePath(getCurrentPath(), bare(assignment.getExpression()))));
                            }
                        }
                        return super.visitAssignment(assignment, unused);
                    }
                }.scan(unit, null);
            }
            // {start, end, new type}, and for each widened local what its uses may be cast to.
            List<Object[]> edits = new ArrayList<>();
            Map<Integer, List<String>> casts = new LinkedHashMap<>();
            for (Local local : locals.values()) {
                if (!plainClass(local.declared) || local.start < 0 || local.end <= local.start) {
                    continue;
                }
                TypeMirror declared = types.erasure(local.declared);
                TypeMirror wide = declared;
                List<String> narrow = new ArrayList<>(List.of(text.substring(local.start, local.end)));
                for (TypeMirror value : local.values) {
                    if (!plainClass(value)) {
                        continue;
                    }
                    TypeMirror erased = types.erasure(value);
                    if (types.isSubtype(erased, wide) || types.isSubtype(declared, erased)) {
                        continue;
                    }
                    while (wide.getKind() == TypeKind.DECLARED && !types.isSubtype(erased, wide)) {
                        TypeMirror above = ((TypeElement) ((DeclaredType) wide).asElement()).getSuperclass();
                        wide = above.getKind() == TypeKind.DECLARED ? types.erasure(above) : above;
                    }
                    if (!narrow.contains(erased.toString())) {
                        narrow.add(erased.toString());
                    }
                }
                if (wide != declared && wide.getKind() == TypeKind.DECLARED && narrow.size() > 1) {
                    edits.add(new Object[] {local.start, local.end, wide.toString()});
                    casts.put(local.start, narrow);
                }
            }
            if (edits.isEmpty() || edits.size() > 16) {
                return null;
            }
            edits.sort((a, b) -> Integer.compare((int) a[0], (int) b[0]));
            StringBuilder out = new StringBuilder();
            // Where each widened declaration's type starts in the changed text, with the classes its uses may be cast to.
            java.util.TreeMap<Integer, List<String>> starts = new java.util.TreeMap<>();
            int from = 0;
            for (Object[] edit : edits) {
                out.append(text, from, (int) edit[0]);
                starts.put(out.length(), casts.get((int) edit[0]));
                out.append((String) edit[2]);
                from = (int) edit[1];
            }
            String widened = out.append(text, from, text.length()).toString();
            for (int round = 0; round < 48; round++) {
                String next = castOne(compiler, widened, starts);
                if (next == null) {
                    break;
                }
                widened = next;
            }
            return errors(compiler, widened) < before ? widened : null;
        } catch (IOException | RuntimeException | AssertionError e) {
            return null;
        }
    }

    /**
     * The text with one more use of a widened local cast to a class it was declared or set as: the
     * first use in a line javac complains about that has fewer errors that way. Null when no use is left.
     */
    private String castOne(JavaCompiler compiler, String text, java.util.TreeMap<Integer, List<String>> starts) throws IOException {
        DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
        JavacTask task = (JavacTask) compiler.getTask(null, files, diagnostics, OPTIONS, null, List.of(file(text)));
        Trees trees = Trees.instance(task);
        SourcePositions positions = trees.getSourcePositions();
        Iterable<? extends CompilationUnitTree> units = task.parse();
        task.analyze();
        java.util.Set<Long> lines = new java.util.HashSet<>();
        int now = 0;
        for (Diagnostic<? extends JavaFileObject> diagnostic : diagnostics.getDiagnostics()) {
            if (diagnostic.getKind() == Diagnostic.Kind.ERROR) {
                now++;
                lines.add(diagnostic.getLineNumber());
            }
        }
        if (now == 0) {
            return null;
        }
        // {start, end} of a use, with the classes to try.
        List<Object[]> uses = new ArrayList<>();
        for (CompilationUnitTree unit : units) {
            Map<Element, List<String>> widened = new java.util.HashMap<>();
            new TreePathScanner<Void, Void>() {
                @Override public Void visitVariable(VariableTree variable, Void unused) {
                    List<String> narrow = variable.getType() == null ? null : starts.get((int) positions.getStartPosition(unit, variable.getType()));
                    Element element = narrow == null ? null : trees.getElement(getCurrentPath());
                    if (element != null) {
                        widened.put(element, narrow);
                    }
                    return super.visitVariable(variable, unused);
                }

                @Override public Void visitIdentifier(IdentifierTree identifier, Void unused) {
                    Tree parent = getCurrentPath().getParentPath().getLeaf();
                    List<String> narrow = widened.isEmpty() ? null : widened.get(trees.getElement(getCurrentPath()));
                    int start = (int) positions.getStartPosition(unit, identifier);
                    boolean set = parent instanceof AssignmentTree assignment && assignment.getVariable() == identifier;
                    boolean cast = parent instanceof com.sun.source.tree.TypeCastTree;
                    if (narrow != null && !set && !cast && start >= 0 && lines.contains(unit.getLineMap().getLineNumber(start))) {
                        uses.add(new Object[] {start, (int) positions.getEndPosition(unit, identifier), narrow});
                    }
                    return super.visitIdentifier(identifier, unused);
                }
            }.scan(unit, null);
        }
        for (Object[] use : uses) {
            int start = (int) use[0];
            int end = (int) use[1];
            @SuppressWarnings("unchecked") List<String> narrow = (List<String>) use[2];
            for (String type : narrow) {
                String candidate = text.substring(0, start) + "((" + type + ")" + text.substring(start, end) + ")" + text.substring(end);
                if (errors(compiler, candidate) < now) {
                    java.util.TreeMap<Integer, List<String>> moved = new java.util.TreeMap<>();
                    starts.forEach((at, classes) -> moved.put(at > start ? at + type.length() + 4 : at, classes));
                    starts.clear();
                    starts.putAll(moved);
                    return candidate;
                }
            }
        }
        return null;
    }
}
