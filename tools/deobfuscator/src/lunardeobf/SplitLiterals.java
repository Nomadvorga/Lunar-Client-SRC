package lunardeobf;

import com.sun.source.tree.BinaryTree;
import com.sun.source.tree.LiteralTree;
import com.sun.source.tree.Tree;
import com.sun.source.util.TreeScanner;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodNode;

/**
 * {@code name + " was given but " + "is not known"}: an old javac appends text written in pieces
 * behind a value piece by piece. A decompiler prints the pieces as one literal, and a newer javac
 * joins two literals that follow each other already when it reads them, unless the first stands
 * inside parentheses: {@code (name + " was given but ") + "is not known"}.
 */
final class SplitLiterals {
    private SplitLiterals() {
    }

    /**
     * Writes a literal behind a {@code +} at the given ranges that the original does not load as
     * the constants it does load, and keeps two literals that follow each other apart.
     */
    static String split(String text, List<int[]> ranges, Map<String, ClassNode> originals) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || ranges.isEmpty()) {
            return null;
        }
        Set<String> loaded = new HashSet<>();
        for (ClassNode node : originals.values()) {
            for (MethodNode method : node.methods) {
                for (AbstractInsnNode insn : method.instructions) {
                    if (insn instanceof LdcInsnNode constant && constant.cst instanceof String value && !value.isEmpty()) {
                        loaded.add(value);
                    }
                }
            }
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitBinary(BinaryTree node, Void unused) {
                if (node.getKind() == Tree.Kind.PLUS && node.getRightOperand() instanceof LiteralTree literal
                        && literal.getValue() instanceof String value && parsed.within(literal, ranges)) {
                    List<String> pieces = new ArrayList<>();
                    int start = parsed.start(node.getLeftOperand());
                    if (!loaded.contains(value) && pieces(value, 0, loaded, pieces)) {
                        StringBuilder joined = new StringBuilder();
                        for (int i = 0; i < pieces.size(); i++) {
                            joined.append(i == 0 ? "" : ") + ").append(quoted(pieces.get(i)));
                            if (i > 0) {
                                parsed.edits.add(new Object[] {start, start, "("});
                            }
                        }
                        parsed.edits.add(new Object[] {parsed.start(literal), parsed.end(literal), joined.toString()});
                    } else if (node.getLeftOperand() instanceof BinaryTree before && before.getKind() == Tree.Kind.PLUS
                            && before.getRightOperand() instanceof LiteralTree first && first.getValue() instanceof String) {
                        parsed.edits.add(new Object[] {start, start, "("});
                        parsed.edits.add(new Object[] {parsed.end(before), parsed.end(before), ")"});
                    }
                }
                return super.visitBinary(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    private static boolean pieces(String value, int from, Set<String> loaded, List<String> out) {
        if (from == value.length()) {
            return out.size() > 1;
        }
        for (int end = value.length(); end > from; end--) {
            if (loaded.contains(value.substring(from, end))) {
                out.add(value.substring(from, end));
                if (pieces(value, end, loaded, out)) {
                    return true;
                }
                out.remove(out.size() - 1);
            }
        }
        return false;
    }

    static String quoted(String value) {
        StringBuilder out = new StringBuilder("\"");
        for (char c : value.toCharArray()) {
            switch (c) {
                case '"' -> out.append("\\\"");
                case '\\' -> out.append("\\\\");
                case '\n' -> out.append("\\n");
                case '\r' -> out.append("\\r");
                case '\t' -> out.append("\\t");
                default -> out.append(c >= ' ' && c < 127 ? String.valueOf(c) : String.format("\\u%04x", (int) c));
            }
        }
        return out.append('"').toString();
    }
}
