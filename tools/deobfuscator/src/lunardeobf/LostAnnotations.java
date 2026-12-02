package lunardeobf;

import com.sun.source.tree.AnnotatedTypeTree;
import com.sun.source.tree.AnnotationTree;
import com.sun.source.tree.ArrayTypeTree;
import com.sun.source.tree.ClassTree;
import com.sun.source.tree.CompilationUnitTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.MemberSelectTree;
import com.sun.source.tree.MethodTree;
import com.sun.source.tree.ModifiersTree;
import com.sun.source.tree.ParameterizedTypeTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.VariableTree;
import com.sun.source.tree.WildcardTree;
import com.sun.source.util.JavacTask;
import com.sun.source.util.SourcePositions;
import com.sun.source.util.Trees;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaCompiler;
import javax.tools.JavaFileObject;
import javax.tools.SimpleJavaFileObject;
import javax.tools.ToolProvider;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.TypePath;
import org.objectweb.asm.TypeReference;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeAnnotationNode;

/**
 * Writes back annotations the original classes carry and the decompiled source lost:
 * annotations inside a type ({@code String @NotNull [] names}, {@code Supplier<@NotNull T>}), which
 * decompilers print only at the front of a declaration, and annotations on a constructor without
 * parameters and without code, which decompilers leave out as the default one.
 */
final class LostAnnotations {
    private LostAnnotations() {
    }

    private record Edit(int start, int end, String text) {
        Edit(int at, String text) {
            this(at, at, text);
        }
    }

