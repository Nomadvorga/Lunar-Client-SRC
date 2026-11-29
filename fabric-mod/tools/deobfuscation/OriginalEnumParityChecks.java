import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.JarOutputStream;
import javax.tools.DiagnosticCollector;
import javax.tools.FileObject;
import javax.tools.ForwardingJavaFileManager;
import javax.tools.JavaCompiler;
import javax.tools.JavaFileManager;
import javax.tools.JavaFileObject;
import javax.tools.SimpleJavaFileObject;
import javax.tools.StandardJavaFileManager;
import javax.tools.ToolProvider;

/** Offline, fail-closed behavioral checks for exactly three reviewed pure enum owners. */
public final class OriginalEnumParityChecks {
    private static final String[] OWNERS = {
        "com.lunarclient.apollo.api.ApiRequestType",
        "com.lunarclient.apollo.module.title.TitleType",
        "com.lunarclient.apollo.client.mod.LunarClientModType"
    };
    private static final String[][] REVIEWED_NAMES = {
        {"GET", "POST"}, {"TITLE", "SUBTITLE"},
        {"FABRIC_INTERNAL", "FABRIC_EXTERNAL", "FORGE_INTERNAL", "FORGE_EXTERNAL"}
    };
    private static final int MAX_CLASS_BYTES = 131072;
    private static final String ARTIFACT_ROOT =
        "fabric-mod/build/deobfuscation/roundtrip-agent-enum-parity";
    private static final String USAGE = "Usage: OriginalEnumParityChecks --original <jar> "
        + "--recompiled <classes> --output <new.json> | --self-test [--output <new.json>]";

    private OriginalEnumParityChecks() { }

    public static void main(String[] args) {
        int exit;
        try {
            exit = run(args);
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
            System.err.println(USAGE);
            exit = 2;
        } catch (IOException e) {
            System.err.println("Input/output failure: " + e.getMessage());
            exit = 2;
        } catch (Exception e) {
            System.err.println("Checker failure: " + e.getClass().getName() + ": " + e.getMessage());
            exit = 5;
        }
        System.exit(exit);
    }

    private static int run(String[] args) throws Exception {
        Map<String, String> options = new LinkedHashMap<String, String>();
        boolean selfTest = false;
        for (int i = 0; i < args.length; i++) {
            String a = args[i];
            if ("--self-test".equals(a)) {
                require(!selfTest, "Repeated --self-test");
                selfTest = true;
            } else {
                require("--original".equals(a) || "--recompiled".equals(a)
                    || "--output".equals(a), "Unknown argument: " + a);
                require(!options.containsKey(a) && i + 1 < args.length,
                    "Missing or repeated option: " + a);
                options.put(a, args[++i]);
            }
        }
        if (selfTest) {
            require(!options.containsKey("--original") && !options.containsKey("--recompiled"),
                "Self-test cannot accept original or rebuilt inputs");
            Path root = Paths.get(ARTIFACT_ROOT).toAbsolutePath().normalize();
            Files.createDirectories(root);
            Path output = options.containsKey("--output")
                ? Paths.get(options.get("--output"))
                : root.resolve("self-test-" + System.currentTimeMillis() + ".json");
            output = newOutput(output);
            require(output.startsWith(root.toRealPath()), "Self-test output must be under " + root);
            Map<String, Object> report = selfTest(root.toRealPath());
            writeReport(output, report);
            int exit = "pass".equals(report.get("status")) ? 0 : 4;
            System.out.println("self-test=" + report.get("status") + " exit=" + exit + " report=" + output);
            return exit;
        }
        require(options.size() == 3, "All three input/output options are required");
        Path original = Paths.get(options.get("--original")).toRealPath();
        Path rebuilt = Paths.get(options.get("--recompiled")).toRealPath();
        require(Files.isRegularFile(original), "Original must be a regular JAR file");
        require(Files.isDirectory(rebuilt), "Recompiled must be a directory");
        Path output = newOutput(Paths.get(options.get("--output")));
        validatePaths(original, rebuilt, output);

        Map<String, Object> report = baseReport();
        String jarHash = hashFile(original);
        Map<String, byte[]> originalBytes = readOriginal(original);
        Map<String, byte[]> rebuiltBytes = readRebuilt(rebuilt);
        report.put("inputs", map("original_jar", original.toString(), "original_jar_sha256", jarHash,
            "recompiled_directory", rebuilt.toString(), "recompiled_scope_sha256", scopeHash(rebuiltBytes),
            "original_class_sha256", hashes(originalBytes), "recompiled_class_sha256", hashes(rebuiltBytes),
            "scope_hash_definition", "allowlist order: UTF-8 owner, zero byte, SHA-256 class bytes"));
        int exit = compare(originalBytes, rebuiltBytes, report);
        boolean unchanged = jarHash.equals(hashFile(original))
            && hashes(rebuiltBytes).equals(hashes(readRebuilt(rebuilt)));
        report.put("inputs_unchanged_after_checks", unchanged);
        if (!unchanged) {
            report.put("status", "input_changed");
            exit = 5;
        }
        writeReport(output, report);
        System.out.println("enum-parity=" + report.get("status") + " exit=" + exit + " report=" + output);
        return exit;
    }

