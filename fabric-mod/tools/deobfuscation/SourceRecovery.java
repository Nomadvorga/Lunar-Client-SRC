/*
 * Materializes a separately maintained, evidence-checked source-recovery tree.
 * A successful run establishes syntax and provenance, NOT Java attribution,
 * recompilability, original names, or behavioral/bytecode equivalence.
 * Requires a full JDK 21+; neither loads nor executes client classes.
 */
import com.sun.source.tree.CompilationUnitTree;
import com.sun.source.tree.LiteralTree;
import com.sun.source.tree.NewClassTree;
import com.sun.source.tree.ThrowTree;
import com.sun.source.util.JavacTask;
import com.sun.source.util.TreeScanner;
import java.io.IOException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import javax.tools.Diagnostic;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaFileObject;
import javax.tools.SimpleJavaFileObject;
import javax.tools.ToolProvider;

public final class SourceRecovery {
    private static final String SCHEMA = "source-recovery-v1";
    private static final String EVIDENCE_SCHEMA = "source-repair-evidence-v1";
    private static final List<String> LIMITS = List.of(
            "Parser-only: no name/type attribution or compilation of recovered sources.",
            "Evidence references and hashes establish provenance, not behavioral correctness.",
            "Obfuscated names, duplicate symbols, failed decompiler bodies and unresolved dependencies may remain.",
            "The recovered tree covers the supplied source root, not every class in the original JAR.",
            "Original comments and pre-obfuscation names are not recovered by syntax repairs.");

    private SourceRecovery() {}

    public static void main(String[] args) {
        try {
            if (args.length == 1 && args[0].equals("--self-test")) {
                selfTest();
                return;
            }
            if (args.length == 0 || (args.length == 1 && args[0].equals("--help"))) {
                System.out.println("""
                        java -Xmx1500m tools/deobfuscation/SourceRecovery.java \
                          --source-root ../decompiled/render-complete/readable \
                          --overlay-root ../decompiled/recovered-overlay \
                          --evidence-dir ../decompiled/recovered-overlay-evidence \
                          --output ../decompiled/recovered
                        java tools/deobfuscation/SourceRecovery.java --self-test

                        Original inputs are never modified. Output contains sources/, a per-source
                        hash/diagnostic manifest, summary.json and README.md. Syntax errors remain
                        explicit; any remaining syntax errors cause exit code 1 after reporting.
                        Existing output is updated only if its owned files still match its manifest.
                        """);
                if (args.length == 0) System.exit(2);
                return;
            }
            Map<String, String> options = options(args);
            Result result = recover(Path.of(options.get("--source-root")),
                    Path.of(options.get("--overlay-root")), Path.of(options.get("--evidence-dir")),
                    Path.of(options.get("--output")));
            System.out.printf("SourceRecovery: %d sources, %d evidence-checked repairs; syntax errors %d -> %d; %d unresolved evidence rows%n",
                    result.sources, result.repairs, result.beforeErrors, result.afterErrors, result.unresolved);
            System.out.println("Syntax/provenance only; compilation and one-to-one equivalence are NOT certified.");
            if (result.afterErrors != 0) System.exit(1);
        } catch (Exception e) {
            System.err.println("SourceRecovery failed: " + e.getMessage());
            if (Boolean.getBoolean("renderhud.recovery.stacktrace")) e.printStackTrace(System.err);
            System.exit(2);
        }
    }

    private static Map<String, String> options(String[] args) {
        Set<String> allowed = Set.of("--source-root", "--overlay-root", "--evidence-dir", "--output");
        Map<String, String> values = new LinkedHashMap<>();
        for (int i = 0; i < args.length; i += 2) {
            require(i + 1 < args.length, "missing option value");
            require(allowed.contains(args[i]), "unknown option: " + args[i]);
            require(values.putIfAbsent(args[i], args[i + 1]) == null, "duplicate option: " + args[i]);
        }
        require(values.keySet().equals(allowed), "all four path options are required");
        return values;
    }

    private record Result(int sources, int repairs, int unresolved, int beforeErrors, int afterErrors) {}
    private record Evidence(Map<String, Object> row, String file) {}

