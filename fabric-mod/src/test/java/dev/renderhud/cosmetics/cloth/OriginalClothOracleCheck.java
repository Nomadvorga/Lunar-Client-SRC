package dev.renderhud.cosmetics.cloth;

import com.google.common.util.concurrent.AtomicDouble;
import com.google.gson.JsonObject;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.jar.JarFile;
import org.joml.Vector3f;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;

/** Executes original solver bytecode with a controlled clock and no game or daemon thread. */
public final class OriginalClothOracleCheck {
    private static final String ROOT = "com/moonsworth/lunar/client/";
    private static final String BASE = ROOT + "CCIHRCIHIIRIRCCRORROORHRRRICCC/"
            + "OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/";
    private static final String SOLVER = BASE + "CIOOHHCHIIHOOIIRRIIHHRCOICOIOC";
    private static final String PARTICLE = BASE + "OOCOIOIHCHOOHHROIHHRIRHIOCCOHO";
    private static final String CONSTRAINT = BASE + "CRRRHIIOROHIIOHRHHHRHOHIHCROHC";
    private static final String RENDERER = BASE + "ICOIIRIRRICCHHCCHRIHCHIROCOOHO";
    private static final String SETTINGS = ROOT + "ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC";
    private static final String MAP = ROOT + "util/COCOIIIHIRCIHIRRROHHRIRIHHOOCR";
    private static final String SELF = OriginalClothOracleCheck.class.getName().replace('.', '/');
    private static final String GEOMETRY = SELF + "$OriginalGeometry";
    private static final Set<String> FACES = Set.of("OOCOIOIHCHOOHHROIHHRIRHIOCCOHO",
            "CIOOHHCHIIHOOIIRRIIHHRCOICOIOC", "CRRRHIIOROHIIOHRHHHRHOHIHCROHC",
            "CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC", "ICOIIRIRRICCHHCCHRIHCHIROCOOHO", "HRIIORRRCCIIHRRIOHOHHIHROCIOHI");
    private static long clock;
    private static int assertions;
    private static int singularNormals;

    public static long now() { return clock; }

    public static void main(String[] args) throws Exception {
        if (args.length != 1) throw new IllegalArgumentException("Pass lunar-original.jar");
        require(!org.joml.Options.USE_MATH_FMA, "oracle requires default non-FMA JOML");
        try (JarFile jar = new JarFile(Path.of(args[0]).toFile())) {
            Loader loader = new Loader(jar);
            Class<?> originalSolver = loader.loadClass(SOLVER.replace('/', '.'));
            for (int scenario = 0; scenario < 5; scenario++) trajectory(originalSolver, loader, scenario);
            settings(loader);
        }
        System.out.println("OriginalClothOracleCheck passed " + assertions
                + " assertions; documented singular mesh normals: " + singularNormals);
    }

    private static void trajectory(Class<?> type, Loader loader, int scenario) throws Exception {
        clock = scenario == 4 ? 179_950 : 0;
        Object original = type.getConstructor().newInstance();
        ClothCloakSimulation port = new ClothCloakSimulation(clock);
        require(((List<?>) type.getMethod("OIIHRHHCHROCOORRCIHIIOOOIOOCHO").invoke(original)).size()
                == port.constraintCount(), "constraint count");
        compare(original, port.snapshot());
        mesh(loader, original, port.snapshot());
        Method update = type.getMethod("IIIRIORIRHIRCOICHRHOCHHICOCCCO");
        for (int step = 0; step < 160; step++) {
            clock += scenario == 4 ? 17 : 10;
            boolean crouch = scenario == 2 && step >= 20 && step < 100;
            float x = scenario == 1 ? 0.24f : scenario == 3 ? 80 : 0;
            float y = scenario == 3 ? -30 : 0;
            float z = scenario == 1 ? -0.12f : scenario == 3 ? 50 : 0;
            motion(type, original, new ClothCloakSimulation.Motion(x, y, z, crouch), port);
            update.invoke(original);
            require(port.update(clock), "step runs");
            compare(original, port.snapshot());
            if (step == 0 || step == 21 || step == 159) mesh(loader, original, port.snapshot());
        }
        clock += 9;
        update.invoke(original);
        require(!port.update(clock), "subinterval skipped");
        compare(original, port.snapshot());
        clock += 6_000;
        update.invoke(original);
        require(!port.update(clock), "inactive skipped");
        compare(original, port.snapshot());
        motion(type, original, new ClothCloakSimulation.Motion(0.1f, 0, 0, false), port);
        update.invoke(original);
        require(port.update(clock), "reactivation");
        compare(original, port.snapshot());
    }