    /** The source with the lost annotations in place, or null when none can be placed. */
    static String refine(String text, Map<String, ClassNode> originals, Map<String, ClassNode> compiled) {
        boolean any = false;
        for (ClassNode original : originals.values()) {
            ClassNode rebuilt = compiled.get(original.name);
            any |= rebuilt != null && lost(original, rebuilt);
        }
        if (!any) {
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
        Set<Edit> edits = new LinkedHashSet<>();
        try {
            JavacTask task = (JavacTask) compiler.getTask(null, null, diagnostics, List.of("-proc:none"), null, List.of(file));
            SourcePositions positions = Trees.instance(task).getSourcePositions();
            for (CompilationUnitTree unit : task.parse()) {
                Placer placer = new Placer(text, unit, positions, edits);
                for (Tree type : unit.getTypeDecls()) {
                    if (type instanceof ClassTree declared) {
                        placer.walk(declared, declared.getSimpleName().toString(), originals, compiled);
                    }
                }
            }
        } catch (IOException | RuntimeException e) {
            return null;
        }
        if (edits.isEmpty()) {
            return null;
        }
        List<Edit> ordered = new ArrayList<>(edits);
        ordered.sort(Comparator.comparingInt(Edit::start).reversed());
        StringBuilder out = new StringBuilder(text);
        int limit = text.length();
        for (Edit edit : ordered) {
            if (edit.end() > limit) {
                return null;
            }
            out.replace(edit.start(), edit.end(), edit.text());
            limit = edit.start();
        }
        return out.toString();
    }

    private static boolean lost(ClassNode original, ClassNode rebuilt) {
        if (!missing(typeAnnotations(original.visibleTypeAnnotations, original.invisibleTypeAnnotations),
                typeAnnotations(rebuilt.visibleTypeAnnotations, rebuilt.invisibleTypeAnnotations)).isEmpty()) {
            return true;
        }
        for (FieldNode field : original.fields) {
            for (FieldNode other : rebuilt.fields) {
                if (other.name.equals(field.name) && other.desc.equals(field.desc)
                        && differ(typeAnnotations(field.visibleTypeAnnotations, field.invisibleTypeAnnotations),
                                typeAnnotations(other.visibleTypeAnnotations, other.invisibleTypeAnnotations),
                                declared(field.visibleAnnotations, field.invisibleAnnotations),
                                declared(other.visibleAnnotations, other.invisibleAnnotations))) {
                    return true;
                }
            }
        }
        for (MethodNode method : original.methods) {
            MethodNode other = method(rebuilt, method.name, method.desc);
            if (other == null) {
                continue;
            }
            Set<String> otherDeclared = declared(other.visibleAnnotations, other.invisibleAnnotations);
            for (int i = 0; i < Type.getArgumentTypes(method.desc).length; i++) {
                otherDeclared.addAll(declaredOnParameter(other, i));
            }
            // Which parameter an annotation is declared on is sorted out with the source at hand.
            if (differ(typeAnnotations(method.visibleTypeAnnotations, method.invisibleTypeAnnotations),
                    typeAnnotations(other.visibleTypeAnnotations, other.invisibleTypeAnnotations), Set.of(), otherDeclared)
                    || !lostOnDefaultConstructor(original, method, other).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    /** Whether a type annotation is missing, or stands in front of a declaration it was not in front of. */
    private static boolean differ(List<TypeAnnotationNode> original, List<TypeAnnotationNode> rebuilt, Set<String> declared,
            Set<String> rebuiltDeclared) {
        if (!missing(original, rebuilt).isEmpty()) {
            return true;
        }
        for (TypeAnnotationNode node : original) {
            if (node.typePath == null && rebuiltDeclared.contains(node.desc) && !declared.contains(node.desc)) {
                return true;
            }
        }
        return false;
    }

    private static Set<String> declared(List<AnnotationNode> visible, List<AnnotationNode> invisible) {
        Set<String> out = new HashSet<>();
        for (List<AnnotationNode> list : List.of(orEmpty(visible), orEmpty(invisible))) {
            for (AnnotationNode node : list) {
                out.add(node.desc);
            }
        }
        return out;
    }

    /** Empty when the class file does not list annotations for every parameter of the descriptor. */
    private static Set<String> declaredOnParameter(MethodNode method, int index) {
        int count = Type.getArgumentTypes(method.desc).length;
        List<AnnotationNode> visible = method.visibleParameterAnnotations != null && method.visibleParameterAnnotations.length == count
                ? method.visibleParameterAnnotations[index] : null;
        List<AnnotationNode> invisible = method.invisibleParameterAnnotations != null
                && method.invisibleParameterAnnotations.length == count ? method.invisibleParameterAnnotations[index] : null;
        return declared(visible, invisible);
    }

    private static MethodNode method(ClassNode node, String name, String desc) {
        for (MethodNode method : node.methods) {
            if (method.name.equals(name) && method.desc.equals(desc)) {
                return method;
            }
        }
        return null;
    }

    private static List<TypeAnnotationNode> typeAnnotations(List<TypeAnnotationNode> visible, List<TypeAnnotationNode> invisible) {
        List<TypeAnnotationNode> all = new ArrayList<>();
        if (visible != null) {
            all.addAll(visible);
        }
        if (invisible != null) {
            all.addAll(invisible);
        }
        return all;
    }

    private static String key(TypeAnnotationNode node) {
        return node.typeRef + " " + node.typePath + " " + node.desc;
    }

    /** Annotations without elements that the first list has and the second has not. */
    private static List<TypeAnnotationNode> missing(List<TypeAnnotationNode> original, List<TypeAnnotationNode> rebuilt) {
        Set<String> have = new HashSet<>();
        for (TypeAnnotationNode node : rebuilt) {
            have.add(key(node));
        }
        List<TypeAnnotationNode> out = new ArrayList<>();
        for (TypeAnnotationNode node : original) {
            if (!have.contains(key(node)) && (node.values == null || node.values.isEmpty())) {
                out.add(node);
            }
        }
        return out;
    }

    /**
     * Element-free annotations of an empty {@code <init>()} that the rebuilt one lacks. An enum's
     * constructor without parameters takes the constant's name and number in the class file.
     */
    private static List<String> lostOnDefaultConstructor(ClassNode owner, MethodNode original, MethodNode rebuilt) {
        List<String> out = new ArrayList<>();
        String hidden = (owner.access & Opcodes.ACC_ENUM) != 0 ? "(Ljava/lang/String;I)V" : "()V";
        if (!original.name.equals("<init>") || !original.desc.equals(hidden)) {
            return out;
        }
        Set<String> have = new HashSet<>();
        for (List<AnnotationNode> list : List.of(orEmpty(rebuilt.visibleAnnotations), orEmpty(rebuilt.invisibleAnnotations))) {
            for (AnnotationNode node : list) {
                have.add(node.desc);
            }
        }
        for (List<AnnotationNode> list : List.of(orEmpty(original.visibleAnnotations), orEmpty(original.invisibleAnnotations))) {
            for (AnnotationNode node : list) {
                if (!have.contains(node.desc) && (node.values == null || node.values.isEmpty())) {
                    out.add(node.desc);
                }
            }
        }
        return out;
    }

    private static <T> List<T> orEmpty(List<T> list) {
        return list == null ? List.of() : list;
    }

    private static String written(String desc) {
        return "@" + Type.getType(desc).getClassName().replace('$', '.');
    }

    private static final class Placer {
        final String text;
        final CompilationUnitTree unit;
        final SourcePositions positions;
        final Set<Edit> edits;

        Placer(String text, CompilationUnitTree unit, SourcePositions positions, Set<Edit> edits) {
            this.text = text;
            this.unit = unit;
            this.positions = positions;
            this.edits = edits;
        }

        void walk(ClassTree declared, String path, Map<String, ClassNode> originals, Map<String, ClassNode> compiled) {
            for (Tree member : declared.getMembers()) {
                if (member instanceof ClassTree nested && !nested.getSimpleName().isEmpty()) {
                    walk(nested, path + "." + nested.getSimpleName(), originals, compiled);
                }
            }
            ClassNode original = null;
            for (ClassNode candidate : originals.values()) {
                if (candidate.name.substring(candidate.name.lastIndexOf('/') + 1).replace('$', '.').equals(path)) {
                    original = candidate;
                }
            }
            ClassNode rebuilt = original == null ? null : compiled.get(original.name);
            if (rebuilt == null) {
                return;
            }
            for (TypeAnnotationNode lost : missing(typeAnnotations(original.visibleTypeAnnotations, original.invisibleTypeAnnotations),
                    typeAnnotations(rebuilt.visibleTypeAnnotations, rebuilt.invisibleTypeAnnotations))) {
                TypeReference reference = new TypeReference(lost.typeRef);
                if (reference.getSort() != TypeReference.CLASS_EXTENDS) {
                    continue;
                }
                int index = reference.getSuperTypeIndex();
                Tree superType = index < 0 ? declared.getExtendsClause()
                        : index < declared.getImplementsClause().size() ? declared.getImplementsClause().get(index) : null;
                if (superType != null) {
                    place(superType, lost.typePath, 0, true, written(lost.desc));
                }
            }
            for (FieldNode field : original.fields) {
                for (FieldNode other : rebuilt.fields) {
                    if (!other.name.equals(field.name) || !other.desc.equals(field.desc)) {
                        continue;
                    }
                    for (Tree member : declared.getMembers()) {
                        if (member instanceof VariableTree variable && variable.getName().contentEquals(field.name)) {
                            restore(TypeReference.FIELD, -1, typeAnnotations(field.visibleTypeAnnotations, field.invisibleTypeAnnotations),
                                    typeAnnotations(other.visibleTypeAnnotations, other.invisibleTypeAnnotations),
                                    declared(field.visibleAnnotations, field.invisibleAnnotations),
                                    declared(other.visibleAnnotations, other.invisibleAnnotations),
                                    variable.getType(), variable.getModifiers(), Type.getType(field.desc));
                        }
                    }
                }
            }
            boolean hasConstructor = false;
            for (Tree member : declared.getMembers()) {
                hasConstructor |= member instanceof MethodTree method && method.getName().contentEquals("<init>");
            }
            for (MethodNode method : original.methods) {
                MethodNode other = method(rebuilt, method.name, method.desc);
                if (other == null) {
                    continue;
                }
                List<String> onConstructor = lostOnDefaultConstructor(original, method, other);
                if (!onConstructor.isEmpty() && !hasConstructor
                        && (declared.getKind() == Tree.Kind.CLASS || declared.getKind() == Tree.Kind.ENUM)) {
                    declareConstructor(declared, method.access, onConstructor);
                }
                List<TypeAnnotationNode> mine = typeAnnotations(method.visibleTypeAnnotations, method.invisibleTypeAnnotations);
                List<TypeAnnotationNode> theirs = typeAnnotations(other.visibleTypeAnnotations, other.invisibleTypeAnnotations);
                if (mine.isEmpty()) {
                    continue;
                }
                MethodTree tree = find(declared, method);
                if (tree == null) {
                    continue;
                }
                if (tree.getReturnType() != null) {
                    restore(TypeReference.METHOD_RETURN, -1, mine, theirs, declared(method.visibleAnnotations, method.invisibleAnnotations),
                            declared(other.visibleAnnotations, other.invisibleAnnotations), tree.getReturnType(), tree.getModifiers(),
                            Type.getReturnType(method.desc));
                }
                Type[] parameters = Type.getArgumentTypes(method.desc);
                for (int i = 0; i < parameters.length; i++) {
                    VariableTree parameter = tree.getParameters().get(i);
                    restore(TypeReference.METHOD_FORMAL_PARAMETER, i, mine, theirs, declaredOnParameter(method, i),
                            declaredOnParameter(other, i), parameter.getType(), parameter.getModifiers(), parameters[i]);
                }
            }
        }

        /** Puts back the type annotations of one declaration: a field, a method's return type or a parameter. */
        private void restore(int sort, int parameter, List<TypeAnnotationNode> original, List<TypeAnnotationNode> rebuilt,
                Set<String> declared, Set<String> rebuiltDeclared, Tree type, ModifiersTree modifiers, Type descriptor) {
            Set<String> have = new HashSet<>();
            for (TypeAnnotationNode node : rebuilt) {
                have.add(key(node));
            }
            for (TypeAnnotationNode node : original) {
                TypeReference reference = new TypeReference(node.typeRef);
                if (reference.getSort() != sort || parameter >= 0 && reference.getFormalParameterIndex() != parameter
                        || node.values != null && !node.values.isEmpty()) {
                    continue;
                }
                boolean lost = !have.contains(key(node));
                // In front of the declaration the annotation also counts for the declaration itself.
                boolean misplaced = node.typePath == null && rebuiltDeclared.contains(node.desc) && !declared.contains(node.desc);
                if (!lost && !misplaced) {
                    continue;
                }
                Tree bare = type;
                while (bare instanceof AnnotatedTypeTree annotated) {
                    bare = annotated.getUnderlyingType();
                }
                if (node.typePath == null && !(bare instanceof ArrayTypeTree)) {
                    if (!declared.contains(node.desc) && qualify(bare, descriptor, written(node.desc))) {
                        if (misplaced) {
                            undeclare(modifiers, node.desc);
                        }
                    } else if (!declared.contains(node.desc) && lost && variable(bare, descriptor)) {
                        int start = (int) positions.getStartPosition(unit, type);
                        edits.add(new Edit(start, start, written(node.desc) + " "));
                    }
                } else if (lost) {
                    place(type, node.typePath, 0, true, written(node.desc));
                }
            }
        }

        /**
         * Writes a type with its package, the only spelling in which an annotation belongs to the type
         * alone: {@code java.util.@A List<String> x} against {@code @A List<String> x}.
         */
        private boolean qualify(Tree type, Type descriptor, String annotation) {
            Tree named = type instanceof ParameterizedTypeTree parameterized ? parameterized.getType() : type;
            if (descriptor.getSort() != Type.OBJECT || !(named instanceof IdentifierTree) && !(named instanceof MemberSelectTree)) {
                return false;
            }
            int start = (int) positions.getStartPosition(unit, named);
            int end = (int) positions.getEndPosition(unit, named);
            String internal = descriptor.getInternalName();
            int split = Math.max(internal.lastIndexOf('/'), internal.lastIndexOf('$'));
            String simple = internal.substring(split + 1);
            if (start < 0 || end <= start || split < 0) {
                return false;
            }
            String shown = text.substring(start, end);
            // A type variable is written where the descriptor has its bound.
            if (!shown.substring(shown.lastIndexOf('.') + 1).trim().equals(simple)) {
                return false;
            }
            edits.add(new Edit(start, end, internal.substring(0, split + 1).replace('/', '.').replace('$', '.') + annotation + " " + simple));
            return true;
        }

        /** Whether the type is written as a plain name that is not the class of the descriptor: a type variable, which takes no package. */
        private boolean variable(Tree type, Type descriptor) {
            int start = (int) positions.getStartPosition(unit, type);
            int end = (int) positions.getEndPosition(unit, type);
            if (descriptor.getSort() != Type.OBJECT || !(type instanceof IdentifierTree) || start < 0 || end <= start) {
                return false;
            }
            String internal = descriptor.getInternalName();
            return !text.substring(start, end).equals(internal.substring(Math.max(internal.lastIndexOf('/'), internal.lastIndexOf('$')) + 1));
        }

        private void undeclare(ModifiersTree modifiers, String desc) {
            String simple = Type.getType(desc).getInternalName();
            simple = simple.substring(Math.max(simple.lastIndexOf('/'), simple.lastIndexOf('$')) + 1);
            for (AnnotationTree annotation : modifiers.getAnnotations()) {
                String name = String.valueOf(annotation.getAnnotationType());
                int start = (int) positions.getStartPosition(unit, annotation);
                int end = (int) positions.getEndPosition(unit, annotation);
                if (name.substring(name.lastIndexOf('.') + 1).equals(simple) && annotation.getArguments().isEmpty() && start >= 0 && end > start) {
                    while (end < text.length() && Character.isWhitespace(text.charAt(end))) {
                        end++;
                    }
                    edits.add(new Edit(start, end, ""));
                    return;
                }
            }
        }

        /** The one method of the class with this name and these parameter types as written. */
        private MethodTree find(ClassTree declared, MethodNode method) {
            List<String> wanted = SourceSplicer.simpleTypes(method.desc);
            List<MethodTree> sameShape = new ArrayList<>();
            List<MethodTree> sameTypes = new ArrayList<>();
            for (Tree member : declared.getMembers()) {
                if (!(member instanceof MethodTree candidate) || !candidate.getName().contentEquals(method.name)
                        || candidate.getParameters().size() != wanted.size() || positions.getStartPosition(unit, candidate) < 0) {
                    continue;
                }
                sameShape.add(candidate);
                List<String> params = new ArrayList<>();
                for (VariableTree parameter : candidate.getParameters()) {
                    params.add(SourceSplicer.simpleType(String.valueOf(parameter.getType())));
                }
                if (params.equals(wanted)) {
                    sameTypes.add(candidate);
                }
            }
            // A parameter of a type variable is written differently from its descriptor.
            return sameShape.size() == 1 ? sameShape.get(0) : sameTypes.size() == 1 ? sameTypes.get(0) : null;
        }

        private void declareConstructor(ClassTree declared, int access, List<String> annotations) {
            int end = (int) positions.getEndPosition(unit, declared);
            if (end <= 0 || text.charAt(end - 1) != '}') {
                return;
            }
            int lineStart = text.lastIndexOf('\n', end - 1) + 1;
            String indent = text.substring(lineStart, end - 1).isBlank() ? text.substring(lineStart, end - 1) : "";
            StringBuilder constructor = new StringBuilder();
            for (String desc : annotations) {
                constructor.append(indent).append("   ").append(written(desc)).append('\n');
            }
            String visibility = (access & Opcodes.ACC_PUBLIC) != 0 ? "public " : (access & Opcodes.ACC_PROTECTED) != 0 ? "protected "
                    : (access & Opcodes.ACC_PRIVATE) != 0 ? "private " : "";
            constructor.append(indent).append("   ").append(visibility).append(declared.getSimpleName()).append("() {\n")
                    .append(indent).append("   }\n");
            edits.add(new Edit(lineStart, constructor.toString()));
        }

        /**
         * Follows a type path from a written type to the place its annotation goes.
         *
         * @param outermost whether the type is the declaration's own type, where a path that ends here
         *        would name an annotation at the front of the declaration, which is not lost
         */
        private void place(Tree type, TypePath path, int step, boolean outermost, String annotation) {
            int length = path == null ? 0 : path.getLength();
            Tree element = type;
            int dimensions = 0;
            while (true) {
                if (element instanceof AnnotatedTypeTree annotated) {
                    element = annotated.getUnderlyingType();
                } else if (element instanceof ArrayTypeTree array) {
                    element = array.getType();
                    dimensions++;
                } else {
                    break;
                }
            }
            if (dimensions > 0) {
                int into = 0;
                while (step + into < length && into < dimensions && path.getStep(step + into) == TypePath.ARRAY_ELEMENT) {
                    into++;
                }
                if (into < dimensions) {
                    // The path ends at an array type: its annotation stands in front of its brackets.
                    if (step + into == length) {
                        int bracket = bracket((int) positions.getEndPosition(unit, element), into);
                        if (bracket >= 0) {
                            edits.add(new Edit(bracket, " " + annotation + " "));
                        }
                    }
                    return;
                }
                step += into;
                outermost = false;
            }
            if (step == length) {
                if (outermost) {
                    return;
                }
                Tree named = element instanceof ParameterizedTypeTree parameterized ? parameterized.getType() : element;
                int at = named instanceof MemberSelectTree select
                        ? text.indexOf('.', (int) positions.getEndPosition(unit, select.getExpression())) + 1
                        : (int) positions.getStartPosition(unit, named);
                if (at > 0) {
                    edits.add(new Edit(at, annotation + " "));
                }
                return;
            }
            int kind = path.getStep(step);
            if (kind == TypePath.TYPE_ARGUMENT && element instanceof ParameterizedTypeTree parameterized
                    && path.getStepArgument(step) < parameterized.getTypeArguments().size()) {
                place(parameterized.getTypeArguments().get(path.getStepArgument(step)), path, step + 1, false, annotation);
            } else if (kind == TypePath.WILDCARD_BOUND && element instanceof WildcardTree wildcard && wildcard.getBound() != null) {
                place(wildcard.getBound(), path, step + 1, false, annotation);
            }
        }

        /** Where the bracket pair (or the dots of a variable-arity parameter) with this index starts, after a type's name. */
        private int bracket(int from, int index) {
            int at = from;
            for (int seen = 0; at >= 0 && at < text.length(); seen++) {
                while (at < text.length() && Character.isWhitespace(text.charAt(at))) {
                    at++;
                }
                boolean dots = text.startsWith("...", at);
                if (at >= text.length() || text.charAt(at) != '[' && !dots) {
                    return -1;
                }
                if (seen == index) {
                    return at;
                }
                at = dots ? at + 3 : text.indexOf(']', at) + 1;
            }
            return -1;
        }
    }
}
