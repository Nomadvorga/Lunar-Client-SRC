package lunardeobf;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import org.objectweb.asm.AnnotationVisitor;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Handle;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.signature.SignatureReader;
import org.objectweb.asm.signature.SignatureVisitor;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.InnerClassNode;
import org.objectweb.asm.tree.InvokeDynamicInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TryCatchBlockNode;
import org.objectweb.asm.tree.analysis.Analyzer;
import org.objectweb.asm.tree.analysis.AnalyzerException;
import org.objectweb.asm.tree.analysis.BasicInterpreter;
import org.objectweb.asm.tree.analysis.BasicValue;
import org.objectweb.asm.tree.analysis.Frame;

/**
 * Stand-ins for classes the JAR refers to but neither it nor any library provides. Each one
 * declares exactly what the JAR uses of it: the members it calls and reads, whether it is used as
 * an interface, an annotation, an enum or an exception, and how many type arguments it is given.
 * Sources that mention such a class cannot be compiled without something of that name; nothing
 * about the stand-in ends up in the compared classes except the names the original already uses.
 */
final class Stubs {
    private Stubs() {
    }

    private static final class Use {
        boolean isInterface;
        boolean isSuperclass;
        boolean isAnnotation;
        boolean isThrowable;
        boolean isEnum;
        boolean runtimeVisible;
        boolean onDeclarations;
        boolean onTypes;
        int typeParameters;
        /** From InnerClasses entries of the classes that mention this one. */
        String outerName;
        String innerName;
        int innerAccess;
        /** "name desc" to static flag. */
        final Map<String, Boolean> fields = new TreeMap<>();
        final Map<String, Boolean> methods = new TreeMap<>();
        /** Methods lambdas implement; they must stay abstract. */
        final Set<String> functional = new java.util.TreeSet<>();
        final Map<String, String> elements = new TreeMap<>();
        /** Annotation element to one constant seen as its value, for elements of an enum type. */
        final Map<String, String> enumConstants = new TreeMap<>();
        final Set<String> members = new java.util.TreeSet<>();
        /** Types a value of this class is stored, passed or returned as without a cast. */
        final Set<String> assignedTo = new java.util.TreeSet<>();
        /** The annotation this one holds the repeated uses of: the class whose {@code @Repeatable} names it. */
        ClassNode repeats;

        synchronized void field(String name, String desc, boolean isStatic) {
            fields.merge(name + " " + desc, isStatic, (a, b) -> a || b);
        }

        synchronized void method(String name, String desc, boolean isStatic) {
            methods.merge(name + " " + desc, isStatic, (a, b) -> a || b);
        }
    }

    /** Writes one stand-in per name in {@code missing} into {@code jar}. Returns how many were written. */
    static int write(JarIndex index, Mapping mapping, Set<String> missing, Path jar) throws IOException {
        // Filled here and only read afterwards; a plain map also answers for a null name.
        Map<String, Use> uses = new java.util.HashMap<>();
        for (String name : missing) {
            uses.put(name, new Use());
        }
        index.classes.keySet().parallelStream().forEach(name -> scan(index, index.bytes(name), uses));
        index.classes.keySet().parallelStream().forEach(name -> literalUses(index, name, uses));
        Map<String, java.util.Optional<ClassNode>> outlines = new java.util.concurrent.ConcurrentHashMap<>();
        index.classes.keySet().parallelStream().forEach(name -> inherited(index, index.bytes(name), uses, outlines));
        for (Map.Entry<String, Use> e : uses.entrySet()) {
            Use use = e.getValue();
            if (use.outerName != null && uses.containsKey(use.outerName)) {
                uses.get(use.outerName).members.add(e.getKey());
            }
        }
        Map<String, byte[]> classes = new TreeMap<>();
        for (Map.Entry<String, Use> e : uses.entrySet()) {
            // Built with the names the JAR uses, then renamed like the JAR itself.
            classes.put(mapping.mapClass(e.getKey()),
                    JarRemapper.remapClass(build(e.getKey(), e.getValue(), uses, index), mapping, false));
        }
        JarRemapper.writeJar(classes, jar);
        return classes.size();
    }

    /** A class named as the value of an annotation's element, as in {@code @Repeatable(Tags.class)}. */
    interface Literal {
        /** @param annotation null for the default value of an annotation's own element */
        void named(AnnotationNode annotation, String element, String className);
    }

