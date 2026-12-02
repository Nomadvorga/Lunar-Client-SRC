package lunardeobf;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import org.objectweb.asm.tree.ClassNode;

/**
 * The automatic loop: rename, decompile, recompile, compare with the original, keep what matches.
 * Every decompiler in turn gets the units the previous ones could not reproduce.
 */
final class Pipeline implements AutoCloseable {
    /** Bump when the mapping or comparison rules change, so old ledgers are not trusted. */
    static final String FORMAT = "13";

    final Config config;
    final Consumer<String> out;
    JarIndex index;
    Mapping mapping;
    /**
     * Runs what follows a compilation. Its threads are made as needed: a step that waits for a
     * further compilation must never hold up the step that this compilation's result goes through,
     * as it can on a pool of fixed size.
     */
    private final java.util.concurrent.ExecutorService stages = java.util.concurrent.Executors.newCachedThreadPool(task -> {
        Thread thread = new Thread(task, "deobf-stage");
        thread.setDaemon(true);
        return thread;
    });
    /**
     * Compares and refines the compiled units. A fixed number of plain threads: refining waits for
     * further compilations, and the common pool gives up ("Thread limit exceeded replacing blocked
     * worker") when too many of its threads wait at once.
     */
    private final java.util.concurrent.ExecutorService evaluations = java.util.concurrent.Executors.newFixedThreadPool(
            Math.max(2, Runtime.getRuntime().availableProcessors() - 1), task -> {
                Thread thread = new Thread(task, "deobf-evaluate");
                thread.setDaemon(true);
                return thread;
            });
    /** Original names of the classes whose bridges a subclass repeats. */
    private final Set<String> withoutBridges = new TreeSet<>();
    /** Units that saw those classes without their bridges. */
    private final Set<String> headerBuilt = new java.util.HashSet<>();
    /** Units that saw nested classes of other units with other flags: the JAR that shows them so. */
    private final Map<String, Path> seenJars = new HashMap<>();
    Ledger ledger;
    List<Jdk> jdks;
    boolean lax;
    String fingerprint;
    /** Unit name (renamed top-level class) to the original names of its classes. */
    final Map<String, List<String>> units = new TreeMap<>();
    final List<Path> classpathFirst = new ArrayList<>();
    final List<Path> classpathRest = new ArrayList<>();
    final Set<String> unresolvedDeps = new TreeSet<>();
    private final Map<Integer, CompilePool> pools = new HashMap<>();
    private final Map<String, String> originalOf = new HashMap<>();
    private Hierarchy hierarchy;
    private final LambdaCasts lambdaCasts = new LambdaCasts(this::classFile);
    private InferredTypes inferredTypes;

    private synchronized InferredTypes inferredTypes() {
        if (inferredTypes == null) {
            inferredTypes = new InferredTypes(compileClasspath());
        }
        return inferredTypes;
    }
    private BufferedWriter attempts;

    Pipeline(Config config, Consumer<String> out) {
        this.config = config;
        this.out = out;
    }

    Path ledgerFile() {
        return config.work.resolve("ledger.tsv");
    }

    Path remappedJar() {
        return config.work.resolve("renamed.jar");
    }

    /** Stand-ins for the classes no library provides. */
    Path stubsJar() {
        return config.work.resolve("stubs.jar");
    }

    /** Library classes with the members the JAR uses but the library on the classpath lacks: {@link LibraryMembers}. */
    Path membersJar() {
        return config.work.resolve("members.jar");
    }

    Path mappingFile() {
        return config.work.resolve("mapping.tiny");
    }

    Path sourceDir(String decompiler) {
        return config.work.resolve("src").resolve(decompiler);
    }

    Path sourceFile(String decompiler, String unit) {
        return sourceDir(decompiler).resolve(unit + ".java");
    }

    // ------------------------------------------------------------ preparation

    void prepare(boolean refreshDeps) throws IOException {
        config.requireJar();
        Files.createDirectories(config.work);
        long start = System.currentTimeMillis();
        index = JarIndex.load(config.jar);
        Names names = new Names(config.obfPattern);
        Mapping.Hints hints = config.readableNames ? AutoNames.derive(index, names) : Mapping.Hints.NONE;
        String jarHash = sha256(config.jar);
        mapping = Mapping.build(index, names, hints, externals(names, jarHash));
        lax = index.methodsWithExceptions == 0;
        fingerprint = jarHash + "/" + config.obfPattern + "/" + (config.readableNames ? "readable" : "plain")
                + "/" + FORMAT;
        for (String name : index.classes.keySet()) {
            units.computeIfAbsent(mapping.mapClass(index.topLevelOf(name)), k -> new ArrayList<>()).add(name);
            originalOf.put(mapping.mapClass(name), name);
        }
        findHeaderBuilds();
        Path state = config.work.resolve("state.txt");
        boolean current = Files.isRegularFile(state) && Files.isRegularFile(remappedJar())
                && Files.readString(state, StandardCharsets.UTF_8).trim().equals(fingerprint);
        if (!current) {
            deleteTree(config.work.resolve("src"));
            deleteTree(config.work.resolve("out"));
            JarRemapper.writeJar(JarRemapper.remapAll(index, mapping), remappedJar());
            Map<String, byte[]> headers = new TreeMap<>();
            for (String name : withoutBridges) {
                headers.put(mapping.mapClass(name), JarRemapper.withoutBridges(JarRemapper.remapClass(index.bytes(name), mapping, true)));
            }
            JarRemapper.writeJar(headers, headersJar());
            mapping.save(mappingFile());
            Files.writeString(state, fingerprint + "\n", StandardCharsets.UTF_8);
        }
        findSeenFlags(!current);
        ledger = Ledger.load(ledgerFile());
        if (!ledger.fingerprint.equals(fingerprint)) {
            ledger = new Ledger();
            ledger.fingerprint = fingerprint;
            Files.deleteIfExists(config.work.resolve("attempts.tsv"));
        }
        ledger.entries.keySet().retainAll(units.keySet());
        for (Map.Entry<String, List<String>> unit : units.entrySet()) {
            Ledger.Entry entry = ledger.entries.computeIfAbsent(unit.getKey(), k -> new Ledger.Entry());
            entry.unit = unit.getKey();
            entry.original = index.topLevelOf(unit.getValue().get(0));
            entry.classes = unit.getValue().size();
            entry.release = index.get(entry.original).version - 44;
        }
        jdks = Jdk.discover(config.jdkHomes, config.toolDir.resolve("jdks"));
        prepareClasspath(refreshDeps);
        List<Path> libraries = new ArrayList<>(classpathFirst);
        libraries.addAll(classpathRest);
        unresolvedDeps.addAll(Deps.literals(index, libraries));
        if (!unresolvedDeps.isEmpty()) {
            if (!current || refreshDeps || !Files.isRegularFile(stubsJar())) {
                Stubs.write(index, mapping, unresolvedDeps, stubsJar());
            }
            classpathRest.add(stubsJar());
        }
        if (!current || refreshDeps || !Files.isRegularFile(membersJar())) {
            List<Path> known = new ArrayList<>(classpathFirst);
            known.addAll(classpathRest);
            int patched = LibraryMembers.write(index, mapping, known, membersJar());
            if (patched > 0) {
                out.accept("  " + patched + " library classes lack members the JAR uses; copies with them are in " + membersJar().getFileName());
            }
        }
        try (java.util.zip.ZipFile members = new java.util.zip.ZipFile(membersJar().toFile())) {
            if (members.size() > 0) {
                classpathFirst.add(0, membersJar());
            }
        }
        hierarchy = new Hierarchy(name -> {
            String original = originalOf.get(name);
            if (original == null) {
                return null;
            }
            JarIndex.Info info = index.get(original);
            List<String> parents = new ArrayList<>();
            if (info.superName != null) {
                parents.add(mapping.mapClass(info.superName));
            }
            for (String implemented : info.interfaces) {
                parents.add(mapping.mapClass(implemented));
            }
            return parents.toArray(new String[0]);
        }, libraries());
        out.accept(String.format("Indexed %,d classes in %,d source units; renamed %,d classes, %,d fields, %,d methods (%.1fs)",
                index.classes.size(), units.size(), mapping.classes.size(), mapping.fields.size(),
                mapping.methods.size(), (System.currentTimeMillis() - start) / 1000.0));
    }

    /**
     * Obfuscated classes the JAR mentions but does not contain, from a list kept beside the results:
     * finding them means reading every class.
     */
    private Set<String> externals(Names names, String jarHash) throws IOException {
        Path cache = config.work.resolve("externals.txt");
        String key = jarHash + "/" + config.obfPattern + "/" + FORMAT;
        if (Files.isRegularFile(cache)) {
            List<String> lines = Files.readAllLines(cache, StandardCharsets.UTF_8);
            if (!lines.isEmpty() && lines.get(0).equals(key)) {
                return new TreeSet<>(lines.subList(1, lines.size()));
            }
        }
        Set<String> externals = new TreeSet<>();
        for (String name : Deps.referenced(index)) {
            if (index.contains(name) || name.startsWith("[")) {
                continue;
            }
            for (String part : name.split("[/$]")) {
                if (names.isObf(part)) {
                    externals.add(name);
                    break;
                }
            }
        }
        List<String> lines = new ArrayList<>(List.of(key));
        lines.addAll(externals);
        Files.write(cache, lines, StandardCharsets.UTF_8);
        return externals;
    }

    private void prepareClasspath(boolean refresh) throws IOException {
        Path cache = config.work.resolve("classpath.txt");
        if (!refresh && Files.isRegularFile(cache)) {
            boolean valid = true;
            for (String line : Files.readAllLines(cache, StandardCharsets.UTF_8)) {
                String[] parts = line.split("\t", 2);
                if (parts.length < 2) {
                    continue;
                }
                switch (parts[0]) {
                    case "first" -> classpathFirst.add(Path.of(parts[1]));
                    case "jar" -> classpathRest.add(Path.of(parts[1]));
                    case "missing" -> unresolvedDeps.add(parts[1]);
                    default -> { }
                }
            }
            for (Path jar : classpathFirst) {
                valid &= Files.isRegularFile(jar);
            }
            for (Path jar : classpathRest) {
                valid &= Files.isRegularFile(jar);
            }
            if (valid) {
                return;
            }
            classpathFirst.clear();
            classpathRest.clear();
            unresolvedDeps.clear();
        }
        out.accept("Looking for the libraries the JAR was compiled against...");
        Deps.Scan scan = Deps.scan(index);
        Deps.Resolved resolved = new Deps.Resolved(scan);
        Deps.cover(scan, config.classpath, resolved);
        if (!resolved.unresolved.isEmpty() || resolved.first.isEmpty() && !scan.staleAnnotations.isEmpty()) {
            List<Path> downloaded = Deps.download(resolved.unresolved,
                    resolved.first.isEmpty() && !scan.staleAnnotations.isEmpty(), config, out);
            Deps.cover(scan, downloaded, resolved);
        }
        if (!resolved.unresolved.isEmpty() || resolved.first.isEmpty() && !scan.staleAnnotations.isEmpty()) {
            Deps.cover(scan, Deps.localJars(config, out), resolved);
        }
        classpathFirst.addAll(resolved.first);
        classpathRest.addAll(resolved.jars);
        unresolvedDeps.addAll(resolved.unresolved);
        List<String> lines = new ArrayList<>();
        classpathFirst.forEach(p -> lines.add("first\t" + p.toAbsolutePath()));
        classpathRest.forEach(p -> lines.add("jar\t" + p.toAbsolutePath()));
        unresolvedDeps.forEach(name -> lines.add("missing\t" + name));
        Files.write(cache, lines, StandardCharsets.UTF_8);
        out.accept(String.format("  %d of %d outside classes found in %d libraries%s",
                scan.missing.size() - unresolvedDeps.size(), scan.missing.size(), classpathRest.size(),
                unresolvedDeps.isEmpty() ? "" : "; still missing: " + String.join(", ", Deps.summarise(unresolvedDeps))));
    }

    /**
     * Finds the units that were compiled against header JARs. Such a JAR has no bridge methods, so
     * javac wrote the bridges of an inherited method again into the subclass: a bridge that calls
     * the superclass, where a superclass has that very bridge already.
     */
    private void findHeaderBuilds() {
        for (JarIndex.Info info : index.classes.values()) {
            for (JarIndex.Member m : info.methods) {
                if (m.inheritedTargetName == null) {
                    continue;
                }
                JarIndex.Info above = index.get(info.superName);
                for (int depth = 0; above != null && depth < 64; depth++, above = index.get(above.superName)) {
                    JarIndex.Member same = above.method(m.name, m.desc);
                    if (same != null && (same.bridgeTargetName != null || same.inheritedTargetName != null)) {
                        withoutBridges.add(above.name);
                        headerBuilt.add(mapping.mapClass(index.topLevelOf(info.name)));
                        break;
                    }
                }
            }
        }
    }

    /** Classes as a header JAR shows them, for the units in {@link #headerBuilt}. */
    private Path headersJar() {
        return config.work.resolve("headers.jar");
    }

    /**
     * Finds the units that saw a nested class of another unit with other flags than its outer
     * class states, and writes for each such view a JAR that shows the classes that way. javac
     * copies the flags from the outer class it compiles against into the InnerClasses attribute;
     * a header JAR calls an enum final whose constants have bodies, where javac itself does not.
     */
    private void findSeenFlags(boolean write) throws IOException {
        // What each class's InnerClasses attribute says: {inner name, outer name or null, flags}.
        Map<String, List<Object[]>> entries = new java.util.concurrent.ConcurrentHashMap<>();
        index.classes.keySet().parallelStream().forEach(name -> {
            List<Object[]> found = new ArrayList<>();
            new org.objectweb.asm.ClassReader(index.bytes(name)).accept(new org.objectweb.asm.ClassVisitor(org.objectweb.asm.Opcodes.ASM9) {
                @Override
                public void visitInnerClass(String inner, String outer, String simple, int access) {
                    found.add(new Object[] {inner, outer, access});
                }
            }, org.objectweb.asm.ClassReader.SKIP_CODE | org.objectweb.asm.ClassReader.SKIP_DEBUG | org.objectweb.asm.ClassReader.SKIP_FRAMES);
            if (!found.isEmpty()) {
                entries.put(name, found);
            }
        });
        Map<String, Integer> stated = new HashMap<>();
        for (Map.Entry<String, List<Object[]>> e : entries.entrySet()) {
            for (Object[] entry : e.getValue()) {
                if (e.getKey().equals(entry[1])) {
                    stated.put((String) entry[0], (Integer) entry[2]);
                }
            }
        }
        // Per unit: outer class to its nested classes' flags as the unit saw them.
        Map<String, Map<String, Map<String, Integer>>> seen = new TreeMap<>();
        for (Map.Entry<String, List<Object[]>> e : new TreeMap<>(entries).entrySet()) {
            String top = index.topLevelOf(e.getKey());
            for (Object[] entry : e.getValue()) {
                String inner = (String) entry[0];
                Integer flags = stated.get(inner);
                if (entry[1] != null && flags != null && !flags.equals(entry[2]) && index.get((String) entry[1]) != null
                        && !index.topLevelOf(inner).equals(top)) {
                    seen.computeIfAbsent(mapping.mapClass(top), k -> new TreeMap<>())
                            .computeIfAbsent((String) entry[1], k -> new TreeMap<>()).put(mapping.mapClass(inner), (Integer) entry[2]);
                }
            }
        }
        Set<String> written = new java.util.HashSet<>();
        for (Map.Entry<String, Map<String, Map<String, Integer>>> e : seen.entrySet()) {
            boolean headers = headerBuilt.contains(e.getKey());
            String view = (headers ? "headers " : "") + e.getValue();
            Path jar = config.work.resolve("seen").resolve(Integer.toHexString(view.hashCode()) + ".jar");
            seenJars.put(e.getKey(), jar);
            if (!written.add(view) || !write && Files.isRegularFile(jar)) {
                continue;
            }
            Map<String, byte[]> content = new TreeMap<>();
            if (headers) {
                for (String name : withoutBridges) {
                    content.put(mapping.mapClass(name), JarRemapper.withoutBridges(JarRemapper.remapClass(index.bytes(name), mapping, true)));
                }
            }
            for (Map.Entry<String, Map<String, Integer>> outer : e.getValue().entrySet()) {
                String name = mapping.mapClass(outer.getKey());
                byte[] bytes = content.get(name);
                content.put(name, JarRemapper.withInnerFlags(
                        bytes != null ? bytes : JarRemapper.remapClass(index.bytes(outer.getKey()), mapping, true), outer.getValue()));
            }
            JarRemapper.writeJar(content, jar);
        }
    }

