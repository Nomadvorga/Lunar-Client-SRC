import com.sun.source.tree.*;
import com.sun.source.util.JavacTask;
import com.sun.source.util.SourcePositions;
import com.sun.source.util.TreePathScanner;
import com.sun.source.util.Trees;
import java.io.IOException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import java.util.regex.Pattern;
import javax.tools.*;

/** Independent JDK 21 source launcher. Input trees are parsed, never attributed or executed. */
public final class NativeModuleTrace {
    static final String APOLLO = "com.lunarclient.apollo.mods.impl.";
    static final String NATIVE = "com.moonsworth.";
    // Observed namespace, not a semantic alias for individual obfuscated classes.
    static final String SETTING_FAMILY = "com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.";
    static final String HELP = """
            NativeModuleTrace (full JDK 21; no dependencies)
              java tools/deobfuscation/NativeModuleTrace.java --self-test
              java tools/deobfuscation/NativeModuleTrace.java --help
              java tools/deobfuscation/NativeModuleTrace.java --source-root <directory>
                --options-csv <inventory.csv> --json <output.json> --csv <output.csv>

            All four extraction arguments are required, in any order. All .java sources
            are scanned and parse-attempted, one compilation unit at a time. Parse errors
            are retained, including recovered-tree evidence. No analyze/generate phase,
            classpath lookup, annotation processing, source execution, or dependencies.
            ID_LITERAL_MATCH means candidate only, never completed behavioral proof.
            Output paths must be distinct and outside all read-only inputs (including
            symlink/hard-link aliases). No source code or arbitrary string values copied.
            --self-test uses synthetic fixtures only, offline. Exit 0: success (including
            retained source parse failures); exit 2: invalid CLI/input or extraction I/O.
            """;