    private static Result recover(Path sourceInput, Path overlayInput, Path evidenceInput, Path outputInput) throws Exception {
        Path source = sourceInput.toRealPath();
        Path overlay = overlayInput.toRealPath();
        Path evidenceDir = evidenceInput.toRealPath();
        Path output = prospectiveRealPath(outputInput);
        for (Path input : List.of(source, overlay, evidenceDir)) {
            require(!output.startsWith(input) && !input.startsWith(output), "output overlaps an input");
        }
        require(!source.startsWith(overlay) && !overlay.startsWith(source), "source and overlay overlap");
        TreeMap<String, Path> originals = sources(source);
        TreeMap<String, Path> overlays = sources(overlay);
        require(!originals.isEmpty(), "source root has no Java files");
        for (String relative : overlays.keySet()) {
            require(originals.containsKey(relative), "overlay has no original: " + relative);
        }
        TreeMap<String, Evidence> evidence = evidence(evidenceDir, originals, overlays);
        for (String relative : overlays.keySet()) {
            require(evidence.containsKey(relative), "overlay lacks repair evidence: " + relative);
        }
        TreeMap<String, ParseResult> before = parse(originals);
        TreeMap<String, Path> selected = new TreeMap<>(originals);
        selected.putAll(overlays);
        TreeMap<String, ParseResult> after = parse(selected);
        for (String relative : overlays.keySet()) {
            String kind = (String) evidence.get(relative).row.getOrDefault("repairKind", "SYNTAX");
            if (kind.equals("DECOMPILER_BODY")) {
                require(before.get(relative).failureThrows > after.get(relative).failureThrows,
                        "body repair did not remove an original decompiler failure throw: " + relative);
            } else {
                require(before.get(relative).errors() > 0, "syntax repair targets an already syntax-clean source: " + relative);
            }
            require(after.get(relative).errors() == 0, "repaired source still has syntax errors: " + relative);
        }

        List<Object> rows = new ArrayList<>();
        int unresolved = 0;
        int beforeErrors = 0;
        int afterErrors = 0;
        int beforeBad = 0;
        int afterBad = 0;
        int beforeFailureThrows = 0;
        int afterFailureThrows = 0;
        for (String relative : originals.keySet()) {
            ParseResult oldParse = before.get(relative);
            ParseResult newParse = after.get(relative);
            beforeErrors += oldParse.errors();
            afterErrors += newParse.errors();
            if (oldParse.errors() > 0) beforeBad++;
            if (newParse.errors() > 0) afterBad++;
            beforeFailureThrows += oldParse.failureThrows;
            afterFailureThrows += newParse.failureThrows;
            Evidence fact = evidence.get(relative);
            if (fact != null && "UNRESOLVED".equals(fact.row.get("status"))) unresolved++;
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("source", relative);
            row.put("originalSha256", sha(originals.get(relative)));
            row.put("recoveredSha256", sha(selected.get(relative)));
            row.put("origin", overlays.containsKey(relative) ? "EVIDENCED_OVERLAY" : "UNCHANGED_ORIGINAL");
            row.put("before", oldParse.json());
            row.put("after", newParse.json());
            row.put("evidenceFile", fact == null ? null : fact.file);
            row.put("repair", fact == null ? null : fact.row);
            rows.add(row);
        }
        Map<String, Object> manifest = new LinkedHashMap<>();
        manifest.put("schema", SCHEMA);
        manifest.put("sources", rows);
        String manifestText = Json.write(manifest) + "\n";
        Map<String, Object> summary = new LinkedHashMap<>();
        summary.put("schema", SCHEMA);
        summary.put("sourceCount", originals.size());
        summary.put("unchangedSourceCount", originals.size() - overlays.size());
        summary.put("evidenceCheckedRepairs", overlays.size());
        summary.put("unresolvedEvidenceRows", unresolved);
        summary.put("beforeSourcesWithErrors", beforeBad);
        summary.put("afterSourcesWithErrors", afterBad);
        summary.put("beforeErrorDiagnostics", beforeErrors);
        summary.put("afterErrorDiagnostics", afterErrors);
        summary.put("beforeDecompilerFailureThrows", beforeFailureThrows);
        summary.put("afterDecompilerFailureThrows", afterFailureThrows);
        summary.put("decompilerBodyRepairs", overlays.keySet().stream()
                .filter(path -> "DECOMPILER_BODY".equals(evidence.get(path).row.get("repairKind"))).count());
        summary.put("parserRelease", 21);
        summary.put("parserImplementation", System.getProperty("java.version"));
        summary.put("allSelectedSourcesParsed", true);
        summary.put("semanticAttribution", false);
        summary.put("compilationVerified", false);
        summary.put("behavioralEquivalenceVerified", false);
        summary.put("sourceManifestSha256", sha(manifestText.getBytes(StandardCharsets.UTF_8)));
        summary.put("limits", LIMITS);
        Map<String, String> outputs = new LinkedHashMap<>();
        outputs.put("source-manifest.json", manifestText);
        outputs.put("summary.json", Json.write(summary) + "\n");
        outputs.put("README.md", markdown(summary));
        preflight(output, selected, outputs);
        // Preflight covers every path before the first write; no broad cleanup/deletion.
        for (Map.Entry<String, Path> entry : selected.entrySet()) {
            Path target = output.resolve("sources").resolve(entry.getKey());
            Files.createDirectories(target.getParent());
            byte[] bytes = Files.readAllBytes(entry.getValue());
            writeIfChanged(target, bytes);
        }
        for (Map.Entry<String, String> entry : outputs.entrySet()) {
            Files.createDirectories(output);
            writeIfChanged(output.resolve(entry.getKey()), entry.getValue().getBytes(StandardCharsets.UTF_8));
        }
        // Read every materialized source back; a copied-file count is insufficient.
        for (Map.Entry<String, Path> entry : selected.entrySet()) {
            require(sha(output.resolve("sources").resolve(entry.getKey())).equals(sha(entry.getValue())),
                    "materialized source read-back mismatch: " + entry.getKey());
        }
        require(Files.readString(output.resolve("source-manifest.json")).equals(manifestText), "manifest read-back mismatch");
        return new Result(originals.size(), overlays.size(), unresolved, beforeErrors, afterErrors);
    }

