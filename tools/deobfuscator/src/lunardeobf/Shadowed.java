package lunardeobf;

import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.MethodTree;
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
import java.util.function.ToIntFunction;

/**
 * A parameter of a method in an anonymous class that a decompiler renamed because the method
 * around the class has a local of the same name, {@code var2x} for {@code var2}, and then used
 * under the old name inside a lambda of that method: the name there means the other variable,
 * which is of another type. The use gets the parameter's name where javac then finds fewer errors.
 */
final class Shadowed {
    private Shadowed() {
    }

    /** Rewrites {@code source} in place. False when no error is in a line with such a use. */
    static boolean apply(Path source, CompilePool.Outcome outcome, ToIntFunction<String> errors) {
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            String mended = renamed(text, outcome, errors);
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
                    if (renamed.size() == 1) {
                        parsed.edits.add(new Object[] {parsed.start(node), parsed.end(node), renamed.get(0)});
                    }
                }
                return super.visitIdentifier(node, unused);
            }
        }.scan(parsed.unit, null);
        String all = parsed.result();
        int before = all == null ? -1 : errors.applyAsInt(text);
        int after = before < 0 ? -1 : errors.applyAsInt(all);
        return after >= 0 && after < before ? all : null;
    }
}
