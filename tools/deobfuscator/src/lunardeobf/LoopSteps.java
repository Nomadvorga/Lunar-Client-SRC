package lunardeobf;

import com.sun.source.tree.AssignmentTree;
import com.sun.source.tree.BlockTree;
import com.sun.source.tree.ClassTree;
import com.sun.source.tree.ContinueTree;
import com.sun.source.tree.ExpressionStatementTree;
import com.sun.source.tree.ForLoopTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.LambdaExpressionTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.UnaryTree;
import com.sun.source.util.TreeScanner;
import java.util.List;

/**
 * A loop's last statement drawn into its step. Like {@link SourceForms}, the method rewrites only
 * at the given ranges and returns null when it has nothing to change.
 */
final class LoopSteps {
    private LoopSteps() {
    }

    /**
     * {@code for (..; ..; a[i] = i++) { .. }} as {@code for (..; ..; i++) { ..; a[i] = i; }}: a
     * decompiler joins the store that ends the body with the step behind it, and javac then counts
     * before it stores where the original stored first. Not for a body with a {@code continue},
     * which would pass over the store.
     */
    static String stored(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = ranges == null || ranges.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitForLoop(ForLoopTree node, Void unused) {
                ExpressionStatementTree step = node.getUpdate().size() == 1 ? node.getUpdate().get(0) : null;
                if (step != null && step.getExpression() instanceof AssignmentTree store && SourceForms.bare(store.getExpression()) instanceof UnaryTree counted
                        && (counted.getKind() == Tree.Kind.POSTFIX_INCREMENT || counted.getKind() == Tree.Kind.POSTFIX_DECREMENT)
                        && counted.getExpression() instanceof IdentifierTree counter && node.getStatement() instanceof BlockTree body
                        && !continues(body) && !parsed.text(store.getVariable()).equals(counter.getName().toString())
                        && parsed.within(node, ranges)) {
                    String name = counter.getName().toString();
                    int close = parsed.end(body) - 1;
                    parsed.edits.add(new Object[] {parsed.start(step), parsed.end(step),
                            name + (counted.getKind() == Tree.Kind.POSTFIX_INCREMENT ? "++" : "--")});
                    parsed.edits.add(new Object[] {close, close, "   " + parsed.text(store.getVariable()) + " = " + name + ";\n"
                            + SourceForms.indent(text, parsed.start(node))});
                }
                return super.visitForLoop(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /** Whether a {@code continue} in the body could be one of this loop. */
    private static boolean continues(BlockTree body) {
        boolean[] found = {false};
        new TreeScanner<Void, Void>() {
            @Override public Void visitContinue(ContinueTree node, Void unused) {
                found[0] = true;
                return null;
            }

            @Override public Void visitClass(ClassTree node, Void unused) {
                return null;
            }

            @Override public Void visitLambdaExpression(LambdaExpressionTree node, Void unused) {
                return null;
            }
        }.scan(body, null);
        return found[0];
    }
}
