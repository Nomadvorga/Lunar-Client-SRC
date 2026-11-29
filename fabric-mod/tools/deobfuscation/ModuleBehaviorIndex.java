/*
 * JDK 21 source launcher for bounded module-behavior evidence.
 *
 * It joins native module owners to the bytecode method/reference tables and
 * readable source. It extracts method-level facts and conservative category
 * candidates for lifecycle, render, input, config, network and resources.
 * Nothing in this tool proves runtime execution, dispatch or activation.
 */

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.FileVisitResult;
import java.nio.file.attribute.BasicFileAttributes;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.function.Predicate;
import java.util.regex.Pattern;

public final class ModuleBehaviorIndex {
    private static final String SCHEMA = "module-behavior-index-v1";
    private static final List<String> CATEGORIES = List.of("LIFECYCLE", "RENDER", "INPUT", "CONFIG", "NETWORK", "RESOURCE");
    private static final Map<String, List<String>> CATEGORY_TOKENS = Map.of(
            "LIFECYCLE", List.of("<init>", "<clinit>", "onEnable", "onDisable", "isEnabled", "load", "save", "close", "reset", "update", "tick"),
            "RENDER", List.of("render", "draw", "hud", "canvas", "matrix", "vertex", "worldRenderer", "screen"),
            "INPUT", List.of("key", "mouse", "keyboard", "click", "scroll", "currentScreen", "input"),
            "CONFIG", List.of("Json", "Gson", "config", "option", "setting", "serialize", "deserialize", "FileWriter", "FileReader"),
            "NETWORK", List.of("sendChat", "sendCommand", "network", "packet", "server", "Hypixel", "chatMessage"),
            "RESOURCE", List.of("Resource", "Texture", "Sound", "Font", "Shader", "DynamicResource", "loadResource"));
    private static final List<String> METHOD_COLUMNS = List.of("moduleId", "owner", "method", "descriptor", "hasCode", "instructions", "categories", "evidence");
    private static final List<String> REFERENCE_COLUMNS = List.of("moduleId", "owner", "sourceMethod", "sourceDescriptor", "offset", "opcode", "targetOwner", "targetName", "targetDescriptor", "categories", "evidence");
    private static final List<String> SOURCE_COLUMNS = List.of("moduleId", "source", "category", "token", "occurrences", "evidence");
    private static final List<String> SUMMARY_COLUMNS = List.of("moduleId", "owner", "source", "methodCount", "codedMethodCount", "referenceCount", "sourceFactCount", "categories", "status", "runtimeProof");

    private ModuleBehaviorIndex() {}

    public static void main(String[] args) {
        try {
            if (args.length == 1 && args[0].equals("--self-test")) {
                selfTest();
                return;
            }
            Options options = Options.parse(args);
            analyze(options);
        } catch (Exception e) {
            System.err.println("ModuleBehaviorIndex failed: " + e.getMessage());
            if (Boolean.getBoolean("renderhud.behavior.stacktrace")) e.printStackTrace(System.err);
            System.exit(2);
        }
    }

    private static final class Options {
        Path sourceRoot;
        Path nativeTraces;
        Path bytecodeDir;
        Path output;

        static Options parse(String[] args) {
            Options o = new Options();
            for (int i = 0; i < args.length; i += 2) {
                if (i + 1 >= args.length) throw new IllegalArgumentException("option requires a value");
                String key = args[i];
                Path value = Path.of(args[i + 1]);
                switch (key) {
                    case "--source-root" -> o.sourceRoot = unique(o.sourceRoot, value, key);
                    case "--module-traces" -> o.nativeTraces = unique(o.nativeTraces, value, key);
                    case "--bytecode-dir" -> o.bytecodeDir = unique(o.bytecodeDir, value, key);
                    case "--output" -> o.output = unique(o.output, value, key);
                    default -> throw new IllegalArgumentException("unknown option: " + key);
                }
            }
            if (o.sourceRoot == null || o.nativeTraces == null || o.bytecodeDir == null || o.output == null)
                throw new IllegalArgumentException("--source-root, --module-traces, --bytecode-dir and --output are required");
            return o;
        }