    private CompletableFuture<CompilePool.Outcome> submit(String unit, Jdk jdk, int release, Path source, Path outDir) throws IOException {
        Path seen = seenJars.get(unit);
        Path ahead = seen != null ? seen : headerBuilt.contains(unit) ? headersJar() : null;
        CompletableFuture<CompilePool.Outcome> plain = onLaterPlatform(unit, jdk, release, source, outDir, ahead,
                pool(jdk).submit(platform(unit, jdk, release), source, outDir, ahead));
        Map<String, Integer> members = orphans(unit);
        return members.isEmpty() ? plain : plain.thenComposeAsync(outcome -> outcome.ok
                ? withOrphans(unit, jdk, release, source, outDir, ahead, members, outcome) : CompletableFuture.completedFuture(outcome), stages);
    }

    /** Said in the ledger beside the allowances: the unit verifies against the platform classes of its compiler, not of its release. */
    static final String LATER_PLATFORM = "platform-api";

    /**
     * Units built for an old release on a newer JDK without {@code --release}: their code names
     * members of the platform that the release's own API does not have, {@code Class.getModule()}
     * in a class file of release 8, or the newer of two return types, {@code ByteBuffer.flip()}.
     */
    private final Set<String> laterPlatform = java.util.concurrent.ConcurrentHashMap.newKeySet();

    /** The release as the worker is told it: negative for source and target level alone, the platform classes being the compiler's own. */
    private int platform(String unit, Jdk jdk, int release) {
        return jdk.feature >= 9 && release < jdk.feature && laterPlatform.contains(unit) ? -release : release;
    }

    /** A source the release's API has names missing for is compiled once more against the compiler's own platform, which stays when it leaves fewer errors. */
    private CompletableFuture<CompilePool.Outcome> onLaterPlatform(String unit, Jdk jdk, int release, Path source, Path outDir, Path ahead,
            CompletableFuture<CompilePool.Outcome> plain) {
        if (jdk.feature < 9 || release >= jdk.feature || laterPlatform.contains(unit)) {
            return plain;
        }
        return plain.thenComposeAsync(outcome -> {
            boolean missing = false;
            for (String[] diagnostic : outcome.diagnostics) {
                missing |= diagnostic[0].startsWith("compiler.err.cant.resolve") || diagnostic[0].equals("compiler.err.doesnt.exist");
            }
            if (outcome.ok || !missing) {
                return CompletableFuture.completedFuture(outcome);
            }
            try {
                return pool(jdk).submit(-release, source, outDir, ahead).thenApply(own -> {
                    if (own.ok || own.errors < outcome.errors) {
                        laterPlatform.add(unit);
                        return own;
                    }
                    return outcome;
                });
            } catch (IOException e) {
                return CompletableFuture.completedFuture(outcome);
            }
        }, stages);
    }

    /**
     * For a source whose calls of platform methods compile into other references than the
     * original's: the same source against the compiler's own platform classes, kept when closer.
     */
    private Evaluation onLaterPlatform(String unit, Jdk jdk, int release, Path source, Path outDir, Evaluation from)
            throws IOException, InterruptedException {
        boolean platform = false;
        for (String diff : from.result == null ? List.<String>of() : from.result.diffs) {
            int at = diff.indexOf(" method reference: ");
            platform |= at >= 0 && (diff.indexOf(" java/", at) >= 0 || diff.indexOf(" javax/", at) >= 0);
        }
        if (!platform || jdk.feature < 9 || release >= jdk.feature || !laterPlatform.add(unit)) {
            return from;
        }
        try {
            Evaluation next = compare(unit, release, compile(unit, jdk, release, source, outDir, 0).get(), outDir);
            if (next.error == null && next.outcome.ok && (next.result.diffCount < from.result.diffCount
                    || next.result.diffCount == from.result.diffCount && next.result.pairedBeforeParting > from.result.pairedBeforeParting)) {
                return next;
            }
        } catch (RuntimeException | java.util.concurrent.ExecutionException e) {
            // The release's own API stays.
        }
        laterPlatform.remove(unit);
        return from;
    }

    /** Per unit, the member classes its top-level class has no entry for: inner name to the access flags of the member. */
    private final Map<String, Map<String, Integer>> orphaned = new java.util.concurrent.ConcurrentHashMap<>();

    private Map<String, Integer> orphans(String unit) {
        return orphaned.computeIfAbsent(unit, key -> {
            List<String> names = units.get(key);
            if (names == null || names.size() < 2) {
                return Map.of();
            }
            Map<String, byte[]> classes = new HashMap<>();
            for (String name : names) {
                classes.put(name, index.bytes(name));
            }
            Map<String, Integer> found = new TreeMap<>();
            for (Orphans.Orphan orphan : Orphans.find(classes)) {
                String member = mapping.mapClass(orphan.name());
                if (mapping.mapClass(orphan.outer()).equals(key) && member.startsWith(key + "$")) {
                    found.put(member.substring(key.length() + 1), orphan.flags());
                }
            }
            return found;
        });
    }

    /** Where the source that declares a unit's orphan members is kept, beside the tree the unit's own source is in. */
    Path orphanSource(Path source) {
        Path root = config.work.resolve("src");
        if (!source.startsWith(root) || root.relativize(source).getNameCount() < 2) {
            return source.resolveSibling("orphans").resolve(source.getFileName());
        }
        Path relative = root.relativize(source);
        return root.resolve(relative.getName(0) + "-orphans").resolve(relative.subpath(1, relative.getNameCount()));
    }

    /**
     * Compiles the unit's source once more with its orphan members declared in it, and adds the
     * members' class files, and only those, to what the source itself compiled into.
     */
    private CompletableFuture<CompilePool.Outcome> withOrphans(String unit, Jdk jdk, int release, Path source, Path outDir, Path ahead,
            Map<String, Integer> members, CompilePool.Outcome outcome) {
        String simple = Names.simpleOf(unit);
        Path side = outDir.resolveSibling(outDir.getFileName() + "-orphans");
        try {
            Map<String, String> texts = new TreeMap<>();
            for (String inner : members.keySet()) {
                // A decompiler writes a class no outer class claims as a file of its own.
                Path written = source.resolveSibling(simple + "$" + inner + ".java");
                for (String decompiler : config.decompilers) {
                    if (!Files.isRegularFile(written)) {
                        written = sourceFile(decompiler, unit).resolveSibling(simple + "$" + inner + ".java");
                    }
                }
                if (!Files.isRegularFile(written)) {
                    return CompletableFuture.completedFuture(outcome);
                }
                texts.put(inner, Files.readString(written, StandardCharsets.UTF_8));
            }
            String text = Orphans.declared(Files.readString(source, StandardCharsets.UTF_8), simple, texts, members::get);
            if (text == null) {
                return CompletableFuture.completedFuture(outcome);
            }
            Path variant = orphanSource(source);
            Files.createDirectories(variant.getParent());
            Files.writeString(variant, text, StandardCharsets.UTF_8);
            return pool(jdk).submit(platform(unit, jdk, release), variant, side, ahead).thenApplyAsync(second -> {
                try (Stream<Path> walk = second.ok && Files.isDirectory(side) ? Files.walk(side) : Stream.empty()) {
                    for (Path file : (Iterable<Path>) walk.filter(p -> p.toString().endsWith(".class"))::iterator) {
                        String name = file.getFileName().toString().replaceFirst("\\.class$", "");
                        Path target = outDir.resolve(side.relativize(file));
                        for (String inner : members.keySet()) {
                            if ((name.equals(simple + "$" + inner) || name.startsWith(simple + "$" + inner + "$")) && !Files.exists(target)) {
                                Files.createDirectories(target.getParent());
                                Files.copy(file, target);
                            }
                        }
                    }
                } catch (IOException | RuntimeException e) {
                    // Without the members the comparison reports them as missing.
                } finally {
                    deleteTree(side);
                }
                return outcome;
            }, stages);
        } catch (IOException e) {
            return CompletableFuture.completedFuture(outcome);
        }
    }

    List<Path> compileClasspath() {
        List<Path> all = new ArrayList<>(classpathFirst);
        all.add(remappedJar());
        all.addAll(classpathRest);
        return all;
    }

    List<Path> libraries() {
        List<Path> all = new ArrayList<>(classpathFirst);
        all.addAll(classpathRest);
        return all;
    }

    // ------------------------------------------------------------ the loop

    /**
     * Units matching a name fragment or a glob with *, in either the renamed or the original names;
     * {@code reason:<reason>} and {@code status:<status>} select by the last result instead.
     */
    Set<String> select(String pattern) {
        if (pattern.startsWith("reason:") || pattern.startsWith("status:")) {
            String wanted = pattern.substring(7);
            Set<String> selected = new TreeSet<>();
            for (Ledger.Entry entry : ledger.entries.values()) {
                if (pattern.startsWith("reason:") ? entry.reason.equals(wanted) : entry.status.name().equalsIgnoreCase(wanted)) {
                    selected.add(entry.unit);
                }
            }
            return selected;
        }
        String normal = pattern.replace('.', '/');
        Pattern glob = normal.contains("*")
                ? Pattern.compile(Pattern.quote(normal).replace("*", "\\E.*\\Q")) : null;
        Set<String> selected = new TreeSet<>();
        for (Ledger.Entry entry : ledger.entries.values()) {
            boolean hit = glob != null
                    ? glob.matcher(entry.unit).matches() || glob.matcher(entry.original).matches()
                    : entry.unit.contains(normal) || entry.original.contains(normal);
            if (hit) {
                selected.add(entry.unit);
            }
        }
        return selected;
    }

    /**
     * @param selection units to work on, or null for all
     * @param again forget earlier results for the selection and redo them
     */
    void run(Collection<String> selection, boolean again) throws IOException {
        Collection<String> scope = selection == null ? units.keySet() : selection;
        if (again) {
            for (String unit : scope) {
                Ledger.Entry entry = ledger.entries.get(unit);
                if (entry != null && entry.status != Ledger.Status.LIBRARY) {
                    entry.status = Ledger.Status.PENDING;
                    entry.source = entry.compiler = entry.tolerated = entry.reason = entry.detail = entry.tried = "";
                }
            }
        }
        if (jdks.isEmpty()) {
            throw new IOException("No JDK with a compiler was found.");
        }
        provideOlderJdk();
        out.accept("Compilers: " + jdks.stream().map(j -> "JDK " + j.feature).reduce((a, b) -> a + ", " + b).orElse("")
                + (lax ? "; the JAR has no throws clauses, so checked-exception rules are off" : ""));
        Files.createDirectories(config.work.resolve("logs"));
        attempts = Files.newBufferedWriter(config.work.resolve("attempts.tsv"), StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, selection == null && again ? StandardOpenOption.TRUNCATE_EXISTING : StandardOpenOption.APPEND);
        long start = System.currentTimeMillis();
        int before = ledger.classes(Ledger.Status.VERIFIED);
        try {
            for (String decompiler : config.decompilers) {
                List<String> pending = new ArrayList<>();
                for (String unit : scope) {
                    Ledger.Entry entry = ledger.entries.get(unit);
                    if (entry != null && !entry.status.confirmed() && !entry.tried(decompiler)) {
                        pending.add(unit);
                    }
                }
                if (pending.isEmpty()) {
                    continue;
                }
                long stageStart = System.currentTimeMillis();
                int verifiedBefore = ledger.classes(Ledger.Status.VERIFIED);
                decompile(decompiler, pending);
                long decompiled = System.currentTimeMillis();
                attempt(decompiler, pending);
                for (String unit : pending) {
                    ledger.entries.get(unit).markTried(decompiler);
                }
                ledger.save(ledgerFile());
                out.accept(String.format("[%s] %,d units tried, +%,d classes verified (%.0fs decompiling, %.0fs compiling and comparing)",
                        decompiler, pending.size(), ledger.classes(Ledger.Status.VERIFIED) - verifiedBefore,
                        (decompiled - stageStart) / 1000.0, (System.currentTimeMillis() - decompiled) / 1000.0));
            }
            List<String> pending = new ArrayList<>();
            for (String unit : scope) {
                Ledger.Entry entry = ledger.entries.get(unit);
                if (entry != null && !entry.status.confirmed() && !entry.tried(HYBRID)) {
                    pending.add(unit);
                }
            }
            if (!pending.isEmpty() && config.decompilers.size() > 1) {
                long stageStart = System.currentTimeMillis();
                int verifiedBefore = ledger.classes(Ledger.Status.VERIFIED);
                if (config.decompilers.contains("vineflower")) {
                    decompile(Decompilers.RAW, pending);
                }
                mix(pending);
                for (String unit : pending) {
                    ledger.entries.get(unit).markTried(HYBRID);
                }
                ledger.save(ledgerFile());
                out.accept(String.format("[%s] %,d units tried, +%,d classes verified (%.0fs)", HYBRID, pending.size(),
                        ledger.classes(Ledger.Status.VERIFIED) - verifiedBefore, (System.currentTimeMillis() - stageStart) / 1000.0));
            }
        } finally {
            attempts.close();
            attempts = null;
            closePools();
            ledger.save(ledgerFile());
            if (!config.keepClasses) {
                deleteTree(config.work.resolve("out"));
            }
        }
        out.accept(String.format("Done in %.0fs: +%,d classes verified this run.", (System.currentTimeMillis() - start) / 1000.0,
                ledger.classes(Ledger.Status.VERIFIED) - before));
    }

    private void decompile(String decompiler, List<String> pending) throws IOException {
        Path dir = sourceDir(decompiler);
        Path marker = dir.resolve(".complete");
        if (Files.isRegularFile(marker)) {
            return;
        }
        List<String> missing = new ArrayList<>();
        for (String unit : pending) {
            if (!Files.isRegularFile(sourceFile(decompiler, unit))) {
                missing.add(unit);
            }
        }
        if (missing.isEmpty()) {
            return;
        }
        Path log = config.work.resolve("logs").resolve(decompiler + ".log");
        boolean whole = missing.size() == units.size();
        out.accept(String.format("[%s] decompiling %,d units...", decompiler, whole ? units.size() : missing.size()));
        if (whole) {
            Decompilers.run(decompiler, config, remappedJar(), libraries(), dir, log);
            Files.writeString(marker, fingerprint + "\n", StandardCharsets.UTF_8);
            return;
        }
        Map<String, byte[]> subset = new TreeMap<>();
        for (String unit : missing) {
            for (String original : units.get(unit)) {
                subset.put(mapping.mapClass(original), JarRemapper.remapClass(index.bytes(original), mapping, true));
            }
        }
        Path jar = config.work.resolve("tmp").resolve(decompiler + "-subset.jar");
        JarRemapper.writeJar(subset, jar);
        List<Path> libraries = new ArrayList<>(classpathFirst);
        libraries.add(remappedJar());
        libraries.addAll(classpathRest);
        try {
            Decompilers.run(decompiler, config, jar, libraries, dir, log);
        } finally {
            Files.deleteIfExists(jar);
        }
    }

