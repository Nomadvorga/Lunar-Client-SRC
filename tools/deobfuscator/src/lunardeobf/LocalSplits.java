package lunardeobf;

import com.sun.source.tree.AssignmentTree;
import com.sun.source.tree.BlockTree;
import com.sun.source.tree.ExpressionStatementTree;
import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.MethodTree;
import com.sun.source.tree.PrimitiveTypeTree;
import com.sun.source.tree.StatementTree;
import com.sun.source.tree.TypeCastTree;
import com.sun.source.tree.VariableTree;
import com.sun.source.util.TreeScanner;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Two locals of the original that a decompiler made one of because they share a slot:
 * {@code int n; .. n = s.charAt(i); .. "'" + (char)n} for a {@code char} that the original
 * declared where it is set, or {@code v = (T)read();} for an {@code Object} declared there. At
 * the place where the compiled code leaves the original's, the last store into such a local
 * becomes the declaration of a local of its own for the rest of the block, of the type the
 * local is narrowed to there or, for a value that loses its cast, an Object. Like {@link SourceForms}, the method returns null when it has nothing to change.
 */
final class LocalSplits {
    private LocalSplits() {
    }

    /** @param bare the stored value loses the cast it stands under */
    static String apart(String text, List<int[]> ranges, boolean bare) {
        SourceForms.Parsed parsed = ranges == null || ranges.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitMethod(MethodTree method, Void unused) {
                if (method.getBody() == null) {
                    return null;
                }
                // The locals stored or narrowed at the place.
                Map<String, String> names = new HashMap<>();
                Set<String> declared = new HashSet<>();
                int[] place = {-1};
                new TreeScanner<Void, Void>() {
                    @Override public Void visitExpressionStatement(ExpressionStatementTree node, Void ignored) {
                        if (node.getExpression() instanceof AssignmentTree stored && stored.getVariable() instanceof IdentifierTree local
                                && parsed.within(node, ranges)) {
                            names.putIfAbsent(local.getName().toString(), "");
                            place[0] = Math.max(place[0], parsed.end(node));
                        }
                        return super.visitExpressionStatement(node, ignored);
                    }

                    @Override public Void visitTypeCast(TypeCastTree node, Void ignored) {
                        if (node.getType() instanceof PrimitiveTypeTree && SourceForms.bare(node.getExpression()) instanceof IdentifierTree local
                                && parsed.within(node, ranges)) {
                            names.put(local.getName().toString(), parsed.text(node.getType()));
                            place[0] = Math.max(place[0], parsed.end(node));
                        }
                        return super.visitTypeCast(node, ignored);
                    }

                    @Override public Void visitVariable(VariableTree node, Void ignored) {
                        declared.add(node.getName().toString());
                        return super.visitVariable(node, ignored);
                    }
                }.scan(method.getBody(), null);
                for (Map.Entry<String, String> name : names.entrySet()) {
                    String fresh = name.getKey() + "Split";
                    // A value without its cast is an Object as far as the source can tell.
                    String type = bare ? "Object" : name.getValue();
                    if (declared.contains(name.getKey()) && !declared.contains(fresh) && !type.isEmpty()) {
                        split(parsed, method.getBody(), name.getKey(), fresh, type, place[0], bare);
                    }
                }
                return null;
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    private static void split(SourceForms.Parsed parsed, BlockTree body, String name, String fresh, String type, int place, boolean bare) {
        // {block, index of the store in it}
        Object[] last = new Object[2];
        new TreeScanner<Void, Void>() {
            @Override public Void visitBlock(BlockTree node, Void unused) {
                List<? extends StatementTree> statements = node.getStatements();
                for (int i = 0; i < statements.size(); i++) {
                    if (statements.get(i) instanceof ExpressionStatementTree whole && whole.getExpression() instanceof AssignmentTree stored
                            && stored.getVariable() instanceof IdentifierTree local && local.getName().contentEquals(name)
                            && parsed.start(whole) < place
                            && (last[0] == null || parsed.start(whole) > parsed.start(((BlockTree) last[0]).getStatements().get((Integer) last[1])))) {
                        last[0] = node;
                        last[1] = i;
                    }
                }
                return super.visitBlock(node, unused);
            }
        }.scan(body, null);
        if (last[0] == null) {
            return;
        }
        List<? extends StatementTree> statements = ((BlockTree) last[0]).getStatements();
        int at = (Integer) last[1];
        AssignmentTree stored = (AssignmentTree) ((ExpressionStatementTree) statements.get(at)).getExpression();
        ExpressionTree value = stored.getExpression();
        if (bare) {
            if (!(SourceForms.bare(value) instanceof TypeCastTree cast)) {
                return;
            }
            value = cast.getExpression();
        }
        parsed.edits.add(new Object[] {parsed.start(statements.get(at)), parsed.end(statements.get(at)), type + " " + fresh + " = " + parsed.text(value) + ";"});
        for (int i = at + 1; i < statements.size(); i++) {
            new TreeScanner<Void, Void>() {
                @Override public Void visitIdentifier(IdentifierTree node, Void unused) {
                    if (node.getName().contentEquals(name)) {
                        parsed.edits.add(new Object[] {parsed.start(node), parsed.end(node), fresh});
                    }
                    return null;
                }
            }.scan(statements.get(i), null);
        }
    }
}
