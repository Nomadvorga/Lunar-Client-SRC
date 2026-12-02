package lunardeobf;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodNode;

/** The places where the compiled methods leave the original's code, each with the original's instructions there. */
final class Partings {
    private Partings() {
    }

    /**
     * @param code the original method's instructions, without labels and line marks
     * @param from the number of the original's instruction at which the two part
     * @param line the source line the compiled code is at there, as a range of the text
     */
    record Place(List<AbstractInsnNode> code, int from, SourceForms.Touching line) {
    }

    /**
     * @param files the compiled classes with their line numbers
     * @return one place per method that parts at a known source line
     */
    static List<Place> of(String text, Map<String, ClassNode> originals, ClassDiff.Result result, Map<String, byte[]> files) {
        List<Place> places = new ArrayList<>();
        if (files == null || result.partedAt.isEmpty()) {
            return places;
        }
        List<Integer> starts = new ArrayList<>();
        starts.add(0);
        for (int at = text.indexOf('\n'); at >= 0; at = text.indexOf('\n', at + 1)) {
            starts.add(at + 1);
        }
        for (Map.Entry<List<String>, Integer> parted : result.partedAt.entrySet()) {
            List<String> method = parted.getKey();
            Integer from = result.partedFrom.get(method);
            ClassNode owner = originals.get(method.get(0));
            byte[] bytes = files.get(method.get(0));
            if (from == null || bytes == null) {
                continue;
            }
            MethodNode original = method(owner, result.originalName(method), method.get(2));
            if (original == null) {
                // An anonymous class may be numbered otherwise in the original.
                int found = 0;
                for (ClassNode other : originals.values()) {
                    MethodNode same = method(other, result.originalName(method), method.get(2));
                    if (same != null) {
                        original = same;
                        found++;
                    }
                }
                original = found == 1 ? original : null;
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
            if (from < real.size()) {
                SourceForms.Touching place = new SourceForms.Touching();
                place.add(new int[] {starts.get(line - 1), line < starts.size() ? starts.get(line) - 1 : text.length()});
                places.add(new Place(real, from, place));
            }
        }
        return places;
    }

    private static MethodNode method(ClassNode owner, String name, String descriptor) {
        for (MethodNode code : owner == null ? List.<MethodNode>of() : owner.methods) {
            if (code.name.equals(name) && code.desc.equals(descriptor)) {
                return code;
            }
        }
        return null;
    }
}
