package lunardeobf;

import com.sun.source.tree.AssignmentTree;
import com.sun.source.tree.BinaryTree;
import com.sun.source.tree.BlockTree;
import com.sun.source.tree.ClassTree;
import com.sun.source.tree.CompoundAssignmentTree;
import com.sun.source.tree.ConditionalExpressionTree;
import com.sun.source.tree.ExpressionStatementTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.LambdaExpressionTree;
import com.sun.source.tree.ReturnTree;
import com.sun.source.tree.StatementTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.UnaryTree;
import com.sun.source.tree.VariableTree;
import com.sun.source.util.TreeScanner;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * A counter's step that a decompiler moved out of the statement or branch it belongs to, at the
 * place where the compiled code leaves the original's. Like {@link SourceForms}, the methods
 * return null when they have nothing to change.
 */
final class StepForms {
    private StepForms() {
    }

    /**
     * {@code n++; x = f(s, n, n += 2);} as {@code x = f(s, ++n, n += 2);}: what
     * {@link PlacedForms#foldPrefix} does for a statement that names the counter once, for one
     * that goes on to set it. The step moves to the first place the statement names the counter
     * at, which has to be a read that the statement always gets to.
     */
    static String foldFirst(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = ranges == null || ranges.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitBlock(BlockTree node, Void unused) {
                List<? extends StatementTree> statements = node.getStatements();
                for (int i = 0; i + 1 < statements.size(); i++) {
                    StatementTree second = statements.get(i + 1);
                    UnaryTree step = statements.get(i) instanceof ExpressionStatementTree whole && whole.getExpression() instanceof UnaryTree unary
                            && unary.getExpression() instanceof IdentifierTree ? unary : null;
                    Tree.Kind kind = step == null ? null : step.getKind();
                    boolean up = kind == Tree.Kind.POSTFIX_INCREMENT || kind == Tree.Kind.PREFIX_INCREMENT;
                    Tree body = second instanceof ExpressionStatementTree expression ? expression.getExpression()
                            : second instanceof VariableTree variable ? variable.getInitializer()
                            : second instanceof ReturnTree returned ? returned.getExpression() : null;
                    if (step == null || !up && kind != Tree.Kind.POSTFIX_DECREMENT && kind != Tree.Kind.PREFIX_DECREMENT || body == null
                            || !parsed.within(statements.get(i), ranges) && !parsed.within(second, ranges)) {
                        continue;
                    }
                    String counter = ((IdentifierTree) step.getExpression()).getName().toString();
                    IdentifierTree read = firstRead(parsed, body, counter);
                    if (read != null) {
                        parsed.edits.add(new Object[] {parsed.start(statements.get(i)), parsed.end(second),
                                text.substring(parsed.start(second), parsed.start(read)) + (up ? "++" : "--") + counter
                                        + text.substring(parsed.end(read), parsed.end(second))});
                        i++;
                    }
                }
                return super.visitBlock(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /**
     * {@code if (c) { } n++;} as {@code if (c) { n++; }}: a decompiler that loses track of where a
     * branch ends leaves the block empty and the step behind it.
     */
    static String intoEmpty(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = ranges == null || ranges.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitBlock(BlockTree node, Void unused) {
                List<? extends StatementTree> statements = node.getStatements();
                for (int i = 0; i + 1 < statements.size(); i++) {
                    if (statements.get(i) instanceof com.sun.source.tree.IfTree tested && tested.getElseStatement() == null
                            && tested.getThenStatement() instanceof BlockTree then && then.getStatements().isEmpty()
                            && statements.get(i + 1) instanceof ExpressionStatementTree step && step.getExpression() instanceof UnaryTree
                            && (parsed.within(tested, ranges) || parsed.within(step, ranges))) {
                        parsed.edits.add(new Object[] {parsed.start(then), parsed.end(step), "{\n"
                                + SourceForms.indent(text, parsed.start(tested)) + "   " + parsed.text(step) + "\n"
                                + SourceForms.indent(text, parsed.start(tested)) + "}"});
                        i++;
                    }
                }
                return super.visitBlock(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /** The first place the expression names the local at, when it names it again and reads it there on every way through; else null. */
    private static IdentifierTree firstRead(SourceForms.Parsed parsed, Tree body, String name) {
        List<IdentifierTree> named = new ArrayList<>();
        Set<Tree> set = new HashSet<>();
        boolean[] unsafe = {false};
        new TreeScanner<Void, Void>() {
            @Override public Void visitIdentifier(IdentifierTree node, Void unused) {
                if (node.getName().contentEquals(name)) {
                    named.add(node);
                }
                return null;
            }

            @Override public Void visitAssignment(AssignmentTree node, Void unused) {
                set.add(node.getVariable());
                return super.visitAssignment(node, unused);
            }

            @Override public Void visitCompoundAssignment(CompoundAssignmentTree node, Void unused) {
                set.add(node.getVariable());
                return super.visitCompoundAssignment(node, unused);
            }

            @Override public Void visitUnary(UnaryTree node, Void unused) {
                set.add(node.getExpression());
                return super.visitUnary(node, unused);
            }

            @Override public Void visitBinary(BinaryTree node, Void unused) {
                unsafe[0] |= node.getKind() == Tree.Kind.CONDITIONAL_AND || node.getKind() == Tree.Kind.CONDITIONAL_OR;
                return super.visitBinary(node, unused);
            }

            @Override public Void visitConditionalExpression(ConditionalExpressionTree node, Void unused) {
                unsafe[0] = true;
                return null;
            }

            @Override public Void visitLambdaExpression(LambdaExpressionTree node, Void unused) {
                unsafe[0] = true;
                return null;
            }

            @Override public Void visitClass(ClassTree node, Void unused) {
                unsafe[0] = true;
                return null;
            }
        }.scan(body, null);
        IdentifierTree first = null;
        for (IdentifierTree use : named) {
            first = first == null || parsed.start(use) < parsed.start(first) ? use : first;
        }
        return named.size() > 1 && !unsafe[0] && !set.contains(first) ? first : null;
    }
}
