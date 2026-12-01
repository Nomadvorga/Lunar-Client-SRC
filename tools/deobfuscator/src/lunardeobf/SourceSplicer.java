package lunardeobf;

import com.sun.source.tree.ClassTree;
import com.sun.source.tree.CompilationUnitTree;
import com.sun.source.tree.ImportTree;
import com.sun.source.tree.MethodTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.VariableTree;
import com.sun.source.util.JavacTask;
import com.sun.source.util.SourcePositions;
import com.sun.source.util.Trees;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaCompiler;
import javax.tools.JavaFileObject;
import javax.tools.SimpleJavaFileObject;
import javax.tools.ToolProvider;
import org.objectweb.asm.Type;

/**
 * Swaps whole method declarations between two decompilers' versions of the same source file.
 * Decompilers tend to get different methods of a class wrong, so a file assembled from both can
 * rebuild exactly where neither does alone. The result is verified like any other source.
 */
final class SourceSplicer {
    static final class Method {
        /** Nesting path below the package, such as Outer.Inner. */
        final String classPath;
        /** {@code <init>} for constructors. */
        final String name;
        /** Simple parameter type names with generics and annotations removed. */
        final List<String> params;
        final int start;
        final int end;
        final long startLine;
        final long endLine;
        /** Where the body's opening brace stands; -1 for a method without a body and for a field. */
        int bodyStart = -1;
        List<String> paramNames = List.of();

        Method(String classPath, String name, List<String> params, int start, int end, long startLine, long endLine) {
            this.classPath = classPath;
            this.name = name;
            this.params = params;
            this.start = start;
            this.end = end;
            this.startLine = startLine;
            this.endLine = endLine;
        }

        String key() {
            return classPath + "#" + name + params;
        }
    }

    /** Before a field's name where a {@link Method} stands for a field with its initializer. */
    static final String FIELD = "<field>";

    final String text;
    final List<Method> methods = new ArrayList<>();
    /** Fields that have an initializer, each as a member that can be found and swapped like a method. */
    final List<Method> fields = new ArrayList<>();
    final List<String> imports = new ArrayList<>();
    private int importEnd;

    private SourceSplicer(String text) {
        this.text = text;
    }

    /** Null when the text is not parseable Java. */
    static SourceSplicer parse(String text) {
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        JavaFileObject file = new SimpleJavaFileObject(URI.create("string:///Unit.java"), JavaFileObject.Kind.SOURCE) {
            @Override public CharSequence getCharContent(boolean ignoreEncodingErrors) {
                return text;
            }
        };
        // A diagnostic listener is what makes javac record end positions.
        DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
        try {
            JavacTask task = (JavacTask) compiler.getTask(null, null, diagnostics, List.of("-proc:none"), null, List.of(file));
            SourcePositions positions = Trees.instance(task).getSourcePositions();
            SourceSplicer parsed = new SourceSplicer(text);
            for (CompilationUnitTree unit : task.parse()) {
                if (unit.getPackage() != null) {
                    parsed.importEnd = (int) positions.getEndPosition(unit, unit.getPackage());
                }
                for (ImportTree tree : unit.getImports()) {
                    int start = (int) positions.getStartPosition(unit, tree);
                    int end = (int) positions.getEndPosition(unit, tree);
                    if (start < 0 || end < start) {
                        return null;
                    }
                    parsed.imports.add(text.substring(start, end).trim());
                    parsed.importEnd = Math.max(parsed.importEnd, end);
                }
                for (Tree type : unit.getTypeDecls()) {
                    if (type instanceof ClassTree declared && !parsed.walk(unit, positions, declared, declared.getSimpleName().toString())) {
                        return null;
                    }
                }
            }
            return parsed;
        } catch (IOException | RuntimeException e) {
            return null;
        }
    }

    private boolean walk(CompilationUnitTree unit, SourcePositions positions, ClassTree declared, String path) {
        for (Tree member : declared.getMembers()) {
            if (member instanceof MethodTree method) {
                int start = (int) positions.getStartPosition(unit, method);
                int end = (int) positions.getEndPosition(unit, method);
                if (start < 0 || end <= start) {
                    // Members the parser invents (a record's implicit constructor) have no text.
                    continue;
                }
                List<String> params = new ArrayList<>();
                List<String> names = new ArrayList<>();
                for (VariableTree parameter : method.getParameters()) {
                    params.add(simpleType(String.valueOf(parameter.getType())));
                    names.add(parameter.getName().toString());
                }
                Method found = new Method(path, method.getName().toString(), params, start, end,
                        unit.getLineMap().getLineNumber(start), unit.getLineMap().getLineNumber(end));
                found.paramNames = names;
                if (method.getBody() != null) {
                    int body = (int) positions.getStartPosition(unit, method.getBody());
                    found.bodyStart = body > start && body < end ? body : -1;
                }
                methods.add(found);
            } else if (member instanceof VariableTree field && field.getInitializer() != null) {
                int start = (int) positions.getStartPosition(unit, field);
                int end = (int) positions.getEndPosition(unit, field);
                if (start >= 0 && end > start) {
                    fields.add(new Method(path, FIELD + field.getName(), List.of(), start, end,
                            unit.getLineMap().getLineNumber(start), unit.getLineMap().getLineNumber(end)));
                }
            } else if (member instanceof ClassTree nested) {
                if (!walk(unit, positions, nested, path + "." + nested.getSimpleName())) {
                    return false;
                }
            }
        }
        return true;
    }

