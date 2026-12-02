package lunardeobf;

import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.MethodTree;
import com.sun.source.tree.NewClassTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.VariableTree;
import com.sun.source.util.TreeScanner;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.ToIntFunction;

/**
 * A parameter of a method in an anonymous class that a decompiler renamed because the method
 * around the class has a local of the same name, {@code var2x} for {@code var2}, and then used
 * under the old name inside a lambda of that method: the name there means the other variable,
 * which is of another type. The use gets the parameter's name where javac then finds fewer errors.
 * The same for a local of such a method.
 * The same decompiler writes an anonymous class that stands inside two lambdas with the names of
 * the outer one: {@code var4} for the {@code var4x} the inner lambda declares ({@link #captured}).
 */
final class Shadowed {
    private Shadowed() {
    }

    /** Rewrites {@code source} in place. False when no error is in a line with such a use. */
    static boolean apply(Path source, CompilePool.Outcome outcome, ToIntFunction<String> errors) {
        return apply(source, outcome, errors, null);
    }

    /**
     * @param uncast the text without the casts javac is better off without in the given stretches, or null:
     *        a use under the wrong name was often given a cast that is wrong for the right one
     */
    static boolean apply(Path source, CompilePool.Outcome outcome, ToIntFunction<String> errors,
            BiFunction<String, List<int[]>, String> uncast) {
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            Set<Integer> rows = rows(text, outcome);
            String mended = errors == null || rows.isEmpty() ? null : renamed(text, outcome, errors);
            if (mended == null && errors != null && uncast != null && !rows.isEmpty()) {
                mended = recast(text, outcome, errors, uncast);
            }
            String inner = errors == null || rows.isEmpty() ? null : captured(mended != null ? mended : text, rows, errors);
            mended = inner != null ? inner : mended;
            if (mended == null) {
                return false;
            }
            Files.writeString(source, mended, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }

    /** The text with the parameter's name on each such use in a line javac complains about; null when there is none. */
    static String renamed(String text, CompilePool.Outcome outcome, ToIntFunction<String> errors) {
        return renamed(text, outcome, errors, false);
    }

    /** @param even the renamed text also when javac does not find fewer errors in it */
    private static String renamed(String text, CompilePool.Outcome outcome, ToIntFunction<String> errors, boolean even) {
        SourceForms.Touching lines = new SourceForms.Touching();
        for (String[] d : outcome.diagnostics) {
            int start = Integer.parseInt(d[1]);
            if (start >= 0 && start <= text.length()) {
                int end = text.indexOf('\n', start);
                lines.add(new int[] {text.lastIndexOf('\n', Math.max(0, start - 1)) + 1, end < 0 ? text.length() : end});
            }
        }
        SourceForms.Parsed parsed = lines.isEmpty() || errors == null ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            private Set<String> parameters = Set.of();
            private Set<String> declared = Set.of();

            @Override public Void visitMethod(MethodTree node, Void unused) {
                Set<String> outerParameters = parameters;
                Set<String> outerDeclared = declared;
                parameters = new HashSet<>();
                for (VariableTree parameter : node.getParameters()) {
                    parameters.add(parameter.getName().toString());
                }
                declared = new HashSet<>();
                new TreeScanner<Void, Void>() {
                    @Override public Void visitVariable(VariableTree variable, Void none) {
                        declared.add(variable.getName().toString());
                        return super.visitVariable(variable, none);
                    }
                }.scan(node, null);
                super.visitMethod(node, unused);
                parameters = outerParameters;
                declared = outerDeclared;
                return null;
            }

            @Override public Void visitIdentifier(IdentifierTree node, Void unused) {
                String name = node.getName().toString();
                if (!declared.contains(name) && parsed.within(node, lines)) {
                    List<String> renamed = new ArrayList<>();
                    for (String parameter : parameters) {
                        if (parameter.length() > name.length() && parameter.startsWith(name)
                                && parameter.substring(name.length()).chars().allMatch(c -> c == 'x')) {
                            renamed.add(parameter);
                        }
                    }
                    if (renamed.isEmpty() && !even) {
                        // A local of the method is renamed the same way; a lambda's own parameter, named after it, has more marks.
                        for (String local : declared) {
                            if (local.length() > name.length() && local.startsWith(name) && local.substring(name.length()).chars().allMatch(c -> c == 'x')
                                    && (renamed.isEmpty() || local.length() < renamed.get(0).length())) {
                                renamed.clear();
                                renamed.add(local);
                            }
                        }
                    }
                    if (renamed.size() == 1) {
                        parsed.edits.add(new Object[] {parsed.start(node), parsed.end(node), renamed.get(0)});
                    }
                }
                return super.visitIdentifier(node, unused);
            }
        }.scan(parsed.unit, null);
        String all = parsed.result();
        if (even) {
            return all;
        }
        int before = all == null ? -1 : errors.applyAsInt(text);
        int after = before < 0 ? -1 : errors.applyAsInt(all);
        return after >= 0 && after < before ? all : null;
    }

