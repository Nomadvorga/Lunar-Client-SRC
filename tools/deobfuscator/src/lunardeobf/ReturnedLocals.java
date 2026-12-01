package lunardeobf;

import com.sun.source.tree.BlockTree;
import com.sun.source.tree.ClassTree;
import com.sun.source.tree.CompilationUnitTree;
import com.sun.source.tree.ConditionalExpressionTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.LambdaExpressionTree;
import com.sun.source.tree.MemberSelectTree;
import com.sun.source.tree.MethodTree;
import com.sun.source.tree.ParameterizedTypeTree;
import com.sun.source.tree.ParenthesizedTree;
import com.sun.source.tree.ReturnTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.VariableTree;
import com.sun.source.util.JavacTask;
import com.sun.source.util.SourcePositions;
import com.sun.source.util.TreePathScanner;
import com.sun.source.util.TreeScanner;
import com.sun.source.util.Trees;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaFileObject;
import javax.tools.SimpleJavaFileObject;
import javax.tools.ToolProvider;

/**
 * Gives a raw local that a method returns the type the method is declared to return:
 * {@code Future f = ..; f.whenComplete((a, b) -> ..); return f;} in a method that returns
 * {@code Future<V>}. Where the value itself comes out raw (an unchecked call) nothing else in the
 * method says what the type arguments were, and a lambda handed to a method of the raw local
 * compiles into a method of other parameter types.
 */
final class ReturnedLocals {
    private ReturnedLocals() {
    }

    /**
     * @param ranges the stretches ({start, end} each) of the methods to look at
     * @return the source with those locals typed, or null when there is none
     */
    static String refine(String text, List<int[]> ranges) {
        if (ranges.isEmpty()) {
            return null;
        }
        JavaFileObject file = new SimpleJavaFileObject(URI.create("string:///Unit.java"), JavaFileObject.Kind.SOURCE) {
            @Override public CharSequence getCharContent(boolean ignoreEncodingErrors) {
                return text;
            }
        };
        // A diagnostic listener is what makes javac record end positions.
        DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
        // {start, end, type}
        List<Object[]> edits = new ArrayList<>();
        try {
            JavacTask task = (JavacTask) ToolProvider.getSystemJavaCompiler()
                    .getTask(null, null, diagnostics, List.of("-proc:none"), null, List.of(file));
            SourcePositions positions = Trees.instance(task).getSourcePositions();
            for (CompilationUnitTree unit : task.parse()) {
                new TreeScanner<Void, Void>() {
                    @Override public Void visitMethod(MethodTree method, Void unused) {
                        int start = (int) positions.getStartPosition(unit, method);
                        int end = (int) positions.getEndPosition(unit, method);
                        boolean wanted = false;
                        for (int[] range : ranges) {
                            wanted |= start >= range[0] && end <= range[1];
                        }
                        if (wanted && method.getBody() != null && method.getReturnType() instanceof ParameterizedTypeTree returned) {
                            int from = (int) positions.getStartPosition(unit, returned);
                            int to = (int) positions.getEndPosition(unit, returned);
                            int base = (int) positions.getEndPosition(unit, returned.getType());
                            if (from >= 0 && from < base && base < to) {
                                type(text, unit, positions, method.getBody(), text.substring(from, base), text.substring(from, to), edits);
                            }
                        }
                        return super.visitMethod(method, unused);
                    }
                }.scan(unit, null);
            }
        } catch (IOException | RuntimeException e) {
            return null;
        }
        if (edits.isEmpty()) {
            return null;
        }
        edits.sort((a, b) -> Integer.compare((int) b[0], (int) a[0]));
        StringBuilder out = new StringBuilder(text);
        for (Object[] edit : edits) {
            out.replace((int) edit[0], (int) edit[1], (String) edit[2]);
        }
        return out.toString();
    }

    /** The variables an expression is the value of: itself, or the arms of a choice. */
    private static void named(Tree value, Set<String> names) {
        if (value instanceof IdentifierTree name) {
            names.add(name.getName().toString());
        } else if (value instanceof ParenthesizedTree wrapped) {
            named(wrapped.getExpression(), names);
        } else if (value instanceof ConditionalExpressionTree choice) {
            named(choice.getTrueExpression(), names);
            named(choice.getFalseExpression(), names);
        }
    }

    private static void type(String text, CompilationUnitTree unit, SourcePositions positions, BlockTree body, String raw, String full,
            List<Object[]> edits) {
        // What the method itself returns: a lambda or a class inside it returns for itself.
        Set<String> returned = new HashSet<>();
        new TreeScanner<Void, Void>() {
            @Override public Void visitReturn(ReturnTree node, Void unused) {
                named(node.getExpression(), returned);
                return super.visitReturn(node, unused);
            }

            @Override public Void visitLambdaExpression(LambdaExpressionTree node, Void unused) {
                return null;
            }

            @Override public Void visitClass(ClassTree node, Void unused) {
                return null;
            }
        }.scan(body, null);
        new TreePathScanner<Void, Void>() {
            @Override public Void visitVariable(VariableTree variable, Void unused) {
                Tree declared = variable.getType();
                if (getCurrentPath().getParentPath().getLeaf() instanceof BlockTree && returned.contains(variable.getName().toString())
                        && (declared instanceof IdentifierTree || declared instanceof MemberSelectTree)) {
                    int start = (int) positions.getStartPosition(unit, declared);
                    int end = (int) positions.getEndPosition(unit, declared);
                    if (start >= 0 && end > start && text.substring(start, end).equals(raw)) {
                        edits.add(new Object[] {start, end, full});
                    }
                }
                return super.visitVariable(variable, unused);
            }

            @Override public Void visitLambdaExpression(LambdaExpressionTree node, Void unused) {
                return null;
            }

            @Override public Void visitClass(ClassTree node, Void unused) {
                return null;
            }
        }.scan(new com.sun.source.util.TreePath(new com.sun.source.util.TreePath(unit), body), null);
    }
}
