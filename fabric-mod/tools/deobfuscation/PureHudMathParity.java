import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;
import java.util.zip.ZipFile;

/**
 * Offline, closed-world numerical evidence. Target classfiles are DATA ONLY.
 * No ClassLoader, reflection, MethodHandle, JNI, client calls or dependency lookup.
 * This is deliberately NOT a JVM verifier or a general JVM implementation.
 * Java 17+ is required for always-strict float/double expressions (JEP 306).
 */
public final class PureHudMathParity {
    static final String V = "com/moonsworth/lunar/client/util/IROHHIRHRCOOHRHIOOCRHCHHIIRRII";
    static final String S = "com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOOIOHCCCRHHIIRHHIORRIOIRORICO";
    static final String NORMALIZE = "OCHCCCRIRRRHHCOHHRCOIORRHHHROO";
    static final String CANDIDATE = "decompiled/roundtrip-candidates/hud-math-parity-v4";
    static final String BUILD = "fabric-mod/build/deobfuscation/roundtrip-agent-hud-math-parity-v4";
    static final String SOURCE = "fabric-mod/tools/deobfuscation/PureHudMathParity.java";
    static final String VBASE = "decompiled/roundtrip-candidates/hud-editor-v3";
    static final String SBASE = "decompiled/roundtrip-candidates/hud-editor-v2";
    static final int MAX_FILE = 65536, MAX_CODE = 512, MAX_LOCALS = 16, MAX_STACK = 16;
    static final int MAX_STEPS = 256, MAX_WRITES = 64, MAX_DEPTH = 4, MAX_FIELDS = 6;
    static final long SEED = 0x4855444d41544834L;
    static final String[] SIZE_FIELDS = {"CRCIHCHCCCHOOOOOIOCHIHOHCCOOCO", "height",
        "ROOIHORICHHCHCHHIRCRHCCCCCCCOC", "minWidth", "width", "maxWidth"};
    static final String[] GETTERS = {"IRIIRCHIRCRHHOHOIRROCIOHIRHOCR", "getHeight",
        "HOICRHCCRIHCIRCRRHRRHCRHIOIOIC", "COOHOHORCCRRCRHIHCIIRIRCOIORII", "getWidth", "getMaxWidth"};
    static final String[] SETTERS = {"RIHCHRHCOIHIIOIRIHOROCOCCCROHH", "setHeight",
        "COCOIIIHIRCIHIRRROHHRIRIHHOOCR", "setMinWidth", "setWidth", "setMaxWidth"};