        private static Path unique(Path previous, Path value, String key) {
            if (previous != null) throw new IllegalArgumentException("duplicate option: " + key);
            return value;
        }
    }

    private static final class Owner {
        final String moduleId;
        final String owner;
        final String source;
        final Set<String> categories = new TreeSet<>();
        final List<MethodFact> methods = new ArrayList<>();
        final List<ReferenceFact> references = new ArrayList<>();
        final List<SourceFact> sourceFacts = new ArrayList<>();

        Owner(String moduleId, String owner, String source) {
            this.moduleId = moduleId;
            this.owner = owner;
            this.source = source;
        }
    }

    private record MethodFact(String moduleId, String owner, String method, String descriptor,
                              String hasCode, String instructions, Set<String> categories, String evidence) {}

    private record ReferenceFact(String moduleId, String owner, String sourceMethod, String sourceDescriptor,
                                 String offset, String opcode, String targetOwner, String targetName,
                                 String targetDescriptor, Set<String> categories, String evidence) {}

    private record SourceFact(String moduleId, String source, String category, String token,
                              int occurrences, String evidence) {}

    private static void analyze(Options o) throws IOException {
        Path sourceRoot = o.sourceRoot.toRealPath();
        Path traces = o.nativeTraces.toRealPath();
        Path bytecode = o.bytecodeDir.toRealPath();
        Path output = o.output.toAbsolutePath().normalize();
        require(Files.isDirectory(sourceRoot), "source root is not a directory");
        require(Files.isRegularFile(traces), "native traces are not a file");
        require(Files.isDirectory(bytecode), "bytecode directory is not a directory");
        require(!output.startsWith(sourceRoot) && !output.startsWith(bytecode) && !output.startsWith(traces), "output overlaps input");
        if (Files.exists(output, LinkOption.NOFOLLOW_LINKS)) {
            require(!Files.isSymbolicLink(output), "output is a symbolic link");
            delete(output);
        }
        Files.createDirectories(output);

        Map<String, Owner> owners = readOwners(traces);
        Map<String, List<Owner>> byOwner = new HashMap<>();
        for (Owner owner : owners.values()) byOwner.computeIfAbsent(owner.owner, ignored -> new ArrayList<>()).add(owner);
        readMethods(bytecode.resolve("methods.csv"), byOwner);
        readReferences(bytecode.resolve("references.csv"), byOwner);
        readSourceFacts(sourceRoot, owners);

        List<Map<String, String>> methodRows = new ArrayList<>();
        List<Map<String, String>> referenceRows = new ArrayList<>();
        List<Map<String, String>> sourceRows = new ArrayList<>();
        List<Map<String, String>> summaryRows = new ArrayList<>();
        for (Owner owner : owners.values().stream().sorted(Comparator.comparing((Owner x) -> x.moduleId).thenComparing(x -> x.owner)).toList()) {
            for (MethodFact fact : owner.methods) methodRows.add(methodRow(fact));
            for (ReferenceFact fact : owner.references) referenceRows.add(referenceRow(fact));
            for (SourceFact fact : owner.sourceFacts) sourceRows.add(sourceRow(fact));
            summaryRows.add(summaryRow(owner));
        }
        writeCsv(output.resolve("method-facts.csv"), methodRows, METHOD_COLUMNS);
        writeCsv(output.resolve("reference-facts.csv"), referenceRows, REFERENCE_COLUMNS);
        writeCsv(output.resolve("source-facts.csv"), sourceRows, SOURCE_COLUMNS);
        writeCsv(output.resolve("module-behavior.csv"), summaryRows, SUMMARY_COLUMNS);
        writeString(output.resolve("report.json"), reportJson(owners, methodRows.size(), referenceRows.size(), sourceRows.size()));
        writeString(output.resolve("README.md"), readme(owners.size()));
        System.out.printf(Locale.ROOT, "modules=%d methods=%d references=%d source_facts=%d runtime_proof=false%n",
                owners.size(), methodRows.size(), referenceRows.size(), sourceRows.size());
    }

