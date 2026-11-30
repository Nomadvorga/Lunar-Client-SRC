// Offline, bounded dependency evidence. Compile beside the unchanged BytecodeIndex.java.
// No target class loading, execution, dispatch inference, or classpath synthesis.
import java.io.*;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;
import java.util.zip.*;
import javax.tools.ToolProvider;

public final class RecoveryDependencyFrontier {
    static final String BUILD = "fabric-mod/build/deobfuscation/roundtrip-agent-dependency-frontier-v4";
    static final Set<String> KINDS = new TreeSet<>(List.of("inheritance", "interfaces", "descriptor",
            "annotation", "methodcode", "bootstrap", "metadata", "reflectionstring"));
    static final int MAX_BYTES = 8 * 1024 * 1024, MAX_EDGES = 100_000, MAX_NAMES = 1_000_000;
    static final Pattern DESCRIPTOR_CLASS = Pattern.compile("L([^;]+);");
    static final Pattern CLASS_STRING = Pattern.compile("(?:[A-Za-z_$][A-Za-z0-9_$]*[./])+[A-Za-z_$][A-Za-z0-9_$]*");
    static Path workspace;

    public static void main(String[] args) {
        try {
            workspace = Path.of("").toRealPath();
            require(Files.isDirectory(workspace.resolve("fabric-mod/tools/deobfuscation")), "run from workspace root");
            if (args.length == 0 || Arrays.equals(args, new String[]{"--help"})) {
                System.out.println("RecoveryDependencyFrontier --jar JAR --expect-jar-sha SHA --roots FILE --max-depth 0..8 --max-classes 1..200 --edge-kinds inheritance,interfaces,descriptor,annotation,methodcode,bootstrap,metadata,reflectionstring --evidence PIN_MANIFEST --out NEW_TASK_BUILD_DIR [--dep REAL_JAR ...] [--source-root candidate=DIR|decompiled=DIR ...]\nRecoveryDependencyFrontier --self-test --out NEW_TASK_BUILD_DIR\nmax-classes bounds expanded ORIGINAL classes, not terminal reference names; supplied/JDK classes are leaves. Strings never expand. Exit 0: report written (not closure); 2: invalid input/fatal error.");
                return;
            }
            if (args.length == 3 && args[0].equals("--self-test") && args[1].equals("--out")) {
                selfTest(newOutput(Path.of(args[2]))); return;
            }
            Options o = options(args);
            Path output = newOutput(o.out);
            try (Universe u = new Universe(o.jar, o.deps, true)) {
                require(u.original.sha.equals(o.expected), "original SHA mismatch");
                Evidence evidence = new Evidence(o.evidence, o.expected);
                Graph g = new Graph(u, o.roots, o.depth, o.classes, o.kinds, evidence, o.sourceRoots);
                g.walk();
                List<Object> inputs = new ArrayList<>(evidence.inputs);
                inputs.add(pin("original", o.jar)); inputs.add(pin("roots", o.rootsFile));
                inputs.add(pin("evidence-manifest", o.evidence));
                inputs.add(pin("tool", workspace.resolve("fabric-mod/tools/deobfuscation/RecoveryDependencyFrontier.java")));
                inputs.add(pin("readonly-parser", workspace.resolve("fabric-mod/tools/deobfuscation/BytecodeIndex.java")));
                for (Archive a : u.deps) inputs.add(pin("supplied-dependency", a.path));
                inputs.add(pin("platform-image", Path.of(System.getProperty("java.home"), "lib", "modules")));
                for (Path p : g.sourceFiles) inputs.add(pin("source-origin-not-proof", p));
                inputs.sort(Comparator.comparing(RecoveryDependencyFrontier::json));
                Map<String,Object> manifest = obj("schema", "dependency-frontier-inputs-v4", "inputs", inputs,
                        "roots", new ArrayList<>(o.roots), "max_depth", o.depth, "max_classes", o.classes,
                        "edge_kinds", new ArrayList<>(o.kinds), "source_roots", o.sourceRoots,
                        "java_version", System.getProperty("java.version"), "archive_policy", "exact base entry; multi-release variants are inventoried but never overlaid");
                String manifestText = json(manifest) + "\n";
                // Fail closed on changing evidence, source inputs, archives, or tools before publishing.
                for (Object input : inputs) verifyPin(map(input));
                write(output.resolve("manifest.json"), manifestText);
                String digest = BytecodeIndex.sha(output.resolve("manifest.json"));
                write(output.resolve("manifest.sha256"), digest + "  manifest.json\n");
                write(output.resolve("report.json"), json(g.report(digest)) + "\n");
                write(output.resolve("barriers.json"), json(obj("schema", "dependency-frontier-barriers-v4", "manifest_sha256", digest,
                        "priority_policy", "MISSING/AMBIGUOUS first; then unproved original source recovery; shortest typed witness before lexical owner; reflection excluded",
                        "barriers", g.barriers())) + "\n");
                System.out.println(json(obj("expanded", g.expanded, "typed_edges", g.typedEdges(), "terminal_and_workset_owners", g.nodes.size(),
                        "barriers", g.barriers().size(), "max_classes_hit", g.classLimit, "manifest_sha256", digest,
                        "runtime_proven", false, "closure_proven", false)));
            }
        } catch (Exception e) {
            System.err.println("RecoveryDependencyFrontier: " + e.getClass().getSimpleName() + ": " + e.getMessage());
            System.exit(2);
        }
    }

