package lunardeobf;

import com.sun.source.tree.ClassTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.MethodTree;
import com.sun.source.tree.Tree;
import com.sun.source.util.TreeScanner;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodNode;

/**
 * Two methods of one name whose parameters are classes of the same simple name in different
 * packages, {@code set(a.Codec c)} and {@code set(b.Codec c)}. A decompiler writes both as
 * {@code set(Codec c)}, which javac takes for one method declared twice. The original's
 * descriptors, in the order of the declarations, tell which class each one means.
 */
final class SameNamed {
    private SameNamed() {
    }

    static boolean apply(Path source, CompilePool.Outcome outcome, Supplier<Map<String, ClassNode>> originals) {
        boolean twice = false;
        for (String[] diagnostic : outcome.diagnostics) {
            twice |= diagnostic[0].equals("compiler.err.already.defined") && diagnostic.length > 3 && diagnostic[3] != null
                    && diagnostic[3].startsWith("method ");
        }
        if (!twice) {
            return false;
        }
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            String mended = qualified(text, originals.get());
            if (mended == null) {
                return false;
            }
            Files.writeString(source, mended, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }

    /** The source with the parameter types of such methods written with their packages, or null when there are none. */
    static String qualified(String text, Map<String, ClassNode> originals) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null || originals == null) {
            return null;
        }
        String home = parsed.unit.getPackageName() == null ? "" : parsed.unit.getPackageName().toString().replace('.', '/') + "/";
        new TreeScanner<Void, String>() {
            @Override public Void visitClass(ClassTree node, String outer) {
                if (node.getSimpleName().length() == 0) {
                    return super.visitClass(node, null);
                }
                String name = outer == null ? null : outer.isEmpty() ? home + node.getSimpleName() : outer + "$" + node.getSimpleName();
                ClassNode original = name == null ? null : originals.get(name);
                Map<String, List<MethodTree>> declared = new LinkedHashMap<>();
                for (Tree member : original == null ? List.<Tree>of() : node.getMembers()) {
                    if (member instanceof MethodTree method && method.getReturnType() != null) {
                        declared.computeIfAbsent(method.getName() + "/" + method.getParameters().size(), key -> new ArrayList<>()).add(method);
                    }
                }
                for (Map.Entry<String, List<MethodTree>> same : declared.entrySet()) {
                    List<MethodNode> compiled = new ArrayList<>();
                    for (MethodNode method : original.methods) {
                        if ((method.access & (Opcodes.ACC_SYNTHETIC | Opcodes.ACC_BRIDGE)) == 0
                                && same.getKey().equals(method.name + "/" + Type.getArgumentTypes(method.desc).length)) {
                            compiled.add(method);
                        }
                    }
                    List<MethodTree> methods = same.getValue();
                    boolean clash = false;
                    for (int i = 0; i < methods.size(); i++) {
                        for (int j = i + 1; j < methods.size(); j++) {
                            clash |= types(parsed, methods.get(i)).equals(types(parsed, methods.get(j)));
                        }
                    }
                    for (int i = 0; clash && compiled.size() == methods.size() && i < methods.size(); i++) {
                        Type[] types = Type.getArgumentTypes(compiled.get(i).desc);
                        for (int at = 0; at < types.length; at++) {
                            Tree written = methods.get(i).getParameters().get(at).getType();
                            String internal = types[at].getSort() == Type.OBJECT ? types[at].getInternalName() : "";
                            String simple = internal.substring(Math.max(internal.lastIndexOf('/'), internal.lastIndexOf('$')) + 1);
                            if (written instanceof IdentifierTree named && named.getName().contentEquals(simple) && internal.indexOf('/') >= 0) {
                                com.sun.source.tree.VariableTree parameter = methods.get(i).getParameters().get(at);
                                String marks = parsed.text.substring(parsed.start(parameter), parsed.start(written)).trim();
                                String owner = internal.substring(0, internal.length() - simple.length()).replace('/', '.').replace('$', '.');
                                // An annotation in front of a name with its package is one of the parameter; the original has it on the type alone.
                                if (!marks.isEmpty() && parameter.getModifiers().getFlags().isEmpty() && onTypeAlone(compiled.get(i), at)) {
                                    parsed.edits.add(new Object[] {parsed.start(parameter), parsed.end(written), owner + marks + " " + simple});
                                } else {
                                    parsed.edits.add(new Object[] {parsed.start(written), parsed.end(written), owner + simple});
                                }
                            }
                        }
                    }
                }
                return super.visitClass(node, name);
            }
        }.scan(parsed.unit, "");
        return parsed.result();
    }

    /** Whether the parameter's type carries annotations in the original and the parameter itself none. */
    private static boolean onTypeAlone(MethodNode method, int parameter) {
        for (List<org.objectweb.asm.tree.AnnotationNode>[] of : List.of(
                method.visibleParameterAnnotations == null ? new List[0] : method.visibleParameterAnnotations,
                method.invisibleParameterAnnotations == null ? new List[0] : method.invisibleParameterAnnotations)) {
            if (parameter < of.length && of[parameter] != null && !of[parameter].isEmpty()) {
                return false;
            }
        }
        boolean typed = false;
        for (List<org.objectweb.asm.tree.TypeAnnotationNode> of : List.of(
                method.visibleTypeAnnotations == null ? List.<org.objectweb.asm.tree.TypeAnnotationNode>of() : method.visibleTypeAnnotations,
                method.invisibleTypeAnnotations == null ? List.<org.objectweb.asm.tree.TypeAnnotationNode>of() : method.invisibleTypeAnnotations)) {
            for (org.objectweb.asm.tree.TypeAnnotationNode one : of) {
                org.objectweb.asm.TypeReference where = new org.objectweb.asm.TypeReference(one.typeRef);
                typed |= where.getSort() == org.objectweb.asm.TypeReference.METHOD_FORMAL_PARAMETER
                        && where.getFormalParameterIndex() == parameter;
            }
        }
        return typed;
    }

    private static List<String> types(SourceForms.Parsed parsed, MethodTree method) {
        List<String> types = new ArrayList<>();
        for (com.sun.source.tree.VariableTree parameter : method.getParameters()) {
            types.add(parsed.text(parameter.getType()));
        }
        return types;
    }
}
