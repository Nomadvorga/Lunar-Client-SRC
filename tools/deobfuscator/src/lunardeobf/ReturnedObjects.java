package lunardeobf;

import com.sun.source.tree.ClassTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.LambdaExpressionTree;
import com.sun.source.tree.MethodTree;
import com.sun.source.tree.PrimitiveTypeTree;
import com.sun.source.tree.ReturnTree;
import com.sun.source.tree.TypeCastTree;
import com.sun.source.tree.VariableTree;
import com.sun.source.util.TreeScanner;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A local that is returned through a cast the compiler makes no check for. Like {@link SourceForms},
 * the method rewrites only at the given ranges and returns null when it has nothing to change.
 */
final class ReturnedObjects {
    private ReturnedObjects() {
    }

    /**
     * {@code Number v; .. return (K)v;} with {@code Object v}: for a {@code K} whose bound the
     * local's class already meets javac checks nothing, so where the original checks the returned
     * value the local was declared wider than a decompiler reads from what is stored in it.
     */
    static String widened(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = ranges == null || ranges.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        new TreeScanner<Void, Map<String, VariableTree>>() {
            @Override public Void visitMethod(MethodTree node, Map<String, VariableTree> locals) {
                Map<String, VariableTree> own = new HashMap<>();
                if (node.getBody() != null) {
                    new TreeScanner<Void, Void>() {
                        @Override public Void visitVariable(VariableTree variable, Void unused) {
                            // A name declared twice is two locals, and which one is returned is not looked into.
                            own.merge(variable.getName().toString(), variable, (a, b) -> null);
                            return super.visitVariable(variable, unused);
                        }

                        @Override public Void visitClass(ClassTree inner, Void unused) {
                            return null;
                        }

                        @Override public Void visitLambdaExpression(LambdaExpressionTree lambda, Void unused) {
                            return null;
                        }
                    }.scan(node.getBody(), null);
                }
                return super.visitMethod(node, own);
            }

            @Override public Void visitLambdaExpression(LambdaExpressionTree node, Map<String, VariableTree> locals) {
                return super.visitLambdaExpression(node, null);
            }

            @Override public Void visitReturn(ReturnTree node, Map<String, VariableTree> locals) {
                if (locals != null && node.getExpression() instanceof TypeCastTree cast && cast.getExpression() instanceof IdentifierTree local
                        && locals.get(local.getName().toString()) != null && parsed.within(node, ranges)) {
                    VariableTree declared = locals.get(local.getName().toString());
                    if (declared.getType() != null && !(declared.getType() instanceof PrimitiveTypeTree)
                            && !parsed.text(declared.getType()).equals("Object") && !parsed.text(declared.getType()).equals("var")) {
                        parsed.edits.add(new Object[] {parsed.start(declared.getType()), parsed.end(declared.getType()), "Object"});
                    }
                }
                return super.visitReturn(node, locals);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }
}
