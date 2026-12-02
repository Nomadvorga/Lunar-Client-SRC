package lunardeobf;

import com.sun.source.tree.AssignmentTree;
import com.sun.source.tree.BinaryTree;
import com.sun.source.tree.BlockTree;
import com.sun.source.tree.CatchTree;
import com.sun.source.tree.ContinueTree;
import com.sun.source.tree.DoWhileLoopTree;
import com.sun.source.tree.EnhancedForLoopTree;
import com.sun.source.tree.ExpressionStatementTree;
import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.ForLoopTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.IfTree;
import com.sun.source.tree.LambdaExpressionTree;
import com.sun.source.tree.ParenthesizedTree;
import com.sun.source.tree.ReturnTree;
import com.sun.source.tree.StatementTree;
import com.sun.source.tree.ThrowTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.TryTree;
import com.sun.source.tree.UnaryTree;
import com.sun.source.tree.VariableTree;
import com.sun.source.tree.WhileLoopTree;
import com.sun.source.util.TreeScanner;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * The two branches of a choice the other way round. A decompiler writes the branch that leaves first,
 * {@code if (failed) { A; return; } B}, also where the original was {@code if (!failed) { B } else { A; return; }}.
 * The jumps are the same either way, but a lambda takes the locals it uses in the order its body names
 * them, so its parameters come in another order.
 */
final class BranchForms {
    private BranchForms() {
    }