    private static Map<String, Object> baseReport() {
        return map("schema", "original-enum-parity/v1", "whole_client_parity", false,
            "scope", Arrays.asList(OWNERS), "original_execution_enabled", false,
            "review_policy", "strict pure-enum instruction templates; all six inputs approved before loading",
            "java_version", System.getProperty("java.version"));
    }

    private static Path newOutput(Path requested) throws IOException {
        Path absolute = requested.toAbsolutePath().normalize();
        require(absolute.getFileName() != null && absolute.getParent() != null, "Output must be a file");
        // Resolve the existing parent, including junctions/symlinks, before checking boundaries.
        Path output = absolute.getParent().toRealPath().resolve(absolute.getFileName());
        require(!Files.exists(output, LinkOption.NOFOLLOW_LINKS),
            "Output must not already exist (nothing is overwritten): " + output);
        return output;
    }

    private static void validatePaths(Path original, Path rebuilt, Path output) throws IOException {
        require(!original.startsWith(rebuilt), "Original JAR overlaps the rebuilt reader tree");
        require(!output.startsWith(rebuilt) && !rebuilt.startsWith(output)
            && !output.equals(original) && !original.startsWith(output),
            "Report overlaps an input reader path");
        for (String owner : OWNERS) {
            Path file = rebuilt.resolve(entryName(owner)).toRealPath();
            require(file.startsWith(rebuilt), "Rebuilt class escapes reader tree: " + owner);
            require(!Files.isSameFile(original, file), "Original JAR aliases a rebuilt class");
        }
    }

    private static Map<String, byte[]> readOriginal(Path original) throws IOException {
        Map<String, byte[]> result = new LinkedHashMap<String, byte[]>();
        try (JarFile jar = new JarFile(original.toFile(), false)) {
            Set<String> seen = new LinkedHashSet<String>();
            Enumeration<JarEntry> entries = jar.entries();
            while (entries.hasMoreElements()) {
                JarEntry e = entries.nextElement();
                for (String owner : OWNERS) {
                    if (entryName(owner).equals(e.getName())) {
                        require(seen.add(owner), "Duplicate allowlisted JAR entry: " + owner);
                        try (InputStream in = jar.getInputStream(e)) {
                            result.put(owner, boundedBytes(in));
                        }
                    }
                }
            }
        }
        for (String owner : OWNERS) {
            require(result.containsKey(owner), "Missing original enum: " + owner);
        }
        return result;
    }

    private static Map<String, byte[]> readRebuilt(Path root) throws IOException {
        Map<String, byte[]> result = new LinkedHashMap<String, byte[]>();
        for (String owner : OWNERS) {
            Path file = root.resolve(entryName(owner)).toRealPath();
            require(file.startsWith(root) && Files.isRegularFile(file),
                "Rebuilt enum escapes reader tree or is not regular: " + owner);
            try (InputStream in = Files.newInputStream(file)) {
                result.put(owner, boundedBytes(in));
            }
        }
        return result;
    }

