package lunardeobf;

import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.MethodInvocationTree;
import com.sun.source.tree.MethodTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.TypeCastTree;
import com.sun.source.util.TreeScanner;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.function.ToIntFunction;

/**
 * {@code Box.<S, T>unbox(value)} where javac rejects the written type arguments or what follows
 * from them: a decompiler that cannot work out the type arguments of a generic call writes the
 * names of the called method's own type parameters, or raw types, which mean nothing (or
 * something else) at the call. Type arguments leave no trace in the instructions, so the call
 * goes back to being inferred. The same decompiler casts to such a name, {@code (S)value}, in
 * static code where the type variable {@code S} of the class does not exist; that cast goes too.
 */
final class Witnesses {
    private Witnesses() {
    }

    /**
     * Rewrites {@code source} in place. False when no error is in a method with such a call.
     *
     * @param errors how many errors javac finds in a text, or null when it cannot be asked
     */
    static boolean apply(Path source, CompilePool.Outcome outcome, ToIntFunction<String> errors) {
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            String mended = inferred(text, outcome, errors);
            if (mended == null) {
                return false;
            }
            Files.writeString(source, mended, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }

    /**
     * The text without the type arguments of the calls in the methods javac found an error in,
     * when javac then finds fewer; otherwise without those javac found an error inside of. Null
     * when there is none.
     */
    static String inferred(String text, CompilePool.Outcome outcome, ToIntFunction<String> errors) {
        List<Integer> places = new ArrayList<>();
        // Where javac met a type variable of an instance in static code: nothing there can be of that type.
        List<Integer> unbound = new ArrayList<>();
        for (String[] d : outcome.diagnostics) {
            int start = Integer.parseInt(d[1]);
            if (start >= 0 && start <= text.length()) {
                places.add(start);
                if (d[0].equals("compiler.err.non-static.cant.be.ref")) {
                    unbound.add(start);
                }
            }
        }
        SourceForms.Parsed parsed = places.isEmpty() || !text.contains(".<") ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        // {start, end} of the type arguments with their brackets
        List<Object[]> rejected = new ArrayList<>();
        List<Object[]> near = new ArrayList<>();
        new TreeScanner<Void, Void>() {
            private boolean complained;

            @Override public Void visitMethod(MethodTree node, Void unused) {
                boolean outer = complained;
                complained = false;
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
                if (node.getType() instanceof IdentifierTree && from >= 0 && value > from && unbound.contains(parsed.start(node.getType()))) {
                    Object[] edit = {from, value, ""};
                    rejected.add(edit);
                    near.add(edit);
                }
                return super.visitTypeCast(node, unused);
            }

            @Override public Void visitMethodInvocation(MethodInvocationTree node, Void unused) {
                List<? extends Tree> arguments = node.getTypeArguments();
                if (!arguments.isEmpty()) {
                    int first = parsed.start(arguments.get(0));
                    int last = parsed.end(arguments.get(arguments.size() - 1));
                    int from = text.lastIndexOf('<', first);
                    int to = text.indexOf('>', last);
                    if (from >= 0 && to >= last && last > first && text.substring(from + 1, first).isBlank() && text.substring(last, to).isBlank()) {
                        Object[] edit = {from, to + 1, ""};
                        boolean inside = false;
                        for (int place : places) {
                            inside |= place > from && place < to;
                        }
                        if (inside) {
                            rejected.add(edit);
                        }
                        if (inside || complained) {
                            near.add(edit);
                        }
                    }
                }
                return super.visitMethodInvocation(node, unused);
            }
        }.scan(parsed.unit, null);
        if (errors != null && near.size() > rejected.size()) {
            parsed.edits.addAll(near);
            String all = parsed.result();
            int before = errors.applyAsInt(text);
            int after = all == null || before < 0 ? -1 : errors.applyAsInt(all);
            if (after >= 0 && after < before) {
                return all;
            }
            parsed.edits.clear();
        }
        parsed.edits.addAll(rejected);
        return parsed.result();
    }
}
