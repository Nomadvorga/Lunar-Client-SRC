/*
 * Offline orchestration and evidence verification for the Lunar deobfuscation
 * tools.  This launcher deliberately does not load or execute original client
 * classes.  It runs the existing JDK-only extractors, validates their joins,
 * builds per-module dossiers, and can inspect one decompiled Java file.
 *
 * Run from fabric-mod with the pinned full JDK 21.
 */

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipFile;

public final class DeobfuscationAudit {
    private static final String SCHEMA = "deobfuscation-audit-v1";
    private static final String TOOL = "DeobfuscationAudit";
    private static final String AUDIT_OUTPUT_ROOT = "build/deobfuscation/audit";
    private static final String AUDIT_LOCK_PATH = "build/.deobfuscation-audit.lock";
    private static final String AUDIT_OUTPUT_PROPERTY = "renderhud.audit.output-root";
    private static final String[] REQUIRED_MODULE_COLUMNS = {
            "moduleId", "status", "candidateClass", "source"
    };
    private static final Pattern PACKAGE = Pattern.compile("(?m)^\\s*package\\s+([A-Za-z_$][\\w$]*(?:\\.[A-Za-z_$][\\w$]*)*)\\s*;");
    private static final Pattern TYPE = Pattern.compile("(?m)^\\s*(?:(?:public|protected|private|abstract|final|static|sealed|non-sealed)\\s+)*(class|enum|interface|record)\\s+([A-Za-z_$][\\w$]*)");
    private static final Pattern DECOMPILER = Pattern.compile("Decompiled with\\s+([^*\\r\\n]+)");
    private static final Pattern METHOD = Pattern.compile("(?m)^\\s*(?:(?:public|protected|private|static|final|abstract|synchronized|native|default|strictfp)\\s+)*([A-Za-z_$][\\w$<>?,.\\[\\]]*)\\s+([A-Za-z_$][\\w$]*)\\s*\\([^;{}]*\\)\\s*(?:throws[^{}]+)?\\{");
    private static final Pattern CONSTRUCTOR = Pattern.compile("(?m)^\\s*(?:(?:public|protected|private)\\s+)?([A-Za-z_$][\\w$]*)\\s*\\([^;{}]*\\)\\s*(?:throws[^{}]+)?\\{");
    private static final Pattern FIELD = Pattern.compile("(?m)^[ \\t]*(?:(?:public|protected|private|static|final|volatile|transient)[ \\t]+)*([A-Za-z_$][\\w$<>?,.\\[\\]]*)[ \\t]+([A-Za-z_$][\\w$]*)[ \\t]*(?:=[^;]*)?;");
    private static final Pattern ENUM_CONSTANT = Pattern.compile("(?m)^\\s*([A-Z][A-Z0-9_]*)\\s*(?:\\([^;{}]*\\))?\\s*,?\\s*$");
    private static final Pattern RETURN_VALUE = Pattern.compile("return\\s+this\\.([A-Za-z_$][\\w$]*)\\s*;");
    private static final Pattern SWITCH_CASE = Pattern.compile("case\\s+(-?\\d+)\\s*:\\s*(?:\\{\\s*)?return\\s+([A-Za-z_$][\\w$]*)");
    private static final Pattern STRING = Pattern.compile("\\\"(?:\\\\.|[^\\\"\\\\])*\\\"");

    private DeobfuscationAudit() {
    }

    public static void main(String[] args) {
        try {
            int code = execute(args);
            if (code != 0) System.exit(code);
        } catch (Exception e) {
            System.err.println(TOOL + " failed: " + e.getMessage());
            if (Boolean.getBoolean("renderhud.audit.stacktrace")) e.printStackTrace(System.err);
            System.exit(2);
        }
    }

    private static int execute(String[] args) throws Exception {
        if (args.length == 1 && args[0].equals("--self-test")) {
            selfTest();
            return 0;
        }
        if (args.length == 0 || has(args, "--help")) {
            printUsage();
            return args.length == 0 ? 2 : 0;
        }

        Options options = Options.parse(args);
        Path project = Path.of("").toRealPath();
        if (options.file != null) {
            require(options.sourceRoot != null, "--source-root is required with --file");
            require(options.output != null, "--output is required with --file");
            return verifyFile(project, options);
        }
        require(options.jar != null, "--jar is required for a full audit");
        require(options.sourceRoot != null, "--source-root is required for a full audit");
        require(options.apolloRoot != null, "--apollo-root is required for a full audit");
        require(options.registry != null, "--registry is required for a full audit");
        require(options.output != null, "--output is required for a full audit");
        return runFullAudit(project, options);
    }

    private static void printUsage() {
        System.out.println("""
                DeobfuscationAudit - deterministic offline evidence orchestrator

                Full audit:
                  java -Xmx2G tools/deobfuscation/DeobfuscationAudit.java \\
                    --jar ../lunar-original.jar \\
                    --source-root ../decompiled/render-complete/readable \\
                    --apollo-root ../decompiled/render-complete/readable/com/lunarclient/apollo \\
                    --registry ../decompiled/render-complete/readable/com/lunarclient/apollo/mods/Mods.java \\
                    --asset-root ../decompiled/render-assets \\
                    --output build/deobfuscation/audit

                One-file verification:
                  java tools/deobfuscation/DeobfuscationAudit.java \\
                    --file ../decompiled/render-complete/raw/com/lunarclient/common/v1/Direction.java \\
                    --reference-file ../decompiled/render-complete/readable/com/lunarclient/common/v1/Direction.java \\
                    --source-root ../decompiled/render-complete/raw \\
                    --jar ../lunar-original.jar \\
                    --output build/deobfuscation/audit/direction

                Offline self-test:
                  java tools/deobfuscation/DeobfuscationAudit.java --self-test

                The program reads original inputs and never loads target client classes.
                """);
    }

    private static boolean has(String[] args, String value) {
        return Arrays.asList(args).contains(value);
    }

    private static void require(boolean condition, String message) {
        if (!condition) throw new IllegalArgumentException(message);
    }

    private static final class Options {
        Path jar;
        Path sourceRoot;
        Path apolloRoot;
        Path registry;
        Path assetRoot;
        Path output;
        Path file;
        Path referenceFile;
        Path bytecodeDir;

        static Options parse(String[] args) {
            Options o = new Options();
            Set<String> valued = Set.of("--jar", "--source-root", "--apollo-root", "--registry", "--asset-root",
                    "--output", "--file", "--reference-file", "--bytecode-dir");
            for (int i = 0; i < args.length; i++) {
                String key = args[i];
                require(valued.contains(key), "unknown option: " + key);
                require(i + 1 < args.length, "missing value for " + key);
                Path value = Path.of(args[++i]);
                switch (key) {
                    case "--jar" -> o.jar = unique(o.jar, value, key);
                    case "--source-root" -> o.sourceRoot = unique(o.sourceRoot, value, key);
                    case "--apollo-root" -> o.apolloRoot = unique(o.apolloRoot, value, key);
                    case "--registry" -> o.registry = unique(o.registry, value, key);
                    case "--asset-root" -> o.assetRoot = unique(o.assetRoot, value, key);
                    case "--output" -> o.output = unique(o.output, value, key);
                    case "--file" -> o.file = unique(o.file, value, key);
                    case "--reference-file" -> o.referenceFile = unique(o.referenceFile, value, key);
                    case "--bytecode-dir" -> o.bytecodeDir = unique(o.bytecodeDir, value, key);
                    default -> throw new IllegalArgumentException("unknown option: " + key);
                }
            }
            return o;
        }

        private static Path unique(Path previous, Path value, String key) {
            require(previous == null, "duplicate option: " + key);
            return value;
        }
    }

    private static int verifyFile(Path project, Options o) throws Exception {
        Path sourceRoot = o.sourceRoot.toRealPath();
        Path file = requireRegularFileInside(o.file, sourceRoot, "source file");
        Path reference = o.referenceFile == null ? null : requireRegularFile(o.referenceFile, "reference file");
        Path output = prepareOutput(project, o.output, sourceRoot, reference, o.jar, o.bytecodeDir, o.assetRoot);
        FileReport report = inspectFile(file, sourceRoot, reference, o.jar, o.bytecodeDir);
        if (o.assetRoot != null && Files.isDirectory(o.assetRoot)) {
            report.assetCount = indexAssets(o.assetRoot.toRealPath(), output.resolve("assets.csv"));
        }
        writeFileReport(output, report);
        System.out.println("File verification written to " + portable(output.toAbsolutePath().normalize().startsWith(project)
                ? project.relativize(output.toAbsolutePath().normalize()) : output.toAbsolutePath().normalize()));
        System.out.println("status=" + report.status + " class=" + report.binaryName + " methods=" + report.methodCount
                + " fields=" + report.fieldCount + " enumConstants=" + report.enumConstants.size());
        return report.fatal ? 1 : 0;
    }

    private static Path requireRegularFile(Path value, String label) throws IOException {
        Path p = value.toRealPath();
        require(Files.isRegularFile(p, LinkOption.NOFOLLOW_LINKS), label + " is not a regular file: " + value);
        return p;
    }

    private static Path requireRegularFileInside(Path value, Path root, String label) throws IOException {
        Path p = requireRegularFile(value, label);
        require(p.startsWith(root), label + " escapes source root: " + p);
        return p;
    }

    private static Path prepareOutput(Path project, Path requested, Path... inputs) throws IOException {
        Path output = resolveOutput(project, requested);
        for (Path input : inputs) {
            if (input == null) continue;
            Path normalizedInput = input.toAbsolutePath().normalize();
            require(!output.startsWith(normalizedInput) && !normalizedInput.startsWith(output),
                    "output overlaps input: " + output + " / " + normalizedInput);
            if (Files.exists(output, LinkOption.NOFOLLOW_LINKS) && Files.exists(normalizedInput, LinkOption.NOFOLLOW_LINKS)) {
                try {
                    require(!Files.isSameFile(output, normalizedInput), "output aliases input: " + output);
                } catch (IOException ignored) {
                    // Containment validation above remains the safe fallback.
                }
            }
        }
        for (Path parent = output.getParent(); parent != null; parent = parent.getParent()) {
            if (!Files.exists(parent, LinkOption.NOFOLLOW_LINKS)) continue;
            require(!Files.isSymbolicLink(parent), "output ancestor is a symbolic link: " + parent);
            require(parent.toRealPath().equals(parent.toAbsolutePath().normalize()), "redirected output ancestor: " + parent);
        }
        if (Files.exists(output, LinkOption.NOFOLLOW_LINKS)) {
            require(!Files.isSymbolicLink(output), "output must not be a symbolic link: " + output);
        }
        deleteRecursively(output);
        Files.createDirectories(output);
        return output;
    }

    private static Path resolveOutput(Path project, Path requested) {
        return (requested.isAbsolute() ? requested : project.resolve(requested)).toAbsolutePath().normalize();
    }

    private static boolean overlaps(Path first, Path second) {
        return first.startsWith(second) || second.startsWith(first);
    }

    private static Path prepareAuditOutput(Path project, Path requested, Path... inputs) throws IOException {
        Path output = resolveOutput(project, requested);
        Path canonicalBytecode = project.resolve("build/deobfuscation/bytecode").toAbsolutePath().normalize();
        Path canonicalGenerated = project.resolve("docs/generated").toAbsolutePath().normalize();
        require(!overlaps(output, canonicalBytecode), "audit output overlaps canonical bytecode output: " + output);
        require(!overlaps(output, canonicalGenerated), "audit output overlaps canonical generated docs: " + output);
        return prepareOutput(project, output, inputs);
    }

