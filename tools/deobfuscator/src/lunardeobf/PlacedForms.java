package lunardeobf;

import com.sun.source.tree.ArrayAccessTree;
import com.sun.source.tree.AssignmentTree;
import com.sun.source.tree.BinaryTree;
import com.sun.source.tree.BlockTree;
import com.sun.source.tree.ClassTree;
import com.sun.source.tree.CompoundAssignmentTree;
import com.sun.source.tree.ConditionalExpressionTree;
import com.sun.source.tree.ExpressionStatementTree;
import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.LambdaExpressionTree;
import com.sun.source.tree.LiteralTree;
import com.sun.source.tree.MemberSelectTree;
import com.sun.source.tree.MethodInvocationTree;
import com.sun.source.tree.MethodTree;
import com.sun.source.tree.NewArrayTree;
import com.sun.source.tree.NewClassTree;
import com.sun.source.tree.ParenthesizedTree;
import com.sun.source.tree.PrimitiveTypeTree;
import com.sun.source.tree.ReturnTree;
import com.sun.source.tree.StatementTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.TypeCastTree;
import com.sun.source.tree.UnaryTree;
import com.sun.source.tree.VariableTree;
import com.sun.source.util.TreeScanner;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.lang.model.type.TypeKind;

/**
 * More spellings for the one place where a method's code leaves the original's, like the ones in
 * {@link SourceForms}: each keeps what the statement does and changes only the instructions javac
 * picks for it. Every method returns null when it has nothing to change inside the ranges.
 */
final class PlacedForms {
    private PlacedForms() {
    }

    private static final Map<Tree.Kind, String> COMPOUND = Map.ofEntries(
            Map.entry(Tree.Kind.PLUS_ASSIGNMENT, "+"), Map.entry(Tree.Kind.MINUS_ASSIGNMENT, "-"),
            Map.entry(Tree.Kind.MULTIPLY_ASSIGNMENT, "*"), Map.entry(Tree.Kind.DIVIDE_ASSIGNMENT, "/"),
            Map.entry(Tree.Kind.REMAINDER_ASSIGNMENT, "%"), Map.entry(Tree.Kind.AND_ASSIGNMENT, "&"),
            Map.entry(Tree.Kind.OR_ASSIGNMENT, "|"), Map.entry(Tree.Kind.XOR_ASSIGNMENT, "^"),
            Map.entry(Tree.Kind.LEFT_SHIFT_ASSIGNMENT, "<<"), Map.entry(Tree.Kind.RIGHT_SHIFT_ASSIGNMENT, ">>"),
            Map.entry(Tree.Kind.UNSIGNED_RIGHT_SHIFT_ASSIGNMENT, ">>>"));

    /** Whether evaluating the expression a second time changes nothing: no call, no creation, no assignment, no step. */
    private static boolean repeatable(Tree tree) {
        boolean[] pure = {tree != null};
        new TreeScanner<Void, Void>() {
            @Override public Void scan(Tree node, Void unused) {
                if (node instanceof MethodInvocationTree || node instanceof NewClassTree || node instanceof AssignmentTree
                        || node instanceof CompoundAssignmentTree || node instanceof UnaryTree unary && stepped(unary) != null) {
                    pure[0] = false;
                }
                return super.scan(node, unused);
            }
        }.scan(tree, null);
        return pure[0];
    }

    /** The name of the local a {@code ++} or {@code --} counts, null for any other expression. */
    private static String stepped(Tree tree) {
        if (tree instanceof UnaryTree unary) {
            Tree.Kind kind = unary.getKind();
            if (kind == Tree.Kind.POSTFIX_INCREMENT || kind == Tree.Kind.POSTFIX_DECREMENT
                    || kind == Tree.Kind.PREFIX_INCREMENT || kind == Tree.Kind.PREFIX_DECREMENT) {
                return unary.getExpression() instanceof IdentifierTree name ? name.getName().toString() : "";
            }
        }
        return null;
    }

    private static boolean simple(ExpressionTree tree) {
        return tree instanceof LiteralTree || tree instanceof IdentifierTree || tree instanceof MemberSelectTree
                || tree instanceof ArrayAccessTree || tree instanceof MethodInvocationTree || tree instanceof ParenthesizedTree;
    }

    private static boolean assignable(ExpressionTree target) {
        return (target instanceof ArrayAccessTree || target instanceof MemberSelectTree || target instanceof IdentifierTree)
                && repeatable(target);
    }

