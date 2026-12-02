package lunardeobf;

import com.sun.source.tree.BinaryTree;
import com.sun.source.tree.CompoundAssignmentTree;
import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.MemberSelectTree;
import com.sun.source.tree.MethodInvocationTree;
import com.sun.source.tree.MethodTree;
import com.sun.source.tree.ParenthesizedTree;
import com.sun.source.util.TreeScanner;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.Supplier;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;

/**
 * For {@code n + raw.get(k)}, an operator on a value the source knows only as an Object (an
 * element of a raw collection): the original checked the value as a box and unboxed it, so the
 * operand is cast to the one box class the original's method unboxes after a check,
 * {@code n + (Integer)raw.get(k)}; of several, to the box of the other operand's primitive type.
 */
final class UnboxedOperands {
    private UnboxedOperands() {
    }

    private static final Pattern REJECTED = Pattern.compile(
            "^bad operand types for binary operator '[^']+'\\s+first type:\\s+(\\S+)\\s+second type:\\s+(\\S+)\\s*$");
    private static final Map<String, String> BOXES = Map.of("int", "java/lang/Integer", "long", "java/lang/Long",
            "double", "java/lang/Double", "float", "java/lang/Float", "short", "java/lang/Short", "byte", "java/lang/Byte",
            "char", "java/lang/Character", "boolean", "java/lang/Boolean");

    /** Rewrites {@code source} in place. False when javac rejected no operator for an Object operand. */
    static boolean apply(Path source, CompilePool.Outcome outcome, Supplier<Map<String, ClassNode>> originals) {
        boolean rejected = false;
        for (String[] d : outcome.diagnostics) {
            rejected |= d[0].equals("compiler.err.operator.cant.be.applied.1") && d.length > 3 && d[3] != null && d[3].contains("java.lang.Object");
        }
        if (!rejected) {
            return false;
        }
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            String mended = cast(text, outcome, originals.get());
            if (mended == null) {
                return false;
            }
            Files.writeString(source, mended, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }

    static String cast(String text, CompilePool.Outcome outcome, Map<String, ClassNode> originals) {
        // {start, first type, second type}
        List<Object[]> places = new ArrayList<>();
        for (String[] d : outcome.diagnostics) {
            Matcher m = d[0].equals("compiler.err.operator.cant.be.applied.1") && d.length > 3 && d[3] != null ? REJECTED.matcher(d[3]) : null;
            if (m != null && m.find()) {
                places.add(new Object[] {Integer.parseInt(d[1]), m.group(1), m.group(2)});
            }
        }
        SourceForms.Parsed parsed = places.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            private String within;

            @Override public Void visitMethod(MethodTree node, Void unused) {
                String outer = within;
                within = node.getName().toString();
                super.visitMethod(node, unused);
                within = outer;
                return null;
            }

            @Override public Void visitBinary(BinaryTree node, Void unused) {
                operands(parsed.start(node), node.getLeftOperand(), node.getRightOperand());
                return super.visitBinary(node, unused);
            }

            @Override public Void visitCompoundAssignment(CompoundAssignmentTree node, Void unused) {
                operands(parsed.start(node), null, node.getExpression());
                return super.visitCompoundAssignment(node, unused);
            }

            private void operands(int start, ExpressionTree left, ExpressionTree right) {
                for (Object[] place : places) {
                    if (start == (Integer) place[0]) {
                        Set<String> near = unboxed(originals, within);
                        Set<String> boxes = near.isEmpty() ? unboxed(originals, null) : near;
                        if (left != null && place[1].equals("java.lang.Object")) {
                            operand(left, box(boxes, (String) place[2]));
                        }
                        if (place[2].equals("java.lang.Object")) {
                            operand(right, box(boxes, (String) place[1]));
                        }
                        break;
                    }
                }
            }

            private void operand(ExpressionTree value, String box) {
                if (box != null) {
                    boolean plain = value instanceof IdentifierTree || value instanceof MemberSelectTree || value instanceof MethodInvocationTree
                            || value instanceof ParenthesizedTree;
                    parsed.edits.add(new Object[] {parsed.start(value), parsed.end(value),
                            "(" + box.substring(box.lastIndexOf('/') + 1) + ")" + (plain ? parsed.text(value) : "(" + parsed.text(value) + ")")});
                }
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /** The one of {@code boxes} an operand beside a value of the type {@code other} was; null when that is not clear. */
    private static String box(Set<String> boxes, String other) {
        if (boxes.size() == 1) {
            return boxes.iterator().next();
        }
        String same = BOXES.get(other);
        return same != null && boxes.contains(same) ? same : null;
    }

    /** The box classes the original checks a value as and unboxes at once, in its methods named {@code within} or with null in all of them. */
    private static Set<String> unboxed(Map<String, ClassNode> originals, String within) {
        Set<String> boxes = new TreeSet<>();
        for (ClassNode owner : originals.values()) {
            for (MethodNode method : owner.methods) {
                for (AbstractInsnNode insn : within == null || method.name.equals(within) ? method.instructions : List.<AbstractInsnNode>of()) {
                    if (insn instanceof TypeInsnNode check && check.getOpcode() == Opcodes.CHECKCAST && BOXES.containsValue(check.desc)
                            && check.getNext() instanceof MethodInsnNode call && call.owner.equals(check.desc) && call.name.endsWith("Value")) {
                        boxes.add(check.desc);
                    }
                }
            }
        }
        return boxes;
    }
}
