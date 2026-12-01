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
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import javax.lang.model.element.Modifier;
import javax.lang.model.type.TypeKind;

/**
 * Spellings that differ in the order javac evaluates things in, or in what it keeps in a local:
 * a decompiler's own temporaries, parentheses it took for needless, casts it took for idle and
 * constants it declared final. Like {@link SourceForms}, every method rewrites only at the given
 * ranges and returns null when it has nothing to change.
 */
final class OrderForms {
    private OrderForms() {
    }

    /** The name a decompiler gives a value it found on the stack with no local of the original behind it. */
    private static final Pattern TEMPORARY = Pattern.compile("var1\\d{4}");

    private static final Set<Tree.Kind> STEPS = Set.of(Tree.Kind.POSTFIX_INCREMENT, Tree.Kind.POSTFIX_DECREMENT,
            Tree.Kind.PREFIX_INCREMENT, Tree.Kind.PREFIX_DECREMENT);

    /** One temporary set by a statement and read by the next one or the one after. */
    private static final class Inlined {
        String name;
        StatementTree set;
        /** The block that declares the temporary, when this is the statement that does. */
        BlockTree declaring;
        final List<Object[]> edits = new ArrayList<>();
    }

    /** The expression a simple statement evaluates, null for a statement with parts of its own. */
    private static ExpressionTree evaluated(StatementTree statement) {
        return statement instanceof ExpressionStatementTree expression ? expression.getExpression()
                : statement instanceof VariableTree variable ? variable.getInitializer()
                : statement instanceof ReturnTree returned ? returned.getExpression() : null;
    }

    /** The identifiers that name the local, in the order they stand in; null when a part that may not run names it. */
    private static List<IdentifierTree> reads(Tree body, String name) {
        List<IdentifierTree> reads = new ArrayList<>();
        boolean[] unsafe = {false};
        new TreeScanner<Void, Boolean>() {
            @Override public Void visitIdentifier(IdentifierTree node, Boolean always) {
                if (node.getName().contentEquals(name)) {
                    reads.add(node);
                    unsafe[0] |= !always;
                }
                return null;
            }

            @Override public Void visitBinary(BinaryTree node, Boolean always) {
                scan(node.getLeftOperand(), always);
                boolean choice = node.getKind() == Tree.Kind.CONDITIONAL_AND || node.getKind() == Tree.Kind.CONDITIONAL_OR;
                return scan(node.getRightOperand(), always && !choice);
            }

            @Override public Void visitConditionalExpression(ConditionalExpressionTree node, Boolean always) {
                scan(node.getCondition(), always);
                scan(node.getTrueExpression(), false);
                return scan(node.getFalseExpression(), false);
            }

            @Override public Void visitLambdaExpression(LambdaExpressionTree node, Boolean always) {
                return super.visitLambdaExpression(node, false);
            }

            @Override public Void visitClass(ClassTree node, Boolean always) {
                return super.visitClass(node, false);
            }
        }.scan(body, true);
        return unsafe[0] ? null : reads;
    }

    /** What stands directly around the node inside the tree, null when the node is the tree. */
    private static Tree parent(Tree root, Tree wanted) {
        Tree[] found = {null};
        new TreeScanner<Void, Tree>() {
            @Override public Void scan(Tree node, Tree above) {
                if (node == wanted) {
                    found[0] = above;
                    return null;
                }
                return node == null || found[0] != null ? null : node.accept(this, node);
            }
        }.scan(root, (Tree) null);
        return found[0];
    }

    private static int precedence(Tree.Kind kind) {
        return switch (kind) {
            case MULTIPLY, DIVIDE, REMAINDER -> 12;
            case PLUS, MINUS -> 11;
            case LEFT_SHIFT, RIGHT_SHIFT, UNSIGNED_RIGHT_SHIFT -> 10;
            case LESS_THAN, GREATER_THAN, LESS_THAN_EQUAL, GREATER_THAN_EQUAL, INSTANCE_OF -> 9;
            case EQUAL_TO, NOT_EQUAL_TO -> 8;
            case AND -> 7;
            case XOR -> 6;
            case OR -> 5;
            case CONDITIONAL_AND -> 4;
            case CONDITIONAL_OR -> 3;
            default -> 0;
        };
    }