    record Options(Path jar, String expected, Path rootsFile, SortedSet<String> roots, int depth, int classes,
                   SortedSet<String> kinds, Path evidence, Path out, List<Path> deps, List<String> sourceRoots) {}
    static Options options(String[] args) throws Exception {
        Map<String,String> single = new TreeMap<>(); List<Path> deps = new ArrayList<>(); List<String> sourceRoots = new ArrayList<>();
        for (int i = 0; i < args.length; i += 2) {
            require(i + 1 < args.length, "option requires a value");
            String k = args[i], v = args[i + 1];
            if (k.equals("--dep")) deps.add(real(Path.of(v)));
            else if (k.equals("--source-root")) {
                require(v.startsWith("candidate=") || v.startsWith("decompiled="), "source-root requires candidate= or decompiled=");
                real(Path.of(v.substring(v.indexOf('=') + 1))); sourceRoots.add(v.replace('\\', '/'));
            } else {
                require(Set.of("--jar", "--expect-jar-sha", "--roots", "--max-depth", "--max-classes", "--edge-kinds", "--evidence", "--out").contains(k), "unknown option " + k);
                require(single.put(k, v) == null, "duplicate option " + k);
            }
        }
        require(single.size() == 8, "all eight bounded selection/input/output options are required");
        int depth = Integer.parseInt(single.get("--max-depth")), classes = Integer.parseInt(single.get("--max-classes"));
        require(depth >= 0 && depth <= 8 && classes >= 1 && classes <= 200, "invalid traversal budget");
        SortedSet<String> kinds = new TreeSet<>(List.of(single.get("--edge-kinds").split(",", -1)));
        require(!kinds.isEmpty() && KINDS.containsAll(kinds), "invalid edge kinds");
        Path rootsFile = real(Path.of(single.get("--roots"))); SortedSet<String> roots = new TreeSet<>();
        require(Files.size(rootsFile) <= 65536, "roots file too large");
        for (String line : Files.readAllLines(rootsFile, StandardCharsets.UTF_8)) {
            if (line.isBlank() || line.startsWith("#")) continue;
            owner(line); require(roots.add(line), "duplicate exact root");
        }
        require(!roots.isEmpty() && roots.size() <= classes, "roots exceed class budget or empty");
        require(single.get("--expect-jar-sha").matches("[0-9a-f]{64}"), "invalid expected SHA");
        require(deps.size() <= 32 && new HashSet<>(deps).size() == deps.size(), "duplicate/too many dependencies");
        Collections.sort(deps); Collections.sort(sourceRoots);
        return new Options(real(Path.of(single.get("--jar"))), single.get("--expect-jar-sha"), rootsFile, roots, depth, classes,
                kinds, real(Path.of(single.get("--evidence"))), Path.of(single.get("--out")), deps, sourceRoots);
    }

    static Path real(Path p) throws Exception { return workspace.resolve(p).normalize().toRealPath(); }
    static String label(Path p) { p = p.toAbsolutePath().normalize(); return (p.startsWith(workspace) ? workspace.relativize(p) : p).toString().replace('\\','/'); }
    static void owner(String s) throws Exception {
        BytecodeIndex.className(s, false);
        require(!s.endsWith(".class") && !s.contains("\\") && !s.contains(":") && !s.contains("..") && s.length() <= 4096 && s.chars().noneMatch(Character::isISOControl), "expected exact slash-separated owner");
    }
    static Path newOutput(Path p) throws Exception {
        p = workspace.resolve(p).normalize().toAbsolutePath();
        require(p.startsWith(workspace.resolve(BUILD)) && !p.equals(workspace.resolve(BUILD)), "output outside dedicated new build subtree");
        require(!Files.exists(p, LinkOption.NOFOLLOW_LINKS), "output already exists; inspect receipts, do not replay");
        BytecodeIndex.localOutput(p); Files.createDirectories(p); return p;
    }
    static void require(boolean v, String s) throws IOException { if (!v) throw new IOException(s); }
    static void write(Path p, String s) throws Exception { Files.writeString(p, s, StandardCharsets.UTF_8, StandardOpenOption.CREATE_NEW); }
    static Map<String,Object> pin(String role, Path p) throws Exception { return obj("role", role, "path", label(p), "bytes", Files.size(p), "sha256", BytecodeIndex.sha(p)); }
    static void verifyPin(Map<String,Object> p) throws Exception {
        Path path = real(Path.of(str(p, "path"))); require(BytecodeIndex.sha(path).equals(str(p, "sha256")), "pinned input changed: " + label(path));
    }

    // Only exact base archive entry names are candidates for resolution. Never flatten '$' or use prefixes.
    static final class Archive implements AutoCloseable {
        final Path path; final String sha, kind; final ZipFile zip;
        final Map<String,List<ZipEntry>> entries = new TreeMap<>(); int versioned;
        Archive(Path path, String kind) throws Exception {
            this.path = path; this.kind = kind; sha = BytecodeIndex.sha(path); zip = new ZipFile(path.toFile());
            int n = 0;
            Enumeration<? extends ZipEntry> allEntries = zip.entries();
            while (allEntries.hasMoreElements()) {
                ZipEntry e = allEntries.nextElement();
                require(++n <= MAX_NAMES, "archive entry bound exceeded");
                if (e.isDirectory() || !e.getName().endsWith(".class")) continue;
                if (e.getName().startsWith("META-INF/versions/")) { versioned++; continue; }
                String name = e.getName().substring(0, e.getName().length() - 6); owner(name);
                entries.computeIfAbsent(name, k -> new ArrayList<>()).add(e);
            }
        }
        byte[] bytes(String owner) throws Exception {
            List<ZipEntry> es = entries.get(owner); require(es != null && es.size() == 1, "ambiguous/nonexistent exact entry");
            ZipEntry e = es.get(0); require(e.getSize() <= MAX_BYTES, "class exceeds 8 MiB");
            try (InputStream in = zip.getInputStream(e)) {
                byte[] b = in.readNBytes(MAX_BYTES + 1); require(b.length <= MAX_BYTES, "class exceeds 8 MiB"); return b;
            }
        }
        public void close() throws IOException { zip.close(); }
    }
    record Resolved(String kind, List<String> origins, Archive archive) {}
    static final class Universe implements AutoCloseable {
        final Archive original; final List<Archive> deps = new ArrayList<>();
        final Map<String,List<String>> platform = new TreeMap<>();
        // Archive and platform indexes are immutable for this Universe's lifetime.
        // Resolution is requested once per edge occurrence today, so cache the exact
        // deterministic result rather than rebuilding/scanning the archive list.
        final Map<String,Resolved> resolutions = new HashMap<>();
        Universe(Path jar, List<Path> supplied, boolean jrt) throws Exception {
            original = new Archive(jar, "ORIGINAL");
            for (Path p : supplied) { require(!p.equals(jar), "original cannot be a supplied dependency"); deps.add(new Archive(p, "SUPPLIED")); }
            if (jrt) {
                FileSystem fs = FileSystems.getFileSystem(URI.create("jrt:/"));
                try (var paths = Files.walk(fs.getPath("/modules"))) {
                    // resolve() sorts the final origins. Sorting every JRT class path here
                    // adds a large allocation and O(n log n) pass without changing output.
                    for (Path p : paths.filter(Files::isRegularFile).filter(p -> p.toString().endsWith(".class")).toList()) {
                        String[] parts = p.toString().replace('\\','/').split("/", 4);
                        String name = parts[3].substring(0, parts[3].length() - 6);
                        platform.computeIfAbsent(name, k -> new ArrayList<>()).add("jrt:/modules/" + parts[2] + "/" + parts[3]);
                    }
                }
            }
        }
        Resolved resolve(String name) {
            return resolutions.computeIfAbsent(name, this::resolveUncached);
        }
        Resolved resolveUncached(String name) {
            List<String> origins = new ArrayList<>(); Archive chosen = null;
            List<Archive> all = new ArrayList<>(); all.add(original); all.addAll(deps);
            for (Archive a : all) {
                List<ZipEntry> es = a.entries.get(name);
                if (es != null) for (int i = 0; i < es.size(); i++) {
                    origins.add(a.kind + ":" + label(a.path) + "!/" + es.get(i).getName() + (es.size() > 1 ? "#duplicate-" + (i + 1) : "")); chosen = a;
                }
            }
            origins.addAll(platform.getOrDefault(name, List.of())); Collections.sort(origins);
            if (origins.size() > 1) return new Resolved("AMBIGUOUS", origins, null);
            if (origins.isEmpty()) return new Resolved("MISSING", origins, null);
            return new Resolved(chosen == null ? "PLATFORM" : chosen.kind, origins, chosen);
        }
        public void close() throws IOException { original.close(); for (Archive a : deps) a.close(); }
    }