    /** Every class a class names as a value in its annotations. */
    static void literals(ClassNode node, Literal seen) {
        List<List<? extends AnnotationNode>> lists = new ArrayList<>();
        lists.addAll(java.util.Arrays.asList(node.visibleAnnotations, node.invisibleAnnotations, node.visibleTypeAnnotations,
                node.invisibleTypeAnnotations));
        for (FieldNode field : node.fields) {
            lists.addAll(java.util.Arrays.asList(field.visibleAnnotations, field.invisibleAnnotations, field.visibleTypeAnnotations,
                    field.invisibleTypeAnnotations));
        }
        for (MethodNode method : node.methods) {
            lists.addAll(java.util.Arrays.asList(method.visibleAnnotations, method.invisibleAnnotations, method.visibleTypeAnnotations,
                    method.invisibleTypeAnnotations));
            for (List<AnnotationNode>[] parameters : java.util.Arrays.asList(method.visibleParameterAnnotations,
                    method.invisibleParameterAnnotations)) {
                if (parameters != null) {
                    lists.addAll(java.util.Arrays.asList(parameters));
                }
            }
            literal(null, method.name, method.annotationDefault, seen);
        }
        for (List<? extends AnnotationNode> list : lists) {
            if (list != null) {
                for (AnnotationNode annotation : list) {
                    literals(annotation, seen);
                }
            }
        }
    }

    private static void literals(AnnotationNode annotation, Literal seen) {
        for (int i = 0; annotation.values != null && i + 1 < annotation.values.size(); i += 2) {
            literal(annotation, (String) annotation.values.get(i), annotation.values.get(i + 1), seen);
        }
    }

    private static void literal(AnnotationNode annotation, String element, Object value, Literal seen) {
        if (value instanceof Type type) {
            Type named = type.getSort() == Type.ARRAY ? type.getElementType() : type;
            if (named.getSort() == Type.OBJECT) {
                seen.named(annotation, element, named.getInternalName());
            }
        } else if (value instanceof AnnotationNode inner) {
            literals(inner, seen);
        } else if (value instanceof List<?> list) {
            for (Object item : list) {
                literal(annotation, element, item, seen);
            }
        }
    }

    private static final java.util.regex.Pattern CLASS_OF = java.util.regex.Pattern.compile("Ljava/lang/Class<[+]?L([^;<]+)[;<]");

