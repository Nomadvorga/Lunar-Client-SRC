import com.sun.source.tree.*;
import com.sun.source.util.JavacTask;
import com.sun.source.util.SourcePositions;
import com.sun.source.util.Trees;
import java.io.IOException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import javax.lang.model.element.Modifier;
import javax.tools.*;

/** Offline, parse-only inventory. Run with the project's pinned JDK 21 source launcher. */
public final class ModuleInventory {
    private static final Set<String> TYPES = Set.of("Boolean", "Integer", "Float", "Color", "Double", "Long", "String");
    private static final Set<String> NUMBERS = Set.of("Integer", "Float", "Double", "Long");
    private static final Comparator<Option> ORDER = Comparator.comparing(Option::moduleId)
            .thenComparing(Option::moduleClass).thenComparing(Option::node).thenComparing(Option::field);
    private static final String HELP = """
            Usage (JDK 21, no dependencies):
              java tools/module-inventory/ModuleInventory.java --self-test
              java tools/module-inventory/ModuleInventory.java --help
              java tools/module-inventory/ModuleInventory.java --source-root <impl-directory>
                [--registry <Mods.java>] --csv <output.csv> --json <output.json>

            --source-root  Read all .java files recursively; one Mod* class per file.
            --registry     Optional explicit ALL_MODS roster; require exact class-set equality.
            --csv, --json  Required explicit, distinct output files, outside read-only inputs.
                           Parent directories are created only after successful validation.
            --self-test    Offline in-memory fixture contracts; reads no decompiled inputs.

            Parse only: no dependency resolution, compilation, class loading or evaluation
            of input code. Expressions are source slices, not interpreted values. Missing
            required identity/type/initializer, duplicates, malformed and unsupported
            declarations fail with source locations. Absent defaultValue is preserved as
            null/empty CSV with an explicit JSON finding and console diagnostic.
            UTF-8 / LF output, sorted by module ID, class, node, field. Source paths use /,
            relative to --source-root. No timestamps or machine-specific absolute paths.
            Exit status: 0 success, 2 invalid arguments/input or I/O failure.
            """;

    record Option(String moduleId, String moduleIdExpression, String moduleClass, String field,
                  String optionKind, String node, String nodeExpression, String type,
                  String defaultExpression, String minExpression, String maxExpression,
                  boolean notifyClient, String source, long line) {}
    record Module(String moduleId, String moduleClass, String source, List<Option> options) {}
    record Source(String path, String sha256) {}
    record Inventory(List<Module> modules, List<Option> options, List<Source> sources, String registry) {}
    record Call(String name, List<? extends ExpressionTree> args, MethodInvocationTree tree) {}

    public static void main(String[] args) {
        try {
            if (Runtime.version().feature() != 21) throw new IllegalArgumentException("Use JDK 21 (project pin: 21.0.11)");
            if (args.length == 1 && args[0].equals("--help")) {
                System.out.print(HELP);
                return;
            }
            if (args.length == 1 && args[0].equals("--self-test")) {
                selfTest();
                return;
            }
            Map<String, String> cli = arguments(args);
            Path root = Path.of(cli.get("--source-root")).toRealPath();
            if (!Files.isDirectory(root)) throw new IllegalArgumentException("--source-root must be a directory");
            Path registry = cli.containsKey("--registry") ? Path.of(cli.get("--registry")).toRealPath() : null;
            Path csv = outputPath(Path.of(cli.get("--csv")), root, registry);
            Path json = outputPath(Path.of(cli.get("--json")), root, registry);
            if (csv.equals(json) || (Files.exists(csv) && Files.exists(json) && Files.isSameFile(csv, json)))
                throw new IllegalArgumentException("--csv and --json must be distinct files");
            Inventory inventory = extract(root, registry);
            String csvText = csv(inventory), jsonText = json(inventory);
            Files.createDirectories(csv.getParent());
            Files.createDirectories(json.getParent());
            Files.writeString(csv, csvText, StandardCharsets.UTF_8);
            Files.writeString(json, jsonText, StandardCharsets.UTF_8);
            System.out.println("PASS " + inventory.modules.size() + " modules, " + inventory.options.size()
                    + " options; types=" + typeCounts(inventory.options) + "; notifyClient="
                    + inventory.options.stream().filter(Option::notifyClient).count() + "/" + inventory.options.size());
            if (registry != null) System.out.println("PASS registry ALL_MODS exactly matches discovered classes");
            for (Option option : inventory.options) if (option.defaultExpression == null)
                System.out.println("FINDING " + option.source + ":" + option.line + ": " + option.moduleClass
                        + "." + option.field + " has no defaultValue expression (recorded as null; not inferred)");
            System.out.println("CSV SHA-256 " + hash(csvText.getBytes(StandardCharsets.UTF_8)));
            System.out.println("JSON SHA-256 " + hash(jsonText.getBytes(StandardCharsets.UTF_8)));
        } catch (IllegalArgumentException | IOException ex) {
            System.err.println("ERROR: " + ex.getMessage());
            System.exit(2);
        }
    }

    private static Map<String, String> arguments(String[] args) {
        Set<String> allowed = Set.of("--source-root", "--registry", "--csv", "--json");
        Map<String, String> result = new HashMap<>();
        for (int i = 0; i < args.length; i += 2) {
            if (!allowed.contains(args[i]) || i + 1 == args.length || args[i + 1].startsWith("--"))
                throw new IllegalArgumentException("Unknown/incomplete argument: " + args[i] + "; use --help");
            if (args[i + 1].isBlank() || result.putIfAbsent(args[i], args[i + 1]) != null)
                throw new IllegalArgumentException("Empty or duplicate argument: " + args[i]);
        }
        if (!result.keySet().containsAll(Set.of("--source-root", "--csv", "--json")))
            throw new IllegalArgumentException("Required: --source-root, --csv, --json; use --help");
        return result;
    }

