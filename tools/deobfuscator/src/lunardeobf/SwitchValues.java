package lunardeobf;

import com.sun.source.tree.BlockTree;
import com.sun.source.tree.ClassTree;
import com.sun.source.tree.ExpressionStatementTree;
import com.sun.source.tree.LambdaExpressionTree;
import com.sun.source.tree.ReturnTree;
import com.sun.source.tree.StatementTree;
import com.sun.source.tree.SwitchExpressionTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.VariableTree;
import com.sun.source.util.TreeScanner;
import java.util.ArrayList;
import java.util.List;

/**
 * {@code draw(box.minX(), box.maxX(), switch (phase) { .. });} as
 * {@code var switched1 = switch (phase) { .. }; draw(box.minX(), box.maxX(), switched1);}: a
 * decompiler moves a value that is used once into the place of its use, also when the original
 * computed it in front of everything else the statement computes. At the place where the compiled
 * code leaves the original's; null when there is nothing to change.
 */
final class SwitchValues {
    private SwitchValues() {
    }

    static String hoisted(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = ranges == null || ranges.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        int[] count = {0};
        new TreeScanner<Void, Void>() {
            @Override public Void visitBlock(BlockTree node, Void unused) {
                for (StatementTree statement : node.getStatements()) {
                    Tree whole = statement instanceof ExpressionStatementTree expression ? expression.getExpression()
                            : statement instanceof VariableTree variable ? variable.getInitializer()
                            : statement instanceof ReturnTree returned ? returned.getExpression() : null;
                    if (whole == null || whole instanceof SwitchExpressionTree || !parsed.within(statement, ranges)) {
                        continue;
                    }
                    List<SwitchExpressionTree> found = new ArrayList<>();
                    new TreeScanner<Void, Void>() {
                        @Override public Void visitSwitchExpression(SwitchExpressionTree value, Void ignored) {
                            found.add(value);
                            return null;
                        }

                        @Override public Void visitLambdaExpression(LambdaExpressionTree lambda, Void ignored) {
                            return null;
                        }

                        @Override public Void visitClass(ClassTree inner, Void ignored) {
                            return null;
                        }
                    }.scan(whole, null);
                    if (found.size() != 1) {
                        continue;
                    }
                    String name;
                    do {
                        name = "switched" + ++count[0];
                    } while (text.contains(name));
                    parsed.edits.add(new Object[] {parsed.start(statement), parsed.end(found.get(0)),
                            "var " + name + " = " + parsed.text(found.get(0)) + ";\n" + SourceForms.indent(text, parsed.start(statement))
                                    + text.substring(parsed.start(statement), parsed.start(found.get(0))) + name});
                }
                return super.visitBlock(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }
}
