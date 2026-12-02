package lunardeobf;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import javax.tools.JavaCompiler;
import javax.tools.ToolProvider;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.RecordComponentVisitor;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InvokeDynamicInsnNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodNode;

/**
 * End-to-end test on a JAR built here: small sources are compiled, obfuscated the way the real
 * input is (reused names from a five-letter alphabet, a class named like a package, throws
 * clauses, Record attributes and bridge flags removed) and then put through the whole loop.
 * Every class must come back identical, and the comparison must still catch real changes.
 */
final class SelfTest {
    private SelfTest() {
    }

    private static final Map<String, String> SOURCES = new TreeMap<>(Map.of(
            "zzdemo/ZzShape.java", """
                    package zzdemo;
                    public interface ZzShape {
                        double zzArea();
                        String zzLabel();
                    }
                    """,
            "zzdemo/ZzKind.java", """
                    package zzdemo;
                    public enum ZzKind {
                        ROUND, SQUARE, FLAT;
                        public boolean zzCurved() {
                            return this == ROUND;
                        }
                    }
                    """,
            "zzdemo/ZzCircle.java", """
                    package zzdemo;
                    public final class ZzCircle implements ZzShape, Comparable<ZzCircle> {
                        private final double zzRadius;
                        private static int zzCount;
                        public ZzCircle(double radius) {
                            this.zzRadius = radius;
                            zzCount++;
                        }
                        public double zzArea() {
                            return Math.PI * this.zzRadius * this.zzRadius;
                        }
                        public String zzLabel() {
                            return "circle " + this.zzRadius;
                        }
                        public int compareTo(ZzCircle other) {
                            return Double.compare(this.zzRadius, other.zzRadius);
                        }
                        public static int zzCreated() {
                            return zzCount;
                        }
                    }
                    """,
            "zzdemo/ZzPoint.java", """
                    package zzdemo;
                    public record ZzPoint(int zzX, int zzY) {
                        public int zzSum() {
                            return this.zzX + this.zzY;
                        }
                    }
                    """,
            "zzdemo/ZzSetting.java", """
                    package zzdemo;
                    public class ZzSetting {
                        private final String zzId;
                        private boolean zzEnabled;
                        public ZzSetting(String id) {
                            this.zzId = id;
                        }
                        public String getId() {
                            return "WEATHER_CHANGER";
                        }
                        public boolean isEnabled() {
                            return this.zzEnabled;
                        }
                        public void setEnabled(boolean enabled) {
                            this.zzEnabled = enabled;
                        }
                        public String zzKey() {
                            return this.zzId;
                        }
                    }
                    """,
            "zzdemo/ZzRegistry.java", """
                    package zzdemo;
                    import java.io.BufferedReader;
                    import java.io.File;
                    import java.io.FileReader;
                    import java.io.IOException;
                    import java.util.ArrayList;
                    import java.util.Comparator;
                    import java.util.HashMap;
                    import java.util.List;
                    import java.util.Map;
                    import java.util.function.Supplier;
                    import zzdemo.zzinner.ZzHelper;
                    public class ZzRegistry {
                        private final Map<String, ZzShape> zzShapes = new HashMap<>();
                        private final List<Runnable> zzListeners = new ArrayList<>();
                        private final ZzSetting zzMode = new ZzSetting("weatherMode");
                        public void zzAdd(String name, ZzShape shape) {
                            this.zzShapes.put(name, shape);
                            this.zzListeners.forEach(Runnable::run);
                        }
                        public double zzTotal() {
                            double total = 0.0;
                            for (ZzShape shape : this.zzShapes.values()) {
                                total += shape.zzArea();
                            }
                            return ZzHelper.zzRound(total);
                        }
                        public void zzOnChange(Runnable listener) {
                            this.zzListeners.add(listener);
                        }
                        public Supplier<String> zzDescribe(String prefix) {
                            return () -> prefix + this.zzShapes.size();
                        }
                        public Comparator<ZzShape> zzByArea() {
                            return new Comparator<ZzShape>() {
                                public int compare(ZzShape a, ZzShape b) {
                                    return Double.compare(a.zzArea(), b.zzArea());
                                }
                            };
                        }
                        public String zzRead(File file) throws IOException {
                            BufferedReader in = new BufferedReader(new FileReader(file));
                            String line = in.readLine();
                            in.close();
                            return line;
                        }
                        public int zzSafeLength(File file) {
                            try {
                                return this.zzRead(file).length();
                            } catch (IOException e) {
                                return -1;
                            }
                        }
                        public ZzSetting zzSetting() {
                            return this.zzMode;
                        }
                        public class ZzEntry {
                            final String zzKey;
                            ZzEntry(String key) {
                                this.zzKey = key;
                            }
                            ZzShape zzGet() {
                                return ZzRegistry.this.zzShapes.get(this.zzKey);
                            }
                        }
                        public static final class ZzStats {
                            public int zzHits;
                            public long zzBytes;
                        }
                    }
                    """,
            "zzdemo/ZzCopy.java", """
                    package zzdemo;
                    public interface ZzCopy<T extends ZzCopy<T>> {
                        T clone();
                        final class ZzLeaf implements ZzCopy<ZzLeaf> {
                            public ZzLeaf clone() {
                                return new ZzLeaf();
                            }
                        }
                    }
                    """,
            "zzdemo/ZzFields.java", """
                    package zzdemo;
                    import java.util.HashSet;
                    public class ZzFields {
                        public static HashSet<String> zzFirst = new HashSet<String>();
                        static {
                            zzFirst.add("a");
                            zzFirst.add("b");
                        }
                        public static HashSet<String> zzSecond = new HashSet<String>();
                        static {
                            zzSecond.add("c");
                        }
                    }
                    """,
            "zzdemo/ZzOption.java", """
                    package zzdemo;
                    public abstract class ZzOption<T> {
                        private T zzValue;
                        public abstract void zzAssign(String text);
                        public void zzAssign(T value) {
                            this.zzValue = value;
                        }
                        public T zzValue() {
                            return this.zzValue;
                        }
                        public static class ZzText extends ZzOption<String> {
                        }
                    }
                    """,
            "zzdemo/zzinner/ZzHelper.java", """
                    package zzdemo.zzinner;
                    public final class ZzHelper {
                        private ZzHelper() {
                        }
                        public static double zzRound(double value) {
                            return Math.round(value * 100.0) / 100.0;
                        }
                        public static zzdemo.ZzOption<String> zzOption() {
                            return new zzdemo.ZzOption.ZzText() {
                                @Override public String zzValue() {
                                    return "made";
                                }
                            };
                        }
                    }
                    """));

    private static int failed;

    private static void check(boolean ok, String what) {
        System.out.println((ok ? "  ok    " : "  FAIL  ") + what);
        if (!ok) {
            failed++;
        }
    }

    static boolean run(Config base) throws IOException {
        failed = 0;
        Path temp = Files.createTempDirectory("deobf-selftest");
        try {
            Map<String, byte[]> clean = compileSamples(temp);
            Map<String, byte[]> obfuscated = obfuscate(clean);
            Path jar = temp.resolve("obfuscated.jar");
            JarRemapper.writeJar(obfuscated, jar);

            Set<String> packages = new HashSet<>();
            for (String name : obfuscated.keySet()) {
                packages.add(Names.packageOf(name));
            }
            boolean collision = obfuscated.keySet().stream().anyMatch(packages::contains);
            check(collision, "test input has a class named like a package, as the real JAR does");

            Map<String, String> options = new HashMap<>();
            options.put("jar", jar.toString());
            options.put("work", temp.resolve("work").toString());
            options.put("jdkDownload", "off");
            Config config = Config.load(base.toolDir, options);
            try (Pipeline pipeline = new Pipeline(config, line -> { })) {
                pipeline.prepare(false);
                check(pipeline.lax, "missing throws clauses are detected");
                check(pipeline.mapping.records.size() == 1, "the record without a Record attribute is recognised");
                Set<String> renamedPackages = new HashSet<>();
                Set<String> renamed = new HashSet<>();
                for (String name : pipeline.index.classes.keySet()) {
                    String mapped = pipeline.mapping.mapClass(name);
                    renamed.add(mapped);
                    renamedPackages.add(Names.packageOf(mapped));
                }
                check(renamed.size() == pipeline.index.classes.size() && renamed.stream().noneMatch(renamedPackages::contains),
                        "renamed classes are unique and none is named like a package");
                check(pipeline.selfCheck() == 0, "renaming and renaming back reproduces every class exactly");
                String settingName = null;
                for (String name : renamed) {
                    if (name.endsWith("/WeatherChanger")) {
                        settingName = name;
                    }
                }
                check(settingName != null, "a class is named after its getId() string");
                check(pipeline.mapping.fields.containsValue("enabled"), "a field is named after its kept getter");
                check(pipeline.mapping.fields.containsValue("weatherMode"), "a field is named after the string it is created with");
                check(pipeline.mapping.methods.entrySet().stream().filter(e -> e.getValue().equals("clone")).count() >= 2,
                        "a renamed method takes back the name its bridge kept");

                pipeline.run(null, false);
                int verified = 0;
                for (Ledger.Entry entry : pipeline.ledger.entries.values()) {
                    if (entry.status == Ledger.Status.VERIFIED) {
                        verified++;
                    } else {
                        System.out.println("          " + entry.unit + ": " + entry.status + " " + entry.reason + "\n            "
                                + entry.detail.replace("\n", "\n            "));
                    }
                }
                check(verified == pipeline.ledger.entries.size(), verified + " of " + pipeline.ledger.entries.size()
                        + " units decompile, recompile and compare identical to the obfuscated original");
                Path exported = temp.resolve("export");
                check(pipeline.export(exported, false) == verified && Files.isRegularFile(exported.resolve("mapping.tiny")),
                        "export writes the confirmed sources and the mapping");
            }
            comparisonCatchesChanges(clean);
            flowComparison(temp);
            anonymousNumbering(temp);
            numberedSynthetics(temp);
            borrowedBodies(temp);
            seenFlags(temp);
            lambdaCasts(temp);
            localTypes();
            sourceForms();
            orderForms();
            rejectedCasts();
            mendedTypes();
            recastCalls();
            staticInit();
            fieldInit(temp);
            returnedLocals();
            rawDiamonds();
            mendedCalls();
            mendedNames();
            argumentCasts();
            caseBlocks();
            memberOrder(temp);
            laterForms();
            tryReturns();
            splitAndGrouped();
            unboxedAndCreated();
            storesAndDeclarations();
            truthAndSteps();
            branchForms();
            drawnInForms();
            inferredCalls();
            rawResults();
            compilerMarks();
            concatConversion(temp);
            declaredTypes(temp);
            standIns(temp);
            renumberedAnonymous(temp);
            lostAnnotations(temp);
            orphans(temp);
        } finally {
            Pipeline.deleteTree(temp);
        }
        System.out.println(failed == 0 ? "All self-tests passed." : failed + " self-test(s) FAILED.");
        return failed == 0;
    }

    private static Map<String, byte[]> compileSamples(Path temp) throws IOException {
        Map<String, byte[]> out = compile(temp.resolve("sample-src"), temp.resolve("sample-classes"), SOURCES);
        out.putAll(headerBuilt(temp));
        return out;
    }

    /**
     * A class compiled the way a build with header JARs compiles it: its superclass is on the
     * classpath without bridge methods, so javac writes the bridge of the inherited method again.
     */
    private static Map<String, byte[]> headerBuilt(Path temp) throws IOException {
        Map<String, byte[]> out = compile(temp.resolve("header-src"), temp.resolve("header-full"), Map.of(
                "zzdemo/ZzSource.java", """
                        package zzdemo;
                        public interface ZzSource<T> {
                            T zzTake(int index);
                        }
                        """,
                "zzdemo/ZzBox.java", """
                        package zzdemo;
                        public abstract class ZzBox<T extends Number> implements ZzSource<T> {
                            public T zzTake(int index) {
                                return null;
                            }
                        }
                        """));
        ClassWriter header = new ClassWriter(0);
        new ClassReader(out.get("zzdemo/ZzBox")).accept(new ClassVisitor(Opcodes.ASM9, header) {
            @Override public MethodVisitor visitMethod(int access, String n, String descriptor, String signature, String[] exceptions) {
                return (access & Opcodes.ACC_BRIDGE) != 0 ? null : super.visitMethod(access, n, descriptor, signature, exceptions);
            }
        }, 0);
        Path headers = temp.resolve("header-only");
        Files.createDirectories(headers.resolve("zzdemo"));
        Files.write(headers.resolve("zzdemo/ZzBox.class"), header.toByteArray());
        Map<String, byte[]> child = compile(temp.resolve("header-child-src"), temp.resolve("header-child"), Map.of(
                "zzdemo/ZzIntBox.java", """
                        package zzdemo;
                        public class ZzIntBox extends ZzBox<Integer> {
                        }
                        """), "-cp", headers + java.io.File.pathSeparator + temp.resolve("header-full"));
        boolean repeated = false;
        for (MethodNode method : ClassDiff.read(child.get("zzdemo/ZzIntBox")).methods) {
            repeated |= method.name.equals("zzTake") && (method.access & Opcodes.ACC_BRIDGE) != 0;
        }
        check(repeated, "test input has a class that repeats a bridge of its superclass, as a build with header JARs gives");
        out.putAll(child);
        return out;
    }

    private static Map<String, byte[]> compile(Path sources, Path classes, Map<String, String> files, String... options) throws IOException {
        Files.createDirectories(classes);
        List<String> arguments = new ArrayList<>(List.of("-nowarn", "-XDsuppressNotes", "--release", "17", "-d", classes.toString()));
        arguments.addAll(List.of(options));
        for (Map.Entry<String, String> source : files.entrySet()) {
            Path file = sources.resolve(source.getKey());
            Files.createDirectories(file.getParent());
            Files.writeString(file, source.getValue(), StandardCharsets.UTF_8);
            arguments.add(file.toString());
        }
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        if (compiler == null || compiler.run(null, null, null, arguments.toArray(new String[0])) != 0) {
            throw new IOException("Could not compile the self-test samples.");
        }
        Map<String, byte[]> out = new TreeMap<>();
        try (Stream<Path> walk = Files.walk(classes)) {
            for (Path file : (Iterable<Path>) walk.filter(p -> p.toString().endsWith(".class"))::iterator) {
                String name = classes.relativize(file).toString().replace('\\', '/');
                out.put(name.substring(0, name.length() - 6), Files.readAllBytes(file));
            }
        }
        return out;
    }

    /** Number to a twelve-letter name over C, I, O, H, R; the same number gives the same name for every kind. */
    private static String letters(int number) {
        char[] alphabet = {'C', 'I', 'O', 'H', 'R'};
        char[] out = new char[12];
        for (int i = out.length - 1; i >= 0; i--) {
            out[i] = alphabet[number % 5];
            number /= 5;
        }
        return new String(out);
    }

    private static String relabel(String generated) {
        Matcher m = Pattern.compile("[Cpfm]_(\\d+)").matcher(generated);
        StringBuilder out = new StringBuilder();
        while (m.find()) {
            m.appendReplacement(out, letters(Integer.parseInt(m.group(1))));
        }
        m.appendTail(out);
        return out.toString();
    }

    private static Map<String, byte[]> obfuscate(Map<String, byte[]> clean) {
        JarIndex index = JarIndex.of(clean);
        Mapping mapping = Mapping.build(index, new Names("(?i)zz\\w*"), Mapping.Hints.NONE);
        mapping.classes.replaceAll((k, v) -> relabel(v));
        mapping.fields.replaceAll((k, v) -> relabel(v));
        mapping.methods.replaceAll((k, v) -> relabel(v));
        Map<String, byte[]> out = new TreeMap<>();
        for (String name : index.classes.keySet()) {
            byte[] renamed = JarRemapper.remapClass(clean.get(name), mapping, false);
            ClassWriter writer = new ClassWriter(0);
            new ClassReader(renamed).accept(new ClassVisitor(Opcodes.ASM9, writer) {
                @Override public void visit(int version, int access, String n, String signature, String superName, String[] interfaces) {
                    super.visit(version, access & ~Opcodes.ACC_RECORD, n, signature, superName, interfaces);
                }

                @Override public void visitSource(String source, String debug) {
                }

                @Override public RecordComponentVisitor visitRecordComponent(String n, String descriptor, String signature) {
                    return null;
                }

                @Override public MethodVisitor visitMethod(int access, String n, String descriptor, String signature, String[] exceptions) {
                    return new MethodVisitor(Opcodes.ASM9, super.visitMethod(access & ~Opcodes.ACC_BRIDGE, n, descriptor, signature, null)) {
                        @Override public void visitParameter(String parameter, int parameterAccess) {
                        }
                    };
                }
            }, 0);
            out.put(mapping.mapClass(name), renameCovariantClones(writer.toByteArray()));
        }
        return out;
    }

    /**
     * The real obfuscator names a method by its descriptor too: a {@code clone()} with a narrower
     * return type gets a new name, while its bridge {@code clone()Object} keeps the old one.
     */
    private static byte[] renameCovariantClones(byte[] classBytes) {
        ClassWriter writer = new ClassWriter(0);
        new ClassReader(classBytes).accept(new ClassRemapper(writer, new Remapper(Opcodes.ASM9) {
            @Override public String mapMethodName(String owner, String name, String descriptor) {
                return name.equals("clone") && !descriptor.equals("()Ljava/lang/Object;")
                        ? letters(900_000 + Math.floorMod(descriptor.hashCode(), 1000)) : name;
            }
        }), 0);
        return writer.toByteArray();
    }