    private static Map<String, Owner> readOwners(Path traces) throws IOException {
        Map<String, Owner> owners = new TreeMap<>();
        for (Map<String, String> row : readCsv(traces)) {
            String module = row.getOrDefault("moduleId", "");
            String candidate = row.getOrDefault("candidateClass", "").replace('.', '/');
            if (module.isBlank() || candidate.isBlank()) continue;
            String source = row.getOrDefault("source", "");
            String key = module + "\u0000" + candidate;
            owners.putIfAbsent(key, new Owner(module, candidate, source));
        }
        require(!owners.isEmpty(), "native traces contained no candidate owners");
        return owners;
    }

    private static void readMethods(Path path, Map<String, List<Owner>> byOwner) throws IOException {
        readCsvStream(path, row -> {
            List<Owner> owners = byOwner.get(row.getOrDefault("class", ""));
            if (owners == null) return;
            String method = row.getOrDefault("name", "");
            String descriptor = row.getOrDefault("descriptor", "");
            Set<String> categories = categories(method + " " + descriptor);
            String evidence = "BytecodeIndex methods.csv exact owner/method/descriptor";
            for (Owner owner : owners) {
                owner.methods.add(new MethodFact(owner.moduleId, owner.owner, method, descriptor,
                        row.getOrDefault("has_code", ""), row.getOrDefault("instructions", ""), categories, evidence));
                owner.categories.addAll(categories);
            }
        });
    }

    private static void readReferences(Path path, Map<String, List<Owner>> byOwner) throws IOException {
        readCsvStream(path, row -> {
            List<Owner> owners = byOwner.get(row.getOrDefault("source_class", ""));
            if (owners == null) return;
            String target = row.getOrDefault("target_owner", "") + " " + row.getOrDefault("target_name", "");
            Set<String> categories = categories(target);
            if (categories.isEmpty()) return;
            String evidence = "BytecodeIndex references.csv exact source PC and target operand";
            for (Owner owner : owners) {
                owner.references.add(new ReferenceFact(owner.moduleId, owner.owner,
                        row.getOrDefault("source_method", ""), row.getOrDefault("source_descriptor", ""),
                        row.getOrDefault("offset", ""), row.getOrDefault("opcode", ""),
                        row.getOrDefault("target_owner", ""), row.getOrDefault("target_name", ""),
                        row.getOrDefault("target_descriptor", ""), categories, evidence));
                owner.categories.addAll(categories);
            }
        });
    }

    private static void readSourceFacts(Path sourceRoot, Map<String, Owner> owners) throws IOException {
        for (Owner owner : owners.values()) {
            if (owner.source.isBlank()) continue;
            Path source = sourceRoot.resolve(owner.source).normalize();
            if (!source.startsWith(sourceRoot) || !Files.isRegularFile(source, LinkOption.NOFOLLOW_LINKS)) continue;
            String text = Files.readString(source, StandardCharsets.UTF_8);
            for (Map.Entry<String, List<String>> category : CATEGORY_TOKENS.entrySet()) {
                for (String token : category.getValue()) {
                    int count = countToken(text, token);
                    if (count > 0) {
                        owner.sourceFacts.add(new SourceFact(owner.moduleId, owner.source, category.getKey(), token, count,
                                "Readable source exact token occurrence; runtime execution not proven"));
                        owner.categories.add(category.getKey());
                    }
                }
            }
        }
    }

    private static int countToken(String text, String token) {
        if (token.startsWith("<") || token.contains("$")) {
            int count = 0;
            int at = 0;
            while ((at = text.indexOf(token, at)) >= 0) { count++; at += token.length(); }
            return count;
        }
        MatcherLike matcher = new MatcherLike(Pattern.compile("(?<![A-Za-z0-9_$])" + Pattern.quote(token) + "(?![A-Za-z0-9_$])"), text);
        return matcher.count();
    }