    record Ref(String target, String kind, String site) {}
    static final class Extractor {
        final List<Ref> refs = new ArrayList<>(); final SortedSet<String> opaque = new TreeSet<>();
        final BytecodeIndex.Parser parser; final BytecodeIndex.Data data; final BytecodeIndex.Pool cp;
        Extractor(byte[] b, String name) throws Exception {
            parser = new BytecodeIndex.Parser(b, name + ".class", 0); data = parser.parse(); cp = parser.cp;
            require(data.name.equals(name), "exact entry/declared-owner mismatch");
            for (var r : data.rows.get("inheritance.csv")) add(r.get(3), r.get(2).equals("extends") ? "inheritance" : "interfaces", r.get(2));
            for (var r : data.rows.get("fields.csv")) descriptor(r.get(3), "descriptor", "field:" + r.get(2));
            for (var r : data.rows.get("methods.csv")) {
                descriptor(r.get(3), "descriptor", "method:" + r.get(2) + r.get(3));
                if (!r.get(11).isEmpty()) for (String ex : r.get(11).split(";")) add(ex, "descriptor", "throws:" + r.get(2) + r.get(3));
            }
            for (var r : data.rows.get("references.csv")) {
                String site = r.get(2) + r.get(3) + "@" + r.get(4) + ":" + r.get(5) + ":" + r.get(6);
                add(r.get(8), "methodcode", site + ":owner"); descriptor(r.get(10), "methodcode", site + ":operand-descriptor");
            }
            for (var r : data.rows.get("exception-handlers.csv")) add(r.get(7), "methodcode", r.get(2) + r.get(3) + "@handler:" + r.get(6));
            for (var r : data.rows.get("bootstrap-linkage.csv")) {
                String site = "bsm:" + r.get(2) + ":" + r.get(3) + ":arg:" + r.get(4) + ":" + r.get(6);
                add(r.get(8), "bootstrap", site + ":owner"); descriptor(r.get(10), "bootstrap", site + ":descriptor");
            }
            // This scans CONSTANT_String, never all UTF8/CONSTANT_Class entries. It proves no reflection or use.
            for (int i = 1; i < cp.tags.length; i++) if (cp.tags[i] == 8) {
                String s = cp.utf(cp.first(i));
                if (CLASS_STRING.matcher(s).matches()) add(s.replace('.', '/'), "reflectionstring", "constant-pool-string:" + i + ":nonproven-not-use-analysis");
                else if (s.startsWith("[")) try { BytecodeIndex.descriptor(s, false); descriptor(s, "reflectionstring", "constant-pool-array-string:" + i + ":nonproven"); } catch (IOException ignored) { }
            }
            // Supplement only attribute framing/annotations/metadata using the SAME Reader/Pool, not a second bytecode parser.
            BytecodeIndex.Reader in = new BytecodeIndex.Reader(b); in.skip(8); new BytecodeIndex.Pool(in, parser.major);
            in.skip(6); in.skip(in.u2() * 2);
            members(in, "field"); members(in, "method"); attributes(in, "class", 0); in.done();
        }
        void add(String name, String kind, String site) throws Exception {
            if (name.isEmpty()) return;
            if (name.startsWith("[")) { descriptor(name, kind, site); return; }
            owner(name); refs.add(new Ref(name, kind, site)); require(refs.size() <= MAX_EDGES, "per-class reference bound exceeded");
        }
        void descriptor(String desc, String kind, String site) throws Exception {
            if (desc.isEmpty()) return;
            BytecodeIndex.descriptor(desc, desc.startsWith("("));
            Matcher m = DESCRIPTOR_CLASS.matcher(desc); while (m.find()) add(m.group(1), kind, site);
        }
        void members(BytecodeIndex.Reader in, String context) throws Exception {
            int n = in.u2();
            for (int i = 0; i < n; i++) { in.u2(); String name = cp.utf(in.u2()), desc = cp.utf(in.u2()); attributes(in, context + ":" + name + desc, 0); }
        }
        void attributes(BytecodeIndex.Reader in, String context, int depth) throws Exception {
            require(depth <= 32, "attribute nesting bound exceeded"); int n = in.u2();
            for (int i = 0; i < n; i++) {
                String attr = cp.utf(in.u2()), site = context + ":" + attr; BytecodeIndex.Reader a = in.slice(in.u4());
                switch (attr) {
                    case "RuntimeVisibleAnnotations", "RuntimeInvisibleAnnotations" -> { int c = a.u2(); for (int j = 0; j < c; j++) annotation(a, site, 0); }
                    case "RuntimeVisibleParameterAnnotations", "RuntimeInvisibleParameterAnnotations" -> { int c = a.u1(); for (int j = 0; j < c; j++) { int k = a.u2(); for (int x = 0; x < k; x++) annotation(a, site + ":parameter:" + j, 0); } }
                    case "RuntimeVisibleTypeAnnotations", "RuntimeInvisibleTypeAnnotations" -> { int c = a.u2(); for (int j = 0; j < c; j++) { typeTarget(a); a.skip(a.u1() * 2); annotation(a, site + ":type-use:" + j, 0); } }
                    case "AnnotationDefault" -> element(a, site, 0);
                    case "Code" -> { a.skip(4); a.skip(Math.toIntExact(a.u4())); a.skip(a.u2() * 8); attributes(a, site, depth + 1); }
                    case "InnerClasses" -> {
                        int c = a.u2(); for (int j = 0; j < c; j++) { int inner = a.u2(), outer = a.u2(); a.skip(4); if (inner != 0) add(cp.cls(inner), "metadata", site + ":inner"); if (outer != 0) add(cp.cls(outer), "metadata", site + ":outer"); }
                    }
                    case "EnclosingMethod", "NestHost" -> { add(cp.cls(a.u2()), "metadata", site); if (attr.equals("EnclosingMethod")) { int nt = a.u2(); if (nt != 0) { cp.expect(nt, 12); descriptor(cp.utf(cp.second(nt)), "metadata", site + ":descriptor"); } } }
                    case "NestMembers", "PermittedSubclasses" -> { int c = a.u2(); for (int j = 0; j < c; j++) add(cp.cls(a.u2()), "metadata", site); }
                    case "Record" -> { int c = a.u2(); for (int j = 0; j < c; j++) { String name = cp.utf(a.u2()); descriptor(cp.utf(a.u2()), "descriptor", site + ":" + name); attributes(a, site + ":" + name, depth + 1); } }
                    default -> { if (!Set.of("BootstrapMethods", "Exceptions", "ConstantValue", "SourceFile", "LineNumberTable", "Synthetic", "Deprecated", "MethodParameters").contains(attr)) opaque.add(attr); a.skip(a.end - a.p); }
                }
                a.done();
            }
        }
        void annotation(BytecodeIndex.Reader a, String site, int depth) throws Exception {
            require(depth <= 32, "annotation depth bound exceeded"); descriptor(cp.utf(a.u2()), "annotation", site + ":type");
            int n = a.u2(); for (int i = 0; i < n; i++) { String name = cp.utf(a.u2()); element(a, site + ":" + name, depth + 1); }
        }
        void element(BytecodeIndex.Reader a, String site, int depth) throws Exception {
            require(depth <= 32, "annotation value depth bound exceeded");
            switch (a.u1()) {
                case 'B','C','D','F','I','J','S','Z','s' -> a.u2();
                case 'e' -> { descriptor(cp.utf(a.u2()), "annotation", site + ":enum"); cp.utf(a.u2()); }
                case 'c' -> { String s = cp.utf(a.u2()); if (!s.equals("V")) descriptor(s, "annotation", site + ":class-literal"); }
                case '@' -> annotation(a, site + ":nested", depth + 1);
                case '[' -> { int n = a.u2(); for (int i = 0; i < n; i++) element(a, site + ":array", depth + 1); }
                default -> throw new IOException("invalid annotation element tag");
            }
        }
        void typeTarget(BytecodeIndex.Reader a) throws Exception {
            switch (a.u1()) {
                case 0x00,0x01,0x16 -> a.skip(1);
                case 0x10,0x11,0x12,0x17,0x42,0x43,0x44,0x45,0x46 -> a.skip(2);
                case 0x13,0x14,0x15 -> { }
                case 0x40,0x41 -> a.skip(a.u2() * 6);
                case 0x47,0x48,0x49,0x4a,0x4b -> a.skip(3);
                default -> throw new IOException("invalid type annotation target");
            }
        }
    }