    // Resolve existing ancestors too, so a symlink cannot redirect output into the inputs.
    private static Path outputPath(Path path, Path root, Path registry) throws IOException {
        Path absolute = path.toAbsolutePath().normalize(), ancestor = absolute;
        while (!Files.exists(ancestor)) ancestor = ancestor.getParent();
        Path resolved = ancestor.toRealPath().resolve(ancestor.relativize(absolute)).normalize();
        if (resolved.startsWith(root) || resolved.equals(registry)
                || (registry != null && Files.exists(resolved) && Files.isSameFile(resolved, registry)))
            throw new IllegalArgumentException("Output would modify a read-only input: " + path);
        if (Files.isDirectory(resolved)) throw new IllegalArgumentException("Output is a directory: " + path);
        return resolved;
    }

    private static Inventory extract(Path root, Path registry) throws IOException {
        List<Path> files;
        try (var walk = Files.walk(root)) {
            List<Path> entries = walk.sorted(Comparator.comparing(p -> portable(root.relativize(p)))).toList();
            for (Path entry : entries) if (Files.isSymbolicLink(entry))
                throw new IllegalArgumentException("Unsupported symbolic link in source tree: " + portable(root.relativize(entry)));
            files = entries.stream().filter(p -> Files.isRegularFile(p) && p.toString().endsWith(".java")).toList();
        }
        if (files.isEmpty()) throw new IllegalArgumentException("No .java module files under --source-root");
        List<Module> modules = new ArrayList<>();
        List<Source> sources = new ArrayList<>();
        for (Path file : files) {
            String relative = portable(root.relativize(file));
            byte[] bytes = Files.readAllBytes(file);
            sources.add(new Source(relative, hash(bytes)));
            modules.add(parseModule(relative, decode(bytes)));
        }
        String registryPath = null;
        if (registry != null) {
            registryPath = portable(root.relativize(registry));
            byte[] bytes = Files.readAllBytes(registry);
            sources.add(new Source(registryPath, hash(bytes)));
            verifyRegistry(registryPath, decode(bytes), modules);
        }
        return inventory(modules, sources, registryPath);
    }

    private static Inventory inventory(List<Module> input, List<Source> sources, String registry) {
        Map<String, String> classes = new TreeMap<>(), ids = new TreeMap<>();
        List<Option> options = new ArrayList<>();
        for (Module module : input) {
            if (classes.putIfAbsent(module.moduleClass, module.source) != null)
                throw new IllegalArgumentException(module.source + ": duplicate module class " + module.moduleClass);
            if (ids.putIfAbsent(module.moduleId, module.moduleClass) != null)
                throw new IllegalArgumentException(module.source + ": duplicate module ID " + module.moduleId);
            options.addAll(module.options);
        }
        options.sort(ORDER);
        List<Module> modules = input.stream().sorted(Comparator.comparing(Module::moduleId).thenComparing(Module::moduleClass)).toList();
        return new Inventory(modules, List.copyOf(options), sources.stream().sorted(Comparator.comparing(Source::path)).toList(), registry);
    }

    private static String portable(Path path) { return path.toString().replace('\\', '/'); }

    private static String decode(byte[] bytes) throws IOException {
        // Reject malformed UTF-8 instead of replacing bytes in supposedly exact expressions.
        return StandardCharsets.UTF_8.newDecoder().decode(java.nio.ByteBuffer.wrap(bytes)).toString();
    }

