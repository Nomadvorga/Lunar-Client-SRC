package lunardeobf;

import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.MemberSelectTree;
import com.sun.source.tree.MethodInvocationTree;
import com.sun.source.tree.MethodTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.VariableTree;
import com.sun.source.util.TreePath;
import com.sun.source.util.TreePathScanner;
import com.sun.source.util.TreeScanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;

/**
 * The element type of a local that a decompiler declared raw, read from the array the original
 * makes for the arguments of a call on it: {@code Builder b = ImmutableSet.builder(); b.add(x, y);}
 * packs {@code x, y} into an {@code Object[]}, where the original, which declared
 * {@code Builder<Manager> b}, packs them into a {@code Manager[]}. The local gets that type
 * argument where the two codes part at such an array.
 */
final class ElementLocals {
    private ElementLocals() {
    }

    /**
     * @param files the compiled classes with their line numbers
     * @return the mended source, or null when no parting place is such an array
     */
    static String refine(String text, Map<String, ClassNode> originals, ClassDiff.Result result, Map<String, byte[]> files) {
        if (files == null || result.partedAt.isEmpty()) {
            return null;
        }
        List<Integer> starts = new ArrayList<>();
        starts.add(0);
        for (int at = text.indexOf('\n'); at >= 0; at = text.indexOf('\n', at + 1)) {
            starts.add(at + 1);
        }
        SourceForms.Parsed parsed = null;
        for (Map.Entry<List<String>, Integer> parted : result.partedAt.entrySet()) {
            List<String> method = parted.getKey();
            Integer from = result.partedFrom.get(method);
            ClassNode owner = originals.get(method.get(0));
            byte[] bytes = files.get(method.get(0));
            if (from == null || owner == null || bytes == null) {
                continue;
            }
            MethodNode original = null;
            for (MethodNode code : owner.methods) {
                original = code.name.equals(result.originalName(method)) && code.desc.equals(method.get(2)) ? code : original;
            }
            int[] lines = ClassDiff.lines(bytes).get(method.get(1) + method.get(2));
            int line = lines != null && parted.getValue() < lines.length ? lines[parted.getValue()] : 0;
            if (original == null || line <= 0 || line > starts.size()) {
                continue;
            }
            List<AbstractInsnNode> real = new ArrayList<>();
            for (AbstractInsnNode insn : original.instructions) {
                if (insn.getOpcode() >= 0) {
                    real.add(insn);
                }
            }
            if (from >= real.size() || real.get(from).getOpcode() != Opcodes.ANEWARRAY) {
                continue;
            }
            String type = ((TypeInsnNode) real.get(from)).desc;
            if (type.startsWith("[") || type.equals("java/lang/Object")) {
                continue;
            }
            parsed = parsed != null ? parsed : SourceForms.parse(text);
            if (parsed == null) {
                return null;
            }
            SourceForms.Touching place = new SourceForms.Touching();
            place.add(new int[] {starts.get(line - 1), line < starts.size() ? starts.get(line) - 1 : text.length()});
            typed(parsed, place, type.replace('/', '.').replace('$', '.'));
        }
        return parsed == null ? null : parsed.result();
    }

    /** Gives the raw local that a call at the place is made on the one type argument. */
    private static void typed(SourceForms.Parsed parsed, SourceForms.Touching place, String type) {
        new TreePathScanner<Void, Void>() {
            @Override public Void visitMethodInvocation(MethodInvocationTree node, Void unused) {
                if (node.getMethodSelect() instanceof MemberSelectTree member && member.getExpression() instanceof IdentifierTree local
                        && parsed.start(node) >= place.get(0)[0] && parsed.start(node) <= place.get(0)[1]) {
                    TreePath path = getCurrentPath();
                    while (path != null && !(path.getLeaf() instanceof MethodTree)) {
                        path = path.getParentPath();
                    }
                    VariableTree declared = path == null ? null : declared(parsed, (MethodTree) path.getLeaf(), local.getName().toString(), parsed.start(node));
                    Tree raw = declared == null ? null : declared.getType();
                    if (declared != null && declared.getInitializer() != null && (raw instanceof IdentifierTree || raw instanceof MemberSelectTree)
                            && !parsed.text(raw).equals("var") && parsed.edits.stream().noneMatch(edit -> (Integer) edit[0] == parsed.end(raw))) {
                        parsed.edits.add(new Object[] {parsed.end(raw), parsed.end(raw), "<" + type + ">"});
                    }
                }
                return super.visitMethodInvocation(node, unused);
            }
        }.scan(parsed.unit, null);
    }

    /** The last declaration of that name in the method in front of the given place. */
    private static VariableTree declared(SourceForms.Parsed parsed, MethodTree method, String name, int before) {
        VariableTree[] found = new VariableTree[1];
        new TreeScanner<Void, Void>() {
            @Override public Void visitVariable(VariableTree node, Void unused) {
                if (node.getName().contentEquals(name) && node.getType() != null && parsed.start(node) < before) {
                    found[0] = node;
                }
                return super.visitVariable(node, unused);
            }
        }.scan(method.getBody(), null);
        return found[0];
    }
}