    // Raw immutable evidence is SHA-pinned, never imported into or written back to a ledger.
    static final class Evidence {
        final List<Object> inputs = new ArrayList<>();
        final Map<String,List<Map<String,Object>>> observations = new TreeMap<>();
        Evidence() {}
        Evidence(Path manifest, String jarSha) throws Exception {
            Map<String,Object> spec = readJson(manifest);
            require(str(spec, "schema").equals("dependency-frontier-evidence-pins-v4"), "wrong evidence pin schema");
            Map<String,Map<String,Object>> docs = new TreeMap<>(); Map<String,String> paths = new TreeMap<>();
            for (Object item : list(spec.get("files"))) {
                Map<String,Object> pin = map(item); verifyPin(pin); inputs.add(pin);
                String role = str(pin, "role"); require(docs.put(role, readJson(real(Path.of(str(pin,"path"))))) == null, "duplicate evidence role"); paths.put(role, str(pin,"path"));
            }
            require(docs.keySet().containsAll(Set.of("plain-ledger", "frame-index", "adapted-handoffs", "f3-resume", "f3-strict")), "required immutable evidence roles missing");
            for (var e : docs.entrySet()) require(str(e.getValue(), "original_jar_sha256").equals(jarSha), "evidence original SHA mismatch: " + e.getKey());
            Map<String,Object> ledger = docs.get("plain-ledger");
            require(str(ledger,"pipeline").equals("ordinary-source-compilation"), "plain ledger pipeline mismatch");
            for (Object item : list(ledger.get("classes"))) {
                Map<String,Object> c = map(item); String entry = str(c,"entry");
                for (Object raw : list(c.get("observations"))) {
                    Map<String,Object> o = map(raw);
                    observe(entry, obj("pipeline", "plain", "status", str(o,"status"), "original_sha256", str(o,"original_sha256"),
                            "candidate_sha256", str(o,"recompiled_sha256"), "batch", str(o,"batch"), "complete_batch_match", o.get("complete_batch_match"),
                            "evidence", paths.get("plain-ledger"), "report_sha256", str(o,"report_sha256"), "comparison_sha256", str(o,"comparison_sha256")));
                }
            }
            Map<String,Object> index = docs.get("frame-index");
            require(str(index,"status").equals("SELECTED_POSTBUILD_ADAPTED_PIPELINE_MATCH") && Boolean.TRUE.equals(index.get("protected_inputs_unchanged")), "frame final index not accepted");
            require(str(map(index.get("handoffs")),"evidence").equals(paths.get("adapted-handoffs")), "handoff not referenced by final index");
            require(str(map(index.get("f3")),"current_safety_and_byte_identity_evidence").equals(paths.get("f3-resume")), "F3 resume not referenced by final index");
            for (Object item : list(docs.get("adapted-handoffs").get("results"))) {
                Map<String,Object> group = map(item);
                require(str(group,"status").equals("POSTBUILD_ADAPTED_PIPELINE_MATCH"), "unaccepted adapted group");
                for (Object raw : list(group.get("all_selected_results"))) adapted(map(raw), paths.get("adapted-handoffs"), "names+uniform-compact-v1");
            }
            Map<String,Object> resume = docs.get("f3-resume"), strict = docs.get("f3-strict");
            require(str(resume,"strict_proof_mode").equals("CARRIED_FORWARD_BYTE_IDENTICAL_INPUTS"), "F3 byte identity missing");
            boolean strictPin = false;
            for (Object raw : list(resume.get("strict_reports"))) {
                Map<String,Object> p = map(raw);
                if (str(p,"kind").equals("original-to-pruned")) {
                    require(BytecodeIndex.sha(real(Path.of(paths.get("f3-strict")))).equals(str(p,"sha256")), "F3 strict pin mismatch"); strictPin = true;
                }
            }
            require(strictPin, "F3 strict linkage missing");
            for (Object raw : list(strict.get("results"))) {
                Map<String,Object> o = map(raw); boolean identical = false;
                for (Object h : list(resume.get("selected_hashes"))) {
                    Map<String,Object> m = map(h);
                    if (str(m,"entry").equals(str(o,"entry")) && str(m,"pruned_sha256").equals(str(o,"recompiled_sha256")) && Boolean.TRUE.equals(m.get("byte_identical_to_accepted_strict_output"))) identical = true;
                }
                require(identical, "F3 carried forward selected hash mismatch"); adapted(o, paths.get("f3-strict"), "uniform-compact-v1:carried-forward-byte-identity");
            }
        }
        void observe(String entry, Map<String,Object> o) throws Exception {
            require(entry.endsWith(".class"), "invalid evidence entry"); String name = entry.substring(0, entry.length() - 6); owner(name);
            observations.computeIfAbsent(name, k -> new ArrayList<>()).add(o);
        }
        void adapted(Map<String,Object> o, String path, String policy) throws Exception {
            require(str(o,"status").equals("MATCH") && list(o.get("differences")).isEmpty(), "adapted result is not strict MATCH");
            observe(str(o,"entry"), obj("pipeline", "adapted", "status", "MATCH", "original_sha256", str(o,"original_sha256"),
                    "candidate_sha256", str(o,"recompiled_sha256"), "evidence", path, "policy", policy));
        }
    }