    /** Each method twice: as written, and as a decompiler might give it back. "Same" ones must match, "Other" ones must not. */
    private static final String FLOW_ORIGINAL = """
            package zzdemo;
            import java.util.ArrayList;
            import java.util.List;
            public class ZzFlow {
                int n;
                static void a() { }
                static void b() { }
                int sameGuard(int x) {
                    if (x < 0) {
                        return -1;
                    }
                    int y = x * 2;
                    return y + 1;
                }
                boolean sameBoolean(String p, String q) {
                    if (!p.equals(q)) {
                        return false;
                    }
                    return true;
                }
                String sameTemporary(String p) {
                    String trimmed = p.trim();
                    return trimmed;
                }
                void sameRepeatedLoad() {
                    this.n = this.n | 1;
                }
                int sameSlots(int x) {
                    int size = this.n;
                    if (size != -1) {
                        return size;
                    }
                    size = x;
                    this.n = size;
                    return size * 2;
                }
                List<String> sameReceiver(String p) {
                    List<String> list = new ArrayList<>();
                    list.add(p);
                    return list;
                }
                int sameLoop(int[] values) {
                    int total = 0;
                    for (int value : values) {
                        if (value < 0) {
                            continue;
                        }
                        total += value;
                    }
                    return total;
                }
                boolean samePattern(Object o) {
                    if (!(o instanceof String s)) {
                        return false;
                    }
                    return s.isEmpty();
                }
                int otherCondition(int x) {
                    if (x < 0) {
                        return -1;
                    }
                    return x;
                }
                void otherObject(ZzFlow that) {
                    this.n = this.n | 1;
                }
                void otherOrder() {
                    a();
                    b();
                }
                int otherVariables(int x, int y) {
                    int p = x;
                    int q = y;
                    return p - q;
                }
                int otherTryRange() {
                    try {
                        a();
                    } catch (RuntimeException e) {
                        return 1;
                    }
                    b();
                    return 0;
                }
                boolean otherBoolean(String p, String q) {
                    if (!p.equals(q)) {
                        return false;
                    }
                    return true;
                }
            }
            """;

    private static final String FLOW_REBUILT = """
            package zzdemo;
            import java.util.ArrayList;
            import java.util.List;
            public class ZzFlow {
                int n;
                static void a() { }
                static void b() { }
                int sameGuard(int x) {
                    if (x >= 0) {
                        int y = x * 2;
                        return y + 1;
                    } else {
                        return -1;
                    }
                }
                boolean sameBoolean(String p, String q) {
                    return p.equals(q);
                }
                String sameTemporary(String p) {
                    return p.trim();
                }
                void sameRepeatedLoad() {
                    this.n |= 1;
                }
                int sameSlots(int x) {
                    int first = this.n;
                    if (first != -1) {
                        return first;
                    }
                    int second = x;
                    this.n = second;
                    return second * 2;
                }
                List<String> sameReceiver(String p) {
                    ArrayList<String> list = new ArrayList<>();
                    list.add(p);
                    return list;
                }
                int sameLoop(int[] values) {
                    int total = 0;
                    for (int value : values) {
                        if (value >= 0) {
                            total += value;
                        }
                    }
                    return total;
                }
                boolean samePattern(Object o) {
                    return o instanceof String s ? s.isEmpty() : false;
                }
                int otherCondition(int x) {
                    if (x <= 0) {
                        return -1;
                    }
                    return x;
                }
                void otherObject(ZzFlow that) {
                    this.n = that.n | 1;
                }
                void otherOrder() {
                    b();
                    a();
                }
                int otherVariables(int x, int y) {
                    int p = x;
                    int q = y;
                    return q - p;
                }
                int otherTryRange() {
                    try {
                        a();
                        b();
                    } catch (RuntimeException e) {
                        return 1;
                    }
                    return 0;
                }
                boolean otherBoolean(String p, String q) {
                    return !p.equals(q);
                }
            }
            """;

    /** The control-flow comparison accepts a different layout of the same program and nothing else. */
    private static void flowComparison(Path temp) throws IOException {
        ClassNode original = ClassDiff.read(compile(temp.resolve("flow-a-src"), temp.resolve("flow-a"),
                Map.of("zzdemo/ZzFlow.java", FLOW_ORIGINAL)).get("zzdemo/ZzFlow"));
        ClassNode rebuilt = ClassDiff.read(compile(temp.resolve("flow-b-src"), temp.resolve("flow-b"),
                Map.of("zzdemo/ZzFlow.java", FLOW_REBUILT)).get("zzdemo/ZzFlow"));
        try (Hierarchy hierarchy = new Hierarchy(name -> null, List.of())) {
            check(hierarchy.isSubtype("java/util/ArrayList", "java/util/List")
                    && !hierarchy.isSubtype("java/util/List", "java/util/ArrayList"), "the class hierarchy of the JDK is known");
            ClassDiff.Rules rules = new ClassDiff.Rules();
            rules.subtype = hierarchy::isSubtype;
            Map<String, String> expected = new TreeMap<>(Map.of(
                    "sameGuard", ClassDiff.BLOCK_LAYOUT, "sameBoolean", ClassDiff.BOOLEAN_RETURN,
                    "sameTemporary", ClassDiff.TEMPORARY_LOCALS, "sameRepeatedLoad", ClassDiff.REPEATED_LOAD,
                    "sameSlots", ClassDiff.LOCAL_SLOTS, "sameReceiver", ClassDiff.RECEIVER_TYPE,
                    "sameLoop", ClassDiff.BLOCK_LAYOUT, "samePattern", ClassDiff.BLOCK_LAYOUT));
            for (MethodNode method : original.methods) {
                if (!method.name.startsWith("same") && !method.name.startsWith("other")) {
                    continue;
                }
                ClassNode a = ClassDiff.read(writeOnly(original, method.name));
                ClassNode b = ClassDiff.read(writeOnly(rebuilt, method.name));
                ClassDiff.Result result = ClassDiff.compare(Map.of(a.name, a), Map.of(b.name, b), rules);
                if (method.name.startsWith("same")) {
                    check(result.matches() && result.tolerated.equals(Set.of(expected.get(method.name))),
                            method.name + ": the same program in another shape matches, allowance " + expected.get(method.name)
                                    + (result.matches() ? result.tolerated.equals(Set.of(expected.get(method.name))) ? "" : ", got " + result.tolerated
                                            : ", got " + result.diffs));
                } else {
                    check(!result.matches(), method.name + ": a different program is reported");
                }
            }
        }
    }

    private static final String LAMBDA_ORIGINAL = """
            package zzdemo;

            import java.util.Map;
            import java.util.function.Function;
            import java.util.function.Supplier;
            import java.util.function.UnaryOperator;

            public class ZzLambda {
                private final Supplier<StringBuilder> made = () -> new StringBuilder("x");

                String run(Map<String, Integer> map) {
                    Function<Map.Entry<String, Integer>, String> key = e -> e.getKey().trim();
                    UnaryOperator<String> twice = s -> s.concat(s);
                    Function<String, Supplier<String>> later = s -> () -> s.trim();
                    Function<String, Integer> length = String::length;
                    String out = made.get().toString();
                    for (Map.Entry<String, Integer> e : map.entrySet()) {
                        out = twice.apply(key.apply(e));
                        out = later.apply(out).get();
                        out = out.substring(length.apply(out) - 1);
                    }
                    return out;
                }
            }
            """;

    /** The same class as a decompiler shows it once the generic types of its variables are gone. */
    private static final String LAMBDA_DECOMPILED = """
            package zzdemo;

            import java.util.Map;
            import java.util.function.Function;
            import java.util.function.Supplier;
            import java.util.function.UnaryOperator;

            public class ZzLambda {
                private final Supplier<StringBuilder> made = () -> new StringBuilder("x");

                String run(Map<String, Integer> map) {
                    Function key = e -> ((String)e.getKey()).trim();
                    UnaryOperator twice = s -> s.concat(s);
                    Function later = s -> () -> s.trim();
                    Function length = String::length;
                    String out = made.get().toString();
                    for (Map.Entry<String, Integer> e : map.entrySet()) {
                        out = (String)twice.apply((String)key.apply(e));
                        out = (String)((Supplier)later.apply(out)).get();
                        out = out.substring((Integer)length.apply(out) - 1);
                    }
                    return out;
                }
            }
            """;

    /** Members in another order number the anonymous classes differently; they are still the same classes. */
    private static void anonymousNumbering(Path temp) throws IOException {
        String methodFirst = """
                package zzdemo;

                public class ZzAnonymous {
                    Runnable later() {
                        return new Runnable() {
                            public void run() {
                                System.out.println("later");
                            }
                        };
                    }

                    static final Runnable NOW = new Runnable() {
                        public void run() {
                            System.out.println("now");
                        }
                    };
                }
                """;
        int field = methodFirst.indexOf("    static final Runnable NOW");
        int method = methodFirst.indexOf("    Runnable later()");
        String fieldFirst = methodFirst.substring(0, method) + methodFirst.substring(field, methodFirst.lastIndexOf('}'))
                + "\n" + methodFirst.substring(method, field) + "}\n";
        Map<String, ClassNode> original = new HashMap<>();
        compile(temp.resolve("anonymous-a-src"), temp.resolve("anonymous-a"), Map.of("zzdemo/ZzAnonymous.java", methodFirst))
                .forEach((name, bytes) -> original.put(name, ClassDiff.read(bytes)));
        Map<String, ClassNode> rebuilt = new HashMap<>();
        compile(temp.resolve("anonymous-b-src"), temp.resolve("anonymous-b"), Map.of("zzdemo/ZzAnonymous.java", fieldFirst))
                .forEach((name, bytes) -> rebuilt.put(name, ClassDiff.read(bytes)));
        ClassDiff.Result result = ClassDiff.compare(original, rebuilt);
        check(result.matches() && result.tolerated.contains(ClassDiff.ANONYMOUS_NAMES),
                "anonymous classes numbered in another order are paired by where they are used"
                        + (result.matches() ? "" : ", got " + result.diffs));
        ClassNode changed = ClassDiff.read(compile(temp.resolve("anonymous-c-src"), temp.resolve("anonymous-c"),
                Map.of("zzdemo/ZzAnonymous.java", fieldFirst.replace("\"later\"", "\"never\""))).get("zzdemo/ZzAnonymous$2"));
        rebuilt.put(changed.name, changed);
        check(!ClassDiff.compare(original, rebuilt).matches(), "and a changed one among them is still reported");
    }

    /** A class compiled against an outer class that calls its nested enum final records it as final. */
    private static void seenFlags(Path temp) throws IOException {
        Map<String, byte[]> library = compile(temp.resolve("seen-lib-src"), temp.resolve("seen-lib"), Map.of("zzdemo/ZzWire.java", """
                package zzdemo;

                public class ZzWire {
                    public enum Kind {
                        PLAIN,
                        PACKED {
                            @Override public boolean packed() {
                                return true;
                            }
                        };

                        public boolean packed() {
                            return false;
                        }
                    }
                }
                """));
        int stated = 0;
        for (org.objectweb.asm.tree.InnerClassNode inner : ClassDiff.read(library.get("zzdemo/ZzWire")).innerClasses) {
            stated = inner.name.equals("zzdemo/ZzWire$Kind") ? inner.access : stated;
        }
        Path shown = temp.resolve("seen-shown");
        Files.createDirectories(shown.resolve("zzdemo"));
        Files.write(shown.resolve("zzdemo/ZzWire.class"),
                JarRemapper.withInnerFlags(library.get("zzdemo/ZzWire"), Map.of("zzdemo/ZzWire$Kind", stated | Opcodes.ACC_FINAL)));
        Files.write(shown.resolve("zzdemo/ZzWire$Kind.class"), library.get("zzdemo/ZzWire$Kind"));
        byte[] user = compile(temp.resolve("seen-user-src"), temp.resolve("seen-user"), Map.of("zzdemo/ZzUser.java", """
                package zzdemo;

                public class ZzUser {
                    boolean packed(ZzWire.Kind kind) {
                        return kind.packed();
                    }
                }
                """), "-cp", shown.toString()).get("zzdemo/ZzUser");
        int recorded = 0;
        for (org.objectweb.asm.tree.InnerClassNode inner : ClassDiff.read(user).innerClasses) {
            recorded = inner.name.equals("zzdemo/ZzWire$Kind") ? inner.access : recorded;
        }
        check((stated & Opcodes.ACC_FINAL) == 0 && recorded == (stated | Opcodes.ACC_FINAL),
                "a nested class is recorded with the flags the outer class on the classpath gives it");
    }

    /** A body without generics under the declaration that has them, and the cast javac then asks for. */
    private static void borrowedBodies(Path temp) throws IOException {
        SourceSplicer generic = SourceSplicer.parse("""
                package zzdemo;

                import java.util.List;

                class ZzBody {
                    <T> T pick(List<T> items) {
                        return items.get(1);
                    }
                }
                """);
        SourceSplicer raw = SourceSplicer.parse("""
                package zzdemo;

                import java.util.List;

                class ZzBody {
                    Object pick(List items) {
                        return items.get(0);
                    }
                }
                """);
        SourceSplicer.Method target = generic.find("ZzBody", "pick", null).get(0);
        SourceSplicer.Method donor = raw.find("ZzBody", "pick", null).get(0);
        String mixed = generic.apply(List.of(new SourceSplicer.Swap(target, raw, donor, true)));
        check(target.paramNames.equals(donor.paramNames) && mixed.contains("<T> T pick(List<T> items) {")
                && mixed.contains("items.get(0)") && !mixed.contains("items.get(1)"),
                "a method body alone is taken from another decompiler's file");
        String text = "class ZzCast { java.util.Map<String, Integer> made() { return fresh(); } }";
        String message = "incompatible types: java.util.HashMap<java.lang.Object,java.lang.Object> cannot be converted to "
                + "java.util.Map<java.lang.String,java.lang.Integer>";
        Path file = temp.resolve("ZzCast.java");
        Files.writeString(file, text, StandardCharsets.UTF_8);
        CompilePool.Outcome first = new CompilePool.Outcome(false, 1, "compiler.err.prob.found.req", message);
        int start = text.indexOf("fresh()");
        first.diagnostics.add(new String[] {"compiler.err.prob.found.req", Integer.toString(start), Integer.toString(start + 7), message});
        String cast = "((java.util.Map<java.lang.String,java.lang.Integer>)(java.util.Map)(fresh()))";
        check(SourceRepair.apply(file, first) && Files.readString(file, StandardCharsets.UTF_8).contains("return " + cast + ";"),
                "a cast between two parameterizations goes through the raw type");
        CompilePool.Outcome second = new CompilePool.Outcome(false, 1, "compiler.err.prob.found.req", message);
        second.diagnostics.add(new String[] {"compiler.err.prob.found.req", Integer.toString(start), Integer.toString(start + cast.length()), message});
        check(!SourceRepair.apply(file, second), "and is not put around itself when it did not help");
    }

