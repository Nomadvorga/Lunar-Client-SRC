package lunardeobf;

import com.sun.source.tree.AnnotatedTypeTree;
import com.sun.source.tree.ClassTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.LambdaExpressionTree;
import com.sun.source.tree.MethodTree;
import com.sun.source.tree.ReturnTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.VariableTree;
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
 * Two mistakes in a decompiler's types that javac reports as a value that cannot be converted.
 * A method that returns one of two classes of the same simple name is declared with the bare name,
 * which the import gives to the other class: the declaration gets the full name of what the
 * method returns; a local set to such a class is declared the same way. And a lambda's value is cast to the erasure of the type it has to have,
 * {@code () -> (Enum[])values()} for a {@code Supplier<T[]>}: the cast is made to that type,
 * which is the same check.
 */
final class ConvertMends {
    private static final Pattern CONVERT = Pattern.compile("^incompatible types: ([\\w.$\\[\\]]+) cannot be converted to ([\\w.$\\[\\]]+)$");
    private static final Pattern RETURNED = Pattern.compile(
            "^incompatible types: bad return type in lambda expression\\s+([\\w.$\\[\\]]+) cannot be converted to ([\\w.$\\[\\]]+)$");

    private ConvertMends() {
    }

    /** Rewrites {@code source} in place. False when javac reported neither mistake. */
    static boolean apply(Path source, CompilePool.Outcome outcome) {
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            String mended = mended(text, outcome);
            if (mended == null) {
                return false;
            }
            Files.writeString(source, mended, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }

    private static String simple(String type) {
        return type.substring(type.lastIndexOf('.') + 1);
    }

    static String mended(String text, CompilePool.Outcome outcome) {
        // {start of the returned value, full name of its class}
        List<Object[]> returned = new ArrayList<>();
        // {start, end, text}
        List<Object[]> casts = new ArrayList<>();
        for (String[] d : outcome.diagnostics) {
            if (!d[0].equals("compiler.err.prob.found.req") || d.length < 4 || d[3] == null) {
                continue;
            }
            int start = Integer.parseInt(d[1]);
            Matcher convert = CONVERT.matcher(SourceRepair.plain(d[3]));
            if (convert.matches() && !convert.group(1).equals(convert.group(2)) && convert.group(1).contains(".")
                    && simple(convert.group(1)).equals(simple(convert.group(2)))) {
                returned.add(new Object[] {start, convert.group(1)});
            }
            Matcher lambda = RETURNED.matcher(d[3].trim());
            if (lambda.matches() && start >= 0 && text.startsWith("(" + simple(lambda.group(1)) + ")", start)
                    && !simple(lambda.group(1)).equals(simple(lambda.group(2)))) {
                casts.add(new Object[] {start, start + simple(lambda.group(1)).length() + 2, "(" + simple(lambda.group(2)) + ")"});
            }
        }
        SourceForms.Parsed parsed = returned.isEmpty() && casts.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        parsed.edits.addAll(casts);
        new TreeScanner<Void, MethodTree>() {
            @Override public Void visitMethod(MethodTree node, MethodTree outer) {
                return super.visitMethod(node, node);
            }

            @Override public Void visitClass(ClassTree node, MethodTree outer) {
                return super.visitClass(node, null);
            }

            @Override public Void visitLambdaExpression(LambdaExpressionTree node, MethodTree outer) {
                return super.visitLambdaExpression(node, null);
            }

            @Override public Void visitVariable(VariableTree node, MethodTree method) {
                for (Object[] place : returned) {
                    if (node.getInitializer() != null && node.getType() != null && parsed.start(node.getInitializer()) == (Integer) place[0]
                            && ((String) place[1]).endsWith("." + parsed.text(node.getType()))) {
                        parsed.edits.add(new Object[] {parsed.start(node.getType()), parsed.end(node.getType()), place[1]});
                    }
                }
                return super.visitVariable(node, method);
            }

            @Override public Void visitReturn(ReturnTree node, MethodTree method) {
                Tree type = method == null ? null : method.getReturnType();
                type = type instanceof AnnotatedTypeTree annotated ? annotated.getUnderlyingType() : type;
                for (Object[] place : returned) {
                    if (node.getExpression() != null && type instanceof IdentifierTree named && parsed.start(node.getExpression()) == (Integer) place[0]
                            && named.getName().contentEquals(simple((String) place[1]))) {
                        parsed.edits.add(new Object[] {parsed.start(type), parsed.end(type), place[1]});
                    }
                }
                return super.visitReturn(node, method);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }
}
