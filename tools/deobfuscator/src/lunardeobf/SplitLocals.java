package lunardeobf;

import com.sun.source.tree.BlockTree;
import com.sun.source.tree.CaseTree;
import com.sun.source.tree.ClassTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.IfTree;
import com.sun.source.tree.LambdaExpressionTree;
import com.sun.source.tree.ReturnTree;
import com.sun.source.tree.StatementTree;
import com.sun.source.tree.SwitchTree;
import com.sun.source.tree.VariableTree;
import com.sun.source.util.TreeScanner;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * One local of the original that a decompiler wrote as two: the method's result is kept in a local
 * that a switch either leaves alone or sets anew, {@code switch (k) { case 0: use(n); break; default: n = -1; } return n;},
 * and the decompiler returns the old local from inside the switch and declares a second one for
 * the new values, {@code byte m; switch (k) { case 0: use(n); return n; default: m = -1; } return m;}.
 */
final class SplitLocals {
    private SplitLocals() {
    }

    /** The second local named as the first again and the returns inside the switch as breaks, in the methods of the ranges. */
    static String joined(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = ranges.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitBlock(BlockTree node, Void unused) {
                List<? extends StatementTree> statements = node.getStatements();
                for (int i = 0; i + 2 < statements.size(); i++) {
                    if (statements.get(i) instanceof VariableTree second && second.getInitializer() == null
                            && statements.get(i + 1) instanceof SwitchTree choice
                            && statements.get(i + 2) instanceof ReturnTree last
                            && SourceForms.bare(last.getExpression()) instanceof IdentifierTree returned
                            && returned.getName().contentEquals(second.getName())
                            && parsed.within(choice, ranges)) {
                        join(parsed, second, choice, returned);
                    }
                }
                return super.visitBlock(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    private static void join(SourceForms.Parsed parsed, VariableTree second, SwitchTree choice, IdentifierTree returned) {
        String name = second.getName().toString();
        Set<String> early = new HashSet<>();
        List<ReturnTree> returns = new ArrayList<>();
        List<IdentifierTree> uses = new ArrayList<>();
        new TreeScanner<Void, Void>() {
            @Override public Void visitReturn(ReturnTree node, Void unused) {
                early.add(node.getExpression() != null && SourceForms.bare(node.getExpression()) instanceof IdentifierTree local
                        ? local.getName().toString() : "");
                returns.add(node);
                return null;
            }

            @Override public Void visitIdentifier(IdentifierTree node, Void unused) {
                if (node.getName().contentEquals(name)) {
                    uses.add(node);
                }
                return null;
            }

            @Override public Void visitLambdaExpression(LambdaExpressionTree node, Void unused) {
                early.add("");
                return null;
            }

            @Override public Void visitClass(ClassTree node, Void unused) {
                early.add("");
                return null;
            }
        }.scan(choice, null);
        early.remove(name);
        if (early.size() != 1 || early.contains("")) {
            return;
        }
        List<Object[]> edits = new ArrayList<>();
        Set<ReturnTree> left = new HashSet<>();
        leave(parsed, choice, edits, left);
        if (left.size() != returns.size()) {
            return;
        }
        String first = early.iterator().next();
        int from = parsed.start(second);
        int to = parsed.start(choice);
        edits.add(new Object[] {from, to, ""});
        for (IdentifierTree use : uses) {
            edits.add(new Object[] {parsed.start(use), parsed.end(use), first});
        }
        edits.add(new Object[] {parsed.start(returned), parsed.end(returned), first});
        parsed.edits.addAll(edits);
    }

    /** Turns the returns that end a case of the switch into breaks; a switch that ends a case is left the same way and the case then by a break of its own. */
    private static void leave(SourceForms.Parsed parsed, SwitchTree choice, List<Object[]> edits, Set<ReturnTree> left) {
        for (CaseTree one : choice.getCases()) {
            List<? extends StatementTree> statements = one.getStatements();
            if (statements != null && !statements.isEmpty()) {
                leaveAt(parsed, statements.get(statements.size() - 1), edits, left);
            }
        }
    }

    private static void leaveAt(SourceForms.Parsed parsed, StatementTree statement, List<Object[]> edits, Set<ReturnTree> left) {
        if (statement instanceof ReturnTree early) {
            edits.add(new Object[] {parsed.start(early), parsed.end(early), "break;"});
            left.add(early);
        } else if (statement instanceof BlockTree block && !block.getStatements().isEmpty()) {
            leaveAt(parsed, block.getStatements().get(block.getStatements().size() - 1), edits, left);
        } else if (statement instanceof IfTree choice) {
            leaveAt(parsed, choice.getThenStatement(), edits, left);
            if (choice.getElseStatement() != null) {
                leaveAt(parsed, choice.getElseStatement(), edits, left);
            }
        } else if (statement instanceof SwitchTree inner) {
            int before = left.size();
            leave(parsed, inner, edits, left);
            if (left.size() > before) {
                int end = parsed.end(inner);
                edits.add(new Object[] {end, end, "\n" + SourceForms.indent(parsed.text, parsed.start(inner)) + "break;"});
            }
        }
    }
}
