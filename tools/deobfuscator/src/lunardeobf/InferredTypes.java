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
            Map<VariableTree, Object[]> wanted = numbered(units, asked);
            task.analyze();
            // {start, end, type}
            List<Object[]> edits = new ArrayList<>();
            for (CompilationUnitTree unit : units) {
                new TreePathScanner<Void, Void>() {
                    @Override public Void visitVariable(VariableTree variable, Void unused) {
                        Object[] span = wanted.get(variable);
                        TypeMirror type = span == null ? null : trees.getTypeMirror(getCurrentPath());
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
                        if (around instanceof ParenthesizedTree && user instanceof MemberSelectTree select && select.getExpression() == around
                                && start >= 0 && value > start && end > value && raw(cast)) {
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
