package lunardeobf;

import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.MethodInvocationTree;
import com.sun.source.tree.MethodTree;
import com.sun.source.tree.ParameterizedTypeTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.TypeCastTree;
import com.sun.source.tree.TypeParameterTree;
import com.sun.source.util.TreeScanner;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * The methods javac rejects, written the way generic code usually is: without casts to type
 * variables and to types with arguments, and without written type arguments on calls. A
 * decompiler adds those where it lost track of a generic type, and one wrong guess then stands
 * in the way of everything javac would infer around it. None of them leaves an instruction
 * behind unless the erased type changes, which the comparison shows.
 */
final class Uncast {
    private Uncast() {
    }

    /** The text with the methods javac found an error in left to inference; null when that changes nothing. */
    static String bare(String text, CompilePool.Outcome outcome) {
        List<Integer> places = new ArrayList<>();
        for (String[] d : outcome.diagnostics) {
            int start = Integer.parseInt(d[1]);
            if (start >= 0 && start <= text.length()) {
                places.add(start);
            }
        }
        SourceForms.Parsed parsed = places.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        Set<String> variables = new HashSet<>();
        new TreeScanner<Void, Void>() {
            @Override public Void visitTypeParameter(TypeParameterTree node, Void unused) {
                variables.add(node.getName().toString());
                return super.visitTypeParameter(node, unused);
            }
        }.scan(parsed.unit, null);
        new TreeScanner<Void, Void>() {
            private boolean complained;

            @Override public Void visitMethod(MethodTree node, Void unused) {
                boolean outer = complained;
                for (int place : places) {
                    complained |= place >= parsed.start(node) && place <= parsed.end(node);
                }
                super.visitMethod(node, unused);
                complained = outer;
                return null;
            }

            @Override public Void visitTypeCast(TypeCastTree node, Void unused) {
                int from = parsed.start(node);
                int value = parsed.start(node.getExpression());
                Tree type = node.getType();
                if (complained && from >= 0 && value > from && (type instanceof ParameterizedTypeTree
                        || type instanceof IdentifierTree named && variables.contains(named.getName().toString()))) {
                    parsed.edits.add(new Object[] {from, value, ""});
                }
                return super.visitTypeCast(node, unused);
            }

            @Override public Void visitMethodInvocation(MethodInvocationTree node, Void unused) {
                List<? extends Tree> arguments = node.getTypeArguments();
                if (complained && !arguments.isEmpty()) {
                    int first = parsed.start(arguments.get(0));
                    int last = parsed.end(arguments.get(arguments.size() - 1));
                    int from = text.lastIndexOf('<', first);
                    int to = text.indexOf('>', last);
                    if (from >= 0 && to >= last && last > first && text.substring(from + 1, first).isBlank() && text.substring(last, to).isBlank()) {
                        parsed.edits.add(new Object[] {from, to + 1, ""});
                    }
                }
                return super.visitMethodInvocation(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }
}