    /** The value's text as it can stand where the read stands, in parentheses where it would be read apart otherwise. */
    private static String placed(SourceForms.Parsed parsed, ExpressionTree value, Tree body, IdentifierTree read) {
        String text = parsed.text(value);
        Tree around = parent(body, read);
        boolean whole = around == null || around instanceof MethodInvocationTree call && call.getMethodSelect() != read
                || around instanceof ArrayAccessTree element && element.getIndex() == read
                || around instanceof AssignmentTree assignment && assignment.getExpression() == read
                || around instanceof ParenthesizedTree;
        boolean single = value instanceof LiteralTree || value instanceof IdentifierTree || value instanceof MemberSelectTree
                || value instanceof ArrayAccessTree || value instanceof MethodInvocationTree || value instanceof ParenthesizedTree
                || value instanceof UnaryTree && around instanceof BinaryTree;
        boolean leading = value instanceof BinaryTree inner && around instanceof BinaryTree outer && outer.getLeftOperand() == read
                && precedence(inner.getKind()) > 0 && precedence(inner.getKind()) >= precedence(outer.getKind());
        return whole || single || leading ? text : "(" + text + ")";
    }

    /** The temporary's use at these statements written in place, or null when they are not that. */
    private static Inlined inlined(SourceForms.Parsed parsed, List<? extends StatementTree> statements, int at) {
        StatementTree set = statements.get(at);
        String name;
        ExpressionTree value;
        if (set instanceof VariableTree variable && variable.getInitializer() != null) {
            name = variable.getName().toString();
            value = variable.getInitializer();
        } else if (set instanceof ExpressionStatementTree statement && statement.getExpression() instanceof AssignmentTree assignment
                && assignment.getVariable() instanceof IdentifierTree target) {
            name = target.getName().toString();
            value = assignment.getExpression();
        } else {
            return null;
        }
        if (!TEMPORARY.matcher(name).matches() || at + 1 >= statements.size() || reads(value, name) == null || !reads(value, name).isEmpty()) {
            return null;
        }
        Inlined found = new Inlined();
        found.name = name;
        found.set = set;
        StatementTree next = statements.get(at + 1);
        ExpressionTree body = evaluated(next);
        List<IdentifierTree> uses = body == null ? null : reads(body, name);
        if (uses != null && uses.size() == 1) {
            // The value is made where it is used: nothing may stand in front of it that it depends on.
            found.edits.add(new Object[] {parsed.start(set), parsed.start(next), ""});
            found.edits.add(new Object[] {parsed.start(uses.get(0)), parsed.end(uses.get(0)), placed(parsed, value, body, uses.get(0))});
            return found;
        }
        if (uses == null || !uses.isEmpty() || at + 2 >= statements.size() || !(next instanceof ExpressionStatementTree between)) {
            return null;
        }
        // "t = a; n += 2; f(t - n)": the statement in between is part of the last one as well.
        ExpressionTree step = between.getExpression();
        String counter = step instanceof UnaryTree unary && STEPS.contains(unary.getKind()) && unary.getExpression() instanceof IdentifierTree counted
                ? counted.getName().toString()
                : step instanceof CompoundAssignmentTree compound && compound.getVariable() instanceof IdentifierTree counted
                        ? counted.getName().toString() : null;
        StatementTree last = statements.get(at + 2);
        body = evaluated(last);
        uses = body == null || counter == null || counter.equals(name) ? null : reads(body, name);
        List<IdentifierTree> counts = uses == null ? null : reads(body, counter);
        if (uses == null || uses.size() != 1 || counts == null) {
            return null;
        }
        boolean up = step.getKind() == Tree.Kind.POSTFIX_INCREMENT || step.getKind() == Tree.Kind.PREFIX_INCREMENT;
        String stepped = step instanceof UnaryTree ? (up ? "++" : "--") + counter : "(" + parsed.text(step) + ")";
        if (counts.isEmpty() && step instanceof UnaryTree && value instanceof IdentifierTree old && old.getName().contentEquals(counter)) {
            found.edits.add(new Object[] {parsed.start(uses.get(0)), parsed.end(uses.get(0)), counter + (up ? "++" : "--")});
        } else if (counts.size() == 1 && parsed.start(counts.get(0)) > parsed.start(uses.get(0)) && reads(value, counter) != null
                && reads(value, counter).isEmpty()) {
            found.edits.add(new Object[] {parsed.start(uses.get(0)), parsed.end(uses.get(0)), placed(parsed, value, body, uses.get(0))});
            found.edits.add(new Object[] {parsed.start(counts.get(0)), parsed.end(counts.get(0)), stepped});
        } else {
            return null;
        }
        found.edits.add(new Object[] {parsed.start(set), parsed.start(last), ""});
        return found;
    }