    private static String hash(byte[] bytes) {
        try { return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes)); }
        catch (java.security.NoSuchAlgorithmException ex) { throw new AssertionError(ex); }
    }

    /** javac parses syntax only; unresolved imports and types never need a classpath. */
    private static final class Parsed {
        final String path, text;
        final CompilationUnitTree unit;
        final SourcePositions positions;

        Parsed(String path, String text) throws IOException {
            this.path = path;
            this.text = text;
            JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
            if (compiler == null) throw new IllegalArgumentException("A full JDK 21 with jdk.compiler is required");
            DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
            JavaFileObject input = new SimpleJavaFileObject(URI.create("string:///Input.java"), JavaFileObject.Kind.SOURCE) {
                @Override public CharSequence getCharContent(boolean ignoreEncodingErrors) { return text; }
            };
            try (StandardJavaFileManager manager = compiler.getStandardFileManager(diagnostics, Locale.ROOT, StandardCharsets.UTF_8)) {
                JavacTask task = (JavacTask) compiler.getTask(null, manager, diagnostics,
                        List.of("-proc:none", "--release", "21"), null, List.of(input));
                unit = task.parse().iterator().next();
                positions = Trees.instance(task).getSourcePositions();
                for (Diagnostic<?> diagnostic : diagnostics.getDiagnostics())
                    if (diagnostic.getKind() == Diagnostic.Kind.ERROR)
                        throw new IllegalArgumentException(path + ":" + diagnostic.getLineNumber() + ":"
                                + diagnostic.getColumnNumber() + ": malformed Java: " + diagnostic.getMessage(Locale.ROOT));
            }
        }

        long line(Tree tree) { return unit.getLineMap().getLineNumber(positions.getStartPosition(unit, tree)); }
        String slice(Tree tree) {
            long start = positions.getStartPosition(unit, tree), end = positions.getEndPosition(unit, tree);
            if (start < 0 || end < start) throw error(tree, "Missing source position");
            return text.substring(Math.toIntExact(start), Math.toIntExact(end));
        }
        IllegalArgumentException error(Tree tree, String message) {
            return new IllegalArgumentException(path + ":" + line(tree) + ": " + message);
        }
        ClassTree onlyClass() {
            if (unit.getTypeDecls().size() != 1 || !(unit.getTypeDecls().getFirst() instanceof ClassTree type)
                    || type.getKind() != Tree.Kind.CLASS)
                throw error(unit, "Expected exactly one top-level class");
            return type;
        }
    }

    private static Module parseModule(String path, String text) throws IOException {
        Parsed p = new Parsed(path, text);
        ClassTree clazz = p.onlyClass();
        String name = clazz.getSimpleName().toString();
        String basename = path.substring(path.lastIndexOf('/') + 1);
        if (!name.startsWith("Mod") || !basename.equals(name + ".java"))
            throw p.error(clazz, "Expected a Mod* class matching the source filename");
        if (clazz.getExtendsClause() != null || !clazz.getImplementsClause().isEmpty() || !clazz.getTypeParameters().isEmpty())
            throw p.error(clazz, "Unsupported module inheritance/generic class");
        List<Option> options = new ArrayList<>();
        Set<String> fields = new HashSet<>(), nodes = new HashSet<>();
        String id = null;
        for (Tree member : clazz.getMembers()) {
            if (member instanceof VariableTree field) {
                Option option = parseOption(p, name, field);
                if (!fields.add(option.field)) throw p.error(field, "Duplicate option field " + option.field);
                if (!nodes.add(option.node)) throw p.error(field, "Duplicate option node " + option.node);
                if (id != null && !id.equals(option.moduleId)) throw p.error(field, "Inconsistent module ID " + option.moduleId);
                id = option.moduleId;
                options.add(option);
            } else if (member instanceof MethodTree method && method.getReturnType() == null) {
                // These holders have only empty constructors or the decompiler's explicit super().
                if (method.getBody() == null) throw p.error(method, "Unsupported constructor");
                for (StatementTree statement : method.getBody().getStatements()) {
                    if (!(statement instanceof ExpressionStatementTree expression)
                            || !(expression.getExpression() instanceof MethodInvocationTree invocation)
                            || !invocation.getMethodSelect().toString().equals("super") || !invocation.getArguments().isEmpty())
                        throw p.error(statement, "Unsupported nontrivial constructor; options must be field declarations");
                }
            } else if (member instanceof BlockTree block && block.getStatements().isEmpty()) {
                // CFR emits empty static initializers.
            } else {
                throw p.error(member, "Unsupported module member; expected option field, constructor or empty block");
            }
        }
        if (options.isEmpty()) throw p.error(clazz, "Missing option declarations/module ID");
        options.sort(ORDER);
        return new Module(id, name, path, List.copyOf(options));
    }

    private static Option parseOption(Parsed p, String moduleClass, VariableTree field) {
        if (!field.getModifiers().getFlags().equals(Set.of(Modifier.PUBLIC, Modifier.STATIC, Modifier.FINAL)))
            throw p.error(field, "Option field must be public static final");
        if (!(field.getType() instanceof ParameterizedTypeTree declared) || declared.getTypeArguments().size() != 1)
            throw p.error(field, "Unsupported option field type (expected SimpleOption<T> or NumberOption<T>)");
        String kind = knownName(p, declared.getType(), Map.of(
                "SimpleOption", "com.lunarclient.apollo.option.SimpleOption",
                "NumberOption", "com.lunarclient.apollo.option.NumberOption"));
        String type = valueType(p, declared.getTypeArguments().getFirst());
        boolean number = kind.equals("NumberOption");
        if (number && !NUMBERS.contains(type)) throw p.error(field, "Unsupported NumberOption type " + type);
        if (field.getInitializer() == null) throw p.error(field, "Missing option initializer");
        List<Call> chain = new ArrayList<>();
        collectChain(p, field.getInitializer(), kind, chain);
        String factory = number ? "number" : "builder";
        if (chain.isEmpty() || !chain.getFirst().name.equals(factory) || !chain.getLast().name.equals("build"))
            throw p.error(field, "Expected " + kind + "." + factory + "() ... .build()");
        Map<String, Call> calls = new HashMap<>();
        for (Call call : chain) {
            int arity = switch (call.name) {
                case "builder", "number", "notifyClient", "build" -> 0;
                case "type", "defaultValue", "min", "max", "comment" -> 1;
                case "node" -> 2;
                default -> throw p.error(call.tree, "Unsupported builder method " + call.name);
            };
            if (call.args.size() != arity) throw p.error(call.tree, "Wrong argument count for " + call.name);
            if (calls.putIfAbsent(call.name, call) != null) throw p.error(call.tree, "Duplicate builder method " + call.name);
        }
        if (calls.containsKey(number ? "builder" : "number")) throw p.error(field, "Wrong option factory");
        for (String required : List.of("node", "type"))
            if (!calls.containsKey(required)) throw p.error(field, "Missing " + required);
        if (number && (!calls.containsKey("min") || !calls.containsKey("max")))
            throw p.error(field, "Missing NumberOption min/max");
        if (!number && (calls.containsKey("min") || calls.containsKey("max")))
            throw p.error(field, "Unsupported SimpleOption min/max");
        Call node = calls.get("node");
        String moduleId = stringLiteral(p, node.args.get(0)), optionNode = stringLiteral(p, node.args.get(1));
        if (moduleId.isEmpty() || optionNode.isEmpty()) throw p.error(node.tree, "Empty module ID/option node");
        ExpressionTree token = plain(calls.get("type").args.getFirst());
        if (!(token instanceof MethodInvocationTree get) || !get.getTypeArguments().isEmpty()
                || !(get.getMethodSelect() instanceof MemberSelectTree select) || !select.getIdentifier().contentEquals("get")
                || !Set.of("TypeToken", "io.leangen.geantyref.TypeToken").contains(select.getExpression().toString())
                || get.getArguments().size() != 1
                || !(plain(get.getArguments().getFirst()) instanceof MemberSelectTree literal)
                || !literal.getIdentifier().contentEquals("class"))
            throw p.error(token, "Unsupported type token; expected TypeToken.get(T.class)");
        if (!type.equals(valueType(p, literal.getExpression()))) throw p.error(token, "Declared type/type token mismatch");
        return new Option(moduleId, p.slice(node.args.get(0)), moduleClass, field.getName().toString(), kind,
                optionNode, p.slice(node.args.get(1)), type, expression(p, calls, "defaultValue"),
                expression(p, calls, "min"), expression(p, calls, "max"), calls.containsKey("notifyClient"),
                p.path, p.line(field.getType()));
    }

    private static String expression(Parsed p, Map<String, Call> calls, String name) {
        Call call = calls.get(name);
        return call == null ? null : p.slice(call.args.getFirst());
    }

    private static ExpressionTree plain(ExpressionTree expression) {
        while (expression instanceof ParenthesizedTree parentheses) expression = parentheses.getExpression();
        return expression;
    }

    private static void collectChain(Parsed p, ExpressionTree expression, String kind, List<Call> result) {
        expression = plain(expression);
        if (expression instanceof TypeCastTree cast) {
            String type = cast.getType().toString();
            if (!type.equals(kind + "." + kind + "Builder")
                    && !type.equals("com.lunarclient.apollo.option." + kind + "." + kind + "Builder"))
                throw p.error(cast, "Unsupported builder cast " + type);
            collectChain(p, cast.getExpression(), kind, result);
            return;
        }
        if (!(expression instanceof MethodInvocationTree invocation)
                || !(invocation.getMethodSelect() instanceof MemberSelectTree select) || !invocation.getTypeArguments().isEmpty())
            throw p.error(expression, "Unsupported builder expression");
        String name = select.getIdentifier().toString();
        if (name.equals("builder") || name.equals("number")) {
            if (!Set.of(kind, "com.lunarclient.apollo.option." + kind).contains(select.getExpression().toString()))
                throw p.error(select, "Unsupported option factory owner");
        } else {
            collectChain(p, select.getExpression(), kind, result);
        }
        result.add(new Call(name, invocation.getArguments(), invocation));
    }

    private static String stringLiteral(Parsed p, ExpressionTree expression) {
        if (!(plain(expression) instanceof LiteralTree literal) || !(literal.getValue() instanceof String value)
                || !singleStringToken(p.slice(plain(expression))))
            throw p.error(expression, "Expected string literal (computed module IDs/nodes are unsupported)");
        return value;
    }

    // javac can fold adjacent string additions even during parse(). Require one lexical
    // literal as well, so "a" + "b" never becomes an invented module ID/node.
    private static boolean singleStringToken(String raw) {
        StringBuilder translated = new StringBuilder();
        int slashRun = 0;
        boolean lastUnicode = false;
        for (int i = 0; i < raw.length(); i++) {
            char c = raw.charAt(i);
            boolean unicode = false;
            if (c == '\\' && (lastUnicode || slashRun % 2 == 0) && i + 1 < raw.length() && raw.charAt(i + 1) == 'u') {
                int digits = i + 1;
                while (digits < raw.length() && raw.charAt(digits) == 'u') digits++;
                if (digits + 4 > raw.length()) return false;
                try { c = (char) Integer.parseInt(raw.substring(digits, digits + 4), 16); }
                catch (NumberFormatException ex) { return false; }
                i = digits + 3;
                unicode = true;
            }
            translated.append(c);
            slashRun = c == '\\' ? slashRun + 1 : 0;
            lastUnicode = unicode;
        }
        String text = translated.toString();
        boolean block = text.startsWith("\"\"\"");
        if (!text.startsWith("\"")) return false;
        for (int i = block ? 3 : 1; i < text.length(); i++) {
            if (text.charAt(i) == '\\') { i++; continue; }
            if (text.charAt(i) == '"' && (!block || text.startsWith("\"\"\"", i)))
                return i + (block ? 3 : 1) == text.length();
        }
        return false;
    }

    private static String valueType(Parsed p, Tree tree) {
        Map<String, String> names = new HashMap<>();
        for (String type : TYPES) names.put(type, type.equals("Color") ? "java.awt.Color" : "java.lang." + type);
        return knownName(p, tree, names);
    }

    private static String knownName(Parsed p, Tree tree, Map<String, String> names) {
        String spelling = tree.toString();
        for (var entry : names.entrySet())
            if (spelling.equals(entry.getKey()) || spelling.equals(entry.getValue())) return entry.getKey();
        throw p.error(tree, "Unsupported type " + spelling);
    }

    private static void verifyRegistry(String path, String text, List<Module> modules) throws IOException {
        Parsed p = new Parsed(path, text);
        ClassTree clazz = p.onlyClass();
        if (!clazz.getSimpleName().contentEquals("Mods")) throw p.error(clazz, "Expected Mods registry class");
        List<VariableTree> rosters = clazz.getMembers().stream().filter(t -> t instanceof VariableTree)
                .map(t -> (VariableTree) t).filter(v -> v.getName().contentEquals("ALL_MODS")).toList();
        if (rosters.size() != 1) throw p.error(clazz, "Missing/duplicate ALL_MODS field");
        ExpressionTree initializer = rosters.getFirst().getInitializer();
        if (initializer == null || !(plain(initializer) instanceof MethodInvocationTree list)
                || !list.getTypeArguments().isEmpty()
                || !Set.of("Arrays.asList", "java.util.Arrays.asList").contains(list.getMethodSelect().toString()))
            throw p.error(rosters.getFirst(), "Unsupported ALL_MODS initializer; expected Arrays.asList");
        Set<String> actual = new TreeSet<>();
        for (ExpressionTree arg : list.getArguments()) {
            if (!(plain(arg) instanceof MemberSelectTree literal) || !literal.getIdentifier().contentEquals("class")
                    || !(literal.getExpression() instanceof IdentifierTree id))
                throw p.error(arg, "Unsupported registry entry; expected ModName.class");
            if (!actual.add(id.getName().toString())) throw p.error(arg, "Duplicate registry entry " + id.getName());
        }
        Set<String> expected = new TreeSet<>();
        for (Module module : modules) expected.add(module.moduleClass);
        if (!actual.equals(expected)) {
            Set<String> missing = new TreeSet<>(expected), extra = new TreeSet<>(actual);
            missing.removeAll(actual);
            extra.removeAll(expected);
            throw p.error(rosters.getFirst(), "Registry mismatch: absent from ALL_MODS=" + missing + ", absent from source=" + extra);
        }
    }

    private static final List<String> COLUMNS = List.of("moduleId", "moduleIdExpression", "moduleClass", "field",
            "optionKind", "node", "nodeExpression", "type", "defaultExpression", "minExpression", "maxExpression",
            "notifyClient", "source", "line");

    private static Map<String, Object> optionObject(Option option) {
        List<Object> values = Arrays.asList(option.moduleId, option.moduleIdExpression, option.moduleClass, option.field,
                option.optionKind, option.node, option.nodeExpression, option.type, option.defaultExpression,
                option.minExpression, option.maxExpression, option.notifyClient, option.source, option.line);
        Map<String, Object> object = new LinkedHashMap<>();
        for (int i = 0; i < COLUMNS.size(); i++) object.put(COLUMNS.get(i), values.get(i));
        return object;
    }

    private static SortedMap<String, Integer> typeCounts(List<Option> options) {
        SortedMap<String, Integer> result = new TreeMap<>();
        for (Option option : options) result.merge(option.type, 1, Integer::sum);
        return result;
    }

    private static String csv(Inventory inventory) {
        StringBuilder out = new StringBuilder(String.join(",", COLUMNS)).append('\n');
        for (Option option : inventory.options) {
            StringJoiner row = new StringJoiner(",");
            for (Object value : optionObject(option).values())
                row.add(value == null ? "" : "\"" + value.toString().replace("\"", "\"\"") + "\"");
            out.append(row).append('\n');
        }
        return out.toString();
    }

    private static String json(Inventory inventory) {
        StringBuilder out = new StringBuilder("{\n  \"schemaVersion\": 1,\n");
        out.append("  \"pathBase\": \"--source-root\",\n");
        out.append("  \"sortOrder\": [\"moduleId\",\"moduleClass\",\"node\",\"field\"],\n");
        out.append("  \"lineDefinition\": \"1-based start of the option field type (annotations excluded)\",\n");
        out.append("  \"expressionPolicy\": \"Verbatim source slices; no Java expressions evaluated. IDs/nodes are decoded string literals.\",\n");
        out.append("  \"registry\": ").append(jsonValue(inventory.registry)).append(",\n");
        out.append("  \"summary\": ").append(jsonValue(object("moduleCount", inventory.modules.size(),
                "optionCount", inventory.options.size(), "typeCounts", typeCounts(inventory.options),
                "notifyClientCount", inventory.options.stream().filter(Option::notifyClient).count(),
                "missingDefaultCount", inventory.options.stream().filter(o -> o.defaultExpression == null).count()))).append(",\n");
        List<Object> sources = new ArrayList<>(), modules = new ArrayList<>(), options = new ArrayList<>(), findings = new ArrayList<>();
        for (Source source : inventory.sources) sources.add(object("path", source.path, "sha256", source.sha256));
        for (Module module : inventory.modules) modules.add(object("moduleId", module.moduleId,
                "moduleClass", module.moduleClass, "source", module.source, "optionCount", module.options.size(),
                "typeCounts", typeCounts(module.options)));
        for (Option option : inventory.options) {
            options.add(optionObject(option));
            if (option.defaultExpression == null) findings.add(object("code", "MISSING_DEFAULT_EXPRESSION",
                    "moduleClass", option.moduleClass, "field", option.field, "source", option.source, "line", option.line,
                    "message", "No defaultValue call in declaration; no default inferred"));
        }
        jsonArray(out, "findings", findings, true);
        jsonArray(out, "sources", sources, true);
        jsonArray(out, "modules", modules, true);
        jsonArray(out, "options", options, false);
        return out.append("}\n").toString();
    }

    private static Map<String, Object> object(Object... entries) {
        Map<String, Object> result = new LinkedHashMap<>();
        for (int i = 0; i < entries.length; i += 2) result.put((String) entries[i], entries[i + 1]);
        return result;
    }

    private static void jsonArray(StringBuilder out, String name, List<?> values, boolean comma) {
        out.append("  \"").append(name).append("\": [\n");
        for (int i = 0; i < values.size(); i++)
            out.append("    ").append(jsonValue(values.get(i))).append(i + 1 == values.size() ? "\n" : ",\n");
        out.append(comma ? "  ],\n" : "  ]\n");
    }

    private static String jsonValue(Object value) {
        if (value == null) return "null";
        if (value instanceof Number || value instanceof Boolean) return value.toString();
        if (value instanceof Map<?, ?> map) {
            StringJoiner joiner = new StringJoiner(",", "{", "}");
            for (var entry : map.entrySet()) joiner.add(jsonValue(entry.getKey()) + ":" + jsonValue(entry.getValue()));
            return joiner.toString();
        }
        String text = value.toString();
        StringBuilder out = new StringBuilder("\"");
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            switch (c) {
                case '\"' -> out.append("\\\"");
                case '\\' -> out.append("\\\\");
                case '\n' -> out.append("\\n");
                case '\r' -> out.append("\\r");
                case '\t' -> out.append("\\t");
                case '\b' -> out.append("\\b");
                case '\f' -> out.append("\\f");
                default -> {
                    if (c < 0x20 || Character.isSurrogate(c)) out.append(String.format(Locale.ROOT, "\\u%04x", (int) c));
                    else out.append(c);
                }
            }
        }
        return out.append('"').toString();
    }

    private static int checks;
    @FunctionalInterface private interface Checked { void run() throws IOException; }

    private static void check(boolean condition, String contract) {
        if (!condition) throw new AssertionError("Self-test failed: " + contract);
        checks++;
    }

    private static void rejects(String expected, Checked action) throws IOException {
        try { action.run(); }
        catch (IllegalArgumentException ex) {
            check(ex.getMessage().contains(expected), "expected '" + expected + "', got '" + ex.getMessage() + "'");
            return;
        }
        throw new AssertionError("Self-test accepted invalid input: " + expected);
    }

    private static String simple(String field, String type, String nodeExpression, String defaultExpression, boolean notify) {
        return "public static final SimpleOption<" + type + "> " + field
                + " = SimpleOption.builder().node(\"fixture\", " + nodeExpression + ").type(TypeToken.get(" + type
                + ".class)).defaultValue(" + defaultExpression + ")" + (notify ? ".notifyClient()" : "") + ".build();";
    }

    private static String number(String field, String type, String min, String max, String value) {
        return "public static final NumberOption<" + type + "> " + field + " = NumberOption.number()"
                + ".node(\"fixture\", \"" + field.toLowerCase(Locale.ROOT) + "\").type(TypeToken.get(" + type
                + ".class)).min(" + min + ").max(" + max + ").defaultValue(" + value + ").notifyClient().build();";
    }

    private static void selfTest() throws IOException {
        String escaped = "\"quote: \\\" slash: \\\\ newline: \\n, ); // not a comment\"";
        String escapedNode = "\"label\\\"\\\\path\"";
        String rgba = "new Color(10, clamp(2, 3), 30, alpha(/* keep */ 40))";
        String rgb = "new Color(\n  1, /* .node(\"fake\", \"fake\") */ 2,\n  3)";
        String fixture = """
                // Fixture only: no third-party source or dependencies.
                public final class ModFixture {
                    /* Fake declaration: SimpleOption<String> FAKE = broken(); */
                    @Deprecated
                    public static final SimpleOption<Boolean> ENABLED =
                        ((SimpleOption.SimpleOptionBuilder) SimpleOption.builder()
                            .comment("decoy .min(99), ); /* literal */")
                            .node("fixture", "enabled")
                            .type(TypeToken.get(Boolean.class))
                            .defaultValue(false) // .defaultValue(true) is not a call
                            .notifyClient()).build();
                """ + simple("RGBA", "Color", "\"rgba\"", rgba, true) + "\n"
                + simple("RGB", "Color", "\"rgb\"", rgb, true) + "\n"
                + simple("TEXT", "String", escapedNode, escaped, false) + "\n"
                + number("COUNT", "Integer", "-(1 + limit(2, 3))", "10", "4") + "\n"
                + number("SCALE", "Float", "Float.valueOf(0.25f)", "Float.valueOf(5.0f)", "Float.valueOf(1.0f)") + "\n"
                + number("DURATION", "Double", "0.0", "1.0", "1.0 / 4.0") + "\n"
                + number("TIME", "Long", "0L", "100L", "1L << 4") + "\n"
                + "private ModFixture() { super(); }\nstatic {}\n}\n";
        Module module = parseModule("nested/ModFixture.java", fixture);
        Map<String, Option> fields = new HashMap<>();
        for (Option option : module.options) fields.put(option.field, option);
        check(module.options.size() == 8 && module.moduleId.equals("fixture"), "all fields and declared module ID");
        check(typeCounts(module.options).equals(Map.of("Boolean", 1, "Color", 2, "String", 1,
                "Integer", 1, "Float", 1, "Double", 1, "Long", 1)), "all seven supported value types");
        check(fields.get("RGBA").defaultExpression.equals(rgba), "nested RGBA constructor arguments/comments preserved");
        check(fields.get("RGB").defaultExpression.equals(rgb), "multiline RGB source expression preserved");
        check(fields.get("TEXT").defaultExpression.equals(escaped), "string escape spelling preserved");
        check(fields.get("TEXT").node.equals("label\"\\path") && fields.get("TEXT").nodeExpression.equals(escapedNode),
                "decoded escaped node and exact node expression");
        check(!fields.get("TEXT").notifyClient && fields.get("ENABLED").notifyClient, "absent notifyClient recorded false");
        check(fields.get("ENABLED").line == 5 && fields.get("ENABLED").source.equals("nested/ModFixture.java"),
                "precise type-start line, annotation excluded, portable relative source");
        check(fields.get("COUNT").minExpression.equals("-(1 + limit(2, 3))")
                && fields.get("COUNT").maxExpression.equals("10"), "nested min and max expressions, not evaluated");
        check(fields.get("SCALE").defaultExpression.equals("Float.valueOf(1.0f)")
                && fields.get("DURATION").defaultExpression.equals("1.0 / 4.0")
                && fields.get("TIME").defaultExpression.equals("1L << 4"), "numeric expressions remain source expressions");
        check(fields.get("RGBA").minExpression == null && fields.get("RGBA").maxExpression == null, "absent bounds are null");
        String declaration = simple("VALUE", "Boolean", "\"value\"", "false", true);
        String basic = "public final class ModTest {\n" + declaration + "\n}\n";
        Module second = parseModule("ModTest.java", basic.replace("\"fixture\"", "\"another\""));
        Inventory inventory = inventory(List.of(module, second), List.of(new Source("nested/ModFixture.java", "test-hash")), null);
        Inventory reverse = inventory(List.of(second, module), inventory.sources, null);
        check(csv(inventory).equals(csv(reverse)) && json(inventory).equals(json(reverse)), "discovery-independent output order");
        check(inventory.options.getFirst().moduleId.equals("another"), "lexical module/node ordering");
        String csv = csv(inventory), json = json(inventory);
        check(csv.contains("\"" + rgba.replace("\"", "\"\"") + "\"")
                && csv.contains("\"" + escaped.replace("\"", "\"\"") + "\""), "CSV quotes expressions containing commas/quotes");
        check(csv.contains("\"" + rgb.replace("\"", "\"\"") + "\""), "CSV preserves embedded newlines in quoted fields");
        check(json.contains("\"defaultExpression\":" + jsonValue(escaped))
                && json.contains("\"minExpression\":null"), "JSON string expressions and null bounds");
        check(jsonValue("\"\\\n\r\t\b\f\u0001").equals("\"\\\"\\\\\\n\\r\\t\\b\\f\\u0001\""), "JSON control-character escaping");
        check(!csv.contains("\r") && !json.contains("\r"), "LF framing for LF fixture input");
        String roster = "class Mods { static final Object ALL_MODS = Arrays.asList(ModFixture.class, ModTest.class); }";
        verifyRegistry("../Mods.java", roster, List.of(module, second));
        checks++;
        rejects("Duplicate registry entry", () -> verifyRegistry("Mods.java", roster.replace("ModTest.class", "ModFixture.class"), List.of(module)));
        rejects("Registry mismatch", () -> verifyRegistry("Mods.java", roster, List.of(module)));
        rejects("Registry mismatch", () -> verifyRegistry("Mods.java", roster.replace(", ModTest.class", ""), List.of(module, second)));
        rejects("Missing/duplicate ALL_MODS", () -> verifyRegistry("Mods.java", "class Mods {}", List.of(module)));
        rejects("Unsupported ALL_MODS", () -> verifyRegistry("Mods.java", roster.replace("Arrays.asList", "List.of"), List.of(module)));
        rejects("Unsupported registry entry", () -> verifyRegistry("Mods.java", roster.replace("ModTest.class", "lookup()"), List.of(module)));
        Module missingDefault = parseModule("ModTest.java", basic.replace(".defaultValue(false)", ""));
        Inventory missingInventory = inventory(List.of(missingDefault), List.of(), null);
        check(missingDefault.options.getFirst().defaultExpression == null
                && json(missingInventory).contains("\"code\":\"MISSING_DEFAULT_EXPRESSION\"")
                && json(missingInventory).contains("\"missingDefaultCount\":1"), "absent default preserved and explicitly reported");
        Module nullDefault = parseModule("ModTest.java", basic.replace(".defaultValue(false)", ".defaultValue(null)"));
        check(nullDefault.options.getFirst().defaultExpression.equals("null")
                && json(inventory(List.of(nullDefault), List.of(), null)).contains("\"missingDefaultCount\":0"),
                "explicit Java null differs from absent default expression");
        String concatenation = "\"a\" + \"b\"";
        Module concatenatedDefault = parseModule("ModTest.java", basic.replace("Boolean", "String").replace("defaultValue(false)", "defaultValue(" + concatenation + ")"));
        check(concatenatedDefault.options.getFirst().defaultExpression.equals(concatenation), "foldable default expression stays verbatim");
        String unicodeNode = "\"va" + "\\" + "u006cue\"";
        Module unicode = parseModule("ModTest.java", basic.replace("\"value\"", unicodeNode));
        check(unicode.options.getFirst().node.equals("value") && unicode.options.getFirst().nodeExpression.equals(unicodeNode),
                "Unicode escape decoded for identity, preserved in source expression");
        String encodedAddition = "\"va" + "\\" + "u0022 + " + "\\" + "u0022lue\"";
        rejects("Expected string literal", () -> parseModule("ModTest.java", basic.replace("\"value\"", encodedAddition)));
        String blockNode = "\"\"\"\nvalue\n\"\"\"";
        Module block = parseModule("ModTest.java", basic.replace("\"value\"", blockNode));
        check(block.options.getFirst().node.equals("value\n") && block.options.getFirst().nodeExpression.equals(blockNode),
                "Java text block string literal preserved and decoded");
        Module crlf = parseModule("nested/ModFixture.java", fixture.replace("\n", "\r\n"));
        check(crlf.options.stream().filter(o -> o.field.equals("ENABLED")).findFirst().orElseThrow().line == 5,
                "CRLF source line accounting");
        String collisionExpression = "Defaults.defaultValue(false).min(1).max(2)";
        Module collision = parseModule("ModTest.java", basic.replace("defaultValue(false)", "defaultValue(" + collisionExpression + ")"));
        check(collision.options.getFirst().defaultExpression.equals(collisionExpression), "nested calls cannot masquerade as chain properties");
        rejects("Missing node", () -> parseModule("ModTest.java", basic.replace(".node(\"fixture\", \"value\")", "")));
        rejects("Missing type", () -> parseModule("ModTest.java", basic.replace(".type(TypeToken.get(Boolean.class))", "")));
        rejects("Duplicate builder method defaultValue", () -> parseModule("ModTest.java", basic.replace(".defaultValue(false)", ".defaultValue(false).defaultValue(true)")));
        rejects("Duplicate builder method notifyClient", () -> parseModule("ModTest.java", basic.replace(".notifyClient()", ".notifyClient().notifyClient()")));
        rejects("Wrong argument count for node", () -> parseModule("ModTest.java", basic.replace("\"fixture\", \"value\"", "\"fixture\"")));
        rejects("Wrong argument count for notifyClient", () -> parseModule("ModTest.java", basic.replace(".notifyClient()", ".notifyClient(true)")));
        rejects("Unsupported builder method surprise", () -> parseModule("ModTest.java", basic.replace(".build()", ".surprise().build()")));
        rejects("Declared type/type token mismatch", () -> parseModule("ModTest.java", basic.replace("Boolean.class", "Integer.class")));
        rejects("Unsupported type token", () -> parseModule("ModTest.java", basic.replace("TypeToken.get(Boolean.class)", "lookup()")));
        rejects("Unsupported type Byte", () -> parseModule("ModTest.java", basic.replace("Boolean", "Byte")));
        rejects("Expected string literal", () -> parseModule("ModTest.java", basic.replace("\"value\"", "\"va\" + \"lue\"")));
        rejects("Empty module ID/option node", () -> parseModule("ModTest.java", basic.replace("\"fixture\"", "\"\"")));
        rejects("Missing option initializer", () -> parseModule("ModTest.java", "class ModTest { public static final SimpleOption<Boolean> A; }"));
        rejects("Missing option declarations", () -> parseModule("ModTest.java", "class ModTest {}"));
        rejects("Unsupported option field type", () -> parseModule("ModTest.java", "class ModTest { public static final Object A = lookup(); }"));
        rejects("public static final", () -> parseModule("ModTest.java", basic.replace("public static final", "static final")));
        rejects("Duplicate option field", () -> parseModule("ModTest.java", basic.replace("\n}", "\n" + declaration + "\n}")));
        rejects("Duplicate option node", () -> parseModule("ModTest.java", basic.replace("\n}", "\n" + declaration.replace(" VALUE ", " OTHER ") + "\n}")));
        rejects("Inconsistent module ID", () -> parseModule("ModTest.java", basic.replace("\n}", "\n" + declaration.replace(" VALUE ", " OTHER ")
                .replace("\"fixture\"", "\"other\"").replace("\"value\"", "\"other-node\"") + "\n}")));
        String numeric = "class ModTest { " + number("N", "Integer", "0", "10", "4") + " }";
        rejects("Missing NumberOption min/max", () -> parseModule("ModTest.java", numeric.replace(".max(10)", "")));
        rejects("Duplicate builder method min", () -> parseModule("ModTest.java", numeric.replace(".min(0)", ".min(0).min(1)")));
        rejects("Unsupported SimpleOption min/max", () -> parseModule("ModTest.java", basic.replace(".build()", ".min(0).max(1).build()")));
        rejects("Unsupported builder cast", () -> parseModule("ModTest.java", basic.replace("SimpleOption.builder()", "((Object) SimpleOption.builder())")));
        rejects("Unsupported module member", () -> parseModule("ModTest.java", basic.replace("\n}", "\nstatic { lookup(); }\n}")));
        rejects("Unsupported module member", () -> parseModule("ModTest.java", basic.replace("\n}", "\nclass Nested {}\n}")));
        rejects("Unsupported nontrivial constructor", () -> parseModule("ModTest.java", basic.replace("\n}", "\nModTest() { lookup(); }\n}")));
        rejects("Unsupported module inheritance", () -> parseModule("ModTest.java", basic.replace("ModTest {", "ModTest extends Base {")));
        rejects("malformed Java", () -> parseModule("ModTest.java", basic.replace(".defaultValue(false)", ".defaultValue(new Color(1, 2)")));
        rejects("malformed Java", () -> parseModule("ModTest.java", basic + "/* unclosed"));
        rejects("matching the source filename", () -> parseModule("ModOther.java", basic));
        rejects("exactly one top-level class", () -> parseModule("ModTest.java", basic + "class Other {}"));
        rejects("duplicate module class", () -> inventory(List.of(module, module), List.of(), null));
        rejects("duplicate module ID", () -> inventory(List.of(module, parseModule("ModTest.java", basic)), List.of(), null));
        rejects("Required:", () -> arguments(new String[0]));
        rejects("duplicate argument", () -> arguments(new String[]{"--csv", "a", "--csv", "b"}));
        rejects("Unknown/incomplete argument", () -> arguments(new String[]{"--wat"}));
        rejects("Unknown/incomplete argument", () -> arguments(new String[]{"--csv", "--json"}));
        System.out.println("PASS " + checks + " offline fixture contracts (AST extraction, expressions, lines, escaping, sorting, registry, malformed/unsupported/duplicate/missing input)");
    }
}
