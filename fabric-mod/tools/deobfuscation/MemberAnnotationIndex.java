// Standalone JDK 21 source launcher; see MEMBER-ANNOTATIONS.md. No target class loading.
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.security.*;
import java.util.*;
import java.util.zip.*;
import javax.tools.ToolProvider;

public class MemberAnnotationIndex {
    static final String OUTPUT = "docs/generated/member-annotations";
    static final String AUDIT_OUTPUT_PROPERTY = "renderhud.audit.output-root";
    static final String FIXTURES = "build/deobfuscation/member-annotation-self-test";
    static final int MAX_CLASS = 64 * 1024 * 1024, MAX_ENTRIES = 1_000_000;
    static final int MAX_CLASSES = 250_000, MAX_NAME = 4096, MAX_DEPTH = 64;
    static final int MAX_NODES = 100_000, MAX_PATH = 8192, MAX_ROW_CHARS = 32 * 1024 * 1024;
    static final int MAX_CENTRAL_DIRECTORY = 64 * 1024 * 1024, MAX_ARCHIVE_NAMES = 16 * 1024 * 1024;
    static final long MAX_JAR = 8L << 30, MAX_EXPANDED = 16L << 30;
    static final Map<String, String> HEADERS = new LinkedHashMap<>();
    static final Set<String> FILES = Set.of("member-annotations.csv", "member-annotation-values.csv",
            "annotation-defaults.csv", "member-coverage.csv", "report.json");
    static final Set<String> KNOWN_ATTRIBUTES = Set.of(
            "ConstantValue", "Code", "StackMapTable", "Exceptions", "InnerClasses", "EnclosingMethod",
            "Synthetic", "Signature", "SourceFile", "SourceDebugExtension", "LineNumberTable",
            "LocalVariableTable", "LocalVariableTypeTable", "Deprecated", "RuntimeVisibleAnnotations",
            "RuntimeInvisibleAnnotations", "RuntimeVisibleParameterAnnotations", "RuntimeInvisibleParameterAnnotations",
            "RuntimeVisibleTypeAnnotations", "RuntimeInvisibleTypeAnnotations", "AnnotationDefault", "BootstrapMethods",
            "MethodParameters", "Module", "ModulePackages", "ModuleMainClass", "NestHost", "NestMembers",
            "Record", "PermittedSubclasses");
    static {
        HEADERS.put("member-annotations.csv", "entry,release,owner,name,descriptor,location,visibility,annotation_index,annotation_descriptor");
        HEADERS.put("member-annotation-values.csv", "entry,release,owner,name,descriptor,location,visibility,annotation_index,annotation_descriptor,element_path,value_kind,referenced_descriptor,enum_constant");
        HEADERS.put("annotation-defaults.csv", "entry,release,owner,name,descriptor,location,element_path,value_kind,referenced_descriptor,enum_constant");
        HEADERS.put("member-coverage.csv", "entry,release,owner,sha256,bytes,status,failure_code,failure");
    }

    public static void main(String[] args) {
        try {
            int status = execute(args);
            if (status != 0) System.exit(status);
        } catch (Exception e) {
            // Never echo external exception messages, paths, classpath text, or literal payloads.
            System.err.println("MemberAnnotationIndex: " + diagnostic(e));
            System.exit(2);
        }
    }

