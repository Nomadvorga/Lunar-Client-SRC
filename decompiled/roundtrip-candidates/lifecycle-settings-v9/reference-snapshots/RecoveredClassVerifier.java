// JDK 17+ source launcher; no dependencies, target loading, or target execution.
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.*;
import java.util.*;
import java.util.zip.*;
import javax.tools.ToolProvider;

/** Strict, fail-closed structural comparison, not a general JVM equivalence proof. */
public final class RecoveredClassVerifier {
    private static final int MAX_CLASS = 64 * 1024 * 1024;
    private static final int MAX_DEPTH = 128;
    private static final String POLICY = "resolved-class-structure-v1";

    public static void main(String[] args) {
        try {
            int exit = run(args);
            if (exit != 0) System.exit(exit);
        } catch (Exception e) {
            System.err.println("RecoveredClassVerifier: " + diagnostic(e));
            System.exit(2);
        }
    }

    private static int run(String[] args) throws Exception {
        if (Arrays.equals(args, new String[]{"--self-test"})) {
            selfTest();
            return 0;
        }
        if (args.length == 0 || Arrays.equals(args, new String[]{"--help"})) {
            System.out.println("""
                    Usage (JDK 17+; offline):
                      java tools/deobfuscation/RecoveredClassVerifier.java --original <jar-or-directory> --recompiled <classes-directory> --output <json>
                      java tools/deobfuscation/RecoveredClassVerifier.java --self-test
                    Scope: only .class entries present in --recompiled; original-only entries are retained in JSON.
                    Exit: 0 selected scope matches / self-tests pass; 1 mismatch or unresolved; 2 invalid invocation / fatal I/O.
                    Unknown attributes, unsupported structures and malformed input fail closed. Never loads target classes.
                    Self-test artifacts: build/deobfuscation/recompile-proof/self-test (run from fabric-mod).
                    """);
            return 0;
        }
        Map<String, Path> options = new HashMap<>();
        for (int i = 0; i < args.length; i += 2) {
            check(i + 1 < args.length, "option requires a value");
            check(Set.of("--original", "--recompiled", "--output").contains(args[i]), "unknown option " + args[i]);
            check(options.put(args[i], Path.of(args[i + 1])) == null, "duplicate option " + args[i]);
        }
        check(options.size() == 3, "--original, --recompiled and --output are required");
        Path original = options.get("--original").toRealPath();
        Path recompiled = options.get("--recompiled").toRealPath();
        Path output = options.get("--output").toAbsolutePath().normalize();
        check(Files.isDirectory(recompiled), "recompiled input must be a directory");
        check(!output.startsWith(recompiled), "output must be outside recompiled input");
        check(!output.equals(original) && !(Files.isDirectory(original) && output.startsWith(original)), "output overlaps original input");
        Verification result = verify(original, recompiled);
        writeJson(output, result.json());
        System.out.println(result.summary());
        return result.success() ? 0 : 1;
    }

