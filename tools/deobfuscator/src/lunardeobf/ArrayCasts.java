package lunardeobf;

import com.sun.source.tree.ArrayTypeTree;
import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.LambdaExpressionTree;
import com.sun.source.tree.MemberSelectTree;
import com.sun.source.tree.MethodInvocationTree;
import com.sun.source.tree.MethodTree;
import com.sun.source.tree.ParenthesizedTree;
import com.sun.source.tree.ReturnTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.TypeCastTree;
import com.sun.source.util.TreePath;
import com.sun.source.util.TreePathScanner;
import java.util.List;

/**
 * Casts to array types by way of Object, which every javac checks exactly once. Like
 * {@link SourceForms}, every method rewrites only at the given ranges and returns null when it
 * has nothing to change.
 */
final class ArrayCasts {
    private ArrayCasts() {
    }

    /**
     * {@code (T[])value} as {@code (T[])(Object)value}: javac 8 checks an array cast of a value
     * of another type twice, the compilers before it once.
     */
    static String byObject(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = ranges == null || ranges.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        new TreePathScanner<Void, Void>() {
            @Override public Void visitTypeCast(TypeCastTree node, Void unused) {
                ExpressionTree value = node.getExpression();
                if (node.getType() instanceof ArrayTypeTree && !(SourceForms.bare(value) instanceof TypeCastTree) && parsed.within(node, ranges)) {
                    parsed.edits.add(new Object[] {parsed.start(value), parsed.end(value), "(Object)" + operand(parsed, value)});
                }
                return super.visitTypeCast(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /**
     * {@code return array;} as {@code return (T[])(Object)array;} in a method that returns
     * {@code T[]}: the original cast a value that was of that type already, and the compilers up
     * to javac 8 check such a cast, which a decompiler leaves out.
     */
    static String returned(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = ranges == null || ranges.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        new TreePathScanner<Void, Void>() {
            @Override public Void visitReturn(ReturnTree node, Void unused) {
                ExpressionTree value = node.getExpression();
                if (value != null && !(SourceForms.bare(value) instanceof TypeCastTree) && parsed.within(node, ranges)) {
                    for (TreePath at = getCurrentPath(); at != null && !(at.getLeaf() instanceof LambdaExpressionTree); at = at.getParentPath()) {
                        if (at.getLeaf() instanceof MethodTree method) {
                            Tree type = method.getReturnType();
                            if (type instanceof ArrayTypeTree) {
                                parsed.edits.add(new Object[] {parsed.start(value), parsed.end(value),
                                        "(" + parsed.text(type) + ")(Object)" + operand(parsed, value)});
                            }
                            break;
                        }
                    }
                }
                return super.visitReturn(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    private static String operand(SourceForms.Parsed parsed, ExpressionTree value) {
        boolean plain = value instanceof IdentifierTree || value instanceof MemberSelectTree || value instanceof MethodInvocationTree
                || value instanceof ParenthesizedTree || value instanceof com.sun.source.tree.LiteralTree;
        return plain ? parsed.text(value) : "(" + parsed.text(value) + ")";
    }
}
