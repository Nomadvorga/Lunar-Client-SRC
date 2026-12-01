package lunardeobf;

import java.io.IOException;
import java.net.URI;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.InvokeDynamicInsnNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.VarInsnNode;

/**
 * Readable names recovered from what the obfuscator left behind: strings, kept accessor names and
 * generated toString() texts. These are aids for reading, not the original identifiers, except
 * where a kept string spells the identifier out (Lombok toString, getter names).
 */
final class AutoNames implements Mapping.Hints {
    private final Map<String, String> classes = new ConcurrentHashMap<>();
    private final Map<String, String> fields = new ConcurrentHashMap<>();
    private final Map<String, String> methods = new ConcurrentHashMap<>();
    /** Lower number wins when two sources name the same field. */
    private final Map<String, Integer> fieldRank = new ConcurrentHashMap<>();

    private static final Pattern TO_STRING_HEAD = Pattern.compile("^([A-Za-z_][A-Za-z0-9_.$]*)\\(");
    private static final Pattern TO_STRING_FIELD = Pattern.compile("(?:^|[(, ])([A-Za-z_][A-Za-z0-9_]*)=");
    private static final Pattern ID = Pattern.compile("[A-Za-z][A-Za-z0-9]*(?:[_\\- ][A-Za-z0-9]+)*");
    private static final Pattern CAMEL = Pattern.compile("[a-z][A-Za-z0-9]{1,39}");

    @Override public String className(String oldInternalName) {
        return classes.get(oldInternalName);
    }

    @Override public String fieldName(String oldOwner, String oldName, String desc) {
        return fields.get(Mapping.fieldKey(oldOwner, oldName, desc));
    }

    @Override public String methodName(String oldOwner, String oldName, String desc) {
        return methods.get(Mapping.methodKey(oldOwner, oldName, desc));
    }

    @Override public void familiesReady(JarIndex index, Names names, Mapping.Families families) {
        nameAccessors(index, names, families);
    }

    int classCount() {
        return classes.size();
    }

    int fieldCount() {
        return fields.size();
    }

    int methodCount() {
        return methods.size();
    }