    static final class Node {
        final String owner; final Resolved resolved; Integer depth; List<String> witness;
        boolean expanded; String stop = "reference_only", sha = "", recovery = "not-applicable";
        final List<Object> sourceOrigins = new ArrayList<>(), observations = new ArrayList<>();
        Node(String name, Resolved r) { owner = name; resolved = r; }
        Map<String,Object> json() { return obj("owner", owner, "resolution", resolved.kind, "origins", resolved.origins, "depth", depth,
                "typed_witness", witness, "expanded", expanded, "stop", stop, "original_class_sha256", sha,
                "recovery", recovery, "source_origins", sourceOrigins, "observations", observations); }
    }
    static final class Edge {
        final String from, to, kind; int occurrences; final SortedSet<String> sites = new TreeSet<>();
        Edge(String from, Ref r) { this.from = from; to = r.target; kind = r.kind; }
        void hit(String site) { occurrences++; sites.add(site); if (sites.size() > 3) sites.remove(sites.last()); }
        Map<String,Object> json() { return obj("from", from, "to", to, "kind", kind, "occurrences", occurrences, "sample_sites", new ArrayList<>(sites), "proves_runtime_use", false); }
    }
    static final class Graph {
        final Universe u; final SortedSet<String> roots, kinds; final int maxDepth, maxClasses; final Evidence evidence;
        final List<String> sourceRoots; final SortedMap<String,Node> nodes = new TreeMap<>(); final SortedMap<String,Edge> edges = new TreeMap<>();
        final SortedSet<Path> sourceFiles = new TreeSet<>(); final SortedSet<String> opaque = new TreeSet<>();
        final Map<Path,String> sourceHashes = new HashMap<>();
        final Map<String,Path> resolvedSourceRoots = new HashMap<>();
        int expanded; boolean classLimit;
        Graph(Universe u, SortedSet<String> roots, int depth, int classes, SortedSet<String> kinds, Evidence evidence, List<String> sourceRoots) throws Exception {
            this.u = u; this.roots = roots; this.maxDepth = depth; maxClasses = classes; this.kinds = kinds; this.evidence = evidence; this.sourceRoots = sourceRoots;
            for (String s : sourceRoots) {
                resolvedSourceRoots.put(s, real(Path.of(s.substring(s.indexOf('=') + 1))));
            }
        }
        Node node(String name) throws Exception {
            Node existing = nodes.get(name); if (existing != null) return existing;
            require(nodes.size() < MAX_EDGES, "terminal owner bound exceeded");
            Node n = new Node(name, u.resolve(name)); nodes.put(name, n);
            if (n.resolved.kind.equals("ORIGINAL")) {
                for (String s : sourceRoots) {
                    String role = s.substring(0,s.indexOf('=')); Path root = resolvedSourceRoots.get(s);
                    Path exact = root.resolve(name + ".java");
                    if (Files.isRegularFile(exact)) { source(n, exact, role, "exact-owner-source-file"); }
                    else {
                        int dollar = name.indexOf('$');
                        if (dollar >= 0) { Path outer = root.resolve(name.substring(0,dollar) + ".java"); if (Files.isRegularFile(outer)) source(n, outer, role, "enclosing-source-file-not-inner-proof"); }
                    }
                }
                boolean candidate = n.sourceOrigins.stream().map(RecoveryDependencyFrontier::map).anyMatch(m -> str(m,"role").equals("candidate") && str(m,"association").equals("exact-owner-source-file"));
                n.recovery = candidate ? "candidateonly" : "unresolved";
                List<Map<String,Object>> observations = evidence.observations.getOrDefault(name, List.of());
                if (!observations.isEmpty()) {
                    n.sha = BytecodeIndex.sha(n.resolved.archive.bytes(name)); boolean plain = false, adapted = false, validObservation = false;
                    for (Map<String,Object> o : observations) {
                        boolean valid = n.sha.equals(str(o,"original_sha256")); Map<String,Object> copy = new TreeMap<>(o); copy.put("original_hash_verified", valid); n.observations.add(copy);
                        validObservation |= valid;
                        if (valid && str(o,"status").equals("MATCH")) { plain |= str(o,"pipeline").equals("plain"); adapted |= str(o,"pipeline").equals("adapted"); }
                    }
                    if (plain) n.recovery = "matchedplain"; else if (adapted) n.recovery = "adapted"; else if (validObservation) n.recovery = "unresolved";
                }
            }
            return n;
        }
        void source(Node n, Path p, String role, String association) throws Exception {
            p = p.toRealPath(); sourceFiles.add(p);
            String hash = sourceHashes.get(p);
            if (hash == null) { hash = BytecodeIndex.sha(p); sourceHashes.put(p, hash); }
            n.sourceOrigins.add(obj("role", role, "path", label(p), "association", association, "sha256", hash));
        }
        void walk() throws Exception {
            ArrayDeque<Node> queue = new ArrayDeque<>();
            for (String root : roots) {
                Node n = node(root); require(n.resolved.kind.equals("ORIGINAL"), "root is not unique exact ORIGINAL: " + root);
                n.depth = 0; n.witness = List.of(root); queue.add(n);
            }
            while (!queue.isEmpty()) {
                Node n = queue.removeFirst();
                if (expanded >= maxClasses) { n.stop = "max_classes"; classLimit = true; continue; }
                Extractor x;
                try { byte[] b = n.resolved.archive.bytes(n.owner); n.sha = BytecodeIndex.sha(b); x = new Extractor(b, n.owner); }
                catch (Exception failure) { n.stop = "parse_failed:" + failure.getClass().getSimpleName(); continue; }
                n.expanded = true; n.stop = "expanded"; expanded++; opaque.addAll(x.opaque);
                x.refs.sort(Comparator.comparing(Ref::target).thenComparing(Ref::kind).thenComparing(Ref::site));
                for (Ref r : x.refs) {
                    if (!kinds.contains(r.kind)) continue;
                    String key = n.owner + "\0" + r.target + "\0" + r.kind;
                    Edge edge = edges.computeIfAbsent(key, k -> new Edge(n.owner, r)); edge.hit(r.site);
                    require(edges.size() <= MAX_EDGES, "edge bound exceeded"); Node to = node(r.target);
                    if (r.kind.equals("reflectionstring")) continue; // Never a traversal or blocker proof.
                    if (to.depth == null) { to.depth = n.depth + 1; var w = new ArrayList<>(n.witness); w.add(to.owner); to.witness = w;
                        if (!to.resolved.kind.equals("ORIGINAL")) to.stop = "terminal_" + to.resolved.kind.toLowerCase(Locale.ROOT);
                        else if (to.depth > maxDepth) to.stop = "max_depth";
                        else queue.addLast(to);
                    }
                }
            }
        }
        long typedEdges() { return edges.values().stream().filter(e -> !e.kind.equals("reflectionstring")).count(); }
        List<Object> barriers() {
            List<Node> selected = nodes.values().stream().filter(n -> n.depth != null && (Set.of("MISSING","AMBIGUOUS").contains(n.resolved.kind)
                    || n.resolved.kind.equals("ORIGINAL") && (!Set.of("matchedplain","adapted").contains(n.recovery) || n.stop.startsWith("parse_failed"))))
                    .sorted(Comparator.comparingInt((Node n) -> n.resolved.kind.equals("MISSING") ? 0 : n.resolved.kind.equals("AMBIGUOUS") ? 1 : 2)
                            .thenComparingInt(n -> n.depth).thenComparing(n -> n.owner)).toList();
            List<Object> out = new ArrayList<>(); int rank = 0;
            for (Node n : selected) {
                SortedSet<String> incoming = new TreeSet<>(); long count = 0;
                for (Edge e : edges.values()) if (e.to.equals(n.owner) && !e.kind.equals("reflectionstring")) { incoming.add(e.kind); count += e.occurrences; }
                out.add(obj("priority", ++rank, "owner", n.owner, "resolution", n.resolved.kind, "recovery", n.recovery, "depth", n.depth,
                        "typed_witness", n.witness, "incoming_kinds", new ArrayList<>(incoming), "reference_occurrences", count,
                        "exact_origin_paths", n.resolved.origins, "source_origins", n.sourceOrigins, "stop", n.stop,
                        "barrier_type", Set.of("MISSING","AMBIGUOUS").contains(n.resolved.kind) ? "static-input-resolution" : "source-recovery-evidence-gap",
                        "runtime_failure_proven", false));
            }
            return out;
        }
        Map<String,Object> report(String digest) {
            Map<String,Object> counts = new TreeMap<>();
            for (Node n : nodes.values()) { String k = n.resolved.kind + "/" + n.recovery; counts.put(k, ((Number)counts.getOrDefault(k,0)).intValue() + 1); }
            return obj("schema", "dependency-frontier-v4", "manifest_sha256", digest, "roots", new ArrayList<>(roots),
                    "budgets", obj("max_depth", maxDepth, "max_classes", maxClasses, "meaning", "max_classes limits expanded ORIGINAL classfiles; direct terminal references remain explicit", "max_edges", MAX_EDGES),
                    "expanded_classes", expanded, "max_classes_hit", classLimit, "edge_kinds", new ArrayList<>(kinds), "status_counts", counts,
                    "nodes", nodes.values().stream().map(Node::json).toList(), "edges", edges.values().stream().map(Edge::json).toList(),
                    "opaque_attributes", new ArrayList<>(opaque), "archive_versioned_entries_not_overlaid", u.original.versioned,
                    "claims", obj("full_closure", false, "runtime", false, "full_jvm_verification", false, "source_identity", false,
                            "target_execution", false, "whole_client", false),
                    "limits", List.of("BFS expands only unique ORIGINAL entries; supplied JAR and actual JRT names are terminal resolution evidence, not recovered sources.",
                            "Descriptor, code operand, annotation and bootstrap types are static symbolic references, not reachable or executed methods; no virtual dispatch resolution.",
                            "Bootstrap linkage includes all static BootstrapMethods rows, including unused rows and nested dynamic-constant descriptors; not bootstrap execution.",
                            "Reflectionstring means plausible CONSTANT_String only; can be dead text, not a call, not traversal, never a missing-dependency proof.",
                            "Generic signatures, local-variable debug types, StackMapTable types and unknown attributes remain opaque; dynamic resources/native/reflection targets may be absent.",
                            "Original/dependency/platform collisions are AMBIGUOUS, even byte-identical duplicates; no assumed classpath precedence or multi-release overlay.",
                            "matchedplain is per-class historical structural match, including matches in incomplete batches; observations retain complete_batch_match. adapted remains separate.",
                            "candidateonly means an exact candidate source filename without accepted matching evidence; an enclosing .java file never proves an inner class candidate."));
        }
    }

