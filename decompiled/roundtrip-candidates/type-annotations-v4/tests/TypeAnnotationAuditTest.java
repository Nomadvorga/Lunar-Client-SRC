import java.io.*;
import java.nio.file.*;
import java.util.*;

/** No test framework, no target class loading, no dependency other than JDK 17. */
public final class TypeAnnotationAuditTest {
    interface Write { void run(DataOutputStream d) throws IOException; }
    interface Check { void run() throws Exception; }
    static byte[] bytes(Write w) {
        try { ByteArrayOutputStream b = new ByteArrayOutputStream(); w.run(new DataOutputStream(b)); return b.toByteArray(); }
        catch (IOException e) { throw new AssertionError(e); }
    }
    static byte[] cat(byte[]... values) { return bytes(d -> { for (byte[] v : values) d.write(v); }); }
    static byte[] u1(int... v) { return bytes(d -> { for (int i : v) d.writeByte(i); }); }
    static byte[] u2(int... v) { return bytes(d -> { for (int i : v) d.writeShort(i); }); }
    static byte[] u4(int... v) { return bytes(d -> { for (int i : v) d.writeInt(i); }); }
    static void ok(boolean b, String s) { if (!b) throw new AssertionError(s); }
    static final List<Object> tests = new ArrayList<>();
    static int failures, skipped;
    static boolean fixtureOnly;
    static void test(String name, Check check) {
        if (fixtureOnly && !name.startsWith("javac17 fixture:")) { skipped++; return; }
        try { check.run(); tests.add(TypeAnnotationAudit.map("name", name, "passed", true)); }
        catch (Throwable t) { failures++; tests.add(TypeAnnotationAudit.map("name", name, "passed", false, "error", t.toString())); }
    }
    record A(int name, byte[] value) {}
    record M(int access, int name, int desc, List<A> attrs) {}
    static final class B {
        final List<byte[]> cp = new ArrayList<>();
        final Map<String, Integer> strings = new HashMap<>();
        final List<A> classAttrs = new ArrayList<>();
        final List<M> fields = new ArrayList<>(), methods = new ArrayList<>();
        int major = 61, minor, access = 0x21, owner, parent, iface;
        B() { this(0); }
        B(int noise) {
            cp.add(null); for (int i = 0; i < noise; i++) utf("noise" + i);
            owner = cls("Fixture"); parent = cls("java/lang/Object"); iface = cls("java/lang/Runnable");
        }
        int add(byte[] b, boolean wide) { int i = cp.size(); cp.add(b); if (wide) cp.add(null); return i; }
        int utf(String s) { return strings.computeIfAbsent(s, k -> add(bytes(d -> { d.writeByte(1); d.writeUTF(k); }), false)); }
        int cls(String n) { int u = utf(n); return add(cat(u1(7), u2(u)), false); }
        int num(int tag, long bits) { return add(cat(u1(tag), tag == 5 || tag == 6 ? bytes(d -> d.writeLong(bits)) : u4((int)bits)), tag == 5 || tag == 6); }
        int nat(String name, String desc) { return add(cat(u1(12), u2(utf(name), utf(desc))), false); }
        int ref(int tag, String owner, String name, String desc) { return add(cat(u1(tag), u2(cls(owner), nat(name, desc))), false); }
        int handle(int kind, int ref) { return add(cat(u1(15, kind), u2(ref)), false); }
        int string(String text) { return add(cat(u1(8), u2(utf(text))), false); }
        A attr(String name, byte[] value) { return new A(utf(name), value); }
        A sig(String s) { return attr("Signature", u2(utf(s))); }
        byte[] annotation(String type, Map<String, byte[]> pairs) {
            int t = utf(type); List<Integer> names = new ArrayList<>(); for (String name : pairs.keySet()) names.add(utf(name));
            return bytes(d -> { d.writeShort(t); d.writeShort(pairs.size()); int i = 0; for (byte[] v : pairs.values()) { d.writeShort(names.get(i++)); d.write(v); } });
        }
        byte[] ann() { return annotation("LA;", Map.of()); }
        byte[] value(char tag, int index) { return cat(u1(tag), u2(index)); }
        byte[] ta(int target, byte[] info, byte[] path, byte[] ann) { return cat(u1(target), info, path, ann); }
        byte[] ta(int target, byte[] info) { return ta(target, info, u1(0), ann()); }
        A tas(String name, byte[]... annotations) { return attr(name, cat(u2(annotations.length), cat(annotations))); }
        void field(A... attrs) { fields.add(new M(1, utf("f"), utf("Ljava/lang/Object;"), List.of(attrs))); }
        void method(int flags, String desc, A... attrs) { methods.add(new M(flags, utf("m"), utf(desc), List.of(attrs))); }
        A code(byte[] ins, int locals, int[][] catches, A... nested) {
            return attr("Code", bytes(d -> {
                d.writeShort(16); d.writeShort(locals); d.writeInt(ins.length); d.write(ins); d.writeShort(catches.length);
                for (int[] entry : catches) for (int v : entry) d.writeShort(v); writeAttrs(d, List.of(nested));
            }));
        }
        static void writeAttrs(DataOutputStream d, List<A> attrs) throws IOException {
            d.writeShort(attrs.size()); for (A a : attrs) { d.writeShort(a.name); d.writeInt(a.value.length); d.write(a.value); }
        }
        static void members(DataOutputStream d, List<M> members) throws IOException {
            d.writeShort(members.size());
            for (M m : members) { d.writeShort(m.access); d.writeShort(m.name); d.writeShort(m.desc); writeAttrs(d, m.attrs); }
        }
        byte[] build() {
            return bytes(d -> {
                d.writeInt(0xcafebabe); d.writeShort(minor); d.writeShort(major); d.writeShort(cp.size());
                for (int i = 1; i < cp.size(); i++) if (cp.get(i) != null) d.write(cp.get(i));
                d.writeShort(access); d.writeShort(owner); d.writeShort(parent); d.writeShort(1); d.writeShort(iface);
                members(d, fields); members(d, methods); writeAttrs(d, classAttrs);
            });
        }
    }
    static final String V = TypeAnnotationAudit.VISIBLE, I = TypeAnnotationAudit.INVISIBLE;
    static byte[] fieldValue(char tag, long bits, int noise) {
        B b = new B(noise); int t = switch (tag) { case 'F' -> 4; case 'D' -> 6; case 'J' -> 5; default -> 3; };
        byte[] annotation = b.annotation("LA;", Map.of("v", b.value(tag, b.num(t, bits))));
        b.field(b.tas(V, b.ta(0x13, u1(), u1(0), annotation))); return b.build();
    }
    static Map<String, Object> cmp(byte[] a, byte[] b, String selection) { return TypeAnnotationAudit.compare(a, b, "Fixture", selection); }
    static void equal(byte[] a, byte[] b) {
        Map<String, Object> r = cmp(a, b, "all"); ok(Boolean.TRUE.equals(r.get("annotation_equal")), TypeAnnotationAudit.json(r)); flags(r);
    }
    static void different(byte[] a, byte[] b) {
        Map<String, Object> r = cmp(a, b, "all"); ok(r.get("status").equals("ANNOTATION_DIFFERENT"), TypeAnnotationAudit.json(r)); flags(r);
    }
    static void flags(Map<String, Object> r) {
        ok(Boolean.FALSE.equals(r.get("strict_match_proven")) && Boolean.FALSE.equals(r.get("runtime")) && Boolean.FALSE.equals(r.get("whole")), "proof flag upgraded");
    }
    static void invalid(byte[] b) {
        Map<String, Object> r = cmp(b, b, "all");
        ok(r.get("status").equals("UNRESOLVED") && Boolean.FALSE.equals(r.get("annotation_equal")), TypeAnnotationAudit.json(r)); flags(r);
    }
    static byte[] withTarget(int target, byte[] info, String kind, byte[] path) {
        B b = new B(); byte[] a = b.ta(target, info, path, b.ann()); A ta = b.tas(V, a);
        switch (kind) {
            case "CLASS" -> { b.classAttrs.add(b.sig("<T:Ljava/lang/Object;>Ljava/lang/Object;Ljava/lang/Runnable;")); b.classAttrs.add(ta); }
            case "FIELD" -> b.field(ta);
            case "METHOD" -> b.method(0x401, "(Ljava/lang/Object;)Ljava/lang/Object;", b.sig("<T:Ljava/lang/Object;>(Ljava/lang/Object;)Ljava/lang/Object;"), b.attr("Exceptions", u2(1, b.cls("java/lang/Exception"))), ta);
            case "CODE" -> b.method(1, "()V", b.code(u1(177), 2, new int[][]{{0, 1, 0, b.cls("java/lang/Exception")}}, ta));
            default -> throw new AssertionError(kind);
        }
        return b.build();
    }
    static final int[] TARGETS = {0, 1, 0x10, 0x11, 0x12, 0x13, 0x14, 0x15, 0x16, 0x17,
            0x40, 0x41, 0x42, 0x43, 0x44, 0x45, 0x46, 0x47, 0x48, 0x49, 0x4a, 0x4b};
    static String context(int t) { return switch (t) {
        case 0, 0x10, 0x11 -> "CLASS"; case 0x13 -> "FIELD";
        case 1, 0x12, 0x14, 0x15, 0x16, 0x17 -> "METHOD"; default -> "CODE";
    }; }
    static byte[] info(int t) { return switch (t) {
        case 0, 1, 0x16 -> u1(0); case 0x11, 0x12 -> u1(0, 0); case 0x10 -> u2(65535);
        case 0x17, 0x42, 0x43, 0x44, 0x45, 0x46 -> u2(0);
        case 0x40, 0x41 -> u2(1, 0, 1, 1);
        case 0x47, 0x48, 0x49, 0x4a, 0x4b -> cat(u2(0), u1(0)); default -> u1();
    }; }
    static Object parsed(byte[] b) { return TypeAnnotationAudit.parse(b, "Fixture", "all").record(); }
    static Set<String> targetTypes(Object o) { Set<String> out = new TreeSet<>(); collect(o, "target_type", out); return out; }
    static void collect(Object o, String key, Set<String> out) {
        if (o instanceof Map<?, ?> m) for (Map.Entry<?, ?> e : m.entrySet()) { if (e.getKey().equals(key)) out.add(String.valueOf(e.getValue())); collect(e.getValue(), key, out); }
        if (o instanceof Iterable<?> a) for (Object v : a) collect(v, key, out);
    }
    static byte[] normalizedCode(boolean wide, boolean lookup) {
        B b = new B(wide ? 5 : 0); int text = b.string("same string"), caught = b.cls("java/lang/Exception");
        byte[] prefix = cat(wide ? cat(u1(19), u2(text)) : u1(18, text), u1(87),
                wide ? cat(u1(196, 25), u2(0)) : u1(42), u1(87),
                wide ? cat(u1(196, 132), u2(1, 1)) : u1(132, 1, 1));
        int go = prefix.length, sw = go + (wide ? 5 : 3), pad = (4 - ((sw + 1) % 4)) % 4;
        int end = sw + 1 + pad + (lookup ? 16 : 16);
        byte[] jump = wide ? cat(u1(200), u4(end - go)) : cat(u1(167), u2(end - go));
        byte[] switchBytes = cat(u1(lookup ? 171 : 170), new byte[pad], lookup ? u4(end - sw, 1, 7, end - sw) : u4(end - sw, 7, 7, end - sw));
        byte[] ins = cat(prefix, jump, switchBytes, u1(177));
        A a = b.tas(V, b.ta(0x47, cat(u2(end), u1(0))), b.ta(0x40, u2(2, 0, ins.length, 1, end, 1, 0)), b.ta(0x42, u2(0)));
        b.method(1, "()V", b.code(ins, 2, new int[][]{{0, end, end, caught}}, a)); return b.build();
    }
    static byte[] codeTarget(int t, byte[] info, byte[] ins, int locals, int[][] catches) {
        B b = new B(); b.method(1, "()V", b.code(ins, locals, catches, b.tas(V, b.ta(t, info)))); return b.build();
    }
    static byte[] dynamic(boolean cycle, boolean mutual) {
        B b = new B();
        int handle = b.handle(6, b.ref(10, "Bootstrap", "make", "()Ljava/lang/Object;"));
        int first = b.add(cat(u1(17), u2(0, b.nat("value", "Ljava/lang/String;"))), false);
        int second = mutual ? b.add(cat(u1(17), u2(1, b.nat("value2", "Ljava/lang/String;"))), false) : first;
        int ordinary = b.string("arg");
        b.classAttrs.add(b.attr("BootstrapMethods", mutual ? u2(2, handle, 1, second, handle, 1, first) : u2(1, handle, 1, cycle ? first : ordinary)));
        b.field(b.tas(V, b.ta(0x13, u1()))); return b.build();
    }
    static byte[] customElement(byte[] value, B b) {
        b.field(b.tas(V, b.ta(0x13, u1(), u1(0), b.annotation("LA;", Map.of("value", value))))); return b.build();
    }
    static void run(Path fixtureDir) throws Exception {
        byte[] realFixture = Files.readAllBytes(fixtureDir.resolve("JavacTargets.class"));
        test("javac17 fixture: all 22 JVMS target types and both visibilities", () -> {
            TypeAnnotationAudit.Model m = TypeAnnotationAudit.parse(realFixture, "JavacTargets", "all");
            Set<String> actual = targetTypes(m.record()), expected = new TreeSet<>();
            for (int t : TARGETS) expected.add(String.format(Locale.ROOT, "0x%02x", t));
            ok(actual.equals(expected), "targets: " + actual); ok(m.attributeCount >= 8, "visibility/context inventory incomplete");
            Map<String, Object> result = TypeAnnotationAudit.compare(realFixture, realFixture, "JavacTargets", "all");
            ok(Boolean.TRUE.equals(result.get("annotation_equal")), TypeAnnotationAudit.json(result)); flags(result);
        });
        test("javac17 fixture: all four type_path kinds", () -> {
            TypeAnnotationAudit.Model m = TypeAnnotationAudit.parse(realFixture, "JavacTargets", "all"); Set<Integer> kinds = new TreeSet<>();
            walkPaths(m.record(), kinds); ok(kinds.equals(Set.of(0, 1, 2, 3)), kinds.toString());
        });
        test("javac17 fixture: all recursive element tags including enum/class/string/array/nested", () -> {
            Set<String> tags = new TreeSet<>(); collect(TypeAnnotationAudit.parse(realFixture, "JavacTargets", "all").record(), "tag", tags);
            ok(tags.equals(Set.of("B", "C", "D", "F", "I", "J", "S", "Z", "s", "e", "c", "@", "[")), tags.toString());
        });
        for (int t : TARGETS) {
            String legal = context(t), wrong = legal.equals("FIELD") ? "CLASS" : "FIELD";
            test(String.format(Locale.ROOT, "target 0x%02x rejected outside %s", t, legal), () -> invalid(withTarget(t, info(t), wrong, u1(0))));
        }
        for (String file : List.of("JavacTargets$Resource.class", "Outer.class", "Outer$Inner.class")) test("parse javac fixture " + file, () -> {
            String owner = file.substring(0, file.length() - 6); byte[] data = Files.readAllBytes(fixtureDir.resolve(file));
            Map<String, Object> r = TypeAnnotationAudit.compare(data, data, owner, "all"); ok(Boolean.TRUE.equals(r.get("annotation_equal")), TypeAnnotationAudit.json(r));
        });
        for (char tag : new char[]{'B', 'C', 'S', 'Z', 'I', 'J', 'F', 'D'}) test("CP renumbering and numeric identity " + tag, () -> equal(fieldValue(tag, 1, 0), fieldValue(tag, 1, 9)));
        for (char tag : new char[]{'B', 'C', 'S', 'Z', 'I', 'J', 'F', 'D'}) test("numeric bit difference " + tag, () -> different(fieldValue(tag, 0, 0), fieldValue(tag, 1, 0)));
        test("float signed zero", () -> different(fieldValue('F', 0, 0), fieldValue('F', 0x80000000L, 0)));
        test("double signed zero", () -> different(fieldValue('D', 0, 0), fieldValue('D', Long.MIN_VALUE, 0)));
        test("float NaN payload identity", () -> different(fieldValue('F', 0x7fc00001, 0), fieldValue('F', 0x7fc00002, 0)));
        test("double NaN payload identity", () -> different(fieldValue('D', 0x7ff8000000000001L, 0), fieldValue('D', 0x7ff8000000000002L, 0)));
        test("long exact MIN_VALUE", () -> equal(fieldValue('J', Long.MIN_VALUE, 0), fieldValue('J', Long.MIN_VALUE, 2)));
        for (long value : new long[]{-129, 128}) test("invalid byte " + value, () -> invalid(fieldValue('B', value, 0)));
        for (long value : new long[]{-1, 65536}) test("invalid char " + value, () -> invalid(fieldValue('C', value, 0)));
        for (long value : new long[]{-32769, 32768}) test("invalid short " + value, () -> invalid(fieldValue('S', value, 0)));
        for (long value : new long[]{-1, 2}) test("invalid boolean " + value, () -> invalid(fieldValue('Z', value, 0)));
        test("modified UTF-8 NUL and surrogate pair", () -> { B a = new B(), b = new B(5); equal(customElement(a.value('s', a.utf("a\0\ud83d\ude80")), a), customElement(b.value('s', b.utf("a\0\ud83d\ude80")), b)); });
        test("string identity", () -> { B a = new B(), b = new B(); different(customElement(a.value('s', a.utf("a")), a), customElement(b.value('s', b.utf("b")), b)); });
        test("annotation string rejects CONSTANT_String", () -> { B b = new B(); invalid(customElement(b.value('s', b.string("bad")), b)); });
        test("annotation int rejects float CP", () -> { B b = new B(); invalid(customElement(b.value('I', b.num(4, 0)), b)); });
        for (String desc : List.of("V", "I", "[[Ljava/lang/String;")) test("class element descriptor " + desc, () -> { B b = new B(); byte[] v = customElement(b.value('c', b.utf(desc)), b); equal(v, v); });
        for (String desc : List.of("[V", "()V", "L;", "Ljava.lang.String;", "Iextra")) test("invalid class element descriptor " + desc, () -> { B b = new B(); invalid(customElement(b.value('c', b.utf(desc)), b)); });
        test("enum name/type differences", () -> { B a = new B(), b = new B(); different(customElement(cat(u1('e'), u2(a.utf("LE;"), a.utf("ONE"))), a), customElement(cat(u1('e'), u2(b.utf("LE;"), b.utf("TWO"))), b)); });
        test("invalid enum type", () -> { B b = new B(); invalid(customElement(cat(u1('e'), u2(b.utf("I"), b.utf("ONE"))), b)); });
        test("nested annotation difference", () -> { B a = new B(), b = new B(); different(customElement(cat(u1('@'), a.annotation("LA;", Map.of())), a), customElement(cat(u1('@'), b.annotation("LB;", Map.of())), b)); });
        test("array order and size retained", () -> { B a = new B(), b = new B(); different(customElement(cat(u1('['), u2(1), a.value('I', a.num(3, 1))), a), customElement(cat(u1('['), u2(2), b.value('I', b.num(3, 1)), b.value('I', b.num(3, 2))), b)); });
        test("duplicate annotation element name", () -> { B b = new B(); int name = b.utf("v"), type = b.utf("LA;"), one = b.num(3, 1); byte[] a = cat(u2(type, 2, name), b.value('I', one), u2(name), b.value('I', one)); b.field(b.tas(V, b.ta(0x13, u1(), u1(0), a))); invalid(b.build()); });
        test("element nesting budget", () -> { B b = new B(); byte[] v = b.value('I', b.num(3, 0)); for (int i = 0; i < 70; i++) v = cat(u1('['), u2(1), v); invalid(customElement(v, b)); });
        test("unknown element_value tag", () -> { B b = new B(); invalid(customElement(u1('?'), b)); });
        test("malformed nested annotation truncated", () -> { B b = new B(); invalid(customElement(u1('@', 0), b)); });
        test("class type_parameter_index bound", () -> invalid(withTarget(0, u1(1), "CLASS", u1(0))));
        test("method type_parameter_index bound", () -> invalid(withTarget(1, u1(1), "METHOD", u1(0))));
        for (int target : new int[]{0x11, 0x12}) test("type bound ordinal " + target, () -> invalid(withTarget(target, u1(0, 1), context(target), u1(0))));
        test("absent class-bound zero rejected, interface-bound one accepted", () -> {
            B a = new B(); a.classAttrs.add(a.sig("<T::Ljava/lang/Runnable;>Ljava/lang/Object;Ljava/lang/Runnable;")); a.classAttrs.add(a.tas(V, a.ta(0x11, u1(0, 0)))); invalid(a.build());
            B b = new B(); b.classAttrs.add(b.sig("<T::Ljava/lang/Runnable;>Ljava/lang/Object;Ljava/lang/Runnable;")); b.classAttrs.add(b.tas(V, b.ta(0x11, u1(0, 1)))); byte[] good = b.build(); equal(good, good);
        });
        test("legal recursive F-bound signature", () -> { B b = new B(); b.classAttrs.add(b.sig("<T:Ljava/lang/Comparable<TT;>;>Ljava/lang/Object;Ljava/lang/Runnable;")); b.classAttrs.add(b.tas(V, b.ta(0x11, u1(0, 0)))); byte[] v = b.build(); equal(v, v); });
        test("supertype interface index", () -> invalid(withTarget(0x10, u2(1), "CLASS", u1(0))));
        test("interface cannot annotate superclass", () -> { B b = new B(); b.access = 0x601; b.classAttrs.add(b.tas(V, b.ta(0x10, u2(65535)))); invalid(b.build()); });
        test("formal parameter bound", () -> invalid(withTarget(0x16, u1(1), "METHOD", u1(0))));
        test("throws index bound", () -> invalid(withTarget(0x17, u2(1), "METHOD", u1(0))));
        test("receiver on static method rejected", () -> { B b = new B(); b.method(0x409, "()V", b.tas(V, b.ta(0x15, u1()))); invalid(b.build()); });
        test("type_parameter without Signature rejected", () -> { B b = new B(); b.classAttrs.add(b.tas(V, b.ta(0, u1(0)))); invalid(b.build()); });
        for (int type : new int[]{2, 0xf, 0x18, 0x3f, 0x4c, 0xff}) test("reserved target_type " + type, () -> invalid(withTarget(type, u1(), "FIELD", u1(0))));
        for (byte[] path : List.of(u1(1, 4, 0), u1(1, 0, 1), u1(1, 1, 1), u1(1, 2, 1), u1(2, 0, 0))) test("invalid type_path " + Arrays.toString(path), () -> invalid(withTarget(0x13, u1(), "FIELD", path)));
        test("all path kinds preserved", () -> { byte[] v = withTarget(0x13, u1(), "FIELD", u1(4, 0, 0, 1, 0, 2, 0, 3, 255)); equal(v, v); });
        test("path order changes retained", () -> different(withTarget(0x13, u1(), "FIELD", u1(2, 0, 0, 1, 0)), withTarget(0x13, u1(), "FIELD", u1(2, 1, 0, 0, 0))));
        test("normalized ldc_w/goto_w/wide locals/tableswitch and local ranges/catch anchors", () -> equal(normalizedCode(false, false), normalizedCode(true, false)));
        test("normalized lookupswitch padding", () -> equal(normalizedCode(false, true), normalizedCode(true, true)));
        test("instruction changes refuse alignment", () -> {
            byte[] a = codeTarget(0x47, cat(u2(0), u1(0)), u1(0, 177), 2, new int[0][]);
            byte[] b = codeTarget(0x47, cat(u2(0), u1(0)), u1(1, 177), 2, new int[0][]); different(a, b);
        });
        test("cast offset into operand", () -> invalid(codeTarget(0x47, cat(u2(1), u1(0)), u1(17, 0, 1, 177), 2, new int[0][])));
        test("cast offset at code end", () -> invalid(codeTarget(0x47, cat(u2(1), u1(0)), u1(177), 2, new int[0][])));
        test("local range inside instruction", () -> invalid(codeTarget(0x40, u2(1, 1, 1, 0), u1(17, 0, 1, 177), 2, new int[0][])));
        test("local end inside instruction", () -> invalid(codeTarget(0x40, u2(1, 0, 2, 0), u1(17, 0, 1, 177), 2, new int[0][])));
        test("local range beyond end", () -> invalid(codeTarget(0x40, u2(1, 0, 65535, 0), u1(177), 2, new int[0][])));
        test("local start at end", () -> invalid(codeTarget(0x40, u2(1, 1, 0, 0), u1(177), 2, new int[0][])));
        test("local slot >= max_locals", () -> invalid(codeTarget(0x41, u2(1, 0, 1, 2), u1(177), 2, new int[0][])));
        test("zero local ranges retained", () -> { byte[] a = codeTarget(0x40, u2(0), u1(177), 2, new int[0][]); equal(a, a); });
        test("zero-length local range at instruction retained", () -> { byte[] a = codeTarget(0x40, u2(1, 0, 0, 1), u1(177), 2, new int[0][]); equal(a, a); });
        test("exception target index out of range", () -> invalid(codeTarget(0x42, u2(0), u1(177), 2, new int[0][])));
        test("exception range empty", () -> invalid(codeTarget(0x42, u2(0), u1(177), 2, new int[][]{{0, 0, 0, 0}})));
        test("exception handler at end", () -> invalid(codeTarget(0x42, u2(0), u1(177), 2, new int[][]{{0, 1, 1, 0}})));
        test("exception target preserves ordinal for duplicate entries", () -> {
            int[][] table = {{0, 1, 0, 0}, {0, 1, 0, 0}};
            different(codeTarget(0x42, u2(0), u1(177), 2, table), codeTarget(0x42, u2(1), u1(177), 2, table));
        });
        test("instanceof opcode rejected", () -> invalid(codeTarget(0x43, u2(0), u1(177), 2, new int[0][])));
        test("new opcode rejected", () -> invalid(codeTarget(0x44, u2(0), u1(177), 2, new int[0][])));
        test("reference opcode rejected", () -> invalid(codeTarget(0x45, u2(0), u1(177), 2, new int[0][])));
        for (byte[] ins : List.of(u1(168, 0, 0), u1(169, 0), u1(201, 0, 0, 0, 0), u1(202), u1(255), u1(196, 169, 0, 0), u1(196, 0, 0, 0))) test("unsupported opcode " + Arrays.toString(ins), () -> { B b = new B(); b.method(1, "()V", b.code(ins, 2, new int[0][])); invalid(b.build()); });
        test("branch into operand rejected", () -> { B b = new B(); b.method(1, "()V", b.code(u1(167, 0, 1, 177), 2, new int[0][])); invalid(b.build()); });
        test("long local second slot bound", () -> { B b = new B(); b.method(1, "()V", b.code(u1(22, 1, 177), 2, new int[0][])); invalid(b.build()); });
        test("nonzero switch padding rejected", () -> { B b = new B(); b.method(1, "()V", b.code(cat(u1(170, 1, 0, 0), u4(20, 0, 0, 20), u1(177)), 2, new int[0][])); invalid(b.build()); });
        test("tableswitch count overflow rejected", () -> { B b = new B(); b.method(1, "()V", b.code(cat(u1(170, 0, 0, 0), u4(0, Integer.MIN_VALUE, Integer.MAX_VALUE)), 2, new int[0][])); invalid(b.build()); });
        test("lookupswitch duplicate keys rejected", () -> { B b = new B(); b.method(1, "()V", b.code(cat(u1(171, 0, 0, 0), u4(0, 2, 1, 0, 1, 0)), 2, new int[0][])); invalid(b.build()); });
        test("CP dynamic DAG accepted without execution", () -> { byte[] v = dynamic(false, false); equal(v, v); });
        test("CP direct bootstrap cycle rejected", () -> invalid(dynamic(true, false)));
        test("CP mutual bootstrap cycle rejected", () -> invalid(dynamic(true, true)));
        test("invalid CP index", () -> { B b = new B(); invalid(customElement(b.value('I', 65535), b)); });
        test("CP wide placeholder index rejected", () -> { B b = new B(); int n = b.num(5, 1); invalid(customElement(b.value('J', n + 1), b)); });
        test("invalid CP tag", () -> { B b = new B(); b.add(u1(2), false); invalid(b.build()); });
        for (byte[] utf : List.of(u1(0), u1(0xc1, 0x81), u1(0xe0, 0x80, 0x81), u1(0xf0, 0x90, 0x80, 0x80), u1(0xc2, 0x20))) test("invalid modified UTF " + Arrays.toString(utf), () -> { B b = new B(); b.add(cat(u1(1), u2(utf.length), utf), false); invalid(b.build()); });
        test("empty vs absent type attribute differs", () -> { B a = new B(), b = new B(); a.field(); b.field(b.tas(V)); different(a.build(), b.build()); });
        test("visibility is not merged", () -> { B a = new B(), b = new B(); a.field(a.tas(V, a.ta(0x13, u1()))); b.field(b.tas(I, b.ta(0x13, u1()))); different(a.build(), b.build()); });
        test("duplicate type annotation attribute rejected", () -> { B b = new B(); A a = b.tas(V); b.field(a, a); invalid(b.build()); });
        test("type attribute trailing data rejected", () -> { B b = new B(); b.field(b.attr(V, u2(0, 0))); invalid(b.build()); });
        test("type attribute count mismatch rejected", () -> { B b = new B(); b.field(b.attr(V, u2(1))); invalid(b.build()); });
        test("unknown non-type attribute is bounded and not compared", () -> { B a = new B(), b = new B(); a.field(a.attr("Unknown", u1(1))); b.field(b.attr("Unknown", u1(2))); equal(a.build(), b.build()); });
        test("selected absence is explicit and empty", () -> { B b = new B(); b.field(); Map<String, Object> r = cmp(b.build(), b.build(), "FIELD f Ljava/lang/Object;"); ok(Boolean.TRUE.equals(r.get("annotation_equal")) && Boolean.TRUE.equals(r.get("both_selected_attribute_inventories_empty")), r.toString()); });
        test("missing exact selection cannot vacuously match", () -> { B b = new B(); Map<String, Object> r = cmp(b.build(), b.build(), "FIELD missing I"); ok(Boolean.FALSE.equals(r.get("annotation_equal")) && r.get("status").equals("UNRESOLVED"), r.toString()); });
        test("exact selection excludes valid differences elsewhere", () -> { B a = new B(), b = new B(); a.field(); b.field(); a.classAttrs.add(a.tas(V, a.ta(0x10, u2(0)))); b.classAttrs.add(b.tas(I, b.ta(0x10, u2(0)))); Map<String, Object> r = cmp(a.build(), b.build(), "FIELD f Ljava/lang/Object;"); ok(Boolean.TRUE.equals(r.get("annotation_equal")), r.toString()); different(a.build(), b.build()); });
        test("invalid unselected type attribute still fails closed", () -> { B b = new B(); b.field(); b.classAttrs.add(b.tas(V, b.ta(0x13, u1()))); Map<String, Object> r = cmp(b.build(), b.build(), "FIELD f Ljava/lang/Object;"); ok(Boolean.FALSE.equals(r.get("annotation_equal")), r.toString()); });
        test("owner mismatch rejected", () -> { B b = new B(); Map<String, Object> r = TypeAnnotationAudit.compare(b.build(), b.build(), "Other", "all"); ok(r.get("status").equals("UNRESOLVED"), r.toString()); });
        for (String sig : List.of("<T:Ljava/lang/Object;>Lbad", "<T:Ljava/lang/Object;>Ljava/lang/Object;garbage", "<T:[V>Ljava/lang/Object;", "<T:Ljava/lang/Object;T:Ljava/lang/Object;>Ljava/lang/Object;")) test("malformed Signature " + sig, () -> { B b = new B(); b.classAttrs.add(b.sig(sig)); invalid(b.build()); });
        test("Signature nesting limit", () -> { B b = new B(); b.field(b.sig("[".repeat(80) + "Ljava/lang/Object;")); invalid(b.build()); });
        for (int major : new int[]{51, 66}) test("unsupported major " + major, () -> { B b = new B(); b.major = major; invalid(b.build()); });
        test("preview rejected", () -> { B b = new B(); b.minor = 65535; invalid(b.build()); });
        for (String a : List.of("Record", "Module")) test("unsupported scope " + a, () -> { B b = new B(); b.classAttrs.add(b.attr(a, u1())); invalid(b.build()); });
        test("abstract method with Code rejected", () -> { B b = new B(); b.method(0x401, "()V", b.code(u1(177), 1, new int[0][])); invalid(b.build()); });
        test("concrete method missing Code rejected", () -> { B b = new B(); b.method(1, "()V"); invalid(b.build()); });
        test("code_length zero", () -> { B b = new B(); b.method(1, "()V", b.code(u1(), 1, new int[0][])); invalid(b.build()); });
        test("class trailing bytes", () -> invalid(cat(new B().build(), u1(0))));
        test("class size bound", () -> invalid(new byte[TypeAnnotationAudit.MAX_CLASS + 1]));
        test("attribute size bound", () -> { B b = new B(); b.field(b.attr("Unknown", new byte[TypeAnnotationAudit.MAX_ATTR + 1])); invalid(b.build()); });
        test("all byte-prefix truncations of rich synthetic class fail closed", () -> {
            B b = new B(); b.field(b.tas(V, b.ta(0x13, u1()))); byte[] full = b.build();
            for (int i = 0; i < full.length; i++) invalid(Arrays.copyOf(full, i));
        });
        test("every prefix of normalized code class fails closed", () -> { byte[] full = normalizedCode(false, false); for (int i = 0; i < full.length; i++) invalid(Arrays.copyOf(full, i)); });
        test("node budget rejects annotation multiplication", () -> {
            B b = new B(); byte[] ann = b.ta(0x13, u1()); byte[][] all = new byte[65535][]; Arrays.fill(all, ann);
            b.field(b.tas(V, all)); b.fields.add(new M(1, b.utf("g"), b.utf("Ljava/lang/Object;"), List.of(b.tas(V, all)))); invalid(b.build());
        });
    }
    static void walkPaths(Object o, Set<Integer> kinds) {
        if (o instanceof Map<?, ?> m) {
            Object p = m.get("type_path"); if (p instanceof List<?> a) for (Object v : a) kinds.add((Integer)((List<?>)v).get(0));
            for (Object v : m.values()) walkPaths(v, kinds);
        } else if (o instanceof Iterable<?> a) for (Object v : a) walkPaths(v, kinds);
    }
    public static void main(String[] args) throws Exception {
        fixtureOnly = args.length == 3 && args[2].equals("--fixture-only");
        run(Path.of(args[0])); Path output = Path.of(args[1]); Files.createDirectories(output.toAbsolutePath().getParent());
        Object result = TypeAnnotationAudit.map("schema", "type-annotations-v4-tests", "test_count", tests.size(), "failures", failures,
                "java_runtime", System.getProperty("java.runtime.version"), "strict_match_proven", false, "runtime", false, "whole", false,
                "real_client_classes_loaded", false, "skipped_previously_completed_tests", skipped, "tests", tests);
        Files.writeString(output, TypeAnnotationAudit.json(result) + "\n");
        System.out.println(TypeAnnotationAudit.json(TypeAnnotationAudit.map("test_count", tests.size(), "failures", failures, "report", output.toString())));
        if (failures != 0) throw new AssertionError(failures + " tests failed; see " + output);
    }
}
