// Independent, dependency-free JDK 21 source launcher. See LAMBDA-LINKS.md.
import java.io.*;
import java.nio.charset.*;
import java.nio.file.*;
import java.security.*;
import java.util.*;

public final class LambdaLinks {
    static final String OUTPUT = "docs/generated/lambda-links";
    static final String TEST_OUTPUT = "build/deobfuscation/lambda-self-test";
    static final String AUDIT_OUTPUT_PROPERTY = "renderhud.audit.output-root";
    static final int MAX_CELL = 1_048_576, MAX_RECORD = 4_194_304;
    static final int MAX_CLASSES = 250_000, MAX_GROUPS = 250_000, MAX_LINKAGE = 1_000_000;
    static final int MAX_SITES = 500_000, MAX_MODULES = 10_000, MAX_DECLARATIONS = 1_000_000;
    static final String LM = "java/lang/invoke/LambdaMetafactory";
    static final String META = "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;"
            + "Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;";
    static final String ALT = "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;"
            + "[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;";
    static final Map<String, String> HEADERS = new LinkedHashMap<>();
    static {
        HEADERS.put("classes.csv", "entry,release,class,minor,major,access,super,interfaces,sha256,bytes,fields,methods,code_methods,instructions,opaque_attributes");
        HEADERS.put("methods.csv", "entry,class,name,descriptor,access,has_code,max_stack,max_locals,code_bytes,instructions,line_entries,declared_exceptions");
        HEADERS.put("bootstrap-linkage.csv", "entry,source_class,bootstrap_index,role,argument_index,cp_index,kind,handle_kind,target_owner,target_name,target_descriptor,nested_bootstrap_index");
        HEADERS.put("references.csv", "entry,source_class,source_method,source_descriptor,offset,opcode,kind,cp_index,target_owner,target_name,target_descriptor,line,bootstrap_index,handle_kind,dimensions");
        HEADERS.put("module-traces.csv", "moduleId,status,matchEvidence,optionHolder,optionDeclarations,candidateClass,source,line,getIdLiterals,getIdReturnLines,sourceParseStatus,superclass,interfaces,declaredMethods,bridgeCalls,keyedFieldConstructions,constructorSites,ownedApolloReferences,moduleApolloReferences,runtimeOwnershipProven");
    }
    static final String PROOF_HEADER = "invocation_proven,execution_proven,event_registration_proven,captured_argument_values_proven,dynamic_dispatch_resolved,runtime_ownership_proven";
    static final String LINK_HEADER = "bootstrap_family,linkage_status,linkage_issues,validation_scope,bootstrap_handle_count,bootstrap_argument_count,bootstrap_owner,bootstrap_name,bootstrap_descriptor,bootstrap_handle_kind,implementation_argument_index,target_owner,target_name,target_descriptor,target_handle_kind";
    static final String SITE_HEADER = "entry,source_class,source_method,source_descriptor,offset,debug_line,cp_index,bootstrap_index,invoked_name,invoked_descriptor,source_site_status,"
            + LINK_HEADER + ",target_declaration_status,target_declaration_entry,target_declaration_count,target_owner_entry_count,target_physical_context,module_id,module_candidate_owner,module_association_evidence,module_trace_status,module_match_evidence," + PROOF_HEADER;
    static final List<String> ARTIFACTS = List.of("invokedynamic-sites.csv", "bootstrap-groups.csv", "module-summary.csv", "README.md");
    static final List<String> PUBLISHED = List.of("invokedynamic-sites.csv", "bootstrap-groups.csv", "module-summary.csv", "README.md", "report.json", "SHA256SUMS");

