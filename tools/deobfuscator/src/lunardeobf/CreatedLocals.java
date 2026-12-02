package lunardeobf;

import com.sun.source.tree.ExpressionStatementTree;
import com.sun.source.tree.NewClassTree;
import com.sun.source.tree.ParameterizedTypeTree;
import com.sun.source.tree.Tree;
import com.sun.source.util.TreeScanner;
import java.util.List;

/**
 * Objects made and stored in a local nothing reads. Like {@link SourceForms}, every method
 * rewrites only at the given ranges and returns null when it has nothing to change.
 */
final class CreatedLocals {
    private CreatedLocals() {
    }

    /**
     * {@code new Cell();} as {@code Cell made = new Cell();}: the original kept the object in a
     * local that it set again before the first use, {@code Cell c = new Cell(); .. c = other();},
     * and a decompiler leaves the store of a value that is never read out.
     */
    static String stored(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = ranges == null || ranges.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        int[] made = {0};
        new TreeScanner<Void, Void>() {
            @Override public Void visitExpressionStatement(ExpressionStatementTree node, Void unused) {
                if (node.getExpression() instanceof NewClassTree creation && creation.getClassBody() == null
                        && creation.getEnclosingExpression() == null && parsed.within(node, ranges)) {
                    Tree type = creation.getIdentifier() instanceof ParameterizedTypeTree generic ? generic.getType() : creation.getIdentifier();
                    String name;
                    do {
                        name = "made" + made[0]++;
                    } while (text.contains(name));
                    parsed.edits.add(new Object[] {parsed.start(node), parsed.start(node), parsed.text(type) + " " + name + " = "});
                }
                return super.visitExpressionStatement(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }
}
