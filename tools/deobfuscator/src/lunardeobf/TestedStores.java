package lunardeobf;

import com.sun.source.tree.AssignmentTree;
import com.sun.source.tree.BinaryTree;
import com.sun.source.tree.BlockTree;
import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.IfTree;
import com.sun.source.tree.MemberSelectTree;
import com.sun.source.tree.MethodInvocationTree;
import com.sun.source.tree.MethodTree;
import com.sun.source.tree.ParenthesizedTree;
import com.sun.source.tree.StatementTree;
import com.sun.source.tree.UnaryTree;
import com.sun.source.tree.VariableTree;
import com.sun.source.util.TreeScanner;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Stores that a decompiler drew into the expression behind them although the original made them
 * in a statement of their own, at the place where the compiled code leaves the original's. Like
 * {@link SourceForms}, the methods return null when they have nothing to change.
 */
final class TestedStores {
    private TestedStores() {
    }

    /** What a condition computes first: down the left side of its operators and the receivers of its calls. */
    private static ExpressionTree first(ExpressionTree tree) {
        while (true) {
            if (tree instanceof ParenthesizedTree inner && !(inner.getExpression() instanceof AssignmentTree)) {
                tree = inner.getExpression();
            } else if (tree instanceof BinaryTree both) {
                tree = both.getLeftOperand();
            } else if (tree instanceof UnaryTree one && one.getKind() == com.sun.source.tree.Tree.Kind.LOGICAL_COMPLEMENT) {
                tree = one.getExpression();
            } else if (tree instanceof MethodInvocationTree call && call.getMethodSelect() instanceof MemberSelectTree select) {
                tree = select.getExpression();
            } else {
                return tree;
            }
        }
    }

    /**
     * {@code if ((v = e) == null) ..} as {@code v = e; if (v == null) ..}: the first keeps the
     * value on the stack for the test, the second reads the local again.
     */
    static String apart(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = ranges == null || ranges.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitBlock(BlockTree node, Void unused) {
                for (StatementTree statement : node.getStatements()) {
                    if (statement instanceof IfTree tested && first(tested.getCondition()) instanceof ParenthesizedTree stored
                            && stored.getExpression() instanceof AssignmentTree assignment && assignment.getVariable() instanceof IdentifierTree local
                            && parsed.within(tested.getCondition(), ranges)) {
                        parsed.edits.add(new Object[] {parsed.start(statement), parsed.end(stored), parsed.text(assignment) + ";\n"
                                + SourceForms.indent(text, parsed.start(statement)) + text.substring(parsed.start(statement), parsed.start(stored))
                                + local.getName()});
                    }
                }
                return super.visitBlock(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /**
     * {@code if (a && (v = e) != k && c) ..} as {@code if (a) { v = e; if (v != k && c) .. }}, for a
     * test without an {@code else}: the same as {@link #apart} for a store that the test only
     * gets to when what stands in front of it holds.
     */
    static String nested(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = ranges == null || ranges.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitBlock(BlockTree node, Void unused) {
                for (StatementTree statement : node.getStatements()) {
                    if (!(statement instanceof IfTree tested) || tested.getElseStatement() != null || !parsed.within(tested.getCondition(), ranges)) {
                        continue;
                    }
                    java.util.LinkedList<ExpressionTree> operands = new java.util.LinkedList<>();
                    ExpressionTree all = SourceForms.bare(tested.getCondition());
                    while (all instanceof BinaryTree both && both.getKind() == com.sun.source.tree.Tree.Kind.CONDITIONAL_AND) {
                        operands.addFirst(both.getRightOperand());
                        all = both.getLeftOperand();
                    }
                    operands.addFirst(all);
                    for (int i = 1; i < operands.size(); i++) {
                        if (first(operands.get(i)) instanceof ParenthesizedTree stored && stored.getExpression() instanceof AssignmentTree assignment
                                && assignment.getVariable() instanceof IdentifierTree local) {
                            String indent = SourceForms.indent(text, parsed.start(statement));
                            parsed.edits.add(new Object[] {parsed.start(statement), parsed.end(statement),
                                    "if (" + text.substring(parsed.start(operands.get(0)), parsed.end(operands.get(i - 1))) + ") {\n"
                                            + indent + "   " + parsed.text(assignment) + ";\n" + indent + "   if ("
                                            + text.substring(parsed.start(operands.get(i)), parsed.start(stored)) + local.getName()
                                            + text.substring(parsed.end(stored), parsed.end(operands.getLast())) + ") "
                                            + parsed.text(tested.getThenStatement()) + "\n" + indent + "}"});
                            break;
                        }
                    }
                }
                return super.visitBlock(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /**
     * {@code while ((v = e) <= k) { .. }} as {@code while (true) { v = e; if (!(v <= k)) { break; } .. }}:
     * the same as {@link #apart} for a loop the original left from inside.
     */
    static String looped(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = ranges == null || ranges.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitWhileLoop(com.sun.source.tree.WhileLoopTree node, Void unused) {
                ExpressionTree condition = SourceForms.bare(node.getCondition());
                if (first(condition) instanceof ParenthesizedTree stored && stored.getExpression() instanceof AssignmentTree assignment
                        && assignment.getVariable() instanceof IdentifierTree local && node.getStatement() instanceof BlockTree body
                        && parsed.within(node.getCondition(), ranges)) {
                    String indent = SourceForms.indent(text, parsed.start(node));
                    parsed.edits.add(new Object[] {parsed.start(node), parsed.start(body) + 1, "while (true) {\n" + indent + "   "
                            + parsed.text(assignment) + ";\n" + indent + "   if (!(" + text.substring(parsed.start(condition), parsed.start(stored))
                            + local.getName() + text.substring(parsed.end(stored), parsed.end(condition)) + ")) {\n" + indent + "      break;\n"
                            + indent + "   }"});
                }
                return super.visitWhileLoop(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /**
     * {@code int copy = n = e;} as {@code n = e;} for a {@code copy} the method never reads: a
     * decompiler's name for the value that it took to stay on the stack.
     */
    static String uncopied(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = ranges == null || ranges.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        new TreeScanner<Void, String>() {
            @Override public Void visitMethod(MethodTree node, String body) {
                return super.visitMethod(node, node.getBody() == null ? null : parsed.text(node.getBody()));
            }

            @Override public Void visitBlock(BlockTree node, String body) {
                for (StatementTree statement : node.getStatements()) {
                    if (body != null && statement instanceof VariableTree copy && copy.getInitializer() instanceof AssignmentTree assignment
                            && assignment.getVariable() instanceof IdentifierTree && parsed.within(statement, ranges)) {
                        Matcher named = Pattern.compile("(?<![\\w$.])" + Pattern.quote(copy.getName().toString()) + "(?![\\w$])").matcher(body);
                        int uses = 0;
                        while (named.find()) {
                            uses++;
                        }
                        if (uses == 1) {
                            parsed.edits.add(new Object[] {parsed.start(statement), parsed.end(statement), parsed.text(assignment) + ";"});
                        }
                    }
                }
                return super.visitBlock(node, body);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }
}
