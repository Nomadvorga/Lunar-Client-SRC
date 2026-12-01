package lunardeobf;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ConstantDynamic;
import org.objectweb.asm.Handle;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.IincInsnNode;
import org.objectweb.asm.tree.InnerClassNode;
import org.objectweb.asm.tree.IntInsnNode;
import org.objectweb.asm.tree.InvokeDynamicInsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.LookupSwitchInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.MultiANewArrayInsnNode;
import org.objectweb.asm.tree.RecordComponentNode;
import org.objectweb.asm.tree.TableSwitchInsnNode;
import org.objectweb.asm.tree.TryCatchBlockNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.objectweb.asm.util.Printer;

/**
 * Compares the classes compiled from one source file with the original classes of the same unit.
 *
 * <p>Everything a class file states is compared: version, flags, hierarchy, generic signatures,
 * annotations, nesting attributes, every field, every method header and every instruction with its
 * operands, constants, jump targets and exception table. Debug information (line numbers, local
 * variable names, source file) and stack map frames are not compared.
 *
 * <p>Names the compiler invents are compared up to a consistent one-to-one renaming: synthetic
 * members (lambda bodies, accessors, captured-variable fields) and anonymous or local class names.
 * Each such allowance, and the few other benign ones, is reported in {@link Result#tolerated}:
 * <ul>
 * <li>record-attribute, bridge-flag, throws-clauses: metadata the obfuscator removed from the
 *     original, so only the compiled side has it;
 * <li>method-parameters: the same for the MethodParameters attribute;
 * <li>enum-values-helper: javac 15+ moves the enum constant array into a private $values()
 *     method; when the original builds it inline the helper is inlined before comparing;
 * <li>object-method-owner: javac 18+ names the interface, not Object, as owner of toString() etc.;
 * <li>local-slots: local variables numbered differently but used identically;
 * <li>member-order: the same fields and methods declared in a different order.
 * </ul>
 */
final class ClassDiff {
    static final String SYNTHETIC_NAMES = "synthetic-names";
    static final String ANONYMOUS_NAMES = "anonymous-class-names";
    static final String LOCAL_SLOTS = "local-slots";
    static final String RECORD_ATTRIBUTE = "record-attribute";
    static final String METHOD_PARAMETERS = "method-parameters";
    static final String OBJECT_METHOD_OWNER = "object-method-owner";
    static final String MEMBER_ORDER = "member-order";
    static final String BRIDGE_FLAG = "bridge-flag";
    static final String ENUM_VALUES_HELPER = "enum-values-helper";
    static final String THROWS_CLAUSES = "throws-clauses";

    static final class Result {
        final List<String> diffs = new ArrayList<>();
        final Set<String> tolerated = new TreeSet<>();
        int diffCount;
        /**
         * Compiled-side methods with a difference inside them: {owner, name, descriptor}. Another
         * decompiler's version of just these methods may be all a source needs.
         */
        final Set<List<String>> differingMethods = new java.util.LinkedHashSet<>();
        /** A difference outside any method body: no method swap can repair it. */
        boolean structural;

        boolean matches() {
            return diffCount == 0;
        }

        /** Coarse reason for statistics: the part before the first colon of the first difference. */
        String category() {
            if (diffs.isEmpty()) {
                return "";
            }
            String first = diffs.get(0);
            int colon = first.indexOf(':');
            return colon < 0 ? first : first.substring(0, colon);
        }
    }

    private static final int MAX_DIFFS = 12;
    private static final int FLAGS = 0xFFFF;
    private static final Set<String> OBJECT_METHODS = Set.of(
            "toString()Ljava/lang/String;", "hashCode()I", "equals(Ljava/lang/Object;)Z",
            "getClass()Ljava/lang/Class;", "notify()V", "notifyAll()V", "wait()V", "wait(J)V", "wait(JI)V");

    private final Map<String, ClassNode> original;
    private final Map<String, ClassNode> compiled;
    private final Map<String, String> classToOriginal = new HashMap<>();
    private final Map<String, String> classToCompiled = new HashMap<>();
    private final Set<String> looseOriginal = new HashSet<>();
    private final Set<String> looseCompiled = new HashSet<>();
    /** Synthetic members, keyed by kind, original owner, name and original-form descriptor. */
    private final Map<String, String> memberToOriginal = new HashMap<>();
    private final Map<String, String> memberToCompiled = new HashMap<>();
    private final boolean ignoreThrows;
    private boolean discovering;
    private Result result = new Result();
    private String where = "";
    private List<String> currentMethod;

    private ClassDiff(Map<String, ClassNode> original, Map<String, ClassNode> compiled, boolean ignoreThrows) {
        this.original = original;
        this.compiled = compiled;
        this.ignoreThrows = ignoreThrows;
    }

