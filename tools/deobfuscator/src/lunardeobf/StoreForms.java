package lunardeobf;

import com.sun.source.tree.AssignmentTree;
import com.sun.source.tree.BinaryTree;
import com.sun.source.tree.BlockTree;
import com.sun.source.tree.CaseTree;
import com.sun.source.tree.ExpressionStatementTree;
import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.ParenthesizedTree;
import com.sun.source.tree.StatementTree;
import com.sun.source.tree.SwitchTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.UnaryTree;
import com.sun.source.tree.VariableTree;
import com.sun.source.util.TreeScanner;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** A store the original made in the middle of the next statement's value, where a decompiler gives it a statement of its own. */
final class StoreForms {
    private StoreForms() {
    }

    /**
     * {@code t2 = t1; t3 = t1 + (n << 1);} as {@code t3 = (t2 = t1) + (n << 1);}, where the next statement
     * starts by reading the local just copied: javac keeps a copy of the stored value instead of loading it again.
     */
    static String assignInValues(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges == null || ranges.isEmpty()) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitBlock(BlockTree node, Void unused) {
                List<? extends StatementTree> statements = node.getStatements();
                for (int i = 0; i + 1 < statements.size(); i++) {
                    StatementTree first = statements.get(i);
                    StatementTree second = statements.get(i + 1);
                    if (!parsed.within(first, ranges) && !parsed.within(second, ranges)) {
                        continue;
                    }
                    String name;
                    ExpressionTree copied;
                    String declaration;
                    if (first instanceof VariableTree variable && variable.getInitializer() != null && variable.getType() != null
                            && parsed.start(variable.getType()) >= 0) {
                        name = variable.getName().toString();
                        copied = variable.getInitializer();
                        declaration = text.substring(parsed.start(first), parsed.start(variable.getType())) + parsed.text(variable.getType())
                                + " " + name + ";";
                    } else if (first instanceof ExpressionStatementTree statement && statement.getExpression() instanceof AssignmentTree assigned
                            && assigned.getVariable() instanceof IdentifierTree target) {
                        name = target.getName().toString();
                        copied = assigned.getExpression();
                        declaration = "";
                    } else {
                        continue;
                    }
                    ExpressionTree value = second instanceof VariableTree variable ? variable.getInitializer()
                            : second instanceof ExpressionStatementTree statement && statement.getExpression() instanceof AssignmentTree assigned
                                    && assigned.getVariable() instanceof IdentifierTree ? assigned.getExpression() : null;
                    ExpressionTree read = value;
                    while (read instanceof BinaryTree || read instanceof ParenthesizedTree
                            || read instanceof AssignmentTree chained && chained.getVariable() instanceof IdentifierTree) {
                        read = read instanceof BinaryTree binary ? binary.getLeftOperand()
                                : read instanceof AssignmentTree chained ? chained.getExpression() : ((ParenthesizedTree) read).getExpression();
                    }
                    if (!(copied instanceof IdentifierTree source) || !(read instanceof IdentifierTree again) || read == value
                            || !again.getName().contentEquals(source.getName()) || source.getName().contentEquals(name)) {
                        continue;
                    }
                    parsed.edits.add(new Object[] {parsed.start(first), parsed.end(first), declaration});
                    parsed.edits.add(new Object[] {parsed.start(read), parsed.end(read), "(" + name + " = " + source.getName() + ")"});
                    i++;
                }
                return super.visitBlock(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    private static final Pattern PLAIN = Pattern.compile("[\\w\\s\\[\\].+*-]*");

    /**
     * {@code int at = i++; out[from + at] += in[j++];} as {@code out[from + i++] += in[j++];}: a counter
     * stepped inside the next statement, in front of anything else there that could notice. A decompiler
     * gives the old count a local of its own in the run-on cases of a switch; all cases of one switch are
     * taken together when the place is in one of them.
     */
    static String inlineCounted(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges == null || ranges.isEmpty()) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitBlock(BlockTree node, Void unused) {
                List<Object[]> edits = new ArrayList<>();
                if (inlined(node.getStatements(), parsed.text(node), edits)) {
                    parsed.edits.addAll(edits);
                }
                return super.visitBlock(node, unused);
            }

            @Override public Void visitSwitch(SwitchTree node, Void unused) {
                List<Object[]> edits = new ArrayList<>();
                boolean touched = false;
                for (CaseTree choice : node.getCases()) {
                    touched |= choice.getStatements() != null && inlined(choice.getStatements(), parsed.text(node), edits);
                }
                if (touched) {
                    parsed.edits.addAll(edits);
                }
                return super.visitSwitch(node, unused);
            }

            /** @return whether one of the pairs found is at the place */
            private boolean inlined(List<? extends StatementTree> statements, String scope, List<Object[]> edits) {
                boolean touched = false;
                for (int i = 0; i + 1 < statements.size(); i++) {
                    if (!(statements.get(i) instanceof VariableTree old) || !(old.getInitializer() instanceof UnaryTree step)
                            || !(step.getExpression() instanceof IdentifierTree counter) || !(statements.get(i + 1) instanceof ExpressionStatementTree next)
                            || step.getKind() != Tree.Kind.POSTFIX_INCREMENT && step.getKind() != Tree.Kind.POSTFIX_DECREMENT
                            && step.getKind() != Tree.Kind.PREFIX_INCREMENT && step.getKind() != Tree.Kind.PREFIX_DECREMENT) {
                        continue;
                    }
                    Pattern named = Pattern.compile("\\b" + Pattern.quote(old.getName().toString()) + "\\b");
                    String using = parsed.text(next);
                    Matcher use = named.matcher(using);
                    if (named.matcher(scope).results().count() != 2 || !use.find() || !PLAIN.matcher(using.substring(0, use.start())).matches()
                            || Pattern.compile("\\b" + Pattern.quote(counter.getName().toString()) + "\\b").matcher(using.substring(0, use.start())).find()) {
                        continue;
                    }
                    edits.add(new Object[] {parsed.start(old), parsed.start(next), ""});
                    edits.add(new Object[] {parsed.start(next) + use.start(), parsed.start(next) + use.end(), parsed.text(step)});
                    touched |= parsed.within(old, ranges) || parsed.within(next, ranges);
                }
                return touched;
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }
}
