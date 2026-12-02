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
                Map<String, String> imported = imported(unit);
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
                                    asked.put(number, new Object[] {start, end, shown.substring(shown.lastIndexOf('.') + 1), imported.get(shown)});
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
            Map<VariableTree, Object[]> wanted = numbered(units, asked);
            task.analyze();
            // {start, end, type}
            List<Object[]> edits = new ArrayList<>();
            for (CompilationUnitTree unit : units) {
                new TreePathScanner<Void, Void>() {
                    @Override public Void visitVariable(VariableTree variable, Void unused) {
                        Object[] span = wanted.get(variable);
                        TypeMirror type = span == null ? null : trees.getTypeMirror(getCurrentPath());
                        type = type == null ? null : declaredSuper(task.getTypes(), type, (String) span[3]);
                        // Arguments that are all Object say less than no arguments: the raw type takes any value.
                        boolean typed = type != null && type.getKind() == TypeKind.DECLARED && !((DeclaredType) type).getTypeArguments().isEmpty()
                                && ((DeclaredType) type).asElement().getSimpleName().contentEquals((String) span[2])
                                && !((DeclaredType) type).getTypeArguments().stream().allMatch(one -> one.toString().equals("java.lang.Object"));
                        boolean found = objects && type != null && span[2].equals("Object")
                                && (type.getKind() == TypeKind.DECLARED || type.getKind() == TypeKind.TYPEVAR || type.getKind() == TypeKind.ARRAY)
                                && !type.toString().equals("java.lang.Object");
                        // A raw class where the value is of a type variable below it: what a lambda is given must be of the variable.
                        boolean bound = type != null && type.getKind() == TypeKind.TYPEVAR
                                && ((javax.lang.model.type.TypeVariable) type).getUpperBound() instanceof DeclaredType upper
                                && upper.asElement().getSimpleName().contentEquals((String) span[2]);
                        if (typed || found || bound) {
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
    private static final java.util.Set<String> ADDERS = java.util.Set.of("add", "addFirst", "addLast", "push", "offer");

    /**
     * The source with the raw collections it makes and fills itself, {@code ArrayList list = new ArrayList();
     * list.add(value);}, declared with the type of a value they are given, where javac then finds
     * fewer errors: what is read from a raw collection is an Object, which a lambda or a loop over
     * it cannot use. Null when no such local helps.
     */
    synchronized String withElementTypes(String text) {
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
        try {
            if (files == null) {
                files = compiler.getStandardFileManager(null, null, StandardCharsets.UTF_8);
                files.setLocationFromPaths(StandardLocation.CLASS_PATH, classpath);
            }
            JavacTask task = (JavacTask) compiler.getTask(null, files, diagnostics,
                    List.of("-proc:none", "-XDshould-stop.ifError=FLOW", "-Xlint:none", "-nowarn"), null, List.of(file(text)));
            Trees trees = Trees.instance(task);
            SourcePositions positions = trees.getSourcePositions();
            Iterable<? extends CompilationUnitTree> units = task.parse();
            task.analyze();
            // Per raw local: where its type and the class it is made of end.
            Map<javax.lang.model.element.Element, int[]> raw = new java.util.LinkedHashMap<>();
            Map<javax.lang.model.element.Element, List<String>> given = new HashMap<>();
            for (CompilationUnitTree unit : units) {
                new TreePathScanner<Void, Void>() {
                    @Override public Void visitVariable(VariableTree variable, Void unused) {
                        Tree type = variable.getType();
                        if ((type instanceof IdentifierTree || type instanceof MemberSelectTree)
                                && variable.getInitializer() instanceof com.sun.source.tree.NewClassTree made && made.getClassBody() == null
                                && (made.getIdentifier() instanceof IdentifierTree || made.getIdentifier() instanceof MemberSelectTree)) {
                            javax.lang.model.element.Element element = trees.getElement(getCurrentPath());
                            TypeMirror mirror = trees.getTypeMirror(getCurrentPath());
                            int typeEnd = (int) positions.getEndPosition(unit, type);
                            int madeEnd = (int) positions.getEndPosition(unit, made.getIdentifier());
                            if (element != null && element.getKind() == javax.lang.model.element.ElementKind.LOCAL_VARIABLE
                                    && mirror != null && mirror.getKind() == TypeKind.DECLARED && ((DeclaredType) mirror).getTypeArguments().isEmpty()
                                    && ((javax.lang.model.element.TypeElement) ((DeclaredType) mirror).asElement()).getTypeParameters().size() == 1
                                    && typeEnd > 0 && madeEnd > typeEnd) {
                                raw.put(element, new int[] {typeEnd, madeEnd});
                            }
                        }
                        return super.visitVariable(variable, unused);
                    }

                    @Override public Void visitMethodInvocation(com.sun.source.tree.MethodInvocationTree node, Void unused) {
                        if (node.getMethodSelect() instanceof MemberSelectTree select && select.getExpression() instanceof IdentifierTree
                                && node.getArguments().size() == 1 && ADDERS.contains(select.getIdentifier().toString())) {
                            com.sun.source.util.TreePath selected = new com.sun.source.util.TreePath(getCurrentPath(), select);
                            javax.lang.model.element.Element receiver = trees.getElement(new com.sun.source.util.TreePath(selected, select.getExpression()));
                            TypeMirror value = raw.containsKey(receiver)
                                    ? trees.getTypeMirror(new com.sun.source.util.TreePath(getCurrentPath(), node.getArguments().get(0))) : null;
                            String written = value == null ? null : value.getKind().isPrimitive()
                                    ? task.getTypes().boxedClass((javax.lang.model.type.PrimitiveType) value).getQualifiedName().toString()
                                    : value.getKind() == TypeKind.DECLARED || value.getKind() == TypeKind.TYPEVAR || value.getKind() == TypeKind.ARRAY
                                            ? value.toString() : null;
                            // A type that cannot be written down, Class<capture of ?>, still has a raw form.
                            if (written != null && value.getKind() == TypeKind.DECLARED && (written.contains("capture") || written.contains("@"))) {
                                written = task.getTypes().erasure(value).toString();
                            }
                            if (written != null && !written.equals("java.lang.Object") && !written.contains("capture") && !written.contains("&")
                                    && !written.contains("@") && !written.contains("<any>") && !written.contains("<none>")
                                    && !written.contains("<anonymous") && !written.contains("<null>")
                                    && !given.computeIfAbsent(receiver, k -> new ArrayList<>()).contains(written)) {
                                given.get(receiver).add(written);
                            }
                        }
                        return super.visitMethodInvocation(node, unused);
                    }
                }.scan(unit, null);
            }
            List<javax.lang.model.element.Element> locals = new ArrayList<>(given.keySet());
            locals.sort((a, b) -> Integer.compare(raw.get(b)[0], raw.get(a)[0]));
            int count = locals.isEmpty() ? -1 : errors(compiler, text);
            String current = text;
            // From the last one on, so that the places of the ones still to try stay where they are.
            for (javax.lang.model.element.Element local : locals) {
                int[] ends = raw.get(local);
                for (String type : count <= 0 ? List.<String>of() : given.get(local)) {
                    String trial = current.substring(0, ends[0]) + "<" + type + ">" + current.substring(ends[0], ends[1]) + "<>" + current.substring(ends[1]);
                    int after = errors(compiler, trial);
                    if (after >= 0 && after < count) {
                        current = trial;
                        count = after;
                        break;
                    }
                }
            }
            return current.equals(text) ? null : current;
        } catch (IOException | RuntimeException | AssertionError e) {
            return null;
        }
    }

    /**
     * The declarations with the given numbers in reading order. They are looked up before the
     * analysis, which adds declarations of its own to the trees: the constructor and the accessors
     * of a record have parameters no source has.
     */
    /** The classes a source imports by name: simple name to the name in full. */
    private static Map<String, String> imported(CompilationUnitTree unit) {
        Map<String, String> imported = new HashMap<>();
        for (com.sun.source.tree.ImportTree one : unit.getImports()) {
            String name = one.getQualifiedIdentifier().toString();
            if (!one.isStatic() && !name.endsWith("*")) {
                imported.put(name.substring(name.lastIndexOf('.') + 1), name);
            }
        }
        return imported;
    }

    /**
     * The type as the class a local is declared as sees it: a value of another class of the same
     * simple name, {@code Object2ObjectMap.Entry<K, V>} for a local declared {@code Map.Entry},
     * gives the local the type arguments, not the class.
     *
     * @param declared the imported name of the class the local is declared as, or null when it is not known
     */
    private static TypeMirror declaredSuper(javax.lang.model.util.Types types, TypeMirror type, String declared) {
        if (declared == null || type.getKind() != TypeKind.DECLARED
                || ((javax.lang.model.element.TypeElement) ((DeclaredType) type).asElement()).getQualifiedName().contentEquals(declared)) {
            return type;
        }
        List<TypeMirror> open = new ArrayList<>(List.of(type));
        for (int at = 0; at < open.size() && at < 64; at++) {
            for (TypeMirror upper : types.directSupertypes(open.get(at))) {
                if (upper.getKind() == TypeKind.DECLARED
                        && ((javax.lang.model.element.TypeElement) ((DeclaredType) upper).asElement()).getQualifiedName().contentEquals(declared)) {
                    return upper;
                }
                open.add(upper);
            }
        }
        return type;
    }

    private static Map<VariableTree, Object[]> numbered(Iterable<? extends CompilationUnitTree> units, Map<Integer, Object[]> asked) {
        Map<VariableTree, Object[]> wanted = new java.util.IdentityHashMap<>();
        for (CompilationUnitTree unit : units) {
            new TreePathScanner<Void, Void>() {
                private int count;

                @Override public Void visitVariable(VariableTree variable, Void unused) {
                    Object[] span = asked.get(count++);
                    if (span != null) {
                        wanted.put(variable, span);
                    }
                    return super.visitVariable(variable, unused);
                }
            }.scan(unit, null);
        }
        return wanted;
    }

    /**
     * The source with every {@code new X<>(..)} given the type arguments javac infers for it, for
     * a source level that has no diamond; where they cannot be written down the raw type stands.
     * Null when the source has no diamond.
     */
    synchronized String withoutDiamonds(String text) {
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
        try {
            if (files == null) {
                files = compiler.getStandardFileManager(null, null, StandardCharsets.UTF_8);
                files.setLocationFromPaths(StandardLocation.CLASS_PATH, classpath);
            }
            JavacTask task = (JavacTask) compiler.getTask(null, files, diagnostics,
                    List.of("-proc:none", "-XDshould-stop.ifError=FLOW", "-Xlint:none", "-nowarn"), null, List.of(file(text)));
            Trees trees = Trees.instance(task);
            SourcePositions positions = trees.getSourcePositions();
            Iterable<? extends CompilationUnitTree> units = task.parse();
            task.analyze();
            // {start, end, arguments}
            List<Object[]> edits = new ArrayList<>();
            for (CompilationUnitTree unit : units) {
                new TreePathScanner<Void, Void>() {
                    @Override public Void visitNewClass(com.sun.source.tree.NewClassTree made, Void unused) {
                        if (made.getIdentifier() instanceof com.sun.source.tree.ParameterizedTypeTree named
                                && named.getTypeArguments().isEmpty() && made.getClassBody() == null) {
                            int start = (int) positions.getEndPosition(unit, named.getType());
                            int end = (int) positions.getEndPosition(unit, named);
                            if (start >= 0 && end > start && text.substring(start, end).matches("\\s*<\\s*>")) {
                                TypeMirror type = trees.getTypeMirror(getCurrentPath());
                                String written = "";
                                if (type != null && type.getKind() == TypeKind.DECLARED && !((DeclaredType) type).getTypeArguments().isEmpty()) {
                                    String arguments = ((DeclaredType) type).getTypeArguments().toString();
                                    if (!arguments.contains("capture") && !arguments.contains("&") && !arguments.contains("@")
                                            && !arguments.contains("<any>") && !arguments.contains("<none>") && !arguments.contains("<anonymous")) {
                                        written = "<" + arguments + ">";
                                    }
                                }
                                edits.add(new Object[] {start, end, written});
                            }
                        }
                        return super.visitNewClass(made, unused);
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
     * The source with a cast to the raw result type on each call that starts at one of the given
     * places, where javac found no type arguments that fit both the call and what its result goes
     * to: {@code this.cache = (Cache)make(builder)}. The original had an unchecked cast there, which
     * leaves no instruction because the erased type is the same. Null when there is no such call.
     */
    synchronized String withRawResults(String text, List<Integer> places) {
        if (places.isEmpty()) {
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
                    List.of("-proc:none", "-XDshould-stop.ifError=FLOW", "-Xlint:none", "-nowarn"), null, List.of(file(text)));
            Trees trees = Trees.instance(task);
            SourcePositions positions = trees.getSourcePositions();
            javax.lang.model.util.Types types = task.getTypes();
            Iterable<? extends CompilationUnitTree> units = task.parse();
            task.analyze();
            // {start, end, raw type}
            List<Object[]> edits = new ArrayList<>();
            for (CompilationUnitTree unit : units) {
                new TreePathScanner<Void, Void>() {
                    @Override public Void visitMethodInvocation(com.sun.source.tree.MethodInvocationTree call, Void unused) {
                        int start = (int) positions.getStartPosition(unit, call);
                        int end = (int) positions.getEndPosition(unit, call);
                        if (start >= 0 && end > start && places.contains(start)
                                && !(getCurrentPath().getParentPath().getLeaf() instanceof com.sun.source.tree.TypeCastTree)
                                && trees.getElement(new com.sun.source.util.TreePath(getCurrentPath(), call.getMethodSelect()))
                                        instanceof javax.lang.model.element.ExecutableElement method
                                && method.getReturnType().getKind() == TypeKind.DECLARED
                                && !((DeclaredType) method.getReturnType()).getTypeArguments().isEmpty()) {
                            edits.add(new Object[] {start, end, types.erasure(method.getReturnType()).toString()});
                        }
                        return super.visitMethodInvocation(call, unused);
                    }
                }.scan(unit, null);
            }
            if (edits.isEmpty()) {
                return null;
            }
            edits.sort((a, b) -> Integer.compare((int) b[0], (int) a[0]));
            StringBuilder out = new StringBuilder(text);
            int limit = Integer.MAX_VALUE;
            for (Object[] edit : edits) {
                if ((int) edit[1] <= limit) {
                    out.insert((int) edit[1], ")");
                    out.insert((int) edit[0], "((" + edit[2] + ")");
                    limit = (int) edit[0];
                }
            }
            return out.toString();
        } catch (IOException | RuntimeException | AssertionError e) {
            return null;
        }
    }

    /**
     * The source with a cast to the raw type on arguments of the calls javac rejects at the given
     * places ({start, end} of what it points at): the arguments whose type has a wildcard, which
     * javac captures into a type no parameter of the call can name, {@code a.compose((Result)other)}
     * for a {@code Result<?, ?> other}. The original had an unchecked cast there, which leaves no
     * instruction because the erased type is the same. Kept per call, and only where javac then
     * finds fewer errors. Null when there is no such call.
     */
    synchronized String withRawArguments(String text, List<int[]> places) {
        if (places.isEmpty()) {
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
                    List.of("-proc:none", "-XDshould-stop.ifError=FLOW", "-Xlint:none", "-nowarn"), null, List.of(file(text)));
            Trees trees = Trees.instance(task);
            SourcePositions positions = trees.getSourcePositions();
            javax.lang.model.util.Types types = task.getTypes();
            Iterable<? extends CompilationUnitTree> units = task.parse();
            task.analyze();
            // Per call, its arguments to cast: {start, end, raw type, whether the argument needs parentheses}.
            List<List<Object[]>> calls = new ArrayList<>();
            for (CompilationUnitTree unit : units) {
                new TreePathScanner<Void, Void>() {
                    @Override public Void visitMethodInvocation(com.sun.source.tree.MethodInvocationTree call, Void unused) {
                        int start = (int) positions.getStartPosition(unit, call.getMethodSelect());
                        int end = (int) positions.getEndPosition(unit, call.getMethodSelect());
                        boolean rejected = false;
                        for (int[] place : places) {
                            rejected |= start >= 0 && place[0] == start && (place[1] == end || place[1] < 0);
                        }
                        List<Object[]> wild = new ArrayList<>();
                        for (ExpressionTree argument : rejected ? call.getArguments() : List.<ExpressionTree>of()) {
                            ExpressionTree value = argument;
                            while (value instanceof ParenthesizedTree wrapped) {
                                value = wrapped.getExpression();
                            }
                            int from = (int) positions.getStartPosition(unit, argument);
                            int to = (int) positions.getEndPosition(unit, argument);
                            TypeMirror type = inferable(value) && from >= 0 && to > from
                                    ? trees.getTypeMirror(new com.sun.source.util.TreePath(getCurrentPath(), argument)) : null;
                            if (type != null && type.getKind() == TypeKind.DECLARED && !((DeclaredType) type).getTypeArguments().isEmpty()
                                    && (type.toString().contains("?") || type.toString().contains("capture"))) {
                                boolean simple = switch (argument.getKind()) {
                                    case IDENTIFIER, MEMBER_SELECT, METHOD_INVOCATION, PARENTHESIZED, NEW_CLASS, ARRAY_ACCESS -> true;
                                    default -> false;
                                };
                                wild.add(new Object[] {from, to, types.erasure(type).toString(), simple});
                            }
                        }
                        if (!wild.isEmpty()) {
                            calls.add(wild);
                        }
                        return super.visitMethodInvocation(call, unused);
                    }
                }.scan(unit, null);
            }
            if (calls.isEmpty() || calls.size() > 32) {
                return null;
            }
            // From the end of the text backwards, so that the places of the calls not yet tried stay.
            calls.sort((a, b) -> Integer.compare((int) b.get(0)[0], (int) a.get(0)[0]));
            int before = errors(compiler, text);
            String current = text;
            int limit = Integer.MAX_VALUE;
            for (List<Object[]> call : calls) {
                if ((int) call.get(call.size() - 1)[1] > limit) {
                    continue;
                }
                StringBuilder candidate = new StringBuilder(current);
                for (int i = call.size() - 1; i >= 0; i--) {
                    Object[] edit = call.get(i);
                    if (!(boolean) edit[3]) {
                        candidate.insert((int) edit[1], ")");
                    }
                    candidate.insert((int) edit[0], "(" + edit[2] + ")" + ((boolean) edit[3] ? "" : "("));
                }
                int now = errors(compiler, candidate.toString());
                if (now < before) {
                    current = candidate.toString();
                    before = now;
                    limit = (int) call.get(0)[0];
                }
            }
            return current.equals(text) ? null : current;
        } catch (IOException | RuntimeException | AssertionError e) {
            return null;
        }
    }

    /**
     * The source with the type of its value on each local, inside the given stretches, that is
     * declared raw and set to a cast to that raw type of a value that has the type with arguments
     * already: {@code Result r = (Result)f.apply(x)} for a {@code Function<X, Result<?>> f}. The
     * cast goes as well; javac checks the type of what a generic call returns either way. A raw
     * local takes the type arguments from every call it is passed to or made on. Null when none.
     */
    synchronized String withoutRawDeclarationCasts(String text, List<int[]> ranges) {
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
                    List.of("-proc:none", "-XDshould-stop.ifError=FLOW", "-Xlint:none", "-nowarn"), null, List.of(file(text)));
            Trees trees = Trees.instance(task);
            SourcePositions positions = trees.getSourcePositions();
            javax.lang.model.util.Types types = task.getTypes();
            Iterable<? extends CompilationUnitTree> units = task.parse();
            task.analyze();
            // {start, end, replacement}
            List<Object[]> edits = new ArrayList<>();
            for (CompilationUnitTree unit : units) {
                new TreePathScanner<Void, Void>() {
                    @Override public Void visitVariable(VariableTree variable, Void unused) {
                        Tree parent = getCurrentPath().getParentPath().getLeaf();
                        Tree declared = variable.getType();
                        if ((parent instanceof BlockTree || parent instanceof CaseTree)
                                && (declared instanceof IdentifierTree || declared instanceof MemberSelectTree)
                                && variable.getInitializer() instanceof com.sun.source.tree.TypeCastTree cast) {
                            int start = (int) positions.getStartPosition(unit, declared);
                            int end = (int) positions.getEndPosition(unit, declared);
                            int from = (int) positions.getStartPosition(unit, cast);
                            int value = (int) positions.getStartPosition(unit, cast.getExpression());
                            String written = start >= 0 && end > start && from > end && value > from ? valueType(cast) : null;
                            for (int[] range : written == null ? List.<int[]>of() : ranges) {
                                if (start >= range[0] && value <= range[1]) {
                                    edits.add(new Object[] {start, end, written});
                                    edits.add(new Object[] {from, value, ""});
                                    break;
                                }
                            }
                        }
                        return super.visitVariable(variable, unused);
                    }

                    /** The type of the value under a cast to the raw form of that type, as it can be written; else null. */
                    private String valueType(com.sun.source.tree.TypeCastTree cast) {
                        try {
                            com.sun.source.util.TreePath path = new com.sun.source.util.TreePath(getCurrentPath(), cast);
                            TypeMirror to = trees.getTypeMirror(new com.sun.source.util.TreePath(path, cast.getType()));
                            TypeMirror from = trees.getTypeMirror(new com.sun.source.util.TreePath(path, cast.getExpression()));
                            TypeMirror local = trees.getTypeMirror(getCurrentPath());
                            if (to == null || from == null || local == null || to.getKind() != TypeKind.DECLARED || from.getKind() != TypeKind.DECLARED
                                    || !((DeclaredType) to).getTypeArguments().isEmpty() || ((DeclaredType) from).getTypeArguments().isEmpty()
                                    || !types.isSameType(types.erasure(from), to) || !types.isSameType(local, to)) {
                                return null;
                            }
                            String written = from.toString().replaceAll("capture#\\d+ of ", "");
                            return written.contains("capture") || written.contains("&") || written.contains("@") || written.contains("<any>")
                                    || written.contains("<none>") || written.contains("<anonymous") ? null : written;
                        } catch (RuntimeException e) {
                            return null;
                        }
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
     * The source with, on each local inside the given stretches that is declared raw and set to a
     * lambda or a method reference, {@code Fn f = a -> b -> a.apply(b)}, the type of the parameter
     * it is passed as, {@code Lib.<X, Y>make(f)}: a lambda has no type of its own, so the raw
     * local makes its parameters Objects. Kept per local, and only where javac then finds fewer
     * errors. Null when there is none.
     */
    synchronized String withParameterTypes(String text, List<int[]> ranges) {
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
                    List.of("-proc:none", "-XDshould-stop.ifError=FLOW", "-Xlint:none", "-nowarn"), null, List.of(file(text)));
            Trees trees = Trees.instance(task);
            SourcePositions positions = trees.getSourcePositions();
            Iterable<? extends CompilationUnitTree> units = task.parse();
            task.analyze();
            // {start, end, type} of a declared type to write
            List<Object[]> edits = new ArrayList<>();
            for (CompilationUnitTree unit : units) {
                Map<javax.lang.model.element.Element, int[]> raw = new HashMap<>();
                new TreePathScanner<Void, Void>() {
                    @Override public Void visitVariable(VariableTree variable, Void unused) {
                        Tree type = variable.getType();
                        ExpressionTree value = variable.getInitializer();
                        while (value instanceof ParenthesizedTree wrapped) {
                            value = wrapped.getExpression();
                        }
                        int start = type == null ? -1 : (int) positions.getStartPosition(unit, type);
                        int end = type == null ? -1 : (int) positions.getEndPosition(unit, type);
                        int from = (int) positions.getStartPosition(unit, variable);
                        int to = (int) positions.getEndPosition(unit, variable);
                        boolean complained = false;
                        for (int[] range : ranges) {
                            complained |= from <= range[1] && to >= range[0];
                        }
                        javax.lang.model.element.Element element = trees.getElement(getCurrentPath());
                        if (complained && element != null && (type instanceof IdentifierTree || type instanceof MemberSelectTree)
                                && value != null && (value.getKind() == Tree.Kind.LAMBDA_EXPRESSION || value.getKind() == Tree.Kind.MEMBER_REFERENCE)
                                && start >= 0 && end > start && getCurrentPath().getParentPath().getLeaf() instanceof BlockTree) {
                            raw.put(element, new int[] {start, end});
                        }
                        return super.visitVariable(variable, unused);
                    }
                }.scan(unit, null);
                new TreePathScanner<Void, Void>() {
                    @Override public Void visitMethodInvocation(com.sun.source.tree.MethodInvocationTree call, Void unused) {
                        for (int i = 0; i < call.getArguments().size() && !raw.isEmpty(); i++) {
                            ExpressionTree argument = call.getArguments().get(i);
                            int[] span = argument instanceof IdentifierTree
                                    ? raw.get(trees.getElement(new com.sun.source.util.TreePath(getCurrentPath(), argument))) : null;
                            TypeMirror called = span == null ? null
                                    : trees.getTypeMirror(new com.sun.source.util.TreePath(getCurrentPath(), call.getMethodSelect()));
                            if (called instanceof javax.lang.model.type.ExecutableType method && i < method.getParameterTypes().size()
                                    && method.getParameterTypes().get(i) instanceof DeclaredType wanted && !wanted.getTypeArguments().isEmpty()) {
                                String declared = text.substring(span[0], span[1]);
                                String written = wanted.toString();
                                if (wanted.asElement().getSimpleName().contentEquals(declared.substring(declared.lastIndexOf('.') + 1))
                                        && !written.contains("capture") && !written.contains("&") && !written.contains("@")
                                        && !written.contains("<any>") && !written.contains("<none>") && !written.contains("<anonymous")) {
                                    edits.add(new Object[] {span[0], span[1], written});
                                }
                            }
                        }
                        return super.visitMethodInvocation(call, unused);
                    }
                }.scan(unit, null);
            }
            edits.sort((a, b) -> Integer.compare((int) b[0], (int) a[0]));
            int before = edits.isEmpty() ? -1 : errors(compiler, text);
            String current = text;
            int limit = Integer.MAX_VALUE;
            for (Object[] edit : edits) {
                if ((int) edit[1] > limit) {
                    continue;
                }
                String candidate = current.substring(0, (int) edit[0]) + edit[2] + current.substring((int) edit[1]);
                int now = errors(compiler, candidate);
                if (now < before) {
                    current = candidate;
                    before = now;
                    limit = (int) edit[0];
                }
            }
            return current.equals(text) ? null : current;
        } catch (IOException | RuntimeException | AssertionError e) {
            return null;
        }
    }

    /**
     * The source with, on each local that is given to a call javac rejects at one of the places,
     * a type all the values the local is set to share, {@code Optic<?, S, T>} for a local declared
     * {@code App2} that is set to a {@code Lens<S, T>} here and an {@code Affine<S, T>} there: a
     * decompiler picks one of the supertypes the values have in common, and not always the one the
     * local is used as. Kept where javac then finds fewer errors. Null when there is none.
     */
    synchronized String withSharedTypes(String text, List<Integer> places) {
        if (places.isEmpty()) {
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
                    List.of("-proc:none", "-XDshould-stop.ifError=FLOW", "-Xlint:none", "-nowarn"), null, List.of(file(text)));
            Trees trees = Trees.instance(task);
            SourcePositions positions = trees.getSourcePositions();
            javax.lang.model.util.Types types = task.getTypes();
            Iterable<? extends CompilationUnitTree> units = task.parse();
            task.analyze();
            // Per local: {start, end} of its declared type, then the candidates to write there.
            List<Object[]> locals = new ArrayList<>();
            for (CompilationUnitTree unit : units) {
                java.util.Set<javax.lang.model.element.Element> given = new java.util.LinkedHashSet<>();
                new TreePathScanner<Void, Void>() {
                    @Override public Void visitMethodInvocation(com.sun.source.tree.MethodInvocationTree call, Void unused) {
                        given(call, call.getArguments());
                        return super.visitMethodInvocation(call, unused);
                    }

                    @Override public Void visitNewClass(com.sun.source.tree.NewClassTree made, Void unused) {
                        given(made, made.getArguments());
                        return super.visitNewClass(made, unused);
                    }

                    private void given(Tree call, List<? extends ExpressionTree> arguments) {
                        int start = (int) positions.getStartPosition(unit, call);
                        int end = (int) positions.getEndPosition(unit, call);
                        boolean rejected = false;
                        for (int place : places) {
                            rejected |= start >= 0 && place >= start && place < end;
                        }
                        for (ExpressionTree argument : rejected ? arguments : List.<ExpressionTree>of()) {
                            javax.lang.model.element.Element element = argument instanceof IdentifierTree
                                    ? trees.getElement(new com.sun.source.util.TreePath(getCurrentPath(), argument)) : null;
                            if (element != null && element.getKind() == javax.lang.model.element.ElementKind.LOCAL_VARIABLE) {
                                given.add(element);
                            }
                        }
                    }
                }.scan(unit, null);
                Map<javax.lang.model.element.Element, int[]> spans = new HashMap<>();
                Map<javax.lang.model.element.Element, List<TypeMirror>> values = new HashMap<>();
                new TreePathScanner<Void, Void>() {
                    @Override public Void visitVariable(VariableTree variable, Void unused) {
                        javax.lang.model.element.Element element = trees.getElement(getCurrentPath());
                        Tree type = variable.getType();
                        if (given.contains(element) && (type instanceof IdentifierTree || type instanceof MemberSelectTree)) {
                            spans.put(element, new int[] {(int) positions.getStartPosition(unit, type), (int) positions.getEndPosition(unit, type)});
                            set(element, variable.getInitializer());
                        }
                        return super.visitVariable(variable, unused);
                    }

                    @Override public Void visitAssignment(com.sun.source.tree.AssignmentTree assignment, Void unused) {
                        javax.lang.model.element.Element element = assignment.getVariable() instanceof IdentifierTree
                                ? trees.getElement(new com.sun.source.util.TreePath(getCurrentPath(), assignment.getVariable())) : null;
                        if (given.contains(element)) {
                            set(element, assignment.getExpression());
                        }
                        return super.visitAssignment(assignment, unused);
                    }

                    private void set(javax.lang.model.element.Element element, ExpressionTree value) {
                        if (value != null) {
                            values.computeIfAbsent(element, key -> new ArrayList<>())
                                    .add(trees.getTypeMirror(new com.sun.source.util.TreePath(getCurrentPath(), value)));
                        }
                    }
                }.scan(unit, null);
                for (Map.Entry<javax.lang.model.element.Element, int[]> local : spans.entrySet()) {
                    List<String> shared = shared(types, values.getOrDefault(local.getKey(), List.of()));
                    if (!shared.isEmpty() && local.getValue()[0] >= 0 && local.getValue()[1] > local.getValue()[0]) {
                        locals.add(new Object[] {local.getValue(), shared});
                    }
                }
            }
            locals.sort((a, b) -> Integer.compare(((int[]) b[0])[0], ((int[]) a[0])[0]));
            int before = locals.isEmpty() ? -1 : errors(compiler, text);
            String current = text;
            for (Object[] local : locals) {
                int[] span = (int[]) local[0];
                @SuppressWarnings("unchecked") List<String> shared = (List<String>) local[1];
                for (String type : shared) {
                    String candidate = current.substring(0, span[0]) + type + current.substring(span[1]);
                    int now = errors(compiler, candidate);
                    if (now < before) {
                        current = candidate;
                        before = now;
                        break;
                    }
                }
            }
            return current.equals(text) ? null : current;
        } catch (IOException | RuntimeException | AssertionError e) {
            return null;
        }
    }

    /** The types with arguments that all the given types are, nearest first; an argument they differ in is written {@code ?}. */
    private static List<String> shared(javax.lang.model.util.Types types, List<TypeMirror> values) {
        List<Map<String, DeclaredType>> uppers = new ArrayList<>();
        for (TypeMirror value : values) {
            Map<String, DeclaredType> found = new java.util.LinkedHashMap<>();
            List<TypeMirror> open = new ArrayList<>();
            if (value != null && value.getKind() == TypeKind.DECLARED) {
                open.add(value);
            }
            for (int at = 0; at < open.size() && at < 128; at++) {
                if (open.get(at) instanceof DeclaredType upper && !upper.getTypeArguments().isEmpty()) {
                    found.putIfAbsent(types.erasure(upper).toString(), upper);
                }
                open.addAll(types.directSupertypes(open.get(at)));
            }
            uppers.add(found);
        }
        List<String> shared = new ArrayList<>();
        for (Map.Entry<String, DeclaredType> first : uppers.size() < 2 ? List.<Map.Entry<String, DeclaredType>>of() : uppers.get(0).entrySet()) {
            List<String> arguments = new ArrayList<>();
            for (TypeMirror argument : first.getValue().getTypeArguments()) {
                arguments.add(argument.toString());
            }
            boolean all = true;
            for (Map<String, DeclaredType> other : uppers.subList(1, uppers.size())) {
                DeclaredType same = other.get(first.getKey());
                all &= same != null && same.getTypeArguments().size() == arguments.size();
                for (int i = 0; all && i < arguments.size(); i++) {
                    if (!same.getTypeArguments().get(i).toString().equals(arguments.get(i))) {
                        arguments.set(i, "?");
                    }
                }
            }
            String written = first.getKey() + "<" + String.join(", ", arguments) + ">";
            if (all && !written.contains("capture") && !written.contains("&") && !written.contains("@")
                    && !written.contains("<any>") && !written.contains("<none>") && !written.contains("<anonymous")) {
                shared.add(written);
            }
        }
        return shared;
    }

    /**
     * The source with each loop inside the given stretches that a mender made run over
     * {@code ((Iterable<T>)(Iterable)(items))} running over the class the items are of instead,
     * {@code ((Items<T>)(Items)(items))}: a loop asks the type it is written over for the
     * iterator, and the original asked the items' own class. Only for a class whose one type
     * parameter is what it iterates over. Null when there is none.
     */
    synchronized String withIteratedClasses(String text, List<int[]> ranges) {
        if (ranges.isEmpty() || !text.contains("(Iterable)")) {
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
                    List.of("-proc:none", "-XDshould-stop.ifError=FLOW", "-Xlint:none", "-nowarn"), null, List.of(file(text)));
            Trees trees = Trees.instance(task);
            SourcePositions positions = trees.getSourcePositions();
            javax.lang.model.util.Types types = task.getTypes();
            Iterable<? extends CompilationUnitTree> units = task.parse();
            task.analyze();
            javax.lang.model.element.TypeElement iterable = task.getElements().getTypeElement("java.lang.Iterable");
            // {start, end, class name}
            List<Object[]> edits = new ArrayList<>();
            for (CompilationUnitTree unit : units) {
                new TreePathScanner<Void, Void>() {
                    @Override public Void visitEnhancedForLoop(EnhancedForLoopTree loop, Void unused) {
                        ExpressionTree over = bare(loop.getExpression());
                        ExpressionTree inner = over instanceof com.sun.source.tree.TypeCastTree outer ? bare(outer.getExpression()) : null;
                        int start = (int) positions.getStartPosition(unit, loop);
                        boolean inside = false;
                        for (int[] range : ranges) {
                            inside |= start >= range[0] && start < range[1];
                        }
                        if (inside && inner instanceof com.sun.source.tree.TypeCastTree raw
                                && ((com.sun.source.tree.TypeCastTree) over).getType() instanceof com.sun.source.tree.ParameterizedTypeTree wanted
                                && wanted.getType().toString().equals("Iterable") && wanted.getTypeArguments().size() == 1
                                && raw.getType().toString().equals("Iterable")) {
                            com.sun.source.util.TreePath path = new com.sun.source.util.TreePath(getCurrentPath(), loop.getExpression());
                            TypeMirror items = trees.getTypeMirror(new com.sun.source.util.TreePath(path, bare(raw.getExpression())));
                            TypeMirror element = trees.getTypeMirror(new com.sun.source.util.TreePath(path, wanted.getTypeArguments().get(0)));
                            if (items instanceof DeclaredType declared && declared.asElement() instanceof javax.lang.model.element.TypeElement made
                                    && made.getTypeParameters().size() == 1 && !made.equals(iterable) && element != null
                                    && (element.getKind() == TypeKind.DECLARED || element.getKind() == TypeKind.TYPEVAR)
                                    && types.isSubtype(types.getDeclaredType(made, element), types.getDeclaredType(iterable, element))) {
                                String name = made.getQualifiedName().toString();
                                edits.add(new Object[] {(int) positions.getStartPosition(unit, wanted.getType()),
                                        (int) positions.getEndPosition(unit, wanted.getType()), name});
                                edits.add(new Object[] {(int) positions.getStartPosition(unit, raw.getType()),
                                        (int) positions.getEndPosition(unit, raw.getType()), name});
                            }
                        }
                        return super.visitEnhancedForLoop(loop, unused);
                    }

                    private ExpressionTree bare(ExpressionTree tree) {
                        while (tree instanceof ParenthesizedTree wrapped) {
                            tree = wrapped.getExpression();
                        }
                        return tree;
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
     * The source with, on each local inside the given stretches that is used once and set to a
     * value with a lambda in it, the type that value has where the local is used: {@code Box b = make(x -> ..); return
     * new Wrapper<>(b);} has nothing to tell javac what the lambda takes, the same value written
     * as the argument has. The value is only put there to ask for its type. Kept per local, and
     * only where javac then finds fewer errors. Null when there is none.
     */
    synchronized String withTypesAtUse(String text, List<int[]> ranges) {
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
            JavacTask plain = (JavacTask) compiler.getTask(null, files, diagnostics, List.of("-proc:none"), null, List.of(file(text)));
            SourcePositions positions = Trees.instance(plain).getSourcePositions();
            // {start and end of the declared type, of the value, of the one use}
            List<int[]> locals = new ArrayList<>();
            for (CompilationUnitTree unit : plain.parse()) {
                new TreePathScanner<Void, Void>() {
                    @Override public Void visitBlock(BlockTree block, Void unused) {
                        List<? extends com.sun.source.tree.StatementTree> statements = block.getStatements();
                        for (int i = 0; i < statements.size(); i++) {
                            // A type with arguments can be one javac made up while it could not tell what the value is.
                            if (!(statements.get(i) instanceof VariableTree variable) || variable.getInitializer() == null
                                    || !(variable.getType() instanceof IdentifierTree || variable.getType() instanceof MemberSelectTree
                                            || variable.getType() instanceof com.sun.source.tree.ParameterizedTypeTree)) {
                                continue;
                            }
                            int from = (int) positions.getStartPosition(unit, variable);
                            int to = (int) positions.getEndPosition(unit, variable);
                            boolean complained = false;
                            for (int[] range : ranges) {
                                complained |= from <= range[1] && to >= range[0];
                            }
                            complained = complained && holdsLambda(variable.getInitializer());
                            List<int[]> uses = new ArrayList<>();
                            for (com.sun.source.tree.StatementTree later : complained ? statements.subList(i + 1, statements.size())
                                    : List.<com.sun.source.tree.StatementTree>of()) {
                                new com.sun.source.util.TreeScanner<Void, Void>() {
                                    @Override public Void visitIdentifier(IdentifierTree use, Void none) {
                                        if (use.getName().contentEquals(variable.getName())) {
                                            uses.add(new int[] {(int) positions.getStartPosition(unit, use), (int) positions.getEndPosition(unit, use)});
                                        }
                                        return null;
                                    }
                                }.scan(later, null);
                            }
                            int[] span = {(int) positions.getStartPosition(unit, variable.getType()), (int) positions.getEndPosition(unit, variable.getType()),
                                    (int) positions.getStartPosition(unit, variable.getInitializer()), (int) positions.getEndPosition(unit, variable.getInitializer()),
                                    uses.size() == 1 ? uses.get(0)[0] : -1, uses.size() == 1 ? uses.get(0)[1] : -1};
                            if (span[0] >= 0 && span[1] > span[0] && span[2] >= 0 && span[3] > span[2] && span[4] > span[3] && span[5] > span[4]) {
                                locals.add(span);
                            }
                        }
                        return super.visitBlock(block, unused);
                    }
                }.scan(unit, null);
            }
            if (locals.isEmpty() || locals.size() > 8) {
                return null;
            }
            locals.sort((a, b) -> Integer.compare(b[0], a[0]));
            int before = errors(compiler, text);
            String current = text;
            // {place, growth} of the types written so far
            List<int[]> retyped = new ArrayList<>();
            for (int[] span : locals) {
                // Later locals were tried first, so the declaration stands where it was; the use is behind the types those were given.
                int behind = 0;
                for (int[] done : retyped) {
                    behind += done[0] < span[4] ? done[1] : 0;
                }
                int moved = behind;
                String shown = current.substring(span[0], span[1]);
                String declared = shown.contains("<") ? shown.substring(0, shown.indexOf('<')) : shown;
                String probe = current.substring(0, span[4] + moved) + "(" + current.substring(span[2], span[3]) + ")" + current.substring(span[5] + moved);
                JavacTask task = (JavacTask) compiler.getTask(null, files, diagnostics,
                        List.of("-proc:none", "-XDshould-stop.ifError=FLOW", "-Xlint:none", "-nowarn"), null, List.of(file(probe)));
                Trees trees = Trees.instance(task);
                Iterable<? extends CompilationUnitTree> units = task.parse();
                task.analyze();
                String[] found = new String[1];
                for (CompilationUnitTree unit : units) {
                    new TreePathScanner<Void, Void>() {
                        @Override public Void visitParenthesized(ParenthesizedTree wrapped, Void unused) {
                            if (trees.getSourcePositions().getStartPosition(unit, wrapped) == span[4] + moved && found[0] == null) {
                                TypeMirror type = trees.getTypeMirror(new com.sun.source.util.TreePath(getCurrentPath(), wrapped.getExpression()));
                                if (type instanceof DeclaredType made && !made.getTypeArguments().isEmpty()
                                        && made.asElement().getSimpleName().contentEquals(declared.substring(declared.lastIndexOf('.') + 1))) {
                                    found[0] = type.toString();
                                }
                            }
                            return super.visitParenthesized(wrapped, unused);
                        }
                    }.scan(unit, null);
                }
                String written = found[0];
                if (written == null || written.equals(shown) || written.contains("capture") || written.contains("&") || written.contains("@")
                        || written.contains("<any>") || written.contains("<none>") || written.contains("<anonymous")) {
                    continue;
                }
                String candidate = current.substring(0, span[0]) + written + current.substring(span[1]);
                int now = errors(compiler, candidate);
                if (now < before) {
                    current = candidate;
                    before = now;
                    retyped.add(new int[] {span[0], written.length() - (span[1] - span[0])});
                }
            }
            return current.equals(text) ? null : current;
        } catch (IOException | RuntimeException | AssertionError e) {
            return null;
        }
    }

    /** Whether the value has a lambda or a method reference in it: what javac needs a type from outside for. */
    private static boolean holdsLambda(ExpressionTree value) {
        boolean[] found = new boolean[1];
        new com.sun.source.util.TreeScanner<Void, Void>() {
            @Override public Void visitLambdaExpression(com.sun.source.tree.LambdaExpressionTree lambda, Void unused) {
                found[0] = true;
                return null;
            }

            @Override public Void visitMemberReference(com.sun.source.tree.MemberReferenceTree reference, Void unused) {
                found[0] = true;
                return null;
            }
        }.scan(value, null);
        return found[0];
    }

    /** How many errors javac finds in the source up to flow analysis; -1 when it cannot be asked. */
    synchronized int errorCount(String text) {
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        try {
            if (files == null) {
                files = compiler.getStandardFileManager(null, null, StandardCharsets.UTF_8);
                files.setLocationFromPaths(StandardLocation.CLASS_PATH, classpath);
            }
            return errors(compiler, text);
        } catch (IOException | RuntimeException | AssertionError e) {
            return -1;
        }
    }

    /** How many errors javac finds in the source up to flow analysis; -1 when it cannot be asked. */
    private int errors(JavaCompiler compiler, String text) throws IOException {
        DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
        JavacTask task = (JavacTask) compiler.getTask(null, files, diagnostics,
                List.of("-proc:none", "-XDshould-stop.ifError=FLOW", "-Xlint:none", "-nowarn", "-Xmaxerrs", "1000"), null, List.of(file(text)));
        task.parse();
        task.analyze();
        int count = 0;
        for (javax.tools.Diagnostic<? extends JavaFileObject> diagnostic : diagnostics.getDiagnostics()) {
            count += diagnostic.getKind() == javax.tools.Diagnostic.Kind.ERROR ? 1 : 0;
        }
        return count;
    }

    /**
     * The source without those casts to a type variable or a type with arguments, inside the given
     * stretches javac complains about, that javac is better off without: a decompiler that lost
     * track of a generic type writes {@code (T)x} or {@code (Map<Object>)x} where the value had the
     * right type all along, and the cast then contradicts what javac infers around it. All of them
     * go when that leaves fewer errors, otherwise each one that does on its own. Null when none.
     */
    synchronized String withoutRejectedCasts(String text, List<int[]> ranges) {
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
            JavacTask plain = (JavacTask) compiler.getTask(null, files, diagnostics, List.of("-proc:none"), null, List.of(file(text)));
            SourcePositions positions = Trees.instance(plain).getSourcePositions();
            java.util.Set<String> variables = new java.util.HashSet<>();
            // {start, end, start of the value}
            List<int[]> casts = new ArrayList<>();
            for (CompilationUnitTree unit : plain.parse()) {
                new TreePathScanner<Void, Void>() {
                    @Override public Void visitTypeParameter(com.sun.source.tree.TypeParameterTree parameter, Void unused) {
                        variables.add(parameter.getName().toString());
                        return super.visitTypeParameter(parameter, unused);
                    }
                }.scan(unit, null);
                new TreePathScanner<Void, Void>() {
                    @Override public Void visitTypeCast(com.sun.source.tree.TypeCastTree cast, Void unused) {
                        int start = (int) positions.getStartPosition(unit, cast);
                        int end = (int) positions.getEndPosition(unit, cast);
                        int value = (int) positions.getStartPosition(unit, cast.getExpression());
                        int valueEnd = (int) positions.getEndPosition(unit, cast.getExpression());
                        Tree type = cast.getType();
                        boolean generic = type instanceof com.sun.source.tree.ParameterizedTypeTree
                                || type instanceof IdentifierTree named && variables.contains(named.getName().toString());
                        if (generic && start >= 0 && value > start && valueEnd == end) {
                            for (int[] range : ranges) {
                                if (start < range[1] && end > range[0]) {
                                    casts.add(new int[] {start, end, value});
                                    break;
                                }
                            }
                        }
                        return super.visitTypeCast(cast, unused);
                    }
                }.scan(unit, null);
            }
            if (casts.isEmpty() || casts.size() > 64) {
                return null;
            }
            casts.sort((a, b) -> Integer.compare(b[0], a[0]));
            int before = errors(compiler, text);
            StringBuilder all = new StringBuilder(text);
            int limit = Integer.MAX_VALUE;
            for (int[] cast : casts) {
                if (cast[1] <= limit) {
                    all.delete(cast[0], cast[2]);
                    limit = cast[0];
                }
            }
            if (errors(compiler, all.toString()) < before) {
                return all.toString();
            }
            if (casts.size() == 1) {
                return null;
            }
            String current = text;
            limit = Integer.MAX_VALUE;
            for (int[] cast : casts) {
                if (cast[1] > limit) {
                    continue;
                }
                String candidate = current.substring(0, cast[0]) + current.substring(cast[2]);
                int now = errors(compiler, candidate);
                if (now < before) {
                    current = candidate;
                    before = now;
                    limit = cast[0];
                }
            }
            return current.equals(text) ? null : current;
        } catch (IOException | RuntimeException | AssertionError e) {
            return null;
        }
    }

    /**
     * The source without the casts to a raw type, inside the given stretches, of a value a method
     * is called on that has that type with arguments already: {@code ((Result)f.apply(x)).map(y -> ..)}.
     * The raw type takes the arguments from everything the call is given, and a lambda among it
     * then compiles into a method of other parameter and return types. Null when there is none.
     */
    synchronized String withoutRawReceiverCasts(String text, List<int[]> ranges) {
        return withoutRawCasts(text, ranges, false);
    }

    /**
     * The same for a value a call is given, {@code Lib.make((Result)f.apply(x))}: one raw argument
     * makes the whole call unchecked, and its result raw.
     */
    synchronized String withoutRawArgumentCasts(String text, List<int[]> ranges) {
        return withoutRawCasts(text, ranges, true);
    }

    private String withoutRawCasts(String text, List<int[]> ranges, boolean arguments) {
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
                    List.of("-proc:none", "-XDshould-stop.ifError=FLOW", "-Xlint:none", "-nowarn"), null, List.of(file(text)));
            SourcePositions positions = Trees.instance(task).getSourcePositions();
            Iterable<? extends CompilationUnitTree> units = task.parse();
            task.analyze();
            Trees trees = Trees.instance(task);
            javax.lang.model.util.Types types = task.getTypes();
            // {start of the cast, start of the value}
            List<int[]> edits = new ArrayList<>();
            for (CompilationUnitTree unit : units) {
                new TreePathScanner<Void, Void>() {
                    @Override public Void visitTypeCast(com.sun.source.tree.TypeCastTree cast, Void unused) {
                        int start = (int) positions.getStartPosition(unit, cast);
                        int end = (int) positions.getEndPosition(unit, cast);
                        int value = (int) positions.getStartPosition(unit, cast.getExpression());
                        Tree around = getCurrentPath().getParentPath().getLeaf();
                        Tree user = getCurrentPath().getParentPath().getParentPath().getLeaf();
                        boolean used = arguments
                                ? around instanceof com.sun.source.tree.MethodInvocationTree call && call.getArguments().contains(cast)
                                        || around instanceof com.sun.source.tree.NewClassTree made && made.getArguments().contains(cast)
                                : around instanceof ParenthesizedTree && user instanceof MemberSelectTree select && select.getExpression() == around;
                        if (used && start >= 0 && value > start && end > value && raw(cast)) {
                            for (int[] range : ranges) {
                                if (start >= range[0] && end <= range[1]) {
                                    edits.add(new int[] {start, value});
                                    break;
                                }
                            }
                        }
                        return super.visitTypeCast(cast, unused);
                    }

                    private boolean raw(com.sun.source.tree.TypeCastTree cast) {
                        try {
                            TypeMirror to = trees.getTypeMirror(new com.sun.source.util.TreePath(getCurrentPath(), cast.getType()));
                            TypeMirror from = trees.getTypeMirror(new com.sun.source.util.TreePath(getCurrentPath(), cast.getExpression()));
                            if (from != null && from.getKind() == TypeKind.TYPEVAR) {
                                from = ((javax.lang.model.type.TypeVariable) from).getUpperBound();
                            }
                            return to != null && from != null && to.getKind() == TypeKind.DECLARED && from.getKind() == TypeKind.DECLARED
                                    && ((DeclaredType) to).getTypeArguments().isEmpty() && !((DeclaredType) from).getTypeArguments().isEmpty()
                                    && !((javax.lang.model.element.TypeElement) ((DeclaredType) to).asElement()).getTypeParameters().isEmpty()
                                    && types.isSubtype(types.erasure(from), types.erasure(to));
                        } catch (RuntimeException e) {
                            return false;
                        }
                    }
                }.scan(unit, null);
            }
            if (edits.isEmpty()) {
                return null;
            }
            edits.sort((a, b) -> Integer.compare(b[0], a[0]));
            StringBuilder out = new StringBuilder(text);
            for (int[] edit : edits) {
                out.delete(edit[0], edit[1]);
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