    /** Two lambda bodies of one shape whose numbers are the other way round on the compiled side. */
    private static void numberedSynthetics(Path temp) throws IOException {
        byte[] bytes = compile(temp.resolve("numbered-src"), temp.resolve("numbered"), Map.of("zzdemo/ZzNumbered.java", """
                package zzdemo;

                import java.util.List;
                import java.util.function.Supplier;

                public class ZzNumbered {
                    static List<Supplier<String>> pair() {
                        return List.of(() -> "first", () -> "second");
                    }
                }
                """)).get("zzdemo/ZzNumbered");
        Remapper swap = new Remapper() {
            @Override
            public String mapMethodName(String owner, String name, String descriptor) {
                return name.equals("lambda$pair$0") ? "lambda$pair$1" : name.equals("lambda$pair$1") ? "lambda$pair$0" : name;
            }
        };
        ClassNode original = ClassDiff.read(bytes);
        ClassNode swapped = new ClassNode();
        new ClassReader(bytes).accept(new ClassRemapper(swapped, swap), ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
        ClassDiff.Result result = ClassDiff.compare(Map.of(original.name, original), Map.of(swapped.name, swapped));
        check(result.matches() && result.tolerated.contains(ClassDiff.SYNTHETIC_NAMES),
                "lambda bodies numbered in another order are paired by where they are used"
                        + (result.matches() ? "" : ", got " + result.diffs));
        for (MethodNode method : swapped.methods) {
            for (AbstractInsnNode insn : method.instructions) {
                if (insn instanceof LdcInsnNode ldc && ldc.cst.equals("second")) {
                    ldc.cst = "other";
                }
            }
        }
        check(!ClassDiff.compare(Map.of(original.name, original), Map.of(swapped.name, swapped)).matches(),
                "and a changed one among them is still reported");
    }

    /** A counter a decompiler typed as a byte is an int; a byte that is only assigned stays one. */
    private static void localTypes() {
        String decompiled = """
                class ZzCount {
                    int run(byte[] data) {
                        byte step = 7;
                        byte last = 0;
                        for (short at = 0; at < data.length; at++) {
                            last = data[at];
                            step += 7;
                        }
                        return step + last;
                    }
                }
                """;
        String widened = LocalTypes.widen(decompiled);
        check(widened != null && widened.contains("int step = 7;") && widened.contains("byte last = 0;")
                && widened.contains("for (int at = 0;"), "locals counted with ++ or += are declared int");
        String narrow = "class ZzSign {\n  int sign(int a, int b) {\n    byte order = 0;\n    byte kept = 1;\n"
                + "    if (a != b) {\n      order = (byte)(a - b);\n    }\n    return order + kept;\n  }\n}\n";
        String unnarrowed = LocalTypes.unnarrow(narrow, List.of(new int[] {0, narrow.length()}));
        check(unnarrowed != null && unnarrowed.contains("int order = 0;") && unnarrowed.contains("order = (a - b);")
                && unnarrowed.contains("byte kept = 1;"), "a local that is narrowed on every later assignment is declared int");
    }

    /** Locals of a wrong class, values without type arguments, and names used twice. */
    private static void recastCalls() {
        String compared = "class ZzCompare {\n  Class<Number> kind() { return null; }\n  boolean big() {\n"
                + "    return this.kind() == java.math.BigDecimal.class;\n  }\n}\n";
        CompilePool.Outcome unrelated = new CompilePool.Outcome(false, 1, "compiler.err.incomparable.types", "");
        unrelated.diagnostics.add(new String[] {"compiler.err.incomparable.types", Integer.toString(compared.indexOf("this.kind()")), "-1",
                "java.lang.Class<java.lang.Number> and java.lang.Class<java.math.BigDecimal>"});
        String widened = Incomparable.widened(compared, unrelated);
        check(widened != null && widened.contains("return (Object)this.kind() == java.math.BigDecimal.class;"),
                "two unrelated types are compared as objects");
        String boxed = "class ZzPut {\n  void put(int a, int b) { }\n  void put(Integer a, Integer b) { }\n"
                + "  void run(int index, Integer value) {\n    this.put(index, value);\n  }\n}\n";
        CompilePool.Outcome twofold = new CompilePool.Outcome(false, 1, "compiler.err.ref.ambiguous", "");
        twofold.diagnostics.add(new String[] {"compiler.err.ref.ambiguous", Integer.toString(boxed.indexOf("this.put(index")), "-1",
                "reference to put is ambiguous   both method put(int,int) in ZzPut and method put(java.lang.Integer,java.lang.Integer) in ZzPut match"});
        InferredTypes javac = new InferredTypes(List.of());
        String unboxed = CallMends.mended(boxed, twofold, javac::errorCount);
        check(unboxed != null && unboxed.contains("this.put((int)index, (int)value);"),
                "a call that fits a method over primitives and one over boxes is made with primitives");
        String raw = "import java.util.function.Function;\nimport java.util.List;\nclass ZzRaw {\n"
                + "  static <S> S map(Function<? super String, ? extends List<? extends S>> f) { return null; }\n"
                + "  Object run() {\n    Function<String, List> made = s -> null;\n    return map(made);\n  }\n}\n";
        CompilePool.Outcome rejected = new CompilePool.Outcome(false, 1, "compiler.err.cant.apply.symbol", "");
        rejected.diagnostics.add(new String[] {"compiler.err.cant.apply.symbol", Integer.toString(raw.indexOf("map(made)")), "-1",
                "method map in class ZzRaw cannot be applied to given types"});
        String passed = CallMends.mended(raw, rejected, javac::errorCount);
        check(passed != null && passed.contains("return map((Function)made);"),
                "a local whose type arguments are raw is passed as its raw type where the call rejects it");
        String fields = "class ZzOrder {\n  static final Object A = new Object();\n  static final int N = 3;\n"
                + "  static final Object B = new Object();\n  static final Object C = new Object();\n}\n";
        ClassNode original = new ClassNode();
        original.name = "ZzOrder";
        MethodNode init = new MethodNode(Opcodes.ACC_STATIC, "<clinit>", "()V", null, null);
        for (String name : List.of("C", "A", "B")) {
            init.visitFieldInsn(Opcodes.PUTSTATIC, "ZzOrder", name, "Ljava/lang/Object;");
        }
        original.methods.add(init);
        ClassDiff.Result differs = new ClassDiff.Result();
        differs.differingMethods.add(List.of("ZzOrder", "<clinit>", "()V"));
        String ordered = FieldOrder.refine(fields, differs, Map.of("ZzOrder", original));
        check(ordered != null && ordered.indexOf(" C = ") < ordered.indexOf(" N = ") && ordered.indexOf(" N = ") < ordered.indexOf(" A = ")
                && ordered.indexOf(" A = ") < ordered.indexOf(" B = "),
                "static fields change places into the order the original sets them, a constant stays");
        String lambda = "class ZzRef<E extends Enum<E> & Runnable> {\n  java.util.function.ToIntFunction<E> f = e -> e.ordinal();\n}\n";
        ClassNode hidden = new ClassNode();
        hidden.name = "ZzRef";
        MethodNode cast = new MethodNode(Opcodes.ACC_PRIVATE | Opcodes.ACC_STATIC | Opcodes.ACC_SYNTHETIC, "lambda$new$0", "(Ljava/lang/Object;)I", null, null);
        cast.visitVarInsn(Opcodes.ALOAD, 0);
        cast.visitTypeInsn(Opcodes.CHECKCAST, "java/lang/Enum");
        cast.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "java/lang/Enum", "ordinal", "()I", false);
        cast.visitInsn(Opcodes.IRETURN);
        hidden.methods.add(cast);
        String referenced = ReceiverReferences.refine(lambda, List.of(new int[] {0, lambda.length()}), Map.of("ZzRef", hidden));
        check(referenced != null && referenced.contains("f = java.lang.Enum::ordinal;"),
                "a lambda the original compiled as a reference with a cast receiver becomes the reference");
    }

    private static void mendedTypes() {
        String siblings = "class ZzNode {\n  int size() { return 0; }\n  static class Leaf extends ZzNode { int leaf() { return 1; } }\n"
                + "  static class Twig extends ZzNode { }\n  Leaf leaf() { return null; }\n  Twig twig() { return null; }\n"
                + "  int pick() {\n    Leaf found = this.twig();\n    if (found == null) {\n      found = this.leaf();\n"
                + "      if (found != null) {\n        return found.leaf();\n      }\n    }\n    return found.size();\n  }\n}\n";
        String widened = new WidenedLocals(List.of()).widen(siblings);
        check(widened != null && widened.contains("ZzNode found = this.twig();") && widened.contains("return ((Leaf)found).leaf();")
                && widened.contains("return found.size();"),
                "a local set to two classes is declared as their superclass and cast where one of them is needed");
        check(new WidenedLocals(List.of()).widen(siblings.replace("Leaf found = this.twig()", "ZzNode found = this.twig()")) == null,
                "a local of a class all its values have stays");
        String target = "import java.lang.reflect.Constructor;\nimport java.util.Calendar;\nclass ZzFind {\n  Constructor<Calendar> made;\n"
                + "  static <T> Constructor<T> find(Class<T> type) { return null; }\n"
                + "  ZzFind(Class<? extends Calendar> type) {\n    this.made = find(type);\n  }\n}\n";
        String cast = new TargetCasts(List.of()).cast(target);
        check(cast != null && cast.contains("this.made = (java.lang.reflect.Constructor<java.util.Calendar>)find(type);"),
                "a value whose type arguments javac cannot infer is cast to what it is assigned to");
        String twice = "import java.util.function.*;\nclass ZzTwice {\n  void each(Consumer<ZzTwice> c) { }\n  void run() {\n"
                + "    this.each(a -> a.each(b -> b.each(a -> a.run())));\n  }\n}\n";
        CompilePool.Outcome defined = new CompilePool.Outcome(false, 1, "compiler.err.already.defined", "");
        int inner = twice.indexOf("a -> a.run()");
        defined.diagnostics.add(new String[] {"compiler.err.already.defined", Integer.toString(inner), Integer.toString(inner + 1),
                "variable a is already defined in method run()"});
        String renamed = Redefined.renamed(twice, defined);
        check(renamed != null && renamed.contains("this.each(a -> a.each(b -> b.each(a_1 -> a_1.run())));"),
                "a lambda parameter named like a variable in scope gets a name of its own");
        String stored = "class ZzStore<O> {\n  java.util.function.Supplier<O> made;\n  Object take() {\n"
                + "    Number value = ((Number)(this.made.get()));\n    return value;\n  }\n}\n";
        SourceForms.Touching at = new SourceForms.Touching();
        at.add(new int[] {stored.indexOf("    Number"), stored.indexOf("\n    return")});
        int[] line = new int[2];
        String bare = DeclaredCasts.without(stored, at, line);
        check(bare != null && bare.contains("    Object value = this.made.get();\n") && bare.substring(line[0], line[1]).equals("    Object value = this.made.get();"),
                "a local declared and cast as one class is set to the value as it comes");
        String anonymous = "class ZzAnon<O> {\n  ZzAnon(String name) { }\n  java.util.function.Supplier<O> made;\n  Object take() {\n"
                + "    return new ZzAnon<O>(\"x\") {\n      Object take() {\n        Object value = this.made.get();\n        return value;\n      }\n    };\n  }\n}\n";
        String typed = new InferredTypes(List.of()).refine(anonymous, List.of(new int[] {0, anonymous.length()}), true);
        check(typed != null && typed.contains("        O value = this.made.get();"),
                "a local inside an anonymous class made with arguments gets its own inferred type");
        String looped = "class ZzLoop {\n  void all(java.util.Set items) {\n    for (String one : ((Iterable<String>)(Iterable)(items))) {\n    }\n  }\n}\n";
        String plain = DeclaredCasts.withoutIterableCasts(looped, List.of(new int[] {0, looped.length()}));
        check(plain != null && plain.contains("for (String one : items) {") && DeclaredCasts.withoutIterableCasts(looped, List.of()) == null,
                "the cast a loop's items were mended with goes inside the given ranges only");
    }

    /** The other spellings of a compound assignment and of a filled array. */
    private static void rejectedCasts() {
        String half = SourceRepair.withoutHalfCasts("class ZzHalf {\n  Object f = (java.util.function.Function<Object, >)x -> x;\n}\n");
        check(half != null && half.contains("Object f = x -> x;"), "a cast with a type argument left out goes");
        check(SourceRepair.withoutHalfCasts("class ZzWhole {\n  Object f = (java.util.Map<Object, String>)null;\n}\n") == null,
                "a cast with all its type arguments stays");
        String call = "f(a, g(b, \"),\") + h[1], c);";
        check(SourceRepair.expressionEnd(call, 5) == call.indexOf(", c") && SourceRepair.expressionEnd("x::y)", 0) == 4,
                "an argument without an end position reaches up to what separates it from the next");
        InferredTypes types = new InferredTypes(List.of());
        String wrong = "import java.util.*;\nimport java.util.function.*;\nclass ZzWrong<O, E> {\n  BiFunction<O, E, O> combiner;\n"
                + "  <T> Optional<O> both(Optional<O> first, Optional<E> second) {\n"
                + "    return first.flatMap(a -> second.map(b -> (T)this.combiner.apply((O)a, (E)b)));\n  }\n}\n";
        String uncast = types.withoutRejectedCasts(wrong, List.of(new int[] {wrong.indexOf("return"), wrong.indexOf("  }\n}")}));
        check(uncast != null && uncast.contains("second.map(b -> this.combiner.apply("),
                "a cast to a type variable that contradicts what javac infers goes");
        String raw = "import java.util.*;\nimport java.util.function.*;\nclass ZzRaw<A> {\n"
                + "  <B> Optional<List<B>> each(Optional<A> value, Function<? super A, ? extends Optional<? extends B>> f) {\n"
                + "    return value.flatMap(a -> ((Optional)f.apply(a)).map(b -> List.of((B)b)));\n  }\n}\n";
        String received = types.withoutRawReceiverCasts(raw, List.of(new int[] {0, raw.length()}));
        check(received != null && received.contains("(f.apply(a)).map(b -> List.of((B)b))"),
                "a cast to the raw type of a value a method is called on goes");
    }

