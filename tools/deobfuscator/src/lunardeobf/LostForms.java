package lunardeobf;

import com.sun.source.tree.BlockTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.LambdaExpressionTree;
import com.sun.source.tree.MemberSelectTree;
import com.sun.source.tree.MethodInvocationTree;
import com.sun.source.tree.MethodTree;
import com.sun.source.tree.ParameterizedTypeTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.TypeCastTree;
import com.sun.source.tree.VariableTree;
import com.sun.source.util.TreePath;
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
import org.objectweb.asm.tree.VarInsnNode;

/**
 * Puts back, at the one place where a method's code leaves the original's, what the original's
 * instruction there shows a decompiler to have left out:
 * <ul>
 * <li>{@code Objects.requireNonNull(parameter);} as a statement of its own, taken for the check
 *     javac itself writes, also for a local in front of {@code use(local::get)};</li>
 * <li>a cast by way of Object, {@code Map<K, V> m = (Map<K, V>)(Object)other;}, which is checked
 *     although the value's own type would do.</li>
 * </ul>
 */
final class LostForms {
    private LostForms() {
    }

    /**
     * @param files the compiled classes with their line numbers
     * @return the mended source, or null when no parting place shows one of these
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
            if (from == null || owner == null || bytes == null || method.get(1).startsWith("<")) {
                continue;
            }
            boolean lambda = method.get(1).startsWith("lambda$");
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
            if (from + 2 > real.size()) {
                continue;
            }
            parsed = parsed != null ? parsed : SourceForms.parse(text);
            if (parsed == null) {
                return null;
            }
            SourceForms.Touching place = new SourceForms.Touching();
            place.add(new int[] {starts.get(line - 1), line < starts.size() ? starts.get(line) - 1 : text.length()});
            // A handler parts where it stores what it caught.
            if (real.get(from).getOpcode() == Opcodes.ASTORE && real.get(from + 1).getOpcode() == Opcodes.ALOAD
                    && ((VarInsnNode) real.get(from)).var == ((VarInsnNode) real.get(from + 1)).var && from + 3 < real.size()) {
                from++;
            }
            AbstractInsnNode first = real.get(from);
            AbstractInsnNode second = real.get(from + 1);
            AbstractInsnNode third = from + 2 < real.size() ? real.get(from + 2) : null;
            if (first.getOpcode() == Opcodes.ALOAD && second instanceof MethodInsnNode call && call.owner.equals("java/util/Objects")
                    && call.name.equals("requireNonNull") && call.desc.equals("(Ljava/lang/Object;)Ljava/lang/Object;")
                    && third != null && third.getOpcode() == Opcodes.POP) {
                if (!(boundLater(real, from + 3, ((VarInsnNode) first).var) && referenceCheck(parsed, place)) && !lambda) {
                    nullCheck(parsed, place, original, ((VarInsnNode) first).var);
                }
            } else if (!lambda && first.getOpcode() == Opcodes.CHECKCAST && second.getOpcode() == Opcodes.ASTORE) {
                String type = ((TypeInsnNode) first).desc;
                castByObject(parsed, place, type.substring(Math.max(type.lastIndexOf('/'), type.lastIndexOf('$')) + 1));
            }
        }
        return parsed == null ? null : parsed.result();
    }

    /** The method a tree stands in, unless a lambda is in between. */
    private static MethodTree methodOf(TreePath path) {
        for (TreePath at = path; at != null; at = at.getParentPath()) {
            if (at.getLeaf() instanceof LambdaExpressionTree) {
                return null;
            }
            if (at.getLeaf() instanceof MethodTree method) {
                return method;
            }
        }
        return null;
    }

    private static void nullCheck(SourceForms.Parsed parsed, SourceForms.Touching place, MethodNode original, int slot) {
        Type[] types = Type.getArgumentTypes(original.desc);
        int parameter = -1;
        int at = (original.access & Opcodes.ACC_STATIC) != 0 ? 0 : 1;
        for (int i = 0; i < types.length; i++) {
            parameter = at == slot ? i : parameter;
            at += types[i].getSize();
        }
        int number = parameter;
        new TreePathScanner<Void, Void>() {
            private boolean done;

            @Override public Void scan(Tree tree, Void unused) {
                // The first statement that starts in the line, directly in a block.
                if (!done && tree instanceof com.sun.source.tree.StatementTree && getCurrentPath().getLeaf() instanceof BlockTree
                        && parsed.start(tree) >= place.get(0)[0] && parsed.start(tree) <= place.get(0)[1]) {
                    done = true;
                    MethodTree method = methodOf(getCurrentPath());
                    if (number >= 0 && method != null && method.getParameters().size() == types.length) {
                        parsed.edits.add(new Object[] {parsed.start(tree), parsed.start(tree),
                                "java.util.Objects.requireNonNull(" + method.getParameters().get(number).getName() + ");\n"
                                        + indent(parsed.text, parsed.start(tree))});
                    }
                    return null;
                }
                return super.scan(tree, unused);
            }
        }.scan(parsed.unit, null);
    }

