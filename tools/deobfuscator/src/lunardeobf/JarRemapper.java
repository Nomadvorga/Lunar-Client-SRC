package lunardeobf;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.Deflater;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Handle;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.MethodRemapper;
import org.objectweb.asm.signature.SignatureReader;
import org.objectweb.asm.signature.SignatureVisitor;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.RecordComponentNode;

/** Applies a mapping to every class of a JAR. */
final class JarRemapper {
    private JarRemapper() {
    }

    static Map<String, byte[]> remapAll(JarIndex index, Mapping mapping) {
        Map<String, byte[]> out = new ConcurrentHashMap<>();
        index.classes.keySet().parallelStream().forEach(name ->
                out.put(mapping.mapClass(name), remapClass(index.bytes(name), mapping, true)));
        return new TreeMap<>(out);
    }

    static void writeJar(Map<String, byte[]> classes, Path jar) throws IOException {
        Files.createDirectories(jar.toAbsolutePath().getParent());
        Path temp = jar.resolveSibling(jar.getFileName() + ".tmp");
        try (OutputStream file = new BufferedOutputStream(Files.newOutputStream(temp), 1 << 16);
                ZipOutputStream zip = new ZipOutputStream(file)) {
            zip.setLevel(Deflater.BEST_SPEED);
            for (Map.Entry<String, byte[]> e : classes.entrySet()) {
                ZipEntry entry = new ZipEntry(e.getKey() + ".class");
                entry.setTime(0L);
                zip.putNextEntry(entry);
                zip.write(e.getValue());
                zip.closeEntry();
            }
        }
        Files.move(temp, jar, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
    }

    /**
     * @param restore also put back what the obfuscator removed and decompilers need: the Record
     *     attribute and the bridge flag. Off for the copy the rebuilt classes are compared with,
     *     which must be the original with nothing but its names changed.
     */
    /**
     * The class as a header JAR shows it to javac: without bridge methods. javac does not see a
     * synthetic method that has no bridge flag.
     */
    static byte[] withoutBridges(byte[] classBytes) {
        ClassWriter writer = new ClassWriter(0);
        new ClassReader(classBytes).accept(new ClassVisitor(Opcodes.ASM9, writer) {
            @Override
            public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String[] exceptions) {
                boolean bridge = (access & Opcodes.ACC_BRIDGE) != 0;
                return super.visitMethod(bridge ? access & ~Opcodes.ACC_BRIDGE | Opcodes.ACC_SYNTHETIC : access, name, descriptor, signature, exceptions);
            }
        }, 0);
        return writer.toByteArray();
    }

    /** The class with other flags in its InnerClasses entries: inner class name to flags. */
    static byte[] withInnerFlags(byte[] classBytes, Map<String, Integer> flags) {
        ClassWriter writer = new ClassWriter(0);
        new ClassReader(classBytes).accept(new ClassVisitor(Opcodes.ASM9, writer) {
            @Override
            public void visitInnerClass(String name, String outerName, String innerName, int access) {
                super.visitInnerClass(name, outerName, innerName, flags.getOrDefault(name, access));
            }
        }, 0);
        return writer.toByteArray();
    }

    /**
     * The throws clause a generic signature still spells out after the obfuscator removed the
     * Exceptions attribute; a type variable stands with its bound. A signature that names
     * exceptions on a method that declares none makes Vineflower give up on the whole class.
     */
    static String[] thrown(String methodSignature, String classSignature) {
        Map<String, String> bounds = new java.util.HashMap<>();
        List<String> out = new ArrayList<>();
        for (String signature : new String[] {classSignature, methodSignature}) {
            if (signature == null) {
                continue;
            }
            boolean method = signature == methodSignature;
            new SignatureReader(signature).accept(new SignatureVisitor(Opcodes.ASM9) {
                private String parameter;
                /** 1 inside a bound of a type parameter, 2 inside a thrown type, 0 elsewhere. */
                private int place;
                private int depth;

                @Override public void visitFormalTypeParameter(String name) {
                    parameter = name;
                }

                @Override public SignatureVisitor visitClassBound() {
                    place = 1;
                    depth = 0;
                    return this;
                }

                @Override public SignatureVisitor visitInterfaceBound() {
                    place = 1;
                    depth = 0;
                    return this;
                }

                @Override public SignatureVisitor visitSuperclass() {
                    place = 0;
                    return this;
                }

                @Override public SignatureVisitor visitParameterType() {
                    place = 0;
                    return this;
                }

                @Override public SignatureVisitor visitReturnType() {
                    place = 0;
                    return this;
                }

                @Override public SignatureVisitor visitExceptionType() {
                    place = method ? 2 : 0;
                    depth = 0;
                    return this;
                }

                @Override public void visitClassType(String name) {
                    if (depth++ == 0 && place == 1 && parameter != null) {
                        bounds.putIfAbsent(parameter, name);
                    } else if (depth == 1 && place == 2) {
                        out.add(name);
                    }
                }

                @Override public void visitEnd() {
                    depth--;
                }

                @Override public void visitTypeVariable(String name) {
                    if (depth == 0 && place == 1 && parameter != null) {
                        bounds.putIfAbsent(parameter, "#" + name);
                    } else if (depth == 0 && place == 2) {
                        out.add("#" + name);
                    }
                }
            });
        }
        for (int i = 0; i < out.size(); i++) {
            String name = out.get(i);
            for (int hops = 0; name.startsWith("#") && hops < 8; hops++) {
                name = bounds.getOrDefault(name.substring(1), "java/lang/Throwable");
            }
            out.set(i, name);
        }
        return out.toArray(new String[0]);
    }