    private static void sourceForms() {
        String decompiled = """
                class ZzForms {
                    int[] run(int[] a, int i) {
                        a[i + 1] = a[i + 1] + 2 * i;
                        a[i] = a[i + 1] + 2;
                        int[] made = new int[]{1, i};
                        a = new int[]{i, 3};
                        return new int[]{made[0]};
                    }
                }
                """;
        List<int[]> everywhere = List.of(new int[] {0, decompiled.length()});
        String compound = SourceForms.compound(decompiled, everywhere);
        check(compound != null && compound.contains("a[i + 1] += 2 * i;") && compound.contains("a[i] = a[i + 1] + 2;"),
                "x = x + y becomes x += y, and only where both sides name the same thing");
        String filled = SourceForms.arrayFills(decompiled, everywhere);
        check(filled != null && filled.contains("int[] made = new int[2];") && filled.contains("made[1] = i;")
                && filled.contains("a = new int[2];") && filled.contains("a[1] = 3;")
                && filled.contains("int[] filled1 = new int[1];") && filled.contains("filled1[0] = made[0];")
                && filled.contains("return filled1;"), "an array initializer becomes one assignment per element");
        check(SourceForms.compound(decompiled, List.of()) == null && SourceForms.arrayFills(decompiled, List.of()) == null,
                "nothing is rewritten outside the methods that differ");
        String counting = """
                class ZzSteps {
                    int run(int[] a, int i) {
                        int first = a[++i];
                        int low;
                        int high;
                        low = 238;
                        high = 238;
                        a[1] = low + high;
                        a[0] = a[i++];
                        i++;
                        return first + (i > 0 && a[i++] > 0 ? 1 : 0);
                    }
                    float ease(float t) {
                        return --t * t * t + 1.0F;
                    }
                    Byte pick(boolean plain, boolean other, byte small, Byte boxed) {
                        return plain ? small : (other ? boxed : null);
                    }
                    int size(java.util.List<Object> list, boolean wanted) {
                        if (wanted && list.get(0) instanceof String word) {
                            return word.length();
                        }
                        return 0;
                    }
                }
                """;
        everywhere = List.of(new int[] {0, counting.length()});
        String before = SourceForms.splitIncrements(counting, everywhere, true);
        String after = SourceForms.splitIncrements(counting, everywhere, false);
        String chained = SourceForms.chain(counting, everywhere);
        check(chained != null && chained.contains("high = low = 238;") && chained.contains("a[1] = low + high;"),
                "statements that assign the same value become one chained assignment");
        check(before != null && before.contains("i++;\n        int first = a[i];") && before.contains("a[0] = a[i++];")
                && after != null && after.contains("a[0] = a[i];\n        i++;") && after.contains("int first = a[++i];")
                && after.contains("a[i++] > 0 ? 1 : 0"), "an increment folded into a statement is moved before or behind it");
        check(before != null && before.contains("t--;\n        return t * t * t + 1.0F;") && after.contains("return --t * t * t + 1.0F;"),
                "a step folded into a returned expression is moved before the return");
        String choices = SourceForms.returnChoices(counting, everywhere);
        check(choices != null && choices.contains("if (plain) {\n           return small;\n        }")
                && choices.contains("if (other) {\n           return boxed;\n        }\n\n        return null;"),
                "a returned choice becomes one return per branch");
        String hoisted = SourceForms.hoistTested(counting, everywhere);
        check(hoisted != null && hoisted.contains("var tested1 = list.get(0);\n        if (wanted && tested1 instanceof String word) {"),
                "a value tested behind && is computed in front of the statement");
        String casts = SourceForms.castChoices("class ZzPick<T> {\n  T pick(java.util.Map<String, Object> map, String key) {\n"
                + "    return (T)(key == null ? null : map.get(key));\n  }\n}\n", List.of(new int[] {0, 200}));
        check(casts != null && casts.contains("return (key == null ? null : (T)(map.get(key)));"),
                "a cast around a choice with null moves into the other branch");
        String dropped = SourceForms.dropCasts("class ZzRead<T> {\n  T read() {\n    return null;\n  }\n"
                + "  static class ZzDoubles extends ZzRead<double[]> {\n    double[] all(Object other) {\n"
                + "      String name = (String)other;\n      return (double[])this.read();\n    }\n  }\n}\n",
                List.of(new SourceForms.Casts(0, 220, Set.of("double[]"), Set.of("double[]", "String"))));
        check(dropped != null && dropped.contains("return this.read();") && dropped.contains("(String)other"),
                "a cast the compiled code checks once too often is left out");
        String retyped = SourceForms.castLocals("class ZzGrow {\n  static <T> T[] grow(T[] old, Object fresh) {\n"
                + "    Object[] made = (Object[])fresh;\n    made[0] = old[0];\n    return (T[])made;\n  }\n}\n", List.of(new int[] {0, 150}));
        check(retyped != null && retyped.contains("T[] made = (T[])fresh;") && retyped.contains("return made;"),
                "a local used only through one cast is declared with that type");
        String loopTyped = SourceForms.castLocals("class ZzNames {\n  static int count(String[] names) {\n    int n = 0;\n"
                + "    for (Object name : names) {\n      n += ((String)name).length();\n    }\n    return n;\n  }\n}\n",
                List.of(new int[] {0, 160}));
        check(loopTyped != null && loopTyped.contains("for (String name : names)") && loopTyped.contains("n += (name).length();"),
                "a loop variable used only through one cast is declared with that type");
        String forms = "class ZzForms {\n  int next;\n  enum Kind { A, B }\n"
                + "  int take() {\n    int taken = this.next++;\n    return taken;\n  }\n"
                + "  void each(java.util.List<String> out, java.util.Optional<String> word) {\n    word.ifPresent(x -> out.add(x));\n  }\n"
                + "  Integer boxed(Object value) {\n    return (Integer)value;\n  }\n"
                + "  double share(long used) {\n    return used / 1.0737418E9F;\n  }\n"
                + "  int rank(Kind kind) {\n    return switch (kind) {\n      case A -> 1;\n      default -> kind.ordinal() - 2;\n    };\n  }\n"
                + "  int total(java.util.Map<String, String> map) {\n    int n = 0;\n    for (String key : map.keySet()) {\n"
                + "      n += key.length();\n    }\n    return n;\n  }\n}\n";
        List<int[]> allForms = List.of(new int[] {0, forms.length()});
        String taken = SourceForms.splitIncrements(forms, allForms, false);
        check(taken != null && taken.contains("int taken = this.next;\n    this.next++;"),
                "a field counted inside a declaration is counted after it");
        String referred = SourceForms.boundReferences(forms, allForms);
        check(referred != null && referred.contains("word.ifPresent(out::add);"), "a lambda that only passes its arguments on is written as a method reference");
        String unboxed = SourceForms.unboxedCasts(forms, allForms);
        check(unboxed != null && unboxed.contains("return (int)value;"), "a cast to a wrapper is written as a cast to its primitive");
        String doubled = SourceForms.doubleLiterals(forms, allForms);
        check(doubled != null && doubled.contains("return used / 1.073741824E9;"), "a float literal is written as the double of the same value");
        String switched = SourceForms.switchStatements(forms, allForms);
        check(switched != null && switched.contains("int chosen1;\n    switch (kind) {") && switched.contains("case A -> chosen1 = 1;")
                && switched.contains("default -> chosen1 = kind.ordinal() - 2;") && switched.contains("}\n    return chosen1;"),
                "a returned switch expression is written as a switch statement that sets a variable");
        String iterated = SourceForms.hoistIterated(forms, allForms, "java.util.Collection");
        check(iterated != null && iterated.contains("java.util.Collection<String> iterated1 = map.keySet();\n    for (String key : iterated1) {"),
                "a collection made in a loop header gets a variable of its own");
        String testedOnce = SourceForms.assignInTests("class ZzLink {\n  ZzLink next;\n  ZzLink last() {\n    ZzLink at = this;\n"
                + "    while (true) {\n      ZzLink after = at.next;\n      if (at.next == null) {\n        return at;\n      }\n"
                + "      at = after;\n    }\n  }\n}\n", List.of(new int[] {0, 200}));
        check(testedOnce != null && testedOnce.contains("ZzLink after;\n      if ((after = at.next) == null) {"),
                "a value stored and then read again for a test is stored inside the test");
        String countedFirst = SourceForms.countBeforeTests("class ZzEvery {\n  int third(boolean all, int n) {\n    int hits = 0;\n"
                + "    if (all || ++n % 3 == 0) {\n      hits++;\n    }\n    return hits + n;\n  }\n}\n", List.of(new int[] {0, 140}));
        check(countedFirst != null && countedFirst.contains("n++;\n    if (all || n % 3 == 0) {"),
                "a counter raised behind || in a test is raised in front of the test");
        String unset = LocalTypes.widenUnset("class ZzStep {\n  int walk(int way) {\n    byte step;\n    if (way > 0) {\n      step = 2;\n"
                + "    } else {\n      step = 4;\n    }\n    step += way;\n    return step;\n  }\n}\n");
        check(unset != null && unset.contains("int step;"), "a small local declared without a value and counted later is an int");
        SourceForms.Touching oneLine = new SourceForms.Touching();
        String runs = "class ZzFlags {\n  void set(boolean c) {\n    boolean a = true;\n    boolean b = true;\n    boolean d = true;\n"
                + "    if (c) {\n      a = false;\n      b = false;\n    }\n    b = true;\n    d = true;\n  }\n}\n";
        oneLine.add(new int[] {runs.indexOf("b = false;"), runs.indexOf("b = false;") + 10});
        String chainedOnce = SourceForms.chain(runs, oneLine);
        check(chainedOnce != null && chainedOnce.contains("b = a = false;") && chainedOnce.contains("b = true;\n    d = true;"),
                "of the runs of equal assignments only the one at the given place is chained");
        String placedForms = """
                class ZzForms {
                    void run(int[] a, byte[] b, Integer boxed, String s, int n) {
                        a[n] += 3;
                        b[n] = (byte)(b[n] | n << 2);
                        boxed = boxed - 1;
                        float x = 0.0F;
                        float y = 0.0F;
                        char c = s.charAt(0);
                        System.out.println((char)c);
                        int old = n;
                        n++;
                        int t = n++;
                        b[t] = (byte)(b[t] ^ 1);
                        n--;
                        a[0] = s.indexOf(120, n);
                        a[n++] -= 1;
                    }
                }
                """;
        everywhere = List.of(new int[] {0, placedForms.length()});
        String expanded = PlacedForms.expand(placedForms, everywhere);
        check(expanded != null && expanded.contains("a[n] = a[n] + 3;") && expanded.contains("a[n++] -= 1;"),
                "a compound assignment is written out where its target can be read twice");
        String narrowed = PlacedForms.compoundNarrow(placedForms, everywhere);
        check(narrowed != null && narrowed.contains("b[n] |= n << 2;"), "an operation narrowed back into its own target becomes a compound assignment");
        String stepped = PlacedForms.counted(placedForms, everywhere);
        check(stepped != null && stepped.contains("boxed--;"), "taking one off a variable becomes a decrement");
        String declared = PlacedForms.chainDeclared(placedForms, everywhere);
        check(declared != null && declared.contains("float y;\n        float x;\n        y = x = 0.0F;\n"),
                "locals that start with the same constant become one chained assignment");
        String widened = PlacedForms.widenCast(placedForms, everywhere);
        check(widened != null && widened.contains("int c = s.charAt(0);") && widened.contains("println((char)c);"),
                "a local cast to its own narrow type is declared int");
        String folded = PlacedForms.foldSteps(placedForms, everywhere);
        check(folded != null && folded.contains("int old = n++;\n") && folded.contains("b[n++] ^= 1;\n") && !folded.contains("int t"),
                "a counter's step and an index of its own are folded into the statement beside them");
        String prefixed = PlacedForms.foldPrefix(placedForms, everywhere);
        check(prefixed != null && prefixed.contains("a[0] = s.indexOf(120, --n);") && prefixed.contains("n++;\n        int t = n++;"),
                "a step in front of a statement moves to the one place that reads the counter");
        String added = PlacedForms.uncounted(placedForms, everywhere);
        check(added != null && added.contains("n = n + 1;\n        int t = n++;") && added.contains("n = n - 1;"),
                "a step that stands alone is written as an addition");
        String later = PlacedForms.constantLater("class ZzTable {\n  static int[][] TABLE;\n  static {\n    int[] sizes = new int[]{2, 8};\n"
                + "    TABLE = new int[17][2];\n    int more = sizes.length;\n    TABLE[0][0] = more;\n  }\n}\n", List.of(new int[] {0, 160}));
        check(later != null && later.contains("TABLE = new int[17][2];\n    int[] sizes = new int[]{2, 8};\n    int more = sizes.length;\n    TABLE[0][0] = more;"),
                "a local made of constants moves behind a statement that does not name it");
        String choices2 = "class ZzMode {\n  char mode;\n  String set(Object o, int top, java.io.DataInput in) throws java.io.IOException {\n"
                + "    this.mode = (char)(top == 0 ? 100 : (o == null ? 97 : 107));\n    short count = in.readShort();\n"
                + "    return \"found \" + count + \" of them\";\n  }\n}\n";
        String leaves = PlacedForms.castLeaves(choices2, List.of(new int[] {0, choices2.length()}));
        check(leaves != null && leaves.contains("this.mode = ((top == 0 ? (char)100 : (o == null ? (char)97 : (char)107)));"),
                "a narrowing cast around a choice moves onto each of its values");
        String joinedInt = PlacedForms.widenJoined(choices2, List.of(new int[] {0, choices2.length()}));
        check(joinedInt != null && joinedInt.contains("int count = in.readShort();") && joinedInt.contains("char mode;"),
                "a narrow local joined to a text is declared int");
        String flags = "class ZzSend {\n  void send(boolean last, byte[] out) {\n    int flags = last ? 4 : 0;\n    out[0] = (byte)flags;\n  }\n}\n";
        String narrowedLocal = PlacedForms.narrowCast(flags, List.of(new int[] {0, flags.length()}));
        check(narrowedLocal != null && narrowedLocal.contains("byte flags = (last ? (byte)4 : (byte)0);")
                && PlacedForms.narrowCast(flags.replace("4 : 0", "400 : 0"), List.of(new int[] {0, flags.length() + 2})) == null && PlacedForms.widenCast(flags, List.of(new int[] {0, flags.length()})) == null,
                "an int local cast to a narrow type is declared with that type");
        String testedStep = "class ZzMark {\n  int back(int[] a, int n, int limit) {\n    if (limit - --n > a[0]) {\n      return n;\n    }\n    return 0;\n  }\n}\n";
        String stepFirst = SourceForms.splitIncrements(testedStep, List.of(new int[] {0, testedStep.length()}), true);
        check(stepFirst != null && stepFirst.contains("n--;\n    if (limit - n > a[0]) {")
                && SourceForms.splitIncrements(testedStep, List.of(new int[] {0, testedStep.length()}), false) == null,
                "a step folded into a tested condition is moved before the test, never behind it");
        check(PlacedForms.expand(placedForms, List.of()) == null && PlacedForms.foldSteps(placedForms, List.of()) == null, "nothing changes outside the given ranges");
        String joined = "class ZzJoin {\n  String join(java.util.ArrayList parts) {\n"
                + "    return String.join(\"$\", parts.toArray(new StringBuilder[0]));\n  }\n}\n";
        CompilePool.Outcome rejected = new CompilePool.Outcome(false, 1, "compiler.err.cant.apply.symbols", "");
        rejected.diagnostics.add(new String[] {"compiler.err.cant.apply.symbols", Integer.toString(joined.indexOf("String.join")),
                Integer.toString(joined.indexOf("String.join") + 11), "no suitable method found for join(java.lang.String,java.lang.Object[])"});
        String castArray = RawArrays.cast(joined, rejected);
        check(castArray != null && castArray.contains("String.join(\"$\", ((StringBuilder[])parts.toArray(new StringBuilder[0])));")
                && RawArrays.cast(castArray, rejected) == null, "an array made from a raw list is cast to the type of the array passed in");
        String madeArray = RawArrays.cast(joined.replace("new StringBuilder[0]", "StringBuilder[]::new"), rejected);
        check(madeArray != null && madeArray.contains("String.join(\"$\", ((StringBuilder[])parts.toArray(StringBuilder[]::new)));"),
                "an array made from a raw list is cast to the type of the array constructor passed in");
        String inner = SourceForms.plainInnerCreation("class ZzMap {\n  Object views() {\n    return ZzMap.this.new ZzView(1);\n  }\n}\n",
                List.of(new int[] {14, 62}));
        check(inner != null && inner.contains("return new ZzView(1);"), "an inner object is made without naming the outer one");
        String typed = SourceForms.fieldTypes("class ZzMap<K> {\n  class ZzKeys {\n    Object current;\n    Object other;\n  }\n}\n",
                Map.of("ZzMap.ZzKeys#current", "K"));
        check(typed != null && typed.contains("K current;") && typed.contains("Object other;"),
                "a field gets back the type variable it was declared with");
        check(List.of(JarRemapper.thrown("<X:Ljava/lang/Exception;>(TE;)TD;^TX;^Ljava/io/IOException;^TDX;",
                        "<D:Ljava/lang/Object;E:Ljava/util/List<TD;>;DX:Ljava/lang/Throwable;>Ljava/lang/Object;"))
                .equals(List.of("java/lang/Exception", "java/io/IOException", "java/lang/Throwable")),
                "the throws clause is read back from a generic signature");
        SourceSplicer members = SourceSplicer.parse("""
                class ZzCurves {
                    static final Object LINEAR = new Object() {
                        public String toString() {
                            return "linear";
                        }
                    };
                    int plain;
                }
                """);
        List<SourceSplicer.Method> field = members == null ? List.of() : members.find("ZzCurves", SourceSplicer.FIELD + "LINEAR", null);
        check(field.size() == 1 && members.text.substring(field.get(0).start, field.get(0).end).endsWith("};")
                && members.atLine(4) == field.get(0) && members.find("ZzCurves", SourceSplicer.FIELD + "plain", null).isEmpty(),
                "a field with an initializer is found as a member, for the anonymous class it creates");
    }

    /** The spellings of {@link OrderForms}, each on the shape it is for. */
    private static void orderForms() {
        String order = """
                class ZzOrder {
                  private final int limit = 3;
                  private final float size = 1048.0F;
                  int[] a;
                  void draw(float x, float w, int[] b, int at) {
                    int n = 0;
                    float var10001 = x + w;
                    n += 56;
                    this.put(var10001 - n, 1.0F);
                    var10001 = x + w;
                    n += 56;
                    this.put(var10001 - n, 2.0F);
                    int var10002 = at++;
                    b[n + var10002] += 4;
                    int var10003 = at;
                    at++;
                    b[n + var10003] = 0;
                  }
                  void put(float x, float y) {
                  }
                  float area(int side, long time, java.util.List<String> all, double sum) {
                    int hour = ((int)((int)(time / 1000L)) + 6) % 24;
                    int packed = hour << 8 | 192 | side >> 6;
                    sum /= all.size();
                    double rows = Math.ceil(all.size() / 9.0);
                    return side * 16 * side * 16;
                  }
                  int sized(Object in) {
                    final byte width = 56;
                    Runnable user = new Runnable() {
                      public void run() {
                        System.out.println(width);
                      }
                    };
                    short big = 1048;
                    int x;
                    int y;
                    y = x = 0;
                    for (String word : ((Iterable<String>)(Iterable)(in))) {
                      x++;
                    }
                    return 3;
                  }
                  boolean play(int which, int v) {
                    int p = 0;
                    int q = 0;
                    switch (which) {
                      case 1:
                        p = v;
                      case 2:
                      default:
                        break;
                      case 3:
                        p = v;
                        q = v;
                    }
                    try {
                      this.put(p, q);
                      return true;
                    } catch (RuntimeException e) {
                      return false;
                    }
                  }
                  static final Class<? extends Number>[] KINDS = new Class[]{Integer.class};
                }
                """;
        List<int[]> whole = List.of(new int[] {0, order.length()});
        SourceForms.Touching all = new SourceForms.Touching();
        all.add(new int[] {0, order.length()});
        String inlined = OrderForms.inlineTemporaries(order, whole);
        check(inlined != null && inlined.contains("this.put(x + w - (n += 56), 1.0F);") && inlined.contains("this.put(x + w - (n += 56), 2.0F);")
                && inlined.contains("b[n + at++] += 4;") && inlined.contains("b[n + at++] = 0;") && !inlined.contains("var1000"),
                "a decompiler's stack temporary is written where it is used, with the step that stood between");
        SourceForms.Touching first = new SourceForms.Touching();
        first.add(new int[] {order.indexOf("float var10001"), order.indexOf("float var10001") + 10});
        String both = OrderForms.inlineTemporaries(order, first);
        check(both != null && both.contains("- (n += 56), 2.0F);") && both.contains("int var10002 = at++;"),
                "a temporary that is declared at the place goes at all its places, and no other temporary with it");
        String grouped = OrderForms.regroup(order, all, 0);
        String groupedNext = OrderForms.regroup(order, all, 1);
        check(grouped != null && grouped.contains("hour << 8 | (192 | side >> 6);") && groupedNext != null
                && groupedNext.contains("return side * 16 * (side * 16);") && OrderForms.regroup(order, all, 9) == null,
                "a run of one operator gets one group of its later operands at a time");
        String widened = OrderForms.lostWidening(order, all, "double");
        check(widened != null && widened.contains("((int)((double)((int)(time / 1000L))) + 6) % 24"), "a cast of a cast to the same type gets a wider one between");
        String captured = OrderForms.capturedConstants(order, whole);
        check(captured != null && captured.contains("    int width = 56;") && captured.contains("private final int limit = 3;"),
                "a final local that starts with a constant is declared plain, and int for a narrow guess");
        String fields = OrderForms.constantFields(order, all, 0);
        check(fields != null && fields.contains("return this.limit;") && fields.contains("short big = (int)this.size;")
                && fields.contains("private final int limit = 3;") && fields.contains("new Class[]{Integer.class}"),
                "a constant that a final field of the object holds is read from the field");
        String lastField = OrderForms.constantFields(order, all, 3);
        check(lastField != null && lastField.contains("return this.limit;") && lastField.contains("short big = 1048;"), "or only at one of its places");
        String apart = OrderForms.unchain(order, all);
        check(apart != null && apart.contains("    x = 0;\n    y = 0;"), "a chained assignment is written as one statement for each target");
        String floated = OrderForms.floatFirst(order, all);
        check(floated != null && floated.contains("sum /= (float)all.size();") && floated.contains("Math.ceil((float)all.size() / 9.0)"),
                "a whole number beside a double is made a float first");
        String named = OrderForms.chainNamed("class ZzKind {\n  Thread.State kind;\n  void set(ZzKind o) {\n    Thread.State mine;\n"
                + "    mine = Thread.State.NEW;\n    o.kind = Thread.State.NEW;\n  }\n}\n", List.of(new int[] {0, 140}));
        check(named != null && named.contains("o.kind = mine = Thread.State.NEW;"), "two targets set to one static field are set in one statement");
        String cast = OrderForms.castNewArrays(order, all);
        check(cast != null && cast.contains("KINDS = (Class<? extends Number>[])new Class[]{Integer.class};"), "a raw array for a generic array type is cast to it");
        String listed = OrderForms.iteratedAs(order, all, "java.util.List");
        check(listed != null && listed.contains("for (String word : ((java.util.List<String>)(java.util.List)(in))) {"),
                "the cast on what a loop goes through names the collection");
        String after = OrderForms.returnAfterTry(order, all);
        check(after != null && after.contains("this.put(p, q);\n    } catch (RuntimeException e) {\n      return false;\n    }\n    return true;"),
                "a constant returned at the end of a try block is returned behind the handlers that leave");
        String broken = OrderForms.explicitBreaks(order, whole);
        check(broken != null && broken.contains("case 1:\n        p = v;\n        break;\n      case 2:"), "a case that runs on into a break gets its own");
        String bare = OrderForms.unsharedDefaults(order, whole);
        check(bare != null && bare.contains("case 2:\n        break;\n      case 3:") && !bare.contains("default:"),
                "a default that only shares another case's break goes");
        String chainedCase = OrderForms.chainCases(order, whole);
        check(chainedCase != null && chainedCase.contains("case 3:\n        q = p = v;"), "assignments of one value in a case are chained");
        String escaping = "class ZzBus {\n  Class<?> of(Object in) {\n    if (in instanceof Class kind) {\n      in = null;\n    } else {\n"
                + "      kind = in.getClass();\n    }\n    return kind;\n  }\n}\n";
        CompilePool.Outcome unknown = new CompilePool.Outcome(false, 1, "compiler.err.cant.resolve.location", "");
        unknown.diagnostics.add(new String[] {"compiler.err.cant.resolve.location", Integer.toString(escaping.indexOf("kind = in")),
                Integer.toString(escaping.indexOf("kind = in") + 4), "cannot find symbol   symbol:   variable kind   location: class ZzBus"});
        String unbound = SourceRepair.withoutEscapingPatterns(escaping, unknown);
        check(unbound != null && unbound.contains("    Class kind;\n    if (in instanceof Class) {\n       kind = (Class)in;\n      in = null;")
                && SourceRepair.withoutEscapingPatterns(unbound, unknown) == null,
                "a pattern's variable that is used behind its statement gets a declaration and a cast of its own");
        String cut = "    ZzBus.Entry<String> made = make();";
        check("ZzBus.Entry".equals(SourceRepair.declared(cut, cut.indexOf("make()"))) && SourceRepair.declared(cut, 8) == null,
                "the type of a declaration is read from in front of its initializer");
        check(OrderForms.inlineTemporaries(order, List.of()) == null && OrderForms.regroup(order, List.of(), 0) == null
                && OrderForms.constantFields(order, List.of(), 0) == null, "nothing changes outside the given ranges");
    }

