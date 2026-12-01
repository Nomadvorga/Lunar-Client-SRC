// Java 21 source launcher. No dependencies; see BYTECODE-INDEX.md.
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.*;
import java.util.*;
import java.util.jar.*;
import java.util.zip.*;
import javax.tools.ToolProvider;

public class BytecodeIndex {
    static final int SCHEMA = 1;
    static final int MAX_CLASS_BYTES = 64 * 1024 * 1024;
    static final String BASE = "build/deobfuscation/bytecode";
    static final String SUMMARY = "docs/generated/deobfuscation-bytecode-summary.json";
    static final String AUDIT_OUTPUT_PROPERTY = "renderhud.audit.output-root";
    static final Map<String, String> HEADERS = new LinkedHashMap<>();
    static {
        HEADERS.put("classes.csv", "entry,release,class,minor,major,access,super,interfaces,sha256,bytes,fields,methods,code_methods,instructions,opaque_attributes");
        HEADERS.put("fields.csv", "entry,class,name,descriptor,access,constant_kind");
        HEADERS.put("methods.csv", "entry,class,name,descriptor,access,has_code,max_stack,max_locals,code_bytes,instructions,line_entries,declared_exceptions");
        HEADERS.put("inheritance.csv", "entry,class,kind,target");
        HEADERS.put("references.csv", "entry,source_class,source_method,source_descriptor,offset,opcode,kind,cp_index,target_owner,target_name,target_descriptor,line,bootstrap_index,handle_kind,dimensions");
        HEADERS.put("bootstrap-linkage.csv", "entry,source_class,bootstrap_index,role,argument_index,cp_index,kind,handle_kind,target_owner,target_name,target_descriptor,nested_bootstrap_index");
        HEADERS.put("exception-handlers.csv", "entry,source_class,source_method,source_descriptor,start_pc,end_pc,handler_pc,catch_type");
        HEADERS.put("coverage.csv", "entry,release,status,class,sha256,bytes,reason");
        HEADERS.put("failures.csv", "entry,sha256,bytes,reason");
    }

    public static void main(String[] args) {
        try {
            int code = execute(args);
            if (code != 0) System.exit(code);
        } catch (Exception e) {
            // Parser diagnostics deliberately never include raw input strings or exception messages.
            System.err.println("BytecodeIndex: " + (e instanceof Problem ? e.getMessage() :
                    "I/O or tool failure (" + e.getClass().getSimpleName() + ")"));
            System.exit(2);
        }
    }

    static int execute(String[] args) throws Exception {
        if (args.length == 0 || Arrays.asList(args).contains("--help")) {
            System.out.println("""
                    Usage (from project root, JDK 21):
                      java tools/deobfuscation/BytecodeIndex.java --jar ../lunar-original.jar --output build/deobfuscation/bytecode [--summary docs/generated/deobfuscation-bytecode-summary.json] [--prefix internal/name/ ...]
                      java tools/deobfuscation/BytecodeIndex.java --self-test
                    All archive .class entries are selected by default, including every multi-release variant.
                    Prefixes match logical archive paths (slash-separated, before .class, case-sensitive).
                    Writes task-owned build outputs and, unless overridden with --summary, docs/generated/deobfuscation-bytecode-summary.json.
                    Exit: 0 complete / tests passed, 1 partial class coverage, 2 invalid input or fatal error.
                    No class loading, target execution, string literal output, or dispatch inference.
                    """);
            return 0;
        }
        Path root = Path.of("").toRealPath();
        require(Files.isRegularFile(root.resolve("tools/deobfuscation/BytecodeIndex.java")),
                "run from the fabric-mod project root");
        if (Arrays.equals(args, new String[]{"--self-test"})) {
            selfTest(root);
            return 0;
        }
        Path jar = null, output = null, summaryPath = null;
        List<String> prefixes = new ArrayList<>();
        for (int i = 0; i < args.length; i++) {
            require(i + 1 < args.length, "option requires a value");
            String option = args[i], value = args[++i];
            switch (option) {
                case "--jar" -> { require(jar == null, "duplicate --jar"); jar = Path.of(value); }
                case "--output" -> { require(output == null, "duplicate --output"); output = Path.of(value); }
                case "--summary" -> { require(summaryPath == null, "duplicate --summary"); summaryPath = Path.of(value); }
                case "--prefix" -> {
                    require(!value.isEmpty() && !value.contains("\\") && !value.startsWith("/") &&
                            !value.contains("..") && value.chars().noneMatch(Character::isISOControl), "invalid internal-name prefix");
                    prefixes.add(value);
                }
                default -> throw new Problem("unknown option");
            }
        }
        require(jar != null && output != null, "--jar and --output are required");
        jar = jar.toRealPath();
        require(Files.isRegularFile(jar), "JAR must be a regular file");
        output = owned(root, output, BASE);
        require(!jar.startsWith(output), "input JAR must be outside output directory");
        long start = System.nanoTime();
        Result result = index(jar, output, new TreeSet<>(prefixes));
        String outputLabel = output.startsWith(root) ? root.relativize(output).toString().replace('\\', '/') : "<external-output>";
        String summary = result.json(outputLabel);
        Files.writeString(owned(root, summaryPath == null ? Path.of(SUMMARY) : summaryPath, SUMMARY), summary, StandardCharsets.UTF_8);
        System.out.printf(Locale.ROOT,
                "selected=%d parsed=%d failed=%d skipped=%d methods=%d instructions=%d references=%d bootstrap_linkage=%d seconds=%.3f%n",
                result.selected, result.parsed, result.failed, result.skipped, result.methods, result.instructions,
                result.references, result.linkage, (System.nanoTime() - start) / 1_000_000_000.0);
        return result.failed == 0 ? 0 : 1;
    }

