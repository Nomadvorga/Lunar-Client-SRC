package lunardeobf;

import java.util.Collection;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.FieldVisitor;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;

/**
 * What the class files of a unit show about the javac that built them, as a range of javac feature
 * versions. Each mark is something only some javac versions write, whatever release they compile for:
 * <ul>
 * <li>a synthetic {@code $closeResource} helper for try-with-resources: javac 9 and 10;</li>
 * <li>an enum's private {@code $values()}: javac 15 and later, so an enum without it is older;</li>
 * <li>the static flag on the InnerClasses entry of an anonymous class made where there is no
 * enclosing instance (the class has no {@code this$0} then): javac 8 and earlier.</li>
 * </ul>
 */
final class Built {
    static final int OPEN = Integer.MAX_VALUE;

    /** The first and last javac feature version the marks allow; 0 and {@link #OPEN} where nothing bounds them. */
    final int from;
    final int to;

    Built(int from, int to) {
        this.from = from;
        this.to = to;
    }

    /** Whether some mark was found and the marks do not contradict each other. */
    boolean known() {
        return (from > 0 || to < OPEN) && from <= to;
    }

    /** Whether a javac that compiles like this JDK's is in the range. */
    boolean fits(Jdk jdk) {
        return known() && Jdk.generation(Math.max(from, 1)) <= jdk.generation()
                && (to == OPEN || jdk.generation() <= Jdk.generation(to));
    }

    /** Whether the marks leave only javac versions of generations between javac 8 and javac 15. */
    boolean between() {
        return known() && from >= 9 && to < 15;
    }

    @Override public String toString() {
        return !known() ? "unknown" : "javac " + (from > 0 ? from : "1") + (to == OPEN ? " or later" : " to " + to);
    }

    private static final class Marks {
        String name;
        boolean enumeration;
        boolean values;
        boolean closer;
        boolean anonymous;
        boolean anonymousStatic;
        boolean enclosed;
    }

    /**
     * @param classes the class files of one unit
     * @param release the Java release of the unit's class files; no older javac built them
     */
    static Built of(Collection<byte[]> classes, int release) {
        int from = 0;
        int to = OPEN;
        for (byte[] bytes : classes) {
            Marks marks = read(bytes);
            if (marks.closer) {
                from = Math.max(from, 9);
                to = Math.min(to, 10);
            }
            if (marks.enumeration) {
                if (marks.values) {
                    from = Math.max(from, 15);
                } else {
                    to = Math.min(to, 14);
                }
            }
            if (marks.anonymous) {
                if (marks.anonymousStatic) {
                    to = Math.min(to, 8);
                } else if (!marks.enclosed) {
                    from = Math.max(from, 9);
                }
            }
        }
        if (from > 0 || to < OPEN) {
            from = Math.max(from, release);
        }
        return new Built(from, to);
    }

    private static Marks read(byte[] bytes) {
        Marks marks = new Marks();
        new ClassReader(bytes).accept(new ClassVisitor(Opcodes.ASM9) {
            @Override public void visit(int version, int access, String name, String signature, String superName, String[] interfaces) {
                marks.name = name;
                marks.enumeration = (access & Opcodes.ACC_ENUM) != 0 && "java/lang/Enum".equals(superName);
            }

            @Override public FieldVisitor visitField(int access, String name, String descriptor, String signature, Object value) {
                marks.enclosed |= (access & Opcodes.ACC_SYNTHETIC) != 0 && name.startsWith("this$");
                return null;
            }

            @Override public void visitInnerClass(String name, String outerName, String innerName, int access) {
                // A synthetic class (an enum switch map, an access constructor tag) is static with every javac.
                if (name.equals(marks.name) && innerName == null && (access & Opcodes.ACC_SYNTHETIC) == 0) {
                    marks.anonymous = true;
                    marks.anonymousStatic = (access & Opcodes.ACC_STATIC) != 0;
                }
            }

            @Override public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String[] exceptions) {
                boolean hidden = (access & Opcodes.ACC_SYNTHETIC) != 0 && (access & Opcodes.ACC_STATIC) != 0;
                marks.values |= hidden && name.equals("$values") && descriptor.equals("()[L" + marks.name + ";");
                marks.closer |= hidden && name.equals("$closeResource")
                        && descriptor.equals("(Ljava/lang/Throwable;Ljava/lang/AutoCloseable;)V");
                return null;
            }
        }, ClassReader.SKIP_CODE | ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
        return marks;
    }
}
