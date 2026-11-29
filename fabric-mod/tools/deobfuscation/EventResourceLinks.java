import java.io.*;
import java.nio.charset.*;
import java.nio.file.*;
import java.security.*;
import java.util.*;
import java.util.function.Consumer;

/** Exact annotation/hierarchy/member evidence. No target loading, dispatch or activation inference. */
public final class EventResourceLinks {
    static final String PREFIX = "com/moonsworth/lunar/client/IHRRIHORRHOCOIOROOCIHROHHCOIRH/";
    static final String ANNOTATION = "L" + PREFIX + "CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;";
    static final String RESOURCE = PREFIX + "CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC";
    static final String MARKER = RESOURCE + "/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC";
    static final String OUTPUT = "docs/generated/event-resource-links";
    static final String AUDIT_OUTPUT_PROPERTY = "renderhud.audit.output-root";
    static final String CLASSES = "entry,release,class,minor,major,access,super,interfaces,sha256,bytes,fields,methods,code_methods,instructions,opaque_attributes";
    static final String ANNOTATIONS = "entry,release,class,visibility,annotation_index,annotation_descriptor";
    static final String VALUES = ANNOTATIONS + ",element_path,value_kind,referenced_descriptor,enum_constant";
    static final String COVERAGE = "entry,release,class,sha256,bytes,status,failure_code,failure";
    static final List<String> OUTPUTS = List.of("events.csv", "resource-methods.csv", "reference-sites.csv", "callback-handles.csv", "README.md");
    record Type(String entry, String release, String owner, String parent, List<String> interfaces, String hash) {}
    record AnnotationKey(String entry, String owner, String release, String visibility, String index, String descriptor) {}
    static final class Annotation {
        final AnnotationKey key;
        final List<Map<String, String>> values = new ArrayList<>();
        Annotation(AnnotationKey key) { this.key = key; }
    }
    record PathResult(String status, List<String> path) {}
    record MemberKey(String entry, String owner, String name, String descriptor) {}
    record MethodResult(String status, String entry, String owner, String access, String code, List<String> path) {}
    static final class Model {
        final SortedMap<String, Type> entries = new TreeMap<>();
        final Map<String, String> classAccess = new HashMap<>();
        final Map<String, List<Type>> owners = new HashMap<>();
        final Map<String, String> annotationCoverage = new HashMap<>();
        final Map<AnnotationKey, Annotation> annotations = new LinkedHashMap<>();
        final Map<String, List<Annotation>> triggers = new HashMap<>();
        final SortedSet<String> eventOwners = new TreeSet<>(), resourceOwners = new TreeSet<>();
        final Map<MemberKey, List<Map<String, String>>> methods = new HashMap<>();
        final Set<MemberKey> reviewedMembers = new HashSet<>();
        final SortedMap<String, Long> counts = new TreeMap<>();
        void count(String key) { counts.merge(key, 1L, Long::sum); }
    }
    public static void main(String[] args) throws Exception {
        try {
            require(Runtime.version().feature() == 21, "Use the pinned JDK 21");
            if (Arrays.equals(args, new String[]{"--self-test"})) { selfTest(); return; }
            if (args.length == 0 || Arrays.equals(args, new String[]{"--help"})) {
                System.out.println("java tools/deobfuscation/EventResourceLinks.java --bytecode-dir build/deobfuscation/bytecode"
                        + " --annotation-dir docs/generated/class-annotations --lambda-sites docs/generated/lambda-links/invokedynamic-sites.csv"
                        + " --output docs/generated/event-resource-links\nOffline fixtures: --self-test"); return;
            }
            Set<String> keys = Set.of("--bytecode-dir", "--annotation-dir", "--lambda-sites", "--output");
            Map<String, String> cli = new HashMap<>();
            for (int i = 0; i < args.length; i += 2) {
                require(keys.contains(args[i]) && i + 1 < args.length, "Invalid/incomplete CLI");
                require(cli.putIfAbsent(args[i], args[i + 1]) == null, "Duplicate CLI option");
            }
            require(cli.keySet().equals(keys), "All four extraction arguments required");
            Path root = Path.of("").toRealPath(), output = root.resolve(cli.get("--output")).normalize();
            require(output.startsWith(root.resolve(OUTPUT)) || auditOutput(output), "Use task-owned output directory");
            safe(output); Files.createDirectories(output);
            link(Path.of(cli.get("--bytecode-dir")).toRealPath(), Path.of(cli.get("--annotation-dir")).toRealPath(),
                    Path.of(cli.get("--lambda-sites")).toRealPath(), output);
        } catch (Exception failure) {
            System.err.println("EventResourceLinks failed: " + failure.getClass().getSimpleName()
                    + "; do not consume outputs from this run");
            System.exit(2);
        }
    }
    static void require(boolean condition, String message) { if (!condition) throw new IllegalArgumentException(message); }
    static boolean auditOutput(Path path) {
        String configured = System.getProperty(AUDIT_OUTPUT_PROPERTY, "");
        if (configured.isBlank()) return false;
        try {
            return path.toAbsolutePath().normalize().startsWith(Path.of(configured).toAbsolutePath().normalize());
        } catch (InvalidPathException e) {
            return false;
        }
    }
    static void safe(Path path) throws IOException {
        for (Path p = path.toAbsolutePath().normalize(); p != null; p = p.getParent())
            if (Files.exists(p, LinkOption.NOFOLLOW_LINKS))
                require(!Files.isSymbolicLink(p) && p.toRealPath().equals(p), "Redirected output path");
    }
    static String hash(Path file) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        try (InputStream in = new DigestInputStream(Files.newInputStream(file), digest)) { in.transferTo(OutputStream.nullOutputStream()); }
        return HexFormat.of().formatHex(digest.digest());
    }
    static final class Csv implements AutoCloseable {
        final PushbackReader in;
        Csv(Reader reader) { in = new PushbackReader(new BufferedReader(reader, 65536), 1); }
        List<String> next() throws IOException {
            List<String> cells = new ArrayList<>(); StringBuilder value = new StringBuilder();
            boolean quoted = false, closed = false, started = false, any = false; int size = 0;
            for (int n; (n = in.read()) != -1;) {
                require(++size <= 4_194_304, "CSV record exceeds bound");
                any = true; char c = (char)n;
                if (quoted) {
                    if (c != '"') value.append(c);
                    else { int next = in.read(); if (next == '"') value.append('"');
                        else { quoted = false; closed = true; if (next != -1) in.unread(next); } }
                } else if (c == ',' || c == '\n' || c == '\r') {
                    cells.add(value.toString()); value.setLength(0); started = closed = false;
                    require(cells.size() <= 64, "Too many CSV columns");
                    if (c != ',') {
                        if (c == '\r') require(in.read() == '\n', "Bare CR record separator");
                        return cells;
                    }
                } else if (c == '"' && !started && !closed) { quoted = started = true; }
                else { require(!closed && c != '"', "Malformed CSV quoting"); started = true; value.append(c); }
                require(value.length() <= 1_048_576, "CSV cell exceeds bound");
            }
            require(!quoted, "Unclosed CSV quote"); if (!any) return null;
            cells.add(value.toString()); require(cells.size() <= 64, "Too many CSV columns"); return cells;
        }
        public void close() throws IOException { in.close(); }
    }
    static void rows(Path file, String expectedHeader, Consumer<Map<String, String>> action) throws IOException {
        CharsetDecoder decoder = StandardCharsets.UTF_8.newDecoder().onMalformedInput(CodingErrorAction.REPORT)
                .onUnmappableCharacter(CodingErrorAction.REPORT);
        try (Csv csv = new Csv(new InputStreamReader(Files.newInputStream(file), decoder))) {
            List<String> header = csv.next();
            require(header != null && new HashSet<>(header).size() == header.size(), "Missing/duplicate CSV header");
            if (expectedHeader != null) require(header.equals(List.of(expectedHeader.split(",", -1))), "Unexpected CSV schema");
            long count = 0;
            for (List<String> row; (row = csv.next()) != null;) {
                require(++count <= 5_000_000 && row.size() == header.size(), "CSV row count/width mismatch");
                Map<String, String> values = new LinkedHashMap<>();
                for (int i = 0; i < row.size(); i++) values.put(header.get(i), row.get(i));
                action.accept(values);
            }
        }
    }
    static String cell(Map<String, String> row, String key) { require(row.containsKey(key), "Required column absent"); return row.get(key); }
    static AnnotationKey key(Map<String, String> row) {
        return new AnnotationKey(cell(row, "entry"), cell(row, "class"), cell(row, "release"), cell(row, "visibility"),
                cell(row, "annotation_index"), cell(row, "annotation_descriptor"));
    }
    static String objectOwner(String descriptor) {
        if (!descriptor.matches("L[^.;\\[\\s]+;")) return "";
        return descriptor.substring(1, descriptor.length() - 1);
    }
    static PathResult path(Model model, Type start, String target) {
        record Step(Type type, List<String> names) {}
        ArrayDeque<Step> queue = new ArrayDeque<>(); queue.add(new Step(start, List.of(start.owner)));
        Set<String> visited = new HashSet<>(); boolean incomplete = false;
        while (!queue.isEmpty()) {
            Step step = queue.remove(); Type type = step.type;
            if (type.owner.equals(target)) return new PathResult("INDEXED_PATH", step.names);
            if (!visited.add(type.entry)) continue;
            require(visited.size() <= 250_000, "Hierarchy traversal exceeds bound");
            List<String> parents = new ArrayList<>(type.interfaces);
            if (!type.parent.isEmpty()) parents.add(type.parent);
            for (String parent : parents) {
                List<String> names = new ArrayList<>(step.names); names.add(parent);
                if (parent.equals(target)) return new PathResult("INDEXED_PATH", names);
                if (parent.equals("java/lang/Object")) continue;
                List<Type> alternatives = model.owners.getOrDefault(parent, List.of());
                if (alternatives.size() != 1) { incomplete = true; continue; }
                if (step.names.contains(parent)) { incomplete = true; continue; }
                require(names.size() <= 256, "Hierarchy depth exceeds bound");
                queue.add(new Step(alternatives.getFirst(), names));
            }
        }
        return new PathResult(incomplete ? "UNKNOWN_MISSING_AMBIGUOUS_OR_CYCLIC_PARENT" : "NO_INDEXED_PATH", List.of());
    }
    static Model load(Path classes, Path annotationDir) throws Exception {
        Model model = new Model();
        rows(classes, CLASSES, row -> {
            Type type = new Type(cell(row, "entry"), cell(row, "release"), cell(row, "class"), cell(row, "super"),
                    cell(row, "interfaces").isEmpty() ? List.of() : List.of(cell(row, "interfaces").split(";")), cell(row, "sha256"));
            require(model.entries.size() < 250_000 && model.entries.putIfAbsent(type.entry, type) == null, "Duplicate/too many physical classes");
            model.classAccess.put(type.entry, cell(row, "access"));
            model.owners.computeIfAbsent(type.owner, ignored -> new ArrayList<>()).add(type);
        });
        rows(annotationDir.resolve("coverage.csv"), COVERAGE, row -> {
            String entry = cell(row, "entry"); Type type = model.entries.get(entry);
            require(type != null && cell(row, "sha256").equals(type.hash) && cell(row, "release").equals(type.release), "Cross-index class fingerprint mismatch");
            String status = cell(row, "status"); require(Set.of("parsed", "failed").contains(status), "Unknown annotation coverage status");
            require(!status.equals("parsed") || cell(row, "class").equals(type.owner), "Cross-index class identity mismatch");
            require(model.annotationCoverage.putIfAbsent(entry, status) == null, "Duplicate annotation coverage entry");
            model.count("annotation_coverage_" + status);
        });
        require(model.annotationCoverage.keySet().equals(model.entries.keySet()), "Class coverage sets differ");
        rows(annotationDir.resolve("annotations.csv"), ANNOTATIONS, row -> {
            AnnotationKey key = key(row); Type type = model.entries.get(key.entry);
            require(type != null && type.owner.equals(key.owner) && type.release.equals(key.release)
                    && "parsed".equals(model.annotationCoverage.get(key.entry)), "Annotation outside verified parsed class");
            require(Set.of("visible", "invisible").contains(key.visibility), "Invalid annotation visibility");
            require(model.annotations.size() < 1_000_000 && model.annotations.putIfAbsent(key, new Annotation(key)) == null, "Duplicate/too many annotation identities");
        });
        rows(annotationDir.resolve("annotation-values.csv"), VALUES, row -> {
            Annotation annotation = model.annotations.get(key(row)); require(annotation != null, "Orphan annotation value");
            if (annotation.key.descriptor.equals(ANNOTATION)) {
                require(annotation.values.size() < 10_000, "Too many trigger value nodes"); annotation.values.add(row);
            }
        });
        for (Annotation annotation : model.annotations.values()) if (annotation.key.descriptor.equals(ANNOTATION))
            model.triggers.computeIfAbsent(annotation.key.entry, ignored -> new ArrayList<>()).add(annotation);
        return model;
    }
    static final String METHODS = "entry,class,name,descriptor,access,has_code,max_stack,max_locals,code_bytes,instructions,line_entries,declared_exceptions";
    static final String REFERENCES = "entry,source_class,source_method,source_descriptor,offset,opcode,kind,cp_index,target_owner,target_name,target_descriptor,line,bootstrap_index,handle_kind,dimensions";
    static int checks;
    static void check(boolean condition, String message) { checks++; require(condition, message); }
    static void rejects(Checked action, String message) throws Exception {
        boolean rejected = false; try { action.run(); } catch (IllegalArgumentException expected) { rejected = true; }
        check(rejected, message);
    }
    interface Checked { void run() throws Exception; }
    static List<String> fixtureClass(String owner, String parent, String interfaces) {
        return strings(owner + ".class", "0", owner, "0", "65", "0x21", parent, interfaces, "0".repeat(64), "100", "0", "0", "0", "0", "0");
    }
    static List<String> fixtureMethod(String owner, String name, String descriptor) {
        return strings(owner + ".class", owner, name, descriptor, "0x0004", "true", "2", "1", "8", "2", "0", "");
    }
    static List<String> fixtureAnnotation(String owner, String visibility, int index) {
        return strings(owner + ".class", "0", owner, visibility, index, ANNOTATION);
    }
    static List<String> fixtureValue(String owner, String visibility, int index, String descriptor) {
        List<String> row = new ArrayList<>(fixtureAnnotation(owner, visibility, index));
        row.addAll(strings("value", "class", descriptor, "")); return row;
    }
    static void selfTest() throws Exception {
        Path parent = Path.of("build/deobfuscation/event-self-test").toAbsolutePath().normalize(); safe(parent); Files.createDirectories(parent);
        Path root = Files.createTempDirectory(parent, "run-"); Path bytecode = root.resolve("bytecode"), annotations = root.resolve("annotations"), output = root.resolve("output");
        Files.createDirectories(bytecode); Files.createDirectories(annotations); Files.createDirectories(output);
        String resource = "fixtures/Resource", good = "fixtures/Good", missing = "fixtures/Missing", invisible = "fixtures/Invisible",
                bad = "fixtures/NotAnEvent", primitive = "fixtures/Primitive", child = "fixtures/InheritedEvent";
        List<List<String>> classes = new ArrayList<>();
        classes.add(fixtureClass(MARKER, "java/lang/Object", "")); classes.add(fixtureClass(RESOURCE, "java/lang/Object", ""));
        classes.add(fixtureClass(resource, RESOURCE, ""));
        for (String event : List.of(good, missing, invisible, primitive)) classes.add(fixtureClass(event, "java/lang/Object", MARKER));
        classes.add(fixtureClass(bad, "java/lang/Object", ""));
        List<String> abstractChild = new ArrayList<>(fixtureClass(child, good, "")); abstractChild.set(5, "0x0401"); classes.add(abstractChild);
        table(bytecode.resolve("classes.csv"), CLASSES, classes);
        List<List<String>> coverage = new ArrayList<>();
        for (var row : classes) coverage.add(strings(row.get(0), "0", row.get(2), row.get(8), row.get(9), "parsed", "", ""));
        table(annotations.resolve("coverage.csv"), COVERAGE, coverage);
        List<List<String>> declarations = new ArrayList<>(), values = new ArrayList<>();
        for (String event : List.of(good, invisible, bad, primitive)) {
            String visibility = event.equals(invisible) ? "invisible" : "visible";
            declarations.add(fixtureAnnotation(event, visibility, 0));
            values.add(fixtureValue(event, visibility, 0, event.equals(primitive) ? "I" : "L" + resource + ";"));
        }
        table(annotations.resolve("annotations.csv"), ANNOTATIONS, declarations);
        table(annotations.resolve("annotation-values.csv"), VALUES, values);
        List<List<String>> methods = new ArrayList<>();
        methods.add(fixtureMethod(resource, "<init>", "()V")); methods.add(fixtureMethod(resource, "onEnable", "()V"));
        methods.add(fixtureMethod(RESOURCE, "<init>", "()V")); methods.add(fixtureMethod(RESOURCE, "onDisable", "()V"));
        methods.add(fixtureMethod(RESOURCE, "isEnabled", "()Z"));
        table(bytecode.resolve("methods.csv"), METHODS, methods);
        List<List<String>> refs = new ArrayList<>();
        refs.add(strings(resource + ".class", resource, "onEnable", "()V", "0", "ldc", "class_literal", "1", good, "", "L" + good + ";", "1", "", "", ""));
        refs.add(strings(resource + ".class", resource, "onEnable", "()I", "2", "invokevirtual", "invoke", "2", "fixtures/External", "run", "()V", "1", "", "", ""));
        refs.add(strings("fixtures/Caller.class", "fixtures/Caller", "run", "()V", "4", "ldc", "class_literal", "3", good, "", "L" + good + ";", "1", "", "", ""));
        table(bytecode.resolve("references.csv"), REFERENCES, refs);
        String lambdaHeader = "entry,source_class,source_method,source_descriptor,offset,bootstrap_index,target_owner,target_name,target_descriptor,target_handle_kind,target_declaration_status,target_declaration_entry,linkage_status";
        Path lambda = root.resolve("lambda.csv");
        List<List<String>> dynamic = new ArrayList<>();
        for (String descriptor : List.of("()V", "()I")) dynamic.add(strings(resource + ".class", resource, "onEnable", descriptor, "1", "0", resource,
                "consume", "(L" + good + ";)V", "invokeStatic", "EXACT_PHYSICAL_DECLARATION", resource + ".class", "STATIC_IMPLEMENTATION_HANDLE"));
        table(lambda, lambdaHeader, dynamic);
        Map<Path, String> inputHashes = new LinkedHashMap<>();
        for (Path p : List.of(bytecode.resolve("classes.csv"), bytecode.resolve("methods.csv"), bytecode.resolve("references.csv"),
                annotations.resolve("annotations.csv"), annotations.resolve("annotation-values.csv"), annotations.resolve("coverage.csv"), lambda)) inputHashes.put(p, hash(p));
        Model model = link(bytecode, annotations, lambda, output);
        check(model.entries.size() == 9 && model.counts.get("event_rows") == 6, "Class/marker/annotation coverage");
        check(model.counts.get("event_status_EXPLICIT_RUNTIME_ANNOTATION_AND_INDEXED_HIERARCHY") == 1, "Exact trigger linkage");
        check(model.counts.get("event_status_MISSING_EXPLICIT_TRIGGER_ANNOTATION") == 1
                && model.counts.get("event_status_UNANNOTATED_ABSTRACT_MARKER_BASE") == 1, "Missing annotation/base and no inherited expansion");
        check(model.counts.get("event_status_INVISIBLE_NOT_RUNTIME_TRIGGER") == 1, "Invisible annotation became runtime visible");
        check(model.counts.get("event_status_ANNOTATED_EVENT_MARKER_NOT_PROVEN") == 1, "Non-event acquired marker proof");
        check(model.counts.get("event_status_INVALID_RESOURCE_CLASS_VALUE") == 1, "Primitive resource class accepted");
        check(model.counts.get("resource_method_reference_sites") == 1 && model.counts.get("selected_resource_callback_handles") == 1, "Member descriptor/context not exact");
        check(method(model, resource, "isEnabled", "()Z").status.equals("INDEXED_SUPERCLASS_DECLARATION"), "Inherited callback declaration missing");
        model.methods.remove(new MemberKey(resource + ".class", resource, "<init>", "()V"));
        check(method(model, resource, "<init>", "()V").status.equals("NO_DECLARED_ZERO_ARG_CONSTRUCTOR"), "Constructor incorrectly inherited");
        Type unknown = new Type("fixtures/Unknown.class", "0", "fixtures/Unknown", "fixtures/Absent", List.of(), "");
        check(path(model, unknown, MARKER).status.startsWith("UNKNOWN"), "Missing parent considered disproven");
        Type cyclic = new Type("fixtures/Cycle.class", "0", "fixtures/Cycle", "fixtures/Cycle", List.of(), "");
        model.entries.put(cyclic.entry, cyclic); model.owners.put(cyclic.owner, List.of(cyclic));
        check(path(model, cyclic, MARKER).status.startsWith("UNKNOWN"), "Cyclic parent not retained");
        model.owners.put(resource, List.of(model.owners.get(resource).getFirst(), model.owners.get(resource).getFirst()));
        check(method(model, resource, "onEnable", "()V").status.contains("AMBIGUOUS"), "Physical alternatives silently overlaid");
        Map<String, String> outputHashes = new LinkedHashMap<>();
        for (String name : OUTPUTS) outputHashes.put(name, hash(output.resolve(name)));
        link(bytecode, annotations, lambda, output);
        for (var item : outputHashes.entrySet()) check(item.getValue().equals(hash(output.resolve(item.getKey()))), "Nondeterministic output");
        for (var item : inputHashes.entrySet()) check(item.getValue().equals(hash(item.getKey())), "Input mutated");
        List<Map<String, String>> resultRows = new ArrayList<>(); rows(output.resolve("events.csv"), null, resultRows::add);
        for (var row : resultRows) check(cell(row, "runtime_activation_proven").equals("false") && cell(row, "runtime_dispatch_resolved").equals("false"), "False runtime proof");
        List<List<String>> wrong = new ArrayList<>(coverage); List<String> altered = new ArrayList<>(wrong.getFirst()); altered.set(3, "f".repeat(64)); wrong.set(0, altered);
        table(annotations.resolve("coverage.csv"), COVERAGE, wrong);
        rejects(() -> load(bytecode.resolve("classes.csv"), annotations), "Cross-JAR fingerprint mismatch accepted");
        table(annotations.resolve("coverage.csv"), COVERAGE, coverage);
        declarations.add(fixtureAnnotation(good, "visible", 0)); table(annotations.resolve("annotations.csv"), ANNOTATIONS, declarations);
        rejects(() -> load(bytecode.resolve("classes.csv"), annotations), "Duplicate physical annotation identity accepted");
        declarations.removeLast(); table(annotations.resolve("annotations.csv"), ANNOTATIONS, declarations);
        values.add(fixtureValue("fixtures/Orphan", "visible", 0, "L" + resource + ";")); table(annotations.resolve("annotation-values.csv"), VALUES, values);
        rejects(() -> load(bytecode.resolve("classes.csv"), annotations), "Orphan annotation value accepted");
        values.removeLast(); table(annotations.resolve("annotation-values.csv"), VALUES, values);
        for (String invalid : List.of("\"unclosed", "\"closed\"suffix", "bare\"quote", "x\ry"))
            rejects(() -> { try (Csv csv = new Csv(new StringReader(invalid))) { csv.next(); } }, "Malformed CSV accepted");
        try (Csv csv = new Csv(new StringReader("\"a,b\",\"x\"\"y\nnext\"\r\n"))) {
            check(csv.next().equals(List.of("a,b", "x\"y\nnext")) && csv.next() == null, "CSV escaping/multiline contract");
        }
        check(objectOwner("I").isEmpty() && objectOwner("[Lfixtures/Resource;").isEmpty() && objectOwner("Lfixtures/Resource;").equals(resource), "Object class descriptor boundaries");
        Path alias = output.resolve("events.csv"); Files.delete(alias);
        boolean hardLinkCreated = false;
        try { Files.createLink(alias, lambda); hardLinkCreated = true; }
        catch (IOException | UnsupportedOperationException unavailable) { System.out.println("NOTE: hard-link fixture unavailable"); }
        if (hardLinkCreated) {
            try { rejects(() -> link(bytecode, annotations, lambda, output), "Output hard-link to input accepted");
                check(inputHashes.get(lambda).equals(hash(lambda)), "Hard-link guard modified input"); }
            finally { Files.delete(alias); }
        }
        System.out.println("PASS EventResourceLinks offline fixtures: " + checks + " checks; annotation visibility, fingerprints, hierarchy, exact members, callbacks, determinism, input preservation, CSV boundaries");
    }
    static List<String> strings(Object... values) { return Arrays.stream(values).map(String::valueOf).toList(); }
    static List<List<String>> events(Model model) {
        List<List<String>> output = new ArrayList<>();
        for (Type type : model.entries.values()) {
            PathResult marker = path(model, type, MARKER);
            List<Annotation> annotations = model.triggers.getOrDefault(type.entry, List.of());
            if (marker.status.startsWith("UNKNOWN")) model.count("classes_with_unresolved_marker_search");
            if (annotations.isEmpty() && (!marker.status.equals("INDEXED_PATH") || type.owner.equals(MARKER))) continue;
            model.eventOwners.add(type.owner); model.count("event_rows");
            String access = model.classAccess.get(type.entry); int flags = Integer.decode(access);
            String declarationKind = (flags & 0x0200) != 0 ? "INTERFACE" : (flags & 0x0400) != 0 ? "ABSTRACT_CLASS" : "CONCRETE_CLASS";
            model.count("event_kind_" + declarationKind);
            List<Annotation> visible = annotations.stream().filter(a -> a.key.visibility.equals("visible")).toList();
            List<Annotation> invisible = annotations.stream().filter(a -> a.key.visibility.equals("invisible")).toList();
            List<Annotation> selected = visible.isEmpty() ? invisible : visible;
            String status = "MISSING_EXPLICIT_TRIGGER_ANNOTATION", descriptor = "", resource = "", valueKind = "", resourcePath = "", resourceStatus = "NOT_APPLICABLE";
            if (selected.isEmpty() && declarationKind.equals("ABSTRACT_CLASS")) status = "UNANNOTATED_ABSTRACT_MARKER_BASE";
            if (selected.isEmpty() && declarationKind.equals("INTERFACE")) status = "UNANNOTATED_MARKER_SUBINTERFACE";
            if (selected.size() > 1) status = "AMBIGUOUS_EXPLICIT_TRIGGER_ANNOTATIONS";
            else if (selected.size() == 1) {
                Annotation annotation = selected.getFirst();
                List<Map<String, String>> values = annotation.values.stream().filter(v -> cell(v, "element_path").equals("value")).toList();
                status = "MISSING_OR_AMBIGUOUS_EXPLICIT_VALUE";
                if (values.size() == 1) {
                    var value = values.getFirst(); valueKind = cell(value, "value_kind"); descriptor = cell(value, "referenced_descriptor");
                    resource = valueKind.equals("class") ? objectOwner(descriptor) : "";
                    status = "INVALID_RESOURCE_CLASS_VALUE";
                    if (!resource.isEmpty()) {
                        model.resourceOwners.add(resource);
                        List<Type> owners = model.owners.getOrDefault(resource, List.of());
                        resourceStatus = owners.size() != 1 ? "UNRESOLVED_MISSING_OR_AMBIGUOUS_OWNER" : path(model, owners.getFirst(), RESOURCE).status;
                        if (owners.size() == 1) resourcePath = String.join(" -> ", path(model, owners.getFirst(), RESOURCE).path);
                        status = !annotation.key.visibility.equals("visible") ? "INVISIBLE_NOT_RUNTIME_TRIGGER"
                                : !marker.status.equals("INDEXED_PATH") ? "ANNOTATED_EVENT_MARKER_NOT_PROVEN"
                                : !resourceStatus.equals("INDEXED_PATH") ? "RESOURCE_HIERARCHY_NOT_PROVEN"
                                : "EXPLICIT_RUNTIME_ANNOTATION_AND_INDEXED_HIERARCHY";
                    }
                }
            }
            model.count("event_status_" + status);
            output.add(strings(type.entry, type.release, type.owner, access, declarationKind, visible.size(), invisible.size(), marker.status,
                    String.join(" -> ", marker.path), valueKind, descriptor, resource, resourceStatus, resourcePath, status, "false", "false"));
        }
        model.counts.put("distinct_event_owners", (long)model.eventOwners.size());
        model.counts.put("distinct_explicit_resource_owners", (long)model.resourceOwners.size());
        return output;
    }
    static MethodResult method(Model model, String resource, String name, String descriptor) {
        List<String> names = new ArrayList<>(); String owner = resource;
        for (int depth = 0; depth < 256; depth++) {
            if (owner.isEmpty() || owner.equals("java/lang/Object")) return new MethodResult("NO_INDEXED_DECLARATION", "", "", "", "", names);
            if (names.contains(owner)) return new MethodResult("UNRESOLVED_HIERARCHY_CYCLE", "", "", "", "", names);
            names.add(owner); List<Type> types = model.owners.getOrDefault(owner, List.of());
            if (types.size() != 1) return new MethodResult("UNRESOLVED_MISSING_OR_AMBIGUOUS_OWNER", "", "", "", "", names);
            Type type = types.getFirst(); MemberKey key = new MemberKey(type.entry, owner, name, descriptor);
            List<Map<String, String>> declarations = model.methods.getOrDefault(key, List.of());
            if (declarations.size() > 1) return new MethodResult("UNRESOLVED_DUPLICATE_DECLARATION", type.entry, owner, "", "", names);
            if (declarations.size() == 1) {
                var declaration = declarations.getFirst(); model.reviewedMembers.add(key);
                return new MethodResult(depth == 0 ? "EXACT_DECLARATION" : "INDEXED_SUPERCLASS_DECLARATION", type.entry, owner,
                        cell(declaration, "access"), cell(declaration, "has_code"), names);
            }
            if (name.equals("<init>")) return new MethodResult("NO_DECLARED_ZERO_ARG_CONSTRUCTOR", type.entry, owner, "", "", names);
            owner = type.parent;
        }
        return new MethodResult("UNRESOLVED_HIERARCHY_DEPTH", "", "", "", "", names);
    }
    static int compare(List<String> a, List<String> b) {
        for (int i = 0; i < Math.min(a.size(), b.size()); i++) { int c = a.get(i).compareTo(b.get(i)); if (c != 0) return c; }
        return Integer.compare(a.size(), b.size());
    }
    static void table(Path file, String header, List<List<String>> rows) throws IOException {
        rows.sort(EventResourceLinks::compare);
        try (Writer out = Files.newBufferedWriter(file, StandardCharsets.UTF_8)) {
            out.write(header + "\n");
            for (List<String> row : rows) {
                require(row.size() == header.split(",", -1).length, "Internal output schema mismatch");
                for (int i = 0; i < row.size(); i++) {
                    if (i != 0) out.write(','); out.write('"'); out.write(row.get(i).replace("\"", "\"\"")); out.write('"');
                }
                out.write('\n');
            }
        }
    }
    static final String BOUNDARY = "Static explicit annotation and indexed hierarchy/declaration evidence only. No annotation defaults or inheritance expansion, "
            + "runtime dispatch, activation, callback argument flow, access/type adaptation or target execution. "
            + "java/lang/Object terminates hierarchy search; missing/ambiguous/cyclic parents remain unknown. "
            + "Physical entries are never overlaid; cross-owner hierarchy steps require exactly one physical definition. "
            + "References to event owners are symbolic operands, not proven registrations/producers. "
            + "Resource method lookup follows class superclasses only, excludes interface-default resolution, and does not inherit constructors. "
            + "A handle inside a selected method does not prove which event argument it handles. "
            + "Sources, original classes, account/profile data and annotation literal payloads are not read or executed by this join.";
    static Model link(Path bytecode, Path annotations, Path lambdaSites, Path output) throws Exception {
        Map<String, Path> inputs = new LinkedHashMap<>();
        for (String name : List.of("classes.csv", "methods.csv", "references.csv")) inputs.put("bytecode/" + name, bytecode.resolve(name));
        for (String name : List.of("coverage.csv", "annotations.csv", "annotation-values.csv")) inputs.put("annotations/" + name, annotations.resolve(name));
        inputs.put("lambda/invokedynamic-sites.csv", lambdaSites);
        Map<String, String> before = new LinkedHashMap<>();
        for (var input : inputs.entrySet()) before.put(input.getKey(), hash(input.getValue()));
        for (String name : OUTPUTS) {
            Path target = output.resolve(name); safe(target);
            for (Path input : inputs.values()) require(!Files.exists(target) || !Files.isSameFile(target, input), "Output aliases read-only input");
        }
        Model model = load(bytecode.resolve("classes.csv"), annotations);
        List<List<String>> events = events(model), resources = new ArrayList<>(), references = new ArrayList<>(), callbacks = new ArrayList<>();
        Set<String> relevantOwners = new HashSet<>();
        for (String resource : model.resourceOwners) {
            String owner = resource; Set<String> seen = new HashSet<>();
            while (!owner.isEmpty() && !owner.equals("java/lang/Object") && seen.add(owner)) {
                relevantOwners.add(owner); List<Type> types = model.owners.getOrDefault(owner, List.of());
                if (types.size() != 1) break; owner = types.getFirst().parent;
            }
        }
        rows(bytecode.resolve("methods.csv"), METHODS, row -> {
            model.count("method_rows_scanned");
            if (relevantOwners.contains(cell(row, "class")) && Set.of("<init>", "onEnable", "onDisable", "isEnabled").contains(cell(row, "name"))
                    && Set.of("()V", "()Z").contains(cell(row, "descriptor"))) {
                MemberKey key = new MemberKey(cell(row, "entry"), cell(row, "class"), cell(row, "name"), cell(row, "descriptor"));
                require(model.methods.size() < 100_000, "Too many retained methods");
                model.methods.computeIfAbsent(key, ignored -> new ArrayList<>()).add(row);
            }
        });
        for (String resource : model.resourceOwners) for (String name : List.of("<init>", "onEnable", "onDisable", "isEnabled")) {
            String descriptor = name.equals("isEnabled") ? "()Z" : "()V";
            MethodResult result = method(model, resource, name, descriptor);
            model.count("resource_method_status_" + result.status);
            resources.add(strings(resource, name, descriptor, result.status, result.entry, result.owner, result.access, result.code,
                    String.join(" -> ", result.path), "false", "false"));
        }
        rows(bytecode.resolve("references.csv"), REFERENCES, row -> {
            model.count("reference_rows_scanned");
            MemberKey source = new MemberKey(cell(row, "entry"), cell(row, "source_class"), cell(row, "source_method"), cell(row, "source_descriptor"));
            boolean event = model.eventOwners.contains(cell(row, "target_owner")), resource = model.reviewedMembers.contains(source);
            if (!event && !resource) return;
            require(references.size() < 250_000, "Too many selected reference rows");
            if (event) model.count("event_owner_reference_sites"); if (resource) model.count("resource_method_reference_sites");
            references.add(strings(event && resource ? "EVENT_OWNER_AND_RESOURCE_METHOD" : event ? "EVENT_OWNER_OPERAND" : "RESOURCE_METHOD_OPERAND",
                    source.entry, source.owner, source.name, source.descriptor, cell(row, "offset"), cell(row, "opcode"), cell(row, "kind"),
                    cell(row, "target_owner"), cell(row, "target_name"), cell(row, "target_descriptor"), cell(row, "line"), "false", "false"));
        });
        rows(lambdaSites, null, row -> {
            model.count("dynamic_rows_scanned");
            MemberKey source = new MemberKey(cell(row, "entry"), cell(row, "source_class"), cell(row, "source_method"), cell(row, "source_descriptor"));
            if (!model.reviewedMembers.contains(source) || !cell(row, "linkage_status").equals("STATIC_IMPLEMENTATION_HANDLE")) return;
            require(callbacks.size() < 100_000, "Too many selected callback rows"); model.count("selected_resource_callback_handles");
            callbacks.add(strings(source.entry, source.owner, source.name, source.descriptor, cell(row, "offset"), cell(row, "bootstrap_index"),
                    cell(row, "target_owner"), cell(row, "target_name"), cell(row, "target_descriptor"), cell(row, "target_handle_kind"),
                    cell(row, "target_declaration_status"), cell(row, "target_declaration_entry"), "false", "false"));
        });
        for (var input : inputs.entrySet()) require(before.get(input.getKey()).equals(hash(input.getValue())), "Input changed during join");
        // Invalidate completion marker before publishing tables. Failed runs must not be consumed.
        Files.deleteIfExists(output.resolve("README.md"));
        table(output.resolve("events.csv"), "entry,release,event_owner,event_access,event_declaration_kind,visible_trigger_annotations,invisible_trigger_annotations,event_marker_status,event_marker_path,value_kind,resource_descriptor,resource_owner,resource_hierarchy_status,resource_hierarchy_path,evidence_status,runtime_activation_proven,runtime_dispatch_resolved", events);
        table(output.resolve("resource-methods.csv"), "resource_owner,method,descriptor,declaration_status,declaration_entry,declaration_owner,access,has_code,lookup_path,runtime_invocation_proven,runtime_dispatch_resolved", resources);
        table(output.resolve("reference-sites.csv"), "evidence,entry,source_class,source_method,source_descriptor,offset,opcode,kind,target_owner,target_name,target_descriptor,debug_line,event_registration_proven,runtime_execution_proven", references);
        table(output.resolve("callback-handles.csv"), "entry,source_class,source_method,source_descriptor,offset,bootstrap_index,target_owner,target_name,target_descriptor,target_handle_kind,target_declaration_status,target_declaration_entry,event_argument_binding_proven,runtime_execution_proven", callbacks);
        StringBuilder report = new StringBuilder("# Event → resource evidence\n\n").append(BOUNDARY).append("\n\n## Counts\n\n");
        model.counts.put("physical_classes_fingerprint_verified", (long)model.entries.size());
        model.counts.forEach((name, count) -> report.append("- `").append(name).append("`: **").append(count).append("**.\n"));
        report.append("\n## Input SHA-256\n\n| Input | SHA-256 |\n| --- | --- |\n");
        before.forEach((name, digest) -> report.append("| `").append(name).append("` | `").append(digest).append("` |\n"));
        report.append("\n## Output SHA-256\n\n| Table | SHA-256 |\n| --- | --- |\n");
        for (String name : OUTPUTS) if (!name.equals("README.md")) report.append("| `").append(name).append("` | `").append(hash(output.resolve(name))).append("` |\n");
        Files.writeString(output.resolve("README.md"), report, StandardCharsets.UTF_8);
        System.out.println("PASS EventResourceLinks " + model.counts);
        return model;
    }
}