    static void selfTest(Path output) throws Exception {
        Path src = output.resolve("src/fixture"), classes = output.resolve("classes"); Files.createDirectories(src); Files.createDirectories(classes);
        String source = """
                package fixture;
                import java.lang.annotation.*;
                import java.util.function.Supplier;
                @Retention(RetentionPolicy.RUNTIME) @Target({ElementType.TYPE,ElementType.TYPE_USE,ElementType.PARAMETER})
                @interface Mark { Class<?> value() default Missing.class; }
                interface Face { }
                class Parent { }
                class Missing { }
                class Supplied { }
                class Ghost { }
                @Mark(Missing.class) class A extends Parent implements Face {
                    B other; Missing[][] descriptorOnly; Supplied supplied;
                    static { System.setProperty("frontier.target.executed", "BAD"); }
                    Object code(@Mark(Missing.class) Object p) { return new Missing(); }
                    Supplier<Missing> bootstrap() { return Missing::new; }
                    String decoy() { return "fixture.Ghost"; }
                    String falseMissing() { return "fixture.FalseReflection"; }
                    class Inner { A outer() { return A.this; } }
                }
                class B { A other; }
                """;
        write(src.resolve("A.java"), source);
        int code = ToolProvider.getSystemJavaCompiler().run(null, null, null, "--release", "17", "-g", "-d", classes.toString(), src.resolve("A.java").toString());
        require(code == 0, "fixture compilation failed");
        Path jar = output.resolve("original.jar"), dep = output.resolve("dep.jar"), dup = output.resolve("duplicate.jar");
        jar(jar, classes, Set.of("fixture/Missing", "fixture/Supplied"));
        jar(dep, classes, Set.of("fixture/A", "fixture/A$Inner", "fixture/B", "fixture/Face", "fixture/Parent", "fixture/Mark", "fixture/Missing", "fixture/Ghost"));
        Files.copy(dep, dup); List<Object> checks = new ArrayList<>();
        try (Universe u = new Universe(jar, List.of(dep), true)) {
            final int benchmarkRepetitions = 20000;
            Resolved baselineResolution = u.resolveUncached("fixture/A");
            long uncachedStart = System.nanoTime();
            for (int i = 0; i < benchmarkRepetitions; i++) require(u.resolveUncached("fixture/A").equals(baselineResolution), "uncached resolution changed");
            long uncachedNanos = System.nanoTime() - uncachedStart;
            u.resolutions.clear();
            long cachedStart = System.nanoTime();
            for (int i = 0; i < benchmarkRepetitions; i++) require(u.resolve("fixture/A").equals(baselineResolution), "cached resolution changed");
            long cachedNanos = System.nanoTime() - cachedStart;
            check(checks, "invocation_resolution_cache_preserves_result", u.resolve("fixture/A").equals(baselineResolution));
            System.out.println("synthetic frontier benchmark: uncached_resolve_nanos=" + uncachedNanos + " cached_resolve_nanos=" + cachedNanos + " repetitions=" + benchmarkRepetitions);
            Graph g = new Graph(u, new TreeSet<>(List.of("fixture/A")), 4, 20, new TreeSet<>(KINDS), new Evidence(), List.of("candidate=" + label(output.resolve("src")))); g.walk();
            check(checks, "cyclic_A_B_expanded_once", g.nodes.get("fixture/B").expanded && g.expanded == 6);
            check(checks, "missing_dependency_exact", g.nodes.get("fixture/Missing").resolved.kind.equals("MISSING"));
            check(checks, "supplied_actual_jar_not_stub", g.nodes.get("fixture/Supplied").resolved.kind.equals("SUPPLIED") && !g.nodes.get("fixture/Supplied").expanded);
            check(checks, "actual_jrt_platform", g.nodes.get("java/lang/Object").resolved.kind.equals("PLATFORM"));
            check(checks, "inner_owner_not_flattened", g.nodes.get("fixture/A$Inner").expanded && g.nodes.get("fixture/A$Inner").sourceOrigins.stream().map(RecoveryDependencyFrontier::map).allMatch(m -> str(m,"association").equals("enclosing-source-file-not-inner-proof")));
            check(checks, "array_descriptor_element", has(g,"fixture/Missing","descriptor"));
            check(checks, "separate_super_and_interface", has(g,"fixture/Parent","inheritance") && has(g,"fixture/Face","interfaces"));
            check(checks, "annotation_literal_and_default", has(g,"fixture/Missing","annotation"));
            check(checks, "actual_code_operand", has(g,"fixture/Missing","methodcode"));
            check(checks, "bootstrap_method_handle", has(g,"fixture/Missing","bootstrap") && has(g,"java/lang/invoke/LambdaMetafactory","bootstrap"));
            check(checks, "inner_metadata_not_code", has(g,"fixture/A$Inner","metadata"));
            check(checks, "reflection_original_never_traversed", !g.nodes.get("fixture/Ghost").expanded && g.nodes.get("fixture/Ghost").depth == null);
            check(checks, "false_reflection_never_barrier", g.barriers().stream().map(RecoveryDependencyFrontier::map).noneMatch(m -> str(m,"owner").equals("fixture/FalseReflection")));
            check(checks, "no_target_static_initializer", System.getProperty("frontier.target.executed") == null);
            check(checks, "candidate_source_is_not_match", g.nodes.get("fixture/A").recovery.equals("candidateonly") && g.nodes.get("fixture/A$Inner").recovery.equals("unresolved"));
            Graph bounded = new Graph(u, g.roots, 0, 1, new TreeSet<>(KINDS), new Evidence(), List.of()); bounded.walk();
            check(checks, "max_depth_boundary_preserved", bounded.expanded == 1 && bounded.nodes.get("fixture/B").stop.equals("max_depth"));
            Graph budget = new Graph(u, g.roots, 4, 1, new TreeSet<>(KINDS), new Evidence(), List.of()); budget.walk();
            check(checks, "max_classes_boundary_preserved", budget.expanded == 1 && budget.classLimit && budget.nodes.get("fixture/B").stop.equals("max_classes"));
            Graph filtered = new Graph(u, g.roots, 4, 20, new TreeSet<>(List.of("interfaces")), new Evidence(), List.of()); filtered.walk();
            check(checks, "edge_kind_filter_changes_traversal", filtered.expanded == 2 && !filtered.nodes.containsKey("fixture/B"));
            Graph repeat = new Graph(u, g.roots, 4, 20, new TreeSet<>(KINDS), new Evidence(), g.sourceRoots); repeat.walk();
            check(checks, "deterministic_graph_and_priorities", json(g.report("fixture")).equals(json(repeat.report("fixture"))) && json(g.barriers()).equals(json(repeat.barriers())));
            Evidence e = new Evidence(); String hash = BytecodeIndex.sha(u.original.bytes("fixture/A"));
            e.observe("fixture/A.class", obj("pipeline","plain","status","MISMATCH","original_sha256",hash));
            e.observe("fixture/A.class", obj("pipeline","adapted","status","MATCH","original_sha256",hash));
            Graph status = new Graph(u,g.roots,0,1,new TreeSet<>(KINDS),e,List.of()); status.walk();
            check(checks, "adapted_does_not_become_plain", status.nodes.get("fixture/A").recovery.equals("adapted") && status.nodes.get("fixture/A").observations.size() == 2);
            e.observe("fixture/A.class", obj("pipeline","plain","status","MATCH","original_sha256","0".repeat(64)));
            Graph stale = new Graph(u,g.roots,0,1,new TreeSet<>(KINDS),e,List.of()); stale.walk();
            check(checks, "stale_hash_cannot_claim_plain", stale.nodes.get("fixture/A").recovery.equals("adapted"));
            e.observe("fixture/A.class", obj("pipeline","plain","status","MATCH","original_sha256",hash));
            Graph plain = new Graph(u,g.roots,0,1,new TreeSet<>(KINDS),e,List.of()); plain.walk();
            check(checks, "verified_plain_retains_adapted_observations", plain.nodes.get("fixture/A").recovery.equals("matchedplain") && plain.nodes.get("fixture/A").observations.size() == 4);
            write(output.resolve("fixture-report.json"), json(g.report("fixture-only-not-real-report")) + "\n");
        }
        try (Universe u = new Universe(jar, List.of(dep,dup), false)) {
            check(checks, "duplicate_dependencies_ambiguous_even_identical", u.resolve("fixture/Supplied").kind.equals("AMBIGUOUS") && u.resolve("fixture/Supplied").origins.size() == 2);
        }
        boolean denied = false; try { options(new String[]{"--max-depth","999"}); } catch (Exception e) { denied = true; }
        check(checks, "missing_required_bounds_rejected", denied);
        denied = false; try { owner("fixture.A"); } catch (Exception e) { denied = true; }
        check(checks, "dotted_root_rejected", denied);
        denied = false; try { newOutput(output); } catch (Exception e) { denied = true; }
        check(checks, "existing_output_no_replay", denied);
        check(checks, "json_duplicate_key_rejected", rejectsJson("{\"x\":null,\"x\":1}"));
        write(output.resolve("tests.json"), json(obj("schema","dependency-frontier-self-test-v4","passed",checks.size(),"checks",checks,"target_executed",false)) + "\n");
        System.out.println("self-test passed=" + checks.size());
    }
    static boolean has(Graph g, String to, String kind) { return g.edges.values().stream().anyMatch(e -> e.to.equals(to) && e.kind.equals(kind)); }
    static void check(List<Object> a, String name, boolean value) throws Exception { require(value, "self-test failed: " + name); a.add(obj("name",name,"passed",true)); }
    static void jar(Path jar, Path classes, Set<String> excluded) throws Exception {
        try (var out = new ZipOutputStream(Files.newOutputStream(jar, StandardOpenOption.CREATE_NEW)); var paths = Files.walk(classes)) {
            for (Path p : paths.filter(Files::isRegularFile).sorted().toList()) {
                String entry = classes.relativize(p).toString().replace('\\','/'); if (excluded.contains(entry.substring(0,entry.length()-6))) continue;
                ZipEntry ze = new ZipEntry(entry); ze.setTime(0); out.putNextEntry(ze); Files.copy(p,out); out.closeEntry();
            }
        }
    }

