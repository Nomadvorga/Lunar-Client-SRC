package lunardeobf;

import com.sun.source.tree.BlockTree;
import com.sun.source.tree.ClassTree;
import com.sun.source.tree.CompilationUnitTree;
import com.sun.source.tree.ExpressionStatementTree;
import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.ForLoopTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.ImportTree;
import com.sun.source.tree.LambdaExpressionTree;
import com.sun.source.tree.MemberReferenceTree;
import com.sun.source.tree.MemberSelectTree;
import com.sun.source.tree.MethodInvocationTree;
import com.sun.source.tree.MethodTree;
import com.sun.source.tree.ParenthesizedTree;
import com.sun.source.tree.StatementTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.TypeCastTree;
import com.sun.source.tree.VariableTree;
import com.sun.source.util.JavacTask;
import com.sun.source.util.SourcePositions;
import com.sun.source.util.TreeScanner;
import com.sun.source.util.Trees;
import java.io.IOException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Supplier;
import javax.lang.model.element.Modifier;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaFileObject;
import javax.tools.SimpleJavaFileObject;
import javax.tools.ToolProvider;
import org.objectweb.asm.Handle;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.signature.SignatureReader;
import org.objectweb.asm.signature.SignatureVisitor;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InnerClassNode;
import org.objectweb.asm.tree.InvokeDynamicInsnNode;
import org.objectweb.asm.tree.MethodNode;

/**
 * Gives lambdas and method references back the types the original compiler saw. Generic types of
 * local variables are not in a class file, so a decompiler writes {@code Consumer c = r -> r.body()}
 * and javac then takes {@code r} for an Object. The class file does say what each lambda really
 * is: its {@code invokedynamic} names the interface and the exact parameter and return types. That
 * is written in front of the lambda as a cast, {@code (Consumer<HttpResponse>) r -> r.body()},
 * which costs no instruction.
 *
 * <p>Lambdas are paired with instructions by their order within a method. Where that guess is
 * wrong the source fails to compile or to match, like any other wrong repair.
 */
final class LambdaCasts {
    private static final String FACTORY = "java/lang/invoke/LambdaMetafactory";

    /** One lambda or method reference in the source. */
    private static final class Site {
        final int start;
        final int end;
        /** Number of parameters; -1 for a method reference. */
        final int arity;
        final boolean alreadyCast;
        final List<Site> inner = new ArrayList<>();
        /** The plain names used in it, which is where the variables it captures are among. */
        final Set<String> names = new HashSet<>();
        /** The instruction this became in the original class, and the class it is in. */
        InvokeDynamicInsnNode made;
        ClassNode owner;
        /** The instruction it became when the source was compiled, when that is known. */
        InvokeDynamicInsnNode rebuilt;

        Site(int start, int end, int arity, boolean alreadyCast) {
            this.start = start;
            this.end = end;
            this.arity = arity;
            this.alreadyCast = alreadyCast;
        }
    }

    /** A local variable's declaration: where its type is written. */
    private static final class Declared {
        final String name;
        final int start;
        final int typeStart;
        final int typeEnd;

        Declared(String name, int start, int typeStart, int typeEnd) {
            this.name = name;
            this.start = start;
            this.typeStart = typeStart;
            this.typeEnd = typeEnd;
        }
    }

    /** The type parameters of a class and which of them it passes on to each supertype. */
    private static final class Generic {
        final List<String> params = new ArrayList<>();
        /** Per supertype: its name, then for each type argument the variable passed, or null. */
        final List<List<String>> supers = new ArrayList<>();
    }

    private final Function<String, byte[]> classBytes;
    private final Map<String, ClassNode> loaded = new ConcurrentHashMap<>();
    private static final ClassNode ABSENT = new ClassNode();

    /** @param classBytes the class file of any class the sources can name, or null */
    LambdaCasts(Function<String, byte[]> classBytes) {
        this.classBytes = classBytes;
    }