    private static void validateAncestors(Path path) throws IOException {
        for (Path parent = path.toAbsolutePath().normalize(); parent != null; parent = parent.getParent()) {
            if (!Files.exists(parent, LinkOption.NOFOLLOW_LINKS)) continue;
            require(!Files.isSymbolicLink(parent), "path ancestor is a symbolic link: " + parent);
            require(parent.toRealPath().equals(parent.toAbsolutePath().normalize()), "redirected path ancestor: " + parent);
        }
    }

    private static final class RunLock implements AutoCloseable {
        private final FileChannel channel;
        private final FileLock lock;

        RunLock(FileChannel channel, FileLock lock) {
            this.channel = channel;
            this.lock = lock;
        }

        @Override
        public void close() throws IOException {
            try {
                lock.release();
            } finally {
                channel.close();
            }
        }
    }

    private static RunLock acquireRunLock(Path project) throws IOException {
        Path lockPath = project.resolve(AUDIT_LOCK_PATH).toAbsolutePath().normalize();
        validateAncestors(lockPath);
        Files.createDirectories(lockPath.getParent());
        validateAncestors(lockPath);
        if (Files.exists(lockPath, LinkOption.NOFOLLOW_LINKS)) {
            require(!Files.isSymbolicLink(lockPath) && Files.isRegularFile(lockPath, LinkOption.NOFOLLOW_LINKS),
                    "audit lock is not a regular file: " + lockPath);
        }
        FileChannel channel = FileChannel.open(lockPath, StandardOpenOption.CREATE, StandardOpenOption.WRITE);
        try {
            FileLock lock = channel.tryLock();
            if (lock == null) throw new IllegalArgumentException("another deobfuscation audit is already running");
            return new RunLock(channel, lock);
        } catch (OverlappingFileLockException e) {
            channel.close();
            throw new IllegalArgumentException("another deobfuscation audit is already running", e);
        } catch (IOException | RuntimeException e) {
            channel.close();
            throw e;
        }
    }