    /** Lambdas get their types back from the class file, and the result is the same class. */
    private static void concatConversion(Path temp) throws IOException {
        byte[] bytes = compile(temp.resolve("concat-src"), temp.resolve("concat"), Map.of("zzdemo/ZzConcat.java", """
                package zzdemo;
                public class ZzConcat {
                    String zzText(Object value, String unit, int count) {
                        return "v=" + value + unit + count;
                    }
                }
                """)).get("zzdemo/ZzConcat");
        ClassNode compiled = ClassDiff.read(bytes);
        ClassNode older = ClassDiff.read(bytes);
        ClassNode other = ClassDiff.read(bytes);
        boolean eager = false;
        for (ClassNode node : List.of(older, other)) {
            for (MethodNode method : node.methods) {
                for (AbstractInsnNode insn : method.instructions.toArray()) {
                    if (insn instanceof org.objectweb.asm.tree.MethodInsnNode call && call.name.equals("valueOf")) {
                        method.instructions.remove(call);
                        eager = true;
                    } else if (insn instanceof InvokeDynamicInsnNode indy) {
                        indy.desc = node == older ? "(Ljava/lang/Object;Ljava/lang/String;I)Ljava/lang/String;"
                                : "(Ljava/lang/Object;Ljava/lang/Object;I)Ljava/lang/String;";
                    }
                }
            }
        }
        if (!eager) {
            // This javac still passes the operand itself; there is nothing to tell apart.
            return;
        }
        ClassDiff.Result result = ClassDiff.compare(Map.of(older.name, older), Map.of(compiled.name, compiled));
        check(result.matches() && result.tolerated.contains(ClassDiff.CONCAT_CONVERSION),
                "String.valueOf on a concatenation operand, as newer javac adds it, is an allowance");
        check(!ClassDiff.compare(Map.of(other.name, other), Map.of(compiled.name, compiled)).matches(),
                "a concatenation of other operand types is reported");
    }

    private static void declaredTypes(Path temp) throws IOException {
        String written = """
                package zzdemo;
                import java.util.ArrayList;
                import java.util.EnumMap;
                import java.util.List;
                import java.util.Map;
                import java.util.concurrent.TimeUnit;
                import java.util.function.Supplier;
                public class ZzLocals {
                    Supplier<Integer> zzSize(String name) {
                        List<String> names = new ArrayList<>();
                        names.add(name);
                        return () -> names.size();
                    }
                    Object zzUnits() {
                        Map<TimeUnit, String> units = new EnumMap<>(TimeUnit.class);
                        units.put(TimeUnit.DAYS, "d");
                        return units;
                    }
                }
                """;
        String decompiled = written.replace("List<String> names", "ArrayList<String> names")
                .replace("Map<TimeUnit, String> units", "EnumMap<TimeUnit, String> units");
        ClassNode original = ClassDiff.read(compile(temp.resolve("locals-a-src"), temp.resolve("locals-a"),
                Map.of("zzdemo/ZzLocals.java", written)).get("zzdemo/ZzLocals"));
        ClassNode narrow = ClassDiff.read(compile(temp.resolve("locals-b-src"), temp.resolve("locals-b"),
                Map.of("zzdemo/ZzLocals.java", decompiled)).get("zzdemo/ZzLocals"));
        ClassDiff.Result before = ClassDiff.compare(Map.of(original.name, original), Map.of(narrow.name, narrow));
        check(!before.matches(), "a local declared as the class it is created as is reported where that shows");
        String mended = DeclaredTypes.refine(decompiled, Map.of(original.name, original), Map.of(narrow.name, narrow), before);
        boolean same = mended != null;
        if (same) {
            ClassNode rebuilt = ClassDiff.read(compile(temp.resolve("locals-c-src"), temp.resolve("locals-c"),
                    Map.of("zzdemo/ZzLocals.java", mended)).get("zzdemo/ZzLocals"));
            ClassDiff.Result after = ClassDiff.compare(Map.of(original.name, original), Map.of(rebuilt.name, rebuilt));
            same = after.matches();
            if (!same) {
                System.out.println("          " + after.diffs);
            }
        }
        check(same, "such a local is declared with the type the original uses it as");
        if (!same) {
            System.out.println("          " + String.valueOf(mended).replace("\n", "\n          "));
        }
    }

    private static void standIns(Path temp) throws IOException {
        Map<String, byte[]> classes = compile(temp.resolve("standin-src"), temp.resolve("standin"), Map.of(
                "ext/Plugin.java", "package ext; public interface Plugin { }",
                "ext/Mode.java", "package ext; public enum Mode implements Plugin { FAST }",
                "ext/Base.java", "package ext; public class Base { }",
                "ext/Leaf.java", "package ext; public class Leaf extends Base { }",
                "demo/User.java", """
                        package demo;
                        public class User {
                            ext.Plugin[] plugins() {
                                return new ext.Plugin[] {ext.Mode.FAST};
                            }
                            ext.Base base() {
                                return new ext.Leaf();
                            }
                        }
                        """));
        JarIndex index = JarIndex.of(Map.of("demo/User", classes.get("demo/User")));
        Mapping mapping = Mapping.build(index, new Names(Names.DEFAULT_OBF_PATTERN), Mapping.Hints.NONE, Set.of());
        Path jar = temp.resolve("standins.jar");
        Stubs.write(index, mapping, Set.of("ext/Plugin", "ext/Mode", "ext/Base", "ext/Leaf"), jar);
        try (java.util.jar.JarFile written = new java.util.jar.JarFile(jar.toFile())) {
            ClassNode mode = ClassDiff.read(written.getInputStream(written.getEntry("ext/Mode.class")).readAllBytes());
            ClassNode leaf = ClassDiff.read(written.getInputStream(written.getEntry("ext/Leaf.class")).readAllBytes());
            check((mode.superName.equals("ext/Plugin") || mode.interfaces.contains("ext/Plugin")) && leaf.superName.equals("ext/Base"),
                    "a stand-in class extends what its values are used as without a cast");
        }
    }

