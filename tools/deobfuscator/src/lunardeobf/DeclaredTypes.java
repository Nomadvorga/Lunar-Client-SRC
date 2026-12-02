package lunardeobf;

import com.sun.source.tree.ClassTree;
import com.sun.source.tree.CompilationUnitTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.MemberSelectTree;
import com.sun.source.tree.MethodTree;
import com.sun.source.tree.ParameterizedTypeTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.VariableTree;
import com.sun.source.util.JavacTask;
import com.sun.source.util.SourcePositions;
import com.sun.source.util.TreeScanner;
import com.sun.source.util.Trees;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaCompiler;
import javax.tools.JavaFileObject;
import javax.tools.SimpleJavaFileObject;
import javax.tools.ToolProvider;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InvokeDynamicInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

/**
 * Local variables a decompiler declared with the class they are created as, where the original
 * declared an interface or a superclass: {@code ArrayList<String> a = new ArrayList<>()} for
 * {@code List<String> a = new ArrayList<>()}. The declared type is not in the class file, but it
 * shows where the variable is handed to a lambda (the lambda takes a {@code List}) and where a
 * method is called on it ({@code Map.put}, not {@code EnumMap.put}). Those places name the type
 * to declare; whether it is the right one is for the comparison to say.
 */
final class DeclaredTypes {
    private DeclaredTypes() {
    }

    /** The source with such locals declared as the original uses them, or null when nothing calls for it. */
    static String refine(String text, Map<String, ClassNode> originals, Map<String, ClassNode> compiled, ClassDiff.Result result) {
        // Per source method name: the type a local is declared with, to the type to declare instead.
        Map<String, Map<String, String>> wanted = new TreeMap<>();
        for (List<String> differing : result.differingMethods) {
            ClassNode original = originals.get(differing.get(0));
            ClassNode rebuilt = compiled.get(differing.get(0));
            MethodNode first = original == null ? null : method(original, result.originalName(differing), differing.get(2));
            MethodNode second = rebuilt == null ? null : method(rebuilt, differing.get(1), differing.get(2));
            if (first == null || second == null) {
                continue;
            }
            Map<String, String> pairs = new HashMap<>();
            captures(first, second, pairs);
            created(first, second, pairs);
            receivers(first, second, pairs);
            if (!pairs.isEmpty()) {
                wanted.computeIfAbsent(sourceName(differing.get(1)), k -> new HashMap<>()).putAll(pairs);
            }
        }
        if (wanted.isEmpty()) {
            return null;
        }
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        JavaFileObject file = new SimpleJavaFileObject(URI.create("string:///Unit.java"), JavaFileObject.Kind.SOURCE) {
            @Override public CharSequence getCharContent(boolean ignoreEncodingErrors) {
                return text;
            }
        };
        // A diagnostic listener is what makes javac record end positions.
        DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
        // {start, end, replacement}
        List<Object[]> edits = new ArrayList<>();
        try {
            JavacTask task = (JavacTask) compiler.getTask(null, null, diagnostics, List.of("-proc:none"), null, List.of(file));
            SourcePositions positions = Trees.instance(task).getSourcePositions();
            for (CompilationUnitTree unit : task.parse()) {
                new TreeScanner<Void, Map<String, String>>() {
                    @Override public Void visitMethod(MethodTree method, Map<String, String> pairs) {
                        return super.visitMethod(method, wanted.get(method.getName().toString()));
                    }

                    @Override public Void visitClass(ClassTree declared, Map<String, String> pairs) {
                        // A class inside a method starts over: its methods have names of their own.
                        return super.visitClass(declared, null);
                    }

                    @Override public Void visitVariable(VariableTree variable, Map<String, String> pairs) {
                        Tree type = variable.getType();
                        Tree named = type instanceof ParameterizedTypeTree parameterized ? parameterized.getType() : type;
                        if (pairs != null && variable.getInitializer() != null
                                && (named instanceof IdentifierTree || named instanceof MemberSelectTree)) {
                            int start = (int) positions.getStartPosition(unit, named);
                            int end = (int) positions.getEndPosition(unit, named);
                            if (start >= 0 && end > start) {
                                String shown = text.substring(start, end);
                                String instead = pairs.get(shown.substring(shown.lastIndexOf('.') + 1));
                                if (instead != null) {
                                    edits.add(new Object[] {start, end, instead});
                                }
                            }
                        }
                        return super.visitVariable(variable, pairs);
                    }
                }.scan(unit, null);
            }
        } catch (IOException | RuntimeException e) {
            return null;
        }
        if (edits.isEmpty()) {
            return null;
        }
        edits.sort((a, b) -> Integer.compare((int) b[0], (int) a[0]));
        StringBuilder out = new StringBuilder(text);
        for (Object[] edit : edits) {
            out.replace((int) edit[0], (int) edit[1], (String) edit[2]);
        }
        return out.toString();
    }

    private static MethodNode method(ClassNode node, String name, String desc) {
        for (MethodNode method : node.methods) {
            if (method.name.equals(name) && method.desc.equals(desc)) {
                return method;
            }
        }
        return null;
    }

