// Standalone JDK 21 source launcher; see CLASS-ANNOTATIONS.md. No target class loading.
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.security.*;
import java.util.*;
import java.util.zip.*;
import javax.tools.ToolProvider;

public class ClassAnnotationIndex {
    static final String OUTPUT = "docs/generated/class-annotations";
    static final String FIXTURES = "build/deobfuscation/annotation-self-test";
    static final String AUDIT_OUTPUT_PROPERTY = "renderhud.audit.output-root";
    static final int MAX_CLASS = 64 * 1024 * 1024, MAX_ENTRIES = 1_000_000;
    static final int MAX_CLASSES = 250_000, MAX_NAME = 4096, MAX_DEPTH = 64;
    static final int MAX_NODES = 100_000, MAX_PATH = 8192, MAX_ROW_CHARS = 32 * 1024 * 1024;
    static final int MAX_CENTRAL_DIRECTORY = 64 * 1024 * 1024, MAX_ARCHIVE_NAMES = 16 * 1024 * 1024;
    static final long MAX_JAR = 8L << 30, MAX_EXPANDED = 16L << 30;
    static final Map<String, String> HEADERS = new LinkedHashMap<>();
    static final Set<String> FILES = Set.of("annotations.csv", "annotation-values.csv", "coverage.csv", "report.json");
    static final Set<String> KNOWN_ATTRIBUTES = Set.of(
            "ConstantValue", "Code", "StackMapTable", "Exceptions", "InnerClasses", "EnclosingMethod",
            "Synthetic", "Signature", "SourceFile", "SourceDebugExtension", "LineNumberTable",
            "LocalVariableTable", "LocalVariableTypeTable", "Deprecated", "RuntimeVisibleAnnotations",
            "RuntimeInvisibleAnnotations", "RuntimeVisibleParameterAnnotations", "RuntimeInvisibleParameterAnnotations",
            "RuntimeVisibleTypeAnnotations", "RuntimeInvisibleTypeAnnotations", "AnnotationDefault", "BootstrapMethods",
            "MethodParameters", "Module", "ModulePackages", "ModuleMainClass", "NestHost", "NestMembers",
            "Record", "PermittedSubclasses");
    static {
        HEADERS.put("annotations.csv", "entry,release,class,visibility,annotation_index,annotation_descriptor");
        HEADERS.put("annotation-values.csv", "entry,release,class,visibility,annotation_index,annotation_descriptor,element_path,value_kind,referenced_descriptor,enum_constant");
        HEADERS.put("coverage.csv", "entry,release,class,sha256,bytes,status,failure_code,failure");
    }

    public static void main(String[] args) {
        try {
            int status = execute(args);
            if (status != 0) System.exit(status);
        } catch (Exception e) {
            // Never echo external exception messages, CLI paths, CP text, or literal payloads.
            System.err.println("ClassAnnotationIndex: " + diagnostic(e));
            System.exit(2);
        }
    }

    static int execute(String[] args) throws Exception {
        require(Runtime.version().feature() == 21 && ToolProvider.getSystemJavaCompiler() != null
                && java.util.spi.ToolProvider.findFirst("javap").isPresent(), "jdk_required", "full JDK 21 required");
        if (args.length == 0 || Arrays.equals(args, new String[]{"--help"})) {
            System.out.println("""
                    From fabric-mod (full JDK 21):
                      java -Xmx1200m tools/deobfuscation/ClassAnnotationIndex.java --jar ../lunar-original.jar --output docs/generated/class-annotations
                      Audit runs may set -Drenderhud.audit.output-root=<run-output> for isolated output.
                      java -Xmx1200m tools/deobfuscation/ClassAnnotationIndex.java --self-test
                    Only class-declaration RuntimeVisibleAnnotations / RuntimeInvisibleAnnotations are decoded.
                    All physical .class entries, including multi-release variants; no overlay or class loading.
                    Exit: 0 complete, 1 partial class coverage, 2 fatal/invalid invocation.
                    """);
            return 0;
        }
        Path root = Path.of("").toRealPath();
        require(Files.isRegularFile(root.resolve("tools/deobfuscation/ClassAnnotationIndex.java")),
                "project_root", "run from the fabric-mod project root");
        if (Arrays.equals(args, new String[]{"--self-test"})) { selfTest(root); return 0; }
        Path jar = null, output = null;
        for (int i = 0; i < args.length; i += 2) {
            require(i + 1 < args.length, "cli", "option requires a value");
            switch (args[i]) {
                case "--jar" -> { require(jar == null, "cli", "duplicate --jar"); jar = Path.of(args[i + 1]); }
                case "--output" -> { require(output == null, "cli", "duplicate --output"); output = Path.of(args[i + 1]); }
                default -> throw new Problem("cli", "unknown option");
            }
        }
        require(jar != null && output != null, "cli", "--jar and --output are required");
        jar = jar.toRealPath();
        output = root.resolve(output).normalize();
        require(output.equals(root.resolve(OUTPUT)) || auditOutput(output), "output_scope", "output must be the dedicated task directory or audit run output");
        Result r = index(root, jar, output, OUTPUT);
        System.out.printf(Locale.ROOT, "classes=%d parsed=%d failed=%d annotations=%d values=%d multi_release=%d%n",
                r.classes, r.parsed, r.failed, r.annotations, r.values, r.versioned);
        System.out.println("jar_sha256=" + r.jarSha);
        for (String name : new TreeSet<>(FILES)) System.out.println(name + " sha256=" + sha(output.resolve(name)));
        return r.failed == 0 ? 0 : 1;
    }