    static ClassNode read(byte[] classBytes) {
        ClassNode node = new ClassNode();
        new ClassReader(classBytes).accept(node, ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
        return node;
    }

    /** Both maps are keyed by internal class name and hold every class of one compilation unit. */
    static Result compare(Map<String, ClassNode> original, Map<String, ClassNode> compiled) {
        return compare(original, compiled, false);
    }

    /**
     * @param ignoreThrows the original JAR has no Exceptions attribute on any method, so a throws
     *     clause on the compiled side is not a difference
     */
    static Result compare(Map<String, ClassNode> original, Map<String, ClassNode> compiled, boolean ignoreThrows) {
        return new ClassDiff(original, compiled, ignoreThrows).run();
    }

    /** Inlines javac 15+'s private static $values() into the static initializer when the original has no such helper. */
    private boolean inlineEnumValuesHelper(ClassNode a, ClassNode b) {
        if ((b.access & Opcodes.ACC_ENUM) == 0) {
            return false;
        }
        String desc = "()[L" + b.name + ";";
        MethodNode helper = null;
        MethodNode init = null;
        for (MethodNode m : b.methods) {
            if (m.name.equals("$values") && m.desc.equals(desc) && synthetic(m.access)) {
                helper = m;
            } else if (m.name.equals("<clinit>")) {
                init = m;
            }
        }
        if (helper == null || init == null || !helper.tryCatchBlocks.isEmpty()) {
            return false;
        }
        for (MethodNode m : a.methods) {
            if (synthetic(m.access) && (m.access & Opcodes.ACC_STATIC) != 0 && m.desc.equals("()[L" + a.name + ";")) {
                return false;
            }
        }
        MethodInsnNode call = null;
        for (AbstractInsnNode insn : init.instructions) {
            if (insn instanceof MethodInsnNode m && m.getOpcode() == Opcodes.INVOKESTATIC && m.owner.equals(b.name)
                    && m.name.equals("$values") && m.desc.equals(desc)) {
                if (call != null) {
                    return false;
                }
                call = m;
            }
        }
        if (call == null) {
            return false;
        }
        List<AbstractInsnNode> body = new ArrayList<>();
        for (AbstractInsnNode insn : helper.instructions) {
            int op = insn.getOpcode();
            if (op < 0) {
                continue;
            }
            if (insn instanceof JumpInsnNode || insn instanceof TableSwitchInsnNode || insn instanceof LookupSwitchInsnNode) {
                return false;
            }
            body.add(insn);
        }
        if (body.isEmpty() || body.get(body.size() - 1).getOpcode() != Opcodes.ARETURN) {
            return false;
        }
        body.remove(body.size() - 1);
        for (AbstractInsnNode insn : body) {
            init.instructions.insertBefore(call, insn.clone(Map.of()));
        }
        init.instructions.remove(call);
        b.methods.remove(helper);
        return true;
    }

    private Result run() {
        boolean inlinedEnumHelper = false;
        for (Map.Entry<String, ClassNode> e : original.entrySet()) {
            ClassNode b = compiled.get(e.getKey());
            if (b != null) {
                inlinedEnumHelper |= inlineEnumValuesHelper(e.getValue(), b);
            }
        }
        for (String name : original.keySet()) {
            if (compiled.containsKey(name)) {
                registerSameNamedSynthetics(name, name);
            } else {
                looseOriginal.add(name);
            }
        }
        for (String name : compiled.keySet()) {
            if (!original.containsKey(name)) {
                looseCompiled.add(name);
            }
        }
        // Discovery: learn which invented names correspond, until nothing new turns up.
        discovering = true;
        for (int pass = 0; pass < 8; pass++) {
            int before = classToOriginal.size() + memberToOriginal.size();
            result = new Result();
            compareAll();
            pairLeftoverSynthetics();
            if (classToOriginal.size() + memberToOriginal.size() == before) {
                break;
            }
        }
        discovering = false;
        result = new Result();
        compareAll();
        for (String name : new TreeSet<>(looseOriginal)) {
            if (!classToCompiled.containsKey(name)) {
                where = name;
                diff("class-set", "not produced by the compiled source");
            }
        }
        for (String name : new TreeSet<>(looseCompiled)) {
            if (!classToOriginal.containsKey(name)) {
                where = name;
                diff("class-set", "compiled source produced an extra class");
            }
        }
        if (!classToOriginal.isEmpty()) {
            result.tolerated.add(ANONYMOUS_NAMES);
        }
        if (inlinedEnumHelper) {
            result.tolerated.add(ENUM_VALUES_HELPER);
        }
        for (Map.Entry<String, String> e : memberToCompiled.entrySet()) {
            String key = e.getKey();
            String originalName = key.substring(key.indexOf('.') + 1, memberNameEnd(key));
            if (!originalName.equals(e.getValue())) {
                result.tolerated.add(SYNTHETIC_NAMES);
                break;
            }
        }
        return result;
    }

    private static int memberNameEnd(String key) {
        int paren = key.indexOf('(');
        return paren >= 0 ? paren : key.lastIndexOf(':');
    }

    private void compareAll() {
        for (String name : new TreeSet<>(original.keySet())) {
            String other = compiled.containsKey(name) ? name : classToCompiled.get(name);
            if (other != null) {
                compareClass(original.get(name), compiled.get(other));
            }
        }
    }

    // ------------------------------------------------------------ reporting

    private void diff(String category, String message) {
        if (discovering) {
            return;
        }
        result.diffCount++;
        if (currentMethod != null) {
            result.differingMethods.add(currentMethod);
        } else {
            result.structural = true;
        }
        if (result.diffs.size() < MAX_DIFFS) {
            result.diffs.add(category + ": " + where + ": " + message);
        }
    }

    private void tolerate(String kind) {
        result.tolerated.add(kind);
    }

    // ------------------------------------------------------------ name correspondence

    private String toOriginalClass(String compiledName) {
        return classToOriginal.getOrDefault(compiledName, compiledName);
    }

    /** Rewrites compiled-side class names inside a descriptor, signature or annotation text. */
    private String toOriginalText(String text) {
        if (text == null || classToOriginal.isEmpty()) {
            return text;
        }
        String out = text;
        for (Map.Entry<String, String> e : classToOriginal.entrySet()) {
            if (out.contains(e.getKey())) {
                out = out.replace('L' + e.getKey() + ';', 'L' + e.getValue() + ';')
                        .replace('L' + e.getKey() + '<', 'L' + e.getValue() + '<');
            }
        }
        return out;
    }

    private static boolean inventedClassName(ClassNode node) {
        for (InnerClassNode inner : node.innerClasses) {
            if (inner.name.equals(node.name)) {
                return inner.outerName == null;
            }
        }
        return false;
    }

    private boolean sameClass(String a, String b) {
        if (a == null || b == null) {
            return a == null && b == null;
        }
        if (a.startsWith("[") || b.startsWith("[")) {
            return sameDesc(a, b);
        }
        if (a.equals(toOriginalClass(b))) {
            return !classToCompiled.containsKey(a) || classToCompiled.get(a).equals(b);
        }
        if (looseOriginal.contains(a) && looseCompiled.contains(b)
                && !classToCompiled.containsKey(a) && !classToOriginal.containsKey(b)
                && inventedClassName(original.get(a)) && inventedClassName(compiled.get(b))) {
            classToCompiled.put(a, b);
            classToOriginal.put(b, a);
            registerSameNamedSynthetics(a, b);
            return true;
        }
        return false;
    }

    private boolean sameDesc(String a, String b) {
        if (a == null || b == null) {
            return a == null && b == null;
        }
        if (a.equals(b) && looseCompiled.isEmpty()) {
            return true;
        }
        if (a.equals(toOriginalText(b))) {
            return true;
        }
        if (looseCompiled.isEmpty() || a.isEmpty() || b.isEmpty()) {
            return false;
        }
        Type[] ta;
        Type[] tb;
        try {
            if (a.charAt(0) == '(') {
                if (b.charAt(0) != '(') {
                    return false;
                }
                Type[] argsA = Type.getArgumentTypes(a);
                Type[] argsB = Type.getArgumentTypes(b);
                ta = Arrays.copyOf(argsA, argsA.length + 1);
                tb = Arrays.copyOf(argsB, argsB.length + 1);
                ta[argsA.length] = Type.getReturnType(a);
                tb[argsB.length] = Type.getReturnType(b);
            } else {
                ta = new Type[] {Type.getType(a)};
                tb = new Type[] {Type.getType(b)};
            }
        } catch (RuntimeException e) {
            return false;
        }
        if (ta.length != tb.length) {
            return false;
        }
        for (int i = 0; i < ta.length; i++) {
            Type x = ta[i];
            Type y = tb[i];
            if (x.getSort() != y.getSort()) {
                return false;
            }
            if (x.getSort() == Type.ARRAY) {
                if (x.getDimensions() != y.getDimensions()) {
                    return false;
                }
                x = x.getElementType();
                y = y.getElementType();
                if (x.getSort() != y.getSort()) {
                    return false;
                }
            }
            if (x.getSort() == Type.OBJECT) {
                if (!sameClass(x.getInternalName(), y.getInternalName())) {
                    return false;
                }
            } else if (!x.equals(y)) {
                return false;
            }
        }
        return true;
    }

    private static String memberKey(char kind, String owner, String name, String desc) {
        return kind == 'F' ? "F" + owner + '.' + name + ':' + desc : "M" + owner + '.' + name + desc;
    }

    private void pairMembers(char kind, String ownerOriginal, String nameOriginal, String nameCompiled, String descOriginal) {
        memberToCompiled.put(memberKey(kind, ownerOriginal, nameOriginal, descOriginal), nameCompiled);
        memberToOriginal.put(memberKey(kind, ownerOriginal, nameCompiled, descOriginal), nameOriginal);
    }

    private void registerSameNamedSynthetics(String originalName, String compiledName) {
        ClassNode a = original.get(originalName);
        ClassNode b = compiled.get(compiledName);
        for (FieldNode fa : a.fields) {
            if (synthetic(fa.access)) {
                for (FieldNode fb : b.fields) {
                    if (synthetic(fb.access) && fb.name.equals(fa.name) && fa.desc.equals(toOriginalText(fb.desc))) {
                        pairMembers('F', a.name, fa.name, fb.name, fa.desc);
                    }
                }
            }
        }
        for (MethodNode ma : a.methods) {
            if (synthetic(ma.access)) {
                for (MethodNode mb : b.methods) {
                    if (synthetic(mb.access) && mb.name.equals(ma.name) && ma.desc.equals(toOriginalText(mb.desc))) {
                        pairMembers('M', a.name, ma.name, mb.name, ma.desc);
                    }
                }
            }
        }
    }

    private static boolean synthetic(int access) {
        return (access & Opcodes.ACC_SYNTHETIC) != 0;
    }

    private boolean sameMember(char kind, String ownerA, String nameA, String descA, String ownerB, String nameB, String descB) {
        if (!sameClass(ownerA, ownerB) || !sameDesc(descA, descB)) {
            return false;
        }
        String forward = memberToCompiled.get(memberKey(kind, ownerA, nameA, descA));
        if (forward != null) {
            return forward.equals(nameB);
        }
        if (memberToOriginal.containsKey(memberKey(kind, ownerA, nameB, descA))) {
            return false;
        }
        if (nameA.equals(nameB)) {
            return true;
        }
        ClassNode a = original.get(ownerA);
        ClassNode b = compiled.get(classToCompiled.getOrDefault(ownerA, ownerA));
        if (a == null || b == null || !declaresSynthetic(a, kind, nameA, descA, false)
                || !declaresSynthetic(b, kind, nameB, descA, true)) {
            return false;
        }
        pairMembers(kind, ownerA, nameA, nameB, descA);
        return true;
    }

    private boolean declaresSynthetic(ClassNode node, char kind, String name, String descOriginal, boolean compiledSide) {
        if (kind == 'F') {
            for (FieldNode f : node.fields) {
                if (f.name.equals(name) && synthetic(f.access)
                        && descOriginal.equals(compiledSide ? toOriginalText(f.desc) : f.desc)) {
                    return true;
                }
            }
        } else {
            for (MethodNode m : node.methods) {
                if (m.name.equals(name) && synthetic(m.access)
                        && descOriginal.equals(compiledSide ? toOriginalText(m.desc) : m.desc)) {
                    return true;
                }
            }
        }
        return false;
    }

    /** Synthetic members nothing refers to are paired when exactly one candidate fits. */
    private void pairLeftoverSynthetics() {
        for (String name : original.keySet()) {
            ClassNode a = original.get(name);
            ClassNode b = compiled.get(compiled.containsKey(name) ? name : classToCompiled.getOrDefault(name, ""));
            if (b == null) {
                continue;
            }
            Map<String, List<String>> freeA = new HashMap<>();
            Map<String, List<String>> freeB = new HashMap<>();
            for (FieldNode f : a.fields) {
                if (synthetic(f.access) && !memberToCompiled.containsKey(memberKey('F', a.name, f.name, f.desc))) {
                    freeA.computeIfAbsent("F" + f.desc + '#' + f.access, k -> new ArrayList<>()).add(f.name);
                }
            }
            for (FieldNode f : b.fields) {
                String desc = toOriginalText(f.desc);
                if (synthetic(f.access) && !memberToOriginal.containsKey(memberKey('F', a.name, f.name, desc))) {
                    freeB.computeIfAbsent("F" + desc + '#' + f.access, k -> new ArrayList<>()).add(f.name);
                }
            }
            for (MethodNode m : a.methods) {
                if (synthetic(m.access) && !memberToCompiled.containsKey(memberKey('M', a.name, m.name, m.desc))) {
                    freeA.computeIfAbsent("M" + m.desc + '#' + m.access, k -> new ArrayList<>()).add(m.name);
                }
            }
            for (MethodNode m : b.methods) {
                String desc = toOriginalText(m.desc);
                if (synthetic(m.access) && !memberToOriginal.containsKey(memberKey('M', a.name, m.name, desc))) {
                    freeB.computeIfAbsent("M" + desc + '#' + m.access, k -> new ArrayList<>()).add(m.name);
                }
            }
            for (Map.Entry<String, List<String>> e : freeA.entrySet()) {
                List<String> candidates = freeB.get(e.getKey());
                if (e.getValue().size() == 1 && candidates != null && candidates.size() == 1) {
                    String key = e.getKey();
                    pairMembers(key.charAt(0), a.name, e.getValue().get(0), candidates.get(0),
                            key.substring(1, key.lastIndexOf('#')));
                }
            }
        }
    }

    // ------------------------------------------------------------ class

    private void compareClass(ClassNode a, ClassNode b) {
        where = a.name;
        if ((a.version & 0xFFFF) != (b.version & 0xFFFF)) {
            diff("version", "class file version " + (a.version & 0xFFFF) + " vs compiled " + (b.version & 0xFFFF));
        }
        if ((a.access & FLAGS) != (b.access & FLAGS)) {
            diff("header", "access flags " + hex(a.access & FLAGS) + " vs compiled " + hex(b.access & FLAGS));
        }
        if (!sameClass(a.superName, b.superName)) {
            diff("header", "superclass " + a.superName + " vs compiled " + b.superName);
        }
        if (a.interfaces.size() != b.interfaces.size()) {
            diff("header", "interfaces " + a.interfaces + " vs compiled " + b.interfaces);
        } else {
            for (int i = 0; i < a.interfaces.size(); i++) {
                if (!sameClass(a.interfaces.get(i), b.interfaces.get(i))) {
                    diff("header", "interfaces " + a.interfaces + " vs compiled " + b.interfaces);
                    break;
                }
            }
        }
        if (!Objects.equals(a.signature, toOriginalText(b.signature))) {
            diff("signature", "class signature " + a.signature + " vs compiled " + b.signature);
        }
        if (!sameClass(a.outerClass, b.outerClass)) {
            diff("nesting", "enclosing class " + a.outerClass + " vs compiled " + b.outerClass);
        } else if ((a.outerMethod == null) != (b.outerMethod == null)
                || a.outerMethod != null && !sameMember('M', a.outerClass, a.outerMethod, a.outerMethodDesc,
                        b.outerClass, b.outerMethod, b.outerMethodDesc)) {
            diff("nesting", "enclosing method " + a.outerMethod + a.outerMethodDesc + " vs compiled "
                    + b.outerMethod + b.outerMethodDesc);
        }
        if (!sameClass(a.nestHostClass, b.nestHostClass)) {
            diff("nesting", "nest host " + a.nestHostClass + " vs compiled " + b.nestHostClass);
        }
        compareNameSets("nesting", "nest members", a.nestMembers, b.nestMembers);
        compareNameSets("header", "permitted subclasses", a.permittedSubclasses, b.permittedSubclasses);
        compareInnerClasses(a, b);
        compareRecord(a, b);
        compareAnnotations("class", annotations(a.visibleAnnotations, a.invisibleAnnotations,
                a.visibleTypeAnnotations, a.invisibleTypeAnnotations), annotations(b.visibleAnnotations,
                b.invisibleAnnotations, b.visibleTypeAnnotations, b.invisibleTypeAnnotations));
        compareFields(a, b);
        compareMethods(a, b);
        where = a.name;
    }

    private static String hex(int value) {
        return "0x" + Integer.toHexString(value);
    }

    private void compareNameSets(String category, String what, List<String> a, List<String> b) {
        Set<String> sa = new TreeSet<>(a == null ? List.of() : a);
        Set<String> sb = new TreeSet<>();
        for (String name : b == null ? List.<String>of() : b) {
            sb.add(toOriginalClass(name));
        }
        if (!sa.equals(sb)) {
            diff(category, what + " " + sa + " vs compiled " + sb);
        }
    }

    private void compareInnerClasses(ClassNode a, ClassNode b) {
        Set<String> sa = new TreeSet<>();
        Set<String> sb = new TreeSet<>();
        for (InnerClassNode inner : a.innerClasses) {
            sa.add(inner.name + " outer=" + inner.outerName + " inner=" + inner.innerName + " " + hex(inner.access));
        }
        for (InnerClassNode inner : b.innerClasses) {
            sb.add(toOriginalClass(inner.name) + " outer=" + (inner.outerName == null ? null : toOriginalClass(inner.outerName))
                    + " inner=" + inner.innerName + " " + hex(inner.access));
        }
        if (!sa.equals(sb)) {
            Set<String> onlyA = new TreeSet<>(sa);
            onlyA.removeAll(sb);
            Set<String> onlyB = new TreeSet<>(sb);
            onlyB.removeAll(sa);
            diff("inner-classes", "InnerClasses entries only in original " + onlyA + ", only in compiled " + onlyB);
        }
    }

    private void compareRecord(ClassNode a, ClassNode b) {
        boolean recordA = a.recordComponents != null;
        boolean recordB = b.recordComponents != null;
        if (recordA != recordB) {
            if (!recordA && "java/lang/Record".equals(a.superName)) {
                // The original lost the attribute to the obfuscator; the class body is still compared.
                tolerate(RECORD_ATTRIBUTE);
            } else {
                diff("header", "Record attribute " + recordA + " vs compiled " + recordB);
            }
            return;
        }
        if (recordA) {
            List<String> ca = new ArrayList<>();
            List<String> cb = new ArrayList<>();
            for (RecordComponentNode c : a.recordComponents) {
                ca.add(c.name + ":" + c.descriptor + ":" + c.signature);
            }
            for (RecordComponentNode c : b.recordComponents) {
                cb.add(c.name + ":" + toOriginalText(c.descriptor) + ":" + toOriginalText(c.signature));
            }
            if (!ca.equals(cb)) {
                diff("header", "record components " + ca + " vs compiled " + cb);
            }
        }
    }

    // ------------------------------------------------------------ annotations

    @SafeVarargs
    private static List<String> annotations(List<? extends AnnotationNode>... lists) {
        List<String> out = new ArrayList<>();
        for (int i = 0; i < lists.length; i++) {
            if (lists[i] != null) {
                for (AnnotationNode node : lists[i]) {
                    StringBuilder text = new StringBuilder(i % 2 == 0 ? "visible " : "invisible ");
                    if (node instanceof org.objectweb.asm.tree.TypeAnnotationNode type) {
                        text.append("type[").append(type.typeRef).append(' ').append(type.typePath).append("] ");
                    }
                    appendAnnotation(text, node);
                    out.add(text.toString());
                }
            }
        }
        Collections.sort(out);
        return out;
    }

    private static void appendAnnotation(StringBuilder out, AnnotationNode node) {
        out.append(node.desc).append('(');
        if (node.values != null) {
            for (int i = 0; i + 1 < node.values.size(); i += 2) {
                out.append(node.values.get(i)).append('=');
                appendValue(out, node.values.get(i + 1));
                out.append(',');
            }
        }
        out.append(')');
    }

    private static void appendValue(StringBuilder out, Object value) {
        if (value instanceof AnnotationNode nested) {
            appendAnnotation(out, nested);
        } else if (value instanceof List<?> list) {
            out.append('[');
            for (Object item : list) {
                appendValue(out, item);
                out.append(',');
            }
            out.append(']');
        } else if (value instanceof String[] enumValue) {
            out.append(enumValue[0]).append('.').append(enumValue[1]);
        } else if (value != null && value.getClass().isArray()) {
            int length = java.lang.reflect.Array.getLength(value);
            out.append('[');
            for (int i = 0; i < length; i++) {
                out.append(java.lang.reflect.Array.get(value, i)).append(',');
            }
            out.append(']');
        } else {
            out.append(value == null ? "null" : value.getClass().getSimpleName() + ":" + value);
        }
    }

    private void compareAnnotations(String what, List<String> a, List<String> b) {
        List<String> mapped = new ArrayList<>(b.size());
        for (String text : b) {
            mapped.add(toOriginalText(text));
        }
        Collections.sort(mapped);
        if (!a.equals(mapped)) {
            List<String> onlyA = new ArrayList<>(a);
            for (String text : mapped) {
                onlyA.remove(text);
            }
            List<String> onlyB = new ArrayList<>(mapped);
            for (String text : a) {
                onlyB.remove(text);
            }
            diff("annotations", what + " annotations only in original " + onlyA + ", only in compiled " + onlyB);
        }
    }

    // ------------------------------------------------------------ fields

    private void compareFields(ClassNode a, ClassNode b) {
        Map<String, FieldNode> byKey = new HashMap<>();
        for (FieldNode f : b.fields) {
            byKey.put(f.name + ':' + toOriginalText(f.desc), f);
        }
        List<String> orderA = new ArrayList<>();
        Set<FieldNode> used = Collections.newSetFromMap(new IdentityHashMap<>());
        for (FieldNode fa : a.fields) {
            where = a.name + "." + fa.name;
            String nameB = fa.name;
            if (synthetic(fa.access)) {
                nameB = memberToCompiled.get(memberKey('F', a.name, fa.name, fa.desc));
            }
            FieldNode fb = nameB == null ? null : byKey.get(nameB + ':' + fa.desc);
            if (fb == null) {
                diff("field-set", "field " + fa.desc + " is missing from the compiled class");
                continue;
            }
            used.add(fb);
            if (!synthetic(fa.access)) {
                orderA.add(fa.name);
            }
            if ((fa.access & FLAGS) != (fb.access & FLAGS)) {
                diff("field", "access flags " + hex(fa.access & FLAGS) + " vs compiled " + hex(fb.access & FLAGS));
            }
            if (!Objects.equals(fa.signature, toOriginalText(fb.signature))) {
                diff("signature", "field signature " + fa.signature + " vs compiled " + fb.signature);
            }
            if (!Objects.equals(fa.value, fb.value)) {
                diff("field", "constant value " + fa.value + " vs compiled " + fb.value);
            }
            compareAnnotations("field", annotations(fa.visibleAnnotations, fa.invisibleAnnotations,
                    fa.visibleTypeAnnotations, fa.invisibleTypeAnnotations), annotations(fb.visibleAnnotations,
                    fb.invisibleAnnotations, fb.visibleTypeAnnotations, fb.invisibleTypeAnnotations));
        }
        List<String> orderB = new ArrayList<>();
        for (FieldNode fb : b.fields) {
            if (!used.contains(fb)) {
                where = a.name + "." + fb.name;
                diff("field-set", "compiled class has an extra field " + fb.desc);
            } else if (!synthetic(fb.access)) {
                orderB.add(fb.name);
            }
        }
        if (!orderA.equals(orderB)) {
            tolerate(MEMBER_ORDER);
        }
    }

    // ------------------------------------------------------------ methods

    private void compareMethods(ClassNode a, ClassNode b) {
        Map<String, MethodNode> byKey = new HashMap<>();
        for (MethodNode m : b.methods) {
            byKey.put(m.name + toOriginalText(m.desc), m);
        }
        List<String> orderA = new ArrayList<>();
        Set<MethodNode> used = Collections.newSetFromMap(new IdentityHashMap<>());
        for (MethodNode ma : a.methods) {
            where = a.name + "." + ma.name + ma.desc;
            String nameB = ma.name;
            if (synthetic(ma.access)) {
                nameB = memberToCompiled.get(memberKey('M', a.name, ma.name, ma.desc));
            }
            MethodNode mb = nameB == null ? null : byKey.get(nameB + ma.desc);
            if (mb == null) {
                diff("method-set", (synthetic(ma.access) ? "synthetic " : "") + "method is missing from the compiled class");
                continue;
            }
            used.add(mb);
            if (!synthetic(ma.access)) {
                orderA.add(ma.name + ma.desc);
            }
            currentMethod = List.of(b.name, mb.name, mb.desc);
            compareMethod(a, ma, b, mb);
            currentMethod = null;
        }
        List<String> orderB = new ArrayList<>();
        for (MethodNode mb : b.methods) {
            if (!used.contains(mb)) {
                where = a.name + "." + mb.name + mb.desc;
                diff("method-set", "compiled class has an extra " + (synthetic(mb.access) ? "synthetic " : "") + "method");
            } else if (!synthetic(mb.access)) {
                orderB.add(mb.name + toOriginalText(mb.desc));
            }
        }
        if (!orderA.equals(orderB)) {
            tolerate(MEMBER_ORDER);
        }
    }

    private void compareMethod(ClassNode a, MethodNode ma, ClassNode b, MethodNode mb) {
        if ((ma.access & FLAGS) != (mb.access & FLAGS)) {
            if (((ma.access ^ mb.access) & FLAGS) == Opcodes.ACC_BRIDGE && synthetic(ma.access)
                    && (mb.access & Opcodes.ACC_BRIDGE) != 0) {
                tolerate(BRIDGE_FLAG);
            } else {
                diff("method-header", "access flags " + hex(ma.access & FLAGS) + " vs compiled " + hex(mb.access & FLAGS));
            }
        }
        Set<String> ea = new TreeSet<>(ma.exceptions);
        Set<String> eb = new TreeSet<>(mb.exceptions);
        if (!ea.equals(eb)) {
            if (ignoreThrows && ea.isEmpty()) {
                tolerate(THROWS_CLAUSES);
            } else {
                diff("method-header", "throws " + ea + " vs compiled " + eb);
            }
        }
        if (!Objects.equals(ma.signature, toOriginalText(mb.signature))) {
            diff("signature", "method signature " + ma.signature + " vs compiled " + mb.signature);
        }
        StringBuilder da = new StringBuilder();
        StringBuilder db = new StringBuilder();
        if (ma.annotationDefault != null) {
            appendValue(da, ma.annotationDefault);
        }
        if (mb.annotationDefault != null) {
            appendValue(db, mb.annotationDefault);
        }
        if (!da.toString().equals(toOriginalText(db.toString()))) {
            diff("annotations", "annotation default " + da + " vs compiled " + db);
        }
        compareAnnotations("method", annotations(ma.visibleAnnotations, ma.invisibleAnnotations,
                ma.visibleTypeAnnotations, ma.invisibleTypeAnnotations), annotations(mb.visibleAnnotations,
                mb.invisibleAnnotations, mb.visibleTypeAnnotations, mb.invisibleTypeAnnotations));
        compareAnnotations("parameter", parameterAnnotations(ma), parameterAnnotations(mb));
        boolean paramsA = ma.parameters != null && !ma.parameters.isEmpty();
        boolean paramsB = mb.parameters != null && !mb.parameters.isEmpty();
        if (paramsA != paramsB) {
            if (paramsA) {
                diff("method-header", "MethodParameters attribute is missing from the compiled method");
            } else {
                tolerate(METHOD_PARAMETERS);
            }
        }
        compareCode(ma, mb);
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static List<String> parameterAnnotations(MethodNode m) {
        List<String> out = new ArrayList<>();
        List<AnnotationNode>[][] groups = new List[][] {m.visibleParameterAnnotations, m.invisibleParameterAnnotations};
        for (int g = 0; g < groups.length; g++) {
            if (groups[g] == null) {
                continue;
            }
            // Index from the end: synthetic leading parameters may or may not be counted.
            int count = groups[g].length;
            for (int i = 0; i < count; i++) {
                if (groups[g][i] != null) {
                    for (AnnotationNode node : groups[g][i]) {
                        StringBuilder text = new StringBuilder(g == 0 ? "visible " : "invisible ")
                                .append("param[-").append(count - i).append("] ");
                        appendAnnotation(text, node);
                        out.add(text.toString());
                    }
                }
            }
        }
        Collections.sort(out);
        return out;
    }

    // ------------------------------------------------------------ code

    private static final class Code {
        final List<AbstractInsnNode> insns = new ArrayList<>();
        final Map<LabelNode, Integer> labels = new IdentityHashMap<>();

        Code(MethodNode m) {
            for (AbstractInsnNode insn : m.instructions) {
                if (insn instanceof LabelNode label) {
                    labels.put(label, insns.size());
                } else if (insn.getOpcode() >= 0) {
                    insns.add(insn);
                }
            }
        }

        int at(LabelNode label) {
            return labels.get(label);
        }
    }

    private void compareCode(MethodNode ma, MethodNode mb) {
        Code ca = new Code(ma);
        Code cb = new Code(mb);
        if (ca.insns.size() != cb.insns.size()) {
            int first = 0;
            int limit = Math.min(ca.insns.size(), cb.insns.size());
            Map<Integer, Integer> slots = new HashMap<>();
            Map<Integer, Integer> slotsBack = new HashMap<>();
            boolean was = discovering;
            // Locating the first divergence must not create name pairs from misaligned code.
            Map<String, String> savedM1 = new HashMap<>(memberToCompiled);
            Map<String, String> savedM2 = new HashMap<>(memberToOriginal);
            Map<String, String> savedC1 = new HashMap<>(classToCompiled);
            Map<String, String> savedC2 = new HashMap<>(classToOriginal);
            discovering = true;
            while (first < limit && sameInsn(ca, ca.insns.get(first), cb, cb.insns.get(first), slots, slotsBack) == null) {
                first++;
            }
            discovering = was;
            restore(memberToCompiled, savedM1);
            restore(memberToOriginal, savedM2);
            restore(classToCompiled, savedC1);
            restore(classToOriginal, savedC2);
            diff("code-length", ca.insns.size() + " instructions vs compiled " + cb.insns.size()
                    + ", first difference at #" + first + ": " + describe(ca, first) + " | " + describe(cb, first));
            return;
        }
        Map<Integer, Integer> slots = new HashMap<>();
        Map<Integer, Integer> slotsBack = new HashMap<>();
        for (int i = 0; i < ca.insns.size(); i++) {
            String problem = sameInsn(ca, ca.insns.get(i), cb, cb.insns.get(i), slots, slotsBack);
            if (problem != null) {
                diff("code", "instruction #" + i + " " + problem + ": " + describe(ca, i) + " | " + describe(cb, i));
                return;
            }
        }
        for (Map.Entry<Integer, Integer> e : slots.entrySet()) {
            if (!e.getKey().equals(e.getValue())) {
                tolerate(LOCAL_SLOTS);
                break;
            }
        }
        if (ma.tryCatchBlocks.size() != mb.tryCatchBlocks.size()) {
            diff("try-catch", ma.tryCatchBlocks.size() + " exception table entries vs compiled " + mb.tryCatchBlocks.size());
            return;
        }
        for (int i = 0; i < ma.tryCatchBlocks.size(); i++) {
            TryCatchBlockNode ta = ma.tryCatchBlocks.get(i);
            TryCatchBlockNode tb = mb.tryCatchBlocks.get(i);
            if (ca.at(ta.start) != cb.at(tb.start) || ca.at(ta.end) != cb.at(tb.end)
                    || ca.at(ta.handler) != cb.at(tb.handler) || !sameClass(ta.type, tb.type)) {
                diff("try-catch", "exception table entry #" + i + " differs");
                return;
            }
        }
    }

    private static void restore(Map<String, String> target, Map<String, String> saved) {
        if (target.size() != saved.size()) {
            target.clear();
            target.putAll(saved);
        }
    }

    private static String describe(Code code, int index) {
        if (index >= code.insns.size()) {
            return "(end)";
        }
        AbstractInsnNode insn = code.insns.get(index);
        String op = Printer.OPCODES[insn.getOpcode()];
        if (insn instanceof MethodInsnNode m) {
            return op + " " + m.owner + "." + m.name + m.desc;
        }
        if (insn instanceof FieldInsnNode f) {
            return op + " " + f.owner + "." + f.name + ":" + f.desc;
        }
        if (insn instanceof TypeInsnNode t) {
            return op + " " + t.desc;
        }
        if (insn instanceof VarInsnNode v) {
            return op + " " + v.var;
        }
        if (insn instanceof LdcInsnNode l) {
            String text = String.valueOf(l.cst);
            return op + " " + (text.length() > 60 ? text.substring(0, 60) + "..." : text);
        }
        if (insn instanceof IntInsnNode n) {
            return op + " " + n.operand;
        }
        if (insn instanceof InvokeDynamicInsnNode d) {
            return op + " " + d.name + d.desc;
        }
        if (insn instanceof JumpInsnNode j) {
            return op + " ->#" + code.at(j.label);
        }
        return op;
    }

    private boolean sameSlot(int a, int b, Map<Integer, Integer> slots, Map<Integer, Integer> slotsBack) {
        Integer forward = slots.putIfAbsent(a, b);
        Integer back = slotsBack.putIfAbsent(b, a);
        return (forward == null || forward == b) && (back == null || back == a);
    }

    /** Null when the two instructions are equivalent, otherwise what differs. */
    private String sameInsn(Code ca, AbstractInsnNode x, Code cb, AbstractInsnNode y,
            Map<Integer, Integer> slots, Map<Integer, Integer> slotsBack) {
        if (x.getOpcode() != y.getOpcode()) {
            if (x instanceof MethodInsnNode mx && y instanceof MethodInsnNode my
                    && mx.name.equals(my.name) && mx.desc.equals(my.desc)
                    && OBJECT_METHODS.contains(mx.name + mx.desc)
                    && isVirtualOrInterface(mx) && isVirtualOrInterface(my)
                    && (mx.owner.equals("java/lang/Object") || my.owner.equals("java/lang/Object"))) {
                // javac 18 and later name the interface as the owner of an Object method call.
                tolerate(OBJECT_METHOD_OWNER);
                return null;
            }
            return "opcode";
        }
        switch (x.getType()) {
            case AbstractInsnNode.INSN:
                return null;
            case AbstractInsnNode.INT_INSN:
                return ((IntInsnNode) x).operand == ((IntInsnNode) y).operand ? null : "operand";
            case AbstractInsnNode.VAR_INSN:
                return sameSlot(((VarInsnNode) x).var, ((VarInsnNode) y).var, slots, slotsBack) ? null : "local variable slot";
            case AbstractInsnNode.TYPE_INSN:
                return sameClass(((TypeInsnNode) x).desc, ((TypeInsnNode) y).desc) ? null : "type";
            case AbstractInsnNode.FIELD_INSN: {
                FieldInsnNode fx = (FieldInsnNode) x;
                FieldInsnNode fy = (FieldInsnNode) y;
                return sameMember('F', fx.owner, fx.name, fx.desc, fy.owner, fy.name, fy.desc) ? null : "field reference";
            }
            case AbstractInsnNode.METHOD_INSN: {
                MethodInsnNode mx = (MethodInsnNode) x;
                MethodInsnNode my = (MethodInsnNode) y;
                if (mx.itf != my.itf) {
                    return "interface flag";
                }
                if (mx.owner.startsWith("[") || my.owner.startsWith("[")) {
                    return sameDesc(mx.owner, my.owner) && mx.name.equals(my.name) && sameDesc(mx.desc, my.desc)
                            ? null : "method reference";
                }
                if (sameMember('M', mx.owner, mx.name, mx.desc, my.owner, my.name, my.desc)) {
                    return null;
                }
                if (mx.name.equals(my.name) && mx.desc.equals(my.desc) && OBJECT_METHODS.contains(mx.name + mx.desc)
                        && x.getOpcode() == Opcodes.INVOKEVIRTUAL
                        && (mx.owner.equals("java/lang/Object") || my.owner.equals("java/lang/Object"))) {
                    tolerate(OBJECT_METHOD_OWNER);
                    return null;
                }
                return "method reference";
            }
            case AbstractInsnNode.INVOKE_DYNAMIC_INSN: {
                InvokeDynamicInsnNode dx = (InvokeDynamicInsnNode) x;
                InvokeDynamicInsnNode dy = (InvokeDynamicInsnNode) y;
                if (!dx.name.equals(dy.name) || !sameDesc(dx.desc, dy.desc)) {
                    return "call site";
                }
                if (!sameConstant(dx.bsm, dy.bsm) || dx.bsmArgs.length != dy.bsmArgs.length) {
                    return "bootstrap method";
                }
                for (int i = 0; i < dx.bsmArgs.length; i++) {
                    if (!sameConstant(dx.bsmArgs[i], dy.bsmArgs[i])) {
                        return "bootstrap argument " + i;
                    }
                }
                return null;
            }
            case AbstractInsnNode.JUMP_INSN:
                return ca.at(((JumpInsnNode) x).label) == cb.at(((JumpInsnNode) y).label) ? null : "jump target";
            case AbstractInsnNode.LDC_INSN:
                return sameConstant(((LdcInsnNode) x).cst, ((LdcInsnNode) y).cst) ? null : "constant";
            case AbstractInsnNode.IINC_INSN: {
                IincInsnNode ix = (IincInsnNode) x;
                IincInsnNode iy = (IincInsnNode) y;
                return ix.incr == iy.incr && sameSlot(ix.var, iy.var, slots, slotsBack) ? null : "increment";
            }
            case AbstractInsnNode.TABLESWITCH_INSN: {
                TableSwitchInsnNode sx = (TableSwitchInsnNode) x;
                TableSwitchInsnNode sy = (TableSwitchInsnNode) y;
                if (sx.min != sy.min || sx.max != sy.max || ca.at(sx.dflt) != cb.at(sy.dflt)
                        || sx.labels.size() != sy.labels.size()) {
                    return "switch";
                }
                for (int i = 0; i < sx.labels.size(); i++) {
                    if (ca.at(sx.labels.get(i)) != cb.at(sy.labels.get(i))) {
                        return "switch target";
                    }
                }
                return null;
            }
            case AbstractInsnNode.LOOKUPSWITCH_INSN: {
                LookupSwitchInsnNode sx = (LookupSwitchInsnNode) x;
                LookupSwitchInsnNode sy = (LookupSwitchInsnNode) y;
                if (!sx.keys.equals(sy.keys) || ca.at(sx.dflt) != cb.at(sy.dflt)) {
                    return "switch";
                }
                for (int i = 0; i < sx.labels.size(); i++) {
                    if (ca.at(sx.labels.get(i)) != cb.at(sy.labels.get(i))) {
                        return "switch target";
                    }
                }
                return null;
            }
            case AbstractInsnNode.MULTIANEWARRAY_INSN: {
                MultiANewArrayInsnNode ax = (MultiANewArrayInsnNode) x;
                MultiANewArrayInsnNode ay = (MultiANewArrayInsnNode) y;
                return ax.dims == ay.dims && sameDesc(ax.desc, ay.desc) ? null : "array type";
            }
            default:
                return "unknown instruction kind";
        }
    }

    private static boolean isVirtualOrInterface(MethodInsnNode m) {
        return m.getOpcode() == Opcodes.INVOKEVIRTUAL || m.getOpcode() == Opcodes.INVOKEINTERFACE;
    }

    private boolean sameConstant(Object a, Object b) {
        if (a instanceof Type ta && b instanceof Type tb) {
            return ta.getSort() == tb.getSort() && sameDesc(ta.getDescriptor(), tb.getDescriptor());
        }
        if (a instanceof Handle ha && b instanceof Handle hb) {
            return ha.getTag() == hb.getTag() && ha.isInterface() == hb.isInterface()
                    && sameMember(ha.getTag() <= Opcodes.H_PUTSTATIC ? 'F' : 'M', ha.getOwner(), ha.getName(),
                            ha.getDesc(), hb.getOwner(), hb.getName(), hb.getDesc());
        }
        if (a instanceof ConstantDynamic da && b instanceof ConstantDynamic db) {
            if (!da.getName().equals(db.getName()) || !sameDesc(da.getDescriptor(), db.getDescriptor())
                    || !sameConstant(da.getBootstrapMethod(), db.getBootstrapMethod())
                    || da.getBootstrapMethodArgumentCount() != db.getBootstrapMethodArgumentCount()) {
                return false;
            }
            for (int i = 0; i < da.getBootstrapMethodArgumentCount(); i++) {
                if (!sameConstant(da.getBootstrapMethodArgument(i), db.getBootstrapMethodArgument(i))) {
                    return false;
                }
            }
            return true;
        }
        return a != null && b != null && a.getClass() == b.getClass() && a.equals(b);
    }
}