    // Small strict JSON codec for immutable ledgers, not a classfile parser. Sorted keys and LF output.
    static Map<String,Object> obj(Object... kv) { Map<String,Object> m = new TreeMap<>(); for (int i=0;i<kv.length;i+=2) m.put((String)kv[i],kv[i+1]); return m; }
    @SuppressWarnings("unchecked") static Map<String,Object> map(Object o) { if (!(o instanceof Map)) throw new IllegalArgumentException("expected JSON object"); return (Map<String,Object>)o; }
    @SuppressWarnings("unchecked") static List<Object> list(Object o) { if (!(o instanceof List)) throw new IllegalArgumentException("expected JSON array"); return (List<Object>)o; }
    static String str(Map<String,Object> m,String k) { Object v=m.get(k); return v instanceof String ? (String)v : ""; }
    static Map<String,Object> readJson(Path p) throws Exception { require(Files.size(p)<=32L*1024*1024,"JSON input exceeds 32 MiB"); return map(new Json(Files.readString(p,StandardCharsets.UTF_8)).parse()); }
    static String json(Object v) {
        if (v == null) return "null";
        if (v instanceof String) return BytecodeIndex.q((String)v);
        if (v instanceof Boolean || v instanceof Number) return v.toString();
        if (v instanceof Map<?,?> m) { List<String> a=new ArrayList<>(); for (var e:new TreeMap<>(map(m)).entrySet()) a.add(BytecodeIndex.q(e.getKey())+":"+json(e.getValue())); return "{"+String.join(",",a)+"}"; }
        if (v instanceof Collection<?> c) return "["+String.join(",",c.stream().map(RecoveryDependencyFrontier::json).toList())+"]";
        throw new IllegalArgumentException("unsupported JSON value");
    }
    static boolean rejectsJson(String s) { try { new Json(s).parse(); return false; } catch (Exception e) { return true; } }
    static final class Json {
        final String s; int p,depth; Json(String s) { this.s=s; }
        Object parse() throws Exception { Object v=value(); ws(); require(p==s.length(),"JSON trailing data"); return v; }
        void ws() { while(p<s.length() && " \r\n\t".indexOf(s.charAt(p))>=0) p++; }
        char next() throws Exception { require(p<s.length(),"truncated JSON"); return s.charAt(p++); }
        Object value() throws Exception {
            require(++depth<=128,"JSON nesting bound"); ws(); char c=next(); Object v;
            if(c=='{') { Map<String,Object> m=new TreeMap<>(); ws(); if(p<s.length()&&s.charAt(p)=='}') {p++;v=m;} else { do {ws();require(next()=='\"',"JSON key");String k=string();ws();require(next()==':',"JSON colon");require(!m.containsKey(k),"JSON duplicate key");m.put(k,value());ws();c=next();} while(c==',');require(c=='}',"JSON object end");v=m;} }
            else if(c=='[') { List<Object> a=new ArrayList<>();ws();if(p<s.length()&&s.charAt(p)==']'){p++;v=a;}else{do {a.add(value());ws();c=next();}while(c==',');require(c==']',"JSON array end");v=a;} }
            else if(c=='\"') v=string();
            else if(c=='t'||c=='f'||c=='n') {String word=c=='t'?"true":c=='f'?"false":"null";require(s.startsWith(word,p-1),"JSON literal");p+=word.length()-1;v=c=='n'?null:c=='t';}
            else {int start=p-1;while(p<s.length()&&"0123456789.eE+-".indexOf(s.charAt(p))>=0)p++;String num=s.substring(start,p);require(num.matches("-?(0|[1-9][0-9]*)(\\.[0-9]+)?([eE][+-]?[0-9]+)?"),"JSON number");v=new java.math.BigDecimal(num);}
            depth--;return v;
        }
        String string() throws Exception {
            StringBuilder b=new StringBuilder();for(;;){char c=next();if(c=='\"')return b.toString();require(c>=32,"JSON string control");if(c=='\\'){c=next();switch(c){case '\"','\\','/' -> b.append(c);case 'b' -> b.append('\b');case 'f' -> b.append('\f');case 'n' -> b.append('\n');case 'r' -> b.append('\r');case 't' -> b.append('\t');case 'u' -> {require(p+4<=s.length(),"JSON unicode");b.append((char)Integer.parseInt(s.substring(p,p+4),16));p+=4;}default -> throw new IOException("JSON escape");}}else b.append(c);}
        }
    }
}
