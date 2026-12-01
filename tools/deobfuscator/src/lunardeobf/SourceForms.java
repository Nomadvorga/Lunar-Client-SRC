package lunardeobf;

import com.sun.source.tree.ArrayAccessTree;
import com.sun.source.tree.AssignmentTree;
import com.sun.source.tree.BinaryTree;
import com.sun.source.tree.BlockTree;
import com.sun.source.tree.ClassTree;
import com.sun.source.tree.CompilationUnitTree;
import com.sun.source.tree.ConditionalExpressionTree;
import com.sun.source.tree.ExpressionStatementTree;
import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.IfTree;
import com.sun.source.tree.InstanceOfTree;
import com.sun.source.tree.LambdaExpressionTree;
import com.sun.source.tree.LiteralTree;
import com.sun.source.tree.MemberSelectTree;
import com.sun.source.tree.MethodInvocationTree;
import com.sun.source.tree.NewArrayTree;
import com.sun.source.tree.ParenthesizedTree;
import com.sun.source.tree.ReturnTree;
import com.sun.source.tree.StatementTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.UnaryTree;
import com.sun.source.tree.VariableTree;
import com.sun.source.util.JavacTask;
import com.sun.source.util.SourcePositions;
import com.sun.source.util.TreeScanner;
import com.sun.source.util.Trees;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaFileObject;
import javax.tools.SimpleJavaFileObject;
import javax.tools.ToolProvider;

/**
 * Other ways to write what a decompiler wrote, for the places where javac compiles the two ways
 * differently. A decompiler picks one form for a pattern of instructions; when the original was
 * written the other way, the instructions differ although the program is the same. Every method
 * here rewrites only inside the given ranges of the text and returns null when nothing changed.
 */
final class SourceForms {
    private SourceForms() {
    }

    private static final Map<Tree.Kind, String> OPERATORS = Map.ofEntries(
            Map.entry(Tree.Kind.PLUS, "+"), Map.entry(Tree.Kind.MINUS, "-"), Map.entry(Tree.Kind.MULTIPLY, "*"),
            Map.entry(Tree.Kind.DIVIDE, "/"), Map.entry(Tree.Kind.REMAINDER, "%"), Map.entry(Tree.Kind.AND, "&"),
            Map.entry(Tree.Kind.OR, "|"), Map.entry(Tree.Kind.XOR, "^"), Map.entry(Tree.Kind.LEFT_SHIFT, "<<"),
            Map.entry(Tree.Kind.RIGHT_SHIFT, ">>"), Map.entry(Tree.Kind.UNSIGNED_RIGHT_SHIFT, ">>>"));

    private static final class Parsed {
        final String text;
        final CompilationUnitTree unit;
        final SourcePositions positions;
        /** {start, end, replacement}. */
        final List<Object[]> edits = new ArrayList<>();

        Parsed(String text, CompilationUnitTree unit, SourcePositions positions) {
            this.text = text;
            this.unit = unit;
            this.positions = positions;
        }

        int start(Tree tree) {
            return (int) positions.getStartPosition(unit, tree);
        }

        int end(Tree tree) {
            return (int) positions.getEndPosition(unit, tree);
        }

        String text(Tree tree) {
            return text.substring(start(tree), end(tree));
        }

        boolean within(Tree tree, List<int[]> ranges) {
            int start = start(tree);
            int end = end(tree);
            if (start < 0 || end <= start) {
                return false;
            }
            boolean touching = ranges instanceof Touching;
            for (int[] range : ranges) {
                if (touching ? start <= range[1] && end >= range[0] : start >= range[0] && end <= range[1]) {
                    return true;
                }
            }
            return false;
        }

        /** The text with the edits made; inner edits win over the ones around them. */
        String result() {
            if (edits.isEmpty()) {
                return null;
            }
            edits.sort((a, b) -> Integer.compare((Integer) b[0], (Integer) a[0]));
            StringBuilder out = new StringBuilder(text);
            int limit = Integer.MAX_VALUE;
            for (Object[] edit : edits) {
                if ((Integer) edit[1] <= limit) {
                    out.replace((Integer) edit[0], (Integer) edit[1], (String) edit[2]);
                    limit = (Integer) edit[0];
                }
            }
            String mended = out.toString();
            return mended.equals(text) ? null : mended;
        }
    }

