package lunardeobf;

import com.sun.source.tree.BinaryTree;
import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.ParenthesizedTree;
import com.sun.source.tree.Tree;
import com.sun.source.util.TreeScanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * The other way round from {@link OrderForms#regroup}: {@code a | (b | 1 | c)} as
 * {@code a | (b | 1) | c} or {@code a | b | 1 | c}. A decompiler that finds the last operands of a
 * run computed apart from the first puts all of them into one group, where the original had a
 * group in the middle of the run.
 */
final class GroupForms {
    private static final Set<Tree.Kind> GROUPED = Set.of(Tree.Kind.MULTIPLY, Tree.Kind.PLUS, Tree.Kind.AND, Tree.Kind.OR, Tree.Kind.XOR);

    private GroupForms() {
    }

    /**
     * @param choice 0 for no group at all, then the groups that end before the last operand, the longest first
     */
    static String ungroup(String text, List<int[]> ranges, int choice) {
        SourceForms.Parsed parsed = ranges == null || ranges.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        // {start, end, replacement}.
        List<Object[]> choices = new ArrayList<>();
        new TreeScanner<Void, Void>() {
            @Override public Void visitBinary(BinaryTree node, Void unused) {
                if (GROUPED.contains(node.getKind()) && node.getRightOperand() instanceof ParenthesizedTree group
                        && group.getExpression() instanceof BinaryTree inner && inner.getKind() == node.getKind()
                        && parsed.within(node, ranges)) {
                    List<ExpressionTree> operands = new ArrayList<>();
                    ExpressionTree left = inner;
                    while (left instanceof BinaryTree binary && binary.getKind() == node.getKind()) {
                        operands.add(0, binary.getRightOperand());
                        left = binary.getLeftOperand();
                    }
                    operands.add(0, left);
                    choices.add(new Object[] {parsed.start(group), parsed.end(group), parsed.text(inner)});
                    for (int last = operands.size() - 2; last >= 1; last--) {
                        int end = parsed.end(operands.get(last));
                        choices.add(new Object[] {parsed.start(group), parsed.end(group),
                                "(" + text.substring(parsed.start(inner), end) + ")" + text.substring(end, parsed.end(inner))});
                    }
                }
                return super.visitBinary(node, unused);
            }
        }.scan(parsed.unit, null);
        if (choice >= choices.size()) {
            return null;
        }
        parsed.edits.add(choices.get(choice));
        return parsed.result();
    }
}
