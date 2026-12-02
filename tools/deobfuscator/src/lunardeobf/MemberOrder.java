package lunardeobf;

import com.sun.source.tree.ClassTree;
import com.sun.source.tree.Tree;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.LineNumberNode;
import org.objectweb.asm.tree.MethodNode;

/**
 * The order of a class's members where javac's output depends on it. A decompiler writes fields,
 * then methods, then nested classes; the class file keeps the order among the fields and among
 * the methods, but not how the three were mixed. javac numbers anonymous classes and fills the
 * class of its enum switch maps in the order of the source, so the members that hold them are
 * mixed again until that order is the original's. Fields keep their order among themselves, and
 * so do methods.
 */
final class MemberOrder {
    private MemberOrder() {
    }

    /**
     * Something on a source line that has to come in the order of its key.
     *
     * @param owner the class whose members it orders, null for every class around the line
     */
    private record Mark(String owner, int line, int key) {
    }

    /**
     * Anonymous classes numbered as in the original: {@code Outer$1} is also the class javac marks
     * the access constructors of a unit with, so the first one in the source has to be the
     * original's first.
     *
     * @param files the unit's compiled class files, line numbers included
     */
    static String numbered(String text, Map<String, ClassNode> originals, Map<String, byte[]> files) {
        if (files == null) {
            return null;
        }
        Map<String, List<ClassNode>> wanted = byPlace(originals.values());
        Map<String, List<ClassNode>> had = byPlace(files.values().stream().map(MemberOrder::withLines).toList());
        if (!wanted.keySet().equals(had.keySet())) {
            return null;
        }
        List<Mark> marks = new ArrayList<>();
        boolean moved = false;
        for (Map.Entry<String, List<ClassNode>> place : wanted.entrySet()) {
            List<ClassNode> others = had.get(place.getKey());
            if (others.size() != place.getValue().size()) {
                return null;
            }
            for (int i = 0; i < others.size(); i++) {
                int line = firstLine(others.get(i));
                if (line <= 0) {
                    return null;
                }
                moved |= number(others.get(i).name) != number(place.getValue().get(i).name);
                marks.add(new Mark(others.get(i).outerClass, line, number(place.getValue().get(i).name)));
            }
        }
        return moved ? reorder(text, marks) : null;
    }

    /**
     * The maps of enum switches in the original's order: the class that holds them has a field for
     * each enum in the order the source first switches on them, and fills them in the opposite
     * order.
     *
     * @param files the unit's compiled class files, line numbers included
     */
    static String switchMaps(String text, Map<String, ClassNode> originals, Map<String, byte[]> files) {
        if (files == null) {
            return null;
        }
        List<String> wanted = maps(originals.values());
        List<ClassNode> compiled = files.values().stream().map(MemberOrder::withLines).toList();
        List<String> had = maps(compiled);
        if (wanted == null || had == null || wanted.size() < 2 || wanted.equals(had) || wanted.size() != had.size()
                || !wanted.containsAll(had)) {
            return null;
        }
        List<Mark> marks = new ArrayList<>();
        for (ClassNode node : compiled) {
            for (MethodNode method : node.methods) {
                int line = 0;
                for (AbstractInsnNode insn : method.instructions) {
                    if (insn instanceof LineNumberNode mark) {
                        line = mark.line;
                    } else if (line > 0 && insn.getOpcode() == Opcodes.GETSTATIC && wanted.contains(((FieldInsnNode) insn).name)) {
                        marks.add(new Mark(null, line, wanted.indexOf(((FieldInsnNode) insn).name)));
                    }
                }
            }
        }
        return reorder(text, marks);
    }

    private static ClassNode withLines(byte[] file) {
        ClassNode node = new ClassNode();
        new ClassReader(file).accept(node, ClassReader.SKIP_FRAMES);
        return node;
    }

    /** The names of the switch map fields in the order of their class, null when more than one class holds such fields. */
    private static List<String> maps(Iterable<ClassNode> classes) {
        List<String> names = null;
        for (ClassNode node : classes) {
            List<String> own = new ArrayList<>();
            for (FieldNode field : node.fields) {
                if (field.name.startsWith("$SwitchMap$")) {
                    own.add(field.name);
                }
            }
            if (!own.isEmpty()) {
                if (names != null) {
                    return null;
                }
                names = own;
            }
        }
        return names == null ? List.of() : names;
    }

    /** The anonymous classes by the class and method they are written in, each list in the order of the numbers. */
    private static Map<String, List<ClassNode>> byPlace(Iterable<ClassNode> classes) {
        Map<String, List<ClassNode>> places = new TreeMap<>();
        for (ClassNode node : classes) {
            if (node.outerClass != null && number(node.name) > 0 && node.name.startsWith(node.outerClass + "$")
                    && node.name.indexOf('$', node.outerClass.length() + 1) < 0) {
                places.computeIfAbsent(node.outerClass + " " + node.outerMethod + node.outerMethodDesc, place -> new ArrayList<>()).add(node);
            }
        }
        for (List<ClassNode> list : places.values()) {
            list.sort(Comparator.comparingInt(node -> number(node.name)));
        }
        return places;
    }

