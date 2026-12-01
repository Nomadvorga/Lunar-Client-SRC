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
 * <li>member-order: the same fields and methods declared in a different order;
 * <li>block-layout: the same control-flow graph laid out differently: blocks in another order,
 *     branch conditions inverted to match, a jump to a return instead of the return itself. Every
 *     path executes the same instructions in the same order;
 * <li>boolean-return: {@code if (x) return true; return false;} against {@code return x;} in a
 *     method that returns boolean;
 * <li>temporary-locals: a value stored in a local variable that the next instruction reads back and
 *     nothing else ever reads ({@code T x = f(); return x;} against {@code return f();});
 * <li>repeated-load: a local loaded twice in a row against loaded once and duplicated
 *     ({@code this.n = this.n | 1} against {@code this.n |= 1});
 * <li>receiver-type: a virtual call that names a subtype or supertype of the original owner (the
 *     declared type of a local variable is not in the class file);
 * <li>anonymous-class-flags: javac 8 and older mark anonymous classes final and static, newer ones
 *     do not, and newer ones give their constructors a generic signature; none of it has an effect;
 * <li>class-version: the original targets a Java release no installed javac can still produce, so
 *     the source was compiled for the oldest release available;
 * <li>annotation-retention: the same annotation kept for the runtime on one side and not on the
 *     other. That is decided where the annotation is declared, and a library built against another
 *     version of it has what that version said;
 * <li>concat-conversion: javac 19 and later, and the updates of older ones, turn an operand of a
 *     string concatenation into a string with String.valueOf before they pass it on; earlier ones
 *     pass the operand itself. The result is the same string.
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
    static final String BLOCK_LAYOUT = "block-layout";
    static final String BOOLEAN_RETURN = "boolean-return";
    static final String RECEIVER_TYPE = "receiver-type";
    static final String ANONYMOUS_FLAGS = "anonymous-class-flags";
    static final String CLASS_VERSION = "class-version";
    static final String TEMPORARY_LOCALS = "temporary-locals";
    static final String REPEATED_LOAD = "repeated-load";
    static final String ANNOTATION_RETENTION = "annotation-retention";
    static final String CONCAT_CONVERSION = "concat-conversion";
    static final String LOCAL_TYPE_CLASSES = "local-type-inner-classes";

    /** What the comparison may assume about how the unit was compiled and about classes outside it. */
    static final class Rules {
        /**
         * The original JAR has no Exceptions attribute on any method, so a throws clause on the
         * compiled side is not a difference.
         */
        boolean ignoreThrows;
        /** The source was compiled for a newer release than the original's on purpose. */
        boolean newerVersion;
        /** Whether the first class is a subtype of the second; null when the hierarchy is unknown. */
        java.util.function.BiPredicate<String, String> subtype;
    }

    static final class Result {
        final List<String> diffs = new ArrayList<>();
        final Set<String> tolerated = new TreeSet<>();
        int diffCount;
        /**
         * In the methods whose code differs: how many instructions were paired before the two
         * programs parted. Between two attempts with the same differences, more is closer.
         */
        long pairedBeforeParting;
        /**
         * Compiled-side methods with a difference inside them: {owner, name, descriptor}. Another
         * decompiler's version of just these methods may be all a source needs.
         */
        final Set<List<String>> differingMethods = new java.util.LinkedHashSet<>();
        /** For a compiled-side method the original has under another name (a renamed lambda): that name. */
        final Map<List<String>, String> originalNames = new HashMap<>();

        /** The name the original has for a compiled-side method {owner, name, descriptor}. */
        String originalName(List<String> method) {
            return originalNames.getOrDefault(method, method.get(1));
        }

        /**
         * For a compiled-side method whose code leaves the original's: the number of the compiled
         * instruction, counted without labels and line marks, at which the two could not be paired.
         */
        final Map<List<String>, Integer> partedAt = new HashMap<>();
        /** For the same methods: the number of the original's instruction there, counted the same way. */
        final Map<List<String>, Integer> partedFrom = new HashMap<>();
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
    private final Rules rules;
    /** Anonymous and local classes are paired by where they are used even when both sides have one of that name. */
    private final boolean looseInvented;
    /** Access methods and lambda bodies are paired by where they are used even when both sides have one of that name. */
    private final boolean looseNumbered;
    private boolean discovering;
    private Result result = new Result();
    private String where = "";
    private List<String> currentMethod;

    private ClassDiff(Map<String, ClassNode> original, Map<String, ClassNode> compiled, Rules rules, boolean looseInvented,
            boolean looseNumbered) {
        this.original = original;
        this.compiled = compiled;
        this.rules = rules;
        this.ignoreThrows = rules.ignoreThrows;
        this.looseInvented = looseInvented;
        this.looseNumbered = looseNumbered;
    }

    static ClassNode read(byte[] classBytes) {
        ClassNode node = new ClassNode();
        new ClassReader(classBytes).accept(node, ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
        return node;
    }

    /** Per method of a class, as name and descriptor: the source line of each instruction, counted as {@link Result#partedAt} counts; 0 for unknown. */
    static Map<String, int[]> lines(byte[] classBytes) {
        ClassNode node = new ClassNode();
        new ClassReader(classBytes).accept(node, ClassReader.SKIP_FRAMES);
        Map<String, int[]> lines = new HashMap<>();
        for (MethodNode method : node.methods) {
            int[] of = new int[method.instructions.size()];
            int count = 0;
            int line = 0;
            for (AbstractInsnNode insn : method.instructions) {
                if (insn instanceof org.objectweb.asm.tree.LineNumberNode mark) {
                    line = mark.line;
                } else if (insn.getOpcode() >= 0) {
                    of[count++] = line;
                }
            }
            lines.put(method.name + method.desc, Arrays.copyOf(of, count));
        }
        return lines;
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
        Rules rules = new Rules();
        rules.ignoreThrows = ignoreThrows;
        return compare(original, compiled, rules);
    }

    static Result compare(Map<String, ClassNode> original, Map<String, ClassNode> compiled, Rules rules) {
        Result best = new ClassDiff(original, compiled, rules, false, false).run();
        if (best.matches()) {
            return best;
        }
        // The first run inlines the helper for good, so a later one no longer sees it.
        boolean enumHelper = best.tolerated.contains(ENUM_VALUES_HELPER);
        boolean invented = false;
        boolean numbered = false;
        for (Map.Entry<String, ClassNode> e : original.entrySet()) {
            ClassNode other = compiled.get(e.getKey());
            invented |= other != null && inventedClassName(e.getValue()) && inventedClassName(other);
            for (MethodNode method : e.getValue().methods) {
                numbered |= synthetic(method.access) && numberedName(method.name);
            }
        }
        boolean looseInvented = false;
        if (invented) {
            // The numbers of anonymous classes follow the order of the source, and the obfuscator renumbers
            // them besides: Outer$7 of one side may be Outer$2 of the other.
            Result byUse = new ClassDiff(original, compiled, rules, true, false).run();
            if (byUse.diffCount < best.diffCount) {
                best = byUse;
                looseInvented = true;
            }
        }
        if (numbered && !best.matches()) {
            // javac numbers access methods and lambda bodies in the order it meets them, which follows the
            // order of the nested classes and methods in the source: access$000 may be access$2500.
            Result byUse = new ClassDiff(original, compiled, rules, looseInvented, true).run();
            if (byUse.diffCount < best.diffCount) {
                best = byUse;
            }
        }
        if (enumHelper) {
            best.tolerated.add(ENUM_VALUES_HELPER);
        }
        return best;
    }

    /** A name javac numbers in the order of the source: access$000, lambda$run$3. */
    private static boolean numberedName(String name) {
        if (!name.startsWith("access$") && !name.startsWith("lambda$")) {
            return false;
        }
        int digits = name.lastIndexOf('$') + 1;
        if (digits == name.length()) {
            return false;
        }
        for (int i = digits; i < name.length(); i++) {
            if (!Character.isDigit(name.charAt(i))) {
                return false;
            }
        }
        return true;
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
            if (compiled.containsKey(name)
                    && !(looseInvented && inventedClassName(original.get(name)) && inventedClassName(compiled.get(name)))) {
                registerSameNamedSynthetics(name, name);
            } else {
                looseOriginal.add(name);
            }
        }
        for (String name : compiled.keySet()) {
            if (!original.containsKey(name) || looseOriginal.contains(name)) {
                looseCompiled.add(name);
            }
        }
        // Discovery: learn which invented names correspond, until nothing new turns up.
        discovering = true;
        for (int pass = 0; pass < 8; pass++) {
            int before = classToOriginal.size() + memberToOriginal.size();
            result = new Result();
            compareAll();
            // Pairing by use goes first: a leftover is one that no use has claimed in any pass.
            if (!looseNumbered || classToOriginal.size() + memberToOriginal.size() == before) {
                pairLeftoverSynthetics();
            }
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
            String other = counterpart(name);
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

    /** The compiled class that stands for an original one; null when there is none, or none yet. */
    private String counterpart(String originalName) {
        return looseOriginal.contains(originalName) ? classToCompiled.get(originalName)
                : compiled.containsKey(originalName) ? originalName : null;
    }

    private String toOriginalClass(String compiledName) {
        String paired = classToOriginal.get(compiledName);
        // An unpaired class must not pass for the original class that happens to have its name.
        return paired != null ? paired : looseCompiled.contains(compiledName) ? compiledName + "?" : compiledName;
    }

    /** Rewrites compiled-side class names inside a descriptor, signature or annotation text. */
    private String toOriginalText(String text) {
        if (text == null || classToOriginal.isEmpty()) {
            return text;
        }
        String out = text;
        // In two steps, so that a name put in is not taken for one to replace: $2 may become $7 and $7 become $9.
        List<String> values = new ArrayList<>();
        for (Map.Entry<String, String> e : classToOriginal.entrySet()) {
            if (out.contains(e.getKey())) {
                String mark = "L\0" + values.size() + "\0";
                out = out.replace('L' + e.getKey() + ';', mark + ';').replace('L' + e.getKey() + '<', mark + '<');
                values.add(e.getValue());
            }
        }
        for (int i = 0; i < values.size(); i++) {
            out = out.replace("L\0" + i + "\0", 'L' + values.get(i));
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
        boolean looseA = looseOriginal.contains(a);
        boolean looseB = looseCompiled.contains(b);
        if (!looseA && !looseB) {
            return a.equals(b);
        }
        if (!looseA || !looseB) {
            return false;
        }
        String paired = classToCompiled.get(a);
        if (paired != null) {
            return paired.equals(b);
        }
        if (!classToOriginal.containsKey(b) && inventedClassName(original.get(a)) && inventedClassName(compiled.get(b))) {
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
            if (synthetic(ma.access) && !(looseNumbered && numberedName(ma.name))) {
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
        boolean sameName = nameA.equals(nameB);
        if (sameName && !(looseNumbered && kind == 'M' && numberedName(nameA))) {
            return true;
        }
        ClassNode a = original.get(ownerA);
        String ownerCompiled = counterpart(ownerA);
        ClassNode b = ownerCompiled == null ? null : compiled.get(ownerCompiled);
        if (a == null || b == null || !declaresSynthetic(a, kind, nameA, descA, false)
                || !declaresSynthetic(b, kind, nameB, descA, true)) {
            return sameName;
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
            ClassNode b = compiled.get(counterpart(name));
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
                if (looseNumbered && candidates != null) {
                    // Unused on both sides and of one name: nothing speaks against the pair.
                    String key = e.getKey();
                    for (java.util.Iterator<String> it = e.getValue().iterator(); it.hasNext();) {
                        String member = it.next();
                        if (candidates.remove(member)) {
                            it.remove();
                            pairMembers(key.charAt(0), a.name, member, member, key.substring(1, key.lastIndexOf('#')));
                        }
                    }
                }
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
            if (rules.newerVersion && (a.version & 0xFFFF) < (b.version & 0xFFFF)) {
                tolerate(CLASS_VERSION);
            } else {
                diff("version", "class file version " + (a.version & 0xFFFF) + " vs compiled " + (b.version & 0xFFFF));
            }
        }
        if ((a.access & FLAGS) != (b.access & FLAGS)) {
            if (((a.access ^ b.access) & FLAGS) == Opcodes.ACC_FINAL && anonymous(a) && anonymous(b)) {
                tolerate(ANONYMOUS_FLAGS);
            } else {
                diff("header", "access flags " + hex(a.access & FLAGS) + " vs compiled " + hex(b.access & FLAGS));
            }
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

    private static boolean anonymous(ClassNode node) {
        for (InnerClassNode inner : node.innerClasses) {
            if (inner.name.equals(node.name)) {
                return inner.innerName == null;
            }
        }
        return false;
    }

    private void compareInnerClasses(ClassNode a, ClassNode b) {
        if (innerClasses(a, false, 0).equals(innerClasses(b, true, 0))) {
            return;
        }
        // javac 8 and older set final and static on anonymous classes; the flags have no effect.
        int anonymousOnly = Opcodes.ACC_FINAL | Opcodes.ACC_STATIC;
        if (innerClasses(a, false, anonymousOnly).equals(innerClasses(b, true, anonymousOnly))) {
            tolerate(ANONYMOUS_FLAGS);
            return;
        }
        Set<String> sa = innerClasses(a, false, 0);
        Set<String> sb = innerClasses(b, true, 0);
        {
            Set<String> onlyA = new TreeSet<>(sa);
            onlyA.removeAll(sb);
            Set<String> onlyB = new TreeSet<>(sb);
            onlyB.removeAll(sa);
            if (onlyB.isEmpty() && namedElsewhere(a, sb)) {
                tolerate(LOCAL_TYPE_CLASSES);
                return;
            }
            diff("inner-classes", "InnerClasses entries only in original " + onlyA + ", only in compiled " + onlyB);
        }
    }

    /**
     * Whether every InnerClasses entry the original has beyond the given ones is about a member
     * class of another class that this class is not nested in. javac writes such an entry for a
     * class named only in the generic type of a local variable when it writes the variable tables
     * ({@code -g}); the tables are gone from the original and the entry stayed. The JVM reads from
     * this attribute only the entries for the class itself and for its own members.
     */
    private static boolean namedElsewhere(ClassNode original, Set<String> compiled) {
        for (InnerClassNode inner : original.innerClasses) {
            int access = inner.access;
            if (compiled.contains(inner.name + " outer=" + inner.outerName + " inner=" + inner.innerName + " " + hex(access))) {
                continue;
            }
            if (inner.outerName == null || inner.innerName == null || inner.name.equals(original.name)
                    || inner.outerName.equals(original.name) || original.name.startsWith(inner.name + "$")) {
                return false;
            }
        }
        return true;
    }

    /** @param anonymousMask flag bits to leave out for anonymous classes */
    private Set<String> innerClasses(ClassNode node, boolean compiledSide, int anonymousMask) {
        Set<String> out = new TreeSet<>();
        for (InnerClassNode inner : node.innerClasses) {
            String name = compiledSide ? toOriginalClass(inner.name) : inner.name;
            String outer = inner.outerName == null || !compiledSide ? inner.outerName : toOriginalClass(inner.outerName);
            int access = inner.innerName == null ? inner.access & ~anonymousMask : inner.access;
            out.add(name + " outer=" + outer + " inner=" + inner.innerName + " " + hex(access));
        }
        return out;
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

    private static List<String> withoutRetention(List<String> annotations) {
        List<String> out = new ArrayList<>(annotations.size());
        for (String text : annotations) {
            out.add(text.substring(text.indexOf(' ') + 1));
        }
        Collections.sort(out);
        return out;
    }

    private void compareAnnotations(String what, List<String> a, List<String> b) {
        List<String> mapped = new ArrayList<>(b.size());
        for (String text : b) {
            mapped.add(toOriginalText(text));
        }
        Collections.sort(mapped);
        if (!a.equals(mapped)) {
            if (withoutRetention(a).equals(withoutRetention(mapped))) {
                tolerate(ANNOTATION_RETENTION);
                return;
            }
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
            if (!ma.name.equals(mb.name)) {
                result.originalNames.put(currentMethod, ma.name);
            }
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
            if (ma.signature == null && ma.name.equals("<init>") && anonymous(a) && anonymous(b)) {
                tolerate(ANONYMOUS_FLAGS);
            } else {
                diff("signature", "method signature " + ma.signature + " vs compiled " + mb.signature);
            }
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

    /** Where the last control-flow comparison gave up, for the report. */
    private String flowProblem;

    private void compareCode(MethodNode ma, MethodNode compiled) {
        MethodNode mb = withoutEagerConcat(ma, compiled);
        if (mb != compiled) {
            tolerate(CONCAT_CONVERSION);
        }
        Code ca = new Code(ma);
        Code cb = new Code(mb);
        String[] problem = linearProblem(ma, mb, ca, cb);
        if (problem != null) {
            flowProblem = null;
            if (!flowEquivalent(ma, mb, ca, cb)) {
                diff(problem[0], problem[1] + (flowProblem == null ? "" : "; " + flowProblem));
            }
        }
    }

    private static List<InvokeDynamicInsnNode> concatenations(MethodNode method) {
        List<InvokeDynamicInsnNode> out = new ArrayList<>();
        for (AbstractInsnNode insn : method.instructions) {
            if (insn instanceof InvokeDynamicInsnNode indy && indy.bsm.getOwner().equals("java/lang/invoke/StringConcatFactory")) {
                out.add(indy);
            }
        }
        return out;
    }

    /**
     * Where the original hands an object to a string concatenation and the compiled method hands
     * over {@code String.valueOf(object)}: a copy of the compiled method without that call. The
     * compiled method itself when the two do not differ in this way.
     */
    private static MethodNode withoutEagerConcat(MethodNode original, MethodNode compiled) {
        List<InvokeDynamicInsnNode> wanted = concatenations(original);
        List<InvokeDynamicInsnNode> found = concatenations(compiled);
        if (wanted.isEmpty() || wanted.size() != found.size()) {
            return compiled;
        }
        boolean differs = false;
        for (int i = 0; i < wanted.size(); i++) {
            differs |= !wanted.get(i).desc.equals(found.get(i).desc);
        }
        if (!differs) {
            return compiled;
        }
        MethodNode copy = new MethodNode(Opcodes.ASM9, compiled.access, compiled.name, compiled.desc, compiled.signature,
                compiled.exceptions.toArray(new String[0]));
        compiled.accept(copy);
        List<InvokeDynamicInsnNode> copies = concatenations(copy);
        try {
            org.objectweb.asm.tree.analysis.Frame<org.objectweb.asm.tree.analysis.SourceValue>[] frames =
                    new org.objectweb.asm.tree.analysis.Analyzer<>(new org.objectweb.asm.tree.analysis.SourceInterpreter())
                            .analyze("java/lang/Object", copy);
            List<AbstractInsnNode> conversions = new ArrayList<>();
            for (int i = 0; i < copies.size(); i++) {
                InvokeDynamicInsnNode indy = copies.get(i);
                Type[] have = Type.getArgumentTypes(indy.desc);
                Type[] want = Type.getArgumentTypes(wanted.get(i).desc);
                if (have.length != want.length) {
                    return compiled;
                }
                org.objectweb.asm.tree.analysis.Frame<org.objectweb.asm.tree.analysis.SourceValue> frame =
                        frames[copy.instructions.indexOf(indy)];
                for (int arg = 0; arg < have.length; arg++) {
                    if (have[arg].equals(want[arg])) {
                        continue;
                    }
                    if (frame == null || !have[arg].getDescriptor().equals("Ljava/lang/String;") || want[arg].getSort() < Type.ARRAY) {
                        return compiled;
                    }
                    Set<AbstractInsnNode> sources = frame.getStack(frame.getStackSize() - have.length + arg).insns;
                    if (sources.size() != 1 || !(sources.iterator().next() instanceof MethodInsnNode call)
                            || call.getOpcode() != Opcodes.INVOKESTATIC || !call.owner.equals("java/lang/String")
                            || !call.name.equals("valueOf") || !call.desc.equals("(Ljava/lang/Object;)Ljava/lang/String;")) {
                        return compiled;
                    }
                    conversions.add(call);
                }
                indy.desc = wanted.get(i).desc;
            }
            for (AbstractInsnNode conversion : conversions) {
                copy.instructions.remove(conversion);
            }
            return copy;
        } catch (org.objectweb.asm.tree.analysis.AnalyzerException | RuntimeException e) {
            return compiled;
        }
    }

    /** Compares instruction by instruction in file order. Null when equal, otherwise {category, message}. */
    private String[] linearProblem(MethodNode ma, MethodNode mb, Code ca, Code cb) {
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
            Set<String> savedTolerated = new TreeSet<>(result.tolerated);
            discovering = true;
            while (first < limit && sameInsn(ca, ca.insns.get(first), cb, cb.insns.get(first), slots, slotsBack) == null) {
                first++;
            }
            discovering = was;
            restore(memberToCompiled, savedM1);
            restore(memberToOriginal, savedM2);
            restore(classToCompiled, savedC1);
            restore(classToOriginal, savedC2);
            result.tolerated.retainAll(savedTolerated);
            return new String[] {"code-length", ca.insns.size() + " instructions vs compiled " + cb.insns.size()
                    + ", first difference at #" + first + ": " + describe(ca, first) + " | " + describe(cb, first)};
        }
        Map<Integer, Integer> slots = new HashMap<>();
        Map<Integer, Integer> slotsBack = new HashMap<>();
        for (int i = 0; i < ca.insns.size(); i++) {
            String problem = sameInsn(ca, ca.insns.get(i), cb, cb.insns.get(i), slots, slotsBack);
            if (problem != null) {
                return new String[] {"code", "instruction #" + i + " " + problem + ": " + describe(ca, i) + " | " + describe(cb, i)};
            }
        }
        if (ma.tryCatchBlocks.size() != mb.tryCatchBlocks.size()) {
            return new String[] {"try-catch", ma.tryCatchBlocks.size() + " exception table entries vs compiled "
                    + mb.tryCatchBlocks.size()};
        }
        for (int i = 0; i < ma.tryCatchBlocks.size(); i++) {
            TryCatchBlockNode ta = ma.tryCatchBlocks.get(i);
            TryCatchBlockNode tb = mb.tryCatchBlocks.get(i);
            if (ca.at(ta.start) != cb.at(tb.start) || ca.at(ta.end) != cb.at(tb.end)
                    || ca.at(ta.handler) != cb.at(tb.handler) || !sameClass(ta.type, tb.type)) {
                return new String[] {"try-catch", "exception table entry #" + i + " differs"};
            }
        }
        for (Map.Entry<Integer, Integer> e : slots.entrySet()) {
            if (!e.getKey().equals(e.getValue())) {
                tolerate(LOCAL_SLOTS);
                break;
            }
        }
        return null;
    }

    // ------------------------------------------------------------ control-flow comparison

    /** One method's code as a graph: successors, exception handlers and variable webs per instruction. */
    private static final class Flow {
        final Code code;
        final int size;
        final List<TryCatchBlockNode> blocks;
        /** Per exception table entry: the instruction its handler starts at. */
        final int[] handlerAt;
        /** Per instruction: the exception table entries that cover it, in table order. */
        final int[][] handlers;
        /**
         * Per instruction that reads or writes a local variable: its web. A web is one variable in the
         * sense of the source: the stores and the loads that can see each other's value, whatever slot
         * number the compiler gave them.
         */
        final int[] web;
        /** Per slot the method is entered with a value in: the web of that value, or -1. */
        int[] entryWeb = new int[0];
        int webs;
        /** Per instruction: control can arrive here other than from the instruction before. */
        final boolean[] target;
        /**
         * Per instruction: for a store whose value is read back by the instruction control reaches
         * next and by nothing else, the instruction after that load; otherwise -1. Such a store is a
         * temporary the source may or may not spell out, and together the two do nothing.
         */
        int[] afterTemporary = new int[0];
        int temporaries;
        boolean ok = true;

        Flow(MethodNode method, Code code) {
            this.code = code;
            this.size = code.insns.size();
            this.blocks = method.tryCatchBlocks;
            this.handlerAt = new int[blocks.size()];
            this.handlers = new int[size][];
            this.web = new int[size];
            Arrays.fill(web, -1);
            this.target = new boolean[size + 1];
            for (AbstractInsnNode insn : code.insns) {
                if (insn instanceof JumpInsnNode jump) {
                    target[code.at(jump.label)] = true;
                } else if (insn instanceof TableSwitchInsnNode table) {
                    target[code.at(table.dflt)] = true;
                    table.labels.forEach(label -> target[code.at(label)] = true);
                } else if (insn instanceof LookupSwitchInsnNode lookup) {
                    target[code.at(lookup.dflt)] = true;
                    lookup.labels.forEach(label -> target[code.at(label)] = true);
                }
            }
            int[] counts = new int[size];
            for (int k = 0; k < blocks.size(); k++) {
                handlerAt[k] = code.at(blocks.get(k).handler);
                target[handlerAt[k]] = true;
                for (int i = code.at(blocks.get(k).start), end = Math.min(size, code.at(blocks.get(k).end)); i < end; i++) {
                    counts[i]++;
                }
            }
            for (int i = 0; i < size; i++) {
                handlers[i] = new int[counts[i]];
                counts[i] = 0;
            }
            for (int k = 0; k < blocks.size(); k++) {
                for (int i = code.at(blocks.get(k).start), end = Math.min(size, code.at(blocks.get(k).end)); i < end; i++) {
                    handlers[i][counts[i]++] = k;
                }
            }
            buildWebs(method);
        }

        /**
         * The instruction control reaches from {@code index} after following unconditional jumps and
         * stepping over temporaries; -2 for an empty endless loop.
         */
        int skip(int index) {
            int steps = 0;
            while (index < size) {
                if (code.insns.get(index).getOpcode() == Opcodes.GOTO) {
                    index = code.at(((JumpInsnNode) code.insns.get(index)).label);
                } else if (afterTemporary[index] >= 0) {
                    index = afterTemporary[index];
                } else {
                    break;
                }
                if (++steps > size) {
                    return -2;
                }
            }
            return index;
        }

        private static boolean isStore(int opcode) {
            return opcode >= Opcodes.ISTORE && opcode <= Opcodes.ASTORE;
        }

        private static boolean isLoad(int opcode) {
            return opcode >= Opcodes.ILOAD && opcode <= Opcodes.ALOAD;
        }

        private List<Integer> successors(int i) {
            AbstractInsnNode insn = code.insns.get(i);
            int opcode = insn.getOpcode();
            List<Integer> out = new ArrayList<>(2);
            if (insn instanceof JumpInsnNode jump) {
                out.add(code.at(jump.label));
                if (opcode != Opcodes.GOTO) {
                    out.add(i + 1);
                }
            } else if (insn instanceof TableSwitchInsnNode table) {
                out.add(code.at(table.dflt));
                table.labels.forEach(label -> out.add(code.at(label)));
            } else if (insn instanceof LookupSwitchInsnNode lookup) {
                out.add(code.at(lookup.dflt));
                lookup.labels.forEach(label -> out.add(code.at(label)));
            } else if (!(opcode >= Opcodes.IRETURN && opcode <= Opcodes.RETURN) && opcode != Opcodes.ATHROW) {
                out.add(i + 1);
            }
            return out;
        }

        /** Reaching definitions, then every load joined with the stores whose value it can see. */
        private void buildWebs(MethodNode method) {
            List<int[]> defs = new ArrayList<>();
            int slot = 0;
            if ((method.access & Opcodes.ACC_STATIC) == 0) {
                defs.add(new int[] {slot++, 1});
            }
            for (Type argument : Type.getArgumentTypes(method.desc)) {
                defs.add(new int[] {slot, argument.getSize()});
                slot += argument.getSize();
            }
            int entryDefs = defs.size();
            int entrySlots = slot;
            int maxSlot = slot;
            int[] defAt = new int[size];
            Arrays.fill(defAt, -1);
            for (int i = 0; i < size; i++) {
                AbstractInsnNode insn = code.insns.get(i);
                int opcode = insn.getOpcode();
                if (opcode == Opcodes.JSR || opcode == Opcodes.RET) {
                    ok = false;
                    return;
                }
                if (insn instanceof VarInsnNode var) {
                    int width = opcode == Opcodes.LSTORE || opcode == Opcodes.DSTORE || opcode == Opcodes.LLOAD
                            || opcode == Opcodes.DLOAD ? 2 : 1;
                    maxSlot = Math.max(maxSlot, var.var + width);
                    if (isStore(opcode)) {
                        defAt[i] = defs.size();
                        defs.add(new int[] {var.var, width});
                    }
                } else if (insn instanceof IincInsnNode inc) {
                    maxSlot = Math.max(maxSlot, inc.var + 1);
                    defAt[i] = defs.size();
                    defs.add(new int[] {inc.var, 1});
                }
            }
            int count = defs.size();
            if (size == 0 || (long) size * count > 60_000_000L) {
                ok = false;
                return;
            }
            // Per slot: the definitions that start in it, and the ones that occupy it at all.
            java.util.BitSet[] starting = new java.util.BitSet[maxSlot + 1];
            java.util.BitSet[] occupying = new java.util.BitSet[maxSlot + 1];
            for (int s = 0; s <= maxSlot; s++) {
                starting[s] = new java.util.BitSet(count);
                occupying[s] = new java.util.BitSet(count);
            }
            for (int d = 0; d < count; d++) {
                starting[defs.get(d)[0]].set(d);
                for (int w = 0; w < defs.get(d)[1]; w++) {
                    occupying[defs.get(d)[0] + w].set(d);
                }
            }
            java.util.BitSet[] in = new java.util.BitSet[size];
            in[0] = new java.util.BitSet(count);
            in[0].set(0, entryDefs);
            boolean changed = true;
            while (changed) {
                changed = false;
                for (int i = 0; i < size; i++) {
                    if (in[i] == null) {
                        continue;
                    }
                    for (int k : handlers[i]) {
                        changed |= merge(in, handlerAt[k], in[i]);
                    }
                    java.util.BitSet out = in[i];
                    if (defAt[i] >= 0) {
                        out = (java.util.BitSet) in[i].clone();
                        int[] def = defs.get(defAt[i]);
                        for (int w = 0; w < def[1]; w++) {
                            out.andNot(occupying[def[0] + w]);
                        }
                        out.set(defAt[i]);
                    }
                    for (int next : successors(i)) {
                        if (next >= size) {
                            ok = false;
                            return;
                        }
                        changed |= merge(in, next, out);
                    }
                }
            }
            int[] parent = new int[count];
            for (int d = 0; d < count; d++) {
                parent[d] = d;
            }
            int[] firstSeen = new int[size];
            Arrays.fill(firstSeen, -1);
            for (int i = 0; i < size; i++) {
                if (in[i] == null) {
                    continue;
                }
                AbstractInsnNode insn = code.insns.get(i);
                int used = insn instanceof IincInsnNode inc ? inc.var
                        : insn instanceof VarInsnNode var && isLoad(insn.getOpcode()) ? var.var : -1;
                if (used < 0) {
                    continue;
                }
                java.util.BitSet seen = (java.util.BitSet) in[i].clone();
                seen.and(starting[used]);
                int first = seen.nextSetBit(0);
                if (first < 0) {
                    ok = false;
                    return;
                }
                for (int d = seen.nextSetBit(first + 1); d >= 0; d = seen.nextSetBit(d + 1)) {
                    union(parent, first, d);
                }
                if (defAt[i] >= 0) {
                    union(parent, first, defAt[i]);
                }
                firstSeen[i] = first;
            }
            for (int i = 0; i < size; i++) {
                int def = defAt[i] >= 0 ? defAt[i] : firstSeen[i];
                if (def >= 0) {
                    web[i] = find(parent, def);
                }
            }
            entryWeb = new int[entrySlots];
            Arrays.fill(entryWeb, -1);
            int[] stores = new int[count];
            int[] loads = new int[count];
            for (int d = 0; d < entryDefs; d++) {
                entryWeb[defs.get(d)[0]] = find(parent, d);
                stores[entryWeb[defs.get(d)[0]]]++;
            }
            for (int i = 0; i < size; i++) {
                if (web[i] >= 0) {
                    int opcode = code.insns.get(i).getOpcode();
                    if (isLoad(opcode) || opcode == Opcodes.IINC) {
                        loads[web[i]]++;
                    }
                    if (isStore(opcode) || opcode == Opcodes.IINC) {
                        stores[web[i]]++;
                    }
                }
            }
            // How many jumps, switch branches and handlers lead to each instruction.
            int[] arrivals = new int[size + 1];
            for (int i = 0; i < size; i++) {
                AbstractInsnNode insn = code.insns.get(i);
                if (insn instanceof JumpInsnNode jump) {
                    arrivals[code.at(jump.label)]++;
                } else if (insn instanceof TableSwitchInsnNode || insn instanceof LookupSwitchInsnNode) {
                    for (int next : successors(i)) {
                        arrivals[next]++;
                    }
                }
            }
            for (int at : handlerAt) {
                arrivals[at]++;
            }
            afterTemporary = new int[size];
            Arrays.fill(afterTemporary, -1);
            for (int i = 0; i + 1 < size; i++) {
                int opcode = code.insns.get(i).getOpcode();
                if (!isStore(opcode) || web[i] < 0 || stores[web[i]] != 1 || loads[web[i]] != 1) {
                    continue;
                }
                // The load may sit behind a jump, as long as nothing else can get to it.
                int load = i + 1;
                boolean only = !target[load];
                for (int hops = 0; only && hops < 4 && load < size && code.insns.get(load).getOpcode() == Opcodes.GOTO; hops++) {
                    load = code.at(((JumpInsnNode) code.insns.get(load)).label);
                    only = load > 0 && load < size && arrivals[load] == 1 && !fallsThrough(code.insns.get(load - 1));
                }
                if (only && load < size && web[load] == web[i]
                        && code.insns.get(load).getOpcode() == opcode - Opcodes.ISTORE + Opcodes.ILOAD) {
                    afterTemporary[i] = load + 1;
                    temporaries++;
                }
            }
            webs = count;
        }

        /** Whether control can go from this instruction to the one written after it. */
        private static boolean fallsThrough(AbstractInsnNode insn) {
            int opcode = insn.getOpcode();
            return !(opcode == Opcodes.GOTO || opcode >= Opcodes.IRETURN && opcode <= Opcodes.RETURN || opcode == Opcodes.ATHROW
                    || insn instanceof TableSwitchInsnNode || insn instanceof LookupSwitchInsnNode);
        }

        private static boolean merge(java.util.BitSet[] in, int target, java.util.BitSet value) {
            if (in[target] == null) {
                in[target] = (java.util.BitSet) value.clone();
                return true;
            }
            int before = in[target].cardinality();
            in[target].or(value);
            return in[target].cardinality() != before;
        }

        private static int find(int[] parent, int x) {
            while (parent[x] != x) {
                parent[x] = parent[parent[x]];
                x = parent[x];
            }
            return x;
        }

        private static void union(int[] parent, int a, int b) {
            parent[find(parent, a)] = find(parent, b);
        }
    }

    /**
     * Whether two method bodies are the same program laid out differently. Both graphs are walked in
     * step from the entry: paired instructions must be equal, their successors and exception
     * handlers are paired in turn, and a conditional jump may be paired with its inverse when the
     * two outcomes are swapped. Unconditional jumps only say where control goes next and are
     * followed, not compared. Local variables are paired by web, one-to-one.
     */
    private boolean flowEquivalent(MethodNode ma, MethodNode mb, Code ca, Code cb) {
        if (ca.insns.isEmpty() || cb.insns.isEmpty()) {
            return false;
        }
        Flow fa = new Flow(ma, ca);
        Flow fb = new Flow(mb, cb);
        if (!fa.ok || !fb.ok || fa.entryWeb.length != fb.entryWeb.length) {
            return false;
        }
        Map<String, String> savedM1 = new HashMap<>(memberToCompiled);
        Map<String, String> savedM2 = new HashMap<>(memberToOriginal);
        Map<String, String> savedC1 = new HashMap<>(classToCompiled);
        Map<String, String> savedC2 = new HashMap<>(classToOriginal);
        Set<String> savedTolerated = new TreeSet<>(result.tolerated);
        FlowWalk walk = new FlowWalk(fa, fb, Type.getReturnType(ma.desc) == Type.BOOLEAN_TYPE);
        if (!walk.run()) {
            result.pairedBeforeParting += walk.seen.size();
            if (currentMethod != null && walk.partedAt >= 0) {
                result.partedAt.put(currentMethod, (int) walk.partedAt);
                result.partedFrom.put(currentMethod, (int) (walk.partedAt >>> 32));
            }
            flowProblem = walk.partedAt < 0 ? null : "as a graph the two part at #" + (int) (walk.partedAt >>> 32) + " | #"
                    + (int) walk.partedAt + ": " + describe(ca, (int) (walk.partedAt >>> 32)) + " | " + describe(cb, (int) walk.partedAt);
            restore(memberToCompiled, savedM1);
            restore(memberToOriginal, savedM2);
            restore(classToCompiled, savedC1);
            restore(classToOriginal, savedC2);
            result.tolerated.retainAll(savedTolerated);
            return false;
        }
        boolean temporaries = fa.temporaries != fb.temporaries
                || !walk.layout && !walk.slots && !walk.booleanReturn && !walk.repeatedLoad && fa.temporaries > 0;
        if (walk.slots) {
            tolerate(LOCAL_SLOTS);
        }
        if (walk.booleanReturn) {
            tolerate(BOOLEAN_RETURN);
        }
        if (temporaries) {
            tolerate(TEMPORARY_LOCALS);
        }
        if (walk.repeatedLoad) {
            tolerate(REPEATED_LOAD);
        }
        if (walk.layout && !temporaries || !walk.slots && !walk.booleanReturn && !temporaries && !walk.repeatedLoad) {
            tolerate(BLOCK_LAYOUT);
        }
        return true;
    }

    private final class FlowWalk {
        final Flow fa;
        final Flow fb;
        final boolean returnsBoolean;
        final Set<Long> seen = new HashSet<>();
        final java.util.ArrayDeque<Long> todo = new java.util.ArrayDeque<>();
        final int[] webToCompiled;
        final int[] webToOriginal;
        boolean layout;
        boolean slots;
        boolean booleanReturn;
        boolean repeatedLoad;
        /** The pair of instructions that could not be matched, or -1. */
        long partedAt = -1;

        FlowWalk(Flow fa, Flow fb, boolean returnsBoolean) {
            this.fa = fa;
            this.fb = fb;
            this.returnsBoolean = returnsBoolean;
            this.webToCompiled = new int[fa.webs];
            this.webToOriginal = new int[fb.webs];
            Arrays.fill(webToCompiled, -1);
            Arrays.fill(webToOriginal, -1);
        }

        boolean run() {
            for (int slot = 0; slot < fa.entryWeb.length; slot++) {
                if ((fa.entryWeb[slot] < 0) != (fb.entryWeb[slot] < 0)
                        || fa.entryWeb[slot] >= 0 && !pairWeb(fa.entryWeb[slot], fb.entryWeb[slot])) {
                    return false;
                }
            }
            if (!push(0, 0)) {
                return false;
            }
            long limit = 8L * (fa.size + fb.size) + 64;
            while (!todo.isEmpty()) {
                long pair = todo.pop();
                if (seen.size() > limit || !step((int) (pair >>> 32), (int) pair)) {
                    partedAt = pair;
                    return false;
                }
            }
            return true;
        }

        private boolean pairWeb(int a, int b) {
            if (a < 0 || b < 0) {
                return false;
            }
            if (webToCompiled[a] < 0 && webToOriginal[b] < 0) {
                webToCompiled[a] = b;
                webToOriginal[b] = a;
                return true;
            }
            return webToCompiled[a] == b && webToOriginal[b] == a;
        }

        private boolean push(int i, int j) {
            i = fa.skip(i);
            j = fb.skip(j);
            if (i < 0 || j < 0) {
                return i == j;
            }
            if (i >= fa.size || j >= fb.size) {
                return false;
            }
            if (i != j) {
                layout = true;
            }
            if (seen.add(((long) i << 32) | j)) {
                todo.push(((long) i << 32) | j);
            }
            return true;
        }

        private boolean step(int i, int j) {
            AbstractInsnNode x = fa.code.insns.get(i);
            AbstractInsnNode y = fb.code.insns.get(j);
            int[] ha = fa.handlers[i];
            int[] hb = fb.handlers[j];
            if (ha.length != hb.length) {
                return false;
            }
            for (int k = 0; k < ha.length; k++) {
                if (!sameClass(fa.blocks.get(ha[k]).type, fb.blocks.get(hb[k]).type)
                        || !push(fa.handlerAt[ha[k]], fb.handlerAt[hb[k]])) {
                    return false;
                }
            }
            int ox = x.getOpcode();
            int oy = y.getOpcode();
            if (x instanceof JumpInsnNode jx) {
                if (y instanceof JumpInsnNode jy) {
                    int tx = fa.code.at(jx.label);
                    int ty = fb.code.at(jy.label);
                    if (ox == oy) {
                        return push(tx, ty) && push(i + 1, j + 1);
                    }
                    if (inverse(ox) == oy) {
                        layout = true;
                        return push(tx, j + 1) && push(i + 1, ty);
                    }
                    return false;
                }
                if (oy == Opcodes.IRETURN && booleanChoice(fa, i, jx)) {
                    booleanReturn = true;
                    return true;
                }
                return false;
            }
            if (y instanceof JumpInsnNode jy) {
                if (ox == Opcodes.IRETURN && booleanChoice(fb, j, jy)) {
                    booleanReturn = true;
                    return true;
                }
                return false;
            }
            if (ox != oy && (oy == Opcodes.DUP && repeatsLoad(fa, i) && afterLoad(fb, j)
                    || ox == Opcodes.DUP && repeatsLoad(fb, j) && afterLoad(fa, i)) && seen.contains(((long) (i - 1) << 32) | (j - 1))) {
                // Loading a local a second time and duplicating the value just loaded are the same.
                repeatedLoad = true;
                return push(i + 1, j + 1);
            }
            if (sameInsn(fa.code, x, fb.code, y, null, null) != null) {
                return false;
            }
            if (x instanceof VarInsnNode vx) {
                if (!pairWeb(fa.web[i], fb.web[j])) {
                    return false;
                }
                slots |= vx.var != ((VarInsnNode) y).var;
            } else if (x instanceof IincInsnNode ix) {
                if (!pairWeb(fa.web[i], fb.web[j])) {
                    return false;
                }
                slots |= ix.var != ((IincInsnNode) y).var;
            } else if (x instanceof TableSwitchInsnNode sx) {
                TableSwitchInsnNode sy = (TableSwitchInsnNode) y;
                for (int k = 0; k < sx.labels.size(); k++) {
                    if (!push(fa.code.at(sx.labels.get(k)), fb.code.at(sy.labels.get(k)))) {
                        return false;
                    }
                }
                return push(fa.code.at(sx.dflt), fb.code.at(sy.dflt));
            } else if (x instanceof LookupSwitchInsnNode sx) {
                LookupSwitchInsnNode sy = (LookupSwitchInsnNode) y;
                for (int k = 0; k < sx.labels.size(); k++) {
                    if (!push(fa.code.at(sx.labels.get(k)), fb.code.at(sy.labels.get(k)))) {
                        return false;
                    }
                }
                return push(fa.code.at(sx.dflt), fb.code.at(sy.dflt));
            }
            if (ox >= Opcodes.IRETURN && ox <= Opcodes.RETURN || ox == Opcodes.ATHROW) {
                return true;
            }
            return push(i + 1, j + 1);
        }

        private static boolean oneSlotLoad(int opcode) {
            return opcode == Opcodes.ILOAD || opcode == Opcodes.FLOAD || opcode == Opcodes.ALOAD;
        }

        /** A load of the local the instruction just before it loaded, reachable only from that instruction. */
        private boolean repeatsLoad(Flow flow, int index) {
            return index > 0 && !flow.target[index] && oneSlotLoad(flow.code.insns.get(index).getOpcode())
                    && flow.code.insns.get(index - 1).getOpcode() == flow.code.insns.get(index).getOpcode()
                    && ((VarInsnNode) flow.code.insns.get(index - 1)).var == ((VarInsnNode) flow.code.insns.get(index)).var;
        }

        private boolean afterLoad(Flow flow, int index) {
            return index > 0 && !flow.target[index] && oneSlotLoad(flow.code.insns.get(index - 1).getOpcode());
        }

        /** {@code if (x) return true; return false;}, or the reverse with IFEQ: the test of a value the method could return as it is. */
        private boolean booleanChoice(Flow flow, int index, JumpInsnNode jump) {
            int opcode = jump.getOpcode();
            if (!returnsBoolean || opcode != Opcodes.IFNE && opcode != Opcodes.IFEQ) {
                return false;
            }
            int taken = constantReturn(flow, flow.code.at(jump.label));
            int notTaken = constantReturn(flow, index + 1);
            return opcode == Opcodes.IFNE ? taken == 1 && notTaken == 0 : taken == 0 && notTaken == 1;
        }

        /** 0 or 1 when the code at {@code index} is "return false" or "return true", otherwise -1. */
        private int constantReturn(Flow flow, int index) {
            index = flow.skip(index);
            if (index < 0 || index >= flow.size) {
                return -1;
            }
            int opcode = flow.code.insns.get(index).getOpcode();
            if (opcode != Opcodes.ICONST_0 && opcode != Opcodes.ICONST_1) {
                return -1;
            }
            int next = flow.skip(index + 1);
            if (next < 0 || next >= flow.size || flow.code.insns.get(next).getOpcode() != Opcodes.IRETURN) {
                return -1;
            }
            return opcode - Opcodes.ICONST_0;
        }
    }

    /** The conditional jump that branches exactly when {@code opcode} does not. */
    private static int inverse(int opcode) {
        if (opcode >= Opcodes.IFEQ && opcode <= Opcodes.IF_ACMPNE) {
            return ((opcode - Opcodes.IFEQ) ^ 1) + Opcodes.IFEQ;
        }
        if (opcode == Opcodes.IFNULL || opcode == Opcodes.IFNONNULL) {
            return opcode == Opcodes.IFNULL ? Opcodes.IFNONNULL : Opcodes.IFNULL;
        }
        return -1;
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
            if (x instanceof MethodInsnNode mx && y instanceof MethodInsnNode my && sameReceiverFamily(mx, my)) {
                tolerate(RECEIVER_TYPE);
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
                return slots == null || sameSlot(((VarInsnNode) x).var, ((VarInsnNode) y).var, slots, slotsBack)
                        ? null : "local variable slot";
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
                    if (sameReceiverFamily(mx, my)) {
                        tolerate(RECEIVER_TYPE);
                        return null;
                    }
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
                if (sameReceiverFamily(mx, my)) {
                    tolerate(RECEIVER_TYPE);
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
                return slots == null || ca.at(((JumpInsnNode) x).label) == cb.at(((JumpInsnNode) y).label) ? null : "jump target";
            case AbstractInsnNode.LDC_INSN:
                return sameConstant(((LdcInsnNode) x).cst, ((LdcInsnNode) y).cst) ? null : "constant";
            case AbstractInsnNode.IINC_INSN: {
                IincInsnNode ix = (IincInsnNode) x;
                IincInsnNode iy = (IincInsnNode) y;
                return ix.incr == iy.incr && (slots == null || sameSlot(ix.var, iy.var, slots, slotsBack)) ? null : "increment";
            }
            case AbstractInsnNode.TABLESWITCH_INSN: {
                TableSwitchInsnNode sx = (TableSwitchInsnNode) x;
                TableSwitchInsnNode sy = (TableSwitchInsnNode) y;
                if (sx.min != sy.min || sx.max != sy.max || sx.labels.size() != sy.labels.size()) {
                    return "switch";
                }
                if (slots == null) {
                    return null;
                }
                if (ca.at(sx.dflt) != cb.at(sy.dflt)) {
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
                if (!sx.keys.equals(sy.keys)) {
                    return "switch";
                }
                if (slots == null) {
                    return null;
                }
                if (ca.at(sx.dflt) != cb.at(sy.dflt)) {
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

    /**
     * The same virtual method named through two classes of one hierarchy. Which class the call names
     * follows from the declared type of the receiver, and for a local variable that is not recorded.
     */
    private boolean sameReceiverFamily(MethodInsnNode mx, MethodInsnNode my) {
        if (rules.subtype == null || !isVirtualOrInterface(mx) || !isVirtualOrInterface(my)
                || !mx.name.equals(my.name) || !sameDesc(mx.desc, my.desc)
                || mx.owner.startsWith("[") || my.owner.startsWith("[")) {
            return false;
        }
        String ownerB = toOriginalClass(my.owner);
        return !mx.owner.equals(ownerB) && (rules.subtype.test(mx.owner, ownerB) || rules.subtype.test(ownerB, mx.owner));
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