    // Resolve each existing ancestor to prevent output escaping via a symlink/junction.
    static Path owned(Path root, Path requested, String allowed) throws IOException {
        Path path = root.resolve(requested).normalize();
        Path boundary = root.resolve(allowed).normalize();
        require(path.startsWith(boundary) || auditOutput(path), "output is outside the task-owned location");
        for (Path p = path; p != null && p.startsWith(root); p = p.getParent()) {
            if (Files.exists(p, LinkOption.NOFOLLOW_LINKS)) {
                require(!Files.isSymbolicLink(p) && p.toRealPath().equals(p), "output has a redirected ancestor");
            }
        }
        Path parent = path.equals(boundary) && allowed.equals(BASE) ? path : path.getParent();
        Files.createDirectories(parent);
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

    static Result index(Path jar, Path output, SortedSet<String> prefixes) throws Exception {
        localOutput(output);
        for (String file : HEADERS.keySet()) localOutput(output.resolve(file));
        localOutput(output.resolve("report.json"));
        Files.createDirectories(output);
        Result result = new Result(sha(jar), Files.size(jar), prefixes);
        try (ZipFile zip = new ZipFile(jar.toFile()); Tables tables = new Tables(output)) {
            List<? extends ZipEntry> entries = Collections.list(zip.entries());
            entries.sort(Comparator.comparing(ZipEntry::getName));
            Set<String> names = new HashSet<>();
            for (ZipEntry entry : entries) {
                result.archiveEntries++;
                if (entry.isDirectory()) { result.directories++; continue; }
                if (!entry.getName().endsWith(".class")) { result.nonClasses++; continue; }
                result.classEntries++;
                String name = entry.getName();
                int release = 0;
                String logical = name.substring(0, name.length() - 6);
                boolean versioned = name.startsWith("META-INF/versions/");
                String pathFailure = "";
                if (versioned) {
                    result.versioned++;
                    int slash = name.indexOf('/', 18);
                    try {
                        require(slash > 18, "invalid multi-release entry path");
                        release = Integer.parseInt(name.substring(18, slash));
                        require(release >= 9, "invalid multi-release version");
                        logical = name.substring(slash + 1, name.length() - 6);
                    } catch (IllegalArgumentException | Problem e) {
                        pathFailure = "invalid multi-release entry path";
                    }
                }
                String logicalName = logical;
                boolean selected = prefixes.isEmpty() || prefixes.stream().anyMatch(logicalName::startsWith);
                if (!selected) {
                    result.skipped++;
                    tables.row("coverage.csv", name, release, "skipped_prefix", "", "", "", "not read");
                    continue;
                }
                result.selected++;
                if (versioned) result.selectedVersioned++;
                byte[] bytes = null;
                String hash = "";
                Data data;
                try {
                    require(names.add(name), "duplicate selected class entry name");
                    require(pathFailure.isEmpty(), pathFailure);
                    require(entry.getSize() <= MAX_CLASS_BYTES, "class exceeds 64 MiB bound");
                    try (InputStream in = zip.getInputStream(entry)) {
                        bytes = in.readNBytes(MAX_CLASS_BYTES + 1);
                        require(bytes.length <= MAX_CLASS_BYTES, "class exceeds 64 MiB bound");
                    }
                    hash = sha(bytes);
                    data = new Parser(bytes, name, release).parse();
                    data.validateExport();
                } catch (IOException | RuntimeException e) {
                    result.failed++;
                    String reason = e instanceof Problem ? e.getMessage() : "class read/parse failure (" + e.getClass().getSimpleName() + ")";
                    tables.row("coverage.csv", name, release, "failed", "", hash, bytes == null ? "" : bytes.length, reason);
                    tables.row("failures.csv", name, hash, bytes == null ? "" : bytes.length, reason);
                    continue;
                }
                // Output I/O failures are fatal, never mislabeled as class parse failures.
                data.write(tables);
                result.add(data);
                tables.row("coverage.csv", name, release, "parsed", data.name, hash, bytes.length, "");
            }
            // Only this manifest boolean is read; resource contents are not inventoried.
            ZipEntry manifest = zip.getEntry("META-INF/MANIFEST.MF");
            if (manifest != null) {
                try (InputStream in = zip.getInputStream(manifest)) {
                    byte[] bytes = in.readNBytes(1_048_577);
                    require(bytes.length <= 1_048_576, "manifest exceeds 1 MiB bound");
                    result.multiReleaseManifest = "true".equalsIgnoreCase(new Manifest(new ByteArrayInputStream(bytes))
                            .getMainAttributes().getValue("Multi-Release"));
                }
            }
        }
        require(result.jarSha.equals(sha(jar)), "input JAR changed during indexing");
        for (String file : HEADERS.keySet()) {
            result.files.put(file, new Artifact(Files.size(output.resolve(file)), sha(output.resolve(file))));
        }
        Files.writeString(output.resolve("report.json"), result.json("."), StandardCharsets.UTF_8);
        return result;
    }

    static void localOutput(Path path) throws IOException {
        Path absolute = path.toAbsolutePath().normalize();
        for (Path p = absolute; p != null; p = p.getParent()) if (Files.exists(p, LinkOption.NOFOLLOW_LINKS))
            require(!Files.isSymbolicLink(p) && p.toRealPath().equals(p), "task output has a redirected ancestor");
    }

    record Artifact(long bytes, String sha256) {}
    static final class Result {
        final String jarSha;
        final long jarBytes;
        final SortedSet<String> prefixes;
        long archiveEntries, directories, nonClasses, classEntries, selected, skipped, parsed, failed;
        long versioned, selectedVersioned, fields, methods, codeMethods, instructions, references, linkage, opaque;
        boolean multiReleaseManifest;
        final SortedMap<String, Long> kinds = new TreeMap<>(), opcodes = new TreeMap<>();
        final Map<String, Artifact> files = new TreeMap<>();
        Result(String hash, long size, SortedSet<String> prefixes) { jarSha = hash; jarBytes = size; this.prefixes = prefixes; }
        void add(Data d) {
            parsed++; fields += d.fields; methods += d.methods; codeMethods += d.codeMethods;
            instructions += d.instructions; references += d.rows.get("references.csv").size();
            linkage += d.rows.get("bootstrap-linkage.csv").size(); opaque += d.opaque;
            d.kinds.forEach((k, v) -> kinds.merge(k, v, Long::sum));
            d.opcodes.forEach((k, v) -> opcodes.merge(k, v, Long::sum));
        }
        String json(String output) {
            StringBuilder b = new StringBuilder("{\n  \"schema_version\": 1,\n  \"tool\": \"BytecodeIndex\",\n");
            b.append("  \"input\": {\"label\": \"explicit-supplied-jar\", \"sha256\": ").append(q(jarSha))
                    .append(", \"bytes\": ").append(jarBytes).append("},\n");
            b.append("  \"output\": ").append(q(output)).append(",\n  \"prefixes\": [");
            b.append(String.join(", ", prefixes.stream().map(BytecodeIndex::q).toList())).append("],\n");
            b.append("  \"selection\": \"all .class entries unless prefix-filtered; each multi-release entry indexed independently; no runtime version overlay\",\n");
            b.append("  \"multi_release_manifest\": ").append(multiReleaseManifest).append(",\n");
            b.append("  \"complete\": ").append(failed == 0).append(",\n  \"counters\": {");
            String[] keys = {"archive_entries", "directories", "non_class_entries", "class_entries", "selected", "skipped_prefix", "parsed", "failed", "multi_release_entries", "selected_multi_release_entries", "fields", "methods", "code_methods", "instructions", "instruction_references", "bootstrap_linkage_rows", "opaque_attributes"};
            long[] values = {archiveEntries, directories, nonClasses, classEntries, selected, skipped, parsed, failed, versioned, selectedVersioned, fields, methods, codeMethods, instructions, references, linkage, opaque};
            for (int i = 0; i < keys.length; i++) b.append(i == 0 ? "\n" : ",\n").append("    ").append(q(keys[i])).append(": ").append(values[i]);
            b.append("\n  },\n  \"reference_kinds\": ").append(countJson(kinds));
            b.append(",\n  \"opcodes\": ").append(countJson(opcodes));
            b.append(",\n  \"artifacts\": {");
            int i = 0;
            for (var e : files.entrySet()) b.append(i++ == 0 ? "\n" : ",\n").append("    ").append(q(e.getKey()))
                    .append(": {\"bytes\": ").append(e.getValue().bytes()).append(", \"sha256\": ").append(q(e.getValue().sha256())).append('}');
            b.append("\n  },\n  \"limits\": {\"max_class_bytes\": ").append(MAX_CLASS_BYTES)
                    .append(", \"max_major\": 65, \"bootstrap_dynamic_depth\": 0},\n");
            b.append("  \"interpretation\": \"Code operand references only; bootstrap table is static linkage, not execution. No virtual dispatch resolution, control-flow reachability, string literal contents, annotations, generic signatures, or behavioral recovery. Unknown attributes are bounded opaque payloads counted per class.\"\n}\n");
            return b.toString();
        }
    }

    static String countJson(SortedMap<String, Long> map) {
        List<String> parts = new ArrayList<>();
        map.forEach((k, v) -> parts.add(q(k) + ": " + v));
        return "{" + String.join(", ", parts) + "}";
    }

    static final class Tables implements AutoCloseable {
        final Map<String, BufferedWriter> writers = new LinkedHashMap<>();
        Tables(Path output) throws IOException {
            for (var e : HEADERS.entrySet()) {
                BufferedWriter w = Files.newBufferedWriter(output.resolve(e.getKey()), StandardCharsets.UTF_8);
                writers.put(e.getKey(), w); w.write(e.getValue()); w.write('\n');
            }
        }
        void row(String file, Object... cells) throws IOException {
            ArrayList<String> values = new ArrayList<>(cells.length);
            for (Object cell : cells) values.add(String.valueOf(cell));
            row(file, values);
        }
        void row(String file, List<String> cells) throws IOException {
            BufferedWriter w = writers.get(file);
            for (int i = 0; i < cells.size(); i++) {
                if (i != 0) w.write(',');
                w.write('"'); w.write(cells.get(i).replace("\"", "\"\"")); w.write('"');
            }
            w.write('\n');
        }
        public void close() throws IOException { for (var w : writers.values()) w.close(); }
    }

    static final class Data {
        final String entry; final int release; final byte[] bytes;
        String name;
        int fields, methods, codeMethods, opaque;
        long instructions;
        final Map<String, List<List<String>>> rows = new LinkedHashMap<>();
        final SortedMap<String, Long> kinds = new TreeMap<>(), opcodes = new TreeMap<>();
        Data(byte[] bytes, String entry, int release) {
            this.bytes = bytes; this.entry = entry; this.release = release;
            for (String file : HEADERS.keySet()) rows.put(file, new ArrayList<>());
        }
        void row(String file, Object... cells) {
            ArrayList<String> values = new ArrayList<>(cells.length);
            for (Object cell : cells) values.add(String.valueOf(cell));
            rows.get(file).add(values);
        }
        void validateExport() throws Problem {
            for (var table : rows.values()) for (var row : table) for (String cell : row) {
                for (int i = 0; i < cell.length(); i++) if (Character.isSurrogate(cell.charAt(i))) {
                    require(Character.isHighSurrogate(cell.charAt(i)) && i + 1 < cell.length() && Character.isLowSurrogate(cell.charAt(i + 1)),
                            "unsupported unpaired surrogate in exported structural identifier");
                    i++;
                }
            }
        }
        void write(Tables t) throws IOException {
            for (var e : rows.entrySet()) {
                // Lexicographic cell sort, not locale-dependent. Offsets are decimal strings.
                e.getValue().sort((a, b) -> {
                    for (int i = 0; i < a.size(); i++) { int c = a.get(i).compareTo(b.get(i)); if (c != 0) return c; }
                    return 0;
                });
                for (var row : e.getValue()) t.row(e.getKey(), row);
            }
        }
    }

    static final class Problem extends IOException { Problem(String text) { super(text); } }
    static void require(boolean ok, String text) throws Problem { if (!ok) throw new Problem(text); }
    static String sha(Path path) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        try (InputStream in = Files.newInputStream(path)) {
            byte[] buffer = new byte[65536]; int n;
            while ((n = in.read(buffer)) != -1) digest.update(buffer, 0, n);
        }
        return HexFormat.of().formatHex(digest.digest());
    }
    static String sha(byte[] bytes) throws NoSuchAlgorithmException { return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes)); }
    static String q(String text) {
        StringBuilder b = new StringBuilder("\"");
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '"' || c == '\\') b.append('\\').append(c);
            else if (c < 32 || c >= 127) b.append(String.format(Locale.ROOT, "\\u%04x", (int)c));
            else b.append(c);
        }
        return b.append('"').toString();
    }

    static final class Reader {
        final byte[] bytes; final int end; int p;
        Reader(byte[] bytes) { this(bytes, 0, bytes.length); }
        Reader(byte[] bytes, int start, int end) { this.bytes = bytes; this.p = start; this.end = end; }
        void need(int n) throws Problem { require(n >= 0 && n <= end - p, "truncated class structure at byte " + p); }
        int u1() throws Problem { need(1); return bytes[p++] & 255; }
        int u2() throws Problem { return (u1() << 8) | u1(); }
        long u4() throws Problem { return ((long)u2() << 16) | u2(); }
        int s4() throws Problem { return (int)u4(); }
        void skip(int n) throws Problem { need(n); p += n; }
        Reader slice(long n) throws Problem {
            require(n <= Integer.MAX_VALUE, "oversized structure"); need((int)n);
            Reader r = new Reader(bytes, p, p + (int)n); p += (int)n; return r;
        }
        void done() throws Problem { require(p == end, "unexpected trailing structure bytes at byte " + p); }
        String utf() throws Problem {
            int n = u2(); need(n); int stop = p + n;
            StringBuilder text = new StringBuilder(n);
            while (p < stop) {
                int a = u1(), value;
                if (a >= 1 && a <= 127) value = a;
                else if (a >= 0xc0 && a <= 0xdf) {
                    require(p < stop, "truncated modified UTF-8"); int b = u1();
                    require((b & 0xc0) == 0x80, "invalid modified UTF-8 continuation");
                    value = ((a & 31) << 6) | (b & 63);
                    require(value == 0 || value >= 128, "overlong modified UTF-8");
                } else if (a >= 0xe0 && a <= 0xef) {
                    require(p + 1 < stop, "truncated modified UTF-8"); int b = u1(), c = u1();
                    require((b & 0xc0) == 0x80 && (c & 0xc0) == 0x80, "invalid modified UTF-8 continuation");
                    value = ((a & 15) << 12) | ((b & 63) << 6) | (c & 63);
                    require(value >= 2048, "overlong modified UTF-8");
                } else throw new Problem("invalid modified UTF-8 lead byte");
                text.append((char)value);
            }
            return text.toString();
        }
    }

    record Member(String owner, String name, String descriptor) {}
    static final class Pool {
        final int[] tags, links; final Object[] values; final int major;
        Pool(Reader in, int major) throws Problem {
            this.major = major;
            int count = in.u2(); require(count > 0, "empty constant pool");
            tags = new int[count]; links = new int[count]; values = new Object[count];
            for (int i = 1; i < count; i++) {
                int tag = tags[i] = in.u1();
                switch (tag) {
                    case 1 -> values[i] = in.utf();
                    case 3, 4 -> in.skip(4);
                    case 5, 6 -> { in.skip(8); require(i + 1 < count, "wide constant at final pool slot"); tags[++i] = -1; }
                    case 7, 8, 16, 19, 20 -> links[i] = in.u2() << 16;
                    case 9, 10, 11, 12, 17, 18 -> links[i] = (in.u2() << 16) | in.u2();
                    case 15 -> links[i] = (in.u1() << 16) | in.u2();
                    default -> throw new Problem("unsupported constant pool tag " + tag);
                }
                if (tag == 15 || tag == 16 || tag == 18) require(major >= 51, "constant pool tag requires major 51");
                if (tag == 17) require(major >= 55, "dynamic constant requires major 55");
                if (tag == 19 || tag == 20) require(major >= 53, "module/package constant requires major 53");
            }
            for (int i = 1; i < count; i++) validate(i);
        }
        int tag(int i) throws Problem { require(i > 0 && i < tags.length && tags[i] > 0, "invalid constant pool index " + i); return tags[i]; }
        void expect(int i, int a) throws Problem { if (tag(i) != a) throw new Problem("constant pool type mismatch at index " + i); }
        void expect(int i, int a, int b) throws Problem { int t = tag(i); if (t != a && t != b) throw new Problem("constant pool type mismatch at index " + i); }
        void expect(int i, int a, int b, int c) throws Problem { int t = tag(i); if (t != a && t != b && t != c) throw new Problem("constant pool type mismatch at index " + i); }
        void expect(int i, int a, int b, int c, int d, int e) throws Problem {
            int t = tag(i); if (t != a && t != b && t != c && t != d && t != e) throw new Problem("constant pool type mismatch at index " + i);
        }
        void expect(int i, int a, int b, int c, int d, int e, int f, int g, int h, int j) throws Problem {
            int t = tag(i); if (t != a && t != b && t != c && t != d && t != e && t != f && t != g && t != h && t != j)
                throw new Problem("constant pool type mismatch at index " + i);
        }
        String utf(int i) throws Problem { expect(i, 1); return (String)values[i]; }
        String cls(int i) throws Problem { expect(i, 7); return utf(first(i)); }
        Member member(int i) throws Problem {
            expect(i, 9, 10, 11); int nt = second(i);
            return new Member(cls(first(i)), utf(first(nt)), utf(second(nt)));
        }
        Member dynamic(int i) throws Problem {
            expect(i, 17, 18); int nt = second(i);
            return new Member("", utf(first(nt)), utf(second(nt)));
        }
        int first(int i) { return links[i] >>> 16; }
        int second(int i) { return links[i] & 0xffff; }
        void validate(int i) throws Problem {
            int t = tags[i];
            switch (t) {
                case -1, 1, 3, 4, 5, 6 -> { }
                case 7 -> className(utf(first(i)), true);
                case 8, 19, 20 -> utf(first(i));
                case 12 -> { utf(first(i)); utf(second(i)); }
                case 9, 10, 11 -> {
                    expect(first(i), 7); expect(second(i), 12);
                    Member m = member(i); memberName(m.name, t != 9); descriptor(m.descriptor, t != 9);
                }
                case 15 -> {
                    int k = first(i), ref = second(i);
                    require(k >= 1 && k <= 9, "invalid MethodHandle reference kind");
                    if (k <= 4) expect(ref, 9);
                    else if (k == 9) expect(ref, 11);
                    else if ((k == 6 || k == 7) && major >= 52) expect(ref, 10, 11);
                    else expect(ref, 10);
                    // The referenced entry may occur later; validate its name-and-type before reading it.
                    expect(first(ref), 7); expect(second(ref), 12);
                    Member m = member(ref);
                    if (k == 8) require(m.name.equals("<init>"), "newInvokeSpecial handle must name constructor");
                    else require(!m.name.equals("<init>") && !m.name.equals("<clinit>"), "invalid MethodHandle special name");
                }
                case 16 -> descriptor(utf(first(i)), true);
                case 17, 18 -> {
                    expect(second(i), 12); Member m = dynamic(i);
                    memberName(m.name, t == 18); descriptor(m.descriptor, t == 18);
                    require(!m.name.equals("<init>") && !m.name.equals("<clinit>"), "invalid dynamic special name");
                }
                default -> throw new Problem("unsupported constant pool structure");
            }
        }
    }

    static void className(String name, boolean allowArray) throws Problem {
        if (allowArray && name.startsWith("[")) { descriptor(name, false); return; }
        require(!name.isEmpty() && !name.startsWith("/") && !name.endsWith("/") && !name.contains("//"), "invalid internal class name");
        for (int i = 0; i < name.length(); i++) require(".;[".indexOf(name.charAt(i)) < 0, "invalid internal class name");
    }
    static void memberName(String name, boolean method) throws Problem {
        if (method && (name.equals("<init>") || name.equals("<clinit>"))) return;
        require(!name.isEmpty(), "empty member name");
        String forbidden = method ? ".;[/<>" : ".;[/";
        for (int i = 0; i < name.length(); i++) require(forbidden.indexOf(name.charAt(i)) < 0, "invalid member name");
    }
    static void descriptor(String text, boolean method) throws Problem {
        int[] p = {0};
        if (method) {
            require(!text.isEmpty() && text.charAt(p[0]++) == '(', "invalid method descriptor");
            int slots = 0;
            while (p[0] < text.length() && text.charAt(p[0]) != ')') {
                char first = text.charAt(p[0]); type(text, p, false); slots += first == 'J' || first == 'D' ? 2 : 1;
            }
            require(slots <= 255 && p[0] < text.length() && text.charAt(p[0]++) == ')', "invalid method parameter descriptor");
            type(text, p, true);
        } else type(text, p, false);
        require(p[0] == text.length(), "trailing descriptor bytes");
    }
    static void type(String text, int[] p, boolean allowVoid) throws Problem {
        require(p[0] < text.length(), "truncated descriptor");
        char c = text.charAt(p[0]++);
        if ("BCDFIJSZ".indexOf(c) >= 0 || c == 'V' && allowVoid) return;
        if (c == '[') {
            int dimensions = 1;
            while (p[0] < text.length() && text.charAt(p[0]) == '[') { dimensions++; p[0]++; }
            require(dimensions <= 255, "array descriptor exceeds 255 dimensions"); type(text, p, false); return;
        }
        if (c == 'L') {
            int end = text.indexOf(';', p[0]); require(end > p[0], "invalid object descriptor");
            className(text.substring(p[0], end), false); p[0] = end + 1; return;
        }
        throw new Problem("invalid descriptor type");
    }

    record Bootstrap(int handle, int[] arguments) {}
    record Pending(String method, String descriptor, int offset, String opcode, String kind, int cp,
                   Member target, String bootstrap, String handleKind, String dimensions, NavigableMap<Integer, Integer> lines) {}
    static final class Parser {
        final Reader in; final Data d;
        Pool cp;
        int major;
        boolean hasBootstraps;
        final List<Bootstrap> bootstraps = new ArrayList<>();
        final List<Pending> pending = new ArrayList<>();
        Parser(byte[] bytes, String entry, int release) { in = new Reader(bytes); d = new Data(bytes, entry, release); }
        Data parse() throws Exception {
            require(in.u4() == 0xcafebabeL, "invalid classfile magic");
            int minor = in.u2(); major = in.u2();
            require(major >= 45 && major <= 65, "unsupported classfile major " + major);
            require(major < 56 || minor == 0 || minor == 65535, "unsupported classfile minor " + minor);
            cp = new Pool(in, major);
            int access = in.u2(); d.name = cp.cls(in.u2()); className(d.name, false);
            int superIndex = in.u2(); String parent = superIndex == 0 ? "" : cp.cls(superIndex);
            if (!parent.isEmpty()) { className(parent, false); d.row("inheritance.csv", d.entry, d.name, "extends", parent); }
            List<String> interfaces = new ArrayList<>();
            int count = in.u2();
            for (int i = 0; i < count; i++) {
                String iface = cp.cls(in.u2()); className(iface, false); interfaces.add(iface);
                d.row("inheritance.csv", d.entry, d.name, (access & 0x0200) != 0 ? "extends_interface" : "implements", iface);
            }
            d.fields = in.u2(); Set<String> fieldKeys = new HashSet<>();
            for (int i = 0; i < d.fields; i++) field(fieldKeys);
            d.methods = in.u2(); Set<String> methodKeys = new HashSet<>();
            for (int i = 0; i < d.methods; i++) method(methodKeys);
            attributes(in, "class", null);
            in.done();
            for (int i = 1; i < cp.tags.length; i++) if (cp.tags[i] == 17 || cp.tags[i] == 18)
                require(cp.first(i) < bootstraps.size(), "dynamic entry has missing bootstrap index");
            emitBootstraps();
            for (Pending p : pending) {
                var line = p.lines.floorEntry(p.offset);
                d.row("references.csv", d.entry, d.name, p.method, p.descriptor, p.offset, p.opcode, p.kind, p.cp,
                        p.target.owner, p.target.name, p.target.descriptor, line == null ? "" : line.getValue(),
                        p.bootstrap, p.handleKind, p.dimensions);
                d.kinds.merge(p.kind, 1L, Long::sum);
            }
            d.row("classes.csv", d.entry, d.release, d.name, minor, major, hex(access), parent, String.join(";", interfaces),
                    sha(d.bytes), d.bytes.length, d.fields, d.methods, d.codeMethods, d.instructions, d.opaque);
            return d;
        }
        void field(Set<String> keys) throws Problem {
            int access = in.u2(); String name = cp.utf(in.u2()), desc = cp.utf(in.u2());
            memberName(name, false); descriptor(desc, false); require(keys.add(name + ":" + desc), "duplicate field");
            int n = in.u2(); String constant = "";
            for (int i = 0; i < n; i++) {
                String attr = cp.utf(in.u2()); Reader r = in.slice(in.u4());
                if (attr.equals("ConstantValue")) {
                    require(constant.isEmpty(), "duplicate ConstantValue attribute");
                    int index = r.u2(); cp.expect(index, 3, 4, 5, 6, 8); constant = constantKind(cp.tag(index));
                    int expected = switch (desc) { case "J" -> 5; case "F" -> 4; case "D" -> 6; case "Ljava/lang/String;" -> 8; default -> "BCISZ".contains(desc) ? 3 : -1; };
                    require(cp.tag(index) == expected, "ConstantValue descriptor mismatch");
                } else opaque(r);
                r.done();
            }
            d.row("fields.csv", d.entry, d.name, name, desc, hex(access), constant);
        }
        void method(Set<String> keys) throws Problem {
            int access = in.u2(); String name = cp.utf(in.u2()), desc = cp.utf(in.u2());
            memberName(name, true); descriptor(desc, true); require(keys.add(name + ":" + desc), "duplicate method");
            Method m = new Method(name, desc, access);
            attributes(in, "method", m);
            require(m.hasCode == ((access & (0x0100 | 0x0400)) == 0), "Code presence conflicts with native/abstract access");
            d.row("methods.csv", d.entry, d.name, name, desc, hex(access), m.hasCode,
                    m.hasCode ? m.maxStack : "", m.hasCode ? m.maxLocals : "", m.hasCode ? m.codeBytes : "",
                    m.instructions, m.lineCount, String.join(";", m.exceptions));
        }
        void attributes(Reader input, String context, Method method) throws Problem {
            int n = input.u2(); boolean exceptionsSeen = false;
            for (int i = 0; i < n; i++) {
                String attr = cp.utf(input.u2()); Reader r = input.slice(input.u4());
                if (attr.equals("Code")) {
                    require(context.equals("method") && !method.hasCode, "misplaced/duplicate Code attribute");
                    method.hasCode = true; d.codeMethods++; code(r, method);
                } else if (attr.equals("BootstrapMethods")) {
                    require(context.equals("class") && !hasBootstraps && major >= 51, "misplaced/duplicate BootstrapMethods attribute");
                    hasBootstraps = true; int size = r.u2();
                    for (int j = 0; j < size; j++) {
                        int handle = r.u2(); cp.expect(handle, 15);
                        require(cp.first(handle) == 6 || cp.first(handle) == 8, "invalid bootstrap MethodHandle kind");
                        int[] arguments = new int[r.u2()];
                        for (int k = 0; k < arguments.length; k++) { arguments[k] = r.u2(); cp.expect(arguments[k], 3, 4, 5, 6, 7, 8, 15, 16, 17); }
                        bootstraps.add(new Bootstrap(handle, arguments));
                    }
                } else if (attr.equals("Exceptions")) {
                    require(context.equals("method") && !exceptionsSeen, "misplaced/duplicate Exceptions attribute");
                    exceptionsSeen = true; int size = r.u2();
                    for (int j = 0; j < size; j++) {
                        String exception = cp.cls(r.u2()); className(exception, false); method.exceptions.add(exception);
                    }
                } else if (attr.equals("LineNumberTable") || attr.equals("ConstantValue")) {
                    throw new Problem("misplaced structured attribute");
                } else opaque(r);
                r.done();
            }
        }
        void opaque(Reader r) throws Problem { d.opaque++; r.skip(r.end - r.p); }
        void emitBootstraps() throws Problem {
            for (int i = 0; i < bootstraps.size(); i++) {
                Bootstrap b = bootstraps.get(i);
                linkage(i, "bootstrap_handle", "", b.handle);
                for (int j = 0; j < b.arguments.length; j++) linkage(i, "argument", j, b.arguments[j]);
            }
        }
        void linkage(int bsm, String role, Object argument, int index) throws Problem {
            int t = cp.tag(index); String kind = constantKind(t), handle = "", nested = "";
            Member target = new Member("", "", "");
            if (t == 15) { target = cp.member(cp.second(index)); handle = handleName(cp.first(index)); }
            else if (t == 7) target = typeTarget(cp.cls(index));
            else if (t == 16) target = new Member("", "", cp.utf(cp.first(index)));
            else if (t == 17) { target = cp.dynamic(index); nested = String.valueOf(cp.first(index)); }
            d.row("bootstrap-linkage.csv", d.entry, d.name, bsm, role, argument, index, kind, handle,
                    target.owner, target.name, target.descriptor, nested);
        }

        void code(Reader r, Method m) throws Problem {
            m.maxStack = r.u2(); m.maxLocals = r.u2(); long length = r.u4();
            require(argumentSlots(m.descriptor) + ((m.access & 8) == 0 ? 1 : 0) <= m.maxLocals, "parameters exceed max_locals");
            require(length > 0 && length <= 65535, "Code length outside 1..65535");
            Reader code = r.slice(length); m.codeBytes = (int)length;
            int start = code.p;
            BitSet boundaries = new BitSet(m.codeBytes);
            List<Integer> targets = new ArrayList<>();
            while (code.p < code.end) {
                int pc = code.p - start, op = code.u1();
                require(op < OPCODES.length, "reserved/unsupported opcode " + op + " at offset " + pc);
                String opcode = OPCODES[op]; boundaries.set(pc); m.instructions++; d.instructions++;
                d.opcodes.merge(opcode, 1L, Long::sum);
                switch (op) {
                    case 18, 19, 20 -> {
                        int index = op == 18 ? code.u1() : code.u2(), t = cp.tag(index);
                        cp.expect(index, 3, 4, 5, 6, 7, 8, 15, 16, 17);
                        boolean wide = t == 5 || t == 6 || t == 17 && (cp.dynamic(index).descriptor.equals("J") || cp.dynamic(index).descriptor.equals("D"));
                        require(wide == (op == 20), "ldc category mismatch");
                        if (t == 7) ref(m, pc, opcode, "class_literal", index, typeTarget(cp.cls(index)), "", "", "");
                        else if (t == 15) {
                            ref(m, pc, opcode, "method_handle_literal", index, cp.member(cp.second(index)), "", handleName(cp.first(index)), "");
                        } else if (t == 16) ref(m, pc, opcode, "method_type_literal", index, new Member("", "", cp.utf(cp.first(index))), "", "", "");
                        else if (t == 17) ref(m, pc, opcode, "dynamic_constant", index, cp.dynamic(index), String.valueOf(cp.first(index)), "", "");
                    }
                    case 178, 179, 180, 181 -> {
                        int index = code.u2(); cp.expect(index, 9);
                        ref(m, pc, opcode, op == 178 || op == 180 ? "field_read" : "field_write", index, cp.member(index), "", "", "");
                    }
                    case 182, 183, 184, 185 -> {
                        int index = code.u2();
                        if (op == 185) cp.expect(index, 11);
                        else if (op != 182 && major >= 52) cp.expect(index, 10, 11);
                        else cp.expect(index, 10);
                        Member target = cp.member(index);
                        require(!target.name.equals("<clinit>") && (!target.name.equals("<init>") || op == 183), "invalid invocation special name");
                        if (op == 185) {
                            int count = code.u1(); require(code.u1() == 0, "nonzero invokeinterface reserved operand");
                            require(count == argumentSlots(target.descriptor) + 1, "invokeinterface count mismatch");
                        }
                        ref(m, pc, opcode, "invoke", index, target, "", "", "");
                    }
                    case 186 -> {
                        require(major >= 51, "invokedynamic requires major 51");
                        int index = code.u2(); cp.expect(index, 18);
                        require(code.u2() == 0, "nonzero invokedynamic reserved operands");
                        ref(m, pc, opcode, "invoke_dynamic", index, cp.dynamic(index), String.valueOf(cp.first(index)), "", "");
                    }
                    case 187, 189, 192, 193, 197 -> {
                        int index = code.u2(); String owner = cp.cls(index), dimensions = "";
                        if (op == 187) require(!owner.startsWith("["), "new cannot target array type");
                        if (op == 197) {
                            int n = code.u1(), available = 0;
                            while (available < owner.length() && owner.charAt(available) == '[') available++;
                            require(n > 0 && n <= available, "invalid multianewarray dimensions"); dimensions = String.valueOf(n);
                        }
                        ref(m, pc, opcode, "type", index, typeTarget(owner), "", "", dimensions);
                    }
                    case 188 -> {
                        int atype = code.u1(); require(atype >= 4 && atype <= 11, "invalid newarray type");
                        String desc = "[" + "ZCFDBSIJ".charAt(atype - 4);
                        ref(m, pc, opcode, "primitive_array", 0, new Member(desc, "", desc), "", "", "1");
                    }
                    case 170, 171 -> {
                        while (((code.p - start) & 3) != 0) require(code.u1() == 0, "nonzero switch padding");
                        branch(targets, pc, code.s4(), m.codeBytes);
                        if (op == 170) {
                            int low = code.s4(), high = code.s4(); long n = (long)high - low + 1;
                            require(high >= low && n <= (code.end - code.p) / 4, "invalid/truncated tableswitch");
                            for (int j = 0; j < n; j++) branch(targets, pc, code.s4(), m.codeBytes);
                        } else {
                            int n = code.s4(); require(n >= 0 && n <= (code.end - code.p) / 8, "invalid/truncated lookupswitch");
                            int previous = 0;
                            for (int j = 0; j < n; j++) {
                                int key = code.s4(); require(j == 0 || key > previous, "unordered lookupswitch keys"); previous = key;
                                branch(targets, pc, code.s4(), m.codeBytes);
                            }
                        }
                    }
                    case 196 -> {
                        int modified = code.u1();
                        require(modified >= 21 && modified <= 25 || modified >= 54 && modified <= 58 || modified == 132 || modified == 169,
                                "invalid wide modified opcode");
                        local(code.u2(), localWidth(modified), m.maxLocals);
                        if (modified == 132) code.u2();
                        d.opcodes.merge("wide/" + OPCODES[modified], 1L, Long::sum);
                    }
                    case 21, 22, 23, 24, 25, 54, 55, 56, 57, 58, 169 -> local(code.u1(), localWidth(op), m.maxLocals);
                    case 132 -> { local(code.u1(), 1, m.maxLocals); code.u1(); }
                    case 153, 154, 155, 156, 157, 158, 159, 160, 161, 162, 163, 164, 165, 166, 167, 168, 198, 199 ->
                            branch(targets, pc, (short)code.u2(), m.codeBytes);
                    case 200, 201 -> branch(targets, pc, code.s4(), m.codeBytes);
                    case 16 -> code.u1();
                    case 17 -> code.u2();
                    default -> {
                        if (op >= 26 && op <= 45) local((op - 26) % 4, (op - 26) / 4 == 1 || (op - 26) / 4 == 3 ? 2 : 1, m.maxLocals);
                        if (op >= 59 && op <= 78) local((op - 59) % 4, (op - 59) / 4 == 1 || (op - 59) / 4 == 3 ? 2 : 1, m.maxLocals);
                    }
                }
            }
            code.done();
            for (int target : targets) require(boundaries.get(target), "branch target is not an instruction boundary");
            int handlers = r.u2();
            for (int i = 0; i < handlers; i++) {
                int from = r.u2(), to = r.u2(), handler = r.u2(), type = r.u2();
                require(from < to && boundaries.get(from) && (to == m.codeBytes || to < m.codeBytes && boundaries.get(to)) &&
                        handler < m.codeBytes && boundaries.get(handler), "invalid exception handler range");
                String catchType = type == 0 ? "" : cp.cls(type);
                if (!catchType.isEmpty()) className(catchType, false);
                d.row("exception-handlers.csv", d.entry, d.name, m.name, m.descriptor, from, to, handler, catchType);
            }
            int attrs = r.u2();
            for (int i = 0; i < attrs; i++) {
                String name = cp.utf(r.u2()); Reader a = r.slice(r.u4());
                if (name.equals("LineNumberTable")) {
                    int size = a.u2(); m.lineCount += size;
                    for (int j = 0; j < size; j++) {
                        int pc = a.u2(), line = a.u2();
                        require(pc < m.codeBytes && boundaries.get(pc), "invalid line number instruction offset");
                        m.lines.merge(pc, line, Math::min);
                    }
                } else {
                    require(!Set.of("Code", "BootstrapMethods", "ConstantValue", "Exceptions").contains(name), "misplaced Code sub-attribute");
                    opaque(a);
                }
                a.done();
            }
        }
        void ref(Method m, int pc, String opcode, String kind, int index, Member target, String bootstrap, String handle, String dimensions) {
            pending.add(new Pending(m.name, m.descriptor, pc, opcode, kind, index, target, bootstrap, handle, dimensions, m.lines));
        }
    }

    static final class Method {
        final String name, descriptor; final int access;
        boolean hasCode; int maxStack, maxLocals, codeBytes, instructions, lineCount;
        final List<String> exceptions = new ArrayList<>();
        final NavigableMap<Integer, Integer> lines = new TreeMap<>();
        Method(String name, String desc, int access) { this.name = name; descriptor = desc; this.access = access; }
    }
    static String hex(int access) { return String.format(Locale.ROOT, "0x%04x", access); }
    static Member typeTarget(String owner) { return new Member(owner, "", owner.startsWith("[") ? owner : "L" + owner + ";"); }
    static String constantKind(int tag) {
        return switch (tag) { case 3 -> "integer"; case 4 -> "float"; case 5 -> "long"; case 6 -> "double";
            case 7 -> "class"; case 8 -> "string_redacted"; case 15 -> "method_handle"; case 16 -> "method_type";
            case 17 -> "dynamic_constant"; default -> "unsupported"; };
    }
    static String handleName(int kind) {
        return switch (kind) { case 1 -> "getField"; case 2 -> "getStatic"; case 3 -> "putField"; case 4 -> "putStatic";
            case 5 -> "invokeVirtual"; case 6 -> "invokeStatic"; case 7 -> "invokeSpecial"; case 8 -> "newInvokeSpecial";
            case 9 -> "invokeInterface"; default -> "invalid"; };
    }

    static void branch(List<Integer> targets, int pc, int displacement, int length) throws Problem {
        long target = (long)pc + displacement;
        require(target >= 0 && target < length, "branch target outside Code"); targets.add((int)target);
    }
    static void local(int index, int width, int max) throws Problem { require(index + width <= max, "local variable operand outside max_locals"); }
    static int localWidth(int opcode) { return opcode == 22 || opcode == 24 || opcode == 55 || opcode == 57 ? 2 : 1; }
    static int argumentSlots(String descriptor) throws Problem {
        int[] p = {1}; int slots = 0;
        while (descriptor.charAt(p[0]) != ')') {
            char c = descriptor.charAt(p[0]); type(descriptor, p, false); slots += c == 'J' || c == 'D' ? 2 : 1;
        }
        return slots;
    }
    static final String[] OPCODES = ("""
            nop aconst_null iconst_m1 iconst_0 iconst_1 iconst_2 iconst_3 iconst_4 iconst_5 lconst_0 lconst_1
            fconst_0 fconst_1 fconst_2 dconst_0 dconst_1 bipush sipush ldc ldc_w ldc2_w
            iload lload fload dload aload iload_0 iload_1 iload_2 iload_3 lload_0 lload_1 lload_2 lload_3
            fload_0 fload_1 fload_2 fload_3 dload_0 dload_1 dload_2 dload_3 aload_0 aload_1 aload_2 aload_3
            iaload laload faload daload aaload baload caload saload istore lstore fstore dstore astore
            istore_0 istore_1 istore_2 istore_3 lstore_0 lstore_1 lstore_2 lstore_3 fstore_0 fstore_1 fstore_2 fstore_3
            dstore_0 dstore_1 dstore_2 dstore_3 astore_0 astore_1 astore_2 astore_3 iastore lastore fastore dastore aastore bastore castore sastore
            pop pop2 dup dup_x1 dup_x2 dup2 dup2_x1 dup2_x2 swap iadd ladd fadd dadd isub lsub fsub dsub imul lmul fmul dmul
            idiv ldiv fdiv ddiv irem lrem frem drem ineg lneg fneg dneg ishl lshl ishr lshr iushr lushr iand land ior lor ixor lxor
            iinc i2l i2f i2d l2i l2f l2d f2i f2l f2d d2i d2l d2f i2b i2c i2s lcmp fcmpl fcmpg dcmpl dcmpg
            ifeq ifne iflt ifge ifgt ifle if_icmpeq if_icmpne if_icmplt if_icmpge if_icmpgt if_icmple if_acmpeq if_acmpne goto jsr ret
            tableswitch lookupswitch ireturn lreturn freturn dreturn areturn return getstatic putstatic getfield putfield
            invokevirtual invokespecial invokestatic invokeinterface invokedynamic new newarray anewarray arraylength athrow checkcast instanceof
            monitorenter monitorexit wide multianewarray ifnull ifnonnull goto_w jsr_w
            """).trim().split("\\s+");

    static void selfTest(Path root) throws Exception {
        badCases = 0;
        Path work = owned(root, Path.of("build/deobfuscation/self-test/work"), "build/deobfuscation/self-test");
        Files.createDirectories(work);
        Path sources = work.resolve("src"), classes = work.resolve("classes");
        Files.createDirectories(sources); Files.createDirectories(classes);
        StringBuilder source = new StringBuilder("""
                package fixture;
                interface Marker { }
                interface Contract extends Marker { int value(); default long mix(long x, double y) { return x + (long)y; } }
                class Parent { protected int inherited = 7; public int parent() { return inherited; } }
                public class Fixture extends Parent implements Contract {
                    public static int shared; public int field;
                    public static final String HIDDEN = "PRIVATE_SENTINEL_4e8a\\0\\ud83d\\ude80";
                    public static final int INTEGER = 123456; public static final float FLOAT = 1.25f;
                    public static final long LONG = 1234567890123L; public static final double DOUBLE = 2.75;
                    public int value() { return field; }
                    public static void helper() { shared++; }
                    public Object exercise(Contract c, Object o) {
                        field = shared; shared = field; helper(); super.parent(); c.value(); c.mix(1L, 2.0); o.toString();
                        Runnable r = Fixture::helper; r.run();
                        Object a = new String[2]; Object b = new int[2]; Object d = new String[2][3];
                        Class<?> k = Fixture.class; String s = (String)o;
                        if (o instanceof String) return new String(s);
                        try { synchronized (this) { return c.value() > 0 ? a : b; } }
                        catch (RuntimeException e) { return d; }
                    }
                    public int dense(int i) { switch (i) { case 1: return 11; case 2: return 12; case 3: return 13; default: return -1; } }
                    public int sparse(int i) { switch (i) { case -100: return 1; case 900: return 2; default: return 0; } }
                    public int wide(int input) {
                """);
        for (int i = 0; i < 270; i++) source.append("int v").append(i).append(" = input + ").append(i).append(";\n");
        source.append("v269++; return ");
        for (int i = 0; i < 270; i++) source.append(i == 0 ? "" : " + ").append("v").append(i);
        source.append("; } }\n");
        Files.writeString(sources.resolve("Fixture.java"), source);
        Files.writeString(sources.resolve("module-info.java"), "module bytecode.fixture { exports fixture; }\n");
        var compiler = ToolProvider.getSystemJavaCompiler();
        require(compiler != null, "self-test requires a full JDK 21");
        int compiled = compiler.run(null, null, null, "--release", "21", "-g", "-encoding", "UTF-8", "-d", classes.toString(),
                sources.resolve("module-info.java").toString(), sources.resolve("Fixture.java").toString());
        require(compiled == 0, "fixture compilation failed");
        Map<String, byte[]> fixtureEntries = new TreeMap<>();
        try (var paths = Files.walk(classes)) {
            for (Path p : paths.filter(Files::isRegularFile).sorted().toList())
                fixtureEntries.put(classes.relativize(p).toString().replace('\\', '/'), Files.readAllBytes(p));
        }
        byte[] fixture = fixtureEntries.get("fixture/Fixture.class");
        Data data = new Parser(fixture, "fixture/Fixture.class", 0).parse();
        // Independent JDK disassembler oracle for instruction count and opcode widths.
        StringWriter disassembly = new StringWriter(), disassemblyErrors = new StringWriter();
        var javap = java.util.spi.ToolProvider.findFirst("javap").orElseThrow(() -> new Problem("JDK javap tool unavailable"));
        check(javap.run(new PrintWriter(disassembly), new PrintWriter(disassemblyErrors), "-c", "-p", classes.resolve("fixture/Fixture.class").toString()) == 0, "javap fixture disassembly");
        SortedMap<String, Long> oracle = new TreeMap<>();
        var matcher = java.util.regex.Pattern.compile("(?m)^\\s+\\d+:\\s+([a-z][a-z0-9_]*)\\b").matcher(disassembly.toString());
        while (matcher.find()) oracle.merge(matcher.group(1), 1L, Long::sum);
        check(oracle.values().stream().mapToLong(Long::longValue).sum() == data.instructions, "javap instruction count");
        for (var e : data.opcodes.entrySet()) {
            if (e.getKey().equals("wide")) continue;
            String key = e.getKey().startsWith("wide/") ? e.getKey().substring(5) + "_w" : e.getKey();
            check(oracle.getOrDefault(key, 0L).equals(e.getValue()), "javap opcode count " + key);
        }
        var codeMethods = data.rows.get("methods.csv").stream().filter(row -> row.get(5).equals("true")).toList();
        String[] blocks = disassembly.toString().split("(?m)^    Code:\\R");
        check(blocks.length == codeMethods.size() + 1, "javap method Code blocks");
        for (int i = 0; i < codeMethods.size(); i++) {
            Map<Integer, String> offsets = new HashMap<>();
            var sites = java.util.regex.Pattern.compile("(?m)^\\s+(\\d+):\\s+([a-z][a-z0-9_]*)\\b").matcher(blocks[i + 1]);
            while (sites.find()) offsets.put(Integer.parseInt(sites.group(1)), sites.group(2));
            var method = codeMethods.get(i);
            for (var ref : data.rows.get("references.csv")) if (ref.get(2).equals(method.get(2)) && ref.get(3).equals(method.get(3)))
                check(ref.get(5).equals(offsets.get(Integer.parseInt(ref.get(4)))), "javap reference instruction offset");
        }
        Set<Integer> tags = new HashSet<>();
        for (byte[] bytes : fixtureEntries.values()) {
            Reader reader = new Reader(bytes); reader.skip(8);
            for (int tag : new Pool(reader, 65).tags) if (tag > 0) tags.add(tag);
        }
        check(data.rows.get("inheritance.csv").stream().anyMatch(r -> r.get(3).equals("fixture/Parent")), "inheritance");
        check(data.rows.get("inheritance.csv").stream().anyMatch(r -> r.get(3).equals("fixture/Contract")), "interface");
        Data contract = new Parser(fixtureEntries.get("fixture/Contract.class"), "fixture/Contract.class", 0).parse();
        check(contract.rows.get("inheritance.csv").stream().anyMatch(r -> r.get(2).equals("extends_interface") && r.get(3).equals("fixture/Marker")), "interface inheritance");
        for (String op : List.of("getfield", "putfield", "getstatic", "putstatic", "invokevirtual", "invokespecial", "invokestatic",
                "invokeinterface", "invokedynamic", "new", "newarray", "anewarray", "multianewarray", "checkcast", "instanceof", "tableswitch", "lookupswitch", "wide/iinc", "wide/iload", "wide/istore"))
            check(data.opcodes.getOrDefault(op, 0L) > 0, "compiled opcode " + op);
        check(data.rows.get("references.csv").stream().anyMatch(r -> !r.get(11).isEmpty()), "LineNumberTable");
        check(!data.rows.get("exception-handlers.csv").isEmpty(), "exception handlers");
        check(data.rows.get("bootstrap-linkage.csv").stream().anyMatch(r -> r.get(3).equals("argument") && r.get(9).equals("helper")), "lambda implementation static linkage");
        check(data.rows.get("references.csv").stream().filter(r -> r.get(4).equals("0") && r.get(2).equals("exercise")).count() == 0,
                "non-reference instruction is not a CP reference");
        Probe probe = probe(null, true, true);
        Reader probeReader = new Reader(probe.bytes); probeReader.skip(8);
        Pool probePool = new Pool(probeReader, 65);
        for (int i = 1; i < probePool.tags.length; i++) {
            if (probePool.tags[i] > 0) tags.add(probePool.tags[i]);
            if (probePool.tags[i] == 8) check(probePool.utf(probePool.first(i)).equals("PRIVATE_SENTINEL_4e8a\u0000\ud83d\ude80"), "modified UTF-8 NUL/surrogate decoding");
        }
        check(tags.equals(Set.of(1, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 15, 16, 17, 18, 19, 20)), "all Java 21 CP tags");
        Data probeData = new Parser(probe.bytes, "Probe.class", 0).parse();
        check(probeData.rows.get("references.csv").stream().allMatch(row -> row.get(11).isEmpty()), "absent line table remains blank");
        for (String kind : List.of("class_literal", "method_handle_literal", "method_type_literal", "dynamic_constant", "invoke_dynamic"))
            check(probeData.kinds.containsKey(kind), "handcrafted " + kind);
        check(probeData.rows.get("references.csv").stream().noneMatch(r -> r.get(9).equals("unusedNeverCalled")), "unused CP member is not execution");
        check(probeData.rows.get("bootstrap-linkage.csv").stream().anyMatch(r -> r.get(6).equals("dynamic_constant")), "nested condy static linkage");
        fixtureEntries.put("Probe.class", probe.bytes);
        fixtureEntries.put("META-INF/versions/21/fixture/Fixture.class", fixture);
        fixtureEntries.put("META-INF/MANIFEST.MF", "Manifest-Version: 1.0\r\nMulti-Release: true\r\n\r\n".getBytes(StandardCharsets.UTF_8));
        fixtureEntries.put("ignored-resource.txt", "PRIVATE_RESOURCE_SENTINEL".getBytes(StandardCharsets.UTF_8));
        Path jar = work.resolve("fixtures.jar"); writeJar(jar, fixtureEntries, false);
        String before = sha(jar);
        Result a = index(jar, work.resolve("run-a"), new TreeSet<>());
        Result b = index(jar, work.resolve("run-b"), new TreeSet<>());
        check(a.failed == 0 && a.parsed == fixtureEntries.size() - 2 && a.selected == a.classEntries && a.skipped == 0, "default full coverage");
        check(a.versioned == 1 && a.selectedVersioned == 1 && a.multiReleaseManifest, "multi-release accounting");
        check(before.equals(sha(jar)), "read-only input hash");
        for (String file : HEADERS.keySet()) {
            check(Files.mismatch(work.resolve("run-a").resolve(file), work.resolve("run-b").resolve(file)) == -1, "deterministic " + file);
            String text = Files.readString(work.resolve("run-a").resolve(file));
            check(!text.contains("PRIVATE_SENTINEL") && !text.contains("PRIVATE_RESOURCE_SENTINEL"), "redaction " + file);
        }
        check(Files.mismatch(work.resolve("run-a/report.json"), work.resolve("run-b/report.json")) == -1, "deterministic report");
        Path reverse = work.resolve("reverse.jar"); writeJar(reverse, fixtureEntries, true);
        Result reordered = index(reverse, work.resolve("reordered"), new TreeSet<>());
        check(a.files.equals(reordered.files), "archive order independence of CSVs");
        Result filtered = index(jar, work.resolve("filtered"), new TreeSet<>(List.of("fixture/Fixture")));
        check(filtered.selected == 2 && filtered.parsed == 2 && filtered.skipped == a.selected - 2, "prefix and multi-release logical paths");
        // Four alignments for each variable-length switch instruction, followed by a valid branch target.
        for (boolean lookup : List.of(false, true)) for (int padding = 0; padding < 4; padding++) {
            ByteArrayOutputStream bytes = new ByteArrayOutputStream(); DataOutputStream out = new DataOutputStream(bytes);
            for (int i = 0; i < padding; i++) out.writeByte(0);
            int pc = bytes.size(); out.writeByte(lookup ? 171 : 170);
            while ((bytes.size() & 3) != 0) out.writeByte(0);
            int target = bytes.size() + (lookup ? 16 : 16);
            out.writeInt(target - pc);
            if (lookup) { out.writeInt(1); out.writeInt(99); out.writeInt(target - pc); }
            else { out.writeInt(0); out.writeInt(0); out.writeInt(target - pc); }
            out.writeByte(177);
            new Parser(probe(bytes.toByteArray(), false, false).bytes, "Switch.class", 0).parse();
        }
        // Boundary/error cases do not rely on javac emitting malformed structures.
        expectBad(new byte[]{0, 1, 2}, "truncated input");
        expectBad(Arrays.copyOf(probe.bytes, probe.bytes.length - 1), "truncated class attribute");
        byte[] badTag = probe.bytes.clone(); badTag[10] = 2; expectBad(badTag, "unsupported CP tag");
        byte[] badUtf = probe.bytes.clone(); badUtf[13] = 0; expectBad(badUtf, "invalid modified UTF-8");
        byte[] future = probe.bytes.clone(); future[7] = 66; expectBad(future, "unsupported version");
        expectBad(probe(new byte[]{(byte)202}, false, false).bytes, "reserved opcode");
        expectBad(probe(new byte[]{(byte)196, 0, 0, 0}, false, false).bytes, "invalid wide");
        expectBad(probe(new byte[]{(byte)196, 21, 1}, false, false).bytes, "truncated wide");
        expectBad(probe(new byte[]{(byte)167, 0, 1, (byte)177}, false, false).bytes, "branch into operand");
        expectBad(probe(new byte[]{(byte)170, 0}, false, false).bytes, "truncated tableswitch");
        expectBad(probe(new byte[]{(byte)171, 0, 0, 0, 0, 0, 0, 0, -1, -1, -1, -1}, false, false).bytes, "negative lookupswitch count");
        expectBad(probe(null, true, false).bytes, "missing bootstrap");
        expectBad(probe(new byte[]{(byte)196, 21, -1, -1, (byte)177}, false, false).bytes, "wide local outside max_locals");
        expectBad(probe(new byte[]{(byte)197, 0, 4, 1, (byte)177}, false, false).bytes, "multianewarray non-array operand");
        expectBad(probe(new byte[]{(byte)188, 3, (byte)177}, false, false).bytes, "invalid primitive array type");
        expectBad(probe(new byte[]{(byte)185, 0}, false, false).bytes, "truncated invocation");
        expectBad(Arrays.copyOf(probe.bytes, probe.bytes.length + 1), "trailing bytes");
        Map<String, byte[]> partialEntries = new TreeMap<>();
        partialEntries.put("Good.class", fixture); partialEntries.put("Truncated.class", Arrays.copyOf(probe.bytes, 20));
        Path partialJar = work.resolve("partial.jar"); writeJar(partialJar, partialEntries, false);
        Result partial = index(partialJar, work.resolve("partial"), new TreeSet<>());
        check(partial.failed == 1 && partial.parsed == 1 && partial.selected == 2 && !partial.json(BASE).contains("\"complete\": true"), "partial failure reporting");
        check(Files.readAllLines(work.resolve("partial/failures.csv")).size() == 2, "failure CSV");
        String summary = "{\"passed\": true, \"fixture_classes\": " + a.parsed + ", \"fixture_references\": " + a.references +
                ", \"fixture_instructions\": " + a.instructions + ", \"switch_alignment_cases\": 8, \"invalid_cases\": " + badCases +
                ", \"cp_tags_exercised\": " + tags.size() + ", \"javap_oracle\": true}\n";
        Files.writeString(work.resolve("self-test-result.json"), summary);
        System.out.println("SELF-TEST PASS " + summary.trim());
    }

    static void check(boolean ok, String label) throws Problem { require(ok, "self-test assertion: " + label); }
    static int badCases;
    static void expectBad(byte[] bytes, String label) throws Exception {
        try { new Parser(bytes, "Bad.class", 0).parse(); }
        catch (Problem expected) { badCases++; return; }
        throw new Problem("self-test accepted " + label);
    }
    static void writeJar(Path path, Map<String, byte[]> entries, boolean reverse) throws IOException {
        List<String> names = new ArrayList<>(entries.keySet()); if (reverse) Collections.reverse(names);
        try (ZipOutputStream zip = new ZipOutputStream(Files.newOutputStream(path))) {
            for (String name : names) {
                ZipEntry e = new ZipEntry(name); e.setTime(0); zip.putNextEntry(e); zip.write(entries.get(name)); zip.closeEntry();
            }
        }
    }

    // Small binary fixture builder: no external assembler, no target code execution.
    static final class FixturePool {
        final List<byte[]> entries = new ArrayList<>();
        int add(int tag, int... values) throws IOException {
            ByteArrayOutputStream b = new ByteArrayOutputStream(); DataOutputStream o = new DataOutputStream(b); o.writeByte(tag);
            for (int i = 0; i < values.length; i++) { if (tag == 15 && i == 0) o.writeByte(values[i]); else o.writeShort(values[i]); }
            entries.add(b.toByteArray()); return entries.size();
        }
        int utf(String s) throws IOException {
            ByteArrayOutputStream b = new ByteArrayOutputStream(); DataOutputStream o = new DataOutputStream(b); o.writeByte(1); o.writeUTF(s);
            entries.add(b.toByteArray()); return entries.size();
        }
        int cls(String s) throws IOException { return add(7, utf(s)); }
        int nt(String name, String desc) throws IOException { return add(12, utf(name), utf(desc)); }
        void write(DataOutputStream out) throws IOException {
            out.writeShort(entries.size() + 1); for (byte[] e : entries) out.write(e);
        }
    }
    record Probe(byte[] bytes) {}
    static Probe probe(byte[] explicitCode, boolean dynamic, boolean bootstrap) throws IOException {
        FixturePool p = new FixturePool();
        int self = p.cls("Probe"), parent = p.cls("java/lang/Object"), methodName = p.utf("test"), methodDesc = p.utf("()V");
        int codeName = p.utf("Code"), bootstrapName = p.utf("BootstrapMethods");
        int methodRef = p.add(10, parent, p.nt("toString", "()Ljava/lang/String;"));
        int handle = p.add(15, 5, methodRef), methodType = p.add(16, p.utf("()Ljava/lang/String;"));
        int bsmOwner = p.cls("java/lang/invoke/ConstantBootstraps");
        int bsmRef = p.add(10, bsmOwner, p.nt("nullConstant", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;"));
        int bsmHandle = p.add(15, 6, bsmRef);
        int condy = dynamic || bootstrap ? p.add(17, 0, p.nt("constant", "Ljava/lang/Object;")) : 0;
        int longCondy = dynamic || bootstrap ? p.add(17, 0, p.nt("wideConstant", "J")) : 0;
        int indy = dynamic || bootstrap ? p.add(18, 0, p.nt("run", "()V")) : 0;
        p.add(10, self, p.nt("unusedNeverCalled", "()V"));
        int secret = p.add(8, p.utf("PRIVATE_SENTINEL_4e8a\u0000\ud83d\ude80"));
        ByteArrayOutputStream codeBytes = new ByteArrayOutputStream(); DataOutputStream code = new DataOutputStream(codeBytes);
        if (explicitCode != null) code.write(explicitCode);
        else {
            for (int i : new int[]{self, handle, methodType, secret}) { code.writeByte(18); code.writeByte(i); code.writeByte(87); }
            if (dynamic) {
                code.writeByte(19); code.writeShort(condy); code.writeByte(87);
                code.writeByte(20); code.writeShort(longCondy); code.writeByte(88);
                code.writeByte(186); code.writeShort(indy); code.writeShort(0);
            }
            code.writeByte(177);
        }
        ByteArrayOutputStream bytes = new ByteArrayOutputStream(); DataOutputStream out = new DataOutputStream(bytes);
        out.writeInt(0xcafebabe); out.writeShort(0); out.writeShort(65); p.write(out);
        out.writeShort(0x21); out.writeShort(self); out.writeShort(parent); out.writeShort(0); out.writeShort(0); out.writeShort(1);
        out.writeShort(0x9); out.writeShort(methodName); out.writeShort(methodDesc); out.writeShort(1);
        out.writeShort(codeName); out.writeInt(12 + codeBytes.size()); out.writeShort(8); out.writeShort(300);
        out.writeInt(codeBytes.size()); out.write(codeBytes.toByteArray()); out.writeShort(0); out.writeShort(0);
        out.writeShort(bootstrap ? 1 : 0);
        if (bootstrap) {
            out.writeShort(bootstrapName); out.writeInt(12); out.writeShort(1); out.writeShort(bsmHandle);
            out.writeShort(3); out.writeShort(handle); out.writeShort(secret); out.writeShort(condy);
        }
        return new Probe(bytes.toByteArray());
    }
}
