package lunardeobf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Handle;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.InvokeDynamicInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

/**
 * Copies of library classes with the members the JAR uses of them but the library release on the
 * classpath no longer has, such as a method a later release removed. A source that calls one
 * cannot be compiled without it; the copy goes in front of the library, and all that reaches the
 * compared classes of it is the name and descriptor the original already uses.
 */
final class LibraryMembers {
    private LibraryMembers() {
    }

    /** A member as the JAR uses it: "name desc" of a method, "name:desc" of a field. */
    private record Use(String owner, String member, boolean isStatic) {
    }

    /**
     * @param libraries the classpath besides the JAR, in its order
     * @return how many classes were written into {@code jar}
     */
    static int write(JarIndex index, Mapping mapping, List<Path> libraries, Path jar) throws IOException {
        Map<Use, Boolean> uses = new ConcurrentHashMap<>();
        index.classes.keySet().parallelStream().forEach(name -> scan(index, index.bytes(name), uses));
        Map<String, Path> homes = new HashMap<>();
        for (Path library : libraries) {
            try (ZipFile zip = new ZipFile(library.toFile())) {
                for (java.util.Enumeration<? extends ZipEntry> e = zip.entries(); e.hasMoreElements();) {
                    String entry = e.nextElement().getName();
                    if (entry.endsWith(".class")) {
                        homes.putIfAbsent(entry.substring(0, entry.length() - 6), library);
                    }
                }
            } catch (IOException | RuntimeException e) {
                continue;
            }
        }
        Map<String, ClassNode> loaded = new HashMap<>();
        Map<String, ClassNode> patched = new TreeMap<>();
        List<Use> sorted = new java.util.ArrayList<>(uses.keySet());
        sorted.sort(java.util.Comparator.comparing(Use::owner).thenComparing(Use::member).thenComparing(Use::isStatic));
        for (Use use : sorted) {
            if (!homes.containsKey(use.owner()) || declares(use.owner(), use.member(), index, homes, loaded, 0)) {
                continue;
            }
            ClassNode node = patched.get(use.owner());
            if (node == null) {
                node = new ClassNode();
                new ClassReader(bytes(use.owner(), index, homes)).accept(node, 0);
                patched.put(use.owner(), node);
            }
            add(node, use);
        }
        bodies(index, homes, loaded, patched);
        Map<String, byte[]> classes = new TreeMap<>();
        for (Map.Entry<String, ClassNode> e : patched.entrySet()) {
            ClassWriter writer = new ClassWriter(0);
            e.getValue().accept(writer);
            classes.put(mapping.mapClass(e.getKey()), JarRemapper.remapClass(writer.toByteArray(), mapping, false));
        }
        JarRemapper.writeJar(classes, jar);
        return classes.size();
    }