    static byte[] remapClass(byte[] classBytes, Mapping mapping, boolean restore) {
        ClassReader reader = new ClassReader(classBytes);
        ClassWriter writer = new ClassWriter(0);
        JarIndex.Info info = mapping.index.get(reader.getClassName());
        ClassVisitor renamer = new Renamer(writer, mapping);
        if (info != null && restore) {
            // Runs before renaming, so method names here are still the original ones.
            renamer = new ClassVisitor(Opcodes.ASM9, renamer) {
                private String classSignature;

                @Override
                public void visit(int version, int access, String name, String signature, String superName, String[] interfaces) {
                    classSignature = signature;
                    super.visit(version, access, name, signature, superName, interfaces);
                }

                @Override
                public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String[] exceptions) {
                    JarIndex.Member member = info.method(name, descriptor);
                    boolean bridge = member != null && (member.bridgeTargetName != null || member.inheritedTargetName != null);
                    if ((exceptions == null || exceptions.length == 0) && signature != null && signature.indexOf('^') >= 0) {
                        exceptions = thrown(signature, classSignature);
                    }
                    return super.visitMethod(bridge ? access | Opcodes.ACC_BRIDGE : access, name, descriptor, signature, exceptions);
                }
            };
        }
        List<String> components = restore ? mapping.records.get(reader.getClassName()) : null;
        if (components == null) {
            reader.accept(renamer, 0);
        } else {
            // The obfuscator dropped the Record attribute; without it no decompiler emits a record,
            // and javac refuses a class that extends java.lang.Record directly.
            ClassNode node = new ClassNode();
            reader.accept(node, 0);
            node.access |= Opcodes.ACC_RECORD;
            node.recordComponents = new ArrayList<>();
            for (String fieldName : components) {
                for (FieldNode f : node.fields) {
                    if (f.name.equals(fieldName) && (f.access & Opcodes.ACC_STATIC) == 0) {
                        node.recordComponents.add(new RecordComponentNode(f.name, f.desc, f.signature));
                        break;
                    }
                }
            }
            node.accept(renamer);
        }
        return writer.toByteArray();
    }

    private static final class Renamer extends ClassRemapper {
        private final Mapping mapping;

        Renamer(ClassVisitor target, Mapping mapping) {
            super(Opcodes.ASM9, target, mapping.remapper());
            this.mapping = mapping;
        }

        @Override
        protected MethodVisitor createMethodRemapper(MethodVisitor target) {
            return new MethodRemapper(api, target, remapper) {
                @Override
                public void visitInvokeDynamicInsn(String name, String descriptor, Handle bootstrap, Object... arguments) {
                    String newName = name;
                    // A lambda call site names the interface method it implements.
                    if (bootstrap.getOwner().equals("java/lang/invoke/LambdaMetafactory")
                            && arguments.length > 0 && arguments[0] instanceof Type sam
                            && sam.getSort() == Type.METHOD) {
                        Type functionalInterface = Type.getReturnType(descriptor);
                        if (functionalInterface.getSort() == Type.OBJECT) {
                            newName = mapping.mapMethod(functionalInterface.getInternalName(), name, sam.getDescriptor());
                        }
                    }
                    Object[] newArguments = new Object[arguments.length];
                    for (int i = 0; i < arguments.length; i++) {
                        newArguments[i] = remapper.mapValue(arguments[i]);
                    }
                    mv.visitInvokeDynamicInsn(newName, remapper.mapMethodDesc(descriptor),
                            (Handle) remapper.mapValue(bootstrap), newArguments);
                }
            };
        }
    }
}
