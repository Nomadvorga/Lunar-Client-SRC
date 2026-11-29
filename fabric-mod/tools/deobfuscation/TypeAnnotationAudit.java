import java.io.*;
import java.nio.file.*;
import java.security.*;
import java.util.*;
import java.util.jar.*;

/**
 * Supplemental, offline type-annotation comparison. JDK 17 source, no dependencies.
 * This is deliberately NOT an extension of RecoveredClassVerifier or a JVM verifier.
 * Annotation equality never establishes strict, runtime, or whole-JAR equality.
 */
public final class TypeAnnotationAudit {
    static final int MAX_CLASS = 16 * 1024 * 1024, MAX_ATTR = 8 * 1024 * 1024;
    static final int MAX_DEPTH = 64, MAX_NODES = 250_000, MAX_SYMBOL = 1_048_576;
    static final long MAX_SYMBOL_TOTAL = 16L * 1024 * 1024;
    static final String VISIBLE = "RuntimeVisibleTypeAnnotations";
    static final String INVISIBLE = "RuntimeInvisibleTypeAnnotations";

    static final class Invalid extends RuntimeException {
        Invalid(String s) { super(s); }
    }
    static void require(boolean b, String s) { if (!b) throw new Invalid(s); }
    static final class Budget {
        int nodes;
        void node(int depth) {
            require(depth <= MAX_DEPTH, "nesting/dependency depth limit");
            require(++nodes <= MAX_NODES, "node budget exceeded");
        }
    }
    static final class Reader {
        final byte[] data;
        final int end;
        int p;
        Reader(byte[] b) { this(b, 0, b.length); }
        Reader(byte[] b, int start, int finish) { data = b; p = start; end = finish; }
        int left() { return end - p; }
        int u1() { require(p < end, "truncated at byte " + p); return data[p++] & 255; }
        int u2() { return (u1() << 8) | u1(); }
        int s2() { return (short)u2(); }
        long u4() { return ((long)u2() << 16) | u2(); }
        int s4() { return (int)u4(); }
        long bits8() { return (u4() << 32) | u4(); }
        Reader slice(int n) {
            require(n >= 0 && n <= left(), "truncated/invalid length at byte " + p);
            Reader r = new Reader(data, p, p + n); p += n; return r;
        }
        void done(String where) { require(p == end, "trailing bytes in " + where + " at " + p); }
    }
    static String mutf(Reader r) {
        Reader s = r.slice(r.u2()); StringBuilder b = new StringBuilder();
        while (s.left() > 0) {
            int a = s.u1(), v;
            if (a >= 1 && a <= 127) v = a;
            else if ((a & 224) == 192) {
                int c = s.u1(); require((c & 192) == 128, "invalid modified UTF-8 continuation");
                v = ((a & 31) << 6) | (c & 63);
                require(v >= 128 || (a == 192 && c == 128), "overlong modified UTF-8");
            } else if ((a & 240) == 224) {
                int c = s.u1(), d = s.u1();
                require((c & 192) == 128 && (d & 192) == 128, "invalid modified UTF-8 continuation");
                v = ((a & 15) << 12) | ((c & 63) << 6) | (d & 63);
                require(v >= 2048, "overlong modified UTF-8");
            } else throw new Invalid("invalid modified UTF-8 lead byte");
            b.append((char)v);
        }
        return b.toString();
    }
    static final class Cp {
        final int[] tag, a, b;
        final long[] bits;
        final String[] utf, cache;
        final boolean[] active;
        final Budget budget;
        List<int[]> bootstraps = List.of();
        long symbolTotal;
        Cp(Reader r, Budget z) {
            budget = z;
            int n = r.u2(); require(n > 0, "zero constant_pool_count");
            tag = new int[n]; a = new int[n]; b = new int[n]; bits = new long[n];
            utf = new String[n]; cache = new String[n]; active = new boolean[n];
            for (int i = 1; i < n; i++) {
                z.node(0); int t = tag[i] = r.u1();
                switch (t) {
                    case 1 -> utf[i] = mutf(r);
                    case 3, 4 -> bits[i] = r.u4();
                    case 5, 6 -> {
                        bits[i] = r.bits8(); require(i + 1 < n, "wide CP entry at final slot"); i++;
                    }
                    case 7, 8, 16, 19, 20 -> a[i] = r.u2();
                    case 9, 10, 11, 12, 17, 18 -> { a[i] = r.u2(); b[i] = r.u2(); }
                    case 15 -> { a[i] = r.u1(); b[i] = r.u2(); }
                    default -> throw new Invalid("unsupported/invalid constant-pool tag " + t);
                }
            }
        }
        void is(int i, int... allowed) {
            require(i > 0 && i < tag.length && tag[i] != 0, "invalid CP index " + i);
            for (int t : allowed) if (tag[i] == t) return;
            throw new Invalid("CP tag mismatch at " + i + ": " + tag[i]);
        }
        String u(int i) { is(i, 1); return utf[i]; }
        String cls(int i) { is(i, 7); String s = u(a[i]); className(s); return s; }
        String desc(int ref) { is(ref, 9, 10, 11, 17, 18); is(b[ref], 12); return u(b[b[ref]]); }
        String name(int ref) { is(ref, 9, 10, 11, 17, 18); is(b[ref], 12); return u(a[b[ref]]); }
        String sym(int i) { return sym(i, 0); }
        String sym(int i, int depth) {
            is(i, 1, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 15, 16, 17, 18, 19, 20);
            budget.node(depth);
            require(!active[i], "cyclic constant-pool/bootstrap dependency at " + i);
            if (cache[i] != null) return cache[i];
            active[i] = true;
            String s;
            switch (tag[i]) {
                case 1 -> s = "Utf8:" + quote(utf[i]);
                case 3, 4 -> s = "CP" + tag[i] + ":0x" + String.format(Locale.ROOT, "%08x", bits[i]);
                case 5, 6 -> s = "CP" + tag[i] + ":0x" + String.format(Locale.ROOT, "%016x", bits[i]);
                case 7 -> s = "Class:" + quote(cls(i));
                case 8 -> s = "String:" + quote(u(a[i]));
                case 19, 20 -> s = "CP" + tag[i] + ":" + quote(u(a[i]));
                case 12 -> {
                    String n = u(a[i]), d = u(b[i]); memberName(n, true);
                    if (d.startsWith("(")) methodDescriptor(d); else fieldDescriptor(d, false);
                    s = "NameAndType:" + quote(n) + ":" + quote(d);
                }
                case 9, 10, 11 -> {
                    is(a[i], 7); is(b[i], 12);
                    String n = name(i), d = desc(i); memberName(n, tag[i] != 9);
                    if (tag[i] == 9) fieldDescriptor(d, false); else methodDescriptor(d);
                    require(!n.equals("<clinit>"), "CP reference to <clinit>");
                    require(!n.equals("<init>") || (tag[i] == 10 && d.endsWith(")V")), "invalid constructor reference");
                    s = "Ref" + tag[i] + ":" + sym(a[i], depth + 1) + ":" + sym(b[i], depth + 1);
                }
                case 15 -> {
                    int k = a[i], ref = b[i]; require(k >= 1 && k <= 9, "invalid method-handle kind");
                    if (k <= 4) is(ref, 9);
                    else if (k == 9) is(ref, 11);
                    else if (k == 5 || k == 8) is(ref, 10);
                    else is(ref, 10, 11);
                    String n = name(ref);
                    require(k == 8 ? n.equals("<init>") : !n.equals("<init>") && !n.equals("<clinit>"), "invalid method-handle name");
                    s = "Handle:" + k + ":" + sym(ref, depth + 1);
                }
                case 16 -> { methodDescriptor(u(a[i])); s = "MethodType:" + quote(u(a[i])); }
                case 17, 18 -> {
                    is(b[i], 12); String n = name(i); memberName(n, false);
                    if (tag[i] == 17) fieldDescriptor(desc(i), false); else methodDescriptor(desc(i));
                    require(a[i] < bootstraps.size(), "bootstrap index out of bounds");
                    int[] bs = bootstraps.get(a[i]); is(bs[0], 15);
                    require(a[bs[0]] == 6 || a[bs[0]] == 8, "invalid bootstrap handle kind");
                    StringBuilder out = new StringBuilder("Dynamic" + tag[i] + ":" + sym(b[i], depth + 1));
                    for (int j = 0; j < bs.length; j++) {
                        if (j != 0) is(bs[j], 3, 4, 5, 6, 7, 8, 15, 16, 17);
                        out.append(':').append(sym(bs[j], depth + 1));
                        require(out.length() <= MAX_SYMBOL, "symbol expansion limit");
                    }
                    s = out.toString();
                }
                default -> throw new Invalid("unsupported CP symbol");
            }
            require(s.length() <= MAX_SYMBOL, "symbol expansion limit");
            symbolTotal += s.length(); require(symbolTotal <= MAX_SYMBOL_TOTAL, "total symbol budget");
            cache[i] = s; active[i] = false; return s;
        }
        void validateAll() {
            for (int[] bs : bootstraps) {
                is(bs[0], 15); require(a[bs[0]] == 6 || a[bs[0]] == 8, "invalid bootstrap handle");
                sym(bs[0]);
                for (int j = 1; j < bs.length; j++) { is(bs[j], 3, 4, 5, 6, 7, 8, 15, 16, 17); sym(bs[j]); }
            }
            for (int i = 1; i < tag.length; i++) if (tag[i] != 0) sym(i);
        }
    }
    static void className(String s) {
        require(!s.isEmpty(), "empty class name");
        if (s.charAt(0) == '[') { fieldDescriptor(s, false); return; }
        require(!s.startsWith("/") && !s.endsWith("/") && !s.contains("//"), "invalid class name");
        for (char c : s.toCharArray()) require(c != '.' && c != ';' && c != '[', "invalid class name");
    }
    static void ownerName(String s) { className(s); require(!s.startsWith("["), "owner cannot be array"); }
    static void memberName(String s, boolean method) {
        require(!s.isEmpty(), "empty member name");
        if (method && (s.equals("<init>") || s.equals("<clinit>"))) return;
        for (char c : s.toCharArray()) require(".;[/<>".indexOf(c) < 0, "invalid member name");
    }
    static final class Descriptor {
        final String s; int p;
        Descriptor(String s) { this.s = s; }
        int type(boolean allowVoid) {
            require(p < s.length(), "truncated descriptor"); char c = s.charAt(p++);
            if ("BCFISZ".indexOf(c) >= 0) return 1;
            if (c == 'J' || c == 'D') return 2;
            if (c == 'V' && allowVoid) return 0;
            if (c == 'L') {
                int end = s.indexOf(';', p); require(end > p, "invalid class descriptor");
                String n = s.substring(p, end); ownerName(n); p = end + 1; return 1;
            }
            if (c == '[') {
                int dims = 1; while (p < s.length() && s.charAt(p) == '[') { p++; dims++; }
                require(dims <= 255, "array dimensions >255"); type(false); return 1;
            }
            throw new Invalid("invalid descriptor: " + s);
        }
    }
    static int fieldDescriptor(String s, boolean allowVoid) {
        Descriptor d = new Descriptor(s); int slots = d.type(allowVoid);
        require(d.p == s.length(), "trailing descriptor characters"); return slots;
    }
    static int[] methodDescriptor(String s) {
        Descriptor d = new Descriptor(s); require(s.startsWith("("), "invalid method descriptor"); d.p++;
        int count = 0, slots = 0;
        while (d.p < s.length() && s.charAt(d.p) != ')') { slots += d.type(false); count++; }
        require(d.p < s.length() && s.charAt(d.p++) == ')', "unterminated method descriptor");
        int result = d.type(true); require(d.p == s.length() && slots <= 255, "invalid method descriptor size/trailing data");
        return new int[]{count, slots, result};
    }

