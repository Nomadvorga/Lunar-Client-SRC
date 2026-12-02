package lunardeobf;

import com.sun.source.tree.BinaryTree;
import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.Tree;
import com.sun.source.util.TreeScanner;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * {@code handle != 0L} for an {@code Object handle}: the original compared two references,
 * {@code handle != Long.valueOf(0L)}, and the decompiler took the boxing for one javac adds.
 * javac has no such comparison of an Object with a primitive, so the box is written out.
 */
final class BoxedTests {
    private static final Pattern OPERANDS = Pattern.compile(
            "^bad operand types for binary operator '[!=]='\\s+first type:\\s+([\\w.$]+)\\s+second type:\\s+([\\w.$]+)\\s*$");
    private static final Map<String, String> BOXES = Map.of("int", "Integer", "long", "Long", "boolean", "Boolean", "double", "Double",
            "float", "Float", "char", "Character", "byte", "Byte", "short", "Short");

    private BoxedTests() {
    }

    /** Rewrites {@code source} in place. False when javac rejected no such comparison. */
    static boolean apply(Path source, CompilePool.Outcome outcome) {
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            String mended = boxed(text, outcome);
            if (mended == null || mended.equals(text)) {
                return false;
            }
            Files.writeString(source, mended, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }

    static String boxed(String text, CompilePool.Outcome outcome) {
        SourceForms.Parsed parsed = null;
        for (String[] d : outcome.diagnostics) {
            Matcher operands = d[0].equals("compiler.err.operator.cant.be.applied.1") && d.length > 3 && d[3] != null
                    ? OPERANDS.matcher(d[3].trim()) : null;
            if (operands == null || !operands.matches() || BOXES.containsKey(operands.group(1)) == BOXES.containsKey(operands.group(2))) {
                continue;
            }
            boolean first = BOXES.containsKey(operands.group(1));
            String box = BOXES.get(operands.group(first ? 1 : 2));
            parsed = parsed != null ? parsed : SourceForms.parse(text);
            if (parsed == null) {
                return null;
            }
            SourceForms.Parsed in = parsed;
            int place = Integer.parseInt(d[1]);
            BinaryTree[] tested = new BinaryTree[1];
            new TreeScanner<Void, Void>() {
                @Override public Void visitBinary(BinaryTree node, Void unused) {
                    if ((node.getKind() == Tree.Kind.EQUAL_TO || node.getKind() == Tree.Kind.NOT_EQUAL_TO) && in.start(node) <= place
                            && place < in.end(node) && (tested[0] == null || in.end(node) - in.start(node) < in.end(tested[0]) - in.start(tested[0]))) {
                        tested[0] = node;
                    }
                    return super.visitBinary(node, unused);
                }
            }.scan(parsed.unit, null);
            if (tested[0] != null) {
                ExpressionTree value = first ? tested[0].getLeftOperand() : tested[0].getRightOperand();
                parsed.edits.add(new Object[] {parsed.start(value), parsed.end(value), box + ".valueOf(" + parsed.text(value) + ")"});
            }
        }
        return parsed == null ? null : parsed.result();
    }
}
