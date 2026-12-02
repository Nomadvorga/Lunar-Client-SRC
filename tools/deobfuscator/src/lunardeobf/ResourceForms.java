package lunardeobf;

import com.sun.source.tree.AssignmentTree;
import com.sun.source.tree.BlockTree;
import com.sun.source.tree.CatchTree;
import com.sun.source.tree.ExpressionStatementTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.ReturnTree;
import com.sun.source.tree.StatementTree;
import com.sun.source.tree.ThrowTree;
import com.sun.source.tree.TryTree;
import com.sun.source.tree.VariableTree;
import com.sun.source.util.TreeScanner;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Spellings of {@code try} with resources. Like {@link SourceForms}, every method rewrites only at
 * the given ranges and returns null when it has nothing to change.
 */
final class ResourceForms {
    private ResourceForms() {
    }

    /**
     * {@code R r = open(); T v; try { use(r); v = read(r); } catch (Throwable a) { try { r.close(); }
     * catch (Throwable b) { a.addSuppressed(b); } throw a; } r.close(); return v;} as
     * {@code try (R r = open()) { use(r); return read(r); }}: what javac 11 and later make of a
     * {@code try} with one resource, which a decompiler leaves as it finds it when the block
     * returns a value. Written out, the block jumps over its handler where the original returned.
     */
    static String closed(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges == null || ranges.isEmpty()) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitBlock(BlockTree node, Void unused) {
                List<? extends StatementTree> statements = node.getStatements();
                for (int i = 0; i + 2 < statements.size() && parsed.edits.isEmpty(); i++) {
                    if (!(statements.get(i) instanceof VariableTree resource) || resource.getInitializer() == null) {
                        continue;
                    }
                    String name = resource.getName().toString();
                    VariableTree result = statements.get(i + 1) instanceof VariableTree declared && declared.getInitializer() == null
                            ? declared : null;
                    int at = result == null ? i + 1 : i + 2;
                    if (at + 1 >= statements.size() || !(statements.get(at) instanceof TryTree attempt) || !written(attempt, name)
                            || !parsed.text(statements.get(at + 1)).equals(name + ".close();")) {
                        continue;
                    }
                    boolean placed = false;
                    for (StatementTree statement : statements.subList(i, Math.min(statements.size(), at + 3))) {
                        placed |= parsed.within(statement, ranges);
                    }
                    if (!placed) {
                        continue;
                    }
                    List<? extends StatementTree> tried = attempt.getBlock().getStatements();
                    String opened = parsed.text(resource).strip();
                    opened = opened.endsWith(";") ? opened.substring(0, opened.length() - 1) : opened;
                    if (result == null) {
                        parsed.edits.add(new Object[] {parsed.start(resource), parsed.end(statements.get(at + 1)),
                                "try (" + opened + ") " + parsed.text(attempt.getBlock())});
                        return null;
                    }
                    String value = result.getName().toString();
                    Matcher named = Pattern.compile("\\b" + Pattern.quote(value) + "\\b").matcher(parsed.text(attempt.getBlock()));
                    int uses = 0;
                    while (named.find()) {
                        uses++;
                    }
                    if (at + 2 < statements.size() && statements.get(at + 2) instanceof ReturnTree returned
                            && returned.getExpression() instanceof IdentifierTree local && local.getName().contentEquals(value) && uses == 1
                            && !tried.isEmpty() && tried.get(tried.size() - 1) instanceof ExpressionStatementTree last
                            && last.getExpression() instanceof AssignmentTree set && set.getVariable() instanceof IdentifierTree target
                            && target.getName().contentEquals(value)) {
                        parsed.edits.add(new Object[] {parsed.start(resource), parsed.end(returned), "try (" + opened + ") "
                                + text.substring(parsed.start(attempt.getBlock()), parsed.start(last)) + "return " + parsed.text(set.getExpression())
                                + ";" + text.substring(parsed.end(last), parsed.end(attempt.getBlock()))});
                        return null;
                    }
                }
                return super.visitBlock(node, unused);
            }

            /** Whether the statement is how a compiler writes out the closing of the resource for a block that throws. */
            private boolean written(TryTree attempt, String name) {
                if (!attempt.getResources().isEmpty() || attempt.getFinallyBlock() != null || attempt.getCatches().size() != 1) {
                    return false;
                }
                CatchTree handler = attempt.getCatches().get(0);
                List<? extends StatementTree> handled = handler.getBlock().getStatements();
                String thrown = handler.getParameter().getName().toString();
                if (!parsed.text(handler.getParameter().getType()).equals("Throwable") || handled.size() != 2
                        || !(handled.get(0) instanceof TryTree closing) || !(handled.get(1) instanceof ThrowTree again)
                        || !(again.getExpression() instanceof IdentifierTree rethrown) || !rethrown.getName().contentEquals(thrown)
                        || !closing.getResources().isEmpty() || closing.getFinallyBlock() != null || closing.getCatches().size() != 1
                        || closing.getBlock().getStatements().size() != 1
                        || !parsed.text(closing.getBlock().getStatements().get(0)).equals(name + ".close();")) {
                    return false;
                }
                CatchTree suppressed = closing.getCatches().get(0);
                List<? extends StatementTree> added = suppressed.getBlock().getStatements();
                return parsed.text(suppressed.getParameter().getType()).equals("Throwable") && added.size() == 1
                        && parsed.text(added.get(0)).equals(thrown + ".addSuppressed(" + suppressed.getParameter().getName() + ");");
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }
}
