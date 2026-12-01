package lunardeobf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.Handle;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.InnerClassNode;
import org.objectweb.asm.tree.InvokeDynamicInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

/** Every class of a JAR with the declarations and hierarchy the other stages need. */
final class JarIndex {
    static final class Member {
        final String name;
        final String desc;
        final int access;
        /** For a bridge method: name and descriptor of the method it forwards to in the same class. */
        String bridgeTargetName;
        String bridgeTargetDesc;
        /**
         * A bridge to an inherited method: where a class inherits a generic method that takes the
         * place of an abstract one with another erasure, javac adds a method that calls it in the
         * superclass.
         */
        String inheritedTargetOwner;
        String inheritedTargetName;
        String inheritedTargetDesc;

        Member(String name, String desc, int access) {
            this.name = name;
            this.desc = desc;
            this.access = access;
        }

        boolean isStatic() {
            return (access & Opcodes.ACC_STATIC) != 0;
        }

        boolean isPrivate() {
            return (access & Opcodes.ACC_PRIVATE) != 0;
        }

        boolean isSynthetic() {
            return (access & Opcodes.ACC_SYNTHETIC) != 0;
        }
    }

    /** A class that extends java.lang.Record but lost its Record attribute. */
    static final class RecordShape {
        final List<String> fieldNames = new ArrayList<>();
        final List<String> fieldDescs = new ArrayList<>();
        /** Component names kept in the ObjectMethods bootstrap string; null when no bootstrap survived. */
        List<String> recipeNames;
        /** Per component: trivial getters of that field, in declaration order. */
        final List<List<Member>> accessors = new ArrayList<>();
        boolean hasCanonicalConstructor;
    }

    static final class Info {
        String name;
        String superName;
        List<String> interfaces;
        int access;
        int version;
        final List<Member> fields = new ArrayList<>();
        final List<Member> methods = new ArrayList<>();
        /** From the class's own InnerClasses entry. */
        boolean nested;
        String outerName;
        String innerName;
        boolean hasEnclosingMethod;
        boolean hasRecordAttribute;
        RecordShape record;
        int methodsWithExceptions;

        boolean isInterface() {
            return (access & Opcodes.ACC_INTERFACE) != 0;
        }

        boolean isEnum() {
            return (access & Opcodes.ACC_ENUM) != 0;
        }

        boolean isAnnotation() {
            return (access & Opcodes.ACC_ANNOTATION) != 0;
        }

        boolean isAnonymous() {
            return nested && innerName == null;
        }

        boolean isLocal() {
            return nested && innerName != null && outerName == null;
        }

        Member method(String name, String desc) {
            for (Member m : methods) {
                if (m.name.equals(name) && m.desc.equals(desc)) {
                    return m;
                }
            }
            return null;
        }

        Member field(String name, String desc) {
            for (Member f : fields) {
                if (f.name.equals(name) && f.desc.equals(desc)) {
                    return f;
                }
            }
            return null;
        }
    }

    final Path jar;
    private final Map<String, byte[]> bytes = new LinkedHashMap<>();
    final Map<String, Info> classes = new TreeMap<>();
    /** Methods that kept a throws clause. Zero means the obfuscator stripped them all. */
    int methodsWithExceptions;

    private JarIndex(Path jar) {
        this.jar = jar;
    }

    static JarIndex load(Path jar) throws IOException {
        JarIndex index = new JarIndex(jar);
        try (ZipFile zip = new ZipFile(jar.toFile())) {
            for (Enumeration<? extends ZipEntry> e = zip.entries(); e.hasMoreElements();) {
                ZipEntry entry = e.nextElement();
                String name = entry.getName();
                if (entry.isDirectory() || !name.endsWith(".class") || name.startsWith("META-INF/")
                        || name.endsWith("module-info.class") || name.endsWith("package-info.class")) {
                    continue;
                }
                try (InputStream in = zip.getInputStream(entry)) {
                    index.bytes.put(name.substring(0, name.length() - 6), in.readAllBytes());
                }
            }
        }
        index.parseAll();
        return index;
    }

    /** An index over classes held in memory, keyed by internal name. */
    static JarIndex of(Map<String, byte[]> classes) {
        JarIndex index = new JarIndex(null);
        index.bytes.putAll(classes);
        index.parseAll();
        return index;
    }