    static String simpleType(String written) {
        String s = written.replaceAll("@[\\w.]+(\\([^)]*\\))?\\s*", "");
        for (String previous = null; !s.equals(previous);) {
            previous = s;
            s = s.replaceAll("<[^<>]*>", "");
        }
        s = s.replace("...", "[]").replaceAll("\\s+", "");
        int brackets = s.indexOf('[');
        String base = brackets < 0 ? s : s.substring(0, brackets);
        String suffix = brackets < 0 ? "" : s.substring(brackets);
        return base.substring(base.lastIndexOf('.') + 1) + suffix;
    }

    /** Parameter types of a descriptor in the form {@link #simpleType} produces. */
    static List<String> simpleTypes(String descriptor) {
        List<String> out = new ArrayList<>();
        for (Type type : Type.getArgumentTypes(descriptor)) {
            Type element = type.getSort() == Type.ARRAY ? type.getElementType() : type;
            String name = element.getSort() == Type.OBJECT ? element.getInternalName() : element.getClassName();
            name = name.substring(Math.max(name.lastIndexOf('/'), name.lastIndexOf('$')) + 1);
            out.add(name + "[]".repeat(type.getSort() == Type.ARRAY ? type.getDimensions() : 0));
        }
        return out;
    }

    Method atLine(long line) {
        Method best = null;
        for (List<Method> members : List.of(methods, fields)) {
            for (Method m : members) {
                if (line >= m.startLine && line <= m.endLine && (best == null || m.start >= best.start)) {
                    best = m;
                }
            }
        }
        return best;
    }

    /**
     * Methods of a class by name; with parameter types, the single best match.
     *
     * @param params simple type names, or null for every overload
     */
    List<Method> find(String classPath, String name, List<String> params) {
        List<Method> named = new ArrayList<>();
        for (Method m : name.startsWith(FIELD) ? fields : methods) {
            if (m.classPath.equals(classPath) && m.name.equals(name)) {
                named.add(m);
            }
        }
        if (params == null || named.size() <= 1) {
            return named;
        }
        List<Method> sameCount = new ArrayList<>();
        for (Method m : named) {
            // A constructor's descriptor can carry extra leading parameters the source does not show.
            if (m.params.size() == params.size() || name.equals("<init>") && m.params.size() < params.size()) {
                sameCount.add(m);
            }
        }
        if (sameCount.size() <= 1) {
            return sameCount;
        }
        Method best = null;
        int bestScore = -1;
        boolean tie = false;
        for (Method m : sameCount) {
            int offset = params.size() - m.params.size();
            int score = offset == 0 ? 1 : 0;
            for (int i = 0; i < m.params.size(); i++) {
                if (m.params.get(i).equals(params.get(i + offset))) {
                    score += 2;
                }
            }
            if (score > bestScore) {
                best = m;
                bestScore = score;
                tie = false;
            } else if (score == bestScore) {
                tie = true;
            }
        }
        return tie ? List.of() : List.of(best);
    }

    /** One method of this file replaced by a method of another file. */
    static final class Swap {
        final Method target;
        final SourceSplicer donor;
        final Method replacement;
        /** The declaration stays and only the body changes hands; the parameters must have the same names. */
        final boolean bodyOnly;

        Swap(Method target, SourceSplicer donor, Method replacement) {
            this(target, donor, replacement, false);
        }

        Swap(Method target, SourceSplicer donor, Method replacement, boolean bodyOnly) {
            this.target = target;
            this.donor = donor;
            this.replacement = replacement;
            this.bodyOnly = bodyOnly;
        }
    }

    String apply(List<Swap> swaps) {
        List<Swap> ordered = new ArrayList<>(swaps);
        ordered.sort(Comparator.comparingInt((Swap s) -> s.target.start).reversed());
        StringBuilder out = new StringBuilder(text);
        Set<String> have = new HashSet<>(imports);
        Set<String> simpleNames = new HashSet<>();
        for (String line : imports) {
            simpleNames.add(importedName(line));
        }
        List<String> extra = new ArrayList<>();
        for (Swap swap : ordered) {
            out.replace(swap.bodyOnly ? swap.target.bodyStart : swap.target.start, swap.target.end,
                    swap.donor.text.substring(swap.bodyOnly ? swap.replacement.bodyStart : swap.replacement.start, swap.replacement.end));
            for (String line : swap.donor.imports) {
                // The file's own import wins when both name a type the same way.
                if (have.add(line) && (line.endsWith(".*;") || simpleNames.add(importedName(line)))) {
                    extra.add(line);
                }
            }
        }
        if (!extra.isEmpty()) {
            out.insert(importEnd, "\n" + String.join("\n", extra) + "\n");
        }
        return out.toString();
    }

    private static String importedName(String importLine) {
        String trimmed = importLine.endsWith(";") ? importLine.substring(0, importLine.length() - 1) : importLine;
        return (importLine.startsWith("import static") ? "static " : "") + trimmed.substring(trimmed.lastIndexOf('.') + 1);
    }
}