    /** The uses renamed as in {@link #renamed} and the casts in their lines dropped, when only the two together leave fewer errors. */
    private static String recast(String text, CompilePool.Outcome outcome, ToIntFunction<String> errors,
            BiFunction<String, List<int[]>, String> uncast) {
        String all = renamed(text, outcome, errors, true);
        int before = all == null ? -1 : errors.applyAsInt(text);
        if (before < 0 || errors.applyAsInt(all) != before) {
            return null;
        }
        String bare = uncast.apply(all, stretches(all, rows(text, outcome)));
        int after = bare == null ? -1 : errors.applyAsInt(bare);
        return after >= 0 && after < before ? bare : null;
    }

    /** The lines, counted from 0, javac complains in. */
    private static Set<Integer> rows(String text, CompilePool.Outcome outcome) {
        Set<Integer> rows = new HashSet<>();
        for (String[] d : outcome.diagnostics) {
            int start = Integer.parseInt(d[1]);
            if (start >= 0 && start <= text.length()) {
                int row = 0;
                for (int at = text.indexOf('\n'); at >= 0 && at < start; at = text.indexOf('\n', at + 1)) {
                    row++;
                }
                rows.add(row);
            }
        }
        return rows;
    }

    private static SourceForms.Touching stretches(String text, Set<Integer> rows) {
        SourceForms.Touching lines = new SourceForms.Touching();
        int row = 0;
        for (int start = 0; start <= text.length(); row++) {
            int end = text.indexOf('\n', start);
            end = end < 0 ? text.length() : end;
            if (rows.contains(row)) {
                lines.add(new int[] {start, end});
            }
            start = end + 1;
        }
        return lines;
    }

    /**
     * The text with, in each anonymous class that has a use javac complains about of a variable
     * {@code var4} declared around it, every use of that name turned into the one other variable
     * around the class that is named like it with {@code x} added, when javac then finds fewer
     * errors; null otherwise.
     *
     * @param rows the lines, counted from 0, javac complains in
     */
    static String captured(String text, Set<Integer> rows, ToIntFunction<String> errors) {
        SourceForms.Touching lines = stretches(text, rows);
        SourceForms.Parsed parsed = lines.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            private Set<String> around;

            @Override public Void visitMethod(MethodTree node, Void unused) {
                if (around != null) {
                    return super.visitMethod(node, unused);
                }
                around = declared(node);
                super.visitMethod(node, unused);
                around = null;
                return null;
            }

            @Override public Void visitNewClass(NewClassTree node, Void unused) {
                if (node.getClassBody() != null && around != null) {
                    Set<String> inside = declared(node.getClassBody());
                    Set<String> wrong = new HashSet<>();
                    new TreeScanner<Void, Void>() {
                        @Override public Void visitIdentifier(IdentifierTree use, Void none) {
                            String name = use.getName().toString();
                            if (around.contains(name) && !inside.contains(name) && parsed.within(use, lines)) {
                                wrong.add(name);
                            }
                            return null;
                        }
                    }.scan(node.getClassBody(), null);
                    for (String name : wrong) {
                        List<String> meant = new ArrayList<>();
                        for (String other : around) {
                            if (other.length() > name.length() && other.startsWith(name) && !inside.contains(other)
                                    && other.substring(name.length()).chars().allMatch(c -> c == 'x')) {
                                meant.add(other);
                            }
                        }
                        if (meant.size() != 1) {
                            continue;
                        }
                        new TreeScanner<Void, Void>() {
                            @Override public Void visitIdentifier(IdentifierTree use, Void none) {
                                if (use.getName().contentEquals(name) && parsed.start(use) >= 0) {
                                    parsed.edits.add(new Object[] {parsed.start(use), parsed.end(use), meant.get(0)});
                                }
                                return null;
                            }
                        }.scan(node.getClassBody(), null);
                    }
                }
                return super.visitNewClass(node, unused);
            }
        }.scan(parsed.unit, null);
        String all = parsed.result();
        int before = all == null ? -1 : errors.applyAsInt(text);
        int after = before < 0 ? -1 : errors.applyAsInt(all);
        return after >= 0 && after < before ? all : null;
    }

    private static Set<String> declared(Tree tree) {
        Set<String> names = new HashSet<>();
        new TreeScanner<Void, Void>() {
            @Override public Void visitVariable(VariableTree variable, Void none) {
                names.add(variable.getName().toString());
                return super.visitVariable(variable, none);
            }
        }.scan(tree, null);
        return names;
    }
}