    private static int mentions(Tree tree, String name) {
        int[] count = {0};
        new TreeScanner<Void, Void>() {
            @Override public Void visitIdentifier(IdentifierTree node, Void unused) {
                count[0] += node.getName().contentEquals(name) ? 1 : 0;
                return null;
            }
        }.scan(tree, null);
        return count[0];
    }

    /**
     * {@code float t = a + b; n += 56; f(t - n);} as {@code f(a + b - (n += 56));}, and
     * {@code int t = n++; a[i + t] += x;} as {@code a[i + n++] += x;}, for a temporary the
     * decompiler made itself: the original had the value on the stack while it went on, and a
     * local of its own changes the order of the instructions. A temporary that is declared at such
     * a place goes at all its places or at none, since nothing declares it afterwards.
     */
    static String inlineTemporaries(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges.isEmpty() || !text.contains("var1")) {
            return null;
        }
        List<Inlined> all = new ArrayList<>();
        new TreeScanner<Void, Void>() {
            @Override public Void visitBlock(BlockTree node, Void unused) {
                List<? extends StatementTree> statements = node.getStatements();
                for (int i = 0; i < statements.size(); i++) {
                    Inlined found = inlined(parsed, statements, i);
                    if (found != null) {
                        found.declaring = found.set instanceof VariableTree ? node : null;
                        all.add(found);
                    }
                }
                return super.visitBlock(node, unused);
            }
        }.scan(parsed.unit, null);
        for (Inlined first : all) {
            if (first.declaring == null) {
                boolean owned = false;
                for (Inlined other : all) {
                    owned |= other.declaring != null && other.name.equals(first.name)
                            && parsed.start(other.declaring) <= parsed.start(first.set) && parsed.end(other.declaring) >= parsed.end(first.set);
                }
                if (!owned && parsed.within(first.set, ranges)) {
                    parsed.edits.addAll(first.edits);
                }
                continue;
            }
            List<Inlined> group = new ArrayList<>();
            boolean wanted = false;
            int named = 0;
            for (Inlined other : all) {
                if (other.name.equals(first.name) && parsed.start(first.declaring) <= parsed.start(other.set)
                        && parsed.end(first.declaring) >= parsed.end(other.set)) {
                    group.add(other);
                    wanted |= parsed.within(other.set, ranges);
                    named += other.set instanceof VariableTree ? 1 : 2;
                }
            }
            if (wanted && named == mentions(first.declaring, first.name)) {
                for (Inlined member : group) {
                    parsed.edits.addAll(member.edits);
                }
            }
        }
        return parsed.result();
    }

    private static final Set<Tree.Kind> REGROUPED = Set.of(Tree.Kind.MULTIPLY, Tree.Kind.PLUS, Tree.Kind.AND, Tree.Kind.OR, Tree.Kind.XOR);

    /**
     * {@code a * 16 * b * 16} as {@code a * 16 * (b * 16)}: a run of one operator with some of
     * its later operands in parentheses. A decompiler leaves out parentheses that do not change the
     * value, and javac then evaluates from the left where the original evaluated the group first.
     * Each call makes one group; {@code choice} counts through the groups the runs at the ranges
     * allow, the ones that reach to the end of a run first. A run that joins texts is left alone.
     */
    static String regroup(String text, List<int[]> ranges, int choice) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges.isEmpty()) {
            return null;
        }
        List<int[]> groups = new ArrayList<>();
        new TreeScanner<Void, Tree.Kind>() {
            @Override public Void visitBinary(BinaryTree node, Tree.Kind above) {
                Tree.Kind kind = node.getKind();
                if (kind != above && REGROUPED.contains(kind) && parsed.within(node, ranges)) {
                    List<ExpressionTree> operands = new ArrayList<>();
                    ExpressionTree left = node;
                    boolean joined = false;
                    while (left instanceof BinaryTree binary && binary.getKind() == kind) {
                        operands.add(0, binary.getRightOperand());
                        left = binary.getLeftOperand();
                    }
                    operands.add(0, left);
                    for (ExpressionTree operand : operands) {
                        joined |= operand instanceof LiteralTree literal && literal.getValue() instanceof String;
                    }
                    for (int from = operands.size() - 2; from >= 1 && !joined; from--) {
                        groups.add(new int[] {parsed.start(operands.get(from)), parsed.end(operands.get(operands.size() - 1))});
                    }
                    for (int from = 1; from < operands.size() - 2 && !joined; from++) {
                        for (int to = from + 1; to < operands.size() - 1; to++) {
                            groups.add(new int[] {parsed.start(operands.get(from)), parsed.end(operands.get(to))});
                        }
                    }
                }
                scan(node.getLeftOperand(), kind);
                return scan(node.getRightOperand(), null);
            }

            @Override public Void scan(Tree node, Tree.Kind above) {
                return node == null ? null : node.accept(this, node instanceof BinaryTree ? above : null);
            }
        }.scan(parsed.unit, null);
        if (choice >= groups.size()) {
            return null;
        }
        int[] group = groups.get(choice);
        parsed.edits.add(new Object[] {group[0], group[1], "(" + text.substring(group[0], group[1]) + ")"});
        return parsed.result();
    }

    /**
     * {@code (int)((int)x)} as {@code (int)((double)((int)x))}: a cast to int of what is cast to
     * int already does nothing, so the original had a wider type in between that loses nothing of
     * an int, and a decompiler drops a conversion there and back that cannot change the value.
     *
     * @param wider the type in between, {@code double} or {@code long}
     */
    static String lostWidening(String text, List<int[]> ranges, String wider) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges.isEmpty()) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitTypeCast(TypeCastTree node, Void unused) {
                if (isInt(node.getType()) && SourceForms.bare(node.getExpression()) instanceof TypeCastTree inner && isInt(inner.getType())
                        && parsed.within(node, ranges)) {
                    parsed.edits.add(new Object[] {parsed.start(inner), parsed.end(inner), "(" + wider + ")(" + parsed.text(inner) + ")"});
                }
                return super.visitTypeCast(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    private static boolean isInt(Tree type) {
        return type instanceof PrimitiveTypeTree primitive && primitive.getPrimitiveTypeKind() == TypeKind.INT;
    }

    /**
     * {@code final byte width = 56;} as {@code int width = 56;} for a local. A final local that
     * starts with a constant is a constant itself for javac, which writes its value wherever it is
     * named; a decompiler declares a local final because a class inside the method reads it, and
     * the original, where the class got the local's value handed in, cannot have had it final. The
     * narrow type is the decompiler's guess from the constant.
     */
    static String capturedConstants(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges.isEmpty() || !text.contains("final ")) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitBlock(BlockTree node, Void unused) {
                for (StatementTree statement : node.getStatements()) {
                    if (statement instanceof VariableTree variable && variable.getModifiers().getFlags().equals(Set.of(Modifier.FINAL))
                            && variable.getModifiers().getAnnotations().isEmpty() && constant(variable.getInitializer())
                            && parsed.within(statement, ranges)) {
                        boolean narrow = variable.getType() instanceof PrimitiveTypeTree type
                                && (type.getPrimitiveTypeKind() == TypeKind.BYTE || type.getPrimitiveTypeKind() == TypeKind.SHORT);
                        parsed.edits.add(new Object[] {parsed.start(statement), parsed.end(variable.getType()),
                                narrow ? "int" : parsed.text(variable.getType())});
                    }
                }
                return super.visitBlock(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /**
     * {@code return 3;} as {@code return this.limit;} where the class has {@code final int limit = 3;}:
     * javac writes the value of such a field in place of the field, and where the field was named
     * through {@code this} it checks the object first, which a decompiler leaves out. A whole number
     * read from a field of another number type gets a cast, which javac folds as well.
     *
     * @param choice 0 for every such value at the ranges, 1 for the first one in each range, 2 for
     *               the first one of all, 3 for the last one of all
     */
    static String constantFields(String text, List<int[]> ranges, int choice) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges.isEmpty() || !text.contains("final ")) {
            return null;
        }
        List<Object[]> found = new ArrayList<>();
        new TreeScanner<Void, java.util.Map<Object, String>>() {
            @Override public Void visitClass(ClassTree node, java.util.Map<Object, String> outer) {
                java.util.Map<Object, String> fields = new java.util.HashMap<>();
                for (Tree member : node.getMembers()) {
                    if (member instanceof VariableTree field && field.getModifiers().getFlags().contains(Modifier.FINAL)
                            && !field.getModifiers().getFlags().contains(Modifier.STATIC)
                            && field.getInitializer() instanceof LiteralTree literal && literal.getValue() != null) {
                        fields.putIfAbsent(literal.getValue(), field.getName().toString());
                    }
                }
                for (Tree member : node.getMembers()) {
                    boolean code = member instanceof com.sun.source.tree.MethodTree method
                            && !method.getModifiers().getFlags().contains(Modifier.STATIC) || member instanceof BlockTree block && !block.isStatic();
                    scan(member, code && !fields.isEmpty() ? fields : member instanceof ClassTree ? outer : null);
                }
                return null;
            }

            @Override public Void visitCase(com.sun.source.tree.CaseTree node, java.util.Map<Object, String> fields) {
                // A label has to stay a constant by the language's own rules.
                scan(node.getStatements(), fields);
                return scan(node.getBody(), fields);
            }

            @Override public Void visitLiteral(LiteralTree node, java.util.Map<Object, String> fields) {
                Object value = node.getValue();
                if (fields == null || value == null || !parsed.within(node, ranges)) {
                    return null;
                }
                String same = fields.get(value);
                if (same != null) {
                    found.add(new Object[] {parsed.start(node), parsed.end(node), "this." + same});
                } else if (value instanceof Integer whole) {
                    for (java.util.Map.Entry<Object, String> field : fields.entrySet()) {
                        if (field.getKey() instanceof Number number && !(number instanceof Integer) && number.doubleValue() == whole) {
                            found.add(new Object[] {parsed.start(node), parsed.end(node), "(int)this." + field.getValue()});
                            break;
                        }
                    }
                }
                return null;
            }
        }.scan(parsed.unit, null);
        found.sort((a, b) -> Integer.compare((Integer) a[0], (Integer) b[0]));
        Set<int[]> taken = new java.util.HashSet<>();
        for (int i = 0; i < found.size(); i++) {
            Object[] edit = found.get(i);
            int[] line = null;
            for (int[] range : ranges) {
                line = line == null && (Integer) edit[0] <= range[1] && (Integer) edit[1] >= range[0] ? range : line;
            }
            if (choice == 0 || choice == 1 && taken.add(line) || choice == 2 && i == 0 || choice == 3 && i == found.size() - 1) {
                parsed.edits.add(edit);
            }
        }
        return parsed.result();
    }

    /**
     * {@code b = a = 0;} as {@code a = 0; b = 0;}: the other way round from {@link SourceForms#chain},
     * for the one statement where the original set each target by itself.
     */
    static String unchain(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges.isEmpty()) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitBlock(BlockTree node, Void unused) {
                for (StatementTree statement : node.getStatements()) {
                    if (!(statement instanceof ExpressionStatementTree expression) || !parsed.within(statement, ranges)) {
                        continue;
                    }
                    List<ExpressionTree> targets = new ArrayList<>();
                    ExpressionTree value = expression.getExpression();
                    while (value instanceof AssignmentTree assignment) {
                        targets.add(0, assignment.getVariable());
                        value = assignment.getExpression();
                    }
                    boolean plain = value instanceof LiteralTree || value instanceof IdentifierTree;
                    for (ExpressionTree target : targets) {
                        plain &= target instanceof IdentifierTree;
                    }
                    if (targets.size() > 1 && plain) {
                        StringBuilder apart = new StringBuilder();
                        for (ExpressionTree target : targets) {
                            apart.append(apart.length() == 0 ? "" : "\n" + SourceForms.indent(text, parsed.start(statement)))
                                    .append(parsed.text(target)).append(" = ").append(parsed.text(value)).append(';');
                        }
                        parsed.edits.add(new Object[] {parsed.start(statement), parsed.end(statement), apart.toString()});
                    }
                }
                return super.visitBlock(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /** A name with its owners in front, {@code Kind.WRAPPED}: a constant or a static field. */
    private static boolean qualified(ExpressionTree tree) {
        while (tree instanceof MemberSelectTree select) {
            tree = select.getExpression();
            if (tree instanceof IdentifierTree owner) {
                return !owner.getName().contentEquals("this") && !owner.getName().contentEquals("super");
            }
        }
        return false;
    }

    /**
     * {@code a = Kind.WRAPPED; o.kind = Kind.WRAPPED;} as {@code o.kind = a = Kind.WRAPPED;}: what
     * {@link SourceForms#chain} does for a literal or a variable, for a static field that the
     * original read once and a decompiler reads for each target.
     */
    static String chainNamed(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges.isEmpty()) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitBlock(BlockTree node, Void unused) {
                List<? extends StatementTree> statements = node.getStatements();
                for (int i = 0; i + 1 < statements.size(); i++) {
                    if (statements.get(i) instanceof ExpressionStatementTree first && first.getExpression() instanceof AssignmentTree inner
                            && statements.get(i + 1) instanceof ExpressionStatementTree second
                            && second.getExpression() instanceof AssignmentTree outer && qualified(inner.getExpression())
                            && parsed.text(inner.getExpression()).equals(parsed.text(outer.getExpression()))
                            && (parsed.within(first, ranges) || parsed.within(second, ranges))) {
                        parsed.edits.add(new Object[] {parsed.start(first), parsed.end(second), parsed.text(outer.getVariable()) + " = "
                                + parsed.text(inner.getVariable()) + " = " + parsed.text(inner.getExpression()) + ";"});
                        i++;
                    }
                }
                return super.visitBlock(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /**
     * {@code list.size() / 9.0} as""" {@code (float)list.size() / 9.0}, and {@code sum /= list.size()}
     * as {@code sum /= (float)list.size()}: a whole number that the original made a float before
     * the calculation made it a double. A decompiler leaves the cast out as one that the wider
     * type beside it makes anyway.
     */
    static String floatFirst(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges.isEmpty()) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            private void cast(ExpressionTree operand) {
                boolean single = operand instanceof IdentifierTree || operand instanceof MemberSelectTree || operand instanceof ArrayAccessTree
                        || operand instanceof MethodInvocationTree || operand instanceof ParenthesizedTree;
                if (!(operand instanceof LiteralTree) && !(operand instanceof TypeCastTree) && parsed.within(operand, ranges)) {
                    parsed.edits.add(new Object[] {parsed.start(operand), parsed.end(operand),
                            single ? "(float)" + parsed.text(operand) : "(float)(" + parsed.text(operand) + ")"});
                }
            }

            @Override public Void visitBinary(BinaryTree node, Void unused) {
                if (SourceForms.OPERATORS.containsKey(node.getKind())) {
                    if (node.getRightOperand().getKind() == Tree.Kind.DOUBLE_LITERAL) {
                        cast(node.getLeftOperand());
                    } else if (node.getLeftOperand().getKind() == Tree.Kind.DOUBLE_LITERAL) {
                        cast(node.getRightOperand());
                    }
                }
                return super.visitBinary(node, unused);
            }

            @Override public Void visitCompoundAssignment(CompoundAssignmentTree node, Void unused) {
                cast(node.getExpression());
                return super.visitCompoundAssignment(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /**
     * {@code Class<? extends A>[] all = new Class[]{..};} as {@code .. = (Class<? extends A>[])new Class[]{..};}:
     * an array of a generic type cannot be made, so the original made the raw one and cast it, and
     * javac 8 checks such a cast although it can never fail. A decompiler drops it.
     */
    static String castNewArrays(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges.isEmpty()) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitVariable(VariableTree node, Void unused) {
                if (node.getType() instanceof com.sun.source.tree.ArrayTypeTree array
                        && array.getType() instanceof com.sun.source.tree.ParameterizedTypeTree
                        && node.getInitializer() instanceof com.sun.source.tree.NewArrayTree made && parsed.within(node, ranges)) {
                    parsed.edits.add(new Object[] {parsed.start(made), parsed.start(made), "(" + parsed.text(node.getType()) + ")"});
                }
                return super.visitVariable(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    private static final Pattern ITERABLE = Pattern.compile("\\((?:java\\.lang\\.)?Iterable(?=[<)])");

    /**
     * {@code for (T x : (Iterable<T>)(Iterable)items)} with the cast to the given collection type:
     * the cast that mending puts on what a loop goes through names the least it needs, and the
     * original, which cast to what the items were, asks that type for the iterator.
     */
    static String iteratedAs(String text, List<int[]> ranges, String collection) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges.isEmpty() || !text.contains("Iterable")) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitEnhancedForLoop(com.sun.source.tree.EnhancedForLoopTree node, Void unused) {
                ExpressionTree items = node.getExpression();
                if (SourceForms.bare(items) instanceof TypeCastTree && parsed.within(items, ranges)) {
                    parsed.edits.add(new Object[] {parsed.start(items), parsed.end(items),
                            ITERABLE.matcher(parsed.text(items)).replaceAll("(" + collection)});
                }
                return super.visitEnhancedForLoop(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /**
     * {@code try { play(); return true; } catch (E e) { return false; }} as
     * {@code try { play(); } catch (E e) { return false; } return true;}, where every handler
     * leaves the method and what is returned cannot fail. A decompiler draws the return into the
     * block; javac then returns from inside it where the original jumped behind the handlers.
     */
    static String returnAfterTry(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges.isEmpty()) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitTry(com.sun.source.tree.TryTree node, Void unused) {
                List<? extends StatementTree> statements = node.getBlock().getStatements();
                boolean leaving = node.getFinallyBlock() == null && node.getResources().isEmpty() && statements.size() > 1
                        && !node.getCatches().isEmpty();
                for (com.sun.source.tree.CatchTree handler : node.getCatches()) {
                    List<? extends StatementTree> handled = handler.getBlock().getStatements();
                    leaving &= !handled.isEmpty() && (handled.get(handled.size() - 1) instanceof ReturnTree
                            || handled.get(handled.size() - 1) instanceof com.sun.source.tree.ThrowTree);
                }
                if (leaving && statements.get(statements.size() - 1) instanceof ReturnTree returned
                        && (returned.getExpression() instanceof LiteralTree || returned.getExpression() instanceof IdentifierTree)
                        && parsed.within(returned, ranges)) {
                    parsed.edits.add(new Object[] {parsed.end(statements.get(statements.size() - 2)), parsed.end(returned), ""});
                    parsed.edits.add(new Object[] {parsed.end(node), parsed.end(node),
                            "\n" + SourceForms.indent(text, parsed.start(node)) + parsed.text(returned)});
                    return null;
                }
                return super.visitTry(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /**
     * {@code case A: x = 1; case B: default: break;} as {@code case A: x = 1; break; case B: default: break;}:
     * a case that runs on into one that only leaves the switch. javac writes a jump for each
     * {@code break}; a decompiler leaves out the one that goes where the code gets anyway.
     */
    static String explicitBreaks(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges.isEmpty()) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitSwitch(com.sun.source.tree.SwitchTree node, Void unused) {
                List<? extends com.sun.source.tree.CaseTree> cases = node.getCases();
                for (int i = 0; i + 1 < cases.size(); i++) {
                    List<? extends StatementTree> statements = cases.get(i).getStatements();
                    if (statements == null || statements.isEmpty()
                            || !(statements.get(statements.size() - 1) instanceof ExpressionStatementTree last) || !parsed.within(last, ranges)) {
                        continue;
                    }
                    int next = i + 1;
                    while (next + 1 < cases.size() && cases.get(next).getStatements() != null && cases.get(next).getStatements().isEmpty()) {
                        next++;
                    }
                    List<? extends StatementTree> after = cases.get(next).getStatements();
                    if (after != null && after.size() == 1 && after.get(0) instanceof com.sun.source.tree.BreakTree left && left.getLabel() == null) {
                        parsed.edits.add(new Object[] {parsed.end(last), parsed.end(last),
                                "\n" + SourceForms.indent(text, parsed.start(last)) + "break;"});
                    }
                }
                return super.visitSwitch(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /**
     * {@code case B: default: break;} as {@code case B: break;}: a switch without a default goes
     * past its cases for any other value, where one with a default goes through the jump of the
     * case that the decompiler put the default beside because both only leave the switch.
     */
    static String unsharedDefaults(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges.isEmpty()) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitSwitch(com.sun.source.tree.SwitchTree node, Void unused) {
                List<? extends com.sun.source.tree.CaseTree> cases = node.getCases();
                for (int i = 1; i < cases.size(); i++) {
                    com.sun.source.tree.CaseTree last = cases.get(i);
                    List<? extends StatementTree> before = cases.get(i - 1).getStatements();
                    List<? extends StatementTree> statements = last.getStatements();
                    if (last.getExpressions().isEmpty() && before != null && before.isEmpty() && statements != null && statements.size() == 1
                            && statements.get(0) instanceof com.sun.source.tree.BreakTree left && left.getLabel() == null
                            && parsed.within(node, ranges) && text.startsWith("default:", parsed.start(last))) {
                        parsed.edits.add(new Object[] {parsed.end(cases.get(i - 1)), parsed.start(left), "\n" + SourceForms.indent(text, parsed.start(left))});
                    }
                }
                return super.visitSwitch(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /**
     * {@link SourceForms#chain} for the statements of a {@code case}, which stand in no block:
     * {@code case A: a = v; b = v;} as {@code case A: b = a = v;}.
     */
    static String chainCases(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges.isEmpty()) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitCase(com.sun.source.tree.CaseTree node, Void unused) {
                List<AssignmentTree> run = new ArrayList<>();
                List<StatementTree> statements = new ArrayList<>(node.getStatements() == null ? List.of() : node.getStatements());
                statements.add(null);
                for (StatementTree statement : statements) {
                    AssignmentTree next = statement instanceof ExpressionStatementTree expression
                            && expression.getExpression() instanceof AssignmentTree assignment
                            && (assignment.getExpression() instanceof LiteralTree || assignment.getExpression() instanceof IdentifierTree)
                            && (ranges instanceof SourceForms.Touching || parsed.within(statement, ranges)) ? assignment : null;
                    if (next != null && (run.isEmpty() || parsed.text(run.get(0).getExpression()).equals(parsed.text(next.getExpression())))) {
                        run.add(next);
                        continue;
                    }
                    if (run.size() > 1 && (!(ranges instanceof SourceForms.Touching) || run.stream().anyMatch(one -> parsed.within(one, ranges)))) {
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
                return super.visitCase(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    private static boolean constant(ExpressionTree tree) {
        return tree instanceof LiteralTree literal && literal.getValue() != null
                || tree instanceof UnaryTree unary && unary.getKind() == Tree.Kind.UNARY_MINUS && unary.getExpression() instanceof LiteralTree;
    }
}