    private void parseAll() {
        JarIndex index = this;
        Map<String, Info> parsed = new ConcurrentHashMap<>();
        index.bytes.entrySet().parallelStream().forEach(e -> {
            Info info = parse(e.getValue());
            // The entry path is what the compiler and decompilers see; trust it over the header.
            if (info.name.equals(e.getKey())) {
                parsed.put(e.getKey(), info);
            }
        });
        index.classes.putAll(parsed);
        for (Info info : parsed.values()) {
            index.methodsWithExceptions += info.methodsWithExceptions;
        }
        index.bytes.keySet().retainAll(parsed.keySet());
    }

    byte[] bytes(String internalName) {
        return bytes.get(internalName);
    }

    Info get(String internalName) {
        return classes.get(internalName);
    }

    boolean contains(String internalName) {
        return classes.containsKey(internalName);
    }

    /** Direct supertypes, superclass first. Names outside the JAR are included. */
    static List<String> supers(Info info) {
        List<String> out = new ArrayList<>(info.interfaces.size() + 1);
        if (info.superName != null) {
            out.add(info.superName);
        }
        out.addAll(info.interfaces);
        return out;
    }

    /** The class a nested class is declared in, or null for a top-level class. */
    String enclosingOf(String internalName) {
        Info info = classes.get(internalName);
        if (info == null || !info.nested) {
            return null;
        }
        String outer = info.outerName;
        if (outer == null) {
            int dollar = internalName.lastIndexOf('$');
            if (dollar <= internalName.lastIndexOf('/') + 1) {
                return null;
            }
            outer = internalName.substring(0, dollar);
        }
        return classes.containsKey(outer) && !outer.equals(internalName) ? outer : null;
    }

    /** The outermost class a class is nested in; itself for a top-level class. */
    String topLevelOf(String internalName) {
        String current = internalName;
        for (int depth = 0; depth < 64; depth++) {
            String outer = enclosingOf(current);
            if (outer == null) {
                return current;
            }
            current = outer;
        }
        return current;
    }

