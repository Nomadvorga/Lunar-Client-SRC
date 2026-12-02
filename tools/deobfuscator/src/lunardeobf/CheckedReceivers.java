package lunardeobf;

import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.MemberSelectTree;
import com.sun.source.tree.MethodInvocationTree;
import com.sun.source.tree.ParenthesizedTree;
import com.sun.source.tree.TypeCastTree;
import com.sun.source.util.TreeScanner;
import java.util.List;
import java.util.Map;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.TypeInsnNode;

/**
 * Puts back the cast of a value a method is called on, {@code ((Cell)source).remove(edge)}, where
 * the original checks the value and the source knows it as that class already: there it was an
 * Object, so the cast goes by way of Object, {@code ((Cell)(Object)source).remove(edge)}.
 */
final class CheckedReceivers {
    private CheckedReceivers() {
    }

    /**
     * @param files the compiled classes with their line numbers
     * @return the mended source, or null when no method parts at such a check
     */
    static String refine(String text, Map<String, ClassNode> originals, ClassDiff.Result result, Map<String, byte[]> files) {
        SourceForms.Parsed parsed = null;
        for (Partings.Place place : Partings.of(text, originals, result, files)) {
            List<AbstractInsnNode> code = place.code();
            if (!(code.get(place.from()) instanceof TypeInsnNode check && check.getOpcode() == Opcodes.CHECKCAST && !check.desc.startsWith("["))) {
                continue;
            }
            MethodInsnNode called = null;
            for (int at = place.from() + 1; at < code.size() && at < place.from() + 40 && called == null; at++) {
                called = code.get(at) instanceof MethodInsnNode call && call.owner.equals(check.desc) && call.getOpcode() != Opcodes.INVOKESTATIC
                        && !call.name.equals("<init>") ? call : null;
            }
            parsed = parsed != null ? parsed : SourceForms.parse(text);
            if (called == null || parsed == null) {
                continue;
            }
            SourceForms.Parsed source = parsed;
            String name = called.name;
            int arguments = Type.getArgumentTypes(called.desc).length;
            String type = check.desc.replace('/', '.').replace('$', '.');
            new TreeScanner<Void, Void>() {
                private boolean done;

                @Override public Void visitMethodInvocation(MethodInvocationTree node, Void unused) {
                    if (!done && node.getMethodSelect() instanceof MemberSelectTree select && select.getIdentifier().contentEquals(name)
                            && node.getArguments().size() == arguments && !(SourceForms.bare(select.getExpression()) instanceof TypeCastTree)
                            && source.within(node, place.line())) {
                        done = true;
                        ExpressionTree receiver = select.getExpression();
                        boolean plain = receiver instanceof IdentifierTree || receiver instanceof MemberSelectTree
                                || receiver instanceof MethodInvocationTree || receiver instanceof ParenthesizedTree;
                        source.edits.add(new Object[] {source.start(receiver), source.end(receiver),
                                "((" + type + ")(Object)" + (plain ? source.text(receiver) : "(" + source.text(receiver) + ")") + ")"});
                    }
                    return super.visitMethodInvocation(node, unused);
                }
            }.scan(parsed.unit, null);
        }
        return parsed == null ? null : parsed.result();
    }
}
