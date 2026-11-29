// JDK 21 internal ASM only. No target class loading or execution.
// Compile AND run: --add-exports java.base/jdk.internal.org.objectweb.asm=ALL-UNNAMED
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.*;
import java.util.*;
import java.util.zip.*;
import jdk.internal.org.objectweb.asm.*;

/** Independent instruction-derived frames; the unchanged external strict oracle is a separate required gate. */
public final class RecomputeStackMaps {
    private static final int API = Opcodes.ASM9, MAX_CLASS = 64 * 1024 * 1024, MAX_CLASSES = 100_000, MAX_DEPTH = 256;
    private static final long MAX_INPUT = 512L * 1024 * 1024;
    private static final int HEADERS_ONLY = ClassReader.SKIP_CODE | ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES;
    private static final String OBJECT = "java/lang/Object", CLONEABLE = "java/lang/Cloneable", SERIALIZABLE = "java/io/Serializable";
    private static final class Problem extends RuntimeException {
        private static final long serialVersionUID = 1L;
        Problem(String message) { super(message); }
    }
    private static void require(boolean condition, String message) { if (!condition) throw new Problem(message); }
    private record Options(Path input, Path original, List<Path> classpath, Path output, Path report, boolean selfTest) { }
    public static void main(String[] args) {
        try {
            if (args.length == 0 || Arrays.equals(args, new String[]{"--help"})) {
                System.out.println("""
                        JDK21 offline independent frame recomputation (no target class loading):
                          RecomputeStackMaps --input <raw-classes-dir> --original <hierarchy-only.jar>
                            [--classpath <real.jar;other.jar>] --output <NEW-classes-dir> --report <NEW.json>
                          RecomputeStackMaps --self-test [--output <NEW-fixture-dir> --report <NEW.json>]
                        Classpath separator is the host path separator. Exact JAR entries, no multi-release overlay.
                        Both paths must be new and disjoint from inputs; report must be outside output.
                        Exit 0: internal frame-erased guard passed, EXTERNAL STRICT GATE STILL REQUIRED;
                        self-test 0: synthetic tests passed; exit 2: invalid/unresolved/rejected.
                        Compile/run: --add-exports java.base/jdk.internal.org.objectweb.asm=ALL-UNNAMED
                        """);
                return;
            }
            Options o = options(args); if (o.selfTest) selfTest(o); else recompute(o);
        } catch (Exception e) {
            System.err.println("RecomputeStackMaps: " + e.getClass().getSimpleName() + ": " + e.getMessage()); System.exit(2);
        }
    }
    private static Options options(String[] args) throws Exception {
        Map<String, String> flags = new LinkedHashMap<>(); boolean test = false;
        for (int i = 0; i < args.length; i++) {
            String key = args[i];
            if (key.equals("--self-test")) { require(!test, "duplicate --self-test"); test = true; continue; }
            require(Set.of("--input", "--original", "--classpath", "--output", "--report").contains(key), "unknown option " + key);
            require(i + 1 < args.length, "missing value for " + key);
            require(flags.put(key, args[++i]) == null, "duplicate option " + key);
        }
        if (test && flags.isEmpty()) {
            Path base = Path.of("fabric-mod/build/deobfuscation/roundtrip-agent-f3-v2/frame-recomputation/self-test-" + UUID.randomUUID());
            flags.put("--output", base.resolve("fixtures").toString()); flags.put("--report", base.resolve("self-test.json").toString());
        }
        require(flags.containsKey("--output") && flags.containsKey("--report"), "--output and --report are required");
        if (test) require(!flags.containsKey("--input") && !flags.containsKey("--original") && !flags.containsKey("--classpath"), "self-test has no external inputs");
        else require(flags.containsKey("--input") && flags.containsKey("--original"), "--input and --original are required");
        Path input = test ? null : Path.of(flags.get("--input")).toRealPath();
        if (input != null) require(Files.isDirectory(input), "input must be a classes directory");
        Path original = test ? null : jarPath(flags.get("--original")); List<Path> deps = new ArrayList<>();
        if (flags.containsKey("--classpath")) {
            String text = flags.get("--classpath"); require(!text.isBlank(), "empty classpath is ambiguous; omit --classpath");
            for (String item : text.split(java.util.regex.Pattern.quote(File.pathSeparator), -1)) {
                require(!item.isBlank(), "empty classpath entry"); Path dep = jarPath(item);
                require(!dep.equals(original) && !deps.contains(dep), "duplicate dependency path"); deps.add(dep);
            }
        }
        Path output = newPath(Path.of(flags.get("--output"))), report = newPath(Path.of(flags.get("--report")));
        checkDestinations(input, original, deps, output, report);
        return new Options(input, original, List.copyOf(deps), output, report, test);
    }
    private static Path jarPath(String text) throws Exception {
        Path p = Path.of(text).toRealPath();
        require(Files.isRegularFile(p) && p.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".jar"), "metadata dependency must be a real JAR: " + p); return p;
    }
    private static Path newPath(Path path) throws Exception {
        Path absolute = path.toAbsolutePath().normalize(); require(!Files.exists(absolute, LinkOption.NOFOLLOW_LINKS), "path already exists: " + absolute);
        Deque<Path> suffix = new ArrayDeque<>(); Path parent = absolute;
        while (!Files.exists(parent, LinkOption.NOFOLLOW_LINKS)) {
            suffix.addFirst(parent.getFileName()); parent = parent.getParent(); require(parent != null, "no existing destination ancestor");
        }
        Path resolved = parent.toRealPath(); for (Path part : suffix) resolved = resolved.resolve(part); return resolved;
    }
    private static void checkDestinations(Path input, Path original, List<Path> deps, Path output, Path report) {
        require(!output.equals(report) && !report.startsWith(output) && !output.startsWith(report), "output/report overlap");
        if (input != null) {
            require(!output.startsWith(input) && !input.startsWith(output), "output/input overlap");
            require(!report.startsWith(input) && !input.startsWith(report), "report/input overlap");
        }
        List<Path> files = new ArrayList<>(deps); if (original != null) files.add(original);
        for (Path p : files) require(!p.equals(report) && !p.startsWith(output) && !p.startsWith(report) && !output.startsWith(p) && !report.startsWith(p), "destination overlaps dependency " + p);
    }
    private static boolean safeName(String n) {
        if (n == null || n.isEmpty() || n.startsWith("/") || n.endsWith("/") || n.contains("\\") || n.contains(":")) return false;
        if (n.indexOf('.') >= 0 || n.indexOf(';') >= 0 || n.indexOf('[') >= 0 || n.indexOf(']') >= 0 || n.indexOf('\0') >= 0) return false;
        return Arrays.stream(n.split("/", -1)).noneMatch(String::isEmpty);
    }
    private static boolean safeEntry(String e) { return e.endsWith(".class") && safeName(e.substring(0, e.length() - 6)); }
    private static boolean primitive(String t) { return t.length() == 1 && "ZCBSIFJD".contains(t); }
    private static boolean array(String t) { return t.startsWith("["); }
    private static String component(String t) {
        require(array(t) && t.length() > 1, "invalid array descriptor " + t); String c = t.substring(1);
        if (c.startsWith("L")) { require(c.endsWith(";") && c.length() > 2, "invalid reference array " + t); return c.substring(1, c.length() - 1); } return c;
    }
    private static String descriptor(String t) { return array(t) ? t : "L" + t + ";"; }
    private static byte[] bounded(InputStream in) throws IOException { byte[] b = in.readNBytes(MAX_CLASS + 1); require(b.length <= MAX_CLASS, "class exceeds 64 MiB"); return b; }
    private static String sha(byte[] bytes) throws Exception { return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes)); }
    private static String sha(Path p) throws Exception {
        MessageDigest d = MessageDigest.getInstance("SHA-256");
        try (InputStream in = Files.newInputStream(p)) { byte[] b = new byte[65536]; for (int n; (n = in.read(b)) != -1;) d.update(b, 0, n); }
        return HexFormat.of().formatHex(d.digest());
    }
    private static SortedMap<String, Path> classFiles(Path input) throws Exception {
        SortedMap<String, Path> files = new TreeMap<>(); long total = 0;
        try (var walk = Files.walk(input)) {
            Iterator<Path> it = walk.iterator();
            while (it.hasNext()) {
                Path p = it.next(); require(!Files.isSymbolicLink(p), "input symlink rejected: " + p);
                if (Files.isDirectory(p, LinkOption.NOFOLLOW_LINKS)) continue;
                require(Files.isRegularFile(p, LinkOption.NOFOLLOW_LINKS), "nonregular input " + p);
                String entry = input.relativize(p).toString().replace(File.separatorChar, '/'); require(safeEntry(entry), "unsafe/non-class input entry " + entry);
                long size = Files.size(p); require(size <= MAX_CLASS, "oversized input class"); total += size;
                require(total <= MAX_INPUT && files.size() < MAX_CLASSES, "input size/count bound exceeded"); files.put(entry, p);
            }
        }
        require(!files.isEmpty(), "input has no classes"); return files;
    }
    private record Header(int access, String name, String parent, List<String> interfaces) {
        boolean isInterface() { return (access & Opcodes.ACC_INTERFACE) != 0; }
        String canonical() { return access + "|" + name + "|" + parent + "|" + String.join(",", interfaces); }
    }
    private static Header readHeader(byte[] bytes, String expected) {
        require(bytes.length >= 10 && bytes[0] == (byte)0xca && bytes[1] == (byte)0xfe && bytes[2] == (byte)0xba && bytes[3] == (byte)0xbe, "malformed class header: " + expected);
        Header[] result = new Header[1];
        try { new ClassReader(bytes).accept(new ClassVisitor(API) {
            @Override public void visit(int v, int access, String name, String sig, String parent, String[] interfaces) { result[0] = new Header(access, name, parent, List.copyOf(Arrays.asList(interfaces))); }
        }, HEADERS_ONLY); } catch (RuntimeException e) { throw new Problem("malformed/unsupported hierarchy metadata for " + expected + ": " + e.getClass().getSimpleName()); }
        Header h = result[0]; require(h != null && h.name.equals(expected) && safeName(h.name), "hierarchy name/path mismatch for " + expected);
        require(h.parent == null || safeName(h.parent), "unsafe superclass in " + expected);
        require(h.interfaces.stream().allMatch(RecomputeStackMaps::safeName) && new HashSet<>(h.interfaces).size() == h.interfaces.size(), "invalid/duplicate interfaces in " + expected);
        require(!h.name.equals(h.parent) && !h.interfaces.contains(h.name), "self-cycle in " + expected);
        require(!h.isInterface() || (h.access & Opcodes.ACC_FINAL) == 0, "final interface " + expected);
        if (h.name.equals(OBJECT)) require(h.parent == null && h.interfaces.isEmpty() && !h.isInterface(), "invalid Object root");
        else require(h.parent != null, "non-Object type has no superclass: " + expected);
        if (h.isInterface()) require(OBJECT.equals(h.parent), "interface superclass is not Object: " + expected); return h;
    }
    private static final class Archive implements AutoCloseable {
        final Path path; final ZipFile zip; final Map<String, ZipEntry> entries = new HashMap<>();
        Archive(Path path) throws Exception {
            this.path = path; zip = new ZipFile(path.toFile());
            try { var it = zip.entries(); while (it.hasMoreElements()) {
                ZipEntry e = it.nextElement(); if (e.isDirectory() || !e.getName().endsWith(".class")) continue;
                require(safeEntry(e.getName()), "unsafe hierarchy JAR entry " + e.getName()); require(entries.size() < MAX_CLASSES, "hierarchy JAR class-count bound");
                require(entries.put(e.getName(), e) == null, "duplicate hierarchy entry " + e.getName());
            } } catch (Exception e) { zip.close(); throw e; }
        }
        byte[] read(String name) throws Exception {
            ZipEntry e = entries.get(name + ".class"); if (e == null) return null; require(e.getSize() <= MAX_CLASS, "oversized hierarchy entry " + name);
            try (InputStream in = zip.getInputStream(e)) { return bounded(in); }
        }
        public void close() throws IOException { zip.close(); }
    }
    /** Headers only. Lookup precedence: input, original JAR, dependency JARs, platform resources. */
    private static final class Hierarchy implements AutoCloseable {
        final SortedMap<String, Path> input; final List<Archive> archives = new ArrayList<>();
        final Map<String, Header> cache = new HashMap<>(); final Set<String> checked = new HashSet<>();
        final List<Map<String, Object>> reads = new ArrayList<>(); int commonQueries;
        Hierarchy(SortedMap<String, Path> input, Path original, List<Path> deps) throws Exception {
            this.input = input;
            try { archives.add(new Archive(original)); for (Path p : deps) archives.add(new Archive(p)); }
            catch (Exception e) { close(); throw e; }
        }
        Header header(String name) {
            require(safeName(name), "invalid internal name " + name);
            Header old = cache.get(name); if (old != null) return old;
            require(cache.size() < MAX_CLASSES, "metadata cache bound exceeded");
            try {
                byte[] bytes = null; String source = null; Path raw = input.get(name + ".class");
                if (raw != null) { try (InputStream in = Files.newInputStream(raw)) { bytes = bounded(in); } source = "input:" + raw; }
                if (bytes == null) for (Archive a : archives) { bytes = a.read(name); if (bytes != null) { source = "header-only-jar:" + a.path; break; } }
                if (bytes == null) {
                    try (InputStream in = ClassLoader.getPlatformClassLoader().getResourceAsStream(name + ".class")) {
                        if (in != null) { bytes = bounded(in); source = "platform-resource:" + name + ".class"; }
                    }
                }
                require(bytes != null, "required hierarchy metadata missing: " + name);
                Header h = readHeader(bytes, name); cache.put(name, h);
                Map<String, Object> row = new LinkedHashMap<>(); row.put("name", name); row.put("source", source);
                row.put("access", h.access); row.put("super", h.parent); row.put("interfaces", h.interfaces);
                row.put("header_sha256", sha(h.canonical().getBytes(StandardCharsets.UTF_8))); row.put("reader_flags", HEADERS_ONLY);
                reads.add(row); return h;
            } catch (Problem p) { throw p; } catch (Exception e) { throw new Problem("metadata read failed for " + name + ": " + e.getClass().getSimpleName()); }
        }
        void validate(String name) { validate(name, new HashSet<>(), 0); }
        private void validate(String name, Set<String> visiting, int depth) {
            if (checked.contains(name)) return;
            require(depth < MAX_DEPTH && visiting.add(name), "cyclic/too-deep hierarchy at " + name); Header h = header(name);
            if (h.parent != null) {
                Header p = header(h.parent); require(!p.isInterface(), "interface used as superclass: " + name);
                require((p.access & Opcodes.ACC_FINAL) == 0, "final superclass: " + name); validate(h.parent, visiting, depth + 1);
            }
            for (String i : h.interfaces) { require(header(i).isInterface(), "class used as interface: " + i); validate(i, visiting, depth + 1); }
            visiting.remove(name); checked.add(name);
        }
        void type(String t) {
            require(t != null && !t.isEmpty(), "empty hierarchy type");
            if (array(t)) {
                int dims = 0; while (dims < t.length() && t.charAt(dims) == '[') dims++;
                require(dims <= 255 && dims < t.length(), "invalid array dimensions"); String leaf = t.substring(dims);
                if (primitive(leaf)) return;
                require(leaf.startsWith("L") && leaf.endsWith(";") && leaf.length() > 2, "invalid array type " + t);
                validate(leaf.substring(1, leaf.length() - 1));
            } else validate(t);
        }
        boolean assignable(String target, String source) { type(target); type(source); return assign(target, source, 0); }
        private boolean assign(String target, String source, int depth) {
            require(depth < MAX_DEPTH, "assignability depth bound");
            if (target.equals(source)) return true;
            if (array(source)) {
                if (array(target)) {
                    String tc = target.substring(1), sc = source.substring(1);
                    if (primitive(tc) || primitive(sc)) return tc.equals(sc);
                    return assign(component(target), component(source), depth + 1);
                }
                if (target.equals(OBJECT)) { validate(OBJECT); return true; }
                validate(CLONEABLE); validate(SERIALIZABLE);
                require(header(CLONEABLE).isInterface() && header(SERIALIZABLE).isInterface(), "invalid platform array marker interfaces");
                return assign(target, CLONEABLE, depth + 1) || assign(target, SERIALIZABLE, depth + 1);
            }
            if (array(target)) return false;
            Deque<String> pending = new ArrayDeque<>(); Set<String> seen = new HashSet<>(); pending.add(source);
            while (!pending.isEmpty()) {
                String n = pending.removeFirst(); if (!seen.add(n)) continue; if (n.equals(target)) return true;
                Header h = header(n); if (h.parent != null) pending.add(h.parent); pending.addAll(h.interfaces);
            }
            return false;
        }
        String common(String a, String b) {
            commonQueries++; type(a); type(b);
            if (assign(a, b, 0)) return a;
            if (assign(b, a, 0)) return b;
            if (array(a) && array(b) && !primitive(a.substring(1)) && !primitive(b.substring(1))) return "[" + descriptor(common(component(a), component(b)));
            // All required metadata is resolved first: these Object joins are not missing-type fallbacks.
            if (array(a) || array(b) || header(a).isInterface() || header(b).isInterface()) { validate(OBJECT); return OBJECT; }
            for (String p = header(a).parent; p != null; p = header(p).parent) if (assign(p, b, 0)) return p;
            throw new Problem("no resolved common superclass for " + a + " and " + b);
        }
        public void close() throws IOException { for (Archive a : archives) a.close(); }
    }
    private static ClassVisitor guarded(ClassWriter writer) {
        return new ClassVisitor(API, writer) {
            @Override public void visitAttribute(Attribute a) { throw new Problem("unknown class attribute " + a.type); }
            @Override public FieldVisitor visitField(int access, String name, String desc, String sig, Object value) {
                FieldVisitor f = super.visitField(access, name, desc, sig, value);
                return f == null ? null : new FieldVisitor(API, f) { @Override public void visitAttribute(Attribute a) { throw new Problem("unknown field attribute " + a.type); } };
            }
            @Override public RecordComponentVisitor visitRecordComponent(String name, String desc, String sig) {
                RecordComponentVisitor r = super.visitRecordComponent(name, desc, sig);
                return r == null ? null : new RecordComponentVisitor(API, r) { @Override public void visitAttribute(Attribute a) { throw new Problem("unknown record attribute " + a.type); } };
            }
            @Override public MethodVisitor visitMethod(int access, String name, String desc, String sig, String[] exceptions) {
                MethodVisitor m = super.visitMethod(access, name, desc, sig, exceptions);
                // Deliberate wrapper prevents ClassReader's raw MethodWriter copy optimization.
                return m == null ? null : new MethodVisitor(API, m) { @Override public void visitAttribute(Attribute a) { throw new Problem("unknown method/Code attribute " + a.type); } };
            }
        };
    }
    private static byte[] noFrames(byte[] bytes) {
        ClassWriter normalized = new ClassWriter(0);
        new ClassReader(bytes).accept(guarded(normalized), ClassReader.SKIP_FRAMES); return normalized.toByteArray();
    }
    private record Transformed(byte[] bytes, String frameErasedHash) { }
    private static Transformed transform(byte[] raw, Hierarchy hierarchy) throws Exception {
        ClassReader reader = new ClassReader(raw);
        // Copy only the candidate constant pool, never any bytes from a hierarchy JAR.
        ClassWriter writer = new ClassWriter(reader, ClassWriter.COMPUTE_FRAMES) {
            @Override protected String getCommonSuperClass(String a, String b) { return hierarchy.common(a, b); }
        };
        reader.accept(guarded(writer), ClassReader.SKIP_FRAMES);
        byte[] result = writer.toByteArray(), before = noFrames(raw), after = noFrames(result);
        require(Arrays.equals(before, after), "non-frame structure changed (including unreachable-code/maxima rewrites); result rejected");
        return new Transformed(result, sha(before));
    }
    private static SortedMap<String, String> hashes(SortedMap<String, Path> paths) throws Exception {
        SortedMap<String, String> r = new TreeMap<>(); for (var e : paths.entrySet()) r.put(e.getKey(), sha(e.getValue())); return r;
    }
    private static void recompute(Options o) throws Exception {
        Map<String, Object> report = baseReport(); List<Map<String, Object>> results = new ArrayList<>(); report.put("results", results);
        Path stage = null; Exception failure = null;
        try {
            SortedMap<String, Path> files = classFiles(o.input);
            SortedMap<String, String> rawHashes = hashes(files); report.put("raw_input_sha256_before", rawHashes);
            List<Path> jars = new ArrayList<>(); jars.add(o.original); jars.addAll(o.classpath);
            Map<String, String> jarHashes = new LinkedHashMap<>(); for (Path p : jars) jarHashes.put(p.toString(), sha(p));
            report.put("metadata_jar_sha256_before", jarHashes); report.put("input", o.input.toString()); report.put("output", o.output.toString());
            Files.createDirectories(o.output.getParent()); stage = Files.createTempDirectory(o.output.getParent(), "recompute-staging-");
            try (Hierarchy h = new Hierarchy(files, o.original, o.classpath)) {
                report.put("metadata_headers_read", h.reads);
                for (String entry : files.keySet()) h.validate(entry.substring(0, entry.length() - 6));
                for (var e : files.entrySet()) {
                    Map<String, Object> row = new LinkedHashMap<>(); results.add(row); row.put("entry", e.getKey());
                    byte[] raw; try (InputStream in = Files.newInputStream(e.getValue())) { raw = bounded(in); }
                    require(sha(raw).equals(rawHashes.get(e.getKey())), "raw input changed before transformation"); row.put("raw_sha256", sha(raw));
                    Transformed t = transform(raw, h); row.put("recomputed_sha256", sha(t.bytes));
                    row.put("frame_erased_reserialization_sha256", t.frameErasedHash); row.put("frame_erased_reserialization_equal", true);
                    row.put("class_bytes_changed", !Arrays.equals(raw, t.bytes));
                    Path dest = stage.resolve(e.getKey()); Files.createDirectories(dest.getParent()); Files.write(dest, t.bytes, StandardOpenOption.CREATE_NEW);
                }
                report.put("common_superclass_queries", h.commonQueries);
            }
            SortedMap<String, String> rawAfter = hashes(classFiles(o.input)); report.put("raw_input_sha256_after", rawAfter);
            require(rawHashes.equals(rawAfter), "raw input files changed during recomputation");
            Map<String, String> jarAfter = new LinkedHashMap<>(); for (Path p : jars) jarAfter.put(p.toString(), sha(p));
            report.put("metadata_jar_sha256_after", jarAfter); require(jarHashes.equals(jarAfter), "hierarchy JAR changed during recomputation");
            require(!Files.exists(o.output, LinkOption.NOFOLLOW_LINKS), "output appeared during recomputation");
            Files.move(stage, o.output); stage = null;
            report.put("status", "RECOMPUTED_PENDING_EXTERNAL_STRICT_GATE"); report.put("emitted_classes", results.size()); report.put("raw_inputs_unchanged", true);
        } catch (Exception e) {
            failure = e; report.put("status", "REJECTED"); report.put("error", e.getClass().getSimpleName() + ": " + e.getMessage());
            if (stage != null) report.put("rejected_private_staging_directory", stage.toString());
        }
        writeNewJson(o.report, report);
        System.out.println("RecomputeStackMaps: " + report.get("status") + "; classes=" + results.size() + "; report=" + o.report);
        if (failure != null) throw failure;
    }
    private static Map<String, Object> baseReport() {
        Map<String, Object> r = new LinkedHashMap<>(); r.put("schema", "independent-stackmap-recomputation-v1");
        r.put("java_version", System.getProperty("java.version")); r.put("java_home", System.getProperty("java.home")); r.put("asm_api", "JDK21 internal ASM9");
        r.put("class_writer_flags", ClassWriter.COMPUTE_FRAMES); r.put("candidate_reader_flags", ClassReader.SKIP_FRAMES); r.put("hierarchy_reader_flags", HEADERS_ONLY);
        r.put("method_visitor_wrapper_forces_replay", true); r.put("original_bytes_used_only_for_hierarchy_headers_and_integrity_hash", true);
        r.put("target_classes_loaded_or_executed", false); r.put("original_frames_consulted", false); r.put("expected_frames_used_to_select_output", false);
        r.put("external_unchanged_strict_oracle_required", true); r.put("plain_javac_match_claimed", false); r.put("source_identity_proven", false);
        r.put("runtime_equivalence_proven", false); r.put("full_jvm_verification_performed", false); r.put("multi_release_overlay", false); return r;
    }
    private static void writeNewJson(Path file, Object value) throws IOException {
        Files.createDirectories(file.getParent()); Files.writeString(file, json(value) + "\n", StandardCharsets.UTF_8, StandardOpenOption.CREATE_NEW);
    }
    private static String json(Object x) {
        if (x == null) return "null";
        if (x instanceof String s) {
            StringBuilder b = new StringBuilder("\""); for (char c : s.toCharArray()) {
                if (c == '"' || c == '\\') b.append('\\').append(c);
                else if (c < 32 || c >= 127) b.append(String.format(Locale.ROOT, "\\u%04x", (int)c)); else b.append(c);
            } return b.append('"').toString();
        }
        if (x instanceof Number || x instanceof Boolean) return x.toString();
        if (x instanceof Map<?, ?> m) { List<String> a = new ArrayList<>(); for (var e : m.entrySet()) a.add(json(e.getKey().toString()) + ":" + json(e.getValue())); return "{" + String.join(",", a) + "}"; }
        if (x instanceof Collection<?> c) { List<String> a = new ArrayList<>(); for (Object v : c) a.add(json(v)); return "[" + String.join(",", a) + "]"; }
        throw new Problem("unsupported JSON value");
    }
    // Independently generated code fixtures: no target frames or instructions enter these tests.
    private static byte[] fixtureType(String name, String parent, String[] interfaces, boolean itf, boolean alt) {
        ClassWriter w = new ClassWriter(0);
        w.visit(Opcodes.V17, Opcodes.ACC_PUBLIC | (itf ? Opcodes.ACC_INTERFACE | Opcodes.ACC_ABSTRACT : Opcodes.ACC_SUPER), name, null, parent, interfaces);
        if (!itf) {
            MethodVisitor m = w.visitMethod(Opcodes.ACC_PUBLIC, "<init>", "()V", null, null); m.visitCode();
            m.visitVarInsn(Opcodes.ALOAD, 0); m.visitMethodInsn(Opcodes.INVOKESPECIAL, parent, "<init>", "()V", false);
            if (alt) { m.visitInsn(Opcodes.ICONST_1); m.visitInsn(Opcodes.POP); }
            m.visitInsn(Opcodes.ICONST_0); Label end = new Label(); m.visitJumpInsn(Opcodes.IFEQ, end); m.visitInsn(Opcodes.RETURN); m.visitLabel(end);
            // Both frames are valid: the initialized receiver is dead at this return.
            if (alt) m.visitFrame(Opcodes.F_FULL, 1, new Object[]{name}, 0, new Object[]{});
            else m.visitFrame(Opcodes.F_FULL, 0, new Object[]{}, 0, new Object[]{});
            m.visitInsn(Opcodes.RETURN); m.visitMaxs(1, 1); m.visitEnd();
        }
        w.visitEnd(); return w.toByteArray();
    }
    private static byte[] codeFixture(boolean unreachable) {
        ClassWriter w = new ClassWriter(0); w.visit(Opcodes.V17, Opcodes.ACC_PUBLIC | Opcodes.ACC_SUPER, "fixture/Code", null, OBJECT, null);
        if (unreachable) {
            MethodVisitor m = w.visitMethod(Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC, "unreachable", "()V", null, null); m.visitCode();
            Label dead = new Label(), end = new Label(); m.visitJumpInsn(Opcodes.GOTO, end); m.visitLabel(dead);
            m.visitFrame(Opcodes.F_SAME, 0, null, 0, null); m.visitInsn(Opcodes.NOP); m.visitInsn(Opcodes.NOP); m.visitLabel(end);
            m.visitFrame(Opcodes.F_SAME, 0, null, 0, null); m.visitInsn(Opcodes.RETURN); m.visitMaxs(0, 0); m.visitEnd();
        } else {
            for (boolean dead : new boolean[]{false, true}) {
                MethodVisitor m = w.visitMethod(Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC, dead ? "dead" : "compressed", "(ZLjava/lang/Object;)Ljava/lang/Object;", null, null); m.visitCode();
                Label l = new Label(); m.visitVarInsn(Opcodes.ILOAD, 0); m.visitJumpInsn(Opcodes.IFEQ, l); m.visitVarInsn(Opcodes.ALOAD, 1); m.visitInsn(Opcodes.ARETURN); m.visitLabel(l);
                // 'compressed' changes encoding only; 'dead' also changes effective locals after recomputation.
                m.visitFrame(Opcodes.F_FULL, dead ? 0 : 2, dead ? new Object[]{} : new Object[]{Opcodes.INTEGER, OBJECT}, 0, new Object[]{});
                m.visitInsn(Opcodes.ACONST_NULL); m.visitInsn(Opcodes.ARETURN); m.visitMaxs(1, 2); m.visitEnd();
            }
            MethodVisitor m = w.visitMethod(Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC, "merge", "(Z)Ljava/lang/Object;", null, null); m.visitCode();
            Label other = new Label(), join = new Label(); m.visitVarInsn(Opcodes.ILOAD, 0); m.visitJumpInsn(Opcodes.IFEQ, other);
            m.visitTypeInsn(Opcodes.NEW, "fixture/A"); m.visitInsn(Opcodes.DUP); m.visitMethodInsn(Opcodes.INVOKESPECIAL, "fixture/A", "<init>", "()V", false); m.visitJumpInsn(Opcodes.GOTO, join);
            m.visitLabel(other); m.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
            m.visitTypeInsn(Opcodes.NEW, "fixture/B"); m.visitInsn(Opcodes.DUP); m.visitMethodInsn(Opcodes.INVOKESPECIAL, "fixture/B", "<init>", "()V", false);
            m.visitLabel(join); m.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[]{"fixture/Base"}); m.visitInsn(Opcodes.ARETURN); m.visitMaxs(2, 1); m.visitEnd();
        }
        w.visitEnd(); return w.toByteArray();
    }
    private static void jar(Path p, Map<String, byte[]> contents) throws Exception {
        try (ZipOutputStream out = new ZipOutputStream(Files.newOutputStream(p, StandardOpenOption.CREATE_NEW))) {
            for (var e : new TreeMap<>(contents).entrySet()) { out.putNextEntry(new ZipEntry(e.getKey())); out.write(e.getValue()); out.closeEntry(); }
        }
    }
    private interface Test { void run() throws Exception; }
    private static void expectFailure(String name, List<Map<String, Object>> tests, Test test) throws Exception {
        try { test.run(); } catch (Problem e) { tests.add(Map.of("test", name, "passed", true, "expected_failure", e.getMessage())); return; }
        throw new Problem("self-test accepted invalid case " + name);
    }
    private static void equal(String name, Object expected, Object actual, List<Map<String, Object>> tests) {
        require(Objects.equals(expected, actual), "self-test " + name + ": expected " + expected + " but got " + actual);
        tests.add(Map.of("test", name, "passed", true, "result", String.valueOf(actual)));
    }
    private static void selfTest(Options o) throws Exception {
        Files.createDirectories(o.output); List<Map<String, Object>> tests = new ArrayList<>();
        Map<String, byte[]> typesA = new TreeMap<>(), typesB = new TreeMap<>();
        for (boolean alt : new boolean[]{false, true}) {
            Map<String, byte[]> types = alt ? typesB : typesA;
            types.put("fixture/I.class", fixtureType("fixture/I", OBJECT, new String[]{}, true, alt));
            types.put("fixture/J.class", fixtureType("fixture/J", OBJECT, new String[]{"fixture/I"}, true, alt));
            types.put("fixture/Base.class", fixtureType("fixture/Base", OBJECT, new String[]{}, false, alt));
            types.put("fixture/A.class", fixtureType("fixture/A", "fixture/Base", new String[]{"fixture/I"}, false, alt));
            types.put("fixture/B.class", fixtureType("fixture/B", "fixture/Base", new String[]{"fixture/J"}, false, alt));
            types.put("I.class", fixtureType("I", OBJECT, new String[]{}, false, alt));
        }
        Path a = o.output.resolve("hierarchy-a.jar"), b = o.output.resolve("hierarchy-b-different-code-and-frames.jar"); jar(a, typesA); jar(b, typesB);
        Path rawDir = o.output.resolve("raw/fixture"); Files.createDirectories(rawDir); byte[] raw = codeFixture(false);
        Files.write(rawDir.resolve("Code.class"), raw, StandardOpenOption.CREATE_NEW); SortedMap<String, Path> inputs = classFiles(o.output.resolve("raw")); byte[] outputA;
        try (Hierarchy h = new Hierarchy(inputs, a, List.of())) {
            equal("class superclass join", "fixture/Base", h.common("fixture/A", "fixture/B"), tests);
            equal("implemented interface", "fixture/I", h.common("fixture/I", "fixture/A"), tests);
            equal("inherited interface", true, h.assignable("fixture/I", "fixture/B"), tests);
            equal("interface subtype", "fixture/I", h.common("fixture/I", "fixture/J"), tests);
            equal("reverse interface rejection", false, h.assignable("fixture/J", "fixture/I"), tests);
            equal("reference array covariance", "[Lfixture/Base;", h.common("[Lfixture/A;", "[Lfixture/B;"), tests);
            equal("primitive array disagreement", OBJECT, h.common("[I", "[J"), tests);
            equal("nested primitive array join", "[Ljava/lang/Object;", h.common("[[I", "[[J"), tests);
            equal("nested array Cloneable covariance", true, h.assignable("[Ljava/lang/Cloneable;", "[[I"), tests);
            equal("array Cloneable", CLONEABLE, h.common("[I", CLONEABLE), tests);
            equal("array Serializable", SERIALIZABLE, h.common("[I", SERIALIZABLE), tests);
            equal("primitive/reference arrays unrelated", false, h.assignable("[Ljava/lang/Object;", "[I"), tests);
            equal("single letter class not primitive", OBJECT, h.common("I", "fixture/A"), tests);
            equal("single letter reference array", "[Ljava/lang/Object;", h.common("[LI;", "[Lfixture/A;"), tests);
            expectFailure("missing required metadata", tests, () -> h.common("fixture/Missing", "fixture/A"));
            expectFailure("missing equal type not guessed", tests, () -> h.common("fixture/Missing", "fixture/Missing"));
            expectFailure("missing array component not guessed", tests, () -> h.common("[Lfixture/Missing;", "[Ljava/lang/Object;"));
            expectFailure("void array descriptor", tests, () -> h.common("[V", "[I"));
            expectFailure("too many array dimensions", tests, () -> h.common("[".repeat(256) + "I", "[I"));
            expectFailure("unsafe type name", tests, () -> h.common("../escape", OBJECT));
            outputA = transform(raw, h).bytes;
            equal("frame recomputation changes fixture bytes", false, Arrays.equals(raw, outputA), tests);
            equal("fixture frame-erased structure preserved", true, Arrays.equals(noFrames(raw), noFrames(outputA)), tests);
            expectFailure("unreachable rewrite rejected", tests, () -> transform(codeFixture(true), h));
        }
        try (Hierarchy h = new Hierarchy(inputs, b, List.of())) { equal("original code/frames cannot select output", true, Arrays.equals(outputA, transform(raw, h).bytes), tests); }
        Path emptyJar = o.output.resolve("empty-hierarchy.jar"); jar(emptyJar, Map.of());
        try (Hierarchy h = new Hierarchy(inputs, emptyJar, List.of(a))) { equal("explicit dependency header lookup", "fixture/Base", h.common("fixture/A", "fixture/B"), tests); }
        Path computed = o.output.resolve("recomputed/fixture"); Files.createDirectories(computed); Files.write(computed.resolve("Code.class"), outputA, StandardOpenOption.CREATE_NEW);
        jar(o.output.resolve("raw-compiled-fixture.jar"), Map.of("fixture/Code.class", raw));
        Path unreachable = o.output.resolve("unreachable-raw/fixture"); Files.createDirectories(unreachable); Files.write(unreachable.resolve("Code.class"), codeFixture(true), StandardOpenOption.CREATE_NEW);
        expectFailure("bad class magic", tests, () -> readHeader(new byte[32], "fixture/A"));
        expectFailure("truncated metadata", tests, () -> readHeader(Arrays.copyOf(typesA.get("fixture/A.class"), 20), "fixture/A"));
        expectFailure("class entry/header mismatch", tests, () -> readHeader(typesA.get("fixture/A.class"), "fixture/B"));
        Path cycle = o.output.resolve("cyclic-metadata.jar"); jar(cycle, Map.of("fixture/X.class", fixtureType("fixture/X", "fixture/Y", new String[]{}, false, false), "fixture/Y.class", fixtureType("fixture/Y", "fixture/X", new String[]{}, false, false)));
        try (Hierarchy h = new Hierarchy(new TreeMap<>(), cycle, List.of())) { expectFailure("cyclic superclass metadata", tests, () -> h.common("fixture/X", OBJECT)); }
        Path wrongSuper = o.output.resolve("interface-as-super.jar"); Map<String, byte[]> wrong = new TreeMap<>(typesA);
        wrong.put("fixture/Bad.class", fixtureType("fixture/Bad", "fixture/I", new String[]{}, false, false)); jar(wrongSuper, wrong);
        try (Hierarchy h = new Hierarchy(new TreeMap<>(), wrongSuper, List.of())) { expectFailure("interface as superclass", tests, () -> h.common("fixture/Bad", OBJECT)); }
        Path badJar = o.output.resolve("unsafe-entry.jar"); jar(badJar, Map.of("../escape.class", typesA.get("fixture/A.class")));
        expectFailure("JAR traversal entry", tests, () -> { try (Archive ignored = new Archive(badJar)) { } });
        expectFailure("existing output path", tests, () -> newPath(o.output));
        expectFailure("input output overlap", tests, () -> checkDestinations(o.output, a, List.of(), o.output.resolve("nested"), o.output.resolveSibling("new-report.json")));
        expectFailure("report input overlap", tests, () -> checkDestinations(o.output, a, List.of(), o.output.resolveSibling("new-output"), o.output.resolve("report.json")));
        expectFailure("report output overlap", tests, () -> checkDestinations(null, null, List.of(), o.output.resolve("out"), o.output.resolve("out/report.json")));
        expectFailure("dependency output overlap", tests, () -> checkDestinations(null, a, List.of(), o.output, o.output.resolveSibling("new-report.json")));
        expectFailure("duplicate CLI option", tests, () -> options(new String[]{"--input", "a", "--input", "b"}));
        expectFailure("unknown CLI option", tests, () -> options(new String[]{"--unknown", "a"}));
        Map<String, Object> report = baseReport(); report.put("status", "SELF_TEST_PASSED"); report.put("passed", tests.size()); report.put("tests", tests);
        report.put("fixture_directory", o.output.toString()); report.put("fixture_raw_sha256", sha(raw)); report.put("fixture_recomputed_sha256", sha(outputA));
        report.put("hierarchy_a_sha256", sha(a)); report.put("hierarchy_b_sha256", sha(b)); report.put("fixture_classes_loaded_or_executed", false);
        writeNewJson(o.report, report); System.out.println("RecomputeStackMaps self-test: " + tests.size() + " passed; " + o.report);
    }
}
