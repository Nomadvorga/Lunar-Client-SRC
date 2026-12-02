package lunardeobf;

import com.sun.source.tree.CompoundAssignmentTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.MethodTree;
import com.sun.source.tree.PrimitiveTypeTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.UnaryTree;
import com.sun.source.tree.VariableTree;
import com.sun.source.util.TreeScanner;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.lang.model.type.TypeKind;

/**
 * {@link LocalTypes#widen} for one local: {@code byte n = 0; .. n += 2;} as {@code int n = 0;}
 * for the local counted at the place where the compiled code leaves the original's. Widening
 * every such local of a source at once also widens the ones that are rightly small.
 */
final class CountedLocals {
    private CountedLocals() {
    }

    static String widen(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = ranges == null || ranges.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitMethod(MethodTree node, Void unused) {
                Set<String> counted = new HashSet<>();
                new TreeScanner<Void, Void>() {
                    @Override public Void visitCompoundAssignment(CompoundAssignmentTree step, Void unused) {
                        if (step.getVariable() instanceof IdentifierTree local && parsed.within(step, ranges)) {
                            counted.add(local.getName().toString());
                        }
                        return super.visitCompoundAssignment(step, unused);
                    }

                    @Override public Void visitUnary(UnaryTree step, Void unused) {
                        Tree.Kind kind = step.getKind();
                        if ((kind == Tree.Kind.POSTFIX_INCREMENT || kind == Tree.Kind.POSTFIX_DECREMENT || kind == Tree.Kind.PREFIX_INCREMENT
                                || kind == Tree.Kind.PREFIX_DECREMENT) && step.getExpression() instanceof IdentifierTree local
                                && parsed.within(step, ranges)) {
                            counted.add(local.getName().toString());
                        }
                        return super.visitUnary(step, unused);
                    }
                }.scan(node.getBody(), null);
                if (!counted.isEmpty()) {
                    new TreeScanner<Void, Void>() {
                        @Override public Void visitVariable(VariableTree local, Void unused) {
                            TypeKind kind = local.getType() instanceof PrimitiveTypeTree primitive ? primitive.getPrimitiveTypeKind() : null;
                            if ((kind == TypeKind.BYTE || kind == TypeKind.SHORT || kind == TypeKind.CHAR)
                                    && counted.contains(local.getName().toString())) {
                                parsed.edits.add(new Object[] {parsed.start(local.getType()), parsed.end(local.getType()), "int"});
                            }
                            return super.visitVariable(local, unused);
                        }
                    }.scan(node.getBody(), null);
                }
                return super.visitMethod(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }
}
