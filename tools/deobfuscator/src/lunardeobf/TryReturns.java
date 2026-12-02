package lunardeobf;

import com.sun.source.tree.BlockTree;
import com.sun.source.tree.BreakTree;
import com.sun.source.tree.CatchTree;
import com.sun.source.tree.ConditionalExpressionTree;
import com.sun.source.tree.ContinueTree;
import com.sun.source.tree.DoWhileLoopTree;
import com.sun.source.tree.EnhancedForLoopTree;
import com.sun.source.tree.ForLoopTree;
import com.sun.source.tree.IfTree;
import com.sun.source.tree.ReturnTree;
import com.sun.source.tree.StatementTree;
import com.sun.source.tree.ThrowTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.TryTree;
import com.sun.source.tree.VariableTree;
import com.sun.source.tree.WhileLoopTree;
import com.sun.source.util.TreePath;
import com.sun.source.util.TreePathScanner;
import java.util.List;

/**
 * Returns a decompiler drew into the {@code try} block in front of them. Like {@link SourceForms},
 * the method rewrites only at the given ranges and returns null when it has nothing to change.
 */
final class TryReturns {
    private TryReturns() {
    }

    /**
     * In a loop, {@code try { T v = make(); return c ? a : b; } catch (E e) { report(e); }} as
     * {@code T v; try { v = make(); } catch (E e) { report(e); continue; } if (c) { return a; } return b;}
     * where nothing follows the {@code try} in the loop's body, so that leaving the handler and
     * {@code continue} are the same: the original, whose handler does not cover the returns,
     * left the handler by a jump of its own.
     */
    static String behind(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = ranges == null || ranges.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        new TreePathScanner<Void, Void>() {
            @Override public Void visitTry(TryTree node, Void unused) {
                List<? extends StatementTree> statements = node.getBlock().getStatements();
                boolean fits = node.getFinallyBlock() == null && node.getResources().isEmpty() && !node.getCatches().isEmpty()
                        && statements.size() > 1 && statements.get(statements.size() - 1) instanceof ReturnTree returned
                        && SourceForms.bare(returned.getExpression()) instanceof ConditionalExpressionTree && parsed.within(node, ranges)
                        && endsLoopBody(getCurrentPath());
                for (CatchTree handler : node.getCatches()) {
                    List<? extends StatementTree> handled = handler.getBlock().getStatements();
                    Tree last = handled.isEmpty() ? null : handled.get(handled.size() - 1);
                    fits &= !(last instanceof ReturnTree || last instanceof ThrowTree || last instanceof ContinueTree || last instanceof BreakTree);
                }
                if (fits) {
                    String indent = SourceForms.indent(text, parsed.start(node));
                    StringBuilder declared = new StringBuilder();
                    for (StatementTree statement : statements.subList(0, statements.size() - 1)) {
                        if (statement instanceof VariableTree variable && variable.getInitializer() != null
                                && !parsed.text(variable.getType()).equals("var")) {
                            declared.append(parsed.text(variable.getType())).append(' ').append(variable.getName()).append(";\n").append(indent);
                            parsed.edits.add(new Object[] {parsed.start(variable), parsed.start(variable.getInitializer()), variable.getName() + " = "});
                        }
                    }
                    ConditionalExpressionTree choice = (ConditionalExpressionTree) SourceForms.bare(
                            ((ReturnTree) statements.get(statements.size() - 1)).getExpression());
                    Tree returned = statements.get(statements.size() - 1);
                    parsed.edits.add(new Object[] {parsed.start(node), parsed.start(node), declared.toString()});
                    parsed.edits.add(new Object[] {parsed.start(returned), parsed.end(returned), ""});
                    for (CatchTree handler : node.getCatches()) {
                        int close = parsed.end(handler.getBlock()) - 1;
                        parsed.edits.add(new Object[] {close, close, "   continue;\n" + indent});
                    }
                    parsed.edits.add(new Object[] {parsed.end(node), parsed.end(node), "\n" + indent + "if (" + parsed.text(choice.getCondition())
                            + ") {\n" + indent + "   return " + parsed.text(choice.getTrueExpression()) + ";\n" + indent + "}\n" + indent
                            + "return " + parsed.text(choice.getFalseExpression()) + ";"});
                }
                return super.visitTry(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /** Whether the statement is the last one a round of a loop runs, on every way that reaches it. */
    private static boolean endsLoopBody(TreePath path) {
        Tree child = path.getLeaf();
        for (TreePath at = path.getParentPath(); at != null; at = at.getParentPath()) {
            Tree parent = at.getLeaf();
            if (parent instanceof BlockTree block) {
                if (block.getStatements().isEmpty() || block.getStatements().get(block.getStatements().size() - 1) != child) {
                    return false;
                }
            } else if (parent instanceof IfTree choice) {
                if (choice.getCondition() == child) {
                    return false;
                }
            } else {
                return parent instanceof ForLoopTree loop && loop.getStatement() == child
                        || parent instanceof WhileLoopTree whileLoop && whileLoop.getStatement() == child
                        || parent instanceof DoWhileLoopTree doLoop && doLoop.getStatement() == child
                        || parent instanceof EnhancedForLoopTree each && each.getStatement() == child;
            }
            child = parent;
        }
        return false;
    }
}
