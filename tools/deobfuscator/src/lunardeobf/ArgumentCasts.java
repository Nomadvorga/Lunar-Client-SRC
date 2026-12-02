package lunardeobf;

import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.MemberSelectTree;
import com.sun.source.tree.MethodInvocationTree;
import com.sun.source.tree.MethodTree;
import com.sun.source.tree.ParameterizedTypeTree;
import com.sun.source.tree.ParenthesizedTree;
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
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Arguments javac does not take because of type arguments alone. The original had an unchecked
 * cast at such a place, which leaves no instruction where the erased types agree, so a decompiler
 * has nothing to show for it: {@code opposite(graph, edge, (V)vertex)} for a vertex that is an
 * {@code Object} in the decompiled source, {@code check((Self)this)}, and
 * {@code ((Schema)schema).size(this)} for a {@code Schema<?>}.
 */
final class ArgumentCasts {
    private ArgumentCasts() {
    }

    private static final Pattern UNFIT = Pattern.compile("required:\\s*(.*?)\\s+found:\\s*(.*?)\\s+reason: inference variable (\\w+) has"
            + " incompatible bounds\\s+equality constraints: (\\S+)\\s+lower bounds: ");
    private static final Pattern TYPE = Pattern.compile("[\\w.]+(<[\\w.<>,\\[\\]]+>)?(\\[\\])*");

    /** Rewrites {@code source} in place. False when no error is about such an argument. */
    static boolean apply(Path source, CompilePool.Outcome outcome) {
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            String mended = cast(text, outcome);
            if (mended == null) {
                return false;
            }
            Files.writeString(source, mended, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }

    /** The text with the casts at the calls javac rejected; null when there is no such call. */
    static String cast(String text, CompilePool.Outcome outcome) {
        // {start and end of what javac points at, the type per argument to cast to or null}; no types for an argument a wildcard rejects.
        List<Object[]> calls = new ArrayList<>();
        for (String[] d : outcome.diagnostics) {
            int start = Integer.parseInt(d[1]);
            int end = Integer.parseInt(d[2]);
            if (start < 0 || end <= start || end > text.length() || d[3] == null) {
                continue;
            }
            Matcher unfit = d[0].equals("compiler.err.cant.apply.symbol") ? UNFIT.matcher(d[3]) : null;
            if (unfit != null && unfit.find() && TYPE.matcher(unfit.group(4)).matches()) {
                List<String> required = split(unfit.group(1));
                List<String> found = split(unfit.group(2));
                String[] targets = new String[required.size()];
                boolean any = false;
                for (int i = 0; i < targets.length && found.size() == targets.length; i++) {
                    String type = required.get(i);
                    int element = type.indexOf('[') < 0 ? type.length() : type.indexOf('[');
                    if (type.substring(0, element).equals(unfit.group(3)) && !found.get(i).equals(unfit.group(4) + type.substring(element))) {
                        targets[i] = unfit.group(4) + type.substring(element);
                        any = true;
                    }
                }
                if (any) {
                    calls.add(new Object[] {start, end, targets});
                }
            } else if (d[0].equals("compiler.err.prob.found.req") && d[3].matches(".* cannot be converted to capture#\\d+ of \\?")) {
                calls.add(new Object[] {start, end, null});
            }
        }
        SourceForms.Parsed parsed = calls.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        new TreeScanner<Void, MethodTree>() {
            @Override public Void visitMethod(MethodTree node, MethodTree around) {
                return super.visitMethod(node, node);
            }

            @Override public Void visitMethodInvocation(MethodInvocationTree call, MethodTree around) {
                for (Object[] rejected : calls) {
                    String[] targets = (String[]) rejected[2];
                    if (targets != null && parsed.start(call.getMethodSelect()) == (Integer) rejected[0]
                            && parsed.end(call.getMethodSelect()) == (Integer) rejected[1] && call.getArguments().size() == targets.length) {
                        for (int i = 0; i < targets.length; i++) {
                            ExpressionTree argument = call.getArguments().get(i);
                            if (targets[i] != null) {
                                boolean plain = argument instanceof IdentifierTree || argument instanceof ParenthesizedTree;
                                parsed.edits.add(new Object[] {parsed.start(argument), parsed.end(argument),
                                        "(" + targets[i] + ")" + (plain ? parsed.text(argument) : "(" + parsed.text(argument) + ")")});
                            }
                        }
                    } else if (targets == null && around != null && call.getMethodSelect() instanceof MemberSelectTree select
                            && select.getExpression() instanceof IdentifierTree receiver) {
                        for (ExpressionTree argument : call.getArguments()) {
                            String raw = parsed.start(argument) == (Integer) rejected[0] && parsed.end(argument) == (Integer) rejected[1]
                                    ? rawType(parsed, around, receiver.getName().toString()) : null;
                            if (raw != null) {
                                parsed.edits.add(new Object[] {parsed.start(receiver), parsed.end(receiver),
                                        "((" + raw + ")" + receiver.getName() + ")"});
                            }
                        }
                    }
                }
                return super.visitMethodInvocation(call, around);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /** The class a method's variable of that name is declared as with wildcards for all its type arguments; null when it is not one such variable. */
    private static String rawType(SourceForms.Parsed parsed, MethodTree method, String name) {
        Set<String> raw = new HashSet<>();
        new TreeScanner<Void, Void>() {
            @Override public Void visitVariable(VariableTree node, Void unused) {
                if (node.getName().contentEquals(name)) {
                    raw.add(node.getType() instanceof ParameterizedTypeTree type && parsed.text(type).matches("[\\w.]+<\\?(\\s*,\\s*\\?)*>")
                            ? parsed.text(type.getType()) : "");
                }
                return super.visitVariable(node, unused);
            }
        }.scan(method, null);
        return raw.size() == 1 && !raw.contains("") ? raw.iterator().next() : null;
    }

    /** The types of a list as javac prints it, split at the commas outside of type arguments. */
    private static List<String> split(String types) {
        List<String> out = new ArrayList<>();
        int depth = 0;
        int from = 0;
        for (int i = 0; i <= types.length(); i++) {
            char c = i < types.length() ? types.charAt(i) : ',';
            depth += c == '<' ? 1 : c == '>' ? -1 : 0;
            if (c == ',' && depth == 0) {
                out.add(types.substring(from, i).trim());
                from = i + 1;
            }
        }
        return out;
    }
}