    private static final class Problem extends RuntimeException {
        private static final long serialVersionUID = 1L;
        Problem(String message) { super(message); }
    }
    private static void check(boolean condition, String message) {
        if (!condition) throw new Problem(message);
    }
    private static String diagnostic(Exception e) {
        return e instanceof Problem ? e.getMessage() : "I/O or tool failure (" + e.getClass().getSimpleName() + ")";
    }
    private static String sha(byte[] bytes) throws NoSuchAlgorithmException {
        return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes));
    }
    private static String sha(Path path) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        try (InputStream in = Files.newInputStream(path)) {
            byte[] buffer = new byte[65536];
            int n;
            while ((n = in.read(buffer)) != -1) digest.update(buffer, 0, n);
        }
        return HexFormat.of().formatHex(digest.digest());
    }
    private static byte[] bounded(InputStream in) throws IOException {
        byte[] bytes = in.readNBytes(MAX_CLASS + 1);
        check(bytes.length <= MAX_CLASS, "class exceeds 64 MiB bound");
        return bytes;
    }
    private static void writeJson(Path output, Object value) throws IOException {
        output = output.toAbsolutePath();
        Path parent = output.getParent();
        Files.createDirectories(parent);
        String text = json(value) + "\n";
        Path staged = Files.createTempFile(parent, "class-verifier-", ".json.tmp");
        try {
            Files.writeString(staged, text, StandardCharsets.UTF_8);
            try { Files.move(staged, output, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING); }
            catch (AtomicMoveNotSupportedException e) { Files.move(staged, output, StandardCopyOption.REPLACE_EXISTING); }
        } finally {
            Files.deleteIfExists(staged);
        }
    }
    // Length/escaping-safe canonical representation, also used for the machine-readable report.
    private static String json(Object value) {
        StringBuilder b = new StringBuilder();
        appendJson(b, value, 0);
        return b.toString();
    }
    private static void appendJson(StringBuilder b, Object value, int depth) {
        check(depth < MAX_DEPTH, "JSON structure exceeds depth bound");
        check(b.length() <= MAX_CLASS, "JSON/canonical representation exceeds 64 MiB bound");
        if (value == null) { b.append("null"); return; }
        if (value instanceof String text) {
            b.append('"');
            for (int i = 0; i < text.length(); i++) {
                char c = text.charAt(i);
                if (c == '"' || c == '\\') b.append('\\').append(c);
                else if (c < 32 || c >= 127) b.append(String.format(Locale.ROOT, "\\u%04x", (int)c));
                else b.append(c);
            }
            b.append('"');
        } else if (value instanceof Number || value instanceof Boolean) b.append(value);
        else if (value instanceof List<?> list) {
            b.append('[');
            boolean comma = false;
            for (Object item : list) {
                if (comma) b.append(',');
                appendJson(b, item, depth + 1); comma = true;
            }
            b.append(']');
        } else if (value instanceof Map<?, ?> map) {
            b.append('{');
            boolean comma = false;
            for (var entry : map.entrySet()) {
                if (comma) b.append(',');
                appendJson(b, entry.getKey().toString(), depth + 1); b.append(':');
                appendJson(b, entry.getValue(), depth + 1); comma = true;
            }
            b.append('}');
        } else throw new Problem("internal unsupported report value");
        check(b.length() <= MAX_CLASS, "JSON/canonical representation exceeds 64 MiB bound");
    }
    private static String clipped(String text) {
        return text.length() <= 300 ? text : text.substring(0, 300) + "... [truncated]";
    }

    /** Entry names stay exact: no runtime multi-release overlay or guessed class-name matching. */
    private static final class Original implements AutoCloseable {
        final Path path;
        final SortedMap<String, Path> files = new TreeMap<>();
        final SortedMap<String, ZipEntry> entries = new TreeMap<>();
        final SortedSet<String> names = new TreeSet<>();
        final List<String> errors = new ArrayList<>();
        final ZipFile zip;
        final String hash;
        Original(Path path) throws Exception {
            this.path = path;
            if (Files.isDirectory(path)) {
                zip = null;
                hash = "";
                files.putAll(classFiles(path));
                names.addAll(files.keySet());
            } else {
                check(Files.isRegularFile(path), "original input must be a JAR or directory");
                hash = sha(path);
                zip = new ZipFile(path.toFile());
                try {
                    Enumeration<? extends ZipEntry> all = zip.entries();
                    while (all.hasMoreElements()) {
                        ZipEntry e = all.nextElement();
                        if (e.isDirectory() || !e.getName().endsWith(".class")) continue;
                        String name = e.getName();
                        if (!safeEntry(name)) errors.add("unsafe original entry: " + name);
                        if (!names.add(name)) errors.add("duplicate original entry: " + name);
                        entries.put(name, e);
                    }
                } catch (Exception e) {
                    zip.close();
                    throw e;
                }
            }
        }
        byte[] read(String name) throws Exception {
            if (zip == null) {
                try (InputStream in = Files.newInputStream(files.get(name))) { return bounded(in); }
            }
            ZipEntry entry = entries.get(name);
            check(entry.getSize() <= MAX_CLASS, "class exceeds 64 MiB bound");
            try (InputStream in = zip.getInputStream(entry)) { return bounded(in); }
        }
        @Override public void close() throws IOException { if (zip != null) zip.close(); }
    }
    private static boolean safeEntry(String name) {
        return !name.isEmpty() && !name.startsWith("/") && !name.contains("\\") && !name.contains(":") &&
                Arrays.stream(name.split("/", -1)).noneMatch(p -> p.isEmpty() || p.equals(".") || p.equals(".."));
    }
    private static SortedMap<String, Path> classFiles(Path root) throws IOException {
        SortedMap<String, Path> result = new TreeMap<>();
        try (var paths = Files.walk(root)) {
            for (Path path : paths.toList()) {
                check(!Files.isSymbolicLink(path), "input directory contains a symbolic link");
                if (Files.isRegularFile(path) && path.getFileName().toString().endsWith(".class")) {
                    String entry = root.relativize(path).toString().replace('\\', '/');
                    check(safeEntry(entry), "unsafe input class entry");
                    result.put(entry, path);
                }
            }
        }
        return result;
    }
    private record Item(String entry, String status, String originalSha, String recompiledSha,
                        String reason, List<Map<String, Object>> differences) {
        Map<String, Object> json() {
            return Map.of("entry", entry, "status", status, "original_sha256", originalSha,
                    "recompiled_sha256", recompiledSha, "reason", reason, "differences", differences);
        }
    }
    private static final class Verification {
        final List<Item> results = new ArrayList<>();
        final List<String> originalOnly = new ArrayList<>(), errors = new ArrayList<>();
        String originalHash = "";
        long originalEntries;
        long count(String status) { return results.stream().filter(r -> r.status.equals(status)).count(); }
        boolean success() { return !results.isEmpty() && errors.isEmpty() && count("MATCH") == results.size(); }
        String summary() {
            return "selected=" + results.size() + " matched=" + count("MATCH") + " mismatched=" + count("MISMATCH") +
                    " original_missing=" + count("ORIGINAL_MISSING") + " unresolved=" + count("UNRESOLVED") +
                    " original_only=" + originalOnly.size() + " errors=" + errors.size() +
                    " selected_scope=" + (success() ? "MATCH" : "FAIL");
        }
        Map<String, Object> json() {
            Map<String, Object> out = new LinkedHashMap<>();
            out.put("schema_version", 1);
            out.put("tool", "RecoveredClassVerifier");
            out.put("policy", POLICY);
            out.put("scope", "exact relative .class entries present in recompiled directory; no multi-release overlay");
            out.put("target_classes_loaded_or_executed", false);
            out.put("selected_scope_matches", success());
            out.put("whole_original_jar_proven", false);
            out.put("original_jar_sha256", originalHash);
            out.put("original_class_entries", originalEntries);
            out.put("selected", results.size());
            out.put("matched", count("MATCH"));
            out.put("mismatched", count("MISMATCH"));
            out.put("original_missing", count("ORIGINAL_MISSING"));
            out.put("unresolved", count("UNRESOLVED"));
            out.put("original_only_count", originalOnly.size());
            out.put("original_only", originalOnly);
            out.put("errors", errors);
            out.put("results", results.stream().map(Item::json).toList());
            out.put("ignored", List.of("SourceFile", "SourceDebugExtension", "LineNumberTable", "LocalVariableTable", "LocalVariableTypeTable",
                    "unused constant-pool entries", "constant-pool numbering", "member declaration order", "ldc versus ldc_w encoding", "switch padding"));
            out.put("limits", List.of("Strict structural equality under the stated policy, not general behavioral equivalence or source identity.",
                    "No JVM type-flow verification, dependency resolution, target execution, resources or native implementation comparison.",
                    "Unknown attributes, record/module/type-annotation structures, preview classfiles, legacy jsr/ret and cyclic dynamic constants are unresolved.",
                    "Original-only entries are retained but not parsed or verified. A subset match does not establish full parity."));
            return out;
        }
    }
    private static Verification verify(Path original, Path recompiled) throws Exception {
        SortedMap<String, Path> selected = classFiles(recompiled);
        Verification result = new Verification();
        try (Original source = new Original(original)) {
            result.originalHash = source.hash;
            result.originalEntries = source.names.size();
            result.errors.addAll(source.errors);
            if (selected.isEmpty()) result.errors.add("no recompiled .class entries selected");
            for (String name : source.names) if (!selected.containsKey(name)) result.originalOnly.add(name);
            for (var entry : selected.entrySet()) {
                String name = entry.getKey(), oh = "", rh = "";
                try {
                    byte[] rebuilt;
                    try (InputStream in = Files.newInputStream(entry.getValue())) { rebuilt = bounded(in); }
                    rh = sha(rebuilt);
                    if (!source.names.contains(name)) {
                        result.results.add(new Item(name, "ORIGINAL_MISSING", "", rh, "no exact original entry", List.of()));
                        continue;
                    }
                    byte[] old = source.read(name);
                    oh = sha(old);
                    Snapshot a = new Parser(old).parse(), b = new Parser(rebuilt).parse();
                    String logical = name;
                    if (name.startsWith("META-INF/versions/")) {
                        int slash = name.indexOf('/', 18);
                        check(slash > 18 && Integer.parseInt(name.substring(18, slash)) >= 9, "invalid multi-release entry");
                        logical = name.substring(slash + 1);
                    }
                    check(logical.equals(a.name + ".class") && logical.equals(b.name + ".class"), "entry path disagrees with declared class name");
                    List<Map<String, Object>> differences = differences(a, b);
                    result.results.add(new Item(name, differences.isEmpty() ? "MATCH" : "MISMATCH", oh, rh,
                            differences.isEmpty() ? "" : "canonical class structure differs (first 40 differing facts retained)", differences));
                } catch (IOException | RuntimeException e) {
                    result.results.add(new Item(name, "UNRESOLVED", oh, rh, diagnostic(e), List.of()));
                }
            }
            if (source.zip != null && !source.hash.equals(sha(original))) result.errors.add("original JAR changed during verification");
        }
        return result;
    }
    private static List<Map<String, Object>> differences(Snapshot a, Snapshot b) {
        SortedSet<String> keys = new TreeSet<>(a.facts.keySet());
        keys.addAll(b.facts.keySet());
        List<Map<String, Object>> differences = new ArrayList<>();
        for (String key : keys) {
            String left = a.facts.get(key), right = b.facts.get(key);
            if (!Objects.equals(left, right)) {
                differences.add(Map.of("fact", key, "original", left == null ? "<absent>" : clipped(left),
                        "recompiled", right == null ? "<absent>" : clipped(right)));
                if (differences.size() == 40) break;
            }
        }
        return differences;
    }

    // Bounded reader and typed pool follow BytecodeIndex's approach, but retain values instead of redacting them.
    private static final class Reader {
        final byte[] bytes;
        final int end;
        int p;
        Reader(byte[] bytes) { this(bytes, 0, bytes.length); }
        Reader(byte[] bytes, int start, int end) { this.bytes = bytes; this.p = start; this.end = end; }
        void need(int n) { check(n >= 0 && n <= end - p, "truncated class structure at byte " + p); }
        int u1() { need(1); return bytes[p++] & 255; }
        int u2() { return (u1() << 8) | u1(); }
        long u4() { return ((long)u2() << 16) | u2(); }
        int s4() { return (int)u4(); }
        long bits8() { return (u4() << 32) | u4(); }
        void skip(int n) { need(n); p += n; }
        Reader slice(long n) {
            check(n >= 0 && n <= Integer.MAX_VALUE, "oversized structure");
            need((int)n);
            Reader r = new Reader(bytes, p, p + (int)n);
            p += (int)n;
            return r;
        }
        void done() { check(p == end, "unexpected trailing structure bytes at byte " + p); }
        String utf() {
            int n = u2();
            Reader r = slice(n);
            StringBuilder b = new StringBuilder(n);
            while (r.p < r.end) {
                int a = r.u1(), c;
                if (a >= 1 && a <= 127) c = a;
                else if (a >= 0xc0 && a <= 0xdf) {
                    int d = r.u1();
                    check((d & 0xc0) == 0x80, "invalid modified UTF-8 continuation");
                    c = ((a & 31) << 6) | (d & 63);
                    check(c >= 128 || a == 0xc0 && d == 0x80, "overlong modified UTF-8");
                } else if (a >= 0xe0 && a <= 0xef) {
                    int d = r.u1(), e = r.u1();
                    check((d & 0xc0) == 0x80 && (e & 0xc0) == 0x80, "invalid modified UTF-8 continuation");
                    c = ((a & 15) << 12) | ((d & 63) << 6) | (e & 63);
                    check(c >= 2048, "overlong modified UTF-8");
                } else throw new Problem("invalid modified UTF-8 lead byte");
                b.append((char)c);
            }
            return b.toString();
        }
    }
    private record Ref(int index) {}
    private record Bootstrap(int handle, int[] arguments) {}
    private record Snapshot(String name, SortedMap<String, String> facts) {}

    private static final class Pool {
        final int[] tags;
        final Object[] values;
        final Object[] resolved;
        final boolean[] resolving;
        final int major;
        List<Bootstrap> bootstraps = List.of();
        Pool(Reader r, int major) {
            this.major = major;
            int count = r.u2();
            check(count > 0, "empty constant pool");
            tags = new int[count]; values = new Object[count]; resolved = new Object[count]; resolving = new boolean[count];
            for (int i = 1; i < count; i++) {
                int tag = tags[i] = r.u1();
                switch (tag) {
                    case 1 -> values[i] = r.utf();
                    case 3, 4 -> values[i] = Long.toHexString(r.u4());
                    case 5, 6 -> {
                        values[i] = Long.toHexString(r.bits8());
                        check(i + 1 < count, "wide constant at final pool slot");
                        tags[++i] = -1;
                    }
                    case 7, 8, 16, 19, 20 -> values[i] = new int[]{r.u2()};
                    case 9, 10, 11, 12, 17, 18 -> values[i] = new int[]{r.u2(), r.u2()};
                    case 15 -> values[i] = new int[]{r.u1(), r.u2()};
                    default -> throw new Problem("unsupported constant pool tag " + tag);
                }
                if (tag == 15 || tag == 16 || tag == 18) check(major >= 51, "constant pool tag requires major 51");
                if (tag == 17) check(major >= 55, "dynamic constant requires major 55");
                if (tag == 19 || tag == 20) check(major >= 53, "module/package constant requires major 53");
            }
        }
        int tag(int i) { check(i > 0 && i < tags.length && tags[i] > 0, "invalid constant pool index " + i); return tags[i]; }
        void expect(int i, int... allowed) {
            int t = tag(i);
            for (int a : allowed) if (t == a) return;
            throw new Problem("constant pool type mismatch at index " + i);
        }
        int[] pair(int i) { tag(i); return (int[])values[i]; }
        String utf(int i) { expect(i, 1); return (String)values[i]; }
        String cls(int i) { expect(i, 7); String name = utf(pair(i)[0]); className(name, true); return name; }
        String desc(int ref) { expect(ref, 9, 10, 11, 17, 18); expect(pair(ref)[1], 12); return utf(pair(pair(ref)[1])[1]); }
        String memberName(int ref) { expect(ref, 9, 10, 11, 17, 18); expect(pair(ref)[1], 12); return utf(pair(pair(ref)[1])[0]); }
        void validate() {
            for (int i = 1; i < tags.length; i++) {
                int t = tags[i];
                switch (t) {
                    case -1, 1, 3, 4, 5, 6 -> { }
                    case 7 -> cls(i);
                    case 8, 19, 20 -> utf(pair(i)[0]);
                    case 12 -> { utf(pair(i)[0]); utf(pair(i)[1]); }
                    case 9, 10, 11 -> {
                        cls(pair(i)[0]); expect(pair(i)[1], 12);
                        name(memberName(i), t != 9); descriptor(desc(i), t != 9);
                    }
                    case 15 -> {
                        int kind = pair(i)[0], ref = pair(i)[1];
                        check(kind >= 1 && kind <= 9, "invalid MethodHandle kind");
                        if (kind <= 4) expect(ref, 9);
                        else if (kind == 9) expect(ref, 11);
                        else if ((kind == 6 || kind == 7) && major >= 52) expect(ref, 10, 11);
                        else expect(ref, 10);
                        expect(pair(ref)[1], 12);
                        String n = memberName(ref);
                        check(kind == 8 ? n.equals("<init>") : !n.equals("<init>") && !n.equals("<clinit>"), "invalid MethodHandle special name");
                    }
                    case 16 -> descriptor(utf(pair(i)[0]), true);
                    case 17, 18 -> {
                        expect(pair(i)[1], 12);
                        name(memberName(i), t == 18); descriptor(desc(i), t == 18);
                        check(!memberName(i).startsWith("<"), "invalid dynamic special name");
                        check(pair(i)[0] < bootstraps.size(), "missing bootstrap method");
                    }
                    default -> throw new Problem("unsupported constant pool structure");
                }
            }
            for (int i = 1; i < tags.length; i++) if (tags[i] > 0) resolve(i, 0);
        }
        Object resolve(int i, int depth) {
            int t = tag(i);
            check(depth < MAX_DEPTH, "constant/bootstrap graph exceeds depth bound");
            check(!resolving[i], "unsupported cyclic dynamic constant/bootstrap graph");
            if (resolved[i] != null) return resolved[i];
            resolving[i] = true;
            Object value;
            if (t == 1 || t >= 3 && t <= 6) value = List.of(t, values[i]);
            else if (t == 7 || t == 8 || t == 16 || t == 19 || t == 20) value = List.of(t, resolve(pair(i)[0], depth + 1));
            else if (t == 9 || t == 10 || t == 11 || t == 12) value = List.of(t, resolve(pair(i)[0], depth + 1), resolve(pair(i)[1], depth + 1));
            else if (t == 15) value = List.of(t, pair(i)[0], resolve(pair(i)[1], depth + 1));
            else if (t == 17 || t == 18) value = List.of(t, bootstrap(pair(i)[0], depth + 1), resolve(pair(i)[1], depth + 1));
            else throw new Problem("unsupported constant resolution");
            resolving[i] = false;
            resolved[i] = value;
            return value;
        }
        Object bootstrap(int index, int depth) {
            check(index >= 0 && index < bootstraps.size(), "missing bootstrap method");
            check(depth < MAX_DEPTH, "bootstrap graph exceeds depth bound");
            Bootstrap b = bootstraps.get(index);
            List<Object> arguments = new ArrayList<>();
            for (int ref : b.arguments) arguments.add(resolve(ref, depth + 1));
            return List.of(resolve(b.handle, depth + 1), arguments);
        }
        Object normalize(Object value, int depth) {
            check(depth < MAX_DEPTH, "canonical structure exceeds depth bound");
            if (value instanceof Ref ref) return resolve(ref.index, 0);
            if (value instanceof List<?> list) return list.stream().map(v -> normalize(v, depth + 1)).toList();
            return value;
        }
    }

    private static void className(String text, boolean array) {
        if (array && text.startsWith("[")) { descriptor(text, false); return; }
        check(!text.isEmpty() && !text.startsWith("/") && !text.endsWith("/") && !text.contains("//"), "invalid class name");
        for (int i = 0; i < text.length(); i++) check(".;[".indexOf(text.charAt(i)) < 0, "invalid class name");
    }
    private static void name(String text, boolean method) {
        if (method && (text.equals("<init>") || text.equals("<clinit>"))) return;
        check(!text.isEmpty(), "empty member name");
        String forbidden = method ? ".;[/<>" : ".;[/";
        for (int i = 0; i < text.length(); i++) check(forbidden.indexOf(text.charAt(i)) < 0, "invalid member name");
    }
    private static void descriptor(String text, boolean method) {
        int[] p = {0};
        if (method) {
            check(!text.isEmpty() && text.charAt(p[0]++) == '(', "invalid method descriptor");
            int slots = 0;
            while (p[0] < text.length() && text.charAt(p[0]) != ')') {
                char first = text.charAt(p[0]); type(text, p, false);
                slots += first == 'J' || first == 'D' ? 2 : 1;
            }
            check(slots <= 255 && p[0] < text.length() && text.charAt(p[0]++) == ')', "invalid parameter descriptor");
            type(text, p, true);
        } else type(text, p, false);
        check(p[0] == text.length(), "trailing descriptor bytes");
    }
    private static void type(String text, int[] p, boolean allowVoid) {
        check(p[0] < text.length(), "truncated descriptor");
        char c = text.charAt(p[0]++);
        if ("BCDFIJSZ".indexOf(c) >= 0 || c == 'V' && allowVoid) return;
        if (c == '[') {
            int dimensions = 1;
            while (p[0] < text.length() && text.charAt(p[0]) == '[') { dimensions++; p[0]++; }
            check(dimensions <= 255, "too many array dimensions");
            type(text, p, false); return;
        }
        if (c == 'L') {
            int end = text.indexOf(';', p[0]);
            check(end > p[0], "invalid object descriptor");
            className(text.substring(p[0], end), false); p[0] = end + 1; return;
        }
        throw new Problem("invalid descriptor type");
    }
    private static int argumentSlots(String desc) {
        int[] p = {1}; int slots = 0;
        while (desc.charAt(p[0]) != ')') {
            char c = desc.charAt(p[0]); type(desc, p, false); slots += c == 'J' || c == 'D' ? 2 : 1;
        }
        return slots;
    }

    private static final class Parser {
        final Reader in;
        final SortedMap<String, Object> facts = new TreeMap<>();
        Pool cp;
        int major;
        String className;
        Parser(byte[] bytes) { check(bytes.length <= MAX_CLASS, "class exceeds bound"); in = new Reader(bytes); }
        void fact(String key, Object value) { check(facts.put(key, value) == null, "duplicate canonical fact " + key); }
        Snapshot parse() {
            check(in.u4() == 0xcafebabeL, "invalid classfile magic");
            int minor = in.u2(); major = in.u2();
            check(major >= 45 && major <= 69, "unsupported classfile major " + major);
            check(minor == 0 || major == 45 && minor <= 3, "unsupported minor/preview classfile version");
            cp = new Pool(in, major);
            int flags = in.u2();
            check((flags & 0x8000) == 0, "unsupported module class");
            className = cp.cls(in.u2()); className(className, false);
            int parent = in.u2();
            fact("class/version", List.of(major, minor));
            fact("class/declaration", List.of(flags, className, parent == 0 ? "" : cp.cls(parent)));
            List<String> interfaces = new ArrayList<>();
            for (int n = in.u2(); n > 0; n--) interfaces.add(cp.cls(in.u2()));
            fact("class/interfaces", interfaces);
            members(false); members(true);
            attributes(in, "class", "class", null);
            in.done(); cp.validate();
            SortedMap<String, String> canonical = new TreeMap<>();
            facts.forEach((k, v) -> canonical.put(k, json(cp.normalize(v, 0))));
            List<String> bootstraps = new ArrayList<>();
            for (int i = 0; i < cp.bootstraps.size(); i++) bootstraps.add(json(cp.bootstrap(i, 0)));
            Collections.sort(bootstraps);
            canonical.put("class/bootstrap-methods", json(bootstraps));
            return new Snapshot(className, canonical);
        }
        void members(boolean method) {
            Set<String> seen = new HashSet<>();
            for (int n = in.u2(); n > 0; n--) {
                int flags = in.u2(); String name = cp.utf(in.u2()), desc = cp.utf(in.u2());
                name(name, method); descriptor(desc, method);
                String key = (method ? "method/" : "field/") + json(List.of(name, desc));
                check(seen.add(key), "duplicate member declaration");
                fact(key + "/declaration", flags);
                Method m = method ? new Method(name, desc, flags) : null;
                attributes(in, method ? "method" : "field", key, m);
                if (method) check(m.code == ((flags & (0x100 | 0x400)) == 0), "Code presence conflicts with native/abstract flags");
                Object constant = facts.get(key + "/ConstantValue");
                if (!method && constant instanceof Ref ref) {
                    int expected = switch (desc) {
                        case "J" -> 5; case "F" -> 4; case "D" -> 6; case "Ljava/lang/String;" -> 8;
                        default -> desc.length() == 1 && "BCISZ".contains(desc) ? 3 : -1;
                    };
                    check(cp.tag(ref.index) == expected, "ConstantValue descriptor mismatch");
                }
            }
        }
        void attributes(Reader source, String context, String key, Method method) {
            Set<String> seen = new HashSet<>();
            for (int n = source.u2(); n > 0; n--) {
                String attr = cp.utf(source.u2()); Reader r = source.slice(source.u4());
                check(seen.add(attr), "duplicate attribute " + attr);
                String attributeKey = key + "/" + attr;
                switch (attr) {
                    case "Code" -> {
                        check(context.equals("method"), "misplaced Code");
                        method.code = true; code(r, key, method);
                    }
                    case "ConstantValue" -> {
                        check(context.equals("field"), "misplaced ConstantValue");
                        int ref = r.u2(); cp.expect(ref, 3, 4, 5, 6, 8); fact(attributeKey, new Ref(ref));
                    }
                    case "Signature" -> {
                        check(!context.equals("code"), "misplaced Signature");
                        fact(attributeKey, cp.utf(r.u2()));
                    }
                    case "Synthetic", "Deprecated" -> {
                        check(!context.equals("code"), "misplaced declaration marker"); fact(attributeKey, true);
                    }
                    case "Exceptions" -> {
                        check(context.equals("method"), "misplaced Exceptions");
                        List<String> exceptions = new ArrayList<>();
                        for (int count = r.u2(); count > 0; count--) exceptions.add(cp.cls(r.u2()));
                        fact(attributeKey, exceptions);
                    }
                    case "BootstrapMethods" -> {
                        check(context.equals("class") && major >= 51, "misplaced/unsupported BootstrapMethods");
                        List<Bootstrap> bootstraps = new ArrayList<>();
                        for (int count = r.u2(); count > 0; count--) {
                            int handle = r.u2(); cp.expect(handle, 15);
                            check(cp.pair(handle)[0] == 6 || cp.pair(handle)[0] == 8, "invalid bootstrap handle kind");
                            int[] arguments = new int[r.u2()];
                            for (int j = 0; j < arguments.length; j++) {
                                arguments[j] = r.u2(); cp.expect(arguments[j], 3, 4, 5, 6, 7, 8, 15, 16, 17);
                            }
                            bootstraps.add(new Bootstrap(handle, arguments));
                        }
                        cp.bootstraps = bootstraps;
                    }
                    case "SourceFile" -> { check(context.equals("class"), "misplaced SourceFile"); cp.utf(r.u2()); }
                    case "SourceDebugExtension" -> { check(context.equals("class"), "misplaced SourceDebugExtension"); r.skip(r.end - r.p); }
                    case "LineNumberTable" -> {
                        check(context.equals("code"), "misplaced LineNumberTable");
                        for (int count = r.u2(); count > 0; count--) { method.label(r.u2(), false); r.u2(); }
                    }
                    case "LocalVariableTable", "LocalVariableTypeTable" -> {
                        check(context.equals("code"), "misplaced local variable table");
                        for (int count = r.u2(); count > 0; count--) {
                            int start = r.u2(), length = r.u2();
                            method.label(start, false); method.label(start + length, true);
                            cp.utf(r.u2()); String desc = cp.utf(r.u2());
                            int slot = r.u2(), width = 1;
                            if (attr.equals("LocalVariableTable")) { descriptor(desc, false); width = desc.equals("J") || desc.equals("D") ? 2 : 1; }
                            local(slot, width, method.maxLocals);
                        }
                    }
                    case "StackMapTable" -> {
                        check(context.equals("code") && major >= 50, "misplaced/unsupported StackMapTable");
                        fact(attributeKey, stackMap(r, method));
                    }
                    case "InnerClasses" -> {
                        check(context.equals("class"), "misplaced InnerClasses");
                        List<Object> classes = new ArrayList<>();
                        for (int count = r.u2(); count > 0; count--) {
                            String inner = cp.cls(r.u2()); int outer = r.u2(), name = r.u2();
                            classes.add(List.of(inner, outer == 0 ? "" : cp.cls(outer), name == 0 ? "" : cp.utf(name), r.u2()));
                        }
                        fact(attributeKey, classes);
                    }
                    case "EnclosingMethod" -> {
                        check(context.equals("class"), "misplaced EnclosingMethod");
                        String owner = cp.cls(r.u2()); int ref = r.u2();
                        if (ref != 0) cp.expect(ref, 12);
                        fact(attributeKey, List.of(owner, ref == 0 ? "" : new Ref(ref)));
                    }
                    case "NestHost" -> { check(context.equals("class") && major >= 55, "misplaced NestHost"); fact(attributeKey, cp.cls(r.u2())); }
                    case "NestMembers", "PermittedSubclasses" -> {
                        check(context.equals("class") && major >= (attr.equals("NestMembers") ? 55 : 61), "misplaced/unsupported class list");
                        List<String> classes = new ArrayList<>();
                        for (int count = r.u2(); count > 0; count--) classes.add(cp.cls(r.u2()));
                        fact(attributeKey, classes);
                    }
                    case "MethodParameters" -> {
                        check(context.equals("method") && major >= 52, "misplaced MethodParameters");
                        List<Object> parameters = new ArrayList<>();
                        for (int count = r.u1(); count > 0; count--) {
                            int name = r.u2(); parameters.add(List.of(name == 0 ? "" : cp.utf(name), r.u2()));
                        }
                        fact(attributeKey, parameters);
                    }
                    case "RuntimeVisibleAnnotations", "RuntimeInvisibleAnnotations" -> {
                        check(!context.equals("code"), "misplaced annotations");
                        List<Object> annotations = new ArrayList<>();
                        for (int count = r.u2(); count > 0; count--) annotations.add(annotation(r, 0));
                        fact(attributeKey, annotations);
                    }
                    case "RuntimeVisibleParameterAnnotations", "RuntimeInvisibleParameterAnnotations" -> {
                        check(context.equals("method"), "misplaced parameter annotations");
                        List<Object> parameters = new ArrayList<>();
                        for (int count = r.u1(); count > 0; count--) {
                            List<Object> annotations = new ArrayList<>();
                            for (int size = r.u2(); size > 0; size--) annotations.add(annotation(r, 0));
                            parameters.add(annotations);
                        }
                        fact(attributeKey, parameters);
                    }
                    case "AnnotationDefault" -> {
                        check(context.equals("method"), "misplaced AnnotationDefault"); fact(attributeKey, element(r, 0));
                    }
                    default -> throw new Problem("unsupported " + context + " attribute " + attr);
                }
                r.done();
            }
        }
        Object annotation(Reader r, int depth) {
            check(depth < MAX_DEPTH, "annotation exceeds depth bound");
            String type = cp.utf(r.u2()); descriptor(type, false);
            List<Object> values = new ArrayList<>();
            Set<String> names = new HashSet<>();
            for (int n = r.u2(); n > 0; n--) {
                String name = cp.utf(r.u2()); check(names.add(name), "duplicate annotation element");
                values.add(List.of(name, element(r, depth + 1)));
            }
            return List.of(type, values);
        }
        Object element(Reader r, int depth) {
            check(depth < MAX_DEPTH, "annotation element exceeds depth bound");
            char tag = (char)r.u1();
            switch (tag) {
                case 'B', 'C', 'I', 'S', 'Z', 'D', 'F', 'J', 's' -> {
                    int ref = r.u2();
                    cp.expect(ref, switch (tag) { case 'D' -> 6; case 'F' -> 4; case 'J' -> 5; case 's' -> 1; default -> 3; });
                    return List.of(String.valueOf(tag), new Ref(ref));
                }
                case 'e' -> { return List.of("e", cp.utf(r.u2()), cp.utf(r.u2())); }
                case 'c' -> { return List.of("c", cp.utf(r.u2())); }
                case '@' -> { return List.of("@", annotation(r, depth + 1)); }
                case '[' -> {
                    List<Object> values = new ArrayList<>();
                    for (int n = r.u2(); n > 0; n--) values.add(element(r, depth + 1));
                    return List.of("[", values);
                }
                default -> throw new Problem("unsupported annotation element tag");
            }
        }

        void code(Reader r, String key, Method m) {
            int maxStack = r.u2(); m.maxLocals = r.u2();
            check(argumentSlots(m.desc) + ((m.flags & 8) == 0 ? 1 : 0) <= m.maxLocals, "parameters exceed max_locals");
            long length = r.u4(); check(length > 0 && length <= 65535, "invalid Code length");
            Reader code = r.slice(length); m.length = (int)length;
            int start = code.p;
            List<Instruction> instructions = new ArrayList<>();
            while (code.p < code.end) {
                int pc = code.p - start, op = code.u1();
                check(op <= 201, "reserved/unsupported opcode " + op);
                check(op != 168 && op != 169 && op != 201, "unsupported legacy jsr/ret subroutine");
                m.boundaries.put(pc, instructions.size()); m.opcodes.put(pc, op);
                List<Object> operands = new ArrayList<>();
                int canonicalOp = op == 19 ? 18 : op;
                switch (op) {
                    case 16 -> operands.add((int)(byte)code.u1());
                    case 17 -> operands.add((int)(short)code.u2());
                    case 18, 19, 20 -> {
                        int ref = op == 18 ? code.u1() : code.u2();
                        cp.expect(ref, 3, 4, 5, 6, 7, 8, 15, 16, 17);
                        int tag = cp.tag(ref);
                        boolean wide = tag == 5 || tag == 6 || tag == 17 && (cp.desc(ref).equals("J") || cp.desc(ref).equals("D"));
                        check(wide == (op == 20), "ldc category mismatch");
                        operands.add(new Ref(ref));
                    }
                    case 21, 22, 23, 24, 25, 54, 55, 56, 57, 58 -> {
                        int slot = code.u1(); local(slot, localWidth(op), m.maxLocals); operands.add(slot);
                    }
                    case 132 -> { int slot = code.u1(); local(slot, 1, m.maxLocals); operands.add(slot); operands.add((int)(byte)code.u1()); }
                    case 153, 154, 155, 156, 157, 158, 159, 160, 161, 162, 163, 164, 165, 166, 167, 198, 199 ->
                            operands.add(target(pc, (short)code.u2(), m.length));
                    case 200 -> operands.add(target(pc, code.s4(), m.length));
                    case 170, 171 -> {
                        while (((code.p - start) & 3) != 0) check(code.u1() == 0, "nonzero switch padding");
                        operands.add(target(pc, code.s4(), m.length));
                        if (op == 170) {
                            int low = code.s4(), high = code.s4(); long count = (long)high - low + 1;
                            check(count > 0 && count <= (code.end - code.p) / 4, "invalid/truncated tableswitch");
                            operands.add(low); operands.add(high);
                            for (int i = 0; i < count; i++) operands.add(target(pc, code.s4(), m.length));
                        } else {
                            int count = code.s4(); check(count >= 0 && count <= (code.end - code.p) / 8, "invalid/truncated lookupswitch");
                            int previous = 0;
                            for (int i = 0; i < count; i++) {
                                int match = code.s4(); check(i == 0 || match > previous, "unordered lookupswitch keys"); previous = match;
                                operands.add(match); operands.add(target(pc, code.s4(), m.length));
                            }
                        }
                    }
                    case 178, 179, 180, 181 -> { int ref = code.u2(); cp.expect(ref, 9); operands.add(new Ref(ref)); }
                    case 182, 183, 184, 185 -> {
                        int ref = code.u2();
                        if (op == 185) cp.expect(ref, 11);
                        else if ((op == 183 || op == 184) && major >= 52) cp.expect(ref, 10, 11);
                        else cp.expect(ref, 10);
                        String name = cp.memberName(ref);
                        check(!name.equals("<clinit>") && (!name.equals("<init>") || op == 183), "invalid invocation special name");
                        operands.add(new Ref(ref));
                        if (op == 185) {
                            int count = code.u1();
                            check(code.u1() == 0 && count == argumentSlots(cp.desc(ref)) + 1, "invalid invokeinterface operands");
                            operands.add(count);
                        }
                    }
                    case 186 -> {
                        check(major >= 51, "invokedynamic requires major 51");
                        int ref = code.u2(); cp.expect(ref, 18); check(code.u2() == 0, "nonzero invokedynamic reserved operands");
                        operands.add(new Ref(ref));
                    }
                    case 187, 189, 192, 193, 197 -> {
                        int ref = code.u2(); String name = cp.cls(ref);
                        check(op != 187 || !name.startsWith("["), "new targets array");
                        operands.add(new Ref(ref));
                        if (op == 197) {
                            int dimensions = code.u1(), available = 0;
                            while (available < name.length() && name.charAt(available) == '[') available++;
                            check(dimensions > 0 && dimensions <= available, "invalid multianewarray dimensions"); operands.add(dimensions);
                        }
                    }
                    case 188 -> { int type = code.u1(); check(type >= 4 && type <= 11, "invalid newarray type"); operands.add(type); }
                    case 196 -> {
                        int modified = code.u1();
                        check(modified >= 21 && modified <= 25 || modified >= 54 && modified <= 58 || modified == 132, "unsupported/invalid wide opcode");
                        int slot = code.u2(); local(slot, localWidth(modified), m.maxLocals);
                        operands.add(modified); operands.add(slot);
                        if (modified == 132) operands.add((int)(short)code.u2());
                    }
                    default -> {
                        if (op >= 26 && op <= 45) local((op - 26) % 4, (op - 26) / 4 == 1 || (op - 26) / 4 == 3 ? 2 : 1, m.maxLocals);
                        if (op >= 59 && op <= 78) local((op - 59) % 4, (op - 59) / 4 == 1 || (op - 59) / 4 == 3 ? 2 : 1, m.maxLocals);
                    }
                }
                instructions.add(new Instruction(canonicalOp, operands));
            }
            code.done(); m.boundaries.put(m.length, instructions.size());
            fact(key + "/Code/limits", List.of(maxStack, m.maxLocals));
            for (int i = 0; i < instructions.size(); i++) {
                Instruction instruction = instructions.get(i);
                List<Object> operands = instruction.operands.stream().map(o -> o instanceof Target t ? (Object)List.of("target", m.label(t.pc, false)) : o).toList();
                fact(key + "/Code/instruction/" + String.format(Locale.ROOT, "%05d", i), List.of(instruction.opcode, operands));
            }
            List<Object> handlers = new ArrayList<>();
            for (int n = r.u2(); n > 0; n--) {
                int from = r.u2(), to = r.u2(), handler = r.u2(), type = r.u2();
                check(from < to, "empty/reversed exception handler range");
                String catchType = type == 0 ? "" : cp.cls(type);
                if (type != 0) className(catchType, false);
                handlers.add(List.of(m.label(from, false), m.label(to, true), m.label(handler, false), catchType));
            }
            fact(key + "/Code/exception-table", handlers);
            attributes(r, "code", key + "/Code", m);
        }
        List<Object> stackMap(Reader r, Method m) {
            List<Object> frames = new ArrayList<>();
            int previous = -1;
            for (int n = r.u2(); n > 0; n--) {
                int tag = r.u1(), delta;
                List<Object> locals = new ArrayList<>(), stack = new ArrayList<>();
                if (tag <= 63) delta = tag;
                else if (tag <= 127) { delta = tag - 64; stack.add(verificationType(r, m)); }
                else if (tag == 247) { delta = r.u2(); stack.add(verificationType(r, m)); }
                else if (tag >= 248 && tag <= 251) delta = r.u2();
                else if (tag >= 252 && tag <= 254) {
                    delta = r.u2();
                    for (int i = 0; i < tag - 251; i++) locals.add(verificationType(r, m));
                } else if (tag == 255) {
                    delta = r.u2();
                    for (int size = r.u2(); size > 0; size--) locals.add(verificationType(r, m));
                    for (int size = r.u2(); size > 0; size--) stack.add(verificationType(r, m));
                } else throw new Problem("reserved stack map frame tag");
                long offset = (long)previous + delta + 1;
                check(offset < m.length, "stack map offset outside Code");
                previous = (int)offset;
                int kind = tag <= 63 || tag == 251 ? 0 : tag <= 127 || tag == 247 ? 1 : tag;
                frames.add(List.of(kind, m.label(previous, false), locals, stack));
            }
            return frames;
        }
        Object verificationType(Reader r, Method m) {
            int tag = r.u1();
            check(tag <= 8, "invalid stack map verification type");
            if (tag == 7) { int ref = r.u2(); cp.expect(ref, 7); return List.of(tag, new Ref(ref)); }
            if (tag == 8) {
                int offset = r.u2();
                check(Objects.equals(m.opcodes.get(offset), 187), "uninitialized stack map offset does not name new");
                return List.of(tag, m.label(offset, false));
            }
            return List.of(tag);
        }
    }
    private record Instruction(int opcode, List<Object> operands) {}
    private record Target(int pc) {}
    private static Target target(int pc, int displacement, int length) {
        long target = (long)pc + displacement;
        check(target >= 0 && target < length, "branch target outside Code");
        return new Target((int)target);
    }
    private static final class Method {
        final String name, desc;
        final int flags;
        final Map<Integer, Integer> boundaries = new HashMap<>(), opcodes = new HashMap<>();
        boolean code;
        int maxLocals, length;
        Method(String name, String desc, int flags) { this.name = name; this.desc = desc; this.flags = flags; }
        int label(int pc, boolean allowEnd) {
            check(pc >= 0 && (pc < length || allowEnd && pc == length) && boundaries.containsKey(pc), "offset is not an instruction boundary");
            return boundaries.get(pc);
        }
    }
    private static void local(int slot, int width, int max) { check(slot >= 0 && slot + width <= max, "local index exceeds max_locals"); }
    private static int localWidth(int op) { return op == 22 || op == 24 || op == 55 || op == 57 ? 2 : 1; }

    private static final List<String> TESTS = new ArrayList<>();
    private static void test(String label, boolean passed) {
        check(passed, "self-test failed: " + label);
        TESTS.add(label);
        System.out.println("PASS " + label);
    }
    private static Path compile(Path work, String label, String source, String release, String... extra) throws Exception {
        Path dir = work.resolve(label), src = dir.resolve("src/fixture/Sample.java"), classes = dir.resolve("classes");
        Files.createDirectories(src.getParent()); Files.createDirectories(classes);
        Files.writeString(src, source, StandardCharsets.UTF_8);
        List<String> options = new ArrayList<>(List.of("--release", release, "-proc:none", "-implicit:none", "-encoding", "UTF-8",
                "-classpath", classes.toString(), "-sourcepath", src.getParent().toString(), "-d", classes.toString()));
        options.addAll(List.of(extra)); options.add(src.toString());
        ByteArrayOutputStream log = new ByteArrayOutputStream();
        var compiler = ToolProvider.getSystemJavaCompiler();
        check(compiler != null, "self-test requires a JDK compiler");
        int exit = compiler.run(null, log, log, options.toArray(String[]::new));
        Files.writeString(dir.resolve("compiler.log"), log.toString(StandardCharsets.UTF_8), StandardCharsets.UTF_8);
        check(exit == 0, "self-test fixture compilation failed: " + label);
        return classes;
    }
    private static Snapshot snapshot(Path classes) throws IOException {
        return new Parser(Files.readAllBytes(classes.resolve("fixture/Sample.class"))).parse();
    }
    private static void equivalent(String label, Path left, Path right, boolean expected) throws Exception {
        test(label, differences(snapshot(left), snapshot(right)).isEmpty() == expected);
    }
    private static byte[] replaceUtf(byte[] bytes, String old, String replacement) {
        byte[] changed = bytes.clone(); Reader r = new Reader(changed); r.skip(8);
        int count = r.u2(), edits = 0;
        for (int i = 1; i < count; i++) {
            int tag = r.u1();
            switch (tag) {
                case 1 -> {
                    int start = r.p; String value = r.utf();
                    if (value.equals(old)) {
                        byte[] utf = replacement.getBytes(StandardCharsets.UTF_8);
                        check(utf.length == r.p - start - 2, "test UTF replacement must preserve length");
                        System.arraycopy(utf, 0, changed, start + 2, utf.length); edits++;
                    }
                }
                case 3, 4, 9, 10, 11, 12, 17, 18 -> r.skip(4);
                case 5, 6 -> { r.skip(8); i++; }
                case 7, 8, 16, 19, 20 -> r.skip(2);
                case 15 -> r.skip(3);
                default -> throw new Problem("invalid self-test pool");
            }
        }
        check(edits == 1, "test expected exactly one UTF constant");
        return changed;
    }
    private static void refused(String label, byte[] bytes, String reason) {
        try { new Parser(bytes).parse(); }
        catch (Problem e) { test(label, e.getMessage().contains(reason)); return; }
        throw new Problem("self-test failed: accepted " + label);
    }
    /** Only the selected Code payload is changed; the fixture is never defined in a JVM. */
    private static byte[] mutateMethod(byte[] bytes, String method, java.util.function.Consumer<Reader> mutation) {
        byte[] changed = bytes.clone(); Reader r = new Reader(changed);
        r.skip(6); int major = r.u2(); Pool cp = new Pool(r, major);
        r.skip(6); r.skip(2 * r.u2());
        for (int n = r.u2(); n > 0; n--) {
            r.skip(6);
            for (int attrs = r.u2(); attrs > 0; attrs--) { r.u2(); r.slice(r.u4()); }
        }
        int edits = 0;
        for (int n = r.u2(); n > 0; n--) {
            r.u2(); String name = cp.utf(r.u2()); r.u2();
            for (int attrs = r.u2(); attrs > 0; attrs--) {
                String attr = cp.utf(r.u2()); Reader data = r.slice(r.u4());
                if (name.equals(method) && attr.equals("Code")) { mutation.accept(data); edits++; }
            }
        }
        check(edits == 1, "self-test expected exactly one Code target");
        return changed;
    }
    private static Reader instructionBytes(Reader code) {
        code.skip(4); return code.slice(code.u4());
    }
    /** Small supplemental classfile fixture writer, used for CONSTANT_Dynamic unavailable in Java syntax. */
    private static final class TestPool {
        final List<byte[]> entries = new ArrayList<>();
        int utf(String text) throws IOException {
            ByteArrayOutputStream bytes = new ByteArrayOutputStream();
            try (DataOutputStream out = new DataOutputStream(bytes)) { out.writeByte(1); out.writeUTF(text); }
            entries.add(bytes.toByteArray()); return entries.size();
        }
        int entry(int tag, int... operands) throws IOException {
            ByteArrayOutputStream bytes = new ByteArrayOutputStream();
            try (DataOutputStream out = new DataOutputStream(bytes)) {
                out.writeByte(tag);
                for (int i = 0; i < operands.length; i++) {
                    if (tag == 15 && i == 0) out.writeByte(operands[i]); else out.writeShort(operands[i]);
                }
            }
            entries.add(bytes.toByteArray()); return entries.size();
        }
        void write(DataOutputStream out) throws IOException {
            out.writeShort(entries.size() + 1);
            for (byte[] bytes : entries) out.write(bytes);
        }
    }
    private static byte[] dynamicConstant(boolean padding, boolean cycle, String argument) throws IOException {
        TestPool p = new TestPool();
        if (padding) p.utf("unused-pool-padding");
        int self = p.entry(7, p.utf("fixture/Sample")), parent = p.entry(7, p.utf("java/lang/Object"));
        int name = p.utf("value"), desc = p.utf("()Ljava/lang/Object;"), code = p.utf("Code"), bootstrap = p.utf("BootstrapMethods");
        int owner = p.entry(7, p.utf("java/lang/invoke/ConstantBootstraps"));
        int nt = p.entry(12, p.utf("explicitCast"), p.utf("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;"));
        int handle = p.entry(15, 6, p.entry(10, owner, nt));
        int arg = p.entry(8, p.utf(argument));
        int dynamic = p.entry(17, 0, p.entry(12, p.utf("constant"), p.utf("Ljava/lang/Object;")));
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (DataOutputStream out = new DataOutputStream(bytes)) {
            out.writeInt(0xcafebabe); out.writeShort(0); out.writeShort(55); p.write(out);
            out.writeShort(0x21); out.writeShort(self); out.writeShort(parent); out.writeShort(0); out.writeShort(0);
            out.writeShort(1); // one public static method; no constructor is needed
            out.writeShort(9); out.writeShort(name); out.writeShort(desc); out.writeShort(1);
            out.writeShort(code); out.writeInt(15); out.writeShort(1); out.writeShort(0); out.writeInt(3);
            out.writeByte(18); out.writeByte(dynamic); out.writeByte(176); out.writeShort(0); out.writeShort(0);
            out.writeShort(1); out.writeShort(bootstrap); out.writeInt(8);
            out.writeShort(1); out.writeShort(handle); out.writeShort(1); out.writeShort(cycle ? dynamic : arg);
        }
        return bytes.toByteArray();
    }
    private static void selfTest() throws Exception {
        TESTS.clear();
        Path work = Path.of("build/deobfuscation/recompile-proof/self-test").toAbsolutePath();
        Files.createDirectories(work);
        String source = """
                package fixture;
                public class Sample {
                    public static final int MAGIC = 7;
                    public static final long WIDE = 9223372036854775806L;
                    public static final double SIGNED = -0.0d;
                    public String a() { return "alpha"; }
                    public String b() { return "beta"; }
                    public int f(int x) {
                        try { if (x < 0) throw new IllegalArgumentException("negative"); return x + MAGIC; }
                        catch (IllegalArgumentException e) { return -2; }
                    }
                    public int dense(int x) { switch(x) { case 1: return 7; case 2: return 9; case 3: return 4; default: return 0; } }
                    public int sparse(int x) { switch(x) { case -100: return 7; case 200: return 9; default: return 0; } }
                }
                """;
        Path base = compile(work, "baseline", source, "8", "-g");
        Path debug = compile(work, "no-debug", source, "8", "-g:none");
        equivalent("debug attributes ignored", base, debug, true);
        String reordered = source.replace("public String a() { return \"alpha\"; }\n    public String b() { return \"beta\"; }",
                "public String b() { return \"beta\"; }\n    public String a() { return \"alpha\"; }");
        check(!source.equals(reordered), "CP-order fixture did not change source");
        Path cpOrder = compile(work, "cp-order", reordered, "8", "-g:none");
        byte[] db = Files.readAllBytes(debug.resolve("fixture/Sample.class")), cb = Files.readAllBytes(cpOrder.resolve("fixture/Sample.class"));
        Pool dp = poolOf(db), cp = poolOf(cb);
        test("fixture really changes string CP indices", stringIndex(dp, "alpha") != stringIndex(cp, "alpha"));
        equivalent("resolved CP order and method order", debug, cpOrder, true);
        String padding = "public static String[] padding() { return new String[]{" +
                String.join(",", java.util.stream.IntStream.range(0, 180).mapToObj(i -> "\"padding" + i + "\"").toList()) + "}; }";
        String choosing = "public String choose(int n) { String v = \"alpha\"; if(n == 0) return v; " +
                "switch(n) { case 1: return \"beta\"; case 2: return \"gamma\"; case 3: return \"delta\"; default: return \"other\"; } }";
        Path lowCp = compile(work, "ldc-low", "package fixture; public class Sample {" + choosing + padding + "}", "8", "-g:none");
        Path highCp = compile(work, "ldc-high", "package fixture; public class Sample {" + padding + choosing + "}", "8", "-g:none");
        test("fixture crosses ldc u1/u2 CP boundary", stringIndex(poolOf(Files.readAllBytes(lowCp.resolve("fixture/Sample.class"))), "alpha") < 256 &&
                stringIndex(poolOf(Files.readAllBytes(highCp.resolve("fixture/Sample.class"))), "alpha") > 255);
        equivalent("ldc widening branch targets switch alignment and stack maps", lowCp, highCp, true);
        equivalent("changed integer constant rejected", base, compile(work, "constant", source.replace("MAGIC = 7", "MAGIC = 8"), "8", "-g"), false);
        equivalent("changed long constant rejected", base, compile(work, "long", source.replace("9223372036854775806L", "9223372036854775805L"), "8", "-g"), false);
        equivalent("floating signed zero bits rejected", base, compile(work, "float", source.replace("-0.0d", "0.0d"), "8", "-g"), false);
        equivalent("changed string constant rejected", base, compile(work, "string", source.replace("\"alpha\"", "\"omega\""), "8", "-g"), false);
        equivalent("changed branch rejected", base, compile(work, "branch", source.replace("x < 0", "x <= 0"), "8", "-g"), false);
        equivalent("changed catch rejected", base, compile(work, "catch", source.replace("catch (IllegalArgumentException", "catch (RuntimeException"), "8", "-g"), false);
        equivalent("changed descriptor rejected", base, compile(work, "descriptor", source.replace("f(int x)", "f(short x)"), "8", "-g"), false);
        equivalent("changed access rejected", base, compile(work, "access", source.replace("public int f(", "private int f("), "8", "-g"), false);
        equivalent("changed switch key rejected", base, compile(work, "switch", source.replace("case 200:", "case 201:"), "8", "-g"), false);
        String dynamic = """
                package fixture;
                import java.util.function.IntUnaryOperator;
                public class Sample {
                    public String join(int x) { return "prefix=" + x; }
                    public IntUnaryOperator lambda() { return x -> x + 7; }
                }
                """;
        Path indy = compile(work, "indy", dynamic, "17", "-g");
        Path indyNoDebug = compile(work, "indy-no-debug", dynamic, "17", "-g:none");
        equivalent("invokedynamic bootstrap and lambda debug pass", indy, indyNoDebug, true);
        test("fixture contains bootstrap linkage", snapshot(indy).facts.get("class/bootstrap-methods").contains("StringConcatFactory"));
        equivalent("changed bootstrap argument rejected", indy, compile(work, "indy-changed", dynamic.replace("prefix=", "suffix="), "17", "-g"), false);
        String annotated = """
                package fixture;
                import java.lang.annotation.*;
                @Retention(RetentionPolicy.RUNTIME) @interface Mark { int value() default 7; }
                @Mark(8) public class Sample { @Deprecated public String f(@Mark(9) String s) throws Exception { return s; } }
                """;
        Path annotations = compile(work, "annotations", annotated, "17", "-g", "-parameters");
        equivalent("annotations and method parameters debug pass", annotations,
                compile(work, "annotations-no-debug", annotated, "17", "-g:none", "-parameters"), true);
        equivalent("changed annotation rejected", annotations, compile(work, "annotations-changed", annotated.replace("@Mark(8)", "@Mark(6)"), "17", "-g", "-parameters"), false);
        byte[] condy = dynamicConstant(false, false, "alpha");
        test("dynamic constant resolves with shifted CP", differences(new Parser(condy).parse(), new Parser(dynamicConstant(true, false, "alpha")).parse()).isEmpty());
        test("changed dynamic constant bootstrap argument rejected", !differences(new Parser(condy).parse(), new Parser(dynamicConstant(false, false, "beta")).parse()).isEmpty());
        refused("cyclic dynamic constant refused", dynamicConstant(false, true, "alpha"), "cyclic dynamic");
        byte[] original = Files.readAllBytes(base.resolve("fixture/Sample.class"));
        refused("unknown attribute refused", replaceUtf(original, "SourceFile", "OpaqueData"), "unsupported class attribute");
        refused("truncated class refused", Arrays.copyOf(original, original.length - 1), "truncated");
        byte[] preview = original.clone(); preview[4] = (byte)255; preview[5] = (byte)255;
        refused("preview version refused", preview, "unsupported minor");
        refused("reserved opcode refused", mutateMethod(original, "f", r -> {
            Reader code = instructionBytes(r); code.bytes[code.p] = (byte)202;
        }), "unsupported opcode");
        refused("branch into operand refused", mutateMethod(original, "f", r -> {
            Reader code = instructionBytes(r);
            check((code.bytes[code.p + 1] & 255) >= 153 && (code.bytes[code.p + 1] & 255) <= 166, "unexpected fixture branch");
            code.bytes[code.p + 2] = 0; code.bytes[code.p + 3] = 1;
        }), "instruction boundary");
        refused("legacy subroutine refused", mutateMethod(original, "f", r -> {
            Reader code = instructionBytes(r); code.bytes[code.p] = (byte)168;
        }), "legacy jsr/ret");
        refused("handler into operand refused", mutateMethod(original, "f", r -> {
            instructionBytes(r); check(r.u2() == 1, "expected one fixture handler");
            r.bytes[r.p] = 0; r.bytes[r.p + 1] = 2;
        }), "instruction boundary");
        refused("invalid stack map frame refused", mutateMethod(original, "f", r -> {
            instructionBytes(r); r.skip(8 * r.u2()); boolean edited = false;
            Pool fixturePool = poolOf(original);
            for (int n = r.u2(); n > 0; n--) {
                String name = fixturePool.utf(r.u2()); Reader attr = r.slice(r.u4());
                if (name.equals("StackMapTable")) { check(attr.u2() > 0, "expected stack map frames"); attr.bytes[attr.p] = (byte)200; edited = true; }
            }
            check(edited, "fixture had no stack map");
        }), "reserved stack map frame");
        Path handlers = compile(work, "handler-order", """
                package fixture;
                public class Sample { public int f(String s) {
                    try { return Integer.parseInt(s); }
                    catch (IllegalArgumentException e) { return 11; }
                    catch (RuntimeException e) { return 22; }
                } }
                """, "8", "-g:none");
        byte[] ordered = Files.readAllBytes(handlers.resolve("fixture/Sample.class"));
        byte[] swapped = mutateMethod(ordered, "f", r -> {
            instructionBytes(r); check(r.u2() == 2, "expected two handlers");
            for (int i = 0; i < 8; i++) { byte t = r.bytes[r.p + i]; r.bytes[r.p + i] = r.bytes[r.p + i + 8]; r.bytes[r.p + i + 8] = t; }
        });
        test("exception handler precedence preserved", differences(new Parser(ordered).parse(), new Parser(swapped).parse()).stream()
                .anyMatch(d -> d.get("fact").toString().endsWith("/Code/exception-table")));
        Path record = compile(work, "record", "package fixture; public record Sample(int x) {}", "17", "-g:none");
        refused("record attribute refused", Files.readAllBytes(record.resolve("fixture/Sample.class")), "unsupported class attribute Record");
        Verification match = verify(base, debug);
        test("directory CLI engine match", match.success() && match.count("MATCH") == 1);
        writeJson(work.resolve("directory-match.json"), match.json());
        Verification mismatch = verify(base, work.resolve("constant/classes"));
        test("CLI engine mismatch is failure", !mismatch.success() && mismatch.count("MISMATCH") == 1);
        writeJson(work.resolve("constant-mismatch.json"), mismatch.json());
        Path missing = work.resolve("missing-original"); Files.createDirectories(missing);
        Verification absent = verify(missing, base);
        test("missing original retained and fails", !absent.success() && absent.count("ORIGINAL_MISSING") == 1);
        writeJson(work.resolve("original-missing.json"), absent.json());
        Verification unselected = verify(base, missing);
        test("empty selection fails and original-only retained", !unselected.success() && unselected.originalOnly.equals(List.of("fixture/Sample.class")));
        Path bad = work.resolve("unsupported/classes/fixture"); Files.createDirectories(bad);
        Files.write(bad.resolve("Sample.class"), replaceUtf(original, "SourceFile", "OpaqueData"));
        Verification unresolved = verify(base, bad.getParent());
        test("unsupported CLI engine result fails", !unresolved.success() && unresolved.count("UNRESOLVED") == 1);
        Verification sameUnsupported = verify(bad.getParent(), bad.getParent());
        test("identical unsupported bytes never bypass parsing", !sameUnsupported.success() && sameUnsupported.count("UNRESOLVED") == 1);
        writeJson(work.resolve("unsupported.json"), unresolved.json());
        Path jar = work.resolve("original.jar");
        try (ZipOutputStream out = new ZipOutputStream(Files.newOutputStream(jar))) {
            out.putNextEntry(new ZipEntry("fixture/Sample.class")); out.write(original); out.closeEntry();
            out.putNextEntry(new ZipEntry("extra/Unselected.class")); out.write(new byte[]{0}); out.closeEntry();
        }
        Verification jarMatch = verify(jar, debug);
        test("JAR engine exact scoped match with unparsed original-only", jarMatch.success() && jarMatch.originalOnly.equals(List.of("extra/Unselected.class")));
        writeJson(work.resolve("jar-match.json"), jarMatch.json());
        test("report survives strict JSON-oriented escaping", json(List.of("\u0000\"\\\n\ud800")).equals("[\"\\u0000\\\"\\\\\\u000a\\ud800\"]"));
        writeJson(work.resolve("self-test.json"), Map.of("status", "PASS", "checks", TESTS.size(), "tests", List.copyOf(TESTS), "target_classes_loaded_or_executed", false));
        System.out.println("self-test: PASS (" + TESTS.size() + " checks; target classes never loaded or executed)");
    }
    private static Pool poolOf(byte[] bytes) {
        Reader r = new Reader(bytes); r.skip(6); int major = r.u2(); return new Pool(r, major);
    }
    private static int stringIndex(Pool cp, String value) {
        for (int i = 1; i < cp.tags.length; i++) if (cp.tags[i] == 8 && cp.utf(cp.pair(i)[0]).equals(value)) return i;
        throw new Problem("self-test string not in pool");
    }
}