    private static Set<String> categories(String text) {
        Set<String> result = new TreeSet<>();
        String lower = text.toLowerCase(Locale.ROOT);
        for (Map.Entry<String, List<String>> category : CATEGORY_TOKENS.entrySet()) {
            for (String token : category.getValue()) {
                if (lower.contains(token.toLowerCase(Locale.ROOT))) {
                    result.add(category.getKey());
                    break;
                }
            }
        }
        return result;
    }

    private static final class MatcherLike {
        private final java.util.regex.Matcher matcher;
        MatcherLike(Pattern pattern, String text) { this.matcher = pattern.matcher(text); }
        int count() { int count = 0; while (matcher.find()) count++; return count; }
    }

    private static Map<String, String> methodRow(MethodFact fact) {
        Map<String, String> row = new LinkedHashMap<>();
        row.put("moduleId", fact.moduleId());
        row.put("owner", fact.owner());
        row.put("method", fact.method());
        row.put("descriptor", fact.descriptor());
        row.put("hasCode", fact.hasCode());
        row.put("instructions", fact.instructions());
        row.put("categories", String.join("|", fact.categories()));
        row.put("evidence", fact.evidence());
        return row;
    }

    private static Map<String, String> referenceRow(ReferenceFact fact) {
        Map<String, String> row = new LinkedHashMap<>();
        row.put("moduleId", fact.moduleId());
        row.put("owner", fact.owner());
        row.put("sourceMethod", fact.sourceMethod());
        row.put("sourceDescriptor", fact.sourceDescriptor());
        row.put("offset", fact.offset());
        row.put("opcode", fact.opcode());
        row.put("targetOwner", fact.targetOwner());
        row.put("targetName", fact.targetName());
        row.put("targetDescriptor", fact.targetDescriptor());
        row.put("categories", String.join("|", fact.categories()));
        row.put("evidence", fact.evidence());
        return row;
    }

    private static Map<String, String> sourceRow(SourceFact fact) {
        Map<String, String> row = new LinkedHashMap<>();
        row.put("moduleId", fact.moduleId());
        row.put("source", fact.source());
        row.put("category", fact.category());
        row.put("token", fact.token());
        row.put("occurrences", Integer.toString(fact.occurrences()));
        row.put("evidence", fact.evidence());
        return row;
    }

    private static Map<String, String> summaryRow(Owner owner) {
        Map<String, String> row = new LinkedHashMap<>();
        row.put("moduleId", owner.moduleId);
        row.put("owner", owner.owner);
        row.put("source", owner.source);
        row.put("methodCount", Integer.toString(owner.methods.size()));
        row.put("codedMethodCount", Long.toString(owner.methods.stream().filter(f -> "true".equalsIgnoreCase(f.hasCode())).count()));
        row.put("referenceCount", Integer.toString(owner.references.size()));
        row.put("sourceFactCount", Integer.toString(owner.sourceFacts.size()));
        row.put("categories", String.join("|", owner.categories));
        row.put("status", status(owner));
        row.put("runtimeProof", "false");
        return row;
    }

    private static String status(Owner owner) {
        if (owner.methods.isEmpty()) return "NO_BYTECODE_METHODS";
        if (owner.references.isEmpty() && owner.sourceFacts.isEmpty()) return "METHODS_ONLY_STATIC";
        return "STATIC_BEHAVIOR_CANDIDATES";
    }

