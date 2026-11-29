import com.sun.source.tree.*;
import com.sun.source.util.*;
import java.io.IOException;
import java.net.URI;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;
import java.util.stream.Collectors;
import javax.tools.*;

/** Full JDK 21 source launcher: input code is only parsed, never attributed or executed. */
public final class HudOffsetIndex {
    static final String BASE = "com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.";
    static final String ANCHOR = BASE + "ICOIIRIRRICCHHCCHRIHCHIROCOOHO";
    static final String ENUM_SOURCE = ANCHOR.replace('.', '/') + ".java";
    static final Path OUTPUT = Path.of("docs/generated/hud-offsets");
    static final String AUDIT_OUTPUT_PROPERTY = "renderhud.audit.output-root";
    static final String HELP = """
            HudOffsetIndex (project's full JDK 21; public compiler APIs; no dependencies)
              java tools/deobfuscation/HudOffsetIndex.java --self-test
              java tools/deobfuscation/HudOffsetIndex.java --source-root ../decompiled/render-complete/readable --module-traces docs/generated/native-module-traces.csv --output docs/generated/hud-offsets
            Run from the fabric-mod project root. All three extraction options required.
            All discovered Java files are parse-attempted; facts are limited to exact trace
            top-level classes and lexical descendants. No analyze/generate or execution.
            Sources and trace CSV are read-only. Output must be docs/generated/hud-offsets.
            Exit 0 includes recorded syntax/read/scan failures; exit 2 is CLI/I/O failure.
            """;

