import java.nio.file.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.*;
import org.objectweb.asm.tree.*;

/** Makes independent, synthetic-only comparison bytes; never loads a fixture class. */
public final class BuildV5Fixtures {
    public static void main(String[] args) throws Exception {
        Path raw = Path.of(args[0]), out = Path.of(args[1]);
        Files.createDirectory(out);
        for (Path p : Files.walk(raw).filter(Files::isRegularFile).sorted().toList()) {
            ClassNode n = new ClassNode();
            new ClassReader(Files.readAllBytes(p)).accept(n, 0);
            if (n.name.equals("v5temporary/Token")) {
                n.methods.stream().filter(m -> m.name.equals("number")).forEach(m -> m.access |= Opcodes.ACC_SYNTHETIC);
            }
            if (n.name.equals("v5temporary/FixtureHost$Inner")) {
                for (FieldNode f : n.fields) if (f.name.equals("this$0")) f.name = "capture$host";
            }
            for (MethodNode m : n.methods) {
                if (m.name.equals("lambda$value$0")) m.name = "lambda$sourceBound$0";
                for (AbstractInsnNode i : m.instructions) {
                    if (i instanceof FieldInsnNode f && f.owner.equals("v5temporary/FixtureHost$Inner") && f.name.equals("this$0")) f.name = "capture$host";
                    if (i instanceof InvokeDynamicInsnNode d) {
                        for (int k = 0; k < d.bsmArgs.length; k++) {
                            if (d.bsmArgs[k] instanceof Handle h && h.getOwner().equals("v5temporary/FixtureHost") && h.getName().equals("lambda$value$0"))
                                d.bsmArgs[k] = new Handle(h.getTag(), h.getOwner(), "lambda$sourceBound$0", h.getDesc(), h.isInterface());
                        }
                    }
                }
            }
            ClassWriter w = new ClassWriter(0);
            n.accept(new ClassRemapper(w, new Remapper() {
                @Override public String map(String name) {
                    return name.startsWith("v5temporary/") ? "v5original/" + name.substring("v5temporary/".length()) : name;
                }
                @Override public Object mapValue(Object v) { return v instanceof String ? v : super.mapValue(v); }
            }));
            byte[] bytes = w.toByteArray();
            Path dest = out.resolve(new ClassReader(bytes).getClassName() + ".class");
            Files.createDirectories(dest.getParent()); Files.write(dest, bytes, StandardOpenOption.CREATE_NEW);
        }
    }
}
