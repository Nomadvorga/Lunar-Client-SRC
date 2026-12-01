package lunardeobf;

import com.sun.source.tree.BlockTree;
import com.sun.source.tree.ClassTree;
import com.sun.source.tree.CompilationUnitTree;
import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.NewArrayTree;
import com.sun.source.tree.StatementTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.VariableTree;
import com.sun.source.util.JavacTask;
import com.sun.source.util.SourcePositions;
import com.sun.source.util.Trees;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Pattern;
import javax.lang.model.element.Modifier;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaCompiler;
import javax.tools.JavaFileObject;
import javax.tools.SimpleJavaFileObject;
import javax.tools.ToolProvider;

/**
 * Puts static initialisation back in the order the class file runs it. A decompiler shows
 * {@code static Set<String> b = new HashSet<>();} at the declaration even when the original
 * created {@code b} between two statements of the static block, which javac then compiles in a
 * different order. Here such an initialiser moves into the block, in front of the first statement
 * that uses the field. Whether that is the original order is for the comparison to say.
 */
final class StaticInit {
    private StaticInit() {
    }

    private record Edit(int start, int end, String replacement) {
    }

    /** For a unit whose static initialisers differ from the original's; null when there is nothing to try. */
    static String refine(String text, ClassDiff.Result result) {
        Set<String> classPaths = new TreeSet<>();
        for (List<String> method : result.differingMethods) {
            if (method.get(1).equals("<clinit>")) {
                String owner = method.get(0);
                classPaths.add(owner.substring(owner.lastIndexOf('/') + 1).replace('$', '.'));
            }
        }
        return classPaths.isEmpty() ? null : interleave(text, classPaths);
    }

    /**
     * @param classPaths nesting paths below the package, such as Outer.Inner, of the classes to mend
     * @return the mended source, or null when there is nothing to move
     */
    static String interleave(String text, Set<String> classPaths) {
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        JavaFileObject file = new SimpleJavaFileObject(URI.create("string:///Unit.java"), JavaFileObject.Kind.SOURCE) {
            @Override public CharSequence getCharContent(boolean ignoreEncodingErrors) {
                return text;
            }
        };
        // A diagnostic listener is what makes javac record end positions.
        DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
        List<Edit> edits = new ArrayList<>();
        try {
            JavacTask task = (JavacTask) compiler.getTask(null, null, diagnostics, List.of("-proc:none"), null, List.of(file));
            SourcePositions positions = Trees.instance(task).getSourcePositions();
            for (CompilationUnitTree unit : task.parse()) {
                for (Tree type : unit.getTypeDecls()) {
                    if (type instanceof ClassTree declared) {
                        walk(text, unit, positions, declared, declared.getSimpleName().toString(), classPaths, edits);
                    }
                }
            }
        } catch (IOException | RuntimeException e) {
            return null;
        }
        if (edits.isEmpty()) {
            return null;
        }
        edits.sort(Comparator.comparingInt(Edit::start).reversed());
        StringBuilder out = new StringBuilder(text);
        for (Edit edit : edits) {
            out.replace(edit.start(), edit.end(), edit.replacement());
        }
        return out.toString();
    }

    private static void walk(String text, CompilationUnitTree unit, SourcePositions positions, ClassTree declared,
            String path, Set<String> classPaths, List<Edit> edits) {
        for (Tree member : declared.getMembers()) {
            if (member instanceof ClassTree nested) {
                walk(text, unit, positions, nested, path + "." + nested.getSimpleName(), classPaths, edits);
            }
        }
        if (!classPaths.contains(path)) {
            return;
        }
        BlockTree block = null;
        for (Tree member : declared.getMembers()) {
            if (member instanceof BlockTree candidate && candidate.isStatic()) {
                if (block != null) {
                    return;
                }
                block = candidate;
            }
        }
        if (block == null) {
            return;
        }
        List<int[]> statements = new ArrayList<>();
        for (StatementTree statement : block.getStatements()) {
            int start = (int) positions.getStartPosition(unit, statement);
            int end = (int) positions.getEndPosition(unit, statement);
            if (start < 0 || end <= start) {
                return;
            }
            statements.add(new int[] {start, end});
        }
        for (Tree member : declared.getMembers()) {
            if (!(member instanceof VariableTree field) || !field.getModifiers().getFlags().contains(Modifier.STATIC)) {
                continue;
            }
            ExpressionTree initializer = field.getInitializer();
            // `{1, 2}` is only legal at a declaration, and a constant must stay one.
            if (initializer == null || initializer instanceof NewArrayTree array && array.getType() == null
                    || field.getModifiers().getFlags().contains(Modifier.FINAL) && mayBeConstant(String.valueOf(field.getType()))) {
                continue;
            }
            int fieldStart = (int) positions.getStartPosition(unit, field);
            int fieldEnd = (int) positions.getEndPosition(unit, field);
            int valueStart = (int) positions.getStartPosition(unit, initializer);
            int valueEnd = (int) positions.getEndPosition(unit, initializer);
            if (fieldStart < 0 || valueStart <= fieldStart || valueEnd <= valueStart || fieldEnd < valueEnd) {
                continue;
            }
            int equals = valueStart - 1;
            while (equals > fieldStart && Character.isWhitespace(text.charAt(equals))) {
                equals--;
            }
            if (text.charAt(equals) != '=' || !text.substring(valueEnd, fieldEnd).trim().equals(";")) {
                continue;
            }
            String name = field.getName().toString();
            Pattern mention = Pattern.compile("(?<![\\w$.])" + Pattern.quote(name) + "(?![\\w$])");
            int first = -1;
            for (int i = 0; i < statements.size() && first < 0; i++) {
                if (mention.matcher(text.substring(statements.get(i)[0], statements.get(i)[1])).find()) {
                    first = i;
                }
            }
            // In front of the first statement the initialiser already runs where it stands now.
            if (first <= 0) {
                continue;
            }
            int at = statements.get(first)[0];
            int lineStart = text.lastIndexOf('\n', at - 1) + 1;
            String indent = text.substring(lineStart, at).isBlank() ? text.substring(lineStart, at) : " ";
            edits.add(new Edit(at, at, name + " = " + text.substring(valueStart, valueEnd) + ";\n" + indent));
            int declarationEnd = equals;
            while (declarationEnd > fieldStart && Character.isWhitespace(text.charAt(declarationEnd - 1))) {
                declarationEnd--;
            }
            edits.add(new Edit(declarationEnd, fieldEnd, ";"));
        }
    }

    private static boolean mayBeConstant(String type) {
        return switch (type) {
            case "boolean", "byte", "char", "short", "int", "long", "float", "double", "String", "java.lang.String" -> true;
            default -> false;
        };
    }
}