    /**
     * Rewrites {@code source} in place, casting the lambdas and method references javac complained
     * in. False when there is nothing to add.
     *
     * @param originals the unit's original classes by the name the source gives them
     */
    boolean apply(Path source, String unit, CompilePool.Outcome outcome, Supplier<Map<String, ClassNode>> originals) {
        if (outcome.diagnostics.isEmpty()) {
            return false;
        }
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            if (!text.contains("->") && !text.contains("::")) {
                return false;
            }
            String mended = apply(text, unit, outcome.diagnostics, originals.get());
            if (mended == null) {
                return false;
            }
            Files.writeString(source, mended, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }

    /** Casts the lambdas javac's complaints are in. Null when no cast was added. */
    String apply(String text, String unit, List<String[]> diagnostics, Map<String, ClassNode> originals) throws IOException {
        return cast(text, unit, originals, null, false, site -> {
            for (String[] d : diagnostics) {
                int at = Integer.parseInt(d[1]);
                if (at >= site.start && at < site.end) {
                    return true;
                }
            }
            return false;
        });
    }

    /**
     * The same for the innermost lambdas and method references javac's complaints are in or
     * about: {@code Comparator.comparingLong(Node::getAccessTime)} is rejected as a whole when the
     * reference is what has no type. Methods with parameters of a type variable are looked at as
     * well. Null when no cast was added.
     */
    String applyWithin(String text, String unit, List<String[]> diagnostics, Map<String, ClassNode> originals) throws IOException {
        List<int[]> spans = new ArrayList<>();
        for (String[] d : diagnostics) {
            int start = Integer.parseInt(d[1]);
            spans.add(new int[] {start, Math.max(start + 1, Integer.parseInt(d[2]))});
        }
        return cast(text, unit, originals, null, true, site -> {
            for (int[] span : spans) {
                boolean within = site.start >= span[0] && site.end <= span[1];
                boolean around = span[0] >= site.start && span[0] < site.end;
                for (Site inner : site.inner) {
                    around &= !(span[0] >= inner.start && span[0] < inner.end);
                }
                if (within || around) {
                    return true;
                }
            }
            return false;
        });
    }

    /**
     * For a source that compiles into something else than the original: casts the lambdas that
     * were compiled with other types than the original ones. Null when no cast was added.
     *
     * @param compiled the classes the source compiled into
     */
    String applyToDiffering(String text, String unit, Map<String, ClassNode> originals, Map<String, ClassNode> compiled)
            throws IOException {
        return cast(text, unit, originals, compiled, true, site -> {
            Object exact = site.made.bsmArgs[2];
            return site.rebuilt == null ? !exact.equals(site.made.bsmArgs[0]) : !exact.equals(site.rebuilt.bsmArgs[2]);
        });
    }

    private String cast(String text, String unit, Map<String, ClassNode> originals, Map<String, ClassNode> compiled,
            boolean variables, java.util.function.Predicate<Site> wanted) throws IOException {
        List<Site> sites = new ArrayList<>();
        Scope scope = new Scope(unit.contains("/") ? unit.substring(0, unit.lastIndexOf('/')).replace('/', '.') : "");
        if (!parse(text, unit, originals, compiled, sites, new ArrayList<>(), scope, variables)) {
            return null;
        }
        List<Site> all = new ArrayList<>();
        flatten(sites, all);
        // {position, text}; applied from the end of the file backwards.
        List<Object[]> inserts = new ArrayList<>();
        for (Site site : all) {
            if (site.made == null || site.alreadyCast) {
                continue;
            }
            String type = wanted.test(site) ? castType(site, scope) : null;
            if (type != null) {
                inserts.add(new Object[] {site.start, "((" + type + ") "});
                inserts.add(new Object[] {site.end, ")"});
            }
        }
        if (inserts.isEmpty()) {
            return null;
        }
        inserts.sort((a, b) -> Integer.compare((Integer) b[0], (Integer) a[0]));
        StringBuilder out = new StringBuilder(text);
        for (Object[] insert : inserts) {
            out.insert((int) (Integer) insert[0], (String) insert[1]);
        }
        return out.toString();
    }

    /**
     * For a source that compiles into something else than the original: declares the locals a
     * lambda captures with the types the original lambda was given them as. A decompiler types
     * {@code new ArrayList()} as ArrayList; a lambda that captures the variable then takes an
     * ArrayList, where the original took the List the variable was declared as. Null when no
     * declaration was changed.
     */
    String applyCaptureTypes(String text, String unit, Map<String, ClassNode> originals, Map<String, ClassNode> compiled)
            throws IOException {
        List<Site> sites = new ArrayList<>();
        List<Declared> declared = new ArrayList<>();
        Scope scope = new Scope(unit.contains("/") ? unit.substring(0, unit.lastIndexOf('/')).replace('/', '.') : "");
        if (!parse(text, unit, originals, compiled, sites, declared, scope, true)) {
            return null;
        }
        List<Site> all = new ArrayList<>();
        flatten(sites, all);
        // Type start to {end, new type name}.
        Map<Integer, Object[]> edits = new java.util.TreeMap<>(java.util.Comparator.reverseOrder());
        for (Site site : all) {
            if (site.made == null || site.rebuilt == null) {
                continue;
            }
            Type[] wanted = Type.getArgumentTypes(site.made.desc);
            Type[] have = Type.getArgumentTypes(site.rebuilt.desc);
            for (int i = 0; i < wanted.length && wanted.length == have.length; i++) {
                if (wanted[i].equals(have[i]) || wanted[i].getSort() != Type.OBJECT || have[i].getSort() != Type.OBJECT) {
                    continue;
                }
                String simple = have[i].getInternalName();
                simple = simple.substring(Math.max(simple.lastIndexOf('/'), simple.lastIndexOf('$')) + 1);
                for (String name : site.names) {
                    Declared nearest = null;
                    for (Declared candidate : declared) {
                        if (candidate.name.equals(name) && candidate.start < site.start
                                && (nearest == null || candidate.start > nearest.start)) {
                            nearest = candidate;
                        }
                    }
                    if (nearest == null) {
                        continue;
                    }
                    // Only the class changes; type arguments stay as written.
                    String written = text.substring(nearest.typeStart, nearest.typeEnd);
                    int end = written.indexOf('<') < 0 ? written.length() : written.indexOf('<');
                    String raw = written.substring(0, end).trim();
                    if (raw.substring(raw.lastIndexOf('.') + 1).equals(simple)) {
                        edits.put(nearest.typeStart, new Object[] {nearest.typeStart + end, sourceName(wanted[i], site.owner, scope)});
                    }
                }
            }
        }
        if (edits.isEmpty()) {
            return null;
        }
        StringBuilder out = new StringBuilder(text);
        for (Map.Entry<Integer, Object[]> edit : edits.entrySet()) {
            out.replace(edit.getKey(), (Integer) edit.getValue()[0], (String) edit.getValue()[1]);
        }
        return out.toString();
    }

    private static void flatten(List<Site> sites, List<Site> all) {
        for (Site site : sites) {
            all.add(site);
            flatten(site.inner, all);
        }
    }

    // ------------------------------------------------------------ source side

    /** What a type can be called by its simple name in this file. */
    private static final class Scope {
        final String ownPackage;
        final Set<String> imported = new HashSet<>();
        final Set<String> importedSimple = new HashSet<>();

        Scope(String ownPackage) {
            this.ownPackage = ownPackage;
        }

        String shortest(String qualified) {
            int dot = qualified.lastIndexOf('.');
            String simple = qualified.substring(dot + 1);
            String home = dot < 0 ? "" : qualified.substring(0, dot);
            if (imported.contains(qualified)
                    || !importedSimple.contains(simple) && (home.equals("java.lang") || home.equals(ownPackage))) {
                return simple;
            }
            return qualified;
        }
    }

    /** @param variables whether a method with parameters of a type variable is looked for as well: the class file has their bounds */
    private boolean parse(String text, String unit, Map<String, ClassNode> originals, Map<String, ClassNode> compiled,
            List<Site> found, List<Declared> declared, Scope scope, boolean variables) throws IOException {
        JavaFileObject file = new SimpleJavaFileObject(URI.create("string:///Unit.java"), JavaFileObject.Kind.SOURCE) {
            @Override public CharSequence getCharContent(boolean ignoreEncodingErrors) {
                return text;
            }
        };
        // A diagnostic listener is what makes javac record end positions.
        DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
        JavacTask task = (JavacTask) ToolProvider.getSystemJavaCompiler()
                .getTask(null, null, diagnostics, List.of("-proc:none"), null, List.of(file));
        SourcePositions positions = Trees.instance(task).getSourcePositions();
        String prefix = unit.contains("/") ? unit.substring(0, unit.lastIndexOf('/') + 1) : "";
        for (CompilationUnitTree tree : task.parse()) {
            for (ImportTree line : tree.getImports()) {
                String name = String.valueOf(line.getQualifiedIdentifier());
                if (!line.isStatic() && !name.endsWith("*")) {
                    scope.imported.add(name);
                    scope.importedSimple.add(name.substring(name.lastIndexOf('.') + 1));
                }
            }
            for (Tree type : tree.getTypeDecls()) {
                if (type instanceof ClassTree top) {
                    walk(tree, positions, top, prefix + top.getSimpleName(), originals, compiled, found, declared,
                            variables ? new HashSet<>() : null);
                }
            }
        }
        return !found.isEmpty();
    }

    /** Collects the lambdas of one piece of code in the order javac emits them. */
    private static final class Collector extends TreeScanner<Void, List<Site>> {
        private final CompilationUnitTree unit;
        private final SourcePositions positions;
        private final Set<Tree> castOperands = new HashSet<>();
        private final List<Declared> declared;
        private final java.util.ArrayDeque<Site> open = new java.util.ArrayDeque<>();

        Collector(CompilationUnitTree unit, SourcePositions positions, List<Declared> declared) {
            this.unit = unit;
            this.positions = positions;
            this.declared = declared;
        }

        @Override public Void visitIdentifier(IdentifierTree node, List<Site> into) {
            for (Site site : open) {
                site.names.add(node.getName().toString());
            }
            return null;
        }

        @Override public Void visitVariable(VariableTree node, List<Site> into) {
            if (node.getType() != null) {
                int start = (int) positions.getStartPosition(unit, node.getType());
                int end = (int) positions.getEndPosition(unit, node.getType());
                if (start >= 0 && end > start) {
                    declared.add(new Declared(node.getName().toString(), (int) positions.getStartPosition(unit, node), start, end));
                }
            }
            return super.visitVariable(node, into);
        }

        private Site site(Tree tree, int arity) {
            return new Site((int) positions.getStartPosition(unit, tree), (int) positions.getEndPosition(unit, tree), arity,
                    castOperands.contains(tree));
        }

        @Override public Void visitTypeCast(TypeCastTree node, List<Site> into) {
            Tree operand = node.getExpression();
            while (operand instanceof ParenthesizedTree wrapped) {
                operand = wrapped.getExpression();
            }
            castOperands.add(operand);
            return super.visitTypeCast(node, into);
        }

        @Override public Void visitLambdaExpression(LambdaExpressionTree node, List<Site> into) {
            Site site = site(node, node.getParameters().size());
            into.add(site);
            open.push(site);
            scan(node.getBody(), site.inner);
            open.pop();
            return null;
        }

        @Override public Void visitMemberReference(MemberReferenceTree node, List<Site> into) {
            scan(node.getQualifierExpression(), into);
            Site site = site(node, -1);
            if (node.getQualifierExpression() instanceof IdentifierTree receiver) {
                site.names.add(receiver.getName().toString());
            }
            into.add(site);
            return null;
        }

        @Override public Void visitForLoop(ForLoopTree node, List<Site> into) {
            // The update is compiled after the body.
            scan(node.getInitializer(), into);
            scan(node.getCondition(), into);
            scan(node.getStatement(), into);
            scan(node.getUpdate(), into);
            return null;
        }

        @Override public Void visitClass(ClassTree node, List<Site> into) {
            // A local or anonymous class is compiled into a class file of its own.
            return null;
        }
    }

    /** @param outer the type variables of the classes around this one, or null when parameters of such a type are not to be paired */
    private void walk(CompilationUnitTree unit, SourcePositions positions, ClassTree declared, String name,
            Map<String, ClassNode> originals, Map<String, ClassNode> compiled, List<Site> found, List<Declared> locals, Set<String> outer) {
        Set<String> variables = outer == null ? null : new HashSet<>(outer);
        for (Tree parameter : declared.getTypeParameters()) {
            if (variables != null && parameter instanceof com.sun.source.tree.TypeParameterTree variable) {
                variables.add(variable.getName().toString());
            }
        }
        ClassNode node = originals.get(name);
        ClassNode other = compiled == null ? null : compiled.get(name);
        List<Site> statics = new ArrayList<>();
        List<Site> instance = new ArrayList<>();
        List<MethodTree> methods = new ArrayList<>();
        boolean allStatic = declared.getKind() == Tree.Kind.INTERFACE || declared.getKind() == Tree.Kind.ANNOTATION_TYPE;
        Collector collector = new Collector(unit, positions, locals);
        for (Tree member : declared.getMembers()) {
            if (member instanceof VariableTree field) {
                boolean isStatic = allStatic || field.getModifiers().getFlags().contains(Modifier.STATIC);
                collector.scan(field.getInitializer(), isStatic ? statics : instance);
            } else if (member instanceof BlockTree block) {
                collector.scan(block, block.isStatic() ? statics : instance);
            } else if (member instanceof MethodTree method) {
                if (positions.getEndPosition(unit, method) > positions.getStartPosition(unit, method)) {
                    methods.add(method);
                }
            } else if (member instanceof ClassTree nested) {
                walk(unit, positions, nested, name + "$" + nested.getSimpleName(), originals, compiled, found, locals, variables);
            }
        }
        if (node == null) {
            return;
        }
        found.addAll(statics);
        found.addAll(instance);
        pair(statics, node, other, "<clinit>", null);
        boolean constructors = false;
        for (MethodTree method : methods) {
            boolean constructor = method.getReturnType() == null && method.getName().contentEquals("<init>");
            constructors |= constructor;
            if (method.getBody() == null) {
                continue;
            }
            List<Site> sites = new ArrayList<>();
            List<String> params = new ArrayList<>();
            Set<String> own = new HashSet<>();
            for (com.sun.source.tree.TypeParameterTree variable : method.getTypeParameters()) {
                own.add(variable.getName().toString());
            }
            for (VariableTree parameter : method.getParameters()) {
                String simple = SourceSplicer.simpleType(String.valueOf(parameter.getType()));
                String element = simple.indexOf('[') < 0 ? simple : simple.substring(0, simple.indexOf('['));
                params.add(variables != null && (variables.contains(element) || own.contains(element)) ? ERASED : simple);
            }
            if (constructor) {
                List<? extends StatementTree> statements = method.getBody().getStatements();
                String first = statements.isEmpty() ? null : explicitConstructorCall(statements.get(0));
                int from = 0;
                if (first != null) {
                    collector.scan(statements.get(0), sites);
                    from = 1;
                }
                if (!"this".equals(first)) {
                    // Field initializers run in every constructor that does not call another one.
                    sites.addAll(instance);
                }
                for (StatementTree statement : statements.subList(from, statements.size())) {
                    collector.scan(statement, sites);
                }
                List<Site> body = new ArrayList<>(sites);
                body.removeAll(instance);
                found.addAll(body);
            } else {
                collector.scan(method.getBody(), sites);
                found.addAll(sites);
            }
            if (!sites.isEmpty()) {
                pair(sites, node, other, constructor ? "<init>" : method.getName().toString(), params);
            }
        }
        if (!constructors && !instance.isEmpty()) {
            pair(instance, node, other, "<init>", List.of());
        }
    }

    /** "this" or "super" when the statement is a call of another constructor. */
    private static String explicitConstructorCall(StatementTree statement) {
        if (statement instanceof ExpressionStatementTree expression
                && expression.getExpression() instanceof MethodInvocationTree call) {
            ExpressionTree select = call.getMethodSelect();
            String name = select instanceof IdentifierTree id ? id.getName().toString()
                    : select instanceof MemberSelectTree member ? member.getIdentifier().toString() : "";
            return name.equals("this") || name.equals("super") ? name : null;
        }
        return null;
    }

    // ------------------------------------------------------------ class file side

    /** In place of a parameter's type: a type variable, which the class file has as whatever its bound is. */
    private static final String ERASED = "?";

    /**
     * The one method of that name whose parameters read like {@code params}; null when there is
     * none or more than one.
     */
    private static MethodNode method(ClassNode node, String name, List<String> params) {
        MethodNode match = null;
        for (MethodNode method : node.methods) {
            if (!method.name.equals(name) || (method.access & (Opcodes.ACC_BRIDGE | Opcodes.ACC_SYNTHETIC)) != 0) {
                continue;
            }
            if (params != null) {
                List<String> have = SourceSplicer.simpleTypes(method.desc);
                // A constructor's descriptor can carry leading parameters the source does not show.
                int skip = name.equals("<init>") ? have.size() - params.size() : 0;
                if (skip < 0 || have.size() - skip != params.size()) {
                    continue;
                }
                boolean same = true;
                for (int i = 0; i < params.size(); i++) {
                    same &= params.get(i).equals(ERASED) || params.get(i).equals(have.get(skip + i));
                }
                if (!same) {
                    continue;
                }
            }
            if (match != null) {
                return null;
            }
            match = method;
        }
        return match;
    }

    private static void pair(List<Site> sites, ClassNode original, ClassNode compiled, String name, List<String> params) {
        pair(sites, original, method(original, name, params), true);
        if (compiled != null) {
            pair(sites, compiled, method(compiled, name, params), false);
        }
    }

    /** @param original whether {@code owner} is the original class rather than the one the source compiled into */
    private static void pair(List<Site> sites, ClassNode owner, MethodNode method, boolean original) {
        if (method == null || sites.isEmpty()) {
            return;
        }
        List<InvokeDynamicInsnNode> made = new ArrayList<>();
        for (AbstractInsnNode insn : method.instructions) {
            if (insn instanceof InvokeDynamicInsnNode dynamic && dynamic.bsm.getOwner().equals(FACTORY)
                    && dynamic.bsmArgs.length >= 3 && dynamic.bsmArgs[0] instanceof Type
                    && dynamic.bsmArgs[1] instanceof Handle && dynamic.bsmArgs[2] instanceof Type) {
                made.add(dynamic);
            }
        }
        if (made.size() != sites.size()) {
            return;
        }
        for (int i = 0; i < sites.size(); i++) {
            int arity = ((Type) made.get(i).bsmArgs[0]).getArgumentTypes().length;
            if (sites.get(i).arity >= 0 && sites.get(i).arity != arity) {
                return;
            }
        }
        for (int i = 0; i < sites.size(); i++) {
            Site site = sites.get(i);
            if (original) {
                site.made = made.get(i);
                site.owner = owner;
            } else {
                site.rebuilt = made.get(i);
            }
            Handle body = (Handle) made.get(i).bsmArgs[1];
            if (!site.inner.isEmpty() && body.getOwner().equals(owner.name)) {
                for (MethodNode candidate : owner.methods) {
                    if (candidate.name.equals(body.getName()) && candidate.desc.equals(body.getDesc())) {
                        pair(site.inner, owner, candidate, original);
                    }
                }
            }
        }
    }

    // ------------------------------------------------------------ the cast

    private String castType(Site site, Scope scope) {
        String iface = Type.getReturnType(site.made.desc).getInternalName();
        Type erased = (Type) site.made.bsmArgs[0];
        Type exact = (Type) site.made.bsmArgs[2];
        StringBuilder out = new StringBuilder(sourceName(Type.getObjectType(iface), site.owner, scope));
        ClassNode node = load(iface);
        if (node == null) {
            return out.toString();
        }
        List<String> params = generic(node).params;
        if (params.isEmpty()) {
            return out.toString();
        }
        Map<String, Type> bound = bind(iface, site.made.name, erased.getDescriptor(), exact, 0);
        out.append('<');
        for (int i = 0; i < params.size(); i++) {
            Type type = bound == null ? null : bound.get(params.get(i));
            out.append(i == 0 ? "" : ", ").append(type == null ? "?" : sourceName(type, site.owner, scope));
        }
        return out.append('>').toString();
    }

    /**
     * What each type parameter of {@code iface} must be for its method to have the exact types
     * the lambda was compiled with. Null when the method is not found.
     */
    private Map<String, Type> bind(String iface, String name, String erased, Type exact, int depth) {
        ClassNode node = load(iface);
        if (node == null || depth > 12) {
            return null;
        }
        Generic generic = generic(node);
        for (MethodNode method : node.methods) {
            if (!method.name.equals(name) || !method.desc.equals(erased) || (method.access & Opcodes.ACC_ABSTRACT) == 0) {
                continue;
            }
            Map<String, Type> bound = new HashMap<>();
            if (method.signature != null) {
                List<String> variables = methodVariables(method.signature);
                Type[] arguments = exact.getArgumentTypes();
                for (int i = 0; i <= arguments.length && i < variables.size(); i++) {
                    // The last entry is the return type.
                    Type type = i == variables.size() - 1 ? exact.getReturnType() : i < arguments.length ? arguments[i] : null;
                    String variable = variables.get(i);
                    if (variable == null || type == null || !generic.params.contains(variable)
                            || type.getSort() != Type.OBJECT && type.getSort() != Type.ARRAY) {
                        continue;
                    }
                    Type known = bound.get(variable);
                    if (known == null || known.getDescriptor().equals("Ljava/lang/Object;")) {
                        bound.put(variable, type);
                    }
                }
            }
            return bound;
        }
        for (List<String> parent : generic.supers) {
            Map<String, Type> above = bind(parent.get(0), name, erased, exact, depth + 1);
            if (above == null) {
                continue;
            }
            List<String> theirs = generic(load(parent.get(0))).params;
            Map<String, Type> bound = new HashMap<>();
            for (int i = 1; i < parent.size() && i - 1 < theirs.size(); i++) {
                Type type = above.get(theirs.get(i - 1));
                if (parent.get(i) != null && type != null) {
                    bound.putIfAbsent(parent.get(i), type);
                }
            }
            return bound;
        }
        return null;
    }

    private ClassNode load(String name) {
        ClassNode node = loaded.computeIfAbsent(name, key -> {
            byte[] bytes = classBytes.apply(key);
            return bytes == null ? ABSENT : ClassDiff.read(bytes);
        });
        return node == ABSENT ? null : node;
    }

    /** A type as source text, with nested classes named through their outer classes. */
    private static String sourceName(Type type, ClassNode context, Scope scope) {
        if (type.getSort() == Type.ARRAY) {
            return sourceName(type.getElementType(), context, scope) + "[]".repeat(type.getDimensions());
        }
        if (type.getSort() != Type.OBJECT) {
            return type.getClassName();
        }
        String name = type.getInternalName();
        for (InnerClassNode inner : context.innerClasses) {
            if (inner.name.equals(name) && inner.outerName != null && inner.innerName != null
                    && !inner.outerName.equals(name)) {
                return sourceName(Type.getObjectType(inner.outerName), context, scope) + "." + inner.innerName;
            }
        }
        return scope.shortest(name.replace('/', '.'));
    }

    // ------------------------------------------------------------ generic signatures

    private static final SignatureVisitor IGNORE = new SignatureVisitor(Opcodes.ASM9) {
    };

    /** Reports the type variable a type is, when it is nothing but one. */
    private static final class Bare extends SignatureVisitor {
        private final List<String> into;
        private final int slot;

        Bare(List<String> into) {
            super(Opcodes.ASM9);
            this.into = into;
            this.slot = into.size();
            into.add(null);
        }

        @Override public void visitTypeVariable(String name) {
            into.set(slot, name);
        }

        @Override public SignatureVisitor visitArrayType() {
            return IGNORE;
        }

        @Override public SignatureVisitor visitTypeArgument(char wildcard) {
            return IGNORE;
        }
    }

    private static Generic generic(ClassNode node) {
        Generic generic = new Generic();
        if (node == null) {
            return generic;
        }
        if (node.signature == null) {
            for (String parent : node.interfaces) {
                generic.supers.add(List.of(parent));
            }
            return generic;
        }
        try {
            new SignatureReader(node.signature).accept(new SignatureVisitor(Opcodes.ASM9) {
                @Override public void visitFormalTypeParameter(String name) {
                    generic.params.add(name);
                }

                @Override public SignatureVisitor visitClassBound() {
                    return IGNORE;
                }

                @Override public SignatureVisitor visitInterfaceBound() {
                    return IGNORE;
                }

                @Override public SignatureVisitor visitSuperclass() {
                    return IGNORE;
                }

                @Override public SignatureVisitor visitInterface() {
                    List<String> parent = new ArrayList<>();
                    generic.supers.add(parent);
                    return new SignatureVisitor(Opcodes.ASM9) {
                        @Override public void visitClassType(String name) {
                            parent.add(name);
                        }

                        @Override public void visitTypeArgument() {
                            parent.add(null);
                        }

                        @Override public SignatureVisitor visitTypeArgument(char wildcard) {
                            return wildcard == SignatureVisitor.INSTANCEOF ? new Bare(parent) : skip(parent);
                        }
                    };
                }
            });
        } catch (RuntimeException e) {
            generic.params.clear();
            generic.supers.clear();
        }
        generic.supers.removeIf(List::isEmpty);
        return generic;
    }

    private static SignatureVisitor skip(List<String> into) {
        into.add(null);
        return IGNORE;
    }

    /** For each parameter, then the return type: the type variable it is, or null. */
    private static List<String> methodVariables(String signature) {
        List<String> variables = new ArrayList<>();
        Set<String> own = new HashSet<>();
        try {
            new SignatureReader(signature).accept(new SignatureVisitor(Opcodes.ASM9) {
                @Override public void visitFormalTypeParameter(String name) {
                    own.add(name);
                }

                @Override public SignatureVisitor visitClassBound() {
                    return IGNORE;
                }

                @Override public SignatureVisitor visitInterfaceBound() {
                    return IGNORE;
                }

                @Override public SignatureVisitor visitParameterType() {
                    return new Bare(variables);
                }

                @Override public SignatureVisitor visitReturnType() {
                    return new Bare(variables);
                }

                @Override public SignatureVisitor visitExceptionType() {
                    return IGNORE;
                }
            });
        } catch (RuntimeException e) {
            return List.of();
        }
        variables.replaceAll(name -> own.contains(name) ? null : name);
        return variables;
    }
}