    static int execute(String[] args) throws Exception {
        require(Runtime.version().feature() == 21 && ToolProvider.getSystemJavaCompiler() != null
                && java.util.spi.ToolProvider.findFirst("javap").isPresent(), "jdk_required", "full JDK 21 required");
        if (args.length == 0 || Arrays.equals(args, new String[]{"--help"})) {
            System.out.println("""
                    From fabric-mod (full JDK 21):
                      java -Xmx1200m tools/deobfuscation/MemberAnnotationIndex.java --jar ../lunar-original.jar --output docs/generated/member-annotations
                      java -Xmx1200m tools/deobfuscation/MemberAnnotationIndex.java --self-test
                    Field/method declaration annotations, method parameter annotations, and method AnnotationDefault are decoded.
                    Type-use attributes and all unrelated attributes remain opaque; no target class is loaded.
                    Exit: 0 complete, 1 partial class coverage, 2 fatal/invalid invocation.
                    """);
            return 0;
        }
        Path root = Path.of("").toRealPath();
        require(Files.isRegularFile(root.resolve("tools/deobfuscation/MemberAnnotationIndex.java")),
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
        Path auditRoot = auditOutputRoot();
        require(output.equals(root.resolve(OUTPUT)) || auditRoot != null && output.startsWith(auditRoot),
                "output_scope", "output must be the dedicated task directory or an audit-owned directory");
        Result r = index(root, jar, output, OUTPUT);
        System.out.printf(Locale.ROOT, "classes=%d parsed=%d failed=%d annotations=%d values=%d defaults=%d multi_release=%d%n",
                r.classes, r.parsed, r.failed, r.annotations, r.values, r.defaults, r.versioned);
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
        return e instanceof Problem ? ((Problem)e).code : "I/O or tool failure (" + e.getClass().getSimpleName() + ")";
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
        Path base = root.resolve(boundary).toAbsolutePath().normalize();
        path = root.resolve(path).toAbsolutePath().normalize();
        require(path.startsWith(base) || auditOutput(path), "output_scope", "path outside task-owned boundary");
        ancestors(path);
        return path;
    }

    static Path auditOutputRoot() {
        String configured = System.getProperty(AUDIT_OUTPUT_PROPERTY, "");
        if (configured.isBlank()) return null;
        try {
            return Path.of(configured).toAbsolutePath().normalize();
        } catch (InvalidPathException e) {
            return null;
        }
    }

    static boolean auditOutput(Path path) {
        Path auditRoot = auditOutputRoot();
        return auditRoot != null && path.toAbsolutePath().normalize().startsWith(auditRoot);
    }
    static void target(Path file, Path jar) throws IOException {
        ancestors(file);
        if (!Files.exists(file, LinkOption.NOFOLLOW_LINKS)) return;
        require(Files.isRegularFile(file, LinkOption.NOFOLLOW_LINKS), "output_type", "output target is not a regular file");
        require(!Files.isSameFile(file, jar), "input_alias", "output target aliases input JAR");
        if (file.getFileSystem().supportedFileAttributeViews().contains("unix"))
            require(((Number)Files.getAttribute(file, "unix:nlink", LinkOption.NOFOLLOW_LINKS)).longValue() == 1,
                    "hardlinked_output", "output target has multiple hard links");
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
        void need(int n) throws Problem { require(n >= 0 && n <= end - p, "truncated", "truncated class structure"); }
        int u1() throws Problem { need(1); return bytes[p++] & 255; }
        int u2() throws Problem { return u1() << 8 | u1(); }
        long u4() throws Problem { return (long)u2() << 16 | u2(); }
        void skip(int n) throws Problem { need(n); p += n; }
        Reader slice(long n) throws Problem {
            require(n >= 0 && n <= Integer.MAX_VALUE, "length_bound", "attribute exceeds length bound");
            need((int)n); Reader r = new Reader(bytes, p, p + (int)n); p += (int)n; return r;
        }
        void done() throws Problem { require(p == end, "trailing_bytes", "unexpected trailing structure bytes"); }
        String utf() throws Problem {
            int n = u2(); need(n); int stop = p + n; StringBuilder text = new StringBuilder(n);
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
            this.major = major; int n = r.u2(); require(n > 0, "constant_pool_index", "empty constant pool");
            tags = new int[n]; a = new int[n]; b = new int[n]; strings = new String[n];
            for (int i = 1; i < n; i++) {
                int tag = tags[i] = r.u1();
                switch (tag) {
                    case 1 -> strings[i] = r.utf();
                    case 3, 4 -> r.skip(4);
                    case 5, 6 -> { r.skip(8); require(i + 1 < n, "constant_pool_wide", "wide constant occupies final pool slot"); tags[++i] = -1; }
                    case 7, 8, 16, 19, 20 -> a[i] = r.u2();
                    case 9, 10, 11, 12, 17, 18 -> { a[i] = r.u2(); b[i] = r.u2(); }
                    case 15 -> { a[i] = r.u1(); b[i] = r.u2(); }
                    default -> throw new Problem("unsupported_cp_tag_" + tag, "unsupported constant pool tag");
                }
                if (tag == 15 || tag == 16 || tag == 18) require(major >= 51, "constant_pool_version", "constant pool tag requires major 51");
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
        void nt(int i, boolean method) throws Problem { expect(i, 12); memberName(utf(a[i]), method); descriptor(utf(b[i]), method, false); }
        void validate(int i) throws Problem {
            switch (tags[i]) {
                case -1, 1, 3, 4, 5, 6 -> { }
                case 7 -> className(utf(a[i]), true);
                case 8, 19, 20 -> utf(a[i]);
                case 12 -> { utf(a[i]); utf(b[i]); }
                case 9, 10, 11 -> { expect(a[i], 7); nt(b[i], tags[i] != 9); }
                case 15 -> {
                    int kind = a[i], ref = b[i]; require(kind >= 1 && kind <= 9, "method_handle_kind", "invalid method handle reference kind");
                    if (kind <= 4) expect(ref, 9); else if (kind == 9) expect(ref, 11);
                    else if ((kind == 6 || kind == 7) && major >= 52) expect(ref, 10, 11); else expect(ref, 10);
                    expect(a[ref], 7); nt(b[ref], kind > 4); String name = utf(a[b[ref]]);
                    require(kind == 8 ? name.equals("<init>") : !name.equals("<init>") && !name.equals("<clinit>"), "method_handle_name", "invalid method handle special name");
                }
                case 16 -> descriptor(utf(a[i]), true, false);
                case 17, 18 -> { nt(b[i], tags[i] == 18); String name = utf(a[b[i]]); require(!name.equals("<init>") && !name.equals("<clinit>"), "dynamic_name", "invalid dynamic special name"); }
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
                require(Character.isHighSurrogate(c) && i + 1 < text.length() && Character.isLowSurrogate(text.charAt(i + 1)), "structural_name", "unpaired surrogate in structural name");
                i++;
            }
        }
    }
    static void className(String text, boolean array) throws Problem {
        if (array && text.startsWith("[")) { descriptor(text, false, false); return; }
        structural(text); require(!text.startsWith("/") && !text.endsWith("/") && !text.contains("//"), "class_name", "invalid internal class name");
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
            require(text.charAt(p[0]++) == '(', "descriptor", "invalid method descriptor"); int slots = 0;
            while (p[0] < text.length() && text.charAt(p[0]) != ')') {
                char first = text.charAt(p[0]); type(text, p, false); slots += first == 'J' || first == 'D' ? 2 : 1;
            }
            require(slots <= 255 && p[0] < text.length() && text.charAt(p[0]++) == ')', "descriptor", "invalid method parameters"); type(text, p, true);
        } else type(text, p, allowVoid);
        require(p[0] == text.length(), "descriptor", "trailing descriptor characters");
    }
    static int parameterCount(String text) throws Problem {
        descriptor(text, true, false); int[] p = {1}, count = {0}, slots = {0};
        while (text.charAt(p[0]) != ')') {
            char first = text.charAt(p[0]); type(text, p, false); count[0]++; slots[0] += first == 'J' || first == 'D' ? 2 : 1;
        }
        require(slots[0] <= 255, "descriptor", "method parameters exceed slot bound"); return count[0];
    }
    static void type(String text, int[] p, boolean allowVoid) throws Problem {
        require(p[0] < text.length(), "descriptor", "truncated descriptor"); char c = text.charAt(p[0]++);
        if ("BCDFIJSZ".indexOf(c) >= 0 || c == 'V' && allowVoid) return;
        if (c == '[') { int n = 1; while (p[0] < text.length() && text.charAt(p[0]) == '[') { p[0]++; n++; }
            require(n <= 255, "descriptor", "array exceeds dimension bound"); type(text, p, false); return; }
        if (c == 'L') { int end = text.indexOf(';', p[0]); require(end > p[0], "descriptor", "invalid object descriptor"); className(text.substring(p[0], end), false); p[0] = end + 1; return; }
        throw new Problem("descriptor", "invalid descriptor type");
    }
    static void annotationDescriptor(String text) throws Problem { descriptor(text, false, false); require(text.charAt(0) == 'L', "annotation_descriptor", "annotation descriptor must be an object descriptor"); }
    static String segment(String text) {
        StringBuilder b = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (c >= 'a' && c <= 'z' || c >= 'A' && c <= 'Z' || c >= '0' && c <= '9' || c == '_' || c == '$') b.append(c);
            else b.append(String.format(Locale.ROOT, "%%%04X", (int)c));
        }
        return b.toString();
    }

    static final class Data {
        String owner = "";
        final List<List<String>> annotations = new ArrayList<>(), values = new ArrayList<>(), defaults = new ArrayList<>();
        final SortedMap<String, Long> opaque = new TreeMap<>(), kinds = new TreeMap<>();
        int nodes, rowChars;
        long visible, invisible, parameterAnnotations, defaultValues;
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
            in.u2(); data.owner = cp.cls(in.u2()); className(data.owner, false);
            int parent = in.u2(); if (parent != 0) className(cp.cls(parent), false);
            int interfaces = in.u2(); for (int i = 0; i < interfaces; i++) className(cp.cls(in.u2()), false);
            members(false); members(true); attributes(in, "class", "", "", ""); in.done();
            return data;
        }

        void members(boolean method) throws Problem {
            int count = in.u2();
            for (int i = 0; i < count; i++) {
                in.u2(); String name = cp.utf(in.u2()), descriptor = cp.utf(in.u2());
                memberName(name, method); MemberDescriptor.check(descriptor, method);
                currentName = name; currentDescriptor = descriptor;
                attributes(in, method ? "method" : "field", name, descriptor, method ? "method" : "field");
            }
        }

        void attributes(Reader r, String scope, String name, String descriptor, String location) throws Problem {
            int count = r.u2(); Set<String> seen = new HashSet<>();
            for (int i = 0; i < count; i++) {
                String attribute = cp.utf(r.u2()); Reader a = r.slice(r.u4());
                boolean member = scope.equals("field") || scope.equals("method");
                if (member && (attribute.equals("RuntimeVisibleAnnotations") || attribute.equals("RuntimeInvisibleAnnotations"))) {
                    require(seen.add(attribute), "duplicate_annotation_attribute", "duplicate member annotation attribute");
                    String visibility = attribute.equals("RuntimeVisibleAnnotations") ? "visible" : "invisible";
                    int annotations = a.u2();
                    for (int j = 0; j < annotations; j++) annotation(a, location, visibility, j, null, "", 0);
                    if (visibility.equals("visible")) data.visible += annotations; else data.invisible += annotations;
                    a.done();
                } else if (scope.equals("method") &&
                        (attribute.equals("RuntimeVisibleParameterAnnotations") || attribute.equals("RuntimeInvisibleParameterAnnotations"))) {
                    require(seen.add(attribute), "duplicate_parameter_annotation_attribute", "duplicate parameter annotation attribute");
                    String visibility = attribute.equals("RuntimeVisibleParameterAnnotations") ? "visible" : "invisible";
                    int parameters = a.u1();
                    int descriptorParameters = MemberDescriptor.parameterCount(descriptor);
                    require(parameters <= descriptorParameters, "parameter_count", "parameter annotation count exceeds method descriptor");
                    for (int parameter = 0; parameter < parameters; parameter++) {
                        String parameterLocation = (parameters == descriptorParameters ? "parameter[" : "parameter_attribute[") + parameter + "]";
                        int annotations = a.u2();
                        for (int j = 0; j < annotations; j++)
                            annotation(a, parameterLocation, visibility, j, null, "", 0);
                        data.parameterAnnotations += annotations;
                    }
                    a.done();
                } else if (scope.equals("method") && attribute.equals("AnnotationDefault")) {
                    require(seen.add(attribute), "duplicate_annotation_default", "duplicate method annotation default");
                    defaultValue(a, "", 0, location);
                    a.done();
                } else {
                    String label = KNOWN_ATTRIBUTES.contains(attribute) ? attribute : "<unrecognized>";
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

        void annotation(Reader r, String location, String visibility, int index, String root, String path, int depth) throws Problem {
            node(depth, path);
            String descriptor = cp.utf(r.u2()); annotationDescriptor(descriptor);
            if (root == null) {
                root = descriptor;
                data.row(data.annotations, entry, release, data.owner, currentName, currentDescriptor,
                        location, visibility, index, descriptor);
            } else {
                valueRow(location, visibility, index, root, path, "annotation", descriptor, "");
            }
            int elements = r.u2(); Set<String> names = new HashSet<>();
            for (int i = 0; i < elements; i++) {
                String member = cp.utf(r.u2()); memberName(member, false);
                require(names.add(member), "duplicate_annotation_element", "duplicate annotation element name");
                String child = path.isEmpty() ? segment(member) : path + "." + segment(member);
                value(r, location, visibility, index, root, child, depth + 1);
            }
        }

        String currentName = "", currentDescriptor = "";

        void value(Reader r, String location, String visibility, int index, String root, String path, int depth) throws Problem {
            node(depth, path); int tag = r.u1(); String kind, reference = "", constant = "";
            switch (tag) {
                case 'B', 'C', 'I', 'S', 'Z' -> {
                    cp.expect(r.u2(), 3);
                    kind = switch (tag) { case 'B' -> "byte"; case 'C' -> "char"; case 'I' -> "int"; case 'S' -> "short"; default -> "boolean"; };
                }
                case 'D' -> { cp.expect(r.u2(), 6); kind = "double"; }
                case 'F' -> { cp.expect(r.u2(), 4); kind = "float"; }
                case 'J' -> { cp.expect(r.u2(), 5); kind = "long"; }
                case 's' -> { cp.expect(r.u2(), 1); kind = "string"; }
                case 'c' -> { reference = cp.utf(r.u2()); descriptor(reference, false, true); kind = "class"; }
                case 'e' -> {
                    reference = cp.utf(r.u2()); annotationDescriptor(reference);
                    constant = cp.utf(r.u2()); memberName(constant, false); kind = "enum";
                }
                case '@' -> { annotation(r, location, visibility, index, root, path, depth + 1); return; }
                case '[' -> {
                    valueRow(location, visibility, index, root, path, "array", "", "");
                    int count = r.u2();
                    for (int i = 0; i < count; i++) value(r, location, visibility, index, root, path + "[" + i + "]", depth + 1);
                    return;
                }
                default -> throw new Problem("unsupported_element_tag_" + tag, "unsupported annotation element kind");
            }
            valueRow(location, visibility, index, root, path, kind, reference, constant);
        }

        void defaultValue(Reader r, String path, int depth, String location) throws Problem {
            node(depth, path); int tag = r.u1(); String kind, reference = "", constant = "";
            switch (tag) {
                case 'B', 'C', 'I', 'S', 'Z' -> {
                    cp.expect(r.u2(), 3);
                    kind = switch (tag) { case 'B' -> "byte"; case 'C' -> "char"; case 'I' -> "int"; case 'S' -> "short"; default -> "boolean"; };
                }
                case 'D' -> { cp.expect(r.u2(), 6); kind = "double"; }
                case 'F' -> { cp.expect(r.u2(), 4); kind = "float"; }
                case 'J' -> { cp.expect(r.u2(), 5); kind = "long"; }
                case 's' -> { cp.expect(r.u2(), 1); kind = "string"; }
                case 'c' -> { reference = cp.utf(r.u2()); descriptor(reference, false, true); kind = "class"; }
                case 'e' -> {
                    reference = cp.utf(r.u2()); annotationDescriptor(reference);
                    constant = cp.utf(r.u2()); memberName(constant, false); kind = "enum";
                }
                case '@' -> {
                    String annotation = cp.utf(r.u2()); annotationDescriptor(annotation);
                    defaultRow(location, path, "annotation", annotation, "");
                    int elements = r.u2(); Set<String> names = new HashSet<>();
                    for (int i = 0; i < elements; i++) {
                        String member = cp.utf(r.u2()); memberName(member, false);
                        require(names.add(member), "duplicate_annotation_element", "duplicate annotation element name");
                        String child = path.isEmpty() ? segment(member) : path + "." + segment(member);
                        defaultValue(r, child, depth + 1, location);
                    }
                    return;
                }
                case '[' -> {
                    defaultRow(location, path, "array", "", "");
                    int count = r.u2();
                    for (int i = 0; i < count; i++) defaultValue(r, path + "[" + i + "]", depth + 1, location);
                    return;
                }
                default -> throw new Problem("unsupported_element_tag_" + tag, "unsupported annotation default kind");
            }
            defaultRow(location, path, kind, reference, constant);
        }

        void valueRow(String location, String visibility, int index, String root, String path,
                      String kind, String reference, String constant) throws Problem {
            data.row(data.values, entry, release, data.owner, currentName, currentDescriptor, location,
                    visibility, index, root, path, kind, reference, constant);
            data.kinds.merge(kind, 1L, Long::sum);
        }

        void defaultRow(String location, String path, String kind, String reference, String constant) throws Problem {
            data.row(data.defaults, entry, release, data.owner, currentName, currentDescriptor, location,
                    path, kind, reference, constant);
            data.kinds.merge("default." + kind, 1L, Long::sum);
            data.defaultValues++;
        }

        static final class MemberDescriptor {
            static void check(String text, boolean method) throws Problem { descriptor(text, method, false); }
            static int parameterCount(String text) throws Problem {
                descriptor(text, true, false); int position = 1, count = 0, slots = 0;
                while (text.charAt(position) != ')') {
                    char first = text.charAt(position); int[] p = {position}; type(text, p, false);
                    position = p[0]; count++; slots += first == 'J' || first == 'D' ? 2 : 1;
                }
                require(slots <= 255, "descriptor", "method parameters exceed slot bound"); return count;
            }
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
        require(n >= 0, "zip_structure", "ZIP unsigned value exceeds supported bound"); return n;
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
        try (var channel = java.nio.channels.FileChannel.open(jar, StandardOpenOption.READ)) {
            long size = channel.size(); int tailSize = (int)Math.min(size, 65557);
            byte[] tail = at(channel, size - tailSize, tailSize); int eocd = -1;
            for (int i = tail.length - 22; i >= 0; i--)
                if (little(tail, i, 4) == 0x06054b50L && i + 22 + little(tail, i + 20, 2) == tail.length) { eocd = i; break; }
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
                require(little(record, 24, 8) == entries, "zip_structure", "inconsistent ZIP64 entry count"); endPosition = zip64Position;
            }
            require(entries <= MAX_ENTRIES, "archive_entry_bound", "archive exceeds entry-count bound");
            require(directory <= MAX_CENTRAL_DIRECTORY, "archive_directory_bound", "ZIP directory exceeds allocation bound");
            require(offset <= endPosition && directory <= endPosition - offset, "zip_structure", "ZIP directory exceeds input bounds");
        }
    }

    static Result index(Path root, Path jar, Path output, String boundary) throws Exception {
        require(Files.isRegularFile(jar) && Files.size(jar) <= MAX_JAR, "input_bound", "JAR must be a regular file within size bound");
        prepareOutput(root, output, boundary, jar);
        Result result = new Result(sha(jar), Files.size(jar)); containerBound(jar);
        Path stage = Files.createTempDirectory(output, ".member-annotation-stage-");
        try {
            try (ZipFile zip = new ZipFile(jar.toFile())) {
                List<Entry> entries = new ArrayList<>(); Map<String, List<Entry>> byName = new HashMap<>();
                Enumeration<? extends ZipEntry> enumeration = zip.entries(); long nameChars = 0;
                while (enumeration.hasMoreElements()) {
                    ZipEntry ze = enumeration.nextElement();
                    require(++result.archiveEntries <= MAX_ENTRIES, "archive_entry_bound", "archive exceeds entry-count bound");
                    nameChars += ze.getName().length(); require(nameChars <= MAX_ARCHIVE_NAMES, "archive_names_bound", "archive names exceed aggregate character bound");
                    if (ze.isDirectory()) { result.directories++; continue; }
                    if (!ze.getName().endsWith(".class")) { result.nonClasses++; continue; }
                    require(++result.classes <= MAX_CLASSES, "archive_class_bound", "archive exceeds class-count bound");
                    Entry entry = new Entry(ze); entries.add(entry); byName.computeIfAbsent(entry.raw, k -> new ArrayList<>()).add(entry);
                    if (entry.raw.startsWith("META-INF/versions/")) result.versioned++;
                }
                Map<String, List<Entry>> duplicates = new HashMap<>();
                byName.forEach((k, v) -> { if (v.size() > 1) duplicates.put(k, v); });
                if (!duplicates.isEmpty()) {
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
                                byte[] buffer = new byte[65536]; int n; while ((n = in.read(buffer)) != -1) scan.add(n);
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
                            require(e.zip.getCrc() < 0 || e.zip.getCrc() == content.crc(), "zip_crc", "class ZIP checksum mismatch");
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
                            tables.row("member-coverage.csv", List.of(e.display, String.valueOf(release), "", content == null ? "" : content.hash(),
                                    content == null ? "" : String.valueOf(content.size()), "failed", code, diagnostic(failure)));
                        } else {
                            for (var row : data.annotations) tables.row("member-annotations.csv", row);
                            for (var row : data.values) tables.row("member-annotation-values.csv", row);
                            for (var row : data.defaults) tables.row("annotation-defaults.csv", row);
                            result.add(data);
                            tables.row("member-coverage.csv", List.of(e.display, String.valueOf(release), data.owner, content.hash(),
                                    String.valueOf(content.size()), "parsed", "", ""));
                        }
                    }
                }
            }
            require(result.jarSha.equals(sha(jar)), "input_changed", "input JAR changed during extraction");
            for (String name : HEADERS.keySet()) result.artifacts.put(name, new Artifact(Files.size(stage.resolve(name)), sha(stage.resolve(name))));
            Files.writeString(stage.resolve("report.json"), result.json(), StandardCharsets.UTF_8, StandardOpenOption.CREATE_NEW);
            publish(root, output, boundary, jar, stage); return result;
        } finally {
            for (String name : FILES) Files.deleteIfExists(stage.resolve(name)); Files.deleteIfExists(stage);
        }
    }

    record Artifact(long bytes, String sha256) {}
    static final class Result {
        final String jarSha; final long jarBytes;
        long archiveEntries, directories, nonClasses, classes, parsed, failed, versioned, annotations, values, defaults, visible, invisible, parameterAnnotations;
        final SortedMap<String, Long> opaque = new TreeMap<>(), kinds = new TreeMap<>(), failures = new TreeMap<>(), unsupported = new TreeMap<>();
        final SortedMap<String, Artifact> artifacts = new TreeMap<>();
        Result(String hash, long bytes) { jarSha = hash; jarBytes = bytes; }
        void add(Data d) {
            parsed++; annotations += d.annotations.size(); values += d.values.size(); defaults += d.defaults.size();
            visible += d.visible; invisible += d.invisible; parameterAnnotations += d.parameterAnnotations;
            merge(opaque, d.opaque); merge(kinds, d.kinds);
        }
        String json() {
            StringBuilder b = new StringBuilder("{\n  \"schema_version\": 1,\n  \"tool\": \"MemberAnnotationIndex\",\n");
            b.append("  \"input\": {\"label\": \"explicit-supplied-original-jar\", \"sha256\": ").append(q(jarSha))
                    .append(", \"bytes\": ").append(jarBytes).append("},\n");
            b.append("  \"complete\": ").append(failed == 0).append(",\n  \"counters\": {");
            String[] keys = {"archive_entries", "directories", "non_class_entries", "class_entries", "parsed_classes", "failed_classes",
                    "physical_multi_release_classes", "member_annotations", "visible_annotations", "invisible_annotations", "parameter_annotations",
                    "annotation_value_rows", "annotation_default_rows"};
            long[] numbers = {archiveEntries, directories, nonClasses, classes, parsed, failed, versioned, annotations, visible, invisible,
                    parameterAnnotations, values, defaults};
            for (int i = 0; i < keys.length; i++) b.append(i == 0 ? "\n" : ",\n").append("    ").append(q(keys[i])).append(": ").append(numbers[i]);
            b.append("\n  },\n  \"value_kinds\": ").append(counts(kinds));
            b.append(",\n  \"failure_codes\": ").append(counts(failures));
            b.append(",\n  \"unsupported_kinds\": ").append(counts(unsupported));
            b.append(",\n  \"unsupported_or_opaque_attributes\": ").append(counts(opaque));
            b.append(",\n  \"attribute_counts_scope\": \"successfully parsed classes only; field/method attributes counted by envelope; Code internals not visited\",");
            b.append("\n  \"artifacts\": {"); int i = 0;
            for (var e : artifacts.entrySet()) b.append(i++ == 0 ? "\n" : ",\n").append("    ").append(q(e.getKey()))
                    .append(": {\"bytes\": ").append(e.getValue().bytes()).append(", \"sha256\": ").append(q(e.getValue().sha256())).append('}');
            b.append("\n  },\n  \"artifact_hash_scope\": \"four CSV files; report.json hash emitted on stdout to avoid self-reference\",\n");
            b.append("  \"limits\": {\"max_class_bytes\": ").append(MAX_CLASS).append(", \"max_jar_bytes\": ").append(MAX_JAR)
                    .append(", \"max_central_directory_bytes\": ").append(MAX_CENTRAL_DIRECTORY).append(", \"max_archive_name_chars\": ").append(MAX_ARCHIVE_NAMES)
                    .append(", \"max_expanded_bytes_per_pass\": ").append(MAX_EXPANDED).append(", \"max_archive_entries\": ").append(MAX_ENTRIES)
                    .append(", \"max_class_entries\": ").append(MAX_CLASSES).append(", \"max_structural_name_chars\": ").append(MAX_NAME)
                    .append(", \"max_annotation_depth\": ").append(MAX_DEPTH).append(", \"max_annotation_nodes_per_class\": ").append(MAX_NODES)
                    .append(", \"max_element_path_chars\": ").append(MAX_PATH).append(", \"max_row_chars_per_class\": ").append(MAX_ROW_CHARS)
                    .append(", \"max_major\": 65, \"max_physical_release\": 65535},\n");
            b.append("""
                      "boundaries": [
                        "Only field and method declaration annotations, method parameter annotations, and method AnnotationDefault values are decoded; class, type-use, record-component and Code annotations remain opaque.",
                        "All physical .class entries, including module-info, package-info and multi-release variants; release 0 means base; no runtime overlay or manifest dependency.",
                        "All annotation element literals are checked structurally but primitive and string payloads are never exported; no annotation type resolution, default expansion, inheritance or repeatable flattening is performed.",
                        "All Java 21 CP tags are structurally decoded and CP reference kinds checked; dynamic bootstrap table indices are not resolved. This is not a JVM verifier or annotation type resolver.",
                        "Every duplicate physical class name fails without member annotation/default rows; sequential duplicate hashing avoids ambiguous ZipFile name lookups.",
                        "Stable lexicographic entry/hash order and classfile member/annotation/element order; ZIP order only changes required input provenance hashes.",
                        "Outputs require unredirected task-owned paths, reject input aliases, use exclusive staging and replace rather than truncate existing files. No original target class is loaded or executed."
                      ]
                    }
                    """);
            return b.toString();
        }
    }

    static int checks, rejected, skippedLinkChecks;
    static void check(boolean ok, String label) throws Problem { require(ok, "self_test", "self-test failed: " + label); checks++; }
    @FunctionalInterface interface Action { void run() throws Exception; }
    static void rejects(String code, Action action) throws Exception {
        try { action.run(); } catch (Problem e) {
            check(code == null || e.code.equals(code), "expected " + code + ", received " + e.code); rejected++; return;
        }
        throw new Problem("self_test", "self-test expected rejection");
    }
    static void fresh(Path file, byte[] bytes) throws IOException { Files.write(file, bytes, StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE); }

    static final String SECRET = "MEMBER_ANNOTATION_PRIVATE_SENTINEL_6d92";
    static void selfTest(Path root) throws Exception {
        checks = rejected = skippedLinkChecks = 0;
        Path base = owned(root, Path.of(FIXTURES), FIXTURES); Files.createDirectories(base);
        Path work = Files.createTempDirectory(base, "run-");
        Path src = Files.createDirectory(work.resolve("src")), classes = Files.createDirectory(work.resolve("classes"));
        String source = """
                package fixture;
                import java.lang.annotation.*;
                enum Mode { ON, OFF }
                class Resource { }
                @Retention(RetentionPolicy.RUNTIME) @Target({}) @interface Nested { Class<?> type(); String text(); }
                @Retention(RetentionPolicy.RUNTIME) @Target({ElementType.FIELD, ElementType.METHOD})
                @interface MemberVisible { Class<?> type(); Nested nested() default @Nested(type=String.class,text="MEMBER_ANNOTATION_PRIVATE_SENTINEL_6d92"); int[] values() default {}; }
                @Retention(RetentionPolicy.CLASS) @Target({ElementType.FIELD, ElementType.METHOD})
                @interface MemberInvisible { Mode value() default Mode.ON; }
                @Retention(RetentionPolicy.RUNTIME) @Target(ElementType.PARAMETER)
                @interface ParameterVisible { Class<?> value(); }
                @Retention(RetentionPolicy.CLASS) @Target(ElementType.PARAMETER)
                @interface ParameterInvisible { String value(); }
                @Retention(RetentionPolicy.RUNTIME) @Target(ElementType.METHOD)
                @interface WithDefaults { Class<?> type() default Resource.class; String text() default "MEMBER_ANNOTATION_PRIVATE_SENTINEL_6d92"; Nested nested() default @Nested(type=String[].class,text="MEMBER_ANNOTATION_PRIVATE_SENTINEL_6d92"); }
                public class Fixture {
                    @MemberVisible(type=Resource.class, values={1,2}) @MemberInvisible public Object field;
                    @MemberVisible(type=Resource.class) @WithDefaults public void method(@ParameterVisible(Resource.class) @ParameterInvisible("MEMBER_ANNOTATION_PRIVATE_SENTINEL_6d92") String text, int number) { }
                }
                """;
        Path javaSource = src.resolve("Fixture.java"); fresh(javaSource, source.getBytes(StandardCharsets.UTF_8));
        int compile = ToolProvider.getSystemJavaCompiler().run(null, OutputStream.nullOutputStream(), OutputStream.nullOutputStream(),
                "--release", "21", "-proc:none", "-g", "-encoding", "UTF-8", "-d", classes.toString(), javaSource.toString());
        check(compile == 0, "compile real Java 21 member annotation fixtures");
        byte[] fixture = Files.readAllBytes(classes.resolve("fixture/Fixture.class"));
        Data parsed = new Parser(fixture, "fixture/Fixture.class", 0).parse();
        Data defaults = new Parser(Files.readAllBytes(classes.resolve("fixture/WithDefaults.class")), "fixture/WithDefaults.class", 0).parse();
        check(parsed.annotations.size() == 6 && parsed.visible == 3 && parsed.invisible == 1, "field/method and parameter annotations");
        check(parsed.parameterAnnotations == 2, "visible and invisible parameter annotations");
        check(defaults.defaults.size() >= 4, "method annotation defaults are indexed");
        check(hasAnnotation(parsed, "field", "visible", "Lfixture/MemberVisible;") && hasAnnotation(parsed, "method", "visible", "Lfixture/MemberVisible;"), "member locations");
        check(hasAnnotation(parsed, "parameter[0]", "visible", "Lfixture/ParameterVisible;")
                && hasAnnotation(parsed, "parameter[0]", "invisible", "Lfixture/ParameterInvisible;"), "parameter locations and visibility");
        check(hasValue(parsed, "field", "Lfixture/MemberVisible;", "type", "class", "Lfixture/Resource;", "")
                && hasValue(parsed, "method", "Lfixture/MemberVisible;", "type", "class", "Lfixture/Resource;", ""), "member value rows");
        check(defaults.defaults.stream().anyMatch(r -> r.get(3).equals("type") && r.get(6).isEmpty()
                && r.get(7).equals("class") && r.get(8).equals("Lfixture/Resource;")), "default class descriptor");

        StringWriter javap = new StringWriter(), javapErr = new StringWriter();
        int javapCode = java.util.spi.ToolProvider.findFirst("javap").orElseThrow().run(new PrintWriter(javap), new PrintWriter(javapErr),
                "-v", "-p", classes.resolve("fixture/Fixture.class").toString(), classes.resolve("fixture/WithDefaults.class").toString());
        String listing = javap.toString();
        check(javapCode == 0 && listing.contains("RuntimeVisibleAnnotations:") && listing.contains("RuntimeVisibleParameterAnnotations:")
                && listing.contains("AnnotationDefault:"), "independent javap member cross-check");
        check(listing.contains(SECRET) && parsed.values.toString().indexOf(SECRET) < 0 && parsed.defaults.toString().indexOf(SECRET) < 0, "literal redaction");

        byte[] shortParameterAnnotations = parameterAnnotationsFixture(2, 1);
        Data shortened = new Parser(shortParameterAnnotations, "fixture/ShortParameters.class", 0).parse();
        check(hasAnnotation(shortened, "parameter_attribute[0]", "visible", "Lfixture/Visible;"),
                "short parameter annotation table preserves attribute index without guessing descriptor alignment");

        List<Spec> specs = new ArrayList<>();
        try (var stream = Files.walk(classes)) {
            for (Path f : stream.filter(Files::isRegularFile).sorted().toList())
                specs.add(new Spec(classes.relativize(f).toString().replace('\\', '/'), Files.readAllBytes(f)));
        }
        specs.add(new Spec("META-INF/versions/9/fixture/Fixture.class", fixture));
        specs.add(new Spec("META-INF/versions/21/fixture/Fixture.class", fixture));
        specs.add(new Spec("resource.txt", SECRET.getBytes(StandardCharsets.UTF_8)));
        Path jarA = work.resolve("ordered.jar"), jarB = work.resolve("reversed.jar"); zip(jarA, specs);
        List<Spec> reverse = new ArrayList<>(specs); Collections.reverse(reverse); zip(jarB, reverse);
        Path outA = work.resolve("ordered"), outB = work.resolve("reversed");
        Result a = index(root, jarA, outA, FIXTURES), b = index(root, jarB, outB, FIXTURES);
        check(a.failed == 0 && a.parsed == specs.size() - 1 && a.versioned == 2, "every class and physical multi-release variant");
        for (String file : HEADERS.keySet()) {
            check(Arrays.equals(Files.readAllBytes(outA.resolve(file)), Files.readAllBytes(outB.resolve(file))), "ZIP-order-independent CSV");
            String text = Files.readString(outA.resolve(file)); check(!text.contains(SECRET), "literal redaction in " + file);
        }
        check(a.json().replace(a.jarSha, "INPUT_SHA").equals(b.json().replace(b.jarSha, "INPUT_SHA")), "report determinism except required JAR provenance");
        check(!a.json().contains(root.toString()) && !a.json().contains("timestamp"), "portable untimed report");
        check(a.opaque.getOrDefault("method.Code", 0L) > 0 && a.opaque.getOrDefault("class.RuntimeVisibleAnnotations", 0L) > 0, "opaque member/class attributes");
        Result repeated = index(root, jarA, outA, FIXTURES); check(repeated.json().equals(a.json()), "deterministic guarded replacement on rerun");

        Path partialJar = work.resolve("partial.jar"); zip(partialJar, List.of(new Spec("a.class", fixture), new Spec("z.class", Arrays.copyOf(fixture, fixture.length + 1))));
        Path partialOut = work.resolve("partial"); Result partial = index(root, partialJar, partialOut, FIXTURES);
        check(partial.failed == 1 && partial.parsed == 1 && partial.annotations == 6, "partial coverage and failed-row rollback");
        check(!Files.readString(partialOut.resolve("member-annotations.csv")).contains("z.class"), "failed class contributes no annotation rows");
        rawTests(); guardTests(root, work, jarA);
        cliTests(root, work, jarA, partialJar);
        System.out.printf(Locale.ROOT, "self-test passed: checks=%d rejected_malformed=%d unavailable_link_checks=%d; javac=21 javap=verified%n", checks, rejected, skippedLinkChecks);
        System.out.println("fixtures=" + FIXTURES + "/run-* (synthetic sources/classes/JARs only)");
    }

    static boolean hasAnnotation(Data data, String location, String visibility, String descriptor) {
        return data.annotations.stream().anyMatch(r -> r.get(5).equals(location) && r.get(6).equals(visibility) && r.get(8).equals(descriptor));
    }

    static byte[] parameterAnnotationsFixture(int descriptorParameters, int annotatedParameters) throws Exception {
        Raw raw = new Raw();
        int attributeName = raw.utf("RuntimeVisibleParameterAnnotations");
        int methodName = raw.utf("method");
        StringBuilder descriptor = new StringBuilder("(");
        for (int i = 0; i < descriptorParameters; i++) descriptor.append('I');
        descriptor.append(")V");
        int methodDescriptor = raw.utf(descriptor.toString());
        byte[] parameterAttribute = binary(out -> {
            out.writeByte(annotatedParameters);
            for (int i = 0; i < annotatedParameters; i++) {
                out.writeShort(1);
                out.write(raw.ann('c', raw.resource));
            }
        });
        byte[] methodAttribute = binary(out -> { out.writeShort(attributeName); out.writeInt(parameterAttribute.length); out.write(parameterAttribute); });
        return raw.methodClass(methodName, methodDescriptor, methodAttribute);
    }
    static boolean hasValue(Data data, String location, String root, String path, String kind, String reference, String constant) {
        return data.values.stream().anyMatch(r -> r.get(5).equals(location) && r.get(8).equals(root) && r.get(9).equals(path)
                && r.get(10).equals(kind) && r.get(11).equals(reference) && r.get(12).equals(constant));
    }
    record Spec(String name, byte[] bytes) {}
    static void zip(Path jar, List<Spec> specs) throws IOException {
        try (ZipOutputStream out = new ZipOutputStream(Files.newOutputStream(jar, StandardOpenOption.CREATE_NEW))) {
            for (Spec s : specs) { ZipEntry e = new ZipEntry(s.name()); e.setTime(315532800000L); out.putNextEntry(e); out.write(s.bytes()); out.closeEntry(); }
        }
    }

    static final class Raw {
        final ByteArrayOutputStream poolBytes = new ByteArrayOutputStream(); final DataOutputStream pool = new DataOutputStream(poolBytes); int count = 1;
        final int objectName, object, thisName, self, visible, root, value, resource, integer;
        Raw() throws IOException {
            objectName = utf("java/lang/Object"); object = cp(7, objectName, 0); thisName = utf("fixture/Raw"); self = cp(7, thisName, 0);
            visible = utf("RuntimeVisibleAnnotations"); root = utf("Lfixture/Visible;"); value = utf("value"); resource = utf("Lfixture/Resource;"); integer = cp(3, 0, 0);
            int fieldNt = cp(12, utf("field"), utf("I")); cp(9, self, fieldNt); int initNt = cp(12, utf("<init>"), utf("()V")); cp(10, object, initNt);
        }
        int utf(String text) throws IOException { int i = count++; pool.writeByte(1); pool.writeUTF(text); return i; }
        int cp(int tag, int a, int b) throws IOException { int i = count++; pool.writeByte(tag); switch (tag) {
            case 3, 4 -> pool.writeInt(0); case 5, 6 -> { pool.writeLong(0); count++; }
            case 7, 8, 16, 19, 20 -> pool.writeShort(a); case 9, 10, 11, 12, 17, 18 -> { pool.writeShort(a); pool.writeShort(b); }
            case 15 -> { pool.writeByte(a); pool.writeShort(b); } default -> throw new IOException("fixture builder tag"); } return i; }
        byte[] clazz(List<Attr> attrs) throws IOException { return binary(o -> {
            o.writeInt(0xcafebabe); o.writeShort(0); o.writeShort(65); o.writeShort(count); poolBytes.writeTo(o); o.writeShort(0x21); o.writeShort(self); o.writeShort(object);
            o.writeShort(0); o.writeShort(0); o.writeShort(0); o.writeShort(attrs.size()); for (Attr a : attrs) { o.writeShort(a.name()); o.writeInt(a.bytes().length); o.write(a.bytes()); }
        }); }
        Attr attr(byte[] annotation) throws IOException { return new Attr(visible, binary(o -> { o.writeShort(1); o.write(annotation); })); }
        byte[] methodClass(int methodName, int methodDescriptor, byte[] attribute) throws IOException { return binary(o -> {
            o.writeInt(0xcafebabe); o.writeShort(0); o.writeShort(65); o.writeShort(count); poolBytes.writeTo(o);
            o.writeShort(0x21); o.writeShort(self); o.writeShort(object); o.writeShort(0); o.writeShort(0);
            o.writeShort(1); o.writeShort(0x0009); o.writeShort(methodName); o.writeShort(methodDescriptor);
            o.writeShort(1); o.write(attribute); o.writeShort(0);
        }); }
        byte[] ann(int tag, int index) throws IOException { return binary(o -> { o.writeShort(root); o.writeShort(1); o.writeShort(value); o.writeByte(tag); o.writeShort(index); }); }
    }
    record Attr(int name, byte[] bytes) {}
    @FunctionalInterface interface Binary { void write(DataOutputStream out) throws IOException; }
    static byte[] binary(Binary body) throws IOException { ByteArrayOutputStream bytes = new ByteArrayOutputStream(); try (DataOutputStream out = new DataOutputStream(bytes)) { body.write(out); } return bytes.toByteArray(); }

    static void rawTests() throws Exception {
        Raw raw = new Raw(); byte[] valid = raw.clazz(List.of(raw.attr(raw.ann('c', raw.resource))));
        Data data = new Parser(valid, "Raw.class", 0).parse();
        check(hasValue(data, "field", "Lfixture/Visible;", "value", "class", "Lfixture/Resource;", "") == false, "raw fixture has no members");
        check(data.annotations.isEmpty() && data.values.isEmpty(), "class-only attributes stay opaque");
        for (int i = 0; i < valid.length; i++) { int length = i; rejects(null, () -> new Parser(Arrays.copyOf(valid, length), "Raw.class", 0).parse()); }
        byte[] trailing = Arrays.copyOf(valid, valid.length + 1); rejects("trailing_bytes", () -> new Parser(trailing, "Raw.class", 0).parse());
        rejects("unsupported_class_version", () -> { byte[] tooNew = valid.clone(); tooNew[7] = 66; new Parser(tooNew, "Raw.class", 0).parse(); });
        rejects("name_bound", () -> structural("a".repeat(MAX_NAME + 1)));
        rejects("descriptor", () -> descriptor("[V", false, true));
        check(segment("a.b[0]%").equals("a%002Eb%005B0%005D%0025"), "path segment escaping");
    }

    static void guardTests(Path root, Path work, Path jar) throws Exception {
        rejects("output_scope", () -> owned(root, root.resolve("docs"), FIXTURES));
        Path foreign = Files.createDirectory(work.resolve("foreign")); fresh(foreign.resolve("keep.txt"), new byte[]{1, 2, 3});
        rejects("foreign_output", () -> index(root, jar, foreign, FIXTURES));
        check(Arrays.equals(Files.readAllBytes(foreign.resolve("keep.txt")), new byte[]{1, 2, 3}), "foreign file preservation");
        Path notZip = work.resolve("not-zip.jar"); fresh(notZip, new byte[]{1, 2, 3}); rejects("zip_structure", () -> index(root, notZip, work.resolve("not-zip"), FIXTURES));
        Path empty = work.resolve("empty.jar"); zip(empty, List.of()); check(index(root, empty, work.resolve("empty"), FIXTURES).classes == 0, "empty archive headers and report");
    }

    static void cliTests(Path root, Path work, Path completeJar, Path partialJar) throws Exception {
        Path project = Files.createDirectory(work.resolve("cli-project")); Path tools = Files.createDirectories(project.resolve("tools/deobfuscation"));
        fresh(tools.resolve("MemberAnnotationIndex.java"), Files.readAllBytes(root.resolve("tools/deobfuscation/MemberAnnotationIndex.java")));
        check(cli(project, "--jar", completeJar.toString(), "--output", OUTPUT) == 0, "CLI complete exit 0");
        check(cli(project, "--jar", partialJar.toString(), "--output", OUTPUT) == 1, "CLI partial exit 1");
        check(Files.readString(project.resolve(OUTPUT).resolve("report.json")).contains("\"complete\": false"), "CLI partial report publication");
        check(cli(project, "--jar", completeJar.toString(), "--output", "elsewhere") == 2, "CLI invalid output exit 2");
    }
    static int cli(Path project, String... args) throws Exception {
        List<String> command = new ArrayList<>(List.of(Path.of(System.getProperty("java.home"), "bin", "java").toString(), "-Xmx256m", "tools/deobfuscation/MemberAnnotationIndex.java"));
        command.addAll(List.of(args)); Process process = new ProcessBuilder(command).directory(project.toFile()).redirectOutput(ProcessBuilder.Redirect.DISCARD).redirectError(ProcessBuilder.Redirect.DISCARD).start();
        if (!process.waitFor(60, java.util.concurrent.TimeUnit.SECONDS)) { process.destroyForcibly(); throw new Problem("self_test", "self-test CLI subprocess exceeded time bound"); }
        return process.exitValue();
    }
}
