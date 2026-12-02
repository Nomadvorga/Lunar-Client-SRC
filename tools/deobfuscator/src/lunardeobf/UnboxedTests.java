package lunardeobf;

import com.sun.source.tree.BinaryTree;
import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.LiteralTree;
import com.sun.source.tree.MemberSelectTree;
import com.sun.source.tree.MethodInvocationTree;
import com.sun.source.tree.ParenthesizedTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.TypeCastTree;
import com.sun.source.util.TreeScanner;
import java.util.List;

/**
 * Comparisons of two boxes by their values. Like {@link SourceForms}, every method rewrites only
 * at the given ranges and returns null when it has nothing to change.
 */
final class UnboxedTests {
    private UnboxedTests() {
    }

    /**
     * {@code a == b} between two boxes as {@code (int)a == (int)b}: the original took the number
     * out of both ({@code a.intValue() == b.intValue()}), which a decompiler prints as the
     * comparison of the two objects.
     *
     * @param primitive the type both are compared as
     */
    static String compared(String text, List<int[]> ranges, String primitive) {
        SourceForms.Parsed parsed = ranges == null || ranges.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitBinary(BinaryTree node, Void unused) {
                if ((node.getKind() == Tree.Kind.EQUAL_TO || node.getKind() == Tree.Kind.NOT_EQUAL_TO) && parsed.within(node, ranges)
                        && boxed(node.getLeftOperand()) && boxed(node.getRightOperand())) {
                    unbox(node.getLeftOperand());
                    unbox(node.getRightOperand());
                }
                return super.visitBinary(node, unused);
            }

            private boolean boxed(ExpressionTree value) {
                return !(value instanceof LiteralTree) && !(value instanceof BinaryTree)
                        && !(value instanceof TypeCastTree cast && cast.getType() instanceof com.sun.source.tree.PrimitiveTypeTree);
            }

            private void unbox(ExpressionTree value) {
                boolean plain = value instanceof IdentifierTree || value instanceof MemberSelectTree || value instanceof MethodInvocationTree
                        || value instanceof ParenthesizedTree || value instanceof TypeCastTree;
                parsed.edits.add(new Object[] {parsed.start(value), parsed.end(value),
                        "(" + primitive + ")" + (plain ? parsed.text(value) : "(" + parsed.text(value) + ")")});
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }
}
