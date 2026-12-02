package lunardeobf;

import com.sun.source.tree.AssignmentTree;
import com.sun.source.tree.BlockTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.MethodTree;
import com.sun.source.tree.StatementTree;
import com.sun.source.tree.VariableTree;
import com.sun.source.util.TreeScanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

/**
 * A local's first value that is never read, where the local is next set inside a statement that
 * follows: {@code int n = given; while (true) { n = given * i; .. }}. A decompiler declares the
 * local where it is set, {@code while (true) { int n = given * i; .. }}, and the first store is
 * gone. The original's instruction at the place where the compiled code leaves it tells the slot
 * that is stored to and the value; the compiled code's line numbers tell which locals have these slots.
 */
final class HoistedStores {
    private HoistedStores() {
    }

    /**
     * @param files the compiled classes with their line numbers
     * @return the source with the declaration in front of the statement at the parting place, or null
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
            ClassNode built = new ClassNode();
            new ClassReader(bytes).accept(built, ClassReader.SKIP_FRAMES);
            MethodNode compiled = null;
            for (MethodNode code : built.methods) {
                compiled = code.name.equals(method.get(1)) && code.desc.equals(method.get(2)) ? code : compiled;
            }
            if (original == null || compiled == null) {
                continue;
            }
            List<AbstractInsnNode> real = real(original);
            List<AbstractInsnNode> made = real(compiled);
            int[] lines = ClassDiff.lines(bytes).get(method.get(1) + method.get(2));
            int at = parted.getValue();
            if (from + 1 >= real.size() || lines == null || at >= made.size() || lines.length != made.size()
                    || !(real.get(from + 1) instanceof VarInsnNode store) || store.getOpcode() < Opcodes.ISTORE
                    || store.getOpcode() > Opcodes.ASTORE) {
                continue;
            }
            // The code up to the local's next store is the same on both sides, the lost store aside.
            int next = from + 2;
            while (next < real.size() && !(real.get(next) instanceof VarInsnNode later && later.getOpcode() == store.getOpcode()
                    && later.var == store.var)) {
                next++;
            }
            int shift = at - from - 2;
            boolean same = next < real.size() && next + shift < made.size();
            for (int i = from + 2; same && i <= next; i++) {
                same = real.get(i).getOpcode() == made.get(i + shift).getOpcode();
            }
            if (!same) {
                continue;
            }
            int set = lines[next + shift];
            int read = 0;
            if (real.get(from) instanceof VarInsnNode value && value.getOpcode() >= Opcodes.ILOAD && value.getOpcode() <= Opcodes.ALOAD) {
                int slot = value.var;
                for (int i = from + 2; i <= next; i++) {
                    if (real.get(i) instanceof VarInsnNode used && used.var == value.var && used.getOpcode() == value.getOpcode()) {
                        slot = ((VarInsnNode) made.get(i + shift)).var;
                        break;
                    }
                }
                for (int i = at - 1; i >= 0 && read == 0; i--) {
                    read = made.get(i) instanceof VarInsnNode earlier && earlier.var == slot
                            && earlier.getOpcode() == value.getOpcode() - Opcodes.ILOAD + Opcodes.ISTORE ? lines[i] : 0;
                }
            }
            if (set <= 0 || lines[at] <= 0 || lines[at] >= set) {
                continue;
            }
            parsed = parsed != null ? parsed : SourceForms.parse(text);
            if (parsed == null) {
                return null;
            }
            hoist(parsed, starts, original, from, lines[at], set, read, store.getOpcode());
        }
        return parsed == null ? null : parsed.result();
    }

    private static List<AbstractInsnNode> real(MethodNode method) {
        List<AbstractInsnNode> real = new ArrayList<>();
        for (AbstractInsnNode insn : method.instructions) {
            if (insn.getOpcode() >= 0) {
                real.add(insn);
            }
        }
        return real;
    }

    private static int line(List<Integer> starts, int position) {
        int line = java.util.Collections.binarySearch(starts, position);
        return line >= 0 ? line + 1 : -line - 1;
    }

    /**
     * @param place the line of the statement the declaration goes in front of
     * @param set the line where the local of the stored slot is declared with a value
     * @param read the line where the local whose value is stored is set, or 0 when the value is a constant or a parameter
     */
    private static void hoist(SourceForms.Parsed parsed, List<Integer> starts, MethodNode original, int from, int place, int set, int read,
            int opcode) {
        StatementTree[] before = new StatementTree[1];
        VariableTree[] declared = new VariableTree[1];
        String[] value = new String[1];
        new TreeScanner<Void, MethodTree>() {
            @Override public Void visitMethod(MethodTree node, MethodTree unused) {
                return super.visitMethod(node, node);
            }

            @Override public Void visitBlock(BlockTree node, MethodTree inside) {
                for (StatementTree statement : node.getStatements()) {
                    if (before[0] == null && line(starts, parsed.start(statement)) == place && inside != null) {
                        before[0] = statement;
                        if (read == 0) {
                            Object[] stored = DeadStores.stored(original, from,
                                    inside.getParameters().stream().map(parameter -> parameter.getName().toString()).toList());
                            value[0] = stored == null ? null : (String) stored[1];
                        }
                    }
                }
                return super.visitBlock(node, inside);
            }

            @Override public Void visitVariable(VariableTree node, MethodTree inside) {
                if (node.getInitializer() != null && node.getType() != null && DeadStores.fits(node, opcode)) {
                    int line = line(starts, parsed.start(node));
                    if (line == set && declared[0] == null && before[0] != null) {
                        declared[0] = node;
                    }
                    if (line == read && value[0] == null) {
                        value[0] = node.getName().toString();
                    }
                }
                return super.visitVariable(node, inside);
            }

            @Override public Void visitAssignment(AssignmentTree node, MethodTree inside) {
                if (value[0] == null && node.getVariable() instanceof IdentifierTree local && line(starts, parsed.start(node)) == read) {
                    value[0] = local.getName().toString();
                }
                return super.visitAssignment(node, inside);
            }
        }.scan(parsed.unit, null);
        if (before[0] == null || declared[0] == null || value[0] == null || declared[0] == before[0]) {
            return;
        }
        VariableTree local = declared[0];
        String written = value[0];
        if (local.getType() instanceof com.sun.source.tree.PrimitiveTypeTree primitive
                && primitive.getPrimitiveTypeKind() == javax.lang.model.type.TypeKind.BOOLEAN) {
            written = written.equals("0") ? "false" : written.equals("1") ? "true" : written;
        }
        int at = parsed.start(before[0]);
        parsed.edits.add(new Object[] {at, at, parsed.text(local.getType()) + " " + local.getName() + " = " + written + ";\n"
                + SourceForms.indent(parsed.text, at)});
        parsed.edits.add(new Object[] {parsed.start(local), parsed.start(local.getInitializer()), local.getName() + " = "});
    }
}
