package lunardeobf;

import com.sun.source.tree.BinaryTree;
import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.LiteralTree;
import com.sun.source.tree.ParenthesizedTree;
import com.sun.source.tree.PrimitiveTypeTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.TypeCastTree;
import com.sun.source.util.TreeScanner;
import java.util.List;
import javax.lang.model.type.TypeKind;

/** Constants a decompiler spells by a well-known name where the original had the number. */
final class ConstantForms {
    private ConstantForms() {
    }

    /**
     * {@code x * (float) (Math.PI / 2)} as {@code x * 1.5707963705062866}: the original multiplied by a
     * {@code double} that a {@code float} holds exactly; the decompiler shows it as the {@code float}
     * nearest to a known constant, and the calculation is then made in {@code float}.
     */
    static String widened(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges == null || ranges.isEmpty()) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitTypeCast(TypeCastTree node, Void unused) {
                Double value = node.getType() instanceof PrimitiveTypeTree type && type.getPrimitiveTypeKind() == TypeKind.FLOAT
                        && parsed.within(node, ranges) ? constant(parsed, node.getExpression()) : null;
                if (value != null && !(node.getExpression() instanceof LiteralTree) && !Float.isNaN(value.floatValue())
                        && !Float.isInfinite(value.floatValue())) {
                    parsed.edits.add(new Object[] {parsed.start(node), parsed.end(node), Double.toString((double) value.floatValue())});
                    return null;
                }
                return super.visitTypeCast(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /** The value of a product or quotient of numbers, {@code Math.PI} and {@code Math.E}; null for anything else. */
    private static Double constant(SourceForms.Parsed parsed, ExpressionTree tree) {
        if (tree instanceof ParenthesizedTree inner) {
            return constant(parsed, inner.getExpression());
        }
        if (tree instanceof LiteralTree literal) {
            return literal.getValue() instanceof Integer || literal.getValue() instanceof Double ? ((Number) literal.getValue()).doubleValue() : null;
        }
        if (tree instanceof BinaryTree binary && (binary.getKind() == Tree.Kind.MULTIPLY || binary.getKind() == Tree.Kind.DIVIDE)) {
            Double left = constant(parsed, binary.getLeftOperand());
            Double right = constant(parsed, binary.getRightOperand());
            boolean whole = binary.getLeftOperand() instanceof LiteralTree a && a.getValue() instanceof Integer
                    && binary.getRightOperand() instanceof LiteralTree b && b.getValue() instanceof Integer;
            return left == null || right == null || whole ? null : binary.getKind() == Tree.Kind.MULTIPLY ? left * right : left / right;
        }
        String written = parsed.text(tree);
        return written.equals("Math.PI") ? (Double) Math.PI : written.equals("Math.E") ? (Double) Math.E : null;
    }
}