    private static void scan(JarIndex index, byte[] bytes, Map<Use, Boolean> uses) {
        ClassNode node = new ClassNode();
        new ClassReader(bytes).accept(node, ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
        for (MethodNode method : node.methods) {
            for (AbstractInsnNode insn : method.instructions) {
                if (insn instanceof MethodInsnNode call) {
                    use(index, uses, call.owner, call.name + " " + call.desc, call.getOpcode() == Opcodes.INVOKESTATIC);
                } else if (insn instanceof FieldInsnNode access) {
                    use(index, uses, access.owner, access.name + ":" + access.desc,
                            access.getOpcode() == Opcodes.GETSTATIC || access.getOpcode() == Opcodes.PUTSTATIC);
                } else if (insn instanceof InvokeDynamicInsnNode dynamic) {
                    for (Object argument : dynamic.bsmArgs) {
                        if (argument instanceof Handle handle && handle.getTag() > Opcodes.H_PUTSTATIC) {
                            use(index, uses, handle.getOwner(), handle.getName() + " " + handle.getDesc(), handle.getTag() == Opcodes.H_INVOKESTATIC);
                        }
                    }
                }
            }
        }
    }

    private static void use(JarIndex index, Map<Use, Boolean> uses, String owner, String member, boolean isStatic) {
        if (!owner.startsWith("[") && !index.contains(owner)) {
            uses.put(new Use(owner, member, isStatic), true);
        }
    }

    /** Whether the class or one above it declares the member; also true when a class above it cannot be read. */
    private static boolean declares(String name, String member, JarIndex index, Map<String, Path> homes, Map<String, ClassNode> loaded, int depth) {
        ClassNode node = outline(name, index, homes, loaded);
        if (node == null || depth > 64) {
            return true;
        }
        for (MethodNode method : node.methods) {
            if (member.equals(method.name + " " + method.desc)) {
                return true;
            }
        }
        for (FieldNode field : node.fields) {
            if (member.equals(field.name + ":" + field.desc)) {
                return true;
            }
        }
        // A constructor is the class's own.
        if (member.startsWith("<init> ")) {
            return false;
        }
        if (node.superName != null && declares(node.superName, member, index, homes, loaded, depth + 1)) {
            return true;
        }
        for (String parent : node.interfaces) {
            if (declares(parent, member, index, homes, loaded, depth + 1)) {
                return true;
            }
        }
        return false;
    }

    /** The class without its code, null for one that cannot be read. */
    private static ClassNode outline(String name, JarIndex index, Map<String, Path> homes, Map<String, ClassNode> loaded) {
        ClassNode node = loaded.get(name);
        if (node == null && !loaded.containsKey(name)) {
            byte[] bytes = bytes(name, index, homes);
            if (bytes != null) {
                node = new ClassNode();
                new ClassReader(bytes).accept(node, ClassReader.SKIP_CODE | ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
            }
            loaded.put(name, node);
        }
        return node;
    }

    /**
     * The other way round: an abstract method the library release on the classpath has but the one
     * the JAR was built against had not, so that a class of the JAR that could be instantiated
     * leaves it without a body and javac rejects its source. The copy of the library class gets
     * the method with a body; nothing of that reaches the compared classes.
     */
    private static void bodies(JarIndex index, Map<String, Path> homes, Map<String, ClassNode> loaded, Map<String, ClassNode> patched) {
        List<String> names = new java.util.ArrayList<>(index.classes.keySet());
        java.util.Collections.sort(names);
        for (String name : names) {
            ClassNode node = outline(name, index, homes, loaded);
            if (node == null || (node.access & (Opcodes.ACC_ABSTRACT | Opcodes.ACC_INTERFACE)) != 0
                    || "java/lang/Object".equals(node.superName) && node.interfaces.isEmpty()) {
                continue;
            }
            Map<String, ClassNode> above = new java.util.LinkedHashMap<>();
            if (!above(name, index, homes, loaded, above, 0)) {
                continue;
            }
            java.util.Set<String> bodies = new java.util.HashSet<>();
            for (ClassNode parent : above.values()) {
                for (MethodNode method : parent.methods) {
                    if ((method.access & (Opcodes.ACC_ABSTRACT | Opcodes.ACC_STATIC)) == 0) {
                        bodies.add(method.name + " " + method.desc);
                    }
                }
            }
            for (ClassNode parent : above.values()) {
                if (!homes.containsKey(parent.name) || index.contains(parent.name)) {
                    continue;
                }
                for (MethodNode method : parent.methods) {
                    if ((method.access & Opcodes.ACC_ABSTRACT) != 0 && !bodies.contains(method.name + " " + method.desc)) {
                        ClassNode copy = patched.get(parent.name);
                        if (copy == null) {
                            copy = new ClassNode();
                            new ClassReader(bytes(parent.name, index, homes)).accept(copy, 0);
                            patched.put(parent.name, copy);
                        }
                        embody(copy, method.name, method.desc);
                    }
                }
            }
        }
    }

    /** Collects the class and everything above it; false when one of them cannot be read. */
    private static boolean above(String name, JarIndex index, Map<String, Path> homes, Map<String, ClassNode> loaded, Map<String, ClassNode> into,
            int depth) {
        if (name == null || into.containsKey(name)) {
            return true;
        }
        ClassNode node = outline(name, index, homes, loaded);
        if (node == null || depth > 64) {
            return false;
        }
        into.put(name, node);
        if (!above(node.superName, index, homes, loaded, into, depth + 1)) {
            return false;
        }
        for (String parent : node.interfaces) {
            if (!above(parent, index, homes, loaded, into, depth + 1)) {
                return false;
            }
        }
        return true;
    }

    private static void embody(ClassNode node, String name, String desc) {
        for (MethodNode method : node.methods) {
            if (method.name.equals(name) && method.desc.equals(desc) && (method.access & Opcodes.ACC_ABSTRACT) != 0) {
                if ((node.access & Opcodes.ACC_INTERFACE) != 0 && (node.version & 0xFFFF) < Opcodes.V1_8) {
                    node.version = Opcodes.V1_8;
                }
                method.access &= ~Opcodes.ACC_ABSTRACT;
                method.visitCode();
                method.visitInsn(Opcodes.ACONST_NULL);
                method.visitInsn(Opcodes.ATHROW);
                method.visitMaxs(1, (org.objectweb.asm.Type.getArgumentsAndReturnSizes(desc) >> 2));
                method.visitEnd();
            }
        }
    }

    private static byte[] bytes(String name, JarIndex index, Map<String, Path> homes) {
        if (index.contains(name)) {
            return index.bytes(name);
        }
        Path home = homes.get(name);
        try {
            if (home != null) {
                try (ZipFile zip = new ZipFile(home.toFile()); InputStream in = zip.getInputStream(zip.getEntry(name + ".class"))) {
                    return in.readAllBytes();
                }
            }
            try (InputStream in = ClassLoader.getSystemResourceAsStream(name + ".class")) {
                return in == null ? null : in.readAllBytes();
            }
        } catch (IOException | RuntimeException e) {
            return null;
        }
    }

    private static void add(ClassNode node, Use use) {
        int access = Opcodes.ACC_PUBLIC | (use.isStatic() ? Opcodes.ACC_STATIC : 0);
        int colon = use.member().indexOf(':');
        if (use.member().indexOf(' ') < 0 && colon > 0) {
            node.fields.add(new FieldNode(access, use.member().substring(0, colon), use.member().substring(colon + 1), null, null));
            return;
        }
        // A method with a body in an interface needs a class file of Java 8.
        if ((node.access & Opcodes.ACC_INTERFACE) != 0 && (node.version & 0xFFFF) < Opcodes.V1_8) {
            node.version = Opcodes.V1_8;
        }
        int space = use.member().indexOf(' ');
        for (MethodNode present : node.methods) {
            if (use.member().equals(present.name + " " + present.desc)) {
                return;
            }
        }
        MethodNode method = new MethodNode(access, use.member().substring(0, space), use.member().substring(space + 1), null, null);
        MethodVisitor code = method;
        code.visitCode();
        code.visitInsn(Opcodes.ACONST_NULL);
        code.visitInsn(Opcodes.ATHROW);
        code.visitMaxs(1, (org.objectweb.asm.Type.getArgumentsAndReturnSizes(method.desc) >> 2) - (use.isStatic() ? 1 : 0));
        code.visitEnd();
        node.methods.add(method);
    }
}