    private static Path prospectiveRealPath(Path path) throws IOException {
        Path absolute = path.toAbsolutePath().normalize();
        if (Files.exists(absolute, LinkOption.NOFOLLOW_LINKS)) return absolute.toRealPath();
        Path parent = absolute.getParent();
        require(parent != null, "invalid output path");
        return prospectiveRealPath(parent).resolve(absolute.getFileName());
    }

    private static TreeMap<String, Path> sources(Path root) throws IOException {
        require(Files.isDirectory(root), "source root is not a directory: " + root);
        TreeMap<String, Path> result = new TreeMap<>();
        Files.walkFileTree(root, new SimpleFileVisitor<>() {
            @Override public FileVisitResult preVisitDirectory(Path directory, BasicFileAttributes attributes) {
                require(!Files.isSymbolicLink(directory), "symbolic link in input: " + directory);
                return FileVisitResult.CONTINUE;
            }
            @Override public FileVisitResult visitFile(Path file, BasicFileAttributes attributes) {
                require(!Files.isSymbolicLink(file), "symbolic link in input: " + file);
                if (attributes.isRegularFile() && file.toString().endsWith(".java")) {
                    String relative = root.relativize(file).toString().replace('\\', '/');
                    safeRelative(relative);
                    result.put(relative, file);
                }
                return FileVisitResult.CONTINUE;
            }
            @Override public FileVisitResult visitFileFailed(Path file, IOException failure) throws IOException {
                throw failure;
            }
        });
        return result;
    }

    private static TreeMap<String, Evidence> evidence(Path root, Map<String, Path> originals,
                                                       Map<String, Path> overlays) throws Exception {
        TreeMap<String, Evidence> result = new TreeMap<>();
        List<Path> files;
        try (var paths = Files.list(root)) {
            files = paths.filter(p -> p.getFileName().toString().matches("group-[0-9]+\\.json"))
                    .sorted().toList();
        }
        for (Path file : files) {
            require(Files.isRegularFile(file, LinkOption.NOFOLLOW_LINKS), "invalid evidence file");
            Map<String, Object> document = object(Json.read(Files.readString(file)));
            require(EVIDENCE_SCHEMA.equals(document.get("schema")), "wrong evidence schema: " + file.getFileName());
            for (Object item : array(document.get("files"))) {
                Map<String, Object> row = object(item);
                String relative = string(row.get("source"));
                safeRelative(relative);
                require(originals.containsKey(relative), "unknown evidence source: " + relative);
                require(sha(originals.get(relative)).equals(row.get("originalSha256")), "original hash mismatch: " + relative);
                String status = string(row.get("status"));
                require(status.equals("REPAIRED") || status.equals("UNRESOLVED"), "invalid repair status: " + relative);
                String kind = string(row.getOrDefault("repairKind", "SYNTAX"));
                require(kind.equals("SYNTAX") || kind.equals("DECOMPILER_BODY"), "unknown repair kind: " + relative);
                require(!array(row.get("limitations")).isEmpty(), "missing repair limitations: " + relative);
                for (Object limit : array(row.get("limitations"))) require(!string(limit).isBlank(), "empty limitation");
                if (status.equals("REPAIRED")) {
                    require(overlays.containsKey(relative), "repaired evidence lacks source: " + relative);
                    String recovered = sha(overlays.get(relative));
                    require(recovered.equals(row.get("recoveredSha256")), "recovered hash mismatch: " + relative);
                    require(!recovered.equals(row.get("originalSha256")), "repair contains no changes: " + relative);
                    require(!array(row.get("repairs")).isEmpty(), "no repair description: " + relative);
                    for (Object repair : array(row.get("repairs"))) {
                        Map<String, Object> detail = object(repair);
                        require(!string(detail.get("description")).isBlank(), "empty repair description");
                        require(!array(detail.get("evidence")).isEmpty(), "repair lacks evidence: " + relative);
                        for (Object reference : array(detail.get("evidence")))
                            require(!string(reference).isBlank(), "empty evidence reference");
                    }
                } else {
                    require(!overlays.containsKey(relative), "unresolved source has an overlay: " + relative);
                    require(row.get("recoveredSha256") == null, "unresolved source has recovered hash");
                }
                require(result.putIfAbsent(relative, new Evidence(row, file.getFileName().toString())) == null,
                        "duplicate evidence source: " + relative);
            }
        }
        return result;
    }