    static Map<String, Object> obj(Object... pairs) {
        Map<String, Object> m = new LinkedHashMap<>();
        for (int i = 0; i < pairs.length; i += 2) m.put((String)pairs[i], pairs[i + 1]);
        return m;
    }
    static String portable(Path p) { return p.toString().replace('\\', '/'); }
    static String normalize(String id) { return id.replace("-", "").replace("_", "").toLowerCase(Locale.ROOT); }
    static String hash(byte[] b) {
        try { return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(b)); }
        catch (java.security.NoSuchAlgorithmException e) { throw new AssertionError(e); }
    }
    static String hash(String s) { return hash(s.getBytes(StandardCharsets.UTF_8)); }
    static String simple(String name) { return name.substring(name.lastIndexOf('.') + 1); }
    static final Pattern SAFE_KEY = Pattern.compile("[A-Za-z][A-Za-z0-9_.-]{0,95}");
    static final Pattern SAFE_ID = Pattern.compile("[A-Za-z0-9][A-Za-z0-9_.:-]{0,127}");

    static final class Module {
        final String id, holder;
        final List<Map<String, Object>> options = new ArrayList<>();
        final Set<String> fields = new TreeSet<>();
        final List<NativeClass> candidates = new ArrayList<>();
        final List<String> references = new ArrayList<>();
        Module(String id, String holder) { this.id = id; this.holder = holder; }
        String status() { return candidates.isEmpty() ? "UNMATCHED" : candidates.size() == 1 ? "UNIQUE_CANDIDATE" : "AMBIGUOUS"; }
    }
    record Inventory(List<Module> modules, String sha256, int declarations) {}
    record IdLiteral(String value, long methodLine, long returnLine) {}
    static final class NativeClass {
        final String id, name, binaryStyle, parent, source, kind;
        final long line, column, endLine;
        final boolean addressable;
        final Set<String> declaredFields = new HashSet<>();
        final List<IdLiteral> literals = new ArrayList<>();
        final Map<String, Object> detail;
        final List<String> constructorSites = new ArrayList<>(), ownedReferences = new ArrayList<>();
        NativeClass(String id, String name, String binaryStyle, String parent, String source,
                    String kind, long line, long column, long endLine, boolean addressable, Map<String, Object> detail) {
            this.id = id; this.name = name; this.binaryStyle = binaryStyle; this.parent = parent;
            this.source = source; this.kind = kind; this.line = line; this.column = column; this.endLine = endLine;
            this.addressable = addressable; this.detail = detail;
        }
    }
    static final class Unit {
        final String source, pkg;
        final List<String> imports = new ArrayList<>(), stars = new ArrayList<>();
        final List<String> staticImports = new ArrayList<>(), staticStars = new ArrayList<>();
        boolean declarationFile;
        Unit(String source, String pkg) { this.source = source; this.pkg = pkg; }
    }
    record Symbol(String id, String name, String parent, String source, long line, boolean addressable,
                  String superclass, List<String> interfaces, Unit unit) {}
    record NewSite(Unit unit, String owner, String lexicalName, String method, long methodLine,
                   long line, String type, List<String> arguments, boolean inLambda) {}
    record Route(String name, String via) {}
    static final class Index {
        final Inventory inventory;
        final List<Map<String, Object>> coverage = new ArrayList<>(), references = new ArrayList<>();
        final List<Map<String, Object>> constructorSites = new ArrayList<>();
        final List<NativeClass> literalClasses = new ArrayList<>();
        final List<Symbol> symbols = new ArrayList<>();
        final List<NewSite> newSites = new ArrayList<>();
        final Map<String, NativeClass> details = new TreeMap<>();
        final Map<String, Module> holders = new TreeMap<>();
        int detailReparses;
        Index(Inventory inventory) {
            this.inventory = inventory;
            for (Module m : inventory.modules) holders.put(APOLLO + m.holder, m);
        }
    }

    public static void main(String[] args) {
        try {
            if (Runtime.version().feature() != 21) throw new IllegalArgumentException("Use the project's full JDK 21");
            if (args.length == 1 && args[0].equals("--help")) { System.out.print(HELP); return; }
            if (args.length == 1 && args[0].equals("--self-test")) { selfTest(); return; }
            Map<String, String> cli = arguments(args);
            Path root = Path.of(cli.get("--source-root")).toRealPath();
            Path options = Path.of(cli.get("--options-csv")).toRealPath();
            if (!Files.isDirectory(root) || !Files.isRegularFile(options)) throw new IllegalArgumentException("Invalid read-only inputs");
            List<Path> files = sources(root);
            Path json = outputPath(Path.of(cli.get("--json")), root, options, files);
            Path csv = outputPath(Path.of(cli.get("--csv")), root, options, files);
            if (json.equals(csv) || sameFile(json, csv)) throw new IllegalArgumentException("Outputs must be distinct");
            byte[] inventoryBytes = Files.readAllBytes(options);
            Inventory inventory = inventory(StandardCharsets.UTF_8.newDecoder().decode(java.nio.ByteBuffer.wrap(inventoryBytes)).toString(), hash(inventoryBytes));
            Index index = extract(root, files, inventory);
            String jsonText = artifactJson(document(index)), csvText = csv(index);
            Files.createDirectories(json.getParent());
            Files.createDirectories(csv.getParent());
            Files.writeString(json, jsonText, StandardCharsets.UTF_8);
            Files.writeString(csv, csvText, StandardCharsets.UTF_8);
            System.out.println("SUMMARY " + json(stats(index)));
            System.out.println("UNMATCHED " + json(ids(index, "UNMATCHED")));
            System.out.println("AMBIGUOUS " + json(ids(index, "AMBIGUOUS")));
            System.out.println("JSON SHA-256 " + hash(jsonText));
            System.out.println("CSV SHA-256 " + hash(csvText));
            System.out.println("OUTPUT_BYTES json=" + jsonText.getBytes(StandardCharsets.UTF_8).length
                    + " csv=" + csvText.getBytes(StandardCharsets.UTF_8).length);
        } catch (IOException | IllegalArgumentException ex) {
            // Never print input source strings, absolute paths, or compiler exceptions.
            System.err.println("ERROR " + ex.getClass().getSimpleName() + ": "
                    + (ex instanceof IllegalArgumentException ? ex.getMessage() : "Input/output operation failed"));
            System.exit(2);
        }
    }

    static Map<String, String> arguments(String[] args) {
        Set<String> allowed = Set.of("--source-root", "--options-csv", "--json", "--csv");
        Map<String, String> result = new TreeMap<>();
        for (int i = 0; i < args.length; i += 2) {
            if (!allowed.contains(args[i]) || i + 1 >= args.length || args[i + 1].isBlank() || args[i + 1].startsWith("--"))
                throw new IllegalArgumentException("Unknown/incomplete argument; use --help");
            if (result.putIfAbsent(args[i], args[i + 1]) != null) throw new IllegalArgumentException("Duplicate argument; use --help");
        }
        if (!result.keySet().equals(allowed)) throw new IllegalArgumentException("All four extraction arguments required; use --help");
        return result;
    }
    static List<Path> sources(Path root) throws IOException {
        try (var walk = Files.walk(root)) {
            List<Path> entries = walk.sorted(Comparator.comparing(p -> portable(root.relativize(p)))).toList();
            for (Path p : entries) if (Files.isSymbolicLink(p)) throw new IllegalArgumentException("Symlink in source tree is unsupported");
            List<Path> files = entries.stream().filter(p -> Files.isRegularFile(p) && p.toString().endsWith(".java")).toList();
            if (files.isEmpty()) throw new IllegalArgumentException("No Java sources found");
            return files;
        }
    }
    static boolean sameFile(Path a, Path b) throws IOException { return Files.exists(a) && Files.exists(b) && Files.isSameFile(a, b); }
    static Path outputPath(Path p, Path root, Path inventory, List<Path> inputs) throws IOException {
        Path absolute = p.toAbsolutePath().normalize(), ancestor = absolute;
        while (!Files.exists(ancestor, LinkOption.NOFOLLOW_LINKS)) ancestor = ancestor.getParent();
        Path resolved = ancestor.toRealPath().resolve(ancestor.relativize(absolute)).normalize();
        if (resolved.startsWith(root) || resolved.equals(inventory) || sameFile(resolved, inventory))
            throw new IllegalArgumentException("Output aliases a read-only input");
        if (Files.isDirectory(resolved)) throw new IllegalArgumentException("Output is a directory");
        if (Files.exists(resolved)) for (Path input : inputs) if (sameFile(resolved, input))
            throw new IllegalArgumentException("Output hard-links a read-only source");
        return resolved;
    }

    // RFC-4180-style reader: quoted commas, doubled quotes and embedded newlines.
    static List<List<String>> csvRows(String text) {
        List<List<String>> rows = new ArrayList<>();
        List<String> row = new ArrayList<>(); StringBuilder cell = new StringBuilder();
        boolean quoted = false, closed = false, started = false;
        if (text.startsWith("\ufeff")) text = text.substring(1);
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (quoted) {
                if (c == '"' && i + 1 < text.length() && text.charAt(i + 1) == '"') { cell.append('"'); i++; }
                else if (c == '"') { quoted = false; closed = true; }
                else cell.append(c);
            } else if (c == ',' || c == '\r' || c == '\n') {
                row.add(cell.toString()); cell.setLength(0); closed = false; started = false;
                if (c != ',') {
                    rows.add(row); row = new ArrayList<>();
                    if (c == '\r' && i + 1 < text.length() && text.charAt(i + 1) == '\n') i++;
                }
            } else if (c == '"' && !started && !closed) { quoted = true; started = true; }
            else {
                if (closed || c == '"') throw new IllegalArgumentException("Malformed inventory CSV quoting");
                cell.append(c); started = true;
            }
        }
        if (quoted) throw new IllegalArgumentException("Unclosed inventory CSV quote");
        if (!row.isEmpty() || started || closed) { row.add(cell.toString()); rows.add(row); }
        return rows;
    }
    static Inventory inventory(String text, String sha) {
        List<List<String>> rows = csvRows(text);
        if (rows.size() < 2) throw new IllegalArgumentException("Inventory has no declarations");
        List<String> header = rows.getFirst();
        List<String> required = List.of("moduleId", "moduleClass", "field", "node", "type", "source", "line");
        if (new HashSet<>(header).size() != header.size() || !header.containsAll(required))
            throw new IllegalArgumentException("Inventory is missing required unique columns");
        Map<String, Module> modules = new TreeMap<>(); Map<String, String> holderIds = new HashMap<>();
        for (int r = 1; r < rows.size(); r++) {
            List<String> row = rows.get(r);
            if (row.size() != header.size()) throw new IllegalArgumentException("Inventory CSV width mismatch");
            Map<String, String> v = new HashMap<>();
            for (String key : required) v.put(key, row.get(header.indexOf(key)));
            String id = v.get("moduleId"), holder = v.get("moduleClass"), field = v.get("field");
            if (!SAFE_ID.matcher(id).matches() || !holder.matches("Mod[A-Za-z0-9_]+") || !field.matches("[A-Za-z_$][A-Za-z0-9_$]*"))
                throw new IllegalArgumentException("Unsupported inventory identity");
            String prior = holderIds.putIfAbsent(holder, id);
            if (prior != null && !prior.equals(id)) throw new IllegalArgumentException("Inventory holder has conflicting IDs");
            Module m = modules.computeIfAbsent(id + "\u0000" + holder, k -> new Module(id, holder));
            if (!m.fields.add(field)) throw new IllegalArgumentException("Duplicate inventory field");
            long line;
            try { line = Long.parseLong(v.get("line")); } catch (NumberFormatException e) { throw new IllegalArgumentException("Invalid inventory source line"); }
            if (line < 1 || !v.get("source").equals(holder + ".java") || !SAFE_KEY.matcher(v.get("node")).matches()
                    || !v.get("type").matches("[A-Za-z][A-Za-z0-9_]*")) throw new IllegalArgumentException("Unsupported inventory evidence");
            m.options.add(obj("field", field, "node", v.get("node"), "type", v.get("type"),
                    "source", "com/lunarclient/apollo/mods/impl/" + v.get("source"), "line", line));
        }
        for (Module m : modules.values()) m.options.sort(Comparator.comparing(o -> (String)o.get("field")));
        return new Inventory(new ArrayList<>(modules.values()), sha, rows.size() - 1);
    }

    static Index extract(Path root, List<Path> files, Inventory inventory) throws IOException {
        Index index = new Index(inventory);
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        if (compiler == null) throw new IllegalArgumentException("Full JDK compiler is required");
        try (StandardJavaFileManager fm = compiler.getStandardFileManager(null, Locale.ROOT, StandardCharsets.UTF_8)) {
            for (Path file : files) {
                String relative = portable(root.relativize(file));
                try {
                    byte[] bytes = Files.readAllBytes(file);
                    String text = StandardCharsets.UTF_8.newDecoder().decode(java.nio.ByteBuffer.wrap(bytes)).toString();
                    parse(compiler, fm, index, relative, text, hash(bytes), null);
                } catch (IOException ex) {
                    index.coverage.add(obj("source", relative, "sha256", null, "scanned", false,
                            "parseAttempted", false, "treeReturned", false, "status", "READ_FAILED",
                            "diagnostics", List.of(obj("kind", "ERROR", "code", "io.read.or.utf8",
                                    "line", -1, "column", -1, "diagnosis", "Source could not be read as strict UTF-8")),
                            "commentEvidence", List.of()));
                }
            }
            linkCandidates(index);
            // Parse only source files of syntactically resolved superclass/interface chains
            // again for inherited review facts. Main coverage remains one entry per input.
            collectSupport(root, compiler, fm, index);
        }
        linkSites(index);
        return index;
    }

    static JavaFileObject memorySource(String path, String text) {
        return new SimpleJavaFileObject(URI.create("mem:///" + path.replace(" ", "%20")), JavaFileObject.Kind.SOURCE) {
            @Override public CharSequence getCharContent(boolean ignoreEncodingErrors) { return text; }
        };
    }
    static void parse(JavaCompiler compiler, StandardJavaFileManager fm, Index index, String path,
                      String text, String sha, Set<String> detailTargets) {
        DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
        boolean treeReturned = false; String failure = null;
        int classesBefore = index.symbols.size(), newBefore = index.newSites.size(), refBefore = index.references.size();
        try {
            JavacTask task = (JavacTask)compiler.getTask(null, fm, diagnostics,
                    List.of("-proc:none", "--release", "21", "-Xlint:none", "-Xmaxerrs", "100000", "-Xmaxwarns", "100000"),
                    null, List.of(memorySource(path, text)));
            for (CompilationUnitTree tree : task.parse()) {
                treeReturned = true;
                new Scanner(index, tree, Trees.instance(task).getSourcePositions(), path, detailTargets).scan(tree, null);
            }
        } catch (IOException | RuntimeException ex) {
            // A failed visitor/parse is never silently counted as a complete tree scan.
            failure = ex.getClass().getSimpleName();
        }
        if (detailTargets != null) {
            index.detailReparses++;
            if (failure != null) throw new IllegalArgumentException("Support detail parse failed; main coverage retained in memory");
            return;
        }
        List<Map<String, Object>> ds = new ArrayList<>();
        for (Diagnostic<? extends JavaFileObject> d : diagnostics.getDiagnostics())
            ds.add(obj("kind", d.getKind().name(), "code", d.getCode(), "line", d.getLineNumber(),
                    "column", d.getColumnNumber(), "diagnosis", diagnosis(d.getCode())));
        if (failure != null) ds.add(obj("kind", "ERROR", "code", "tool.parse.or.scan." + failure,
                "line", -1, "column", -1, "diagnosis", "Parser/visitor did not finish; extracted facts may be incomplete"));
        boolean errors = ds.stream().anyMatch(d -> d.get("kind").equals("ERROR"));
        index.coverage.add(obj("source", path, "sha256", sha, "scanned", true, "parseAttempted", true,
                "treeReturned", treeReturned, "treeScanCompleted", failure == null && treeReturned,
                "status", failure != null || !treeReturned ? "PARSE_FAILED" : errors ? "PARSED_WITH_ERRORS" : "PARSED",
                "lines", text.lines().count(), "bytes", text.getBytes(StandardCharsets.UTF_8).length,
                "classDeclarations", index.symbols.size() - classesBefore,
                "newClassExpressions", index.newSites.size() - newBefore,
                "apolloReferences", index.references.size() - refBefore,
                "diagnostics", ds, "commentEvidence", commentEvidence(text)));
    }
    static String diagnosis(String code) {
        if (code.contains("expected")) return "Required Java token or construct missing (diagnostic code specifies category)";
        if (code.contains("illegal.start")) return "Illegal start of Java construct";
        if (code.contains("not.stmt")) return "Expression is not a Java statement";
        if (code.contains("unclosed")) return "Unclosed Java literal or comment";
        if (code.contains("premature.eof")) return "Unexpected end of source";
        if (code.contains("invalid.meth.decl")) return "Invalid method declaration or missing return type";
        if (code.contains("else.without.if")) return "Else without a corresponding if";
        if (code.contains("catch.without.try")) return "Catch without a corresponding try";
        if (code.contains("try.without")) return "Incomplete try statement";
        if (code.contains("illegal.char")) return "Illegal character in Java source";
        if (code.contains("invalid.yield")) return "Invalid yield statement";
        return "Java parser diagnostic; code retained, source-bearing message omitted";
    }

    // Physical comment evidence only. Bodies are not copied. Ordinary CFR headers
    // are classified, not interpreted as executable facts. javac remains authoritative.
    static List<Map<String, Object>> commentEvidence(String s) {
        List<Map<String, Object>> result = new ArrayList<>();
        long line = 1;
        for (int i = 0; i < s.length();) {
            char c = s.charAt(i);
            if (physicalNewline(s, i)) { line++; i++; continue; }
            if (c == '"' || c == '\'') {
                boolean block = c == '"' && s.startsWith("\"\"\"", i);
                i += block ? 3 : 1;
                while (i < s.length()) {
                    if (physicalNewline(s, i)) line++;
                    if (s.charAt(i) == '\\') {
                        if (i + 1 < s.length() && physicalNewline(s, i + 1)) line++;
                        i += Math.min(2, s.length() - i); continue;
                    }
                    if (block ? s.startsWith("\"\"\"", i) : s.charAt(i) == c) { i += block ? 3 : 1; break; }
                    i++;
                }
                continue;
            }
            if (c == '/' && i + 1 < s.length() && (s.charAt(i + 1) == '*' || s.charAt(i + 1) == '/')) {
                boolean block = s.charAt(i + 1) == '*'; int start = i; long startLine = line; i += 2;
                while (i < s.length() && (block ? !s.startsWith("*/", i) : s.charAt(i) != '\n' && s.charAt(i) != '\r')) {
                    if (physicalNewline(s, i)) line++;
                    i++;
                }
                if (block && i < s.length()) i += 2;
                String body = s.substring(start, i).toLowerCase(Locale.ROOT);
                List<String> markers = new ArrayList<>();
                if (body.contains("could not load the following classes")) markers.add("CFR_MISSING_CLASSES_COMMENT");
                if (body.contains("warning")) markers.add("WARNING_COMMENT");
                if (body.contains("failed to decompile") || body.contains("unable to decompile") || body.contains("could not decompile")
                        || body.contains("decompilation failed") || body.contains("decompiling failed")) markers.add("DECOMPILATION_FAILURE_COMMENT");
                if (body.contains("exception") || body.contains("illegal") || body.contains("malformed")) markers.add("EXCEPTION_OR_MALFORMED_COMMENT");
                if (body.contains("removed") || body.contains("synthetic")) markers.add("REMOVED_OR_SYNTHETIC_COMMENT");
                if (!markers.isEmpty()) result.add(obj("line", startLine, "endLine", line, "markers", markers,
                        "evidence", "COMMENT_ONLY_NOT_EXECUTABLE"));
                continue;
            }
            i++;
        }
        return result;
    }
    static boolean physicalNewline(String s, int i) {
        return s.charAt(i) == '\n' || s.charAt(i) == '\r' && (i + 1 == s.length() || s.charAt(i + 1) != '\n');
    }

    static final class Scanner extends TreePathScanner<Void, Void> {
        final Index index; final CompilationUnitTree tree; final SourcePositions positions;
        final Unit unit; final Set<String> detailTargets;
        final Deque<NativeClass> owners = new ArrayDeque<>();
        final Deque<Map<String, Object>> methods = new ArrayDeque<>();
        int lambdaDepth; String field;
        Scanner(Index index, CompilationUnitTree tree, SourcePositions positions, String path, Set<String> targets) {
            this.index = index; this.tree = tree; this.positions = positions; this.detailTargets = targets;
            this.unit = new Unit(path, tree.getPackageName() == null ? "" : tree.getPackageName().toString());
            for (ImportTree imp : tree.getImports()) {
                String name = imp.getQualifiedIdentifier().toString();
                if (imp.isStatic()) {
                    if (name.endsWith(".*")) unit.staticStars.add(name.substring(0, name.length() - 2));
                    else unit.staticImports.add(name);
                } else if (name.endsWith(".*")) unit.stars.add(name.substring(0, name.length() - 2));
                else unit.imports.add(name);
            }
            for (Tree decl : tree.getTypeDecls()) if (decl instanceof ClassTree ct && index.holders.containsKey(unit.pkg + "." + ct.getSimpleName()))
                unit.declarationFile = true;
        }
        long line(Tree t) { return sourceLine(t == null ? -1 : positions.getStartPosition(tree, t)); }
        long column(Tree t) { long p = positions.getStartPosition(tree, t); return p < 0 ? -1 : tree.getLineMap().getColumnNumber(p); }
        long identifierLine(Tree t, String name) { long p = positions.getEndPosition(tree, t); return p < 0 ? line(t) : sourceLine(Math.max(0, p - name.length())); }
        long endLine(Tree t) { long p = positions.getEndPosition(tree, t); return sourceLine(p < 0 ? p : Math.max(0, p - 1)); }
        long sourceLine(long p) { return p < 0 ? -1 : tree.getLineMap().getLineNumber(p); }
        NativeClass owner() { return owners.peek(); }
        Map<String, Object> method() { return methods.peek(); }
        String ownerId() { return owner() == null ? null : owner().id; }
        String lexicalName() { return owner() == null ? "" : owner().name; }
        String methodName() { return method() == null ? null : (String)method().get("name"); }
        long methodLine() { return method() == null ? -1 : (long)method().get("line"); }
        boolean detailed() { return owner() != null && owner().detail != null; }
        @SuppressWarnings("unchecked") List<Map<String, Object>> facts(String key) { return (List<Map<String, Object>>)owner().detail.get(key); }
        @SuppressWarnings("unchecked") List<Map<String, Object>> calls() { return (List<Map<String, Object>>)method().get("bridgeCalls"); }

        @Override public Void visitImport(ImportTree t, Void v) { return null; }
        @Override public Void visitClass(ClassTree t, Void v) {
            NativeClass parent = owner();
            Tree enclosing = getCurrentPath().getParentPath() == null ? null : getCurrentPath().getParentPath().getLeaf();
            boolean member = parent != null && enclosing instanceof ClassTree;
            boolean top = parent == null && enclosing instanceof CompilationUnitTree;
            boolean named = !t.getSimpleName().toString().isEmpty();
            boolean addressable = named && (top || member && parent.addressable);
            String component = named ? t.getSimpleName().toString() : "<anonymous>";
            if (!top && !member) component += "@" + line(t) + ":" + column(t);
            String name = parent == null ? (unit.pkg.isEmpty() ? "" : unit.pkg + ".") + component : parent.name + "." + component;
            String binaryStyle = addressable ? parent == null ? name : parent.binaryStyle + "$" + component : null;
            String id = unit.source + ":" + line(t) + ":" + column(t);
            List<IdLiteral> literals = new ArrayList<>();
            if (unit.pkg.equals("com.moonsworth") || unit.pkg.startsWith(NATIVE)) {
                for (Tree memberTree : t.getMembers()) if (memberTree instanceof MethodTree m) {
                    IdLiteral literal = literalId(m);
                    if (literal != null) literals.add(literal);
                }
            }
            boolean include = (detailTargets == null ? !literals.isEmpty() : detailTargets.contains(id))
                    || parent != null && parent.detail != null;
            Map<String, Object> detail = include ? obj("superclass", type(t.getExtendsClause()),
                    "interfaces", t.getImplementsClause().stream().map(NativeModuleTrace::type).toList(),
                    "modifiers", t.getModifiers().getFlags().stream().map(Object::toString).sorted().toList(),
                    "methods", new ArrayList<Map<String, Object>>(), "fields", new ArrayList<Map<String, Object>>(),
                    "keyedFieldConstructions", new ArrayList<Map<String, Object>>(), "initializerBridgeCalls", new ArrayList<Map<String, Object>>()) : null;
            NativeClass nc = new NativeClass(id, name, binaryStyle, parent == null ? null : parent.id, unit.source,
                    t.getKind().name(), line(t), column(t), endLine(t), addressable, detail);
            nc.literals.addAll(literals);
            for (Tree memberTree : t.getMembers()) if (memberTree instanceof VariableTree f) nc.declaredFields.add(f.getName().toString());
            if (detailTargets == null) {
                index.symbols.add(new Symbol(id, name, nc.parent, unit.source, line(t), addressable,
                        type(t.getExtendsClause()), t.getImplementsClause().stream().map(NativeModuleTrace::type).toList(), unit));
                if (!literals.isEmpty()) index.literalClasses.add(nc);
            }
            if (include) index.details.putIfAbsent(id, nc);
            List<Map<String, Object>> outerMethods = new ArrayList<>(methods); methods.clear();
            int oldLambda = lambdaDepth; String oldField = field; lambdaDepth = 0; field = null;
            owners.push(nc);
            super.visitClass(t, v);
            owners.pop(); lambdaDepth = oldLambda; field = oldField;
            for (int i = outerMethods.size() - 1; i >= 0; i--) methods.push(outerMethods.get(i));
            return null;
        }
        IdLiteral literalId(MethodTree m) {
            if (!m.getName().contentEquals("getId") || !m.getParameters().isEmpty() || m.getReturnType() == null
                    || !(type(m.getReturnType()).equals("String") || type(m.getReturnType()).equals("java.lang.String"))
                    || m.getBody() == null || m.getBody().getStatements().size() != 1) return null;
            if (m.getBody().getStatements().getFirst() instanceof ReturnTree r
                    && r.getExpression() instanceof LiteralTree l && l.getValue() instanceof String s)
                return new IdLiteral(s, line(m), line(r));
            return null;
        }
        @Override public Void visitMethod(MethodTree t, Void v) {
            Map<String, Object> m = obj("name", t.getReturnType() == null ? "<init>" : t.getName().toString(),
                    "line", line(t), "endLine", endLine(t), "returnType", type(t.getReturnType()),
                    "parameterTypes", t.getParameters().stream().map(p -> type(p.getType())).toList(),
                    "modifiers", t.getModifiers().getFlags().stream().map(Object::toString).sorted().toList(),
                    "hasBody", t.getBody() != null, "bridgeCalls", new ArrayList<Map<String, Object>>(),
                    "constructorDelegations", new ArrayList<Map<String, Object>>(),
                    "constructorFieldAssignments", new ArrayList<Map<String, Object>>());
            if (detailed()) facts("methods").add(m);
            methods.push(m); super.visitMethod(t, v); methods.pop(); return null;
        }
        @Override public Void visitVariable(VariableTree t, Void v) {
            Tree p = getCurrentPath().getParentPath().getLeaf();
            String oldField = field;
            if (p instanceof ClassTree) {
                field = t.getName().toString();
                if (detailed()) {
                    facts("fields").add(obj("name", field, "line", line(t), "type", type(t.getType()),
                            "modifiers", t.getModifiers().getFlags().stream().map(Object::toString).sorted().toList(),
                            "initializerShape", t.getInitializer() == null ? null : shape(t.getInitializer()),
                            "stateEvidence", t.getInitializer() == null ? "NO_EXPLICIT_INITIALIZER" : "EXPLICIT_INITIALIZER_SYNTAX"));
                    keyedConstruction(t.getInitializer());
                }
            }
            super.visitVariable(t, v); field = oldField; return null;
        }
        void keyedConstruction(ExpressionTree e) {
            // Fluent chains are not evaluated. Retain only their base new-expression.
            while (e instanceof MethodInvocationTree call && call.getMethodSelect() instanceof MemberSelectTree select) e = select.getExpression();
            if (!(e instanceof NewClassTree n)) return;
            List<Map<String, Object>> settingRoutes = new ArrayList<>();
            for (Route route : routes(unit, lexicalName(), type(n.getIdentifier())))
                if (route.name.startsWith(SETTING_FAMILY)) settingRoutes.add(obj("type", route.name, "resolution", route.via));
            if (settingRoutes.isEmpty()) return;
            List<? extends ExpressionTree> args = n.getArguments();
            int keyIndex = !args.isEmpty() && args.getFirst() instanceof LiteralTree ? 0
                    : args.size() > 1 && isThis(args.getFirst()) ? 1 : -1;
            if (keyIndex < 0 || !(args.get(keyIndex) instanceof LiteralTree l) || !(l.getValue() instanceof String key)
                    || !SAFE_KEY.matcher(key).matches()) return;
            facts("keyedFieldConstructions").add(obj("field", field, "line", line(n), "key", key,
                    "keyLine", line(l), "keyArgumentIndex", keyIndex, "constructedType", type(n.getIdentifier()),
                    "settingFamilyRoutes", settingRoutes,
                    "argumentShapes", args.stream().map(NativeModuleTrace::shape).toList(),
                    "evidence", "KEYED_FIELD_CONSTRUCTION_SYNTAX", "settingSemanticsProven", false));
        }
        @Override public Void visitLambdaExpression(LambdaExpressionTree t, Void v) {
            lambdaDepth++; super.visitLambdaExpression(t, v); lambdaDepth--; return null;
        }
        @Override public Void visitMethodInvocation(MethodInvocationTree t, Void v) {
            String name = callName(t);
            if (detailed() && name.startsWith("bridge$")) {
                Map<String, Object> call = obj("name", name, "line", identifierLine(t.getMethodSelect(), name),
                        "expressionLine", line(t), "argumentCount", t.getArguments().size(),
                        "receiverShape", t.getMethodSelect() instanceof MemberSelectTree s ? shape(s.getExpression()) : null,
                        "inLambda", lambdaDepth > 0, "field", field, "evidence", "METHOD_INVOCATION_SYNTAX");
                if (method() != null) calls().add(call); else facts("initializerBridgeCalls").add(call);
            }
            if (detailed() && method() != null && methodName().equals("<init>") && (name.equals("super") || name.equals("this"))) {
                @SuppressWarnings("unchecked") List<Map<String, Object>> delegations = (List<Map<String, Object>>)method().get("constructorDelegations");
                delegations.add(obj("target", name, "line", line(t), "argumentShapes", t.getArguments().stream().map(NativeModuleTrace::shape).toList(),
                        "evidence", "CONSTRUCTOR_DELEGATION_SYNTAX", "enabledStateInferred", false));
            }
            return super.visitMethodInvocation(t, v);
        }
        @Override public Void visitAssignment(AssignmentTree t, Void v) {
            if (detailed() && method() != null && methodName().equals("<init>")) {
                String target = t.getVariable() instanceof MemberSelectTree s && s.getExpression() instanceof IdentifierTree i && i.getName().contentEquals("this")
                        ? s.getIdentifier().toString() : t.getVariable() instanceof IdentifierTree i ? i.getName().toString() : null;
                if (target != null && owner().declaredFields.contains(target)) {
                    @SuppressWarnings("unchecked") List<Map<String, Object>> assignments = (List<Map<String, Object>>)method().get("constructorFieldAssignments");
                    assignments.add(obj("field", target, "line", line(t), "valueShape", shape(t.getExpression()),
                            "inLambda", lambdaDepth > 0, "evidence", "CONSTRUCTOR_FIELD_ASSIGNMENT_SYNTAX", "unconditionalDefaultProven", false));
                    String old = field; field = target; keyedConstruction(t.getExpression()); field = old;
                }
            }
            return super.visitAssignment(t, v);
        }
        @Override public Void visitNewClass(NewClassTree t, Void v) {
            if (detailTargets == null) index.newSites.add(new NewSite(unit, ownerId(), lexicalName(), methodName(), methodLine(),
                    line(t), type(t.getIdentifier()), t.getArguments().stream().map(NativeModuleTrace::shape).toList(), lambdaDepth > 0));
            return super.visitNewClass(t, v);
        }
        @Override public Void visitMemberSelect(MemberSelectTree t, Void v) {
            if (detailTargets == null && !unit.declarationFile) {
                String f = t.getIdentifier().toString();
                // No fallback from a token named Mod* to a guessed semantic holder.
                for (Route route : routes(unit, lexicalName(), type(t.getExpression()))) {
                    Module m = index.holders.get(route.name);
                    if (m != null && m.fields.contains(f)) reference(m, f, t, route.via);
                }
            }
            return super.visitMemberSelect(t, v);
        }
        @Override public Void visitIdentifier(IdentifierTree t, Void v) {
            if (detailTargets == null && !unit.declarationFile) {
                String f = t.getName().toString();
                Tree p = getCurrentPath().getParentPath().getLeaf();
                boolean methodSelect = p instanceof MethodInvocationTree call && call.getMethodSelect() == t;
                if (!methodSelect) {
                    for (String imp : unit.staticImports) {
                        int dot = imp.lastIndexOf('.'); Module m = dot < 0 ? null : index.holders.get(imp.substring(0, dot));
                        if (m != null && imp.substring(dot + 1).equals(f) && m.fields.contains(f)) reference(m, f, t, "STATIC_IMPORT_SYNTAX");
                    }
                    for (String imp : unit.staticStars) {
                        Module m = index.holders.get(imp);
                        if (m != null && m.fields.contains(f)) reference(m, f, t, "STATIC_ON_DEMAND_IMPORT_SYNTAX");
                    }
                }
            }
            return super.visitIdentifier(t, v);
        }
        void reference(Module m, String f, Tree t, String via) {
            Map<String, Object> r = obj("source", unit.source, "line", identifierLine(t, f), "expressionLine", line(t), "ownerClass", ownerId(),
                    "method", methodName(), "methodLine", methodLine(), "fieldContext", field, "inLambda", lambdaDepth > 0,
                    "moduleId", m.id, "holder", APOLLO + m.holder, "field", f, "resolution", via,
                    "evidence", "APOLLO_OPTION_FIELD_REFERENCE_SYNTAX", "semanticResolution", false);
            // Different import spellings of one syntax occurrence remain as routes.
            if (!index.references.contains(r)) index.references.add(r);
        }
    }

    static String callName(MethodInvocationTree t) {
        return t.getMethodSelect() instanceof MemberSelectTree s ? s.getIdentifier().toString()
                : t.getMethodSelect() instanceof IdentifierTree i ? i.getName().toString() : "<unknown>";
    }
    static boolean isThis(Tree t) {
        while (t instanceof ParenthesizedTree || t instanceof TypeCastTree)
            t = t instanceof ParenthesizedTree p ? p.getExpression() : ((TypeCastTree)t).getExpression();
        return t instanceof IdentifierTree i && i.getName().contentEquals("this");
    }
    static String type(Tree t) {
        if (t == null) return null;
        return switch (t) {
            case IdentifierTree i -> i.getName().toString();
            case MemberSelectTree s -> type(s.getExpression()) + "." + s.getIdentifier();
            case ParameterizedTypeTree p -> type(p.getType()); // erased syntactic type, no attribution
            case AnnotatedTypeTree a -> type(a.getUnderlyingType());
            case ArrayTypeTree a -> type(a.getType()) + "[]";
            case PrimitiveTypeTree p -> p.getPrimitiveTypeKind().name().toLowerCase(Locale.ROOT);
            default -> "<" + t.getKind().name() + ">";
        };
    }
    static String shape(Tree t) { return shape(t, 0); }
    static String shape(Tree t, int depth) {
        if (t == null) return "null";
        if (depth >= 4) return "<" + t.getKind() + ">";
        String result = switch (t) {
            case LiteralTree l -> l.getValue() instanceof String || l.getValue() instanceof Character ? "<redacted-literal>" : String.valueOf(l.getValue());
            case IdentifierTree i -> i.getName().toString();
            case MemberSelectTree s -> shape(s.getExpression(), depth + 1) + "." + s.getIdentifier();
            case MethodInvocationTree c -> shape(c.getMethodSelect(), depth + 1) + "(" + joinShapes(c.getArguments(), depth + 1) + ")";
            case NewClassTree n -> "new " + type(n.getIdentifier()) + "(" + joinShapes(n.getArguments(), depth + 1) + ")";
            case ParenthesizedTree p -> "(" + shape(p.getExpression(), depth + 1) + ")";
            case UnaryTree u -> "<" + u.getKind() + ">(" + shape(u.getExpression(), depth + 1) + ")";
            case BinaryTree b -> "<" + b.getKind() + ">(" + shape(b.getLeftOperand(), depth + 1) + "," + shape(b.getRightOperand(), depth + 1) + ")";
            case TypeCastTree c -> "(" + type(c.getType()) + ")" + shape(c.getExpression(), depth + 1);
            case NewArrayTree a -> "new " + type(a.getType()) + "[<array>]";
            case MemberReferenceTree r -> shape(r.getQualifierExpression(), depth + 1) + "::" + r.getName();
            default -> "<" + t.getKind() + ">";
        };
        return result.length() > 384 ? "<" + t.getKind() + ":shape-omitted>" : result;
    }
    static String joinShapes(List<? extends Tree> ts, int depth) {
        if (ts.size() > 8) return "<" + ts.size() + " arguments>";
        return String.join(",", ts.stream().map(t -> shape(t, depth)).toList());
    }

    // Candidate routes, not a Java symbol resolver. Never use global simple-name matching.
    static List<Route> routes(Unit unit, String lexical, String name) {
        if (name == null || name.startsWith("<") || name.contains("@")) return List.of();
        LinkedHashSet<Route> routes = new LinkedHashSet<>();
        if (name.startsWith("com.") || name.startsWith("software.") || name.startsWith("mchorse.")) routes.add(new Route(name, "FULLY_QUALIFIED_SYNTAX"));
        String first = name.contains(".") ? name.substring(0, name.indexOf('.')) : name;
        for (String imp : unit.imports) if (simple(imp).equals(first)) routes.add(new Route(imp + name.substring(first.length()), "EXPLICIT_IMPORT_SYNTAX"));
        routes.add(new Route((unit.pkg.isEmpty() ? "" : unit.pkg + ".") + name, "SAME_PACKAGE_SYNTAX"));
        for (String star : unit.stars) routes.add(new Route(star + "." + name, "ON_DEMAND_IMPORT_SYNTAX"));
        for (String scope = lexical; !scope.isEmpty() && !scope.equals(unit.pkg) && scope.startsWith(unit.pkg);) {
            routes.add(new Route(scope + "." + name, "LEXICALLY_ENCLOSING_TYPE_SYNTAX"));
            if (simple(scope).equals(name)) routes.add(new Route(scope, "LEXICAL_SELF_TYPE_SYNTAX"));
            int dot = scope.lastIndexOf('.'); if (dot < 0) break; scope = scope.substring(0, dot);
        }
        return new ArrayList<>(routes);
    }

    static void linkCandidates(Index index) {
        for (Module m : index.inventory.modules) {
            for (NativeClass c : index.literalClasses) if (c.literals.stream().anyMatch(l -> normalize(l.value).equals(normalize(m.id)))) m.candidates.add(c);
            m.candidates.sort(Comparator.comparing(c -> c.id));
        }
    }
    static Map<String, List<Symbol>> symbolsByName(Index index) {
        Map<String, List<Symbol>> result = new TreeMap<>();
        for (Symbol s : index.symbols) if (s.addressable) result.computeIfAbsent(s.name, k -> new ArrayList<>()).add(s);
        return result;
    }
    static List<Map<String, Object>> resolve(Index index, Map<String, List<Symbol>> names, Symbol context, String type) {
        List<Map<String, Object>> result = new ArrayList<>();
        for (Route r : routes(context.unit, context.name, type))
            for (Symbol s : names.getOrDefault(r.name, List.of())) result.add(obj("classId", s.id, "resolution", r.via));
        return result;
    }
    static void collectSupport(Path root, JavaCompiler compiler, StandardJavaFileManager fm, Index index) throws IOException {
        Map<String, List<Symbol>> names = symbolsByName(index);
        Map<String, Symbol> byId = new HashMap<>();
        Map<String, List<Symbol>> children = new HashMap<>();
        for (Symbol s : index.symbols) {
            byId.put(s.id, s);
            if (s.parent != null) children.computeIfAbsent(s.parent, k -> new ArrayList<>()).add(s);
        }
        Deque<String> pending = new ArrayDeque<>(index.details.keySet());
        Set<String> visited = new TreeSet<>(), targets = new TreeSet<>();
        while (!pending.isEmpty()) {
            String id = pending.removeFirst(); if (!visited.add(id)) continue;
            Symbol s = byId.get(id); if (s == null) continue;
            for (Symbol child : children.getOrDefault(id, List.of())) {
                pending.add(child.id); if (!index.details.containsKey(child.id)) targets.add(child.id);
            }
            List<String> parents = new ArrayList<>(s.interfaces); if (s.superclass != null) parents.add(s.superclass);
            for (String parent : parents) for (Map<String, Object> match : resolve(index, names, s, parent)) {
                String parentId = (String)match.get("classId"); Symbol p = byId.get(parentId);
                if (p.name.startsWith(NATIVE)) { pending.add(parentId); if (!index.details.containsKey(parentId)) targets.add(parentId); }
            }
        }
        Map<String, Set<String>> files = new TreeMap<>();
        for (String id : targets) files.computeIfAbsent(byId.get(id).source, k -> new TreeSet<>()).add(id);
        Map<String, Object> hashes = new HashMap<>();
        for (Map<String, Object> c : index.coverage) hashes.put((String)c.get("source"), c.get("sha256"));
        for (var entry : files.entrySet()) {
            byte[] bytes = Files.readAllBytes(root.resolve(entry.getKey()));
            if (!hash(bytes).equals(hashes.get(entry.getKey()))) throw new IllegalArgumentException("Source changed during extraction");
            String text = StandardCharsets.UTF_8.newDecoder().decode(java.nio.ByteBuffer.wrap(bytes)).toString();
            parse(compiler, fm, index, entry.getKey(), text, hash(bytes), entry.getValue());
        }
        for (NativeClass c : index.details.values()) {
            Symbol s = byId.get(c.id);
            c.detail.put("superclassLinks", resolve(index, names, s, s.superclass));
            List<Map<String, Object>> interfaces = new ArrayList<>();
            for (String i : s.interfaces) interfaces.add(obj("type", i, "links", resolve(index, names, s, i)));
            c.detail.put("interfaceLinks", interfaces);
        }
    }
    static void linkSites(Index index) {
        Map<String, List<Symbol>> names = symbolsByName(index);
        Set<String> candidateIds = new TreeSet<>();
        for (Module m : index.inventory.modules) for (NativeClass c : m.candidates) candidateIds.add(c.id);
        for (NewSite site : index.newSites) {
            List<Map<String, Object>> matches = new ArrayList<>(); Set<String> all = new TreeSet<>(), candidates = new TreeSet<>();
            for (Route route : routes(site.unit, site.lexicalName, site.type))
                for (Symbol s : names.getOrDefault(route.name, List.of())) {
                    all.add(s.id);
                    if (candidateIds.contains(s.id)) {
                        candidates.add(s.id); matches.add(obj("classId", s.id, "resolution", route.via));
                    }
                }
            if (candidates.isEmpty()) continue;
            String id = "new:" + index.constructorSites.size();
            Map<String, Object> result = obj("id", id, "source", site.unit.source, "line", site.line,
                    "ownerClass", site.owner, "method", site.method, "methodLine", site.methodLine,
                    "typeSyntax", site.type, "argumentCount", site.arguments.size(), "argumentShapes", site.arguments,
                    "inLambda", site.inLambda, "candidateLinks", matches, "competingDeclarationIds", new ArrayList<>(all),
                    "status", all.size() > 1 ? "AMBIGUOUS_SYNTAX_ROUTES" : "SINGLE_DECLARATION_SYNTAX_ROUTE",
                    "evidence", "NEW_CLASS_SYNTAX_CANDIDATE", "semanticRuntimeResolution", false);
            index.constructorSites.add(result);
            for (String c : candidates) index.details.get(c).constructorSites.add(id);
        }
        for (int i = 0; i < index.references.size(); i++) {
            Map<String, Object> r = index.references.get(i);
            String id = "apollo:" + i; r.put("id", id);
            for (Module m : index.inventory.modules) if (m.id.equals(r.get("moduleId"))) m.references.add(id);
            String owner = (String)r.get("ownerClass");
            NativeClass c = owner == null ? null : index.details.get(owner);
            if (c != null) c.ownedReferences.add(id);
        }
    }

    static List<String> ids(Index index, String status) {
        return index.inventory.modules.stream().filter(m -> m.status().equals(status)).map(m -> m.id).toList();
    }
    static long count(Index index, String status) { return index.coverage.stream().filter(c -> c.get("status").equals(status)).count(); }
    static Map<String, Object> stats(Index index) {
        long errors = 0, diagnostics = 0, comments = 0;
        for (Map<String, Object> c : index.coverage) {
            List<?> ds = (List<?>)c.get("diagnostics"); diagnostics += ds.size();
            for (Object d : ds) if (((Map<?, ?>)d).get("kind").equals("ERROR")) errors++;
            comments += ((List<?>)c.get("commentEvidence")).size();
        }
        Set<String> candidates = new HashSet<>();
        for (Module m : index.inventory.modules) for (NativeClass c : m.candidates) candidates.add(c.id);
        long bridges = 0, methods = 0, keys = 0;
        for (NativeClass c : index.details.values()) {
            List<?> ms = (List<?>)c.detail.get("methods"); methods += ms.size();
            for (Object m : ms) bridges += ((List<?>)((Map<?, ?>)m).get("bridgeCalls")).size();
            bridges += ((List<?>)c.detail.get("initializerBridgeCalls")).size();
            keys += ((List<?>)c.detail.get("keyedFieldConstructions")).size();
        }
        return obj("inventoryModules", index.inventory.modules.size(), "inventoryDeclarations", index.inventory.declarations,
                "discoveredSources", index.coverage.size(), "scannedSources", index.coverage.stream().filter(c -> c.get("scanned").equals(true)).count(),
                "parseAttemptedSources", index.coverage.stream().filter(c -> c.get("parseAttempted").equals(true)).count(),
                "treeReturnedSources", index.coverage.stream().filter(c -> c.get("treeReturned").equals(true)).count(),
                "parsedWithoutErrors", count(index, "PARSED"), "parsedWithErrors", count(index, "PARSED_WITH_ERRORS"),
                "parseFailed", count(index, "PARSE_FAILED"), "readFailed", count(index, "READ_FAILED"),
                "skippedByLexicalFilter", 0, "diagnostics", diagnostics, "errorDiagnostics", errors,
                "commentEvidenceBlocks", comments, "classDeclarations", index.symbols.size(),
                "nativeLiteralIdClasses", index.literalClasses.size(), "uniqueCandidateModules", ids(index, "UNIQUE_CANDIDATE").size(),
                "ambiguousModules", ids(index, "AMBIGUOUS").size(), "unmatchedModules", ids(index, "UNMATCHED").size(),
                "distinctCandidateClasses", candidates.size(),
                "otherNativeLiteralIdClasses", index.literalClasses.size() - candidates.size(),
                "supportClasses", index.details.values().stream().filter(c -> c.literals.isEmpty() && !hasDetailedParent(index, c)).count(),
                "lexicalNestedImplementationClasses", index.details.values().stream().filter(c -> c.literals.isEmpty() && hasDetailedParent(index, c)).count(),
                "supportDetailSourceReparses", index.detailReparses, "detailedMethods", methods, "detailedBridgeInvocations", bridges,
                "keyedFieldConstructions", keys, "apolloFieldReferences", index.references.size(),
                "allNewClassExpressions", index.newSites.size(), "candidateConstructorSites", index.constructorSites.size(),
                "ambiguousConstructorSyntaxSites", index.constructorSites.stream().filter(s -> s.get("status").equals("AMBIGUOUS_SYNTAX_ROUTES")).count(),
                "completedBehavioralDeobfuscations", 0);
    }
    static Map<String, Object> classHeader(NativeClass c) {
        List<Map<String, Object>> ids = new ArrayList<>();
        for (IdLiteral l : c.literals) {
            boolean safe = SAFE_ID.matcher(l.value).matches();
            ids.add(obj("literal", safe ? l.value : null, "normalized", safe ? normalize(l.value) : null,
                    "literalSha256", hash(l.value), "redactedNonIdentifierLiteral", !safe,
                    "methodLine", l.methodLine, "returnLine", l.returnLine, "evidence", "ZERO_ARG_STRING_LITERAL_RETURN_SYNTAX"));
        }
        return obj("classId", c.id, "name", c.name, "binaryStyleName", c.binaryStyle, "parentClassId", c.parent,
                "source", c.source, "line", c.line, "column", c.column, "endLine", c.endLine, "kind", c.kind,
                "syntacticallyAddressable", c.addressable, "idLiterals", ids);
    }
    static boolean hasDetailedParent(Index index, NativeClass c) { return c.parent != null && index.details.containsKey(c.parent); }
    static Map<String, Object> document(Index index) {
        List<Map<String, Object>> modules = new ArrayList<>(), classes = new ArrayList<>();
        List<String> literals = new ArrayList<>();
        Set<String> candidates = new TreeSet<>();
        for (Module m : index.inventory.modules) {
            List<String> cs = m.candidates.stream().map(c -> c.id).toList(); candidates.addAll(cs);
            modules.add(obj("moduleId", m.id, "normalizedId", normalize(m.id), "optionHolder", APOLLO + m.holder,
                    "optionDeclarationCount", m.options.size(), "optionDeclarations", m.options, "status", m.status(),
                    "matchEvidence", cs.isEmpty() ? null : "ID_LITERAL_MATCH", "candidateClassIds", cs,
                    "apolloReferenceIds", m.references, "runtimeOwnershipProven", false,
                    "behavioralReview", "NOT_COMPLETED"));
        }
        Map<String, String> coverageStatus = new HashMap<>();
        for (Map<String, Object> c : index.coverage) coverageStatus.put((String)c.get("source"), (String)c.get("status"));
        for (NativeClass c : index.details.values()) {
            Map<String, Object> d = classHeader(c);
            d.put("role", candidates.contains(c.id) ? "INVENTORY_ID_CANDIDATE" : !c.literals.isEmpty() ? "OTHER_NATIVE_LITERAL_ID_CLASS"
                    : hasDetailedParent(index, c) ? "LEXICAL_NESTED_IMPLEMENTATION" : "SYNTACTIC_HIERARCHY_SUPPORT");
            d.put("sourceParseStatus", coverageStatus.get(c.source)); d.putAll(c.detail);
            d.put("constructorSiteIds", c.constructorSites); d.put("ownedApolloReferenceIds", c.ownedReferences);
            classes.add(d);
        }
        for (NativeClass c : index.literalClasses) literals.add(c.id);
        return obj("schemaVersion", 1, "tool", "NativeModuleTrace", "javaFeatureVersion", 21,
                "analysis", obj("mode", "JDK_COMPILER_PARSE_ONLY", "sourceRoot", "relative paths from --source-root",
                        "lexicalParseFilter", false, "semanticAttribution", false, "sourceExecution", false,
                        "idNormalization", "remove ASCII hyphen and underscore; lowercase Locale.ROOT",
                        "diagnosticMessages", "Stable code + generic diagnosis; source-bearing raw messages omitted",
                        "stringPolicy", "Identifier-shaped getId literals and observed native setting-family constructor key candidates only; other strings/chars redacted",
                        "settingFamilyNamespace", SETTING_FAMILY,
                        "commentPolicy", "Physical comments: classified CFR/warning markers only; no bodies or semantic facts",
                        "resolutionPolicy", "All matching FQCN/import/same-package/lexical syntax routes; no global simple-name aliases or runtime proof",
                        "scopeCaveat", "No symbol attribution: variable/type shadowing, invalid duplicate imports, inheritance, overloads and reachability are not resolved",
                        "methodPolicy", "Declared methods only; lambda invocations marked; nested classes have separate owners; no transitive call graph",
                        "statePolicy", "Explicit field initializers, constructor delegations and declared-field assignment shapes; no enabled-state or unconditional-default interpretation",
                        "failurePolicy", "Retain diagnostics and partial/recovered trees; consult per-source coverage for every fact"),
                "inventory", obj("source", "module-options.csv", "sha256", index.inventory.sha256),
                "stats", stats(index), "matchedModuleIds", index.inventory.modules.stream().filter(m -> !m.candidates.isEmpty()).map(m -> m.id).toList(),
                "unmatchedModuleIds", ids(index, "UNMATCHED"), "ambiguousModuleIds", ids(index, "AMBIGUOUS"),
                "modules", modules, "classes", classes, "nativeLiteralIdClasses", literals,
                "apolloReferences", index.references, "constructorSites", index.constructorSites, "sourceCoverage", index.coverage);
    }
    static String json(Object value) {
        StringBuilder out = new StringBuilder(); writeJson(out, value); return out.toString();
    }
    // Compact facts with physical record breaks; never insert whitespace within a JSON string.
    static String artifactJson(Object value) {
        String compact = json(value); StringBuilder out = new StringBuilder();
        boolean quoted = false, escaped = false; int depth = 0;
        for (int i = 0; i < compact.length(); i++) {
            char c = compact.charAt(i); out.append(c);
            if (quoted) {
                if (escaped) escaped = false; else if (c == '\\') escaped = true; else if (c == '"') quoted = false;
                continue;
            }
            if (c == '"') { quoted = true; continue; }
            if (c == '{' || c == '[') depth++;
            if (c == '}' || c == ']') depth--;
            if (i == 0 || c == ',' && (depth == 1 || i + 1 < compact.length() && compact.charAt(i + 1) == '{')) out.append('\n');
        }
        return out.append('\n').toString();
    }
    static void writeJson(StringBuilder out, Object v) {
        if (v == null) { out.append("null"); return; }
        if (v instanceof String s) {
            out.append('"');
            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                switch (c) {
                    case '"' -> out.append("\\\""); case '\\' -> out.append("\\\\");
                    case '\n' -> out.append("\\n"); case '\r' -> out.append("\\r"); case '\t' -> out.append("\\t");
                    default -> { if (c < 32) out.append(String.format(Locale.ROOT, "\\u%04x", (int)c)); else out.append(c); }
                }
            }
            out.append('"'); return;
        }
        if (v instanceof Number || v instanceof Boolean) { out.append(v); return; }
        if (v instanceof Map<?, ?> map) {
            out.append('{'); boolean first = true;
            for (var e : map.entrySet()) {
                if (!first) out.append(','); first = false; writeJson(out, e.getKey()); out.append(':'); writeJson(out, e.getValue());
            }
            out.append('}'); return;
        }
        if (v instanceof Collection<?> values) {
            out.append('['); boolean first = true;
            for (Object e : values) { if (!first) out.append(','); first = false; writeJson(out, e); }
            out.append(']'); return;
        }
        throw new IllegalArgumentException("Unsupported JSON value type");
    }
    static String csv(Index index) {
        StringBuilder out = new StringBuilder("moduleId,status,matchEvidence,optionHolder,optionDeclarations,candidateClass,source,line,getIdLiterals,getIdReturnLines,sourceParseStatus,superclass,interfaces,declaredMethods,bridgeCalls,keyedFieldConstructions,constructorSites,ownedApolloReferences,moduleApolloReferences,runtimeOwnershipProven\n");
        Map<String, String> statuses = new HashMap<>();
        for (Map<String, Object> c : index.coverage) statuses.put((String)c.get("source"), (String)c.get("status"));
        for (Module m : index.inventory.modules) {
            if (m.candidates.isEmpty()) csvLine(out, Arrays.asList(m.id, m.status(), "", APOLLO + m.holder, m.options.size(),
                    "", "", "", "", "", "", "", "", "", "", "", "", "", m.references.size(), false));
            for (NativeClass c : m.candidates) {
                List<?> methods = (List<?>)c.detail.get("methods"); Set<String> bridgeNames = new TreeSet<>();
                for (Object method : methods) for (Object call : (List<?>)((Map<?, ?>)method).get("bridgeCalls")) bridgeNames.add((String)((Map<?, ?>)call).get("name"));
                for (Object call : (List<?>)c.detail.get("initializerBridgeCalls")) bridgeNames.add((String)((Map<?, ?>)call).get("name"));
                List<String> keys = new ArrayList<>();
                for (Object k : (List<?>)c.detail.get("keyedFieldConstructions")) keys.add(((Map<?, ?>)k).get("key") + "@" + ((Map<?, ?>)k).get("keyLine"));
                csvLine(out, Arrays.asList(m.id, m.status(), "ID_LITERAL_MATCH", APOLLO + m.holder, m.options.size(), c.name,
                        c.source, c.line, String.join("|", c.literals.stream().map(l -> SAFE_ID.matcher(l.value).matches() ? l.value : "<redacted>").toList()),
                        String.join("|", c.literals.stream().map(l -> String.valueOf(l.returnLine)).toList()), statuses.get(c.source), c.detail.get("superclass"),
                        json(c.detail.get("interfaces")), methods.size(), String.join("|", bridgeNames), String.join("|", keys),
                        c.constructorSites.size(), c.ownedReferences.size(), m.references.size(), false));
            }
        }
        return out.toString();
    }
    static void csvLine(StringBuilder out, List<?> cells) {
        for (int i = 0; i < cells.size(); i++) {
            if (i > 0) out.append(',');
            Object value = cells.get(i);
            out.append('"').append(value == null ? "" : value.toString().replace("\"", "\"\"")).append('"');
        }
        out.append('\n');
    }

    static int assertions;
    static void check(boolean condition, String contract) {
        assertions++;
        if (!condition) throw new AssertionError(contract);
    }
    static void rejects(Runnable r, String contract) {
        boolean rejected = false;
        try { r.run(); } catch (IllegalArgumentException ex) { rejected = true; }
        check(rejected, contract);
    }
    static void selfTest() throws IOException {
        // Implemented below with in-memory parse fixtures and isolated temporary input/output guards.
        selfTestFixtures();
        System.out.println("PASS NativeModuleTrace offline self-test: " + assertions + " assertions");
    }
    static void selfTestFixtures() throws IOException {
        String options = "moduleId,moduleClass,field,node,type,source,line\n"
                + "f-p_s,ModFps,ENABLED,enabled,Boolean,ModFps.java,10\n"
                + "missing,ModMissing,ENABLED,enabled,Boolean,ModMissing.java,11\n";
        Inventory inventory = inventory(options, hash(options));
        check(inventory.modules.size() == 2 && inventory.declarations == 2, "inventory grouping");
        check(normalize("F-P_S").equals("fps"), "literal alias normalization");
        check(csvRows("a,b\n\"x,y\",\"a\"\"b\nline\"\n").get(1).equals(List.of("x,y", "a\"b\nline")), "CSV multiline escaping");
        rejects(() -> inventory(options + "f-p_s,ModFps,ENABLED,enabled,Boolean,ModFps.java,12\n", ""), "duplicate declarations rejected");
        rejects(() -> csvRows("a\n\"bad"), "malformed CSV rejected");
        rejects(() -> arguments(new String[]{"--source-root", "x"}), "incomplete CLI rejected");
        rejects(() -> arguments(new String[]{"--help", "x"}), "unknown extraction CLI rejected");
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        Index index = new Index(inventory);
        String a = """
                package com.moonsworth.test;
                import com.lunarclient.apollo.mods.impl.ModFps;
                import static com.lunarclient.apollo.mods.impl.ModFps.ENABLED;
                import nowhere.bridge$importOnly; import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.Setting;
                class Outer extends Base implements Runnable {
                  Object setting = new Setting("reverseOrder", false);
                  String privateValue = "fixture-private-do-not-copy"; boolean active; Object delayed;
                  Outer() { super(false); this.active = false; this.delayed = new Setting(this, "enabled", true); mc.bridge$getDebugFPS(); }
                  public String getId() { return "FPS"; }
                  public void run() {
                    // mc.bridge$comment(); ModFps.ENABLED
                    String noise = "mc.bridge$string(); ModFps.ENABLED";
                    Object first = ModFps.ENABLED;
                    Object second = com.lunarclient.apollo.mods.impl.ModFps.ENABLED;
                    Object third = ENABLED;
                    mc.bridge$actual(); Runnable r = () -> mc.bridge$lambda();
                    class Local { String getId() { return "F_P-S"; } void own() { mc.bridge$local(); } }
                  }
                  static class Inner {
                    String getId() { return "f-p_s"; }
                    void own() { mc.bridge$inner(); }
                  } class Renderer { void draw() { mc.bridge$render(); } }
                  String getId(int ignored) { return "missing"; }
                }
                class NonLiteral { String getId() { return otherId; } }
                class NotExact { String getId() { int sideEffect = 1; return "missing"; } }
                class Base { Base(boolean state) {} void inherited() { mc.bridge$base(); } }
                """;
        String b = """
                package com.moonsworth.use;
                import com.moonsworth.test.Outer;
                import com.moonsworth.test.Outer.Inner;
                class Use {
                  Object one = new Outer();
                  Object two = new Inner();
                  Object three = new com.moonsworth.test.Outer();
                  Object unresolved = new UnresolvedAlias();
                  Object coincidence = ModFps.ENABLED; { { class Repeat {} } { class Repeat {} } }
                }
                """;
        String bad = """
                package com.moonsworth.bad;
                // WARNING: CFR failed to decompile; malformed structure
                class Broken { String getId() { return "FPS"; } void broken( { }
                """;
        try (StandardJavaFileManager fm = compiler.getStandardFileManager(null, Locale.ROOT, StandardCharsets.UTF_8)) {
            parse(compiler, fm, index, "com/moonsworth/test/Outer.java", a, hash(a), null);
            parse(compiler, fm, index, "com/moonsworth/use/Use.java", b, hash(b), null);
            parse(compiler, fm, index, "com/moonsworth/bad/Broken.java", bad, hash(bad), null);
            String holder = "package com.lunarclient.apollo.mods.impl; class ModFps { Object value = ModFps.ENABLED; }";
            parse(compiler, fm, index, "com/lunarclient/apollo/mods/impl/ModFps.java", holder, hash(holder), null);
            String importOnly = "package other; import com.lunarclient.apollo.mods.impl.ModFps; class ImportOnly {}";
            parse(compiler, fm, index, "other/ImportOnly.java", importOnly, hash(importOnly), null);
            String samePackage = "package com.moonsworth.test; class Factory { Object x = new Outer(); }";
            parse(compiler, fm, index, "com/moonsworth/test/Factory.java", samePackage, hash(samePackage), null);
            String star = "package other; import com.lunarclient.apollo.mods.impl.*; import static com.lunarclient.apollo.mods.impl.ModFps.*; class Star { Object a=ModFps.ENABLED; Object b=ENABLED; }";
            parse(compiler, fm, index, "other/Star.java", star, hash(star), null);
        }
        linkCandidates(index); linkSites(index);
        Module fps = inventory.modules.getFirst(), missing = inventory.modules.get(1);
        check(fps.status().equals("AMBIGUOUS") && fps.candidates.size() == 4, "all alias/collision candidates retained including local and recovered");
        check(missing.status().equals("UNMATCHED"), "unmatched preserved; no nonliteral/overload/side-effect guess");
        NativeClass outer = fps.candidates.stream().filter(c -> c.name.equals("com.moonsworth.test.Outer")).findFirst().orElseThrow();
        NativeClass inner = fps.candidates.stream().filter(c -> c.name.endsWith(".Outer.Inner")).findFirst().orElseThrow();
        NativeClass local = fps.candidates.stream().filter(c -> c.name.contains("Local@")).findFirst().orElseThrow();
        check(inner.binaryStyle.equals("com.moonsworth.test.Outer$Inner") && inner.parent.equals(outer.id), "full nested identities");
        check(!local.addressable && local.binaryStyle == null, "local identity does not invent binary name");
        check(outer.literals.getFirst().methodLine == 9 && outer.literals.getFirst().returnLine == 9, "getId source lines");
        check(outer.detail.get("superclass").equals("Base") && outer.detail.get("interfaces").equals(List.of("Runnable")), "hierarchy syntax");
        String details = json(outer.detail);
        check(details.contains("bridge$getDebugFPS") && details.contains("bridge$actual") && details.contains("bridge$lambda"), "direct invocation syntax including marked lambdas");
        check(!details.contains("bridge$comment") && !details.contains("bridge$string") && !details.contains("bridge$importOnly"), "comments strings imports excluded from calls");
        check(!details.contains("bridge$inner") && !details.contains("bridge$local"), "nested methods not attributed to outer");
        check(index.details.values().stream().anyMatch(c -> c.name.endsWith(".Outer.Renderer") && json(c.detail).contains("bridge$render")), "non-ID nested implementation has separate method facts");
        check(index.symbols.stream().map(Symbol::id).distinct().count() == index.symbols.size(), "same-line local classes have distinct column identities");
        check(details.contains("\"inLambda\":true") && details.contains("\"argumentShapes\":[\"false\"]"), "lambda context and delegation state shape");
        check(details.contains("reverseOrder") && details.contains("KEYED_FIELD_CONSTRUCTION_SYNTAX"), "key candidate and default syntax");
        check(details.contains("CONSTRUCTOR_FIELD_ASSIGNMENT_SYNTAX") && details.contains("\"key\":\"enabled\"")
                && details.contains("\"keyArgumentIndex\":1"), "constructor assigned state and this/key constructor form");
        check(index.references.size() == 5, "Apollo import/FQ/static/star references; declaration/import-only/name coincidences excluded");
        check(index.references.stream().anyMatch(r -> r.get("line").equals(13L) && r.get("field").equals("ENABLED")), "Apollo exact source line");
        check(index.constructorSites.size() == 4, "constructor sites imported/nested/FQ/same package; unresolved alias excluded");
        check(json(index.constructorSites).contains("EXPLICIT_IMPORT_SYNTAX") && json(index.constructorSites).contains("FULLY_QUALIFIED_SYNTAX")
                && json(index.constructorSites).contains("SAME_PACKAGE_SYNTAX"), "constructor syntax resolution routes");
        check(count(index, "PARSED_WITH_ERRORS") == 1 && index.coverage.size() == 7, "all source coverage including malformed input");
        Map<String, Object> brokenCoverage = index.coverage.get(2);
        check(json(brokenCoverage).contains("compiler.err") && json(brokenCoverage).contains("\"line\":3"), "relative malformed path and line diagnosis");
        check(json(brokenCoverage).contains("WARNING_COMMENT") && json(brokenCoverage).contains("COMMENT_ONLY_NOT_EXECUTABLE"), "CFR comments retained as classified evidence");
        check(!json(commentEvidence("/* Decompiled with CFR. Could not load the following classes: */")).contains("DECOMPILATION_FAILURE_COMMENT"), "missing dependency comment is not a decompilation failure claim");
        check(isThis(null) == false && commentEvidence("String a = \"/* WARNING */\";").isEmpty(), "comment markers in strings excluded");
        check(commentEvidence("String x = \"\"\"\nvalue\\\n\"\"\";\n// WARNING").getFirst().get("line").equals(4L), "comment line after text-block continuation");
        check(commentEvidence("class C {}\r// WARNING").getFirst().get("line").equals(2L), "comment lines with lone CR");
        check(json("a\"b\\c\n\r\t\u0001").equals("\"a\\\"b\\\\c\\n\\r\\t\\u0001\""), "JSON control and quote escaping");
        String artifact = json(document(index));
        check(!artifact.contains("fixture-private-do-not-copy") && !artifact.contains("mc.bridge$string()"), "private/arbitrary string contents absent");
        check(artifact.equals(json(document(index))) && csv(index).equals(csv(index)), "repeat serialization deterministic");
        check(artifactJson(document(index)).replace("\n", "").equals(artifact), "artifact record formatting preserves compact JSON");
        check(csvRows(csv(index)).stream().allMatch(r -> r.size() == 20), "CSV rows preserve unmatched and every candidate");
        Index ambiguous = new Index(inventory(options, hash(options)));
        try (StandardJavaFileManager fm = compiler.getStandardFileManager(null, Locale.ROOT, StandardCharsets.UTF_8)) {
            String one = "package com.moonsworth.one; class C { String getId() { return \"FPS\"; } }";
            String two = "package com.moonsworth.two; class C { String getId() { return \"FPS\"; } }";
            String use = "package use; import com.moonsworth.one.C; import com.moonsworth.two.C; class Use { Object x = new C(); }";
            parse(compiler, fm, ambiguous, "one/C.java", one, hash(one), null);
            parse(compiler, fm, ambiguous, "two/C.java", two, hash(two), null);
            parse(compiler, fm, ambiguous, "use/Use.java", use, hash(use), null);
        }
        linkCandidates(ambiguous); linkSites(ambiguous);
        check(ambiguous.constructorSites.size() == 1 && ambiguous.constructorSites.getFirst().get("status").equals("AMBIGUOUS_SYNTAX_ROUTES"), "ambiguous constructor routes preserved");
        check(((List<?>)ambiguous.constructorSites.getFirst().get("candidateLinks")).size() == 2, "both constructor targets retained without winner");
        Path fixtureRoot = Path.of("build/deobfuscation/native-self-test").toAbsolutePath().normalize();
        Files.createDirectories(fixtureRoot);
        Path tmp = Files.createTempDirectory(fixtureRoot, "fixtures-");
        try {
            Path root = Files.createDirectories(tmp.resolve("sources"));
            Path source = root.resolve("Example.java"), inv = tmp.resolve("inventory.csv");
            Files.writeString(source, a, StandardCharsets.UTF_8); Files.writeString(inv, options, StandardCharsets.UTF_8);
            List<Path> inputs = sources(root); String before = hash(Files.readAllBytes(source));
            rejectsPath(source, root, inv, inputs, "source overwrite blocked");
            rejectsPath(inv, root, inv, inputs, "inventory overwrite blocked");
            check(outputPath(tmp.resolve("out/report.json"), root, inv, inputs).equals(tmp.resolve("out/report.json")), "safe output accepted");
            Path hardlink = tmp.resolve("source-link.java");
            Files.createLink(hardlink, source); rejectsPath(hardlink, root, inv, inputs, "hard-link source overwrite blocked");
            Index first = extract(root, inputs, inventory(options, hash(options)));
            Index second = extract(root, inputs, inventory(options, hash(options)));
            check(json(document(first)).equals(json(document(second))) && csv(first).equals(csv(second)), "independent extractions deterministic");
            check(first.detailReparses == 1 && first.details.values().stream().anyMatch(c -> c.name.endsWith(".Base")), "hierarchy support reparsed with actual inherited facts");
            check(before.equals(hash(Files.readAllBytes(source))) && Files.readString(inv).equals(options), "inputs unchanged after extraction and overwrite rejection");
        } finally {
            try (var walk = Files.walk(tmp)) { for (Path p : walk.sorted(Comparator.reverseOrder()).toList()) Files.delete(p); }
        }
    }
    static void rejectsPath(Path p, Path root, Path inv, List<Path> inputs, String contract) throws IOException {
        boolean rejected = false;
        try { outputPath(p, root, inv, inputs); } catch (IllegalArgumentException ex) { rejected = true; }
        check(rejected, contract);
    }
}