    static AutoNames derive(JarIndex index, Names names) {
        AutoNames hints = new AutoNames();
        Set<String> reserved = jdkSimpleNames();
        index.classes.values().parallelStream().forEach(info -> {
            boolean anyObf = false;
            for (String part : Names.simpleOf(info.name).split("\\$")) {
                anyObf |= names.isObf(part);
            }
            for (JarIndex.Member f : info.fields) {
                anyObf |= names.isObf(f.name);
            }
            for (JarIndex.Member m : info.methods) {
                anyObf |= names.isObf(m.name);
            }
            if (anyObf) {
                ClassNode node = new ClassNode();
                new ClassReader(index.bytes(info.name)).accept(node, ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
                hints.inspect(index, names, info, node, reserved);
            }
        });
        return hints;
    }

    private void field(String owner, String name, String desc, String hint, int rank) {
        if (!Names.isIdentifier(hint)) {
            return;
        }
        String key = Mapping.fieldKey(owner, name, desc);
        synchronized (fieldRank) {
            Integer current = fieldRank.get(key);
            if (current == null || rank < current) {
                fieldRank.put(key, rank);
                fields.put(key, hint);
            }
        }
    }

    private void inspect(JarIndex index, Names names, JarIndex.Info info, ClassNode node, Set<String> reserved) {
        boolean classObf = names.isObf(node.name.substring(Math.max(node.name.lastIndexOf('/'), node.name.lastIndexOf('$')) + 1));
        String classHint = null;
        for (MethodNode m : node.methods) {
            List<AbstractInsnNode> code = real(m);
            // Lombok's toString() spells out the class and its fields: "Name(a=" + a + ", b=" + b + ")".
            if (m.name.equals("toString") && m.desc.equals("()Ljava/lang/String;")) {
                String fromToString = lombokToString(node, code, names);
                if (fromToString != null) {
                    classHint = fromToString;
                }
            }
            // A constant identifier such as getId() -> "WEATHER_CHANGER".
            if (classHint == null && m.name.equals("getId") && m.desc.equals("()Ljava/lang/String;") && code.size() == 2
                    && code.get(0) instanceof LdcInsnNode ldc && ldc.cst instanceof String id && ID.matcher(id).matches()) {
                classHint = pascal(id);
            }
            if (m.name.equals("<init>") || m.name.equals("<clinit>")) {
                constructedWithName(node, code, names);
            }
            accessor(index, names, info, node, m, code);
        }
        if (classObf && classHint != null && Names.isIdentifier(classHint) && !reserved.contains(classHint)
                && Character.isUpperCase(classHint.charAt(0))) {
            classes.put(node.name, classHint);
        }
    }

    private static List<AbstractInsnNode> real(MethodNode m) {
        List<AbstractInsnNode> out = new ArrayList<>(m.instructions.size());
        for (AbstractInsnNode insn : m.instructions) {
            if (insn.getOpcode() >= 0) {
                out.add(insn);
            }
        }
        return out;
    }

    private String lombokToString(ClassNode node, List<AbstractInsnNode> code, Names names) {
        StringBuilder text = new StringBuilder();
        List<String[]> read = new ArrayList<>();
        for (AbstractInsnNode insn : code) {
            if (insn instanceof LdcInsnNode ldc && ldc.cst instanceof String s) {
                text.append(s);
            } else if (insn instanceof InvokeDynamicInsnNode indy && indy.bsm.getName().equals("makeConcatWithConstants")
                    && indy.bsmArgs.length > 0 && indy.bsmArgs[0] instanceof String recipe) {
                text.append(recipe);
            } else if (insn instanceof FieldInsnNode get && get.getOpcode() == Opcodes.GETFIELD && get.owner.equals(node.name)) {
                read.add(new String[] {get.name, get.desc});
            } else if (insn instanceof MethodInsnNode call && call.owner.equals(node.name)
                    && call.desc.startsWith("()") && !call.desc.endsWith(")V")) {
                String[] viaGetter = trivialGetterField(node, call.name, call.desc);
                if (viaGetter != null) {
                    read.add(viaGetter);
                }
            }
        }
        Matcher head = TO_STRING_HEAD.matcher(text);
        if (!head.find()) {
            return null;
        }
        List<String> labels = new ArrayList<>();
        Matcher label = TO_STRING_FIELD.matcher(text.substring(head.end() - 1));
        while (label.find()) {
            labels.add(label.group(1));
        }
        if (labels.size() == read.size() && new HashSet<>(labels).size() == labels.size()) {
            for (int i = 0; i < labels.size(); i++) {
                if (names.isObf(read.get(i)[0])) {
                    field(node.name, read.get(i)[0], read.get(i)[1], labels.get(i), 0);
                }
            }
        }
        String name = head.group(1);
        return name.substring(Math.max(name.lastIndexOf('.'), name.lastIndexOf('$')) + 1);
    }

    private static String[] trivialGetterField(ClassNode node, String name, String desc) {
        for (MethodNode m : node.methods) {
            if (m.name.equals(name) && m.desc.equals(desc)) {
                List<AbstractInsnNode> code = real(m);
                if (code.size() == 3 && code.get(0) instanceof VarInsnNode load && load.var == 0
                        && code.get(1) instanceof FieldInsnNode get && get.getOpcode() == Opcodes.GETFIELD
                        && get.owner.equals(node.name)) {
                    return new String[] {get.name, get.desc};
                }
            }
        }
        return null;
    }

    /** {@code field = new Setting("weatherMode", ...)}: the object is created with its own name. */
    private void constructedWithName(ClassNode node, List<AbstractInsnNode> code, Names names) {
        Deque<String[]> open = new ArrayDeque<>();
        String finished = null;
        for (int i = 0; i < code.size(); i++) {
            AbstractInsnNode insn = code.get(i);
            String justFinished = finished;
            finished = null;
            if (insn instanceof TypeInsnNode type && type.getOpcode() == Opcodes.NEW) {
                String first = null;
                if (i + 2 < code.size() && code.get(i + 1).getOpcode() == Opcodes.DUP
                        && code.get(i + 2) instanceof LdcInsnNode ldc && ldc.cst instanceof String s) {
                    first = s;
                }
                open.push(new String[] {type.desc, first});
            } else if (insn instanceof MethodInsnNode call && call.name.equals("<init>") && !open.isEmpty()
                    && open.peek()[0].equals(call.owner)) {
                finished = open.pop()[1];
            } else if (insn instanceof FieldInsnNode put && justFinished != null && put.owner.equals(node.name)
                    && (put.getOpcode() == Opcodes.PUTFIELD || put.getOpcode() == Opcodes.PUTSTATIC)
                    && names.isObf(put.name)) {
                boolean enumConstant = (node.access & Opcodes.ACC_ENUM) != 0 && put.getOpcode() == Opcodes.PUTSTATIC
                        && put.desc.equals("L" + node.name + ";");
                if (enumConstant || CAMEL.matcher(justFinished).matches()) {
                    field(node.name, put.name, put.desc, justFinished, enumConstant ? 0 : 2);
                }
            }
        }
    }

    /** Kept getter and setter names give the field name; a named field gives its obfuscated accessors a name. */
    private void accessor(JarIndex index, Names names, JarIndex.Info info, ClassNode node, MethodNode m, List<AbstractInsnNode> code) {
        if ((m.access & (Opcodes.ACC_STATIC | Opcodes.ACC_SYNTHETIC)) != 0) {
            return;
        }
        FieldInsnNode access = null;
        boolean getter = false;
        if (code.size() == 3 && Type.getArgumentTypes(m.desc).length == 0
                && code.get(0) instanceof VarInsnNode load && load.var == 0
                && code.get(1) instanceof FieldInsnNode get && get.getOpcode() == Opcodes.GETFIELD
                && code.get(2).getOpcode() >= Opcodes.IRETURN && code.get(2).getOpcode() <= Opcodes.ARETURN) {
            access = get;
            getter = true;
        } else if (code.size() == 4 && Type.getArgumentTypes(m.desc).length == 1 && m.desc.endsWith(")V")
                && code.get(0) instanceof VarInsnNode self && self.var == 0
                && code.get(1) instanceof VarInsnNode value && value.var == 1
                && code.get(2) instanceof FieldInsnNode put && put.getOpcode() == Opcodes.PUTFIELD
                && code.get(3).getOpcode() == Opcodes.RETURN) {
            access = put;
        }
        if (access == null || !access.owner.equals(node.name)) {
            return;
        }
        if (!names.isObf(m.name)) {
            String property = null;
            if (getter && m.name.startsWith("get") && m.name.length() > 3) {
                property = m.name.substring(3);
            } else if (getter && m.name.startsWith("is") && m.name.length() > 2 && access.desc.equals("Z")) {
                property = m.name.substring(2);
            } else if (!getter && m.name.startsWith("set") && m.name.length() > 3) {
                property = m.name.substring(3);
            }
            if (property != null && Character.isUpperCase(property.charAt(0)) && names.isObf(access.name)) {
                String decapitalised = property.length() > 1 && Character.isUpperCase(property.charAt(1))
                        ? property : Character.toLowerCase(property.charAt(0)) + property.substring(1);
                field(node.name, access.name, access.desc, decapitalised, 1);
            }
        }
    }

    /**
     * Names obfuscated getters and setters after the field they wrap, once field names are known.
     * Only for methods that override nothing and are overridden by nothing, in classes whose whole
     * hierarchy is visible: a readable name must never create an override the original lacks.
     */
    void nameAccessors(JarIndex index, Names names, Mapping.Families families) {
        Map<String, Set<String>> jdkMethodNames = new ConcurrentHashMap<>();
        index.classes.values().parallelStream().forEach(info -> {
            boolean candidates = false;
            for (JarIndex.Member m : info.methods) {
                candidates |= names.isObf(m.name) && !m.isStatic() && !m.isSynthetic() && !m.isPrivate();
            }
            if (!candidates || !hierarchyVisible(index, info.name, 0)) {
                return;
            }
            ClassNode node = new ClassNode();
            new ClassReader(index.bytes(info.name)).accept(node, ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
            for (MethodNode m : node.methods) {
                if (!names.isObf(m.name) || (m.access & (Opcodes.ACC_STATIC | Opcodes.ACC_SYNTHETIC | Opcodes.ACC_PRIVATE)) != 0
                        || !families.alone(info.name, m.name, m.desc)) {
                    continue;
                }
                List<AbstractInsnNode> code = real(m);
                String name = null;
                if (code.size() == 3 && Type.getArgumentTypes(m.desc).length == 0
                        && code.get(0) instanceof VarInsnNode load && load.var == 0
                        && code.get(1) instanceof FieldInsnNode get && get.getOpcode() == Opcodes.GETFIELD
                        && get.owner.equals(node.name) && code.get(2).getOpcode() <= Opcodes.ARETURN
                        && code.get(2).getOpcode() >= Opcodes.IRETURN) {
                    String fieldName = readable(names, get);
                    if (fieldName != null) {
                        name = (get.desc.equals("Z") ? "is" : "get") + capitalise(fieldName);
                    }
                } else if (code.size() == 4 && Type.getArgumentTypes(m.desc).length == 1 && m.desc.endsWith(")V")
                        && code.get(0) instanceof VarInsnNode self && self.var == 0
                        && code.get(1) instanceof VarInsnNode value && value.var == 1
                        && code.get(2) instanceof FieldInsnNode put && put.getOpcode() == Opcodes.PUTFIELD
                        && put.owner.equals(node.name) && code.get(3).getOpcode() == Opcodes.RETURN) {
                    String fieldName = readable(names, put);
                    if (fieldName != null) {
                        name = "set" + capitalise(fieldName);
                    }
                }
                if (name != null && Names.isIdentifier(name) && !inheritedFromJdk(index, info.name, name, jdkMethodNames, 0)) {
                    methods.put(Mapping.methodKey(info.name, m.name, m.desc), name);
                }
            }
        });
    }

    private String readable(Names names, FieldInsnNode access) {
        if (!names.isObf(access.name)) {
            return access.name;
        }
        return fields.get(Mapping.fieldKey(access.owner, access.name, access.desc));
    }

    private static String capitalise(String name) {
        return Character.toUpperCase(name.charAt(0)) + name.substring(1);
    }

    private static boolean hierarchyVisible(JarIndex index, String name, int depth) {
        JarIndex.Info info = index.get(name);
        if (info == null) {
            return jdkClass(name) != null;
        }
        if (depth > 64) {
            return false;
        }
        for (String superName : JarIndex.supers(info)) {
            if (!hierarchyVisible(index, superName, depth + 1)) {
                return false;
            }
        }
        return true;
    }

    private static Class<?> jdkClass(String internalName) {
        try {
            return Class.forName(internalName.replace('/', '.'), false, ClassLoader.getPlatformClassLoader());
        } catch (ClassNotFoundException | LinkageError e) {
            return null;
        }
    }

    private static boolean inheritedFromJdk(JarIndex index, String name, String methodName,
            Map<String, Set<String>> cache, int depth) {
        JarIndex.Info info = index.get(name);
        if (info == null) {
            return cache.computeIfAbsent(name, k -> {
                Set<String> found = new HashSet<>();
                Class<?> type = jdkClass(k);
                try {
                    for (Class<?> c = type; c != null; c = c.getSuperclass()) {
                        for (java.lang.reflect.Method m : c.getDeclaredMethods()) {
                            found.add(m.getName());
                        }
                    }
                    if (type != null) {
                        for (java.lang.reflect.Method m : type.getMethods()) {
                            found.add(m.getName());
                        }
                    }
                } catch (LinkageError | RuntimeException e) {
                    found.add("*");
                }
                return found;
            }).stream().anyMatch(n -> n.equals(methodName) || n.equals("*"));
        }
        if (depth > 64) {
            return true;
        }
        for (String superName : JarIndex.supers(info)) {
            if (inheritedFromJdk(index, superName, methodName, cache, depth + 1)) {
                return true;
            }
        }
        return false;
    }

    private static String pascal(String id) {
        StringBuilder out = new StringBuilder();
        for (String word : id.split("[_\\- ]+")) {
            if (word.isEmpty()) {
                continue;
            }
            boolean shouting = word.equals(word.toUpperCase());
            out.append(Character.toUpperCase(word.charAt(0)))
                    .append(shouting ? word.substring(1).toLowerCase() : word.substring(1));
        }
        return out.toString();
    }

    /** Simple names of the JDK classes sources use unqualified; a hint must not shadow them. */
    private static Set<String> jdkSimpleNames() {
        Set<String> out = new HashSet<>();
        try {
            FileSystem jrt = FileSystems.getFileSystem(URI.create("jrt:/"));
            for (String pkg : new String[] {"java/lang", "java/util", "java/io", "java/util/function",
                    "java/util/concurrent", "java/util/stream", "java/nio/file", "java/net", "java/time", "java/awt"}) {
                Path dir = jrt.getPath("/modules", pkg.startsWith("java/awt") ? "java.desktop" : "java.base", pkg);
                if (!Files.isDirectory(dir)) {
                    continue;
                }
                try (Stream<Path> files = Files.list(dir)) {
                    files.forEach(p -> {
                        String file = p.getFileName().toString();
                        if (file.endsWith(".class") && file.indexOf('$') < 0) {
                            out.add(file.substring(0, file.length() - 6));
                        }
                    });
                }
            }
        } catch (IOException | RuntimeException e) {
            out.addAll(List.of("Object", "String", "Class", "Enum", "Record", "Map", "List", "Set", "Collection",
                    "Optional", "Thread", "Runnable", "Error", "Exception", "Override", "System", "Math"));
        }
        return out;
    }
}