    /**
     * javac 18 and later compile some things differently from the javac 9 to 17 that built most of a
     * JAR of this age (a switch over an enum of the same file, for one), so without a JDK that old
     * such classes cannot come out the same.
     */
    private void provideOlderJdk() {
        boolean wanted = false;
        boolean java8 = false;
        for (Ledger.Entry entry : ledger.entries.values()) {
            wanted |= entry.release >= 8 && entry.release <= 17;
            java8 |= entry.release <= 8;
        }
        for (Jdk jdk : jdks) {
            wanted &= jdk.feature > 17;
            java8 &= jdk.feature != 8;
        }
        if (!config.downloadJdk) {
            return;
        }
        Path directory = config.toolDir.resolve("jdks");
        Jdk fetched = null;
        if (wanted) {
            out.accept("No JDK 17 or older is installed, and classes built by an older javac compare best when one rebuilds them."
                    + "\nDownloading Temurin 17 (about 190 MB) into " + directory
                    + "; jdkDownload=off in deobf.properties turns this off...");
            fetched = JdkDownload.fetch(17, directory, out);
        }
        if (java8) {
            // javac 9 and later cast an argument to the type a generic method is called with and close
            // resources in another way; a class of Java 8 or older comes out the same only with javac 8.
            out.accept("No JDK 8 is installed, and the JAR has classes built for Java 8 or older."
                    + "\nDownloading Zulu 8 (about 100 MB) into " + directory
                    + "; jdkDownload=off in deobf.properties turns this off...");
            Jdk eight = JdkDownload.fetch(8, directory, out);
            fetched = eight != null ? eight : fetched;
        }
        if (wantsBetween()) {
            out.accept("No JDK 11 to 14 is installed, and some classes of the JAR carry the marks of a javac 9 to 14."
                    + "\nDownloading Temurin 11 (about 185 MB) into " + directory
                    + "; jdkDownload=off in deobf.properties turns this off...");
            Jdk eleven = JdkDownload.fetch(11, directory, out);
            fetched = eleven != null ? eleven : fetched;
        }
        if (fetched != null) {
            jdks = Jdk.discover(config.jdkHomes, directory);
        }
    }

    private final Map<String, Built> built = new java.util.concurrent.ConcurrentHashMap<>();

    /** What the unit's class files show about the javac that built them. */
    Built built(String unit) {
        return built.computeIfAbsent(unit, u -> {
            List<byte[]> classes = new ArrayList<>();
            for (String name : units.get(u)) {
                classes.add(index.bytes(name));
            }
            return Built.of(classes, ledger.entries.get(u).release);
        });
    }

    /** Whether an open unit can only come from a javac 11 to 14 and no JDK that compiles like one is installed. */
    private boolean wantsBetween() {
        for (Jdk jdk : jdks) {
            if (jdk.generation() == BETWEEN) {
                return false;
            }
        }
        for (Ledger.Entry entry : ledger.entries.values()) {
            if (!entry.status.confirmed() && entry.status != Ledger.Status.LIBRARY) {
                Built marks = built(entry.unit);
                if (marks.between() && marks.to >= 11) {
                    return true;
                }
            }
        }
        return false;
    }

    /** The generation of javac 11 to 14, see {@link Jdk#generation()}. */
    private static final int BETWEEN = 2;

    /**
     * The compilers to try for a unit: {@link #targets(int)}, where a javac 9 to 14 stands only for a
     * unit whose class files point to it, as long as a JDK 15 to 17 is installed: most classes it
     * compiles the same, and the list stays what it is without such a JDK. The order stays oldest
     * first also then: an attempt refines the source, and what an older javac verifies as
     * decompiled a newer one may leave changed.
     */
    List<Target> targets(String unit) {
        Built marks = built(unit);
        boolean later = false;
        for (Jdk jdk : jdks) {
            later |= jdk.generation() == BETWEEN + 1;
        }
        List<Target> out = new ArrayList<>();
        for (Target target : targets(ledger.entries.get(unit).release)) {
            int generation = target.jdk().generation();
            if (marks.fits(target.jdk()) || !(later && generation > 0 && generation <= BETWEEN)) {
                out.add(target);
            }
        }
        return out;
    }

    /** How many of the unit's compilers are worth a round each: the ones its class files point to come on top. */
    private int rounds(String unit, List<Target> candidates) {
        int extra = 0;
        Built marks = built(unit);
        for (Target target : candidates) {
            int generation = target.jdk().generation();
            extra += marks.fits(target.jdk()) && generation > 0 && generation <= BETWEEN ? 1 : 0;
        }
        return Math.min(candidates.size(), (ledger.entries.get(unit).release <= 8 ? 3 : 1) + extra);
    }

    /** A compiler and the release it is told to compile for. */
    record Target(Jdk jdk, int release) {
    }

    /**
     * The compilers to try for a class of the given release, oldest first: each compiles for that
     * release when it still can, otherwise for the oldest release it targets. Only compilers that
     * differ from the ones before them, in how they generate code or in the release, are listed.
     */
    List<Target> targets(int release) {
        List<Target> out = new ArrayList<>();
        for (Jdk jdk : jdks) {
            int target = Math.max(release, jdk.oldestRelease());
            if (target > jdk.feature) {
                continue;
            }
            boolean distinct = true;
            for (Target earlier : out) {
                distinct &= earlier.release() != target || earlier.jdk().generation() != jdk.generation();
            }
            if (distinct) {
                out.add(new Target(jdk, target));
            }
        }
        return out;
    }

    /** Compiles, and when javac rejects the source for a reason SourceRepair knows, mends it and compiles again. */
    private CompletableFuture<CompilePool.Outcome> compile(String unit, Jdk jdk, int release, Path source, Path outDir, int repairs) {
        CompletableFuture<CompilePool.Outcome> first;
        try {
            first = submit(unit, jdk, release, source, outDir);
        } catch (IOException e) {
            return CompletableFuture.completedFuture(new CompilePool.Outcome(false, 1, "worker.died", String.valueOf(e.getMessage())));
        }
        if (repairs <= 0) {
            return first;
        }
        return first.thenComposeAsync(outcome -> {
            if (outcome.ok) {
                return CompletableFuture.completedFuture(outcome);
            }
            String before;
            try {
                before = Files.readString(source, StandardCharsets.UTF_8);
            } catch (IOException e) {
                return CompletableFuture.completedFuture(outcome);
            }
            return mend(unit, jdk, release, source, outDir, repairs, outcome).thenComposeAsync(
                    last -> last.ok ? CompletableFuture.completedFuture(last) : retyped(unit, jdk, release, source, outDir, repairs, before, last),
                    stages).thenComposeAsync(
                    last -> last.ok ? CompletableFuture.completedFuture(last) : uncast(unit, jdk, release, source, outDir, repairs, before, outcome, last),
                    stages).thenComposeAsync(
                    last -> last.ok ? CompletableFuture.completedFuture(last) : recast(unit, jdk, release, source, outDir, repairs, before, outcome, last),
                    stages).thenComposeAsync(
                    last -> last.ok ? CompletableFuture.completedFuture(last) : functionTypes(unit, jdk, release, source, outDir, last),
                    stages).thenApply(last -> {
                if (last.ok || last.errors < outcome.errors) {
                    return last;
                }
                // Mending that got nowhere must not stay in the file: the next compiler or decompiler
                // mix starts from it, and may have needed none of it.
                try {
                    Files.writeString(source, before, StandardCharsets.UTF_8);
                } catch (IOException e) {
                    return last;
                }
                return outcome;
            });
        }, stages);
    }

    /**
     * A second way to mend a source the first way left rejected: the locals get their inferred
     * types before anything else is touched, because a cast put on a lambda or a value first hides
     * from javac what a raw local would have told it. Kept only when javac then accepts the source.
     */
    private CompletableFuture<CompilePool.Outcome> retyped(String unit, Jdk jdk, int release, Path source, Path outDir, int repairs,
            String before, CompilePool.Outcome mended) {
        if (source.startsWith(sourceDir(HYBRID))) {
            return CompletableFuture.completedFuture(mended);
        }
        String kept;
        CompletableFuture<CompilePool.Outcome> next;
        try {
            kept = Files.readString(source, StandardCharsets.UTF_8);
            String typed = inferredTypes().refine(before, List.of(new int[] {0, before.length()}), true);
            if (typed == null || typed.equals(before) || typed.equals(kept)) {
                return CompletableFuture.completedFuture(mended);
            }
            Files.writeString(source, typed, StandardCharsets.UTF_8);
            next = submit(unit, jdk, release, source, outDir);
        } catch (IOException e) {
            return CompletableFuture.completedFuture(mended);
        }
        return next.thenComposeAsync(result -> result.ok ? CompletableFuture.completedFuture(result)
                : mend(unit, jdk, release, source, outDir, repairs, result), stages).thenApply(last -> {
            if (last.ok) {
                return last;
            }
            try {
                Files.writeString(source, kept, StandardCharsets.UTF_8);
            } catch (IOException e) {
                return last;
            }
            return mended;
        });
    }

    /**
     * A third way to mend a source: the methods javac rejected lose the generic casts and written
     * type arguments the decompiler gave them, calls are made on values of the type they have
     * instead of its raw form, and the locals get the types javac then infers.
     * Kept only when javac then accepts the source.
     */
    private CompletableFuture<CompilePool.Outcome> uncast(String unit, Jdk jdk, int release, Path source, Path outDir, int repairs,
            String before, CompilePool.Outcome first, CompilePool.Outcome mended) {
        if (source.startsWith(sourceDir(HYBRID))) {
            return CompletableFuture.completedFuture(mended);
        }
        String kept;
        CompletableFuture<CompilePool.Outcome> next;
        try {
            kept = Files.readString(source, StandardCharsets.UTF_8);
            String bare = Uncast.bare(before, first);
            bare = bare != null ? bare : before;
            String direct = inferredTypes().withoutRawReceiverCasts(bare, List.of(new int[] {0, bare.length()}));
            bare = direct != null ? direct : bare;
            String typed = inferredTypes().refine(bare, List.of(new int[] {0, bare.length()}), true);
            // Types inferred while other errors stand can be worse than the ones written.
            if (typed != null && inferredTypes().errorCount(typed) <= inferredTypes().errorCount(bare)) {
                bare = typed;
            }
            if (bare.equals(before) || bare.equals(kept)) {
                return CompletableFuture.completedFuture(mended);
            }
            Files.writeString(source, bare, StandardCharsets.UTF_8);
            next = submit(unit, jdk, release, source, outDir);
        } catch (IOException | RuntimeException e) {
            return CompletableFuture.completedFuture(mended);
        }
        return next.thenComposeAsync(result -> result.ok ? CompletableFuture.completedFuture(result)
                : mend(unit, jdk, release, source, outDir, repairs, result), stages).thenApply(last -> {
            if (last.ok) {
                return last;
            }
            try {
                Files.writeString(source, kept, StandardCharsets.UTF_8);
            } catch (IOException e) {
                return last;
            }
            return mended;
        });
    }

    /**
     * A last way to mend a source, from where the other ways left it and then from where they
     * started: {@link CallMends} for the calls javac rejects, and types for the raw collections
     * the source fills itself ({@link InferredTypes#withElementTypes}). Kept only when javac
     * then accepts the source.
     */
    private CompletableFuture<CompilePool.Outcome> recast(String unit, Jdk jdk, int release, Path source, Path outDir, int repairs,
            String before, CompilePool.Outcome first, CompilePool.Outcome mended) {
        if (source.startsWith(sourceDir(HYBRID))) {
            return CompletableFuture.completedFuture(mended);
        }
        String kept;
        try {
            kept = Files.readString(source, StandardCharsets.UTF_8);
        } catch (IOException e) {
            return CompletableFuture.completedFuture(mended);
        }
        return recastFrom(unit, jdk, release, source, outDir, repairs, kept, mended).thenComposeAsync(
                last -> last.ok || kept.equals(before) ? CompletableFuture.completedFuture(last)
                        : recastFrom(unit, jdk, release, source, outDir, repairs, before, first), stages).thenApply(last -> {
            if (last.ok) {
                return last;
            }
            try {
                Files.writeString(source, kept, StandardCharsets.UTF_8);
            } catch (IOException e) {
                return last;
            }
            return mended;
        });
    }

    /**
     * One more way to mend, from where the other ways left the source: the lambdas and method
     * references javac still complains in or about get the types the original compiler gave them
     * ({@link LambdaCasts#applyWithin}), also in the methods the mending in rounds had no round
     * left for. Kept only when javac then accepts the source.
     */
    private CompletableFuture<CompilePool.Outcome> functionTypes(String unit, Jdk jdk, int release, Path source, Path outDir,
            CompilePool.Outcome mended) {
        if (source.startsWith(sourceDir(HYBRID))) {
            return CompletableFuture.completedFuture(mended);
        }
        String kept;
        try {
            kept = Files.readString(source, StandardCharsets.UTF_8);
        } catch (IOException e) {
            return CompletableFuture.completedFuture(mended);
        }
        return functionTypesFrom(unit, jdk, release, source, outDir, 3, mended).thenApply(last -> {
            if (last.ok) {
                return last;
            }
            try {
                Files.writeString(source, kept, StandardCharsets.UTF_8);
            } catch (IOException e) {
                return last;
            }
            return mended;
        });
    }

