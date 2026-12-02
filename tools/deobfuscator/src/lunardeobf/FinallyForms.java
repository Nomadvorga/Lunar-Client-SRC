package lunardeobf;

import com.sun.source.tree.BlockTree;
import com.sun.source.tree.CatchTree;
import com.sun.source.tree.ContinueTree;
import com.sun.source.tree.LiteralTree;
import com.sun.source.tree.ReturnTree;
import com.sun.source.tree.StatementTree;
import com.sun.source.tree.ThrowTree;
import com.sun.source.tree.TryTree;
import com.sun.source.tree.WhileLoopTree;
import com.sun.source.util.TreeScanner;
import java.util.List;

/**
 * Spellings of {@code finally} blocks. Like {@link SourceForms}, every method rewrites only at the
 * given ranges and returns null when it has nothing to change.
 */
final class FinallyForms {
    private FinallyForms() {
    }

    /**
     * {@code while (true) { try { A } catch (E e) { B; continue; } finally { F } return; }} as
     * {@code try { while (true) { try { A; return; } catch (E e) { B; } } } finally { F }}: a
     * decompiler that finds the handlers of a retry loop inside a {@code finally} draws the
     * {@code finally} into the loop, where it would run on every retry; the original ran it once,
     * on the way out.
     */
    static String aroundLoop(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges == null || ranges.isEmpty()) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitWhileLoop(WhileLoopTree node, Void unused) {
                List<? extends StatementTree> body = node.getStatement() instanceof BlockTree block ? block.getStatements() : List.of();
                boolean fits = parsed.edits.isEmpty() && SourceForms.bare(node.getCondition()) instanceof LiteralTree always
                        && Boolean.TRUE.equals(always.getValue()) && body.size() > 1 && body.get(0) instanceof TryTree attempt
                        && attempt.getFinallyBlock() != null && attempt.getResources().isEmpty() && !attempt.getCatches().isEmpty()
                        && (body.get(body.size() - 1) instanceof ReturnTree || body.get(body.size() - 1) instanceof ThrowTree)
                        && parsed.within(node, ranges);
                for (CatchTree handler : fits ? ((TryTree) body.get(0)).getCatches() : List.<CatchTree>of()) {
                    List<? extends StatementTree> handled = handler.getBlock().getStatements();
                    fits &= !handled.isEmpty() && handled.get(handled.size() - 1) instanceof ContinueTree again && again.getLabel() == null;
                }
                if (!fits) {
                    return super.visitWhileLoop(node, unused);
                }
                TryTree attempt = (TryTree) body.get(0);
                String indent = SourceForms.indent(text, parsed.start(node));
                StringBuilder out = new StringBuilder("try {\n" + indent + "   while (true) {\n" + indent + "      try ");
                out.append(text.substring(parsed.start(attempt.getBlock()), parsed.end(attempt.getBlock()) - 1).replace("\n", "\n   ")).append("   ")
                        .append(text.substring(parsed.start(body.get(1)), parsed.end(body.get(body.size() - 1))).replace("\n", "\n      "))
                        .append('\n').append(indent).append("      }");
                for (CatchTree handler : attempt.getCatches()) {
                    List<? extends StatementTree> handled = handler.getBlock().getStatements();
                    out.append(" catch (").append(parsed.text(handler.getParameter())).append(") ")
                            .append(text.substring(parsed.start(handler.getBlock()), parsed.start(handled.get(handled.size() - 1)))
                                    .replace("\n", "\n   ").stripTrailing())
                            .append('\n').append(indent).append("      }");
                }
                out.append('\n').append(indent).append("   }\n").append(indent).append("} finally ")
                        .append(parsed.text(attempt.getFinallyBlock()).replace("\n   ", "\n"));
                parsed.edits.add(new Object[] {parsed.start(node), parsed.end(node), out.toString()});
                return null;
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }
}