    static Map<String, Object> obj(Object... pairs) {
        Map<String, Object> m = new LinkedHashMap<>();
        for (int i = 0; i < pairs.length; i += 2) m.put((String)pairs[i], pairs[i + 1]);
        return m;
    }
    static String portable(Path p) { return p.toString().replace('\\', '/'); }
    static String simple(String s) { return s.substring(s.lastIndexOf('.') + 1); }
    static String hash(byte[] bytes) {
        try { return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes)); }
        catch (java.security.NoSuchAlgorithmException e) { throw new AssertionError(e); }
    }
    static String utf8(byte[] b) throws IOException { return StandardCharsets.UTF_8.newDecoder().decode(ByteBuffer.wrap(b)).toString(); }
    static boolean ident(String s) { return s.matches("[A-Za-z_$][A-Za-z0-9_$]*"); }
    static boolean qualified(String s) { return Arrays.stream(s.split("\\.", -1)).allMatch(HudOffsetIndex::ident); }
    static final class Module {
        final String id;
        final List<Candidate> candidates = new ArrayList<>();
        Module(String id) { this.id = id; }
    }
    static final class Candidate {
        final String source, name, traceStatus;
        final List<String> classIds = new ArrayList<>();
        Candidate(String source, String name, String status) { this.source = source; this.name = name; this.traceStatus = status; }
    }
    record Traces(List<Module> modules, String sha256, int rows) {}
    static final class Index {
        final Traces traces;
        final Map<String, List<Map<String, Object>>> tables = new LinkedHashMap<>();
        final Map<String, String> before = new TreeMap<>();
        final Map<String, Set<String>> declarations = new TreeMap<>();
        final List<String> anchorConstants = new ArrayList<>();
        final List<Map<String, Object>> anchorDeclarations = new ArrayList<>();
        final List<AnchorUse> anchorUses = new ArrayList<>();
        final List<TypeUse> typeUses = new ArrayList<>();
        Index(Traces t) {
            traces = t;
            for (String name : List.of("placement-candidates", "raw-field-facts", "constructor-facts", "render-numeric-facts", "render-call-sites",
                    "module-coverage", "source-coverage", "diagnostics", "class-declarations", "method-coverage"))
                tables.put(name, new ArrayList<>());
        }
        List<Map<String, Object>> table(String name) { return tables.get(name); }
        void add(String name, Map<String, Object> row) { table(name).add(row); }
    }
    record AnchorUse(Map<String, Object> row, String qualifier, String constant, Unit unit, String owner) {}
    record TypeUse(Map<String, Object> row, String type, Unit unit, String owner) {}
    record Import(String name, boolean isStatic) {}
    record Unit(String source, String pkg, List<Import> imports) {}

    public static void main(String[] args) {
        try {
            if (Runtime.version().feature() != 21 || ToolProvider.getSystemJavaCompiler() == null)
                throw new IllegalArgumentException("Use the project's full JDK 21");
            if (args.length == 1 && args[0].equals("--help")) { System.out.print(HELP); return; }
            project();
            if (args.length == 1 && args[0].equals("--self-test")) { selfTest(); return; }
            Map<String, String> cli = arguments(args);
            Path root = noLinks(Path.of(cli.get("--source-root")));
            Path traces = noLinks(Path.of(cli.get("--module-traces")));
            if (!Files.isDirectory(root) || !Files.isRegularFile(traces) || traces.startsWith(root))
                throw new IllegalArgumentException("Expected distinct source directory and trace CSV");
            List<Path> sources = sources(root);
            Path output = guardOutput(Path.of(cli.get("--output")), root, traces, sources);
            byte[] bytes = Files.readAllBytes(traces);
            Index index = extract(root, sources, traces(utf8(bytes), hash(bytes)));
            if (!hash(Files.readAllBytes(traces)).equals(index.traces.sha256))
                throw new IllegalArgumentException("Trace CSV changed during extraction");
            verifyPreservation(index, root, sources);
            // Recheck aliases immediately before writes. Each destination is atomically replaced.
            guardOutput(output, root, traces, sources);
            Map<String, String> artifacts = artifacts(index);
            writeArtifacts(output, artifacts);
            System.out.println("SUMMARY " + json(stats(index)));
            for (var e : artifacts.entrySet())
                System.out.println(e.getKey() + " bytes=" + e.getValue().getBytes(StandardCharsets.UTF_8).length
                        + " sha256=" + hash(e.getValue().getBytes(StandardCharsets.UTF_8)));
        } catch (IOException | IllegalArgumentException e) {
            // No raw compiler messages, source payloads, or machine-specific paths.
            System.err.println("ERROR " + (e instanceof IllegalArgumentException ? e.getMessage() : "Input/output operation failed"));
            System.exit(2);
        }
    }
    static void project() throws IOException {
        if (!Files.isRegularFile(Path.of("tools/deobfuscation/HudOffsetIndex.java"))
                || !Files.readString(Path.of(".java-version"), StandardCharsets.UTF_8).strip().equals("21.0.11"))
            throw new IllegalArgumentException("Run from project root with its existing JDK 21.0.11 pin");
    }
    static Map<String, String> arguments(String[] args) {
        Set<String> required = Set.of("--source-root", "--module-traces", "--output");
        Map<String, String> result = new TreeMap<>();
        for (int i = 0; i < args.length; i += 2) {
            if (!required.contains(args[i]) || i + 1 == args.length || args[i + 1].isBlank() || args[i + 1].startsWith("--"))
                throw new IllegalArgumentException("Unknown/incomplete arguments; use --help");
            if (result.putIfAbsent(args[i], args[i + 1]) != null) throw new IllegalArgumentException("Duplicate argument");
        }
        if (!result.keySet().equals(required)) throw new IllegalArgumentException("All three extraction arguments required");
        return result;
    }
    static Path noLinks(Path path) throws IOException {
        Path p = path.toAbsolutePath().normalize();
        for (Path a = p; a != null; a = a.getParent()) {
            if (Files.isSymbolicLink(a)) throw new IllegalArgumentException("Symlink/redirection is unsupported");
            if (Files.exists(a, LinkOption.NOFOLLOW_LINKS) && !a.toRealPath().equals(a))
                throw new IllegalArgumentException("Redirected path is unsupported");
        }
        return p;
    }
    static List<Path> sources(Path root) throws IOException {
        try (var walk = Files.walk(root)) {
            List<Path> entries = walk.sorted(Comparator.comparing(p -> portable(root.relativize(p)))).toList();
            for (Path p : entries) noLinks(p);
            List<Path> files = entries.stream().filter(p -> Files.isRegularFile(p, LinkOption.NOFOLLOW_LINKS)
                    && p.toString().endsWith(".java")).toList();
            if (files.isEmpty()) throw new IllegalArgumentException("No Java sources");
            return files;
        }
    }
    static boolean same(Path a, Path b) throws IOException { return Files.exists(a) && Files.exists(b) && Files.isSameFile(a, b); }
    static Path guardOutput(Path requested, Path root, Path traces, List<Path> sources) throws IOException {
        Path output = noLinks(requested), expected = noLinks(OUTPUT);
        if (!(output.equals(expected) || auditOutput(output)) || output.startsWith(root) || root.startsWith(output) || traces.startsWith(output))
            throw new IllegalArgumentException("Output must be isolated docs/generated/hud-offsets or audit run output");
        if (Files.exists(output) && !Files.isDirectory(output)) throw new IllegalArgumentException("Output is not a directory");
        List<Path> inputs = new ArrayList<>(sources);
        inputs.add(traces); inputs.add(Path.of("tools/deobfuscation/HudOffsetIndex.java")); inputs.add(Path.of(".java-version"));
        guardDestinations(output, inputs);
        return output;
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
    static void guardDestinations(Path output, List<Path> inputs) throws IOException {
        List<Path> destinations = new ArrayList<>();
        if (Files.exists(output)) {
            try (var walk = Files.walk(output)) {
                for (Path p : walk.toList()) {
                    noLinks(p);
                    if (Files.isRegularFile(p)) {
                        for (Path input : inputs) if (same(p, input)) throw new IllegalArgumentException("Output aliases an input");
                        for (Path prior : destinations) if (same(p, prior)) throw new IllegalArgumentException("Aliased output files");
                        destinations.add(p);
                    }
                }
            }
        }
    }
    static void writeArtifacts(Path output, Map<String, String> artifacts) throws IOException {
        Files.createDirectories(output);
        for (var e : artifacts.entrySet()) {
            Path dest = output.resolve(e.getKey()), tmp = output.resolve("." + e.getKey() + ".tmp");
            try {
                Files.writeString(tmp, e.getValue(), StandardCharsets.UTF_8, StandardOpenOption.CREATE_NEW);
            } catch (FileAlreadyExistsException ex) { throw new IllegalArgumentException("Temporary output already exists"); }
            try {
                Files.move(tmp, dest, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException ex) {
                Files.move(tmp, dest, StandardCopyOption.REPLACE_EXISTING);
            } finally { Files.deleteIfExists(tmp); }
        }
    }

    // Strict RFC-4180-style CSV, with LF or CRLF records and embedded newlines.
    static List<List<String>> csvRows(String text) {
        if (text.startsWith("\ufeff")) text = text.substring(1);
        List<List<String>> rows = new ArrayList<>(); List<String> row = new ArrayList<>();
        StringBuilder cell = new StringBuilder(); boolean quoted = false, closed = false, started = false;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (quoted) {
                if (c == '"' && i + 1 < text.length() && text.charAt(i + 1) == '"') { cell.append('"'); i++; }
                else if (c == '"') { quoted = false; closed = true; }
                else cell.append(c);
            } else if (c == ',' || c == '\r' || c == '\n') {
                row.add(cell.toString()); cell.setLength(0); closed = false; started = false;
                if (c != ',') { rows.add(row); row = new ArrayList<>(); if (c == '\r' && i + 1 < text.length() && text.charAt(i + 1) == '\n') i++; }
            } else if (c == '"' && !started && !closed) { quoted = true; started = true; }
            else {
                if (closed || c == '"') throw new IllegalArgumentException("Malformed trace CSV quoting");
                cell.append(c); started = true;
            }
        }
        if (quoted) throw new IllegalArgumentException("Unclosed trace CSV quote");
        if (!row.isEmpty() || started || closed) { row.add(cell.toString()); rows.add(row); }
        return rows;
    }
    static Traces traces(String text, String digest) {
        List<List<String>> rows = csvRows(text);
        if (rows.size() < 2) throw new IllegalArgumentException("Empty module trace CSV");
        List<String> header = rows.getFirst();
        if (new HashSet<>(header).size() != header.size() || !header.containsAll(List.of("moduleId", "status", "candidateClass", "source")))
            throw new IllegalArgumentException("Missing/duplicate trace columns");
        Map<String, Module> modules = new TreeMap<>(); Set<String> seen = new HashSet<>();
        for (List<String> row : rows.subList(1, rows.size())) {
            if (row.size() != header.size()) throw new IllegalArgumentException("Trace CSV width mismatch");
            String id = row.get(header.indexOf("moduleId")), source = row.get(header.indexOf("source"));
            String name = row.get(header.indexOf("candidateClass")), status = row.get(header.indexOf("status"));
            if (!id.matches("[A-Za-z0-9][A-Za-z0-9_.-]{0,127}") || !status.matches("[A-Z_]+"))
                throw new IllegalArgumentException("Unsupported trace identity");
            Module m = modules.computeIfAbsent(id, Module::new);
            if (source.isEmpty() != name.isEmpty()) throw new IllegalArgumentException("Incomplete candidate identity");
            if (!seen.add(id + "\0" + source + "\0" + name)) throw new IllegalArgumentException("Duplicate trace row");
            if (!source.isEmpty()) {
                if (!qualified(name) || !name.startsWith("com.moonsworth.") || !source.endsWith(".java")
                        || source.contains("\\") || source.startsWith("/") || source.contains(":")
                        || Arrays.stream(source.split("/", -1)).anyMatch(s -> s.isEmpty() || s.equals(".") || s.equals(".."))
                        || !source.substring(0, source.length() - 5).replace('/', '.').equals(name))
                    throw new IllegalArgumentException("Candidate must have an exact top-level source path");
                m.candidates.add(new Candidate(source, name, status));
            }
        }
        for (Module m : modules.values()) m.candidates.sort(Comparator.comparing(c -> c.source));
        return new Traces(new ArrayList<>(modules.values()), digest, rows.size() - 1);
    }

    static Index extract(Path root, List<Path> files, Traces traces) throws IOException {
        Index index = new Index(traces);
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        try (StandardJavaFileManager fm = compiler.getStandardFileManager(null, Locale.ROOT, StandardCharsets.UTF_8)) {
            // Enum first establishes the actual allowlist. Coverage is sorted below.
            List<Path> order = new ArrayList<>(files);
            order.sort(Comparator.comparing((Path p) -> !portable(root.relativize(p)).equals(ENUM_SOURCE))
                    .thenComparing(p -> portable(root.relativize(p))));
            for (Path file : order) {
                String source = portable(root.relativize(file));
                Map<String, Object> coverage = obj("source", source, "sha256Before", null, "sha256After", null,
                        "preservation", "UNVERIFIED", "bytes", 0, "parseAttempted", false, "treeReturned", false,
                        "scanCompleted", false, "status", "READ_FAILED", "classDeclarations", 0, "ownedClasses", 0,
                        "errorDiagnostics", 0, "diagnosticCount", 0);
                index.add("source-coverage", coverage);
                try {
                    byte[] bytes = Files.readAllBytes(file);
                    String digest = hash(bytes); index.before.put(source, digest);
                    coverage.put("sha256Before", digest); coverage.put("bytes", bytes.length);
                    String text = utf8(bytes);
                    parse(compiler, fm, index, source, text, coverage);
                } catch (IOException e) {
                    diagnostic(index, source, "ERROR", "input.read.or.utf8", -1, -1, -1, -1);
                    coverage.put("errorDiagnostics", 1); coverage.put("diagnosticCount", 1);
                }
            }
        }
        resolveUses(index);
        moduleCoverage(index);
        for (var rows : index.tables.values()) rows.sort(Comparator
                .comparing((Map<String, Object> r) -> String.valueOf(r.getOrDefault("source", "")))
                .thenComparingLong(r -> ((Number)r.getOrDefault("start", -1L)).longValue())
                .thenComparing(r -> String.valueOf(r.getOrDefault("id", r.getOrDefault("moduleId", "")))));
        return index;
    }
    static void diagnostic(Index index, String source, String kind, String code, long start, long end, long line, long column) {
        index.add("diagnostics", obj("source", source, "kind", kind, "code", code,
                "start", start, "end", end, "line", line, "column", column,
                "evidence", "PARSE_ONLY_DIAGNOSTIC_RAW_MESSAGE_OMITTED"));
    }
    static void parse(JavaCompiler compiler, StandardJavaFileManager fm, Index index, String source, String text,
                      Map<String, Object> coverage) {
        DiagnosticCollector<JavaFileObject> collector = new DiagnosticCollector<>();
        JavaFileObject input = new SimpleJavaFileObject(URI.create("string:///Input.java"), JavaFileObject.Kind.SOURCE) {
            @Override public CharSequence getCharContent(boolean ignoreEncodingErrors) { return text; }
        };
        coverage.put("parseAttempted", true);
        try {
            JavacTask task = (JavacTask)compiler.getTask(null, fm, collector,
                    List.of("--release", "21", "-proc:none", "-Xmaxerrs", "100000", "-Xmaxwarns", "100000"), null, List.of(input));
            for (CompilationUnitTree tree : task.parse()) {
                coverage.put("treeReturned", true);
                SourcePositions positions = Trees.instance(task).getSourcePositions();
                new Scanner(index, tree, positions, source, text, coverage).scan(tree, null);
                coverage.put("scanCompleted", true);
            }
            coverage.put("status", "PARSED");
        } catch (IOException | RuntimeException | StackOverflowError ex) {
            coverage.put("status", "PARSE_OR_SCAN_FAILED");
            diagnostic(index, source, "ERROR", "parser.or.scanner.failure", -1, -1, -1, -1);
        }
        long errors = 0;
        for (Diagnostic<? extends JavaFileObject> d : collector.getDiagnostics()) {
            if (d.getKind() == Diagnostic.Kind.ERROR) errors++;
            diagnostic(index, source, d.getKind().name(), d.getCode(), d.getStartPosition(), d.getEndPosition(), d.getLineNumber(), d.getColumnNumber());
        }
        boolean failed = coverage.get("status").equals("PARSE_OR_SCAN_FAILED");
        coverage.put("errorDiagnostics", errors + (failed ? 1 : 0));
        coverage.put("diagnosticCount", collector.getDiagnostics().size() + (failed ? 1 : 0));
        if (errors > 0 && coverage.get("status").equals("PARSED")) coverage.put("status", "PARSED_WITH_ERRORS");
    }
    static void verifyPreservation(Index index, Path root, List<Path> files) throws IOException {
        if (!sources(root).equals(files)) throw new IllegalArgumentException("Source file roster changed during extraction");
        for (Map<String, Object> row : index.table("source-coverage")) {
            String source = (String)row.get("source");
            try {
                String after = hash(Files.readAllBytes(root.resolve(source))); row.put("sha256After", after);
                if (row.get("sha256Before") == null) row.put("preservation", "BEFORE_HASH_UNAVAILABLE");
                else if (!after.equals(row.get("sha256Before"))) throw new IllegalArgumentException("Source changed during extraction");
                else row.put("preservation", "UNCHANGED");
            } catch (IOException e) { row.put("preservation", "AFTER_HASH_UNAVAILABLE"); }
        }
    }

    static final class ClassContext {
        final String id, name;
        final List<String> modules;
        final Set<String> fields = new HashSet<>();
        ClassContext(String id, String name, List<String> modules) { this.id = id; this.name = name; this.modules = modules; }
    }
    static final class MethodContext {
        final String id, name;
        final long start, line, endLine;
        final List<String> callIds = new ArrayList<>();
        MethodContext(String id, String name, long start, long line, long endLine) {
            this.id = id; this.name = name; this.start = start; this.line = line; this.endLine = endLine;
        }
    }
    static final class Scanner extends TreePathScanner<Void, Void> {
        final Index index; final CompilationUnitTree tree; final SourcePositions positions;
        final String text; final Unit unit; final Map<String, Object> coverage;
        ClassContext owner; MethodContext method; String initializer = ""; int lambdaDepth;
        Scanner(Index index, CompilationUnitTree tree, SourcePositions positions, String source, String text, Map<String, Object> coverage) {
            this.index = index; this.tree = tree; this.positions = positions; this.text = text; this.coverage = coverage;
            List<Import> imports = new ArrayList<>();
            for (ImportTree t : tree.getImports()) imports.add(new Import(t.getQualifiedIdentifier().toString(), t.isStatic()));
            unit = new Unit(source, tree.getPackageName() == null ? "" : tree.getPackageName().toString(), imports);
        }
        long start(Tree t) { return t == null ? -1 : positions.getStartPosition(tree, t); }
        long end(Tree t) { return t == null ? -1 : positions.getEndPosition(tree, t); }
        long line(long p) { return p < 0 ? -1 : tree.getLineMap().getLineNumber(p); }
        long column(long p) { return p < 0 ? -1 : tree.getLineMap().getColumnNumber(p); }
        Map<String, Object> range(Tree t) {
            long s = start(t), e = end(t);
            return obj("start", s, "end", e, "line", line(s), "column", column(s),
                    "endLine", line(e > s ? e - 1 : e), "endColumn", column(e > s ? e - 1 : e),
                    "rangeStatus", s >= 0 && e >= s && e <= text.length() ? "AVAILABLE" : "UNAVAILABLE_RECOVERED_TREE");
        }
        String raw(Tree t) {
            long s = start(t), e = end(t);
            return s >= 0 && e >= s && e <= text.length() ? text.substring((int)s, (int)e) : "<unavailable-range>";
        }
        Map<String, Object> expression(Tree t) {
            Map<String, Object> r = range(t); String raw = raw(t), clean = redact(raw);
            r.put("kind", t == null ? "ABSENT" : t.getKind().name()); r.put("expression", clean);
            r.put("exact", raw.equals(clean) && !raw.equals("<unavailable-range>")); r.put("valueStatus", valueStatus(t));
            return r;
        }
        Map<String, Object> fact(String kind, Tree t) {
            Map<String, Object> r = obj("id", unit.source + ":" + start(t) + ":" + kind,
                    "moduleIds", owner == null ? List.of() : owner.modules, "source", unit.source,
                    "ownerId", owner == null ? "" : owner.id, "owner", owner == null ? "" : owner.name,
                    "methodId", method == null ? "" : method.id, "method", method == null ? initializer : method.name,
                    "methodLine", method == null ? -1 : method.line, "methodEndLine", method == null ? -1 : method.endLine,
                    "kind", kind, "inLambda", lambdaDepth > 0, "runtimeOwnershipProven", false);
            r.putAll(range(t)); return r;
        }
        void placement(Map<String, Object> r, String evidence) {
            r.put("evidence", evidence); r.put("interpretation", "SOURCE_CANDIDATE_ONLY_NO_OFFSET_EVALUATION");
            r.put("factFamily", r.get("kind").toString().startsWith("RAW_FIELD_") ? "RAW_FIELD_SYNTAX_NO_PLACEMENT_MEANING"
                    : "PLACEMENT_RELATED_SYNTAX_UNPROVEN");
            index.add(r.get("kind").toString().startsWith("RAW_FIELD_") ? "raw-field-facts" : "placement-candidates", r);
        }
        boolean owned() { return owner != null && !owner.modules.isEmpty(); }
        @Override public Void visitImport(ImportTree node, Void p) { return null; }
        @Override public Void visitClass(ClassTree node, Void p) {
            ClassContext prior = owner; MethodContext priorMethod = method; String priorInit = initializer; int priorLambda = lambdaDepth;
            boolean top = getCurrentPath().getParentPath().getLeaf() instanceof CompilationUnitTree;
            String local = node.getSimpleName().toString();
            boolean member = !top && getCurrentPath().getParentPath().getLeaf() instanceof ClassTree;
            if (local.isEmpty()) local = "<anonymous@" + start(node) + ">";
            else if (!top && !member) local += "<local@" + start(node) + ">";
            String name = top ? (unit.pkg.isEmpty() ? local : unit.pkg + "." + local) : prior.name + "." + local;
            List<String> modules = prior == null ? new ArrayList<>() : prior.modules;
            String classId = unit.source + ":" + start(node);
            if (top) {
                for (Module m : index.traces.modules) for (Candidate c : m.candidates)
                    if (c.source.equals(unit.source) && c.name.equals(name)) { modules.add(m.id); c.classIds.add(classId); }
            }
            owner = new ClassContext(classId, name, List.copyOf(modules)); method = null; initializer = "<class-initializer>"; lambdaDepth = 0;
            for (Tree t : node.getMembers()) if (t instanceof VariableTree v) owner.fields.add(v.getName().toString());
            Map<String, Object> decl = fact("CLASS_DECLARATION", node);
            decl.put("parentClassId", prior == null ? "" : prior.id); decl.put("topLevel", top);
            decl.put("classKind", node.getKind().name()); decl.put("superclass", node.getExtendsClause() == null ? "" : redact(raw(node.getExtendsClause())));
            decl.put("interfaces", node.getImplementsClause().stream().map(t -> redact(raw(t))).toList());
            decl.put("association", owned() ? top ? "EXACT_TRACE_TOP_LEVEL" : "LEXICAL_DESCENDANT" : "UNASSOCIATED");
            index.add("class-declarations", decl);
            index.declarations.computeIfAbsent(name, k -> new TreeSet<>()).add(classId);
            coverage.put("classDeclarations", ((Number)coverage.get("classDeclarations")).intValue() + 1);
            if (owned()) coverage.put("ownedClasses", ((Number)coverage.get("ownedClasses")).intValue() + 1);
            if (top && unit.source.equals(ENUM_SOURCE) && name.equals(ANCHOR) && node.getKind() == Tree.Kind.ENUM) {
                for (Tree t : node.getMembers())
                    if (t instanceof VariableTree v && v.getInitializer() instanceof NewClassTree
                            && v.getType() != null && v.getType().toString().equals(node.getSimpleName().toString())
                            && v.getModifiers().getFlags().containsAll(Set.of(javax.lang.model.element.Modifier.PUBLIC,
                                    javax.lang.model.element.Modifier.STATIC, javax.lang.model.element.Modifier.FINAL))) addAnchor(v);
            }
            super.visitClass(node, p);
            owner = prior; method = priorMethod; initializer = priorInit; lambdaDepth = priorLambda;
            return null;
        }
        void addAnchor(VariableTree v) {
            index.anchorConstants.add(v.getName().toString());
            Map<String, Object> r = obj("constant", v.getName().toString(), "source", unit.source); r.putAll(range(v));
            index.anchorDeclarations.add(r);
        }
        @Override public Void visitMethod(MethodTree node, Void p) {
            if (!owned()) return super.visitMethod(node, p);
            MethodContext prior = method; String priorInit = initializer;
            String name = node.getName().toString();
            method = new MethodContext(unit.source + ":" + start(node), name, start(node), line(start(node)), line(end(node) - 1));
            initializer = "";
            Map<String, Object> r = fact("METHOD_DECLARATION", node);
            r.put("parameters", node.getParameters().stream().map(this::expression).toList());
            r.put("bodyPresent", node.getBody() != null); r.put("qualifyingCallIds", method.callIds);
            index.add("method-coverage", r);
            if (name.equals("<init>")) {
                Map<String, Object> constructor = fact("CONSTRUCTOR_DECLARATION", node);
                constructor.put("parameters", r.get("parameters")); constructor.put("evidence", "SOURCE_DECLARATION_ROLE_UNRESOLVED");
                index.add("constructor-facts", constructor);
            }
            // Only actual invocation trees qualify; nested class bodies have their own methods.
            new TreePathScanner<Void, Void>() {
                int lambdas;
                @Override public Void visitClass(ClassTree n, Void q) { return null; }
                @Override public Void visitLambdaExpression(LambdaExpressionTree n, Void q) { lambdas++; super.visitLambdaExpression(n, q); lambdas--; return null; }
                @Override public Void visitMethodInvocation(MethodInvocationTree n, Void q) {
                    String selected = selected(n);
                    if (qualifying(selected)) {
                        Map<String, Object> call = fact("ACTUAL_BRIDGE_OR_RENDER_CALL", n);
                        call.put("selectedName", selected); call.put("expression", expression(n)); call.put("inLambda", lambdas > 0);
                        method.callIds.add((String)call.get("id")); index.add("render-call-sites", call);
                    }
                    return super.visitMethodInvocation(n, q);
                }
            }.scan(getCurrentPath(), null);
            super.visitMethod(node, p); method = prior; initializer = priorInit;
            return null;
        }
        @Override public Void visitVariable(VariableTree node, Void p) {
            boolean field = getCurrentPath().getParentPath().getLeaf() instanceof ClassTree;
            String prior = initializer;
            if (field) initializer = "<field:" + node.getName() + ">";
            if (owned() && field && node.getInitializer() != null && fieldKey(node.getName().toString())) {
                Map<String, Object> r = fact("RAW_FIELD_INITIALIZER", node.getInitializer());
                r.put("fieldIdentity", node.getName().toString()); r.put("fieldResolution", "DECLARED_FIELD_RAW_IDENTITY_NO_AXIS");
                r.put("expression", expression(node.getInitializer())); placement(r, "EXPLICIT_INITIALIZER_NOT_A_DEFAULT_INFERENCE");
            }
            super.visitVariable(node, p); initializer = prior; return null;
        }
        @Override public Void visitLambdaExpression(LambdaExpressionTree node, Void p) {
            lambdaDepth++; super.visitLambdaExpression(node, p); lambdaDepth--; return null;
        }

        List<Map<String, Object>> arguments(List<? extends ExpressionTree> args) { return args.stream().map(this::expression).toList(); }
        boolean anchorInside(Tree node) {
            boolean[] found = {false};
            new TreeScanner<Void, Void>() {
                @Override public Void visitClass(ClassTree n, Void p) { return null; }
                @Override public Void visitMemberSelect(MemberSelectTree n, Void p) {
                    if (index.anchorConstants.contains(n.getIdentifier().toString())) found[0] = true;
                    return super.visitMemberSelect(n, p);
                }
                @Override public Void visitIdentifier(IdentifierTree n, Void p) {
                    if (index.anchorConstants.contains(n.getName().toString())) found[0] = true;
                    return null;
                }
            }.scan(node, null);
            return found[0];
        }
        @Override public Void visitMethodInvocation(MethodInvocationTree node, Void p) {
            if (owned()) {
                String name = selected(node);
                boolean delegation = name.equals("super") || name.equals("this");
                if (delegation || anchorInside(node)) {
                    Map<String, Object> r = fact(delegation ? "CONSTRUCTOR_DELEGATION" : "ANCHOR_ARGUMENT_CALL", node);
                    r.put("selectedName", name); r.put("expression", expression(node)); r.put("arguments", arguments(node.getArguments()));
                    if (delegation) {
                        r.put("evidence", "SUPER_THIS_ARGUMENT_SYNTAX_NOT_RUNTIME_PLACEMENT");
                        index.add("constructor-facts", new LinkedHashMap<>(r));
                    }
                    boolean numeric = node.getArguments().stream().anyMatch(HudOffsetIndex::hasNumeric);
                    if (!delegation || numeric || node.getArguments().size() >= 2 || anchorInside(node))
                        placement(r, delegation ? "SUPER_THIS_ARGUMENT_SYNTAX_NOT_RUNTIME_PLACEMENT" : "ANCHOR_TOKEN_IN_CALL_TYPE_AND_OWNERSHIP_UNRESOLVED");
                }
            }
            return super.visitMethodInvocation(node, p);
        }
        @Override public Void visitNewClass(NewClassTree node, Void p) {
            if (owned()) {
                Map<String, Object> r = fact("NEW_CONSTRUCTOR_CALL", node);
                String type = erased(node.getIdentifier());
                r.put("typeSyntax", type); r.put("arguments", arguments(node.getArguments()));
                // The construction range includes anonymous bodies; its arguments retain their own exact ranges.
                r.put("expression", expression(node)); r.put("evidence", "CONSTRUCTOR_SYNTAX_ROLE_UNRESOLVED");
                index.typeUses.add(new TypeUse(r, type, unit, owner.name));
                index.add("constructor-facts", r);
                if (anchorInside(node)) {
                    Map<String, Object> candidate = new LinkedHashMap<>(r);
                    index.typeUses.add(new TypeUse(candidate, type, unit, owner.name));
                    placement(candidate, "ANCHOR_TOKEN_IN_CONSTRUCTION_NO_RUNTIME_PLACEMENT_PROOF");
                }
            }
            return super.visitNewClass(node, p);
        }
        void assignment(Tree node, ExpressionTree lhs, ExpressionTree rhs, String op) {
            if (!owned()) return;
            String key = lhs instanceof IdentifierTree i ? i.getName().toString()
                    : lhs instanceof MemberSelectTree m ? m.getIdentifier().toString() : "";
            if (!fieldKey(key)) return;
            // An unqualified undeclared name is not called a field. Explicit field syntax
            // remains unresolved; parameter/local shadowing is never resolved by this tool.
            if (lhs instanceof IdentifierTree && !owner.fields.contains(key)) return;
            Map<String, Object> r = fact("RAW_FIELD_ASSIGNMENT", node);
            r.put("fieldIdentity", redact(raw(lhs))); r.put("operator", op);
            r.put("fieldResolution", lhs instanceof IdentifierTree ? "DECLARED_NAME_MATCH_SHADOWING_UNRESOLVED" : "MEMBER_SELECT_RECEIVER_AND_FIELD_UNRESOLVED");
            r.put("expression", expression(node)); r.put("value", expression(rhs));
            placement(r, "RAW_FIELD_IDENTITY_NO_OBFUSCATED_AXIS_MAPPING");
        }
        @Override public Void visitAssignment(AssignmentTree node, Void p) {
            assignment(node, node.getVariable(), node.getExpression(), "ASSIGNMENT"); return super.visitAssignment(node, p);
        }
        @Override public Void visitCompoundAssignment(CompoundAssignmentTree node, Void p) {
            assignment(node, node.getVariable(), node.getExpression(), node.getKind().name()); return super.visitCompoundAssignment(node, p);
        }
        @Override public Void visitUnary(UnaryTree node, Void p) {
            if (Set.of(Tree.Kind.PREFIX_INCREMENT, Tree.Kind.PREFIX_DECREMENT, Tree.Kind.POSTFIX_INCREMENT, Tree.Kind.POSTFIX_DECREMENT).contains(node.getKind()))
                assignment(node, node.getExpression(), node.getExpression(), node.getKind().name());
            return super.visitUnary(node, p);
        }
        void anchor(Tree node, String qualifier, String constant) {
            if (!owned() || !index.anchorConstants.contains(constant)) return;
            Map<String, Object> r = fact("ANCHOR_ENUM_TOKEN_REFERENCE", node);
            r.put("constant", constant); r.put("expression", expression(node));
            index.anchorUses.add(new AnchorUse(r, qualifier, constant, unit, owner.name));
            placement(r, "DECLARED_ANCHOR_CONSTANT_TOKEN_ROUTE_PENDING_NO_ATTRIBUTION");
        }
        @Override public Void visitMemberSelect(MemberSelectTree node, Void p) {
            // Method selections are calls, not enum fields; their receiver may contain a field.
            TreePath parent = getCurrentPath().getParentPath();
            if (!(parent.getLeaf() instanceof MethodInvocationTree call && call.getMethodSelect() == node))
                anchor(node, erased(node.getExpression()), node.getIdentifier().toString());
            return super.visitMemberSelect(node, p);
        }
        @Override public Void visitIdentifier(IdentifierTree node, Void p) {
            Tree parent = getCurrentPath().getParentPath().getLeaf();
            if (!(parent instanceof MethodInvocationTree call && call.getMethodSelect() == node))
                anchor(node, "", node.getName().toString());
            return super.visitIdentifier(node, p);
        }
        @Override public Void visitLiteral(LiteralTree node, Void p) {
            if (owned() && method != null && !method.callIds.isEmpty() && numeric(node)) {
                Map<String, Object> r = fact("NUMERIC_LITERAL_IN_CALL_BEARING_METHOD", node);
                r.put("literal", expression(node)); r.put("qualifyingCallIds", method.callIds);
                List<Map<String, Object>> contexts = new ArrayList<>();
                Tree child = node; boolean immediate = true;
                for (TreePath at = getCurrentPath().getParentPath(); at != null; at = at.getParentPath()) {
                    Tree t = at.getLeaf();
                    if (t instanceof MethodTree || t instanceof ClassTree) break;
                    if (t instanceof ExpressionTree) {
                        Map<String, Object> context = obj("kind", t.getKind().name());
                        context.putAll(range(t));
                        if (immediate || t instanceof UnaryTree || t instanceof BinaryTree || t instanceof CompoundAssignmentTree)
                            context.put("expression", expression(t));
                        if (t instanceof MethodInvocationTree call) {
                            context.put("selectedName", selected(call)); context.put("argumentIndex", call.getArguments().indexOf(child));
                        } else if (t instanceof NewClassTree call) context.put("argumentIndex", call.getArguments().indexOf(child));
                        contexts.add(context); immediate = false;
                    }
                    child = t;
                }
                r.put("operatorAndExpressionContext", contexts);
                r.put("evidence", "NUMERIC_FACT_ONLY_NOT_INTERPRETED_AS_OFFSET"); index.add("render-numeric-facts", r);
            }
            return null;
        }
    }
    static boolean fieldKey(String s) { return Set.of("x", "y", "width", "height").contains(s) || s.matches("[CHIRO]{12,}"); }
    static String selected(MethodInvocationTree t) {
        ExpressionTree e = t.getMethodSelect();
        return e instanceof MemberSelectTree m ? m.getIdentifier().toString() : e instanceof IdentifierTree i ? i.getName().toString() : "<unresolved>";
    }
    static boolean qualifying(String s) { return s.startsWith("bridge$") || s.toLowerCase(Locale.ROOT).contains("render"); }
    static boolean numeric(Tree t) {
        return t != null && Set.of(Tree.Kind.INT_LITERAL, Tree.Kind.LONG_LITERAL, Tree.Kind.FLOAT_LITERAL, Tree.Kind.DOUBLE_LITERAL).contains(t.getKind());
    }
    static boolean hasNumeric(Tree t) {
        boolean[] result = {false};
        new TreeScanner<Void, Void>() {
            @Override public Void visitClass(ClassTree n, Void p) { return null; }
            @Override public Void visitLiteral(LiteralTree n, Void p) { if (numeric(n)) result[0] = true; return null; }
        }.scan(t, null);
        return result[0];
    }
    static String valueStatus(Tree t) {
        if (t == null) return "ABSENT";
        if (!(t instanceof ExpressionTree)) return "DECLARATION_SYNTAX_NOT_AN_OFFSET_EXPRESSION";
        if (numeric(t) || t.getKind() == Tree.Kind.BOOLEAN_LITERAL || t.getKind() == Tree.Kind.NULL_LITERAL) return "LITERAL_SYNTAX_ONLY";
        if (t instanceof LiteralTree) return "PAYLOAD_REDACTED";
        if (t instanceof UnaryTree u && (u.getKind() == Tree.Kind.UNARY_MINUS || u.getKind() == Tree.Kind.UNARY_PLUS) && numeric(u.getExpression()))
            return "UNARY_LITERAL_SYNTAX_ONLY";
        if (t instanceof IdentifierTree || t instanceof MemberSelectTree) return "REFERENCE_UNRESOLVED_UNSUPPORTED_OFFSET";
        return "COMPUTED_UNSUPPORTED_OFFSET_NO_EVALUATION";
    }
    static String erased(Tree t) {
        if (t instanceof ParameterizedTypeTree p) return erased(p.getType());
        if (t instanceof AnnotatedTypeTree a) return erased(a.getUnderlyingType());
        if (t instanceof IdentifierTree i) return i.getName().toString();
        if (t instanceof MemberSelectTree m) return erased(m.getExpression()) + "." + m.getIdentifier();
        return "<unresolved-type-syntax>";
    }
    /** Exact non-payload source spelling, never Tree.toString() expression reconstruction. */
    static String redact(String raw) {
        // Unicode escapes are processed before Java tokenization. Conservatively suppress
        // the whole slice rather than risk exporting an escaped quote/comment payload.
        if (raw.matches("(?s).*\\\\u+.*")) return "<redacted:unicode-escape-slice>";
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < raw.length();) {
            if (raw.startsWith("//", i)) {
                int end = i + 2; while (end < raw.length() && raw.charAt(end) != '\r' && raw.charAt(end) != '\n') end++;
                out.append("/*redacted-comment*/"); i = end;
            } else if (raw.startsWith("/*", i)) {
                int end = raw.indexOf("*/", i + 2); i = end < 0 ? raw.length() : end + 2; out.append("/*redacted-comment*/");
            } else if (raw.charAt(i) == '"' || raw.charAt(i) == '\'') {
                char quote = raw.charAt(i); boolean block = quote == '"' && raw.startsWith("\"\"\"", i);
                int end = i + (block ? 3 : 1);
                while (end < raw.length()) {
                    if (raw.charAt(end) == '\\') { end = Math.min(end + 2, raw.length()); continue; }
                    if (block && raw.startsWith("\"\"\"", end)) { end += 3; break; }
                    if (!block && raw.charAt(end) == quote) { end++; break; }
                    end++;
                }
                out.append(quote == '\'' ? "<redacted-char>" : "<redacted-string>"); i = end;
            } else out.append(raw.charAt(i++));
        }
        return out.toString().replace("\r\n", "\n").replace('\r', '\n');
    }
    static List<Map<String, Object>> routes(Index index, Unit unit, String type, String owner) {
        Map<String, Set<String>> routes = new TreeMap<>();
        java.util.function.BiConsumer<String, String> add = (name, via) -> {
            if (qualified(name)) routes.computeIfAbsent(name, k -> new TreeSet<>()).add(via);
        };
        if (type.startsWith("com.") || type.startsWith("java.")) add.accept(type, "QUALIFIED_SYNTAX");
        else {
            String first = type.contains(".") ? type.substring(0, type.indexOf('.')) : type;
            String tail = type.substring(first.length());
            for (Import imp : unit.imports) {
                if (imp.name.endsWith(".*")) add.accept(imp.name.substring(0, imp.name.length() - 1) + type,
                        imp.isStatic ? "STATIC_ON_DEMAND_TYPE_SYNTAX" : "ON_DEMAND_IMPORT_SYNTAX");
                else if (simple(imp.name).equals(first)) add.accept(imp.name + tail,
                        imp.isStatic ? "STATIC_EXPLICIT_TYPE_SYNTAX" : "EXPLICIT_IMPORT_SYNTAX");
            }
            add.accept(unit.pkg.isEmpty() ? type : unit.pkg + "." + type, "SAME_PACKAGE_SYNTAX");
            for (String at = owner; at.startsWith(unit.pkg + ".") && at.length() > unit.pkg.length(); at = at.substring(0, at.lastIndexOf('.'))) {
                add.accept(at + "." + type, "LEXICAL_TYPE_SYNTAX");
                if (simple(at).equals(first)) add.accept(at + tail, "LEXICAL_SELF_TYPE_SYNTAX");
            }
        }
        List<Map<String, Object>> out = new ArrayList<>();
        for (var e : routes.entrySet()) out.add(obj("name", e.getKey(), "via", new ArrayList<>(e.getValue()),
                "knownDeclarationIds", new ArrayList<>(index.declarations.getOrDefault(e.getKey(), Set.of()))));
        return out;
    }
    static void resolveUses(Index index) {
        for (TypeUse use : index.typeUses) {
            List<Map<String, Object>> routes = routes(index, use.unit, use.type, use.owner);
            use.row.put("typeSyntaxRoutes", routes);
            long count = routes.stream().mapToLong(r -> ((List<?>)r.get("knownDeclarationIds")).size()).sum();
            use.row.put("typeResolution", count == 0 ? "UNRESOLVED_NO_KNOWN_DECLARATION" : count == 1
                    ? "SINGLE_DECLARATION_SYNTAX_ONLY" : "MULTIPLE_DECLARATION_ROUTES_UNRESOLVED");
            use.row.put("semanticResolution", false);
        }
        for (AnchorUse use : index.anchorUses) {
            List<Map<String, Object>> routes;
            if (use.qualifier.isEmpty()) {
                routes = new ArrayList<>();
                for (Import imp : use.unit.imports) if (imp.isStatic && (imp.name.endsWith(".*") || simple(imp.name).equals(use.constant))) {
                    String type = imp.name.substring(0, imp.name.lastIndexOf('.'));
                    routes.add(obj("name", type, "via", List.of(imp.name.endsWith(".*") ? "STATIC_ON_DEMAND_IMPORT" : "STATIC_EXPLICIT_IMPORT"),
                            "knownDeclarationIds", new ArrayList<>(index.declarations.getOrDefault(type, Set.of()))));
                }
            } else routes = routes(index, use.unit, use.qualifier, use.owner);
            boolean matches = routes.stream().anyMatch(r -> r.get("name").equals(ANCHOR));
            long declarations = routes.stream().mapToLong(r -> ((List<?>)r.get("knownDeclarationIds")).size()).sum();
            use.row.put("enumSyntaxRoutes", routes); use.row.put("semanticResolution", false);
            use.row.put("anchorResolution", !matches ? "UNRESOLVED_OR_OTHER_ENUM_TOKEN" : declarations > 1
                    ? "ANCHOR_ROUTE_WITH_COMPETING_DECLARATIONS_UNRESOLVED" : "ANCHOR_ENUM_SYNTAX_ROUTE_NOT_ATTRIBUTED");
            use.row.put("evidence", "EXACT_DECLARED_CONSTANT_NAME_IMPORT_ROUTES_SHADOWING_UNRESOLVED");
        }
    }
    static void moduleCoverage(Index index) {
        Map<String, Map<String, Object>> coverage = new HashMap<>();
        for (var r : index.table("source-coverage")) coverage.put((String)r.get("source"), r);
        for (Module m : index.traces.modules) {
            if (m.candidates.isEmpty()) {
                index.add("module-coverage", obj("moduleId", m.id, "status", "NO_NATIVE_CANDIDATE", "candidateClass", "", "source", "",
                        "candidateStatus", "NO_TRACE_CANDIDATE", "placementFacts", 0, "constructorFacts", 0, "renderNumericFacts", 0,
                        "runtimeOwnershipProven", false));
                continue;
            }
            for (Candidate c : m.candidates) {
                Map<String, Object> src = coverage.get(c.source);
                String candidateStatus = src == null ? "MISSING_SOURCE" : c.classIds.isEmpty()
                        ? "TOP_LEVEL_DECLARATION_UNRESOLVED" : "EXACT_TOP_LEVEL_DECLARATION_FOUND";
                long placement = count(index, "placement-candidates", m.id, c.source), constructors = count(index, "constructor-facts", m.id, c.source);
                index.add("module-coverage", obj("moduleId", m.id, "status", placement > 0 ? "PLACEMENT_CANDIDATES" : "NO_PLACEMENT_FACTS",
                        "candidateClass", c.name, "source", c.source, "traceStatus", c.traceStatus, "candidateStatus", candidateStatus,
                        "sourceParseStatus", src == null ? "MISSING" : src.get("status"), "candidateClassIds", c.classIds,
                        "ownedClasses", count(index, "class-declarations", m.id, c.source), "placementFacts", placement,
                        "constructorFacts", constructors, "renderNumericFacts", count(index, "render-numeric-facts", m.id, c.source),
                        "qualifyingCallSites", count(index, "render-call-sites", m.id, c.source), "runtimeOwnershipProven", false,
                        "anchorReferenceFacts", countKind(index, m.id, c.source, "ANCHOR_ENUM_TOKEN_REFERENCE"),
                        "delegationCandidateFacts", countKind(index, m.id, c.source, "CONSTRUCTOR_DELEGATION"),
                        "rawFieldFacts", countKind(index, m.id, c.source, "RAW_FIELD_INITIALIZER") + countKind(index, m.id, c.source, "RAW_FIELD_ASSIGNMENT"),
                        "limitation", "NO_INHERITED_SIBLING_EXTERNAL_OR_RUNTIME_OWNERSHIP_INFERENCE"));
            }
        }
    }
    static long count(Index index, String table, String module, String source) {
        return index.table(table).stream().filter(r -> source.equals(r.get("source")) && ((List<?>)r.getOrDefault("moduleIds", List.of())).contains(module)).count();
    }
    static long countKind(Index index, String module, String source, String kind) {
        return index.table(kind.startsWith("RAW_FIELD_") ? "raw-field-facts" : "placement-candidates").stream().filter(r -> source.equals(r.get("source")) && kind.equals(r.get("kind"))
                && ((List<?>)r.get("moduleIds")).contains(module)).count();
    }
    static Map<String, Object> stats(Index index) {
        Map<String, Object> out = obj("moduleRows", index.traces.rows, "modules", index.traces.modules.size(),
                "sourceFiles", index.table("source-coverage").size(), "anchorConstants", index.anchorConstants.size());
        for (String key : List.of("parseAttempted", "treeReturned", "scanCompleted")) out.put(key,
                index.table("source-coverage").stream().filter(r -> Boolean.TRUE.equals(r.get(key))).count());
        for (String status : List.of("PARSED", "PARSED_WITH_ERRORS", "PARSE_OR_SCAN_FAILED", "READ_FAILED"))
            out.put(status, index.table("source-coverage").stream().filter(r -> status.equals(r.get("status"))).count());
        for (String status : List.of("NO_NATIVE_CANDIDATE", "NO_PLACEMENT_FACTS", "PLACEMENT_CANDIDATES"))
            out.put(status, index.table("module-coverage").stream().filter(r -> status.equals(r.get("status"))).map(r -> r.get("moduleId")).distinct().count());
        for (var e : index.tables.entrySet()) out.put(e.getKey() + "Rows", e.getValue().size());
        out.put("ownedClassDeclarations", index.table("class-declarations").stream().filter(r -> !((List<?>)r.get("moduleIds")).isEmpty()).count());
        for (String kind : List.of("ANCHOR_ENUM_TOKEN_REFERENCE", "ANCHOR_ARGUMENT_CALL", "CONSTRUCTOR_DELEGATION", "NEW_CONSTRUCTOR_CALL", "RAW_FIELD_INITIALIZER", "RAW_FIELD_ASSIGNMENT"))
            out.put(kind, index.table(kind.startsWith("RAW_FIELD_") ? "raw-field-facts" : "placement-candidates").stream().filter(r -> kind.equals(r.get("kind"))).count());
        out.put("modulesWithAnchorReferences", index.table("module-coverage").stream().filter(r -> ((Number)r.getOrDefault("anchorReferenceFacts", 0)).longValue() > 0)
                .map(r -> r.get("moduleId")).distinct().count());
        out.put("sourcesUnchanged", index.table("source-coverage").stream().filter(r -> "UNCHANGED".equals(r.get("preservation"))).count());
        out.put("computedPlacementExpressions", index.table("placement-candidates").stream().filter(r -> json(r).contains("COMPUTED_UNSUPPORTED_OFFSET_NO_EVALUATION")).count());
        out.put("runtimeHudRestorationsClaimed", 0);
        return out;
    }
    static Map<String, String> artifacts(Index index) {
        Map<String, String> out = new LinkedHashMap<>();
        for (var e : index.tables.entrySet()) out.put(e.getKey() + ".csv", csv(e.getValue()));
        Map<String, Object> report = obj("schemaVersion", 1, "tool", "HudOffsetIndex", "javaFeatureVersion", 21,
                "moduleTraces", obj("name", "native-module-traces.csv", "sha256Before", index.traces.sha256, "sha256After", index.traces.sha256),
                "analysis", obj("mode", "EXHAUSTIVE_ATTEMPTED_PARSE_ONLY", "compilerPhase", "JavacTask.parse only",
                        "ownership", "Exact trace source/top-level declaration and lexical descendants only",
                        "expressions", "UTF-16 half-open source ranges; exact slices except LF normalization and flagged payload redaction",
                        "privacy", "All string/char literals and comments redacted; Unicode-escape slices suppressed; no payload allowlist needed",
                        "renderQualification", "Actual method invocation selected name starts bridge$ or contains render, case-insensitive",
                        "limitations", List.of("No attribution, overload/dispatch/reachability analysis, expression evaluation, or default inference",
                                "Numeric facts alone are not offsets; constructor delegation is not runtime placement",
                                "Computed values and references remain explicitly unsupported/unresolved",
                                "Raw obfuscated fields have no inferred x/y/width/height meaning; unqualified shadowing is unresolved",
                                "Sibling files, inherited methods, helpers, common anchor formulas and transitive calls are outside module fact scope",
                                "Recovered erroneous trees can omit facts; parse/read/scan and range failures are explicit",
                                "Lambda facts are lexical and do not establish execution; no HUD runtime restoration claim")),
                "anchorEnum", obj("name", ANCHOR, "source", ENUM_SOURCE,
                        "status", index.anchorConstants.isEmpty() ? "MISSING_OR_UNRESOLVED" : "SOURCE_CONSTANT_DECLARATIONS_FOUND",
                        "constants", index.anchorDeclarations), "stats", stats(index), "tables", index.tables);
        out.put("report.json", artifactJson(report));
        return out;
    }
    static String artifactJson(Map<String, Object> report) {
        StringBuilder b = new StringBuilder("{\n"); int n = 0;
        for (var e : report.entrySet()) {
            if (n++ > 0) b.append(",\n"); b.append(json(e.getKey())).append(':');
            if (!e.getKey().equals("tables")) b.append(json(e.getValue()));
            else {
                b.append("{\n"); int t = 0;
                @SuppressWarnings("unchecked") Map<String, List<Map<String, Object>>> tables = (Map<String, List<Map<String, Object>>>)e.getValue();
                for (var table : tables.entrySet()) {
                    if (t++ > 0) b.append(",\n"); b.append(json(table.getKey())).append(":[\n");
                    for (int i = 0; i < table.getValue().size(); i++) {
                        if (i > 0) b.append(",\n"); b.append(json(table.getValue().get(i)));
                    }
                    b.append("\n]");
                }
                b.append("\n}");
            }
        }
        return b.append("\n}\n").toString();
    }
    static String csv(List<Map<String, Object>> rows) {
        LinkedHashSet<String> columns = new LinkedHashSet<>();
        Set<String> all = rows.stream().flatMap(r -> r.keySet().stream()).collect(Collectors.toCollection(TreeSet::new));
        for (String s : List.of("moduleId", "moduleIds", "status", "id", "source", "line", "endLine", "start", "end", "owner", "ownerId", "method", "methodId", "kind"))
            if (all.remove(s)) columns.add(s);
        columns.addAll(all);
        if (columns.isEmpty()) columns.add("source");
        StringBuilder b = new StringBuilder(csvRecord(new ArrayList<>(columns)));
        for (var r : rows) b.append(csvRecord(columns.stream().map(c -> {
            Object v = r.get(c); return v == null ? "" : v instanceof String s ? s : v instanceof List<?> || v instanceof Map<?, ?> ? json(v) : v.toString();
        }).toList()));
        return b.toString();
    }
    static String csvRecord(List<String> row) {
        return row.stream().map(s -> "\"" + s.replace("\"", "\"\"") + "\"").collect(Collectors.joining(",")) + "\n";
    }
    static String json(Object value) {
        if (value == null) return "null";
        if (value instanceof Boolean || value instanceof Number) return value.toString();
        if (value instanceof Map<?, ?> m) return m.entrySet().stream().map(e -> json(e.getKey().toString()) + ":" + json(e.getValue())).collect(Collectors.joining(",", "{", "}"));
        if (value instanceof Collection<?> c) return c.stream().map(HudOffsetIndex::json).collect(Collectors.joining(",", "[", "]"));
        StringBuilder b = new StringBuilder("\"");
        for (char c : value.toString().toCharArray()) switch (c) {
            case '"' -> b.append("\\\""); case '\\' -> b.append("\\\\"); case '\n' -> b.append("\\n"); case '\r' -> b.append("\\r"); case '\t' -> b.append("\\t");
            default -> { if (c < 32 || c == '\u2028' || c == '\u2029') b.append(String.format(Locale.ROOT, "\\u%04x", (int)c)); else b.append(c); }
        }
        return b.append('"').toString();
    }
    static int assertions;
    static void check(boolean ok, String label) {
        assertions++;
        if (!ok) throw new IllegalArgumentException("Self-test failed: " + label);
    }
    interface Checked { void run() throws IOException; }
    static void rejects(Checked action, String label) throws IOException {
        boolean rejected = false;
        try { action.run(); } catch (IllegalArgumentException e) { rejected = true; }
        check(rejected, label);
    }
    static void fixture(Path root, String name, String text) throws IOException {
        Path dest = root.resolve(name); Files.createDirectories(dest.getParent());
        Files.writeString(dest, text, StandardCharsets.UTF_8, StandardOpenOption.CREATE_NEW);
    }
    static void selfTest() throws IOException {
        Path output = noLinks(OUTPUT); Files.createDirectories(output);
        Path home = Files.createTempDirectory(output, ".self-test-");
        try {
            Path root = home.resolve("input"); Files.createDirectories(root);
            String pkg = "com.moonsworth.fixture", path = pkg.replace('.', '/');
            List<String> constants = List.of("TOP_LEFT", "TOP_CENTER", "TOP_RIGHT", "MIDDLE_LEFT", "MIDDLE_CENTER", "MIDDLE_RIGHT",
                    "BOTTOM_LEFT", "BOTTOM_CENTER_L", "BOTTOM_CENTER_R", "BOTTOM_RIGHT");
            fixture(root, ENUM_SOURCE, "package " + BASE.substring(0, BASE.length() - 1) + "; public enum " + simple(ANCHOR)
                    + " { " + String.join(",", constants) + " }");
            fixture(root, path + "/Hud.java", """
                    package com.moonsworth.fixture;
                    import com.moonsworth.fixture.a.Mover;
                    import com.moonsworth.fixture.b.*;
                    import %s;
                    import static %s.TOP_LEFT;
                    class Hud extends Unknown {
                      float x = 1 + dynamic(); float CHIROCHIROCHIRO = dynamic();
                      Hud() { super(false); this.x = dynamic() + 2; }
                      Hud(int n) { this(); }
                      Object mover = new Mover(-3.0f, +4, TOP_LEFT, "SECRET_PAYLOAD_713");
                      void draw() {
                        bridge$draw(-0xA, +7, -(8 + 9), -2147483648, "SECRET_RENDER_714", 'Z');
                        Runnable delayed = () -> renderNow(0.25f);
                        this.width += amount() * 2;
                        class Local { Local() { super(99, TOP_LEFT); } void draw(){ bridge$x(123); } }
                        class Local2 { void noCall(){ int q = 777; } }
                      }
                      void renderNameOnly() { int z = 555; }
                      void stringOnly() { String s = "bridge$fake(666)"; /* renderFake(888) */ int z = 666; }
                      class Nested extends Unknown {
                        Nested() { super(dynamic() + 11, -12f, %s.TOP_CENTER); }
                        void draw(){ bridge$draw(42); }
                        Object anonymous = new Unknown() { void draw(){ bridge$draw(43); } };
                      }
                    }
                    class Unrelated { Unrelated(){ super(1000, %s.TOP_LEFT); } void x(){ bridge$x(1001); } }
                    """.formatted(ANCHOR, ANCHOR, simple(ANCHOR), ANCHOR).replace("\n", "\r\n"));
            fixture(root, path + "/Plain.java", "package " + pkg + "; class Plain extends Unknown { Plain(){super(false);} }");
            fixture(root, path + "/Wrong.java", "package com.moonsworth.somewhere; class Wrong { Wrong(){ super(1,2); } }");
            fixture(root, path + "/Broken.java", "package " + pkg + "; /* CFR failed payload */ class Broken { void draw(){ int z = ; bridge$draw(17); } }");
            fixture(root, path + "/a/Mover.java", "package " + pkg + ".a; class Mover {} ");
            fixture(root, path + "/b/Mover.java", "package " + pkg + ".b; class Mover {} ");
            fixture(root, path + "/Hud/Helper.java", "package " + pkg + ".Hud; class Helper { Helper(){ super(22, " + ANCHOR + ".TOP_LEFT); } }");
            fixture(root, path + "/Other.java", "package " + pkg + "; import static " + ANCHOR + ".*; class Other { void f(){ accept(BOTTOM_CENTER_R, calculate(19)); } }");
            fixture(root, path + "/b/" + simple(ANCHOR) + ".java", "package " + pkg + ".b; enum " + simple(ANCHOR) + " { TOP_LEFT }");
            fixture(root, path + "/Both.java", "package " + pkg + "; import " + ANCHOR + "; import " + pkg + ".b.*; class Both { void f(){ accept(" + simple(ANCHOR) + ".TOP_LEFT); } }");
            StringBuilder trace = new StringBuilder("moduleId,status,candidateClass,source\n");
            for (String name : List.of("Hud", "Plain", "Wrong", "Broken", "Missing", "Other", "Both"))
                trace.append(csvRecord(List.of(name.toLowerCase(Locale.ROOT), "UNIQUE_CANDIDATE", pkg + "." + name, path + "/" + name + ".java")));
            trace.append("absent,UNMATCHED,,\n");
            Path tracesFile = home.resolve("traces.csv"); Files.writeString(tracesFile, trace, StandardCharsets.UTF_8);
            byte[] traceBytes = Files.readAllBytes(tracesFile);
            Traces traces = traces(utf8(traceBytes), hash(traceBytes));
            List<Path> files = sources(root);
            Index first = extract(root, files, traces); verifyPreservation(first, root, files);
            Map<String, String> artifacts = artifacts(first);
            String report = artifacts.get("report.json");
            check(first.traces.modules.size() == 8 && first.traces.rows == 8, "all fixture modules retained");
            check(first.anchorConstants.equals(constants), "actual ten enum constants, declaration order");
            check(!first.anchorConstants.contains("CENTER") && !first.anchorConstants.contains("BOTTOM_CENTER"), "no invented enum names");
            check(first.table("source-coverage").size() == files.size(), "every source covered");
            check(first.table("source-coverage").stream().allMatch(r -> Boolean.TRUE.equals(r.get("parseAttempted"))), "all files parse attempted");
            check(first.table("source-coverage").stream().allMatch(r -> "UNCHANGED".equals(r.get("preservation"))), "source SHA before equals after");
            check(first.table("source-coverage").stream().anyMatch(r -> "PARSED_WITH_ERRORS".equals(r.get("status"))), "CFR syntax errors explicit");
            check(!first.table("diagnostics").isEmpty(), "diagnostic facts retained separately");
            check(first.table("module-coverage").stream().anyMatch(r -> r.get("moduleId").equals("absent") && r.get("status").equals("NO_NATIVE_CANDIDATE")), "unmatched module retained");
            check(first.table("module-coverage").stream().anyMatch(r -> r.get("moduleId").equals("missing") && r.get("candidateStatus").equals("MISSING_SOURCE")), "missing candidate explicit");
            check(first.table("module-coverage").stream().anyMatch(r -> r.get("moduleId").equals("wrong") && r.get("candidateStatus").equals("TOP_LEVEL_DECLARATION_UNRESOLVED")), "top-level identity exact");
            check(first.table("module-coverage").stream().anyMatch(r -> r.get("moduleId").equals("plain") && r.get("status").equals("NO_PLACEMENT_FACTS")), "boolean super is not placement");
            check(first.table("constructor-facts").stream().anyMatch(r -> r.get("source").equals(path + "/Plain.java") && r.get("kind").equals("CONSTRUCTOR_DELEGATION")), "boolean super still retained as delegation");
            check(first.table("constructor-facts").stream().anyMatch(r -> r.get("kind").equals("CONSTRUCTOR_DELEGATION") && "this".equals(r.get("selectedName"))), "this delegation retained");
            check(first.table("placement-candidates").stream().anyMatch(r -> r.get("owner").equals(pkg + ".Hud.Nested") && json(r).contains("dynamic() + 11")), "nested constructor exact expression");
            check(first.table("render-numeric-facts").stream().anyMatch(r -> r.get("owner").equals(pkg + ".Hud.Nested") && json(r).contains("42")), "nested method attribution");
            check(first.table("render-numeric-facts").stream().anyMatch(r -> r.get("owner").toString().contains("<anonymous@")), "anonymous lexical class attribution");
            check(first.table("class-declarations").stream().anyMatch(r -> r.get("owner").toString().contains("Local<local@") && !((List<?>)r.get("moduleIds")).isEmpty()), "local class identity includes location");
            check(first.table("placement-candidates").stream().noneMatch(r -> r.get("owner").toString().contains("Unrelated") || r.get("owner").toString().contains("Helper")), "unrelated top-level and sibling source excluded");
            check(first.table("constructor-facts").stream().anyMatch(r -> "MULTIPLE_DECLARATION_ROUTES_UNRESOLVED".equals(r.get("typeResolution"))), "conflicting simple names retained, no guessed winner");
            check(first.table("placement-candidates").stream().anyMatch(r -> "ANCHOR_ENUM_SYNTAX_ROUTE_NOT_ATTRIBUTED".equals(r.get("anchorResolution")) && json(r).contains("STATIC_EXPLICIT_IMPORT")), "static explicit anchor import");
            check(first.table("placement-candidates").stream().anyMatch(r -> json(r).contains("STATIC_ON_DEMAND_IMPORT")), "static wildcard anchor import");
            check(first.table("placement-candidates").stream().anyMatch(r -> json(r).contains("EXPLICIT_IMPORT_SYNTAX") && json(r).contains("TOP_CENTER")), "explicit enum type import");
            check(first.table("placement-candidates").stream().anyMatch(r -> "ANCHOR_ROUTE_WITH_COMPETING_DECLARATIONS_UNRESOLVED".equals(r.get("anchorResolution"))), "conflicting enum type names remain unresolved");
            check(first.table("placement-candidates").stream().anyMatch(r -> json(r).contains("COMPUTED_UNSUPPORTED_OFFSET_NO_EVALUATION")), "computed values explicitly unsupported");
            check(first.table("raw-field-facts").stream().anyMatch(r -> "this.width".equals(r.get("fieldIdentity")) && "PLUS_ASSIGNMENT".equals(r.get("operator"))), "compound width assignment raw");
            check(first.table("raw-field-facts").stream().anyMatch(r -> "CHIROCHIROCHIRO".equals(r.get("fieldIdentity")) && json(r).contains("NO_AXIS")), "obfuscated field not given axis");
            String numeric = json(first.table("render-numeric-facts"));
            check(numeric.contains("-0xA"), "negative radix literal exact spelling");
            check(numeric.contains("UNARY_PLUS") && numeric.contains("+7"), "unary plus context");
            check(numeric.contains("UNARY_MINUS") && numeric.contains("8 + 9"), "computed unary context");
            check(numeric.contains("-2147483648"), "minimum int literal source preserved");
            check(first.table("render-numeric-facts").stream().noneMatch(r -> r.get("method").equals("renderNameOnly") || r.get("method").equals("stringOnly") || r.get("method").equals("noCall")), "actual calls required, not method names/comments/strings");
            check(first.table("render-numeric-facts").stream().anyMatch(r -> Boolean.TRUE.equals(r.get("inLambda"))), "lambda numeric fact marked");
            check(!report.contains("SECRET_PAYLOAD_713") && !report.contains("SECRET_RENDER_714") && !report.contains("CFR failed payload"), "no arbitrary payload export");
            check(!report.contains(home.toString()) && !report.contains(portable(home)), "no absolute paths");
            check(artifacts.values().stream().noneMatch(s -> s.contains("\r")), "UTF8/LF artifact framing");
            for (var e : artifacts.entrySet()) if (e.getKey().endsWith(".csv")) {
                List<List<String>> rows = csvRows(e.getValue());
                check(rows.stream().allMatch(r -> r.size() == rows.getFirst().size()), "CSV width " + e.getKey());
            }
            var literals = first.table("render-numeric-facts").stream().filter(r -> r.get("owner").equals(pkg + ".Hud.Nested")).toList();
            for (var r : literals) {
                @SuppressWarnings("unchecked") Map<String, Object> literal = (Map<String, Object>)r.get("literal");
                String source = utf8(Files.readAllBytes(root.resolve((String)r.get("source"))));
                check(source.substring(((Number)r.get("start")).intValue(), ((Number)r.get("end")).intValue()).equals(literal.get("expression")), "literal source range exact");
            }
            Index second = extract(root, files, traces(trace.toString(), hash(traceBytes))); verifyPreservation(second, root, files);
            check(artifacts.equals(artifacts(second)), "independent extraction byte determinism");
            check(redact("accept(\"private\", /*hidden*/ -2)").equals("accept(<redacted-string>, /*redacted-comment*/ -2)"), "comment and string redaction");
            check(!redact("\"\"\"\nprivate block\n\"\"\"").contains("private"), "text block redaction");
            check(redact("\\" + "u0022private").equals("<redacted:unicode-escape-slice>"), "Unicode escape conservatively suppressed");
            rejects(() -> traces("moduleId,status,candidateClass,source\na,OK,com.moonsworth.X,../X.java\n", ""), "path traversal rejected");
            rejects(() -> arguments(new String[]{"--output", "x", "--output", "y"}), "duplicate CLI rejected");
            rejects(() -> arguments(new String[]{"--output", "x"}), "incomplete CLI rejected");
            rejects(() -> guardOutput(home.resolve("elsewhere"), root, tracesFile, files), "output root restricted");
            Path aliasOutput = home.resolve("alias-output"); Files.createDirectories(aliasOutput);
            guardDestinations(aliasOutput, files); check(true, "non-alias destination accepted");
            Path link = aliasOutput.resolve("source-alias.java");
            Files.createLink(link, files.getFirst());
            rejects(() -> guardDestinations(aliasOutput, files), "hard-linked source alias rejected");
            Files.delete(link);
            Path traceLink = aliasOutput.resolve("trace-alias.csv"); Files.createLink(traceLink, tracesFile);
            rejects(() -> guardDestinations(aliasOutput, List.of(tracesFile)), "hard-linked trace alias rejected"); Files.delete(traceLink);
            Path duplicateA = aliasOutput.resolve("a.csv"), duplicateB = aliasOutput.resolve("b.csv");
            Files.writeString(duplicateA, "fixture"); Files.createLink(duplicateB, duplicateA);
            rejects(() -> guardDestinations(aliasOutput, List.of()), "hard-linked output pair rejected");
            Files.delete(duplicateB); Files.delete(duplicateA);
            Path mutation = root.resolve(path + "/Plain.java"); byte[] saved = Files.readAllBytes(mutation);
            Files.writeString(mutation, " ", StandardCharsets.UTF_8, StandardOpenOption.APPEND);
            rejects(() -> verifyPreservation(first, root, files), "source mutation detected"); Files.write(mutation, saved);
            Path invalidUtf8 = root.resolve("Invalid.java"); Files.write(invalidUtf8, new byte[]{(byte)0xc3, (byte)0x28});
            Index invalid = extract(root, sources(root), traces(trace.toString(), hash(traceBytes)));
            verifyPreservation(invalid, root, sources(root));
            check(invalid.table("source-coverage").stream().anyMatch(r -> r.get("source").equals("Invalid.java") && r.get("status").equals("READ_FAILED")
                    && Boolean.FALSE.equals(r.get("parseAttempted")) && r.get("preservation").equals("UNCHANGED")), "strict UTF8 read failure explicit, bytes preserved");
            Files.delete(invalidUtf8);
            Path enumFile = root.resolve(ENUM_SOURCE); byte[] enumBytes = Files.readAllBytes(enumFile); Files.delete(enumFile);
            Index missingEnum = extract(root, sources(root), traces(trace.toString(), hash(traceBytes)));
            check(missingEnum.anchorConstants.isEmpty() && artifacts(missingEnum).get("report.json").contains("MISSING_OR_UNRESOLVED"), "missing anchor enum explicit, no invented constants");
            Files.write(enumFile, enumBytes);
            check(hash(Files.readAllBytes(tracesFile)).equals(hash(traceBytes)), "trace source preserved");
            System.out.println("SELF_TEST_OK assertions=" + assertions + " sources=" + files.size() + " modules=" + traces.modules.size());
        } finally {
            try (var walk = Files.walk(home)) {
                for (Path p : walk.sorted(Comparator.reverseOrder()).toList()) Files.delete(p);
            }
        }
    }
}