    /** The method a lambda body is written in; for other methods their own name. */
    private static String sourceName(String name) {
        if (name.startsWith("lambda$") && name.lastIndexOf('$') > 7) {
            String outer = name.substring(7, name.lastIndexOf('$'));
            return outer.equals("new") ? "<init>" : outer;
        }
        return name;
    }

    private static String simple(String internalName) {
        return internalName.substring(Math.max(internalName.lastIndexOf('/'), internalName.lastIndexOf('$')) + 1);
    }

    private static void pair(Type declared, Type instead, Map<String, String> pairs) {
        if (declared.getSort() == Type.OBJECT && instead.getSort() == Type.OBJECT && !declared.equals(instead)) {
            pairs.putIfAbsent(simple(declared.getInternalName()), instead.getClassName().replace('$', '.'));
        }
    }

    /** Values handed to a lambda or method reference as another type than the original hands them over as. */
    private static void captures(MethodNode original, MethodNode rebuilt, Map<String, String> pairs) {
        List<InvokeDynamicInsnNode> first = dynamic(original);
        List<InvokeDynamicInsnNode> second = dynamic(rebuilt);
        if (first.size() != second.size()) {
            return;
        }
        for (int i = 0; i < first.size(); i++) {
            Type[] wanted = Type.getArgumentTypes(first.get(i).desc);
            Type[] found = Type.getArgumentTypes(second.get(i).desc);
            if (!first.get(i).name.equals(second.get(i).name) || wanted.length != found.length) {
                continue;
            }
            for (int arg = 0; arg < wanted.length; arg++) {
                pair(found[arg], wanted[arg], pairs);
            }
        }
    }

    /** Values an anonymous class takes along as another type than the original's takes them. */
    private static void created(MethodNode original, MethodNode rebuilt, Map<String, String> pairs) {
        List<MethodInsnNode> first = anonymous(original);
        List<MethodInsnNode> second = anonymous(rebuilt);
        if (first.size() != second.size()) {
            return;
        }
        for (int i = 0; i < first.size(); i++) {
            Type[] wanted = Type.getArgumentTypes(first.get(i).desc);
            Type[] found = Type.getArgumentTypes(second.get(i).desc);
            for (int arg = 0; arg < wanted.length && wanted.length == found.length; arg++) {
                pair(found[arg], wanted[arg], pairs);
            }
        }
    }

    private static List<MethodInsnNode> anonymous(MethodNode method) {
        List<MethodInsnNode> out = new ArrayList<>();
        for (AbstractInsnNode insn : method.instructions) {
            if (insn instanceof MethodInsnNode call && call.name.equals("<init>") && call.owner.matches(".*\\$\\d+")) {
                out.add(call);
            }
        }
        return out;
    }

    private static List<InvokeDynamicInsnNode> dynamic(MethodNode method) {
        List<InvokeDynamicInsnNode> out = new ArrayList<>();
        for (AbstractInsnNode insn : method.instructions) {
            if (insn instanceof InvokeDynamicInsnNode indy) {
                out.add(indy);
            }
        }
        return out;
    }

    /** Methods called on one class in the original and, under the same name, on another one in the rebuilt code. */
    private static void receivers(MethodNode original, MethodNode rebuilt, Map<String, String> pairs) {
        receivers(owners(original, false), owners(rebuilt, false), pairs);
        // Methods of one name told apart by what they take: apply(int) of a family beside apply(family) of a template.
        receivers(owners(original, true), owners(rebuilt, true), pairs);
    }

    private static void receivers(Map<String, Set<String>> first, Map<String, Set<String>> second, Map<String, String> pairs) {
        for (Map.Entry<String, Set<String>> called : first.entrySet()) {
            Set<String> wanted = new HashSet<>(called.getValue());
            Set<String> found = new HashSet<>(second.getOrDefault(called.getKey(), Set.of()));
            Set<String> shared = new HashSet<>(wanted);
            shared.retainAll(found);
            wanted.removeAll(shared);
            found.removeAll(shared);
            if (wanted.size() == 1 && found.size() == 1) {
                pair(Type.getObjectType(found.iterator().next()), Type.getObjectType(wanted.iterator().next()), pairs);
            }
            // A class only the rebuilt code calls it on, beside the one both do: the original has a single receiver type.
            if (wanted.isEmpty() && found.size() == 1 && shared.size() == 1) {
                pair(Type.getObjectType(found.iterator().next()), Type.getObjectType(shared.iterator().next()), pairs);
            }
        }
    }

    private static Map<String, Set<String>> owners(MethodNode method, boolean taking) {
        Map<String, Set<String>> out = new HashMap<>();
        for (AbstractInsnNode insn : method.instructions) {
            if (insn instanceof MethodInsnNode call && !call.owner.startsWith("[")
                    && (call.getOpcode() == Opcodes.INVOKEVIRTUAL || call.getOpcode() == Opcodes.INVOKEINTERFACE)) {
                out.computeIfAbsent(taking ? call.name + call.desc.substring(0, call.desc.indexOf(')') + 1) : call.name, k -> new HashSet<>())
                        .add(call.owner);
            }
        }
        return out;
    }
}
