package lunardeobf;

import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.MemberSelectTree;
import com.sun.source.tree.MethodInvocationTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.TypeCastTree;
import com.sun.source.util.TreePathScanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;

/**
 * The class a generic call's result is checked for where the two codes part at that check:
 * {@code Objects.requireNonNullElse(gson.fromJson(in, type), new HashMap<>())} gives the result of
 * {@code fromJson} the class of the other argument, a HashMap, where the original, which said or
 * knew the type, checks for a Map. The result is cast to the class the original checks for,
 * {@code (Map)gson.fromJson(in, type)}. The same for what a loop goes through.
 */
final class ResultCasts {
    private ResultCasts() {
    }

    /**
     * @param files the compiled classes with their line numbers
     * @return the mended source, or null when no parting place is such a check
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
            if (from == null || from < 1 || owner == null || bytes == null) {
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
            if (from >= real.size() || real.get(from).getOpcode() != Opcodes.CHECKCAST || ((TypeInsnNode) real.get(from)).desc.startsWith("[")) {
                continue;
            }
            String type = ((TypeInsnNode) real.get(from)).desc;
            boolean iterated = from + 1 < real.size() && real.get(from + 1) instanceof MethodInsnNode next && next.owner.equals(type)
                    && next.name.equals("iterator") && next.desc.equals("()Ljava/util/Iterator;");
            MethodInsnNode call = real.get(from - 1) instanceof MethodInsnNode before && Type.getReturnType(before.desc).getSort() == Type.OBJECT
                    ? before : null;
            if (!iterated && call == null) {
                continue;
            }
            parsed = parsed != null ? parsed : SourceForms.parse(text);
            if (parsed == null) {
                return null;
            }
            SourceForms.Touching place = new SourceForms.Touching();
            place.add(new int[] {starts.get(line - 1), line < starts.size() ? starts.get(line) - 1 : text.length()});
            if (iterated) {
                iterated(parsed, place, type.replace('/', '.').replace('$', '.'));
            } else {
                cast(parsed, place, call.name, Type.getArgumentTypes(call.desc).length, type.replace('/', '.').replace('$', '.'));
            }
        }
        return parsed == null ? null : parsed.result();
    }

    /**
     * {@code for (T x : items)} as {@code for (T x : (List<T>)(Object)items)}: the original checks
     * for the collection before it asks for the iterator although the value is one already, which
     * javac does only for a cast by way of a type that is none.
     */
    private static void iterated(SourceForms.Parsed parsed, SourceForms.Touching place, String type) {
        new TreePathScanner<Void, Void>() {
            @Override public Void visitEnhancedForLoop(com.sun.source.tree.EnhancedForLoopTree node, Void unused) {
                ExpressionTree items = node.getExpression();
                Tree element = node.getVariable().getType();
                if (parsed.within(items, place) && element != null && !(element instanceof com.sun.source.tree.PrimitiveTypeTree)
                        && !parsed.text(element).equals("var")) {
                    ExpressionTree value = SourceForms.bare(items);
                    while (value instanceof TypeCastTree cast) {
                        value = SourceForms.bare(cast.getExpression());
                    }
                    boolean plain = value instanceof IdentifierTree || value instanceof MemberSelectTree || value instanceof MethodInvocationTree;
                    parsed.edits.add(new Object[] {parsed.start(items), parsed.end(items), "(" + type + "<" + parsed.text(element) + ">)(Object)"
                            + (plain ? parsed.text(value) : "(" + parsed.text(value) + ")")});
                }
                return super.visitEnhancedForLoop(node, unused);
            }
        }.scan(parsed.unit, null);
    }

    /** Casts the one call of that name and number of arguments at the place, unless it is cast already. */
    private static void cast(SourceForms.Parsed parsed, SourceForms.Touching place, String name, int arguments, String type) {
        List<MethodInvocationTree> calls = new ArrayList<>();
        new TreePathScanner<Void, Void>() {
            @Override public Void visitMethodInvocation(MethodInvocationTree node, Void unused) {
                ExpressionTree select = node.getMethodSelect();
                Tree parent = getCurrentPath().getParentPath().getLeaf();
                if ((select instanceof MemberSelectTree member && member.getIdentifier().contentEquals(name)
                        || select instanceof IdentifierTree plain && plain.getName().contentEquals(name))
                        && node.getArguments().size() == arguments && node.getTypeArguments().isEmpty() && !(parent instanceof TypeCastTree)
                        && !(parent instanceof com.sun.source.tree.ExpressionStatementTree) && parsed.within(node, place)) {
                    calls.add(node);
                }
                return super.visitMethodInvocation(node, unused);
            }
        }.scan(parsed.unit, null);
        if (calls.size() == 1) {
            MethodInvocationTree call = calls.get(0);
            parsed.edits.add(new Object[] {parsed.start(call), parsed.end(call), "((" + type + ")" + parsed.text(call) + ")"});
        }
    }
}