    private static void deleteRecursively(Path path) throws IOException {
        if (!Files.exists(path, LinkOption.NOFOLLOW_LINKS)) return;
        Files.walkFileTree(path, new SimpleFileVisitor<>() {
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

    private static final class FileReport {
        String source;
        String reference;
        String sourceSha256;
        String referenceSha256;
        String packageName = "";
        String simpleName = "";
        String binaryName = "";
        String kind = "UNKNOWN";
        String status = "UNKNOWN";
        String decompiler = "";
        boolean braceBalanced;
        boolean sourceReadable;
        boolean classEntryPresent;
        boolean classIndexPresent;
        boolean semanticRenameNeeded;
        boolean referenceCompared;
        boolean fatal;
        int lineCount;
        int methodCount;
        int fieldCount;
        int stringCount;
        int assetCount;
        final List<String> imports = new ArrayList<>();
        final List<String> methods = new ArrayList<>();
        final List<String> constructors = new ArrayList<>();
        final List<String> fields = new ArrayList<>();
        final List<String> enumConstants = new ArrayList<>();
        final List<String> semanticFacts = new ArrayList<>();
        final List<String> findings = new ArrayList<>();
        final List<String> referenceDifferences = new ArrayList<>();
        final List<Integer> returnValueLines = new ArrayList<>();
        final Map<String, String> enumMappings = new TreeMap<>();
        final Map<String, String> classIndexFacts = new TreeMap<>();
    }

    private static FileReport inspectFile(Path file, Path sourceRoot, Path reference,
                                          Path jar, Path bytecodeDir) throws IOException {
        FileReport r = new FileReport();
        r.source = portable(sourceRoot.relativize(file));
        r.sourceSha256 = sha256(file);
        String text = Files.readString(file, StandardCharsets.UTF_8);
        List<String> lines = text.lines().toList();
        r.lineCount = lines.size();
        r.sourceReadable = !text.contains("\uFFFD");
        r.braceBalanced = balancedBraces(text);
        r.decompiler = matchGroup(DECOMPILER, text, 1).orElse("").trim();
        r.packageName = matchGroup(PACKAGE, text, 1).orElse("");
        Matcher type = TYPE.matcher(text);
        if (type.find()) {
            r.kind = type.group(1).toUpperCase(Locale.ROOT);
            r.simpleName = type.group(2);
        }
        r.binaryName = r.packageName.isBlank() ? r.simpleName : r.packageName + "." + r.simpleName;
        if (r.simpleName.isBlank()) {
            r.findings.add("No top-level class/enum/interface/record declaration was found.");
            r.fatal = true;
        }

        Matcher imports = Pattern.compile("(?m)^\\s*import\\s+(?:static\\s+)?([^;]+);\\s*$").matcher(text);
        while (imports.find()) r.imports.add(imports.group(1).trim());
        Matcher methods = METHOD.matcher(text);
        while (methods.find()) {
            String name = methods.group(2);
            if (!name.equals(r.simpleName)) r.methods.add(name);
        }
        Matcher constructors = CONSTRUCTOR.matcher(text);
        while (constructors.find()) if (constructors.group(1).equals(r.simpleName)) r.constructors.add(constructors.group(1));
        Matcher fields = FIELD.matcher(text);
        while (fields.find()) {
            if (Set.of("return", "throw", "case", "if", "while", "for", "switch", "new").contains(fields.group(1))) continue;
            String declaration = fields.group(1) + " " + fields.group(2);
            if (!r.fields.contains(declaration)) r.fields.add(declaration);
        }
        r.methodCount = r.methods.size();
        r.fieldCount = r.fields.size();
        r.stringCount = countMatches(STRING, stripComments(text));

        if (r.kind.equals("ENUM")) {
            String body = text.substring(type.end());
            int semicolon = body.indexOf(';');
            String constants = semicolon < 0 ? body : body.substring(0, semicolon);
            r.enumConstants.addAll(extractEnumConstants(constants));
        }

        Matcher returns = RETURN_VALUE.matcher(text);
        while (returns.find()) {
            int line = lineAt(text, returns.start());
            r.returnValueLines.add(line);
            r.semanticFacts.add("Method returns field this." + returns.group(1) + " at source line " + line + ".");
        }
        Matcher mapping = SWITCH_CASE.matcher(text);
        while (mapping.find()) r.enumMappings.put(mapping.group(1), mapping.group(2));
        if (!r.enumMappings.isEmpty()) r.semanticFacts.add("Numeric switch mapping recovered for " + r.enumMappings.size() + " case(s).");
        if (text.contains("ProtocolMessageEnum")) r.semanticFacts.add("Implements protobuf ProtocolMessageEnum contract.");
        if (text.contains("UNRECOGNIZED")) r.semanticFacts.add("Contains an explicit UNRECOGNIZED enum sentinel.");
        if (r.decompiler.isBlank()) r.findings.add("No CFR/decompiler marker found; provenance is not established by this file alone.");
        else r.findings.add("Decompiler marker preserved: " + r.decompiler);
        if (!r.braceBalanced) {
            r.findings.add("Brace balance failed; source may be truncated or syntactically damaged.");
            r.fatal = true;
        }
        if (!r.sourceReadable) {
            r.findings.add("UTF-8 replacement character found.");
            r.fatal = true;
        }
        r.semanticRenameNeeded = looksObfuscated(r.simpleName, r.methods, r.fields);
        if (r.semanticRenameNeeded) r.findings.add("Identifier shape is potentially obfuscated; no semantic rename is promoted automatically.");
        else r.findings.add("No long/opaque identifier pattern was detected; semantic renaming is not required by this heuristic.");

        if (reference != null) compareReference(r, text, reference);
        if (jar != null) inspectJar(r, jar);
        if (bytecodeDir != null) inspectBytecodeIndex(r, bytecodeDir);
        r.status = determineFileStatus(r);
        return r;
    }

    private static List<String> extractEnumConstants(String text) {
        List<String> result = new ArrayList<>();
        int openingBrace = text.indexOf('{');
        if (openingBrace >= 0) text = text.substring(openingBrace + 1);
        StringBuilder part = new StringBuilder();
        int parentheses = 0;
        for (int i = 0; i <= text.length(); i++) {
            char c = i == text.length() ? ',' : text.charAt(i);
            if (c == '(') parentheses++;
            if (c == ')' && parentheses > 0) parentheses--;
            if (c == ',' && parentheses == 0) {
                String candidate = part.toString().replaceFirst("^\\s*\\{\\s*", "");
                Matcher name = Pattern.compile("^\\s*([A-Z][A-Z0-9_]*)\\s*(?:\\(|$)").matcher(candidate);
                if (name.find() && !result.contains(name.group(1))) result.add(name.group(1));
                part.setLength(0);
            } else {
                part.append(c);
            }
        }
        return result;
    }

    private static String determineFileStatus(FileReport r) {
        if (r.fatal) return "INVALID_SOURCE";
        if (r.referenceCompared && r.referenceDifferences.isEmpty()) return "SOURCE_AND_REFERENCE_MATCHED";
        if (r.referenceCompared) return "SOURCE_ANALYZED_REFERENCE_DIFFERENCES";
        if (!r.classEntryPresent && !r.classIndexPresent) return "SOURCE_ANALYZED_NO_BYTECODE_MATCH";
        return "SOURCE_ANALYZED_BYTECODE_MATCHED";
    }

    private static void compareReference(FileReport report, String sourceText, Path reference) throws IOException {
        report.referenceCompared = true;
        report.reference = reportPath(reference);
        report.referenceSha256 = sha256(reference);
        String refText = Files.readString(reference, StandardCharsets.UTF_8);
        FileReport ref = inspectFileWithoutComparison(reference, refText);
        if (!report.packageName.equals(ref.packageName)) report.referenceDifferences.add("package differs");
        if (!report.simpleName.equals(ref.simpleName)) report.referenceDifferences.add("top-level type differs");
        if (!new TreeSet<>(report.enumConstants).equals(new TreeSet<>(ref.enumConstants))) report.referenceDifferences.add("enum constants differ");
        if (!new TreeSet<>(report.fields).equals(new TreeSet<>(ref.fields))) report.referenceDifferences.add("field declarations differ");
        if (!normalizedMethodNames(report.methods).equals(normalizedMethodNames(ref.methods))) report.referenceDifferences.add("method names differ");
        if (!report.enumMappings.equals(ref.enumMappings)) report.referenceDifferences.add("numeric enum mapping differs");
        if (sourceText.contains("return this.value") && !ref.semanticFacts.stream().anyMatch(s -> s.contains("this.value"))) {
            report.referenceDifferences.add("return-this.value fact is absent from reference");
        }
        report.findings.add("Compared against reference source: " + reportPath(reference));
        if (report.referenceDifferences.isEmpty()) report.findings.add("Reference comparison found no semantic declaration differences in the supported checks.");
        else report.findings.add("Reference comparison found " + report.referenceDifferences.size() + " difference(s); inspect reference-differences.csv.");
    }

    private static FileReport inspectFileWithoutComparison(Path file, String text) {
        try {
            Path tempRoot = Files.createTempDirectory("deobfuscation-file-reference");
            Path copy = tempRoot.resolve(file.getFileName().toString());
            Files.writeString(copy, text, StandardCharsets.UTF_8);
            FileReport r = inspectFile(copy, tempRoot, null, null, null);
            deleteRecursively(tempRoot);
            return r;
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private static void inspectJar(FileReport report, Path jar) throws IOException {
        Path path = requireRegularFile(jar, "original JAR");
        String entry = report.binaryName.replace('.', '/') + ".class";
        try (ZipFile zip = new ZipFile(path.toFile())) {
            report.classEntryPresent = zip.getEntry(entry) != null;
        }
        report.classIndexFacts.put("jar", reportPath(path));
        report.classIndexFacts.put("jarSha256", sha256(path));
        report.classIndexFacts.put("classEntry", entry);
        report.classIndexFacts.put("classEntryPresent", Boolean.toString(report.classEntryPresent));
        if (report.classEntryPresent) report.findings.add("Exact class entry found in original JAR: " + entry);
        else report.findings.add("Exact class entry was not found in original JAR: " + entry);
    }

    private static void inspectBytecodeIndex(FileReport report, Path bytecodeDir) throws IOException {
        Path classes = bytecodeDir.resolve("classes.csv");
        if (!Files.isRegularFile(classes)) {
            report.findings.add("Bytecode classes.csv was not available: " + reportPath(classes));
            return;
        }
        report.classIndexPresent = false;
        for (Map<String, String> row : readCsv(classes)) {
            String owner = row.getOrDefault("class", row.getOrDefault("owner", ""));
            if (owner.equals(report.binaryName.replace('.', '/'))) {
                report.classIndexPresent = true;
                report.classIndexFacts.put("bytecodeEntry", row.getOrDefault("entry", ""));
                report.classIndexFacts.put("bytecodeStatus", row.getOrDefault("status", ""));
                report.classIndexFacts.put("bytecodeSha256", row.getOrDefault("sha256", ""));
                break;
            }
        }
        report.findings.add(report.classIndexPresent
                ? "Exact class declaration found in BytecodeIndex classes.csv."
                : "Exact class declaration was not found in BytecodeIndex classes.csv.");
    }

    private static boolean balancedBraces(String text) {
        int depth = 0;
        boolean lineComment = false;
        boolean blockComment = false;
        boolean string = false;
        boolean character = false;
        boolean escaped = false;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            char n = i + 1 < text.length() ? text.charAt(i + 1) : '\0';
            if (lineComment) {
                if (c == '\n' || c == '\r') lineComment = false;
                continue;
            }
            if (blockComment) {
                if (c == '*' && n == '/') {
                    blockComment = false;
                    i++;
                }
                continue;
            }
            if (string || character) {
                if (escaped) {
                    escaped = false;
                } else if (c == '\\') {
                    escaped = true;
                } else if ((string && c == '"') || (character && c == '\'')) {
                    string = false;
                    character = false;
                }
                continue;
            }
            if (c == '/' && n == '/') {
                lineComment = true;
                i++;
            } else if (c == '/' && n == '*') {
                blockComment = true;
                i++;
            } else if (c == '"') {
                string = true;
            } else if (c == '\'') {
                character = true;
            } else if (c == '{') {
                depth++;
            } else if (c == '}') {
                depth--;
                if (depth < 0) return false;
            }
        }
        return depth == 0 && !blockComment && !string && !character;
    }

    private static String stripComments(String text) {
        return text.replaceAll("(?s)/\\*.*?\\*/", " ").replaceAll("(?m)//.*$", " ");
    }

    private static boolean looksObfuscated(String simpleName, List<String> methods, List<String> fields) {
        if (opaqueIdentifier(simpleName)) return true;
        return StreamLike.any(methods, DeobfuscationAudit::opaqueIdentifier)
                || StreamLike.any(fields, n -> opaqueIdentifier(n.substring(n.lastIndexOf(' ') + 1)));
    }

    private static boolean opaqueIdentifier(String name) {
        if (name == null || name.isBlank()) return false;
        if (name.matches("[A-Z]{18,}")) return true;
        if (name.matches("[A-Za-z]{24,}") && !name.matches("[a-z]+(?:[A-Z][a-z]+)+")) return true;
        if (name.matches("[A-Za-z_$]{1,3}")) {
            return !Set.of("get", "set", "run", "add", "put", "of", "to", "is", "go", "id").contains(name);
        }
        return false;
    }

    private static final class StreamLike {
        static boolean any(List<String> values, java.util.function.Predicate<String> predicate) {
            for (String value : values) if (predicate.test(value)) return true;
            return false;
        }
    }

    private static int countMatches(Pattern pattern, String text) {
        int count = 0;
        Matcher matcher = pattern.matcher(text);
        while (matcher.find()) count++;
        return count;
    }

    private static int lineAt(String text, int offset) {
        int line = 1;
        for (int i = 0; i < offset && i < text.length(); i++) if (text.charAt(i) == '\n') line++;
        return line;
    }

    private static java.util.Optional<String> matchGroup(Pattern pattern, String text, int group) {
        Matcher matcher = pattern.matcher(text);
        return matcher.find() ? java.util.Optional.ofNullable(matcher.group(group)) : java.util.Optional.empty();
    }

    private static String portable(Path path) {
        return path.toString().replace('\\', '/');
    }

    private static String sha256(Path path) throws IOException {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            try (var input = Files.newInputStream(path)) {
                byte[] buffer = new byte[64 * 1024];
                int read;
                while ((read = input.read(buffer)) >= 0) if (read > 0) digest.update(buffer, 0, read);
            }
            StringBuilder result = new StringBuilder(64);
            for (byte b : digest.digest()) result.append(String.format(Locale.ROOT, "%02x", b));
            return result.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("JDK does not provide SHA-256", e);
        }
    }

    private static void writeFileReport(Path output, FileReport r) throws IOException {
        writeString(output.resolve("file-report.json"), fileJson(r));
        writeString(output.resolve("file-report.md"), fileMarkdown(r));
        writeCsv(output.resolve("findings.csv"), r.findings.stream().map(f -> Map.of("finding", f)).toList(), List.of("finding"));
        writeCsv(output.resolve("reference-differences.csv"), r.referenceDifferences.stream().map(f -> Map.of("difference", f)).toList(), List.of("difference"));
        writeCsv(output.resolve("enum-mapping.csv"), r.enumMappings.entrySet().stream()
                .map(e -> Map.of("number", e.getKey(), "constant", e.getValue())).toList(), List.of("number", "constant"));
        writeString(output.resolve("README.md"), "# Deobfuscation file verification\n\n"
                + "This report is static evidence only. The input Java file and original classes were not executed.\n\n"
                + "- `file-report.json` — machine-readable facts\n"
                + "- `file-report.md` — reviewed summary\n"
                + "- `findings.csv` — warnings and provenance\n"
                + "- `reference-differences.csv` — raw/readable differences\n"
                + "- `enum-mapping.csv` — recovered numeric enum cases\n");
    }

    private static String fileJson(FileReport r) {
        StringBuilder out = new StringBuilder("{\n");
        jsonField(out, "schema", SCHEMA, true);
        jsonField(out, "source", r.source, true);
        jsonField(out, "sourceSha256", r.sourceSha256, true);
        jsonField(out, "reference", r.reference, true);
        jsonField(out, "referenceSha256", r.referenceSha256, true);
        jsonField(out, "package", r.packageName, true);
        jsonField(out, "simpleName", r.simpleName, true);
        jsonField(out, "binaryName", r.binaryName, true);
        jsonField(out, "kind", r.kind, true);
        jsonField(out, "status", r.status, true);
        jsonField(out, "decompiler", r.decompiler, true);
        jsonField(out, "lineCount", r.lineCount, true);
        jsonField(out, "methodCount", r.methodCount, true);
        jsonField(out, "fieldCount", r.fieldCount, true);
        jsonField(out, "stringCount", r.stringCount, true);
        jsonField(out, "assetCount", r.assetCount, true);
        jsonField(out, "braceBalanced", r.braceBalanced, true);
        jsonField(out, "sourceReadable", r.sourceReadable, true);
        jsonField(out, "classEntryPresent", r.classEntryPresent, true);
        jsonField(out, "classIndexPresent", r.classIndexPresent, true);
        jsonField(out, "semanticRenameNeeded", r.semanticRenameNeeded, true);
        jsonField(out, "referenceCompared", r.referenceCompared, true);
        jsonField(out, "fatal", r.fatal, true);
        jsonArray(out, "imports", r.imports, true);
        jsonArray(out, "methods", r.methods, true);
        jsonArray(out, "constructors", r.constructors, true);
        jsonArray(out, "fields", r.fields, true);
        jsonArray(out, "enumConstants", r.enumConstants, true);
        jsonArray(out, "semanticFacts", r.semanticFacts, true);
        jsonArray(out, "findings", r.findings, true);
        jsonArray(out, "referenceDifferences", r.referenceDifferences, true);
        jsonArray(out, "returnValueLines", r.returnValueLines.stream().map(String::valueOf).toList(), true);
        out.append("  \"enumMappings\": ").append(stringMapJson(r.enumMappings)).append(",\n");
        out.append("  \"classIndexFacts\": ").append(stringMapJson(r.classIndexFacts)).append("\n");
        out.append("}\n");
        return out.toString();
    }

    private static String fileMarkdown(FileReport r) {
        StringBuilder out = new StringBuilder();
        out.append("# File deobfuscation verification\n\n");
        out.append("## Result\n\n");
        out.append("- Status: `").append(r.status).append("`\n");
        out.append("- Source: `").append(r.source).append("`\n");
        out.append("- Binary name: `").append(r.binaryName).append("`\n");
        out.append("- Kind: `").append(r.kind).append("`\n");
        out.append("- Decompiler marker: `").append(r.decompiler.isBlank() ? "not found" : r.decompiler).append("`\n");
        out.append("- Exact JAR class entry: `").append(r.classEntryPresent).append("`\n");
        out.append("- BytecodeIndex class entry: `").append(r.classIndexPresent).append("`\n");
        out.append("- Semantic rename needed by conservative heuristic: `").append(r.semanticRenameNeeded).append("`\n");
        out.append("- Runtime execution: **not performed**\n\n");
        out.append("## Recovered semantic facts\n\n");
        if (r.semanticFacts.isEmpty()) out.append("- No supported semantic fact was recovered.\n");
        else for (String fact : r.semanticFacts) out.append("- ").append(fact).append('\n');
        if (!r.enumMappings.isEmpty()) {
            out.append("\n### Numeric mapping\n\n| Number | Constant |\n|---:|---|\n");
            r.enumMappings.forEach((number, constant) -> out.append('|').append(number).append('|').append(constant).append("|\n"));
        }
        out.append("\n## Reference comparison\n\n");
        if (!r.referenceCompared) out.append("No reference file supplied.\n");
        else if (r.referenceDifferences.isEmpty()) out.append("Raw/readable supported declarations matched.\n");
        else for (String difference : r.referenceDifferences) out.append("- ").append(difference).append('\n');
        out.append("\n## Boundaries\n\n");
        out.append("- A matching class entry proves only archive identity, not runtime reachability.\n");
        out.append("- `return this.value` is a source fact; its caller semantics are not inferred beyond the reported method.\n");
        out.append("- No obfuscated identifier is renamed without an exact evidence-backed mapping.\n");
        out.append("- Generated report is not a claim of original-client behavioral equivalence.\n");
        return out.toString();
    }

    private static String reportPath(Path path) {
        try {
            Path root = Path.of("").toRealPath();
            return portable(root.relativize(path.toAbsolutePath().normalize()));
        } catch (Exception e) {
            return "<external-input>";
        }
    }

    private static void jsonField(StringBuilder out, String key, String value, boolean comma) {
        out.append("  \"").append(jsonEscape(key)).append("\": ");
        out.append(value == null ? "null" : "\"" + jsonEscape(value) + "\"");
        if (comma) out.append(',');
        out.append('\n');
    }

    private static void jsonField(StringBuilder out, String key, int value, boolean comma) {
        out.append("  \"").append(jsonEscape(key)).append("\": ").append(value);
        if (comma) out.append(',');
        out.append('\n');
    }

    private static void jsonField(StringBuilder out, String key, boolean value, boolean comma) {
        out.append("  \"").append(jsonEscape(key)).append("\": ").append(value);
        if (comma) out.append(',');
        out.append('\n');
    }

    private static void jsonArray(StringBuilder out, String key, List<String> values, boolean comma) {
        out.append("  \"").append(jsonEscape(key)).append("\": [");
        for (int i = 0; i < values.size(); i++) {
            if (i > 0) out.append(", ");
            out.append(values.get(i) == null ? "null" : "\"" + jsonEscape(values.get(i)) + "\"");
        }
        out.append(']');
        if (comma) out.append(',');
        out.append('\n');
    }

    private static String stringMapJson(Map<String, String> values) {
        StringBuilder out = new StringBuilder("{");
        boolean first = true;
        for (Map.Entry<String, String> entry : new TreeMap<>(values).entrySet()) {
            if (!first) out.append(", ");
            first = false;
            out.append('"').append(jsonEscape(entry.getKey())).append("\":");
            out.append(entry.getValue() == null ? "null" : '"' + jsonEscape(entry.getValue()) + '"');
        }
        return out.append('}').toString();
    }

    private static String jsonEscape(String value) {
        StringBuilder out = new StringBuilder(value.length() + 8);
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            switch (c) {
                case '\\' -> out.append("\\\\");
                case '"' -> out.append("\\\"");
                case '\n' -> out.append("\\n");
                case '\r' -> out.append("\\r");
                case '\t' -> out.append("\\t");
                default -> {
                    if (c < 0x20) out.append(String.format(Locale.ROOT, "\\u%04x", (int) c));
                    else out.append(c);
                }
            }
        }
        return out.toString();
    }

    private static void writeString(Path path, String value) throws IOException {
        Files.createDirectories(path.toAbsolutePath().normalize().getParent());
        Files.writeString(path, value, StandardCharsets.UTF_8);
    }

    private static int indexAssets(Path root, Path output) throws IOException {
        List<Map<String, String>> rows = new ArrayList<>();
        Files.walkFileTree(root, new SimpleFileVisitor<>() {
            @Override public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                String relative = portable(root.relativize(file));
                String lower = relative.toLowerCase(Locale.ROOT);
                if (lower.endsWith(".png") || lower.endsWith(".jpg") || lower.endsWith(".jpeg")
                        || lower.endsWith(".ttf") || lower.endsWith(".json") || lower.endsWith(".imgsrc")
                        || lower.endsWith(".ogg") || lower.endsWith(".js") || lower.endsWith(".css")
                        || lower.endsWith(".frag") || lower.endsWith(".vert") || lower.endsWith(".glsl")) {
                    Map<String, String> row = new LinkedHashMap<>();
                    row.put("path", relative);
                    row.put("extension", extension(relative));
                    row.put("bytes", Long.toString(Files.size(file)));
                    row.put("sha256", sha256(file));
                    row.put("ownerStatus", "UNRESOLVED_UNLESS_REFERENCED");
                    rows.add(row);
                }
                return FileVisitResult.CONTINUE;
            }
        });
        rows.sort(Comparator.comparing(row -> row.get("path")));
        writeCsv(output, rows, List.of("path", "extension", "bytes", "sha256", "ownerStatus"));
        return rows.size();
    }

    private static String extension(String path) {
        int dot = path.lastIndexOf('.');
        return dot < 0 ? "" : path.substring(dot + 1).toLowerCase(Locale.ROOT);
    }

    private static void writeCsv(Path path, List<Map<String, String>> rows, List<String> columns) throws IOException {
        Files.createDirectories(path.toAbsolutePath().normalize().getParent());
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
            writer.write(String.join(",", columns));
            writer.newLine();
            for (Map<String, String> row : rows) {
                for (int i = 0; i < columns.size(); i++) {
                    if (i > 0) writer.write(',');
                    writer.write(csvEscape(row.getOrDefault(columns.get(i), "")));
                }
                writer.newLine();
            }
        }
    }