    private static void motion(Class<?> type, Object original, ClothCloakSimulation.Motion motion,
                               ClothCloakSimulation port) throws Exception {
        ((AtomicDouble) type.getMethod("ROCCRRIHOOIHICOHROIIORCHIIROHI").invoke(original)).set(motion.x());
        ((AtomicDouble) type.getMethod("CRIORCIHHCIROHCIOHROIRHIRCCCOI").invoke(original)).set(motion.y());
        ((AtomicDouble) type.getMethod("RCIHOCHRRHIIHICOOOICIRRHROCROO").invoke(original)).set(motion.z());
        ((AtomicBoolean) type.getMethod("OIIRIROCIOCCCHOIHOOIOCCHHOOHIR").invoke(original)).set(motion.crouching());
        type.getMethod("RRHIROCICOCCHRIIOHHIIIOIHIRRHC", long.class).invoke(original, clock);
        port.setMotion(clock, motion);
    }

    private static void compare(Object original, ClothCloakSimulation.Snapshot port) throws Exception {
        Object[][] grid = (Object[][]) original.getClass().getMethod("OOHHOCHHHRRHCRCROIHRRHRIIHCIOO").invoke(original);
        require((long) original.getClass().getMethod("CICIOCIRORIHHOCCOIHRRCOORIRHRR").invoke(original)
                == port.lastUpdateMillis(), "update clock");
        for (int column = 0; column < 5; column++) {
            for (int row = 0; row < 8; row++) {
                Object p = grid[column][row];
                var actual = port.particle(column, row);
                vector((Vector3f) p.getClass().getMethod("OHHCIIHCOHRIOHCIICOHOOORIRCRRH").invoke(p), actual.position());
                vector((Vector3f) p.getClass().getMethod("HHIIICCICOHHIOROHORROOORHIHCCC").invoke(p), actual.previousPosition());
                vector((Vector3f) p.getClass().getMethod("OCRIOHCHHRRRCCCROORRCOCHOCOCIH").invoke(p), actual.normal());
                require((boolean) p.getClass().getMethod("IOHICROCCIOCIHOOOOCRIIOOOCICRR").invoke(p) == actual.locked(), "lock");
            }
        }
    }

    private static void mesh(Loader loader, Object solver, ClothCloakSimulation.Snapshot port) throws Exception {
        Class<?> geometry = loader.loadClass(GEOMETRY.replace('/', '.'));
        String[] names = {"OOCOIOIHCHOOHHROIHHRIRHIOCCOHO", "CIOOHHCHIIHOOIIRRIIHHRCOICOIOC",
                "CRRRHIIOROHIIOHRHHHRHOHIHCROHC", "CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC",
                "ICOIIRIRRICCHHCCHRIHCHIROCOOHO", "HRIIORRRCCIIHRRIOHOHHIHROCIOHI"};
        for (var layout : ClothCloakMesh.Layout.values()) {
            float unitU = layout == ClothCloakMesh.Layout.COMPACT_22_17 ? 1f / 22 : 1f / 64;
            float unitV = layout == ClothCloakMesh.Layout.COMPACT_22_17 ? 1f / 17 : 1f / 32;
            // Literal endpoints match original renderer constants, including their float rounding.
            Uv[] sections = layout == ClothCloakMesh.Layout.COMPACT_22_17
                    ? new Uv[]{new Uv(0.045454547f, 0.5f, unitV, 1), new Uv(1, 0.54545456f, unitV, 1),
                    new Uv(0, unitU, unitV, 1), new Uv(0.5f, 0.54545456f, unitV, 1),
                    new Uv(0.5f, 0.95454544f, 0, unitV), new Uv(unitU, 0.5f, 0, unitV)}
                    : new Uv[]{new Uv(unitU, 0.171875f, unitV, 0.53125f), new Uv(0.34375f, 0.1875f, unitV, 0.53125f),
                    new Uv(0, unitU, unitV, 0.53125f), new Uv(0.171875f, 0.1875f, unitV, 0.53125f),
                    new Uv(0.171875f, 0.328125f, 0, unitV), new Uv(unitU, 0.171875f, 0, unitV)};
            Recorder recorder = new Recorder();
            for (int face = 0; face < names.length; face++) {
                Method method = geometry.getMethod(names[face], solver.getClass(), Uv.class, Recorder.class);
                method.invoke(null, solver, sections[face], recorder);
            }
            List<ClothCloakMesh.Vertex> expected = recorder.vertices;
            List<ClothCloakMesh.Vertex> actual = ClothCloakMesh.build(port, layout).stream()
                    .flatMap(strip -> strip.vertices().stream()).toList();
            require(expected.size() == actual.size(), "vertex count");
            for (int i = 0; i < expected.size(); i++) {
                var a = expected.get(i); var b = actual.get(i);
                vector(a.position(), b.position());
                exact(a.u(), b.u()); exact(a.v(), b.v());
                if (Float.isFinite(a.normal().x())) vector(a.normal(), b.normal());
                else {
                    singularNormals++;
                    require(Float.isFinite(b.normal().x()) && Float.isFinite(b.normal().y())
                            && Float.isFinite(b.normal().z()), "documented singular normal fallback");
                }
            }
        }
    }

