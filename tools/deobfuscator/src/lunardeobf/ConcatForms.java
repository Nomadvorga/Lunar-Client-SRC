package lunardeobf;

import com.sun.source.tree.BinaryTree;
import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.LiteralTree;
import com.sun.source.tree.MemberSelectTree;
import com.sun.source.tree.Tree;
import com.sun.source.util.TreeScanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.TypeInsnNode;

/**
 * Puts back what a decompiler takes out of the parts of a string concatenation: the
 * {@code String.valueOf(x)} of the later ones, {@code "left:" + String.valueOf(x) + "px;top:" + String.valueOf(y)},
 * with which the builder is given a String and not the value itself, and the cast of a char to its number.
 */
final class ConcatForms {
    private ConcatForms() {
    }

    /**
     * Where a method parts at a {@code String.valueOf} that the original hands to a
     * StringBuilder: the parts of the concatenation at that line are wrapped as the original's
     * appends from there to {@code toString()} show, counted from the end.
     *
     * @param files the compiled classes with their line numbers
     * @return the mended source, or null when no parting place shows this
     */
    static String valueOf(String text, Map<String, ClassNode> originals, ClassDiff.Result result, Map<String, byte[]> files) {
        return refine(text, originals, result, files, false);
    }

    /**
     * Where a method parts at an {@code append(int)} of the original's StringBuilder: the parts
     * of the concatenation that the original appends as an int are cast to it,
     * {@code "'" + c + "' (" + (int)c + ")"}, which for a char is the number and not the letter.
     *
     * @param files the compiled classes with their line numbers
     * @return the mended source, or null when no parting place shows this
     */
    static String asInt(String text, Map<String, ClassNode> originals, ClassDiff.Result result, Map<String, byte[]> files) {
        return refine(text, originals, result, files, true);
    }

    private static String refine(String text, Map<String, ClassNode> originals, ClassDiff.Result result, Map<String, byte[]> files,
            boolean ints) {
        SourceForms.Parsed parsed = null;
        for (Partings.Place place : Partings.of(text, originals, result, files)) {
            List<AbstractInsnNode> code = place.code();
            if (!(code.get(place.from()) instanceof MethodInsnNode made && (ints ? appends(made) && made.desc.startsWith("(I)") : wraps(made)))) {
                continue;
            }
            // Whether each append from the parting to toString() takes what is looked for.
            List<Boolean> wrapped = new ArrayList<>();
            boolean whole = false;
            for (int at = place.from(); at < code.size() && !whole; at++) {
                AbstractInsnNode insn = code.get(at);
                if (insn instanceof TypeInsnNode fresh && fresh.getOpcode() == Opcodes.NEW && fresh.desc.equals("java/lang/StringBuilder")) {
                    break;
                }
                if (insn instanceof MethodInsnNode call && appends(call)) {
                    wrapped.add(ints ? call.desc.startsWith("(I)") : at > 0 && code.get(at - 1) instanceof MethodInsnNode before && wraps(before));
                }
                whole = insn instanceof MethodInsnNode call && call.owner.equals("java/lang/StringBuilder") && call.name.equals("toString");
            }
            if (!whole || wrapped.isEmpty()) {
                continue;
            }
            parsed = parsed != null ? parsed : SourceForms.parse(text);
            if (parsed == null) {
                return null;
            }
            SourceForms.Parsed source = parsed;
            new TreeScanner<Void, Void>() {
                @Override public Void visitBinary(BinaryTree node, Void unused) {
                    if (node.getKind() != Tree.Kind.PLUS || !source.within(node, place.line())) {
                        return super.visitBinary(node, unused);
                    }
                    List<ExpressionTree> parts = new ArrayList<>();
                    ExpressionTree rest = node;
                    while (rest instanceof BinaryTree sum && sum.getKind() == Tree.Kind.PLUS) {
                        parts.add(0, sum.getRightOperand());
                        rest = sum.getLeftOperand();
                    }
                    parts.add(0, rest);
                    for (int i = 0; i < wrapped.size() && i < parts.size() - 1; i++) {
                        ExpressionTree part = parts.get(parts.size() - 1 - i);
                        if (!wrapped.get(wrapped.size() - 1 - i) || part instanceof LiteralTree) {
                            continue;
                        }
                        if (ints && (part instanceof IdentifierTree || part instanceof MemberSelectTree)) {
                            source.edits.add(new Object[] {source.start(part), source.start(part), "(int)"});
                        } else if (!ints && !source.text(part).startsWith("String.valueOf(")) {
                            source.edits.add(new Object[] {source.start(part), source.end(part), "String.valueOf(" + source.text(part) + ")"});
                        }
                    }
                    for (ExpressionTree part : parts) {
                        scan(part, unused);
                    }
                    return null;
                }
            }.scan(parsed.unit, null);
        }
        return parsed == null ? null : parsed.result();
    }

    private static boolean appends(MethodInsnNode call) {
        return call.owner.equals("java/lang/StringBuilder") && call.name.equals("append");
    }

    private static boolean wraps(MethodInsnNode call) {
        return call.getOpcode() == Opcodes.INVOKESTATIC && call.owner.equals("java/lang/String") && call.name.equals("valueOf");
    }
}
