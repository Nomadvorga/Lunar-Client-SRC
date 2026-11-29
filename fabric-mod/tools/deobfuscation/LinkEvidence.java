import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.*;
import java.util.*;
import java.util.function.Consumer;

/** Joins syntax candidates to exact JVM operands; never resolves runtime dispatch. JDK 21 only. */
public final class LinkEvidence {
    static final String AUDIT_OUTPUT_PROPERTY = "renderhud.audit.output-root";
    static final String REGISTRY = "com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CCIHRCIHIIRIRCCRORROORHRRRICCC";
    static final String BUILD_MODULES = "OOOCIICRRROIHORCROOOOOIRIHCHRO";
    record Symbol(String kind, String owner, String name, String descriptor, String alias,
                  String source, int first, int last) {
        String key() { return owner + "#" + name + descriptor; }
    }
    static final class Module {
        final String id, owner, source, status;
        int constructors, registrySites;
        Module(String id, String owner, String source, String status) {
            this.id = id; this.owner = owner; this.source = source; this.status = status;
        }
    }
    public static void main(String[] args) throws Exception {
        if (Runtime.version().feature() != 21) throw new IllegalArgumentException("Use the pinned full JDK 21");
        if (Arrays.equals(args, new String[]{"--self-test"})) { selfTest(); return; }
        if (args.length == 0 || Arrays.equals(args, new String[]{"--help"})) {
            System.out.println("java tools/deobfuscation/LinkEvidence.java --bytecode-dir build/deobfuscation/bytecode"
                    + " --module-traces docs/generated/native-module-traces.csv"
                    + " --symbols docs/deobfuscation/core-system-symbols.csv"
                    + " --output docs/generated/deobfuscation-links\n"
                    + "Offline fixtures: --self-test. Static construction sites are not runtime activation proof.");
            return;
        }
        Map<String, String> cli = new HashMap<>();
        Set<String> keys = Set.of("--bytecode-dir", "--module-traces", "--symbols", "--output");
        for (int i = 0; i < args.length; i += 2) {
            require(keys.contains(args[i]) && i + 1 < args.length, "Invalid/incomplete CLI; use --help");
            require(cli.putIfAbsent(args[i], args[i + 1]) == null, "Duplicate CLI argument");
        }
        require(cli.keySet().equals(keys), "All four arguments required");
        Path bytecode = Path.of(cli.get("--bytecode-dir")).toRealPath();
        Path modules = Path.of(cli.get("--module-traces")).toRealPath();
        Path symbols = Path.of(cli.get("--symbols")).toRealPath();
        Path root = Path.of("").toRealPath();
        Path output = root.resolve(cli.get("--output")).normalize();
        require(output.startsWith(root.resolve("docs/generated/deobfuscation-links")) || auditOutput(output), "Use task-owned output directory");
        noRedirection(output);
        Files.createDirectories(output);
        link(bytecode, modules, symbols, output);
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
    static void require(boolean condition, String reason) {
        if (!condition) throw new IllegalArgumentException(reason);
    }
    static void noRedirection(Path path) throws IOException {
        for (Path p = path; p != null; p = p.getParent()) if (Files.exists(p, LinkOption.NOFOLLOW_LINKS)) {
            require(!Files.isSymbolicLink(p) && p.toRealPath().equals(p), "Redirected output path");
        }
    }
    /** Streaming RFC-4180 reader. No splitting on commas or copying the 570 MB reference table into RAM. */
    static final class Csv implements AutoCloseable {
        final PushbackReader in;
        Csv(Reader in) { this.in = new PushbackReader(new BufferedReader(in, 65536), 1); }
        List<String> next() throws IOException {
            List<String> row = new ArrayList<>(); StringBuilder value = new StringBuilder();
            boolean quoted = false, closed = false, started = false, any = false;
            for (int n; (n = in.read()) != -1;) {
                any = true; char c = (char)n;
                if (quoted) {
                    if (c != '"') value.append(c);
                    else {
                        int next = in.read();
                        if (next == '"') value.append('"');
                        else { quoted = false; closed = true; if (next != -1) in.unread(next); }
                    }
                } else if (c == ',' || c == '\n' || c == '\r') {
                    row.add(value.toString()); value.setLength(0); started = closed = false;
                    if (c != ',') {
                        if (c == '\r') { int next = in.read(); if (next != '\n' && next != -1) in.unread(next); }
                        return row;
                    }
                } else if (c == '"' && !started && !closed) { quoted = true; started = true; }
                else {
                    require(!closed && c != '"', "Malformed CSV quoting");
                    started = true; value.append(c);
                }
                require(value.length() <= 1_000_000, "CSV cell exceeds safety bound");
            }
            require(!quoted, "Unclosed CSV quote");
            if (!any) return null;
            row.add(value.toString()); return row;
        }
        public void close() throws IOException { in.close(); }
    }
    static void rows(Path file, Consumer<Map<String, String>> consume) throws IOException {
        try (Csv csv = new Csv(Files.newBufferedReader(file, StandardCharsets.UTF_8))) {
            List<String> header = csv.next();
            require(header != null && new HashSet<>(header).size() == header.size(), "Missing/duplicate CSV header");
            for (List<String> row; (row = csv.next()) != null;) {
                require(row.size() == header.size(), "CSV row width mismatch");
                Map<String, String> values = new LinkedHashMap<>();
                for (int i = 0; i < header.size(); i++) values.put(header.get(i), row.get(i));
                consume.accept(values);
            }
        }
    }
    static String cell(Map<String, String> row, String key) {
        require(row.containsKey(key), "Missing required CSV column: " + key); return row.get(key);
    }
    static String quote(String value) { return "\"" + value.replace("\"", "\"\"") + "\""; }
    static void write(Writer out, String... cells) throws IOException {
        for (int i = 0; i < cells.length; i++) { if (i != 0) out.write(','); out.write(quote(cells[i])); }
        out.write('\n');
    }
    static List<Symbol> symbols(Path file) throws IOException {
        List<Symbol> result = new ArrayList<>(); Map<String, Symbol> classes = new HashMap<>();
        Set<String> aliases = new HashSet<>(), identities = new HashSet<>();
        rows(file, row -> {
            String kind = cell(row, "kind"), owner = cell(row, "owner");
            String alias = cell(row, "alias"), source = cell(row, "source");
            require(alias.matches("[A-Za-z][A-Za-z0-9_]*") && aliases.add(alias), "Invalid/duplicate semantic alias");
            require(Set.of("class", "method", "field").contains(kind), "Unsupported semantic kind");
            if (!kind.equals("class")) {
                Symbol parent = classes.get(owner);
                require(parent != null, "Member must refer to a preceding class alias");
                owner = parent.owner; if (source.isEmpty()) source = parent.source;
            }
            require(!owner.startsWith("/") && !owner.contains(".") && !owner.contains(".."), "Use JVM internal owner");
            require(source.endsWith(".java") && !source.startsWith("/") && !source.contains("..")
                    && !source.contains("\\") && !source.contains(":"), "Use portable relative source path");
            int first = Integer.parseInt(cell(row, "startLine")), last = Integer.parseInt(cell(row, "endLine"));
            require(first > 0 && last >= first, "Invalid source range");
            Symbol symbol = new Symbol(kind, owner, cell(row, "name"), cell(row, "descriptor"), alias, source, first, last);
            require(identities.add(kind + ":" + symbol.key()), "Duplicate semantic identity");
            if (kind.equals("class")) {
                require(symbol.name.isEmpty() && symbol.descriptor.isEmpty(), "Class has member data"); classes.put(alias, symbol);
            } else require(!symbol.name.isEmpty() && !symbol.descriptor.isEmpty(), "Member requires exact name/descriptor");
            result.add(symbol);
        });
        require(!result.isEmpty(), "No semantic symbols"); return result;
    }

    static void link(Path bytecode, Path moduleCsv, Path symbolCsv, Path output) throws Exception {
        List<Symbol> names = symbols(symbolCsv);
        List<Module> modules = new ArrayList<>(); Map<String, Module> byOwner = new HashMap<>();
        Set<String> moduleIds = new HashSet<>();
        rows(moduleCsv, row -> {
            String candidate = cell(row, "candidateClass"), source = cell(row, "source");
            String owner = candidate.replace('.', '/');
            // Do not guess binary names for local or nested source classes.
            require(candidate.isEmpty() || (source.endsWith(".java") && owner.equals(source.substring(0, source.length() - 5))),
                    "Only exact top-level source identities supported; nested candidate requires explicit binary evidence");
            String id = cell(row, "moduleId");
            require(!id.isBlank() && moduleIds.add(id), "Missing/duplicate module ID");
            Module module = new Module(id, owner, source, cell(row, "status"));
            modules.add(module);
            if (!owner.isEmpty()) require(byOwner.putIfAbsent(owner, module) == null, "Native owner belongs to multiple inventory rows");
        });
        modules.sort(Comparator.comparing((Module m) -> m.id).thenComparing(m -> m.owner));
        Map<String, Symbol> members = new HashMap<>(), classes = new HashMap<>();
        Map<String, Integer> declarations = new HashMap<>();
        Set<String> declaredModuleOwners = new HashSet<>();
        for (Symbol symbol : names) {
            if (symbol.kind.equals("class")) classes.put(symbol.owner, symbol); else members.put(symbol.key(), symbol);
        }
        rows(bytecode.resolve("classes.csv"), row -> {
            String owner = cell(row, "class");
            if (byOwner.containsKey(owner)) declaredModuleOwners.add(owner);
            Symbol symbol = classes.get(owner);
            if (symbol != null) declarations.merge(symbol.alias, 1, Integer::sum);
        });
        for (String table : List.of("methods.csv", "fields.csv")) {
            String kind = table.equals("methods.csv") ? "method" : "field";
            rows(bytecode.resolve(table), row -> {
                Symbol symbol = members.get(cell(row, "class") + "#" + cell(row, "name") + cell(row, "descriptor"));
                if (symbol != null && symbol.kind.equals(kind)) declarations.merge(symbol.alias, 1, Integer::sum);
            });
        }
        for (Symbol symbol : names) require(declarations.getOrDefault(symbol.alias, 0) == 1,
                "Semantic alias must match exactly one physical bytecode declaration: " + symbol.alias);
        for (String filename : List.of("module-constructions.csv", "module-coverage.csv", "core-system-links.csv", "verified-symbols.csv", "README.md")) {
            Path target = output.resolve(filename); noRedirection(target);
            for (Path input : List.of(moduleCsv, symbolCsv, bytecode.resolve("references.csv"), bytecode.resolve("classes.csv"),
                    bytecode.resolve("methods.csv"), bytecode.resolve("fields.csv"))) {
                require(!Files.exists(target) || !Files.isSameFile(target, input), "Output aliases read-only evidence");
            }
        }
        long[] counts = new long[3];
        try (Writer constructions = Files.newBufferedWriter(output.resolve("module-constructions.csv"), StandardCharsets.UTF_8);
             Writer links = Files.newBufferedWriter(output.resolve("core-system-links.csv"), StandardCharsets.UTF_8)) {
            write(constructions, "moduleId", "evidence", "entry", "source_class", "source_method", "source_descriptor",
                    "offset", "opcode", "target_owner", "target_name", "target_descriptor", "debug_line", "runtimeActivationProven");
            write(links, "sourceAlias", "targetAlias", "entry", "source_class", "source_method", "source_descriptor",
                    "offset", "opcode", "kind", "target_owner", "target_name", "target_descriptor", "debug_line", "runtimeDispatchResolved");
            rows(bytecode.resolve("references.csv"), row -> {
                counts[0]++;
                String owner = cell(row, "source_class"), method = cell(row, "source_method"), descriptor = cell(row, "source_descriptor");
                String target = cell(row, "target_owner"), name = cell(row, "target_name"), targetDescriptor = cell(row, "target_descriptor");
                Module module = byOwner.get(target);
                if (module != null && cell(row, "kind").equals("invoke") && cell(row, "opcode").equals("invokespecial") && name.equals("<init>")) {
                    module.constructors++; counts[1]++;
                    boolean registry = owner.equals(REGISTRY) && method.equals(BUILD_MODULES) && descriptor.equals("()Ljava/util/Set;");
                    if (registry) module.registrySites++;
                    emit(constructions, module.id, registry ? "BYTECODE_REGISTRY_CONSTRUCTOR" : "BYTECODE_OTHER_CONSTRUCTOR",
                            cell(row, "entry"), owner, method, descriptor, cell(row, "offset"), cell(row, "opcode"),
                            target, name, targetDescriptor, cell(row, "line"), "false");
                }
                Symbol from = members.get(owner + "#" + method + descriptor);
                Symbol to = members.get(target + "#" + name + targetDescriptor);
                if (from != null || to != null) {
                    counts[2]++;
                    emit(links, from == null ? "" : from.alias, to == null ? "" : to.alias, cell(row, "entry"), owner,
                            method, descriptor, cell(row, "offset"), cell(row, "opcode"), cell(row, "kind"), target,
                            name, targetDescriptor, cell(row, "line"), "false");
                }
            });
        } catch (UncheckedIOException failure) { throw failure.getCause(); }
        try (Writer coverage = Files.newBufferedWriter(output.resolve("module-coverage.csv"), StandardCharsets.UTF_8);
             Writer verified = Files.newBufferedWriter(output.resolve("verified-symbols.csv"), StandardCharsets.UTF_8)) {
            write(coverage, "moduleId", "syntaxStatus", "candidateOwner", "source", "bytecodeClassPresent", "constructorSites",
                    "registryConstructorSites", "evidence", "behavioralReviewCompleted");
            for (Module m : modules) write(coverage, m.id, m.status, m.owner, m.source,
                    Boolean.toString(declaredModuleOwners.contains(m.owner)), Integer.toString(m.constructors), Integer.toString(m.registrySites),
                    m.registrySites > 0 ? "ID_LITERAL_AND_REGISTRY_BYTECODE" : m.constructors > 0 ? "ID_LITERAL_AND_CONSTRUCTOR_BYTECODE" : "NO_CONSTRUCTION_LINK", "false");
            write(verified, "kind", "owner", "name", "descriptor", "alias", "source", "startLine", "endLine", "declarationMatches",
                    "aliasMeaningEvidence", "originalNameRecovered");
            for (Symbol s : names) write(verified, s.kind, s.owner, s.name, s.descriptor, s.alias, s.source,
                    Integer.toString(s.first), Integer.toString(s.last), Integer.toString(declarations.get(s.alias)), "MANUAL_SOURCE_REVIEW", "false");
        }
        StringBuilder report = new StringBuilder("# Linked deobfuscation evidence\n\n")
                .append("Static instruction operands, not a resolved runtime call graph. Human aliases are descriptive labels, not recovered original names.\n\n")
                .append("- Module/candidate rows: **").append(modules.size()).append("**.\n")
                .append("- Native candidates present in class metadata: **").append(declaredModuleOwners.size()).append("**.\n")
                .append("- Modules with exact registry-constructor operands: **").append(modules.stream().filter(m -> m.registrySites > 0).count()).append("**.\n")
                .append("- Module constructor operands (all callers): **").append(counts[1]).append("**.\n")
                .append("- Reviewed semantic aliases with one bytecode declaration each: **").append(names.size()).append("**.\n")
                .append("- Core-system reference rows: **").append(counts[2]).append("**.\n")
                .append("- Input instruction-reference rows scanned: **").append(counts[0]).append("**.\n\n")
                .append("## Input SHA-256\n\n| Input | SHA-256 |\n| --- | --- |\n");
        for (Path input : List.of(moduleCsv, symbolCsv, bytecode.resolve("classes.csv"), bytecode.resolve("methods.csv"),
                bytecode.resolve("fields.csv"), bytecode.resolve("references.csv")))
            report.append("| `").append(input.getFileName()).append("` | `").append(hash(input)).append("` |\n");
        report.append("\n## Boundaries\n\nConstructor operands can occur in gated or unreachable paths; they do not prove activation. ")
                .append("Registry matching uses its exact owner, method and descriptor. Other constructor sites remain separate. ")
                .append("Source ranges were manually reviewed; the machine check validates exact class/member/descriptor declarations, not those meanings. ")
                .append("A unique ID candidate and construction evidence are not complete behavioral deobfuscation. ")
                .append("Runtime dispatch, reflection, native code and unmatched source IDs remain unresolved.\n");
        Files.writeString(output.resolve("README.md"), report, StandardCharsets.UTF_8);
        System.out.println("PASS linked " + modules.size() + " module rows; registry-linked="
                + modules.stream().filter(m -> m.registrySites > 0).count() + "; verified aliases=" + names.size()
                + "; scanned references=" + counts[0] + "; core reference rows=" + counts[2]);
    }
    static void emit(Writer writer, String... values) {
        try { write(writer, values); } catch (IOException failure) { throw new UncheckedIOException(failure); }
    }
    static String hash(Path file) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        try (InputStream in = new DigestInputStream(Files.newInputStream(file), digest)) { in.transferTo(OutputStream.nullOutputStream()); }
        return HexFormat.of().formatHex(digest.digest());
    }
    static void selfTest() throws Exception {
        try (Csv csv = new Csv(new StringReader("a,b\r\n\"a,b\",\"quote\"\"line\nnext\"\r\nempty,\n"))) {
            require(csv.next().equals(List.of("a", "b")), "CSV header");
            require(csv.next().equals(List.of("a,b", "quote\"line\nnext")), "Quoted multiline CSV");
            require(csv.next().equals(List.of("empty", "")) && csv.next() == null, "Empty field and EOF");
        }
        for (String bad : List.of("\"unclosed", "\"closed\"suffix", "unquoted\"quote")) {
            boolean rejected = false;
            try (Csv csv = new Csv(new StringReader(bad))) { csv.next(); }
            catch (IllegalArgumentException expected) { rejected = true; }
            require(rejected, "Invalid CSV accepted");
        }
        Path root = Path.of("build/deobfuscation/link-self-test").toAbsolutePath().normalize();
        noRedirection(root); Files.createDirectories(root);
        Path symbols = root.resolve("symbols.csv"), modules = root.resolve("modules.csv");
        Map<String, String> inputs = Map.of(
                "classes.csv", "entry,class\nfixtures/Base.class,fixtures/Base\nfixtures/Mod.class,fixtures/Mod\n",
                "methods.csv", "class,name,descriptor\nfixtures/Base,run,()V\n",
                "fields.csv", "class,name,descriptor\nfixtures/Base,active,Z\n",
                "references.csv", "entry,source_class,source_method,source_descriptor,offset,opcode,kind,target_owner,target_name,target_descriptor,line\n"
                        + REGISTRY + ".class," + REGISTRY + "," + BUILD_MODULES + ",()Ljava/util/Set;,0,invokespecial,invoke,fixtures/Mod,<init>,()V,1\n"
                        + REGISTRY + ".class," + REGISTRY + "," + BUILD_MODULES + ",()Ljava/util/List;,2,invokespecial,invoke,fixtures/Mod,<init>,()V,3\n"
                        + REGISTRY + ".class," + REGISTRY + ",different,()Ljava/util/Set;,4,invokespecial,invoke,fixtures/Mod,<init>,()V,4\n"
                        + "fixtures/Caller.class,fixtures/Caller," + BUILD_MODULES + ",()Ljava/util/Set;,6,invokespecial,invoke,fixtures/Mod,<init>,()V,5\n"
                        + "fixtures/Base.class,fixtures/Base,run,()V,1,getfield,field_read,fixtures/Base,active,Z,2\n"
                        + "fixtures/Base.class,fixtures/Base,run,()I,2,getfield,field_read,fixtures/Base,active,I,3\n");
        for (var input : inputs.entrySet()) { noRedirection(root.resolve(input.getKey())); Files.writeString(root.resolve(input.getKey()), input.getValue()); }
        String symbolText = "kind,owner,name,descriptor,alias,source,startLine,endLine\n"
                + "class,fixtures/Base,,,Base,fixtures/Base.java,1,4\n"
                + "method,Base,run,()V,runBase,,2,3\nfield,Base,active,Z,baseActive,,1,1\n";
        noRedirection(symbols); noRedirection(modules);
        Files.writeString(symbols, symbolText);
        Files.writeString(modules, "moduleId,candidateClass,source,status\nfixture,fixtures.Mod,fixtures/Mod.java,UNIQUE_CANDIDATE\nmissing,,,UNMATCHED\n");
        Map<Path, String> inputHashes = new LinkedHashMap<>();
        for (String name : inputs.keySet()) inputHashes.put(root.resolve(name), hash(root.resolve(name)));
        inputHashes.put(symbols, hash(symbols)); inputHashes.put(modules, hash(modules));
        Path output = root.resolve("output"); noRedirection(output); Files.createDirectories(output);
        link(root, modules, symbols, output);
        Map<String, String> hashes = new TreeMap<>();
        for (String file : List.of("module-constructions.csv", "module-coverage.csv", "core-system-links.csv", "verified-symbols.csv", "README.md"))
            hashes.put(file, hash(output.resolve(file)));
        link(root, modules, symbols, output);
        for (var sample : hashes.entrySet()) require(sample.getValue().equals(hash(output.resolve(sample.getKey()))), "Nondeterministic linkage output");
        for (var input : inputHashes.entrySet()) require(input.getValue().equals(hash(input.getKey())), "Input mutated");
        List<Map<String, String>> coverage = new ArrayList<>(), coreLinks = new ArrayList<>();
        rows(output.resolve("module-coverage.csv"), coverage::add);
        require(coverage.size() == 2 && cell(coverage.get(0), "moduleId").equals("fixture"), "Lost/scrambled inventory rows");
        require(cell(coverage.get(0), "constructorSites").equals("4")
                && cell(coverage.get(0), "registryConstructorSites").equals("1"), "Registry owner/name/descriptor not exact");
        require(cell(coverage.get(1), "evidence").equals("NO_CONSTRUCTION_LINK")
                && cell(coverage.get(1), "bytecodeClassPresent").equals("false"), "Unmatched row acquired false evidence");
        for (var row : coverage) require(cell(row, "behavioralReviewCompleted").equals("false"), "Static index claimed behavioral completion");
        rows(output.resolve("core-system-links.csv"), coreLinks::add);
        require(coreLinks.size() == 1 && cell(coreLinks.get(0), "sourceAlias").equals("runBase")
                && cell(coreLinks.get(0), "targetAlias").equals("baseActive"), "Member descriptor not exact");
        require(cell(coreLinks.get(0), "runtimeDispatchResolved").equals("false"), "Static link claimed dispatch proof");
        Path invalid = root.resolve("invalid-symbols.csv"); noRedirection(invalid);
        Files.writeString(invalid, symbolText.replace("run,()V", "run,()I"));
        boolean rejected = false;
        try { link(root, modules, invalid, output); } catch (IllegalArgumentException expected) { rejected = true; }
        require(rejected, "Nonexistent descriptor accepted");
        Path invalidModules = root.resolve("invalid-modules.csv"); noRedirection(invalidModules);
        Files.writeString(invalidModules, "moduleId,candidateClass,source,status\nmissing,,,UNMATCHED\nmissing,,,UNMATCHED\n");
        rejected = false;
        try { link(root, invalidModules, symbols, output); } catch (IllegalArgumentException expected) { rejected = true; }
        require(rejected, "Duplicate inventory module ID accepted");
        // The repository's reviewed catalog is also schema-checked offline without original sources/JAR.
        for (String catalogPath : List.of("docs/deobfuscation/core-system-symbols.csv", "docs/deobfuscation/event-system-symbols.csv")) {
            List<Symbol> catalog = symbols(Path.of(catalogPath));
            require(!catalog.isEmpty(), "Reviewed catalog empty");
        }
        System.out.println("PASS LinkEvidence offline fixtures: CSV boundaries, exact descriptors, registry operands, unmatched rows, determinism, input preservation, reviewed catalog schema");
    }
}