    private static void renumberedAnonymous(Path temp) throws IOException {
        Map<String, byte[]> classes = compile(temp.resolve("anon-src"), temp.resolve("anon"), Map.of("zzdemo/ZzAnon.java", """
                package zzdemo;
                public class ZzAnon {
                    Runnable zzFirst() {
                        return new Runnable() {
                            public void run() {
                                System.out.println("first");
                            }
                        };
                    }
                    Runnable zzSecond() {
                        return new Runnable() {
                            public void run() {
                                System.out.println("second");
                            }
                        };
                    }
                }
                """));
        Remapper swap = new org.objectweb.asm.commons.SimpleRemapper(Opcodes.ASM9,
                Map.of("zzdemo/ZzAnon$1", "zzdemo/ZzAnon$2", "zzdemo/ZzAnon$2", "zzdemo/ZzAnon$1"));
        Map<String, ClassNode> original = new HashMap<>();
        Map<String, ClassNode> swapped = new HashMap<>();
        Map<String, ClassNode> changed = new HashMap<>();
        for (byte[] bytes : classes.values()) {
            ClassNode node = ClassDiff.read(bytes);
            original.put(node.name, node);
            for (Map<String, ClassNode> target : List.of(swapped, changed)) {
                ClassNode renamed = new ClassNode();
                new ClassReader(bytes).accept(new ClassRemapper(renamed, swap), ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
                target.put(renamed.name, renamed);
            }
        }
        for (ClassNode node : changed.values()) {
            for (MethodNode method : node.methods) {
                for (AbstractInsnNode insn : method.instructions) {
                    if (insn instanceof LdcInsnNode ldc && ldc.cst.equals("second")) {
                        ldc.cst = "other";
                    }
                }
            }
        }
        ClassDiff.Result result = ClassDiff.compare(original, swapped);
        check(result.matches() && result.tolerated.contains(ClassDiff.ANONYMOUS_NAMES),
                "anonymous classes numbered in another order are paired by where they are created"
                        + (result.matches() ? "" : ", got " + result.diffs));
        check(!ClassDiff.compare(original, changed).matches(), "a change inside a renumbered anonymous class is reported");
    }

    private static void staticInit() {
        String mended = StaticInit.interleave("""
                package zzdemo;
                import java.util.HashSet;
                public class ZzFields {
                   public static HashSet<String> a = new HashSet<>();
                   public static HashSet<String> b = new HashSet<>();
                   public static final int c = 3;
                   static {
                      a.add("x");
                      b.add("y");
                      System.out.println(c);
                   }
                }
                """, Set.of("ZzFields"));
        check(mended != null && mended.contains("HashSet<String> a = new HashSet<>();") && mended.contains("HashSet<String> b;")
                && mended.contains("a.add(\"x\");\n      b = new HashSet<>();\n      b.add(\"y\");") && mended.contains("int c = 3;"),
                "a static initialiser moves in front of the first statement that uses its field");
        String placed = StaticInit.place("""
                package zzdemo;
                import java.util.HashSet;
                public class ZzOrder {
                   static HashSet<String> a = new HashSet<>();
                   static Object late = new Object();
                   void use() {
                   }
                   static {
                      a.add("x");
                   }
                }
                """, Map.of("ZzOrder", List.of("a", "late")));
        check(placed != null && placed.contains("a = new HashSet<>();\n   static {\n      a.add(\"x\");\n   }\n   static Object late")
                && placed.contains("void use() {\n   }\n}"),
                "a static block moves in front of the field the original sets after it");
    }

    private static void fieldInit(Path temp) throws IOException {
        Map<String, byte[]> built = compile(temp.resolve("field-init-src"), temp.resolve("field-init-classes"), Map.of("zzdemo/ZzDeque.java", """
                package zzdemo;
                public class ZzDeque {
                   int changes;
                   int size;
                   class ZzCursor {
                      Object last = null;
                      int expected = changes;
                      int left;
                      Object from;
                      ZzCursor(Object start) {
                         left = size;
                         from = start;
                      }
                   }
                }
                """));
        ClassNode original = new ClassNode();
        new ClassReader(built.get("zzdemo/ZzDeque$ZzCursor")).accept(original, 0);
        FieldInit.Plan plan = FieldInit.plan(original);
        check(plan != null && plan.order().equals(List.of("last", "expected", "left", "from"))
                && plan.initial().equals(Set.of("expected", "last")) && plan.body().equals(Set.of("left", "from")),
                "an inner class's constructor tells its declarations' values from its own statements");
        String placed = plan == null ? null : FieldInit.place("""
                package zzdemo;
                public class ZzDeque {
                   int changes;
                   int size;
                   class ZzCursor {
                      Object last;
                      int expected;
                      int left = ZzDeque.this.size;
                      Object from;
                      ZzCursor(Object var2) {
                         this.last = null;
                         this.expected = ZzDeque.this.changes;
                         this.from = var2;
                      }
                   }
                }
                """, Map.of("ZzDeque.ZzCursor", plan));
        check(placed != null && placed.contains("int expected = ZzDeque.this.changes;") && placed.contains("Object last = null;")
                && placed.contains("int left;") && placed.contains("ZzCursor(Object var2) {\n         this.left = ZzDeque.this.size;\n         this.from = var2;\n      }"),
                "a field's first value moves between its declaration and the constructor body");
        String kept = FieldInit.place("""
                package zzdemo;
                public class ZzDeque {
                   class ZzCursor {
                      Object from;
                      ZzCursor(Object var2) {
                         this.from = var2;
                      }
                   }
                }
                """, Map.of("ZzDeque.ZzCursor", new FieldInit.Plan(List.of("from"), Set.of(), Set.of("from"))));
        check(kept == null, "a value that names a constructor parameter stays in the constructor");
    }

    private static void returnedLocals() {
        String source = """
                package zzdemo;
                import java.util.concurrent.CompletableFuture;
                public class ZzFutures<V> {
                   CompletableFuture<V> zzGet(boolean both) {
                      CompletableFuture var1 = this.zzMake();
                      CompletableFuture var2 = this.zzMake();
                      CompletableFuture var3 = this.zzMake();
                      var1.whenComplete((var0, var1x) -> var3.cancel(true));
                      return both ? var1 : var2;
                   }
                   CompletableFuture zzMake() {
                      return null;
                   }
                }
                """;
        String typed = ReturnedLocals.refine(source, List.of(new int[] {0, source.length()}));
        check(typed != null && typed.contains("CompletableFuture<V> var1 = ") && typed.contains("CompletableFuture<V> var2 = ")
                && typed.contains("CompletableFuture var3 = ") && typed.contains("CompletableFuture zzMake()"),
                "a raw local a method returns takes the method's return type");
    }

    private static void inferredCalls() {
        String source = """
                package zzdemo;
                public interface ZzLens<S, T> {
                   static <S, T> ZzLens<S, T> zzUnbox(Object var0) {
                      return (ZzLens<S, T>)var0;
                   }
                   T zzView(S var1);
                   final class ZzInstance<A2> {
                      <A> A2 zzFirst(Object var1, A var2) {
                         return (A2)ZzLens.<S, T>zzUnbox(var1).zzView((S)var2);
                      }
                      <A> A2 zzSecond(Object var1, A var2) {
                         return (A2)ZzLens.<A, A2>zzUnbox(var1).zzView(var2);
                      }
                   }
                }
                """;
        CompilePool.Outcome outcome = new CompilePool.Outcome(false, 3, "compiler.err.non-static.cant.be.ref", "");
        for (String at : new String[] {"S, T>zzUnbox(var1)", "T>zzUnbox(var1)", "S)var2"}) {
            outcome.diagnostics.add(new String[] {"compiler.err.non-static.cant.be.ref", String.valueOf(source.indexOf(at)),
                    String.valueOf(source.indexOf(at) + 1), "non-static type variable cannot be referenced from a static context"});
        }
        String inferred = Witnesses.inferred(source, outcome, null);
        check(inferred != null && inferred.contains("return (A2)ZzLens.zzUnbox(var1).zzView(var2);")
                && inferred.contains("ZzLens.<A, A2>zzUnbox(var1).zzView(var2)") && inferred.contains("return (ZzLens<S, T>)var0;"),
                "type arguments and casts that name a type variable out of reach are left to inference");
        String bare = Uncast.bare(source, outcome);
        check(bare != null && bare.contains("return ZzLens.zzUnbox(var1).zzView(var2);")
                && bare.contains("ZzLens.<A, A2>zzUnbox(var1).zzView(var2)") && bare.contains("return (ZzLens<S, T>)var0;"),
                "a method javac rejects is written without generic casts and type arguments on calls");
    }

    private static void rawResults() {
        String source = """
                class ZzCache<K, V> {
                   ZzCache<K, java.util.List<V>> zzInner;
                   static <K, V> ZzCache<K, V> zzMake(java.util.Map<K, V> var0) {
                      return null;
                   }
                   void zzSet(java.util.Map<K, V> var1) {
                      this.zzInner = zzMake(var1);
                   }
                }
                """;
        String record = """
                record ZzRow<E>(java.util.List<E> zzItems, int zzSize) {
                   E zzFirst() {
                      Object var1 = this.zzItems.get(0);
                      java.util.List var2 = this.zzItems.subList(0, 1);
                      return (E)var2.get(0);
                   }
                }
                """;
        String typedRecord = new InferredTypes(List.of()).refine(record, List.of(new int[] {0, record.length()}), true);
        check(typedRecord != null && typedRecord.contains("E var1 = this.zzItems.get(0);") && typedRecord.contains("java.util.List<E> var2 = "),
                "the locals of a record are typed although javac adds parameters of its own to a record");
        check(SourceRepair.plain("incompatible types: bad type in conditional expression\n    @zz.Mark ZzRow<capture#1 of ? super K> cannot be converted to @zz.Mark ZzRow<K>")
                .equals("incompatible types: ZzRow<capture#1 of ? super K> cannot be converted to ZzRow<K>"),
                "a wrong type on one side of a conditional reads like a wrong type anywhere");
        String raw = new InferredTypes(List.of()).withRawResults(source, List.of(source.indexOf("zzMake(var1)")));
        check(raw != null && raw.contains("this.zzInner = ((ZzCache)zzMake(var1));"),
                "a call whose inferred result does not fit where it goes is taken raw");
    }

    private static void compilerMarks() {
        ClassWriter kind = new ClassWriter(0);
        kind.visit(Opcodes.V1_8, Opcodes.ACC_FINAL | Opcodes.ACC_SUPER | Opcodes.ACC_ENUM, "zzdemo/ZzKind", null, "java/lang/Enum", null);
        kind.visitEnd();
        ClassWriter made = new ClassWriter(0);
        made.visit(Opcodes.V1_8, Opcodes.ACC_SUPER, "zzdemo/ZzKind$1", null, "java/lang/Object", null);
        made.visitInnerClass("zzdemo/ZzKind$1", null, null, 0);
        made.visitEnd();
        Built between = Built.of(List.of(kind.toByteArray(), made.toByteArray()), 8);
        check(between.known() && between.from == 9 && between.to == 14 && between.between(),
                "an enum without $values() beside an anonymous class without the static flag and without an outer instance is from javac 9 to 14");
        ClassWriter old = new ClassWriter(0);
        old.visit(Opcodes.V1_8, Opcodes.ACC_SUPER, "zzdemo/ZzOld$1", null, "java/lang/Object", null);
        old.visitInnerClass("zzdemo/ZzOld$1", null, null, Opcodes.ACC_STATIC);
        old.visitEnd();
        Built eight = Built.of(List.of(old.toByteArray()), 8);
        check(eight.known() && eight.to == 8 && !eight.between(), "an anonymous class with the static flag is from javac 8 or older");
        ClassWriter map = new ClassWriter(0);
        map.visit(Opcodes.V1_8, Opcodes.ACC_SUPER | Opcodes.ACC_SYNTHETIC, "zzdemo/ZzMap$1", null, "java/lang/Object", null);
        map.visitInnerClass("zzdemo/ZzMap$1", null, null, Opcodes.ACC_STATIC | Opcodes.ACC_SYNTHETIC);
        map.visitEnd();
        check(!Built.of(List.of(map.toByteArray()), 8).known(), "a synthetic class says nothing about its compiler");
        check(!Built.of(List.of(kind.toByteArray()), 17).known(), "marks that contradict the class file version are not used");

        String locked = "class ZzLock {\n  Object held;\n  Object take(Object key) {\n    Object found = key;\n    synchronized (this) {\n"
                + "      this.held = found;\n      return found;\n    }\n  }\n  Object peek() {\n    synchronized (this) {\n"
                + "      Object inner = this.held;\n      return inner;\n    }\n  }\n}\n";
        String after = MonitorForms.returnAfter(locked, List.of(new int[] {0, locked.length()}));
        check(after != null && after.contains("      this.held = found;\n    }\n    return found;\n  }")
                && after.contains("      Object inner = this.held;\n      return inner;\n    }"),
                "a local of the code around a synchronized block is returned behind the block");

        String joined = "class ZzSaid {\n  String say(String name) {\n    return name + \" was given but is not known\";\n  }\n}\n";
        ClassNode said = new ClassNode();
        MethodNode say = new MethodNode(Opcodes.ACC_PUBLIC, "say", "(Ljava/lang/String;)Ljava/lang/String;", null, null);
        say.visitLdcInsn(" was given but ");
        say.visitLdcInsn("is not known");
        said.methods.add(say);
        String pieces = SplitLiterals.split(joined, List.of(new int[] {0, joined.length()}), Map.of("ZzSaid", said));
        check(pieces != null && pieces.contains("return (name + \" was given but \") + \"is not known\";")
                && SplitLiterals.split(pieces, List.of(new int[] {0, pieces.length()}), Map.of("ZzSaid", said)) == null
                && SplitLiterals.quoted("a\"b\n").equals("\"a\\\"b\\n\""),
                "a literal the original loads in pieces is written in those pieces");

        String loops = "class ZzOld {\n  int count(java.util.List all, java.util.Map<String, Object> named) {\n    int n = 0;\n"
                + "    for (String word : (Iterable<String>)(Iterable)(all)) {\n      n += word.length();\n    }\n"
                + "    for (Object key : named.keySet())\n      n++;\n    return n;\n  }\n}\n";
        String iterated = OldSource.withoutForEach(loops);
        check(iterated != null && iterated.contains("java.util.Iterator iterator1 = (all).iterator();\n    while (iterator1.hasNext()) {\n"
                + "       String word = (String)iterator1.next();\n      n += word.length();")
                && iterated.contains("while (iterator2.hasNext()) {\n       Object key = iterator2.next();\n       n++;\n    }"),
                "a for-each loop goes through an iterator for a source level without it");
        String raw = OldSource.withoutTypeArguments(loops);
        check(raw != null && raw.contains("java.util.Map named") && raw.contains("(Iterable)(Iterable)(all)"), "type arguments go for a source level without them");
    }

    private static void argumentCasts() {
        String source = """
                package zzdemo;
                public abstract class ZzSelf<S extends ZzSelf<S>> {
                   static <T extends ZzSelf<T>> boolean zzReady(T var0, boolean var1) {
                      return var1;
                   }
                   abstract int zzSize(S var1);
                   boolean zzCheck() {
                      return zzReady(this, true);
                   }
                   int zzMeasure(ZzSelf<?> var1) {
                      return var1.zzSize(this);
                   }
                }
                """;
        CompilePool.Outcome outcome = new CompilePool.Outcome(false, 2, "compiler.err.cant.apply.symbol", "");
        outcome.diagnostics.add(new String[] {"compiler.err.cant.apply.symbol", String.valueOf(source.indexOf("zzReady(this")),
                String.valueOf(source.indexOf("(this, true)")), "method zzReady in class zzdemo.ZzSelf<S> cannot be applied to given types;"
                        + "   required: T,boolean   found:    zzdemo.ZzSelf<S>,boolean   reason: inference variable T has incompatible bounds"
                        + "     equality constraints: S     lower bounds: zzdemo.ZzSelf<S>"});
        outcome.diagnostics.add(new String[] {"compiler.err.prob.found.req", String.valueOf(source.indexOf("this);\n   }\n}")),
                String.valueOf(source.indexOf("this);\n   }\n}") + 4), "zzdemo.ZzSelf<S> cannot be converted to capture#1 of ?"});
        String cast = ArgumentCasts.cast(source, outcome);
        check(cast != null && cast.contains("return zzReady((S)this, true);") && cast.contains("return ((ZzSelf)var1).zzSize(this);"),
                "an argument javac rejects for its type arguments alone is cast, or its receiver is taken raw");
    }

    private static void caseBlocks() {
        String source = """
                package zzdemo;
                public class ZzCases {
                   int zzPick(int[] var1, int var2) {
                      int var3 = 0;
                      switch (var2) {
                         case 1:
                            var3 = var1[++var2];
                            break;
                         default:
                            var3 = var1[var2++];
                      }
                      return var3;
                   }
                }
                """;
        int line = source.indexOf("            var3 = var1[++var2];");
        SourceForms.Touching places = new SourceForms.Touching();
        places.add(new int[] {line, source.indexOf('\n', line)});
        CaseBlocks marked = CaseBlocks.mark(source, places);
        String split = marked == null ? null : marked.unmarked(SourceForms.splitIncrements(marked.text, marked.ranges, true));
        check(marked != null && source.equals(marked.unmarked(marked.text)) && SourceForms.splitIncrements(source, places, true) == null
                && split != null && split.contains("case 1:\n            var2++;\n            var3 = var1[var2];\n            break;")
                && split.contains("var3 = var1[var2++];"),
                "the statements of a case are refined like those of a block, and only at the place");
    }

    private static void truthAndSteps() {
        String source = """
                package zzdemo;
                public class ZzTruth {
                   int zzCount;
                   int zzNext(boolean var1, boolean[] var2, int var3) {
                      if (var1 && !var2[0]) {
                         var3 += 2;
                      }
                      return var3 + 1;
                   }
                   int zzField() {
                      return zzCount + 1;
                   }
                   int zzGuarded(int var1) {
                      try {
                         return var1 + 1;
                      } finally {
                         zzCount = var1;
                      }
                   }
                }
                """;
        List<int[]> all = List.of(new int[] {0, source.length()});
        String first = TruthForms.explicit(source, all, 0);
        String second = TruthForms.explicit(source, all, 1);
        check(first != null && first.contains("if (var1 == true && !var2[0]) {") && second != null
                && second.contains("if (var1 && var2[0] != true) {") && TruthForms.explicit(source, all, 2) == null,
                "one tested boolean at a time is compared with true");
        String stepped = ReturnSteps.counted(source, all);
        check(stepped != null && stepped.contains("var3++;\n      return var3;") && stepped.contains("return zzCount + 1;")
                && stepped.contains("return var1 + 1;"),
                "a returned local plus one is counted first, a field or a local a finally block can read is not");
    }

    private static void laterForms() {
        String source = """
                class ZzLater {
                   <K extends Number> K zzPick(Double var1, boolean var2) {
                      Number var3;
                      if (var2) {
                         var3 = var1.floatValue();
                      } else {
                         var3 = var1;
                      }
                      return (K)var3;
                   }
                   int[] zzFill(int var1) {
                      int[] var2 = new int[var1];
                      for (int var3 = 0; var3 < var1; var2[var3] = var3++) {
                         var1 += 0;
                      }
                      for (int var4 = 0; var4 < var1; var2[var4] = var4++) {
                         if (var4 == 2) {
                            continue;
                         }
                      }
                      return var2;
                   }
                   boolean zzTest(ClassLoader var1) {
                      return var1.getParent() instanceof Runnable;
                   }
                }
                """;
        List<int[]> all = List.of(new int[] {0, source.length()});
        String widened = ReturnedObjects.widened(source, all);
        check(widened != null && widened.contains("Object var3;") && widened.contains("return (K)var3;"),
                "a local returned through an unchecked cast is declared an Object");
        String stored = LoopSteps.stored(source, all);
        check(stored != null && stored.contains("for (int var3 = 0; var3 < var1; var3++) {") && stored.contains("var2[var3] = var3;\n")
                && stored.contains("var2[var4] = var4++) {"),
                "a store joined with a loop's step ends the body again, unless the body has a continue");
        CompilePool.Outcome unrelated = new CompilePool.Outcome(false, 1, "compiler.err.prob.found.req", "");
        unrelated.diagnostics.add(new String[] {"compiler.err.prob.found.req", Integer.toString(source.indexOf("var1.getParent()")), "-1",
                "incompatible types: java.lang.ClassLoader cannot be converted to zz.Loader"});
        String tested = Incomparable.tested(source, unrelated);
        check(tested != null && tested.contains("return (Object)var1.getParent() instanceof Runnable;"),
                "a value is tested as an Object for a class javac knows as unrelated");
        String named = "import zz.a.Shake;\nclass ZzNamed {\n   Shake zzMake() {\n      return zz.b.Shake.make();\n   }\n"
                + "   Object zzGive() {\n      return zzUse(() -> (Enum[])zzAll());\n   }\n}\n";
        CompilePool.Outcome alike = new CompilePool.Outcome(false, 2, "compiler.err.prob.found.req", "");
        alike.diagnostics.add(new String[] {"compiler.err.prob.found.req", Integer.toString(named.indexOf("zz.b.Shake.make()")), "-1",
                "incompatible types: zz.b.Shake cannot be converted to zz.a.Shake"});
        alike.diagnostics.add(new String[] {"compiler.err.prob.found.req", Integer.toString(named.indexOf("(Enum[])")), "-1",
                "incompatible types: bad return type in lambda expression\n    java.lang.Enum[] cannot be converted to T[]"});
        String converted = ConvertMends.mended(named, alike);
        check(converted != null && converted.contains("zz.b.Shake zzMake() {") && converted.contains("() -> (T[])zzAll()"),
                "a method is declared with the class of that name it returns, a lambda's value is cast to the type wanted");
    }

    private static void tryReturns() {
        String source = """
                class ZzTried {
                   Object zzRead(java.util.Iterator<String> var1) {
                      while (var1.hasNext()) {
                         String var2 = var1.next();
                         if (var2 != null) {
                            try {
                               Object var3 = zzMake(var2);
                               return var3 == this ? zzMake(null) : var3;
                            } catch (Exception var4) {
                               zzReport(var4);
                            }
                         }
                      }
                      try {
                         Object var5 = zzMake(null);
                         return var5 == this ? null : var5;
                      } catch (Exception var6) {
                         zzReport(var6);
                      }
                      return null;
                   }
                }
                """;
        String behind = TryReturns.behind(source, List.of(new int[] {0, source.length()}));
        check(behind != null && behind.contains("Object var3;\n") && behind.contains("var3 = zzMake(var2);\n")
                && behind.contains("zzReport(var4);\n               continue;") && behind.contains("if (var3 == this) {")
                && behind.contains("return var3;") && behind.contains("return var5 == this ? null : var5;"),
                "two returns joined at the end of a try block follow it where the try ends a loop's round");
    }

    private static void unboxedAndCreated() {
        String source = """
                package zzdemo;
                public class ZzBoxes {
                   Object[][] zzAll(Integer var1, Integer var2, Object[] var3, Object[][] var4) {
                      if (var1 == var2) {
                         return (Object[][])null;
                      }

                      new StringBuilder();

                      for (Object var5 : var3) {
                         var5.hashCode();
                      }

                      return var4;
                   }
                }
                """;
        List<int[]> all = List.of(new int[] {0, source.length()});
        String compared = UnboxedTests.compared(source, all, "int");
        check(compared != null && compared.contains("if ((int)var1 == (int)var2) {"), "two boxes are compared by their values");
        String stored = CreatedLocals.stored(source, all);
        check(stored != null && stored.contains("StringBuilder made0 = new StringBuilder();"), "an object made for nothing is stored in a local");
        String cast = ArrayCasts.byObject(source, all);
        check(cast != null && cast.contains("return (Object[][])(Object)null;"), "an array cast goes by way of Object");
        String returned = ArrayCasts.returned(source, all);
        check(returned != null && returned.contains("return (Object[][])(Object)var4;") && returned.contains("return (Object[][])null;"),
                "a returned array is cast to the method's type by way of Object");
        String counted = LoopForms.counted(source, all);
        check(counted != null && counted.contains("int size0 = var3.length;") && counted.contains("for (int at0 = 0; at0 < size0; at0++) {")
                && counted.contains("Object var5 = var3[at0];"), "a for-each over an array becomes a loop with its own counter");
        CompilePool.Outcome rejected = new CompilePool.Outcome(false, 1, "compiler.err.operator.cant.be.applied.1", "");
        String sum = "class ZzSum { int zzAdd(java.util.Map var1) { return 1 + var1.get(\"a\"); } }";
        rejected.diagnostics.add(new String[] {"compiler.err.operator.cant.be.applied.1", String.valueOf(sum.indexOf("1 + ")), "-1",
                "bad operand types for binary operator '+'\n  first type:  int\n  second type: java.lang.Object"});
        org.objectweb.asm.tree.ClassNode original = new org.objectweb.asm.tree.ClassNode();
        org.objectweb.asm.tree.MethodNode add = new org.objectweb.asm.tree.MethodNode(0, "zzAdd", "(Ljava/util/Map;)I", null, null);
        add.visitTypeInsn(org.objectweb.asm.Opcodes.CHECKCAST, "java/lang/Integer");
        add.visitMethodInsn(org.objectweb.asm.Opcodes.INVOKEVIRTUAL, "java/lang/Integer", "intValue", "()I", false);
        original.methods.add(add);
        String unboxed = UnboxedOperands.cast(sum, rejected, Map.of("ZzSum", original));
        check(unboxed != null && unboxed.contains("return 1 + (Integer)var1.get(\"a\");"), "an Object operand is cast to the box the original unboxes");
    }

    private static void splitAndGrouped() {
        String source = """
                package zzdemo;
                public class ZzSplit {
                   int zzPick(int var1, int var2, boolean var3) {
                      byte var4;
                      switch (var1) {
                         case 0:
                            switch (var2) {
                               case 1:
                                  this.zzUse(var2);
                                  return var2;
                               default:
                                  var4 = -1;
                                  return var4;
                            }
                         case 1:
                            var4 = 0;
                            break;
                         default:
                            var4 = -1;
                      }

                      return var4;
                   }

                   int zzSet(int[] var1, int[] var2, int var3, boolean var4) {
                      byte var5 = 0;
                      char var6 = 'a';
                      int var7 = 1;
                      int var8 = 1;
                      int var9 = 1;
                      var2[var3] = var1[var3] = -1;
                      if (!var4) {
                         var5 += 2;
                      }

                      var6++;
                      return var1[0] & var3 | (var2[0] << 1 | 1 | var2[1]);
                   }

                   void zzUse(int var1) {
                   }
                }
                """;
        List<int[]> all = List.of(new int[] {0, source.length()});
        String joined = SplitLocals.joined(source, all);
        check(joined != null && !joined.substring(0, joined.indexOf("zzSet")).contains("var4") && joined.contains("this.zzUse(var2);\n                  break;")
                && joined.contains("var2 = -1;\n                  break;\n            }\n            break;") && joined.contains("return var2;\n   }"),
                "a result local split in two around a switch is one again, the returns inside as breaks");
        String truth = TruthForms.constantFirst(source, all, 0);
        check(truth != null && truth.contains("if (false == var4) {") && TruthForms.constantFirst(source, all, 1) == null,
                "a negated test is a comparison with false in front");
        String chainedSource = source.replace("int var7 = 1;", "int var7;\n      int var8;\n      int var9;\n      var7 = 1;")
                .replace("      int var8 = 1;\n", "      var8 = 1;\n").replace("      int var9 = 1;\n", "      var9 = 1;\n");
        SourceForms.Touching at = new SourceForms.Touching();
        at.add(new int[] {chainedSource.indexOf("var8 = 1;"), chainedSource.indexOf("var8 = 1;") + 5});
        String chained = ChainForms.from(chainedSource, at);
        check(chained != null && chained.contains("var7 = 1;\n      var9 = var8 = 1;"),
                "a chained assignment starts at the place, not at the start of the run");
        String apart = ChainForms.apart(source, all);
        check(apart != null && apart.contains("var1[var3] = -1;\n      var2[var3] = -1;"),
                "a chained assignment to array elements is taken apart, the inner target first");
        SourceForms.Touching counted = new SourceForms.Touching();
        counted.add(new int[] {source.indexOf("var5 += 2;"), source.indexOf("var5 += 2;") + 5});
        String widened = CountedLocals.widen(source, counted);
        check(widened != null && widened.contains("int var5 = 0;") && widened.contains("char var6 = 'a';"),
                "only the local counted at the place is widened to int");
        String whole = GroupForms.ungroup(source, all, 0);
        String part = GroupForms.ungroup(source, all, 1);
        check(whole != null && whole.contains("var1[0] & var3 | var2[0] << 1 | 1 | var2[1];") && part != null
                && part.contains("var1[0] & var3 | (var2[0] << 1 | 1) | var2[1];") && GroupForms.ungroup(source, all, 2) == null,
                "a group at the end of a run of one operator is dropped or ends earlier");
        String dead = source.replace("var6++;", "var6++;\n      if (var4) {\n         return 0;\n\n         throw new AssertionError();\n      }");
        String alive = Unreachable.without(dead, java.util.Set.of(dead.indexOf("throw new AssertionError();")));
        check(alive != null && alive.contains("return 0;\n      }") && !alive.contains("AssertionError"),
                "a statement javac finds unreachable goes");
    }

    private static CompilePool.Outcome rejected(String code, String text, String at, String message) {
        CompilePool.Outcome outcome = new CompilePool.Outcome(false, 1, code, message);
        outcome.diagnostics.add(new String[] {code, Integer.toString(text.indexOf(at)), "-1", message});
        return outcome;
    }

    private static void storesAndDeclarations() {
        String source = """
                package zzdemo;
                import zz.one.ZzShake;
                import zz.two.ZzShake;
                public enum ZzBare {
                   private final int zzId = 0;

                   int zzPick(Object var1, int var2, String var3, ZzKind var4) {
                      int var5;
                      if ((var5 = var3.length()) != 0) {
                         var2++;
                      }
                      if (var2 > 0 && (var5 = var3.indexOf(46)) != 1 && var5 != 2) {
                         var2--;
                      }
                      while ((var5 = var3.charAt(var2)) <= 127) {
                         var2 += 2;
                      }
                      int var6 = var5 = var2 > 3 ? 1 : 2;
                      if (var1 != 0L) {
                         var2 = 1;
                      }
                      if (var2 == 7) {
                      }
                      var2++;
                      var5 = zzTwo(var2, var2 += 2);
                      switch (var4) {
                         case zz.one.ZzKind.ZZ_A:
                            var2 = 3;
                            break;
                         case ZZ_B:
                            var2 = 4;
                      }
                      var5 = var3.charAt(1);
                      zzTwo(var2, switch (var2) {
                         case 1 -> 5;
                         default -> 6;
                      });
                      zz.one.ZzShake var7 = (ZzBox<ZzBare>)var1;
                      return "a" + (char)var5 + (V)var3;
                   }
                }
                """;
        List<int[]> all = List.of(new int[] {0, source.length()});
        String enumerated = DeclarationMends.withoutConstants(source, source.indexOf("private final int zzId"));
        check(enumerated != null && enumerated.contains("public enum ZzBare {;\n"), "an enum without constants gets the semicolon in front of its members");
        String imported = DeclarationMends.withOneImport(source, source.indexOf("import zz.two.ZzShake;"), null);
        check(imported != null && imported.contains("import zz.two.ZzShake;") && !imported.contains("import zz.one.ZzShake;"),
                "of two imports of one simple name the one goes whose class the source names in full");
        String raw = DeclarationMends.withRawType(source, source.indexOf("ZzBare>)var1"));
        check(raw != null && raw.contains("= (ZzBox)var1;"), "a type argument outside its bound makes the type raw");
        String boxed = BoxedTests.boxed(source, rejected("compiler.err.operator.cant.be.applied.1", source, "var1 != 0L",
                "bad operand types for binary operator '!='\n  first type:  java.lang.Object\n  second type: long"));
        check(boxed != null && boxed.contains("if (var1 != Long.valueOf(0L)) {"), "an Object compared with a primitive is compared with its box");
        String labelled = CaseLabels.unqualified(source, rejected("compiler.err.enum.label.must.be.unqualified.enum", source, "zz.one.ZzKind.ZZ_A", ""));
        check(labelled != null && labelled.contains("case ZZ_A:"), "a qualified enum case label loses its qualifier");
        String uncast = UnknownCasts.without(source, rejected("compiler.err.cant.resolve.location", source, "V)var3",
                "cannot find symbol\n  symbol:   class V\n  location: class zzdemo.ZzBare"));
        check(uncast != null && uncast.contains("+ var3;"), "a cast to a class javac does not find goes");
        String apart = TestedStores.apart(source, all);
        check(apart != null && apart.contains("var5 = var3.length();\n      if (var5 != 0) {"), "a store in front of a test is a statement of its own");
        String nested = TestedStores.nested(source, all);
        check(nested != null && nested.contains("if (var2 > 0) {\n         var5 = var3.indexOf(46);\n         if (var5 != 1 && var5 != 2) {"),
                "a store behind the first test of a chain is made inside that test");
        String looped = TestedStores.looped(source, all);
        check(looped != null && looped.contains("while (true) {\n         var5 = var3.charAt(var2);\n         if (!(var5 <= 127)) {\n            break;\n         }"),
                "a store in a loop's test is made in the loop, which is left from inside");
        String uncopied = TestedStores.uncopied(source, all);
        check(uncopied != null && uncopied.contains("\n      var5 = var2 > 3 ? 1 : 2;\n"), "a copy that is never read is no local");
        String folded = StepForms.foldFirst(source, all);
        check(folded != null && folded.contains("var5 = zzTwo(++var2, var2 += 2);"), "a step moves into the first read of a statement that sets the counter again");
        String filled = StepForms.intoEmpty(source, all);
        check(filled != null && filled.contains("if (var2 == 7) {\n         var2++;\n      }"), "a step behind an empty branch is that branch");
        String hoisted = SwitchValues.hoisted(source, all);
        check(hoisted != null && hoisted.contains("var switched1 = switch (var2) {") && hoisted.contains("zzTwo(var2, switched1);"),
                "a switch among the arguments of a call is computed in front of the call");
        SourceForms.Touching cast = new SourceForms.Touching();
        cast.add(new int[] {source.indexOf("(char)var5"), source.indexOf("(char)var5") + 5});
        String split = LocalSplits.apart(source, cast, false);
        check(split != null && split.contains("char var5Split = var3.charAt(1);") && split.contains("(char)var5Split")
                && split.contains("var5 = zzTwo(var2, var2 += 2);"), "the last store into a local narrowed at the place declares a local of its own");
    }

    private static void memberOrder(Path temp) throws IOException {
        String original = """
                package zzdemo;
                public class ZzOrdered {
                   Runnable zzFirst() {
                      return new Runnable() {
                         public void run() {
                         }
                      };
                   }
                   static final Runnable ZZ_SECOND = new Runnable() {
                      public void run() {
                      }
                   };
                   static class ZzInner {
                      int zzKind(java.util.concurrent.TimeUnit var1) {
                         switch (var1) {
                            case DAYS:
                               return 1;
                            default:
                               return 0;
                         }
                      }
                   }
                   int zzState(Thread.State var1) {
                      switch (var1) {
                         case NEW:
                            return 1;
                         default:
                            return 0;
                      }
                   }
                }
                """;
        String decompiled = """
                package zzdemo;
                public class ZzOrdered {
                   static final Runnable ZZ_SECOND = new Runnable() {
                      public void run() {
                      }
                   };

                   Runnable zzFirst() {
                      return new Runnable() {
                         public void run() {
                         }
                      };
                   }

                   int zzState(Thread.State var1) {
                      switch (var1) {
                         case NEW:
                            return 1;
                         default:
                            return 0;
                      }
                   }

                   static class ZzInner {
                      int zzKind(java.util.concurrent.TimeUnit var1) {
                         switch (var1) {
                            case DAYS:
                               return 1;
                            default:
                               return 0;
                         }
                      }
                   }
                }
                """;
        Map<String, ClassNode> originals = new HashMap<>();
        compile(temp.resolve("member-order-src"), temp.resolve("member-order-classes"), Map.of("zzdemo/ZzOrdered.java", original))
                .forEach((name, bytes) -> originals.put(name, ClassDiff.read(bytes)));
        Map<String, byte[]> files = compile(temp.resolve("member-order-src2"), temp.resolve("member-order-classes2"),
                Map.of("zzdemo/ZzOrdered.java", decompiled));
        String numbered = MemberOrder.numbered(decompiled, originals, files);
        check(numbered != null && numbered.indexOf("zzFirst()") < numbered.indexOf("ZZ_SECOND") && numbered.indexOf("ZZ_SECOND") < numbered.indexOf("class ZzInner"),
                "a field with an anonymous class goes behind the method whose anonymous class the original numbers first");
        String mapped = MemberOrder.switchMaps(decompiled, originals, files);
        check(mapped != null && mapped.indexOf("class ZzInner") < mapped.indexOf("zzState") && mapped.indexOf("ZZ_SECOND") < mapped.indexOf("class ZzInner"),
                "a nested class goes in front of the method that switches on an enum the original switches on later");
        Map<String, byte[]> same = compile(temp.resolve("member-order-src3"), temp.resolve("member-order-classes3"),
                Map.of("zzdemo/ZzOrdered.java", original));
        check(MemberOrder.numbered(original, originals, same) == null && MemberOrder.switchMaps(original, originals, same) == null,
                "members in the original's order stay where they are");
    }

    private static void rawDiamonds() {
        String source = """
                package zzdemo;
                public class ZzBoxes<K, V> {
                   ZzBoxes<K, java.util.List<V>> zzWrap(ZzBoxes<K, V> var1) {
                      return new ZzBoxes<>(var1, new java.util.ArrayList<>());
                   }
                }
                """;
        CompilePool.Outcome outcome = new CompilePool.Outcome(false, 1, "compiler.err.cant.apply.diamond.1", "");
        outcome.diagnostics.add(new String[] {"compiler.err.cant.apply.diamond.1", String.valueOf(source.indexOf("new ZzBoxes")),
                String.valueOf(source.indexOf(";\n   }")), "cannot infer type arguments for zzdemo.ZzBoxes<>"});
        String bare = RawDiamonds.bare(source, outcome);
        check(bare != null && bare.contains("return new ZzBoxes(var1, new java.util.ArrayList<>());"),
                "a creation javac cannot infer the type arguments of is written without the diamond");
    }

    private static void branchForms() {
        String source = """
                class ZzBranch {
                  java.util.List<String> names;
                  void send(int code, String type, StringBuilder out) {
                    Runnable r = () -> {
                      if (code != 200) {
                        out.append(type);
                        return;
                      }
                      String read = type.trim();
                      out.append(read);
                    };
                    r.run();
                  }
                  String first(String text) {
                    for (String name : this.names) {
                      String found;
                      try {
                        found = name.concat(text);
                      } catch (RuntimeException e) {
                        continue;
                      } finally {
                        text.trim();
                      }
                      return found;
                    }
                    return null;
                  }
                  long drain(long read, long end, int[] a, int from, int n) {
                    do {
                      a[0]++;
                    } while (++read != end);
                    int t2 = from;
                    int t3 = from + (n << 1);
                    switch (n) {
                      case 2:
                        int at = from++;
                        a[n + at] += a[t2++];
                      case 1:
                        int next = from++;
                        a[n + next] += a[t3++];
                    }
                    float turn = (float)(n * (float) (Math.PI / 2));
                    return read + (long)turn;
                  }
                }
                """;
        SourceForms.Touching all = new SourceForms.Touching();
        all.add(new int[] {0, source.length()});
        String late = BranchForms.lateExit(source, all, 0);
        check(late != null && late.contains("if (!(code != 200)) {\n         String read = type.trim();")
                && late.contains("} else {\n        out.append(type);\n        return;\n      }"),
                "a lambda's early exit becomes the else branch");
        String returned = BranchForms.returnInTry(source, all, true);
        check(returned != null && returned.contains("return name.concat(text);") && !returned.contains("String found;")
                && !returned.contains("continue;") && !returned.contains("return found;"),
                "a value stored in a try block and returned behind it is returned inside");
        String counted = BranchForms.countInLoop(source, all);
        check(counted != null && counted.contains("a[0]++;\n      read++;\n    } while (read != end);"),
                "a counter raised in the test of a do loop is raised at the end of its body");
        String stored = StoreForms.assignInValues(source, all);
        check(stored != null && stored.contains("int t2;\n    int t3 = (t2 = from) + (n << 1);"),
                "a copy read again at the start of the next statement is stored there");
        String inlined = StoreForms.inlineCounted(source, all);
        check(inlined != null && inlined.contains("a[n + from++] += a[t2++];") && inlined.contains("a[n + from++] += a[t3++];") && !inlined.contains("int at"),
                "the old count of a counter is read inside the statement that uses it, in every case of the switch");
        String widened = ConstantForms.widened(source, all);
        check(widened != null && widened.contains("(float)(n * 1.5707963705062866);"), "a float spelled by a known constant is written as the double it holds");
        String referred = "class ZzRefer<K> {\n  Object get(K key) {\n    return key;\n  }\n  java.util.function.Function made() {\n"
                + "    return ((java.util.function.Function<Object, Object>) ((K)(this::get)));\n  }\n}\n";
        CompilePool.Outcome outcome = new CompilePool.Outcome(false, 1, "compiler.err.prob.found.req", "");
        outcome.diagnostics.add(new String[] {"compiler.err.prob.found.req", String.valueOf(referred.indexOf("this::get")),
                String.valueOf(referred.indexOf("this::get") + 9), "incompatible types: K is not a functional interface"});
        String retyped = ReferenceCasts.retyped(referred, outcome);
        check(retyped != null && retyped.contains("return ((java.util.function.Function<K, Object>) this::get);"),
                "a type variable a method reference was cast to goes into the type arguments of its interface");
    }

    private static void drawnInForms() {
        String source = """
                class ZzDrawn {
                  java.util.concurrent.locks.ReentrantLock lock;
                  void zzSend(String key, Object[] value, String[] cause, boolean[] kept) {
                    Runnable r = () -> {
                      if (key != null && value[0] != null) {
                        kept[0] = true;
                      } else {
                        cause[0] = key;
                      }
                    };
                    r.run();
                  }
                  Object zzSwap(Object node, boolean[] done) {
                    synchronized (node) {
                      if (done[0]) {
                        done[0] = false;
                        node.hashCode();
                        return node;
                      } else {
                        return node;
                      }
                    }
                  }
                  void zzLock(long wait) {
                    boolean interrupted = false;
                    while (true) {
                      try {
                        if (!this.lock.tryLock(wait, java.util.concurrent.TimeUnit.NANOSECONDS)) {
                          this.lock.lock();
                          return;
                        }
                      } catch (InterruptedException e) {
                        interrupted = true;
                        continue;
                      } finally {
                        if (interrupted) {
                          Thread.currentThread().interrupt();
                        }
                      }
                      return;
                    }
                  }
                }
                """;
        SourceForms.Touching all = new SourceForms.Touching();
        all.add(new int[] {0, source.length()});
        String swapped = BranchForms.swapped(source, all, 0);
        check(swapped != null && swapped.contains("if (!(key != null && value[0] != null)) {\n        cause[0] = key;\n      } else {\n        kept[0] = true;"),
                "the two branches of a choice in a lambda change places");
        check(BranchForms.swapped(source, all, 1) == null, "a choice outside a lambda keeps its branches");
        String after = MonitorForms.returnAfterChoice(source, all);
        check(after != null && after.contains("if (!(done[0])) {\n         return node;\n      }") && after.contains("node.hashCode();\n    }\n    return node;"),
                "a return drawn into both branches of a synchronized block's last choice is one early return and one behind the block");
        String around = FinallyForms.aroundLoop(source, all);
        check(around != null && around.contains("try {\n       while (true) {\n          try {")
                && around.contains("} catch (InterruptedException e) {\n           interrupted = true;\n          }\n       }\n    } finally {")
                && !around.contains("continue;"),
                "a finally block drawn into a retry loop stands around the loop");
        String expanded = """
                class ZzClosed {
                  int zzRead(java.io.File file) throws java.io.IOException {
                    java.io.InputStream in = new java.io.FileInputStream(file);

                    int first;
                    try {
                      in.mark(1);
                      first = in.read();
                    } catch (Throwable a) {
                      try {
                        in.close();
                      } catch (Throwable b) {
                        a.addSuppressed(b);
                      }

                      throw a;
                    }

                    in.close();
                    return first;
                  }
                }
                """;
        SourceForms.Touching whole = new SourceForms.Touching();
        whole.add(new int[] {0, expanded.length()});
        String closed = ResourceForms.closed(expanded, whole);
        check(closed != null && closed.contains("try (java.io.InputStream in = new java.io.FileInputStream(file)) {\n      in.mark(1);\n      return in.read();\n    }\n  }")
                && !closed.contains("addSuppressed") && !closed.contains("int first;"),
                "a try with a resource that a compiler wrote out around a returned value is written with the resource again");
    }

    private static void mendedCalls() {
        String source = """
                package zzdemo;
                public class ZzCalls<V> {
                   V zzPut(V var1, long var2) {
                      return this.zzPut((long)var1, var2);
                   }
                   Runnable zzShadow(final Runnable var1, String var2) {
                      return new Runnable() {
                         public void run() {
                            this.zzRun(var1);
                         }
                         void zzRun(Runnable var2x) {
                            java.util.function.Supplier<Runnable> var3 = () -> var2;
                         }
                      };
                   }
                   java.util.List<String> zzMake() {
                      return java.util.List.copyOf(new java.util.ArrayList());
                   }
                }
                """;
        CompilePool.Outcome outcome = new CompilePool.Outcome(false, 3, "compiler.err.prob.found.req", "");
        outcome.diagnostics.add(new String[] {"compiler.err.prob.found.req", String.valueOf(source.indexOf("(long)var1")),
                String.valueOf(source.indexOf(", var2);")), "incompatible types: long cannot be converted to V"});
        String plain = PrimitiveCasts.without(source, outcome);
        check(plain != null && plain.contains("return this.zzPut(var1, var2);"),
                "a primitive cast on a value javac wants a reference for goes");
        outcome.diagnostics.clear();
        outcome.diagnostics.add(new String[] {"compiler.err.prob.found.req", String.valueOf(source.indexOf("var2;")),
                String.valueOf(source.indexOf("var2;") + 4), "incompatible types: bad return type in lambda expression"});
        String renamed = Shadowed.renamed(source, outcome, text -> text.contains("() -> var2x;") ? 0 : 1);
        check(renamed != null && renamed.contains("var3 = () -> var2x;") && renamed.contains("this.zzRun(var1);"),
                "a use of the outer local in a lambda gets the name of the parameter that shadows it");
        check(Shadowed.renamed(source, outcome, text -> 1) == null, "a rename javac is no better off with is not made");
        outcome.diagnostics.clear();
        outcome.diagnostics.add(new String[] {"compiler.err.prob.found.req", String.valueOf(source.indexOf("java.util.List.copyOf")),
                String.valueOf(source.indexOf("copyOf") + 6), "incompatible types: cannot infer type-variable(s) E"});
        String diamond = LostDiamonds.inferred(source, outcome, text -> text.contains("ArrayList<>()") ? 0 : 1);
        check(diamond != null && diamond.contains("copyOf(new java.util.ArrayList<>());"),
                "a raw creation passed to a call javac cannot infer gets a diamond");
    }

    private static void mendedNames() {
        String source = """
                package zzdemo;
                public class ZzNames<R> {
                   interface ZzSink<A> {
                      void zzTake(A var1, String var2);
                   }
                   java.util.function.Function<String, ZzSink<R>> zzNested(String var1) {
                      return var2 -> {
                         StringBuilder var4 = new StringBuilder(var2);
                         java.util.function.Supplier<ZzSink<R>> var5 = () -> {
                            String var4x = var1 + var2;
                            return new ZzSink<R>() {
                               public void zzTake(Object var1, String var2x) {
                                  var4.concat(var2x);
                               }
                               public String toString() {
                                  return var4 + "";
                               }
                            };
                         };
                         return var5.get();
                      };
                   }
                   static Object zzLocal() {
                      class 1ZzHeld {
                         private _ZzHeld/* $VF was: 1ZzHeld */() {
                         }
                      }
                      return new 1ZzHeld();
                   }
                }
                """;
        java.util.Set<Integer> rows = java.util.Set.of((int) source.substring(0, source.indexOf("var4.concat")).chars().filter(c -> c == '\n').count());
        String captured = Shadowed.captured(source, rows, text -> text.contains("var4.concat") ? 1 : 0);
        check(captured != null && captured.contains("var4x.concat(var2x);") && captured.contains("return var4x + \"\";")
                        && captured.contains("StringBuilder var4 = new"),
                "an anonymous class written with the names of the outer lambda gets the inner lambda's");
        check(Shadowed.captured(source, rows, text -> 1) == null, "a rename of captured names javac is no better off with is not made");
        CompilePool.Outcome outcome = new CompilePool.Outcome(false, 1, "compiler.err.name.clash.same.erasure.no.override", "");
        outcome.diagnostics.add(new String[] {"compiler.err.name.clash.same.erasure.no.override", String.valueOf(source.indexOf("zzTake(Object")),
                String.valueOf(source.indexOf("zzTake(Object") + 6),
                "name clash: zzTake(java.lang.Object,java.lang.String) in <anonymous zzdemo.ZzNames$1> and zzTake(R,java.lang.String)"
                        + " in zzdemo.ZzNames.ZzSink have the same erasure, yet neither overrides the other"});
        String retyped = ErasedParameters.retyped(source, outcome, text -> text.contains("zzTake(Object") ? 1 : 0);
        check(retyped != null && retyped.contains("public void zzTake(R var1, String var2x) {") && retyped.contains("void zzTake(A var1, String var2);"),
                "a parameter written as the erasure gets the type the overridden method has there");
        String named = SourceRepair.withoutNumberedNames(source);
        check(named != null && named.contains("class ZzHeld {") && named.contains("private ZzHeld() {") && named.contains("return new ZzHeld();"),
                "a local class written under its numbered name gets its own");
        check(SourceRepair.withoutNumberedNames("class ZzPlain { int f = 1; }") == null, "a source without numbered names stays");
    }

    private static final String ANNOTATED_ORIGINAL = """
            package zzdemo;
            import java.util.List;
            import java.util.function.Supplier;
            public class ZzAnnotated {
               String @zzdemo.ZzMark [] names;
               List<@zzdemo.ZzMark String> lines;
               Supplier<@zzdemo.ZzMark String> first(String @zzdemo.ZzMark ... parts) {
                  return () -> parts[0];
               }
               int count(List<? extends @zzdemo.ZzMark Number> numbers, int @zzdemo.ZzMark [] @zzdemo.ZzMark [] grid) {
                  return numbers.size() + grid.length;
               }
               java.util.@zzdemo.ZzBoth List<String> both;
               java.lang.Thread.@zzdemo.ZzBoth State state(java.lang.@zzdemo.ZzBoth String name) {
                  return Thread.State.valueOf(name);
               }
               @ZzMade
               public ZzAnnotated() {
               }
            }
            """;

    private static void orphans(Path temp) throws IOException {
        Map<String, byte[]> whole = compile(temp.resolve("orphan-src"), temp.resolve("orphan-whole"), Map.of("zzdemo/ZzHome.java",
                "package zzdemo;\npublic @interface ZzHome {\n  String value();\n  @interface All {\n    ZzHome[] value();\n  }\n}\n"));
        Map<String, byte[]> alone = compile(temp.resolve("orphan-src"), temp.resolve("orphan-alone"), Map.of("zzdemo/ZzHome.java",
                "package zzdemo;\npublic @interface ZzHome {\n  String value();\n}\n"));
        Map<String, byte[]> mixed = new HashMap<>(alone);
        mixed.put("zzdemo/ZzHome$All", whole.get("zzdemo/ZzHome$All"));
        List<Orphans.Orphan> found = Orphans.find(mixed);
        check(Orphans.find(whole).isEmpty() && found.size() == 1 && found.get(0).name().equals("zzdemo/ZzHome$All")
                && found.get(0).outer().equals("zzdemo/ZzHome") && found.get(0).inner().equals("All"),
                "a member class its outer class has no entry for is found");
        String declared = Orphans.declared("package zzdemo;\n\npublic @interface ZzHome {\n   String value();\n}\n", "ZzHome",
                Map.of("All", "package zzdemo;\n\nimport java.lang.annotation.Documented;\n\npublic @interface ZzHome$All {\n"
                        + "   ZzHome[] value();\n}\n"), inner -> found.get(0).flags());
        check(declared != null && declared.contains("import java.lang.annotation.Documented;\n")
                && declared.contains("   public static @interface All {\n      ZzHome[] value();\n   }\n}"),
                "the member is declared at the end of the outer class under its own name");
        Map<String, byte[]> again = declared == null ? Map.of()
                : compile(temp.resolve("orphan-src2"), temp.resolve("orphan-again"), Map.of("zzdemo/ZzHome.java", declared));
        ClassDiff.Result same = again.containsKey("zzdemo/ZzHome$All") ? ClassDiff.compare(
                Map.of("zzdemo/ZzHome$All", ClassDiff.read(whole.get("zzdemo/ZzHome$All"))),
                Map.of("zzdemo/ZzHome$All", ClassDiff.read(again.get("zzdemo/ZzHome$All"))), new ClassDiff.Rules()) : null;
        check(same != null && same.matches(), "the member compiled from that source is the class the outer class did not know");
        String lowered = new InferredTypes(List.of()).withoutDiamonds("import java.util.*;\nclass ZzOld<K> {\n"
                + "  Map<K, List<String>> made = new HashMap<>();\n  List<K> keys() {\n    return new ArrayList<>(this.made.keySet());\n  }\n}\n");
        check(lowered != null && lowered.replace(" ", "").contains("newHashMap<K,java.util.List<java.lang.String>>()")
                && lowered.replace(" ", "").contains("newArrayList<K>(this.made.keySet())"),
                "a diamond is written out with the type arguments javac infers");
        String kept = "package zzdemo;\npublic class ZzDead {\n  int gap;\n  int pick(int at, int delta) {\n    int next = delta;\n"
                + "    if (at == 0) {\n      next = delta - this.gap;\n    } else {\n      if (at != 1) {\n        return 0;\n      }\n"
                + "      next = delta + this.gap;\n    }\n    return next;\n  }\n}\n";
        String lost = kept.replace("int next = delta;", "int next;");
        Map<String, byte[]> first = compile(temp.resolve("dead-src"), temp.resolve("dead-kept"), Map.of("zzdemo/ZzDead.java", kept));
        Map<String, byte[]> second = compile(temp.resolve("dead-src2"), temp.resolve("dead-lost"), Map.of("zzdemo/ZzDead.java", lost));
        Map<String, ClassNode> originals = Map.of("zzdemo/ZzDead", ClassDiff.read(first.get("zzdemo/ZzDead")));
        ClassDiff.Result parted = ClassDiff.compare(originals, Map.of("zzdemo/ZzDead", ClassDiff.read(second.get("zzdemo/ZzDead"))),
                new ClassDiff.Rules());
        SourceForms.Touching place = new SourceForms.Touching();
        place.add(new int[] {lost.indexOf("    if (at == 0)"), lost.indexOf("\n", lost.indexOf("    if (at == 0)"))});
        check(!parted.matches() && kept.equals(DeadStores.set(lost, place, originals, parted)),
                "a first value the original stores and never reads is written back");
        place.clear();
        place.add(new int[] {kept.indexOf("    int next"), kept.indexOf("\n", kept.indexOf("    int next"))});
        check(lost.equals(DeadStores.unset(kept, place)), "a first value can be left out at the place where the codes part");
        String once = "class ZzPool {\n  byte size;\n  void add(ZzPool other) {\n    other.size = this.size++;\n  }\n}\n";
        place.clear();
        place.add(new int[] {once.indexOf("    other.size"), once.indexOf("\n", once.indexOf("    other.size"))});
        String twice = DeadStores.splitAssigned(once, place);
        check(twice != null && twice.contains("    other.size = this.size;\n    this.size++;\n"),
                "a counted value that is assigned is read once for the assignment and once for the count");
    }

    private static void lostAnnotations(Path temp) throws IOException {
        Map<String, String> marks = Map.of(
                "zzdemo/ZzMark.java", """
                        package zzdemo;
                        @java.lang.annotation.Target(java.lang.annotation.ElementType.TYPE_USE)
                        public @interface ZzMark {
                        }
                        """,
                "zzdemo/ZzBoth.java", """
                        package zzdemo;
                        import java.lang.annotation.ElementType;
                        @java.lang.annotation.Target({ElementType.TYPE_USE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
                        public @interface ZzBoth {
                        }
                        """,
                "zzdemo/ZzMade.java", """
                        package zzdemo;
                        @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.CLASS)
                        public @interface ZzMade {
                        }
                        """);
        String decompiled = ANNOTATED_ORIGINAL.replace("@zzdemo.ZzMark ", "")
                .replace("java.util.@zzdemo.ZzBoth List<String> both", "@ZzBoth\n   List<String> both")
                .replace("java.lang.Thread.@zzdemo.ZzBoth State", "Thread.State")
                .replace("java.lang.@zzdemo.ZzBoth String name", "@ZzBoth String name")
                .replace("   @ZzMade\n   public ZzAnnotated() {\n   }\n", "");
        Map<String, String> first = new HashMap<>(marks);
        first.put("zzdemo/ZzAnnotated.java", ANNOTATED_ORIGINAL);
        Map<String, String> second = new HashMap<>(marks);
        second.put("zzdemo/ZzAnnotated.java", decompiled);
        ClassNode original = ClassDiff.read(compile(temp.resolve("marks-a-src"), temp.resolve("marks-a"), first).get("zzdemo/ZzAnnotated"));
        ClassNode stripped = ClassDiff.read(compile(temp.resolve("marks-b-src"), temp.resolve("marks-b"), second).get("zzdemo/ZzAnnotated"));
        check(!ClassDiff.compare(Map.of(original.name, original), Map.of(stripped.name, stripped)).matches(),
                "a class that lost annotations inside its types is reported");
        String mended = LostAnnotations.refine(decompiled, Map.of(original.name, original), Map.of(stripped.name, stripped));
        boolean placed = mended != null;
        if (placed) {
            Map<String, String> third = new HashMap<>(marks);
            third.put("zzdemo/ZzAnnotated.java", mended);
            ClassNode rebuilt = ClassDiff.read(compile(temp.resolve("marks-c-src"), temp.resolve("marks-c"), third).get("zzdemo/ZzAnnotated"));
            ClassDiff.Result result = ClassDiff.compare(Map.of(original.name, original), Map.of(rebuilt.name, rebuilt));
            placed = result.matches();
            if (!placed) {
                System.out.println("          " + result.diffs);
            }
        }
        check(placed, "annotations inside types and on an empty constructor are written back");
        if (!placed) {
            System.out.println("          " + String.valueOf(mended).replace("\n", "\n          "));
        }
    }

    private static void lambdaCasts(Path temp) throws IOException {
        ClassNode original = ClassDiff.read(compile(temp.resolve("lambda-a-src"), temp.resolve("lambda-a"),
                Map.of("zzdemo/ZzLambda.java", LAMBDA_ORIGINAL)).get("zzdemo/ZzLambda"));
        List<String[]> complaints = new ArrayList<>();
        for (String where : List.of("e.getKey", "s.concat", "s.trim", "String::length")) {
            int at = LAMBDA_DECOMPILED.indexOf(where);
            complaints.add(new String[] {"compiler.err.cant.resolve.location.args", String.valueOf(at), String.valueOf(at + 1), ""});
        }
        try (Hierarchy hierarchy = new Hierarchy(name -> null, List.of())) {
            String mended = new LambdaCasts(hierarchy::libraryClass)
                    .apply(LAMBDA_DECOMPILED, "zzdemo/ZzLambda", complaints, Map.of(original.name, original));
            boolean typed = mended != null && mended.contains("((Function<Map.Entry, String>) e ->")
                    && mended.contains("((UnaryOperator<String>) s ->") && mended.contains("((Supplier<String>) () ->")
                    && mended.contains("((Function<String, Integer>) String::length)") && mended.contains("made = () ->");
            check(typed, "lambdas javac complained in are cast to the type the class file gives them");
            if (typed) {
                ClassNode rebuilt = ClassDiff.read(compile(temp.resolve("lambda-b-src"), temp.resolve("lambda-b"),
                        Map.of("zzdemo/ZzLambda.java", mended)).get("zzdemo/ZzLambda"));
                ClassDiff.Result result = ClassDiff.compare(Map.of(original.name, original), Map.of(rebuilt.name, rebuilt));
                check(result.matches(), "the casts add no instruction: the class compares equal"
                        + (result.matches() ? "" : ", got " + result.diffs));
            } else {
                System.out.println("          " + String.valueOf(mended).replace("\n", "\n          "));
            }
        }
    }

    /** The class with a single one of its methods, so that each method is judged on its own. */
    private static byte[] writeOnly(ClassNode node, String method) {
        org.objectweb.asm.ClassWriter writer = new org.objectweb.asm.ClassWriter(0);
        node.accept(new ClassVisitor(Opcodes.ASM9, writer) {
            @Override public MethodVisitor visitMethod(int access, String name, String desc, String signature, String[] exceptions) {
                return name.equals(method) ? super.visitMethod(access, name, desc, signature, exceptions) : null;
            }
        });
        return writer.toByteArray();
    }

    private static void comparisonCatchesChanges(Map<String, byte[]> clean) {
        String name = "zzdemo/ZzRegistry";
        Map<String, ClassNode> original = new HashMap<>();
        for (Map.Entry<String, byte[]> e : clean.entrySet()) {
            if (e.getKey().equals(name) || e.getKey().startsWith(name + "$")) {
                original.put(e.getKey(), ClassDiff.read(e.getValue()));
            }
        }
        Map<String, ClassNode> same = new HashMap<>();
        Map<String, ClassNode> constantChanged = new HashMap<>();
        Map<String, ClassNode> lambdaRenamed = new HashMap<>();
        Map<String, ClassNode> methodRemoved = new HashMap<>();
        for (Map.Entry<String, byte[]> e : clean.entrySet()) {
            if (!original.containsKey(e.getKey())) {
                continue;
            }
            same.put(e.getKey(), ClassDiff.read(e.getValue()));
            ClassNode changed = ClassDiff.read(e.getValue());
            ClassNode renamed = ClassDiff.read(e.getValue());
            ClassNode removed = ClassDiff.read(e.getValue());
            if (e.getKey().equals(name)) {
                for (MethodNode m : changed.methods) {
                    for (AbstractInsnNode insn : m.instructions) {
                        if (insn instanceof LdcInsnNode ldc && ldc.cst.equals("weatherMode")) {
                            ldc.cst = "weatherMode2";
                        }
                    }
                }
                String lambda = null;
                for (MethodNode m : renamed.methods) {
                    if (m.name.startsWith("lambda$")) {
                        lambda = m.name;
                        m.name = "renamedLambda";
                    }
                }
                for (MethodNode m : renamed.methods) {
                    for (AbstractInsnNode insn : m.instructions) {
                        if (insn instanceof InvokeDynamicInsnNode indy) {
                            for (int i = 0; i < indy.bsmArgs.length; i++) {
                                if (indy.bsmArgs[i] instanceof org.objectweb.asm.Handle h && h.getName().equals(lambda)) {
                                    indy.bsmArgs[i] = new org.objectweb.asm.Handle(h.getTag(), h.getOwner(), "renamedLambda", h.getDesc(), h.isInterface());
                                }
                            }
                        }
                    }
                }
                removed.methods.removeIf(m -> m.name.equals("zzTotal"));
            }
            constantChanged.put(e.getKey(), changed);
            lambdaRenamed.put(e.getKey(), renamed);
            methodRemoved.put(e.getKey(), removed);
        }
        ClassDiff.Result identical = ClassDiff.compare(original, same);
        check(identical.matches() && identical.tolerated.isEmpty(), "a class equals itself with no allowances");
        check(!ClassDiff.compare(original, constantChanged).matches(), "a changed string constant is reported");
        check(!ClassDiff.compare(original, methodRemoved).matches(), "a removed method is reported");
        ClassDiff.Result lambda = ClassDiff.compare(original, lambdaRenamed);
        check(lambda.matches() && lambda.tolerated.contains(ClassDiff.SYNTHETIC_NAMES),
                "a differently named lambda body matches and is listed as an allowance");
        Map<String, ClassNode> missingInner = new HashMap<>(same);
        missingInner.remove(name + "$ZzStats");
        check(!ClassDiff.compare(original, missingInner).matches(), "a missing nested class is reported");
    }
}
