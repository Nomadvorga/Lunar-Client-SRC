package lunardeobf;

import com.sun.source.tree.ArrayAccessTree;
import com.sun.source.tree.AssignmentTree;
import com.sun.source.tree.BinaryTree;
import com.sun.source.tree.BlockTree;
import com.sun.source.tree.ExpressionStatementTree;
import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.LiteralTree;
import com.sun.source.tree.StatementTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.UnaryTree;
import com.sun.source.util.TreeScanner;
import java.util.ArrayList;
import java.util.List;

/** Chained assignments where {@link SourceForms#chain} and {@link OrderForms#unchain} take in too much or too little. */
final class ChainForms {
    private ChainForms() {
    }

    /**
     * {@code a = 1; b = 1; c = 1;} as {@code a = 1; c = b = 1;}: {@link SourceForms#chain} from
     * the statement at the place on, where the original set the ones in front by themselves.
     */
    static String from(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = ranges == null || ranges.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitBlock(BlockTree node, Void unused) {
                List<AssignmentTree> run = new ArrayList<>();
                List<StatementTree> statements = new ArrayList<>(node.getStatements());
                statements.add(null);
                for (StatementTree statement : statements) {
                    AssignmentTree next = statement instanceof ExpressionStatementTree expression
                            && expression.getExpression() instanceof AssignmentTree assignment
                            && (assignment.getExpression() instanceof LiteralTree || assignment.getExpression() instanceof IdentifierTree)
                            ? assignment : null;
                    if (next != null && (run.isEmpty() ? parsed.within(statement, ranges)
                            : parsed.text(run.get(0).getExpression()).equals(parsed.text(next.getExpression())))) {
                        run.add(next);
                        continue;
                    }
                    if (run.size() > 1) {
                        StringBuilder chained = new StringBuilder();
                        for (int i = run.size() - 1; i >= 0; i--) {
                            chained.append(parsed.text(run.get(i).getVariable())).append(" = ");
                        }
                        chained.append(parsed.text(run.get(0).getExpression()));
                        parsed.edits.add(new Object[] {parsed.start(run.get(0)), parsed.end(run.get(run.size() - 1)), chained.toString()});
                    }
                    run.clear();
                    if (next != null && parsed.within(statement, ranges)) {
                        run.add(next);
                    }
                }
                return super.visitBlock(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /**
     * {@code b[i] = a[i] = -1;} as {@code a[i] = -1; b[i] = -1;}: {@link OrderForms#unchain} for
     * elements of arrays, where naming the element a second time computes nothing anew.
     */
    static String apart(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = ranges == null || ranges.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitBlock(BlockTree node, Void unused) {
                for (StatementTree statement : node.getStatements()) {
                    if (!(statement instanceof ExpressionStatementTree expression) || !parsed.within(statement, ranges)) {
                        continue;
                    }
                    List<ExpressionTree> targets = new ArrayList<>();
                    ExpressionTree value = expression.getExpression();
                    while (value instanceof AssignmentTree assignment) {
                        targets.add(0, assignment.getVariable());
                        value = assignment.getExpression();
                    }
                    boolean plain = plain(value);
                    boolean elements = false;
                    for (ExpressionTree target : targets) {
                        plain &= plain(target);
                        elements |= target instanceof ArrayAccessTree;
                    }
                    if (targets.size() > 1 && plain && elements) {
                        StringBuilder apart = new StringBuilder();
                        for (ExpressionTree target : targets) {
                            apart.append(apart.length() == 0 ? "" : "\n" + SourceForms.indent(text, parsed.start(statement)))
                                    .append(parsed.text(target)).append(" = ").append(parsed.text(value)).append(';');
                        }
                        parsed.edits.add(new Object[] {parsed.start(statement), parsed.end(statement), apart.toString()});
                    }
                }
                return super.visitBlock(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /** A value that reading twice does nothing but read: locals, constants and what arithmetic and array elements make of them. */
    private static boolean plain(ExpressionTree tree) {
        tree = SourceForms.bare(tree);
        if (tree instanceof ArrayAccessTree element) {
            return plain(element.getExpression()) && plain(element.getIndex());
        }
        if (tree instanceof BinaryTree both) {
            return plain(both.getLeftOperand()) && plain(both.getRightOperand());
        }
        if (tree instanceof UnaryTree one) {
            return (one.getKind() == Tree.Kind.UNARY_MINUS || one.getKind() == Tree.Kind.UNARY_PLUS) && plain(one.getExpression());
        }
        return tree instanceof LiteralTree || tree instanceof IdentifierTree;
    }
}