    static final class Problem extends IOException {
        final String code;
        Problem(String code, String message) { super(message); this.code = code; }
    }
    static void require(boolean ok, String code, String message) throws Problem {
        if (!ok) throw new Problem(code, message);
    }
    static String diagnostic(Exception e) {
        return e instanceof Problem ? e.getMessage() : "I/O or tool failure (" + e.getClass().getSimpleName() + ")";
    }
    static void ancestors(Path path) throws IOException {
        for (Path p = path.toAbsolutePath().normalize(); p != null; p = p.getParent()) {
            if (Files.exists(p, LinkOption.NOFOLLOW_LINKS)) {
                BasicFileAttributes a = Files.readAttributes(p, BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
                require(!a.isSymbolicLink() && !a.isOther() && p.toRealPath().equals(p),
                        "redirected_output", "output has a redirected ancestor or non-regular component");
            }
        }
    }
    static Path owned(Path root, Path path, String boundary) throws IOException {
        path = root.resolve(path).toAbsolutePath().normalize();
        require(path.startsWith(root.resolve(boundary)) || auditOutput(path), "output_scope", "path outside task-owned boundary");
        ancestors(path);
        return path;
    }

    static boolean auditOutput(Path path) {
        String configured = System.getProperty(AUDIT_OUTPUT_PROPERTY, "");
        if (configured.isBlank()) return false;
        try {
            return path.toAbsolutePath().normalize().startsWith(Path.of(configured).toAbsolutePath().normalize());
        } catch (InvalidPathException e) {
            return false;
        }
    }
    static void target(Path file, Path jar) throws IOException {
        ancestors(file);
        if (!Files.exists(file, LinkOption.NOFOLLOW_LINKS)) return;
        require(Files.isRegularFile(file, LinkOption.NOFOLLOW_LINKS), "output_type", "output target is not a regular file");
        require(!Files.isSameFile(file, jar), "input_alias", "output target aliases input JAR");
        if (file.getFileSystem().supportedFileAttributeViews().contains("unix"))
            require(((Number) Files.getAttribute(file, "unix:nlink", LinkOption.NOFOLLOW_LINKS)).longValue() == 1,
                    "hardlinked_output", "output target has multiple hard links");
        // On providers without nlink, replacement (never truncation) preserves other hard-link names.
    }
    static void prepareOutput(Path root, Path output, String boundary, Path jar) throws IOException {
        owned(root, output, boundary);
        require(!jar.startsWith(output), "input_alias", "input JAR must be outside output directory");
        Files.createDirectories(output);
        try (DirectoryStream<Path> entries = Files.newDirectoryStream(output)) {
            for (Path p : entries) {
                require(FILES.contains(p.getFileName().toString()), "foreign_output", "output directory contains a non-task file");
                target(p, jar);
            }
        }
    }
    static void publish(Path root, Path output, String boundary, Path jar, Path stage) throws IOException {
        for (String name : new TreeSet<>(FILES)) {
            owned(root, output, boundary); target(output.resolve(name), jar);
            try {
                Files.move(stage.resolve(name), output.resolve(name), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(stage.resolve(name), output.resolve(name), StandardCopyOption.REPLACE_EXISTING);
            }
        }
    }
    static String sha(Path file) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        try (InputStream in = Files.newInputStream(file)) {
            byte[] b = new byte[65536]; int n;
            while ((n = in.read(b)) != -1) digest.update(b, 0, n);
        }
        return HexFormat.of().formatHex(digest.digest());
    }
    static String sha(byte[] bytes) throws Exception {
        return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes));
    }
    static String q(String s) {
        StringBuilder b = new StringBuilder("\"");
        for (char c : s.toCharArray()) {
            if (c == '"' || c == '\\') b.append('\\').append(c);
            else if (c < 32 || c >= 127) b.append(String.format(Locale.ROOT, "\\u%04x", (int)c));
            else b.append(c);
        }
        return b.append('"').toString();
    }
    static String counts(SortedMap<String, Long> m) {
        List<String> parts = new ArrayList<>();
        m.forEach((k, v) -> parts.add(q(k) + ": " + v));
        return "{" + String.join(", ", parts) + "}";
    }
    static void merge(SortedMap<String, Long> into, SortedMap<String, Long> from) {
        from.forEach((k, v) -> into.merge(k, v, Long::sum));
    }
    static final class Tables implements AutoCloseable {
        final Map<String, BufferedWriter> writers = new LinkedHashMap<>();
        Tables(Path dir) throws IOException {
            try {
                for (var h : HEADERS.entrySet()) {
                    BufferedWriter w = Files.newBufferedWriter(dir.resolve(h.getKey()), StandardCharsets.UTF_8,
                            StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE);
                    writers.put(h.getKey(), w); w.write(h.getValue()); w.write('\n');
                }
            } catch (IOException e) { close(); throw e; }
        }
        void row(String file, Object... cells) throws IOException {
            row(file, Arrays.stream(cells).map(String::valueOf).toList());
        }
        void row(String file, List<String> cells) throws IOException {
            BufferedWriter w = writers.get(file);
            for (int i = 0; i < cells.size(); i++) {
                if (i != 0) w.write(',');
                w.write('"'); w.write(cells.get(i).replace("\"", "\"\"")); w.write('"');
            }
            w.write('\n');
        }
        public void close() throws IOException {
            IOException failure = null;
            for (var w : writers.values()) try { w.close(); } catch (IOException e) { failure = e; }
            if (failure != null) throw failure;
        }
    }

    static final class Reader {
        final byte[] bytes; final int end; int p;
        Reader(byte[] bytes) { this(bytes, 0, bytes.length); }
        Reader(byte[] bytes, int start, int end) { this.bytes = bytes; this.p = start; this.end = end; }
        void need(int n) throws Problem {
            require(n >= 0 && n <= end - p, "truncated", "truncated class structure at byte " + p);
        }
        int u1() throws Problem { need(1); return bytes[p++] & 255; }
        int u2() throws Problem { return u1() << 8 | u1(); }
        long u4() throws Problem { return (long)u2() << 16 | u2(); }
        void skip(int n) throws Problem { need(n); p += n; }
        Reader slice(long n) throws Problem {
            require(n >= 0 && n <= Integer.MAX_VALUE, "length_bound", "attribute exceeds length bound");
            need((int)n); Reader r = new Reader(bytes, p, p + (int)n); p += (int)n; return r;
        }
        void done() throws Problem { require(p == end, "trailing_bytes", "unexpected trailing structure bytes at byte " + p); }
        String utf() throws Problem {
            int n = u2(); need(n); int stop = p + n;
            StringBuilder text = new StringBuilder(n);
            while (p < stop) {
                int a = u1(), value;
                if (a >= 1 && a <= 127) value = a;
                else if (a >= 0xc0 && a <= 0xdf) {
                    require(p < stop, "modified_utf", "truncated modified UTF-8"); int b = u1();
                    require((b & 0xc0) == 0x80, "modified_utf", "invalid modified UTF-8 continuation");
                    value = (a & 31) << 6 | b & 63;
                    require(value >= 128 || a == 0xc0 && b == 0x80, "modified_utf", "overlong modified UTF-8");
                } else if (a >= 0xe0 && a <= 0xef) {
                    require(p + 1 < stop, "modified_utf", "truncated modified UTF-8"); int b = u1(), c = u1();
                    require((b & 0xc0) == 0x80 && (c & 0xc0) == 0x80, "modified_utf", "invalid modified UTF-8 continuation");
                    value = (a & 15) << 12 | (b & 63) << 6 | c & 63;
                    require(value >= 2048, "modified_utf", "overlong modified UTF-8");
                } else throw new Problem("modified_utf", "invalid modified UTF-8 lead byte");
                text.append((char)value);
            }
            return text.toString();
        }
    }

    static final class Pool {
        final int[] tags, a, b; final String[] strings; final int major;
        Pool(Reader r, int major) throws Problem {
            this.major = major; int n = r.u2();
            require(n > 0, "constant_pool_index", "empty constant pool");
            tags = new int[n]; a = new int[n]; b = new int[n]; strings = new String[n];
            for (int i = 1; i < n; i++) {
                int tag = tags[i] = r.u1();
                switch (tag) {
                    case 1 -> strings[i] = r.utf();
                    case 3, 4 -> r.skip(4); // Numeric payloads are never decoded or exported.
                    case 5, 6 -> {
                        r.skip(8); require(i + 1 < n, "constant_pool_wide", "wide constant occupies final pool slot");
                        tags[++i] = -1;
                    }
                    case 7, 8, 16, 19, 20 -> a[i] = r.u2();
                    case 9, 10, 11, 12, 17, 18 -> { a[i] = r.u2(); b[i] = r.u2(); }
                    case 15 -> { a[i] = r.u1(); b[i] = r.u2(); }
                    default -> throw new Problem("unsupported_cp_tag_" + tag, "unsupported constant pool tag");
                }
                if (tag == 15 || tag == 16 || tag == 18)
                    require(major >= 51, "constant_pool_version", "constant pool tag requires major 51");
                if (tag == 17) require(major >= 55, "constant_pool_version", "dynamic constant requires major 55");
                if (tag == 19 || tag == 20) require(major >= 53, "constant_pool_version", "module constant requires major 53");
            }
            for (int i = 1; i < n; i++) validate(i);
        }
        void expect(int i, int... allowed) throws Problem {
            require(i > 0 && i < tags.length && tags[i] > 0, "constant_pool_index", "invalid constant pool index");
            for (int tag : allowed) if (tags[i] == tag) return;
            throw new Problem("constant_pool_kind", "constant pool kind mismatch");
        }
        String utf(int i) throws Problem { expect(i, 1); return strings[i]; }
        String cls(int i) throws Problem { expect(i, 7); return utf(a[i]); }
        void nt(int i, boolean method) throws Problem {
            expect(i, 12); memberName(utf(a[i]), method); descriptor(utf(b[i]), method, false);
        }
        void validate(int i) throws Problem {
            switch (tags[i]) {
                case -1, 1, 3, 4, 5, 6 -> { }
                case 7 -> className(utf(a[i]), true);
                case 8, 19, 20 -> utf(a[i]);
                case 12 -> { utf(a[i]); utf(b[i]); }
                case 9, 10, 11 -> { expect(a[i], 7); nt(b[i], tags[i] != 9); }
                case 15 -> {
                    int kind = a[i], ref = b[i];
                    require(kind >= 1 && kind <= 9, "method_handle_kind", "invalid method handle reference kind");
                    if (kind <= 4) expect(ref, 9);
                    else if (kind == 9) expect(ref, 11);
                    else if ((kind == 6 || kind == 7) && major >= 52) expect(ref, 10, 11);
                    else expect(ref, 10);
                    expect(a[ref], 7); nt(b[ref], kind > 4);
                    String name = utf(a[b[ref]]);
                    require(kind == 8 ? name.equals("<init>") : !name.equals("<init>") && !name.equals("<clinit>"),
                            "method_handle_name", "invalid method handle special name");
                }
                case 16 -> descriptor(utf(a[i]), true, false);
                case 17, 18 -> {
                    nt(b[i], tags[i] == 18);
                    String name = utf(a[b[i]]);
                    require(!name.equals("<init>") && !name.equals("<clinit>"), "dynamic_name", "invalid dynamic special name");
                    // a[i] is a bootstrap TABLE index, not a CP index. Its attribute is deliberately opaque.
                }
                default -> throw new Problem("constant_pool_kind", "invalid constant pool structure");
            }
        }
    }

    static void structural(String text) throws Problem {
        require(!text.isEmpty() && text.length() <= MAX_NAME, "name_bound", "structural name exceeds bounds");
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            require(!Character.isISOControl(c) && c != '\\' && c != ':', "structural_name", "unsupported structural name character");
            if (Character.isSurrogate(c)) {
                require(Character.isHighSurrogate(c) && i + 1 < text.length() && Character.isLowSurrogate(text.charAt(i + 1)),
                        "structural_name", "unpaired surrogate in structural name");
                i++;
            }
        }
    }
    static void className(String text, boolean array) throws Problem {
        if (array && text.startsWith("[")) { descriptor(text, false, false); return; }
        structural(text);
        require(!text.startsWith("/") && !text.endsWith("/") && !text.contains("//"), "class_name", "invalid internal class name");
        for (char c : text.toCharArray()) require(".;[".indexOf(c) < 0, "class_name", "invalid internal class name");
    }
    static void memberName(String name, boolean method) throws Problem {
        structural(name);
        if (method && (name.equals("<init>") || name.equals("<clinit>"))) return;
        for (char c : name.toCharArray()) require(".;[/<>".indexOf(c) < 0, "member_name", "invalid member name");
    }
    static void descriptor(String text, boolean method, boolean allowVoid) throws Problem {
        require(!text.isEmpty() && text.length() <= MAX_NAME, "descriptor", "descriptor exceeds bounds");
        int[] p = {0};
        if (method) {
            require(text.charAt(p[0]++) == '(', "descriptor", "invalid method descriptor");
            int slots = 0;
            while (p[0] < text.length() && text.charAt(p[0]) != ')') {
                char first = text.charAt(p[0]); type(text, p, false);
                slots += first == 'J' || first == 'D' ? 2 : 1;
            }
            require(slots <= 255 && p[0] < text.length() && text.charAt(p[0]++) == ')', "descriptor", "invalid method parameters");
            type(text, p, true);
        } else type(text, p, allowVoid);
        require(p[0] == text.length(), "descriptor", "trailing descriptor characters");
    }
    static void type(String text, int[] p, boolean allowVoid) throws Problem {
        require(p[0] < text.length(), "descriptor", "truncated descriptor");
        char c = text.charAt(p[0]++);
        if ("BCDFIJSZ".indexOf(c) >= 0 || c == 'V' && allowVoid) return;
        if (c == '[') {
            int n = 1;
            while (p[0] < text.length() && text.charAt(p[0]) == '[') { p[0]++; n++; }
            require(n <= 255, "descriptor", "array exceeds dimension bound"); type(text, p, false); return;
        }
        if (c == 'L') {
            int end = text.indexOf(';', p[0]); require(end > p[0], "descriptor", "invalid object descriptor");
            className(text.substring(p[0], end), false); p[0] = end + 1; return;
        }
        throw new Problem("descriptor", "invalid descriptor type");
    }
    static void annotationDescriptor(String text) throws Problem {
        descriptor(text, false, false);
        require(text.charAt(0) == 'L', "annotation_descriptor", "annotation or enum type must be an object descriptor");
    }
    static String segment(String text) {
        StringBuilder b = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (c >= 'a' && c <= 'z' || c >= 'A' && c <= 'Z' || c >= '0' && c <= '9' || c == '_' || c == '$') b.append(c);
            else b.append(String.format(Locale.ROOT, "%%%04X", (int)c));
        }
        return b.toString();
    }

    static final class Data {
        String name = "";
        final List<List<String>> annotations = new ArrayList<>(), values = new ArrayList<>();
        final SortedMap<String, Long> opaque = new TreeMap<>(), kinds = new TreeMap<>();
        int nodes, rowChars; long visible, invisible;
        void row(List<List<String>> rows, Object... cells) throws Problem {
            List<String> row = Arrays.stream(cells).map(String::valueOf).toList();
            for (String s : row) {
                require(s.length() <= MAX_ROW_CHARS - rowChars, "row_bound", "per-class output exceeds character bound");
                rowChars += s.length();
            }
            rows.add(row);
        }
    }
    static final class Parser {
        final Reader in; final String entry; final int release;
        final Data data = new Data(); Pool cp;
        Parser(byte[] bytes, String entry, int release) { in = new Reader(bytes); this.entry = entry; this.release = release; }
        Data parse() throws Problem {
            require(in.u4() == 0xcafebabeL, "magic", "invalid classfile magic");
            int minor = in.u2(), major = in.u2();
            require(major >= 45 && major <= 65, "unsupported_class_version", "classfile version outside Java 21 boundary");
            require(major < 56 || minor == 0 || minor == 65535, "class_minor", "invalid classfile minor version");
            cp = new Pool(in, major);
            in.u2(); data.name = cp.cls(in.u2()); className(data.name, false);
            int parent = in.u2(); if (parent != 0) className(cp.cls(parent), false);
            int n = in.u2(); for (int i = 0; i < n; i++) className(cp.cls(in.u2()), false);
            members("field"); members("method"); attributes(in, "class"); in.done();
            return data;
        }
        void members(String scope) throws Problem {
            int n = in.u2();
            for (int i = 0; i < n; i++) {
                in.u2(); cp.expect(in.u2(), 1); cp.expect(in.u2(), 1);
                // Member names/descriptors and every member payload (including Code) stay opaque.
                attributes(in, scope);
            }
        }
        void attributes(Reader r, String scope) throws Problem {
            int n = r.u2(); Set<String> seen = new HashSet<>();
            for (int i = 0; i < n; i++) {
                String attr = cp.utf(r.u2()); Reader a = r.slice(r.u4());
                if (scope.equals("class") && (attr.equals("RuntimeVisibleAnnotations") || attr.equals("RuntimeInvisibleAnnotations"))) {
                    require(seen.add(attr), "duplicate_annotation_attribute", "duplicate class annotation attribute");
                    String visibility = attr.equals("RuntimeVisibleAnnotations") ? "visible" : "invisible";
                    int count = a.u2();
                    for (int j = 0; j < count; j++) annotation(a, visibility, j, null, "", 0);
                    if (visibility.equals("visible")) data.visible += count; else data.invisible += count;
                    a.done();
                } else {
                    String label = KNOWN_ATTRIBUTES.contains(attr) ? attr : "<unrecognized>";
                    data.opaque.merge(scope + "." + label, 1L, Long::sum);
                    a.skip(a.end - a.p);
                }
            }
        }
        void node(int depth, String path) throws Problem {
            require(depth <= MAX_DEPTH, "annotation_depth", "annotation nesting exceeds depth bound");
            require(++data.nodes <= MAX_NODES, "annotation_nodes", "annotation structure exceeds node bound");
            require(path.length() <= MAX_PATH, "element_path_bound", "annotation path exceeds bound");
        }
        void annotation(Reader r, String visibility, int index, String root, String path, int depth) throws Problem {
            node(depth, path);
            String desc = cp.utf(r.u2()); annotationDescriptor(desc);
            if (root == null) {
                root = desc;
                data.row(data.annotations, entry, release, data.name, visibility, index, desc);
            } else valueRow(visibility, index, root, path, "annotation", desc, "");
            int n = r.u2(); Set<String> names = new HashSet<>();
            for (int i = 0; i < n; i++) {
                String name = cp.utf(r.u2()); memberName(name, false);
                require(names.add(name), "duplicate_annotation_element", "duplicate annotation element name");
                String child = path.isEmpty() ? segment(name) : path + "." + segment(name);
                value(r, visibility, index, root, child, depth + 1);
            }
        }
        void value(Reader r, String visibility, int index, String root, String path, int depth) throws Problem {
            node(depth, path); int tag = r.u1(); String kind, ref = "", constant = "";
            switch (tag) {
                case 'B', 'C', 'I', 'S', 'Z' -> {
                    cp.expect(r.u2(), 3);
                    kind = switch (tag) { case 'B' -> "byte"; case 'C' -> "char"; case 'I' -> "int"; case 'S' -> "short"; default -> "boolean"; };
                }
                case 'D' -> { cp.expect(r.u2(), 6); kind = "double"; }
                case 'F' -> { cp.expect(r.u2(), 4); kind = "float"; }
                case 'J' -> { cp.expect(r.u2(), 5); kind = "long"; }
                case 's' -> { cp.expect(r.u2(), 1); kind = "string"; }
                case 'c' -> { ref = cp.utf(r.u2()); descriptor(ref, false, true); kind = "class"; }
                case 'e' -> {
                    ref = cp.utf(r.u2()); annotationDescriptor(ref);
                    constant = cp.utf(r.u2()); memberName(constant, false); kind = "enum";
                }
                case '@' -> { annotation(r, visibility, index, root, path, depth + 1); return; }
                case '[' -> {
                    valueRow(visibility, index, root, path, "array", "", "");
                    int n = r.u2();
                    for (int i = 0; i < n; i++) value(r, visibility, index, root, path + "[" + i + "]", depth + 1);
                    return;
                }
                default -> throw new Problem("unsupported_element_tag_" + tag, "unsupported annotation element kind");
            }
            valueRow(visibility, index, root, path, kind, ref, constant);
        }
        void valueRow(String visibility, int index, String root, String path, String kind, String ref, String constant) throws Problem {
            data.row(data.values, entry, release, data.name, visibility, index, root, path, kind, ref, constant);
            data.kinds.merge(kind, 1L, Long::sum);
        }
    }

    static final class Budget {
        long bytes;
        void add(int n) throws Problem {
            require(n <= MAX_EXPANDED - bytes, "archive_expansion_bound", "archive expansion exceeds aggregate bound");
            bytes += n;
        }
    }
    record Content(byte[] bytes, String hash, long size, long crc) {}
    static Content read(InputStream in, boolean retain, Budget budget) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-256"); CRC32 crc = new CRC32();
        ByteArrayOutputStream bytes = retain ? new ByteArrayOutputStream() : null;
        long size = 0; byte[] buffer = new byte[65536]; int n;
        while ((n = in.read(buffer)) != -1) {
            budget.add(n); size += n; digest.update(buffer, 0, n); crc.update(buffer, 0, n);
            if (bytes != null) {
                if (size <= MAX_CLASS) bytes.write(buffer, 0, n); else bytes = null;
            }
        }
        return new Content(bytes == null ? null : bytes.toByteArray(), HexFormat.of().formatHex(digest.digest()), size, crc.getValue());
    }
    static final class Entry {
        final ZipEntry zip; final String raw;
        String display, pathFailure = ""; int release;
        Content duplicateContent;
        Entry(ZipEntry zip) throws Exception {
            this.zip = zip; raw = zip.getName(); display = raw;
            try {
                structural(raw);
                require(!raw.startsWith("/"), "entry_path", "absolute archive entry path");
                for (String part : raw.split("/", -1))
                    require(!part.isEmpty() && !part.equals(".") && !part.equals(".."), "entry_path", "invalid archive entry component");
            } catch (Problem e) {
                display = "invalid-entry-name-sha256-" + sha(raw.getBytes(StandardCharsets.UTF_8));
                pathFailure = "entry_path";
            }
            if (raw.startsWith("META-INF/versions/")) {
                int slash = raw.indexOf('/', 18);
                try {
                    require(slash > 18 && slash < raw.length() - 6, "release_path", "invalid physical multi-release path");
                    String version = raw.substring(18, slash);
                    require(version.length() <= 5 && version.chars().allMatch(c -> c >= '0' && c <= '9'),
                            "release_path", "invalid physical multi-release version");
                    release = Integer.parseInt(version);
                    require(release >= 9 && release <= 65535 && version.equals(Integer.toString(release)),
                            "release_path", "multi-release version outside canonical 9..65535 boundary");
                } catch (Problem | NumberFormatException e) {
                    release = -1; pathFailure = "release_path";
                }
            }
        }
    }

    static long little(byte[] bytes, int offset, int length) throws Problem {
        require(offset >= 0 && length <= bytes.length - offset, "zip_structure", "truncated ZIP directory structure");
        long n = 0;
        for (int i = length - 1; i >= 0; i--) n = n << 8 | bytes[offset + i] & 255L;
        require(n >= 0, "zip_structure", "ZIP unsigned value exceeds supported bound");
        return n;
    }
    static byte[] at(java.nio.channels.FileChannel channel, long position, int size) throws IOException {
        require(position >= 0 && size >= 0 && position <= channel.size() - size, "zip_structure", "ZIP directory outside input bounds");
        java.nio.ByteBuffer buffer = java.nio.ByteBuffer.allocate(size);
        while (buffer.hasRemaining()) {
            int n = channel.read(buffer, position + buffer.position());
            require(n > 0, "zip_structure", "truncated ZIP directory structure");
        }
        return buffer.array();
    }
    static void containerBound(Path jar) throws IOException {
        // Bound the central-directory allocation BEFORE ZipFile opens it. Ordinary and ZIP64
        // single-disk containers are supported; no resources or literal payloads are inspected.
        try (var channel = java.nio.channels.FileChannel.open(jar, StandardOpenOption.READ)) {
            long size = channel.size(); int tailSize = (int)Math.min(size, 65557);
            byte[] tail = at(channel, size - tailSize, tailSize); int eocd = -1;
            for (int i = tail.length - 22; i >= 0; i--) {
                if (little(tail, i, 4) == 0x06054b50L && i + 22 + little(tail, i + 20, 2) == tail.length) { eocd = i; break; }
            }
            require(eocd >= 0, "zip_structure", "missing bounded ZIP end directory");
            require(little(tail, eocd + 4, 2) == 0 && little(tail, eocd + 6, 2) == 0,
                    "zip_structure", "multi-disk ZIP is unsupported");
            long entries = little(tail, eocd + 10, 2), directory = little(tail, eocd + 12, 4), offset = little(tail, eocd + 16, 4);
            require(little(tail, eocd + 8, 2) == entries, "zip_structure", "inconsistent ZIP entry count");
            long endPosition = size - tailSize + eocd;
            if (entries == 65535 || directory == 0xffffffffL || offset == 0xffffffffL) {
                byte[] locator = at(channel, endPosition - 20, 20);
                require(little(locator, 0, 4) == 0x07064b50L && little(locator, 4, 4) == 0 && little(locator, 16, 4) == 1,
                        "zip_structure", "invalid single-disk ZIP64 locator");
                long zip64Position = little(locator, 8, 8); byte[] record = at(channel, zip64Position, 56);
                long recordSize = little(record, 4, 8);
                require(little(record, 0, 4) == 0x06064b50L && recordSize >= 44 && recordSize <= MAX_CENTRAL_DIRECTORY
                        && zip64Position <= endPosition - 32 && recordSize == endPosition - 32 - zip64Position
                        && little(record, 16, 4) == 0 && little(record, 20, 4) == 0,
                        "zip_structure", "invalid bounded ZIP64 end directory");
                entries = little(record, 32, 8); directory = little(record, 40, 8); offset = little(record, 48, 8);
                require(little(record, 24, 8) == entries, "zip_structure", "inconsistent ZIP64 entry count");
                endPosition = zip64Position;
            }
            require(entries <= MAX_ENTRIES, "archive_entry_bound", "archive exceeds entry-count bound");
            require(directory <= MAX_CENTRAL_DIRECTORY, "archive_directory_bound", "ZIP directory exceeds allocation bound");
            require(offset <= endPosition && directory <= endPosition - offset, "zip_structure", "ZIP directory exceeds input bounds");
        }
    }

    static Result index(Path root, Path jar, Path output, String boundary) throws Exception {
        require(Files.isRegularFile(jar) && Files.size(jar) <= MAX_JAR, "input_bound", "JAR must be a regular file within size bound");
        prepareOutput(root, output, boundary, jar);
        Result result = new Result(sha(jar), Files.size(jar));
        containerBound(jar);
        Path stage = Files.createTempDirectory(output, ".annotation-stage-");
        try {
            try (ZipFile zip = new ZipFile(jar.toFile())) {
                List<Entry> entries = new ArrayList<>(); Map<String, List<Entry>> byName = new HashMap<>();
                Enumeration<? extends ZipEntry> enumeration = zip.entries(); long nameChars = 0;
                while (enumeration.hasMoreElements()) {
                    ZipEntry ze = enumeration.nextElement();
                    require(++result.archiveEntries <= MAX_ENTRIES, "archive_entry_bound", "archive exceeds entry-count bound");
                    nameChars += ze.getName().length();
                    require(nameChars <= MAX_ARCHIVE_NAMES, "archive_names_bound", "archive names exceed aggregate character bound");
                    if (ze.isDirectory()) { result.directories++; continue; }
                    if (!ze.getName().endsWith(".class")) { result.nonClasses++; continue; }
                    require(++result.classes <= MAX_CLASSES, "archive_class_bound", "archive exceeds class-count bound");
                    Entry entry = new Entry(ze); entries.add(entry);
                    byName.computeIfAbsent(entry.raw, k -> new ArrayList<>()).add(entry);
                    if (entry.raw.startsWith("META-INF/versions/")) result.versioned++;
                }
                Map<String, List<Entry>> duplicates = new HashMap<>();
                byName.forEach((k, v) -> { if (v.size() > 1) duplicates.put(k, v); });
                if (!duplicates.isEmpty()) {
                    // ZipFile name lookups cannot identify duplicate physical entries reliably. A bounded
                    // sequential pass hashes each occurrence; ALL occurrences fail, without annotation rows.
                    Map<String, Integer> next = new HashMap<>(); Budget scan = new Budget();
                    try (ZipInputStream in = new ZipInputStream(Files.newInputStream(jar))) {
                        ZipEntry ze; long scanned = 0;
                        while ((ze = in.getNextEntry()) != null) {
                            require(++scanned <= MAX_ENTRIES, "archive_entry_bound", "archive exceeds entry-count bound");
                            List<Entry> matches = duplicates.get(ze.getName());
                            if (matches != null && !ze.isDirectory()) {
                                int i = next.merge(ze.getName(), 1, Integer::sum) - 1;
                                require(i < matches.size(), "zip_structure", "inconsistent duplicate ZIP directory");
                                matches.get(i).duplicateContent = read(in, false, scan);
                            } else {
                                byte[] buffer = new byte[65536]; int n;
                                while ((n = in.read(buffer)) != -1) scan.add(n);
                            }
                            in.closeEntry();
                        }
                    }
                    for (var group : duplicates.values()) for (Entry e : group)
                        require(e.duplicateContent != null, "zip_structure", "missing duplicate physical ZIP entry");
                }
                entries.sort(Comparator.comparing((Entry e) -> e.display)
                        .thenComparing(e -> e.duplicateContent == null ? "" : e.duplicateContent.hash())
                        .thenComparingLong(e -> e.duplicateContent == null ? 0 : e.duplicateContent.size()));
                Budget budget = new Budget();
                try (Tables tables = new Tables(stage)) {
                    for (Entry e : entries) {
                        Content content = e.duplicateContent; Data data = null; Exception failure = null;
                        try {
                            if (content == null) try (InputStream in = zip.getInputStream(e.zip)) { content = read(in, true, budget); }
                            require(e.duplicateContent == null, "duplicate_entry", "duplicate physical class entry name; all occurrences rejected");
                            require(e.zip.getSize() < 0 || e.zip.getSize() == content.size(), "zip_size", "class ZIP size mismatch");
                            require(e.zip.getCrc() < 0 || e.zip.getCrc() == content.crc(),
                                    "zip_crc", "class ZIP checksum mismatch");
                            require(e.pathFailure.isEmpty(), e.pathFailure, "invalid or unsupported archive class path");
                            require(content.size() <= MAX_CLASS, "class_size_bound", "class exceeds 64 MiB bound");
                            data = new Parser(content.bytes(), e.display, e.release).parse();
                        } catch (IOException | RuntimeException ex) {
                            if (ex instanceof Problem p && p.code.startsWith("archive_")) throw ex;
                            failure = ex;
                        }
                        Object release = e.release < 0 ? "" : e.release;
                        if (failure != null) {
                            String code = failure instanceof Problem p ? p.code : "class_io_or_parse";
                            result.failed++; result.failures.merge(code, 1L, Long::sum);
                            if (code.startsWith("unsupported_")) result.unsupported.merge(code, 1L, Long::sum);
                            tables.row("coverage.csv", e.display, release, "", content == null ? "" : content.hash(),
                                    content == null ? "" : content.size(), "failed", code, diagnostic(failure));
                        } else {
                            // No output is committed until the complete class and all target attributes pass.
                            for (var row : data.annotations) tables.row("annotations.csv", row);
                            for (var row : data.values) tables.row("annotation-values.csv", row);
                            result.add(data);
                            tables.row("coverage.csv", e.display, release, data.name, content.hash(), content.size(), "parsed", "", "");
                        }
                    }
                }
            }
            require(result.jarSha.equals(sha(jar)), "input_changed", "input JAR changed during extraction");
            for (String name : HEADERS.keySet()) result.artifacts.put(name, new Artifact(Files.size(stage.resolve(name)), sha(stage.resolve(name))));
            Files.writeString(stage.resolve("report.json"), result.json(), StandardCharsets.UTF_8, StandardOpenOption.CREATE_NEW);
            publish(root, output, boundary, jar, stage);
            return result;
        } finally {
            // Only the exclusive staging directory and its four known files are ever deleted.
            for (String name : FILES) Files.deleteIfExists(stage.resolve(name));
            Files.deleteIfExists(stage);
        }
    }

    record Artifact(long bytes, String sha256) {}
    static final class Result {
        final String jarSha; final long jarBytes;
        long archiveEntries, directories, nonClasses, classes, parsed, failed, versioned, annotations, values, visible, invisible;
        final SortedMap<String, Long> opaque = new TreeMap<>(), kinds = new TreeMap<>(), failures = new TreeMap<>(), unsupported = new TreeMap<>();
        final SortedMap<String, Artifact> artifacts = new TreeMap<>();
        Result(String hash, long bytes) { jarSha = hash; jarBytes = bytes; }
        void add(Data d) {
            parsed++; annotations += d.annotations.size(); values += d.values.size();
            visible += d.visible; invisible += d.invisible; merge(opaque, d.opaque); merge(kinds, d.kinds);
        }
        String json() {
            StringBuilder b = new StringBuilder("{\n  \"schema_version\": 1,\n  \"tool\": \"ClassAnnotationIndex\",\n");
            b.append("  \"input\": {\"label\": \"explicit-supplied-original-jar\", \"sha256\": ").append(q(jarSha))
                    .append(", \"bytes\": ").append(jarBytes).append("},\n");
            b.append("  \"complete\": ").append(failed == 0).append(",\n  \"counters\": {");
            String[] keys = {"archive_entries", "directories", "non_class_entries", "class_entries", "parsed_classes", "failed_classes",
                    "physical_multi_release_classes", "top_level_annotations", "visible_annotations", "invisible_annotations", "value_rows"};
            long[] numbers = {archiveEntries, directories, nonClasses, classes, parsed, failed, versioned, annotations, visible, invisible, values};
            for (int i = 0; i < keys.length; i++) b.append(i == 0 ? "\n" : ",\n").append("    ").append(q(keys[i])).append(": ").append(numbers[i]);
            b.append("\n  },\n  \"value_kinds\": ").append(counts(kinds));
            b.append(",\n  \"failure_codes\": ").append(counts(failures));
            b.append(",\n  \"unsupported_kinds\": ").append(counts(unsupported));
            b.append(",\n  \"unsupported_or_opaque_attributes\": ").append(counts(opaque));
            b.append(",\n  \"attribute_counts_scope\": \"successfully parsed classes only; field/method attributes counted by envelope; Code internals not visited\",");
            b.append("\n  \"artifacts\": {"); int i = 0;
            for (var e : artifacts.entrySet()) b.append(i++ == 0 ? "\n" : ",\n").append("    ").append(q(e.getKey()))
                    .append(": {\"bytes\": ").append(e.getValue().bytes()).append(", \"sha256\": ").append(q(e.getValue().sha256())).append('}');
            b.append("\n  },\n  \"artifact_hash_scope\": \"three CSV files; report.json hash emitted on stdout to avoid self-reference\",\n");
            b.append("  \"limits\": {\"max_class_bytes\": ").append(MAX_CLASS).append(", \"max_jar_bytes\": ").append(MAX_JAR)
                    .append(", \"max_central_directory_bytes\": ").append(MAX_CENTRAL_DIRECTORY)
                    .append(", \"max_archive_name_chars\": ").append(MAX_ARCHIVE_NAMES)
                    .append(", \"max_expanded_bytes_per_pass\": ").append(MAX_EXPANDED).append(", \"max_archive_entries\": ").append(MAX_ENTRIES)
                    .append(", \"max_class_entries\": ").append(MAX_CLASSES).append(", \"max_structural_name_chars\": ").append(MAX_NAME)
                    .append(", \"max_annotation_depth\": ").append(MAX_DEPTH).append(", \"max_annotation_nodes_per_class\": ").append(MAX_NODES)
                    .append(", \"max_element_path_chars\": ").append(MAX_PATH).append(", \"max_row_chars_per_class\": ").append(MAX_ROW_CHARS)
                    .append(", \"max_major\": 65, \"max_physical_release\": 65535},\n");
            b.append("""
                      "boundaries": [
                        "Only explicit RuntimeVisibleAnnotations and RuntimeInvisibleAnnotations on class declarations; not complete annotations of all kinds.",
                        "All physical .class entries, including module-info, package-info and multi-release variants; release 0 means base; no runtime overlay or manifest dependency.",
                        "Field/method/Code payloads, type/parameter/record-component annotations, AnnotationDefault, bootstrap tables and every other attribute are opaque; their internal indices are not validated.",
                        "All Java 21 CP tags are structurally decoded and CP reference kinds checked; dynamic bootstrap table indices are not resolved. This is not a JVM verifier or annotation type resolver.",
                        "No loading, execution, inheritance expansion, default expansion, repeatable flattening, dependency resolution, numeric payload decoding or primitive/string literal export.",
                        "Nested annotations and arrays have container rows; root annotation_descriptor remains unchanged. Members use escaped segments, dots separate nesting, and [n] indexes arrays.",
                        "Every duplicate physical class name fails without annotation rows; sequential duplicate hashing avoids ambiguous ZipFile name lookups.",
                        "Invalid or overlong archive names use a bounded SHA-256 label; unread classes may have blank hash/bytes. Failed classes contribute no annotation/value or opaque-attribute counts.",
                        "Stable lexicographic entry/hash order and classfile annotation/element order; ZIP order only changes required input provenance hashes, not CSV content.",
                        "Outputs require unredirected task-owned paths, reject input aliases, use exclusive staging and replace rather than truncate existing files. Concurrent hostile filesystem changes are outside the guard model. Publication is per-file, not a four-file transaction."
                      ]
                    }
                    """);
            return b.toString();
        }
    }

    static int checks, rejected, skippedLinkChecks;
    static void check(boolean ok, String label) throws Problem {
        require(ok, "self_test", "self-test failed: " + label); checks++;
    }
    @FunctionalInterface interface Action { void run() throws Exception; }
    static void rejects(String code, Action action) throws Exception {
        try { action.run(); } catch (Problem e) {
            check(code == null || e.code.equals(code), "expected " + code + ", received " + e.code); rejected++; return;
        }
        throw new Problem("self_test", "self-test expected rejection");
    }
    static void fresh(Path file, byte[] bytes) throws IOException {
        Files.write(file, bytes, StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE);
    }
    static final String SECRET = "ANNOTATION_PRIVATE_SENTINEL_6d92";
    static void selfTest(Path root) throws Exception {
        checks = rejected = skippedLinkChecks = 0;
        Path base = owned(root, Path.of(FIXTURES), FIXTURES); Files.createDirectories(base);
        Path work = Files.createTempDirectory(base, "run-");
        Path src = Files.createDirectory(work.resolve("src")), classes = Files.createDirectory(work.resolve("classes"));
        String source = """
                package fixture;
                import java.lang.annotation.*;
                enum E { ON, OFF }
                class Resource { }
                @Retention(RetentionPolicy.RUNTIME) @Target({}) @interface Nested { Class<?> type(); String text(); }
                @Retention(RetentionPolicy.RUNTIME) @Target(ElementType.TYPE) @interface Visible {
                    byte b(); char c(); double d(); float f(); int i(); long j(); short sh(); boolean z();
                    String s(); E e(); Nested nested(); Nested[] many(); Class<?>[] types(); int[] empty(); String[] strings();
                }
                @Retention(RetentionPolicy.RUNTIME) @Target(ElementType.TYPE) @interface Second { }
                @Retention(RetentionPolicy.CLASS) @Target({ElementType.TYPE,ElementType.FIELD,ElementType.METHOD})
                @interface TriggeredBy { Class<?> value(); }
                @Retention(RetentionPolicy.RUNTIME) @Target(ElementType.TYPE_USE) @interface TypeOnly { }
                @Visible(b=111,c='x',d=98765.125,f=54321.25f,i=7654321,j=876543210123L,sh=12345,z=true,
                    s="ANNOTATION_PRIVATE_SENTINEL_6d92\\0\\ud83d\\ude80",e=E.ON,
                    nested=@Nested(type=Resource.class,text="ANNOTATION_PRIVATE_SENTINEL_6d92"),
                    many={@Nested(type=String[].class,text="ANNOTATION_PRIVATE_SENTINEL_6d92")},
                    types={Resource.class,int.class,void.class,String[][].class},empty={},
                    strings={"ANNOTATION_PRIVATE_SENTINEL_6d92"})
                @Second @TriggeredBy(Resource.class)
                public class Fixture<@TypeOnly T> {
                    @TriggeredBy(Resource.class) public Object field;
                    @TriggeredBy(Resource.class) public Runnable method() { return () -> System.out.print(""); }
                    static { if (System.nanoTime() != 0) throw new AssertionError("TARGET_MUST_NOT_EXECUTE"); }
                }
                """;
        Path javaSource = src.resolve("Fixture.java"), module = src.resolve("module-info.java");
        fresh(javaSource, source.getBytes(StandardCharsets.UTF_8));
        fresh(module, "module annotation.fixture { exports fixture; }\n".getBytes(StandardCharsets.UTF_8));
        int compile = ToolProvider.getSystemJavaCompiler().run(null, OutputStream.nullOutputStream(), OutputStream.nullOutputStream(),
                "--release", "21", "-proc:none", "-g", "-encoding", "UTF-8", "-d", classes.toString(), javaSource.toString(), module.toString());
        check(compile == 0, "compile real Java 21 annotation fixtures");
        byte[] fixture = Files.readAllBytes(classes.resolve("fixture/Fixture.class"));
        Data parsed = new Parser(fixture, "fixture/Fixture.class", 0).parse();
        check(parsed.annotations.size() == 3 && parsed.visible == 2 && parsed.invisible == 1, "class-only visible/invisible annotations");
        check(parsed.kinds.keySet().equals(Set.of("byte", "char", "double", "float", "int", "long", "short", "boolean", "string", "enum", "class", "annotation", "array")),
                "all thirteen element kinds");
        check(hasValue(parsed, "Lfixture/TriggeredBy;", "value", "class", "Lfixture/Resource;", ""), "direct class-valued member schema");
        check(hasValue(parsed, "Lfixture/Visible;", "nested", "annotation", "Lfixture/Nested;", "")
                && hasValue(parsed, "Lfixture/Visible;", "nested.type", "class", "Lfixture/Resource;", "")
                && hasValue(parsed, "Lfixture/Visible;", "many[0].type", "class", "[Ljava/lang/String;", ""), "nested root descriptor and array structure");
        check(hasValue(parsed, "Lfixture/Visible;", "empty", "array", "", "")
                && hasValue(parsed, "Lfixture/Visible;", "types[2]", "class", "V", "")
                && hasValue(parsed, "Lfixture/Visible;", "e", "enum", "Lfixture/E;", "ON"), "empty arrays, void and enum symbols");
        check(parsed.annotations.get(1).get(4).equals("1") && parsed.annotations.get(2).get(4).equals("0"), "zero-based index per attribute");
        StringWriter javap = new StringWriter(), javapErr = new StringWriter();
        int javapCode = java.util.spi.ToolProvider.findFirst("javap").orElseThrow().run(new PrintWriter(javap), new PrintWriter(javapErr),
                "-v", "-p", classes.resolve("fixture/Fixture.class").toString());
        String listing = javap.toString();
        check(javapCode == 0 && listing.contains("RuntimeVisibleAnnotations:") && listing.contains("RuntimeInvisibleAnnotations:")
                && listing.contains("fixture.TriggeredBy(") && listing.contains("value=class Lfixture/Resource;")
                && listing.contains("fixture.Visible(") && listing.contains("fixture.Nested("), "independent javap annotation cross-check");
        check(listing.contains(SECRET) && parsed.values.toString().indexOf(SECRET) < 0, "javap sees literal; index redacts it");

        List<Spec> specs = new ArrayList<>();
        try (var stream = Files.walk(classes)) {
            for (Path f : stream.filter(Files::isRegularFile).sorted().toList())
                specs.add(new Spec(classes.relativize(f).toString().replace('\\', '/'), Files.readAllBytes(f)));
        }
        specs.add(new Spec("META-INF/versions/9/fixture/Fixture.class", fixture));
        specs.add(new Spec("META-INF/versions/21/fixture/Fixture.class", fixture));
        specs.add(new Spec("resource.txt", SECRET.getBytes(StandardCharsets.UTF_8)));
        Path jarA = work.resolve("ordered.jar"), jarB = work.resolve("reversed.jar");
        zip(jarA, specs); List<Spec> reverse = new ArrayList<>(specs); Collections.reverse(reverse); zip(jarB, reverse);
        Map<Path, String> preserved = new LinkedHashMap<>(); preserved.put(jarA, sha(jarA)); preserved.put(jarB, sha(jarB));
        Path outA = work.resolve("ordered"), outB = work.resolve("reversed");
        Result a = index(root, jarA, outA, FIXTURES), b = index(root, jarB, outB, FIXTURES);
        check(a.failed == 0 && a.parsed == specs.size() - 1 && a.versioned == 2, "every class and physical multi-release variant");
        for (String f : HEADERS.keySet()) {
            check(Arrays.equals(Files.readAllBytes(outA.resolve(f)), Files.readAllBytes(outB.resolve(f))), "ZIP-order-independent CSV");
            String text = Files.readString(outA.resolve(f));
            for (String hidden : List.of(SECRET, "7654321", "876543210123", "98765.125", "54321.25", "TARGET_MUST_NOT_EXECUTE"))
                check(!text.contains(hidden), "literal redaction");
        }
        check(a.json().replace(a.jarSha, "INPUT_SHA").equals(b.json().replace(b.jarSha, "INPUT_SHA")), "report determinism except required JAR provenance");
        check(!a.json().contains(root.toString()) && !a.json().contains("timestamp"), "portable untimed report");
        check(a.opaque.getOrDefault("method.Code", 0L) > 0 && a.opaque.getOrDefault("class.RuntimeVisibleTypeAnnotations", 0L) > 0
                && a.opaque.getOrDefault("field.RuntimeInvisibleAnnotations", 0L) > 0, "explicit opaque scopes");
        Result repeated = index(root, jarA, outA, FIXTURES);
        check(repeated.json().equals(a.json()), "deterministic guarded replacement on rerun");
        zipBoundTests(root, work, jarA, outA, preserved);

        Raw raw = new Raw();
        rawTests(raw);
        byte[] trailing = Arrays.copyOf(fixture, fixture.length + 1);
        Path partialJar = work.resolve("partial.jar");
        zip(partialJar, List.of(new Spec("a.class", fixture), new Spec("z.class", trailing),
                new Spec("kind.class", raw.clazz(List.of(raw.attr(raw.ann('!')))))));
        preserved.put(partialJar, sha(partialJar));
        Path partialOut = work.resolve("partial"); Result partial = index(root, partialJar, partialOut, FIXTURES);
        check(partial.failed == 2 && partial.parsed == 1 && partial.annotations == 3, "partial failure coverage and no leaked rows");
        check(!Files.readString(partialOut.resolve("annotations.csv")).contains("z.class")
                && !Files.readString(partialOut.resolve("annotation-values.csv")).contains("kind.class")
                && partial.unsupported.containsKey("unsupported_element_tag_33"), "failed class rollback and unsupported kind report");

        Path duplicates = work.resolve("duplicates.jar");
        zip(duplicates, List.of(new Spec("dupe/A.class", fixture), new Spec("dupe/B.class", raw.clazz(List.of()))));
        byte[] duplicateZip = Files.readAllBytes(duplicates);
        replaceAscii(duplicateZip, "dupe/B.class", "dupe/A.class");
        Path physicalDuplicates = work.resolve("physical-duplicates.jar"); fresh(physicalDuplicates, duplicateZip);
        preserved.put(physicalDuplicates, sha(physicalDuplicates));
        Path duplicateOut = work.resolve("duplicates");
        Result duplicateResult = index(root, physicalDuplicates, duplicateOut, FIXTURES);
        String duplicateCoverage = Files.readString(duplicateOut.resolve("coverage.csv"));
        check(duplicateResult.classes == 2 && duplicateResult.failed == 2 && duplicateResult.annotations == 0
                && duplicateCoverage.contains(sha(fixture)) && duplicateCoverage.contains(sha(raw.clazz(List.of()))),
                "duplicate physical entries independently hashed and all rejected");
        Path reversedDuplicates = work.resolve("reversed-duplicates.jar");
        zip(reversedDuplicates, List.of(new Spec("dupe/A.class", raw.clazz(List.of())), new Spec("dupe/B.class", fixture)));
        byte[] reversedDuplicateZip = Files.readAllBytes(reversedDuplicates);
        replaceAscii(reversedDuplicateZip, "dupe/B.class", "dupe/A.class");
        Path reversedPhysical = work.resolve("reversed-physical-duplicates.jar"); fresh(reversedPhysical, reversedDuplicateZip);
        Path reversedDuplicateOut = work.resolve("reversed-duplicates");
        index(root, reversedPhysical, reversedDuplicateOut, FIXTURES);
        for (String f : HEADERS.keySet()) check(Arrays.equals(Files.readAllBytes(duplicateOut.resolve(f)),
                Files.readAllBytes(reversedDuplicateOut.resolve(f))), "duplicate ZIP-order independence");
        preserved.put(reversedPhysical, sha(reversedPhysical));
        guardTests(root, work, jarA, preserved);
        cliTests(root, work, jarA, partialJar);
        for (var e : preserved.entrySet()) check(e.getValue().equals(sha(e.getKey())), "original fixture JAR preserved");
        System.out.printf(Locale.ROOT, "self-test passed: checks=%d rejected_malformed=%d unavailable_link_checks=%d; javac=21 javap=verified%n",
                checks, rejected, skippedLinkChecks);
        System.out.println("fixtures=" + FIXTURES + "/run-* (synthetic sources/classes/JARs only)");
    }
    static boolean hasValue(Data data, String root, String path, String kind, String ref, String constant) {
        return data.values.stream().anyMatch(r -> r.get(5).equals(root) && r.get(6).equals(path)
                && r.get(7).equals(kind) && r.get(8).equals(ref) && r.get(9).equals(constant));
    }
    record Spec(String name, byte[] bytes) {}
    static void zip(Path jar, List<Spec> specs) throws IOException {
        try (ZipOutputStream out = new ZipOutputStream(Files.newOutputStream(jar, StandardOpenOption.CREATE_NEW))) {
            for (Spec s : specs) {
                ZipEntry e = new ZipEntry(s.name()); e.setTime(315532800000L);
                out.putNextEntry(e); out.write(s.bytes()); out.closeEntry();
            }
        }
    }
    static void replaceAscii(byte[] bytes, String from, String to) throws Exception {
        byte[] a = from.getBytes(StandardCharsets.US_ASCII), b = to.getBytes(StandardCharsets.US_ASCII); int count = 0;
        check(a.length == b.length, "same-length ZIP name mutation");
        for (int i = 0; i <= bytes.length - a.length; i++) {
            boolean match = true;
            for (int j = 0; j < a.length; j++) if (bytes[i + j] != a[j]) { match = false; break; }
            if (match) { System.arraycopy(b, 0, bytes, i, b.length); count++; i += a.length - 1; }
        }
        check(count == 2, "mutated local and central ZIP entry names");
    }

    @FunctionalInterface interface Binary { void write(DataOutputStream out) throws IOException; }
    static byte[] binary(Binary body) throws IOException {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (DataOutputStream out = new DataOutputStream(bytes)) { body.write(out); }
        return bytes.toByteArray();
    }
    record Attr(int name, byte[] bytes) {}
    // Small hand-built fixtures complement javac's legal outputs (malformed tags, nested arrays, condy).
    static final class Raw {
        final ByteArrayOutputStream poolBytes = new ByteArrayOutputStream();
        final DataOutputStream pool = new DataOutputStream(poolBytes);
        int count = 1;
        final int objectName, object, thisName, self, visible, invisible, root, nested, value, strange, resource,
                enumType, enumName, string, integer, floatValue, longValue, doubleValue;
        Raw() throws IOException {
            objectName = utf("java/lang/Object"); object = cp(7, objectName, 0);
            thisName = utf("fixture/Raw"); self = cp(7, thisName, 0);
            visible = utf("RuntimeVisibleAnnotations"); invisible = utf("RuntimeInvisibleAnnotations");
            root = utf("Lfixture/Visible;"); nested = utf("Lfixture/Nested;"); value = utf("value");
            strange = utf("x]y%"); resource = utf("Lfixture/Resource;"); enumType = utf("Lfixture/E;"); enumName = utf("ON");
            string = utf(SECRET + "\0\ud83d\ude80"); integer = cp(3, 0, 0); floatValue = cp(4, 0, 0);
            longValue = cp(5, 0, 0); doubleValue = cp(6, 0, 0);
            cp(8, string, 0);
            int fieldNt = cp(12, utf("field"), utf("I")); cp(9, self, fieldNt);
            int initNt = cp(12, utf("<init>"), utf("()V")); int init = cp(10, object, initNt);
            int methodNt = cp(12, utf("run"), utf("()V")); cp(11, self, methodNt);
            cp(15, 8, init); cp(16, utf("()V"), 0);
            cp(17, 0, fieldNt); cp(18, 0, methodNt); // Bootstrap table deliberately outside extraction scope.
            cp(19, utf("annotation.fixture"), 0); cp(20, utf("fixture"), 0);
        }
        int utf(String text) throws IOException { int i = count++; pool.writeByte(1); pool.writeUTF(text); return i; }
        int cp(int tag, int a, int b) throws IOException {
            int i = count++; pool.writeByte(tag);
            switch (tag) {
                case 3, 4 -> pool.writeInt(0x12345678);
                case 5, 6 -> { pool.writeLong(0x123456789abcdefL); count++; }
                case 7, 8, 16, 19, 20 -> pool.writeShort(a);
                case 9, 10, 11, 12, 17, 18 -> { pool.writeShort(a); pool.writeShort(b); }
                case 15 -> { pool.writeByte(a); pool.writeShort(b); }
                default -> throw new IOException("fixture builder tag");
            }
            return i;
        }
        byte[] clazz(List<Attr> attrs) throws IOException {
            return binary(o -> {
                o.writeInt(0xcafebabe); o.writeShort(0); o.writeShort(65);
                o.writeShort(count); poolBytes.writeTo(o);
                o.writeShort(0x21); o.writeShort(self); o.writeShort(object);
                o.writeShort(0); o.writeShort(0); o.writeShort(0); o.writeShort(attrs.size());
                for (Attr a : attrs) { o.writeShort(a.name()); o.writeInt(a.bytes().length); o.write(a.bytes()); }
            });
        }
        Attr attr(byte[] annotation) throws IOException {
            return new Attr(visible, binary(o -> { o.writeShort(1); o.write(annotation); }));
        }
        byte[] ann(int tag, int... indices) throws IOException {
            return binary(o -> {
                o.writeShort(root); o.writeShort(1); o.writeShort(value); o.writeByte(tag);
                for (int i : indices) o.writeShort(i);
            });
        }
    }
    static void rawTests(Raw raw) throws Exception {
        byte[] valid = raw.clazz(List.of(raw.attr(raw.ann('c', raw.resource))));
        Data d = new Parser(valid, "Raw.class", 0).parse();
        check(hasValue(d, "Lfixture/Visible;", "value", "class", "Lfixture/Resource;", ""), "hand-built class-valued annotation");
        Reader header = new Reader(valid); header.skip(8); Pool cp = new Pool(header, 65);
        Set<Integer> tags = new HashSet<>(); for (int t : cp.tags) if (t > 0) tags.add(t);
        check(tags.equals(Set.of(1, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 15, 16, 17, 18, 19, 20)), "all Java 21 CP tags decoded structurally");
        for (int i = 0; i < valid.length; i++) {
            byte[] truncated = Arrays.copyOf(valid, i);
            rejects(null, () -> new Parser(truncated, "Raw.class", 0).parse());
        }
        for (int tag : new int[]{'B', 'C', 'I', 'S', 'Z', 'D', 'F', 'J', 's', 'c'}) {
            int badIndex = tag == 's' ? raw.self : tag == 'c' ? raw.integer : raw.string;
            rejects("constant_pool_kind", () -> new Parser(raw.clazz(List.of(raw.attr(raw.ann(tag, badIndex)))), "Raw.class", 0).parse());
        }
        rejects("constant_pool_index", () -> new Parser(raw.clazz(List.of(raw.attr(raw.ann('c', 0)))), "Raw.class", 0).parse());
        rejects("constant_pool_index", () -> new Parser(raw.clazz(List.of(raw.attr(raw.ann('J', raw.longValue + 1)))), "Raw.class", 0).parse());
        rejects("constant_pool_kind", () -> new Parser(raw.clazz(List.of(raw.attr(raw.ann('e', raw.enumType, raw.integer)))), "Raw.class", 0).parse());
        rejects("descriptor", () -> new Parser(raw.clazz(List.of(raw.attr(raw.ann('e', raw.thisName, raw.enumName)))), "Raw.class", 0).parse());
        rejects("duplicate_annotation_attribute", () -> new Parser(raw.clazz(List.of(raw.attr(raw.ann('c', raw.resource)),
                raw.attr(raw.ann('c', raw.resource)))), "Raw.class", 0).parse());
        rejects("unsupported_element_tag_33", () -> new Parser(raw.clazz(List.of(raw.attr(raw.ann('!')))), "Raw.class", 0).parse());
        byte[] tooNew = valid.clone(); tooNew[7] = 66;
        rejects("unsupported_class_version", () -> new Parser(tooNew, "Raw.class", 0).parse());
        byte[] unknownCp = valid.clone(); unknownCp[10] = 2;
        rejects("unsupported_cp_tag_2", () -> new Parser(unknownCp, "Raw.class", 0).parse());
        byte[] badUtf = valid.clone(); badUtf[13] = 0;
        rejects("modified_utf", () -> new Parser(badUtf, "Raw.class", 0).parse());
        // Attribute lengths, trailing bytes, root CP kind and duplicate member names.
        byte[] oversized = valid.clone(); int attributeLength = oversized.length - raw.attr(raw.ann('c', raw.resource)).bytes().length - 4;
        Arrays.fill(oversized, attributeLength, attributeLength + 4, (byte)0xff);
        rejects("length_bound", () -> new Parser(oversized, "Raw.class", 0).parse());
        rejects("trailing_bytes", () -> new Parser(Arrays.copyOf(valid, valid.length + 1), "Raw.class", 0).parse());
        byte[] badRoot = binary(o -> { o.writeShort(raw.integer); o.writeShort(0); });
        rejects("constant_pool_kind", () -> new Parser(raw.clazz(List.of(raw.attr(badRoot))), "Raw.class", 0).parse());
        byte[] duplicateElement = binary(o -> {
            o.writeShort(raw.root); o.writeShort(2);
            for (int i = 0; i < 2; i++) { o.writeShort(raw.value); o.writeByte('c'); o.writeShort(raw.resource); }
        });
        rejects("duplicate_annotation_element", () -> new Parser(raw.clazz(List.of(raw.attr(duplicateElement))), "Raw.class", 0).parse());
        byte[] nestedArray = binary(o -> {
            o.writeShort(raw.root); o.writeShort(1); o.writeShort(raw.strange);
            o.writeByte('['); o.writeShort(1); o.writeByte('['); o.writeShort(1); o.writeByte('c'); o.writeShort(raw.resource);
        });
        Data arrays = new Parser(raw.clazz(List.of(raw.attr(nestedArray))), "Raw.class", 0).parse();
        check(hasValue(arrays, "Lfixture/Visible;", "x%005Dy%0025[0][0]", "class", "Lfixture/Resource;", ""), "unambiguous escaped paths and nested arrays");
        byte[] deepArray = binary(o -> {
            o.writeShort(raw.root); o.writeShort(1); o.writeShort(raw.value);
            for (int i = 0; i <= MAX_DEPTH; i++) { o.writeByte('['); o.writeShort(1); }
            o.writeByte('c'); o.writeShort(raw.resource);
        });
        rejects("annotation_depth", () -> new Parser(raw.clazz(List.of(raw.attr(deepArray))), "Raw.class", 0).parse());
        byte[] deepAnnotation = binary(o -> {
            o.writeShort(raw.root); o.writeShort(1); o.writeShort(raw.value);
            for (int i = 0; i <= MAX_DEPTH; i++) { o.writeByte('@'); o.writeShort(raw.nested); o.writeShort(1); o.writeShort(raw.value); }
            o.writeByte('c'); o.writeShort(raw.resource);
        });
        rejects("annotation_depth", () -> new Parser(raw.clazz(List.of(raw.attr(deepAnnotation))), "Raw.class", 0).parse());
        byte[] atDepthLimit = binary(o -> {
            o.writeShort(raw.root); o.writeShort(1); o.writeShort(raw.value);
            for (int i = 1; i < MAX_DEPTH; i++) { o.writeByte('['); o.writeShort(1); }
            o.writeByte('c'); o.writeShort(raw.resource);
        });
        check(new Parser(raw.clazz(List.of(raw.attr(atDepthLimit))), "Raw.class", 0).parse().values.size() == MAX_DEPTH,
                "depth bound inclusive boundary");
        byte[] many = binary(o -> {
            o.writeShort(raw.root); o.writeShort(1); o.writeShort(raw.value); o.writeByte('['); o.writeShort(2);
            for (int j = 0; j < 2; j++) {
                o.writeByte('['); o.writeShort(60000);
                for (int i = 0; i < 60000; i++) { o.writeByte('I'); o.writeShort(raw.integer); }
            }
        });
        rejects("annotation_nodes", () -> new Parser(raw.clazz(List.of(raw.attr(many))), "Raw.class", 0).parse());
        // Index/kind failures in CP entries themselves, including forward references and handles.
        int cpStart = 10, firstClass = cpStart + 3 + "java/lang/Object".length();
        byte[] badCpKind = valid.clone(); badCpKind[firstClass + 1] = 0; badCpKind[firstClass + 2] = (byte)raw.integer;
        rejects("constant_pool_kind", () -> new Parser(badCpKind, "Raw.class", 0).parse());
        byte[] badCpIndex = valid.clone(); badCpIndex[firstClass + 1] = 0; badCpIndex[firstClass + 2] = 0;
        rejects("constant_pool_index", () -> new Parser(badCpIndex, "Raw.class", 0).parse());
        rejects("name_bound", () -> structural("a".repeat(MAX_NAME + 1)));
        rejects("structural_name", () -> structural("unpaired\ud800"));
        rejects("descriptor", () -> descriptor("[V", false, true));
        rejects("descriptor", () -> descriptor("[".repeat(256) + "I", false, false));
        for (byte[] utf : List.of(new byte[]{0, 1, 0}, new byte[]{0, 2, (byte)0xc1, (byte)0x80},
                new byte[]{0, 3, (byte)0xe0, (byte)0x80, (byte)0x80}, new byte[]{0, 1, (byte)0xf0}))
            rejects("modified_utf", () -> new Reader(utf).utf());
        check(new Reader(new byte[]{0, 2, (byte)0xc0, (byte)0x80}).utf().equals("\0"), "modified UTF encoded NUL");
        check(segment("a.b[0]%").equals("a%002Eb%005B0%005D%0025"), "path segment escaping");
    }

    static void guardTests(Path root, Path work, Path jar, Map<Path, String> preserved) throws Exception {
        rejects("output_scope", () -> owned(root, root.resolve("docs"), FIXTURES));
        Path foreign = Files.createDirectory(work.resolve("foreign"));
        fresh(foreign.resolve("keep.txt"), new byte[]{1, 2, 3});
        rejects("foreign_output", () -> index(root, jar, foreign, FIXTURES));
        check(Arrays.equals(Files.readAllBytes(foreign.resolve("keep.txt")), new byte[]{1, 2, 3}), "foreign file preservation");
        Path hard = Files.createDirectory(work.resolve("hard-input"));
        try {
            Files.createLink(hard.resolve("annotations.csv"), jar);
            rejects("input_alias", () -> index(root, jar, hard, FIXTURES));
            check(sha(jar).equals(preserved.get(jar)), "hard-linked input preserved");
        } catch (UnsupportedOperationException | FileSystemException e) { skippedLinkChecks++; }
        Path other = work.resolve("other-hardlink-target"); fresh(other, new byte[]{9, 8, 7});
        Path hardOther = Files.createDirectory(work.resolve("hard-other"));
        try {
            Files.createLink(hardOther.resolve("annotations.csv"), other);
            if (other.getFileSystem().supportedFileAttributeViews().contains("unix"))
                rejects("hardlinked_output", () -> index(root, jar, hardOther, FIXTURES));
            else index(root, jar, hardOther, FIXTURES);
            check(Arrays.equals(Files.readAllBytes(other), new byte[]{9, 8, 7}), "unrelated hardlink target preserved");
        } catch (UnsupportedOperationException | FileSystemException e) { skippedLinkChecks++; }
        Path redirected = work.resolve("redirected");
        Path destination = Files.createDirectory(work.resolve("redirect-destination"));
        try {
            Files.createSymbolicLink(redirected, destination);
            rejects("redirected_output", () -> index(root, jar, redirected, FIXTURES));
            try (var children = Files.list(destination)) { check(children.findAny().isEmpty(), "redirect destination preserved"); }
        } catch (UnsupportedOperationException | FileSystemException e) { skippedLinkChecks++; }
        Path fileLink = Files.createDirectory(work.resolve("file-link"));
        try {
            Files.createSymbolicLink(fileLink.resolve("coverage.csv"), jar);
            rejects("redirected_output", () -> index(root, jar, fileLink, FIXTURES));
        } catch (UnsupportedOperationException | FileSystemException e) { skippedLinkChecks++; }
        if (System.getProperty("os.name").startsWith("Windows")) {
            Path junction = work.resolve("junction");
            Process p = new ProcessBuilder("cmd.exe", "/d", "/c", "mklink", "/J", junction.toString(), destination.toString())
                    .redirectOutput(ProcessBuilder.Redirect.DISCARD).redirectError(ProcessBuilder.Redirect.DISCARD).start();
            check(p.waitFor() == 0, "create local junction fixture");
            rejects("redirected_output", () -> index(root, jar, junction, FIXTURES));
        }
        Path invalidPathJar = work.resolve("invalid-path.jar");
        zip(invalidPathJar, List.of(new Spec("../escape.class", new Raw().clazz(List.of())),
                new Spec("META-INF/versions/08/fixture/Raw.class", new Raw().clazz(List.of()))));
        Result invalidPaths = index(root, invalidPathJar, work.resolve("invalid-path-output"), FIXTURES);
        check(invalidPaths.failed == 2 && invalidPaths.failures.containsKey("entry_path") && invalidPaths.failures.containsKey("release_path"),
                "invalid archive and multi-release paths get bounded failure coverage");
        preserved.put(invalidPathJar, sha(invalidPathJar));
        Path empty = work.resolve("empty.jar"); zip(empty, List.of());
        check(index(root, empty, work.resolve("empty"), FIXTURES).classes == 0, "empty archive headers and report");
        Path notZip = work.resolve("not-zip.jar"); fresh(notZip, new byte[]{1, 2, 3});
        rejects("zip_structure", () -> index(root, notZip, work.resolve("not-zip"), FIXTURES));
    }

    static void writeLittle(DataOutputStream out, long value, int length) throws IOException {
        for (int i = 0; i < length; i++) { out.writeByte((int)value); value >>>= 8; }
    }
    static void zipBoundTests(Path root, Path work, Path original, Path originalOut, Map<Path, String> preserved) throws Exception {
        byte[] zip = Files.readAllBytes(original); int eocd = zip.length - 22;
        check(little(zip, eocd, 4) == 0x06054b50L, "fixture ordinary EOCD");
        byte[] enormous = zip.clone();
        Arrays.fill(enormous, eocd + 12, eocd + 16, (byte)0x7f);
        Path oversized = work.resolve("oversized-directory.jar"); fresh(oversized, enormous);
        rejects("archive_directory_bound", () -> containerBound(oversized));
        byte[] outside = zip.clone();
        Arrays.fill(outside, eocd + 16, eocd + 20, (byte)0x7f);
        Path badOffset = work.resolve("bad-directory-offset.jar"); fresh(badOffset, outside);
        rejects("zip_structure", () -> containerBound(badOffset));
        long entries = little(zip, eocd + 10, 2), size = little(zip, eocd + 12, 4), offset = little(zip, eocd + 16, 4);
        byte[] zip64 = binary(o -> {
            o.write(zip, 0, eocd);
            writeLittle(o, 0x06064b50L, 4); writeLittle(o, 44, 8);
            writeLittle(o, 45, 2); writeLittle(o, 45, 2); writeLittle(o, 0, 4); writeLittle(o, 0, 4);
            writeLittle(o, entries, 8); writeLittle(o, entries, 8); writeLittle(o, size, 8); writeLittle(o, offset, 8);
            writeLittle(o, 0x07064b50L, 4); writeLittle(o, 0, 4); writeLittle(o, eocd, 8); writeLittle(o, 1, 4);
            byte[] end = Arrays.copyOfRange(zip, eocd, zip.length);
            Arrays.fill(end, 8, 20, (byte)0xff); o.write(end);
        });
        Path zip64Jar = work.resolve("zip64.jar"); fresh(zip64Jar, zip64);
        Path zip64Out = work.resolve("zip64"); Result result = index(root, zip64Jar, zip64Out, FIXTURES);
        check(result.failed == 0, "single-disk ZIP64 accepted");
        for (String f : HEADERS.keySet()) check(Arrays.equals(Files.readAllBytes(originalOut.resolve(f)), Files.readAllBytes(zip64Out.resolve(f))),
                "ZIP64 CSV equivalence");
        preserved.put(zip64Jar, sha(zip64Jar));
    }

    static void cliTests(Path root, Path work, Path completeJar, Path partialJar) throws Exception {
        // An isolated fixture project exercises the real source-launcher/main exit protocol, while
        // --self-test itself still writes exclusively under its build/deobfuscation fixture boundary.
        Path project = Files.createDirectory(work.resolve("cli-project"));
        Path tools = Files.createDirectories(project.resolve("tools/deobfuscation"));
        fresh(tools.resolve("ClassAnnotationIndex.java"), Files.readAllBytes(root.resolve("tools/deobfuscation/ClassAnnotationIndex.java")));
        check(cli(project, "--jar", completeJar.toString(), "--output", OUTPUT) == 0, "CLI complete exit 0");
        check(cli(project, "--jar", partialJar.toString(), "--output", OUTPUT) == 1, "CLI partial exit 1");
        check(Files.readString(project.resolve(OUTPUT).resolve("report.json")).contains("\"complete\": false"), "CLI partial report publication");
        check(cli(project, "--jar", completeJar.toString(), "--output", "elsewhere") == 2, "CLI invalid output exit 2");
        check(cli(project, "--jar", work.resolve("not-zip.jar").toString(), "--output", OUTPUT) == 2, "CLI fatal archive exit 2");
    }
    static int cli(Path project, String... args) throws Exception {
        List<String> command = new ArrayList<>(List.of(Path.of(System.getProperty("java.home"), "bin", "java").toString(),
                "-Xmx256m", "tools/deobfuscation/ClassAnnotationIndex.java"));
        command.addAll(List.of(args));
        Process process = new ProcessBuilder(command).directory(project.toFile())
                .redirectOutput(ProcessBuilder.Redirect.DISCARD).redirectError(ProcessBuilder.Redirect.DISCARD).start();
        if (!process.waitFor(60, java.util.concurrent.TimeUnit.SECONDS)) {
            process.destroyForcibly(); throw new Problem("self_test", "self-test CLI subprocess exceeded time bound");
        }
        return process.exitValue();
    }
}