    private static void safeRelative(String value) {
        require(!value.isEmpty() && !value.contains("\\") && !value.contains(":"), "invalid source path: " + value);
        Path path = Path.of(value);
        require(!path.isAbsolute() && path.normalize().toString().replace('\\', '/').equals(value)
                && !value.startsWith("../") && !value.equals(".."), "source path escapes root: " + value);
    }

    private record ParseResult(boolean treeReturned, List<Object> diagnostics, int failureThrows) {
        int errors() { return diagnostics.size(); }
        Map<String, Object> json() {
            return Map.of("treeReturned", treeReturned, "errorCount", errors(), "diagnostics", diagnostics,
                    "decompilerFailureThrows", failureThrows);
        }
    }

    private static final class Source extends SimpleJavaFileObject {
        final String text;
        final String relative;
        Source(String relative, String text) {
            super(URI.create("memo:///" + relative.replace(" ", "%20")), Kind.SOURCE);
            this.relative = relative;
            this.text = text;
        }
        @Override public CharSequence getCharContent(boolean ignoreEncodingErrors) { return text; }
    }

    private static TreeMap<String, ParseResult> parse(Map<String, Path> paths) throws IOException {
        var compiler = ToolProvider.getSystemJavaCompiler();
        require(compiler != null, "a full JDK is required");
        List<String> relativePaths = new ArrayList<>(paths.keySet());
        TreeMap<String, ParseResult> results = new TreeMap<>();
        for (int start = 0; start < relativePaths.size(); start += 96) {
            List<Source> batch = new ArrayList<>();
            for (String relative : relativePaths.subList(start, Math.min(relativePaths.size(), start + 96)))
                batch.add(new Source(relative, Files.readString(paths.get(relative), StandardCharsets.UTF_8)));
            DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
            Set<URI> trees = new HashSet<>();
            Map<URI, Integer> failureThrows = new LinkedHashMap<>();
            try (var manager = compiler.getStandardFileManager(diagnostics, java.util.Locale.ROOT, StandardCharsets.UTF_8)) {
                JavacTask task = (JavacTask) compiler.getTask(null, manager, diagnostics,
                        List.of("-proc:none", "--release", "21", "-Xmaxerrs", "100000"), null, batch);
                for (CompilationUnitTree unit : task.parse()) {
                    URI uri = unit.getSourceFile().toUri();
                    trees.add(uri);
                    int[] count = {0};
                    new TreeScanner<Void, Void>() {
                        @Override public Void visitThrow(ThrowTree tree, Void unused) {
                            if (tree.getExpression() instanceof NewClassTree created
                                    && (created.getIdentifier().toString().equals("IllegalStateException")
                                        || created.getIdentifier().toString().equals("java.lang.IllegalStateException"))
                                    && created.getArguments().size() == 1
                                    && created.getArguments().get(0) instanceof LiteralTree literal
                                    && "Decompilation failed".equals(literal.getValue())) count[0]++;
                            return super.visitThrow(tree, unused);
                        }
                    }.scan(unit, null);
                    failureThrows.put(uri, count[0]);
                }
            }
            Map<URI, List<Object>> grouped = new LinkedHashMap<>();
            for (Diagnostic<? extends JavaFileObject> diagnostic : diagnostics.getDiagnostics()) {
                if (diagnostic.getKind() != Diagnostic.Kind.ERROR) continue;
                require(diagnostic.getSource() != null, "unscoped parser error: " + diagnostic.getCode());
                grouped.computeIfAbsent(diagnostic.getSource().toUri(), k -> new ArrayList<>()).add(Map.of(
                        "code", diagnostic.getCode(), "line", diagnostic.getLineNumber(), "column", diagnostic.getColumnNumber()));
            }
            for (Source source : batch) {
                require(trees.contains(source.toUri()), "parser did not return a tree: " + source.relative);
                results.put(source.relative, new ParseResult(true, grouped.getOrDefault(source.toUri(), List.of()),
                        failureThrows.getOrDefault(source.toUri(), 0)));
            }
        }
        return results;
    }