    private static String csvEscape(String value) {
        if (value == null) return "";
        if (value.indexOf(',') < 0 && value.indexOf('"') < 0 && value.indexOf('\n') < 0 && value.indexOf('\r') < 0) return value;
        return '"' + value.replace("\"", "\"\"") + '"';
    }

    private static List<Map<String, String>> readCsv(Path path) throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String headerLine = reader.readLine();
            if (headerLine == null) return List.of();
            List<String> headers = parseCsvRecord(headerLine, reader);
            List<Map<String, String>> rows = new ArrayList<>();
            String line;
            while ((line = reader.readLine()) != null) {
                List<String> values = parseCsvRecord(line, reader);
                if (values.size() == 1 && values.get(0).isEmpty()) continue;
                require(values.size() == headers.size(), "CSV column count mismatch in " + path + ": " + values.size() + " != " + headers.size());
                Map<String, String> row = new LinkedHashMap<>();
                for (int i = 0; i < headers.size(); i++) row.put(headers.get(i), values.get(i));
                rows.add(row);
            }
            return rows;
        }
    }

    private static List<String> parseCsvRecord(String firstLine, BufferedReader reader) throws IOException {
        StringBuilder record = new StringBuilder(firstLine);
        while (!csvComplete(record)) {
            String next = reader.readLine();
            if (next == null) throw new IOException("unterminated CSV quoted field");
            record.append('\n').append(next);
        }
        List<String> result = new ArrayList<>();
        StringBuilder cell = new StringBuilder();
        boolean quoted = false;
        for (int i = 0; i < record.length(); i++) {
            char c = record.charAt(i);
            if (quoted) {
                if (c == '"') {
                    if (i + 1 < record.length() && record.charAt(i + 1) == '"') {
                        cell.append('"');
                        i++;
                    } else {
                        quoted = false;
                    }
                } else {
                    cell.append(c);
                }
            } else if (c == '"' && cell.length() == 0) {
                quoted = true;
            } else if (c == ',') {
                result.add(cell.toString());
                cell.setLength(0);
            } else {
                cell.append(c);
            }
        }
        require(!quoted, "unterminated CSV quote");
        result.add(cell.toString());
        return result;
    }

    private static Set<String> normalizedMethodNames(List<String> methods) {
        Set<String> result = new TreeSet<>();
        for (String method : methods) {
            // CFR may emit owner-qualified compiler bridge names in one
            // decompilation and omit them in another. They are representation
            // differences, not a semantic API mismatch for this report.
            if (method.contains("_") && method.matches("[A-Za-z0-9_$]+_[A-Za-z0-9_$]+")) {
                result.add(method.substring(method.lastIndexOf('_') + 1));
            } else {
                result.add(method);
            }
        }
        return result;
    }

    private static boolean csvComplete(CharSequence text) {
        boolean quoted = false;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) != '"') continue;
            if (quoted && i + 1 < text.length() && text.charAt(i + 1) == '"') {
                i++;
            } else {
                quoted = !quoted;
            }
        }
        return !quoted;
    }

    private static int runFullAudit(Path project, Options o) throws Exception {
        Path jar = requireRegularFile(o.jar, "original JAR");
        Path sourceRoot = o.sourceRoot.toRealPath();
        Path apolloRoot = o.apolloRoot.toRealPath();
        Path registry = requireRegularFile(o.registry, "Apollo registry");
        require(Files.isDirectory(sourceRoot), "source root is not a directory: " + sourceRoot);
        require(Files.isDirectory(apolloRoot), "Apollo root is not a directory: " + apolloRoot);
        try (RunLock ignored = acquireRunLock(project)) {
            Path output = prepareAuditOutput(project, o.output, jar, sourceRoot, apolloRoot, registry, o.assetRoot);
            RunContext context = new RunContext(project, output, jar, sourceRoot, apolloRoot, registry, o.assetRoot);
            writeRunManifest(context, "STARTED");
            try {
            runExtractionPipeline(context);
            buildDossiers(context);
            writeRunManifest(context, "PASSED");
            writeCompletionMarker(context);
            System.out.println("Full deobfuscation audit written to " + portable(context.projectPath(output)));
            System.out.println("modules=" + context.moduleCount + " options=" + context.optionCount
                    + " findings=" + context.findings.size() + " stages=" + context.stagesRun.size());
            return context.fatalFindings == 0 ? 0 : 1;
            } catch (Exception e) {
                context.findings.add("FATAL: " + e.getMessage());
                Files.deleteIfExists(context.output.resolve("audit-complete.json"));
                writeRunManifest(context, "FAILED");
                throw e;
            }
        }
    }

    private static final class RunContext {
        final Path project;
        final Path output;
        final Path jar;
        final Path sourceRoot;
        final Path apolloRoot;
        final Path registry;
        final Path assetRoot;
        final Path stages;
        final Path artifacts;
        final String runId;
        final List<StageResult> stagesRun = new ArrayList<>();
        final List<String> findings = new ArrayList<>();
        final Map<String, Path> artifactPaths = new LinkedHashMap<>();
        int moduleCount;
        int optionCount;
        int fatalFindings;

        RunContext(Path project, Path output, Path jar, Path sourceRoot, Path apolloRoot, Path registry, Path assetRoot) throws IOException {
            this.project = project;
            this.output = output;
            this.jar = jar;
            this.sourceRoot = sourceRoot;
            this.apolloRoot = apolloRoot;
            this.registry = registry;
            this.assetRoot = assetRoot == null ? null : assetRoot.toRealPath();
            this.stages = output.resolve("stages");
            this.artifacts = output.resolve("artifacts");
            Files.createDirectories(stages);
            Files.createDirectories(artifacts);
            this.runId = sha256(jar).substring(0, 16) + "-" + sha256(registry).substring(0, 12);
        }

        Path stage(String name) throws IOException {
            Path path = stages.resolve(name);
            Files.createDirectories(path);
            return path;
        }

        Path artifact(String name) throws IOException {
            Path path = artifacts.resolve(name);
            Files.createDirectories(path);
            return path;
        }

        Path projectPath(Path path) {
            Path absolute = path.toAbsolutePath().normalize();
            try {
                return project.relativize(absolute);
            } catch (IllegalArgumentException e) {
                return Path.of("<external-input>");
            }
        }
    }

    private static final class StageResult {
        final String name;
        final List<String> command;
        final int exitCode;
        final String log;
        final boolean passed;
        final boolean partial;

        StageResult(String name, List<String> command, int exitCode, String log, boolean passed, boolean partial) {
            this.name = name;
            this.command = List.copyOf(command);
            this.exitCode = exitCode;
            this.log = log;
            this.passed = passed;
            this.partial = partial;
        }
    }

    private static void runExtractionPipeline(RunContext c) throws Exception {
        Path moduleSource = c.apolloRoot.resolve("mods/impl");
        Path moduleRegistry = c.registry;
        Path moduleCsv = c.stage("module-inventory").resolve("module-options.csv");
        Path moduleJson = c.stage("module-inventory").resolve("module-options.json");
        runStage(c, "module-inventory", "1200m", List.of(
                "tools/module-inventory/ModuleInventory.java", "--source-root", arg(c.project, moduleSource),
                "--registry", arg(c.project, moduleRegistry), "--csv", arg(c.project, moduleCsv),
                "--json", arg(c.project, moduleJson)));
        c.artifactPaths.put("module-options.csv", moduleCsv);
        c.artifactPaths.put("module-options.json", moduleJson);

        Path bytecode = c.stage("bytecode-index");
        runStage(c, "bytecode-index", "2G", List.of(
                "tools/deobfuscation/BytecodeIndex.java", "--jar", arg(c.project, c.jar),
                "--output", arg(c.project, bytecode), "--summary", arg(c.project, bytecode.resolve("summary.json"))));
        c.artifactPaths.put("bytecode", bytecode);

        Path traceDir = c.stage("native-module-trace");
        Path nativeJson = traceDir.resolve("native-module-traces.json");
        Path nativeCsv = traceDir.resolve("native-module-traces.csv");
        runStage(c, "native-module-trace", "1200m", List.of(
                "tools/deobfuscation/NativeModuleTrace.java", "--source-root", arg(c.project, c.sourceRoot),
                "--options-csv", arg(c.project, moduleCsv), "--json", arg(c.project, nativeJson),
                "--csv", arg(c.project, nativeCsv)));
        c.artifactPaths.put("native-module-traces.csv", nativeCsv);
        c.artifactPaths.put("native-module-traces.json", nativeJson);

        Path behaviorStage = c.stage("module-behavior");
        runStage(c, "module-behavior", "2G", List.of(
                "tools/deobfuscation/ModuleBehaviorIndex.java", "--source-root", arg(c.project, c.sourceRoot),
                "--module-traces", arg(c.project, nativeCsv), "--bytecode-dir", arg(c.project, bytecode),
                "--output", arg(c.project, behaviorStage)));
        c.artifactPaths.put("module-behavior", behaviorStage);

        Path annotations = c.stage("class-annotations");
        runStage(c, "class-annotations", "1200m", List.of(
                "tools/deobfuscation/ClassAnnotationIndex.java", "--jar", arg(c.project, c.jar),
                "--output", arg(c.project, annotations)));
        c.artifactPaths.put("class-annotations", annotations);


        Path lambdaStage = c.stage("lambda-links");
        runStage(c, "lambda-links", "1200m", List.of(
                "tools/deobfuscation/LambdaLinks.java", "--bytecode-dir", arg(c.project, bytecode),
                "--module-traces", arg(c.project, nativeCsv), "--output", arg(c.project, lambdaStage)));
        c.artifactPaths.put("lambda-links", lambdaStage);

        Path coreLinks = c.stage("deobfuscation-links-core");
        runStage(c, "deobfuscation-links-core", "1200m", List.of(
                "tools/deobfuscation/LinkEvidence.java", "--bytecode-dir", arg(c.project, bytecode),
                "--module-traces", arg(c.project, nativeCsv), "--symbols", "docs/deobfuscation/core-system-symbols.csv",
                "--output", arg(c.project, coreLinks)));
        c.artifactPaths.put("deobfuscation-links", coreLinks);

        Path eventLinks = c.stage("deobfuscation-links-events");
        runStage(c, "deobfuscation-links-events", "1200m", List.of(
                "tools/deobfuscation/LinkEvidence.java", "--bytecode-dir", arg(c.project, bytecode),
                "--module-traces", arg(c.project, nativeCsv), "--symbols", "docs/deobfuscation/event-system-symbols.csv",
                "--output", arg(c.project, eventLinks)));
        c.artifactPaths.put("deobfuscation-event-links", eventLinks);

        Path resourceLinks = c.stage("event-resource-links");
        runStage(c, "event-resource-links", "1200m", List.of(
                "tools/deobfuscation/EventResourceLinks.java", "--bytecode-dir", arg(c.project, bytecode),
                "--annotation-dir", arg(c.project, annotations), "--lambda-sites",
                arg(c.project, lambdaStage.resolve("invokedynamic-sites.csv")), "--output", arg(c.project, resourceLinks)));
        c.artifactPaths.put("event-resource-links", resourceLinks);

        Path hudStage = c.stage("hud-offsets");
        runStage(c, "hud-offsets", "1200m", List.of(
                "tools/deobfuscation/HudOffsetIndex.java", "--source-root", arg(c.project, c.sourceRoot),
                "--module-traces", arg(c.project, nativeCsv), "--output", arg(c.project, hudStage)));
        c.artifactPaths.put("hud-offsets", hudStage);

        Path registration = c.stage("event-registration-flow");
        runStage(c, "event-registration-flow", "1500m", List.of(
                "tools/deobfuscation/EventRegistrationFlow.java", "--jar", arg(c.project, c.jar),
                "--bytecode-dir", arg(c.project, bytecode), "--lambda-sites",
                arg(c.project, lambdaStage.resolve("invokedynamic-sites.csv")), "--output", arg(c.project, registration)));
        c.artifactPaths.put("event-registration-flow", registration);

        validatePipelineArtifacts(c, moduleCsv, nativeCsv, bytecode, annotations, behaviorStage,
                lambdaStage, coreLinks, eventLinks, resourceLinks, hudStage, registration);

        copyArtifact(c, "module-options.csv", moduleCsv);
        copyArtifact(c, "module-options.json", moduleJson);
        copyArtifact(c, "native-module-traces", traceDir);
        copyArtifact(c, "module-behavior", behaviorStage);
        copyArtifact(c, "class-annotations", annotations);
        copyArtifact(c, "lambda-links", lambdaStage);
        copyArtifact(c, "deobfuscation-links", coreLinks);
        copyArtifact(c, "deobfuscation-event-links", eventLinks);
        copyArtifact(c, "event-resource-links", resourceLinks);
        copyArtifact(c, "hud-offsets", hudStage);
        copyArtifact(c, "event-registration-flow", registration);
        if (c.assetRoot != null && Files.isDirectory(c.assetRoot)) {
            Path assetOutput = c.artifacts.resolve("assets.csv");
            int count = indexAssets(c.assetRoot, assetOutput);
            c.findings.add("Asset index contains " + count + " supported resource files.");
            c.artifactPaths.put("assets.csv", assetOutput);
        }
    }

    private static void validatePipelineArtifacts(RunContext c, Path moduleCsv, Path nativeCsv, Path bytecode,
                                                   Path annotations, Path behaviorStage, Path lambdaStage,
                                                   Path coreLinks, Path eventLinks, Path resourceLinks, Path hudStage,
                                                   Path registration) throws IOException {
        requireCsvHeader(moduleCsv, "moduleId", "node", "source");
        requireCsvHeader(nativeCsv, "moduleId", "status", "candidateClass", "source");
        for (String file : List.of("classes.csv", "methods.csv", "fields.csv", "references.csv", "bootstrap-linkage.csv"))
            requireCsvHeader(bytecode.resolve(file));
        for (String file : List.of("coverage.csv", "annotations.csv", "annotation-values.csv"))
            requireCsvHeader(annotations.resolve(file));
        requireCsvHeader(behaviorStage.resolve("module-behavior.csv"), "moduleId", "status", "runtimeProof");
        requireCsvHeader(behaviorStage.resolve("method-facts.csv"), "moduleId", "method", "categories");
        requireCsvHeader(behaviorStage.resolve("reference-facts.csv"), "moduleId", "targetOwner", "categories");
        requireCsvHeader(behaviorStage.resolve("source-facts.csv"), "moduleId", "category", "token");
        requireCsvHeader(lambdaStage.resolve("invokedynamic-sites.csv"));
        requireCsvHeader(coreLinks.resolve("module-coverage.csv"), "moduleId", "behavioralReviewCompleted");
        requireCsvHeader(eventLinks.resolve("core-system-links.csv"));
        for (String file : List.of("events.csv", "resource-methods.csv", "reference-sites.csv", "callback-handles.csv"))
            requireCsvHeader(resourceLinks.resolve(file));
        requireCsvHeader(hudStage.resolve("module-coverage.csv"), "moduleId", "status");
        requireCsvHeader(hudStage.resolve("source-coverage.csv"), "source", "status");
        requireCsvHeader(registration.resolve("registration-sites.csv"));
        c.findings.add("All required stage artifacts and headers validated.");
    }

    private static void requireCsvHeader(Path path, String... requiredColumns) throws IOException {
        require(Files.isRegularFile(path, LinkOption.NOFOLLOW_LINKS), "missing required stage artifact: " + path);
        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line = reader.readLine();
            require(line != null && !line.isBlank(), "empty CSV artifact: " + path);
            Set<String> columns = new LinkedHashSet<>(parseCsvRecord(line, reader));
            for (String column : requiredColumns) require(columns.contains(column), "missing CSV column " + column + " in " + path);
        }
    }

    private static String arg(Path project, Path path) {
        Path absolute = path.toAbsolutePath().normalize();
        return absolute.startsWith(project) ? portable(project.relativize(absolute)) : absolute.toString();
    }

    private static void runStage(RunContext c, String name, String heap, List<String> toolArgs) throws Exception {
        runStage(c, name, heap, toolArgs, false);
    }

    private static void runStage(RunContext c, String name, String heap, List<String> toolArgs,
                                 boolean allowPartial) throws Exception {
        List<String> command = new ArrayList<>();
        command.add(javaExecutable().toString());
        command.add("-Xmx" + heap);
        command.add("-D" + AUDIT_OUTPUT_PROPERTY + "=" + c.output.toAbsolutePath().normalize());
        command.addAll(toolArgs);
        Path log = c.stage("logs").resolve(name + ".log");
        Files.createDirectories(log.getParent());
        ProcessBuilder builder = new ProcessBuilder(command).directory(c.project.toFile()).redirectErrorStream(true).redirectOutput(log.toFile());
        Process process = builder.start();
        int exit = process.waitFor();
        boolean partial = exit == 1;
        boolean passed = exit == 0 || allowPartial && partial;
        c.stagesRun.add(new StageResult(name, command, exit, portable(c.projectPath(log)), passed, partial));
        if (partial && passed) c.findings.add("Stage " + name + " completed with partial coverage; see its report and coverage CSV.");
        if (!passed) throw new IOException("stage " + name + " failed with exit code " + exit + "; see " + log);
    }

    private static Path javaExecutable() {
        String executable = System.getProperty("os.name", "").toLowerCase(Locale.ROOT).contains("win") ? "java.exe" : "java";
        return Path.of(System.getProperty("java.home"), "bin", executable);
    }

    private static void copyArtifact(RunContext c, String name, Path source) throws IOException {
        Path target = c.artifacts.resolve(name);
        if (Files.isDirectory(source)) copyTree(source, target);
        else {
            Files.createDirectories(target.getParent());
            Files.copy(source, target);
        }
    }

    private static void copyTree(Path source, Path target) throws IOException {
        Files.walkFileTree(source, new SimpleFileVisitor<>() {
            @Override public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) throws IOException {
                Files.createDirectories(target.resolve(source.relativize(dir)));
                return FileVisitResult.CONTINUE;
            }

            @Override public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                Files.copy(file, target.resolve(source.relativize(file)));
                return FileVisitResult.CONTINUE;
            }
        });
    }

    private static void buildDossiers(RunContext c) throws IOException {
        Path options = requiredArtifact(c, "module-options.csv");
        Path nativeTrace = requiredArtifact(c, "native-module-traces.csv");
        List<Map<String, String>> optionRows = readCsv(options);
        List<Map<String, String>> nativeRows = readCsv(nativeTrace);
        List<Map<String, String>> coverageRows = readOptionalCsv(c.artifactPaths.get("deobfuscation-links"), "module-coverage.csv");
        List<Map<String, String>> hudRows = readOptionalCsv(c.artifactPaths.get("hud-offsets"), "module-coverage.csv");
        List<Map<String, String>> sourceCoverage = readOptionalCsv(c.artifactPaths.get("hud-offsets"), "source-coverage.csv");
        List<Map<String, String>> behaviorRows = readOptionalCsv(c.artifactPaths.get("module-behavior"), "module-behavior.csv");

        Map<String, List<Map<String, String>>> byOptions = group(optionRows, "moduleId");
        Map<String, List<Map<String, String>>> byNative = group(nativeRows, "moduleId");
        Map<String, List<Map<String, String>>> byCoverage = group(coverageRows, "moduleId");
        Map<String, List<Map<String, String>>> byHud = group(hudRows, "moduleId");
        Map<String, List<Map<String, String>>> byBehavior = group(behaviorRows, "moduleId");
        TreeSet<String> modules = new TreeSet<>();
        modules.addAll(byOptions.keySet());
        modules.addAll(byNative.keySet());
        modules.addAll(byCoverage.keySet());
        modules.addAll(byHud.keySet());
        modules.addAll(byBehavior.keySet());
        modules.remove("");
        c.moduleCount = modules.size();
        c.optionCount = optionRows.size();

        List<Map<String, String>> summaryRows = new ArrayList<>();
        List<Map<String, String>> unresolvedRows = new ArrayList<>();
        for (String module : modules) {
            List<Map<String, String>> moduleOptions = byOptions.getOrDefault(module, List.of());
            List<Map<String, String>> moduleNative = byNative.getOrDefault(module, List.of());
            List<Map<String, String>> moduleCoverage = byCoverage.getOrDefault(module, List.of());
            List<Map<String, String>> moduleHud = byHud.getOrDefault(module, List.of());
            List<Map<String, String>> moduleBehavior = byBehavior.getOrDefault(module, List.of());
            ModuleDossier dossier = dossier(module, moduleOptions, moduleNative, moduleCoverage, moduleHud, moduleBehavior, sourceCoverage);
            Path moduleDir = c.output.resolve("modules").resolve(safeName(module));
            Files.createDirectories(moduleDir);
            writeString(moduleDir.resolve("module.json"), dossier.json());
            writeString(moduleDir.resolve("module.md"), dossier.markdown());
            writeCsv(moduleDir.resolve("options.csv"), moduleOptions, stableColumns(moduleOptions,
                    List.of("moduleId", "node", "field", "type", "optionKind", "defaultExpression", "minExpression", "maxExpression", "notifyClient", "source", "line")));
            writeCsv(moduleDir.resolve("evidence.csv"), dossier.evidenceRows, List.of("moduleId", "evidenceType", "status", "owner", "source", "detail"));
            writeCsv(moduleDir.resolve("unresolved.csv"), dossier.unresolvedRows, List.of("moduleId", "kind", "status", "detail"));
            writeString(moduleDir.resolve("next-task.json"), dossier.taskJson());
            summaryRows.add(dossier.summaryRow);
            unresolvedRows.addAll(dossier.unresolvedRows);
        }
        writeCsv(c.output.resolve("reports/module-summary.csv"), summaryRows,
                List.of("moduleId", "status", "optionCount", "nativeRows", "registryConstructorSites", "hudRows",
                        "behaviorStatus", "behaviorCategories", "behaviorMethodCount", "behaviorReferenceCount",
                        "behaviorSourceFactCount", "runtimeProof", "unresolvedCount"));
        writeCsv(c.output.resolve("reports/unresolved.csv"), unresolvedRows, List.of("moduleId", "kind", "status", "detail"));
        writeCsv(c.output.resolve("reports/source-coverage.csv"), sourceCoverage,
                stableColumns(sourceCoverage, List.of("source", "status", "parseErrors", "classes", "methods")));
        writeCsv(c.output.resolve("reports/behavior-summary.csv"), behaviorRows,
                stableColumns(behaviorRows, List.of("moduleId", "owner", "methodCount", "codedMethodCount", "referenceCount", "sourceFactCount", "categories", "status", "runtimeProof")));
        validateCrossArtifacts(c, modules, optionRows, nativeRows, coverageRows, hudRows, behaviorRows);
        writeString(c.output.resolve("reports/audit-summary.json"), auditSummaryJson(c, modules, optionRows, nativeRows, coverageRows, hudRows));
        writeString(c.output.resolve("reports/audit-summary.md"), auditSummaryMarkdown(c, modules, optionRows, nativeRows, coverageRows, hudRows));
        writeString(c.output.resolve("review-queue/README.md"), reviewQueueReadme());
    }

    private static Path requiredArtifact(RunContext c, String key) throws IOException {
        Path path = c.artifactPaths.get(key);
        require(path != null && Files.isRegularFile(path), "missing artifact: " + key);
        return path;
    }

    private static List<Map<String, String>> readOptionalCsv(Path dir, String file) throws IOException {
        if (dir == null) return List.of();
        Path path = dir.resolve(file);
        return Files.isRegularFile(path) ? readCsv(path) : List.of();
    }

    private static Map<String, List<Map<String, String>>> group(List<Map<String, String>> rows, String column) {
        Map<String, List<Map<String, String>>> result = new TreeMap<>();
        for (Map<String, String> row : rows) result.computeIfAbsent(row.getOrDefault(column, ""), ignored -> new ArrayList<>()).add(row);
        return result;
    }

    private static List<String> stableColumns(List<Map<String, String>> rows, List<String> preferred) {
        LinkedHashSet<String> result = new LinkedHashSet<>();
        for (String column : preferred) for (Map<String, String> row : rows) if (row.containsKey(column)) result.add(column);
        TreeSet<String> remaining = new TreeSet<>();
        for (Map<String, String> row : rows) remaining.addAll(row.keySet());
        remaining.removeAll(result);
        result.addAll(remaining);
        return new ArrayList<>(result);
    }

    private static String safeName(String value) {
        String safe = value.replaceAll("[^A-Za-z0-9_.-]", "_");
        if (safe.isBlank() || safe.equals(".") || safe.equals("..")) safe = "unnamed";
        return safe + "-" + shortHash(value);
    }

    private static String shortHash(String value) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(value.getBytes(StandardCharsets.UTF_8));
            StringBuilder out = new StringBuilder(12);
            for (int i = 0; i < 6; i++) out.append(String.format(Locale.ROOT, "%02x", digest[i]));
            return out.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("JDK does not provide SHA-256", e);
        }
    }

    private static long longValue(String value) {
        if (value == null || value.isBlank()) return 0;
        try { return Long.parseLong(value); }
        catch (NumberFormatException ignored) { return 0; }
    }

    private static String first(Map<String, String> row, String... keys) {
        for (String key : keys) if (row.containsKey(key)) return row.getOrDefault(key, "");
        return "";
    }

    private static final class ModuleDossier {
        final String moduleId;
        final List<Map<String, String>> evidenceRows = new ArrayList<>();
        final List<Map<String, String>> unresolvedRows = new ArrayList<>();
        final Map<String, String> summaryRow = new LinkedHashMap<>();
        int optionCount;
        String status;
        String nativeOwner = "";
        String source = "";
        long registrySites;
        int hudCount;
        int behaviorMethodCount;
        int behaviorReferenceCount;
        int behaviorSourceFactCount;
        String behaviorStatus = "NO_BEHAVIOR_INDEX";
        String behaviorCategories = "";

        ModuleDossier(String moduleId) { this.moduleId = moduleId; }

        String json() {
            StringBuilder out = new StringBuilder("{\n");
            jsonField(out, "schema", SCHEMA, true);
            jsonField(out, "moduleId", moduleId, true);
            jsonField(out, "status", status, true);
            jsonField(out, "apolloOptionCount", optionCount, true);
            jsonField(out, "nativeOwner", nativeOwner, true);
            jsonField(out, "source", source, true);
            jsonField(out, "registryConstructorSites", (int) registrySites, true);
            jsonField(out, "hudEvidenceRows", hudCount, true);
            jsonField(out, "behaviorMethodCount", behaviorMethodCount, true);
            jsonField(out, "behaviorReferenceCount", behaviorReferenceCount, true);
            jsonField(out, "behaviorSourceFactCount", behaviorSourceFactCount, true);
            jsonField(out, "behaviorStatus", behaviorStatus, true);
            jsonField(out, "behaviorCategories", behaviorCategories, true);
            jsonField(out, "runtimeProof", false, true);
            out.append("  \"evidence\": ").append(rowsJson(evidenceRows)).append(",\n");
            out.append("  \"unresolved\": ").append(rowsJson(unresolvedRows)).append("\n}\n");
            return out.toString();
        }

        String taskJson() {
            List<String> questions = new ArrayList<>();
            for (Map<String, String> row : unresolvedRows) questions.add(row.getOrDefault("detail", ""));
            StringBuilder out = new StringBuilder("{\n");
            jsonField(out, "schema", "deobfuscation-review-task-v1", true);
            jsonField(out, "taskId", safeName(moduleId) + "-review-001", true);
            jsonField(out, "moduleId", moduleId, true);
            jsonField(out, "goal", "Resolve the highest-value evidence gaps without inventing runtime behavior.", true);
            jsonArray(out, "questions", questions, true);
            jsonArray(out, "forbiddenClaims", List.of("Static constructor is not runtime activation.",
                    "A lambda handle is not callback execution.", "Missing data must remain unresolved."), true);
            jsonField(out, "requiredProofLevel", "SOURCE_OR_BYTECODE_WITH_EXACT_EVIDENCE", true);
            jsonField(out, "runtimeProof", false, false);
            out.append("}\n");
            return out.toString();
        }

        String markdown() {
            StringBuilder out = new StringBuilder("# Module dossier: ").append(moduleId).append("\n\n");
            out.append("## Status\n\n`").append(status).append("`\n\n");
            out.append("- Apollo option declarations: ").append(optionCount).append("\n");
            out.append("- Native owner: `").append(nativeOwner).append("`\n");
            out.append("- Source: `").append(source).append("`\n");
            out.append("- Registry constructor sites: ").append(registrySites).append("\n");
            out.append("- HUD evidence rows: ").append(hudCount).append("\n");
            out.append("- Behavior methods: ").append(behaviorMethodCount).append("\n");
            out.append("- Behavior references: ").append(behaviorReferenceCount).append("\n");
            out.append("- Behavior source facts: ").append(behaviorSourceFactCount).append("\n");
            out.append("- Behavior status: `").append(behaviorStatus).append("`\n");
            out.append("- Behavior categories: `").append(behaviorCategories).append("`\n");
            out.append("- Runtime proof: **false**\n\n");
            out.append("## Evidence\n\n");
            if (evidenceRows.isEmpty()) out.append("No joined evidence rows were available.\n");
            else for (Map<String, String> row : evidenceRows) out.append("- **").append(row.get("evidenceType")).append("**: ")
                    .append(row.get("detail")).append("\n");
            out.append("\n## Unresolved\n\n");
            if (unresolvedRows.isEmpty()) out.append("No unresolved row was generated by the current schemas. This does not prove complete behavior.\n");
            else for (Map<String, String> row : unresolvedRows) out.append("- **").append(row.get("kind")).append("**: ").append(row.get("detail")).append("\n");
            out.append("\n## Boundaries\n\n");
            out.append("- This dossier is static evidence, not execution of the original client.\n");
            out.append("- Runtime activation, virtual dispatch, provider availability and framebuffer equivalence remain separate gates.\n");
            return out.toString();
        }

        Map<String, String> summary() {
            summaryRow.put("moduleId", moduleId);
            summaryRow.put("status", status);
            summaryRow.put("optionCount", Integer.toString(optionCount));
            summaryRow.put("nativeRows", Integer.toString(evidenceRows.stream().filter(r -> r.get("evidenceType").startsWith("NATIVE")).toList().size()));
            summaryRow.put("registryConstructorSites", Long.toString(registrySites));
            summaryRow.put("hudRows", Integer.toString(hudCount));
            summaryRow.put("behaviorStatus", behaviorStatus);
            summaryRow.put("behaviorCategories", behaviorCategories);
            summaryRow.put("behaviorMethodCount", Integer.toString(behaviorMethodCount));
            summaryRow.put("behaviorReferenceCount", Integer.toString(behaviorReferenceCount));
            summaryRow.put("behaviorSourceFactCount", Integer.toString(behaviorSourceFactCount));
            summaryRow.put("runtimeProof", "false");
            summaryRow.put("unresolvedCount", Integer.toString(unresolvedRows.size()));
            return summaryRow;
        }
    }

    private static ModuleDossier dossier(String module, List<Map<String, String>> options,
                                         List<Map<String, String>> nativeRows,
                                         List<Map<String, String>> coverage,
                                         List<Map<String, String>> hudRows,
                                         List<Map<String, String>> behaviorRows,
                                         List<Map<String, String>> sourceCoverage) {
        ModuleDossier d = new ModuleDossier(module);
        d.optionCount = options.size();
        d.hudCount = hudRows.size();
        for (Map<String, String> row : options) {
            if (row.getOrDefault("defaultExpression", "").isBlank()) {
                d.unresolvedRows.add(unresolved(module, "MISSING_DEFAULT_EXPRESSION", "SOURCE_FACT",
                        "Option " + row.getOrDefault("node", "") + " has no explicit default expression at "
                                + row.getOrDefault("source", "") + ":" + row.getOrDefault("line", "")));
            }
        }
        for (Map<String, String> row : nativeRows) {
            String rowOwner = first(row, "candidateClass", "nativeOwner");
            String rowSource = first(row, "source");
            if (d.nativeOwner.isBlank()) d.nativeOwner = rowOwner;
            if (d.source.isBlank()) d.source = rowSource;
            String status = first(row, "status", "traceStatus");
            d.evidenceRows.add(evidence(module, "NATIVE_TRACE", status, rowOwner, rowSource,
                    "Native trace row status=" + status + "; runtime ownership remains false."));
            if (status.contains("UNMATCHED") || status.contains("AMBIGUOUS") || status.contains("FAILED")) {
                d.unresolvedRows.add(unresolved(module, "NATIVE_OWNER", status,
                        "Native owner could not be promoted to a unique runtime owner."));
            }
        }
        for (Map<String, String> row : coverage) {
            if (d.nativeOwner.isBlank()) d.nativeOwner = first(row, "candidateOwner", "candidateClass");
            if (d.source.isBlank()) d.source = first(row, "source");
            long registry = longValue(first(row, "registryConstructorSites"));
            d.registrySites += registry;
            d.evidenceRows.add(evidence(module, "REGISTRY_CONSTRUCTOR", first(row, "evidence", "syntaxStatus"),
                    first(row, "candidateOwner", "candidateClass"), first(row, "source"),
                    "Exact constructor-site count=" + registry + "; this is static construction evidence only."));
            if (registry == 0) d.unresolvedRows.add(unresolved(module, "REGISTRY_ACTIVATION", "STATIC_ONLY",
                    "No exact registry constructor site was present in this coverage row."));
        }
        for (Map<String, String> row : hudRows) {
            String status = first(row, "status", "candidateStatus");
            d.evidenceRows.add(evidence(module, "HUD_EVIDENCE", status, first(row, "candidateClass"), first(row, "source"),
                    "HUD index status=" + status + "; numeric/source facts are not a runtime placement proof."));
            if (status.contains("NO_PLACEMENT") || status.contains("NO_NATIVE")) {
                d.unresolvedRows.add(unresolved(module, "HUD_PLACEMENT", status,
                        "No placement fact was found by the bounded source index."));
            }
        }
        for (Map<String, String> row : behaviorRows) {
            d.behaviorMethodCount += (int) longValue(row.getOrDefault("methodCount", "0"));
            d.behaviorReferenceCount += (int) longValue(row.getOrDefault("referenceCount", "0"));
            d.behaviorSourceFactCount += (int) longValue(row.getOrDefault("sourceFactCount", "0"));
            d.behaviorStatus = first(row, "status");
            d.behaviorCategories = first(row, "categories");
            d.evidenceRows.add(evidence(module, "BEHAVIOR_INDEX", d.behaviorStatus,
                    first(row, "owner"), first(row, "source"),
                    "Method facts=" + d.behaviorMethodCount + ", references=" + d.behaviorReferenceCount
                            + ", source facts=" + d.behaviorSourceFactCount + "; categories are static candidates only."));
            if (d.behaviorStatus.equals("NO_BYTECODE_METHODS")) {
                d.unresolvedRows.add(unresolved(module, "BEHAVIOR_METHODS", d.behaviorStatus,
                        "Native owner had no exact method rows in BytecodeIndex."));
            }
            if (d.behaviorCategories.isBlank()) {
                d.unresolvedRows.add(unresolved(module, "BEHAVIOR_CATEGORIES", "NO_CANDIDATE_CATEGORY",
                        "No conservative lifecycle/render/input/config/network/resource category was inferred."));
            }
        }
        if (d.nativeOwner == null) d.nativeOwner = "";
        if (d.source == null) d.source = "";
        if (d.optionCount > 0) d.status = "SOURCE_DECLARED";
        if (!d.nativeOwner.isBlank()) d.status = "NATIVE_CANDIDATE";
        if (nativeRows.stream().anyMatch(row -> first(row, "status", "traceStatus").contains("AMBIGUOUS"))) d.status = "AMBIGUOUS_NATIVE_CANDIDATE";
        if (nativeRows.stream().anyMatch(row -> first(row, "status", "traceStatus").contains("UNMATCHED"))) d.status = "UNMATCHED_NATIVE_CANDIDATE";
        if (d.registrySites > 0 && !d.status.startsWith("AMBIGUOUS") && !d.status.startsWith("UNMATCHED")) d.status = "REGISTRY_LINKED";
        if (!d.evidenceRows.isEmpty() && d.status.equals("REGISTRY_LINKED")) d.status = "STATIC_REVIEW_PARTIAL";
        if (d.optionCount == 0 && d.nativeOwner.isBlank()) d.status = "UNMATCHED_OR_UNINDEXED";
        d.evidenceRows.add(evidence(module, "RUNTIME_PROOF_BOUNDARY", "FALSE", d.nativeOwner, d.source,
                "Static audit never promotes this module to runtime ownership or execution."));
        d.summary();
        return d;
    }

    private static Map<String, String> evidence(String module, String type, String status, String owner, String source, String detail) {
        Map<String, String> row = new LinkedHashMap<>();
        row.put("moduleId", module);
        row.put("evidenceType", type);
        row.put("status", status == null ? "" : status);
        row.put("owner", owner == null ? "" : owner);
        row.put("source", source == null ? "" : source);
        row.put("detail", detail);
        return row;
    }

    private static Map<String, String> unresolved(String module, String kind, String status, String detail) {
        Map<String, String> row = new LinkedHashMap<>();
        row.put("moduleId", module);
        row.put("kind", kind);
        row.put("status", status);
        row.put("detail", detail);
        return row;
    }

    private static String rowsJson(List<Map<String, String>> rows) {
        StringBuilder out = new StringBuilder("[");
        for (int i = 0; i < rows.size(); i++) {
            if (i > 0) out.append(",");
            out.append("{");
            boolean first = true;
            for (Map.Entry<String, String> entry : new TreeMap<>(rows.get(i)).entrySet()) {
                if (!first) out.append(",");
                first = false;
                out.append('"').append(jsonEscape(entry.getKey())).append("\":");
                out.append('"').append(jsonEscape(entry.getValue())).append('"');
            }
            out.append("}");
        }
        return out.append(']').toString();
    }

    private static void validateCrossArtifacts(RunContext c, Set<String> modules,
                                               List<Map<String, String>> options,
                                               List<Map<String, String>> nativeRows,
                                               List<Map<String, String>> coverage,
                                               List<Map<String, String>> hudRows,
                                               List<Map<String, String>> behaviorRows) throws IOException {
        Set<String> optionIds = ids(options, "moduleId");
        Set<String> nativeIds = ids(nativeRows, "moduleId");
        Set<String> coverageIds = ids(coverage, "moduleId");
        Set<String> hudIds = ids(hudRows, "moduleId");
        if (optionIds.size() != options.stream().map(row -> row.getOrDefault("moduleId", "")).filter(s -> !s.isBlank()).distinct().count()) {
            c.fatalFindings++;
            c.findings.add("FATAL: duplicate/blank module IDs in option inventory.");
        }
        if (!modules.containsAll(optionIds)) {
            c.fatalFindings++;
            c.findings.add("FATAL: module dossier set lost an option-inventory module.");
        }
        if (modules.size() == 92) c.findings.add("Baseline module count is 92.");
        else c.findings.add("Module count is " + modules.size() + "; baseline 92 was not asserted as a hard requirement.");
        if (options.size() == 1270) c.findings.add("Baseline Apollo option count is 1270.");
        else c.findings.add("Apollo option count is " + options.size() + "; baseline 1270 was not asserted as a hard requirement.");
        Set<String> unmatched = new TreeSet<>(modules);
        unmatched.removeAll(nativeIds);
        if (!unmatched.isEmpty()) c.findings.add("Modules without native trace rows: " + String.join(", ", unmatched));
        if (!coverageIds.isEmpty()) c.findings.add("Registry coverage contains " + coverageIds.size() + " module IDs.");
        if (!hudIds.isEmpty()) c.findings.add("HUD offset coverage contains " + hudIds.size() + " module IDs.");
        if (!behaviorRows.isEmpty()) c.findings.add("ModuleBehaviorIndex produced " + behaviorRows.size() + " owner rows.");
        long behaviorRuntime = behaviorRows.stream().filter(row -> "true".equalsIgnoreCase(row.getOrDefault("runtimeProof", "false"))).count();
        if (behaviorRuntime > 0) {
            c.fatalFindings++;
            c.findings.add("FATAL: behavior index claimed runtime proof.");
        }
        long falseRuntime = coverage.stream().filter(row -> "false".equalsIgnoreCase(row.getOrDefault("behavioralReviewCompleted", "false"))).count();
        if (falseRuntime == coverage.size()) c.findings.add("All registry coverage rows retain behavioralReviewCompleted=false.");
        else {
            c.fatalFindings++;
            c.findings.add("FATAL: a coverage row claimed behavioral completion; static audit will not accept it.");
        }
        writeCsv(c.output.resolve("reports/validation-findings.csv"), c.findings.stream()
                .map(f -> Map.of("severity", f.startsWith("FATAL:") ? "FATAL" : "INFO", "finding", f)).toList(), List.of("severity", "finding"));
    }

    private static Set<String> ids(List<Map<String, String>> rows, String column) {
        Set<String> ids = new TreeSet<>();
        for (Map<String, String> row : rows) {
            String id = row.getOrDefault(column, "");
            if (!id.isBlank()) ids.add(id);
        }
        return ids;
    }

    private static String auditSummaryJson(RunContext c, Set<String> modules,
                                           List<Map<String, String>> options,
                                           List<Map<String, String>> nativeRows,
                                           List<Map<String, String>> coverage,
                                           List<Map<String, String>> hudRows) throws IOException {
        StringBuilder out = new StringBuilder("{\n");
        jsonField(out, "schema", SCHEMA, true);
        jsonField(out, "tool", TOOL, true);
        jsonField(out, "runId", c.runId, true);
        jsonField(out, "jarSha256", sha256(c.jar), true);
        jsonField(out, "sourceRoot", portable(c.projectPath(c.sourceRoot)), true);
        jsonField(out, "moduleCount", modules.size(), true);
        jsonField(out, "optionCount", options.size(), true);
        jsonField(out, "nativeTraceRows", nativeRows.size(), true);
        jsonField(out, "registryCoverageRows", coverage.size(), true);
        jsonField(out, "hudCoverageRows", hudRows.size(), true);
        jsonField(out, "runtimeProof", false, true);
        jsonField(out, "fatalFindings", c.fatalFindings, true);
        jsonField(out, "javaVersion", System.getProperty("java.version", "unknown"), true);
        out.append("  \"stages\": [\n");
        for (int i = 0; i < c.stagesRun.size(); i++) {
            StageResult stage = c.stagesRun.get(i);
            out.append("    {");
            out.append("\"name\":\"").append(jsonEscape(stage.name)).append("\",");
            out.append("\"exitCode\":").append(stage.exitCode).append(',');
            out.append("\"passed\":").append(stage.passed).append(',');
            out.append("\"partial\":").append(stage.partial).append(',');
            out.append("\"log\":\"").append(jsonEscape(stage.log)).append("\"}");
            if (i + 1 < c.stagesRun.size()) out.append(',');
            out.append('\n');
        }
        out.append("  ],\n");
        out.append("  \"findings\": ").append(stringListJson(c.findings)).append("\n");
        out.append("}\n");
        return out.toString();
    }

    private static String auditSummaryMarkdown(RunContext c, Set<String> modules,
                                               List<Map<String, String>> options,
                                               List<Map<String, String>> nativeRows,
                                               List<Map<String, String>> coverage,
                                               List<Map<String, String>> hudRows) {
        StringBuilder out = new StringBuilder("# Deobfuscation audit\n\n");
        out.append("- Run ID: `").append(c.runId).append("`\n");
        out.append("- Original JAR SHA-256: `").append(sha256Unchecked(c.jar)).append("`\n");
        out.append("- Modules: ").append(modules.size()).append("\n");
        out.append("- Apollo options: ").append(options.size()).append("\n");
        out.append("- Native trace rows: ").append(nativeRows.size()).append("\n");
        out.append("- Registry coverage rows: ").append(coverage.size()).append("\n");
        out.append("- HUD coverage rows: ").append(hudRows.size()).append("\n");
        out.append("- Runtime proof: **false by design**\n");
        out.append("- Fatal findings: ").append(c.fatalFindings).append("\n\n");
        out.append("## Stages\n\n| Stage | Exit | Status | Log |\n|---|---:|---|---|\n");
        for (StageResult stage : c.stagesRun) out.append('|').append(stage.name).append('|').append(stage.exitCode).append('|')
                .append(stage.partial ? "PARTIAL" : stage.passed ? "PASS" : "FAIL").append('|').append(stage.log).append("|\n");
        out.append("\n## Interpretation\n\n");
        out.append("The audit joins source and bytecode evidence but does not execute the original client. A constructor, lambda handle, annotation or static registration row is not runtime activation.\n\n");
        out.append("## Findings\n\n");
        for (String finding : c.findings) out.append("- ").append(finding).append('\n');
        return out.toString();
    }

    private static String sha256Unchecked(Path path) {
        try { return sha256(path); }
        catch (IOException e) { return "unavailable"; }
    }

    private static String stringListJson(List<String> values) {
        StringBuilder out = new StringBuilder("[");
        for (int i = 0; i < values.size(); i++) {
            if (i > 0) out.append(',');
            out.append('"').append(jsonEscape(values.get(i))).append('"');
        }
        return out.append(']').toString();
    }

    private static void writeRunManifest(RunContext c, String status) throws IOException {
        StringBuilder out = new StringBuilder("{\n");
        jsonField(out, "schema", SCHEMA, true);
        jsonField(out, "tool", TOOL, true);
        jsonField(out, "status", status, true);
        jsonField(out, "runId", c.runId, true);
        jsonField(out, "jar", portable(c.projectPath(c.jar)), true);
        jsonField(out, "jarSha256", sha256(c.jar), true);
        jsonField(out, "sourceRoot", portable(c.projectPath(c.sourceRoot)), true);
        jsonField(out, "registry", portable(c.projectPath(c.registry)), true);
        jsonField(out, "javaVersion", System.getProperty("java.version", "unknown"), true);
        jsonField(out, "runtimeProof", false, true);
        jsonField(out, "moduleCount", c.moduleCount, true);
        jsonField(out, "optionCount", c.optionCount, true);
        jsonField(out, "fatalFindings", c.fatalFindings, true);
        out.append("  \"stages\": [\n");
        for (int i = 0; i < c.stagesRun.size(); i++) {
            StageResult stage = c.stagesRun.get(i);
            out.append("    {\"name\":\"").append(jsonEscape(stage.name)).append("\",\"exitCode\":")
                    .append(stage.exitCode).append(",\"passed\":").append(stage.passed)
                    .append(",\"partial\":").append(stage.partial)
                    .append(",\"log\":\"").append(jsonEscape(stage.log)).append("\"}");
            if (i + 1 < c.stagesRun.size()) out.append(',');
            out.append('\n');
        }
        out.append("  ],\n");
        out.append("  \"findings\": ").append(stringListJson(c.findings)).append("\n}\n");
        writeString(c.output.resolve("run-manifest.json"), out.toString());
    }

    private static String reviewQueueReadme() {
        return "# Review queue\n\n"
                + "Each module task is evidence-bounded. The worker must return structured claims\n"
                + "with exact source/bytecode evidence. Static evidence cannot set `runtimeProof`\n"
                + "to true. Missing, ambiguous and unresolved paths must remain unresolved.\n\n"
                + "`modules/<module>/next-task.json` is the initial task for that module.\n";
    }

    private static void writeCompletionMarker(RunContext c) throws IOException {
        Path marker = c.output.resolve("audit-complete.json");
        Path temporary = c.output.resolve(".audit-complete.json.tmp");
        Files.deleteIfExists(temporary);
        StringBuilder out = new StringBuilder("{\n");
        jsonField(out, "schema", SCHEMA, true);
        jsonField(out, "tool", TOOL, true);
        jsonField(out, "status", "PASSED", true);
        jsonField(out, "runId", c.runId, true);
        jsonField(out, "runtimeProof", false, false);
        out.append("}\n");
        Files.writeString(temporary, out.toString(), StandardCharsets.UTF_8, StandardOpenOption.CREATE_NEW,
                StandardOpenOption.WRITE);
        try {
            try {
                Files.move(temporary, marker, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (java.nio.file.AtomicMoveNotSupportedException e) {
                Files.move(temporary, marker, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            Files.deleteIfExists(temporary);
        }
    }

    private static void selfTest() throws Exception {
        Path root = Files.createTempDirectory("deobfuscation-audit-self-test");
        try {
            Path sourceRoot = root.resolve("source");
            Path raw = sourceRoot.resolve("raw/com/example/Direction.java");
            Path readable = sourceRoot.resolve("readable/com/example/Direction.java");
            Files.createDirectories(raw.getParent());
            Files.createDirectories(readable.getParent());
            String rawText = "/* Decompiled with CFR 0.152. */\n"
                    + "package com.example;\n"
                    + "public enum Direction { NORTH(3), SOUTH(4);\n"
                    + " private final int value;\n"
                    + " private Direction(int value) { this.value = value; }\n"
                    + " public int getNumber() { return this.value; }\n"
                    + " public static Direction forNumber(int n) { switch (n) { case 3: return NORTH; case 4: return SOUTH; } return null; }\n"
                    + "}\n";
            String readableText = rawText.replace("private Direction", "Direction");
            Files.writeString(raw, rawText, StandardCharsets.UTF_8);
            Files.writeString(readable, readableText, StandardCharsets.UTF_8);
            FileReport report = inspectFile(raw, sourceRoot.resolve("raw"), readable, null, null);
            check(report.status.equals("SOURCE_AND_REFERENCE_MATCHED") || report.status.equals("SOURCE_ANALYZED_REFERENCE_DIFFERENCES"), "file status: " + report.status + " fatal=" + report.fatal);
            check(report.binaryName.equals("com.example.Direction"), "binary name");
            check(report.enumConstants.size() == 2, "enum constants");
            check(report.enumMappings.size() == 2, "switch mapping");
            check(report.returnValueLines.size() == 1, "return this.value evidence");
            check(report.braceBalanced, "brace balance");
            Path output = root.resolve("report");
            writeFileReport(output, report);
            check(Files.isRegularFile(output.resolve("file-report.json")), "file report written");
            check(Files.readString(output.resolve("file-report.json")).contains("return"), "file report content");

            Path assets = root.resolve("assets");
            Files.createDirectories(assets);
            Files.writeString(assets.resolve("sample.imgsrc"), "fixture", StandardCharsets.UTF_8);
            Path assetCsv = root.resolve("assets.csv");
            check(indexAssets(assets, assetCsv) == 1, "asset index");
            check(readCsv(assetCsv).size() == 1, "asset csv");

            Path bad = sourceRoot.resolve("bad.java");
            Files.writeString(bad, "class Bad {", StandardCharsets.UTF_8);
            FileReport badReport = inspectFile(bad, sourceRoot, null, null, null);
            check(badReport.fatal && badReport.status.equals("INVALID_SOURCE"), "invalid source rejection");
            boolean overlapRejected = false;
            try { prepareOutput(root, root.resolve("source/out"), sourceRoot); }
            catch (IllegalArgumentException expected) { overlapRejected = true; }
            check(overlapRejected, "output/input overlap rejection");
            Path canonicalBytecode = root.resolve("build/deobfuscation/bytecode");
            Path canonicalDocs = root.resolve("docs/generated");
            Files.createDirectories(canonicalBytecode);
            Files.createDirectories(canonicalDocs);
            Files.writeString(canonicalBytecode.resolve("sentinel.txt"), "canonical-bytecode", StandardCharsets.UTF_8);
            Files.writeString(canonicalDocs.resolve("sentinel.txt"), "canonical-docs", StandardCharsets.UTF_8);
            Path auditOutput = root.resolve(AUDIT_OUTPUT_ROOT).resolve("rerun");
            prepareAuditOutput(root, auditOutput);
            Files.writeString(auditOutput.resolve("stale.txt"), "stale", StandardCharsets.UTF_8);
            prepareAuditOutput(root, auditOutput);
            check(!Files.exists(auditOutput.resolve("stale.txt")), "rerun clears only run output");
            check(Files.readString(canonicalBytecode.resolve("sentinel.txt")).equals("canonical-bytecode"), "canonical bytecode preserved");
            check(Files.readString(canonicalDocs.resolve("sentinel.txt")).equals("canonical-docs"), "canonical generated docs preserved");
            boolean lockRejected = false;
            try (RunLock first = acquireRunLock(root)) {
                try (RunLock ignored = acquireRunLock(root)) {
                    throw new AssertionError("second audit lock unexpectedly acquired");
                }
            } catch (IllegalArgumentException expected) {
                lockRejected = true;
            }
            check(lockRejected, "concurrent audit lock rejected");
            System.out.println("DeobfuscationAudit self-test: PASS (16 assertions)");
        } finally {
            deleteRecursively(root);
        }
    }

    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError("self-test failed: " + message);
    }
}