    private static String reportJson(Map<String, Owner> owners, int methods, int references, int sourceFacts) {
        long withRender = owners.values().stream().filter(o -> o.categories.contains("RENDER")).count();
        long withInput = owners.values().stream().filter(o -> o.categories.contains("INPUT")).count();
        long withConfig = owners.values().stream().filter(o -> o.categories.contains("CONFIG")).count();
        StringBuilder out = new StringBuilder("{\n");
        field(out, "schema", SCHEMA, true);
        field(out, "moduleCount", owners.size(), true);
        field(out, "methodFactCount", methods, true);
        field(out, "referenceFactCount", references, true);
        field(out, "sourceFactCount", sourceFacts, true);
        field(out, "modulesWithRenderCandidates", withRender, true);
        field(out, "modulesWithInputCandidates", withInput, true);
        field(out, "modulesWithConfigCandidates", withConfig, true);
        field(out, "runtimeProof", false, true);
        out.append("  \"categories\": [\"LIFECYCLE\",\"RENDER\",\"INPUT\",\"CONFIG\",\"NETWORK\",\"RESOURCE\"]\n}\n");
        return out.toString();
    }

    private static String readme(int modules) {
        return "# Module behavior index\n\n"
                + "Generated static method/reference/source evidence for " + modules + " native module owners.\n\n"
                + "Categories are conservative candidates, not runtime execution proof.\n"
                + "`runtimeProof` remains false. Virtual dispatch, reflection, activation, gates and callback delivery\n"
                + "must be reviewed separately.\n";
    }

    private static void field(StringBuilder out, String key, Object value, boolean comma) {
        out.append("  \"").append(escape(key)).append("\": ");
        if (value instanceof String) out.append('"').append(escape((String) value)).append('"');
        else out.append(value);
        if (comma) out.append(',');
        out.append('\n');
    }

    private static String escape(String value) {
        return value.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n");
    }

