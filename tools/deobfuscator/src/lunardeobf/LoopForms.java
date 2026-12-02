package lunardeobf;

import com.sun.source.tree.BlockTree;
import com.sun.source.tree.EnhancedForLoopTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.util.TreePathScanner;
import java.util.List;

/**
 * Loops over an array. Like {@link SourceForms}, every method rewrites only at the given ranges
 * and returns null when it has nothing to change.
 */
final class LoopForms {
    private LoopForms() {
    }

    /**
     * {@code for (T x : array) {..}} as {@code int n = array.length; for (int i = 0; i < n; i++) { T x = array[i]; .. }}:
     * a loop written with its own counter reads the array itself each time, where the one javac
     * makes of a for-each keeps a copy of the reference, and a decompiler shows both as a for-each.
     */
    static String counted(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = ranges == null || ranges.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        int[] made = {0};
        new TreePathScanner<Void, Void>() {
            @Override public Void visitEnhancedForLoop(EnhancedForLoopTree node, Void unused) {
                if (node.getExpression() instanceof IdentifierTree array && node.getStatement() instanceof BlockTree body
                        && getCurrentPath().getParentPath().getLeaf() instanceof BlockTree && parsed.edits.isEmpty()
                        && header(parsed.start(node), parsed.start(body))) {
                    String size;
                    String at;
                    do {
                        size = "size" + made[0];
                        at = "at" + made[0]++;
                    } while (text.contains(size) || text.contains(at));
                    parsed.edits.add(new Object[] {parsed.start(node), parsed.start(body) + 1,
                            "int " + size + " = " + array.getName() + ".length;\nfor (int " + at + " = 0; " + at + " < " + size + "; " + at + "++) {\n"
                                    + parsed.text(node.getVariable().getType()) + " " + node.getVariable().getName() + " = " + array.getName()
                                    + "[" + at + "];"});
                }
                return super.visitEnhancedForLoop(node, unused);
            }

            private boolean header(int start, int end) {
                for (int[] range : ranges) {
                    if (start <= range[1] && end >= range[0]) {
                        return true;
                    }
                }
                return false;
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }
}
