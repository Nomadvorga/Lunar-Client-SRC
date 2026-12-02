package lunardeobf;

import com.sun.source.tree.MemberReferenceTree;
import com.sun.source.tree.MemberSelectTree;
import com.sun.source.tree.MethodInvocationTree;
import com.sun.source.tree.NewArrayTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.TypeCastTree;
import com.sun.source.util.TreeScanner;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * {@code list.toArray(new T[0])} passed on as an argument, for a list without type arguments: the
 * call then gives an {@code Object[]} that no parameter takes. The original cast it to
 * {@code T[]}, visibly or through the list's type, and the array that is passed in names the type.
 * The same holds for {@code list.toArray(T[]::new)}.
 */
final class RawArrays {
    private RawArrays() {
    }

    /** Rewrites {@code source} in place. False when no error is about such a call. */
    static boolean apply(Path source, CompilePool.Outcome outcome) {
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            String mended = cast(text, outcome);
            if (mended == null) {
                return false;
            }
            Files.writeString(source, mended, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }

    /** The text with a cast on each such call in a line javac rejected an argument list in; null when there is none. */
    static String cast(String text, CompilePool.Outcome outcome) {
        SourceForms.Touching lines = new SourceForms.Touching();
        for (String[] d : outcome.diagnostics) {
            int start = Integer.parseInt(d[1]);
            if (d[3] != null && d[3].contains("java.lang.Object[]") && (d[0].startsWith("compiler.err.cant.apply")
                    || d[0].equals("compiler.err.prob.found.req") && d[3].contains("inference variable"))
                    && start >= 0 && start <= text.length()) {
                int end = text.indexOf('\n', start);
                lines.add(new int[] {text.lastIndexOf('\n', Math.max(0, start - 1)) + 1, end < 0 ? text.length() : end});
            }
        }
        SourceForms.Parsed parsed = lines.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitTypeCast(TypeCastTree node, Void unused) {
                // A call that is cast already is left alone; what it is made of is looked at.
                return SourceForms.bare(node.getExpression()) instanceof MethodInvocationTree call ? super.visitMethodInvocation(call, unused)
                        : super.visitTypeCast(node, unused);
            }

            @Override public Void visitMethodInvocation(MethodInvocationTree node, Void unused) {
                if (node.getMethodSelect() instanceof MemberSelectTree select && select.getIdentifier().contentEquals("toArray")
                        && node.getArguments().size() == 1 && node.getArguments().get(0) instanceof NewArrayTree made
                        && made.getType() != null && parsed.within(node, lines)) {
                    int dimensions = made.getDimensions().size() + (made.getInitializers() != null ? 1 : 0);
                    for (Tree type = made.getType(); type instanceof com.sun.source.tree.ArrayTypeTree array; type = array.getType()) {
                        dimensions++;
                    }
                    Tree element = made.getType();
                    while (element instanceof com.sun.source.tree.ArrayTypeTree array) {
                        element = array.getType();
                    }
                    parsed.edits.add(new Object[] {parsed.start(node), parsed.end(node),
                            "((" + parsed.text(element) + "[]".repeat(dimensions) + ")" + parsed.text(node) + ")"});
                }
                made(node);
                return super.visitMethodInvocation(node, unused);
            }

            /** {@code raw.toArray(T[]::new)}: the array constructor names the type the same way. */
            private void made(MethodInvocationTree node) {
                if (node.getMethodSelect() instanceof MemberSelectTree select && select.getIdentifier().contentEquals("toArray")
                        && node.getArguments().size() == 1 && node.getArguments().get(0) instanceof MemberReferenceTree maker
                        && maker.getMode() == MemberReferenceTree.ReferenceMode.NEW && maker.getQualifierExpression() instanceof com.sun.source.tree.ArrayTypeTree type
                        && parsed.within(node, lines)) {
                    parsed.edits.add(new Object[] {parsed.start(node), parsed.end(node), "((" + parsed.text(type) + ")" + parsed.text(node) + ")"});
                }
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }
}