    private static byte[] boundedBytes(InputStream in) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        byte[] buffer = new byte[4096];
        int n;
        while ((n = in.read(buffer)) != -1) {
            require(out.size() + n <= MAX_CLASS_BYTES, "Enum class exceeds safety byte limit");
            out.write(buffer, 0, n);
        }
        return out.toByteArray();
    }

    private static int compare(Map<String, byte[]> original, Map<String, byte[]> rebuilt,
                               Map<String, Object> report) throws Exception {
        List<Object> gates = new ArrayList<Object>();
        boolean safe = true;
        for (int side = 0; side < 2; side++) {
            Map<String, byte[]> bytes = side == 0 ? original : rebuilt;
            for (int i = 0; i < OWNERS.length; i++) {
                String owner = OWNERS[i];
                Map<String, Object> gate = map("side", side == 0 ? "original" : "recompiled",
                    "owner", owner);
                try {
                    PureEnum parsed = new PureEnum(bytes.get(owner), owner);
                    parsed.review();
                    if (side == 0) {
                        require(parsed.names.equals(Arrays.asList(REVIEWED_NAMES[i])),
                            "Original constants differ from the manually reviewed baseline");
                    }
                    gate.put("status", "approved");
                    gate.put("class_major", parsed.major);
                    gate.put("constant_names", parsed.names);
                    gate.put("sha256", hash(bytes.get(owner)));
                } catch (IOException | IllegalArgumentException e) {
                    safe = false;
                    gate.put("status", "blocked");
                    gate.put("reason", e.getMessage());
                }
                gates.add(gate);
            }
        }
        report.put("bytecode_preflight", gates);
        if (!safe) {
            report.put("status", "blocked_unsafe_or_unreviewed");
            report.put("enum_outcomes", Collections.emptyList());
            return 3;
        }
        ClassLoader parent = platformOrBootstrap();
        ScopedLoader left = new ScopedLoader(parent, original);
        ScopedLoader right = new ScopedLoader(parent, rebuilt);
        report.put("classloader_parent", parent == null ? "bootstrap" : parent.getClass().getName());
        report.put("loader_policy", "two separate byte-array loaders; only exact allowlisted owners and java.* parent delegation");
        report.put("original_execution_enabled", true);
        List<Object> outcomes = new ArrayList<Object>();
        boolean pass = true;
        for (String owner : OWNERS) {
            try {
                Class<?> a = Class.forName(owner, true, left);
                Class<?> b = Class.forName(owner, true, right);
                Map<String, Object> sa = snapshot(a);
                Map<String, Object> sb = snapshot(b);
                List<String> probes = probeNames(sa, sb);
                List<Object> va = valueOfCases(a, probes);
                List<Object> vb = valueOfCases(b, probes);
                boolean isolated = a != b && a.getClassLoader() == left && b.getClassLoader() == right;
                boolean constants = sa.get("constants").equals(sb.get("constants"));
                boolean clones = Boolean.TRUE.equals(sa.get("values_returns_fresh_array"))
                    && Boolean.TRUE.equals(sb.get("values_returns_fresh_array"));
                boolean reflection = Boolean.TRUE.equals(sa.get("getEnumConstants_matches_values"))
                    && Boolean.TRUE.equals(sb.get("getEnumConstants_matches_values"));
                boolean cases = va.equals(vb);
                boolean contract = valueOfContract(va, sa) && valueOfContract(vb, sb);
                boolean ownerPass = isolated && constants && clones && reflection && cases && contract;
                outcomes.add(map("owner", owner, "status", ownerPass ? "pass" : "mismatch",
                    "checks", map("isolated_classloaders", isolated, "constant_order_name_ordinal_toString", constants,
                        "values_defensive_copy", clones, "getEnumConstants", reflection,
                        "valueOf_success_bad_null_parity", cases, "valueOf_exception_contract", contract),
                    "original", sa, "recompiled", sb, "original_valueOf", va, "recompiled_valueOf", vb));
                pass &= ownerPass;
            } catch (Exception | LinkageError failure) {
                outcomes.add(map("owner", owner, "status", "runtime_error",
                    "exception_type", failure.getClass().getName(), "message", failure.getMessage()));
                report.put("enum_outcomes", outcomes);
                report.put("status", "runtime_error");
                return 5;
            }
        }
        report.put("enum_outcomes", outcomes);
        report.put("status", pass ? "pass" : "mismatch");
        return pass ? 0 : 1;
    }

    private static ClassLoader platformOrBootstrap() throws Exception {
        try {
            return (ClassLoader) ClassLoader.class.getMethod("getPlatformClassLoader").invoke(null);
        } catch (NoSuchMethodException java8) {
            return null;
        }
    }

    private static final class ScopedLoader extends ClassLoader {
        private final Map<String, byte[]> bytes;
        ScopedLoader(ClassLoader parent, Map<String, byte[]> bytes) {
            super(parent);
            this.bytes = new LinkedHashMap<String, byte[]>();
            for (String owner : OWNERS) {
                this.bytes.put(owner, bytes.get(owner).clone());
            }
        }
        @Override protected synchronized Class<?> loadClass(String name, boolean resolve)
                throws ClassNotFoundException {
            Class<?> type = findLoadedClass(name);
            if (type == null) {
                byte[] code = bytes.get(name);
                if (code != null) {
                    type = defineClass(name, code, 0, code.length);
                } else if (name.startsWith("java.")) {
                    type = super.loadClass(name, false);
                } else {
                    throw new ClassNotFoundException("Outside fixed enum allowlist: " + name);
                }
            }
            if (resolve) resolveClass(type);
            return type;
        }
    }

    private static Map<String, Object> snapshot(Class<?> type) throws Exception {
        require(type.isEnum(), "Reviewed type is not an enum");
        Method values = type.getMethod("values");
        Object[] first = (Object[]) values.invoke(null);
        Object[] second = (Object[]) values.invoke(null);
        List<Object> constants = new ArrayList<Object>();
        for (Object item : second) constants.add(constant(item));
        boolean fresh = first != second;
        if (first.length != 0) {
            first[0] = null;
            Object[] third = (Object[]) values.invoke(null);
            fresh &= third != second && third.length == second.length && third[0] == second[0];
        }
        List<Object> reflected = new ArrayList<Object>();
        for (Object item : type.getEnumConstants()) reflected.add(constant(item));
        return map("constants", constants, "values_returns_fresh_array", fresh,
            "getEnumConstants_matches_values", reflected.equals(constants));
    }

    private static Map<String, Object> constant(Object item) {
        Enum<?> e = (Enum<?>) item;
        return map("name", e.name(), "ordinal", e.ordinal(), "toString", e.toString());
    }

    @SuppressWarnings("unchecked")
    private static List<String> probeNames(Map<String, Object> a, Map<String, Object> b) {
        Set<String> names = new LinkedHashSet<String>();
        for (Map<String, Object> snapshot : Arrays.asList(a, b)) {
            for (Object item : (List<Object>) snapshot.get("constants")) {
                names.add((String) ((Map<String, Object>) item).get("name"));
            }
        }
        String first = names.iterator().next();
        names.add("");
        names.add("__ENUM_PARITY_MISSING__");
        names.add(first.toLowerCase(Locale.ROOT));
        names.add(" " + first + " ");
        List<String> probes = new ArrayList<String>(names);
        probes.add(null);
        return probes;
    }

    private static List<Object> valueOfCases(Class<?> type, List<String> probes) throws Exception {
        Method method = type.getMethod("valueOf", String.class);
        List<Object> results = new ArrayList<Object>();
        for (String name : probes) {
            Map<String, Object> row = map("input", name);
            try {
                row.put("result", constant(method.invoke(null, new Object[] {name})));
            } catch (InvocationTargetException wrapped) {
                Throwable cause = wrapped.getCause();
                row.put("exception_type", cause.getClass().getName());
                row.put("exception_message", cause.getMessage());
            }
            results.add(row);
        }
        return results;
    }

    @SuppressWarnings("unchecked")
    private static boolean valueOfContract(List<Object> results, Map<String, Object> snapshot) {
        Map<String, Object> constants = new LinkedHashMap<String, Object>();
        for (Object o : (List<Object>) snapshot.get("constants")) {
            constants.put((String) ((Map<String, Object>) o).get("name"), o);
        }
        for (Object o : results) {
            Map<String, Object> row = (Map<String, Object>) o;
            String name = (String) row.get("input");
            if (name == null) {
                if (!"java.lang.NullPointerException".equals(row.get("exception_type"))) return false;
            } else if (constants.containsKey(name)) {
                if (!constants.get(name).equals(row.get("result"))) return false;
            } else if (!"java.lang.IllegalArgumentException".equals(row.get("exception_type"))) return false;
        }
        return true;
    }

    /** Classfile parser plus exact instruction grammar, not a general bytecode executor. */
    private static final class PureEnum {
        final String owner;
        final String internal;
        final String descriptor;
        final String array;
        final List<String> names = new ArrayList<String>();
        final Map<String, byte[]> code = new LinkedHashMap<String, byte[]>();
        final Object[] cp;
        final int[] tags;
        final int major;
        String backing;

        PureEnum(byte[] bytes, String owner) throws IOException {
            require(Arrays.asList(OWNERS).contains(owner), "Owner is not explicitly allowlisted");
            require(bytes != null && bytes.length <= MAX_CLASS_BYTES, "Missing or oversized class");
            this.owner = owner;
            internal = owner.replace('.', '/');
            descriptor = "L" + internal + ";";
            array = "[" + descriptor;
            DataInputStream in = new DataInputStream(new ByteArrayInputStream(bytes));
            require(in.readInt() == 0xcafebabe, "Invalid class magic");
            int minor = in.readUnsignedShort();
            major = in.readUnsignedShort();
            int runtimeMajor = (int) Double.parseDouble(System.getProperty("java.class.version"));
            require(minor == 0 && major >= 49 && major <= 70 && major <= runtimeMajor,
                "Unsupported class version for this runtime");
            int count = in.readUnsignedShort();
            require(count > 1 && count <= 2048, "Constant pool exceeds enum budget");
            cp = new Object[count];
            tags = new int[count];
            for (int i = 1; i < count; i++) {
                int tag = tags[i] = in.readUnsignedByte();
                if (tag == 1) cp[i] = in.readUTF();
                else if (tag == 3) cp[i] = in.readInt();
                else if (tag == 7 || tag == 8) cp[i] = in.readUnsignedShort();
                else if (tag == 9 || tag == 10 || tag == 12) {
                    cp[i] = new int[] {in.readUnsignedShort(), in.readUnsignedShort()};
                } else throw new IllegalArgumentException("Non-enum constant-pool tag: " + tag);
            }
            int flags = in.readUnsignedShort();
            require((flags & 0x4011) == 0x4011 && (flags & ~0x5031) == 0,
                "Class must be a public final enum");
            require(internal.equals(clazz(in.readUnsignedShort())), "Class owner mismatch");
            require("java/lang/Enum".equals(clazz(in.readUnsignedShort())), "Superclass must be Enum");
            require(in.readUnsignedShort() == 0, "Interfaces are outside reviewed scope");
            int fields = in.readUnsignedShort();
            require(fields >= 2 && fields <= 17, "Unexpected enum field count");
            for (int i = 0; i < fields; i++) {
                int access = in.readUnsignedShort();
                String name = utf(in.readUnsignedShort());
                String desc = utf(in.readUnsignedShort());
                if (access == 0x4019 && descriptor.equals(desc)) {
                    require(!names.contains(name), "Duplicate enum field");
                    names.add(name);
                } else {
                    require(access == 0x101a && array.equals(desc) && backing == null,
                        "Nonstandard state field is forbidden");
                    backing = name;
                }
                require(in.readUnsignedShort() == 0, "Field attributes are outside reviewed scope");
            }
            require(backing != null && !names.isEmpty(), "Missing constants or backing array");
            int methods = in.readUnsignedShort();
            require(methods == 4 || methods == 5, "Additional enum behavior is forbidden");
            for (int i = 0; i < methods; i++) {
                int access = in.readUnsignedShort();
                String name = utf(in.readUnsignedShort());
                String desc = utf(in.readUnsignedShort());
                int expected;
                if ("<init>".equals(name) && "(Ljava/lang/String;I)V".equals(desc)) expected = 2;
                else if ("<clinit>".equals(name) && "()V".equals(desc)) expected = 8;
                else if ("values".equals(name) && ("()" + array).equals(desc)) expected = 9;
                else if ("valueOf".equals(name) && ("(Ljava/lang/String;)" + descriptor).equals(desc)) expected = 9;
                else if ("$values".equals(name) && ("()" + array).equals(desc)) expected = 0x100a;
                else throw new IllegalArgumentException("Nonstandard method is forbidden: " + name + desc);
                require(access == expected && !code.containsKey(name), "Method flags or duplicate method rejected");
                int attributes = in.readUnsignedShort();
                byte[] instructions = null;
                for (int j = 0; j < attributes; j++) {
                    String attribute = utf(in.readUnsignedShort());
                    byte[] contents = attribute(in);
                    if ("Code".equals(attribute)) {
                        require(instructions == null, "Duplicate Code attribute");
                        DataInputStream body = new DataInputStream(new ByteArrayInputStream(contents));
                        require(body.readUnsignedShort() <= 16 && body.readUnsignedShort() <= 4,
                            "Stack/locals outside enum budget");
                        int length = body.readInt();
                        require(length > 0 && length <= 8192, "Instruction budget exceeded");
                        instructions = new byte[length];
                        body.readFully(instructions);
                        require(body.readUnsignedShort() == 0, "Exception handlers are forbidden");
                        skipAttributes(body);
                        require(body.available() == 0, "Trailing Code bytes");
                    }
                }
                require(instructions != null, "Missing method code");
                code.put(name, instructions);
            }
            skipAttributes(in);
            require(in.available() == 0, "Trailing classfile bytes");
        }

        void review() {
            Instructions c = instructions("<init>");
            c.op(0x2a); c.op(0x2b); c.op(0x1c);
            c.member(0xb7, 10, "java/lang/Enum", "<init>", "(Ljava/lang/String;I)V");
            c.op(0xb1); c.end();
            c = instructions("values");
            c.member(0xb2, 9, internal, backing, array);
            c.member(0xb6, 10, array, "clone", "()Ljava/lang/Object;");
            c.type(0xc0, array); c.op(0xb0); c.end();
            c = instructions("valueOf");
            c.literalClass(internal); c.op(0x2a);
            c.member(0xb8, 10, "java/lang/Enum", "valueOf", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;");
            c.type(0xc0, internal); c.op(0xb0); c.end();
            c = instructions("<clinit>");
            for (int i = 0; i < names.size(); i++) {
                c.type(0xbb, internal); c.op(0x59); c.literalString(names.get(i)); c.integer(i);
                c.member(0xb7, 10, internal, "<init>", "(Ljava/lang/String;I)V");
                c.member(0xb3, 9, internal, names.get(i), descriptor);
            }
            if (code.containsKey("$values")) {
                c.member(0xb8, 10, internal, "$values", "()" + array);
                Instructions helper = instructions("$values");
                arrayBody(helper); helper.op(0xb0); helper.end();
            } else arrayBody(c);
            c.member(0xb3, 9, internal, backing, array); c.op(0xb1); c.end();
        }

        void arrayBody(Instructions c) {
            c.integer(names.size()); c.type(0xbd, internal);
            for (int i = 0; i < names.size(); i++) {
                c.op(0x59); c.integer(i);
                c.member(0xb2, 9, internal, names.get(i), descriptor); c.op(0x53);
            }
        }
        Instructions instructions(String name) {
            require(code.containsKey(name), "Missing standard method: " + name);
            return new Instructions(code.get(name));
        }
        void skipAttributes(DataInputStream in) throws IOException {
            int n = in.readUnsignedShort();
            for (int i = 0; i < n; i++) { utf(in.readUnsignedShort()); attribute(in); }
        }
        byte[] attribute(DataInputStream in) throws IOException {
            int length = in.readInt();
            require(length >= 0 && length <= MAX_CLASS_BYTES && length <= in.available(),
                "Invalid attribute length");
            byte[] data = new byte[length]; in.readFully(data); return data;
        }
        Object pool(int index, int tag) {
            require(index > 0 && index < cp.length && tags[index] == tag, "Invalid constant-pool reference");
            return cp[index];
        }
        String utf(int index) { return (String) pool(index, 1); }
        String clazz(int index) { return utf((Integer) pool(index, 7)); }

        final class Instructions {
            final byte[] bytes;
            int position;
            Instructions(byte[] bytes) { this.bytes = bytes; }
            int u1() {
                require(position < bytes.length, "Truncated enum instruction");
                return bytes[position++] & 255;
            }
            int u2() { return (u1() << 8) | u1(); }
            void op(int expected) {
                int actual = u1();
                require(actual == expected, "Nonstandard opcode at " + (position - 1)
                    + ": expected 0x" + Integer.toHexString(expected) + " got 0x" + Integer.toHexString(actual));
            }
            void type(int opcode, String expected) {
                op(opcode); require(expected.equals(clazz(u2())), "Unexpected type reference");
            }
            void member(int opcode, int tag, String owner, String name, String desc) {
                op(opcode);
                int[] ref = (int[]) pool(u2(), tag);
                int[] nt = (int[]) pool(ref[1], 12);
                require(owner.equals(clazz(ref[0])) && name.equals(utf(nt[0])) && desc.equals(utf(nt[1])),
                    "Unexpected field/method reference; pure enum scope refused");
            }
            int literal() {
                int opcode = u1();
                require(opcode == 0x12 || opcode == 0x13, "Expected ldc or ldc_w");
                return opcode == 0x12 ? u1() : u2();
            }
            void literalClass(String expected) {
                require(expected.equals(clazz(literal())), "Unexpected class literal");
            }
            void literalString(String expected) {
                require(expected.equals(utf((Integer) pool(literal(), 8))), "Unexpected enum constant name");
            }
            void integer(int expected) {
                int opcode = u1();
                int value;
                if (opcode >= 0x02 && opcode <= 0x08) value = opcode - 3;
                else if (opcode == 0x10) value = (byte) u1();
                else if (opcode == 0x11) value = (short) u2();
                else if (opcode == 0x12 || opcode == 0x13) value = (Integer) pool(opcode == 0x12 ? u1() : u2(), 3);
                else throw new IllegalArgumentException("Unexpected ordinal/array-length opcode");
                require(value == expected, "Unexpected ordinal or array index");
            }
            void end() { require(position == bytes.length, "Extra instructions are forbidden"); }
        }
    }

    private static Map<String, Object> selfTest(Path artifactRoot) throws Exception {
        Map<String, Object> report = baseReport();
        report.put("mode", "synthetic_self_test");
        List<Object> checks = new ArrayList<Object>();
        Map<String, byte[]> clean = compileFixture(-1, null);
        Map<String, Object> positive = baseReport();
        check(checks, "identical_pure_enums_pass", compare(clean, clean, positive) == 0);
        check(checks, "bootstrap_or_platform_parent", !String.valueOf(positive.get("classloader_parent")).contains("AppClassLoader"));
        Map<String, byte[]> reorderedBytes = compileFixture(0, "POST, GET");
        Map<String, Object> reordered = baseReport();
        check(checks, "reordered_constants_are_behavioral_mismatch",
            compare(clean, reorderedBytes, reordered) == 1);
        Map<String, Object> renamed = baseReport();
        check(checks, "renamed_constant_changes_valueOf", compare(clean, compileFixture(1, "TITLE, OTHER"), renamed) == 1);
        Map<String, byte[]> poison = compileFixture(0,
            "GET, POST; static { System.setProperty(\"enum.parity.fixture.executed\", \"yes\"); }");
        String before = System.getProperty("enum.parity.fixture.executed");
        Map<String, Object> unsafeOriginal = baseReport();
        check(checks, "unsafe_original_initializer_blocks_all_execution",
            compare(poison, clean, unsafeOriginal) == 3
                && Boolean.FALSE.equals(unsafeOriginal.get("original_execution_enabled")));
        Map<String, Object> unsafeRebuilt = baseReport();
        check(checks, "unsafe_rebuilt_initializer_blocks_original_execution",
            compare(clean, poison, unsafeRebuilt) == 3
                && Boolean.FALSE.equals(unsafeRebuilt.get("original_execution_enabled")));
        check(checks, "unsafe_fixture_side_effect_never_executed",
            equal(before, System.getProperty("enum.parity.fixture.executed")));
        Map<String, Object> override = baseReport();
        check(checks, "toString_override_is_outside_reviewed_purity",
            compare(clean, compileFixture(2, "FABRIC_INTERNAL, FABRIC_EXTERNAL, FORGE_INTERNAL, FORGE_EXTERNAL; "
                + "public String toString() { return \"changed\"; }"), override) == 3);
        boolean arbitrary = false;
        try { new PureEnum(clean.get(OWNERS[0]), "arbitrary.NotAllowed"); }
        catch (IllegalArgumentException expected) { arbitrary = true; }
        check(checks, "arbitrary_owner_is_refused", arbitrary);
        Map<String, byte[]> truncated = new LinkedHashMap<String, byte[]>(clean);
        truncated.put(OWNERS[0], Arrays.copyOf(clean.get(OWNERS[0]), 20));
        Map<String, Object> truncatedReport = baseReport();
        check(checks, "truncated_class_blocks_all_execution", compare(clean, truncated, truncatedReport) == 3);
        Map<String, byte[]> wrongOwner = new LinkedHashMap<String, byte[]>(clean);
        wrongOwner.put(OWNERS[0], clean.get(OWNERS[1]));
        check(checks, "entry_owner_spoof_is_refused", compare(clean, wrongOwner, baseReport()) == 3);
        Map<String, byte[]> unsupported = new LinkedHashMap<String, byte[]>(clean);
        byte[] future = clean.get(OWNERS[0]).clone();
        future[6] = 0; future[7] = 127;
        unsupported.put(OWNERS[0], future);
        Map<String, Object> versionReport = baseReport();
        check(checks, "unsupported_class_version_blocks_all_execution",
            compare(clean, unsupported, versionReport) == 3
                && Boolean.FALSE.equals(versionReport.get("original_execution_enabled")));

        // Filesystem fixtures are confined to this agent's artifact directory and never overwrite inputs.
        Path fixtures = Files.createTempDirectory(artifactRoot, "self-test-paths-");
        Path jar = fixtures.resolve("original.jar");
        Path classes = fixtures.resolve("classes");
        writeFixtureJar(jar, clean);
        writeFixtureDirectory(classes, clean);
        writeFixtureJar(fixtures.resolve("unsafe-original.jar"), poison);
        writeFixtureDirectory(fixtures.resolve("classes-reordered"), reorderedBytes);
        writeFixtureDirectory(fixtures.resolve("classes-unsafe"), poison);
        check(checks, "jar_reader_returns_only_scoped_entries", hashes(clean).equals(hashes(readOriginal(jar))));
        check(checks, "directory_reader_matches_scoped_entries", hashes(clean).equals(hashes(readRebuilt(classes))));
        boolean reportOverlap = false;
        try { validatePaths(jar, classes, classes.resolve("report.json")); }
        catch (IllegalArgumentException expected) { reportOverlap = true; }
        check(checks, "report_inside_reader_tree_refused", reportOverlap);
        boolean inputOverlap = false;
        try { validatePaths(classes.resolve(entryName(OWNERS[0])), classes, fixtures.resolve("report.json")); }
        catch (IllegalArgumentException expected) { inputOverlap = true; }
        check(checks, "original_inside_reader_tree_refused", inputOverlap);
        boolean existing = false;
        try { newOutput(jar); }
        catch (IllegalArgumentException expected) { existing = true; }
        check(checks, "existing_output_never_overwritten", existing);
        check(checks, "scoped_hash_changes_for_modified_class",
            !scopeHash(clean).equals(scopeHash(reorderedBytes)));
        boolean loaderBlocked = false;
        try { new ScopedLoader(platformOrBootstrap(), clean).loadClass("com.lunarclient.NotAllowed"); }
        catch (ClassNotFoundException expected) { loaderBlocked = true; }
        check(checks, "loader_refuses_nonallowlisted_owner", loaderBlocked);
        report.put("checks", checks);
        report.put("positive_fixture", positive);
        report.put("reordered_fixture", reordered);
        report.put("renamed_fixture", renamed);
        report.put("unsafe_original_fixture", unsafeOriginal);
        report.put("unsafe_recompiled_fixture", unsafeRebuilt);
        report.put("fixture_scope_sha256", scopeHash(clean));
        report.put("fixture_class_sha256", hashes(clean));
        report.put("filesystem_fixture_directory", fixtures.toString());
        boolean pass = true;
        for (Object row : checks) pass &= Boolean.TRUE.equals(((Map<?, ?>) row).get("pass"));
        report.put("status", pass ? "pass" : "self_test_failed");
        return report;
    }

    private static void check(List<Object> rows, String name, boolean pass) {
        rows.add(map("check", name, "pass", pass));
    }

    private static void writeFixtureJar(Path jar, Map<String, byte[]> bytes) throws IOException {
        try (JarOutputStream out = new JarOutputStream(Files.newOutputStream(jar, StandardOpenOption.CREATE_NEW))) {
            for (String owner : OWNERS) {
                out.putNextEntry(new JarEntry(entryName(owner)));
                out.write(bytes.get(owner)); out.closeEntry();
            }
        }
    }

    private static void writeFixtureDirectory(Path root, Map<String, byte[]> bytes) throws IOException {
        Files.createDirectory(root);
        for (String owner : OWNERS) {
            Path file = root.resolve(entryName(owner));
            Files.createDirectories(file.getParent());
            Files.write(file, bytes.get(owner), StandardOpenOption.CREATE_NEW);
        }
    }

    private static Map<String, byte[]> compileFixture(int changed, String constants) throws IOException {
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        require(compiler != null, "--self-test requires a JDK, not a JRE");
        final Map<String, ByteArrayOutputStream> generated = new LinkedHashMap<String, ByteArrayOutputStream>();
        DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<JavaFileObject>();
        StandardJavaFileManager standard = compiler.getStandardFileManager(diagnostics, Locale.ROOT, StandardCharsets.UTF_8);
        try (JavaFileManager manager = new ForwardingJavaFileManager<StandardJavaFileManager>(standard) {
            @Override public JavaFileObject getJavaFileForOutput(Location location, final String name,
                    JavaFileObject.Kind kind, FileObject sibling) {
                return new SimpleJavaFileObject(URI.create("memory:///" + entryName(name)), kind) {
                    @Override public OutputStream openOutputStream() {
                        ByteArrayOutputStream out = new ByteArrayOutputStream(); generated.put(name, out); return out;
                    }
                };
            }
        }) {
            List<JavaFileObject> sources = new ArrayList<JavaFileObject>();
            for (int i = 0; i < OWNERS.length; i++) {
                final String owner = OWNERS[i];
                String body = i == changed ? constants : join(REVIEWED_NAMES[i], ", ");
                int dot = owner.lastIndexOf('.');
                final String text = "package " + owner.substring(0, dot) + "; public enum "
                    + owner.substring(dot + 1) + " { " + body + " }";
                sources.add(new SimpleJavaFileObject(URI.create("string:///" + owner.replace('.', '/') + ".java"),
                        JavaFileObject.Kind.SOURCE) {
                    @Override public CharSequence getCharContent(boolean ignoreErrors) { return text; }
                });
            }
            StringWriter messages = new StringWriter();
            boolean ok = compiler.getTask(new PrintWriter(messages), manager, diagnostics,
                Arrays.asList("-proc:none", "-source", "8", "-target", "8", "-classpath", "", "-sourcepath", ""),
                null, sources).call();
            require(ok, "Fixture compilation failed: " + diagnostics.getDiagnostics() + messages);
        }
        Map<String, byte[]> result = new LinkedHashMap<String, byte[]>();
        for (String owner : OWNERS) {
            require(generated.containsKey(owner), "Fixture compiler omitted allowlisted owner");
            result.put(owner, generated.get(owner).toByteArray());
        }
        return result;
    }

    private static String entryName(String owner) { return owner.replace('.', '/') + ".class"; }
    private static boolean equal(Object a, Object b) { return a == null ? b == null : a.equals(b); }
    private static void require(boolean condition, String message) {
        if (!condition) throw new IllegalArgumentException(message);
    }
    private static Map<String, Object> map(Object... entries) {
        Map<String, Object> result = new LinkedHashMap<String, Object>();
        for (int i = 0; i < entries.length; i += 2) result.put((String) entries[i], entries[i + 1]);
        return result;
    }
    private static String join(String[] values, String separator) {
        StringBuilder text = new StringBuilder();
        for (String value : values) { if (text.length() > 0) text.append(separator); text.append(value); }
        return text.toString();
    }
    private static MessageDigest digest() {
        try { return MessageDigest.getInstance("SHA-256"); }
        catch (java.security.NoSuchAlgorithmException e) { throw new AssertionError(e); }
    }
    private static String hash(byte[] bytes) { return hex(digest().digest(bytes)); }
    private static String hashFile(Path file) throws IOException {
        MessageDigest digest = digest();
        try (InputStream in = Files.newInputStream(file)) {
            byte[] buffer = new byte[32768]; int n;
            while ((n = in.read(buffer)) != -1) digest.update(buffer, 0, n);
        }
        return hex(digest.digest());
    }
    private static String hex(byte[] bytes) {
        char[] digits = "0123456789abcdef".toCharArray();
        StringBuilder text = new StringBuilder(bytes.length * 2);
        for (byte b : bytes) text.append(digits[(b & 255) >>> 4]).append(digits[b & 15]);
        return text.toString();
    }
    private static Map<String, String> hashes(Map<String, byte[]> bytes) {
        Map<String, String> result = new LinkedHashMap<String, String>();
        for (String owner : OWNERS) result.put(owner, hash(bytes.get(owner)));
        return result;
    }
    private static String scopeHash(Map<String, byte[]> bytes) {
        MessageDigest digest = digest();
        for (String owner : OWNERS) {
            digest.update(owner.getBytes(StandardCharsets.UTF_8)); digest.update((byte) 0);
            digest.update(OriginalEnumParityChecks.digest().digest(bytes.get(owner)));
        }
        return hex(digest.digest());
    }
    private static void writeReport(Path output, Map<String, Object> report) throws IOException {
        byte[] bytes = (json(report) + "\n").getBytes(StandardCharsets.UTF_8);
        Files.write(output, bytes, StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE);
    }
    private static String json(Object value) {
        if (value == null) return "null";
        if (value instanceof Boolean || value instanceof Number) return value.toString();
        StringBuilder text = new StringBuilder();
        if (value instanceof Map) {
            text.append('{');
            for (Map.Entry<?, ?> e : ((Map<?, ?>) value).entrySet()) {
                if (text.length() > 1) text.append(',');
                text.append(json(e.getKey().toString())).append(':').append(json(e.getValue()));
            }
            return text.append('}').toString();
        }
        if (value instanceof Iterable) {
            text.append('[');
            for (Object e : (Iterable<?>) value) {
                if (text.length() > 1) text.append(','); text.append(json(e));
            }
            return text.append(']').toString();
        }
        text.append('"');
        for (char c : value.toString().toCharArray()) {
            if (c == '"' || c == '\\') text.append('\\').append(c);
            else if (c < 32 || Character.isSurrogate(c)) {
                String h = Integer.toHexString(c); text.append("\\u");
                for (int i = h.length(); i < 4; i++) text.append('0'); text.append(h);
            } else text.append(c);
        }
        return text.append('"').toString();
    }
}