    private static void settings(Loader loader) throws Exception {
        Object original = loader.loadClass(SETTINGS.replace('/', '.')).getConstructor().newInstance();
        JsonObject input = new JsonObject();
        String[] overlay = {"showHatsOverHelmet", "showOverChestplate", "showOverLeggings", "showOverBoots", "showHatsOverSkinlayer"};
        for (String key : overlay) input.addProperty(key, false);
        input.addProperty("clothCloak", true); input.addProperty("flipShoulder", true);
        input.addProperty("hatHeightOffset", 1.25f);
        original.getClass().getMethod("CIOOHHCHIIHOOIIRRIIHHRCOICOIOC", JsonObject.class).invoke(original, input);
        JsonObject output = input.deepCopy();
        original.getClass().getMethod("OOCOIOIHCHOOHHROIHHRIRHIOCCOHO", JsonObject.class).invoke(original, output);
        for (String key : overlay) require(output.get(key).getAsBoolean(), "original inverted serializer: " + key);
        var port = CosmeticRenderSettings.fromMetadata(input);
        require(!port.showHatsOverHelmet() && !port.showOverChestplate() && !port.showOverLeggings()
                && !port.showOverBoots() && !port.showHatsOverSkinlayer(), "local metadata retains false");
    }

    private static void vector(Vector3f a, ClothCloakSimulation.Vec3 b) {
        exact(a.x, b.x()); exact(a.y, b.y()); exact(a.z, b.z());
    }
    private static void vector(ClothCloakSimulation.Vec3 a, ClothCloakSimulation.Vec3 b) {
        exact(a.x(), b.x()); exact(a.y(), b.y()); exact(a.z(), b.z());
    }
    private static void exact(float a, float b) {
        require(Float.floatToIntBits(a) == Float.floatToIntBits(b), "float at " + clock + ": " + a + " != " + b);
    }
    private static void require(boolean condition, String message) {
        assertions++;
        if (!condition) throw new AssertionError(message);
    }

    public static final class Uv {
        public final float RROCHHCOIHCCHCCIIHCIOROCROHHRO, CORCOCCRHOIROORHHICIRHCIIHHRII;
        public final float CIHOCRRRICIRHHCRCCIRIRICCORHHH, IIRCRORHOIHROCORHIHOIRIOOIRCRH;
        Uv(float a, float b, float c, float d) {
            RROCHHCOIHCCHCCIIHCIOROCROHHRO = a; CORCOCCRHOIROORHHICIRHCIIHHRII = b;
            CIHOCRRRICIRHHCRCCIRIRICCORHHH = c; IIRCRORHOIHROCORHIHOIRIOOIRCRH = d;
        }
    }