    /** Bounded generic-signature grammar; never expands type variables (F-bounds are legal). */
    static final class Signature {
        final String s; final Budget z; int p;
        final List<Set<Integer>> bounds = new ArrayList<>();
        Signature(String s, Budget z) { this.s = s; this.z = z; }
        char peek() { return p < s.length() ? s.charAt(p) : '\0'; }
        void take(char c) { require(peek() == c, "invalid Signature, expected " + c); p++; }
        String ident() {
            int start = p;
            while (p < s.length() && ".;[/<>:^()".indexOf(s.charAt(p)) < 0) p++;
            require(p > start, "empty Signature identifier"); return s.substring(start, p);
        }
        void params() {
            if (peek() != '<') return; p++; Set<String> names = new HashSet<>();
            while (peek() != '>') {
                z.node(0); require(names.add(ident()), "duplicate type parameter"); take(':');
                Set<Integer> b = new TreeSet<>();
                if (peek() != ':') { ref(1); b.add(0); }
                int i = 1; while (peek() == ':') { p++; ref(1); b.add(i++); }
                require(!b.isEmpty(), "type parameter without bounds"); bounds.add(b);
            }
            require(!bounds.isEmpty(), "empty type-parameter list"); p++;
        }
        void args(int depth) {
            take('<'); int count = 0;
            while (peek() != '>') {
                z.node(depth); count++;
                if (peek() == '*') p++;
                else { if (peek() == '+' || peek() == '-') p++; ref(depth + 1); }
            }
            require(count > 0, "empty type-argument list"); p++;
        }
        void ref(int depth) {
            z.node(depth); char c = peek(); p++;
            if (c == 'T') { ident(); take(';'); }
            else if (c == '[') type(depth + 1, false);
            else if (c == 'L') {
                ident(); while (peek() == '/') { p++; ident(); }
                if (peek() == '<') args(depth + 1);
                while (peek() == '.') { p++; ident(); if (peek() == '<') args(depth + 1); }
                take(';');
            } else throw new Invalid("invalid reference Signature");
        }
        void type(int depth, boolean voidOK) {
            z.node(depth); char c = peek();
            if ("BCDFIJSZ".indexOf(c) >= 0 || (voidOK && c == 'V')) p++;
            else ref(depth + 1);
        }
        static List<Set<Integer>> parse(String s, String kind, Budget z) {
            Signature g = new Signature(s, z);
            if (kind.equals("FIELD")) g.ref(0);
            else {
                g.params();
                if (kind.equals("CLASS")) {
                    require(g.peek() == 'L', "class Signature superclass must be class type"); g.ref(0);
                    while (g.p < s.length()) { require(g.peek() == 'L', "invalid interface Signature"); g.ref(0); }
                } else {
                    g.take('('); while (g.peek() != ')') g.type(0, false); g.p++; g.type(0, true);
                    while (g.peek() == '^') { g.p++; require(g.peek() == 'L' || g.peek() == 'T', "invalid throws Signature"); g.ref(0); }
                }
            }
            require(g.p == s.length(), "trailing Signature data"); return g.bounds;
        }
    }
    static final class Attr {
        final String name; final Reader bytes;
        Attr(String n, Reader r) { name = n; bytes = r; }
        Reader read() { return new Reader(bytes.data, bytes.p, bytes.end); }
    }
    static List<Attr> attrs(Reader r, Cp cp, Budget z) {
        int n = r.u2(); List<Attr> out = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            z.node(0); String name = cp.u(r.u2()); long len = r.u4();
            require(len <= MAX_ATTR, "attribute size limit: " + name); out.add(new Attr(name, r.slice((int)len)));
        }
        return out;
    }
    static Attr one(List<Attr> a, String name) {
        Attr found = null;
        for (Attr x : a) if (x.name.equals(name)) { require(found == null, "duplicate " + name); found = x; }
        return found;
    }
    static final class Context {
        final String kind, key;
        final int access;
        final String descriptor;
        final List<Attr> attrs;
        List<Set<Integer>> bounds = List.of();
        int parameterCount, parameterSlots, returnSlots, exceptionCount;
        int interfaceCount, superIndex;
        Code code;
        Context(String kind, String key, int access, String desc, List<Attr> a) {
            this.kind = kind; this.key = key; this.access = access; descriptor = desc; attrs = a;
        }
    }
    static final class Instruction {
        final int pc, raw, op;
        final List<Object> operands;
        final List<Integer> branchPositions = new ArrayList<>();
        Instruction(int p, int raw, int op, List<Object> v) { pc = p; this.raw = raw; this.op = op; operands = v; }
    }
    static final class Code {
        final List<Instruction> instructions = new ArrayList<>();
        final Map<Integer, Integer> indices = new HashMap<>();
        final List<Object> canonical = new ArrayList<>(), catches = new ArrayList<>();
        final List<int[]> rawCatches = new ArrayList<>();
        List<Attr> attrs;
        int length, maxLocals, maxStack;
        int index(int pc, boolean endOK) {
            require(pc >= 0 && (pc < length || (endOK && pc == length)), "code offset out of range: " + pc);
            Integer i = indices.get(pc); require(i != null, "code offset inside instruction: " + pc); return i;
        }
        int opcode(int pc) { return instructions.get(index(pc, false)).raw; }
        Object catchTarget(int i) {
            require(i >= 0 && i < catches.size(), "exception_table_index out of range");
            return map("exception_table_index", i, "entry", catches.get(i));
        }
        void local(int slot, int width) { require(slot >= 0 && slot + width <= maxLocals, "local variable slot out of range"); }
    }
    static void branch(Instruction ins, long target) {
        require(target >= 0 && target <= 65535, "branch target overflow/out of range");
        ins.branchPositions.add(ins.operands.size()); ins.operands.add((int)target);
    }
    static int localWidth(int op) { return op == 22 || op == 24 || op == 55 || op == 57 ? 2 : 1; }
    static Code code(Attr attr, Cp cp, Budget z) {
        Reader r = attr.read(); Code c = new Code(); c.maxStack = r.u2(); c.maxLocals = r.u2();
        long len = r.u4(); require(len > 0 && len <= 65535, "invalid code_length"); c.length = (int)len;
        Reader bytes = r.slice(c.length); int start = bytes.p;
        while (bytes.left() > 0) {
            z.node(0); int pc = bytes.p - start, raw = bytes.u1(), op = raw;
            require(raw < 202 && raw != 168 && raw != 169 && raw != 201, "unsupported/reserved opcode " + raw);
            List<Object> v = new ArrayList<>();
            if (raw >= 26 && raw <= 45) { op = 21 + (raw - 26) / 4; v.add((raw - 26) % 4); c.local((int)v.get(0), localWidth(op)); }
            else if (raw >= 59 && raw <= 78) { op = 54 + (raw - 59) / 4; v.add((raw - 59) % 4); c.local((int)v.get(0), localWidth(op)); }
            if (raw == 19) op = 18;
            if (raw == 200) op = 167;
            Instruction ins = new Instruction(pc, raw, op, v);
            if (raw == 16) v.add((int)(byte)bytes.u1());
            else if (raw == 17) v.add(bytes.s2());
            else if (raw >= 18 && raw <= 20) {
                int ix = raw == 18 ? bytes.u1() : bytes.u2();
                if (raw == 20) {
                    cp.is(ix, 5, 6, 17);
                    if (cp.tag[ix] == 17) require(fieldDescriptor(cp.desc(ix), false) == 2, "ldc2_w of category-1 dynamic");
                } else {
                    cp.is(ix, 3, 4, 7, 8, 15, 16, 17);
                    if (cp.tag[ix] == 17) require(fieldDescriptor(cp.desc(ix), false) == 1, "ldc of category-2 dynamic");
                }
                v.add(cp.sym(ix));
            } else if ((raw >= 21 && raw <= 25) || (raw >= 54 && raw <= 58)) {
                int slot = bytes.u1(); c.local(slot, localWidth(raw)); v.add(slot);
            } else if (raw == 132) { int slot = bytes.u1(); c.local(slot, 1); v.add(slot); v.add((int)(byte)bytes.u1()); }
            else if ((raw >= 153 && raw <= 167) || raw == 198 || raw == 199) branch(ins, (long)pc + bytes.s2());
            else if (raw == 200) branch(ins, (long)pc + bytes.s4());
            else if (raw == 170 || raw == 171) {
                while ((bytes.p - start) % 4 != 0) require(bytes.u1() == 0, "nonzero switch padding");
                branch(ins, (long)pc + bytes.s4());
                if (raw == 170) {
                    int low = bytes.s4(), high = bytes.s4(); long count = (long)high - low + 1;
                    require(count > 0 && count <= bytes.left() / 4, "invalid tableswitch bounds"); v.add(low); v.add(high);
                    for (long j = 0; j < count; j++) branch(ins, (long)pc + bytes.s4());
                } else {
                    int n = bytes.s4(); require(n >= 0 && n <= bytes.left() / 8, "invalid lookupswitch bounds");
                    int previous = 0;
                    for (int j = 0; j < n; j++) {
                        int key = bytes.s4(); require(j == 0 || key > previous, "unsorted/duplicate lookupswitch keys");
                        previous = key; v.add(key); branch(ins, (long)pc + bytes.s4());
                    }
                }
            } else if (raw >= 178 && raw <= 186) {
                int ix = bytes.u2();
                if (raw <= 181) cp.is(ix, 9);
                else if (raw == 185) cp.is(ix, 11);
                else if (raw == 186) cp.is(ix, 18);
                else if (raw == 182) cp.is(ix, 10);
                else cp.is(ix, 10, 11);
                if (raw == 185) {
                    int count = bytes.u1(); require(count != 0 && count == methodDescriptor(cp.desc(ix))[1] + 1, "invokeinterface argument count");
                    require(bytes.u1() == 0, "invokeinterface reserved byte");
                }
                if (raw == 186) require(bytes.u2() == 0, "invokedynamic reserved bytes");
                v.add(cp.sym(ix));
            } else if (raw == 187 || raw == 189 || raw == 192 || raw == 193 || raw == 197) {
                int ix = bytes.u2(); String name = cp.cls(ix);
                if (raw == 187) require(!name.startsWith("["), "new array class");
                v.add(cp.sym(ix));
                if (raw == 197) {
                    int dims = bytes.u1(), available = 0; while (available < name.length() && name.charAt(available) == '[') available++;
                    require(dims > 0 && dims <= available, "invalid multianewarray dimensions"); v.add(dims);
                }
            } else if (raw == 188) { int t = bytes.u1(); require(t >= 4 && t <= 11, "invalid newarray type"); v.add(t); }
            else if (raw == 196) {
                int base = bytes.u1(), slot = bytes.u2();
                require((base >= 21 && base <= 25) || (base >= 54 && base <= 58) || base == 132, "invalid/unsupported wide opcode");
                c.local(slot, localWidth(base)); v.add(slot); if (base == 132) v.add(bytes.s2());
                ins = new Instruction(pc, raw, base, v);
            }
            c.indices.put(pc, c.instructions.size()); c.instructions.add(ins);
        }
        c.indices.put(c.length, c.instructions.size());
        for (Instruction ins : c.instructions) {
            for (int pos : ins.branchPositions) ins.operands.set(pos, c.index((int)ins.operands.get(pos), false));
            List<Object> item = new ArrayList<>(); item.add(ins.op); item.addAll(ins.operands); c.canonical.add(item);
        }
        int n = r.u2();
        for (int j = 0; j < n; j++) {
            z.node(0); int s = r.u2(), e = r.u2(), h = r.u2(), t = r.u2();
            require(s < e, "empty/reversed exception range");
            c.rawCatches.add(new int[]{s, e, h, t});
            c.catches.add(map("start", c.index(s, false), "end", c.index(e, true), "handler", c.index(h, false),
                    "catch_type", t == 0 ? "<catch-all>" : cp.cls(t)));
        }
        c.attrs = attrs(r, cp, z); r.done("Code"); return c;
    }

    static final class Model {
        final String owner;
        final SortedMap<String, Object> scopes = new TreeMap<>();
        final SortedSet<String> skipped = new TreeSet<>();
        int attributeCount, annotationCount;
        Model(String owner) { this.owner = owner; }
        Object record() { return map("owner", owner, "selected_inventory", scopes, "selected_attribute_count", attributeCount,
                "selected_annotation_count", annotationCount, "skipped_non_type_attribute_names", skipped); }
    }
    static Model parse(byte[] data, String expectedOwner, String selection) {
        require(data.length <= MAX_CLASS, "class size limit"); ownerName(expectedOwner);
        Budget z = new Budget(); Reader r = new Reader(data);
        require(r.u4() == 0xcafebabeL, "bad class magic"); int minor = r.u2(), major = r.u2();
        require(major >= 52 && major <= 65 && minor == 0, "unsupported class version (supported: non-preview 52..65)");
        Cp cp = new Cp(r, z); int flags = r.u2(); require((flags & 0x8000) == 0, "module class unsupported");
        String owner = cp.cls(r.u2()); require(owner.equals(expectedOwner), "class owner differs from exact requested owner");
        int superIndex = r.u2(); if (superIndex != 0) ownerName(cp.cls(superIndex));
        int ni = r.u2(); for (int i = 0; i < ni; i++) ownerName(cp.cls(r.u2()));
        List<Context> contexts = new ArrayList<>();
        for (String kind : List.of("FIELD", "METHOD")) {
            int count = r.u2(); Set<String> keys = new HashSet<>();
            for (int i = 0; i < count; i++) {
                z.node(0); int access = r.u2(); String name = cp.u(r.u2()), desc = cp.u(r.u2());
                memberName(name, kind.equals("METHOD"));
                String key = kind + " " + name + " " + desc; require(keys.add(key), "duplicate member " + key);
                Context c = new Context(kind, key, access, desc, attrs(r, cp, z));
                if (kind.equals("METHOD")) {
                    int[] d = methodDescriptor(desc); c.parameterCount = d[0]; c.parameterSlots = d[1]; c.returnSlots = d[2];
                    require(c.parameterSlots + ((access & 8) == 0 ? 1 : 0) <= 255, "method parameter slot bound");
                    require(!name.equals("<init>") || ((access & 8) == 0 && c.returnSlots == 0), "invalid constructor");
                    require(!name.equals("<clinit>") || ((access & 8) != 0 && desc.equals("()V")), "invalid class initializer");
                } else fieldDescriptor(desc, false);
                contexts.add(c);
            }
        }
        Context cc = new Context("CLASS", "CLASS", flags, null, attrs(r, cp, z));
        cc.superIndex = superIndex; cc.interfaceCount = ni; contexts.add(0, cc); r.done("classfile");
        require(one(cc.attrs, "Record") == null && one(cc.attrs, "Module") == null, "record/module attribute scope unsupported");
        Attr bs = one(cc.attrs, "BootstrapMethods");
        if (bs != null) {
            Reader b = bs.read(); int count = b.u2(); List<int[]> list = new ArrayList<>();
            for (int i = 0; i < count; i++) {
                z.node(0); int handle = b.u2(), n = b.u2(); require(n <= b.left() / 2, "truncated bootstrap arguments");
                int[] entry = new int[n + 1]; entry[0] = handle;
                for (int j = 1; j <= n; j++) entry[j] = b.u2(); list.add(entry);
            }
            b.done("BootstrapMethods"); cp.bootstraps = list;
        }
        cp.validateAll();
        List<Context> complete = new ArrayList<>();
        for (Context c : contexts) {
            Attr signature = one(c.attrs, "Signature");
            if (signature != null) {
                Reader b = signature.read(); String s = cp.u(b.u2()); b.done("Signature"); c.bounds = Signature.parse(s, c.kind, z);
            }
            Attr exceptions = one(c.attrs, "Exceptions");
            if (exceptions != null) {
                require(c.kind.equals("METHOD"), "Exceptions in invalid context"); Reader b = exceptions.read();
                c.exceptionCount = b.u2(); for (int i = 0; i < c.exceptionCount; i++) ownerName(cp.cls(b.u2())); b.done("Exceptions");
            }
            Attr ca = one(c.attrs, "Code");
            if (c.kind.equals("METHOD")) {
                boolean needsCode = (c.access & (0x100 | 0x400)) == 0;
                require(needsCode == (ca != null), "missing/forbidden Code attribute");
            } else require(ca == null, "Code in invalid context");
            complete.add(c);
            if (ca != null) {
                c.code = code(ca, cp, z);
                require(c.code.maxLocals >= c.parameterSlots + ((c.access & 8) == 0 ? 1 : 0), "max_locals smaller than parameters");
                Context nested = new Context("CODE", "CODE" + c.key.substring(6), c.access, c.descriptor, c.code.attrs);
                nested.code = c.code; complete.add(nested);
            }
        }
        Model m = new Model(owner); boolean selected = false;
        for (Context c : complete) {
            Map<String, Object> values = new TreeMap<>(); int localAttrs = 0, localAnns = 0;
            for (String name : List.of(VISIBLE, INVISIBLE)) {
                Attr a = one(c.attrs, name);
                if (a != null) {
                    Reader b = a.read(); int n = b.u2(); List<Object> annotations = new ArrayList<>();
                    for (int i = 0; i < n; i++) annotations.add(typeAnnotation(b, cp, z, c, cc));
                    b.done(name); values.put(name, annotations); localAttrs++; localAnns += n;
                }
            }
            for (Attr a : c.attrs) if (!a.name.equals(VISIBLE) && !a.name.equals(INVISIBLE)) m.skipped.add(c.kind + ":" + a.name);
            if (selection.equals("all") || selection.equals(c.key)) {
                selected = true; Map<String, Object> scope = map("attributes", values);
                // A Code attribute containing annotations must have an equal symbolic instruction context.
                // This intentionally refuses to guess correspondences between changed instruction streams.
                if (c.kind.equals("CODE") && !values.isEmpty()) {
                    scope.put("instruction_context", c.code.canonical); scope.put("exception_table", c.code.catches);
                    scope.put("max_locals", c.code.maxLocals);
                }
                m.scopes.put(c.key, scope); m.attributeCount += localAttrs; m.annotationCount += localAnns;
            }
        }
        require(selected, "exact selection does not exist: " + selection); return m;
    }
    static Object typeAnnotation(Reader r, Cp cp, Budget z, Context c, Context cc) {
        z.node(0); int t = r.u1(); Map<String, Object> target = new TreeMap<>();
        target.put("target_type", String.format(Locale.ROOT, "0x%02x", t));
        switch (t) {
            case 0x00, 0x01 -> {
                require(c.kind.equals(t == 0 ? "CLASS" : "METHOD"), "type-parameter target in wrong context");
                int i = r.u1(); require(i < c.bounds.size(), "type_parameter_index out of bounds"); target.put("parameter", i);
            }
            case 0x10 -> {
                require(c.kind.equals("CLASS"), "supertype target in wrong context"); int i = r.u2();
                require(i == 65535 ? cc.superIndex != 0 && (cc.access & 0x200) == 0 : i < cc.interfaceCount, "supertype_index out of bounds/invalid superclass");
                target.put("supertype_index", i);
            }
            case 0x11, 0x12 -> {
                require(c.kind.equals(t == 0x11 ? "CLASS" : "METHOD"), "bound target in wrong context");
                int i = r.u1(), j = r.u1(); require(i < c.bounds.size() && c.bounds.get(i).contains(j), "type-parameter bound index out of bounds/absent class bound");
                target.put("parameter", i); target.put("bound", j);
            }
            case 0x13 -> require(c.kind.equals("FIELD"), "field target in wrong context");
            case 0x14 -> require(c.kind.equals("METHOD") && !c.key.startsWith("METHOD <clinit> "), "return target in wrong context");
            case 0x15 -> require(c.kind.equals("METHOD") && (c.access & 8) == 0, "receiver target on static/non-method context");
            case 0x16 -> {
                require(c.kind.equals("METHOD"), "formal parameter target in wrong context"); int i = r.u1();
                require(i < c.parameterCount, "formal_parameter_index out of bounds"); target.put("parameter", i);
            }
            case 0x17 -> {
                require(c.kind.equals("METHOD"), "throws target in wrong context"); int i = r.u2();
                require(i < c.exceptionCount, "throws_type_index out of bounds"); target.put("throws_index", i);
            }
            case 0x40, 0x41 -> {
                require(c.kind.equals("CODE"), "local-variable target outside Code"); int n = r.u2(); List<Object> ranges = new ArrayList<>();
                for (int j = 0; j < n; j++) {
                    z.node(0); int start = r.u2(), length = r.u2(), slot = r.u2(); long end = (long)start + length;
                    require(end <= c.code.length, "local-variable range overflow/out of bounds"); c.code.local(slot, 1);
                    ranges.add(map("start", c.code.index(start, false), "end", c.code.index((int)end, true), "slot", slot));
                }
                target.put("ranges", ranges);
            }
            case 0x42 -> {
                require(c.kind.equals("CODE"), "exception target outside Code"); target.put("exception", c.code.catchTarget(r.u2()));
            }
            case 0x43, 0x44, 0x45, 0x46, 0x47, 0x48, 0x49, 0x4a, 0x4b -> {
                require(c.kind.equals("CODE"), "offset/type-argument target outside Code"); int offset = r.u2();
                int opcode = c.code.opcode(offset);
                if (t == 0x43) require(opcode == 193, "instanceof target opcode");
                if (t == 0x44) require(opcode == 187 || opcode == 188 || opcode == 189 || opcode == 197, "new target opcode");
                if (t == 0x45 || t == 0x46) require(opcode == 186, "reference target opcode");
                // 0x48/0x49 may point at the FIRST instruction of the invocation expression:
                // javac17 emits NEW for generic allocation and ALOAD_0 for this.<@A T>m().
                // Reference type arguments (0x4a/0x4b) may likewise begin at qualifier
                // evaluation (ALOAD_0 for this::<@A T>m). Casts may be erased/no-op,
                // numeric, or intersection casts. These targets are boundary-validated,
                // without inventing opcode/linkage rules.
                target.put("instruction", c.code.index(offset, false));
                if (t >= 0x47) target.put("type_argument_index", r.u1());
            }
            default -> throw new Invalid("invalid/reserved target_type: " + t);
        }
        int n = r.u1(); List<Object> path = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            z.node(0); int kind = r.u1(), argument = r.u1();
            require(kind <= 3 && (kind == 3 || argument == 0), "invalid type_path kind/argument"); path.add(List.of(kind, argument));
        }
        return map("target", target, "type_path", path, "annotation", annotation(r, cp, z, 0));
    }
    static Object annotation(Reader r, Cp cp, Budget z, int depth) {
        z.node(depth); String type = cp.u(r.u2());
        require(type.startsWith("L"), "annotation type must be object descriptor"); fieldDescriptor(type, false);
        int n = r.u2(); Map<String, Object> pairs = new TreeMap<>();
        for (int i = 0; i < n; i++) {
            String name = cp.u(r.u2()); memberName(name, false); require(!pairs.containsKey(name), "duplicate annotation element name");
            pairs.put(name, element(r, cp, z, depth + 1));
        }
        return map("type", type, "elements", pairs);
    }
    static Object element(Reader r, Cp cp, Budget z, int depth) {
        z.node(depth); char tag = (char)r.u1(); Object value;
        switch (tag) {
            case 'B', 'C', 'I', 'S', 'Z' -> {
                int i = r.u2(); cp.is(i, 3); int v = (int)cp.bits[i];
                require(tag != 'B' || v >= -128 && v <= 127, "byte annotation value out of bounds");
                require(tag != 'C' || v >= 0 && v <= 65535, "char annotation value out of bounds");
                require(tag != 'S' || v >= -32768 && v <= 32767, "short annotation value out of bounds");
                require(tag != 'Z' || v == 0 || v == 1, "boolean annotation value out of bounds"); value = cp.sym(i);
            }
            case 'D', 'F', 'J' -> { int i = r.u2(); cp.is(i, tag == 'D' ? 6 : tag == 'F' ? 4 : 5); value = cp.sym(i); }
            case 's' -> value = cp.u(r.u2()); // JVMS annotation strings reference CONSTANT_Utf8, not CONSTANT_String.
            case 'e' -> {
                String type = cp.u(r.u2()), name = cp.u(r.u2());
                require(type.startsWith("L"), "enum type must be object descriptor"); fieldDescriptor(type, false); memberName(name, false);
                value = map("type", type, "name", name);
            }
            case 'c' -> { String type = cp.u(r.u2()); fieldDescriptor(type, true); value = type; }
            case '@' -> value = annotation(r, cp, z, depth + 1);
            case '[' -> {
                int n = r.u2(); List<Object> values = new ArrayList<>();
                for (int i = 0; i < n; i++) values.add(element(r, cp, z, depth + 1)); value = values;
            }
            default -> throw new Invalid("invalid annotation element_value tag: " + (int)tag);
        }
        return map("tag", String.valueOf(tag), "value", value);
    }

    static Map<String, Object> compare(byte[] left, byte[] right, String owner, String selection) {
        Map<String, Object> result = map("schema", "type-annotations-v4", "class_owner", owner, "selection", selection,
                "strict_match_proven", false, "runtime", false, "whole", false, "target_classes_loaded_or_executed", false,
                "annotation_equal", false, "status", "UNRESOLVED");
        List<Object> errors = new ArrayList<>(); Model a = null, b = null;
        try { a = parse(left, owner, selection); result.put("original", a.record()); }
        catch (Invalid e) { errors.add(map("side", "original", "reason", e.getMessage())); }
        try { b = parse(right, owner, selection); result.put("generated", b.record()); }
        catch (Invalid e) { errors.add(map("side", "generated", "reason", e.getMessage())); }
        result.put("errors", errors); List<Object> differences = new ArrayList<>();
        if (a != null && b != null) {
            try { diff("selected_inventory", a.scopes, b.scopes, differences, new Budget(), 0); }
            catch (Invalid e) {
                errors.add(map("side", "comparison", "reason", e.getMessage()));
                result.put("entire_selected_inventory_parsed", true); result.put("differences", differences); return result;
            }
            boolean same = differences.isEmpty(); result.put("annotation_equal", same);
            result.put("status", same ? "SUPPLEMENTAL_ANNOTATION_EQUAL" : "ANNOTATION_DIFFERENT");
            result.put("entire_selected_inventory_parsed", true);
            result.put("both_selected_attribute_inventories_empty", a.attributeCount == 0 && b.attributeCount == 0);
        } else result.put("entire_selected_inventory_parsed", false);
        result.put("differences", differences); return result;
    }
    static void diff(String path, Object a, Object b, List<Object> out, Budget z, int depth) {
        z.node(depth);
        if (Objects.equals(a, b)) return;
        if (a instanceof Map<?, ?> ma && b instanceof Map<?, ?> mb) {
            Set<String> keys = new TreeSet<>(); for (Object k : ma.keySet()) keys.add((String)k); for (Object k : mb.keySet()) keys.add((String)k);
            for (String k : keys) {
                if (!ma.containsKey(k) || !mb.containsKey(k)) out.add(map("path", path + "/" + k, "original_present", ma.containsKey(k), "generated_present", mb.containsKey(k), "original", ma.get(k), "generated", mb.get(k)));
                else diff(path + "/" + k, ma.get(k), mb.get(k), out, z, depth + 1);
            }
        } else if (a instanceof List<?> la && b instanceof List<?> lb) {
            if (la.size() != lb.size()) out.add(map("path", path + "/length", "original", la.size(), "generated", lb.size()));
            for (int i = 0; i < Math.max(la.size(), lb.size()); i++) {
                if (i >= la.size() || i >= lb.size()) out.add(map("path", path + "/" + i, "original", i < la.size() ? la.get(i) : null, "generated", i < lb.size() ? lb.get(i) : null));
                else diff(path + "/" + i, la.get(i), lb.get(i), out, z, depth + 1);
            }
        } else out.add(map("path", path, "original", a, "generated", b));
    }
    static Map<String, Object> map(Object... kv) {
        Map<String, Object> m = new LinkedHashMap<>();
        for (int i = 0; i < kv.length; i += 2) m.put((String)kv[i], kv[i + 1]); return m;
    }
    static String quote(String s) {
        StringBuilder b = new StringBuilder("\"");
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '"' || c == '\\') b.append('\\').append(c);
            else if (c < 32 || Character.isSurrogate(c)) b.append(String.format(Locale.ROOT, "\\u%04x", (int)c));
            else b.append(c);
        }
        return b.append('"').toString();
    }
    static String json(Object o) {
        if (o == null) return "null";
        if (o instanceof String s) return quote(s);
        if (o instanceof Number || o instanceof Boolean) return o.toString();
        StringBuilder b = new StringBuilder();
        if (o instanceof Map<?, ?> m) {
            b.append('{'); List<String> keys = new ArrayList<>(); for (Object k : m.keySet()) keys.add((String)k); Collections.sort(keys);
            for (String k : keys) { if (b.length() > 1) b.append(','); b.append(quote(k)).append(':').append(json(m.get(k))); }
            return b.append('}').toString();
        }
        if (o instanceof Iterable<?> a) {
            b.append('['); for (Object v : a) { if (b.length() > 1) b.append(','); b.append(json(v)); } return b.append(']').toString();
        }
        throw new IllegalArgumentException("not JSON: " + o.getClass());
    }
    static String sha(byte[] data) {
        try { return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(data)); }
        catch (NoSuchAlgorithmException e) { throw new AssertionError(e); }
    }
    static String shaFile(Path p) throws IOException {
        try (InputStream in = Files.newInputStream(p)) {
            MessageDigest d = MessageDigest.getInstance("SHA-256"); byte[] buf = new byte[65536]; int n;
            while ((n = in.read(buf)) != -1) d.update(buf, 0, n); return HexFormat.of().formatHex(d.digest());
        } catch (NoSuchAlgorithmException e) { throw new AssertionError(e); }
    }
    static byte[] bounded(InputStream in) throws IOException {
        byte[] b = in.readNBytes(MAX_CLASS + 1); require(b.length <= MAX_CLASS, "class size limit"); return b;
    }
    static Object fileRecord(Path p) throws IOException { return map("path", p.toString().replace('\\', '/'), "sha256", shaFile(p), "bytes", Files.size(p)); }
    public static void main(String[] args) throws Exception {
        Map<String, String> options = new HashMap<>();
        Set<String> known = Set.of("original-jar", "generated", "owner", "selection", "source", "tool-source", "report", "strict-report");
        require(args.length % 2 == 0, "expected --key value arguments");
        for (int i = 0; i < args.length; i += 2) {
            require(args[i].startsWith("--"), "expected --key"); String k = args[i].substring(2);
            require(known.contains(k) && options.putIfAbsent(k, args[i + 1]) == null, "unknown/duplicate option " + k);
        }
        for (String k : known) if (!k.equals("strict-report")) require(options.containsKey(k), "missing --" + k);
        Path jar = Path.of(options.get("original-jar")), generated = Path.of(options.get("generated"));
        String owner = options.get("owner"), selection = options.get("selection"); ownerName(owner);
        Path report = Path.of(options.get("report")); Map<String, Object> result;
        Map<String, Object> inputs = map("original_jar", fileRecord(jar), "generated_class", fileRecord(generated),
                "recovered_source_provenance_only_not_recompiled", fileRecord(Path.of(options.get("source"))),
                "tool_source", fileRecord(Path.of(options.get("tool-source"))), "original_entry", owner + ".class");
        if (options.containsKey("strict-report")) inputs.put("existing_strict_report_unchanged", fileRecord(Path.of(options.get("strict-report"))));
        try (JarFile jf = new JarFile(jar.toFile(), false)) {
            JarEntry entry = null; Enumeration<JarEntry> entries = jf.entries();
            while (entries.hasMoreElements()) { JarEntry e = entries.nextElement(); if (e.getName().equals(owner + ".class")) { require(entry == null, "duplicate exact JAR class entry"); entry = e; } }
            require(entry != null && !entry.isDirectory(), "missing original class entry");
            byte[] left, right;
            try (InputStream in = jf.getInputStream(entry)) { left = bounded(in); }
            try (InputStream in = Files.newInputStream(generated)) { right = bounded(in); }
            inputs.put("original_class_sha256", sha(left)); inputs.put("generated_class_sha256", sha(right));
            result = compare(left, right, owner, selection);
        } catch (Invalid | IOException e) {
            result = map("schema", "type-annotations-v4", "class_owner", owner, "selection", selection, "status", "UNRESOLVED",
                    "annotation_equal", false, "entire_selected_inventory_parsed", false, "strict_match_proven", false, "runtime", false,
                    "whole", false, "target_classes_loaded_or_executed", false, "errors", List.of(e.toString()), "differences", List.of());
        }
        List<Object> binaries = new ArrayList<>();
        Path location = Path.of(TypeAnnotationAudit.class.getProtectionDomain().getCodeSource().getLocation().toURI());
        if (Files.isDirectory(location)) {
            try (var paths = Files.list(location)) {
                for (Path p : paths.filter(p -> p.getFileName().toString().matches("TypeAnnotationAudit(?:\\$.*)?\\.class")).sorted().toList()) binaries.add(fileRecord(p));
            }
        } else binaries.add(fileRecord(location));
        inputs.put("running_tool_binaries", binaries); result.put("inputs", inputs);
        result.put("java_runtime", System.getProperty("java.runtime.version")); result.put("java_home", System.getProperty("java.home"));
        result.put("existing_strict_status", "not reevaluated; UNRESOLVED is never promoted by this supplemental tool");
        result.put("limits", List.of("Only selected RuntimeVisibleTypeAnnotations/RuntimeInvisibleTypeAnnotations inventories; absent and empty attributes remain distinct.",
                "All class/field/method/Code type-annotation payloads are parsed, even outside the exact selection; unknown non-type attributes are bounded and skipped, not verified.",
                "Type paths are validated structurally. External generic arities, erased cast/intersection ordinals, annotation declarations, retention, and type-flow are not resolved.",
                "Code annotation comparison requires equal symbolic instruction streams, exception tables and max_locals; no alignment is guessed across changed code.",
                "Instruction encoding differences ldc/ldc_w, goto/goto_w, compact/wide locals and switch padding normalize to instruction indices; actual nops are retained.",
                "Non-preview class versions 52..65 only. Modules, records, jsr/ret, cyclic/bootstrap expansion or depth-budget excess fail closed.",
                "Limits: class 16MiB, attribute 8MiB, code 65535 bytes, nodes 250000, nesting 64, symbol 1MiB, aggregate symbols 16MiB.",
                "This does not prove valid JVM type flow, source identity, strict class parity, runtime behavior or whole-JAR parity; it never loads target classes."));
        Files.createDirectories(report.toAbsolutePath().getParent()); Files.writeString(report, json(result) + "\n");
        System.out.println(json(map("report", report.toString(), "status", result.get("status"), "annotation_equal", result.get("annotation_equal"),
                "strict_match_proven", false, "runtime", false, "whole", false)));
    }
}