    /**
     * @param ranges the place where a lambda is made
     * @param choice which of the lambda's early exits to turn round, counted from 0
     */
    static String lateExit(String text, List<int[]> ranges, int choice) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges == null || ranges.isEmpty()) {
            return null;
        }
        new TreeScanner<Void, Boolean>() {
            private int seen;

            @Override public Void visitLambdaExpression(LambdaExpressionTree node, Boolean inside) {
                return super.visitLambdaExpression(node, Boolean.TRUE.equals(inside) || parsed.within(node, ranges));
            }

            @Override public Void visitBlock(BlockTree node, Boolean inside) {
                List<? extends StatementTree> statements = node.getStatements();
                for (int i = 0; Boolean.TRUE.equals(inside) && i < statements.size() - 1; i++) {
                    if (statements.get(i) instanceof IfTree test && test.getElseStatement() == null
                            && test.getThenStatement() instanceof BlockTree then && !then.getStatements().isEmpty()
                            && leaves(then.getStatements().get(then.getStatements().size() - 1)) && seen++ == choice) {
                        String indent = SourceForms.indent(text, parsed.start(test));
                        int from = parsed.start(statements.get(i + 1));
                        int to = parsed.end(statements.get(statements.size() - 1));
                        String condition = parsed.text(test.getCondition());
                        parsed.edits.add(new Object[] {parsed.start(test), to, "if (!" + condition + ") {\n" + indent + "   "
                                + text.substring(from, to).replace("\n", "\n   ") + "\n" + indent + "} else " + parsed.text(then)});
                        return null;
                    }
                }
                return super.visitBlock(node, inside);
            }
        }.scan(parsed.unit, false);
        return parsed.result();
    }

    /**
     * {@code if (c) { A } else { B }} inside a lambda as {@code if (!(c)) { B } else { A }}: the
     * branch the original wrote first is the one whose locals the lambda takes first.
     *
     * @param ranges the place where a lambda is made
     * @param choice which of the lambda's two-way choices to turn round, counted from 0
     */
    static String swapped(String text, List<int[]> ranges, int choice) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges == null || ranges.isEmpty()) {
            return null;
        }
        new TreeScanner<Void, Boolean>() {
            private int seen;

            @Override public Void visitLambdaExpression(LambdaExpressionTree node, Boolean inside) {
                return super.visitLambdaExpression(node, Boolean.TRUE.equals(inside) || parsed.within(node, ranges));
            }

            @Override public Void visitIf(IfTree node, Boolean inside) {
                if (Boolean.TRUE.equals(inside) && parsed.edits.isEmpty() && node.getThenStatement() instanceof BlockTree then
                        && node.getElseStatement() instanceof BlockTree otherwise && seen++ == choice) {
                    parsed.edits.add(new Object[] {parsed.start(node), parsed.end(node),
                            "if (!" + parsed.text(node.getCondition()) + ") " + parsed.text(otherwise) + " else " + parsed.text(then)});
                    return null;
                }
                return super.visitIf(node, inside);
            }
        }.scan(parsed.unit, false);
        return parsed.result();
    }

    /**
     * {@code Date d; try { d = parse(s); } catch (E e) { continue; } finally { reset(); } return d;} as
     * {@code try { return parse(s); } catch (E e) { continue; } finally { reset(); }}: the original returned
     * from inside the block, so the code after it runs once more there instead of a jump behind the handlers.
     *
     * @param ranges the place of the try statement
     * @param emptied whether a handler that only goes on with the loop the statement ends is left empty
     */
    static String returnInTry(String text, List<int[]> ranges, boolean emptied) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges == null || ranges.isEmpty()) {
            return null;
        }
        new TreeScanner<Void, Tree>() {
            @Override public Void scan(Tree tree, Tree parent) {
                // The statement a block is the body of comes down as the second argument.
                return tree == null ? null : tree.accept(this, tree instanceof BlockTree ? parent : tree);
            }

            @Override public Void visitBlock(BlockTree node, Tree owner) {
                List<? extends StatementTree> statements = node.getStatements();
                for (int i = 0; i + 1 < statements.size(); i++) {
                    if (!(statements.get(i) instanceof TryTree attempt) || !parsed.within(attempt, ranges) || !parsed.edits.isEmpty()
                            || !(statements.get(i + 1) instanceof ReturnTree returned) || !(returned.getExpression() instanceof IdentifierTree local)
                            || attempt.getBlock().getStatements().isEmpty()) {
                        continue;
                    }
                    List<? extends StatementTree> tried = attempt.getBlock().getStatements();
                    if (!(tried.get(tried.size() - 1) instanceof ExpressionStatementTree last) || !(last.getExpression() instanceof AssignmentTree set)
                            || !(set.getVariable() instanceof IdentifierTree target) || !target.getName().contentEquals(local.getName())) {
                        continue;
                    }
                    parsed.edits.add(new Object[] {parsed.start(last), parsed.end(last), "return " + parsed.text(set.getExpression()) + ";"});
                    parsed.edits.add(new Object[] {parsed.end(attempt), parsed.end(returned), ""});
                    Matcher named = Pattern.compile("\\b" + Pattern.quote(local.getName().toString()) + "\\b").matcher(parsed.text(node));
                    int uses = 0;
                    while (named.find()) {
                        uses++;
                    }
                    if (i > 0 && statements.get(i - 1) instanceof VariableTree declared && declared.getInitializer() == null
                            && declared.getName().contentEquals(local.getName()) && uses == 3) {
                        parsed.edits.add(new Object[] {parsed.start(declared), parsed.start(attempt), ""});
                    }
                    boolean looped = owner instanceof EnhancedForLoopTree || owner instanceof ForLoopTree || owner instanceof WhileLoopTree;
                    for (CatchTree handler : attempt.getCatches()) {
                        List<? extends StatementTree> handled = handler.getBlock().getStatements();
                        if (emptied && looped && i + 2 == statements.size() && handled.size() == 1
                                && handled.get(0) instanceof ContinueTree next && next.getLabel() == null) {
                            parsed.edits.add(new Object[] {parsed.start(next), parsed.end(next), ""});
                        }
                    }
                }
                return super.visitBlock(node, owner);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /**
     * {@code do { take(); } while (++read != end);} as {@code do { take(); read++; } while (read != end);}:
     * the original counted in a statement of its own, so the counter is stored and read again where the
     * folded form keeps a copy of the sum.
     */
    static String countInLoop(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges == null || ranges.isEmpty()) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitDoWhileLoop(DoWhileLoopTree node, Void unused) {
                ExpressionTree first = node.getCondition();
                while (first instanceof ParenthesizedTree || first instanceof BinaryTree) {
                    first = first instanceof ParenthesizedTree inner ? inner.getExpression() : ((BinaryTree) first).getLeftOperand();
                }
                if (parsed.within(node.getCondition(), ranges) && node.getStatement() instanceof BlockTree body && !body.getStatements().isEmpty()
                        && first instanceof UnaryTree counted && counted.getExpression() instanceof IdentifierTree counter
                        && (counted.getKind() == Tree.Kind.PREFIX_INCREMENT || counted.getKind() == Tree.Kind.PREFIX_DECREMENT)
                        && !Pattern.compile("\\bcontinue\\b").matcher(parsed.text(body)).find()) {
                    StatementTree last = body.getStatements().get(body.getStatements().size() - 1);
                    parsed.edits.add(new Object[] {parsed.end(last), parsed.end(last), "\n" + SourceForms.indent(text, parsed.start(last))
                            + counter.getName() + (counted.getKind() == Tree.Kind.PREFIX_INCREMENT ? "++;" : "--;")});
                    parsed.edits.add(new Object[] {parsed.start(counted), parsed.end(counted), counter.getName().toString()});
                }
                return super.visitDoWhileLoop(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    private static boolean leaves(StatementTree statement) {
        return statement instanceof ReturnTree || statement instanceof ThrowTree;
    }
}
