package lunardeobf;

import com.sun.source.tree.BinaryTree;
import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.MemberSelectTree;
import com.sun.source.tree.MethodInvocationTree;
import com.sun.source.tree.ParenthesizedTree;
import com.sun.source.tree.Tree;
import com.sun.source.util.TreeScanner;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * For {@code a == b} between two types javac knows to be unrelated, {@code Class<Number>} and
 * {@code Class<BigDecimal>}: the original compared them through a wider type that left no trace
 * in the code, so the left side is compared as an Object, {@code (Object)a == b}.
 */
final class Incomparable {
    private Incomparable() {
    }

    /** Rewrites {@code source} in place. False when javac found no such comparison. */
    static boolean apply(Path source, CompilePool.Outcome outcome) {
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            String mended = widened(text, outcome);
            if (mended == null) {
                return false;
            }
            Files.writeString(source, mended, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }

    static String widened(String text, CompilePool.Outcome outcome) {
        List<Integer> places = new ArrayList<>();
        for (String[] d : outcome.diagnostics) {
            if (d[0].equals("compiler.err.incomparable.types")) {
                places.add(Integer.parseInt(d[1]));
            }
        }
        SourceForms.Parsed parsed = places.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitBinary(BinaryTree node, Void unused) {
                ExpressionTree left = node.getLeftOperand();
                if ((node.getKind() == Tree.Kind.EQUAL_TO || node.getKind() == Tree.Kind.NOT_EQUAL_TO) && places.contains(parsed.start(node))) {
                    boolean plain = left instanceof IdentifierTree || left instanceof MemberSelectTree || left instanceof MethodInvocationTree
                            || left instanceof ParenthesizedTree;
                    parsed.edits.add(new Object[] {parsed.start(left), parsed.end(left),
                            "(Object)" + (plain ? parsed.text(left) : "(" + parsed.text(left) + ")")});
                }
                return super.visitBinary(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }
}
