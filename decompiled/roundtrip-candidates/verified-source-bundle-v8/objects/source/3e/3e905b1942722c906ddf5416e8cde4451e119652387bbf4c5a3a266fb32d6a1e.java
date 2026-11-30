// JDK 17+ source launcher. Offline, dependency-free; never loads or executes a target class.
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.*;
import java.util.*;
import java.util.zip.*;
import javax.tools.ToolProvider;

/** Reproduce original Deprecated marker presence without changing annotations, constants or bytecode. */
public final class RestoreCompilerMetadata {
    private static final int MAX_CLASS = 64 * 1024 * 1024;
    private static final long MAX_BATCH = 512L * 1024 * 1024;
    private static final String POLICY = "remove-only-added-zero-length-Deprecated-v1";

    public static void main(String[] args) {
        try { run(args); }
        catch (Exception e) {
            System.err.println("RestoreCompilerMetadata: " + (e instanceof Problem ? e.getMessage() : e.getClass().getSimpleName()));
            System.exit(2);
        }
    }
    private static void run(String[] args) throws Exception {
        if (Arrays.equals(args, new String[]{"--self-test"})) { selfTest(); return; }
        if (args.length == 0 || Arrays.equals(args, new String[]{"--help"})) {
            System.out.println("""
                    Usage (JDK 17+):
                      java tools/deobfuscation/RestoreCompilerMetadata.java --original <jar-or-directory> --recompiled <classes-directory> --output <new-or-empty-classes-directory> --report <json>
                      java tools/deobfuscation/RestoreCompilerMetadata.java --self-test
                    Copies only selected .class files. Removes only zero-length Deprecated attributes at exact original-matched sites lacking that marker.
                    Annotations, CP and Code bytes are preserved. Output equivalence is UNVERIFIED: run RecoveredClassVerifier separately.
                    Output must be distinct from both inputs. Report must be outside inputs and output. No target class loading or execution.
                    Exit 0: transformation complete (NOT equivalence), or self-tests passed. Exit 2: malformed/ambiguous input, invalid paths or fatal failure.
                    """);
            return;
        }
        Map<String, Path> options = new HashMap<>();
        for (int i = 0; i < args.length; i += 2) {
            check(i + 1 < args.length, "option requires a value");
            check(Set.of("--original", "--recompiled", "--output", "--report").contains(args[i]), "unknown option");
            check(options.put(args[i], Path.of(args[i + 1])) == null, "duplicate option");
        }
        check(options.size() == 4, "--original, --recompiled, --output and --report are required");
        Result result = restore(options.get("--original"), options.get("--recompiled"), options.get("--output"), options.get("--report"));
        System.out.println(result.summary());
    }
    private static final class Problem extends RuntimeException {
        private static final long serialVersionUID = 1L;
        Problem(String text) { super(text); }
    }
    private static void check(boolean ok, String text) { if (!ok) throw new Problem(text); }
    private static String sha(byte[] bytes) throws NoSuchAlgorithmException {
        return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes));
    }
    private static String sha(Path path) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        try (InputStream in = Files.newInputStream(path)) {
            byte[] bytes = new byte[65536]; int n;
            while ((n = in.read(bytes)) >= 0) digest.update(bytes, 0, n);
        }
        return HexFormat.of().formatHex(digest.digest());
    }
    private static byte[] read(InputStream in) throws IOException {
        byte[] bytes = in.readNBytes(MAX_CLASS + 1);
        check(bytes.length <= MAX_CLASS, "class exceeds 64 MiB limit"); return bytes;
    }
    // Resolve existing ancestors, including Windows junctions, before testing physical overlap.
    private static Path destination(Path requested) throws IOException {
        Path absolute = requested.toAbsolutePath().normalize(), ancestor = absolute;
        while (ancestor != null && !Files.exists(ancestor, LinkOption.NOFOLLOW_LINKS)) ancestor = ancestor.getParent();
        check(ancestor != null, "output has no existing ancestor");
        return ancestor.toRealPath().resolve(ancestor.relativize(absolute)).normalize();
    }
    private static boolean overlaps(Path a, Path b) { return a.startsWith(b) || b.startsWith(a); }
    private static boolean safe(String entry) {
        return !entry.isEmpty() && !entry.startsWith("/") && !entry.contains("\\") && !entry.contains(":") &&
                Arrays.stream(entry.split("/", -1)).noneMatch(p -> p.isEmpty() || p.equals(".") || p.equals(".."));
    }
    private static SortedMap<String, Path> classes(Path root) throws IOException {
        SortedMap<String, Path> result = new TreeMap<>();
        try (var walk = Files.walk(root)) {
            for (Path path : walk.toList()) {
                check(!Files.isSymbolicLink(path), "input tree contains a symbolic link");
                if (Files.isRegularFile(path) && path.getFileName().toString().endsWith(".class")) {
                    String entry = root.relativize(path).toString().replace('\\', '/');
                    check(safe(entry), "unsafe class path");
                    check(result.put(entry, path) == null, "duplicate class entry");
                }
            }
        }
        return result;
    }
    private static final class Originals implements AutoCloseable {
        final Path path;
        final SortedMap<String, Path> files = new TreeMap<>();
        final SortedMap<String, ZipEntry> entries = new TreeMap<>();
        final ZipFile zip;
        final String hash;
        Originals(Path path) throws Exception {
            this.path = path;
            if (Files.isDirectory(path)) { zip = null; hash = ""; files.putAll(classes(path)); }
            else {
                check(Files.isRegularFile(path), "original must be a JAR or directory");
                hash = sha(path); zip = new ZipFile(path.toFile());
                try {
                    Set<String> allNames = new HashSet<>();
                    Enumeration<? extends ZipEntry> all = zip.entries();
                    while (all.hasMoreElements()) {
                        ZipEntry e = all.nextElement(); String name = e.getName();
                        check(allNames.add(name), "duplicate original archive entry " + name);
                        if (e.isDirectory()) continue;
                        check(safe(name), "unsafe original archive entry");
                        if (name.endsWith(".class")) entries.put(name, e);
                    }
                } catch (Exception e) { zip.close(); throw e; }
            }
        }
        byte[] readClass(String name) throws Exception {
            check(zip == null ? files.containsKey(name) : entries.containsKey(name), "original class missing: " + name);
            if (zip == null) { try (InputStream in = Files.newInputStream(files.get(name))) { return read(in); } }
            ZipEntry entry = entries.get(name); check(entry.getSize() <= MAX_CLASS, "original class exceeds limit");
            try (InputStream in = zip.getInputStream(entry)) { return read(in); }
        }
        @Override public void close() throws IOException { if (zip != null) zip.close(); }
    }

    private record Site(String kind, String owner, String name, String descriptor) {
        Map<String, Object> json() { return Map.of("kind", kind, "owner", owner, "name", name, "descriptor", descriptor); }
    }
    private record Attribute(String name, int start, int end) {}
    private record Table(Site site, int countOffset, int count, List<Attribute> attrs) {
        Attribute marker() { return attrs.stream().filter(a -> a.name.equals("Deprecated")).findFirst().orElse(null); }
    }
    private record Edit(int start, int length, byte[] replacement) {}
    private record Model(byte[] bytes, String owner, int poolEnd, Map<Site, Table> tables) {}
    private record Prepared(String entry, byte[] bytes, Map<String, Object> report) {}
    private record Transformation(byte[] bytes, List<Site> removed, List<Site> retained, int inputMarkers,
                                  String poolHash, List<Map<String, Object>> codeHashes) {}
    private static final class Result {
        final List<Map<String, Object>> entries = new ArrayList<>();
        String originalHash;
        int changed, removed;
        String summary() {
            return "selected=" + entries.size() + " changed=" + changed + " unchanged=" + (entries.size() - changed) +
                    " removed_deprecated_markers=" + removed + " output_equivalence=UNVERIFIED";
        }
        Map<String, Object> json(Path input, Path output) {
            Map<String, Object> report = new LinkedHashMap<>();
            report.put("schema_version", 1); report.put("tool", "RestoreCompilerMetadata"); report.put("policy", POLICY);
            report.put("complete", true); report.put("output_equivalence_verified", false);
            report.put("equivalence_status", "UNVERIFIED_REQUIRES_STRICT_COMPARATOR");
            report.put("target_classes_loaded_or_executed", false); report.put("original_jar_sha256", originalHash);
            report.put("input_directory", input.toString()); report.put("output_directory", output.toString());
            report.put("selected", entries.size()); report.put("changed", changed); report.put("unchanged", entries.size() - changed);
            report.put("removed_deprecated_markers", removed); report.put("results", entries);
            report.put("limits", List.of("No equivalence or source-identity conclusion; run the strict comparator separately.",
                    "Only exact original class/member sites are used; no annotation changes or other metadata cleanup.",
                    "Unknown attribute payloads remain opaque; structural parsing is not full JVM type-flow or linkage verification.",
                    "Only selected classfiles are copied; resources and original-only classes are not copied or verified."));
            return report;
        }
    }
    private static Result restore(Path originalPath, Path inputPath, Path outputPath, Path reportPath) throws Exception {
        Path original = originalPath.toRealPath(), input = inputPath.toRealPath();
        Path output = destination(outputPath), report = destination(reportPath);
        check(Files.isDirectory(input), "recompiled input must be a directory");
        check(!overlaps(input, output) && !overlaps(original, output), "input/output overlap");
        check(!overlaps(input, report) && !overlaps(original, report) && !overlaps(output, report), "report overlaps input/output");
        if (Files.exists(output)) {
            check(Files.isDirectory(output), "output is not a directory");
            try (var children = Files.list(output)) { check(children.findAny().isEmpty(), "output must be new or empty"); }
        }
        SortedMap<String, Path> selected = classes(input);
        check(!selected.isEmpty(), "no recompiled classfiles selected");
        Result result = new Result(); List<Prepared> prepared = new ArrayList<>(); long total = 0;
        // Complete preflight before publishing any output. A malformed or unmatched marked site aborts the batch.
        try (Originals source = new Originals(original)) {
            result.originalHash = source.hash;
            for (var entry : selected.entrySet()) {
                byte[] before;
                try (InputStream in = Files.newInputStream(entry.getValue())) { before = read(in); }
                byte[] reference = source.readClass(entry.getKey());
                total += (long)before.length + reference.length;
                check(total <= MAX_BATCH, "batch exceeds 512 MiB preflight limit");
                Model a = new Parser(reference).parse(), b = new Parser(before).parse();
                String logical = logicalEntry(entry.getKey());
                check(logical.equals(a.owner + ".class") && logical.equals(b.owner + ".class"), "entry path/class owner mismatch");
                Transformation transformed = transform(a, b);
                Map<String, Object> row = new LinkedHashMap<>();
                row.put("entry", entry.getKey()); row.put("owner", b.owner);
                row.put("status", transformed.removed.isEmpty() ? "UNCHANGED" : "METADATA_RESTORED");
                row.put("original_sha256", sha(reference)); row.put("recompiled_sha256", sha(before));
                row.put("output_sha256", sha(transformed.bytes));
                row.put("input_deprecated_markers", transformed.inputMarkers);
                row.put("output_deprecated_markers", transformed.inputMarkers - transformed.removed.size());
                row.put("removed", transformed.removed.stream().map(Site::json).toList());
                row.put("retained_original_markers", transformed.retained.stream().map(Site::json).toList());
                row.put("only_expected_bytes_changed", true); row.put("constant_pool_sha256", transformed.poolHash);
                row.put("preserved_code_attributes", transformed.codeHashes);
                prepared.add(new Prepared(entry.getKey(), transformed.bytes, row));
                result.entries.add(row); result.removed += transformed.removed.size();
                if (!transformed.removed.isEmpty()) result.changed++;
            }
            if (source.zip != null) check(source.hash.equals(sha(original)), "original JAR changed during preflight");
        }
        Files.createDirectories(output.getParent());
        Path stage = Files.createTempDirectory(output.getParent(), ".restore-metadata-");
        try {
            for (Prepared item : prepared) {
                Path file = stage.resolve(item.entry); Files.createDirectories(file.getParent()); Files.write(file, item.bytes);
            }
            if (Files.exists(output)) Files.delete(output); // empty-directory deletion only; never replace a populated output tree
            try { Files.move(stage, output, StandardCopyOption.ATOMIC_MOVE); }
            catch (AtomicMoveNotSupportedException e) { Files.move(stage, output); }
            writeJson(report, result.json(input, output));
        } finally {
            // Delete only files created in our private staging directory, never either input or the published output.
            if (Files.exists(stage)) try (var walk = Files.walk(stage)) {
                for (Path path : walk.sorted(Comparator.reverseOrder()).toList()) Files.delete(path);
            }
        }
        return result;
    }
    private static String logicalEntry(String entry) {
        if (!entry.startsWith("META-INF/versions/")) return entry;
        int slash = entry.indexOf('/', 18);
        check(slash > 18, "bad multi-release entry");
        try { check(Integer.parseInt(entry.substring(18, slash)) >= 9, "bad multi-release version"); }
        catch (NumberFormatException e) { throw new Problem("bad multi-release version"); }
        return entry.substring(slash + 1);
    }
    private static Transformation transform(Model original, Model rebuilt) throws Exception {
        check(original.owner.equals(rebuilt.owner), "class owner mismatch");
        List<Edit> edits = new ArrayList<>(); List<Site> removed = new ArrayList<>(), retained = new ArrayList<>();
        int markers = 0;
        for (Table table : rebuilt.tables.values()) {
            Attribute marker = table.marker(); if (marker == null) continue;
            markers++;
            Table reference = original.tables.get(table.site);
            check(reference != null, "unmatched Deprecated marker site: " + table.site);
            if (reference.marker() != null) { retained.add(table.site); continue; }
            // Parser checked the exact UTF8 attribute name and zero body length. No CP rewriting/cleanup.
            check(marker.end - marker.start == 6, "nonempty Deprecated marker");
            edits.add(new Edit(table.countOffset, 2, u2(table.count - 1)));
            edits.add(new Edit(marker.start, 6, new byte[0])); removed.add(table.site);
        }
        edits.sort(Comparator.comparingInt(Edit::start));
        byte[] after = apply(rebuilt.bytes, edits);
        verifyEdits(rebuilt.bytes, after, edits);
        check(after.length == rebuilt.bytes.length - 6 * removed.size(), "unexpected output length change");
        Model output = new Parser(after).parse();
        check(rebuilt.poolEnd == output.poolEnd && Arrays.equals(Arrays.copyOfRange(rebuilt.bytes, 8, rebuilt.poolEnd),
                Arrays.copyOfRange(after, 8, output.poolEnd)), "constant pool changed");
        check(output.tables.keySet().equals(rebuilt.tables.keySet()), "class/member sites changed");
        List<Map<String, Object>> codeHashes = new ArrayList<>();
        for (Table beforeTable : rebuilt.tables.values()) {
            Table afterTable = output.tables.get(beforeTable.site);
            List<Attribute> expected = beforeTable.attrs.stream().filter(a -> !a.name.equals("Deprecated") || !removed.contains(beforeTable.site)).toList();
            check(expected.size() == afterTable.attrs.size(), "unexpected attribute removal");
            for (int i = 0; i < expected.size(); i++) {
                Attribute left = expected.get(i), right = afterTable.attrs.get(i);
                check(left.name.equals(right.name) && Arrays.equals(Arrays.copyOfRange(rebuilt.bytes, left.start, left.end),
                        Arrays.copyOfRange(after, right.start, right.end)), "non-marker attribute bytes changed");
                if (left.name.equals("Code")) {
                    Map<String, Object> hash = new LinkedHashMap<>(beforeTable.site.json());
                    hash.put("sha256", sha(Arrays.copyOfRange(after, right.start, right.end))); codeHashes.add(hash);
                }
            }
        }
        return new Transformation(after, removed, retained, markers, sha(Arrays.copyOfRange(after, 8, output.poolEnd)), codeHashes);
    }
    private static byte[] u2(int value) { check(value >= 0 && value <= 65535, "bad u2 value"); return new byte[]{(byte)(value >>> 8), (byte)value}; }
    private static byte[] apply(byte[] before, List<Edit> edits) {
        ByteArrayOutputStream out = new ByteArrayOutputStream(before.length); int previous = 0;
        for (Edit edit : edits) {
            check(edit.start >= previous && edit.length <= before.length - edit.start, "overlapping/out-of-range edits");
            out.write(before, previous, edit.start - previous); out.writeBytes(edit.replacement); previous = edit.start + edit.length;
        }
        out.write(before, previous, before.length - previous); return out.toByteArray();
    }
    private static void verifyEdits(byte[] before, byte[] after, List<Edit> edits) {
        int source = 0, target = 0;
        for (Edit edit : edits) {
            int span = edit.start - source;
            check(target + span + edit.replacement.length <= after.length, "short transformed class");
            check(Arrays.mismatch(before, source, edit.start, after, target, target + span) == -1, "unplanned byte change");
            target += span;
            check(Arrays.mismatch(edit.replacement, 0, edit.replacement.length, after, target, target + edit.replacement.length) == -1, "incorrect planned edit");
            target += edit.replacement.length; source = edit.start + edit.length;
        }
        check(before.length - source == after.length - target && Arrays.mismatch(before, source, before.length, after, target, after.length) == -1,
                "unplanned trailing byte change");
    }

    private static final class Reader {
        final byte[] bytes; final int end; int p;
        Reader(byte[] bytes) { this(bytes, 0, bytes.length); }
        Reader(byte[] bytes, int p, int end) { this.bytes = bytes; this.p = p; this.end = end; }
        void need(int n) { check(n >= 0 && n <= end - p, "truncated class structure"); }
        int u1() { need(1); return bytes[p++] & 255; }
        int u2() { return u1() << 8 | u1(); }
        long u4() { return (long)u2() << 16 | u2(); }
        int s4() { return (int)u4(); }
        void skip(int n) { need(n); p += n; }
        Reader slice(long n) { check(n <= Integer.MAX_VALUE, "oversized structure"); need((int)n); Reader r = new Reader(bytes, p, p + (int)n); p += (int)n; return r; }
        void done() { check(p == end, "trailing class structure bytes"); }
        String utf() {
            int length = u2(); Reader r = slice(length); StringBuilder b = new StringBuilder(length);
            while (r.p < r.end) {
                int a = r.u1(), c;
                if (a >= 1 && a <= 127) c = a;
                else if (a >= 0xc0 && a <= 0xdf) {
                    int d = r.u1(); check((d & 0xc0) == 0x80, "bad modified UTF8"); c = (a & 31) << 6 | d & 63;
                    check(c >= 128 || a == 0xc0 && d == 0x80, "overlong modified UTF8");
                } else if (a >= 0xe0 && a <= 0xef) {
                    int d = r.u1(), e = r.u1(); check((d & 0xc0) == 0x80 && (e & 0xc0) == 0x80, "bad modified UTF8");
                    c = (a & 15) << 12 | (d & 63) << 6 | e & 63; check(c >= 2048, "overlong modified UTF8");
                } else throw new Problem("bad modified UTF8 lead byte");
                b.append((char)c);
            }
            return b.toString();
        }
    }
    private static final class Pool {
        final int[] tags; final Object[] data; final int major;
        Pool(Reader r, int major) {
            this.major = major; int count = r.u2(); check(count > 0, "empty constant pool");
            tags = new int[count]; data = new Object[count];
            for (int i = 1; i < count; i++) {
                int tag = tags[i] = r.u1();
                switch (tag) {
                    case 1 -> data[i] = r.utf();
                    case 3, 4 -> r.skip(4);
                    case 5, 6 -> { r.skip(8); check(i + 1 < count, "wide constant at final slot"); tags[++i] = -1; }
                    case 7, 8, 16, 19, 20 -> data[i] = new int[]{r.u2()};
                    case 9, 10, 11, 12, 17, 18 -> data[i] = new int[]{r.u2(), r.u2()};
                    case 15 -> data[i] = new int[]{r.u1(), r.u2()};
                    default -> throw new Problem("unsupported/malformed constant pool tag " + tag);
                }
                if (tag == 15 || tag == 16 || tag == 18) check(major >= 51, "constant tag/version mismatch");
                if (tag == 17) check(major >= 55, "dynamic constant/version mismatch");
                if (tag == 19 || tag == 20) check(major >= 53, "module constant/version mismatch");
            }
            validate();
        }
        int tag(int i) { check(i > 0 && i < tags.length && tags[i] > 0, "invalid constant pool index"); return tags[i]; }
        void expect(int i, int... allowed) { int t = tag(i); for (int a : allowed) if (t == a) return; throw new Problem("constant pool type mismatch"); }
        int[] refs(int i) { tag(i); return (int[])data[i]; }
        String utf(int i) { expect(i, 1); return (String)data[i]; }
        String cls(int i) { expect(i, 7); String name = utf(refs(i)[0]); className(name, true); return name; }
        String desc(int i) { expect(i, 9, 10, 11, 17, 18); expect(refs(i)[1], 12); return utf(refs(refs(i)[1])[1]); }
        void validate() {
            for (int i = 1; i < tags.length; i++) switch (tags[i]) {
                case -1, 1, 3, 4, 5, 6 -> { }
                case 7 -> cls(i);
                case 8, 19, 20 -> utf(refs(i)[0]);
                case 12 -> { utf(refs(i)[0]); utf(refs(i)[1]); }
                case 9, 10, 11 -> { cls(refs(i)[0]); expect(refs(i)[1], 12); memberName(utf(refs(refs(i)[1])[0]), tags[i] != 9); descriptor(desc(i), tags[i] != 9); }
                case 15 -> {
                    int kind = refs(i)[0], ref = refs(i)[1]; check(kind >= 1 && kind <= 9, "bad MethodHandle kind");
                    if (kind <= 4) expect(ref, 9); else if (kind == 9) expect(ref, 11);
                    else if ((kind == 6 || kind == 7) && major >= 52) expect(ref, 10, 11); else expect(ref, 10);
                }
                case 16 -> descriptor(utf(refs(i)[0]), true);
                case 17, 18 -> { expect(refs(i)[1], 12); memberName(utf(refs(refs(i)[1])[0]), tags[i] == 18); descriptor(desc(i), tags[i] == 18); }
                default -> throw new Problem("bad constant pool structure");
            }
        }
    }
    private static void className(String name, boolean array) {
        if (array && name.startsWith("[")) { descriptor(name, false); return; }
        check(!name.isEmpty() && !name.startsWith("/") && !name.endsWith("/") && !name.contains("//"), "invalid class name");
        for (int i = 0; i < name.length(); i++) check(".;[".indexOf(name.charAt(i)) < 0, "invalid class name");
    }
    private static void memberName(String name, boolean method) {
        if (method && (name.equals("<init>") || name.equals("<clinit>"))) return;
        check(!name.isEmpty(), "empty member name");
        String forbidden = method ? ".;[/<>" : ".;[/";
        for (int i = 0; i < name.length(); i++) check(forbidden.indexOf(name.charAt(i)) < 0, "bad member name");
    }
    private static void descriptor(String desc, boolean method) {
        int[] p = {0};
        if (method) {
            check(!desc.isEmpty() && desc.charAt(p[0]++) == '(', "bad method descriptor");
            while (p[0] < desc.length() && desc.charAt(p[0]) != ')') type(desc, p, false);
            check(p[0] < desc.length() && desc.charAt(p[0]++) == ')', "bad method descriptor"); type(desc, p, true);
        } else type(desc, p, false);
        check(p[0] == desc.length(), "trailing descriptor data");
    }
    private static void type(String desc, int[] p, boolean allowVoid) {
        check(p[0] < desc.length(), "short descriptor"); char c = desc.charAt(p[0]++);
        if ("BCDFIJSZ".indexOf(c) >= 0 || allowVoid && c == 'V') return;
        if (c == '[') {
            int n = 1; while (p[0] < desc.length() && desc.charAt(p[0]) == '[') { p[0]++; n++; }
            check(n <= 255, "too many array dimensions"); type(desc, p, false); return;
        }
        if (c == 'L') {
            int end = desc.indexOf(';', p[0]); check(end > p[0], "bad object descriptor");
            className(desc.substring(p[0], end), false); p[0] = end + 1; return;
        }
        throw new Problem("bad descriptor type");
    }
    private static final class Parser {
        final Reader in; final Map<Site, Table> tables = new LinkedHashMap<>();
        Pool cp; String owner; int bootstrapCount = -1;
        Parser(byte[] bytes) { check(bytes.length <= MAX_CLASS, "class exceeds limit"); in = new Reader(bytes); }
        Model parse() {
            check(in.u4() == 0xcafebabeL, "bad classfile magic"); int minor = in.u2(), major = in.u2();
            check(major >= 45 && major <= 69 && (minor == 0 || major == 45 && minor <= 3), "unsupported classfile version");
            cp = new Pool(in, major); int poolEnd = in.p;
            in.u2(); owner = cp.cls(in.u2()); className(owner, false);
            int parent = in.u2(); if (parent != 0) className(cp.cls(parent), false);
            for (int n = in.u2(); n > 0; n--) className(cp.cls(in.u2()), false);
            members(false); members(true); attrs(in, new Site("class", owner, "", ""), null);
            in.done();
            for (int i = 1; i < cp.tags.length; i++) if (cp.tags[i] == 17 || cp.tags[i] == 18)
                check(cp.refs(i)[0] < bootstrapCount, "missing bootstrap method");
            return new Model(in.bytes, owner, poolEnd, tables);
        }
        void members(boolean method) {
            for (int n = in.u2(); n > 0; n--) {
                int flags = in.u2(); String name = cp.utf(in.u2()), desc = cp.utf(in.u2());
                memberName(name, method); descriptor(desc, method);
                Table table = attrs(in, new Site(method ? "method" : "field", owner, name, desc), null);
                if (method) check(table.attrs.stream().anyMatch(a -> a.name.equals("Code")) == ((flags & 0x500) == 0), "Code/access mismatch");
            }
        }
        Table attrs(Reader source, Site site, Code code) {
            int offset = source.p, count = source.u2(); Set<String> names = new HashSet<>(); List<Attribute> attrs = new ArrayList<>();
            for (int n = count; n > 0; n--) {
                int start = source.p; String name = cp.utf(source.u2()); long length = source.u4();
                check(names.add(name), "duplicate attribute " + name);
                if (name.equals("Deprecated") || name.equals("Synthetic")) {
                    check(code == null && length == 0, "Deprecated/Synthetic must be zero-length declaration attributes");
                }
                Reader r = source.slice(length);
                switch (name) {
                    case "Code" -> { check(code == null && site.kind.equals("method"), "misplaced Code"); readCode(r, site); }
                    case "Deprecated", "Synthetic" -> { }
                    case "ConstantValue" -> { check(code == null && site.kind.equals("field"), "misplaced ConstantValue"); cp.expect(r.u2(), 3, 4, 5, 6, 8); }
                    case "Signature" -> { check(code == null, "misplaced Signature"); cp.utf(r.u2()); }
                    case "SourceFile" -> { check(code == null && site.kind.equals("class"), "misplaced SourceFile"); cp.utf(r.u2()); }
                    case "Exceptions" -> {
                        check(code == null && site.kind.equals("method"), "misplaced Exceptions");
                        for (int size = r.u2(); size > 0; size--) className(cp.cls(r.u2()), false);
                    }
                    case "BootstrapMethods" -> {
                        check(code == null && site.kind.equals("class"), "misplaced BootstrapMethods"); bootstrapCount = r.u2();
                        for (int i = 0; i < bootstrapCount; i++) {
                            cp.expect(r.u2(), 15); for (int size = r.u2(); size > 0; size--) cp.expect(r.u2(), 3, 4, 5, 6, 7, 8, 15, 16, 17);
                        }
                    }
                    case "LineNumberTable" -> {
                        check(code != null, "misplaced LineNumberTable");
                        for (int size = r.u2(); size > 0; size--) { code.boundary(r.u2(), false); r.u2(); }
                    }
                    case "LocalVariableTable", "LocalVariableTypeTable" -> {
                        check(code != null, "misplaced local variable table");
                        for (int size = r.u2(); size > 0; size--) {
                            int from = r.u2(), len = r.u2(); code.boundary(from, false); code.boundary(from + len, true);
                            cp.utf(r.u2()); String desc = cp.utf(r.u2()); int slot = r.u2();
                            if (name.equals("LocalVariableTable")) descriptor(desc, false);
                            check(slot < code.maxLocals, "local table slot out of bounds");
                        }
                    }
                    case "StackMapTable" -> { check(code != null, "misplaced StackMapTable"); stackMap(r, code); }
                    default -> r.skip(r.end - r.p); // Deliberately opaque and byte-preserved, including all annotation payloads.
                }
                r.done(); attrs.add(new Attribute(name, start, source.p));
            }
            Table table = new Table(site, offset, count, attrs);
            if (code == null) check(tables.put(site, table) == null, "duplicate class/member declaration");
            return table;
        }
        void readCode(Reader r, Site site) {
            r.u2(); int locals = r.u2(); long length = r.u4(); check(length > 0 && length <= 65535, "invalid Code length");
            Reader bytes = r.slice(length); int start = bytes.p; Code code = new Code((int)length, locals);
            List<Integer> targets = new ArrayList<>();
            while (bytes.p < bytes.end) {
                int pc = bytes.p - start, op = bytes.u1(); check(op <= 201, "reserved opcode"); code.boundaries.set(pc); code.opcodes.put(pc, op);
                switch (op) {
                    case 16 -> bytes.u1(); case 17 -> bytes.u2();
                    case 18, 19, 20 -> {
                        int ref = op == 18 ? bytes.u1() : bytes.u2(); cp.expect(ref, 3, 4, 5, 6, 7, 8, 15, 16, 17);
                        boolean wide = cp.tag(ref) == 5 || cp.tag(ref) == 6 || cp.tag(ref) == 17 && (cp.desc(ref).equals("J") || cp.desc(ref).equals("D"));
                        check(wide == (op == 20), "ldc category mismatch");
                    }
                    case 21, 22, 23, 24, 25, 54, 55, 56, 57, 58, 169 -> local(bytes.u1(), op, locals);
                    case 132 -> { local(bytes.u1(), op, locals); bytes.u1(); }
                    case 153, 154, 155, 156, 157, 158, 159, 160, 161, 162, 163, 164, 165, 166, 167, 168, 198, 199 -> branch(targets, pc, (short)bytes.u2(), code.length);
                    case 200, 201 -> branch(targets, pc, bytes.s4(), code.length);
                    case 170, 171 -> {
                        while (((bytes.p - start) & 3) != 0) check(bytes.u1() == 0, "bad switch padding");
                        branch(targets, pc, bytes.s4(), code.length);
                        if (op == 170) {
                            int low = bytes.s4(), high = bytes.s4(); long size = (long)high - low + 1;
                            check(size > 0 && size <= (bytes.end - bytes.p) / 4, "bad tableswitch");
                            for (long i = 0; i < size; i++) branch(targets, pc, bytes.s4(), code.length);
                        } else {
                            int size = bytes.s4(), previous = 0; check(size >= 0 && size <= (bytes.end - bytes.p) / 8, "bad lookupswitch");
                            for (int i = 0; i < size; i++) {
                                int key = bytes.s4(); check(i == 0 || key > previous, "unordered switch keys"); previous = key;
                                branch(targets, pc, bytes.s4(), code.length);
                            }
                        }
                    }
                    case 178, 179, 180, 181 -> cp.expect(bytes.u2(), 9);
                    case 182, 183, 184, 185 -> {
                        int ref = bytes.u2();
                        if (op == 185) cp.expect(ref, 11); else if ((op == 183 || op == 184) && cp.major >= 52) cp.expect(ref, 10, 11); else cp.expect(ref, 10);
                        if (op == 185) { int slots = 1; String desc = cp.desc(ref); int[] p = {1};
                            while (desc.charAt(p[0]) != ')') { char c = desc.charAt(p[0]); type(desc, p, false); slots += c == 'J' || c == 'D' ? 2 : 1; }
                            check(bytes.u1() == slots && bytes.u1() == 0, "bad invokeinterface operands"); }
                    }
                    case 186 -> { cp.expect(bytes.u2(), 18); check(bytes.u2() == 0, "bad invokedynamic operands"); }
                    case 187, 189, 192, 193, 197 -> {
                        String type = cp.cls(bytes.u2()); check(op != 187 || !type.startsWith("["), "new targets array");
                        if (op == 197) { int dims = bytes.u1(), available = 0; while (available < type.length() && type.charAt(available) == '[') available++;
                            check(dims > 0 && dims <= available, "bad multianewarray"); }
                    }
                    case 188 -> { int type = bytes.u1(); check(type >= 4 && type <= 11, "bad newarray type"); }
                    case 196 -> {
                        int modified = bytes.u1(); check(modified >= 21 && modified <= 25 || modified >= 54 && modified <= 58 || modified == 132 || modified == 169, "bad wide opcode");
                        local(bytes.u2(), modified, locals); if (modified == 132) bytes.u2();
                    }
                    default -> {
                        if (op >= 26 && op <= 45) check((op - 26) % 4 + ((op - 26) / 4 == 1 || (op - 26) / 4 == 3 ? 2 : 1) <= locals, "implicit load slot out of bounds");
                        if (op >= 59 && op <= 78) check((op - 59) % 4 + ((op - 59) / 4 == 1 || (op - 59) / 4 == 3 ? 2 : 1) <= locals, "implicit store slot out of bounds");
                    }
                }
            }
            for (int target : targets) code.boundary(target, false);
            for (int n = r.u2(); n > 0; n--) {
                int from = r.u2(), to = r.u2(), handler = r.u2(), type = r.u2(); check(from < to, "bad exception range");
                code.boundary(from, false); code.boundary(to, true); code.boundary(handler, false);
                if (type != 0) className(cp.cls(type), false);
            }
            attrs(r, site, code);
        }
        void stackMap(Reader r, Code code) {
            int previous = -1;
            for (int n = r.u2(); n > 0; n--) {
                int tag = r.u1(), delta;
                if (tag <= 63) delta = tag;
                else if (tag <= 127) { delta = tag - 64; verificationType(r, code); }
                else if (tag == 247) { delta = r.u2(); verificationType(r, code); }
                else if (tag >= 248 && tag <= 251) delta = r.u2();
                else if (tag >= 252 && tag <= 254) { delta = r.u2(); for (int i = 0; i < tag - 251; i++) verificationType(r, code); }
                else if (tag == 255) { delta = r.u2(); for (int size = r.u2(); size > 0; size--) verificationType(r, code); for (int size = r.u2(); size > 0; size--) verificationType(r, code); }
                else throw new Problem("bad stack map frame tag");
                long offset = (long)previous + delta + 1; check(offset < code.length, "stack map out of bounds"); previous = (int)offset; code.boundary(previous, false);
            }
        }
        void verificationType(Reader r, Code code) {
            int tag = r.u1(); check(tag <= 8, "bad stack map type");
            if (tag == 7) cp.expect(r.u2(), 7);
            if (tag == 8) { int pc = r.u2(); code.boundary(pc, false); check(Objects.equals(code.opcodes.get(pc), 187), "uninitialized type not at new"); }
        }
    }
    private static final class Code {
        final int length, maxLocals; final BitSet boundaries = new BitSet(); final Map<Integer, Integer> opcodes = new HashMap<>();
        Code(int length, int maxLocals) { this.length = length; this.maxLocals = maxLocals; }
        void boundary(int pc, boolean end) { check(pc >= 0 && (pc < length && boundaries.get(pc) || end && pc == length), "offset not at instruction boundary"); }
    }
    private static void branch(List<Integer> targets, int pc, int displacement, int length) {
        long target = (long)pc + displacement; check(target >= 0 && target < length, "branch target out of bounds"); targets.add((int)target);
    }
    private static void local(int slot, int op, int max) {
        check(slot + (op == 22 || op == 24 || op == 55 || op == 57 ? 2 : 1) <= max, "local slot out of bounds");
    }
    private static String json(Object object) {
        StringBuilder b = new StringBuilder(); appendJson(b, object, 0); return b.toString();
    }
    private static void appendJson(StringBuilder b, Object object, int depth) {
        check(depth < 128 && b.length() <= MAX_CLASS, "report size/depth limit exceeded");
        if (object == null) b.append("null");
        else if (object instanceof String text) {
            b.append('"');
            for (int i = 0; i < text.length(); i++) {
                char c = text.charAt(i);
                if (c == '"' || c == '\\') b.append('\\').append(c);
                else if (c < 32 || c >= 127) b.append(String.format(Locale.ROOT, "\\u%04x", (int)c));
                else b.append(c);
            }
            b.append('"');
        } else if (object instanceof Number || object instanceof Boolean) b.append(object);
        else if (object instanceof List<?> list) {
            b.append('['); boolean comma = false;
            for (Object value : list) { if (comma) b.append(','); appendJson(b, value, depth + 1); comma = true; } b.append(']');
        } else if (object instanceof Map<?, ?> map) {
            b.append('{'); boolean comma = false;
            for (var entry : map.entrySet()) { if (comma) b.append(','); appendJson(b, entry.getKey().toString(), depth + 1); b.append(':'); appendJson(b, entry.getValue(), depth + 1); comma = true; } b.append('}');
        } else throw new Problem("unsupported JSON value");
        check(b.length() <= MAX_CLASS, "report exceeds 64 MiB limit");
    }
    private static void writeJson(Path path, Object value) throws IOException {
        String text = json(value) + "\n"; Files.createDirectories(path.getParent());
        Path stage = Files.createTempFile(path.getParent(), ".restore-report-", ".tmp");
        try {
            Files.writeString(stage, text, StandardCharsets.UTF_8);
            try { Files.move(stage, path, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING); }
            catch (AtomicMoveNotSupportedException e) { Files.move(stage, path, StandardCopyOption.REPLACE_EXISTING); }
        } finally { Files.deleteIfExists(stage); }
    }

    private static final List<String> TESTS = new ArrayList<>();
    private static void test(String name, boolean success) {
        check(success, "self-test failed: " + name); TESTS.add(name); System.out.println("PASS " + name);
    }
    @FunctionalInterface private interface Checked { void run() throws Exception; }
    private static void refuses(String name, String message, Checked action) throws Exception {
        try { action.run(); } catch (Problem e) { test(name, e.getMessage().contains(message)); return; }
        throw new Problem("self-test accepted " + name);
    }
    private static byte[] fixtureWithout(Model model, Set<Site> sites) {
        // Independent byte-at-a-time fixture writer; does not call the production edit application.
        Map<Integer, Byte> replacements = new HashMap<>(); BitSet omit = new BitSet();
        for (Site site : sites) {
            Table table = model.tables.get(site); check(table != null && table.marker() != null, "bad fixture marker site");
            byte[] count = u2(table.count - 1); replacements.put(table.countOffset, count[0]); replacements.put(table.countOffset + 1, count[1]);
            omit.set(table.marker().start, table.marker().end);
        }
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        for (int i = 0; i < model.bytes.length; i++) if (!omit.get(i)) out.write(replacements.getOrDefault(i, model.bytes[i]));
        return out.toByteArray();
    }
    private static byte[] replaceUtf(byte[] input, String from, String to) {
        byte[] changed = input.clone(); Reader r = new Reader(changed); r.skip(6); int major = r.u2();
        int count = r.u2(), edits = 0;
        for (int i = 1; i < count; i++) {
            switch (r.u1()) {
                case 1 -> { int start = r.p; String s = r.utf(); if (s.equals(from)) {
                    byte[] bytes = to.getBytes(StandardCharsets.UTF_8); check(bytes.length == r.p - start - 2, "fixture UTF length mismatch");
                    System.arraycopy(bytes, 0, changed, start + 2, bytes.length); edits++; } }
                case 3, 4, 9, 10, 11, 12, 17, 18 -> r.skip(4);
                case 5, 6 -> { r.skip(8); i++; }
                case 7, 8, 16, 19, 20 -> r.skip(2);
                case 15 -> r.skip(3);
                default -> throw new Problem("bad fixture pool tag at major " + major);
            }
        }
        check(edits == 1, "fixture UTF was not unique"); return changed;
    }
    private static void writeFixture(Path root, byte[] bytes) throws IOException {
        Files.createDirectories(root.resolve("fixture")); Files.write(root.resolve("fixture/Sample.class"), bytes);
    }
    private static void selfTest() throws Exception {
        TESTS.clear();
        Path parent = Path.of("build/deobfuscation/recompile-proof/metadata-self-test").toAbsolutePath(); Files.createDirectories(parent);
        Path work = Files.createTempDirectory(parent, "run-");
        Path src = work.resolve("src/fixture/Sample.java"), compiled = work.resolve("compiled");
        Files.createDirectories(src.getParent()); Files.createDirectories(compiled);
        Files.writeString(src, """
                package fixture;
                @Deprecated(since="fixture")
                public class Sample {
                    @Deprecated public int retained;
                    @Deprecated public int extra;
                    @Deprecated public Sample() {}
                    @Deprecated public void over(int x) {}
                    @Deprecated public void over(String x) {}
                    public int untouched(int x) { try { return 10 / x; } catch(ArithmeticException e) { return -7; } }
                }
                """, StandardCharsets.UTF_8);
        var compiler = ToolProvider.getSystemJavaCompiler(); check(compiler != null, "self-test needs a JDK compiler");
        ByteArrayOutputStream compilerLog = new ByteArrayOutputStream();
        int compile = compiler.run(null, compilerLog, compilerLog, "--release", "17", "-proc:none", "-implicit:none", "-g", "-encoding", "UTF-8",
                "-classpath", compiled.toString(), "-sourcepath", src.getParent().toString(), "-d", compiled.toString(), src.toString());
        Files.write(work.resolve("compiler.log"), compilerLog.toByteArray()); test("offline Java fixture compiles", compile == 0);
        byte[] input = Files.readAllBytes(compiled.resolve("fixture/Sample.class")); Model model = new Parser(input).parse();
        Site cls = new Site("class", "fixture/Sample", "", ""), field = new Site("field", "fixture/Sample", "extra", "I");
        Site ctor = new Site("method", "fixture/Sample", "<init>", "()V"), method = new Site("method", "fixture/Sample", "over", "(I)V");
        Site overloaded = new Site("method", "fixture/Sample", "over", "(Ljava/lang/String;)V");
        Set<Site> extra = Set.of(cls, field, ctor, method);
        byte[] reference = fixtureWithout(model, extra); Model original = new Parser(reference).parse();
        Transformation result = transform(original, model); Model output = new Parser(result.bytes).parse();
        test("exactly four extra class field constructor method markers removed", new HashSet<>(result.removed).equals(extra));
        test("restoration equals independent expected bytes", Arrays.equals(reference, result.bytes));
        test("original-present markers retained", result.retained.size() == 2 && output.tables.get(overloaded).marker() != null);
        test("descriptor identifies overloaded method exactly", output.tables.get(method).marker() == null && output.tables.get(overloaded).marker() != null);
        test("only six bytes per removed marker lost", input.length - result.bytes.length == 24);
        test("constant pool bytes identical", Arrays.equals(Arrays.copyOfRange(input, 8, model.poolEnd), Arrays.copyOfRange(result.bytes, 8, output.poolEnd)));
        boolean annotations = true, allOther = true; int annotationCount = 0, codeCount = 0;
        for (Table table : model.tables.values()) {
            for (Attribute attr : table.attrs) if (!attr.name.equals("Deprecated")) {
                Attribute found = output.tables.get(table.site).attrs.stream().filter(a -> a.name.equals(attr.name)).findFirst().orElseThrow();
                boolean same = Arrays.equals(Arrays.copyOfRange(input, attr.start, attr.end), Arrays.copyOfRange(result.bytes, found.start, found.end));
                allOther &= same;
                if (attr.name.equals("RuntimeVisibleAnnotations")) { annotations &= same; annotationCount++; }
                if (attr.name.equals("Code")) codeCount++;
            }
        }
        test("all RuntimeVisibleAnnotations including Deprecated preserved", annotations && annotationCount == 6);
        test("all other attribute bytes including Code preserved", allOther && codeCount == 4 && result.codeHashes.size() == 4);
        test("original matching marker shape is byte-identical noop", Arrays.equals(transform(original, original).bytes, reference));
        test("original-present marker is never removed", Arrays.equals(transform(model, model).bytes, input));
        test("missing original-present markers are not invented", Arrays.equals(transform(model, original).bytes, reference));
        byte[] opaqueInput = replaceUtf(input, "SourceFile", "OpaqueData"), opaqueOriginal = replaceUtf(reference, "SourceFile", "OpaqueData");
        test("unknown class attribute stays opaque and unchanged", Arrays.equals(transform(new Parser(opaqueOriginal).parse(), new Parser(opaqueInput).parse()).bytes, opaqueOriginal));
        byte[] opaqueCode = replaceUtf(input, "LineNumberTable", "OpaqueDebugData"), opaqueCodeOriginal = replaceUtf(reference, "LineNumberTable", "OpaqueDebugData");
        test("unknown Code subattributes stay opaque and unchanged", Arrays.equals(transform(new Parser(opaqueCodeOriginal).parse(), new Parser(opaqueCode).parse()).bytes, opaqueCodeOriginal));
        byte[] nonempty = input.clone(); Attribute marker = model.tables.get(cls).marker(); nonempty[marker.start + 5] = 1;
        refuses("nonzero Deprecated body refused", "zero-length", () -> new Parser(nonempty).parse());
        refuses("truncated input refused", "truncated", () -> new Parser(Arrays.copyOf(input, input.length - 1)).parse());
        byte[] duplicate = apply(input, List.of(new Edit(model.tables.get(cls).countOffset, 2, u2(model.tables.get(cls).count + 1)),
                new Edit(input.length, 0, Arrays.copyOfRange(input, marker.start, marker.end))));
        refuses("duplicate Deprecated attribute refused", "duplicate attribute", () -> new Parser(duplicate).parse());
        Model wrong = new Parser(replaceUtf(reference, "extra", "other")).parse();
        refuses("unmatched marked member site refused", "unmatched Deprecated", () -> transform(wrong, model));
        byte[] badOpcode = input.clone(); Attribute code = model.tables.get(ctor).attrs.stream().filter(a -> a.name.equals("Code")).findFirst().orElseThrow();
        badOpcode[code.start + 14] = (byte)202;
        refuses("malformed Code opcode refused", "reserved opcode", () -> new Parser(badOpcode).parse());
        Path originals = work.resolve("original"); writeFixture(originals, reference);
        Path report = work.resolve("restoration.json"), target = work.resolve("restored");
        Result batch = restore(originals, compiled, target, report);
        test("directory roundtrip writes exact expected class", batch.removed == 4 && Arrays.equals(Files.readAllBytes(target.resolve("fixture/Sample.class")), reference));
        test("report explicitly leaves equivalence unverified", Files.readString(report).contains("\"output_equivalence_verified\":false") && Files.readString(report).contains("UNVERIFIED_REQUIRES_STRICT_COMPARATOR"));
        test("recompiled input untouched", Arrays.equals(Files.readAllBytes(compiled.resolve("fixture/Sample.class")), input));
        refuses("same input output refused", "overlap", () -> restore(originals, compiled, compiled, work.resolve("bad1.json")));
        refuses("output below input refused", "overlap", () -> restore(originals, compiled, compiled.resolve("child"), work.resolve("bad2.json")));
        refuses("output ancestor of input refused", "overlap", () -> restore(originals, compiled, work, work.resolve("bad3.json")));
        refuses("original output overlap refused", "overlap", () -> restore(originals, compiled, originals.resolve("child"), work.resolve("bad4.json")));
        refuses("report inside input refused", "overlap", () -> restore(originals, compiled, work.resolve("unused"), compiled.resolve("report.json")));
        refuses("populated output refused", "new or empty", () -> restore(originals, compiled, target, work.resolve("bad5.json")));
        Path malformed = work.resolve("malformed"); writeFixture(malformed, nonempty); Path unpublished = work.resolve("never-published");
        refuses("malformed batch preflight fails", "zero-length", () -> restore(originals, malformed, unpublished, work.resolve("bad6.json")));
        test("failed preflight publishes no output", !Files.exists(unpublished) && !Files.exists(work.resolve("bad6.json")));
        Path jar = work.resolve("original.jar");
        try (ZipOutputStream out = new ZipOutputStream(Files.newOutputStream(jar))) {
            out.putNextEntry(new ZipEntry("fixture/Sample.class")); out.write(reference); out.closeEntry();
        }
        Result jarResult = restore(jar, compiled, work.resolve("jar-restored"), work.resolve("jar-restoration.json"));
        test("original JAR roundtrip", jarResult.removed == 4);
        Path dupJar = work.resolve("duplicate.jar");
        try (ZipOutputStream out = new ZipOutputStream(Files.newOutputStream(dupJar))) {
            for (String name : List.of("fixture/Sample.class", "fixturg/Sample.class")) {
                out.putNextEntry(new ZipEntry(name)); out.write(reference); out.closeEntry();
            }
        }
        byte[] zip = Files.readAllBytes(dupJar), from = "fixturg/Sample.class".getBytes(StandardCharsets.UTF_8), to = "fixture/Sample.class".getBytes(StandardCharsets.UTF_8);
        int renamed = 0;
        for (int i = 0; i <= zip.length - from.length; i++) {
            if (Arrays.mismatch(zip, i, i + from.length, from, 0, from.length) == -1) { System.arraycopy(to, 0, zip, i, to.length); renamed++; }
        }
        check(renamed == 2, "fixture expected local and central ZIP names"); Files.write(dupJar, zip);
        refuses("duplicate original archive entries refused", "duplicate original archive", () -> restore(dupJar, compiled, work.resolve("duplicate-out"), work.resolve("bad7.json")));
        writeJson(parent.resolve("self-test.json"), Map.of("status", "PASS", "checks", TESTS.size(), "tests", List.copyOf(TESTS),
                "work_directory", work.toString(), "target_classes_loaded_or_executed", false));
        System.out.println("self-test: PASS (" + TESTS.size() + " checks; target classes never loaded or executed)");
    }
}