    /** @return what javac says after up to {@code rounds} rounds of casts, each on what the round before left rejected */
    private CompletableFuture<CompilePool.Outcome> functionTypesFrom(String unit, Jdk jdk, int release, Path source, Path outDir, int rounds,
            CompilePool.Outcome outcome) {
        CompletableFuture<CompilePool.Outcome> next;
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            String cast = rounds <= 0 || !text.contains("->") && !text.contains("::") ? null
                    : lambdaCasts.applyWithin(text, unit, outcome.diagnostics, originals(unit));
            if (cast == null) {
                return CompletableFuture.completedFuture(outcome);
            }
            Files.writeString(source, cast, StandardCharsets.UTF_8);
            next = submit(unit, jdk, release, source, outDir);
        } catch (IOException | RuntimeException e) {
            return CompletableFuture.completedFuture(outcome);
        }
        return next.thenComposeAsync(result -> result.ok || result.errors >= outcome.errors ? CompletableFuture.completedFuture(result)
                : functionTypesFrom(unit, jdk, release, source, outDir, rounds - 1, result), stages);
    }

    /** @return what javac says to the text mended this way and then the usual ways, or {@code outcome} when it has nothing to mend */
    private CompletableFuture<CompilePool.Outcome> recastFrom(String unit, Jdk jdk, int release, Path source, Path outDir, int repairs,
            String text, CompilePool.Outcome outcome) {
        CompletableFuture<CompilePool.Outcome> next;
        try {
            String cast = CallMends.mended(text, outcome, trial -> inferredTypes().errorCount(trial));
            String typed = inferredTypes().withElementTypes(cast != null ? cast : text);
            cast = typed != null ? typed : cast;
            if (cast == null) {
                return CompletableFuture.completedFuture(outcome);
            }
            Files.writeString(source, cast, StandardCharsets.UTF_8);
            next = submit(unit, jdk, release, source, outDir);
        } catch (IOException | RuntimeException e) {
            return CompletableFuture.completedFuture(outcome);
        }
        return next.thenComposeAsync(result -> result.ok ? CompletableFuture.completedFuture(result)
                : mend(unit, jdk, release, source, outDir, repairs, result), stages);
    }

    /** Mends and compiles again until javac accepts the source or nothing more can be mended. */
    private CompletableFuture<CompilePool.Outcome> mend(String unit, Jdk jdk, int release, Path source, Path outDir, int repairs,
            CompilePool.Outcome outcome) {
        if (repairs <= 0 || !repair(unit, source, outcome)) {
            return CompletableFuture.completedFuture(outcome);
        }
        CompletableFuture<CompilePool.Outcome> next;
        try {
            next = submit(unit, jdk, release, source, outDir);
        } catch (IOException e) {
            return CompletableFuture.completedFuture(outcome);
        }
        return next.thenComposeAsync(result -> result.ok ? CompletableFuture.completedFuture(result)
                : mend(unit, jdk, release, source, outDir, repairs - 1, result), stages);
    }

    /** One round of mending; lambda types first, because javac's other complaints often follow from them. */
    private boolean repair(String unit, Path source, CompilePool.Outcome outcome) {
        return Redefined.apply(source, outcome) || SameNamed.apply(source, outcome, () -> originals(unit)) || Unreachable.apply(source, outcome)
                || DeclarationMends.apply(source, outcome, source.startsWith(sourceDir(HYBRID)) ? null : text -> inferredTypes().errorCount(text))
                || BoxedTests.apply(source, outcome) || CaseLabels.apply(source, outcome) || UnknownCasts.apply(source, outcome)
                || lowerLoops(source, outcome) || lowerDiamonds(source, outcome) || dropHalfCasts(source, outcome)
                || nameLocalClasses(source, outcome)
                || parameterTypes(source, outcome)
                || inferWitnesses(source, outcome) || shadowed(source, outcome) || erasedParameters(source, outcome)
                || dropVariableCasts(source, outcome)
                || sharedTypes(source, outcome) || PrimitiveCasts.apply(source, outcome)
                || ReferenceCasts.apply(source, outcome)
                || arrayResults(source, outcome) || rawResults(source, outcome) || rawArguments(source, outcome)
                || lostDiamonds(source, outcome) || typeCastLocals(source, outcome)
                || lambdaCasts.apply(source, unit, outcome, () -> originals(unit))
                || Incomparable.applyToTests(source, outcome) || ConvertMends.apply(source, outcome)
                || widenLocals(source, outcome) || retypeShared(source, outcome) || SourceRepair.apply(source, outcome)
                || RawArrays.apply(source, outcome) || unbindPatterns(source, outcome)
                || inferLocals(source, outcome)
                || dropRejectedCasts(source, outcome) || RawDiamonds.apply(source, outcome) || dropRawReceivers(source, outcome)
                || castToTargets(source, outcome) || Incomparable.apply(source, outcome)
                || ReceiverCasts.apply(source, outcome, () -> originals(unit))
                || ArgumentCasts.apply(source, outcome)
                || UnboxedOperands.apply(source, outcome, () -> originals(unit))
                || dropRawArguments(source, outcome);
    }

    private WidenedLocals widenedLocals;

    private synchronized WidenedLocals widenedLocals() {
        if (widenedLocals == null) {
            widenedLocals = new WidenedLocals(compileClasspath());
        }
        return widenedLocals;
    }

    private static final Pattern SIBLING = Pattern.compile(
            "^incompatible types: (?!java\\.lang\\.Object )[\\w.$]+ cannot be converted to (?!java\\.lang\\.Object$)[\\w.$]*[A-Z_$][\\w$]*$");

    /** For a local set to a value of a class its declared class is no relative of: {@link WidenedLocals}. */
    private boolean widenLocals(Path source, CompilePool.Outcome outcome) {
        if (source.startsWith(sourceDir(HYBRID))) {
            return false;
        }
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            boolean set = false;
            for (String[] diagnostic : outcome.diagnostics) {
                int start = Integer.parseInt(diagnostic[1]);
                set |= diagnostic[0].equals("compiler.err.prob.found.req") && diagnostic[3] != null && start > 2 && start <= text.length()
                        && SIBLING.matcher(diagnostic[3].trim()).matches() && text.startsWith("= ", start - 2);
            }
            String widened = set ? widenedLocals().widen(text) : null;
            if (widened == null || widened.equals(text)) {
                return false;
            }
            Files.writeString(source, widened, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }

    private static final Pattern SHARED = Pattern.compile("(?m)^([ \\t]+)(?:java\\.io\\.)?Serializable (?=[\\w$]+ = )");

    /**
     * For a local a decompiler declared as {@code Serializable}, the one type it found two values to share, where
     * javac then rejects a use: the local gets the type javac infers for what it is set to.
     */
    private boolean retypeShared(Path source, CompilePool.Outcome outcome) {
        boolean shared = false;
        for (String[] diagnostic : outcome.diagnostics) {
            shared |= diagnostic.length > 3 && diagnostic[3] != null && diagnostic[3].contains("java.io.Serializable");
        }
        if (!shared || source.startsWith(sourceDir(HYBRID))) {
            return false;
        }
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            StringBuilder loose = new StringBuilder();
            List<int[]> lines = new ArrayList<>();
            java.util.regex.Matcher declared = SHARED.matcher(text);
            int from = 0;
            while (declared.find()) {
                loose.append(text, from, declared.start()).append(declared.group(1));
                int end = text.indexOf('\n', declared.end());
                lines.add(new int[] {loose.length(), loose.length() + "Object ".length() + (end < 0 ? text.length() : end) - declared.end()});
                loose.append("Object ");
                from = declared.end();
            }
            String typed = lines.isEmpty() ? null : inferredTypes().refine(loose.append(text, from, text.length()).toString(), lines, true);
            if (typed == null || typed.equals(text)) {
                return false;
            }
            Files.writeString(source, typed, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }

    private TargetCasts targetCasts;

    private synchronized TargetCasts targetCasts() {
        if (targetCasts == null) {
            targetCasts = new TargetCasts(compileClasspath());
        }
        return targetCasts;
    }

    /** For an assigned value whose type arguments javac cannot infer: {@link TargetCasts}; last, when nothing else found a cause. */
    private boolean castToTargets(Path source, CompilePool.Outcome outcome) {
        boolean lost = false;
        for (String[] diagnostic : outcome.diagnostics) {
            lost |= diagnostic[0].equals("compiler.err.prob.found.req") && diagnostic[3] != null && diagnostic[3].contains("inference variable");
        }
        if (!lost || source.startsWith(sourceDir(HYBRID))) {
            return false;
        }
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            String cast = targetCasts().cast(text);
            if (cast == null || cast.equals(text)) {
                return false;
            }
            Files.writeString(source, cast, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }

    /**
     * For a source javac rejects: in the lines it complains about, the casts to a raw type go from
     * values that a method is called on, {@code ((Consumer)typed.get()).accept(list::add)}, so that
     * the call's parameter types say again what a lambda or method reference is to be.
     */
    private boolean dropRawReceivers(Path source, CompilePool.Outcome outcome) {
        if (source.startsWith(sourceDir(HYBRID))) {
            return false;
        }
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            List<int[]> ranges = new ArrayList<>();
            for (String[] diagnostic : outcome.diagnostics) {
                int start = Integer.parseInt(diagnostic[1]);
                if (start >= 0 && start <= text.length()) {
                    int line = text.indexOf('\n', start);
                    ranges.add(new int[] {text.lastIndexOf('\n', Math.max(0, start - 1)) + 1, line < 0 ? text.length() : line});
                }
            }
            String bare = inferredTypes().withoutRawReceiverCasts(text, ranges);
            if (bare == null || bare.equals(text)) {
                return false;
            }
            Files.writeString(source, bare, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }

    /** For a source javac rejects around a call with written type arguments: the call is inferred again. */
    private boolean inferWitnesses(Path source, CompilePool.Outcome outcome) {
        return Witnesses.apply(source, outcome, source.startsWith(sourceDir(HYBRID)) ? null : text -> inferredTypes().errorCount(text));
    }

    /** For a call javac finds no type arguments for that also fit where its result goes: the result is taken raw. */
    private boolean rawResults(Path source, CompilePool.Outcome outcome) {
        if (source.startsWith(sourceDir(HYBRID))) {
            return false;
        }
        List<Integer> places = new ArrayList<>();
        for (String[] diagnostic : outcome.diagnostics) {
            if (diagnostic[0].equals("compiler.err.prob.found.req") && diagnostic.length > 3 && diagnostic[3] != null
                    && (diagnostic[3].contains("inference variable") && diagnostic[3].contains("incompatible")
                            || diagnostic[3].contains("no instance(s) of type variable(s)") && diagnostic[3].contains(" conforms to "))) {
                places.add(Integer.parseInt(diagnostic[1]));
            }
        }
        try {
            String text = places.isEmpty() ? null : Files.readString(source, StandardCharsets.UTF_8);
            String raw = text == null ? null : inferredTypes().withRawResults(text, places);
            if (raw == null || raw.equals(text)) {
                return false;
            }
            Files.writeString(source, raw, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }

    /** For a source level older than the for-each loops and type arguments a decompiler writes: iterator loops and raw types. */
    private boolean lowerLoops(Path source, CompilePool.Outcome outcome) {
        boolean loops = false;
        boolean generics = false;
        for (String[] diagnostic : outcome.diagnostics) {
            loops |= diagnostic[0].equals("compiler.err.foreach.not.supported.in.source");
            generics |= diagnostic[0].equals("compiler.err.generics.not.supported.in.source");
        }
        if (!loops && !generics) {
            return false;
        }
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            String lowered = loops ? OldSource.withoutForEach(text) : null;
            if (lowered == null && generics) {
                lowered = OldSource.withoutTypeArguments(text);
            }
            if (lowered == null) {
                return false;
            }
            Files.writeString(source, lowered, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }

    /**
     * For {@code raw.toArray(T[]::new)} whose {@code Object[]} javac cannot fit into the type it infers
     * around it: the array cast, before the result of the call around it is taken raw.
     */
    private boolean arrayResults(Path source, CompilePool.Outcome outcome) {
        CompilePool.Outcome about = new CompilePool.Outcome(false, 0, "", "");
        for (String[] diagnostic : outcome.diagnostics) {
            if (diagnostic[0].equals("compiler.err.prob.found.req") && diagnostic.length > 3 && diagnostic[3] != null
                    && diagnostic[3].contains("inference variable") && diagnostic[3].contains("java.lang.Object[]")) {
                about.diagnostics.add(new String[] {"compiler.err.cant.apply.symbol", diagnostic[1], diagnostic[2], diagnostic[3]});
            }
        }
        return !about.diagnostics.isEmpty() && RawArrays.apply(source, about);
    }

    /** For a use of a local of the method around an anonymous class where the class's own renamed parameter is meant. */
    private boolean shadowed(Path source, CompilePool.Outcome outcome) {
        return Shadowed.apply(source, outcome, source.startsWith(sourceDir(HYBRID)) ? null : text -> inferredTypes().errorCount(text),
                (text, lines) -> inferredTypes().withoutRejectedCasts(text, lines));
    }

    /** For a method javac says clashes with the one it should override: the parameter types of that one. */
    private boolean erasedParameters(Path source, CompilePool.Outcome outcome) {
        return ErasedParameters.apply(source, outcome, source.startsWith(sourceDir(HYBRID)) ? null : text -> inferredTypes().errorCount(text));
    }

    /**
     * For a value javac cannot convert from a type variable, {@code B cannot be converted to B2},
     * that is a cast to that variable, {@code (B)value}: the cast goes where javac then finds
     * fewer errors, before a cast put on the lambda around it hides what the value is.
     */
    private boolean dropVariableCasts(Path source, CompilePool.Outcome outcome) {
        if (source.startsWith(sourceDir(HYBRID))) {
            return false;
        }
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            List<int[]> ranges = new ArrayList<>();
            for (String[] diagnostic : outcome.diagnostics) {
                int start = Integer.parseInt(diagnostic[1]);
                int close = start < 0 || start >= text.length() || text.charAt(start) != '(' ? -1 : text.indexOf(')', start);
                String cast = close < 0 ? "" : text.substring(start + 1, close);
                if (diagnostic[0].equals("compiler.err.prob.found.req") && diagnostic.length > 3 && diagnostic[3] != null
                        && cast.matches("[A-Za-z_$][\\w$]*") && diagnostic[3].contains(" " + cast + " cannot be converted to ")) {
                    ranges.add(new int[] {start, start + 1});
                }
            }
            String uncast = ranges.isEmpty() ? null : inferredTypes().withoutRejectedCasts(text, ranges);
            if (uncast == null || uncast.equals(text)) {
                return false;
            }
            Files.writeString(source, uncast, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }

    /**
     * For a call javac cannot apply: the raw casts on the arguments of the calls in the methods
     * around it go where the value has the type already, and the locals there get the types that
     * follow, when javac then finds fewer errors.
     */
    private boolean dropRawArguments(Path source, CompilePool.Outcome outcome) {
        if (source.startsWith(sourceDir(HYBRID))) {
            return false;
        }
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            List<Integer> places = new ArrayList<>();
            for (String[] diagnostic : outcome.diagnostics) {
                int start = Integer.parseInt(diagnostic[1]);
                if (diagnostic[0].startsWith("compiler.err.cant.apply") && start >= 0 && start <= text.length()) {
                    places.add(start);
                }
            }
            SourceForms.Parsed parsed = places.isEmpty() || !text.contains("((") ? null : SourceForms.parse(text);
            if (parsed == null) {
                return false;
            }
            List<int[]> methods = new ArrayList<>();
            new com.sun.source.util.TreeScanner<Void, Void>() {
                @Override public Void visitMethod(com.sun.source.tree.MethodTree node, Void unused) {
                    for (int place : places) {
                        if (place >= parsed.start(node) && place <= parsed.end(node)) {
                            methods.add(new int[] {parsed.start(node), parsed.end(node)});
                            break;
                        }
                    }
                    return super.visitMethod(node, unused);
                }
            }.scan(parsed.unit, null);
            // The methods the complaints are in themselves, last first: not the ones those stand in.
            methods.removeIf(outer -> methods.stream().anyMatch(inner -> inner != outer && inner[0] >= outer[0] && inner[1] <= outer[1]));
            methods.sort((a, b) -> Integer.compare(b[0], a[0]));
            String current = text;
            int before = inferredTypes().errorCount(text);
            for (int[] method : methods) {
                String bare = inferredTypes().withoutRawArgumentCasts(current, List.of(method));
                String typed = bare == null ? null : inferredTypes().refine(bare, List.of(new int[] {0, bare.length()}), true);
                bare = typed != null ? typed : bare;
                int after = bare == null ? -1 : inferredTypes().errorCount(bare);
                if (after >= 0 && after < before) {
                    current = bare;
                    before = after;
                }
            }
            if (current.equals(text)) {
                return false;
            }
            Files.writeString(source, current, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }

    /** For a call javac cannot apply to a local that is set to values of several types: a type those share that the call takes. */
    private boolean sharedTypes(Path source, CompilePool.Outcome outcome) {
        if (source.startsWith(sourceDir(HYBRID))) {
            return false;
        }
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            List<Integer> places = new ArrayList<>();
            for (String[] diagnostic : outcome.diagnostics) {
                int start = Integer.parseInt(diagnostic[1]);
                if (diagnostic[0].startsWith("compiler.err.cant.apply") && start >= 0 && start <= text.length()) {
                    places.add(start);
                }
            }
            String typed = places.isEmpty() ? null : inferredTypes().withSharedTypes(text, places);
            if (typed == null) {
                return false;
            }
            Files.writeString(source, typed, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }

    /**
     * For a raw local in a line javac complains about: the type of the parameter the local is
     * passed as when it holds a lambda, or else the type its value has where the local is used.
     */
    private boolean parameterTypes(Path source, CompilePool.Outcome outcome) {
        if (source.startsWith(sourceDir(HYBRID))) {
            return false;
        }
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            List<int[]> lines = new ArrayList<>();
            for (String[] diagnostic : outcome.diagnostics) {
                int start = Integer.parseInt(diagnostic[1]);
                if (start >= 0 && start <= text.length()) {
                    int end = text.indexOf('\n', start);
                    lines.add(new int[] {text.lastIndexOf('\n', Math.max(0, start - 1)) + 1, end < 0 ? text.length() : end});
                }
            }
            String typed = lines.isEmpty() ? null : inferredTypes().withParameterTypes(text, lines);
            typed = typed != null || lines.isEmpty() ? typed : inferredTypes().withTypesAtUse(text, lines);
            if (typed == null) {
                return false;
            }
            Files.writeString(source, typed, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }

    /** For a call javac cannot infer because an argument is created without type arguments: the creation gets a diamond. */
    private boolean lostDiamonds(Path source, CompilePool.Outcome outcome) {
        return LostDiamonds.apply(source, outcome, source.startsWith(sourceDir(HYBRID)) ? null : text -> inferredTypes().errorCount(text));
    }

    /**
     * For a call that throws {@code Throwable} only because it is made on or with a raw value,
     * {@code raw.orElseThrow(..)}: the locals declared raw under a cast get the type of their value.
     */
    private boolean typeCastLocals(Path source, CompilePool.Outcome outcome) {
        boolean thrown = false;
        for (String[] diagnostic : outcome.diagnostics) {
            thrown |= diagnostic[0].equals("compiler.err.unreported.exception.need.to.catch.or.throw") && diagnostic.length > 3
                    && diagnostic[3] != null && diagnostic[3].contains("java.lang.Throwable");
        }
        if (!thrown || source.startsWith(sourceDir(HYBRID))) {
            return false;
        }
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            String typed = inferredTypes().withoutRawDeclarationCasts(text, List.of(new int[] {0, text.length()}));
            if (typed == null || typed.equals(text) || inferredTypes().errorCount(typed) >= inferredTypes().errorCount(text)) {
                return false;
            }
            Files.writeString(source, typed, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }

    /** Where the arguments of the call end whose name ends at the given place; the place itself when no arguments follow. */
    private static int argumentsEnd(String text, int nameEnd) {
        if (nameEnd < 0 || nameEnd >= text.length() || text.charAt(nameEnd) != '(') {
            return nameEnd;
        }
        int depth = 0;
        for (int at = nameEnd; at < text.length(); at++) {
            char c = text.charAt(at);
            if (c == '"' || c == '\'') {
                for (at++; at < text.length() && text.charAt(at) != c; at++) {
                    at += text.charAt(at) == '\\' ? 1 : 0;
                }
            } else if (c == '(') {
                depth++;
            } else if (c == ')' && --depth == 0) {
                return at + 1;
            }
        }
        return nameEnd;
    }

    /** For a call javac rejects because an argument's wildcards fit no parameter: the argument is passed raw. */
    private boolean rawArguments(Path source, CompilePool.Outcome outcome) {
        if (source.startsWith(sourceDir(HYBRID))) {
            return false;
        }
        List<int[]> places = new ArrayList<>();
        for (String[] diagnostic : outcome.diagnostics) {
            if (diagnostic[0].startsWith("compiler.err.cant.apply.symbol") && diagnostic.length > 3 && diagnostic[3] != null
                    && diagnostic[3].contains("capture#")) {
                places.add(new int[] {Integer.parseInt(diagnostic[1]), Integer.parseInt(diagnostic[2])});
            }
        }
        try {
            String text = places.isEmpty() ? null : Files.readString(source, StandardCharsets.UTF_8);
            String raw = text == null ? null : inferredTypes().withRawArguments(text, places);
            if (raw == null || raw.equals(text)) {
                return false;
            }
            Files.writeString(source, raw, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }

    /** For a source level older than the diamond a decompiler writes: the type arguments are written out. */
    private boolean lowerDiamonds(Path source, CompilePool.Outcome outcome) {
        boolean old = false;
        for (String[] diagnostic : outcome.diagnostics) {
            old |= diagnostic[0].equals("compiler.err.diamond.not.supported.in.source");
        }
        if (!old) {
            return false;
        }
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            String lowered = inferredTypes().withoutDiamonds(text);
            if (lowered == null || lowered.equals(text)) {
                return false;
            }
            Files.writeString(source, lowered, StandardCharsets.UTF_8);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    /** For a source that uses a pattern's variable behind its statement: the variable gets a declaration of its own. */
    private boolean unbindPatterns(Path source, CompilePool.Outcome outcome) {
        try {
            String mended = SourceRepair.withoutEscapingPatterns(Files.readString(source, StandardCharsets.UTF_8), outcome);
            if (mended == null) {
                return false;
            }
            Files.writeString(source, mended, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }

    /** For a source javac cannot read at a type: the casts with a type argument missing go. */
    private boolean dropHalfCasts(Path source, CompilePool.Outcome outcome) {
        boolean unread = false;
        for (String[] diagnostic : outcome.diagnostics) {
            unread |= diagnostic[0].equals("compiler.err.illegal.start.of.type");
        }
        if (!unread) {
            return false;
        }
        try {
            String mended = SourceRepair.withoutHalfCasts(Files.readString(source, StandardCharsets.UTF_8));
            if (mended == null) {
                return false;
            }
            Files.writeString(source, mended, StandardCharsets.UTF_8);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    /** For a source javac cannot read at a name: the local classes written under a numbered name get their own. */
    private boolean nameLocalClasses(Path source, CompilePool.Outcome outcome) {
        boolean unread = false;
        for (String[] diagnostic : outcome.diagnostics) {
            unread |= diagnostic[0].equals("compiler.err.expected");
        }
        if (!unread) {
            return false;
        }
        try {
            String mended = SourceRepair.withoutNumberedNames(Files.readString(source, StandardCharsets.UTF_8));
            if (mended == null) {
                return false;
            }
            Files.writeString(source, mended, StandardCharsets.UTF_8);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    /** Sources whose rejected casts were looked at once. */
    private final Set<String> uncastOnce = java.util.concurrent.ConcurrentHashMap.newKeySet();

    /** For a source javac rejects: the generic casts at the places it complains about go where javac then complains less. */
    private boolean dropRejectedCasts(Path source, CompilePool.Outcome outcome) {
        if (source.startsWith(sourceDir(HYBRID))) {
            return false;
        }
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            if (!uncastOnce.add(source + "#" + text.hashCode())) {
                return false;
            }
            List<int[]> ranges = new ArrayList<>();
            for (String[] diagnostic : outcome.diagnostics) {
                int start = Integer.parseInt(diagnostic[1]);
                int end = Integer.parseInt(diagnostic[2]);
                if (start < 0 || start > text.length()) {
                    continue;
                }
                int line = text.indexOf('\n', start);
                // javac points at the name of a call it cannot apply; the cast in its way is among the arguments.
                end = diagnostic[0].startsWith("compiler.err.cant.apply") ? argumentsEnd(text, end) : end;
                ranges.add(new int[] {text.lastIndexOf('\n', start) + 1, Math.max(end, line < 0 ? text.length() : line)});
            }
            String uncast = inferredTypes().withoutRejectedCasts(text, ranges);
            if (uncast == null || uncast.equals(text)) {
                return false;
            }
            // A local that was raw because of such a cast can have its type now.
            String typed = inferredTypes().refine(uncast, List.of(new int[] {0, uncast.length()}), true);
            uncast = typed != null ? typed : uncast;
            Files.writeString(source, uncast, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }

    /** Sources whose locals were given inferred types once: a second time finds the same. */
    private final Set<String> inferredOnce = java.util.concurrent.ConcurrentHashMap.newKeySet();

    /**
     * For a source javac rejects where a value came out as {@code Object}: the locals a decompiler
     * declared raw or as Object get the type of what they are set to, as javac infers it.
     */
    private boolean inferLocals(Path source, CompilePool.Outcome outcome) {
        boolean lost = false;
        for (String[] diagnostic : outcome.diagnostics) {
            lost |= diagnostic.length > 3 && diagnostic[3] != null && diagnostic[3].contains("java.lang.Object");
        }
        // A mix that does not compile is better served by another donor for the method than by other types.
        if (!lost || source.startsWith(sourceDir(HYBRID)) || !inferredOnce.add(source.toString())) {
            return false;
        }
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            String typed = inferredTypes().refine(text, List.of(new int[] {0, text.length()}), true);
            if (typed == null || typed.equals(text)) {
                return false;
            }
            Files.writeString(source, typed, StandardCharsets.UTF_8);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    /** The unit's original classes under their new names. */
    private Map<String, ClassNode> originals(String unit) {
        Map<String, ClassNode> original = new HashMap<>();
        for (String name : units.get(unit)) {
            ClassNode node = ClassDiff.read(JarRemapper.remapClass(index.bytes(name), mapping, false));
            original.put(node.name, node);
        }
        return original;
    }

    /** The class file of any class a source can name: one of the JAR under its new name, or a library's. */
    private byte[] classFile(String name) {
        String original = originalOf.get(name);
        return original != null ? JarRemapper.remapClass(index.bytes(original), mapping, false) : hierarchy.libraryClass(name);
    }

    private synchronized CompilePool pool(Jdk jdk) throws IOException {
        CompilePool pool = pools.get(jdk.feature);
        if (pool == null) {
            pool = new CompilePool(jdk, config.toolDir.resolve("worker"), config.work, compileClasspath(), config.threads, lax);
            pools.put(jdk.feature, pool);
        }
        return pool;
    }

    private void closePools() {
        pools.values().forEach(CompilePool::close);
        pools.clear();
    }

    private void attempt(String decompiler, List<String> pending) throws IOException {
        Set<String> open = new TreeSet<>(pending);
        // The oldest JDK that can target the class's release, then for old class files the next ones:
        // a javac 8, one that still targets Java 7 and one that no longer does give three results.
        for (int round = 0; round < 5 && !open.isEmpty(); round++) {
            Map<String, CompletableFuture<Void>> running = new LinkedHashMap<>();
            AtomicInteger done = new AtomicInteger();
            AtomicInteger verified = new AtomicInteger();
            for (String unit : open) {
                Ledger.Entry entry = ledger.entries.get(unit);
                List<Target> candidates = targets(unit);
                Path source = sourceFile(decompiler, unit);
                if (!Files.isRegularFile(source)) {
                    if (round == 0) {
                        record(unit, Ledger.Status.NO_SOURCE, decompiler, "", "", "no-source",
                                decompiler + " produced no source file");
                    }
                    continue;
                }
                if (candidates.isEmpty()) {
                    if (round == 0) {
                        record(unit, Ledger.Status.COMPILE_ERROR, decompiler, "", "", "no-compiler",
                                "no installed JDK can target Java " + entry.release);
                    }
                    continue;
                }
                // A second javac pays off for old class files only; for newer ones it repeats the first one's result.
                if (round >= rounds(unit, candidates)) {
                    continue;
                }
                Jdk jdk = candidates.get(round).jdk();
                int release = candidates.get(round).release();
                Path outDir = config.work.resolve("out").resolve(decompiler + "-jdk" + jdk.feature)
                        .resolve(Integer.toHexString(unit.hashCode()) + "-" + Names.simpleOf(unit));
                running.put(unit, compile(unit, jdk, release, source, outDir, 6).thenAcceptAsync(outcome -> {
                    if (evaluate(unit, decompiler, jdk, release, outcome, outDir)) {
                        verified.incrementAndGet();
                    }
                    done.incrementAndGet();
                }, evaluations));
            }
            if (running.isEmpty()) {
                break;
            }
            CompletableFuture<Void> all = CompletableFuture.allOf(running.values().toArray(new CompletableFuture[0]));
            String label = "[" + decompiler + "] compile + compare" + (round == 0 ? "" : ", compiler " + (round + 1));
            while (!all.isDone()) {
                progress(label, done.get(), running.size(), verified.get());
                try {
                    Thread.sleep(250);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new IOException("interrupted");
                }
            }
            all.join();
            progress(label, done.get(), running.size(), verified.get());
            System.out.println();
            open.removeIf(unit -> ledger.entries.get(unit).status.confirmed() || !running.containsKey(unit));
            // One compiler process at a time keeps memory use flat.
            closePools();
        }
    }

    private void progress(String label, int done, int total, int verified) {
        System.out.print(String.format("\r%s: %,d / %,d units, %,d match   ", label, done, total, verified));
        System.out.flush();
    }

    /** What compiling one source and comparing its classes with the originals gave. */
    private static final class Evaluation {
        CompilePool.Outcome outcome;
        ClassDiff.Result result;
        Map<String, ClassNode> compiled = new HashMap<>();
        /** The class files as javac wrote them, line numbers included. */
        Map<String, byte[]> files = new HashMap<>();
        String error;

        boolean verified() {
            return error == null && outcome.ok && result != null && result.matches();
        }
    }

    private Evaluation compare(String unit, int release, CompilePool.Outcome outcome, Path outDir) {
        Evaluation evaluation = new Evaluation();
        evaluation.outcome = outcome;
        try {
            if (!outcome.ok) {
                return evaluation;
            }
            if (Files.isDirectory(outDir)) {
                try (Stream<Path> walk = Files.walk(outDir)) {
                    for (Path file : (Iterable<Path>) walk.filter(p -> p.toString().endsWith(".class"))::iterator) {
                        byte[] bytes = Files.readAllBytes(file);
                        ClassNode node = ClassDiff.read(bytes);
                        evaluation.compiled.put(node.name, node);
                        evaluation.files.put(node.name, bytes);
                    }
                }
            }
            Map<String, ClassNode> original = originals(unit);
            ClassDiff.Rules rules = new ClassDiff.Rules();
            rules.ignoreThrows = lax;
            rules.newerVersion = release != ledger.entries.get(unit).release;
            rules.subtype = hierarchy::isSubtype;
            evaluation.result = ClassDiff.compare(original, evaluation.compiled, rules);
        } catch (IOException | RuntimeException e) {
            evaluation.error = String.valueOf(e);
        } finally {
            if (!config.keepClasses) {
                deleteTree(outDir);
            }
        }
        return evaluation;
    }

    /** Compares the classes javac produced for one unit with the originals. True when they all match. */
    private boolean evaluate(String unit, String decompiler, Jdk jdk, int release, CompilePool.Outcome outcome, Path outDir) {
        String compiler = "jdk" + jdk.feature;
        Evaluation evaluation = compare(unit, release, outcome, outDir);
        if (evaluation.error == null && outcome.ok && !evaluation.result.matches()) {
            evaluation = refine(unit, decompiler, jdk, release, outDir, evaluation);
        }
        if (evaluation.error != null) {
            record(unit, Ledger.Status.COMPILE_ERROR, decompiler, compiler, "", "tool-error", evaluation.error);
            return false;
        }
        if (!outcome.ok) {
            record(unit, Ledger.Status.COMPILE_ERROR, decompiler, compiler, "", outcome.code.replace("compiler.err.", ""), outcome.message);
            return false;
        }
        ClassDiff.Result result = evaluation.result;
        if (result.matches()) {
            record(unit, Ledger.Status.VERIFIED, decompiler, compiler, String.join(",", result.tolerated), "", "");
            return true;
        }
        record(unit, Ledger.Status.MISMATCH, decompiler, compiler, "", result.category(),
                result.diffCount + " difference(s)\n" + String.join("\n", result.diffs));
        return false;
    }

    /** Another spelling of a source, chosen by how its classes differ from the originals. */
    interface Refiner {
        /**
         * @param originals the unit's original classes by the name the source gives them
         * @param compiled the classes the source compiles into
         * @return the whole new source, or null when this refiner has nothing to change
         */
        String apply(String text, String unit, Map<String, ClassNode> originals, Map<String, ClassNode> compiled,
                ClassDiff.Result result) throws IOException;
    }

    /** Tried in this order; each works on what the ones before it left. */
    private final List<Refiner> refiners = List.of(
            (text, unit, originals, compiled, result) -> lambdaCasts.applyToDiffering(text, unit, originals, compiled),
            (text, unit, originals, compiled, result) -> lambdaCasts.applyCaptureTypes(text, unit, originals, compiled),
            (text, unit, originals, compiled, result) -> LocalTypes.widen(text),
            (text, unit, originals, compiled, result) -> StaticInit.refine(text, result, originals),
            (text, unit, originals, compiled, result) -> FieldInit.refine(text, result, originals),
            (text, unit, originals, compiled, result) -> FieldOrder.refine(text, result, originals),
            (text, unit, originals, compiled, result) -> LostAnnotations.refine(text, originals, compiled),
            (text, unit, originals, compiled, result) -> SourceForms.compound(text, differing(text, unit, compiled, result)),
            (text, unit, originals, compiled, result) -> SourceForms.arrayFills(text, differing(text, unit, compiled, result)),
            (text, unit, originals, compiled, result) -> SourceForms.splitIncrements(text, differing(text, unit, compiled, result), true),
            (text, unit, originals, compiled, result) -> SourceForms.splitIncrements(text, differing(text, unit, compiled, result), false),
            (text, unit, originals, compiled, result) -> SourceForms.chain(text, differing(text, unit, compiled, result)),
            (text, unit, originals, compiled, result) -> SourceForms.returnChoices(text, differing(text, unit, compiled, result)),
            (text, unit, originals, compiled, result) -> SourceForms.hoistTested(text, differing(text, unit, compiled, result)),
            (text, unit, originals, compiled, result) -> SourceForms.castChoices(text, differing(text, unit, compiled, result)),
            (text, unit, originals, compiled, result) -> {
                // A cast written out is checked even where the value has the type already, so the casts go together with the raw types.
                String typed = inferredTypes().refine(text, castRanges(text, unit, originals, compiled, result));
                String bare = inferredTypes().withoutRedundantCasts(typed != null ? typed : text,
                        castRanges(typed != null ? typed : text, unit, originals, compiled, result));
                return bare != null ? bare : typed;
            },
            (text, unit, originals, compiled, result) -> SourceForms.castLocals(text, castRanges(text, unit, originals, compiled, result)),
            (text, unit, originals, compiled, result) -> SourceForms.dropCasts(text, extraCasts(text, unit, originals, compiled, result)),
            (text, unit, originals, compiled, result) -> LocalTypes.unnarrow(text, differing(text, unit, compiled, result)),
            (text, unit, originals, compiled, result) -> SourceForms.plainInnerCreation(text, differing(text, unit, compiled, result)),
            (text, unit, originals, compiled, result) -> SourceForms.fieldTypes(text, lostFieldTypes(originals, compiled)),
            (text, unit, originals, compiled, result) -> DeclaredTypes.refine(text, originals, compiled, result),
            (text, unit, originals, compiled, result) -> inferredTypes().withoutRawReceiverCasts(text, differing(text, unit, compiled, result)),
            (text, unit, originals, compiled, result) -> inferredTypes().withoutRawArgumentCasts(text, differing(text, unit, compiled, result)),
            (text, unit, originals, compiled, result) -> leadingNullChecks(text, unit, originals, compiled, result),
            (text, unit, originals, compiled, result) -> inferredTypes().refine(text, aroundLambdas(text, unit, compiled, result)),
            (text, unit, originals, compiled, result) -> ReturnedLocals.refine(text, aroundLambdas(text, unit, compiled, result)),
            (text, unit, originals, compiled, result) -> ReceiverReferences.refine(text, aroundLambdas(text, unit, compiled, result), originals),
            (text, unit, originals, compiled, result) -> LocalTypes.widenUnset(text),
            (text, unit, originals, compiled, result) -> inferredTypes().withoutRawDeclarationCasts(text, aroundLambdas(text, unit, compiled, result)),
            // The same number of checks at other places: a cast written at the use instead of at the declaration.
            (text, unit, originals, compiled, result) -> SourceForms.castLocals(text, differing(text, unit, compiled, result)),
            (text, unit, originals, compiled, result) -> OrderForms.inlineTemporaries(text, differing(text, unit, compiled, result)),
            (text, unit, originals, compiled, result) -> OrderForms.capturedConstants(text, differing(text, unit, compiled, result)),
            (text, unit, originals, compiled, result) -> OrderForms.explicitBreaks(text, differing(text, unit, compiled, result)),
            (text, unit, originals, compiled, result) -> iteratedTyped(text, unit, compiled, result),
            (text, unit, originals, compiled, result) -> inferredTypes().withIteratedClasses(text, differing(text, unit, compiled, result)),
            (text, unit, originals, compiled, result) -> {
                // A jump more, a default less and a copy more in one switch: none alone brings the method closer.
                String left = OrderForms.explicitBreaks(text, differing(text, unit, compiled, result));
                left = left != null ? left : text;
                String bare = OrderForms.unsharedDefaults(left, differing(left, unit, compiled, result));
                bare = bare != null ? bare : left;
                String chained = OrderForms.chainCases(bare, differing(bare, unit, compiled, result));
                return chained != null ? chained : bare;
            },
            (text, unit, originals, compiled, result) -> OrderForms.unsharedDefaults(text, differing(text, unit, compiled, result)),
            (text, unit, originals, compiled, result) -> MemberOrder.numbered(text, originals, this.partedNow.get()),
            (text, unit, originals, compiled, result) -> MemberOrder.switchMaps(text, originals, this.partedNow.get()),
            (text, unit, originals, compiled, result) -> SplitLocals.joined(text, differing(text, unit, compiled, result)),
            (text, unit, originals, compiled, result) -> StepForms.intoEmpty(text, differing(text, unit, compiled, result)));

    private static final Pattern NULL_CHECK = Pattern.compile("\\G\\s*(?:java\\.util\\.)?Objects\\.requireNonNull\\(\\w+\\);");

    /** The local slots a method's code starts by passing to {@code Objects.requireNonNull(Object)}, result unused, in order. */
    private static List<Integer> nullChecked(org.objectweb.asm.tree.MethodNode code) {
        List<Integer> slots = new ArrayList<>();
        List<org.objectweb.asm.tree.AbstractInsnNode> real = new ArrayList<>();
        for (org.objectweb.asm.tree.AbstractInsnNode insn : code.instructions) {
            if (insn.getOpcode() >= 0) {
                real.add(insn);
            }
        }
        for (int at = 0; at + 2 < real.size(); at += 3) {
            if (real.get(at).getOpcode() != org.objectweb.asm.Opcodes.ALOAD || real.get(at + 2).getOpcode() != org.objectweb.asm.Opcodes.POP
                    || !(real.get(at + 1) instanceof org.objectweb.asm.tree.MethodInsnNode call) || !call.owner.equals("java/util/Objects")
                    || !call.name.equals("requireNonNull") || !call.desc.equals("(Ljava/lang/Object;)Ljava/lang/Object;")) {
                break;
            }
            slots.add(((org.objectweb.asm.tree.VarInsnNode) real.get(at)).var);
        }
        return slots;
    }

    /**
     * Methods that start by checking their parameters with {@code Objects.requireNonNull(x);}: a
     * decompiler takes such a statement in front of a lambda or an inner class creation for the
     * check javac itself puts there, and leaves it out. Where the original starts with more of
     * these checks than the compiled method, the source gets all of them, in the original's order.
     */
    private static String leadingNullChecks(String text, String unit, Map<String, ClassNode> originals, Map<String, ClassNode> compiled,
            ClassDiff.Result result) {
        // {start, end, replacement}
        List<Object[]> edits = new ArrayList<>();
        SourceSplicer source = null;
        for (List<String> method : result.differingMethods) {
            ClassNode first = originals.get(method.get(0));
            ClassNode second = compiled.get(method.get(0));
            if (first == null || second == null || method.get(1).startsWith("<") || method.get(1).startsWith("lambda$")) {
                continue;
            }
            org.objectweb.asm.tree.MethodNode original = null;
            org.objectweb.asm.tree.MethodNode rebuilt = null;
            for (org.objectweb.asm.tree.MethodNode code : first.methods) {
                original = code.name.equals(result.originalName(method)) && code.desc.equals(method.get(2)) ? code : original;
            }
            for (org.objectweb.asm.tree.MethodNode code : second.methods) {
                rebuilt = code.name.equals(method.get(1)) && code.desc.equals(method.get(2)) ? code : rebuilt;
            }
            if (original == null || rebuilt == null) {
                continue;
            }
            List<Integer> wanted = nullChecked(original);
            int had = nullChecked(rebuilt).size();
            if (wanted.size() <= had) {
                continue;
            }
            // Parameter number by local slot.
            Map<Integer, Integer> parameters = new HashMap<>();
            int slot = (original.access & org.objectweb.asm.Opcodes.ACC_STATIC) != 0 ? 0 : 1;
            org.objectweb.asm.Type[] types = org.objectweb.asm.Type.getArgumentTypes(original.desc);
            for (int i = 0; i < types.length; i++) {
                parameters.put(slot, i);
                slot += types[i].getSize();
            }
            if (source == null) {
                source = SourceSplicer.parse(text);
            }
            List<SourceSplicer.Method> places = locate(source, compiled, Names.simpleOf(unit), method.get(0), method.get(1), method.get(2), 0);
            if (places.size() != 1 || places.get(0).bodyStart < 0 || places.get(0).paramNames.size() != types.length
                    || !parameters.keySet().containsAll(wanted)) {
                continue;
            }
            int from = places.get(0).bodyStart + 1;
            java.util.regex.Matcher check = NULL_CHECK.matcher(text);
            int to = from;
            int found = 0;
            while (found < had && check.find(to)) {
                to = check.end();
                found++;
            }
            if (found != had) {
                continue;
            }
            StringBuilder checks = new StringBuilder();
            for (int checked : wanted) {
                checks.append("\n      java.util.Objects.requireNonNull(").append(places.get(0).paramNames.get(parameters.get(checked))).append(");");
            }
            edits.add(new Object[] {from, to, checks.toString()});
        }
        if (edits.isEmpty()) {
            return null;
        }
        edits.sort((a, b) -> Integer.compare((int) b[0], (int) a[0]));
        StringBuilder out = new StringBuilder(text);
        for (Object[] edit : edits) {
            out.replace((int) edit[0], (int) edit[1], (String) edit[2]);
        }
        return out.toString();
    }

    private static final Pattern TYPE_VARIABLE = Pattern.compile("(\\[*)T(\\w+);");

    /** Fields whose original type is a type variable and whose compiled type is not generic: the variable by {@code Outer.Inner#field}. */
    private static Map<String, String> lostFieldTypes(Map<String, ClassNode> originals, Map<String, ClassNode> compiled) {
        Map<String, String> wanted = new HashMap<>();
        for (Map.Entry<String, ClassNode> entry : originals.entrySet()) {
            ClassNode rebuilt = compiled.get(entry.getKey());
            if (rebuilt == null) {
                continue;
            }
            for (org.objectweb.asm.tree.FieldNode field : entry.getValue().fields) {
                java.util.regex.Matcher variable = field.signature == null ? null : TYPE_VARIABLE.matcher(field.signature);
                if (variable == null || !variable.matches()) {
                    continue;
                }
                for (org.objectweb.asm.tree.FieldNode other : rebuilt.fields) {
                    if (other.name.equals(field.name) && other.signature == null) {
                        wanted.put(Names.simpleOf(entry.getKey()).replace('$', '.') + "#" + field.name,
                                variable.group(2) + "[]".repeat(variable.group(1).length()));
                    }
                }
            }
        }
        return wanted;
    }

    /** How a type check names its type, without the package: {@code Entry}, {@code double[]}. */
    private static String castKey(String checked) {
        int dimensions = checked.lastIndexOf('[') + 1;
        String element = checked.substring(dimensions);
        if (dimensions > 0) {
            element = element.length() == 1 ? org.objectweb.asm.Type.getType(element).getClassName() : element.substring(1, element.length() - 1);
        }
        return element.substring(Math.max(element.lastIndexOf('/'), element.lastIndexOf('$')) + 1) + "[]".repeat(dimensions);
    }

    /** The methods whose compiled code checks a type more often than the original's, with those types. */
    private static List<SourceForms.Casts> extraCasts(String text, String unit, Map<String, ClassNode> originals,
            Map<String, ClassNode> compiled, ClassDiff.Result result) {
        List<SourceForms.Casts> places = new ArrayList<>();
        SourceSplicer source = null;
        for (List<String> method : result.differingMethods) {
            ClassNode first = originals.get(method.get(0));
            ClassNode second = compiled.get(method.get(0));
            if (first == null || second == null) {
                continue;
            }
            Map<String, Integer> counts = new HashMap<>();
            Set<String> known = new java.util.HashSet<>();
            int found = 0;
            for (ClassNode node : List.of(second, first)) {
                for (org.objectweb.asm.tree.MethodNode code : node.methods) {
                    if (!code.name.equals(node == second ? method.get(1) : result.originalName(method)) || !code.desc.equals(method.get(2))) {
                        continue;
                    }
                    found++;
                    for (org.objectweb.asm.tree.AbstractInsnNode insn : code.instructions) {
                        if (insn.getOpcode() == org.objectweb.asm.Opcodes.CHECKCAST) {
                            String key = castKey(((org.objectweb.asm.tree.TypeInsnNode) insn).desc);
                            counts.merge(key, node == second ? 1 : -1, Integer::sum);
                            if (node == second) {
                                known.add(key);
                            }
                        }
                    }
                }
            }
            Set<String> extra = new java.util.HashSet<>();
            counts.forEach((key, count) -> {
                if (count > 0) {
                    extra.add(key);
                }
            });
            if (found != 2 || extra.isEmpty()) {
                continue;
            }
            if (source == null) {
                source = SourceSplicer.parse(text);
            }
            for (SourceSplicer.Method place : locate(source, compiled, Names.simpleOf(unit), method.get(0), method.get(1), method.get(2), 0)) {
                places.add(new SourceForms.Casts(place.start, place.end, extra, known));
            }
        }
        return places;
    }

    private static List<int[]> castRanges(String text, String unit, Map<String, ClassNode> originals,
            Map<String, ClassNode> compiled, ClassDiff.Result result) {
        return extraCasts(text, unit, originals, compiled, result).stream().map(place -> new int[] {place.start(), place.end()}).toList();
    }

    /**
     * The source lines at which the compiled code leaves the original's, one or two per differing
     * method: the line of the instruction that could not be paired and of the one in front of it.
     */
    private static SourceForms.Touching parting(String text, Evaluation evaluation) {
        SourceForms.Touching places = new SourceForms.Touching();
        List<Integer> starts = new ArrayList<>();
        starts.add(0);
        for (int at = text.indexOf('\n'); at >= 0; at = text.indexOf('\n', at + 1)) {
            starts.add(at + 1);
        }
        Map<String, Map<String, int[]>> lines = new HashMap<>();
        Set<Integer> seen = new TreeSet<>();
        for (Map.Entry<List<String>, Integer> parted : evaluation.result.partedAt.entrySet()) {
            List<String> method = parted.getKey();
            byte[] bytes = evaluation.files.get(method.get(0));
            if (bytes == null) {
                continue;
            }
            int[] of = lines.computeIfAbsent(method.get(0), owner -> ClassDiff.lines(bytes)).get(method.get(1) + method.get(2));
            for (int index = parted.getValue(); of != null && index >= Math.max(0, parted.getValue() - 1); index--) {
                int line = index < of.length ? of[index] : 0;
                if (line > 0 && line <= starts.size() && seen.add(line)) {
                    places.add(new int[] {starts.get(line - 1), line < starts.size() ? starts.get(line) - 1 : text.length()});
                }
            }
        }
        return places;
    }

    /** The places {@link #placed} works at, set by the thread that refines a unit. */
    private final ThreadLocal<SourceForms.Touching> partingNow = new ThreadLocal<>();

    /** The class files, line numbers included, that {@link #partingNow} was read from. */
    private final ThreadLocal<Map<String, byte[]>> partedNow = new ThreadLocal<>();

    /** Spellings tried at the one place where a method's code leaves the original's, where {@link #refiners} change the method throughout. */
    private final List<Refiner> placed = List.of(
            (text, unit, originals, compiled, result) -> SourceForms.compound(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> SourceForms.arrayFills(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> SourceForms.splitIncrements(text, partingNow.get(), true),
            (text, unit, originals, compiled, result) -> SourceForms.splitIncrements(text, partingNow.get(), false),
            (text, unit, originals, compiled, result) -> SourceForms.chain(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> SourceForms.returnChoices(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> SourceForms.hoistTested(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> SourceForms.castChoices(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> PlacedForms.expand(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> PlacedForms.compoundNarrow(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> PlacedForms.counted(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> PlacedForms.chainDeclared(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> PlacedForms.widenCast(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> PlacedForms.foldSteps(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> PlacedForms.foldPrefix(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> PlacedForms.uncounted(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> PlacedForms.constantLater(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> PlacedForms.castLeaves(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> PlacedForms.widenJoined(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> PlacedForms.narrowCast(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> LostForms.refine(text, originals, result, partedNow.get()),
            (text, unit, originals, compiled, result) -> SourceForms.boundReferences(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> SourceForms.unboxedCasts(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> SourceForms.doubleLiterals(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> SourceForms.switchStatements(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> SourceForms.assignInTests(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> SourceForms.countBeforeTests(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> SourceForms.hoistIterated(text, partingNow.get(), "java.util.List"),
            (text, unit, originals, compiled, result) -> SourceForms.hoistIterated(text, partingNow.get(), "java.util.Collection"),
            (text, unit, originals, compiled, result) -> SourceForms.hoistIterated(text, partingNow.get(), "Iterable"),
            (text, unit, originals, compiled, result) -> DeadStores.set(text, partingNow.get(), originals, result),
            (text, unit, originals, compiled, result) -> DeadStores.unset(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> DeadStores.splitAssigned(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> OrderForms.inlineTemporaries(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> OrderForms.regroup(text, partingNow.get(), 0),
            (text, unit, originals, compiled, result) -> OrderForms.regroup(text, partingNow.get(), 1),
            (text, unit, originals, compiled, result) -> OrderForms.regroup(text, partingNow.get(), 2),
            (text, unit, originals, compiled, result) -> OrderForms.lostWidening(text, partingNow.get(), "double"),
            (text, unit, originals, compiled, result) -> OrderForms.lostWidening(text, partingNow.get(), "long"),
            (text, unit, originals, compiled, result) -> OrderForms.constantFields(text, partingNow.get(), 0),
            (text, unit, originals, compiled, result) -> OrderForms.constantFields(text, partingNow.get(), 1),
            (text, unit, originals, compiled, result) -> OrderForms.constantFields(text, partingNow.get(), 2),
            (text, unit, originals, compiled, result) -> OrderForms.constantFields(text, partingNow.get(), 3),
            (text, unit, originals, compiled, result) -> OrderForms.unchain(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> OrderForms.floatFirst(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> OrderForms.chainNamed(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> OrderForms.castNewArrays(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> OrderForms.iteratedAs(text, partingNow.get(), "java.util.List"),
            (text, unit, originals, compiled, result) -> OrderForms.iteratedAs(text, partingNow.get(), "java.util.Collection"),
            (text, unit, originals, compiled, result) -> OrderForms.returnAfterTry(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> OrderForms.chainCases(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> uncastDeclared(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> MonitorForms.returnAfter(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> SplitLiterals.split(text, partingNow.get(), originals),
            (text, unit, originals, compiled, result) -> TruthForms.explicit(text, partingNow.get(), 0),
            (text, unit, originals, compiled, result) -> TruthForms.explicit(text, partingNow.get(), 1),
            (text, unit, originals, compiled, result) -> TruthForms.explicit(text, partingNow.get(), 2),
            (text, unit, originals, compiled, result) -> ReturnSteps.counted(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> BranchForms.lateExit(text, partingNow.get(), 0),
            (text, unit, originals, compiled, result) -> BranchForms.lateExit(text, partingNow.get(), 1),
            (text, unit, originals, compiled, result) -> BranchForms.lateExit(text, partingNow.get(), 2),
            (text, unit, originals, compiled, result) -> BranchForms.returnInTry(text, partingNow.get(), true),
            (text, unit, originals, compiled, result) -> BranchForms.returnInTry(text, partingNow.get(), false),
            (text, unit, originals, compiled, result) -> BranchForms.countInLoop(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> StoreForms.assignInValues(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> StoreForms.inlineCounted(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> ConstantForms.widened(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> ReturnedObjects.widened(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> ResultCasts.refine(text, originals, result, partedNow.get()),
            (text, unit, originals, compiled, result) -> LoopSteps.stored(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> FunctionCasts.refine(text, originals, result),
            (text, unit, originals, compiled, result) -> TryReturns.behind(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> TruthForms.constantFirst(text, partingNow.get(), 0),
            (text, unit, originals, compiled, result) -> TruthForms.constantFirst(text, partingNow.get(), 1),
            (text, unit, originals, compiled, result) -> TruthForms.constantFirst(text, partingNow.get(), 2),
            (text, unit, originals, compiled, result) -> HoistedStores.refine(text, originals, result, partedNow.get()),
            (text, unit, originals, compiled, result) -> ChainForms.from(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> ChainForms.apart(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> CountedLocals.widen(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> GroupForms.ungroup(text, partingNow.get(), 0),
            (text, unit, originals, compiled, result) -> GroupForms.ungroup(text, partingNow.get(), 1),
            (text, unit, originals, compiled, result) -> GroupForms.ungroup(text, partingNow.get(), 2),
            (text, unit, originals, compiled, result) -> UnboxedTests.compared(text, partingNow.get(), "int"),
            (text, unit, originals, compiled, result) -> UnboxedTests.compared(text, partingNow.get(), "double"),
            (text, unit, originals, compiled, result) -> UnboxedTests.compared(text, partingNow.get(), "long"),
            (text, unit, originals, compiled, result) -> CreatedLocals.stored(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> ArrayCasts.byObject(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> ArrayCasts.returned(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> ConcatForms.valueOf(text, originals, result, partedNow.get()),
            (text, unit, originals, compiled, result) -> ConcatForms.asInt(text, originals, result, partedNow.get()),
            (text, unit, originals, compiled, result) -> LoopForms.counted(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> CheckedReceivers.refine(text, originals, result, partedNow.get()),
            (text, unit, originals, compiled, result) -> ElementLocals.refine(text, originals, result, partedNow.get()),
            (text, unit, originals, compiled, result) -> TestedStores.apart(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> TestedStores.uncopied(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> TestedStores.nested(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> TestedStores.looped(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> StepForms.intoEmpty(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> StepForms.foldFirst(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> CaseOrder.refine(text, originals, compiled, result, partedNow.get()),
            (text, unit, originals, compiled, result) -> SwitchValues.hoisted(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> LocalSplits.apart(text, partingNow.get(), false),
            (text, unit, originals, compiled, result) -> LocalSplits.apart(text, partingNow.get(), true),
            (text, unit, originals, compiled, result) -> BranchForms.swapped(text, partingNow.get(), 0),
            (text, unit, originals, compiled, result) -> BranchForms.swapped(text, partingNow.get(), 1),
            (text, unit, originals, compiled, result) -> BranchForms.swapped(text, partingNow.get(), 2),
            (text, unit, originals, compiled, result) -> MonitorForms.returnAfterChoice(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> FinallyForms.aroundLoop(text, partingNow.get()),
            (text, unit, originals, compiled, result) -> ResourceForms.closed(text, partingNow.get()));

    /** {@link #placed}, each working on the statements of the {@code case} at the place as it does on those of a block. */
    private final List<Refiner> placedInCases = placed.stream().map(this::inCases).toList();

    private Refiner inCases(Refiner refiner) {
        return (text, unit, originals, compiled, result) -> {
            SourceForms.Touching places = partingNow.get();
            CaseBlocks marked = CaseBlocks.mark(text, places);
            if (marked == null) {
                return null;
            }
            partingNow.set(marked.ranges);
            try {
                return marked.unmarked(refiner.apply(marked.text, unit, originals, compiled, result));
            } finally {
                partingNow.set(places);
            }
        };
    }

    /** {@link DeclaredCasts#withoutIterableCasts}, kept when the locals of the methods then get type arguments. */
    private String iteratedTyped(String text, String unit, Map<String, ClassNode> compiled, ClassDiff.Result result) {
        String bare = DeclaredCasts.withoutIterableCasts(text, differing(text, unit, compiled, result));
        return bare == null ? null : inferredTypes().refine(bare, differing(bare, unit, compiled, result));
    }

    /** {@link DeclaredCasts}, with the type javac infers for the value written on the local. */
    private String uncastDeclared(String text, List<int[]> ranges) {
        int[] line = new int[2];
        String bare = ranges == null ? null : DeclaredCasts.without(text, ranges, line);
        String typed = bare == null ? null : inferredTypes().refine(bare, List.of(line), true);
        return typed != null ? typed : bare;
    }

    /** Where in the source the methods are whose code differs: {start, end} each. */
    private static List<int[]> differing(String text, String unit, Map<String, ClassNode> compiled, ClassDiff.Result result) {
        List<int[]> ranges = new ArrayList<>();
        SourceSplicer source = result.differingMethods.isEmpty() ? null : SourceSplicer.parse(text);
        if (source != null) {
            for (List<String> method : result.differingMethods) {
                for (SourceSplicer.Method found : locate(source, compiled, Names.simpleOf(unit), method.get(0), method.get(1), method.get(2), 0)) {
                    ranges.add(new int[] {found.start, found.end});
                }
            }
        }
        return ranges;
    }

    /**
     * The stretches of the source that hold the differing methods with lambdas. A lambda handed to a
     * method of a raw local, {@code Future f = ..; f.whenComplete((a, b) -> ..)}, compiles into a
     * method of other parameter types than with the local's type arguments written out.
     */
    private static List<int[]> aroundLambdas(String text, String unit, Map<String, ClassNode> compiled, ClassDiff.Result result) {
        List<int[]> ranges = new ArrayList<>();
        SourceSplicer source = null;
        for (List<String> method : result.differingMethods) {
            boolean lambdas = method.get(1).startsWith("lambda$");
            ClassNode owner = compiled.get(method.get(0));
            for (org.objectweb.asm.tree.MethodNode code : owner == null || lambdas ? List.<org.objectweb.asm.tree.MethodNode>of() : owner.methods) {
                if (code.name.equals(method.get(1)) && code.desc.equals(method.get(2))) {
                    for (org.objectweb.asm.tree.AbstractInsnNode insn : code.instructions) {
                        lambdas |= insn instanceof org.objectweb.asm.tree.InvokeDynamicInsnNode made
                                && made.bsm.getOwner().equals("java/lang/invoke/LambdaMetafactory");
                    }
                }
            }
            if (lambdas) {
                source = source != null ? source : SourceSplicer.parse(text);
                for (SourceSplicer.Method found : locate(source, compiled, Names.simpleOf(unit), method.get(0), method.get(1), method.get(2), 0)) {
                    ranges.add(new int[] {found.start, found.end});
                }
            }
        }
        return ranges;
    }

    /**
     * For a source that compiles into something else than the original: tries other spellings of
     * it that the differences call for, and keeps each one that brings the classes closer.
     */
    private Evaluation refine(String unit, String decompiler, Jdk jdk, int release, Path outDir, Evaluation first) {
        Path source = sourceFile(decompiler, unit);
        Evaluation best = first;
        try {
            Map<String, ClassNode> originals = originals(unit);
            best = onLaterPlatform(unit, jdk, release, source, outDir, best);
            // Whole methods first, then one place at a time, and the whole methods once more
            // when the single places changed something.
            for (int pass = 0; pass < 2 && !best.result.matches(); pass++) {
                // A step that helps can open the way for one tried before it, so a list is gone
                // through again for as long as a round brings the classes closer.
                Evaluation next = best;
                for (int round = 0; round < 4 && next != null && !best.result.matches(); round++) {
                    next = closer(refiners, false, unit, jdk, release, source, outDir, originals, best);
                    best = next != null ? next : best;
                }
                Evaluation before = best;
                next = best;
                for (int round = 0; round < 16 && next != null && !best.result.matches() && !best.result.partedAt.isEmpty(); round++) {
                    next = closer(placed, true, unit, jdk, release, source, outDir, originals, best);
                    best = next != null ? next : best;
                    Evaluation cased = best.result.matches() || best.result.partedAt.isEmpty() ? null
                            : closer(placedInCases, true, unit, jdk, release, source, outDir, originals, best);
                    best = cased != null ? cased : best;
                    next = cased != null ? cased : next;
                }
                if (best == before) {
                    break;
                }
            }
        } catch (IOException | RuntimeException e) {
            // The source stays as it compiled the first time.
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return best;
    }

    /**
     * One round through a list of refiners, each working on what the ones before it left.
     *
     * @param single the refiners work at the places where the code leaves the original's
     * @return what the source compiles into after the round, or null when no refiner brought it closer
     */
    private Evaluation closer(List<Refiner> list, boolean single, String unit, Jdk jdk, int release, Path source, Path outDir,
            Map<String, ClassNode> originals, Evaluation from) throws IOException, InterruptedException {
        Evaluation best = from;
        for (Refiner refiner : list) {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            partedNow.set(best.files);
            if (single) {
                partingNow.set(parting(text, best));
            }
            String candidate = refiner.apply(text, unit, originals, best.compiled, best.result);
            if (candidate == null || candidate.equals(text)) {
                continue;
            }
            Files.writeString(source, candidate, StandardCharsets.UTF_8);
            Evaluation next;
            try {
                next = compare(unit, release, compile(unit, jdk, release, source, outDir, 3).get(), outDir);
            } catch (RuntimeException | java.util.concurrent.ExecutionException e) {
                // A spelling that could not be judged must not stay in the file.
                Files.writeString(source, text, StandardCharsets.UTF_8);
                continue;
            }
            // Fewer differences, or the same ones with the code agreeing for longer: a method with
            // two things wrong still differs after one of them is put right.
            if (next.error == null && next.outcome.ok && (next.result.diffCount < best.result.diffCount
                    || next.result.diffCount == best.result.diffCount
                    && next.result.pairedBeforeParting > best.result.pairedBeforeParting)) {
                best = next;
                if (best.result.matches()) {
                    break;
                }
            } else {
                Files.writeString(source, text, StandardCharsets.UTF_8);
            }
        }
        return best == from ? null : best;
    }

    // ------------------------------------------------------------ mixing decompilers

    static final String HYBRID = "mixed";

    /**
     * For units no single decompiler reproduces: start from one decompiler's file and replace the
     * methods that fail to compile or differ with another decompiler's version of the same method.
     */
    private void mix(List<String> pending) throws IOException {
        java.util.concurrent.ExecutorService workers = java.util.concurrent.Executors.newFixedThreadPool(config.threads);
        AtomicInteger done = new AtomicInteger();
        AtomicInteger verified = new AtomicInteger();
        List<java.util.concurrent.Future<?>> tasks = new ArrayList<>();
        // Pools are created up front: worker threads must not race to start the same JDK.
        for (String unit : pending) {
            for (Target target : mixCompilers(unit)) {
                pool(target.jdk());
            }
        }
        for (String unit : pending) {
            tasks.add(workers.submit(() -> {
                try {
                    if (mixUnit(unit)) {
                        verified.incrementAndGet();
                    }
                } catch (IOException | RuntimeException e) {
                    // A unit that cannot be mixed keeps the result it already has.
                } finally {
                    done.incrementAndGet();
                }
            }));
        }
        workers.shutdown();
        try {
            while (!workers.awaitTermination(250, java.util.concurrent.TimeUnit.MILLISECONDS)) {
                progress("[" + HYBRID + "] combine decompilers per method", done.get(), pending.size(), verified.get());
            }
        } catch (InterruptedException e) {
            workers.shutdownNow();
            Thread.currentThread().interrupt();
            throw new IOException("interrupted");
        }
        progress("[" + HYBRID + "] combine decompilers per method", done.get(), pending.size(), verified.get());
        System.out.println();
        closePools();
    }

    private List<Target> mixCompilers(String unit) {
        Ledger.Entry entry = ledger.entries.get(unit);
        List<Target> candidates = targets(unit);
        // Old class files are the ones where it is unclear which javac built them.
        return candidates.subList(0, rounds(unit, candidates));
    }

    private boolean mixUnit(String unit) throws IOException {
        Map<String, SourceSplicer> sources = new LinkedHashMap<>();
        for (String decompiler : Decompilers.KNOWN) {
            Path file = sourceFile(decompiler, unit);
            if (Files.isRegularFile(file)) {
                SourceSplicer parsed = SourceSplicer.parse(Files.readString(file, StandardCharsets.UTF_8));
                if (parsed != null) {
                    sources.put(decompiler, parsed);
                }
            }
        }
        if (sources.size() < 2) {
            return false;
        }
        Path file = sourceFile(HYBRID, unit);
        for (Target target : mixCompilers(unit)) {
            for (String base : sources.keySet()) {
                if (!base.equals(Decompilers.RAW) && mixFrom(unit, base, sources, target, file)) {
                    return true;
                }
            }
        }
        Files.deleteIfExists(file);
        return false;
    }

    /**
     * For a method that an earlier donor's version replaced, declaration and all, without making it right: the
     * base's declaration with the raw body under it, which fits that declaration's parameter names only. Null
     * when the base has no such declaration.
     */
    private static SourceSplicer.Swap underOwnDeclaration(SourceSplicer base, SourceSplicer.Method method, SourceSplicer raw,
            SourceSplicer.Method body) {
        List<SourceSplicer.Method> own = base.find(method.classPath, method.name, method.params);
        if (own.size() != 1 || own.get(0).bodyStart < 0 || body.bodyStart < 0 || !own.get(0).paramNames.equals(body.paramNames)
                || method.paramNames.equals(body.paramNames)) {
            return null;
        }
        SourceSplicer joined = SourceSplicer.parse(base.apply(List.of(new SourceSplicer.Swap(own.get(0), raw, body, true))));
        List<SourceSplicer.Method> whole = joined == null ? List.of() : joined.find(method.classPath, method.name, method.params);
        return whole.size() == 1 ? new SourceSplicer.Swap(method, joined, whole.get(0)) : null;
    }

    private boolean mixFrom(String unit, String base, Map<String, SourceSplicer> sources, Target target, Path file) throws IOException {
        Jdk jdk = target.jdk();
        Ledger.Entry entry = ledger.entries.get(unit);
        String top = Names.simpleOf(unit);
        SourceSplicer current = sources.get(base);
        Map<String, Set<String>> donorsUsed = new HashMap<>();
        Set<String> origins = new TreeSet<>(Set.of(base));
        Path outDir = config.work.resolve("out").resolve(HYBRID + "-jdk" + jdk.feature)
                .resolve(Integer.toHexString(unit.hashCode()) + "-" + top);
        // What the file was before the last swaps, to go back to when they made it worse.
        SourceSplicer kept = null;
        List<SourceSplicer.Method> keptBad = null;
        Set<String> keptOrigins = null;
        int keptErrors = 0;
        boolean unrefined = true;
        for (int step = 0; step < 8; step++) {
            Files.createDirectories(file.getParent());
            Files.writeString(file, current.text, StandardCharsets.UTF_8);
            CompilePool.Outcome outcome;
            try {
                // A borrowed body meets the declarations of another decompiler, and what javac
                // then misses is mostly a cast that mending knows how to add.
                outcome = (step == 0 ? submit(unit, jdk, target.release(), file, outDir)
                        : compile(unit, jdk, target.release(), file, outDir, 4)).get();
            } catch (InterruptedException | java.util.concurrent.ExecutionException e) {
                return false;
            }
            if (step > 0) {
                String mended = Files.readString(file, StandardCharsets.UTF_8);
                if (!mended.equals(current.text)) {
                    SourceSplicer parsed = SourceSplicer.parse(mended);
                    if (parsed == null) {
                        return false;
                    }
                    current = parsed;
                }
            }
            Evaluation evaluation = compare(unit, target.release(), outcome, outDir);
            if (step > 0 && unrefined && outcome.ok && evaluation.error == null && !evaluation.verified()) {
                // What came from the donor was refined for its own source, not as a part of this one.
                unrefined = false;
                evaluation = refine(unit, HYBRID, jdk, target.release(), outDir, evaluation);
                SourceSplicer refined = SourceSplicer.parse(Files.readString(file, StandardCharsets.UTF_8));
                if (refined == null) {
                    return false;
                }
                current = refined;
            }
            if (evaluation.error == null && evaluation.verified()) {
                if (step == 0) {
                    // The base alone already matches with this compiler; credit it as it is.
                    record(unit, Ledger.Status.VERIFIED, base, "jdk" + jdk.feature, String.join(",", evaluation.result.tolerated), "", "");
                    Files.deleteIfExists(file);
                } else {
                    record(unit, Ledger.Status.VERIFIED, HYBRID, "jdk" + jdk.feature, String.join(",", evaluation.result.tolerated),
                            "", "methods taken from " + String.join(" + ", origins));
                }
                return true;
            }
            List<SourceSplicer.Method> bad = evaluation.error != null ? null : badMethods(current, outcome, evaluation, top);
            // A donor's method can bring more errors than it removes: the next donor then starts
            // from the file as it was, not from that one.
            if (kept != null && (bad == null || !outcome.ok && (keptErrors == 0 || outcome.errors >= keptErrors))) {
                current = kept;
                bad = keptBad;
                origins = keptOrigins;
            } else if (bad == null) {
                return false;
            } else {
                keptErrors = outcome.ok ? 0 : outcome.errors;
            }
            Set<String> before = new TreeSet<>(origins);
            List<SourceSplicer.Swap> swaps = new ArrayList<>();
            for (SourceSplicer.Method method : bad) {
                Set<String> used = donorsUsed.computeIfAbsent(method.key(), k -> new java.util.HashSet<>());
                SourceSplicer.Swap swap = null;
                for (Map.Entry<String, SourceSplicer> donor : sources.entrySet()) {
                    if (donor.getKey().equals(base) || used.contains(donor.getKey())) {
                        continue;
                    }
                    List<SourceSplicer.Method> match = donor.getValue().find(method.classPath, method.name, method.params);
                    used.add(donor.getKey());
                    boolean raw = donor.getKey().equals(Decompilers.RAW);
                    // Without generics a declaration is not the original's; the body under the
                    // declaration that is there may be.
                    if (match.size() == 1 && (!raw || method.bodyStart >= 0 && match.get(0).bodyStart >= 0
                            && method.paramNames.equals(match.get(0).paramNames))) {
                        swap = new SourceSplicer.Swap(method, donor.getValue(), match.get(0), raw);
                        origins.add(donor.getKey());
                        break;
                    }
                    SourceSplicer.Swap under = raw && match.size() == 1 ? underOwnDeclaration(sources.get(base), method, donor.getValue(), match.get(0)) : null;
                    if (under != null) {
                        swap = under;
                        origins.add(donor.getKey());
                        break;
                    }
                }
                // A member no donor has another version of stays: what is wrong with it may follow
                // from a member that has one.
                if (swap != null) {
                    swaps.add(swap);
                }
            }
            if (swaps.isEmpty()) {
                return false;
            }
            SourceSplicer next = SourceSplicer.parse(current.apply(swaps));
            if (next == null) {
                return false;
            }
            kept = current;
            keptBad = bad;
            keptOrigins = before;
            current = next;
        }
        return false;
    }

    /** The methods of a source that javac rejects or that came out different; null when that cannot be told. */
    private static List<SourceSplicer.Method> badMethods(SourceSplicer current, CompilePool.Outcome outcome, Evaluation evaluation,
            String top) {
        List<SourceSplicer.Method> bad = new ArrayList<>();
        if (!outcome.ok) {
            if (outcome.errorLines.isEmpty()) {
                return null;
            }
            for (long line : outcome.errorLines) {
                SourceSplicer.Method method = current.atLine(line);
                if (method == null) {
                    return null;
                }
                if (!bad.contains(method)) {
                    bad.add(method);
                }
            }
        } else {
            if (evaluation.result.structural) {
                return null;
            }
            for (List<String> differing : evaluation.result.differingMethods) {
                List<SourceSplicer.Method> found = locate(current, evaluation.compiled, top, differing.get(0), differing.get(1), differing.get(2), 0);
                if (found.isEmpty()) {
                    return null;
                }
                for (SourceSplicer.Method method : found) {
                    if (!bad.contains(method)) {
                        bad.add(method);
                    }
                }
            }
        }
        return bad;
    }

    /** The source methods that contain a compiled method: itself, or the method enclosing its lambda or anonymous class. */
    private static List<SourceSplicer.Method> locate(SourceSplicer source, Map<String, ClassNode> compiled, String top,
            String owner, String name, String desc, int depth) {
        ClassNode node = compiled.get(owner);
        if (node == null || depth > 16) {
            return List.of();
        }
        if (node.outerClass != null) {
            if (node.outerMethod != null) {
                return locate(source, compiled, top, node.outerClass, node.outerMethod, node.outerMethodDesc, depth + 1);
            }
            // An anonymous class outside every method belongs to a field's initializer.
            ClassNode outer = compiled.get(node.outerClass);
            String field = outer == null || outer.outerClass != null ? null : fieldMadeWith(outer, owner);
            String outerSimple = Names.simpleOf(node.outerClass);
            if (field == null || !outerSimple.equals(top) && !outerSimple.startsWith(top + "$")) {
                return List.of();
            }
            return source.find(outerSimple.replace('$', '.'), SourceSplicer.FIELD + field, null);
        }
        String simple = Names.simpleOf(owner);
        if (!simple.equals(top) && !simple.startsWith(top + "$")) {
            return List.of();
        }
        String classPath = simple.replace('$', '.');
        if (name.startsWith("lambda$")) {
            String[] parts = name.split("\\$");
            if (parts.length < 3 || parts[1].equals("static")) {
                return List.of();
            }
            return source.find(classPath, parts[1].equals("new") ? "<init>" : parts[1], null);
        }
        if (name.equals("<clinit>")) {
            return List.of();
        }
        for (org.objectweb.asm.tree.MethodNode m : node.methods) {
            if (m.name.equals(name) && m.desc.equals(desc) && (m.access & org.objectweb.asm.Opcodes.ACC_SYNTHETIC) != 0) {
                return List.of();
            }
        }
        return source.find(classPath, name, SourceSplicer.simpleTypes(desc));
    }

    /** The field of {@code outer} whose initializer creates {@code made}: the first one stored after the object is made. */
    private static String fieldMadeWith(ClassNode outer, String made) {
        for (org.objectweb.asm.tree.MethodNode method : outer.methods) {
            if (!method.name.equals("<clinit>") && !method.name.equals("<init>")) {
                continue;
            }
            boolean seen = false;
            for (org.objectweb.asm.tree.AbstractInsnNode insn : method.instructions) {
                if (insn.getOpcode() == org.objectweb.asm.Opcodes.NEW && ((org.objectweb.asm.tree.TypeInsnNode) insn).desc.equals(made)) {
                    seen = true;
                } else if (seen && (insn.getOpcode() == org.objectweb.asm.Opcodes.PUTSTATIC || insn.getOpcode() == org.objectweb.asm.Opcodes.PUTFIELD)
                        && ((org.objectweb.asm.tree.FieldInsnNode) insn).owner.equals(outer.name)) {
                    return ((org.objectweb.asm.tree.FieldInsnNode) insn).name;
                }
            }
        }
        return null;
    }

    private static int rank(Ledger.Status status) {
        return switch (status) {
            case LIBRARY -> 5;
            case VERIFIED -> 4;
            case MISMATCH -> 3;
            case COMPILE_ERROR -> 2;
            case NO_SOURCE -> 1;
            case PENDING -> 0;
        };
    }

    /** Keeps the best result per unit: a later, worse attempt never replaces an earlier, better one. */
    private synchronized void record(String unit, Ledger.Status status, String decompiler, String compiler,
            String tolerated, String reason, String detail) {
        Ledger.Entry entry = ledger.entries.get(unit);
        if (rank(status) > rank(entry.status)) {
            entry.status = status;
            entry.source = decompiler;
            entry.compiler = compiler;
            // Not an allowance of the comparison, but said in the same place: these classes need a second source.
            entry.tolerated = status == Ledger.Status.VERIFIED && !orphans(unit).isEmpty()
                    ? (tolerated.isEmpty() ? "" : tolerated + ",") + Orphans.OWN_SOURCE : tolerated;
            if (status == Ledger.Status.VERIFIED && laterPlatform.contains(unit) && !compiler.equals("jdk8")) {
                entry.tolerated = (entry.tolerated.isEmpty() ? "" : entry.tolerated + ",") + LATER_PLATFORM;
            }
            entry.reason = reason;
            entry.detail = detail;
        }
        if (attempts != null) {
            try {
                attempts.write(String.join("\t", unit, decompiler, compiler, status.name(), reason,
                        detail.replace("\t", " ").replace("\r", "").replace("\n", "\\n")));
                attempts.write('\n');
            } catch (IOException ignored) {
                // The attempt log is a convenience for `show`; the ledger is what counts.
            }
        }
    }

    // ------------------------------------------------------------ export

    /** Copies the sources of confirmed units, with the mapping and ledger, into one folder. */
    int export(Path target, boolean everything) throws IOException {
        Files.createDirectories(target);
        int copied = 0;
        for (Ledger.Entry entry : ledger.entries.values()) {
            boolean verified = entry.status == Ledger.Status.VERIFIED;
            if (!verified && !(everything && !entry.source.isEmpty() && entry.status != Ledger.Status.LIBRARY)) {
                continue;
            }
            Path source = sourceFile(entry.source, entry.unit);
            if (!Files.isRegularFile(source)) {
                continue;
            }
            Path destination = target.resolve(verified ? "verified" : "unverified").resolve(entry.unit + ".java");
            Files.createDirectories(destination.getParent());
            Files.copy(source, destination, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            copied++;
            Path orphans = orphanSource(source);
            if (!orphans(entry.unit).isEmpty() && Files.isRegularFile(orphans)) {
                Path beside = target.resolve(verified ? "verified-orphans" : "unverified-orphans").resolve(entry.unit + ".java");
                Files.createDirectories(beside.getParent());
                Files.copy(orphans, beside, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            }
        }
        Files.copy(mappingFile(), target.resolve("mapping.tiny"), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        Files.copy(ledgerFile(), target.resolve("ledger.tsv"), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        return copied;
    }

    // ------------------------------------------------------------ self-check

    /**
     * Renames every class and renames it back; the result must equal the original exactly. This is
     * what makes a match in the renamed namespace a statement about the original class.
     */
    int selfCheck() throws IOException {
        Map<String, byte[]> renamed = new java.util.concurrent.ConcurrentHashMap<>();
        index.classes.keySet().parallelStream().forEach(name ->
                renamed.put(mapping.mapClass(name), JarRemapper.remapClass(index.bytes(name), mapping, false)));
        if (renamed.size() != index.classes.size()) {
            out.accept("Renaming is not one-to-one: " + (index.classes.size() - renamed.size()) + " class names collide.");
            return index.classes.size() - renamed.size();
        }
        Mapping inverse = mapping.inverse(JarIndex.of(renamed));
        AtomicInteger failures = new AtomicInteger();
        index.classes.keySet().parallelStream().forEach(name -> {
            byte[] back = JarRemapper.remapClass(renamed.get(mapping.mapClass(name)), inverse, false);
            ClassNode a = ClassDiff.read(index.bytes(name));
            ClassNode b = ClassDiff.read(back);
            ClassDiff.Result result = ClassDiff.compare(Map.of(a.name, a), Map.of(b.name, b));
            if (!result.matches() || !result.tolerated.isEmpty()) {
                if (failures.incrementAndGet() <= 10) {
                    out.accept("  " + name + ": " + (result.diffs.isEmpty() ? result.tolerated.toString() : result.diffs.get(0)));
                }
            }
        });
        return failures.get();
    }

    // ------------------------------------------------------------ helpers

    static String sha256(Path file) throws IOException {
        try (InputStream in = Files.newInputStream(file)) {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] buffer = new byte[1 << 16];
            for (int n; (n = in.read(buffer)) > 0;) {
                digest.update(buffer, 0, n);
            }
            StringBuilder hex = new StringBuilder();
            for (byte b : digest.digest()) {
                hex.append(String.format("%02x", b));
            }
            return hex.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IOException(e);
        }
    }

    static void deleteTree(Path root) {
        if (!Files.exists(root)) {
            return;
        }
        try (Stream<Path> walk = Files.walk(root)) {
            walk.sorted(Comparator.reverseOrder()).forEach(p -> {
                try {
                    Files.deleteIfExists(p);
                } catch (IOException ignored) {
                    // Leftover scratch files are harmless and are overwritten by the next run.
                }
            });
        } catch (IOException ignored) {
            // Same as above.
        }
    }

    @Override
    public void close() {
        closePools();
        if (hierarchy != null) {
            hierarchy.close();
        }
    }
}