    /** The number an anonymous class is named by, 0 for any other class. */
    private static int number(String name) {
        int at = name.lastIndexOf('$') + 1;
        if (at == 0 || at == name.length() || name.length() - at > 6) {
            return 0;
        }
        for (int i = at; i < name.length(); i++) {
            if (!Character.isDigit(name.charAt(i))) {
                return 0;
            }
        }
        return Integer.parseInt(name.substring(at));
    }

    private static int firstLine(ClassNode node) {
        int first = 0;
        for (MethodNode method : node.methods) {
            for (AbstractInsnNode insn : method.instructions) {
                if (insn instanceof LineNumberNode mark && (first == 0 || mark.line < first)) {
                    first = mark.line;
                }
            }
        }
        return first;
    }

    private static String reorder(String text, List<Mark> marks) {
        SourceForms.Parsed parsed = marks.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        List<Integer> starts = new ArrayList<>();
        starts.add(0);
        for (int at = text.indexOf('\n'); at >= 0; at = text.indexOf('\n', at + 1)) {
            starts.add(at + 1);
        }
        // {owner, offset of the line's first character that is not blank, key}
        List<Object[]> places = new ArrayList<>();
        for (Mark mark : marks) {
            if (mark.line() > starts.size()) {
                return null;
            }
            int at = starts.get(mark.line() - 1);
            while (at < text.length() && text.charAt(at) != '\n' && Character.isWhitespace(text.charAt(at))) {
                at++;
            }
            places.add(new Object[] {mark.owner(), at, mark.key()});
        }
        String packageName = parsed.unit.getPackageName() == null ? "" : parsed.unit.getPackageName().toString().replace('.', '/') + "/";
        StringBuilder out = new StringBuilder();
        int from = 0;
        for (Tree type : parsed.unit.getTypeDecls()) {
            if (type instanceof ClassTree top && parsed.start(top) >= from && parsed.end(top) > parsed.start(top)) {
                out.append(text, from, parsed.start(top)).append(render(parsed, top, packageName + top.getSimpleName(), places));
                from = parsed.end(top);
            }
        }
        String ordered = out.append(text, from, text.length()).toString();
        return ordered.equals(text) ? null : ordered;
    }

    /** The text of a class with its members, and those of the classes nested in it, in the order the marks ask for. */
    private static String render(SourceForms.Parsed parsed, ClassTree type, String name, List<Object[]> places) {
        String text = parsed.text;
        String whole = parsed.text(type);
        List<? extends Tree> members = type.getMembers();
        int count = members.size();
        if (count == 0) {
            return whole;
        }
        int[] start = new int[count];
        int[] end = new int[count];
        // 0 a field or an initializer, 1 a method, 2 a class.
        int[] sort = new int[count];
        Integer[] key = new Integer[count];
        for (int i = 0; i < count; i++) {
            Tree member = members.get(i);
            start[i] = parsed.start(member);
            end[i] = parsed.end(member);
            if (start[i] < 0 || end[i] <= start[i] || start[i] < (i == 0 ? parsed.start(type) : end[i - 1]) || end[i] > parsed.end(type)
                    || ";}".indexOf(text.charAt(end[i] - 1)) < 0) {
                return whole;
            }
            sort[i] = member instanceof ClassTree ? 2 : member.getKind() == Tree.Kind.METHOD ? 1 : 0;
            for (Object[] place : places) {
                int at = (Integer) place[1];
                if ((place[0] == null || place[0].equals(name)) && at >= start[i] && at < end[i]
                        && (key[i] == null || (Integer) place[2] < key[i])) {
                    key[i] = (Integer) place[2];
                }
            }
        }
        int first = start[0];
        while (first > 0 && Character.isWhitespace(text.charAt(first - 1))) {
            first--;
        }
        List<Integer> order = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            order.add(i);
        }
        if (type.getKind() == Tree.Kind.CLASS || type.getKind() == Tree.Kind.INTERFACE) {
            long[] rank = ranks(sort, key);
            if (rank != null) {
                order.sort(Comparator.comparingLong(i -> rank[i]));
            }
        }
        StringBuilder out = new StringBuilder(text.substring(parsed.start(type), first));
        for (int i : order) {
            out.append(text, i == 0 ? first : end[i - 1], start[i]);
            out.append(members.get(i) instanceof ClassTree nested
                    ? render(parsed, nested, name + "$" + nested.getSimpleName(), places) : text.substring(start[i], end[i]));
        }
        return out.append(text, end[count - 1], parsed.end(type)).toString();
    }

    /**
     * What to sort the members by so that the keys rise: a field or method without a key stays
     * behind the one of its sort in front of it, a class without one stays at the end. Null when
     * the keys rise already or cannot: fields and methods are not moved past their own sort.
     */
    private static long[] ranks(int[] sort, Integer[] key) {
        int count = sort.length;
        long[] rank = new long[count];
        int[] last = {-1, -1};
        int before = -1;
        boolean rising = true;
        for (int i = 0; i < count; i++) {
            if (key[i] != null) {
                rising &= key[i] >= before;
                before = key[i];
            }
            int own;
            if (sort[i] == 2) {
                own = key[i] != null ? key[i] : Integer.MAX_VALUE;
            } else {
                if (key[i] != null && key[i] < last[sort[i]]) {
                    return null;
                }
                own = key[i] != null ? key[i] : last[sort[i]];
                last[sort[i]] = own;
            }
            rank[i] = ((own + 1L) * 3 + sort[i]) * count + i;
        }
        return rising ? null : rank;
    }
}
