package lunardeobf;

import com.sun.source.tree.BreakTree;
import com.sun.source.tree.CaseTree;
import com.sun.source.tree.ContinueTree;
import com.sun.source.tree.ReturnTree;
import com.sun.source.tree.StatementTree;
import com.sun.source.tree.SwitchTree;
import com.sun.source.tree.ThrowTree;
import com.sun.source.util.TreeScanner;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.LookupSwitchInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TableSwitchInsnNode;

/**
 * The order of a switch statement's cases. A decompiler that sorts the cases by their values
 * loses the order the original wrote them in, which is the order their code stands in, and with
 * it the order in which a lambda around the switch first names the locals it captures. Where the
 * compiled code leaves the original's behind a switch, the cases of the switch at that place are
 * put in the order of the original's code.
 */
final class CaseOrder {
    private static final long DEFAULT = Long.MIN_VALUE;

    private CaseOrder() {
    }

    /**
     * @param files the compiled classes with their line numbers
     * @return the mended source, or null when no parting place is in a switch whose cases stand in another order
     */
    static String refine(String text, Map<String, ClassNode> originals, Map<String, ClassNode> compiled, ClassDiff.Result result,
            Map<String, byte[]> files) {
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
            byte[] bytes = files.get(method.get(0));
            MethodNode original = method(originals.get(method.get(0)), result.originalName(method), method.get(2));
            MethodNode built = method(compiled.get(method.get(0)), method.get(1), method.get(2));
            if (from == null || bytes == null || original == null || built == null) {
                continue;
            }
            List<List<Long>> wanted = order(original, from);
            List<List<Long>> have = order(built, parted.getValue());
            int[] lines = ClassDiff.lines(bytes).get(method.get(1) + method.get(2));
            int line = lines != null && parted.getValue() < lines.length ? lines[parted.getValue()] : 0;
            if (wanted == null || have == null || wanted.equals(have) || wanted.size() != have.size() || line <= 0 || line > starts.size()) {
                continue;
            }
            parsed = parsed != null ? parsed : SourceForms.parse(text);
            if (parsed == null) {
                return null;
            }
            reorder(parsed, starts.get(line - 1), wanted, have);
        }
        return parsed == null ? null : parsed.result();
    }

    private static MethodNode method(ClassNode owner, String name, String desc) {
        for (MethodNode code : owner == null ? List.<MethodNode>of() : owner.methods) {
            if (code.name.equals(name) && code.desc.equals(desc)) {
                return code;
            }
        }
        return null;
    }

    /**
     * The values of the last switch in front of the given instruction, counted as
     * {@link ClassDiff.Result#partedAt} counts: one list per piece of code the switch jumps to, in
     * the order of the code; null without a switch.
     */
    private static List<List<Long>> order(MethodNode method, int index) {
        AbstractInsnNode jump = null;
        int count = 0;
        Map<LabelNode, Integer> places = new HashMap<>();
        int place = 0;
        for (AbstractInsnNode insn : method.instructions) {
            if (insn instanceof LabelNode label) {
                places.put(label, place);
            }
            place++;
            if (insn.getOpcode() >= 0 && count++ <= index && (insn instanceof TableSwitchInsnNode || insn instanceof LookupSwitchInsnNode)) {
                jump = insn;
            }
        }
        if (jump == null) {
            return null;
        }
        TreeMap<Integer, List<Long>> byPlace = new TreeMap<>();
        if (jump instanceof TableSwitchInsnNode table) {
            for (int i = 0; i < table.labels.size(); i++) {
                byPlace.computeIfAbsent(places.get(table.labels.get(i)), k -> new ArrayList<>()).add((long) table.min + i);
            }
            // A value the table only holds to fill a gap goes where the default goes.
            byPlace.remove(places.get(table.dflt));
            byPlace.put(places.get(table.dflt), new ArrayList<>(List.of(DEFAULT)));
        } else {
            LookupSwitchInsnNode lookup = (LookupSwitchInsnNode) jump;
            for (int i = 0; i < lookup.labels.size(); i++) {
                byPlace.computeIfAbsent(places.get(lookup.labels.get(i)), k -> new ArrayList<>()).add((long) lookup.keys.get(i));
            }
            byPlace.remove(places.get(lookup.dflt));
            byPlace.put(places.get(lookup.dflt), new ArrayList<>(List.of(DEFAULT)));
        }
        return new ArrayList<>(byPlace.values());
    }

    /** Puts the cases of the innermost switch statement around the place, which stand in the order {@code have}, in the order {@code wanted}. */
    private static void reorder(SourceForms.Parsed parsed, int place, List<List<Long>> wanted, List<List<Long>> have) {
        SwitchTree[] around = new SwitchTree[1];
        new TreeScanner<Void, Void>() {
            @Override public Void visitSwitch(SwitchTree node, Void unused) {
                if (parsed.start(node) <= place && place < parsed.end(node)
                        && (around[0] == null || parsed.start(node) >= parsed.start(around[0]))) {
                    around[0] = node;
                }
                return super.visitSwitch(node, unused);
            }
        }.scan(parsed.unit, null);
        if (around[0] == null) {
            return;
        }
        // {first case, last case} of each run of labels with one body
        List<CaseTree[]> groups = new ArrayList<>();
        CaseTree first = null;
        boolean ruled = false;
        for (CaseTree one : around[0].getCases()) {
            first = first != null ? first : one;
            ruled |= one.getCaseKind() == CaseTree.CaseKind.RULE;
            if (one.getCaseKind() == CaseTree.CaseKind.RULE || one.getStatements() != null && !one.getStatements().isEmpty()) {
                groups.add(new CaseTree[] {first, one});
                first = null;
            }
        }
        boolean written = false;
        for (CaseTree one : around[0].getCases()) {
            written |= one.getExpressions().isEmpty();
        }
        List<List<Long>> to = new ArrayList<>(wanted);
        List<List<Long>> now = new ArrayList<>(have);
        if (!written) {
            // The code behind the switch, where the values without a case go, is no case of the source.
            to.remove(List.of(DEFAULT));
            now.remove(List.of(DEFAULT));
        }
        if (first != null || groups.size() != now.size() || to.size() != now.size() || !now.containsAll(to)) {
            return;
        }
        for (int slot = 0; slot < groups.size(); slot++) {
            int taken = now.indexOf(to.get(slot));
            if (taken == slot) {
                continue;
            }
            CaseTree[] moved = groups.get(taken);
            String body = parsed.text.substring(parsed.start(moved[0]), parsed.end(moved[1]));
            List<? extends StatementTree> statements = moved[1].getStatements();
            StatementTree last = statements == null || statements.isEmpty() ? null : statements.get(statements.size() - 1);
            if (!ruled && slot < groups.size() - 1 && !(last instanceof BreakTree || last instanceof ReturnTree || last instanceof ThrowTree
                    || last instanceof ContinueTree)) {
                body += "\n" + SourceForms.indent(parsed.text, parsed.start(moved[1])) + "   break;";
            }
            parsed.edits.add(new Object[] {parsed.start(groups.get(slot)[0]), parsed.end(groups.get(slot)[1]), body});
        }
    }
}