    private static void preflight(Path output, Map<String, Path> selected, Map<String, String> metadata) throws Exception {
        if (!Files.exists(output, LinkOption.NOFOLLOW_LINKS)) return;
        require(Files.isDirectory(output, LinkOption.NOFOLLOW_LINKS), "output is not a directory");
        Path priorFile = output.resolve("source-manifest.json");
        Map<String, String> owned = new TreeMap<>();
        if (Files.isRegularFile(priorFile, LinkOption.NOFOLLOW_LINKS)) {
            Map<String, Object> prior = object(Json.read(Files.readString(priorFile)));
            require(SCHEMA.equals(prior.get("schema")), "unrecognized previous manifest");
            for (Object item : array(prior.get("sources"))) {
                Map<String, Object> row = object(item);
                String relative = string(row.get("source"));
                safeRelative(relative);
                require(selected.containsKey(relative), "previous output contains a source absent from current inputs: " + relative);
                owned.put("sources/" + relative, string(row.get("recoveredSha256")));
            }
        }
        try (var paths = Files.walk(output)) {
            for (Path path : paths.toList()) {
                require(!Files.isSymbolicLink(path), "symbolic link in output: " + path);
                if (!Files.isRegularFile(path)) continue;
                String relative = output.relativize(path).toString().replace('\\', '/');
                if (metadata.containsKey(relative)) {
                    require(Files.isRegularFile(priorFile), "refusing to overwrite unowned output: " + relative);
                } else {
                    require(owned.containsKey(relative), "refusing to overwrite unowned output: " + relative);
                    require(sha(path).equals(owned.get(relative)), "output source was modified: " + relative);
                }
            }
        }
    }

    private static void writeIfChanged(Path path, byte[] content) throws IOException {
        if (!Files.exists(path) || !java.util.Arrays.equals(Files.readAllBytes(path), content)) Files.write(path, content);
    }

    private static String markdown(Map<String, Object> summary) {
        return "# Recovered source tree\n\n"
                + "Generated by `fabric-mod/tools/deobfuscation/SourceRecovery.java`.\n\n"
                + "- Sources: " + summary.get("sourceCount") + ".\n"
                + "- Evidence-checked repaired files: " + summary.get("evidenceCheckedRepairs") + ".\n"
                + "- Files with syntax errors: " + summary.get("beforeSourcesWithErrors") + " -> " + summary.get("afterSourcesWithErrors") + ".\n"
                + "- Error diagnostics: " + summary.get("beforeErrorDiagnostics") + " -> " + summary.get("afterErrorDiagnostics") + ".\n\n"
                + "- Explicit decompiler-failure throws: " + summary.get("beforeDecompilerFailureThrows") + " -> " + summary.get("afterDecompilerFailureThrows") + ".\n\n"
                + "`sources/` contains the original supplied Java tree with evidenced overlays applied. "
                + "Every unchanged file is byte-exact. `source-manifest.json` records original and selected "
                + "SHA-256 hashes, original and selected parser diagnostics and repair evidence. "
                + "Original decompiler outputs remain unchanged.\n\n"
                + "## Limits\n\n- " + String.join("\n- ", LIMITS) + "\n";
    }