    public static void main(String[] args) {
        try { execute(args); }
        catch (Exception e) {
            // Never print a raw input row, literal, path, or underlying I/O message.
            System.err.println("LambdaLinks: " + (e instanceof Problem ? e.getMessage() : "tool failure (" + e.getClass().getSimpleName() + ")"));
            System.exit(2);
        }
    }
    static void execute(String[] args) throws Exception {
        require(Runtime.version().feature() == 21, "use the pinned JDK 21 (21.0.11)");
        if (args.length == 0 || Arrays.equals(args, new String[]{"--help"})) {
            System.out.println("""
                    From fabric-mod, JDK 21:
                      java -Xmx1200m tools/deobfuscation/LambdaLinks.java --bytecode-dir build/deobfuscation/bytecode --module-traces docs/generated/native-module-traces.csv --output docs/generated/lambda-links
                      java -Xmx1200m tools/deobfuscation/LambdaLinks.java --self-test
                    Exit 0: completed static evidence (including explicit unresolved cases) / tests passed.
                    Exit 2: invalid CLI/CSV, safety bound, changed input, or fatal I/O; do not consume that run.
                    No target code is loaded or executed. All runtime proof flags remain false.
                    """);
            return;
        }
        Path root = Path.of("").toRealPath();
        require(Files.isRegularFile(root.resolve("tools/deobfuscation/LambdaLinks.java")), "run from the fabric-mod project root");
        if (Arrays.equals(args, new String[]{"--self-test"})) { selfTest(root); return; }
        Map<String, String> options = options(args);
        Path bytecode = Path.of(options.get("--bytecode-dir")).toRealPath();
        Path modules = Path.of(options.get("--module-traces")).toRealPath();
        Path output = owned(root, Path.of(options.get("--output")), OUTPUT);
        Result result = run(bytecode, modules, output);
        System.out.println("PASS LambdaLinks: references=" + result.count("reference_rows")
                + " invokedynamic=" + result.sites.size() + " static_implementation_handles=" + result.count("static_implementation_handle_sites")
                + " exact_target_declarations=" + result.count("exact_target_declaration_sites")
                + " unresolved_target_declarations=" + result.count("unresolved_target_declaration_sites")
                + " module_associated=" + result.count("module_associated_sites"));
    }
    static Map<String, String> options(String[] args) {
        Set<String> keys = Set.of("--bytecode-dir", "--module-traces", "--output");
        Map<String, String> out = new HashMap<>();
        require(args.length == 6, "all three CLI options are required; use --help");
        for (int i = 0; i < args.length; i += 2) {
            require(keys.contains(args[i]) && !args[i + 1].isBlank(), "unknown or empty CLI option");
            require(out.putIfAbsent(args[i], args[i + 1]) == null, "duplicate CLI option");
        }
        require(out.keySet().equals(keys), "all three CLI options are required");
        return out;
    }
    static final class Problem extends RuntimeException { Problem(String message) { super(message); } }
    static void require(boolean ok, String message) { if (!ok) throw new Problem(message); }
    static Path owned(Path root, Path requested, String boundary) throws IOException {
        Path path = root.resolve(requested).normalize();
        require(path.startsWith(root.resolve(boundary)) || auditOutput(path), "output is outside the task-owned directory");
        noRedirection(path);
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
    static void noRedirection(Path path) throws IOException {
        for (Path p = path.toAbsolutePath().normalize(); p != null; p = p.getParent()) {
            if (Files.exists(p, LinkOption.NOFOLLOW_LINKS))
                require(!Files.isSymbolicLink(p) && p.toRealPath().equals(p), "redirected output path");
        }
    }
    static void outputSafety(Path output, Collection<Path> inputs) throws IOException {
        noRedirection(output);
        require(!Files.exists(output) || Files.isDirectory(output), "output must be a directory");
        for (Path in : inputs) require(!in.startsWith(output), "input is inside the output directory");
        List<Path> seen = new ArrayList<>();
        for (String name : PUBLISHED) {
            Path target = output.resolve(name);
            noRedirection(target);
            if (Files.exists(target)) {
                require(Files.isRegularFile(target), "owned output is not a regular file");
                for (Path in : inputs) require(!Files.isSameFile(target, in), "output aliases a read-only input");
                for (Path prior : seen) require(!Files.isSameFile(target, prior), "two outputs alias each other");
                seen.add(target);
            }
        }
    }

    /** Strict UTF-8, bounded, record-at-a-time CSV. The large reference table is never buffered wholesale. */
    static final class Csv implements AutoCloseable {
        final Reader in;
        final char[] buffer = new char[65_536];
        int position, available, recordChars;
        Csv(Reader reader) { in = reader; }
        int get() throws IOException {
            if (available < 0) return -1;
            if (position == available) { available = in.read(buffer); position = 0; if (available < 0) return -1; }
            return buffer[position++];
        }
        int nextChar() throws IOException { int c = get(); if (c >= 0) require(++recordChars <= MAX_RECORD, "CSV record exceeds bound"); return c; }
        List<String> next() throws IOException {
            recordChars = 0;
            List<String> cells = new ArrayList<>();
            StringBuilder value = new StringBuilder();
            int state = 0; // 0 start, 1 unquoted, 2 quoted, 3 closed quote
            boolean any = false;
            for (;;) {
                int n = nextChar();
                if (n < 0) {
                    require(state != 2, "unclosed CSV quote");
                    if (!any) return null;
                    cells.add(value.toString()); return cells;
                }
                any = true;
                char c = (char)n;
                if (state == 2) {
                    if (c == '"') state = 3; else value.append(c);
                } else if (state == 3 && c == '"') { value.append('"'); state = 2; }
                else if (c == ',' || c == '\n' || c == '\r') {
                    cells.add(value.toString()); value.setLength(0); state = 0;
                    require(cells.size() <= 64, "CSV column count exceeds bound");
                    if (c != ',') {
                        if (c == '\r') require(nextChar() == '\n', "bare CR record separator");
                        return cells;
                    }
                } else if (state == 0 && c == '"') state = 2;
                else {
                    require(state != 3 && c != '"', "malformed CSV quoting");
                    state = 1; value.append(c);
                }
                require(value.length() <= MAX_CELL, "CSV cell exceeds bound");
            }
        }
        public void close() throws IOException { in.close(); }
    }
    @FunctionalInterface interface RowConsumer { void accept(String[] row) throws Exception; }
    static long rows(Path file, String header, RowConsumer consumer) throws Exception {
        CharsetDecoder decoder = StandardCharsets.UTF_8.newDecoder().onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT);
        try (Csv csv = new Csv(new InputStreamReader(Files.newInputStream(file), decoder))) {
            List<String> expected = List.of(header.split(",", -1));
            require(expected.equals(csv.next()), "missing, reordered, duplicate, or unsupported CSV header");
            long count = 0;
            for (List<String> row; (row = csv.next()) != null;) {
                require(row.size() == expected.size(), "CSV row width mismatch");
                consumer.accept(row.toArray(String[]::new)); count++;
            }
            return count;
        }
    }
    static void write(Writer out, Collection<?> cells) throws IOException {
        boolean first = true;
        for (Object value : cells) {
            if (!first) out.write(','); first = false;
            out.write('"'); out.write(value.toString().replace("\"", "\"\"")); out.write('"');
        }
        out.write('\n');
    }
    static Writer writer(Path file, String header) throws IOException {
        Writer out = new BufferedWriter(Files.newBufferedWriter(file, StandardCharsets.UTF_8), 65_536);
        out.write(header); out.write('\n'); return out;
    }
    record Artifact(long bytes, String sha256) {}
    static Artifact artifact(Path path) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        try (InputStream in = Files.newInputStream(path)) {
            byte[] buffer = new byte[131_072];
            for (int n; (n = in.read(buffer)) >= 0;) digest.update(buffer, 0, n);
        }
        return new Artifact(Files.size(path), HexFormat.of().formatHex(digest.digest()));
    }
    static boolean number(String value, int min, int max) {
        if (value.isEmpty() || (value.length() > 1 && value.charAt(0) == '0')) return false;
        long n = 0;
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i); if (c < '0' || c > '9') return false;
            n = n * 10 + c - '0'; if (n > max) return false;
        }
        return n >= min;
    }
    static boolean structural(String value) {
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (Character.isISOControl(c)) return false;
            if (Character.isHighSurrogate(c)) { if (++i == value.length() || !Character.isLowSurrogate(value.charAt(i))) return false; }
            else if (Character.isLowSurrogate(c)) return false;
        }
        return true;
    }
    static boolean owner(String value) {
        return !value.isEmpty() && structural(value) && !value.startsWith("/") && !value.endsWith("/")
                && !value.contains("//") && value.chars().noneMatch(c -> ".;[\\:".indexOf(c) >= 0);
    }
    static boolean entry(String value) {
        if (!value.endsWith(".class") || !structural(value) || value.startsWith("/") || value.contains("\\") || value.contains(":")) return false;
        for (String part : value.split("/", -1)) if (part.isEmpty() || part.equals(".") || part.equals("..")) return false;
        return true;
    }
    static boolean member(String value) {
        return !value.isEmpty() && structural(value) && value.chars().noneMatch(c -> ".;[/<>".indexOf(c) >= 0);
    }
    static boolean methodName(String value) { return member(value) || value.equals("<init>") || value.equals("<clinit>"); }
    static int typeEnd(String descriptor, int at, boolean allowVoid) {
        if (at >= descriptor.length()) return -1;
        char c = descriptor.charAt(at++);
        if ("BCDFIJSZ".indexOf(c) >= 0 || (c == 'V' && allowVoid)) return at;
        if (c == 'L') {
            int end = descriptor.indexOf(';', at);
            return end > at && owner(descriptor.substring(at, end)) ? end + 1 : -1;
        }
        if (c == '[') {
            int start = at - 1;
            while (at < descriptor.length() && descriptor.charAt(at) == '[') at++;
            return at - start <= 255 ? typeEnd(descriptor, at, false) : -1;
        }
        return -1;
    }
    static boolean descriptor(String value) {
        if (!value.startsWith("(") || !structural(value)) return false;
        int at = 1;
        while (at < value.length() && value.charAt(at) != ')') { at = typeEnd(value, at, false); if (at < 0) return false; }
        return at < value.length() && typeEnd(value, at + 1, true) == value.length();
    }

    record GroupKey(String entry, String owner, String index) {}
    record Symbol(String owner, String name, String descriptor) {}
    record MethodKey(String entry, Symbol symbol) {}
    record ClassInfo(String entry, String owner, String release) {}
    static final class Declaration {
        int count = 1;
        final boolean code;
        final int codeBytes;
        Declaration(String[] row) { code = row[5].equals("true"); codeBytes = code ? Integer.parseInt(row[8]) : 0; }
    }
    static final class Group {
        final GroupKey key;
        final SortedMap<Integer, String[]> arguments = new TreeMap<>();
        final SortedSet<String> issues = new TreeSet<>();
        String[] handle;
        int handles, argumentRows, sites;
        Link link;
        Group(GroupKey key) { this.key = key; }
        void add(String[] row) {
            if (!entry(key.entry) || !owner(key.owner) || !number(key.index, 0, 65_534)) issues.add("INVALID_GROUP_IDENTITY");
            if (!number(row[5], 1, 65_534)) issues.add("INVALID_LINKAGE_CP_INDEX");
            switch (row[3]) {
                case "bootstrap_handle" -> {
                    handles++;
                    if (handles == 1) handle = row;
                    if (!row[4].isEmpty()) issues.add("BOOTSTRAP_HANDLE_HAS_ARGUMENT_INDEX");
                }
                case "argument" -> {
                    argumentRows++;
                    if (!number(row[4], 0, 65_534)) issues.add("INVALID_ARGUMENT_INDEX");
                    else if (arguments.putIfAbsent(Integer.parseInt(row[4]), row) != null) issues.add("DUPLICATE_ARGUMENT_INDEX");
                    // Only kind/symbol metadata is retained. The input schema has no literal-value column.
                    if (!Set.of("integer", "float", "long", "double", "class", "string_redacted", "method_handle", "method_type", "dynamic_constant").contains(row[6]))
                        issues.add("UNKNOWN_ARGUMENT_KIND");
                }
                default -> issues.add("UNKNOWN_LINKAGE_ROLE");
            }
        }
    }
    static final class Link {
        String family = "MISSING", status = "MISSING_BOOTSTRAP_GROUP", scope = "NONE";
        final SortedSet<String> issues = new TreeSet<>();
        String[] bootstrap, implementation;
        int handles, arguments;
        boolean linked() { return status.equals("STATIC_IMPLEMENTATION_HANDLE"); }
        List<Object> cells() {
            List<Object> out = new ArrayList<>(List.of(family, status, String.join(";", issues), scope, handles, arguments));
            for (int column : new int[]{8, 9, 10, 7}) out.add(bootstrap == null ? "" : bootstrap[column]);
            out.add(implementation == null ? "" : "1");
            for (int column : new int[]{8, 9, 10, 7}) out.add(implementation == null ? "" : implementation[column]);
            return out;
        }
        Symbol target() { return implementation == null ? null : new Symbol(implementation[8], implementation[9], implementation[10]); }
    }
    static boolean methodHandle(String[] row) {
        if (row == null || !row[6].equals("method_handle") || !owner(row[8]) || !descriptor(row[10])
                || !number(row[5], 1, 65_534) || !row[11].isEmpty()) return false;
        if (row[7].equals("newInvokeSpecial")) return row[9].equals("<init>") && row[10].endsWith(")V");
        return Set.of("invokeStatic", "invokeVirtual", "invokeSpecial", "invokeInterface").contains(row[7]) && member(row[9]);
    }
    static boolean methodType(String[] row) {
        return row != null && row[6].equals("method_type") && descriptor(row[10]) && row[7].isEmpty()
                && row[8].isEmpty() && row[9].isEmpty() && row[11].isEmpty();
    }
    static Link analyze(Group group) {
        Link link = new Link(); link.handles = group.handles; link.arguments = group.argumentRows;
        link.issues.addAll(group.issues);
        int expected = 0;
        for (int index : group.arguments.keySet()) if (index != expected++) link.issues.add("NONCONTIGUOUS_ARGUMENT_INDEXES");
        if (group.handles != 1) {
            link.family = group.handles == 0 ? "MISSING" : "AMBIGUOUS";
            link.status = group.handles == 0 ? "MISSING_BOOTSTRAP_HANDLE" : "AMBIGUOUS_BOOTSTRAP_HANDLE";
            return link; // No arbitrarily chosen handle or target is exported.
        }
        String[] b = group.handle; link.bootstrap = b;
        if (b[8].equals(LM)) {
            link.family = switch (b[9]) {
                case "metafactory" -> "LAMBDA_METAFACTORY";
                case "altMetafactory" -> "LAMBDA_ALT_METAFACTORY";
                default -> "LAMBDA_UNRECOGNIZED";
            };
        } else if (b[8].equals("java/lang/invoke/StringConcatFactory")) link.family = "STRING_CONCAT";
        else if (b[8].equals("java/lang/runtime/ObjectMethods")) link.family = "OBJECT_METHODS";
        else link.family = "OTHER";
        if (!link.issues.isEmpty()) { link.status = "MALFORMED_BOOTSTRAP_GROUP"; return link; }
        if (!methodHandle(b)) { link.status = "MALFORMED_BOOTSTRAP_HANDLE"; return link; }
        if (!b[8].equals(LM)) { link.status = "NON_LAMBDA_BOOTSTRAP"; return link; }
        if (link.family.equals("LAMBDA_UNRECOGNIZED")) { link.status = "UNRECOGNIZED_LAMBDA_BOOTSTRAP_NAME"; return link; }
        boolean alt = b[9].equals("altMetafactory");
        if (!b[10].equals(alt ? ALT : META)) { link.status = "UNRECOGNIZED_LAMBDA_BOOTSTRAP_DESCRIPTOR"; return link; }
        if (!b[7].equals("invokeStatic")) { link.status = "INVALID_LAMBDA_BOOTSTRAP_HANDLE_KIND"; return link; }
        link.scope = alt ? "KNOWN_PREFIX_ONLY_ALT_FLAGS_AND_COUNTS_REDACTED" : "STATIC_ARGUMENT_SHAPES_ONLY";
        if ((!alt && group.argumentRows != 3) || (alt && group.argumentRows < 4)) {
            link.status = "INVALID_LAMBDA_ARGUMENT_COUNT"; return link;
        }
        String[] impl = group.arguments.get(1);
        if (impl == null) { link.status = "MISSING_IMPLEMENTATION_ARGUMENT_1"; return link; }
        if (!methodHandle(impl)) { link.status = "INVALID_IMPLEMENTATION_ARGUMENT_1_METHOD_HANDLE"; return link; }
        if (!methodType(group.arguments.get(0)) || !methodType(group.arguments.get(2))) {
            link.status = "INVALID_LAMBDA_METHOD_TYPE_ARGUMENT"; return link;
        }
        if (alt) {
            String[] flags = group.arguments.get(3);
            if (flags == null || !flags[6].equals("integer") || !flags[7].isEmpty() || !flags[8].isEmpty()
                    || !flags[9].isEmpty() || !flags[10].isEmpty() || !flags[11].isEmpty()) {
                link.status = "INVALID_ALT_METAFACTORY_FLAGS_ARGUMENT"; return link;
            }
        }
        link.implementation = impl; link.status = "STATIC_IMPLEMENTATION_HANDLE";
        return link;
    }
    static final class Candidate {
        final String id, owner, status, match, mapping;
        long exactSites, nestedSites, handles, verified;
        Candidate(String[] row) {
            id = row[0]; status = row[1]; match = row[2];
            String proposed = row[5].replace('.', '/');
            // CSV source class names are not binary names for nested/local declarations.
            // Only a top-level identity independently spelled by its source path is accepted.
            boolean exact = !row[5].isEmpty() && owner(proposed) && row[6].equals(proposed + ".java");
            owner = exact ? proposed : "";
            mapping = row[5].isEmpty() ? "NO_NATIVE_CANDIDATE" : exact ? "EXACT_TOP_LEVEL_BINARY_IDENTITY" : "UNRESOLVED_SOURCE_TO_BINARY_IDENTITY";
        }
    }
    record Association(Candidate candidate, String evidence) {}
    static Association associate(String source, List<Candidate> candidates) {
        Candidate found = null; String evidence = "UNASSIGNED_NO_EXACT_OR_BINARY_NESTED_CANDIDATE";
        for (Candidate candidate : candidates) {
            if (candidate.owner.isEmpty()) continue;
            boolean exact = source.equals(candidate.owner), nested = source.startsWith(candidate.owner + "$");
            if (!exact && !nested) continue;
            if (found != null) return new Association(null, "UNASSIGNED_AMBIGUOUS_CANDIDATE_ASSOCIATION");
            found = candidate; evidence = exact ? "EXACT_NATIVE_CANDIDATE_OWNER" : "BINARY_NESTED_PREFIX_OWNER_DOLLAR";
        }
        return new Association(found, evidence);
    }
    static final class Site {
        final String[] row;
        Link link;
        String sourceStatus;
        Target target;
        Association association;
        Site(String[] row) { this.row = row; }
        GroupKey groupKey() { return new GroupKey(row[0], row[1], row[12]); }
        Symbol source() { return new Symbol(row[1], row[2], row[3]); }
    }
    record Target(String status, String entry, int declarations, int owners, String context) {
        List<Object> cells() { return List.of(status, entry, declarations, owners, context); }
    }
    static final class Result {
        final Map<String, Artifact> inputs = new TreeMap<>(), outputs = new TreeMap<>();
        final SortedMap<String, Long> counters = new TreeMap<>(), families = new TreeMap<>(), linkageStatuses = new TreeMap<>(), declarationStatuses = new TreeMap<>(), sourceStatuses = new TreeMap<>(), associations = new TreeMap<>();
        final Map<String, ClassInfo> classes = new HashMap<>();
        final Map<String, List<ClassInfo>> owners = new HashMap<>();
        final Map<MethodKey, Declaration> declarations = new HashMap<>();
        final Map<GroupKey, Group> groups = new HashMap<>();
        final List<Site> sites = new ArrayList<>();
        final List<Candidate> candidates = new ArrayList<>();
        long count(String key) { return counters.getOrDefault(key, 0L); }
        void increment(String key) { counters.merge(key, 1L, Long::sum); }
    }
    static void histogram(Map<String, Long> map, String key) { map.merge(key, 1L, Long::sum); }
    static String sourceStatus(Result r, Site site) {
        String[] s = site.row;
        if (!entry(s[0]) || !owner(s[1]) || !methodName(s[2])
                || !descriptor(s[3]) || !number(s[4], 0, 65_534) || !s[5].equals("invokedynamic") || !s[6].equals("invoke_dynamic")
                || !number(s[7], 1, 65_534) || !s[8].isEmpty() || !member(s[9]) || !descriptor(s[10])
                || !s[11].isEmpty() && !number(s[11], 0, 65_535) || !s[13].isEmpty() || !s[14].isEmpty())
            return "MALFORMED_INVOKEDYNAMIC_SITE";
        if (!number(s[12], 0, 65_534)) return "INVALID_BOOTSTRAP_INDEX";
        ClassInfo source = r.classes.get(s[0]);
        if (source == null || !source.owner.equals(s[1])) return "UNRESOLVED_SOURCE_PHYSICAL_CLASS";
        Declaration d = r.declarations.get(new MethodKey(s[0], site.source()));
        if (d == null) return "UNRESOLVED_SOURCE_METHOD";
        if (d.count != 1) return "AMBIGUOUS_SOURCE_METHOD";
        if (!d.code || Integer.parseInt(s[4]) >= d.codeBytes) return "INVALID_SOURCE_CODE_OFFSET";
        return "EXACT_SOURCE_CODE_DECLARATION";
    }
    static Target target(Result r, Site site) {
        Symbol symbol = site.link.target();
        if (symbol == null) return new Target("NOT_APPLICABLE_NO_IMPLEMENTATION_HANDLE", "", 0, 0, "NONE");
        List<ClassInfo> entries = r.owners.getOrDefault(symbol.owner, List.of());
        boolean sameOwner = symbol.owner.equals(site.row[1]);
        if (entries.isEmpty()) return new Target("UNRESOLVED_OWNER_ABSENT_EXTERNAL_OR_UNINDEXED", "", 0, 0, "NO_ARCHIVE_OWNER");
        String physical, context;
        if (sameOwner) {
            physical = site.row[0]; context = "EXACT_SOURCE_PHYSICAL_ENTRY";
            ClassInfo info = r.classes.get(physical);
            if (info == null || !info.owner.equals(symbol.owner)) return new Target("UNRESOLVED_SOURCE_ENTRY_CONTEXT", "", 0, entries.size(), context);
        } else {
            if (entries.size() != 1) {
                int matches = 0;
                for (ClassInfo info : entries) {
                    Declaration d = r.declarations.get(new MethodKey(info.entry, symbol));
                    if (d != null) matches += d.count;
                }
                return new Target("UNRESOLVED_AMBIGUOUS_PHYSICAL_OWNER_ENTRIES", "", matches, entries.size(), "NO_VERSION_OR_ENTRY_SELECTION");
            }
            physical = entries.getFirst().entry; context = "UNIQUE_PHYSICAL_OWNER_IN_ARCHIVE_NOT_RUNTIME_SELECTION";
        }
        Declaration d = r.declarations.get(new MethodKey(physical, symbol));
        if (d == null) return new Target("UNRESOLVED_NO_EXACT_DECLARATION_INHERITANCE_NOT_RESOLVED", physical, 0, entries.size(), context);
        if (d.count != 1) return new Target("UNRESOLVED_AMBIGUOUS_EXACT_DECLARATIONS", physical, d.count, entries.size(), context);
        return new Target("EXACT_PHYSICAL_DECLARATION", physical, 1, entries.size(), context);
    }

    static Result run(Path bytecode, Path modules, Path output) throws Exception {
        Result r = new Result();
        Map<String, Path> inputs = new LinkedHashMap<>();
        for (String name : HEADERS.keySet()) {
            Path input = (name.equals("module-traces.csv") ? modules : bytecode.resolve(name)).toRealPath();
            require(Files.isRegularFile(input), "input must be a regular file");
            inputs.put(name, input);
        }
        outputSafety(output, inputs.values());
        for (var item : inputs.entrySet()) r.inputs.put(item.getKey(), artifact(item.getValue()));
        Set<String> candidateIdentities = new HashSet<>();
        r.counters.put("module_trace_rows", rows(inputs.get("module-traces.csv"), HEADERS.get("module-traces.csv"), row -> {
            require(row[0].matches("[A-Za-z0-9][A-Za-z0-9_-]*") && structural(row[1]) && structural(row[2]), "invalid module identity or evidence");
            require(Set.of("UNMATCHED", "UNIQUE_CANDIDATE", "AMBIGUOUS").contains(row[1]), "unsupported module trace status");
            require(candidateIdentities.add(row[0] + "\n" + row[5]), "duplicate module candidate row");
            require(r.candidates.size() < MAX_MODULES, "module trace bound exceeded");
            r.candidates.add(new Candidate(row));
        }));
        r.candidates.sort(Comparator.comparing((Candidate c) -> c.id).thenComparing(c -> c.owner).thenComparing(c -> c.mapping));
        r.counters.put("class_rows", rows(inputs.get("classes.csv"), HEADERS.get("classes.csv"), row -> {
            require(entry(row[0]) && owner(row[2]) && number(row[1], 0, Integer.MAX_VALUE), "invalid physical class identity");
            require(r.classes.size() < MAX_CLASSES, "physical class bound exceeded");
            ClassInfo info = new ClassInfo(row[0], row[2], row[1]);
            require(r.classes.putIfAbsent(row[0], info) == null, "duplicate physical class entry");
            r.owners.computeIfAbsent(row[2], ignored -> new ArrayList<>()).add(info);
        }));
        long[] linkageRows = {0};
        r.counters.put("bootstrap_linkage_rows", rows(inputs.get("bootstrap-linkage.csv"), HEADERS.get("bootstrap-linkage.csv"), row -> {
            require(++linkageRows[0] <= MAX_LINKAGE, "bootstrap linkage row bound exceeded");
            GroupKey key = new GroupKey(row[0], row[1], row[2]);
            Group group = r.groups.get(key);
            if (group == null) {
                require(r.groups.size() < MAX_GROUPS, "bootstrap group bound exceeded");
                group = new Group(key); r.groups.put(key, group);
            }
            group.add(row);
        }));
        for (Group group : r.groups.values()) {
            ClassInfo info = r.classes.get(group.key.entry);
            if (info == null || !info.owner.equals(group.key.owner)) group.issues.add("INVALID_GROUP_PHYSICAL_CLASS");
            group.link = analyze(group);
        }
        // This pass streams all ~570 MB. Only invokedynamic rows survive the callback.
        r.counters.put("reference_rows", rows(inputs.get("references.csv"), HEADERS.get("references.csv"), row -> {
            if (!row[5].equals("invokedynamic") && !row[6].equals("invoke_dynamic")) return;
            require(r.sites.size() < MAX_SITES, "invokedynamic site bound exceeded");
            Site site = new Site(row); r.sites.add(site);
            if (row[5].equals("invokedynamic")) r.increment("opcode_invokedynamic_rows");
            if (row[6].equals("invoke_dynamic")) r.increment("kind_invoke_dynamic_rows");
            Group group = r.groups.get(site.groupKey());
            if (group != null) group.sites++;
        }));
        // Retain declarations only for exact source and implementation symbols, not the whole method table.
        Set<Symbol> wanted = new HashSet<>();
        for (Site site : r.sites) wanted.add(site.source());
        for (Group group : r.groups.values()) if (group.link.target() != null) wanted.add(group.link.target());
        r.counters.put("method_rows", rows(inputs.get("methods.csv"), HEADERS.get("methods.csv"), row -> {
            require(entry(row[0]) && owner(row[1]) && methodName(row[2]) && descriptor(row[3]), "invalid method declaration identity");
            require(row[5].equals("true") || row[5].equals("false"), "invalid declaration has_code boolean");
            require(row[5].equals("false") ? row[8].isEmpty() : number(row[8], 1, 65_535), "invalid declaration Code length");
            ClassInfo info = r.classes.get(row[0]);
            require(info != null && info.owner.equals(row[1]), "method declaration has no exact physical class");
            Symbol symbol = new Symbol(row[1], row[2], row[3]);
            if (!wanted.contains(symbol)) return;
            MethodKey key = new MethodKey(row[0], symbol);
            Declaration prior = r.declarations.get(key);
            if (prior != null) { prior.count++; r.increment("duplicate_relevant_method_rows"); }
            else {
                require(r.declarations.size() < MAX_DECLARATIONS, "retained declaration bound exceeded");
                r.declarations.put(key, new Declaration(row));
            }
        }));
        r.counters.put("retained_method_declarations", (long)r.declarations.size());
        r.counters.put("bootstrap_groups", (long)r.groups.size());
        r.counters.put("observed_invokedynamic_sites", (long)r.sites.size());
        for (String key : List.of("static_implementation_handle_sites", "exact_target_declaration_sites", "unresolved_target_declaration_sites", "module_associated_sites", "module_unassigned_sites", "bootstrap_groups_without_observed_invokedynamic", "malformed_bootstrap_groups"))
            r.counters.put(key, 0L);
        for (Group group : r.groups.values()) {
            if (group.sites == 0) r.increment("bootstrap_groups_without_observed_invokedynamic");
            if (!group.link.issues.isEmpty() || group.link.status.startsWith("MALFORMED") || group.link.status.startsWith("INVALID")
                    || group.link.status.startsWith("MISSING") || group.link.status.startsWith("AMBIGUOUS")) r.increment("malformed_bootstrap_groups");
        }
        for (Site site : r.sites) {
            site.sourceStatus = sourceStatus(r, site);
            Group group = r.groups.get(site.groupKey());
            site.link = group == null ? new Link() : group.link;
            if (site.sourceStatus.equals("MALFORMED_INVOKEDYNAMIC_SITE") || site.sourceStatus.equals("INVALID_BOOTSTRAP_INDEX") || site.sourceStatus.equals("INVALID_SOURCE_CODE_OFFSET")) {
                site.link = new Link(); site.link.family = "INVALID_SITE"; site.link.status = site.sourceStatus;
            }
            site.target = target(r, site); site.association = associate(site.row[1], r.candidates);
            histogram(r.families, site.link.family); histogram(r.linkageStatuses, site.link.status);
            histogram(r.declarationStatuses, site.target.status); histogram(r.sourceStatuses, site.sourceStatus);
            histogram(r.associations, site.association.evidence);
            if (site.link.linked()) {
                r.increment("static_implementation_handle_sites");
                r.increment(site.target.status.equals("EXACT_PHYSICAL_DECLARATION") ? "exact_target_declaration_sites" : "unresolved_target_declaration_sites");
            }
            Candidate c = site.association.candidate;
            if (c == null) r.increment("module_unassigned_sites");
            else {
                r.increment("module_associated_sites");
                if (site.association.evidence.equals("EXACT_NATIVE_CANDIDATE_OWNER")) c.exactSites++; else c.nestedSites++;
                if (site.link.linked()) c.handles++;
                if (site.target.status.equals("EXACT_PHYSICAL_DECLARATION")) c.verified++;
            }
        }
        // Sorting only compact retained sites; reference order never changes input files.
        r.sites.sort((a, b) -> Arrays.compare(a.row, b.row));
        require(r.families.values().stream().mapToLong(Long::longValue).sum() == r.sites.size(), "site accounting mismatch");
        unchanged(inputs, r.inputs);
        outputSafety(output, inputs.values());
        Files.createDirectories(output);
        // Remove completion markers only after every input has parsed and every target passed safety checks.
        Files.deleteIfExists(output.resolve("SHA256SUMS")); Files.deleteIfExists(output.resolve("report.json"));
        publishTables(r, output);
        for (String name : ARTIFACTS) if (!name.equals("README.md")) r.outputs.put(name, artifact(output.resolve(name)));
        Files.writeString(output.resolve("README.md"), readme(r), StandardCharsets.UTF_8);
        r.outputs.put("README.md", artifact(output.resolve("README.md")));
        unchanged(inputs, r.inputs);
        Files.writeString(output.resolve("report.json"), report(r), StandardCharsets.UTF_8);
        SortedMap<String, Artifact> manifest = new TreeMap<>(r.outputs);
        manifest.put("report.json", artifact(output.resolve("report.json")));
        StringBuilder sums = new StringBuilder();
        manifest.forEach((name, a) -> sums.append(a.sha256).append("  ").append(name).append('\n'));
        Files.writeString(output.resolve("SHA256SUMS"), sums, StandardCharsets.UTF_8);
        return r;
    }
    static void unchanged(Map<String, Path> files, Map<String, Artifact> before) throws Exception {
        for (var item : files.entrySet()) require(artifact(item.getValue()).equals(before.get(item.getKey())), "read-only input changed during the join");
    }
    static List<Object> proofs() { return new ArrayList<>(Collections.nCopies(6, false)); }
    static void publishTables(Result r, Path output) throws IOException {
        try (Writer out = writer(output.resolve("invokedynamic-sites.csv"), SITE_HEADER)) {
            for (Site site : r.sites) {
                String[] s = site.row;
                List<Object> cells = new ArrayList<>(List.of(s[0], s[1], s[2], s[3], s[4], s[11], s[7], s[12], s[9], s[10], site.sourceStatus));
                cells.addAll(site.link.cells()); cells.addAll(site.target.cells());
                Candidate c = site.association.candidate;
                cells.addAll(List.of(c == null ? "" : c.id, c == null ? "" : c.owner, site.association.evidence,
                        c == null ? "" : c.status, c == null ? "" : c.match));
                cells.addAll(proofs()); write(out, cells);
            }
        }
        List<Group> groups = new ArrayList<>(r.groups.values());
        groups.sort(Comparator.comparing((Group g) -> g.key.entry).thenComparing(g -> g.key.owner).thenComparing(g -> g.key.index));
        try (Writer out = writer(output.resolve("bootstrap-groups.csv"), "entry,source_class,bootstrap_index,observed_invokedynamic_sites," + LINK_HEADER + "," + PROOF_HEADER)) {
            for (Group group : groups) {
                List<Object> cells = new ArrayList<>(List.of(group.key.entry, group.key.owner, group.key.index, group.sites));
                cells.addAll(group.link.cells()); cells.addAll(proofs()); write(out, cells);
            }
        }
        try (Writer out = writer(output.resolve("module-summary.csv"), "module_id,candidate_owner,trace_status,match_evidence,binary_mapping_status,physical_owner_entries,exact_owner_sites,binary_nested_sites,static_implementation_handle_sites,exact_target_declaration_sites," + PROOF_HEADER)) {
            for (Candidate c : r.candidates) {
                List<Object> cells = new ArrayList<>(List.of(c.id, c.owner, c.status, c.match, c.mapping,
                        r.owners.getOrDefault(c.owner, List.of()).size(), c.exactSites, c.nestedSites, c.handles, c.verified));
                cells.addAll(proofs()); write(out, cells);
            }
        }
    }
    static String q(String value) {
        StringBuilder out = new StringBuilder("\"");
        for (char c : value.toCharArray()) {
            if (c == '"' || c == '\\') out.append('\\').append(c);
            else if (c < 32) out.append(String.format(Locale.ROOT, "\\u%04x", (int)c));
            else out.append(c);
        }
        return out.append('"').toString();
    }
    static String counts(Map<String, Long> values) {
        List<String> fields = new ArrayList<>();
        values.forEach((key, value) -> fields.add(q(key) + ": " + value));
        return "{" + String.join(", ", fields) + "}";
    }
    static String artifacts(Map<String, Artifact> values) {
        List<String> fields = new ArrayList<>();
        values.forEach((key, a) -> fields.add("    " + q(key) + ": {\"bytes\": " + a.bytes + ", \"sha256\": " + q(a.sha256) + "}"));
        return "{\n" + String.join(",\n", fields) + "\n  }";
    }
    static String report(Result r) {
        return "{\n  \"schema_version\": 1,\n  \"tool\": \"LambdaLinks\",\n  \"java_feature_version\": 21,\n"
                + "  \"completed\": true,\n  \"input_preservation_verified\": true,\n"
                + "  \"coverage_scope\": \"All observed invokedynamic rows in the supplied CSVs; not independent original-JAR coverage verification\",\n"
                + "  \"inputs\": " + artifacts(r.inputs) + ",\n  \"outputs\": " + artifacts(r.outputs) + ",\n"
                + "  \"counters\": " + counts(r.counters) + ",\n  \"invokedynamic_families\": " + counts(r.families) + ",\n"
                + "  \"linkage_statuses\": " + counts(r.linkageStatuses) + ",\n  \"target_declaration_statuses\": " + counts(r.declarationStatuses) + ",\n"
                + "  \"source_site_statuses\": " + counts(r.sourceStatuses) + ",\n  \"module_associations\": " + counts(r.associations) + ",\n"
                + "  \"limits\": {\"csv_cell_chars\": " + MAX_CELL + ", \"csv_record_chars\": " + MAX_RECORD
                + ", \"csv_columns\": 64, \"physical_classes\": " + MAX_CLASSES + ", \"bootstrap_groups\": " + MAX_GROUPS
                + ", \"bootstrap_rows\": " + MAX_LINKAGE + ", \"invokedynamic_sites\": " + MAX_SITES + ", \"module_rows\": " + MAX_MODULES
                + ", \"retained_declarations\": " + MAX_DECLARATIONS + ", \"bootstrap_dynamic_depth\": 0},\n"
                + "  \"interpretation\": " + q(BOUNDARIES) + ",\n"
                + "  \"runtime_proof\": {\"invocation_proven\": false, \"execution_proven\": false, \"event_registration_proven\": false, \"captured_argument_values_proven\": false, \"dynamic_dispatch_resolved\": false, \"runtime_ownership_proven\": false}\n}\n";
    }
    static final String BOUNDARIES = "Static linkage only. No invocation, execution, reachability, event registration, captured-argument values, dynamic dispatch, access/adaptation verification, or runtime ownership. "
            + "altMetafactory flags/counts are redacted: only the known argument prefix is checked; extension layout and bootstrap success remain unverified. "
            + "No inherited-method search, external lookup, multi-release overlay, or target-entry guessing. "
            + "Module labels describe only exact source candidate owners or owner+'$' binary prefixes; inherited support classes stay unassigned. "
            + "No input classes loaded, bootstrap evaluation, string/numeric literal payloads, timestamps, or host paths. "
            + "Memory is proportional to bounded classes/bootstrap groups/retained sites/relevant declarations; references.csv is streamed. "
            + "Headers and CSV framing/UTF-8 are strict; malformed semantic linkage is retained, structural CSV corruption is fatal. "
            + "Hashes cover the five consumed CSV inputs, not unconsumed upstream reports or the original JAR. SHA256SUMS covers report.json and data/README outputs, excluding itself.";
    static String readme(Result r) {
        StringBuilder out = new StringBuilder("# Lambda implementation-handle links\n\nSchema 1; JDK 21; completed static CSV join. All runtime proof flags are **false**.\n\n");
        out.append("## Counts\n\n| Counter | Count |\n| --- | ---: |\n");
        r.counters.forEach((name, count) -> out.append('|').append(name).append('|').append(count).append("|\n"));
        out.append("\n## All observed invokedynamic families\n\n| Family | Sites |\n| --- | ---: |\n");
        r.families.forEach((name, count) -> out.append('|').append(name).append('|').append(count).append("|\n"));
        out.append("\n## Target declaration boundaries\n\n| Status | Sites |\n| --- | ---: |\n");
        r.declarationStatuses.forEach((name, count) -> out.append('|').append(name).append('|').append(count).append("|\n"));
        out.append("\n## Files and joins\n\n")
                .append("- `invokedynamic-sites.csv`: every observed site, including non-lambda, malformed, missing, and unresolved cases. Key bootstrap joins by `(entry, source_class, bootstrap_index)`; never by global index or simple name.\n")
                .append("- `bootstrap-groups.csv`: every static group, including groups with zero observed invokedynamic sites (possibly condy/unused metadata). Counts here are groups, not executed bootstraps.\n")
                .append("- `module-summary.csv`: every supplied module candidate/unmatched row, including zero-site candidates. Module association labels only the site's source class.\n")
                .append("- `report.json`: all counters, input/data hashes, status histograms, bounds, and interpretation. `SHA256SUMS` also hashes this report.\n\n")
                .append("Sites are sorted lexicographically by their complete input reference row (entry first; numeric fields are decimal strings). Offsets and debug lines are unmodified classfile metadata.\n\n")
                .append("Same-owner targets must declare the exact method in the exact source physical entry. Different-owner targets require exactly one physical owner entry in the supplied classes table. Multiple entries stay ambiguous even if only one declares the signature. No runtime version is selected. Missing exact declarations stay unresolved, including possible inheritance. `target_declaration_count` counts exact rows in the selected context, or all physical contexts for ambiguous owners.\n\n")
                .append("## Limits and interpretation\n\n").append(BOUNDARIES).append("\n\n")
                .append("Bounds: CSV cell ").append(MAX_CELL).append(" chars; record ").append(MAX_RECORD).append(" chars; 64 columns; classes ").append(MAX_CLASSES)
                .append("; bootstrap groups ").append(MAX_GROUPS).append("; linkage rows ").append(MAX_LINKAGE).append("; sites ").append(MAX_SITES)
                .append("; module rows ").append(MAX_MODULES).append("; retained declarations ").append(MAX_DECLARATIONS).append(". Exceeding a bound is fatal, never truncation.\n\n")
                .append("## Reproduce / deploy\n\nRun from `fabric-mod` with the existing pinned full JDK 21.0.11; no dependencies, downloads, Gradle tasks, or installation.\n\n```sh\n")
                .append("java -Xmx1200m tools/deobfuscation/LambdaLinks.java --self-test\n")
                .append("java -Xmx1200m tools/deobfuscation/LambdaLinks.java --bytecode-dir build/deobfuscation/bytecode --module-traces docs/generated/native-module-traces.csv --output docs/generated/lambda-links\n```\n\n")
                .append("Deploy by copying this generated directory. Consumers need no classes or JAR. Verify `SHA256SUMS` (for example `sha256sum -c SHA256SUMS` on Linux). Exit 0 includes unresolved evidence; exit 2 is fatal. Only consume a run with a successfully published report and matching hashes.\n\n")
                .append("## Input SHA-256\n\n| Logical input | Bytes | SHA-256 |\n| --- | ---: | --- |\n");
        r.inputs.forEach((name, a) -> out.append('|').append(name).append('|').append(a.bytes).append('|').append(a.sha256).append("|\n"));
        out.append("\n## Data output SHA-256\n\n| Output | Bytes | SHA-256 |\n| --- | ---: | --- |\n");
        r.outputs.forEach((name, a) -> out.append('|').append(name).append('|').append(a.bytes).append('|').append(a.sha256).append("|\n"));
        return out.toString();
    }

    static int assertions;
    static void check(boolean condition, String contract) {
        assertions++; if (!condition) throw new AssertionError(contract);
    }
    @FunctionalInterface interface Checked { void run() throws Exception; }
    static void rejects(Checked action, String contract) throws Exception {
        boolean rejected = false;
        try { action.run(); } catch (Problem | CharacterCodingException expected) { rejected = true; }
        check(rejected, contract);
    }
    static final class Fixture {
        final Map<String, List<String[]>> tables = new LinkedHashMap<>();
        final Set<String> physical = new HashSet<>();
        int offset;
        Fixture() { HEADERS.keySet().forEach(name -> tables.put(name, new ArrayList<>())); }
        void add(String table, String... cells) { tables.get(table).add(cells); }
        void source(String physicalEntry, String sourceOwner, String parent) {
            if (!physical.add(physicalEntry)) return;
            add("classes.csv", physicalEntry, physicalEntry.startsWith("META-INF/versions/") ? "21" : "0", sourceOwner,
                    "0", "65", "0x0021", parent, "", "0".repeat(64), "100", "0", "1", "1", "1", "0");
            method(physicalEntry, sourceOwner, "sites", "()V");
        }
        void method(String physicalEntry, String sourceOwner, String name, String desc) {
            add("methods.csv", physicalEntry, sourceOwner, name, desc, "0x0009", "true", "10", "10", "65535", "1", "0", "");
        }
        void module(String id, String candidate, String source, String status) {
            add("module-traces.csv", id, status, candidate.isEmpty() ? "" : "ID_LITERAL_MATCH", "p.Option", "1", candidate,
                    source, "1", "DO_NOT_EXPORT_LITERAL_PAYLOAD", "1", "PARSED", "p.Support", "[]", "1", "", "", "0", "0", "0", "false");
        }
        String[] handle(String physicalEntry, String sourceOwner, int index, String bsmOwner, String name, String desc) {
            String[] row = {physicalEntry, sourceOwner, "" + index, "bootstrap_handle", "", "10", "method_handle", "invokeStatic", bsmOwner, name, desc, ""};
            tables.get("bootstrap-linkage.csv").add(row); return row;
        }
        String[] argument(String physicalEntry, String sourceOwner, int index, int argument, String kind, String handle, String target, String name, String desc) {
            String[] row = {physicalEntry, sourceOwner, "" + index, "argument", "" + argument, "11", kind, handle, target, name, desc, ""};
            tables.get("bootstrap-linkage.csv").add(row); return row;
        }
        void lambda(String physicalEntry, String sourceOwner, int index, String target, String name, String desc, boolean alt) {
            handle(physicalEntry, sourceOwner, index, LM, alt ? "altMetafactory" : "metafactory", alt ? ALT : META);
            argument(physicalEntry, sourceOwner, index, 0, "method_type", "", "", "", "()V");
            argument(physicalEntry, sourceOwner, index, 1, "method_handle", "invokeStatic", target, name, desc);
            argument(physicalEntry, sourceOwner, index, 2, "method_type", "", "", "", "()V");
            if (alt) argument(physicalEntry, sourceOwner, index, 3, "integer", "", "", "", "");
        }
        String[] site(String physicalEntry, String sourceOwner, int index) {
            String[] row = {physicalEntry, sourceOwner, "sites", "()V", "" + offset++, "invokedynamic", "invoke_dynamic", "12", "", "run", "()Ljava/lang/Runnable;", "7", "" + index, "", ""};
            tables.get("references.csv").add(row); return row;
        }
        String[] boot(String physicalEntry, int index, String role, String argument) {
            return tables.get("bootstrap-linkage.csv").stream().filter(row -> row[0].equals(physicalEntry) && row[2].equals("" + index)
                    && row[3].equals(role) && row[4].equals(argument)).findFirst().orElseThrow();
        }
        void writeTo(Path directory, boolean reverse) throws Exception {
            noRedirection(directory); Files.createDirectories(directory);
            for (var item : tables.entrySet()) {
                Path file = directory.resolve(item.getKey());
                require(!Files.exists(file, LinkOption.NOFOLLOW_LINKS), "fixture destination already exists");
                try (Writer out = writer(file, HEADERS.get(item.getKey()))) {
                    List<String[]> rows = new ArrayList<>(item.getValue());
                    if (reverse) Collections.reverse(rows);
                    for (String[] row : rows) write(out, List.of(row));
                }
            }
        }
    }
    static Fixture fixture() {
        Fixture f = new Fixture();
        String a = "p/A.class", version = "META-INF/versions/21/p/A.class";
        f.source(a, "p/A", "p/Support"); f.source(version, "p/A", "p/Support");
        for (String name : List.of("B", "A$Inner", "Amazing", "Support", "Over", "VersionTarget", "Duplicate", "Parent", "Child", "Thing", "Outer$Inner", "Collision"))
            f.source("p/" + name + ".class", "p/" + name, name.equals("Child") ? "p/Parent" : name.equals("B") ? "p/Support" : "java/lang/Object");
        f.source("META-INF/versions/21/p/VersionTarget.class", "p/VersionTarget", "java/lang/Object");
        f.module("a", "p.A", "p/A.java", "UNIQUE_CANDIDATE");
        f.module("b", "p.B", "p/B.java", "UNIQUE_CANDIDATE");
        f.module("missing", "", "", "UNMATCHED");
        f.module("unmappable", "p.Outer.Inner", "p/Outer.java", "UNIQUE_CANDIDATE");
        f.module("collision-1", "p.Collision", "p/Collision.java", "UNIQUE_CANDIDATE");
        f.module("collision-2", "p.Collision", "p/Collision.java", "UNIQUE_CANDIDATE");
        f.method(a, "p/A", "baseBody", "()V"); f.method(version, "p/A", "versionBody", "()V");
        f.method("p/B.class", "p/B", "otherBody", "()V");
        f.method("p/Over.class", "p/Over", "over", "()V"); f.method("p/Over.class", "p/Over", "over", "(I)V");
        f.method("p/VersionTarget.class", "p/VersionTarget", "onlyBase", "()V");
        f.method("p/Duplicate.class", "p/Duplicate", "dup", "()V"); f.method("p/Duplicate.class", "p/Duplicate", "dup", "()V");
        f.method("p/Parent.class", "p/Parent", "inherited", "()V"); f.method("p/Thing.class", "p/Thing", "<init>", "(I)V");
        f.lambda(a, "p/A", 0, "p/A", "baseBody", "()V", false); f.site(a, "p/A", 0); f.site(a, "p/A", 0);
        f.lambda("p/B.class", "p/B", 0, "p/B", "otherBody", "()V", false); f.site("p/B.class", "p/B", 0);
        f.lambda(version, "p/A", 0, "p/A", "versionBody", "()V", false); f.site(version, "p/A", 0);
        f.lambda(version, "p/A", 1, "p/A", "baseBody", "()V", false); f.site(version, "p/A", 1);
        for (int index = 1; index <= 22; index++) {
            f.lambda(a, "p/A", index, "p/A", "baseBody", "()V", index == 4 || index == 22); f.site(a, "p/A", index);
        }
        f.boot(a, 1, "bootstrap_handle", "")[8] = "p/LambdaMetafactory";
        f.boot(a, 2, "bootstrap_handle", "")[9] = "metafactoryLike";
        f.boot(a, 3, "bootstrap_handle", "")[10] = ALT;
        f.boot(a, 5, "argument", "1")[8] = "p/External";
        f.boot(a, 6, "argument", "1")[9] = "absent";
        String[] over = f.boot(a, 7, "argument", "1"); over[8] = "p/Over"; over[9] = "over"; over[10] = "(I)V";
        String[] ambiguous = f.boot(a, 8, "argument", "1"); ambiguous[8] = "p/VersionTarget"; ambiguous[9] = "onlyBase";
        String[] duplicate = f.boot(a, 9, "argument", "1"); duplicate[8] = "p/Duplicate"; duplicate[9] = "dup";
        String[] inherited = f.boot(a, 10, "argument", "1"); inherited[8] = "p/Child"; inherited[9] = "inherited";
        f.boot(a, 11, "argument", "1")[6] = "method_type";
        f.tables.get("bootstrap-linkage.csv").remove(f.boot(a, 12, "argument", "1"));
        f.tables.get("bootstrap-linkage.csv").add(f.boot(a, 13, "argument", "1").clone());
        f.tables.get("bootstrap-linkage.csv").remove(f.boot(a, 14, "bootstrap_handle", ""));
        f.tables.get("bootstrap-linkage.csv").add(f.boot(a, 15, "bootstrap_handle", "").clone());
        f.boot(a, 16, "bootstrap_handle", "")[7] = "invokeVirtual";
        f.boot(a, 17, "argument", "1")[7] = "getField";
        f.boot(a, 18, "argument", "0")[4] = "not-an-index";
        f.boot(a, 19, "argument", "2")[10] = "(broken";
        String[] constructor = f.boot(a, 20, "argument", "1"); constructor[7] = "newInvokeSpecial"; constructor[8] = "p/Thing"; constructor[9] = "<init>"; constructor[10] = "(I)V";
        f.boot(a, 21, "bootstrap_handle", "")[10] = "(broken";
        f.argument(a, "p/A", 22, 4, "integer", "", "", "", "");
        f.argument(a, "p/A", 22, 5, "method_type", "", "", "", "()V");
        f.site(a, "p/A", 99); // No bootstrap group.
        f.site(a, "p/A", 0)[12] = "bad-index";
        f.site(a, "p/A", 0)[5] = "invokevirtual"; // Kind/opcode discrepancy must remain visible.
        f.site(a, "p/A", 0)[4] = "65535"; // Outside any valid Code instruction offset.
        for (String name : List.of("A$Inner", "Amazing", "Support", "Outer$Inner", "Collision")) {
            String physical = "p/" + name + ".class", binary = "p/" + name;
            f.method(physical, binary, "body", "()V");
            f.lambda(physical, binary, 0, binary, "body", "()V", false); f.site(physical, binary, 0);
        }
        f.handle(a, "p/A", 30, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;");
        f.argument(a, "p/A", 30, 0, "string_redacted", "", "", "", ""); f.site(a, "p/A", 30);
        f.handle(a, "p/A", 31, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;"); f.site(a, "p/A", 31);
        f.handle(a, "p/A", 32, "p/OtherBootstrap", "bootstrap", "()V"); f.site(a, "p/A", 32);
        f.lambda(a, "p/A", 33, "p/A", "baseBody", "()V", false); // Unused bootstrap metadata, not a site.
        f.add("references.csv", a, "p/A", "sites", "()V", "200", "getfield", "field_read", "30", "p/A", "field", "I", "", "", "", "");
        return f;
    }
    static Site find(Result r, String physical, String index) {
        return r.sites.stream().filter(site -> site.row[0].equals(physical) && site.row[12].equals(index)
                && site.sourceStatus.equals("EXACT_SOURCE_CODE_DECLARATION")).findFirst().orElseThrow();
    }
    static void selfTest(Path root) throws Exception {
        Path home = owned(root, Path.of(TEST_OUTPUT), TEST_OUTPUT);
        Files.createDirectories(home);
        Path work = Files.createTempDirectory(home, "fixture-");
        Fixture fixture = fixture(); Path input = work.resolve("input"); fixture.writeTo(input, false);
        Map<String, Artifact> original = new TreeMap<>();
        for (String name : HEADERS.keySet()) original.put(name, artifact(input.resolve(name)));
        Result r = run(input, input.resolve("module-traces.csv"), work.resolve("result-a"));
        String a = "p/A.class", v = "META-INF/versions/21/p/A.class";
        check(r.sites.size() == fixture.tables.get("references.csv").size() - 1, "retain every observed dynamic row, exclude ordinary field operands");
        check(r.count("reference_rows") == fixture.tables.get("references.csv").size(), "stream accounts for all reference rows");
        check(find(r, a, "0").link.target().name.equals("baseBody"), "base physical-entry join");
        check(find(r, v, "0").link.target().name.equals("versionBody"), "same owner/index in different physical entry stays separate");
        check(find(r, "p/B.class", "0").link.target().name.equals("otherBody"), "same index in different classes stays separate");
        check(r.groups.get(new GroupKey(a, "p/A", "0")).sites == 4, "shared bootstrap counts all raw observed references without fabricating sites");
        check(r.sites.stream().filter(s -> s.row[0].equals(a) && s.row[12].equals("0") && s.link.linked()).count() == 2, "two distinct Code sites share one implementation handle");
        check(find(r, a, "1").link.family.equals("OTHER") && find(r, a, "1").link.target() == null, "wrong bootstrap owner never yields lambda target");
        check(find(r, a, "2").link.status.equals("UNRECOGNIZED_LAMBDA_BOOTSTRAP_NAME"), "exact bootstrap method name required");
        check(find(r, a, "3").link.status.equals("UNRECOGNIZED_LAMBDA_BOOTSTRAP_DESCRIPTOR"), "exact bootstrap descriptor required");
        check(find(r, a, "4").link.family.equals("LAMBDA_ALT_METAFACTORY") && find(r, a, "4").link.linked(), "alternate metafactory prefix links argument 1");
        check(find(r, a, "22").link.scope.equals("KNOWN_PREFIX_ONLY_ALT_FLAGS_AND_COUNTS_REDACTED"), "alt extensions never infer redacted flag/count values");
        check(find(r, a, "5").target.status.equals("UNRESOLVED_OWNER_ABSENT_EXTERNAL_OR_UNINDEXED"), "external/missing owner remains unresolved");
        check(find(r, a, "6").target.status.equals("UNRESOLVED_NO_EXACT_DECLARATION_INHERITANCE_NOT_RESOLVED"), "missing exact target remains unresolved");
        check(find(r, a, "7").target.status.equals("EXACT_PHYSICAL_DECLARATION") && find(r, a, "7").target.declarations == 1, "overloads matched by full descriptor");
        check(find(r, a, "8").target.status.equals("UNRESOLVED_AMBIGUOUS_PHYSICAL_OWNER_ENTRIES") && find(r, a, "8").target.declarations == 1, "multiple physical owners ambiguous even with only one matching method");
        check(find(r, a, "9").target.status.equals("UNRESOLVED_AMBIGUOUS_EXACT_DECLARATIONS"), "duplicate exact method declarations remain ambiguous");
        check(find(r, a, "10").target.status.equals("UNRESOLVED_NO_EXACT_DECLARATION_INHERITANCE_NOT_RESOLVED"), "inherited implementation never guessed from parent");
        check(find(r, v, "1").target.status.equals("UNRESOLVED_NO_EXACT_DECLARATION_INHERITANCE_NOT_RESOLVED"), "same-owner target never falls back to another physical entry");
        check(find(r, a, "11").link.status.equals("INVALID_IMPLEMENTATION_ARGUMENT_1_METHOD_HANDLE"), "argument 1 must be a MethodHandle");
        check(find(r, a, "12").link.issues.contains("NONCONTIGUOUS_ARGUMENT_INDEXES"), "missing argument stays explicit");
        check(find(r, a, "13").link.issues.contains("DUPLICATE_ARGUMENT_INDEX"), "duplicate argument stays explicit");
        check(find(r, a, "14").link.status.equals("MISSING_BOOTSTRAP_HANDLE"), "missing bootstrap handle stays explicit");
        check(find(r, a, "15").link.status.equals("AMBIGUOUS_BOOTSTRAP_HANDLE") && find(r, a, "15").link.bootstrap == null, "ambiguous bootstrap handle has no selected symbol");
        check(find(r, a, "16").link.status.equals("INVALID_LAMBDA_BOOTSTRAP_HANDLE_KIND"), "LambdaMetafactory must be static");
        check(find(r, a, "17").link.status.equals("INVALID_IMPLEMENTATION_ARGUMENT_1_METHOD_HANDLE"), "field handle cannot be implementation method");
        check(find(r, a, "18").link.issues.contains("INVALID_ARGUMENT_INDEX"), "malformed argument index stays explicit");
        check(find(r, a, "19").link.status.equals("INVALID_LAMBDA_METHOD_TYPE_ARGUMENT"), "malformed method type stays explicit");
        check(find(r, a, "20").link.implementation[7].equals("newInvokeSpecial") && find(r, a, "20").target.status.equals("EXACT_PHYSICAL_DECLARATION"), "constructor method reference retains handle kind and exact declaration");
        check(find(r, a, "21").link.status.equals("MALFORMED_BOOTSTRAP_HANDLE"), "malformed bootstrap descriptor stays explicit");
        check(find(r, a, "99").link.status.equals("MISSING_BOOTSTRAP_GROUP"), "missing linkage group stays explicit");
        check(r.linkageStatuses.getOrDefault("INVALID_BOOTSTRAP_INDEX", 0L) == 1, "invalid bootstrap index retained");
        check(r.linkageStatuses.getOrDefault("MALFORMED_INVOKEDYNAMIC_SITE", 0L) == 2, "opcode discrepancy and invalid offset retained");
        check(find(r, a, "30").link.family.equals("STRING_CONCAT") && find(r, a, "31").link.family.equals("OBJECT_METHODS") && find(r, a, "32").link.family.equals("OTHER"), "non-lambda dynamic families stay separate");
        check(r.count("bootstrap_groups_without_observed_invokedynamic") == 1, "unused bootstrap is metadata, never fabricated site");
        check(find(r, a, "0").association.evidence.equals("EXACT_NATIVE_CANDIDATE_OWNER"), "exact module candidate association");
        check(find(r, "p/A$Inner.class", "0").association.evidence.equals("BINARY_NESTED_PREFIX_OWNER_DOLLAR"), "binary nested module association");
        check(find(r, "p/Amazing.class", "0").association.candidate == null, "similar prefix is not nested module ownership");
        check(find(r, "p/Support.class", "0").association.candidate == null, "inherited support is not attributed to either module");
        check(find(r, "p/Outer$Inner.class", "0").association.candidate == null, "source nested names do not fabricate binary identities");
        check(find(r, "p/Collision.class", "0").association.evidence.equals("UNASSIGNED_AMBIGUOUS_CANDIDATE_ASSOCIATION"), "competing candidates do not select an owner");
        check(r.candidates.stream().anyMatch(c -> c.id.equals("missing") && c.exactSites + c.nestedSites == 0), "unmatched module retained with zero counts");
        // Descriptor oracle uses only the host JDK, never any supplied target class.
        for (var method : java.lang.invoke.LambdaMetafactory.class.getDeclaredMethods()) {
            if (method.getName().equals("metafactory") || method.getName().equals("altMetafactory")) {
                String actual = java.lang.invoke.MethodType.methodType(method.getReturnType(), method.getParameterTypes()).toMethodDescriptorString();
                check(actual.equals(method.getName().equals("metafactory") ? META : ALT), "descriptor agrees with JDK 21 declaration");
            }
        }
        run(input, input.resolve("module-traces.csv"), work.resolve("result-b"));
        for (String name : PUBLISHED) check(artifact(work.resolve("result-a").resolve(name)).equals(artifact(work.resolve("result-b").resolve(name))), "byte-identical independent outputs: " + name);
        Path reversed = work.resolve("reversed"); fixture.writeTo(reversed, true);
        run(reversed, reversed.resolve("module-traces.csv"), work.resolve("result-reversed"));
        for (String name : List.of("invokedynamic-sites.csv", "bootstrap-groups.csv", "module-summary.csv"))
            check(artifact(work.resolve("result-a").resolve(name)).equals(artifact(work.resolve("result-reversed").resolve(name))), "data independent of input row order: " + name);
        for (String name : PUBLISHED) {
            String content = Files.readString(work.resolve("result-a").resolve(name));
            check(!content.contains("DO_NOT_EXPORT_LITERAL_PAYLOAD") && !content.contains(root.toString()) && !content.contains(work.toString()), "literal/host-path redaction: " + name);
        }
        verifyPublished(work.resolve("result-a"), r);
        parserTests(work, input);
        safetyTests(root, work, input);
        for (String name : HEADERS.keySet()) check(original.get(name).equals(artifact(input.resolve(name))), "read-only fixture input preserved: " + name);
        String result = "{\n  \"tool\": \"LambdaLinks\",\n  \"passed\": true,\n  \"assertions\": " + assertions
                + ",\n  \"observed_invokedynamic_sites\": " + r.sites.size() + ",\n  \"input_preservation_verified\": true,\n  \"deterministic_outputs_verified\": true,\n  \"symlink_guard_exercised\": " + symlinkTested + "\n}\n";
        Path resultFile = home.resolve("self-test-result.json"); noRedirection(resultFile);
        // Replace the directory entry, never truncate a pre-existing hard-linked result inode.
        Files.deleteIfExists(resultFile); Files.writeString(resultFile, result, StandardCharsets.UTF_8, StandardOpenOption.CREATE_NEW);
        System.out.println("PASS LambdaLinks offline self-test: " + assertions + " assertions; sites=" + r.sites.size());
    }

    static void verifyPublished(Path output, Result result) throws Exception {
        for (String name : List.of("invokedynamic-sites.csv", "bootstrap-groups.csv", "module-summary.csv")) {
            String header;
            try (Csv csv = new Csv(Files.newBufferedReader(output.resolve(name), StandardCharsets.UTF_8))) {
                header = String.join(",", csv.next());
            }
            String[] columns = header.split(",", -1);
            List<Integer> flags = new ArrayList<>();
            for (String flag : PROOF_HEADER.split(",")) flags.add(List.of(columns).indexOf(flag));
            long count = rows(output.resolve(name), header, row -> {
                for (int column : flags) check(column >= 0 && row[column].equals("false"), "runtime proof flags always false");
            });
            long expected = name.equals("invokedynamic-sites.csv") ? result.sites.size() : name.equals("bootstrap-groups.csv") ? result.groups.size() : result.candidates.size();
            check(count == expected, "published CSV has every retained row: " + name);
        }
        List<String> lines = Files.readAllLines(output.resolve("SHA256SUMS"), StandardCharsets.UTF_8);
        check(lines.size() == 5, "manifest covers CSVs, README and JSON, excluding itself");
        for (String line : lines) {
            check(line.length() > 66 && line.substring(64, 66).equals("  "), "strict SHA256SUMS framing");
            String name = line.substring(66);
            check(PUBLISHED.contains(name) && artifact(output.resolve(name)).sha256.equals(line.substring(0, 64)), "output hash verifies: " + name);
        }
        for (var item : result.outputs.entrySet()) check(item.getValue().equals(artifact(output.resolve(item.getKey()))), "report's data hashes verify");
    }
    static void parserTests(Path work, Path input) throws Exception {
        try (Csv csv = new Csv(new StringReader("a,b\r\n\"comma,quote\"\"\",\"line\nnext\"\r\n"))) {
            check(csv.next().equals(List.of("a", "b")), "CRLF header parsing");
            check(csv.next().equals(List.of("comma,quote\"", "line\nnext")), "CSV quoted commas, escapes, and multiline cells");
            check(csv.next() == null && csv.next() == null, "CSV repeated EOF stays EOF");
        }
        try (Csv csv = new Csv(new StringReader("a,b\n\"x\",\"y\""))) {
            csv.next(); check(csv.next().equals(List.of("x", "y")) && csv.next() == null, "CSV final row without terminal newline");
        }
        for (String invalid : List.of("\"unclosed", "bare\"quote\n", "\"closed\"trailing\n", "bare\rbroken", "\"" + "x".repeat(MAX_CELL + 1) + "\""))
            rejects(() -> { try (Csv csv = new Csv(new StringReader(invalid))) { csv.next(); } }, "invalid or oversized CSV rejected");
        rejects(() -> options(new String[]{"--bytecode-dir", "x"}), "incomplete CLI rejected");
        rejects(() -> options(new String[]{"--bytecode-dir", "x", "--bytecode-dir", "y", "--output", "z"}), "duplicate CLI rejected");
        rejects(() -> options(new String[]{"--bytecode-dir", "x", "--module-traces", "y", "--unknown", "z"}), "unknown CLI rejected");
        check(!descriptor("([V)V") && !descriptor("()Vjunk") && !descriptor("(Lbad.name;)V") && descriptor("([[Ljava/lang/String;J)Ljava/lang/Object;"), "strict JVM descriptor structure");
        Path bad = work.resolve("bad-input"); Files.createDirectories(bad);
        for (String name : HEADERS.keySet()) Files.copy(input.resolve(name), bad.resolve(name));
        String header = HEADERS.get("references.csv");
        int index = 0;
        for (String invalid : List.of("entry,entry\n", "source_class,entry" + header.substring(header.indexOf(",source_method")) + "\n",
                header + ",unexpected\n", header + "\n\"too\",\"few\"\n", header + "\n\"unclosed",
                "\ufeff" + header + "\n", header + "\n\"closed\"garbage\n")) {
            Files.writeString(bad.resolve("references.csv"), invalid, StandardCharsets.UTF_8);
            Path output = work.resolve("bad-result-" + index++);
            rejects(() -> run(bad, bad.resolve("module-traces.csv"), output), "malformed input/header rejected before publication");
            check(!Files.exists(output.resolve("report.json")), "malformed CSV cannot publish completed report");
        }
        byte[] prefix = (header + "\n").getBytes(StandardCharsets.UTF_8), malformed = Arrays.copyOf(prefix, prefix.length + 2);
        malformed[prefix.length] = (byte)0xc3; malformed[prefix.length + 1] = (byte)0x28;
        Files.write(bad.resolve("references.csv"), malformed);
        rejects(() -> run(bad, bad.resolve("module-traces.csv"), work.resolve("bad-utf8-result")), "malformed UTF-8 rejected");
    }
    static boolean symlinkTested;
    static void safetyTests(Path root, Path work, Path input) throws Exception {
        rejects(() -> owned(root, Path.of("docs/generated/lambda-links-escape"), OUTPUT), "sibling output prefix is not an owned directory");
        rejects(() -> owned(root, Path.of(OUTPUT, "..", "escape"), OUTPUT), "output traversal rejected");
        Artifact before = artifact(input.resolve("module-traces.csv"));
        for (String name : PUBLISHED) {
            Path output = work.resolve("alias-" + name.replace('.', '-')); Files.createDirectories(output);
            Files.createLink(output.resolve(name), input.resolve("module-traces.csv"));
            rejects(() -> run(input, input.resolve("module-traces.csv"), output), "hard-linked output/input alias rejected before writes: " + name);
            check(before.equals(artifact(input.resolve("module-traces.csv"))), "hard-link guard preserves input: " + name);
        }
        Path outputAliases = work.resolve("output-aliases"); Files.createDirectories(outputAliases);
        Files.writeString(outputAliases.resolve("README.md"), "owned-output", StandardCharsets.UTF_8);
        Files.createLink(outputAliases.resolve("report.json"), outputAliases.resolve("README.md"));
        rejects(() -> run(input, input.resolve("module-traces.csv"), outputAliases), "outputs cannot alias each other");
        rejects(() -> run(input, input.resolve("module-traces.csv"), input), "inputs cannot reside inside output directory");
        Path link = work.resolve("redirected-output");
        try {
            Files.createSymbolicLink(link, work.resolve("result-a")); symlinkTested = true;
        } catch (UnsupportedOperationException | IOException unavailable) {
            System.out.println("NOTE: symlink fixture unavailable on this filesystem/account; hard-link and traversal guards exercised.");
        }
        if (symlinkTested) rejects(() -> run(input, input.resolve("module-traces.csv"), link), "redirected output ancestor rejected");
    }
}
