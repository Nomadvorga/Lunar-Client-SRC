package lunardeobf;

import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.LiteralTree;
import com.sun.source.tree.ReturnTree;
import com.sun.source.tree.StatementTree;
import com.sun.source.tree.SynchronizedTree;
import com.sun.source.tree.VariableTree;
import com.sun.source.util.TreeScanner;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Spellings around {@code synchronized} blocks. Like {@link SourceForms}, every method rewrites
 * only at the given ranges and returns null when it has nothing to change.
 */
final class MonitorForms {
    private MonitorForms() {
    }

    /**
     * {@code synchronized (lock) { fill(); return found; }} as
     * {@code synchronized (lock) { fill(); } return found;}, where what is returned is a constant
     * or a local of the code around the block. A decompiler draws the return into the block; javac
     * then returns from inside it where the original left the monitor and jumped behind the block.
     */
    static String returnAfter(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges.isEmpty()) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitSynchronized(SynchronizedTree node, Void unused) {
                List<? extends StatementTree> statements = node.getBlock().getStatements();
                if (statements.size() > 1 && statements.get(statements.size() - 1) instanceof ReturnTree returned
                        && (returned.getExpression() instanceof LiteralTree || returned.getExpression() instanceof IdentifierTree named
                                && !declared(node).contains(named.getName().toString()))
                        && parsed.within(returned, ranges)) {
                    parsed.edits.add(new Object[] {parsed.end(statements.get(statements.size() - 2)), parsed.end(returned), ""});
                    parsed.edits.add(new Object[] {parsed.end(node), parsed.end(node),
                            "\n" + SourceForms.indent(text, parsed.start(node)) + parsed.text(returned)});
                    return null;
                }
                return super.visitSynchronized(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    private static Set<String> declared(SynchronizedTree block) {
        Set<String> names = new HashSet<>();
        new TreeScanner<Void, Void>() {
            @Override public Void visitVariable(VariableTree node, Void unused) {
                names.add(node.getName().toString());
                return super.visitVariable(node, unused);
            }
        }.scan(block.getBlock(), null);
        return names;
    }
}