    record Ref(int tag, String owner, String name, String desc) {
        String key() { return name + desc; }
        public String toString() { return owner + "." + name + desc; }
    }
    static final class Pool {
        final int[] tags; final Object[] vals;
        Pool(int count) { tags = new int[count]; vals = new Object[count]; }
        void tag(int i, int t) { need(i > 0 && i < tags.length && tags[i] == t, "constant-pool tag/index"); }
        String utf(int i) { tag(i, 1); return (String) vals[i]; }
        String owner(int i) { tag(i, 7); return utf((Integer) vals[i]); }
        Ref ref(int i) {
            need(i > 0 && i < tags.length && (tags[i] == 9 || tags[i] == 10), "member ref tag/index");
            int[] r = (int[]) vals[i]; tag(r[1], 12); int[] nt = (int[]) vals[r[1]];
            return new Ref(tags[i], owner(r[0]), utf(nt[0]), utf(nt[1]));
        }
        Val literal(int i, boolean wide) {
            need(i > 0 && i < tags.length, "literal index");
            if (wide) { tag(i, 6); return new Val('D', (Long) vals[i]); }
            need(tags[i] == 3 || tags[i] == 4, "only int/float ldc literals");
            return new Val(tags[i] == 3 ? 'I' : 'F', Integer.toUnsignedLong((Integer) vals[i]));
        }
    }
    record Field(String name, String desc, int access) {}
    record Method(String name, String desc, int access, int stack, int locals, byte[] code, int handlers) {
        String key() { return name + desc; }
    }
    record Model(String owner, String parent, int access, int interfaces, Pool pool,
                 Map<String, Field> fields, Map<String, Method> methods) {}
    record Ins(int pc, int op, int arg, int length) {}
    record Val(char type, long bits) {
        static Val i(int x) { return new Val('I', Integer.toUnsignedLong(x)); }
        static Val f(float x) { return fbits(Float.floatToRawIntBits(x)); }
        static Val fbits(int x) { return new Val('F', Integer.toUnsignedLong(x)); }
        static Val d(double x) { return new Val('D', Double.doubleToRawLongBits(x)); }
        int i() { need(type == 'I', "runtime int type"); return (int) bits; }
        float f() { need(type == 'F', "runtime float type"); return Float.intBitsToFloat((int) bits); }
        double d() { need(type == 'D', "runtime double type"); return Double.longBitsToDouble(bits); }
        String encoded() {
            return switch (type) {
                case 'I' -> "I:" + (int) bits + ":" + String.format(Locale.ROOT, "%08x", (int) bits);
                case 'F' -> "F:" + String.format(Locale.ROOT, "%08x", (int) bits);
                case 'D' -> "D:" + String.format(Locale.ROOT, "%016x", bits);
                case 'R' -> "isolated-receiver"; case 'V' -> "void";
                default -> throw new Refused("bad value type");
            };
        }
    }
    static final Val RECEIVER = new Val('R', 0), VOID = new Val('V', 0);
    static final class Refused extends RuntimeException { Refused(String m) { super(m); } }
    static final class Limit extends RuntimeException { Limit(String m) { super(m); } }
    static void need(boolean b, String m) { if (!b) throw new Refused(m); }
    static String sha(byte[] b) throws Exception {
        return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(b));
    }
    static String hashFile(Path p) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        try (InputStream in = Files.newInputStream(p)) {
            byte[] b = new byte[65536]; for (int n; (n = in.read(b)) != -1;) md.update(b, 0, n);
        }
        return HexFormat.of().formatHex(md.digest());
    }
    static byte[] bounded(InputStream in) throws IOException {
        byte[] b = in.readNBytes(MAX_FILE + 1); need(b.length <= MAX_FILE, "classfile byte budget"); return b;
    }
    static byte[] fileBytes(Path p) throws IOException {
        try (InputStream in = Files.newInputStream(p)) { return bounded(in); }
    }
    static void skip(DataInputStream in, int n) throws IOException {
        need(n >= 0 && n <= MAX_FILE && n <= in.available(), "attribute bounds"); in.skipNBytes(n);
    }
    static int count(DataInputStream in, int max) throws IOException {
        int n = in.readUnsignedShort(); need(n <= max, "count budget"); return n;
    }
    static Model parse(byte[] bytes) throws IOException {
        need(bytes.length <= MAX_FILE, "classfile byte budget");
        DataInputStream in = new DataInputStream(new ByteArrayInputStream(bytes));
        need(in.readInt() == 0xcafebabe, "classfile magic");
        need(in.readUnsignedShort() == 0 && in.readUnsignedShort() == 61, "only non-preview Java17 classfiles");
        int n = count(in, 512); need(n > 0, "empty constant pool"); Pool p = new Pool(n);
        for (int i = 1; i < n; i++) {
            int t = in.readUnsignedByte(); p.tags[i] = t;
            p.vals[i] = switch (t) {
                case 1 -> in.readUTF(); case 3, 4 -> in.readInt(); case 5, 6 -> in.readLong();
                case 7, 8, 16, 19, 20 -> in.readUnsignedShort();
                case 9, 10, 11, 12, 17, 18 -> new int[]{in.readUnsignedShort(), in.readUnsignedShort()};
                case 15 -> new int[]{in.readUnsignedByte(), in.readUnsignedShort()};
                default -> throw new Refused("unknown constant-pool tag " + t);
            };
            if (t == 5 || t == 6) { need(i + 1 < n, "wide constant bounds"); i++; }
        }
        int access = in.readUnsignedShort(); String owner = p.owner(in.readUnsignedShort());
        String parent = p.owner(in.readUnsignedShort()); int interfaces = count(in, 16);
        for (int i = 0; i < interfaces; i++) p.owner(in.readUnsignedShort());
        Map<String, Field> fields = new LinkedHashMap<>();
        for (int i = 0, nf = count(in, 64); i < nf; i++) {
            int fa = in.readUnsignedShort(); String fn = p.utf(in.readUnsignedShort()), fd = p.utf(in.readUnsignedShort());
            need(fields.put(fn, new Field(fn, fd, fa)) == null, "duplicate field");
            for (int a = 0, na = count(in, 64); a < na; a++) { p.utf(in.readUnsignedShort()); skip(in, in.readInt()); }
        }
        Map<String, Method> methods = new LinkedHashMap<>();
        for (int i = 0, nm = count(in, 64); i < nm; i++) {
            int ma = in.readUnsignedShort(); String mn = p.utf(in.readUnsignedShort()), md = p.utf(in.readUnsignedShort());
            int stack = -1, locals = -1, handlers = -1; byte[] code = null;
            for (int a = 0, na = count(in, 64); a < na; a++) {
                String an = p.utf(in.readUnsignedShort()); int len = in.readInt();
                need(len >= 0 && len <= MAX_FILE && len <= in.available(), "method attribute bounds");
                byte[] attr = in.readNBytes(len);
                if (!an.equals("Code")) continue;
                need(code == null, "duplicate Code");
                DataInputStream ci = new DataInputStream(new ByteArrayInputStream(attr));
                stack = ci.readUnsignedShort(); locals = ci.readUnsignedShort(); int cl = ci.readInt();
                need(cl > 0 && cl <= MAX_FILE && cl <= ci.available(), "Code bounds"); code = ci.readNBytes(cl);
                handlers = count(ci, 64); skip(ci, handlers * 8);
                for (int j = 0, nc = count(ci, 64); j < nc; j++) { p.utf(ci.readUnsignedShort()); skip(ci, ci.readInt()); }
                need(ci.available() == 0, "Code trailing bytes");
            }
            Method method = new Method(mn, md, ma, stack, locals, code, handlers);
            need(methods.put(method.key(), method) == null, "duplicate method");
        }
        for (int a = 0, na = count(in, 64); a < na; a++) { p.utf(in.readUnsignedShort()); skip(in, in.readInt()); }
        need(in.available() == 0, "classfile trailing bytes");
        return new Model(owner, parent, access, interfaces, p, fields, methods);
    }
    static Set<String> allowlist(String owner) {
        Set<String> keys = new LinkedHashSet<>();
        if (owner.equals(V)) {
            Collections.addAll(keys, "<init>()V", "<init>(FF)V", "set(FF)V", NORMALIZE + "()L" + V + ";");
        } else if (owner.equals(S)) {
            keys.add("<init>(IIIIII)V");
            for (String g : GETTERS) keys.add(g + "()I");
            for (String s : SETTERS) keys.add(s + "(I)V");
            keys.add("hashCode()I");
        } else throw new Refused("owner outside two-class allowlist");
        return keys;
    }
    static char[] params(String d) {
        need(d.startsWith("("), "descriptor opening"); List<Character> out = new ArrayList<>(); int i = 1;
        while (i < d.length() && d.charAt(i) != ')') {
            char c = d.charAt(i++); need(c == 'I' || c == 'F' || c == 'D', "only primitive I/F/D parameters");
            out.add(c);
        }
        need(i < d.length() && d.charAt(i) == ')', "descriptor closing");
        char[] chars = new char[out.size()]; for (int j = 0; j < chars.length; j++) chars[j] = out.get(j); return chars;
    }
    static char result(String d, String owner) {
        int i = d.indexOf(')'); need(i >= 0, "return descriptor"); String r = d.substring(i + 1);
        if (r.equals("L" + owner + ";")) return 'R';
        need(r.length() == 1 && "IFDV".indexOf(r.charAt(0)) >= 0, "unsupported result descriptor"); return r.charAt(0);
    }
    static int u(byte[] b, int p) { need(p >= 0 && p < b.length, "truncated instruction"); return b[p] & 255; }
    static int u2(byte[] b, int p) { return (u(b, p) << 8) | u(b, p + 1); }
    static boolean branch(int op) { return op >= 0x99 && op <= 0xa4 || op == 0xa7; }
    static boolean terminal(int op) { return op >= 0xac && op <= 0xb1; }
    static List<Ins> decode(byte[] b) {
        need(b != null && b.length > 0 && b.length <= MAX_CODE, "instruction/code budget");
        List<Ins> out = new ArrayList<>();
        for (int pc = 0; pc < b.length;) {
            int op = u(b, pc), len = 1, arg = 0;
            if (op >= 0x02 && op <= 0x08 || op >= 0x0b && op <= 0x0f || op == 0 ||
                op >= 0x1a && op <= 0x1d || op >= 0x22 && op <= 0x2d ||
                op >= 0x3b && op <= 0x3e || op >= 0x43 && op <= 0x4e || op == 0x59 ||
                Set.of(0x60,0x62,0x63,0x64,0x66,0x67,0x68,0x6a,0x6b,0x6c,0x6e,0x6f,
                    0x70,0x72,0x73,0x74,0x76,0x77,0x78,0x7a,0x7c,0x7e,0x80,0x82,
                    0x86,0x87,0x8b,0x8d,0x8e,0x90,0x91,0x92,0x93,0x95,0x96,0x97,0x98,
                    0xac,0xae,0xaf,0xb0,0xb1).contains(op)) {
                // Explicit category-1 dup only; no long, array, monitor, allocation or exception opcodes.
            } else if (Set.of(0x10,0x12,0x15,0x17,0x18,0x19,0x36,0x38,0x39,0x3a).contains(op)) {
                len = 2; arg = u(b, pc + 1); if (op == 0x10) arg = (byte) arg;
            } else if (op == 0x11 || op == 0x13 || op == 0x14 || branch(op) ||
                       Set.of(0xb4,0xb5,0xb6,0xb7,0xb8).contains(op)) {
                len = 3; arg = u2(b, pc + 1); if (op == 0x11 || branch(op)) arg = (short) arg;
            } else throw new Refused("unsupported opcode 0x" + Integer.toHexString(op) + " at " + pc);
            out.add(new Ins(pc, op, arg, len)); pc += len;
        }
        return out;
    }
    static int local(Ins i) {
        int op = i.op;
        if (op >= 0x1a && op <= 0x1d) return op - 0x1a;
        if (op >= 0x22 && op <= 0x25) return op - 0x22;
        if (op >= 0x26 && op <= 0x29) return op - 0x26;
        if (op >= 0x2a && op <= 0x2d) return op - 0x2a;
        if (op >= 0x3b && op <= 0x3e) return op - 0x3b;
        if (op >= 0x43 && op <= 0x46) return op - 0x43;
        if (op >= 0x47 && op <= 0x4a) return op - 0x47;
        if (op >= 0x4b && op <= 0x4e) return op - 0x4b;
        return i.arg;
    }
    static char loadType(int op) {
        if (op == 0x15 || op >= 0x1a && op <= 0x1d) return 'I';
        if (op == 0x17 || op >= 0x22 && op <= 0x25) return 'F';
        if (op == 0x18 || op >= 0x26 && op <= 0x29) return 'D';
        if (op == 0x19 || op >= 0x2a && op <= 0x2d) return 'R'; return 0;
    }
    static char storeType(int op) {
        if (op == 0x36 || op >= 0x3b && op <= 0x3e) return 'I';
        if (op == 0x38 || op >= 0x43 && op <= 0x46) return 'F';
        if (op == 0x39 || op >= 0x47 && op <= 0x4a) return 'D';
        if (op == 0x3a || op >= 0x4b && op <= 0x4e) return 'R'; return 0;
    }
    static String arithmeticTypes(int op) {
        return switch (op) {
            case 0x60,0x64,0x68,0x6c,0x70,0x78,0x7a,0x7c,0x7e,0x80,0x82 -> "III";
            case 0x62,0x66,0x6a,0x6e,0x72 -> "FFF";
            case 0x63,0x67,0x6b,0x6f,0x73 -> "DDD";
            case 0x74,0x91,0x92,0x93 -> "II"; case 0x76 -> "FF"; case 0x77 -> "DD";
            case 0x86 -> "IF"; case 0x87 -> "ID"; case 0x8b -> "FI"; case 0x8d -> "FD";
            case 0x8e -> "DI"; case 0x90 -> "DF";
            case 0x95,0x96 -> "FFI"; case 0x97,0x98 -> "DDI"; default -> "";
        };
    }
    static boolean getter(String key) { for (String s : GETTERS) if ((s + "()I").equals(key)) return true; return false; }
    static final class Types {
        final char[] locals; final List<Character> stack;
        Types(int n) { locals = new char[n]; Arrays.fill(locals, '?'); stack = new ArrayList<>(); }
        Types(Types x) { locals = x.locals.clone(); stack = new ArrayList<>(x.stack); }
        void push(char c) { stack.add(c); }
        char pop() { need(!stack.isEmpty(), "preflight stack underflow"); return stack.remove(stack.size()-1); }
        void pop(char c) { need(pop() == c, "preflight stack type " + c); }
        void put(int n, char c) {
            need(n >= 0 && n < locals.length && (c != 'D' || n + 1 < locals.length), "local bounds");
            // Restrict overlapping category-2 lifetimes instead of approximating their verifier lattice.
            need(locals[n] != '_' && (locals[n] != 'D' || c == 'D'), "overlapping category-2 local");
            if (c == 'D') need(locals[n+1] == '?' || locals[n+1] == '_', "overlapping category-2 local");
            locals[n] = c; if (c == 'D') locals[n+1] = '_';
        }
        void get(int n, char c) {
            need(n >= 0 && n < locals.length && locals[n] == c, "uninitialized/wrong local");
            if (c == 'D') need(n + 1 < locals.length && locals[n+1] == '_', "double local tail");
        }
        int words() { int n = 0; for (char c : stack) n += c == 'D' ? 2 : 1; return n; }
        boolean same(Types b) { return Arrays.equals(locals, b.locals) && stack.equals(b.stack); }
    }
    record Prepared(Method method, List<Ins> instructions, Map<Integer, Ins> byPc) {}
    static final class Plan {
        final Model model; final Map<String, Prepared> methods = new LinkedHashMap<>();
        Plan(Model model) { this.model = model; }
    }
    static Prepared preflight(Model m, Method method, Set<String> keys) {
        need(method != null, "missing selected method");
        need((method.access & ~5) == 0 && (method.access == 1 || method.access == 4), "only ordinary instance methods");
        need(method.handlers == 0, "exception handlers unsupported");
        need(method.locals >= 1 && method.locals <= MAX_LOCALS && method.stack >= 0 && method.stack <= MAX_STACK,
            "declared locals/stack budget");
        char[] args = params(method.desc); char ret = result(method.desc, m.owner);
        List<Ins> ins = decode(method.code); Map<Integer, Ins> byPc = new LinkedHashMap<>();
        for (Ins i : ins) byPc.put(i.pc, i);
        boolean ctor = method.name.equals("<init>"); int ctors = 0;
        for (Ins i : ins) {
            int op = i.op;
            // This pass examines EVERY instruction, including unreachable instructions, before execution.
            if (branch(op)) {
                need(!ctor, "constructor control flow unsupported");
                need(byPc.containsKey(i.pc + i.arg), "branch target is not instruction boundary");
            }
            if (op == 0x12 || op == 0x13 || op == 0x14) m.pool.literal(i.arg, op == 0x14);
            if (op == 0xb4 || op == 0xb5) {
                Ref r = m.pool.ref(i.arg); Field f = m.fields.get(r.name);
                need(r.tag == 9 && r.owner.equals(m.owner) && f != null && f.desc.equals(r.desc) &&
                    (r.desc.equals("I") || r.desc.equals("F")) && (f.access & (8 | 16 | 64)) == 0,
                    "field owner/type/access outside isolated receiver");
            }
            if (op == 0xb6 || op == 0xb7 || op == 0xb8) {
                Ref r = m.pool.ref(i.arg); need(r.tag == 10, "only Methodref invokes");
                if (op == 0xb8) {
                    need(!ctor && r.owner.equals("java/lang/Math") && r.name.equals("sqrt") && r.desc.equals("(D)D"),
                        "external/static invocation refused");
                } else if (op == 0xb7) {
                    need(ctor && i.pc == 1 && ins.get(0).op == 0x2a && ret == 'V' &&
                        r.owner.equals("java/lang/Object") && r.name.equals("<init>") && r.desc.equals("()V"),
                        "only constructor-prefix Object.<init>()V supported"); ctors++;
                } else {
                    need(!ctor && m.owner.equals(S) && r.owner.equals(S) && getter(r.key()) && keys.contains(r.key()),
                        "only explicitly selected same-receiver size getters may be invoked");
                    Method g = m.methods.get(r.key()); need(g != null && g.code != null, "missing getter");
                    List<Ins> gi = decode(g.code);
                    need(gi.size() == 3 && gi.get(0).op == 0x2a && gi.get(1).op == 0xb4 && gi.get(2).op == 0xac,
                        "invoked getter must have exact aload_0/getfield/ireturn grammar");
                }
            }
        }
        need(!ctor || ctors == 1, "constructor requires exactly one strict Object prefix");
        Types initial = new Types(method.locals); initial.put(0, 'R'); int slot = 1;
        for (char c : args) { initial.put(slot, c); slot += c == 'D' ? 2 : 1; }
        Map<Integer, Types> seen = new HashMap<>(); ArrayDeque<Integer> queue = new ArrayDeque<>();
        seen.put(0, initial); queue.add(0); int visits = 0;
        while (!queue.isEmpty()) {
            need(++visits <= MAX_CODE, "preflight state budget"); int pc = queue.remove();
            Ins i = byPc.get(pc); need(i != null, "flow leaves Code"); Types t = new Types(seen.get(pc)); int op = i.op;
            char lt = loadType(op), st = storeType(op); String ar = arithmeticTypes(op);
            if (lt != 0) { t.get(local(i), lt); t.push(lt); }
            else if (st != 0) { t.pop(st); t.put(local(i), st); }
            else if (op >= 0x02 && op <= 0x08 || op == 0x10 || op == 0x11) t.push('I');
            else if (op >= 0x0b && op <= 0x0d) t.push('F');
            else if (op == 0x0e || op == 0x0f) t.push('D');
            else if (op >= 0x12 && op <= 0x14) t.push(m.pool.literal(i.arg, op == 0x14).type);
            else if (op == 0x59) { char c = t.pop(); need(c != 'D', "dup category-2 refused"); t.push(c); t.push(c); }
            else if (!ar.isEmpty()) {
                for (int a = ar.length() - 2; a >= 0; a--) t.pop(ar.charAt(a)); t.push(ar.charAt(ar.length()-1));
            } else if (op >= 0x99 && op <= 0x9e) t.pop('I');
            else if (op >= 0x9f && op <= 0xa4) { t.pop('I'); t.pop('I'); }
            else if (op == 0xb4 || op == 0xb5) {
                char c = m.pool.ref(i.arg).desc.charAt(0); if (op == 0xb5) t.pop(c); t.pop('R'); if (op == 0xb4) t.push(c);
            } else if (op == 0xb6) { t.pop('R'); t.push('I'); }
            else if (op == 0xb7) t.pop('R');
            else if (op == 0xb8) { t.pop('D'); t.push('D'); }
            else if (terminal(op)) {
                char r = switch (op) { case 0xac -> 'I'; case 0xae -> 'F'; case 0xaf -> 'D'; case 0xb0 -> 'R';
                    case 0xb1 -> 'V'; default -> throw new Refused("return opcode"); };
                need(r == ret, "return descriptor mismatch"); if (r != 'V') t.pop(r); need(t.stack.isEmpty(), "return stack residue");
            } else need(op == 0 || op == 0xa7, "unimplemented preflight opcode");
            need(t.words() <= method.stack && t.words() <= MAX_STACK, "operand stack word budget");
            if (terminal(op)) continue;
            int[] successors = op == 0xa7 ? new int[]{pc + i.arg} : branch(op) ?
                new int[]{pc + i.arg, pc + i.length} : new int[]{pc + i.length};
            for (int next : successors) {
                need(byPc.containsKey(next), "fallthrough/branch outside Code");
                Types old = seen.get(next);
                if (old == null) { seen.put(next, new Types(t)); queue.add(next); }
                else need(old.same(t), "unsupported nonidentical type-state merge");
            }
        }
        need(seen.size() == ins.size(), "unreachable instructions refused after full member scan");
        return new Prepared(method, List.copyOf(ins), Map.copyOf(byPc));
    }
    static Plan prepare(Model m) {
        need(m.access == 0x21 && m.parent.equals("java/lang/Object") && m.interfaces == 0, "closed-world class header");
        need(!m.methods.containsKey("<clinit>()V"), "class initializer refused");
        Set<String> keys = allowlist(m.owner); Map<String, String> expected = new TreeMap<>();
        if (m.owner.equals(V)) { expected.put("x", "F"); expected.put("y", "F"); }
        else for (String f : SIZE_FIELDS) expected.put(f, "I");
        need(m.fields.size() == expected.size() && m.fields.size() <= MAX_FIELDS, "exact receiver field inventory");
        for (Field f : m.fields.values()) need(f.desc.equals(expected.get(f.name)) &&
            f.access == (m.owner.equals(V) ? 1 : 2), "exact receiver fields/access");
        Plan p = new Plan(m);
        // No evaluation is possible until every selected method, including getter callees, passes preflight.
        for (String key : keys) p.methods.put(key, preflight(m, m.methods.get(key), keys));
        return p;
    }
    static final class State {
        final Map<String, Val> fields = new TreeMap<>();
        State(Model m) { for (Field f : m.fields.values()) fields.put(f.name, f.desc.equals("F") ? Val.fbits(0) : Val.i(0)); }
        State(State s) { fields.putAll(s.fields); }
        Map<String, String> encoded() { Map<String, String> out = new TreeMap<>(); fields.forEach((k,v) -> out.put(k,v.encoded())); return out; }
    }
    static final class Budget {
        int steps, writes, calls;
        void step() { if (++steps > MAX_STEPS) throw new Limit("steps"); }
        void write() { if (++writes > MAX_WRITES) throw new Limit("state-writes"); }
    }
    static Val pop(List<Val> s) { need(!s.isEmpty(), "runtime stack underflow"); return s.remove(s.size()-1); }
    static void receiver(Val v) { need(v.equals(RECEIVER), "only isolated receiver is accessible"); }
    static Val arithmetic(int op, Val a, Val b) {
        // All expressions stay in their JVM primitive type; never route int/float arithmetic through double.
        return switch (op) {
            case 0x60 -> Val.i(a.i()+b.i()); case 0x64 -> Val.i(a.i()-b.i()); case 0x68 -> Val.i(a.i()*b.i());
            case 0x6c -> Val.i(a.i()/b.i()); case 0x70 -> Val.i(a.i()%b.i()); case 0x74 -> Val.i(-a.i());
            case 0x78 -> Val.i(a.i()<<b.i()); case 0x7a -> Val.i(a.i()>>b.i()); case 0x7c -> Val.i(a.i()>>>b.i());
            case 0x7e -> Val.i(a.i()&b.i()); case 0x80 -> Val.i(a.i()|b.i()); case 0x82 -> Val.i(a.i()^b.i());
            case 0x62 -> Val.f(a.f()+b.f()); case 0x66 -> Val.f(a.f()-b.f()); case 0x6a -> Val.f(a.f()*b.f());
            case 0x6e -> Val.f(a.f()/b.f()); case 0x72 -> Val.f(a.f()%b.f()); case 0x76 -> Val.f(-a.f());
            case 0x63 -> Val.d(a.d()+b.d()); case 0x67 -> Val.d(a.d()-b.d()); case 0x6b -> Val.d(a.d()*b.d());
            case 0x6f -> Val.d(a.d()/b.d()); case 0x73 -> Val.d(a.d()%b.d()); case 0x77 -> Val.d(-a.d());
            case 0x86 -> Val.f((float)a.i()); case 0x87 -> Val.d((double)a.i());
            case 0x8b -> Val.i((int)a.f()); case 0x8d -> Val.d((double)a.f());
            case 0x8e -> Val.i((int)a.d()); case 0x90 -> Val.f((float)a.d());
            case 0x91 -> Val.i((byte)a.i()); case 0x92 -> Val.i((char)a.i()); case 0x93 -> Val.i((short)a.i());
            case 0x95,0x96 -> Val.i(Float.isNaN(a.f()) || Float.isNaN(b.f()) ? (op == 0x95 ? -1 : 1) :
                a.f() > b.f() ? 1 : a.f() == b.f() ? 0 : -1);
            case 0x97,0x98 -> Val.i(Double.isNaN(a.d()) || Double.isNaN(b.d()) ? (op == 0x97 ? -1 : 1) :
                a.d() > b.d() ? 1 : a.d() == b.d() ? 0 : -1);
            default -> throw new Refused("unimplemented arithmetic");
        };
    }
    static Val eval(Plan p, String key, State state, List<Val> args, Budget budget, int depth) {
        if (depth > MAX_DEPTH) throw new Limit("call-depth"); budget.calls++;
        Prepared pm = p.methods.get(key); need(pm != null, "unprepared method"); Method m = pm.method;
        char[] types = params(m.desc); need(types.length == args.size(), "runtime arity");
        Val[] locals = new Val[m.locals]; locals[0] = RECEIVER; int slot = 1;
        for (int i = 0; i < types.length; i++) {
            need(args.get(i).type == types[i], "runtime argument type"); locals[slot] = args.get(i); slot += types[i] == 'D' ? 2 : 1;
        }
        List<Val> stack = new ArrayList<>(); int pc = 0;
        for (;;) {
            budget.step(); Ins in = pm.byPc.get(pc); need(in != null, "unprepared pc"); int op = in.op, next = pc + in.length;
            char lt = loadType(op), st = storeType(op); String ar = arithmeticTypes(op);
            if (lt != 0) stack.add(locals[local(in)]);
            else if (st != 0) locals[local(in)] = pop(stack);
            else if (op >= 0x02 && op <= 0x08) stack.add(Val.i(op - 3));
            else if (op == 0x10 || op == 0x11) stack.add(Val.i(in.arg));
            else if (op >= 0x0b && op <= 0x0d) stack.add(Val.f((float)(op - 0x0b)));
            else if (op == 0x0e || op == 0x0f) stack.add(Val.d((double)(op - 0x0e)));
            else if (op >= 0x12 && op <= 0x14) stack.add(p.model.pool.literal(in.arg, op == 0x14));
            else if (op == 0x59) stack.add(stack.get(stack.size()-1));
            else if (!ar.isEmpty()) {
                Val b = ar.length() == 3 ? pop(stack) : null, a = pop(stack); stack.add(arithmetic(op,a,b));
            } else if (op >= 0x99 && op <= 0xa4) {
                int b = op >= 0x9f ? pop(stack).i() : 0, a = pop(stack).i();
                boolean yes = switch (op) {
                    case 0x99,0x9f -> a == b; case 0x9a,0xa0 -> a != b; case 0x9b,0xa1 -> a < b;
                    case 0x9c,0xa2 -> a >= b; case 0x9d,0xa3 -> a > b; case 0x9e,0xa4 -> a <= b;
                    default -> false;
                }; if (yes) next = pc + in.arg;
            } else if (op == 0xa7) next = pc + in.arg;
            else if (op == 0xb4 || op == 0xb5) {
                Ref r = p.model.pool.ref(in.arg); Val value = op == 0xb5 ? pop(stack) : null; receiver(pop(stack));
                if (op == 0xb4) stack.add(state.fields.get(r.name)); else { budget.write(); state.fields.put(r.name, value); }
            } else if (op == 0xb6) {
                Ref r = p.model.pool.ref(in.arg); receiver(pop(stack)); stack.add(eval(p,r.key(),state,List.of(),budget,depth+1));
            } else if (op == 0xb7) receiver(pop(stack)); // Validated strict Object ctor prefix; no host call occurs.
            else if (op == 0xb8) stack.add(Val.d(Math.sqrt(pop(stack).d()))); // sole mathematical intrinsic
            else if (terminal(op)) return op == 0xb1 ? VOID : pop(stack);
            else need(op == 0, "unimplemented runtime opcode");
            int words = 0; for (Val v : stack) words += v.type == 'D' ? 2 : 1;
            need(words <= MAX_STACK && state.fields.size() <= MAX_FIELDS, "runtime stack/state budget"); pc = next;
        }
    }
    record Outcome(String returned, String exception, Map<String,String> state, int steps, int writes, int calls) {
        Map<String,Object> json() { return map("return",returned,"exception",exception,"state",state,"steps",steps,"writes",writes,"calls",calls); }
    }
    static Outcome run(Plan p, String key, State state, List<Val> args) {
        Budget b = new Budget(); Val v = VOID; String exception = null;
        try { v = eval(p,key,state,args,b,1); }
        catch (ArithmeticException e) { exception = "java/lang/ArithmeticException"; }
        // Refused/Limit/internal implementation failures are harness failures, NEVER target exceptions or parity successes.
        return new Outcome(exception == null ? v.encoded() : null,exception,state.encoded(),b.steps,b.writes,b.calls);
    }
    static Map<String,Object> map(Object... kv) {
        Map<String,Object> m = new LinkedHashMap<>(); for (int i = 0; i < kv.length; i+=2) m.put((String)kv[i],kv[i+1]); return m;
    }
    static String json(Object o) {
        if (o == null) return "null";
        if (o instanceof String s) {
            StringBuilder b = new StringBuilder("\"");
            for (char c : s.toCharArray()) switch (c) {
                case '"' -> b.append("\\\""); case '\\' -> b.append("\\\\"); case '\n' -> b.append("\\n");
                case '\r' -> b.append("\\r"); case '\t' -> b.append("\\t");
                default -> { if (c < 32) b.append(String.format(Locale.ROOT,"\\u%04x",(int)c)); else b.append(c); }
            }
            return b.append('"').toString();
        }
        if (o instanceof Map<?,?> m) {
            StringJoiner j = new StringJoiner(",","{","}"); for (var e : m.entrySet()) j.add(json(e.getKey().toString())+":"+json(e.getValue())); return j.toString();
        }
        if (o instanceof Collection<?> c) { StringJoiner j = new StringJoiner(",","[","]"); for (Object v : c) j.add(json(v)); return j.toString(); }
        if (o instanceof Boolean || o instanceof Integer || o instanceof Long) return o.toString();
        throw new IllegalArgumentException("JSON unsupported type " + o.getClass());
    }
    static void write(Path p, Object value) throws IOException { Files.writeString(p,json(value)+"\n",StandardCharsets.UTF_8,StandardOpenOption.CREATE_NEW); }
    static Model replace(Model m, String key, byte[] code, int stack, int locals, int handlers) {
        Map<String,Method> methods = new LinkedHashMap<>(m.methods); Method old = methods.get(key);
        methods.put(key,new Method(old.name,old.desc,old.access,stack,locals,code,handlers));
        return new Model(m.owner,m.parent,m.access,m.interfaces,m.pool,m.fields,methods);
    }
    static byte[] bytes(int... data) { byte[] b = new byte[data.length]; for (int i=0;i<data.length;i++) b[i]=(byte)data[i]; return b; }
    static int refIndex(Model m, int tag, String owner, String name, String desc) {
        for (int i=1;i<m.pool.tags.length;i++) if (m.pool.tags[i] == tag) {
            Ref r=m.pool.ref(i); if (r.owner.equals(owner)&&r.name.equals(name)&&r.desc.equals(desc)) return i;
        }
        throw new Refused("fixture ref not found");
    }
    static Map<String,Object> rejectFixture(String id, Model m, String expected) throws Exception {
        String why = null; State untouched = new State(m); Map<String,String> before=untouched.encoded();
        try { prepare(m); } catch (Refused e) { why=e.getMessage(); }
        need(why != null && why.contains(expected), "fixture rejection missing: "+id+" actual="+why);
        need(before.equals(untouched.encoded()), "preflight mutated state");
        return map("id",id,"passed",true,"expected_rejection",expected,"actual_rejection",why,"evaluated_instructions",0,
            "receiver_unchanged",true,"method_code",methodHex(m));
    }
    static Map<String,String> methodHex(Model m) {
        Map<String,String> out=new TreeMap<>(); for (String k:allowlist(m.owner)) out.put(k,HexFormat.of().formatHex(m.methods.get(k).code)); return out;
    }
    static Plan fixturePlan(String desc, byte[] code, int stack, int locals) {
        Pool cp=new Pool(1); Model m=new Model(V,"java/lang/Object",0x21,0,cp,Map.of(),Map.of());
        Method method=new Method("fixture",desc,1,stack,locals,code,0); String key=method.key();
        Plan p=new Plan(m); p.methods.put(key,preflight(m,method,Set.of(key))); return p;
    }
    static Map<String,Object> valueFixture(String id, String desc, byte[] code, int stack, int locals,
                                           List<Val> args, Val expected, String exception) {
        Plan p=fixturePlan(desc,code,stack,locals); Outcome out=run(p,"fixture"+desc,new State(p.model),args);
        need(Objects.equals(out.returned,exception==null?expected.encoded():null)&&Objects.equals(out.exception,exception),"fixture value: "+id);
        return map("id",id,"passed",true,"descriptor",desc,"code",HexFormat.of().formatHex(code),
            "arguments",args.stream().map(Val::encoded).toList(),"expected_return",exception==null?expected.encoded():null,
            "expected_exception",exception,"actual",out.json());
    }
    static List<Object> fixtures(Model originalVector) throws Exception {
        List<Object> out=new ArrayList<>(); String set="set(FF)V", ctor="<init>()V";
        int sqrt=refIndex(originalVector,10,"java/lang/Math","sqrt","(D)D");
        int object=refIndex(originalVector,10,"java/lang/Object","<init>","()V");
        int x=refIndex(originalVector,9,V,"x","F");
        out.add(rejectFixture("unsupported-invocation-after-valid-write",replace(originalVector,set,
            bytes(0x2a,0x23,0xb5,x>>8,x,0x2a,0xb6,object>>8,object,0xb1),2,3,0),"only explicitly selected"));
        out.add(rejectFixture("unreachable-unsupported-invocation",replace(originalVector,set,
            bytes(0xb1,0x2a,0xb6,object>>8,object,0xb1),2,3,0),"only explicitly selected"));
        out.add(rejectFixture("external-field-owner",replace(originalVector,set,
            bytes(0x2a,0xb4,sqrt>>8,sqrt,0xb1),2,3,0),"field owner/type"));
        out.add(rejectFixture("missing-constructor-prefix",replace(originalVector,ctor,bytes(0xb1),1,1,0),"exactly one strict Object"));
        out.add(rejectFixture("constructor-math-invoke",replace(originalVector,ctor,
            bytes(0x2a,0xb7,object>>8,object,0x0e,0xb8,sqrt>>8,sqrt,0xb1),2,1,0),"external/static"));
        out.add(rejectFixture("constructor-duplicate-object-init",replace(originalVector,ctor,
            bytes(0x2a,0xb7,object>>8,object,0x2a,0xb7,object>>8,object,0xb1),1,1,0),"constructor-prefix"));
        out.add(rejectFixture("object-init-from-ordinary-method",replace(originalVector,set,
            bytes(0x2a,0xb7,object>>8,object,0xb1),1,3,0),"constructor-prefix"));
        out.add(rejectFixture("constructor-backedge-refused",replace(originalVector,ctor,
            bytes(0x2a,0xb7,object>>8,object,0xa7,0xff,0xfc),1,1,0),"constructor control flow"));
        out.add(rejectFixture("allocation-refused",replace(originalVector,set,bytes(0xbb,0,1,0xb1),2,3,0),"unsupported opcode"));
        out.add(rejectFixture("invokedynamic-refused",replace(originalVector,set,bytes(0xba,0,1,0,0,0xb1),2,3,0),"unsupported opcode"));
        out.add(rejectFixture("monitor-refused",replace(originalVector,set,bytes(0x2a,0xc2,0xb1),1,3,0),"unsupported opcode"));
        out.add(rejectFixture("putstatic-refused",replace(originalVector,set,bytes(0xb3,0,x,0xb1),1,3,0),"unsupported opcode"));
        out.add(rejectFixture("branch-into-operand",replace(originalVector,set,bytes(0xa7,0,1),1,3,0),"instruction boundary"));
        out.add(rejectFixture("truncated-instruction",replace(originalVector,set,bytes(0xb5,0),1,3,0),"truncated instruction"));
        out.add(rejectFixture("wrong-field-value-type",replace(originalVector,set,bytes(0x2a,0x03,0xb5,0,x,0xb1),2,3,0),"stack type F"));
        out.add(rejectFixture("handlers-refused",replace(originalVector,set,bytes(0xb1),1,3,1),"exception handlers"));
        out.add(rejectFixture("category2-dup-refused",replace(originalVector,set,bytes(0x0e,0x59,0xb1),4,3,0),"dup category-2"));
        out.add(rejectFixture("stack-word-bound",replace(originalVector,set,bytes(0x0e,0xb1),1,3,0),"stack word budget"));
        out.add(rejectFixture("local-budget",replace(originalVector,set,bytes(0xb1),0,MAX_LOCALS+1,0),"locals/stack budget"));
        out.add(rejectFixture("code-budget",replace(originalVector,set,new byte[MAX_CODE+1],0,3,0),"instruction/code budget"));
        for (boolean writes:List.of(false,true)) {
            byte[] code=writes?bytes(0x2a,0x23,0xb5,0,x,0x2a,0x23,0xb5,0,x,0xa7,0xff,0xf6):bytes(0xa7,0,0);
            Plan p=prepare(replace(originalVector,set,code,2,3,0)); State state=new State(p.model); Budget b=new Budget(); String reason=null;
            try { eval(p,set,state,List.of(Val.f(3),Val.f(4)),b,1); } catch (Limit e) { reason=e.getMessage(); }
            need(Objects.equals(reason,writes?"state-writes":"steps"),"backedge budget fixture");
            out.add(map("id",writes?"backedge-state-write-budget":"backedge-step-budget","passed",true,
                "actual_limit",reason,"steps",b.steps,"writes",b.writes,"code",HexFormat.of().formatHex(code),
                "maximum_completed_steps",MAX_STEPS,"maximum_completed_writes",MAX_WRITES));
        }
        out.add(valueFixture("negative-zero-fdiv","()F",bytes(0x0b,0x76,0x0c,0x6e,0xae),2,1,List.of(),Val.fbits(0x80000000),null));
        out.add(valueFixture("fcmpl-nan","(FF)I",bytes(0x23,0x24,0x95,0xac),2,3,List.of(Val.fbits(0x7fc12345),Val.f(0)),Val.i(-1),null));
        out.add(valueFixture("fcmpg-nan","(FF)I",bytes(0x23,0x24,0x96,0xac),2,3,List.of(Val.f(0),Val.fbits(0xffc54321)),Val.i(1),null));
        out.add(valueFixture("float-zero-compare","(FF)I",bytes(0x23,0x24,0x95,0xac),2,3,List.of(Val.fbits(0x80000000),Val.fbits(0)),Val.i(0),null));
        out.add(valueFixture("dcmpl-nan","(DD)I",bytes(0x27,0x29,0x97,0xac),4,5,List.of(Val.d(Double.NaN),Val.d(1)),Val.i(-1),null));
        out.add(valueFixture("dcmpg-nan","(DD)I",bytes(0x27,0x29,0x98,0xac),4,5,List.of(Val.d(1),Val.d(Double.NaN)),Val.i(1),null));
        for (Val a:List.of(Val.f(Float.NaN),Val.f(Float.POSITIVE_INFINITY),Val.f(Float.NEGATIVE_INFINITY),Val.f(-1.9f))) {
            int expected=Float.isNaN(a.f())?0:a.f()==Float.POSITIVE_INFINITY?Integer.MAX_VALUE:a.f()==Float.NEGATIVE_INFINITY?Integer.MIN_VALUE:-1;
            out.add(valueFixture("f2i-"+a.encoded(),"(F)I",bytes(0x23,0x8b,0xac),1,2,List.of(a),Val.i(expected),null));
        }
        for (Val a:List.of(Val.d(Double.NaN),Val.d(Double.POSITIVE_INFINITY),Val.d(Double.NEGATIVE_INFINITY),Val.d(-1.9))) {
            int expected=Double.isNaN(a.d())?0:a.d()==Double.POSITIVE_INFINITY?Integer.MAX_VALUE:a.d()==Double.NEGATIVE_INFINITY?Integer.MIN_VALUE:-1;
            out.add(valueFixture("d2i-"+a.encoded(),"(D)I",bytes(0x27,0x8e,0xac),2,3,List.of(a),Val.i(expected),null));
        }
        out.add(valueFixture("int-overflow-add","(II)I",bytes(0x1b,0x1c,0x60,0xac),2,3,List.of(Val.i(Integer.MAX_VALUE),Val.i(1)),Val.i(Integer.MIN_VALUE),null));
        out.add(valueFixture("int-overflow-multiply","(II)I",bytes(0x1b,0x1c,0x68,0xac),2,3,List.of(Val.i(Integer.MAX_VALUE),Val.i(2)),Val.i(-2),null));
        out.add(valueFixture("int-min-div-minus-one","(II)I",bytes(0x1b,0x1c,0x6c,0xac),2,3,List.of(Val.i(Integer.MIN_VALUE),Val.i(-1)),Val.i(Integer.MIN_VALUE),null));
        out.add(valueFixture("int-div-zero-exception","(II)I",bytes(0x1b,0x1c,0x6c,0xac),2,3,List.of(Val.i(1),Val.i(0)),VOID,"java/lang/ArithmeticException"));
        out.add(valueFixture("float-div-zero-infinity","()F",bytes(0x0c,0x0b,0x6e,0xae),2,1,List.of(),Val.f(Float.POSITIVE_INFINITY),null));
        out.add(valueFixture("double-cast-negative-zero","(D)F",bytes(0x27,0x90,0xae),2,3,List.of(Val.d(-0.0)),Val.fbits(0x80000000),null));
        out.add(valueFixture("i2f-round-to-even","(I)F",bytes(0x1b,0x86,0xae),1,2,List.of(Val.i(16777217)),Val.f(16777216f),null));
        out.add(valueFixture("d2f-round-to-even","(D)F",bytes(0x27,0x90,0xae),2,3,List.of(Val.d(1.0+Math.scalb(1.0,-24))),Val.f(1),null));
        out.add(valueFixture("f2d-subnormal","(F)D",bytes(0x23,0x8d,0xaf),2,2,List.of(Val.fbits(1)),new Val('D',0x36a0000000000000L),null));
        // Controls prove that the comparison itself distinguishes raw NaN payloads and signed zero.
        need(!Val.fbits(0).encoded().equals(Val.fbits(0x80000000).encoded()),"signed-zero detector");
        need(!Val.fbits(0x7fc00001).encoded().equals(Val.fbits(0x7fc00002).encoded()),"NaN payload detector");
        out.add(map("id","raw-bit-mismatch-controls","passed",true,"signed_zero_distinguished",true,"nan_payloads_distinguished",true));
        return out;
    }
    static final class Comparisons implements AutoCloseable {
        final BufferedWriter writer; int total, failures, maxSteps, maxWrites; final Map<String,Integer> counts=new TreeMap<>();
        Comparisons(Path p) throws IOException { writer=Files.newBufferedWriter(p,StandardCharsets.UTF_8,StandardOpenOption.CREATE_NEW); }
        void check(String caseId, String key, Plan original, Plan recovered, State a, State b, List<Val> args, State expected, Val returnExpected) throws IOException {
            Map<String,String> beforeA=a.encoded(),beforeB=b.encoded();
            Outcome x=run(original,key,a,args),y=run(recovered,key,b,args);
            boolean equal=Objects.equals(x.returned,y.returned)&&Objects.equals(x.exception,y.exception)&&x.state.equals(y.state);
            boolean control=x.exception==null&&x.state.equals(expected.encoded())&&x.returned.equals(returnExpected.encoded());
            total++; if (!equal||!control) failures++;
            counts.merge(original.model.owner+"."+key,1,Integer::sum);
            maxSteps=Math.max(maxSteps,Math.max(x.steps,y.steps));maxWrites=Math.max(maxWrites,Math.max(x.writes,y.writes));
            writer.write(json(map("case",caseId,"owner",original.model.owner,"method",key,"arguments",args.stream().map(Val::encoded).toList(),
                "initial_original",beforeA,"initial_recovered",beforeB,"original",x.json(),"recovered",y.json(),
                "expected_state",expected.encoded(),"expected_return",returnExpected.encoded(),"parity",equal,"control",control))); writer.write('\n');
        }
        public void close() throws IOException { writer.close(); }
    }
    static State normalized(State in) {
        State s=new State(in); float x=s.fields.get("x").f(),y=s.fields.get("y").f();
        float lengthSquared=x*x+y*y;
        if (lengthSquared>0.0f) { float reciprocal=1.0f/(float)Math.sqrt((double)lengthSquared);
            s.fields.put("x",Val.f(x*reciprocal));s.fields.put("y",Val.f(y*reciprocal)); }
        return s;
    }
    static int vectorCases(Comparisons c, Plan a, Plan b) throws IOException {
        int[] edges={0,0x80000000,0x3f800000,0xbf800000,0x40400000,0x40800000,1,0x80000001,
            0x007fffff,0x00800000,0x80800000,0x3f000000,0x7f7fffff,0xff7fffff,0x7f800000,0xff800000,
            0x7fc00000,0x7fc12345,0xffc54321,0x4b800001};
        List<int[]> pairs=new ArrayList<>();for(int x:edges)for(int y:edges)pairs.add(new int[]{x,y});
        Random random=new Random(SEED); for(int i=0;i<256;i++)pairs.add(new int[]{quiet(random.nextInt()),quiet(random.nextInt())});
        int n=0;for(int[] bits:pairs) {
            String id="vector-"+n++;List<Val> args=List.of(Val.fbits(bits[0]),Val.fbits(bits[1]));
            State x=new State(a.model),y=new State(b.model),e=new State(a.model);
            c.check(id+"/ctor-default","<init>()V",a,b,x,y,List.of(),e,VOID);
            e.fields.put("x",args.get(0));e.fields.put("y",args.get(1));
            c.check(id+"/ctor-values","<init>(FF)V",a,b,x,y,args,e,VOID);
            // Nonzero unrelated state makes an accidentally omitted setter write observable even for zero inputs.
            x.fields.put("x",Val.f(19));x.fields.put("y",Val.f(-37));y=new State(x);
            c.check(id+"/set","set(FF)V",a,b,x,y,args,e,VOID);
            e=normalized(e);c.check(id+"/normalize",NORMALIZE+"()L"+V+";",a,b,x,y,List.of(),e,RECEIVER);
            e=normalized(e);c.check(id+"/normalize-again",NORMALIZE+"()L"+V+";",a,b,x,y,List.of(),e,RECEIVER);
            List<Val> swapped=List.of(args.get(1),args.get(0));e.fields.put("x",swapped.get(0));e.fields.put("y",swapped.get(1));
            c.check(id+"/set-after-normalize","set(FF)V",a,b,x,y,swapped,e,VOID);
            e=normalized(e);c.check(id+"/normalize-after-set",NORMALIZE+"()L"+V+";",a,b,x,y,List.of(),e,RECEIVER);
        }return pairs.size();
    }
    static int quiet(int bits) { return (bits&0x7f800000)==0x7f800000&&(bits&0x007fffff)!=0?bits|0x00400000:bits; }
    static int hashState(State e) { int h=1; for(String f:SIZE_FIELDS)h=h*59+e.fields.get(f).i();return h; }
    static int sizeCases(Comparisons c, Plan a, Plan b) throws IOException {
        int[] edges={0,1,-1,Integer.MIN_VALUE,Integer.MAX_VALUE,59,-59,16777217}; List<int[]> inputs=new ArrayList<>();
        for(int i:edges){int[] all=new int[6];Arrays.fill(all,i);inputs.add(all);}
        for(int position=0;position<6;position++)for(int edge:edges){int[] v={-7,0,19,3,-2,41};v[position]=edge;inputs.add(v);}
        Random random=new Random(SEED^0x53495a45L);for(int i=0;i<128;i++){int[] v=new int[6];for(int j=0;j<6;j++)v[j]=random.nextInt();inputs.add(v);}
        int n=0;for(int[] values:inputs){String id="size-"+n++;State x=new State(a.model),y=new State(b.model),e=new State(a.model);
            List<Val> args=new ArrayList<>();for(int j=0;j<6;j++){args.add(Val.i(values[j]));e.fields.put(SIZE_FIELDS[j],args.get(j));}
            c.check(id+"/ctor","<init>(IIIIII)V",a,b,x,y,args,e,VOID);
            for(int j=0;j<6;j++)c.check(id+"/getter-"+j,GETTERS[j]+"()I",a,b,x,y,List.of(),e,Val.i(values[j]));
            c.check(id+"/hash-initial","hashCode()I",a,b,x,y,List.of(),e,Val.i(hashState(e)));
            for(int j=0;j<6;j++){Val changed=Val.i(~values[j]);e.fields.put(SIZE_FIELDS[j],changed);
                c.check(id+"/setter-"+j,SETTERS[j]+"(I)V",a,b,x,y,List.of(changed),e,VOID);
                c.check(id+"/getter-after-set-"+j,GETTERS[j]+"()I",a,b,x,y,List.of(),e,changed);
                c.check(id+"/hash-after-set-"+j,"hashCode()I",a,b,x,y,List.of(),e,Val.i(hashState(e)));}
        }return inputs.size();
    }
    static List<Object> planReport(Plan p) throws Exception {
        List<Object> out=new ArrayList<>();for(var e:p.methods.entrySet()){
            Prepared pm=e.getValue();List<Object> decoded=new ArrayList<>();
            for(Ins in:pm.instructions){Map<String,Object> row=map("pc",in.pc,"opcode",String.format(Locale.ROOT,"%02x",in.op),"operand",in.arg);
                if(in.op>=0xb4&&in.op<=0xb8)row.put("resolved_member",p.model.pool.ref(in.arg).toString());
                decoded.add(row);}
            out.add(map("method",e.getKey(),"preflight","PASS","code_sha256",sha(pm.method.code),
                "max_stack_words",pm.method.stack,"max_local_slots",pm.method.locals,"instructions",decoded));
        }return out;
    }
    static Map<String,Object> pinnedFile(Path root,String relative,String expected) throws Exception {
        Path path=root.resolve(relative);String actual=hashFile(path);need(actual.equals(expected),"pinned file changed: "+relative);
        return map("path",relative,"sha256",actual,"bytes",Files.size(path));
    }
    public static void main(String[] args) throws Exception {
        need(args.length==4&&args[0].equals("--root")&&args[2].equals("--output"),"usage: --root ROOT --output FRESH_BUILD_SUBDIR");
        Path root=Path.of(args[1]).toRealPath(),base=root.resolve(BUILD).toAbsolutePath().normalize();
        Path output=Path.of(args[3]).toAbsolutePath().normalize();
        need(output.startsWith(base)&&!output.equals(base)&&!Files.exists(output),"fresh owned build child required");
        Path cursor=output;while(cursor!=null&&!cursor.equals(root)){need(!Files.isSymbolicLink(cursor),"symlink output refused");cursor=cursor.getParent();}
        List<Object> inputs=new ArrayList<>();
        inputs.add(pinnedFile(root,"lunar-original.jar","6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441"));
        String vr=VBASE+"/proof-workspace/fabric-mod/build/trial-05-final/classes/"+V+".class";
        String sr="fabric-mod/build/deobfuscation/roundtrip-agent-hud-editor-v2/final/classes/"+S+".class";
        inputs.add(pinnedFile(root,vr,"5b2b88eef628ccd7a12eeb7df2a4866fccc348156bad5253dec064486fbb8d9e"));
        inputs.add(pinnedFile(root,sr,"181d1e879fa344f667966c286e9285e5c401e395c17eab7e1da56453b15df853"));
        inputs.add(pinnedFile(root,VBASE+"/sources/"+V+".java","537280c40fd242205ecc1b66c1e089fe0ad28fd5b5c6976a95c7bb8229b88b46"));
        inputs.add(pinnedFile(root,SBASE+"/sources/"+S+".java","72fe15bd828112d740884edf696b27532cf2c13b5b33f4c242060d604964af03"));
        byte[] vo,so;
        try(ZipFile zip=new ZipFile(root.resolve("lunar-original.jar").toFile())){
            var ve=zip.getEntry(V+".class");var se=zip.getEntry(S+".class");need(ve!=null&&se!=null,"missing pinned original entries");
            try(InputStream in=zip.getInputStream(ve)){vo=bounded(in);}try(InputStream in=zip.getInputStream(se)){so=bounded(in);}
        }
        need(sha(vo).equals("1fef792469d56602d372509793c9f833e463ff62cf43498c17fbd17df0f9fc6b"),"original vector hash");
        need(sha(so).equals("6196ff22e89a6d8e6317c19da2cf04aa2bc071fcda17a9c95dc65a047f942bf3"),"original size hash");
        inputs.add(map("jar_entry",V+".class","sha256",sha(vo),"bytes",vo.length));inputs.add(map("jar_entry",S+".class","sha256",sha(so),"bytes",so.length));
        Model vm=parse(vo),sm=parse(so),vrm=parse(fileBytes(root.resolve(vr))),srm=parse(fileBytes(root.resolve(sr)));
        need(vm.owner.equals(V)&&vrm.owner.equals(V)&&sm.owner.equals(S)&&srm.owner.equals(S),"pinned owner mismatch");
        Plan va=prepare(vm),vb=prepare(vrm),sa=prepare(sm),sb=prepare(srm);
        // The only evaluation below this line is in the restricted interpreter, after ALL four plans pass.
        List<Object> fixtureResults=fixtures(vm);
        Files.createDirectories(output);
        write(output.resolve("preflight.json"),map("all_selected_methods_preflighted_before_evaluation",true,
            "original_vector",planReport(va),"recovered_vector",planReport(vb),"original_size",planReport(sa),"recovered_size",planReport(sb)));
        write(output.resolve("fixture-checks.json"),map("status","PASS","fixtures",fixtureResults,"count",fixtureResults.size()));
        int vectors,sizes;Comparisons comparisons=new Comparisons(output.resolve("comparisons.jsonl"));
        try(comparisons){vectors=vectorCases(comparisons,va,vb);sizes=sizeCases(comparisons,sa,sb);}
        List<Object> exclusions=List.of(map("owner",S,"methods",List.of("equals(Ljava/lang/Object;)Z","canEqual(Ljava/lang/Object;)Z",
            "toString()Ljava/lang/String;","OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(IIIIII)L"+S+";"),
            "status","UNSUPPORTED_NOT_EVALUATED","reason","reference parameters, type tests, allocation and invokedynamic are outside the chosen grammar"),
            map("scope","anchor enum / fromId / layout / client helpers","status","UNSUPPORTED_NOT_EVALUATED",
                "reason","two-real-class cap; enum initialization, arrays, String dispatch and external receivers are not interpreted"));
        Map<String,Object> report=map("schema","pure-hud-math-parity-v4","status",comparisons.failures==0?"PASS":"FAIL",
            "partial_puremethod_parity",comparisons.failures==0,"partialpuremethodparity",comparisons.failures==0,
            "scope","explicit method allowlist only, finite deterministic cases; supplementary to unchanged structural evidence",
            "JVM_verified",false,"fullclient",false,"whole_client_parity",false,"target_classes_loaded",false,
            "target_constructors_executed_by_host",false,"target_classes_recompiled",false,
            "jvm",map("version",System.getProperty("java.version"),"vm",System.getProperty("java.vm.name"),"arch",System.getProperty("os.arch")),
            "source",map("path",SOURCE,"sha256",hashFile(root.resolve(SOURCE))),"inputs",inputs,
            "seed_hex",Long.toHexString(SEED),"vector_cases",vectors,"size_cases",sizes,"comparisons",comparisons.total,
            "failures",comparisons.failures,"max_observed_steps",comparisons.maxSteps,"max_observed_writes",comparisons.maxWrites,
            "budgets",map("classfile_bytes",MAX_FILE,"code_bytes",MAX_CODE,"locals",MAX_LOCALS,"stack_words",MAX_STACK,
                "fields",MAX_FIELDS,"steps_per_entry_including_callees",MAX_STEPS,"writes_per_entry",MAX_WRITES,"call_depth",MAX_DEPTH),
            "allowlist_counts",map("real_classes",2,"vector_methods",va.methods.size(),"size_methods",sa.methods.size()),
            "method_comparison_counts",comparisons.counts,"fixtures",fixtureResults.size(),"excluded",exclusions,
            "float_policy","raw bits, including NaN payload and signed zero; seeded NaNs quieted at generation; no NaN canonicalization in comparison; arithmetic follows recorded Java17+ host",
            "exceptions","compare exact interpreter target-exception type plus post-state; budget/preflight/internal failures abort rather than count as target parity",
            "nondeterminism","fixed java.util.Random seeds, ordered collections, no time/entropy/thread/client/network calls in evaluated code",
            "evidence_sha256",map("comparisons.jsonl",hashFile(output.resolve("comparisons.jsonl")),
                "preflight.json",hashFile(output.resolve("preflight.json")),"fixture-checks.json",hashFile(output.resolve("fixture-checks.json"))));
        write(output.resolve("report.json"),report);
        write(output.resolve("report.sha256.json"),map("report.json",hashFile(output.resolve("report.json"))));
        System.out.println(json(map("status",report.get("status"),"comparisons",comparisons.total,"failures",comparisons.failures,
            "fixtures",fixtureResults.size(),"report_sha256",hashFile(output.resolve("report.json")))));
        if(comparisons.failures!=0)throw new AssertionError("numerical parity/control failure; see comparisons.jsonl");
    }
}