    private static Info parse(byte[] classBytes) {
        ClassNode node = new ClassNode();
        new ClassReader(classBytes).accept(node, ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
        Info info = new Info();
        info.name = node.name;
        info.superName = node.superName;
        info.interfaces = List.copyOf(node.interfaces);
        info.access = node.access;
        info.version = node.version & 0xFFFF;
        info.hasEnclosingMethod = node.outerClass != null;
        info.hasRecordAttribute = node.recordComponents != null || (node.access & Opcodes.ACC_RECORD) != 0;
        for (InnerClassNode inner : node.innerClasses) {
            if (inner.name.equals(node.name)) {
                info.nested = true;
                info.outerName = inner.outerName;
                info.innerName = inner.innerName;
            }
        }
        for (FieldNode f : node.fields) {
            info.fields.add(new Member(f.name, f.desc, f.access));
        }
        for (MethodNode m : node.methods) {
            Member member = new Member(m.name, m.desc, m.access);
            if (!m.exceptions.isEmpty()) {
                info.methodsWithExceptions++;
            }
            MethodInsnNode target = bridgeTarget(node, m);
            if (target != null && target.owner.equals(node.name)) {
                member.bridgeTargetName = target.name;
                member.bridgeTargetDesc = target.desc;
            } else if (target != null) {
                member.inheritedTargetOwner = target.owner;
                member.inheritedTargetName = target.name;
                member.inheritedTargetDesc = target.desc;
            }
            info.methods.add(member);
        }
        if ("java/lang/Record".equals(node.superName) && !info.hasRecordAttribute) {
            info.record = recordShape(node, info);
        }
        return info;
    }

    /**
     * The method a bridge forwards to. The obfuscator drops ACC_BRIDGE and renames the two halves
     * independently, so a bridge is recognised by shape: a synthetic, non-private instance method
     * that only loads its arguments, calls one method and returns. The method is one of its own
     * class, or with a super call one that the class inherits.
     */
    private static MethodInsnNode bridgeTarget(ClassNode node, MethodNode m) {
        if ((m.access & Opcodes.ACC_SYNTHETIC) == 0 || (m.access & (Opcodes.ACC_STATIC | Opcodes.ACC_PRIVATE)) != 0
                || m.name.charAt(0) == '<') {
            return null;
        }
        MethodInsnNode call = null;
        for (AbstractInsnNode insn : m.instructions) {
            int op = insn.getOpcode();
            if (op < 0 || op >= Opcodes.ILOAD && op <= Opcodes.ALOAD || op == Opcodes.CHECKCAST
                    || op >= Opcodes.IRETURN && op <= Opcodes.RETURN) {
                continue;
            }
            if (insn instanceof MethodInsnNode invoke && call == null && op != Opcodes.INVOKESTATIC) {
                call = invoke;
                continue;
            }
            return null;
        }
        if (call == null || Type.getArgumentTypes(call.desc).length != Type.getArgumentTypes(m.desc).length) {
            return null;
        }
        if (call.owner.equals(node.name)) {
            return call.name.equals(m.name) && call.desc.equals(m.desc) ? null : call;
        }
        return call.getOpcode() == Opcodes.INVOKESPECIAL && call.name.charAt(0) != '<' ? call : null;
    }

    private static RecordShape recordShape(ClassNode node, Info info) {
        RecordShape shape = new RecordShape();
        Handle[] getters = null;
        outer:
        for (MethodNode m : node.methods) {
            for (AbstractInsnNode insn : m.instructions) {
                if (insn instanceof InvokeDynamicInsnNode indy
                        && indy.bsm.getOwner().equals("java/lang/runtime/ObjectMethods")
                        && indy.bsmArgs.length >= 2 && indy.bsmArgs[1] instanceof String names) {
                    shape.recipeNames = names.isEmpty() ? List.of() : List.of(names.split(";"));
                    getters = new Handle[indy.bsmArgs.length - 2];
                    for (int i = 2; i < indy.bsmArgs.length; i++) {
                        if (!(indy.bsmArgs[i] instanceof Handle h) || !h.getOwner().equals(node.name)) {
                            getters = null;
                            shape.recipeNames = null;
                            continue outer;
                        }
                        getters[i - 2] = h;
                    }
                    if (shape.recipeNames.size() != getters.length) {
                        getters = null;
                        shape.recipeNames = null;
                        continue outer;
                    }
                    break outer;
                }
            }
        }
        if (getters != null) {
            for (Handle h : getters) {
                shape.fieldNames.add(h.getName());
                shape.fieldDescs.add(h.getDesc());
            }
        } else {
            for (FieldNode f : node.fields) {
                if ((f.access & Opcodes.ACC_STATIC) == 0) {
                    shape.fieldNames.add(f.name);
                    shape.fieldDescs.add(f.desc);
                }
            }
        }
        StringBuilder canonical = new StringBuilder("(");
        shape.fieldDescs.forEach(canonical::append);
        canonical.append(")V");
        shape.hasCanonicalConstructor = info.method("<init>", canonical.toString()) != null;
        for (int i = 0; i < shape.fieldNames.size(); i++) {
            String fieldName = shape.fieldNames.get(i);
            String fieldDesc = shape.fieldDescs.get(i);
            List<Member> found = new ArrayList<>();
            for (MethodNode m : node.methods) {
                if ((m.access & Opcodes.ACC_STATIC) == 0 && m.desc.equals("()" + fieldDesc)
                        && isTrivialGetter(m, node.name, fieldName, fieldDesc)) {
                    found.add(info.method(m.name, m.desc));
                }
            }
            if (found.isEmpty()) {
                String written = shape.recipeNames == null ? fieldName : shape.recipeNames.get(i);
                writtenAccessor(node, info, written, fieldDesc, found);
            }
            shape.accessors.add(found);
        }
        return shape;
    }

    /** An accessor written by hand may compute its value; then only its name tells which component it reads. */
    private static void writtenAccessor(ClassNode node, Info info, String component, String fieldDesc, List<Member> found) {
        for (MethodNode m : node.methods) {
            if ((m.access & (Opcodes.ACC_STATIC | Opcodes.ACC_ABSTRACT)) == 0 && m.name.equals(component)
                    && m.desc.equals("()" + fieldDesc)) {
                found.add(info.method(m.name, m.desc));
            }
        }
    }

    private static boolean isTrivialGetter(MethodNode m, String owner, String fieldName, String fieldDesc) {
        List<AbstractInsnNode> real = new ArrayList<>(3);
        for (AbstractInsnNode insn : m.instructions) {
            if (insn.getOpcode() >= 0) {
                real.add(insn);
                if (real.size() > 3) {
                    return false;
                }
            }
        }
        return real.size() == 3
                && real.get(0) instanceof VarInsnNode load && load.getOpcode() == Opcodes.ALOAD && load.var == 0
                && real.get(1) instanceof FieldInsnNode get && get.getOpcode() == Opcodes.GETFIELD
                && get.owner.equals(owner) && get.name.equals(fieldName) && get.desc.equals(fieldDesc)
                && real.get(2).getOpcode() == Type.getType(fieldDesc).getOpcode(Opcodes.IRETURN);
    }
}