    /**
     * Stretches of a source that a piece of code only has to touch to be meant, where a plain list
     * means the code inside the stretches: single lines, for a change at one place of a method.
     */
    static final class Touching extends ArrayList<int[]> {
        private static final long serialVersionUID = 1L;
    }

    private static Parsed parse(String text) {
        JavaFileObject file = new SimpleJavaFileObject(URI.create("string:///Unit.java"), JavaFileObject.Kind.SOURCE) {
            @Override public CharSequence getCharContent(boolean ignoreEncodingErrors) {
                return text;
            }
        };
        // A diagnostic listener is what makes javac record end positions.
        DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
        try {
            JavacTask task = (JavacTask) ToolProvider.getSystemJavaCompiler()
                    .getTask(null, null, diagnostics, List.of("-proc:none"), null, List.of(file));
            SourcePositions positions = Trees.instance(task).getSourcePositions();
            for (CompilationUnitTree unit : task.parse()) {
                return new Parsed(text, unit, positions);
            }
        } catch (IOException | RuntimeException e) {
            // Text that does not parse has no other forms.
        }
        return null;
    }

    private static ExpressionTree bare(ExpressionTree tree) {
        while (tree instanceof ParenthesizedTree wrapped) {
            tree = wrapped.getExpression();
        }
        return tree;
    }