    private static String sha(Path path) throws Exception { return sha(Files.readAllBytes(path)); }
    private static String sha(byte[] bytes) throws Exception {
        return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes));
    }
    @SuppressWarnings("unchecked") private static Map<String, Object> object(Object value) {
        require(value instanceof Map<?, ?>, "expected JSON object");
        return (Map<String, Object>) value;
    }
    @SuppressWarnings("unchecked") private static List<Object> array(Object value) {
        require(value instanceof List<?>, "expected JSON array");
        return (List<Object>) value;
    }
    private static String string(Object value) {
        require(value instanceof String, "expected JSON string");
        return (String) value;
    }
    private static void require(boolean condition, String message) {
        if (!condition) throw new IllegalArgumentException(message);
    }

    private static void selfTest() throws Exception {
        Path temporary = Files.createTempDirectory("source-recovery-fixture-");
        int assertions = 0;
        try {
            Path source = temporary.resolve("input");
            Path overlay = temporary.resolve("overlay");
            Path evidence = temporary.resolve("evidence");
            Path output = temporary.resolve("result");
            Files.createDirectories(source.resolve("p"));
            Files.createDirectories(overlay.resolve("p"));
            Files.createDirectories(evidence);
            Path original = source.resolve("p/A.java");
            Path replacement = overlay.resolve("p/A.java");
            Files.writeString(original, "package p; class A { Object f() { return true ? String.class : void; } }");
            Files.writeString(replacement, "package p; class A { Object f() { return true ? String.class : void.class; } }");
            Files.writeString(source.resolve("p/B.java"), "package p; class B { MissingDependency value; }");
            require(sources(source).keySet().equals(Set.of("p/A.java", "p/B.java")), "source candidate index changed");
            assertions++;
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("source", "p/A.java");
            row.put("originalSha256", sha(original));
            row.put("recoveredSha256", sha(replacement));
            row.put("status", "REPAIRED");
            row.put("repairs", List.of(Map.of("description", "Fixture .class token repair", "evidence", List.of("synthetic fixture, not original client evidence"))));
            row.put("limitations", List.of("Synthetic syntax fixture only"));
            Path record = evidence.resolve("group-0.json");
            Files.writeString(record, Json.write(Map.of("schema", EVIDENCE_SCHEMA, "group", 0, "files", List.of(row))));
            Result result = recover(source, overlay, evidence, output);
            require(result.sources == 2 && result.repairs == 1 && result.beforeErrors > 0 && result.afterErrors == 0, "fixture recovery failed");
            assertions++;
            require(Files.readString(original).contains(": void;"), "original was modified"); assertions++;
            require(sha(output.resolve("sources/p/B.java")).equals(sha(source.resolve("p/B.java"))), "unchanged source changed"); assertions++;
            String manifest = Files.readString(output.resolve("source-manifest.json"));
            recover(source, overlay, evidence, output);
            require(manifest.equals(Files.readString(output.resolve("source-manifest.json"))), "non-deterministic manifest"); assertions++;
            Files.writeString(output.resolve("sources/p/B.java"), "user changes");
            expectFailure(() -> recover(source, overlay, evidence, output), "modified output accepted"); assertions++;
            row.put("originalSha256", "0".repeat(64));
            Files.writeString(record, Json.write(Map.of("schema", EVIDENCE_SCHEMA, "group", 0, "files", List.of(row))));
            expectFailure(() -> recover(source, overlay, evidence, temporary.resolve("bad-hash")), "bad original hash accepted"); assertions++;
            expectFailure(() -> safeRelative("../escape.java"), "path escape accepted"); assertions++;
            expectFailure(() -> options(new String[]{"--output", "x", "--output", "y"}), "duplicate option accepted"); assertions++;
            expectFailure(() -> Json.read("{\"x\":1,\"x\":2}"), "duplicate JSON key accepted"); assertions++;
            require(Json.read(Json.write(List.of("a\nb\t\"\\", true, 21L))).equals(List.of("a\nb\t\"\\", true, 21L)), "JSON roundtrip failed"); assertions++;
            expectFailure(() -> recover(source, overlay, evidence, source.resolve("bad-output")), "overlapping output accepted"); assertions++;
            require(manifest.contains("compiler.err") && manifest.contains("UNCHANGED_ORIGINAL"), "diagnostics/provenance missing"); assertions++;
            row.put("originalSha256", sha(original));
            row.put("recoveredSha256", "0".repeat(64));
            Files.writeString(record, Json.write(Map.of("schema", EVIDENCE_SCHEMA, "group", 0, "files", List.of(row))));
            expectFailure(() -> recover(source, overlay, evidence, temporary.resolve("bad-recovered-hash")), "bad recovered hash accepted"); assertions++;
            row.put("recoveredSha256", sha(replacement));
            row.put("repairs", List.of());
            Files.writeString(record, Json.write(Map.of("schema", EVIDENCE_SCHEMA, "group", 0, "files", List.of(row))));
            expectFailure(() -> recover(source, overlay, evidence, temporary.resolve("no-repair")), "unexplained repair accepted"); assertions++;
            row.put("repairs", List.of(Map.of("description", "Fixture repair", "evidence", List.of("synthetic fixture"))));
            Files.writeString(record, Json.write(Map.of("schema", EVIDENCE_SCHEMA, "group", 0, "files", List.of(row, row))));
            expectFailure(() -> recover(source, overlay, evidence, temporary.resolve("duplicates")), "duplicate evidence accepted"); assertions++;
            Files.writeString(record, Json.write(Map.of("schema", EVIDENCE_SCHEMA, "group", 0, "files", List.of())));
            expectFailure(() -> recover(source, overlay, evidence, temporary.resolve("no-evidence")), "unevidenced overlay accepted"); assertions++;
            Files.writeString(replacement, "package p; class A { invalid @ }");
            row.put("recoveredSha256", sha(replacement));
            Files.writeString(record, Json.write(Map.of("schema", EVIDENCE_SCHEMA, "group", 0, "files", List.of(row))));
            expectFailure(() -> recover(source, overlay, evidence, temporary.resolve("bad-syntax")), "syntax-error overlay accepted"); assertions++;
            require(!Files.exists(temporary.resolve("bad-syntax")), "invalid repair wrote partial output"); assertions++;
            Files.delete(replacement);
            row.put("status", "UNRESOLVED");
            row.put("recoveredSha256", null);
            row.put("repairs", List.of());
            Files.writeString(record, Json.write(Map.of("schema", EVIDENCE_SCHEMA, "group", 0, "files", List.of(row))));
            Result unresolvedResult = recover(source, overlay, evidence, temporary.resolve("unresolved"));
            require(unresolvedResult.unresolved == 1 && unresolvedResult.afterErrors > 0 && unresolvedResult.repairs == 0,
                    "unresolved errors were hidden"); assertions++;
            require(sha(temporary.resolve("unresolved/sources/p/A.java")).equals(sha(original)), "unresolved source changed"); assertions++;
            Path bodyOriginal = source.resolve("p/C.java");
            Path bodyReplacement = overlay.resolve("p/C.java");
            Files.writeString(bodyOriginal, "package p; class C { String f() { throw new IllegalStateException(\"Decompilation failed\"); } }");
            Files.writeString(bodyReplacement, "package p; class C { String f() { return \"fixture\"; } }");
            Map<String, Object> body = new LinkedHashMap<>();
            body.put("source", "p/C.java"); body.put("originalSha256", sha(bodyOriginal));
            body.put("recoveredSha256", sha(bodyReplacement)); body.put("status", "REPAIRED");
            body.put("repairKind", "DECOMPILER_BODY");
            body.put("repairs", List.of(Map.of("description", "Synthetic method-body fixture", "evidence", List.of("fixture only"))));
            body.put("limitations", List.of("Synthetic fixture is not behavioral recovery evidence"));
            Files.writeString(record, Json.write(Map.of("schema", EVIDENCE_SCHEMA, "group", 0, "files", List.of(row, body))));
            Result bodyResult = recover(source, overlay, evidence, temporary.resolve("body-repair"));
            require(bodyResult.sources == 3 && bodyResult.repairs == 1 && bodyResult.unresolved == 1, "body repair fixture failed"); assertions++;
            body.remove("repairKind");
            Files.writeString(record, Json.write(Map.of("schema", EVIDENCE_SCHEMA, "group", 0, "files", List.of(row, body))));
            expectFailure(() -> recover(source, overlay, evidence, temporary.resolve("wrong-kind")), "syntax-clean replacement accepted as syntax repair"); assertions++;
            System.out.println("SourceRecovery self-test: PASS (" + assertions + " assertions)");
        } finally {
            // Only this invocation's newly-created fixture directory is removed.
            try (var paths = Files.walk(temporary)) {
                for (Path file : paths.sorted(Comparator.reverseOrder()).toList()) Files.delete(file);
            }
        }
    }
    @FunctionalInterface private interface Checked { void run() throws Exception; }
    private static void expectFailure(Checked action, String message) throws Exception {
        boolean failed = false;
        try { action.run(); } catch (IllegalArgumentException expected) { failed = true; }
        require(failed, message);
    }

    /** Small strict JSON codec: no dependency on the analyzed client or Gson. */
    private static final class Json {
        private final String text;
        private int at;
        private Json(String text) { this.text = text; }
        static Object read(String text) {
            Json parser = new Json(text);
            Object value = parser.value();
            parser.space();
            require(parser.at == text.length(), "trailing JSON data");
            return value;
        }
        private void space() { while (at < text.length() && " \r\n\t".indexOf(text.charAt(at)) >= 0) at++; }
        private boolean take(char c) {
            space();
            if (at < text.length() && text.charAt(at) == c) { at++; return true; }
            return false;
        }
        private Object value() {
            space();
            require(at < text.length(), "unexpected end of JSON");
            char c = text.charAt(at);
            if (c == '"') return stringValue();
            if (take('{')) {
                Map<String, Object> object = new LinkedHashMap<>();
                if (take('}')) return object;
                do {
                    String key = stringValue();
                    require(take(':'), "missing JSON colon");
                    require(!object.containsKey(key), "duplicate JSON key: " + key);
                    object.put(key, value());
                } while (take(','));
                require(take('}'), "missing JSON object end");
                return object;
            }
            if (take('[')) {
                List<Object> array = new ArrayList<>();
                if (take(']')) return array;
                do { array.add(value()); } while (take(','));
                require(take(']'), "missing JSON array end");
                return array;
            }
            for (String word : List.of("true", "false", "null")) {
                if (text.startsWith(word, at)) {
                    at += word.length();
                    return word.equals("null") ? null : Boolean.valueOf(word);
                }
            }
            int start = at;
            while (at < text.length() && "-+0123456789.eE".indexOf(text.charAt(at)) >= 0) at++;
            String number = text.substring(start, at);
            require(number.matches("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][+-]?[0-9]+)?"), "invalid JSON token");
            if (number.indexOf('.') >= 0 || number.indexOf('e') >= 0 || number.indexOf('E') >= 0) return Double.valueOf(number);
            return Long.valueOf(number);
        }
        private String stringValue() {
            require(take('"'), "expected JSON string");
            StringBuilder out = new StringBuilder();
            while (at < text.length()) {
                char c = text.charAt(at++);
                if (c == '"') return out.toString();
                require(c >= 32, "control character in JSON string");
                if (c != '\\') { out.append(c); continue; }
                require(at < text.length(), "incomplete JSON escape");
                char escape = text.charAt(at++);
                switch (escape) {
                    case '"', '\\', '/' -> out.append(escape);
                    case 'b' -> out.append('\b');
                    case 'f' -> out.append('\f');
                    case 'n' -> out.append('\n');
                    case 'r' -> out.append('\r');
                    case 't' -> out.append('\t');
                    case 'u' -> {
                        require(at + 4 <= text.length(), "incomplete JSON unicode escape");
                        String digits = text.substring(at, at + 4);
                        require(digits.matches("[0-9a-fA-F]{4}"), "invalid JSON unicode escape");
                        out.append((char) Integer.parseInt(digits, 16)); at += 4;
                    }
                    default -> throw new IllegalArgumentException("invalid JSON escape");
                }
            }
            throw new IllegalArgumentException("unterminated JSON string");
        }
        static String write(Object value) {
            if (value == null) return "null";
            if (value instanceof String string) {
                StringBuilder out = new StringBuilder("\"");
                for (char c : string.toCharArray()) {
                    switch (c) {
                        case '"' -> out.append("\\\"");
                        case '\\' -> out.append("\\\\");
                        case '\n' -> out.append("\\n");
                        case '\r' -> out.append("\\r");
                        case '\t' -> out.append("\\t");
                        default -> { if (c < 32) out.append(String.format(java.util.Locale.ROOT, "\\u%04x", (int) c)); else out.append(c); }
                    }
                }
                return out.append('"').toString();
            }
            if (value instanceof Number || value instanceof Boolean) return value.toString();
            if (value instanceof Map<?, ?> map) {
                List<String> parts = new ArrayList<>();
                TreeMap<String, Object> sorted = new TreeMap<>();
                for (var entry : map.entrySet()) sorted.put(entry.getKey().toString(), entry.getValue());
                for (var entry : sorted.entrySet()) parts.add(write(entry.getKey()) + ":" + write(entry.getValue()));
                return "{" + String.join(",", parts) + "}";
            }
            if (value instanceof List<?> list) return "[" + String.join(",", list.stream().map(Json::write).toList()) + "]";
            throw new IllegalArgumentException("unsupported JSON value");
        }
    }
}
