package lunardeobf;

import com.sun.source.tree.BlockTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.LambdaExpressionTree;
import com.sun.source.tree.StatementTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.VariableTree;
import com.sun.source.util.TreePath;
import com.sun.source.util.TreePathScanner;
import com.sun.source.util.TreeScanner;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * A lambda parameter or a local that a decompiler named like a variable still in scope,
 * {@code a -> a.each(b -> b.each(a -> a.run()))}: bytecode keeps no names, and javac allows no
 * second variable of a name inside a method. The inner one gets a name of its own.
 */
final class Redefined {
    private static final Pattern DEFINED = Pattern.compile("^variable ([\\w$]+) is already defined in ");

    private Redefined() {
    }

    /** The source with the variables javac calls already defined renamed where they are declared and used; null when there is none. */
    static String renamed(String text, CompilePool.Outcome outcome) {
        // By where javac points: the name.
        List<Object[]> places = new ArrayList<>();
        for (String[] diagnostic : outcome.diagnostics) {
            Matcher defined = diagnostic[0].equals("compiler.err.already.defined") && diagnostic[3] != null
                    ? DEFINED.matcher(diagnostic[3].trim()) : null;
            if (defined != null && defined.find()) {
                places.add(new Object[] {Integer.parseInt(diagnostic[1]), defined.group(1)});
            }
        }
        SourceForms.Parsed parsed = places.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        int[] fresh = {0};
        new TreePathScanner<Void, Void>() {
            @Override public Void visitVariable(VariableTree variable, Void unused) {
                String name = variable.getName().toString();
                int start = parsed.start(variable);
                int end = parsed.end(variable);
                Tree parent = getCurrentPath().getParentPath().getLeaf();
                for (Object[] place : places) {
                    if (!name.equals(place[1]) || start < 0 || (int) place[0] < start || (int) place[0] >= end) {
                        continue;
                    }
                    int at = declared(variable, name);
                    String other;
                    do {
                        other = name + "_" + ++fresh[0];
                    } while (Pattern.compile("\\b" + Pattern.quote(other) + "\\b").matcher(text).find());
                    if (at >= 0 && parent instanceof LambdaExpressionTree lambda) {
                        parsed.edits.add(new Object[] {at, at + name.length(), other});
                        uses(lambda.getBody(), name, other);
                    } else if (at >= 0 && parent instanceof BlockTree block) {
                        parsed.edits.add(new Object[] {at, at + name.length(), other});
                        boolean behind = false;
                        for (StatementTree statement : block.getStatements()) {
                            if (behind) {
                                uses(statement, name, other);
                            }
                            behind |= statement == variable;
                        }
                    }
                    break;
                }
                return super.visitVariable(variable, unused);
            }

            /** Where the variable's name stands in its declaration: behind the type, or at the start for a lambda's bare parameter. */
            private int declared(VariableTree variable, String name) {
                int from = variable.getType() == null || parsed.end(variable.getType()) < 0 ? parsed.start(variable) : parsed.end(variable.getType());
                Matcher named = Pattern.compile("\\b" + Pattern.quote(name) + "\\b").matcher(text);
                return named.find(from) && named.start() < parsed.end(variable) + name.length() ? named.start() : -1;
            }

            private void uses(Tree scope, String name, String other) {
                new TreeScanner<Void, Void>() {
                    @Override public Void visitIdentifier(IdentifierTree identifier, Void ignored) {
                        if (identifier.getName().contentEquals(name)) {
                            parsed.edits.add(new Object[] {parsed.start(identifier), parsed.end(identifier), other});
                        }
                        return null;
                    }

                    @Override public Void visitLambdaExpression(LambdaExpressionTree inner, Void ignored) {
                        for (VariableTree parameter : inner.getParameters()) {
                            if (parameter.getName().contentEquals(name)) {
                                return null;
                            }
                        }
                        return super.visitLambdaExpression(inner, ignored);
                    }
                }.scan(scope, null);
            }
        }.scan(new TreePath(parsed.unit), null);
        return parsed.result();
    }

    /** Rewrites {@code source} in place; false when javac's complaints name no such variable. */
    static boolean apply(Path source, CompilePool.Outcome outcome) {
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            String renamed = renamed(text, outcome);
            if (renamed == null) {
                return false;
            }
            Files.writeString(source, renamed, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }
}
