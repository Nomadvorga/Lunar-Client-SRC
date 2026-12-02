package lunardeobf;

import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.LambdaExpressionTree;
import com.sun.source.tree.MemberSelectTree;
import com.sun.source.tree.MethodInvocationTree;
import com.sun.source.util.TreeScanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.VarInsnNode;

/**
 * {@code x -> x.ordinal()} as {@code Enum::ordinal}. A method reference whose receiver is of an
 * intersection type, {@code E extends Enum<E> & Named}, is compiled into a hidden method that
 * takes an Object and casts it; a decompiler shows it as a lambda, which javac compiles into a
 * method that takes the erased type. Where the original has such a hidden method for the method
 * a lambda calls on its only parameter, the lambda becomes the reference.
 */
final class ReceiverReferences {
    private ReceiverReferences() {
    }

    /** @return the mended source, or null when the stretches hold no such lambda */
    static String refine(String text, List<int[]> ranges, Map<String, ClassNode> originals) {
        // Method name to the class its receiver is cast to; empty when the hidden methods do not agree.
        Map<String, String> receivers = new TreeMap<>();
        for (ClassNode owner : originals.values()) {
            for (MethodNode method : owner.methods) {
                if ((method.access & Opcodes.ACC_SYNTHETIC) == 0 || (method.access & Opcodes.ACC_STATIC) == 0
                        || !method.desc.startsWith("(Ljava/lang/Object;)")) {
                    continue;
                }
                List<AbstractInsnNode> real = new ArrayList<>();
                for (AbstractInsnNode insn : method.instructions) {
                    if (insn.getOpcode() >= 0) {
                        real.add(insn);
                    }
                }
                if (real.size() == 4 && real.get(0).getOpcode() == Opcodes.ALOAD && ((VarInsnNode) real.get(0)).var == 0
                        && real.get(1).getOpcode() == Opcodes.CHECKCAST && real.get(2) instanceof MethodInsnNode call
                        && (call.getOpcode() == Opcodes.INVOKEVIRTUAL || call.getOpcode() == Opcodes.INVOKEINTERFACE)
                        && call.owner.equals(((TypeInsnNode) real.get(1)).desc) && call.desc.startsWith("()") && !call.owner.startsWith("[")
                        && real.get(3).getOpcode() >= Opcodes.IRETURN && real.get(3).getOpcode() <= Opcodes.RETURN) {
                    receivers.merge(call.name, call.owner, (a, b) -> a.equals(b) ? a : "");
                }
            }
        }
        SourceForms.Parsed parsed = receivers.isEmpty() || ranges.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitLambdaExpression(LambdaExpressionTree node, Void unused) {
                if (node.getBodyKind() == LambdaExpressionTree.BodyKind.EXPRESSION && node.getParameters().size() == 1
                        && parsed.within(node, ranges)
                        && SourceForms.bare((ExpressionTree) node.getBody()) instanceof MethodInvocationTree call
                        && call.getTypeArguments().isEmpty() && call.getArguments().isEmpty()
                        && call.getMethodSelect() instanceof MemberSelectTree select
                        && SourceForms.bare(select.getExpression()) instanceof IdentifierTree receiver
                        && receiver.getName().contentEquals(node.getParameters().get(0).getName())) {
                    String owner = receivers.getOrDefault(select.getIdentifier().toString(), "");
                    if (!owner.isEmpty()) {
                        parsed.edits.add(new Object[] {parsed.start(node), parsed.end(node),
                                owner.replace('/', '.').replace('$', '.') + "::" + select.getIdentifier()});
                    }
                }
                return super.visitLambdaExpression(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }
}