    /** Whether the code from {@code at} on binds a method reference to the local in {@code slot} before it stores or jumps. */
    private static boolean boundLater(List<AbstractInsnNode> real, int at, int slot) {
        for (int i = at; i + 4 < real.size() && i < at + 16; i++) {
            AbstractInsnNode insn = real.get(i);
            int opcode = insn.getOpcode();
            if (insn instanceof org.objectweb.asm.tree.JumpInsnNode || opcode >= Opcodes.ISTORE && opcode <= Opcodes.SASTORE
                    || opcode >= Opcodes.IRETURN && opcode <= Opcodes.RETURN || opcode == Opcodes.ATHROW) {
                return false;
            }
            if (opcode == Opcodes.ALOAD && ((VarInsnNode) insn).var == slot && real.get(i + 1).getOpcode() == Opcodes.DUP
                    && real.get(i + 2) instanceof MethodInsnNode check && check.owner.equals("java/util/Objects") && check.name.equals("requireNonNull")
                    && real.get(i + 3).getOpcode() == Opcodes.POP && real.get(i + 4).getOpcode() == Opcodes.INVOKEDYNAMIC) {
                return true;
            }
        }
        return false;
    }

    /**
     * {@code Objects.requireNonNull(local);} in front of the statement of the line, for the one
     * local it binds a method reference to: {@code use(local::get)}.
     */
    private static boolean referenceCheck(SourceForms.Parsed parsed, SourceForms.Touching place) {
        int before = parsed.edits.size();
        java.util.Set<String> locals = new java.util.HashSet<>();
        new TreePathScanner<Void, Void>() {
            @Override public Void visitVariable(VariableTree node, Void unused) {
                if (!(getCurrentPath().getParentPath().getLeaf() instanceof com.sun.source.tree.ClassTree)) {
                    locals.add(node.getName().toString());
                }
                return super.visitVariable(node, unused);
            }
        }.scan(parsed.unit, null);
        new TreePathScanner<Void, Void>() {
            private boolean done;

            @Override public Void scan(Tree tree, Void unused) {
                if (!done && tree instanceof com.sun.source.tree.StatementTree && getCurrentPath().getLeaf() instanceof BlockTree
                        && parsed.start(tree) >= place.get(0)[0] && parsed.start(tree) <= place.get(0)[1]) {
                    done = true;
                    java.util.Set<String> bound = new java.util.TreeSet<>();
                    new com.sun.source.util.TreeScanner<Void, Void>() {
                        @Override public Void visitMemberReference(com.sun.source.tree.MemberReferenceTree node, Void none) {
                            if (node.getQualifierExpression() instanceof IdentifierTree name && locals.contains(name.getName().toString())) {
                                bound.add(name.getName().toString());
                            }
                            return super.visitMemberReference(node, none);
                        }
                    }.scan(tree, null);
                    if (bound.size() == 1) {
                        parsed.edits.add(new Object[] {parsed.start(tree), parsed.start(tree),
                                "java.util.Objects.requireNonNull(" + bound.iterator().next() + ");\n" + indent(parsed.text, parsed.start(tree))});
                    }
                    return null;
                }
                return super.scan(tree, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.edits.size() > before;
    }

    private static String indent(String text, int at) {
        int lineStart = text.lastIndexOf('\n', at - 1) + 1;
        return text.substring(lineStart, at).isBlank() ? text.substring(lineStart, at) : " ";
    }

    private static void castByObject(SourceForms.Parsed parsed, SourceForms.Touching place, String simple) {
        new TreePathScanner<Void, Void>() {
            @Override public Void visitVariable(VariableTree node, Void unused) {
                Tree type = node.getType();
                Tree raw = type instanceof ParameterizedTypeTree generic ? generic.getType() : type;
                if (getCurrentPath().getParentPath().getLeaf() instanceof BlockTree && node.getInitializer() != null
                        && !(node.getInitializer() instanceof TypeCastTree) && parsed.within(node, place) && raw != null
                        && (raw instanceof IdentifierTree || raw instanceof MemberSelectTree)) {
                    String written = parsed.text(raw);
                    Tree value = node.getInitializer();
                    boolean plain = value instanceof IdentifierTree || value instanceof MemberSelectTree || value instanceof MethodInvocationTree;
                    if (written.substring(written.lastIndexOf('.') + 1).equals(simple)) {
                        parsed.edits.add(new Object[] {parsed.start(value), parsed.end(value),
                                "(" + parsed.text(type) + ")(Object)" + (plain ? parsed.text(value) : "(" + parsed.text(value) + ")")});
                    }
                }
                return super.visitVariable(node, unused);
            }
        }.scan(parsed.unit, null);
    }
}