    /** What the annotations that name a missing class as a value tell about it. */
    private static void literalUses(JarIndex index, String name, Map<String, Use> uses) {
        ClassNode node = new ClassNode();
        new ClassReader(index.bytes(name)).accept(node, ClassReader.SKIP_CODE | ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
        literals(node, (annotation, element, className) -> {
            Use use = uses.get(className);
            if (use == null || annotation == null) {
                return;
            }
            String bound = null;
            String owner = annotation.desc.substring(1, annotation.desc.length() - 1);
            if (index.contains(owner)) {
                ClassNode declaring = new ClassNode();
                new ClassReader(index.bytes(owner)).accept(declaring, ClassReader.SKIP_CODE | ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
                for (MethodNode method : declaring.methods) {
                    java.util.regex.Matcher of = method.name.equals(element) && method.signature != null ? CLASS_OF.matcher(method.signature) : null;
                    bound = of != null && of.find() ? of.group(1) : bound;
                }
            }
            synchronized (use) {
                if (annotation.desc.equals("Ljava/lang/annotation/Repeatable;") && (node.access & Opcodes.ACC_ANNOTATION) != 0) {
                    // What javac asks of the class a repeatable annotation names: an array of that annotation as its value.
                    use.isAnnotation = true;
                    use.isInterface = true;
                    use.repeats = node;
                    use.elements.put("value", "[L" + node.name + ";");
                } else if ("java/lang/annotation/Annotation".equals(bound)) {
                    use.isAnnotation = true;
                    use.isInterface = true;
                } else if (bound != null) {
                    use.assignedTo.add(bound);
                }
            }
        });
    }

    /** The annotations a class that holds repeated annotations has to share with the repeated one. */
    private static final Set<String> SHARED = Set.of("Ljava/lang/annotation/Retention;", "Ljava/lang/annotation/Target;",
            "Ljava/lang/annotation/Documented;", "Ljava/lang/annotation/Inherited;");

    /**
     * Members a class of the JAR uses as its own, {@code this.name()}, that neither it nor a class
     * above it declares: they are those of a missing class above it, which gets them.
     */
    private static void inherited(JarIndex index, byte[] bytes, Map<String, Use> uses, Map<String, java.util.Optional<ClassNode>> outlines) {
        ClassNode node = new ClassNode();
        new ClassReader(bytes).accept(node, ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
        for (MethodNode method : node.methods) {
            for (AbstractInsnNode insn : method.instructions) {
                if (insn instanceof MethodInsnNode call && index.contains(call.owner) && !call.name.startsWith("<")) {
                    inherited(index, uses, outlines, call.owner, call.name + " " + call.desc, call.itf, false,
                            call.getOpcode() == Opcodes.INVOKESTATIC);
                } else if (insn instanceof FieldInsnNode access && index.contains(access.owner)) {
                    inherited(index, uses, outlines, access.owner, access.name + " " + access.desc, false, true,
                            access.getOpcode() == Opcodes.GETSTATIC || access.getOpcode() == Opcodes.PUTSTATIC);
                }
            }
        }
    }

    private static void inherited(JarIndex index, Map<String, Use> uses, Map<String, java.util.Optional<ClassNode>> outlines, String owner,
            String member, boolean onInterface, boolean isField, boolean isStatic) {
        List<String> classes = new ArrayList<>();
        List<String> interfaces = new ArrayList<>();
        if (declared(index, uses, outlines, owner, member, isField, false, classes, interfaces, 0) || classes.isEmpty() && interfaces.isEmpty()) {
            return;
        }
        String from = !interfaces.isEmpty() && (onInterface || classes.isEmpty()) ? interfaces.get(0) : classes.get(0);
        String[] parts = member.split(" ");
        if (isField) {
            uses.get(from).field(parts[0], parts[1], isStatic);
        } else {
            uses.get(from).method(parts[0], parts[1], isStatic);
        }
    }

    /**
     * Whether the class or one above it declares the member, also true when one of them is a class
     * that cannot be read; the missing classes above it are collected.
     */
    private static boolean declared(JarIndex index, Map<String, Use> uses, Map<String, java.util.Optional<ClassNode>> outlines, String name,
            String member, boolean isField, boolean asInterface, List<String> classes, List<String> interfaces, int depth) {
        if (uses.containsKey(name)) {
            (asInterface ? interfaces : classes).add(name);
            return false;
        }
        ClassNode node = outlines.computeIfAbsent(name, key -> {
            try (java.io.InputStream in = index.contains(key) ? new java.io.ByteArrayInputStream(index.bytes(key))
                    : ClassLoader.getSystemResourceAsStream(key + ".class")) {
                if (in == null) {
                    return java.util.Optional.empty();
                }
                ClassNode read = new ClassNode();
                new ClassReader(in.readAllBytes()).accept(read, ClassReader.SKIP_CODE | ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
                return java.util.Optional.of(read);
            } catch (java.io.IOException | RuntimeException e) {
                return java.util.Optional.empty();
            }
        }).orElse(null);
        if (node == null || depth > 64) {
            return true;
        }
        if (isField) {
            for (FieldNode field : node.fields) {
                if (member.equals(field.name + " " + field.desc)) {
                    return true;
                }
            }
        } else {
            for (MethodNode method : node.methods) {
                if (member.equals(method.name + " " + method.desc)) {
                    return true;
                }
            }
        }
        if (node.superName != null && declared(index, uses, outlines, node.superName, member, isField, false, classes, interfaces, depth + 1)) {
            return true;
        }
        for (String parent : node.interfaces) {
            if (declared(index, uses, outlines, parent, member, isField, true, classes, interfaces, depth + 1)) {
                return true;
            }
        }
        return false;
    }

    private static void scan(JarIndex index, byte[] bytes, Map<String, Use> uses) {
        ClassNode node = new ClassNode();
        new ClassReader(bytes).accept(node, ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
        Use use = uses.get(node.superName);
        if (use != null) {
            use.isSuperclass = true;
        }
        for (String name : node.interfaces) {
            use = uses.get(name);
            if (use != null) {
                use.isInterface = true;
            }
        }
        for (InnerClassNode inner : node.innerClasses) {
            use = uses.get(inner.name);
            if (use != null && inner.outerName != null && inner.innerName != null) {
                synchronized (use) {
                    use.outerName = inner.outerName;
                    use.innerName = inner.innerName;
                    use.innerAccess = inner.access;
                }
                use.isInterface |= (inner.access & Opcodes.ACC_INTERFACE) != 0;
                use.isAnnotation |= (inner.access & Opcodes.ACC_ANNOTATION) != 0;
                use.isEnum |= (inner.access & Opcodes.ACC_ENUM) != 0;
            }
        }
        signature(node.signature, uses);
        annotations(uses, false, node.visibleAnnotations, node.invisibleAnnotations);
        annotations(uses, true, node.visibleTypeAnnotations, node.invisibleTypeAnnotations);
        for (FieldNode field : node.fields) {
            signature(field.signature, uses);
            annotations(uses, false, field.visibleAnnotations, field.invisibleAnnotations);
            annotations(uses, true, field.visibleTypeAnnotations, field.invisibleTypeAnnotations);
        }
        for (MethodNode method : node.methods) {
            signature(method.signature, uses);
            annotations(uses, false, method.visibleAnnotations, method.invisibleAnnotations);
            annotations(uses, true, method.visibleTypeAnnotations, method.invisibleTypeAnnotations);
            if (method.visibleParameterAnnotations != null) {
                for (List<AnnotationNode> list : method.visibleParameterAnnotations) {
                    annotations(uses, false, list, null);
                }
            }
            if (method.invisibleParameterAnnotations != null) {
                for (List<AnnotationNode> list : method.invisibleParameterAnnotations) {
                    annotations(uses, false, null, list);
                }
            }
            for (TryCatchBlockNode block : method.tryCatchBlocks) {
                use = uses.get(block.type);
                if (use != null) {
                    use.isThrowable = true;
                }
            }
            for (AbstractInsnNode insn : method.instructions) {
                if (insn instanceof MethodInsnNode call) {
                    use = uses.get(call.owner);
                    if (use != null) {
                        use.isInterface |= call.itf;
                        use.method(call.name, call.desc, call.getOpcode() == Opcodes.INVOKESTATIC);
                        use.isEnum |= call.getOpcode() == Opcodes.INVOKESTATIC && call.name.equals("values")
                                && call.desc.equals("()[L" + call.owner + ";");
                    }
                } else if (insn instanceof FieldInsnNode access) {
                    use = uses.get(access.owner);
                    if (use != null) {
                        use.field(access.name, access.desc,
                                access.getOpcode() == Opcodes.GETSTATIC || access.getOpcode() == Opcodes.PUTSTATIC);
                    }
                } else if (insn instanceof InvokeDynamicInsnNode dynamic) {
                    for (Object argument : dynamic.bsmArgs) {
                        if (argument instanceof Handle handle && uses.containsKey(handle.getOwner())) {
                            use = uses.get(handle.getOwner());
                            if (handle.getTag() <= Opcodes.H_PUTSTATIC) {
                                use.field(handle.getName(), handle.getDesc(), handle.getTag() == Opcodes.H_GETSTATIC
                                        || handle.getTag() == Opcodes.H_PUTSTATIC);
                            } else {
                                use.isInterface |= handle.isInterface();
                                use.method(handle.getName(), handle.getDesc(), handle.getTag() == Opcodes.H_INVOKESTATIC);
                            }
                        }
                    }
                    Type made = Type.getReturnType(dynamic.desc);
                    use = made.getSort() == Type.OBJECT ? uses.get(made.getInternalName()) : null;
                    if (use != null && dynamic.bsm.getOwner().equals("java/lang/invoke/LambdaMetafactory")
                            && dynamic.bsmArgs.length > 0 && dynamic.bsmArgs[0] instanceof Type erased) {
                        use.isInterface = true;
                        use.method(dynamic.name, erased.getDescriptor(), false);
                        synchronized (use) {
                            use.functional.add(dynamic.name + " " + erased.getDescriptor());
                        }
                    }
                }
            }
            if (yieldsMissing(method, uses)) {
                assignments(index, node.name, method, uses);
            }
        }
    }

    private static boolean missing(Type type, Map<String, Use> uses) {
        return type.getSort() == Type.OBJECT && uses.containsKey(type.getInternalName());
    }

    /** Whether the method ever has a value typed as a missing class in its hands. */
    private static boolean yieldsMissing(MethodNode method, Map<String, Use> uses) {
        for (Type parameter : Type.getArgumentTypes(method.desc)) {
            if (missing(parameter, uses)) {
                return true;
            }
        }
        for (AbstractInsnNode insn : method.instructions) {
            if (insn instanceof FieldInsnNode access && missing(Type.getType(access.desc), uses)
                    || insn instanceof MethodInsnNode call && (missing(Type.getReturnType(call.desc), uses) || uses.containsKey(call.owner))
                    || insn instanceof InvokeDynamicInsnNode dynamic && missing(Type.getReturnType(dynamic.desc), uses)
                    || insn instanceof org.objectweb.asm.tree.TypeInsnNode typed && uses.containsKey(typed.desc)) {
                return true;
            }
        }
        return false;
    }

    /**
     * What the missing classes extend or implement, as far as the code shows it: javac casts a value
     * before it stores, passes or returns it as a type it is not known to have, so a value of a missing
     * class used as another type without a cast says the class is a subtype of that type.
     */
    private static void assignments(JarIndex index, String owner, MethodNode method, Map<String, Use> uses) {
        try {
            Frame<BasicValue>[] frames = new Analyzer<>(new BasicInterpreter(Opcodes.ASM9) {
                @Override public BasicValue newValue(Type type) {
                    return type != null && (type.getSort() == Type.OBJECT || type.getSort() == Type.ARRAY)
                            ? new BasicValue(type) : super.newValue(type);
                }

                @Override public BasicValue merge(BasicValue first, BasicValue second) {
                    if (first.equals(second)) {
                        return first;
                    }
                    return first.isReference() && second.isReference() ? BasicValue.REFERENCE_VALUE : BasicValue.UNINITIALIZED_VALUE;
                }
            }).analyze(owner, method);
            int at = -1;
            for (AbstractInsnNode insn : method.instructions) {
                Frame<BasicValue> frame = frames[++at];
                if (frame == null) {
                    continue;
                }
                int top = frame.getStackSize() - 1;
                if (insn.getOpcode() == Opcodes.AASTORE) {
                    Type array = frame.getStack(top - 2).getType();
                    if (array != null && array.getSort() == Type.ARRAY) {
                        assigned(index, frame.getStack(top), Type.getType(array.getDescriptor().substring(1)), uses);
                    }
                } else if (insn.getOpcode() == Opcodes.PUTFIELD || insn.getOpcode() == Opcodes.PUTSTATIC) {
                    assigned(index, frame.getStack(top), Type.getType(((FieldInsnNode) insn).desc), uses);
                } else if (insn.getOpcode() == Opcodes.ARETURN) {
                    assigned(index, frame.getStack(top), Type.getReturnType(method.desc), uses);
                } else if (insn instanceof MethodInsnNode || insn instanceof InvokeDynamicInsnNode) {
                    Type[] parameters = Type.getArgumentTypes(insn instanceof MethodInsnNode call ? call.desc
                            : ((InvokeDynamicInsnNode) insn).desc);
                    for (int i = 0; i < parameters.length; i++) {
                        assigned(index, frame.getStack(top - parameters.length + 1 + i), parameters[i], uses);
                    }
                }
            }
        } catch (AnalyzerException | RuntimeException e) {
            // Code that cannot be followed says nothing about the classes it uses.
        }
    }

    private static void assigned(JarIndex index, BasicValue value, Type as, Map<String, Use> uses) {
        Type type = value.getType();
        if (type != null && type.getSort() == Type.OBJECT && as.getSort() == Type.OBJECT && index.contains(type.getInternalName())
                && uses.containsKey(as.getInternalName())) {
            assignedAbove(index, type.getInternalName(), as.getInternalName(), uses);
            return;
        }
        if (type == null || as.getSort() != Type.OBJECT || !missing(type, uses) || type.equals(as)
                || as.getInternalName().equals("java/lang/Object")) {
            return;
        }
        Use use = uses.get(type.getInternalName());
        synchronized (use) {
            use.assignedTo.add(as.getInternalName());
        }
    }

    /**
     * A value of a class of the JAR used as a missing type that no class of the JAR above it extends
     * or implements: the one missing class above it does.
     */
    private static void assignedAbove(JarIndex index, String name, String as, Map<String, Use> uses) {
        Set<String> seen = new java.util.LinkedHashSet<>();
        List<String> todo = new ArrayList<>(List.of(name));
        while (!todo.isEmpty()) {
            String next = todo.remove(todo.size() - 1);
            if (seen.add(next) && index.contains(next)) {
                todo.addAll(JarIndex.supers(index.get(next)));
            }
        }
        seen.removeIf(above -> !uses.containsKey(above));
        if (seen.size() == 1 && !seen.contains(as)) {
            Use use = uses.get(seen.iterator().next());
            synchronized (use) {
                use.assignedTo.add(as);
            }
        }
    }

    private static boolean isInterface(Use use) {
        return use.isInterface && !use.isSuperclass && !use.isEnum && !use.isThrowable || use.isAnnotation;
    }

    /** Null when nothing at hand tells. */
    private static Boolean isInterface(String name, Map<String, Use> all, JarIndex index) {
        if (all.containsKey(name)) {
            return isInterface(all.get(name));
        }
        if (index.contains(name)) {
            return (index.get(name).access & Opcodes.ACC_INTERFACE) != 0;
        }
        try {
            return Class.forName(name.replace('/', '.'), false, ClassLoader.getPlatformClassLoader()).isInterface();
        } catch (ClassNotFoundException | LinkageError e) {
            return null;
        }
    }

    private static boolean reaches(String from, String to, Map<String, Use> all, int depth) {
        if (from.equals(to)) {
            return true;
        }
        Use use = all.get(from);
        if (use == null || depth > 32) {
            return false;
        }
        for (String next : use.assignedTo) {
            if (reaches(next, to, all, depth + 1)) {
                return true;
            }
        }
        return false;
    }

    /** Counts the type arguments each missing class is given in a generic signature. */
    private static void signature(String signature, Map<String, Use> uses) {
        if (signature == null) {
            return;
        }
        try {
            new SignatureReader(signature).accept(new SignatureVisitor(Opcodes.ASM9) {
                private final List<String> names = new ArrayList<>();
                private final List<Integer> counts = new ArrayList<>();

                @Override public void visitClassType(String name) {
                    names.add(name);
                    counts.add(0);
                }

                @Override public void visitInnerClassType(String name) {
                    close();
                    names.add(names.remove(names.size() - 1) + "$" + name);
                    counts.add(0);
                }

                @Override public void visitTypeArgument() {
                    bump();
                }

                @Override public SignatureVisitor visitTypeArgument(char wildcard) {
                    bump();
                    return this;
                }

                @Override public void visitEnd() {
                    close();
                    names.remove(names.size() - 1);
                }

                private void bump() {
                    counts.set(counts.size() - 1, counts.get(counts.size() - 1) + 1);
                }

                private void close() {
                    int count = counts.remove(counts.size() - 1);
                    Use use = uses.get(names.get(names.size() - 1));
                    if (use != null && count > 0) {
                        synchronized (use) {
                            use.typeParameters = Math.max(use.typeParameters, count);
                        }
                    }
                }
            });
        } catch (RuntimeException e) {
            // A signature ASM cannot parse tells nothing about type arguments.
        }
    }

    private static void annotations(Map<String, Use> uses, boolean onTypes, List<? extends AnnotationNode> visible,
            List<? extends AnnotationNode> invisible) {
        for (int pass = 0; pass < 2; pass++) {
            List<? extends AnnotationNode> list = pass == 0 ? visible : invisible;
            if (list == null) {
                continue;
            }
            for (AnnotationNode node : list) {
                annotation(uses, node, onTypes, pass == 0);
            }
        }
    }

    private static void annotation(Map<String, Use> uses, AnnotationNode node, boolean onTypes, boolean visible) {
        Use use = node.desc.startsWith("L") ? uses.get(node.desc.substring(1, node.desc.length() - 1)) : null;
        if (use != null) {
            synchronized (use) {
                use.isAnnotation = true;
                use.isInterface = true;
                use.runtimeVisible |= visible;
                use.onTypes |= onTypes;
                use.onDeclarations |= !onTypes;
                for (int i = 0; node.values != null && i + 1 < node.values.size(); i += 2) {
                    use.elements.putIfAbsent((String) node.values.get(i), elementType(node.values.get(i + 1)));
                    if (node.values.get(i + 1) instanceof String[] constant) {
                        use.enumConstants.putIfAbsent((String) node.values.get(i), constant[1]);
                    }
                }
            }
        }
        for (int i = 1; node.values != null && i < node.values.size(); i += 2) {
            nested(uses, node.values.get(i), visible);
        }
    }

    private static void nested(Map<String, Use> uses, Object value, boolean visible) {
        if (value instanceof AnnotationNode inner) {
            annotation(uses, inner, false, visible);
        } else if (value instanceof List<?> list) {
            for (Object item : list) {
                nested(uses, item, visible);
            }
        }
    }

    private static String elementType(Object value) {
        if (value instanceof String) {
            return "Ljava/lang/String;";
        }
        if (value instanceof Type) {
            return "Ljava/lang/Class;";
        }
        if (value instanceof String[] constant) {
            return constant[0];
        }
        if (value instanceof AnnotationNode inner) {
            return inner.desc;
        }
        if (value instanceof List<?> list) {
            return "[" + (list.isEmpty() ? "Ljava/lang/String;" : elementType(list.get(0)));
        }
        if (value != null && value.getClass().isArray()) {
            return Type.getDescriptor(value.getClass());
        }
        Map<Class<?>, String> primitives = new LinkedHashMap<>();
        primitives.put(Boolean.class, "Z");
        primitives.put(Byte.class, "B");
        primitives.put(Character.class, "C");
        primitives.put(Short.class, "S");
        primitives.put(Integer.class, "I");
        primitives.put(Long.class, "J");
        primitives.put(Float.class, "F");
        primitives.put(Double.class, "D");
        return primitives.getOrDefault(value == null ? null : value.getClass(), "Ljava/lang/String;");
    }

    private static void defaultValue(AnnotationVisitor visitor, String desc, String enumConstant) {
        switch (desc) {
            case "Z" -> visitor.visit(null, Boolean.FALSE);
            case "B" -> visitor.visit(null, (byte) 0);
            case "C" -> visitor.visit(null, (char) 0);
            case "S" -> visitor.visit(null, (short) 0);
            case "I" -> visitor.visit(null, 0);
            case "J" -> visitor.visit(null, 0L);
            case "F" -> visitor.visit(null, 0f);
            case "D" -> visitor.visit(null, 0d);
            case "Ljava/lang/String;" -> visitor.visit(null, "");
            case "Ljava/lang/Class;" -> visitor.visit(null, Type.getObjectType("java/lang/Object"));
            default -> {
                if (desc.startsWith("[")) {
                    visitor.visitArray(null).visitEnd();
                } else if (enumConstant != null) {
                    visitor.visitEnum(null, desc, enumConstant);
                } else {
                    visitor.visitAnnotation(null, desc).visitEnd();
                }
            }
        }
    }

    private static byte[] build(String name, Use use, Map<String, Use> all, JarIndex index) {
        boolean isInterface = isInterface(use);
        boolean isEnum = use.isEnum && !isInterface;
        int access = Opcodes.ACC_PUBLIC;
        String superName = "java/lang/Object";
        String[] interfaces = null;
        if (use.isAnnotation) {
            access |= Opcodes.ACC_INTERFACE | Opcodes.ACC_ABSTRACT | Opcodes.ACC_ANNOTATION;
            interfaces = new String[] {"java/lang/annotation/Annotation"};
        } else if (isInterface) {
            access |= Opcodes.ACC_INTERFACE | Opcodes.ACC_ABSTRACT;
        } else if (isEnum) {
            access |= Opcodes.ACC_SUPER | Opcodes.ACC_ENUM | Opcodes.ACC_FINAL;
            superName = "java/lang/Enum";
        } else {
            access |= Opcodes.ACC_SUPER;
            superName = use.isThrowable ? "java/lang/RuntimeException" : superName;
        }
        if (!use.isAnnotation) {
            List<String> implemented = new ArrayList<>();
            for (String target : use.assignedTo) {
                Boolean targetIsInterface = isInterface(target, all, index);
                if (targetIsInterface == null || reaches(target, name, all, 0)) {
                    continue;
                }
                if (targetIsInterface) {
                    implemented.add(target);
                } else if (!isInterface && !isEnum && superName.equals("java/lang/Object")) {
                    superName = target;
                }
            }
            if (!implemented.isEmpty()) {
                interfaces = implemented.toArray(new String[0]);
            }
        }
        StringBuilder signature = null;
        if (use.typeParameters > 0 && !use.isAnnotation && !isEnum) {
            signature = new StringBuilder("<");
            for (int i = 0; i < use.typeParameters; i++) {
                signature.append('T').append(i).append(":Ljava/lang/Object;");
            }
            signature.append(">L").append(superName).append(';');
            for (int i = 0; interfaces != null && i < interfaces.length; i++) {
                signature.append('L').append(interfaces[i]).append(';');
            }
        }
        ClassWriter writer = new ClassWriter(0);
        writer.visit(Opcodes.V1_8, access, name, signature == null ? null : signature.toString(), superName, interfaces);
        if (use.outerName != null) {
            writer.visitInnerClass(name, use.outerName, use.innerName, use.innerAccess | Opcodes.ACC_PUBLIC);
        }
        for (String member : use.members) {
            Use inner = all.get(member);
            writer.visitInnerClass(member, inner.outerName, inner.innerName, inner.innerAccess | Opcodes.ACC_PUBLIC);
        }
        if (use.isAnnotation && use.repeats != null && use.repeats.visibleAnnotations != null) {
            for (AnnotationNode shared : use.repeats.visibleAnnotations) {
                if (SHARED.contains(shared.desc)) {
                    shared.accept(writer.visitAnnotation(shared.desc, true));
                }
            }
        }
        if (use.isAnnotation) {
            if (use.repeats == null) {
                AnnotationVisitor retention = writer.visitAnnotation("Ljava/lang/annotation/Retention;", true);
                retention.visitEnum("value", "Ljava/lang/annotation/RetentionPolicy;", use.runtimeVisible ? "RUNTIME" : "CLASS");
                retention.visitEnd();
            }
            if (use.onTypes && use.repeats == null) {
                AnnotationVisitor target = writer.visitAnnotation("Ljava/lang/annotation/Target;", true);
                AnnotationVisitor kinds = target.visitArray("value");
                List<String> where = new ArrayList<>(List.of("TYPE_USE", "TYPE_PARAMETER"));
                if (use.onDeclarations) {
                    where.addAll(List.of("TYPE", "FIELD", "METHOD", "PARAMETER", "CONSTRUCTOR", "LOCAL_VARIABLE",
                            "ANNOTATION_TYPE", "PACKAGE"));
                }
                for (String kind : where) {
                    kinds.visitEnum(null, "Ljava/lang/annotation/ElementType;", kind);
                }
                kinds.visitEnd();
                target.visitEnd();
            }
            for (Map.Entry<String, String> element : use.elements.entrySet()) {
                MethodVisitor method = writer.visitMethod(Opcodes.ACC_PUBLIC | Opcodes.ACC_ABSTRACT, element.getKey(),
                        "()" + element.getValue(), null, null);
                // A use that leaves an element out is only legal when the element has a default, and
                // which elements have one cannot be seen from the uses. Defaults never reach the
                // classes that use the annotation, so every element gets one.
                AnnotationVisitor value = method.visitAnnotationDefault();
                defaultValue(value, element.getValue(), use.enumConstants.get(element.getKey()));
                value.visitEnd();
                method.visitEnd();
            }
        }
        for (Map.Entry<String, Boolean> field : use.fields.entrySet()) {
            String[] parts = field.getKey().split(" ");
            int flags = Opcodes.ACC_PUBLIC | (field.getValue() ? Opcodes.ACC_STATIC : 0);
            if (isInterface) {
                flags = Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC | Opcodes.ACC_FINAL;
            } else if (isEnum && field.getValue() && parts[1].equals("L" + name + ";")) {
                flags |= Opcodes.ACC_FINAL | Opcodes.ACC_ENUM;
            }
            writer.visitField(flags, parts[0], parts[1], null, null).visitEnd();
        }
        boolean hasConstructor = false;
        for (Map.Entry<String, Boolean> method : use.methods.entrySet()) {
            String[] parts = method.getKey().split(" ");
            if (use.isAnnotation || parts[0].equals("<clinit>")) {
                continue;
            }
            boolean constructor = parts[0].equals("<init>");
            if (constructor && (isInterface || isEnum)) {
                continue;
            }
            hasConstructor |= constructor;
            int flags = Opcodes.ACC_PUBLIC | (method.getValue() ? Opcodes.ACC_STATIC : 0);
            if (isInterface && use.functional.contains(method.getKey())) {
                writer.visitMethod(flags | Opcodes.ACC_ABSTRACT, parts[0], parts[1], null, null).visitEnd();
                continue;
            }
            MethodVisitor body = writer.visitMethod(flags, parts[0], parts[1], null, null);
            body.visitCode();
            body.visitInsn(Opcodes.ACONST_NULL);
            body.visitInsn(Opcodes.ATHROW);
            body.visitMaxs(1, (Type.getArgumentsAndReturnSizes(parts[1]) >> 2) - (method.getValue() ? 1 : 0));
            body.visitEnd();
        }
        if (!hasConstructor && !isInterface && !isEnum) {
            MethodVisitor body = writer.visitMethod(Opcodes.ACC_PUBLIC, "<init>", "()V", null, null);
            body.visitCode();
            body.visitInsn(Opcodes.ACONST_NULL);
            body.visitInsn(Opcodes.ATHROW);
            body.visitMaxs(1, 1);
            body.visitEnd();
        }
        writer.visitEnd();
        return writer.toByteArray();
    }
}