    private static void writeCsv(Path path, List<Map<String, String>> rows, List<String> columns) throws IOException {
        Files.createDirectories(path.toAbsolutePath().normalize().getParent());
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
            writer.write(String.join(",", columns));
            writer.newLine();
            for (Map<String, String> row : rows) {
                for (int i = 0; i < columns.size(); i++) {
                    if (i > 0) writer.write(',');
                    writer.write(csv(row.getOrDefault(columns.get(i), "")));
                }
                writer.newLine();
            }
        }
    }

    private static String csv(String value) {
        if (value == null) return "";
        return '"' + value.replace("\"", "\"\"") + '"';
    }

    private static List<Map<String, String>> readCsv(Path path) throws IOException {
        require(Files.isRegularFile(path, LinkOption.NOFOLLOW_LINKS), "missing CSV: " + path);
        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String header = reader.readLine();
            require(header != null, "empty CSV: " + path);
            List<String> columns = parseRecord(header, reader);
            List<Map<String, String>> rows = new ArrayList<>();
            String line;
            while ((line = reader.readLine()) != null) {
                List<String> values = parseRecord(line, reader);
                if (values.size() == 1 && values.get(0).isBlank()) continue;
                require(values.size() == columns.size(), "CSV width mismatch: " + path);
                Map<String, String> row = new LinkedHashMap<>();
                for (int i = 0; i < columns.size(); i++) row.put(columns.get(i), values.get(i));
                rows.add(row);
            }
            return rows;
        }
    }

    @FunctionalInterface
    private interface CsvConsumer {
        void accept(Map<String, String> row) throws IOException;
    }

    private static void readCsvStream(Path path, CsvConsumer consumer) throws IOException {
        require(Files.isRegularFile(path, LinkOption.NOFOLLOW_LINKS), "missing CSV: " + path);
        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String header = reader.readLine();
            require(header != null, "empty CSV: " + path);
            List<String> columns = parseRecord(header, reader);
            String line;
            while ((line = reader.readLine()) != null) {
                List<String> values = parseRecord(line, reader);
                if (values.size() == 1 && values.get(0).isBlank()) continue;
                require(values.size() == columns.size(), "CSV width mismatch: " + path);
                Map<String, String> row = new LinkedHashMap<>();
                for (int i = 0; i < columns.size(); i++) row.put(columns.get(i), values.get(i));
                consumer.accept(row);
            }
        }
    }

    private static List<String> parseRecord(String first, BufferedReader reader) throws IOException {
        StringBuilder text = new StringBuilder(first);
        while (!complete(text)) {
            String next = reader.readLine();
            if (next == null) throw new IOException("unterminated CSV record");
            text.append('\n').append(next);
        }
        List<String> result = new ArrayList<>();
        StringBuilder cell = new StringBuilder();
        boolean quoted = false;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (quoted) {
                if (c == '"') {
                    if (i + 1 < text.length() && text.charAt(i + 1) == '"') { cell.append('"'); i++; }
                    else quoted = false;
                } else cell.append(c);
            } else if (c == '"' && cell.length() == 0) quoted = true;
            else if (c == ',') { result.add(cell.toString()); cell.setLength(0); }
            else cell.append(c);
        }
        if (quoted) throw new IOException("unterminated CSV quote");
        result.add(cell.toString());
        return result;
    }

    private static boolean complete(CharSequence text) {
        boolean quoted = false;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) != '"') continue;
            if (quoted && i + 1 < text.length() && text.charAt(i + 1) == '"') i++;
            else quoted = !quoted;
        }
        return !quoted;
    }

    private static void require(boolean condition, String message) {
        if (!condition) throw new IllegalArgumentException(message);
    }

    private static void selfTest() throws IOException {
        Path root = Files.createTempDirectory("module-behavior-index");
        try {
            Path sourceRoot = root.resolve("source");
            Path source = sourceRoot.resolve("Mod.java");
            Files.createDirectories(source.getParent());
            Files.writeString(source, "class Mod { void render() {} void save() {} void onEnable() {} }", StandardCharsets.UTF_8);
            Path traces = root.resolve("native.csv");
            writeString(traces, "moduleId,status,candidateClass,source\n\"demo\",\"UNIQUE\",\"x/Owner\",\"Mod.java\"\n");
            Path bytecode = root.resolve("bytecode");
            Files.createDirectories(bytecode);
            writeString(bytecode.resolve("methods.csv"), "entry,class,name,descriptor,has_code,instructions\n\"x.class\",\"x/Owner\",\"render\",\"()V\",\"true\",\"4\"\n");
            writeString(bytecode.resolve("references.csv"), "entry,source_class,source_method,source_descriptor,offset,opcode,target_owner,target_name,target_descriptor\n\"x.class\",\"x/Owner\",\"render\",\"()V\",\"4\",\"invokevirtual\",\"minecraft/Render\",\"draw\",\"()V\"\n");
            Path output = root.resolve("output");
            Options options = new Options();
            options.sourceRoot = sourceRoot;
            options.nativeTraces = traces;
            options.bytecodeDir = bytecode;
            options.output = output;
            analyze(options);
            require(Files.isRegularFile(output.resolve("module-behavior.csv")), "summary output");
            require(Files.readString(output.resolve("module-behavior.csv")).contains("STATIC_BEHAVIOR_CANDIDATES"), "behavior status");
            System.out.println("ModuleBehaviorIndex self-test: PASS (2 assertions)");
        } finally {
            delete(root);
        }
    }

    private static void writeString(Path path, String value) throws IOException {
        Files.createDirectories(path.toAbsolutePath().normalize().getParent());
        Files.writeString(path, value, StandardCharsets.UTF_8);
    }

    private static void delete(Path root) throws IOException {
        if (!Files.exists(root, LinkOption.NOFOLLOW_LINKS)) return;
        Files.walkFileTree(root, new SimpleFileVisitor<>() {
            @Override public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                Files.deleteIfExists(file);
                return FileVisitResult.CONTINUE;
            }
            @Override public FileVisitResult postVisitDirectory(Path dir, IOException failure) throws IOException {
                if (failure != null) throw failure;
                Files.deleteIfExists(dir);
                return FileVisitResult.CONTINUE;
            }
        });
    }
}
