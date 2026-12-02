package lunardeobf;

import com.sun.source.tree.ClassTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.VariableTree;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.MethodNode;

/**
 * Puts the static fields of a class in the order the original sets them. A decompiler lists the
 * fields as the class file does, and where that is not the order they were declared in, javac
 * runs their initialisers in another order than the original's static initialiser, which also
 * numbers their lambdas differently. The declarations change places among themselves only.
 */
final class FieldOrder {
    private FieldOrder() {
    }

    /** For a unit whose static initialisers differ from the original's; null when every field is in its place. */
    static String refine(String text, ClassDiff.Result result, Map<String, ClassNode> originals) {
        // Per nesting path below the package, such as Outer.Inner: the static fields in the order the original sets them.
        Map<String, List<String>> orders = new TreeMap<>();
        for (List<String> method : result.differingMethods) {
            ClassNode original = method.get(1).equals("<clinit>") ? originals.get(method.get(0)) : null;
            if (original == null) {
                continue;
            }
            List<String> order = new ArrayList<>();
            for (MethodNode code : original.methods) {
                if (code.name.equals("<clinit>")) {
                    for (AbstractInsnNode insn : code.instructions) {
                        if (insn.getOpcode() == Opcodes.PUTSTATIC && insn instanceof FieldInsnNode set && set.owner.equals(method.get(0))
                                && !order.contains(set.name)) {
                            order.add(set.name);
                        }
                    }
                }
            }
            orders.put(method.get(0).substring(method.get(0).lastIndexOf('/') + 1).replace('$', '.'), order);
        }
        SourceForms.Parsed parsed = orders.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        for (Tree type : parsed.unit.getTypeDecls()) {
            if (type instanceof ClassTree declared) {
                walk(parsed, declared, declared.getSimpleName().toString(), orders);
            }
        }
        return parsed.result();
    }

    private static void walk(SourceForms.Parsed parsed, ClassTree declared, String path, Map<String, List<String>> orders) {
        for (Tree member : declared.getMembers()) {
            if (member instanceof ClassTree nested) {
                walk(parsed, nested, path + "." + nested.getSimpleName(), orders);
            }
        }
        List<String> order = orders.get(path);
        if (order == null) {
            return;
        }
        List<VariableTree> fields = new ArrayList<>();
        int last = -1;
        for (Tree member : declared.getMembers()) {
            if (!(member instanceof VariableTree field) || field.getInitializer() == null || !order.contains(field.getName().toString())) {
                continue;
            }
            int start = parsed.start(field);
            int end = parsed.end(field);
            int value = parsed.start(field.getInitializer());
            // An enum constant is a static field too, but has no place of its own to give away.
            if (start < 0 || value <= start || end <= value || !(declared.getKind() == Tree.Kind.INTERFACE
                    || parsed.text.substring(start, value).matches("(?s).*\\bstatic\\b.*"))) {
                continue;
            }
            // Two fields of one declaration share its text.
            if (start < last) {
                return;
            }
            last = end;
            fields.add(field);
        }
        List<VariableTree> sorted = new ArrayList<>(fields);
        sorted.sort((a, b) -> Integer.compare(order.indexOf(a.getName().toString()), order.indexOf(b.getName().toString())));
        for (int i = 0; i < fields.size(); i++) {
            if (sorted.get(i) != fields.get(i)) {
                parsed.edits.add(new Object[] {parsed.start(fields.get(i)), parsed.end(fields.get(i)), parsed.text(sorted.get(i))});
            }
        }
    }
}