    /**
     * {@code a[i] += y} as {@code a[i] = a[i] + y}, where the target can be evaluated twice. javac
     * copies the target's operands for the first form and loads them again for the second; a
     * decompiler always writes the first.
     */
    static String expand(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges.isEmpty()) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitCompoundAssignment(CompoundAssignmentTree node, Void unused) {
                ExpressionTree target = node.getVariable();
                String operator = COMPOUND.get(node.getKind());
                if (operator != null && assignable(target) && parsed.within(node, ranges)) {
                    String value = parsed.text(node.getExpression());
                    parsed.edits.add(new Object[] {parsed.start(node), parsed.end(node), parsed.text(target) + " = "
                            + parsed.text(target) + " " + operator + " " + (simple(node.getExpression()) ? value : "(" + value + ")")});
                }
                return super.visitCompoundAssignment(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /** The {@code x op y} of {@code x = (T)(x op y)} for a primitive T, null for any other assignment. */
    private static BinaryTree narrowedOperation(SourceForms.Parsed parsed, AssignmentTree node) {
        return SourceForms.bare(node.getExpression()) instanceof TypeCastTree cast && cast.getType() instanceof PrimitiveTypeTree
                && SourceForms.bare(cast.getExpression()) instanceof BinaryTree binary && SourceForms.OPERATORS.containsKey(binary.getKind())
                && SourceForms.squeeze(parsed.text(node.getVariable())).equals(SourceForms.squeeze(parsed.text(binary.getLeftOperand())))
                ? binary : null;
    }

    /**
     * {@code a[i] = (byte)(a[i] | y)} as {@code a[i] |= y}: what a decompiler writes for the
     * compound assignment of a target narrower than an int when it does not see the copied operands.
     */
    static String compoundNarrow(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges.isEmpty()) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitAssignment(AssignmentTree node, Void unused) {
                BinaryTree binary = assignable(node.getVariable()) && parsed.within(node, ranges) ? narrowedOperation(parsed, node) : null;
                if (binary != null) {
                    parsed.edits.add(new Object[] {parsed.start(node), parsed.end(node), parsed.text(node.getVariable()) + " "
                            + SourceForms.OPERATORS.get(binary.getKind()) + "= " + parsed.text(binary.getRightOperand())});
                }
                return super.visitAssignment(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /**
     * {@code x = x - 1;} and {@code x -= 1;} as {@code x--;}. For a boxed number javac keeps the old
     * value of the second form in a temporary although nothing reads it.
     */
    static String counted(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges.isEmpty()) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitExpressionStatement(ExpressionStatementTree node, Void unused) {
                ExpressionTree target = null;
                ExpressionTree step = null;
                Tree.Kind kind = null;
                if (node.getExpression() instanceof AssignmentTree assignment
                        && SourceForms.bare(assignment.getExpression()) instanceof BinaryTree binary
                        && SourceForms.squeeze(parsed.text(assignment.getVariable())).equals(SourceForms.squeeze(parsed.text(binary.getLeftOperand())))) {
                    target = assignment.getVariable();
                    step = binary.getRightOperand();
                    kind = binary.getKind();
                } else if (node.getExpression() instanceof CompoundAssignmentTree compound) {
                    target = compound.getVariable();
                    step = compound.getExpression();
                    kind = compound.getKind() == Tree.Kind.PLUS_ASSIGNMENT ? Tree.Kind.PLUS
                            : compound.getKind() == Tree.Kind.MINUS_ASSIGNMENT ? Tree.Kind.MINUS : null;
                }
                if (target instanceof IdentifierTree && (kind == Tree.Kind.PLUS || kind == Tree.Kind.MINUS)
                        && step instanceof LiteralTree literal && Integer.valueOf(1).equals(literal.getValue()) && parsed.within(node, ranges)) {
                    parsed.edits.add(new Object[] {parsed.start(node.getExpression()), parsed.end(node.getExpression()),
                            parsed.text(target) + (kind == Tree.Kind.PLUS ? "++" : "--")});
                }
                return super.visitExpressionStatement(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /**
     * {@code x++;} as {@code x = x + 1;}: for an int local javac adds in place for the first form
     * and loads, adds and stores for the second, which a decompiler shows as the first all the same.
     */
    static String uncounted(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges.isEmpty()) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitExpressionStatement(ExpressionStatementTree node, Void unused) {
                String counter = stepped(node.getExpression());
                if (counter != null && !counter.isEmpty() && parsed.within(node, ranges)) {
                    Tree.Kind kind = node.getExpression().getKind();
                    boolean up = kind == Tree.Kind.POSTFIX_INCREMENT || kind == Tree.Kind.PREFIX_INCREMENT;
                    parsed.edits.add(new Object[] {parsed.start(node.getExpression()), parsed.end(node.getExpression()),
                            counter + " = " + counter + (up ? " + 1" : " - 1")});
                }
                return super.visitExpressionStatement(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /** Whether the expression is made of literals only, so that it gives the same value wherever it stands. */
    private static boolean constant(ExpressionTree tree) {
        tree = SourceForms.bare(tree);
        if (tree instanceof UnaryTree unary) {
            return stepped(unary) == null && constant(unary.getExpression());
        }
        if (tree instanceof NewArrayTree made) {
            boolean all = true;
            for (ExpressionTree size : made.getDimensions()) {
                all &= constant(size);
            }
            for (ExpressionTree element : made.getInitializers() != null ? made.getInitializers() : List.<ExpressionTree>of()) {
                all &= constant(element);
            }
            return all;
        }
        return tree instanceof LiteralTree;
    }

    /**
     * {@code int[] sizes = {2, 8}; TABLE = new int[17][2];} as {@code TABLE = new int[17][2]; int[] sizes = {2, 8};}:
     * a local made of constants, behind the statement after it when that does not name the local.
     * A statement that was moved to where its target is first used may have stood in front of such a local.
     */
    static String constantLater(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges.isEmpty()) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitBlock(BlockTree node, Void unused) {
                List<? extends StatementTree> statements = node.getStatements();
                for (int i = 0; i + 1 < statements.size(); i++) {
                    if (statements.get(i) instanceof VariableTree local && local.getInitializer() != null && constant(local.getInitializer())
                            && statements.get(i + 1) instanceof ExpressionStatementTree next
                            && mentions(next, local.getName().toString()) == 0 && parsed.within(local, ranges)) {
                        parsed.edits.add(new Object[] {parsed.start(local), parsed.end(next), parsed.text(next) + "\n"
                                + SourceForms.indent(text, parsed.start(local)) + parsed.text(local)});
                        i++;
                    }
                }
                return super.visitBlock(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /**
     * {@code float a = 0.0F; float b = 0.0F;} as {@code float b; float a; b = a = 0.0F;}: locals of
     * one primitive type that start with the same constant, as the chained assignment the stores
     * came from. The first one stored is the innermost of the chain and was declared last.
     */
    static String chainDeclared(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges.isEmpty()) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitBlock(BlockTree node, Void unused) {
                List<VariableTree> run = new ArrayList<>();
                List<StatementTree> statements = new ArrayList<>(node.getStatements());
                statements.add(null);
                for (StatementTree statement : statements) {
                    VariableTree next = statement instanceof VariableTree variable && variable.getType() instanceof PrimitiveTypeTree
                            && variable.getInitializer() instanceof LiteralTree && variable.getModifiers().getFlags().isEmpty()
                            && variable.getModifiers().getAnnotations().isEmpty() ? variable : null;
                    if (next != null && (run.isEmpty() || parsed.text(run.get(0).getType()).equals(parsed.text(next.getType()))
                            && parsed.text(run.get(0).getInitializer()).equals(parsed.text(next.getInitializer())))) {
                        run.add(next);
                        continue;
                    }
                    if (run.size() > 1 && run.stream().anyMatch(one -> parsed.within(one, ranges))) {
                        String indent = "\n" + SourceForms.indent(text, parsed.start(run.get(0)));
                        StringBuilder declared = new StringBuilder();
                        StringBuilder chained = new StringBuilder();
                        for (int i = run.size() - 1; i >= 0; i--) {
                            declared.append(parsed.text(run.get(i).getType())).append(' ').append(run.get(i).getName()).append(';').append(indent);
                            chained.append(run.get(i).getName()).append(" = ");
                        }
                        parsed.edits.add(new Object[] {parsed.start(run.get(0)), parsed.end(run.get(run.size() - 1)),
                                declared.toString() + chained + parsed.text(run.get(0).getInitializer()) + ";"});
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
     * {@code char c = s.charAt(i); out.append((char)c);} with {@code int c}: a local that is cast
     * to the type it is declared with was an int in the original, which narrowed it at that place.
     */
    static String widenCast(String text, List<int[]> ranges) {
        return retypeCast(text, ranges, false);
    }

    /**
     * {@code int flags = 4; send((byte)flags);} with {@code byte flags}: the other way round, for
     * an int local whose cast to a narrow type cost the original nothing. Also for a local declared
     * with another narrow type, {@code byte c = 44; buffer[at++] = (char)c;}.
     */
    static String narrowCast(String text, List<int[]> ranges) {
        return retypeCast(text, ranges, true);
    }

    private static String retypeCast(String text, List<int[]> ranges, boolean narrowing) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges.isEmpty()) {
            return null;
        }
        Set<Integer> edited = new HashSet<>();
        new TreeScanner<Void, Void>() {
            @Override public Void visitMethod(MethodTree method, Void unused) {
                // By the name of each local cast to a narrow type at the place: that type.
                Map<String, PrimitiveTypeTree> wanted = new java.util.HashMap<>();
                Map<String, Integer> castAt = new java.util.HashMap<>();
                new TreeScanner<Void, Void>() {
                    @Override public Void visitTypeCast(TypeCastTree cast, Void ignored) {
                        if (cast.getType() instanceof PrimitiveTypeTree type && narrow(type)
                                && SourceForms.bare(cast.getExpression()) instanceof IdentifierTree name && parsed.within(cast, ranges)) {
                            wanted.put(name.getName().toString(), type);
                            castAt.put(name.getName().toString(), parsed.start(cast));
                        }
                        return super.visitTypeCast(cast, ignored);
                    }
                }.scan(method.getBody(), null);
                if (!wanted.isEmpty()) {
                    new TreeScanner<Void, Void>() {
                        @Override public Void visitVariable(VariableTree variable, Void ignored) {
                            PrimitiveTypeTree cast = wanted.get(variable.getName().toString());
                            if (cast != null && variable.getType() instanceof PrimitiveTypeTree type
                                    && (type.getPrimitiveTypeKind() == (narrowing ? TypeKind.INT : cast.getPrimitiveTypeKind())
                                            || narrowing && narrow(type) && type.getPrimitiveTypeKind() != cast.getPrimitiveTypeKind())
                                    && (around.isEmpty() || parsed.start(around.peek()) <= castAt.get(variable.getName().toString())
                                            && parsed.end(around.peek()) >= castAt.get(variable.getName().toString()))
                                    && edited.add(parsed.start(type))) {
                                // javac takes a constant that fits for a narrow local, but not a choice between two.
                                boolean chosen = narrowing && SourceForms.bare(variable.getInitializer()) instanceof ConditionalExpressionTree;
                                String choice = chosen ? fitting(parsed, variable.getInitializer(), cast) : null;
                                if (choice != null) {
                                    parsed.edits.add(new Object[] {parsed.start(variable.getInitializer()), parsed.end(variable.getInitializer()), choice});
                                }
                                if (!chosen || choice != null) {
                                    parsed.edits.add(new Object[] {parsed.start(type), parsed.end(type), narrowing ? parsed.text(cast) : "int"});
                                }
                            }
                            return super.visitVariable(variable, ignored);
                        }

                        // A local of the same name in another lambda of the method is another local.
                        private final java.util.ArrayDeque<BlockTree> around = new java.util.ArrayDeque<>();

                        @Override public Void visitBlock(BlockTree block, Void ignored) {
                            around.push(block);
                            super.visitBlock(block, ignored);
                            around.pop();
                            return null;
                        }

                        @Override public Void visitClass(ClassTree inner, Void ignored) {
                            return null;
                        }
                    }.scan(method.getBody(), null);
                }
                return super.visitMethod(method, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /**
     * {@code "at " + c} for a {@code short c} with {@code int c}: joined to a text, a narrow local
     * and an int differ in what is called for them, and nowhere else when the local is only read.
     */
    static String widenJoined(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges.isEmpty()) {
            return null;
        }
        Set<Integer> edited = new HashSet<>();
        new TreeScanner<Void, Void>() {
            @Override public Void visitMethod(MethodTree method, Void unused) {
                Set<String> wanted = new HashSet<>();
                new TreeScanner<Void, Void>() {
                    @Override public Void visitBinary(BinaryTree binary, Void ignored) {
                        if (binary.getKind() == Tree.Kind.PLUS && parsed.within(binary, ranges)) {
                            List<ExpressionTree> joined = new ArrayList<>();
                            ExpressionTree left = binary;
                            while (SourceForms.bare(left) instanceof BinaryTree more && more.getKind() == Tree.Kind.PLUS) {
                                joined.add(more.getRightOperand());
                                left = more.getLeftOperand();
                            }
                            joined.add(left);
                            if (joined.stream().anyMatch(one -> one instanceof LiteralTree literal && literal.getValue() instanceof String)) {
                                for (ExpressionTree one : joined) {
                                    if (one instanceof IdentifierTree name) {
                                        wanted.add(name.getName().toString());
                                    }
                                }
                            }
                        }
                        return super.visitBinary(binary, ignored);
                    }
                }.scan(method.getBody(), null);
                if (!wanted.isEmpty()) {
                    new TreeScanner<Void, Void>() {
                        @Override public Void visitVariable(VariableTree variable, Void ignored) {
                            if (variable.getType() instanceof PrimitiveTypeTree type && narrow(type)
                                    && wanted.contains(variable.getName().toString()) && edited.add(parsed.start(type))) {
                                parsed.edits.add(new Object[] {parsed.start(type), parsed.end(type), "int"});
                            }
                            return super.visitVariable(variable, ignored);
                        }

                        @Override public Void visitClass(ClassTree inner, Void ignored) {
                            return null;
                        }
                    }.scan(method.getBody(), null);
                }
                return super.visitMethod(method, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /**
     * {@code (char)(c ? 97 : 107)} as {@code c ? (char)97 : (char)107}: the cast on each value of a
     * choice. On a constant it costs no instruction, where the cast of the whole choice narrows
     * at run time.
     */
    static String castLeaves(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges.isEmpty()) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitTypeCast(TypeCastTree cast, Void unused) {
                if (cast.getType() instanceof PrimitiveTypeTree type && narrow(type)
                        && SourceForms.bare(cast.getExpression()) instanceof ConditionalExpressionTree choice && parsed.within(cast, ranges)) {
                    parsed.edits.add(new Object[] {parsed.start(cast), parsed.end(cast), "(" + leaves(parsed, choice, parsed.text(type)) + ")"});
                    return null;
                }
                return super.visitTypeCast(cast, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    private static String leaves(SourceForms.Parsed parsed, ExpressionTree tree, String type) {
        if (SourceForms.bare(tree) instanceof ConditionalExpressionTree choice) {
            return "(" + parsed.text(choice.getCondition()) + " ? " + leaves(parsed, choice.getTrueExpression(), type) + " : "
                    + leaves(parsed, choice.getFalseExpression(), type) + ")";
        }
        return "(" + type + ")" + (simple(tree) ? parsed.text(tree) : "(" + parsed.text(tree) + ")");
    }

    /** A choice between int constants with each cast to the narrow type it fits in; null when one of them is something else. */
    private static String fitting(SourceForms.Parsed parsed, ExpressionTree tree, PrimitiveTypeTree type) {
        tree = SourceForms.bare(tree);
        if (tree instanceof ConditionalExpressionTree choice) {
            String first = fitting(parsed, choice.getTrueExpression(), type);
            String second = fitting(parsed, choice.getFalseExpression(), type);
            return first == null || second == null ? null : "(" + parsed.text(choice.getCondition()) + " ? " + first + " : " + second + ")";
        }
        boolean negative = tree instanceof UnaryTree unary && unary.getKind() == Tree.Kind.UNARY_MINUS;
        if (!((negative ? ((UnaryTree) tree).getExpression() : tree) instanceof LiteralTree literal) || !(literal.getValue() instanceof Integer value)) {
            return null;
        }
        int number = negative ? -value : value;
        TypeKind kind = type.getPrimitiveTypeKind();
        boolean fits = kind == TypeKind.BYTE ? number >= Byte.MIN_VALUE && number <= Byte.MAX_VALUE
                : kind == TypeKind.SHORT ? number >= Short.MIN_VALUE && number <= Short.MAX_VALUE
                : number >= Character.MIN_VALUE && number <= Character.MAX_VALUE;
        return fits ? "(" + parsed.text(type) + ")" + (negative ? "(" + parsed.text(tree) + ")" : parsed.text(tree)) : null;
    }

    private static boolean narrow(PrimitiveTypeTree type) {
        TypeKind kind = type.getPrimitiveTypeKind();
        return kind == TypeKind.CHAR || kind == TypeKind.BYTE || kind == TypeKind.SHORT;
    }

    /**
     * {@code x = n; n++;} as {@code x = n++;}, and {@code int t = n++; a[t] = (byte)(a[t] | y);} as
     * {@code a[n++] |= y;} when nothing else reads {@code t}. javac loads the counter before it
     * counts in the folded forms; a decompiler writes the two steps out, with a local of its own
     * for an index that is used twice.
     */
    static String foldSteps(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges.isEmpty()) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitBlock(BlockTree node, Void unused) {
                List<? extends StatementTree> statements = node.getStatements();
                for (int i = 0; i + 1 < statements.size(); i++) {
                    StatementTree first = statements.get(i);
                    StatementTree second = statements.get(i + 1);
                    if (!parsed.within(first, ranges) && !parsed.within(second, ranges)) {
                        continue;
                    }
                    String folded = counterRead(parsed, first, second);
                    if (folded == null) {
                        folded = indexUsed(parsed, node, first, second);
                    }
                    if (folded != null) {
                        parsed.edits.add(new Object[] {parsed.start(first), parsed.end(second), folded});
                        i++;
                    }
                }
                return super.visitBlock(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /**
     * {@code n++; x = f(a, n);} as {@code x = f(a, ++n);}, when the statement reads {@code n} once
     * and always. javac loads what stands in front of the counter before it counts in the second
     * form; a decompiler moves the step out in front of the statement.
     */
    static String foldPrefix(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges.isEmpty()) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitBlock(BlockTree node, Void unused) {
                List<? extends StatementTree> statements = node.getStatements();
                for (int i = 0; i + 1 < statements.size(); i++) {
                    StatementTree second = statements.get(i + 1);
                    String counter = statements.get(i) instanceof ExpressionStatementTree step ? stepped(step.getExpression()) : null;
                    Tree body = second instanceof ExpressionStatementTree expression ? expression.getExpression()
                            : second instanceof VariableTree variable ? variable.getInitializer()
                            : second instanceof ReturnTree returned ? returned.getExpression() : null;
                    if (counter == null || counter.isEmpty() || body == null
                            || !parsed.within(statements.get(i), ranges) && !parsed.within(second, ranges)) {
                        continue;
                    }
                    IdentifierTree read = onlyRead(body, counter);
                    if (read != null) {
                        Tree.Kind kind = ((UnaryTree) ((ExpressionStatementTree) statements.get(i)).getExpression()).getKind();
                        boolean up = kind == Tree.Kind.POSTFIX_INCREMENT || kind == Tree.Kind.PREFIX_INCREMENT;
                        parsed.edits.add(new Object[] {parsed.start(statements.get(i)), parsed.end(second),
                                text.substring(parsed.start(second), parsed.start(read)) + (up ? "++" : "--") + counter
                                        + text.substring(parsed.end(read), parsed.end(second))});
                        i++;
                    }
                }
                return super.visitBlock(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /** The one place where the expression reads the local, null when it names it twice, sets it, or may not get there. */
    private static IdentifierTree onlyRead(Tree body, String name) {
        List<IdentifierTree> reads = new ArrayList<>();
        boolean[] unsafe = {false};
        new TreeScanner<Void, Void>() {
            @Override public Void visitIdentifier(IdentifierTree node, Void unused) {
                if (node.getName().contentEquals(name)) {
                    reads.add(node);
                }
                return null;
            }

            @Override public Void visitAssignment(AssignmentTree node, Void unused) {
                unsafe[0] |= node.getVariable() instanceof IdentifierTree target && target.getName().contentEquals(name);
                return super.visitAssignment(node, unused);
            }

            @Override public Void visitCompoundAssignment(CompoundAssignmentTree node, Void unused) {
                unsafe[0] |= node.getVariable() instanceof IdentifierTree target && target.getName().contentEquals(name);
                return super.visitCompoundAssignment(node, unused);
            }

            @Override public Void visitUnary(UnaryTree node, Void unused) {
                unsafe[0] |= name.equals(stepped(node));
                return super.visitUnary(node, unused);
            }

            @Override public Void visitBinary(BinaryTree node, Void unused) {
                unsafe[0] |= node.getKind() == Tree.Kind.CONDITIONAL_AND || node.getKind() == Tree.Kind.CONDITIONAL_OR;
                return super.visitBinary(node, unused);
            }

            @Override public Void visitConditionalExpression(ConditionalExpressionTree node, Void unused) {
                unsafe[0] = true;
                return null;
            }

            @Override public Void visitLambdaExpression(LambdaExpressionTree node, Void unused) {
                unsafe[0] = true;
                return null;
            }

            @Override public Void visitClass(ClassTree node, Void unused) {
                unsafe[0] = true;
                return null;
            }
        }.scan(body, null);
        return reads.size() == 1 && !unsafe[0] ? reads.get(0) : null;
    }

    /** {@code x = n; n++;} folded, or null when the two statements are not that. */
    private static String counterRead(SourceForms.Parsed parsed, StatementTree first, StatementTree second) {
        if (!(second instanceof ExpressionStatementTree step) || !(step.getExpression() instanceof UnaryTree unary)) {
            return null;
        }
        String counter = stepped(unary);
        if (counter == null || counter.isEmpty()) {
            return null;
        }
        ExpressionTree read = first instanceof VariableTree variable ? variable.getInitializer()
                : first instanceof ExpressionStatementTree statement && statement.getExpression() instanceof AssignmentTree assignment
                        && assignment.getVariable() instanceof IdentifierTree target && !target.getName().contentEquals(counter)
                        ? assignment.getExpression() : null;
        if (!(read instanceof IdentifierTree name) || !name.getName().contentEquals(counter)
                || first instanceof VariableTree variable && variable.getName().contentEquals(counter)) {
            return null;
        }
        boolean up = unary.getKind() == Tree.Kind.POSTFIX_INCREMENT || unary.getKind() == Tree.Kind.PREFIX_INCREMENT;
        return parsed.text.substring(parsed.start(first), parsed.start(read)) + counter + (up ? "++" : "--")
                + parsed.text.substring(parsed.end(read), parsed.end(first));
    }

    /** {@code int t = n++; a[t] = (byte)(a[t] | y);} folded, or null when the two statements are not that. */
    private static String indexUsed(SourceForms.Parsed parsed, BlockTree block, StatementTree first, StatementTree second) {
        if (!(first instanceof VariableTree index) || !(index.getType() instanceof PrimitiveTypeTree type)
                || type.getPrimitiveTypeKind() != TypeKind.INT || !index.getModifiers().getFlags().isEmpty()
                || !(second instanceof ExpressionStatementTree statement)) {
            return null;
        }
        String counter = stepped(index.getInitializer());
        String name = index.getName().toString();
        ExpressionTree target;
        String operator;
        ExpressionTree value;
        int reads;
        if (statement.getExpression() instanceof AssignmentTree assignment) {
            BinaryTree binary = narrowedOperation(parsed, assignment);
            if (binary == null && SourceForms.bare(assignment.getExpression()) instanceof BinaryTree plain
                    && SourceForms.OPERATORS.containsKey(plain.getKind()) && SourceForms.squeeze(parsed.text(assignment.getVariable()))
                            .equals(SourceForms.squeeze(parsed.text(plain.getLeftOperand())))) {
                binary = plain;
            }
            if (binary == null) {
                return null;
            }
            target = assignment.getVariable();
            operator = SourceForms.OPERATORS.get(binary.getKind());
            value = binary.getRightOperand();
            reads = 2;
        } else if (statement.getExpression() instanceof CompoundAssignmentTree compound && COMPOUND.containsKey(compound.getKind())) {
            target = compound.getVariable();
            operator = COMPOUND.get(compound.getKind());
            value = compound.getExpression();
            reads = 1;
        } else {
            return null;
        }
        if (counter == null || counter.isEmpty() || !(target instanceof ArrayAccessTree element)
                || !(element.getIndex() instanceof IdentifierTree used) || !used.getName().contentEquals(name)
                || !repeatable(element.getExpression()) || mentions(element.getExpression(), counter) != 0
                || mentions(element.getExpression(), name) != 0 || mentions(block, name) != reads) {
            return null;
        }
        return parsed.text(element.getExpression()) + "[" + parsed.text(index.getInitializer()) + "] " + operator + "= "
                + parsed.text(value) + ";";
    }

    /** How often the tree names the local. */
    private static int mentions(Tree tree, String name) {
        int[] count = {0};
        new TreeScanner<Void, Void>() {
            @Override public Void visitIdentifier(IdentifierTree node, Void unused) {
                if (node.getName().contentEquals(name)) {
                    count[0]++;
                }
                return null;
            }
        }.scan(tree, null);
        return count[0];
    }
}
