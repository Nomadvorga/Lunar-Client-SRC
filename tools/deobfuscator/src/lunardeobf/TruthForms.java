package lunardeobf;

import com.sun.source.tree.ArrayAccessTree;
import com.sun.source.tree.BinaryTree;
import com.sun.source.tree.ConditionalExpressionTree;
import com.sun.source.tree.DoWhileLoopTree;
import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.ForLoopTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.IfTree;
import com.sun.source.tree.MemberSelectTree;
import com.sun.source.tree.MethodInvocationTree;
import com.sun.source.tree.ParenthesizedTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.UnaryTree;
import com.sun.source.tree.WhileLoopTree;
import com.sun.source.util.TreeScanner;
import java.util.List;

/**
 * Tests of a boolean against {@code true}. Like {@link SourceForms}, every method rewrites only
 * at the given ranges and returns null when it has nothing to change.
 */
final class TruthForms {
    private TruthForms() {
    }

    /**
     * {@code if (ready)} as {@code if (ready == true)} and {@code if (!ready)} as
     * {@code if (ready != true)}: javac then compares the value with the constant where it
     * otherwise tests it for zero, and a decompiler writes both the short way.
     *
     * @param which the number of the tested value among those of the conditions in the ranges, from 0
     */
    static String explicit(String text, List<int[]> ranges, int which) {
        return explicit(text, ranges, which, false);
    }

    /**
     * {@code if (!ready)} as {@code if (false == ready)} and {@code if (ready)} as
     * {@code if (true == ready)}: with the constant in front javac compares the two even where
     * the constant is zero.
     *
     * @param which the number of the tested value among those of the conditions in the ranges, from 0
     */
    static String constantFirst(String text, List<int[]> ranges, int which) {
        return explicit(text, ranges, which, true);
    }

    private static String explicit(String text, List<int[]> ranges, int which, boolean first) {
        SourceForms.Parsed parsed = ranges == null || ranges.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        int[] seen = {0};
        new TreeScanner<Void, Void>() {
            @Override public Void visitIf(IfTree node, Void unused) {
                tested(node.getCondition(), false);
                return super.visitIf(node, unused);
            }

            @Override public Void visitWhileLoop(WhileLoopTree node, Void unused) {
                tested(node.getCondition(), false);
                return super.visitWhileLoop(node, unused);
            }

            @Override public Void visitDoWhileLoop(DoWhileLoopTree node, Void unused) {
                tested(node.getCondition(), false);
                return super.visitDoWhileLoop(node, unused);
            }

            @Override public Void visitForLoop(ForLoopTree node, Void unused) {
                tested(node.getCondition(), false);
                return super.visitForLoop(node, unused);
            }

            @Override public Void visitConditionalExpression(ConditionalExpressionTree node, Void unused) {
                tested(node.getCondition(), false);
                return super.visitConditionalExpression(node, unused);
            }

            private void tested(ExpressionTree tree, boolean inverted) {
                if (tree instanceof ParenthesizedTree wrapped) {
                    tested(wrapped.getExpression(), false);
                } else if (tree instanceof BinaryTree both
                        && (both.getKind() == Tree.Kind.CONDITIONAL_AND || both.getKind() == Tree.Kind.CONDITIONAL_OR)) {
                    tested(both.getLeftOperand(), false);
                    tested(both.getRightOperand(), false);
                } else if (tree instanceof UnaryTree not && not.getKind() == Tree.Kind.LOGICAL_COMPLEMENT && !inverted) {
                    if (not.getExpression() instanceof ParenthesizedTree) {
                        tested(not.getExpression(), false);
                    } else if (value(not.getExpression()) && parsed.within(not, ranges) && seen[0]++ == which) {
                        parsed.edits.add(new Object[] {parsed.start(not), parsed.end(not), first
                                ? "false == " + parsed.text(not.getExpression()) : parsed.text(not.getExpression()) + " != true"});
                    }
                } else if (tree != null && value(tree) && parsed.within(tree, ranges) && seen[0]++ == which) {
                    parsed.edits.add(first ? new Object[] {parsed.start(tree), parsed.start(tree), "true == "}
                            : new Object[] {parsed.end(tree), parsed.end(tree), " == true"});
                }
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    private static boolean value(ExpressionTree tree) {
        return tree instanceof IdentifierTree || tree instanceof MemberSelectTree || tree instanceof MethodInvocationTree
                || tree instanceof ArrayAccessTree;
    }
}
