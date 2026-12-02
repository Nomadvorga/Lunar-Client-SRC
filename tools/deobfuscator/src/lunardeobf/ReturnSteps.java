package lunardeobf;

import com.sun.source.tree.BinaryTree;
import com.sun.source.tree.BlockTree;
import com.sun.source.tree.ClassTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.LambdaExpressionTree;
import com.sun.source.tree.LiteralTree;
import com.sun.source.tree.MethodTree;
import com.sun.source.tree.ReturnTree;
import com.sun.source.tree.StatementTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.TryTree;
import com.sun.source.tree.VariableTree;
import com.sun.source.util.TreeScanner;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * A counter's last step in front of the {@code return} that reads it. Like {@link SourceForms},
 * the method rewrites only at the given ranges and returns null when it has nothing to change.
 */
final class ReturnSteps {
    private ReturnSteps() {
    }

    /**
     * {@code return n + 1;} as {@code n++; return n;} for a local of the method: javac adds in
     * place for the second form, and a decompiler folds the step into the return because nothing
     * reads the local afterwards. Not where a {@code finally} block could still read it.
     */
    static String counted(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = ranges == null || ranges.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        new TreeScanner<Void, Set<String>>() {
            private int guarded;

            @Override public Void visitMethod(MethodTree node, Set<String> locals) {
                Set<String> own = new HashSet<>();
                new TreeScanner<Void, Void>() {
                    @Override public Void visitVariable(VariableTree variable, Void unused) {
                        own.add(variable.getName().toString());
                        return super.visitVariable(variable, unused);
                    }

                    @Override public Void visitClass(ClassTree inner, Void unused) {
                        return null;
                    }

                    @Override public Void visitLambdaExpression(LambdaExpressionTree lambda, Void unused) {
                        return null;
                    }
                }.scan(node, null);
                int before = guarded;
                guarded = 0;
                super.visitMethod(node, own);
                guarded = before;
                return null;
            }

            @Override public Void visitLambdaExpression(LambdaExpressionTree node, Set<String> locals) {
                return super.visitLambdaExpression(node, null);
            }

            @Override public Void visitTry(TryTree node, Set<String> locals) {
                guarded += node.getFinallyBlock() != null ? 1 : 0;
                super.visitTry(node, locals);
                guarded -= node.getFinallyBlock() != null ? 1 : 0;
                return null;
            }

            @Override public Void visitBlock(BlockTree node, Set<String> locals) {
                for (StatementTree statement : node.getStatements()) {
                    if (locals != null && guarded == 0 && statement instanceof ReturnTree returned
                            && SourceForms.bare(returned.getExpression()) instanceof BinaryTree sum
                            && (sum.getKind() == Tree.Kind.PLUS || sum.getKind() == Tree.Kind.MINUS)
                            && sum.getLeftOperand() instanceof IdentifierTree counter && locals.contains(counter.getName().toString())
                            && sum.getRightOperand() instanceof LiteralTree step && step.getValue() instanceof Integer by && by > 0 && by < 128
                            && parsed.within(statement, ranges)) {
                        String name = counter.getName().toString();
                        String stepped = by == 1 ? name + (sum.getKind() == Tree.Kind.PLUS ? "++;" : "--;")
                                : name + (sum.getKind() == Tree.Kind.PLUS ? " += " : " -= ") + by + ";";
                        parsed.edits.add(new Object[] {parsed.start(statement), parsed.end(statement),
                                stepped + "\n" + SourceForms.indent(text, parsed.start(statement)) + "return " + name + ";"});
                    }
                }
                return super.visitBlock(node, locals);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }
}