    /**
     * {@code x = x + y} as {@code x += y}. For an array element or a field javac evaluates the
     * target once in the second form and twice in the first; for an int local and a constant the
     * second form is a single increment instruction.
     */
    static String compound(String text, List<int[]> ranges) {
        Parsed parsed = parse(text);
        if (parsed == null || ranges.isEmpty()) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitAssignment(AssignmentTree node, Void unused) {
                ExpressionTree target = node.getVariable();
                ExpressionTree value = bare(node.getExpression());
                if (value instanceof BinaryTree binary && OPERATORS.containsKey(binary.getKind())
                        && (target instanceof ArrayAccessTree || target instanceof MemberSelectTree || target instanceof IdentifierTree)
                        && parsed.within(node, ranges)
                        && squeeze(parsed.text(target)).equals(squeeze(parsed.text(binary.getLeftOperand())))) {
                    parsed.edits.add(new Object[] {parsed.start(node), parsed.end(node), parsed.text(target) + " "
                            + OPERATORS.get(binary.getKind()) + "= " + parsed.text(binary.getRightOperand())});
                }
                return super.visitAssignment(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    private static String squeeze(String text) {
        return text.replaceAll("\\s+", "");
    }

    /**
     * {@code T[] a = new T[]{x, y};} as {@code T[] a = new T[2]; a[0] = x; a[1] = y;}, and the same
     * for a returned array. The first form keeps the array on the stack while it is filled, the
     * second stores it in the variable first.
     */
    static String arrayFills(String text, List<int[]> ranges) {
        Parsed parsed = parse(text);
        if (parsed == null || ranges.isEmpty()) {
            return null;
        }
        int[] fresh = {0};
        new TreeScanner<Void, Void>() {
            @Override public Void visitBlock(BlockTree node, Void unused) {
                for (StatementTree statement : node.getStatements()) {
                    if (!parsed.within(statement, ranges)) {
                        continue;
                    }
                    if (statement instanceof VariableTree variable && variable.getInitializer() instanceof NewArrayTree made) {
                        String filled = fill(parsed, statement, made, parsed.text(variable.getType()), variable.getName().toString());
                        if (filled != null) {
                            parsed.edits.add(new Object[] {parsed.start(statement), parsed.end(statement), filled});
                        }
                    } else if (statement instanceof ExpressionStatementTree expression
                            && expression.getExpression() instanceof AssignmentTree assignment
                            && assignment.getVariable() instanceof IdentifierTree target
                            && assignment.getExpression() instanceof NewArrayTree made) {
                        String filled = fill(parsed, statement, made, null, target.getName().toString());
                        if (filled != null) {
                            parsed.edits.add(new Object[] {parsed.start(statement), parsed.end(statement), filled});
                        }
                    } else if (statement instanceof ReturnTree returned && returned.getExpression() instanceof NewArrayTree made
                            && made.getType() != null) {
                        String name;
                        do {
                            name = "filled" + ++fresh[0];
                        } while (text.contains(name));
                        String filled = fill(parsed, statement, made, parsed.text(made.getType()) + "[]", name);
                        if (filled != null) {
                            parsed.edits.add(new Object[] {parsed.start(statement), parsed.end(statement),
                                    filled + "\n" + indent(text, parsed.start(statement)) + "return " + name + ";"});
                        }
                    }
                }
                return super.visitBlock(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /**
     * The declaration, or with no {@code declared} type the assignment, and one assignment per
     * element; null for an array this cannot be done to.
     */
    private static String fill(Parsed parsed, StatementTree statement, NewArrayTree made, String declared, String name) {
        if (made.getInitializers() == null || made.getInitializers().isEmpty() || made.getType() == null
                || !made.getDimensions().isEmpty()) {
            return null;
        }
        for (ExpressionTree element : made.getInitializers()) {
            if (element instanceof NewArrayTree nested && nested.getType() == null) {
                return null;
            }
        }
        String element = parsed.text(made.getType());
        int brackets = element.indexOf('[');
        String inner = brackets < 0 ? "" : element.substring(brackets);
        String base = brackets < 0 ? element : element.substring(0, brackets);
        String indent = indent(parsed.text, parsed.start(statement));
        StringBuilder out = new StringBuilder(declared == null ? "" : declared + " ").append(name).append(" = new ").append(base)
                .append('[').append(made.getInitializers().size()).append(']').append(inner).append(';');
        int index = 0;
        for (ExpressionTree item : made.getInitializers()) {
            out.append('\n').append(indent).append(name).append('[').append(index++).append("] = ")
                    .append(parsed.text(item)).append(';');
        }
        return out.toString();
    }

    /**
     * {@code x = a[++i];} as {@code ++i; x = a[i];} and {@code return --t * t;} as {@code --t; return t * t;},
     * or with {@code prefix} false {@code x = a[i++];} as {@code x = a[i]; i++;}. A decompiler folds a counter's increment into the statement next to
     * it; javac then increments in the middle of that statement instead of before or after it.
     */
    static String splitIncrements(String text, List<int[]> ranges, boolean prefix) {
        Parsed parsed = parse(text);
        if (parsed == null || ranges.isEmpty()) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitBlock(BlockTree node, Void unused) {
                for (StatementTree statement : node.getStatements()) {
                    Tree body = statement instanceof ExpressionStatementTree expression ? expression.getExpression()
                            : statement instanceof VariableTree variable ? variable.getInitializer()
                            : statement instanceof ReturnTree returned && prefix ? returned.getExpression() : null;
                    if (body == null || !parsed.within(statement, ranges)) {
                        continue;
                    }
                    List<UnaryTree> counted = new ArrayList<>();
                    boolean[] unsafe = {false};
                    new TreeScanner<Void, Void>() {
                        @Override public Void visitUnary(UnaryTree unary, Void ignored) {
                            Tree.Kind kind = unary.getKind();
                            if (kind == Tree.Kind.PREFIX_INCREMENT || kind == Tree.Kind.PREFIX_DECREMENT
                                    || kind == Tree.Kind.POSTFIX_INCREMENT || kind == Tree.Kind.POSTFIX_DECREMENT) {
                                boolean before = kind == Tree.Kind.PREFIX_INCREMENT || kind == Tree.Kind.PREFIX_DECREMENT;
                                if (before == prefix && unary.getExpression() instanceof IdentifierTree && unary != body) {
                                    counted.add(unary);
                                } else {
                                    unsafe[0] = true;
                                }
                            }
                            return super.visitUnary(unary, ignored);
                        }

                        @Override public Void visitBinary(BinaryTree binary, Void ignored) {
                            // What stands behind && or || does not always happen.
                            unsafe[0] |= binary.getKind() == Tree.Kind.CONDITIONAL_AND || binary.getKind() == Tree.Kind.CONDITIONAL_OR;
                            return super.visitBinary(binary, ignored);
                        }

                        @Override public Void visitConditionalExpression(ConditionalExpressionTree choice, Void ignored) {
                            unsafe[0] = true;
                            return null;
                        }

                        @Override public Void visitLambdaExpression(LambdaExpressionTree lambda, Void ignored) {
                            unsafe[0] = true;
                            return null;
                        }

                        @Override public Void visitClass(ClassTree inner, Void ignored) {
                            unsafe[0] = true;
                            return null;
                        }
                    }.scan(body, null);
                    if (counted.size() != 1 || unsafe[0]) {
                        continue;
                    }
                    UnaryTree unary = counted.get(0);
                    String name = parsed.text(unary.getExpression());
                    boolean up = unary.getKind() == Tree.Kind.PREFIX_INCREMENT || unary.getKind() == Tree.Kind.POSTFIX_INCREMENT;
                    String rest = text.substring(parsed.start(statement), parsed.start(unary)) + name
                            + text.substring(parsed.end(unary), parsed.end(statement));
                    String step = name + (up ? "++;" : "--;");
                    String indent = indent(text, parsed.start(statement));
                    parsed.edits.add(new Object[] {parsed.start(statement), parsed.end(statement),
                            prefix ? step + "\n" + indent + rest : rest + "\n" + indent + step});
                }
                return super.visitBlock(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /**
     * {@code a = 0; b = 0;} as {@code b = a = 0;}. javac computes the value once for the second
     * form and keeps a copy for each further target; a decompiler writes the statements out.
     */
    static String chain(String text, List<int[]> ranges) {
        Parsed parsed = parse(text);
        if (parsed == null || ranges.isEmpty()) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitBlock(BlockTree node, Void unused) {
                List<AssignmentTree> run = new ArrayList<>();
                List<StatementTree> statements = new ArrayList<>(node.getStatements());
                statements.add(null);
                for (StatementTree statement : statements) {
                    AssignmentTree next = statement instanceof ExpressionStatementTree expression
                            && expression.getExpression() instanceof AssignmentTree assignment
                            && (assignment.getExpression() instanceof LiteralTree || assignment.getExpression() instanceof IdentifierTree)
                            && (ranges instanceof Touching || parsed.within(statement, ranges)) ? assignment : null;
                    if (next != null && (run.isEmpty()
                            || parsed.text(run.get(0).getExpression()).equals(parsed.text(next.getExpression())))) {
                        run.add(next);
                        continue;
                    }
                    // Of single places it is the whole run through one of them that is chained.
                    if (run.size() > 1 && (!(ranges instanceof Touching) || run.stream().anyMatch(one -> parsed.within(one, ranges)))) {
                        StringBuilder chained = new StringBuilder();
                        for (int i = run.size() - 1; i >= 0; i--) {
                            chained.append(parsed.text(run.get(i).getVariable())).append(" = ");
                        }
                        chained.append(parsed.text(run.get(0).getExpression()));
                        parsed.edits.add(new Object[] {parsed.start(run.get(0)), parsed.end(run.get(run.size() - 1)), chained.toString()});
                    }
                    run.clear();
                    if (next != null) {
                        run.add(next);
                    }
                }
                return super.visitBlock(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /**
     * {@code return c ? a : b;} as {@code if (c) { return a; } return b;}. With one branch a
     * primitive and the other its wrapper, the first form takes the value out of the wrapper and
     * wraps it again, and a decompiler joins two returns into that form.
     */
    static String returnChoices(String text, List<int[]> ranges) {
        Parsed parsed = parse(text);
        if (parsed == null || ranges.isEmpty()) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitBlock(BlockTree node, Void unused) {
                for (StatementTree statement : node.getStatements()) {
                    if (!(statement instanceof ReturnTree returned) || returned.getExpression() == null
                            || !(bare(returned.getExpression()) instanceof ConditionalExpressionTree) || !parsed.within(statement, ranges)) {
                        continue;
                    }
                    String indent = indent(text, parsed.start(statement));
                    StringBuilder out = new StringBuilder();
                    ExpressionTree rest = bare(returned.getExpression());
                    while (rest instanceof ConditionalExpressionTree choice) {
                        out.append("if (").append(parsed.text(bare(choice.getCondition()))).append(") {\n").append(indent).append("   return ")
                                .append(parsed.text(choice.getTrueExpression())).append(";\n").append(indent).append("}\n\n").append(indent);
                        rest = bare(choice.getFalseExpression());
                    }
                    out.append("return ").append(parsed.text(rest)).append(";");
                    parsed.edits.add(new Object[] {parsed.start(statement), parsed.end(statement), out.toString()});
                }
                return super.visitBlock(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /**
     * {@code (T) (c ? null : x)} as {@code c ? null : (T) x}. javac checks the type where the cast
     * stands: behind the choice in the first form, inside the one branch in the second, which is
     * also where it puts the check of a generic call's result.
     */
    static String castChoices(String text, List<int[]> ranges) {
        Parsed parsed = parse(text);
        if (parsed == null || ranges.isEmpty()) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitTypeCast(com.sun.source.tree.TypeCastTree node, Void unused) {
                if (bare(node.getExpression()) instanceof ConditionalExpressionTree choice && parsed.within(node, ranges)) {
                    boolean first = bare(choice.getTrueExpression()).getKind() == Tree.Kind.NULL_LITERAL;
                    boolean second = bare(choice.getFalseExpression()).getKind() == Tree.Kind.NULL_LITERAL;
                    if (first != second) {
                        String cast = "(" + parsed.text(node.getType()) + ")("
                                + parsed.text(first ? choice.getFalseExpression() : choice.getTrueExpression()) + ")";
                        parsed.edits.add(new Object[] {parsed.start(node), parsed.end(node), "(" + parsed.text(choice.getCondition()) + " ? "
                                + (first ? "null : " + cast : cast + " : null") + ")"});
                    }
                }
                return super.visitTypeCast(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /** A stretch of the source, the types its compiled code is cast to more often than the original's, and all types it is cast to. */
    record Casts(int start, int end, Set<String> extra, Set<String> known) {
    }

    /** How a cast's type shows in a class file's type check, without the package: {@code Entry}, {@code double[]}; null for a plain primitive. */
    private static String castKey(Tree type) {
        int dimensions = 0;
        while (true) {
            if (type instanceof com.sun.source.tree.ArrayTypeTree array) {
                dimensions++;
                type = array.getType();
            } else if (type instanceof com.sun.source.tree.ParameterizedTypeTree generic) {
                type = generic.getType();
            } else if (type instanceof com.sun.source.tree.AnnotatedTypeTree annotated) {
                type = annotated.getUnderlyingType();
            } else {
                break;
            }
        }
        String name;
        if (type instanceof IdentifierTree plain) {
            name = plain.getName().toString();
        } else if (type instanceof MemberSelectTree member) {
            name = member.getIdentifier().toString();
        } else if (type instanceof com.sun.source.tree.PrimitiveTypeTree primitive && dimensions > 0) {
            name = primitive.getPrimitiveTypeKind().name().toLowerCase(java.util.Locale.ROOT);
        } else {
            return null;
        }
        return name + "[]".repeat(dimensions);
    }

    private static int dimensions(String key) {
        return key.indexOf('[') < 0 ? 0 : (key.length() - key.indexOf('[')) / 2;
    }

    /**
     * Casts left out where the compiled code checks a type more often than the original does.
     * A decompiler writes the cast a compiler put in by itself, {@code (double[])this.read()} for
     * a generic {@code read()}, and javac 8 then checks an array type twice. A cast that turns
     * out to be needed is one the compiler asks for, and mending puts it back.
     */
    static String dropCasts(String text, List<Casts> places) {
        Parsed parsed = places.isEmpty() ? null : parse(text);
        if (parsed == null) {
            return null;
        }
        // A cast in front of a member or an element is there for that member.
        java.util.Set<Tree> needed = new java.util.HashSet<>();
        new TreeScanner<Void, Void>() {
            @Override public Void visitMemberSelect(MemberSelectTree node, Void unused) {
                needed.add(bare(node.getExpression()));
                return super.visitMemberSelect(node, unused);
            }

            @Override public Void visitArrayAccess(ArrayAccessTree node, Void unused) {
                needed.add(bare(node.getExpression()));
                return super.visitArrayAccess(node, unused);
            }

            @Override public Void visitTypeCast(com.sun.source.tree.TypeCastTree node, Void unused) {
                String key = castKey(node.getType());
                int start = parsed.start(node);
                int end = parsed.end(node);
                if (key != null && start >= 0 && end > start && !needed.contains(node)) {
                    int dimensions = dimensions(key);
                    for (Casts place : places) {
                        if (start < place.start() || end > place.end()) {
                            continue;
                        }
                        // A type variable is checked as its bound, so its name is in no check at all.
                        boolean variable = !place.known().contains(key)
                                && place.extra().stream().anyMatch(extra -> dimensions(extra) == dimensions);
                        if (place.extra().contains(key) || variable) {
                            parsed.edits.add(new Object[] {start, end, parsed.text(node.getExpression())});
                            break;
                        }
                    }
                }
                return super.visitTypeCast(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /**
     * {@code Object[] made = (Object[])x; ... return (T[])made;} as {@code T[] made = (T[])x; ... return made;}.
     * A local that is only ever used through one cast was declared with that type; declared with
     * another one, every use checks the type again.
     */
    static String castLocals(String text, List<int[]> ranges) {
        Parsed parsed = ranges.isEmpty() ? null : parse(text);
        if (parsed == null) {
            return null;
        }
        for (int[] range : ranges) {
            List<int[]> here = List.of(range);
            Map<String, List<VariableTree>> declared = new java.util.HashMap<>();
            Map<String, List<com.sun.source.tree.TypeCastTree>> casts = new java.util.LinkedHashMap<>();
            new TreeScanner<Void, Void>() {
                @Override public Void visitVariable(VariableTree variable, Void unused) {
                    if (parsed.within(variable, here)) {
                        declared.computeIfAbsent(variable.getName().toString(), k -> new ArrayList<>()).add(variable);
                    }
                    return super.visitVariable(variable, unused);
                }

                @Override public Void visitTypeCast(com.sun.source.tree.TypeCastTree cast, Void unused) {
                    if (bare(cast.getExpression()) instanceof IdentifierTree used && parsed.within(cast, here)
                            && !(cast.getType() instanceof com.sun.source.tree.PrimitiveTypeTree)) {
                        casts.computeIfAbsent(used.getName().toString(), k -> new ArrayList<>()).add(cast);
                    }
                    return super.visitTypeCast(cast, unused);
                }
            }.scan(parsed.unit, null);
            for (Map.Entry<String, List<com.sun.source.tree.TypeCastTree>> entry : casts.entrySet()) {
                List<VariableTree> found = declared.get(entry.getKey());
                VariableTree variable = found == null || found.size() != 1 ? null : found.get(0);
                if (variable == null || variable.getInitializer() == null || variable.getType() == null || parsed.start(variable.getType()) < 0) {
                    continue;
                }
                String wanted = parsed.text(entry.getValue().get(0).getType());
                // The cast in front of a loop's collection is one the mending puts there.
                if (wanted.equals(parsed.text(variable.getType())) || wanted.startsWith("Iterable<")
                        || !entry.getValue().stream().allMatch(cast -> parsed.text(cast.getType()).equals(wanted))) {
                    continue;
                }
                parsed.edits.add(new Object[] {parsed.start(variable.getType()), parsed.end(variable.getType()), wanted});
                ExpressionTree value = bare(variable.getInitializer());
                if (value instanceof com.sun.source.tree.TypeCastTree made) {
                    parsed.edits.add(new Object[] {parsed.start(made.getType()), parsed.end(made.getType()), wanted});
                } else if (value.getKind() != Tree.Kind.NULL_LITERAL) {
                    parsed.edits.add(new Object[] {parsed.start(variable.getInitializer()), parsed.end(variable.getInitializer()),
                            "(" + wanted + ")(" + parsed.text(variable.getInitializer()) + ")"});
                }
                for (com.sun.source.tree.TypeCastTree cast : entry.getValue()) {
                    parsed.edits.add(new Object[] {parsed.start(cast), parsed.end(cast), parsed.text(cast.getExpression())});
                }
            }
        }
        return parsed.result();
    }

    /**
     * {@code if (a && x.get() instanceof T t)} as {@code var tested1 = x.get(); if (a && tested1 instanceof T t)}.
     * A decompiler moves a value that is used once into the place of its use, also past a call
     * that the original made after computing it.
     */
    static String hoistTested(String text, List<int[]> ranges) {
        Parsed parsed = parse(text);
        if (parsed == null || ranges.isEmpty()) {
            return null;
        }
        int[] count = {0};
        new TreeScanner<Void, Void>() {
            @Override public Void visitBlock(BlockTree node, Void unused) {
                for (StatementTree statement : node.getStatements()) {
                    if (!(statement instanceof IfTree tested) || !parsed.within(statement, ranges)) {
                        continue;
                    }
                    List<InstanceOfTree> found = new ArrayList<>();
                    new TreeScanner<Void, Void>() {
                        @Override public Void visitBinary(BinaryTree binary, Void ignored) {
                            if (binary.getKind() == Tree.Kind.CONDITIONAL_AND && bare(binary.getRightOperand()) instanceof InstanceOfTree check
                                    && check.getPattern() != null && bare(check.getExpression()) instanceof MethodInvocationTree) {
                                found.add(check);
                            }
                            return super.visitBinary(binary, ignored);
                        }

                        @Override public Void visitLambdaExpression(LambdaExpressionTree lambda, Void ignored) {
                            return null;
                        }

                        @Override public Void visitClass(ClassTree inner, Void ignored) {
                            return null;
                        }
                    }.scan(tested.getCondition(), null);
                    if (found.size() != 1) {
                        continue;
                    }
                    String name;
                    do {
                        name = "tested" + ++count[0];
                    } while (text.contains(name));
                    ExpressionTree value = found.get(0).getExpression();
                    parsed.edits.add(new Object[] {parsed.start(statement), parsed.end(tested.getCondition()),
                            "var " + name + " = " + parsed.text(bare(value)) + ";\n" + indent(text, parsed.start(statement))
                                    + text.substring(parsed.start(statement), parsed.start(value)) + name
                                    + text.substring(parsed.end(value), parsed.end(tested.getCondition()))});
                }
                return super.visitBlock(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    private static final Pattern OUTER_THIS_NEW = Pattern.compile("\\b[\\w.]+\\.this\\.new (?=\\w)");

    /**
     * {@code Outer.this.new Inner()} as {@code new Inner()}. Written out, the outer object is
     * checked for null before the inner one is made; a decompiler writes it out everywhere.
     */
    static String plainInnerCreation(String text, List<int[]> ranges) {
        StringBuilder out = new StringBuilder(text);
        List<int[]> ordered = new ArrayList<>(ranges);
        ordered.sort((a, b) -> Integer.compare(b[0], a[0]));
        int limit = Integer.MAX_VALUE;
        for (int[] range : ordered) {
            if (range[1] > limit) {
                continue;
            }
            limit = range[0];
            String part = text.substring(range[0], range[1]);
            String mended = OUTER_THIS_NEW.matcher(part).replaceAll("new ");
            if (!mended.equals(part)) {
                out.replace(range[0], range[1], mended);
            }
        }
        String result = out.toString();
        return result.equals(text) ? null : result;
    }

    /**
     * Declares fields with the type variable the original class file records for them:
     * {@code Object current;} as {@code K current;}. A decompiler that sees only erased uses of a
     * field writes its erased type.
     *
     * @param wanted the type to write, by {@code Outer.Inner#field}
     */
    static String fieldTypes(String text, Map<String, String> wanted) {
        Parsed parsed = wanted.isEmpty() ? null : parse(text);
        if (parsed == null) {
            return null;
        }
        new Object() {
            void walk(ClassTree declared, String path) {
                for (Tree member : declared.getMembers()) {
                    if (member instanceof VariableTree field && field.getType() != null) {
                        String type = wanted.get(path + "#" + field.getName());
                        if (type != null && parsed.start(field.getType()) >= 0 && !parsed.text(field.getType()).equals(type)) {
                            parsed.edits.add(new Object[] {parsed.start(field.getType()), parsed.end(field.getType()), type});
                        }
                    } else if (member instanceof ClassTree nested) {
                        walk(nested, path + "." + nested.getSimpleName());
                    }
                }
            }

            void all() {
                for (Tree type : parsed.unit.getTypeDecls()) {
                    if (type instanceof ClassTree declared) {
                        walk(declared, declared.getSimpleName().toString());
                    }
                }
            }
        }.all();
        return parsed.result();
    }

    private static String indent(String text, int at) {
        int lineStart = text.lastIndexOf('\n', at - 1) + 1;
        int end = lineStart;
        while (end < at && Character.isWhitespace(text.charAt(end))) {
            end++;
        }
        return text.substring(lineStart, end);
    }
}