    public static final class Recorder {
        final List<ClothCloakMesh.Vertex> vertices = new ArrayList<>();
        public void CHOHHIIOOCRIOOOOIICHHOOOHCCIRR() {}
        public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Vector3f p, float u, float v, Vector3f n) {
            vertices.add(new ClothCloakMesh.Vertex(new ClothCloakSimulation.Vec3(p.x, p.y, p.z), u, v,
                    new ClothCloakSimulation.Vec3(n.x, n.y, n.z)));
        }
    }

    private static final class Loader extends ClassLoader {
        private final JarFile jar;
        Loader(JarFile jar) { super(OriginalClothOracleCheck.class.getClassLoader()); this.jar = jar; }
        @Override protected Class<?> findClass(String binary) throws ClassNotFoundException {
            String name = binary.replace('.', '/');
            try {
                byte[] bytes;
                if (name.equals(GEOMETRY)) bytes = geometry();
                else {
                    if (!Set.of(SOLVER, PARTICLE, CONSTRAINT, SETTINGS).contains(name)) throw new ClassNotFoundException(binary);
                    try (var stream = jar.getInputStream(jar.getJarEntry(name + ".class"))) { bytes = stream.readAllBytes(); }
                    if (name.equals(SOLVER)) bytes = solver(bytes);
                }
                return defineClass(binary, bytes, 0, bytes.length);
            } catch (java.io.IOException e) { throw new ClassNotFoundException(binary, e); }
        }

        private byte[] solver(byte[] bytes) {
            ClassWriter out = new ClassWriter(ClassWriter.COMPUTE_MAXS);
            new ClassReader(bytes).accept(new ClassVisitor(Opcodes.ASM9, out) {
                @Override public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String[] exceptions) {
                    if (name.equals("<clinit>")) return null;
                    MethodVisitor target = super.visitMethod(access, name, descriptor, signature, exceptions);
                    return new MethodVisitor(Opcodes.ASM9, target) {
                        @Override public void visitMethodInsn(int op, String owner, String method, String desc, boolean itf) {
                            if (method.equals("RRIRCRRRHHHIICOCHRICIICRRRIHII")) return;
                            if (method.equals("bridge$getSystemTime")) {
                                super.visitMethodInsn(Opcodes.INVOKESTATIC, SELF, "now", "()J", false);
                            } else super.visitMethodInsn(op, owner, method, desc, itf);
                        }
                    };
                }
                @Override public void visitEnd() {
                    MethodVisitor init = super.visitMethod(Opcodes.ACC_STATIC, "<clinit>", "()V", null, null);
                    init.visitCode();
                    init.visitLdcInsn(5_000L); init.visitFieldInsn(Opcodes.PUTSTATIC, SOLVER, "OOHOIIRRHCCRHHORIICHIHROHRIHOH", "J");
                    init.visitLdcInsn(10L); init.visitFieldInsn(Opcodes.PUTSTATIC, SOLVER, "IIHCIRRCRIIHIIOOCOHCCOHICCOROH", "J");
                    init.visitInsn(Opcodes.RETURN); init.visitMaxs(2, 0); init.visitEnd();
                    super.visitEnd();
                }
            }, 0);
            return out.toByteArray();
        }

        private byte[] geometry() throws java.io.IOException {
            ClassWriter out = new ClassWriter(ClassWriter.COMPUTE_MAXS);
            out.visit(Opcodes.V17, Opcodes.ACC_PUBLIC, GEOMETRY, null, "java/lang/Object", null);
            try (var stream = jar.getInputStream(jar.getJarEntry(RENDERER + ".class"))) {
                new ClassReader(stream.readAllBytes()).accept(new ClassVisitor(Opcodes.ASM9) {
                    @Override public MethodVisitor visitMethod(int access, String name, String desc, String sig, String[] exceptions) {
                        if ((access & Opcodes.ACC_STATIC) == 0 || !FACES.contains(name) || !desc.startsWith("(L" + SOLVER + ";")) return null;
                        MethodVisitor target = out.visitMethod(Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC, name, remap(desc), null, null);
                        return new MethodVisitor(Opcodes.ASM9, target) {
                            @Override public void visitFieldInsn(int op, String owner, String field, String descriptor) {
                                super.visitFieldInsn(op, remap(owner), field, remap(descriptor));
                            }
                            @Override public void visitMethodInsn(int op, String owner, String method, String descriptor, boolean itf) {
                                super.visitMethodInsn(op, owner.equals(MAP) ? GEOMETRY : remap(owner), method, remap(descriptor), itf);
                            }
                            @Override public void visitFrame(int type, int localCount, Object[] locals, int stackCount, Object[] stack) {
                                super.visitFrame(type, localCount, mapped(locals), stackCount, mapped(stack));
                            }
                        };
                    }
                }, 0);
            }
            // Copy the original interpolation arithmetic as well.
            try (var stream = jar.getInputStream(jar.getJarEntry(MAP + ".class"))) {
                new ClassReader(stream.readAllBytes()).accept(new ClassVisitor(Opcodes.ASM9) {
                    @Override public MethodVisitor visitMethod(int a, String n, String d, String s, String[] e) {
                        return n.equals("OOCOIOIHCHOOHHROIHHRIRHIOCCOHO") && d.equals("(FFFFF)F")
                                ? out.visitMethod(Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC, n, d, null, null) : null;
                    }
                }, 0);
            }
            out.visitEnd();
            return out.toByteArray();
        }
        private static String remap(String s) {
            return s.replace(RENDERER + "$CRRRHIIOROHIIOHRHHHRHOHIHCROHC", SELF + "$Uv")
                    .replace(RENDERER + "$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO", SELF + "$Recorder");
        }
        private static Object[] mapped(Object[] source) {
            if (source == null) return null;
            Object[] result = source.clone();
            for (int i = 0; i < result.length; i++) if (result[i] instanceof String s) result[i] = remap(s);
            return result;
        }
    }
}
