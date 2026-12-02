package lunardeobf;

import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.LambdaExpressionTree;
import com.sun.source.tree.MemberSelectTree;
import com.sun.source.tree.MethodInvocationTree;
import com.sun.source.tree.MethodTree;
import com.sun.source.tree.NewClassTree;
import com.sun.source.tree.ParameterizedTypeTree;
import com.sun.source.tree.ParenthesizedTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.TypeCastTree;
import com.sun.source.tree.VariableTree;
import com.sun.source.util.TreePath;
import com.sun.source.util.TreePathScanner;
import com.sun.source.util.TreeScanner;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.ToIntFunction;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Mends two kinds of call that javac rejects for the type arguments of what it is given, after
 * the locals have been typed as far as they can be:
 * <ul>
 * <li>an argument that is a local of a type like {@code Function<String, DataResult>}, whose own
 *     type arguments are raw: it is passed as {@code (Function)local}, as a raw local would be;</li>
 * <li>a lambda argument whose value has only the erasure of the type variable the call's type
 *     argument has to equal: {@code x -> (E)Enum.valueOf(raw, x)}.</li>
 * <li>a call that fits two methods, one over primitives and one over their boxes,
 *     {@code map.put(index, boxed)}: the arguments are cast to the primitives,
 *     {@code map.put(index, (int)boxed)}.</li>
 * </ul>
 * Each cast stays only where javac then finds fewer errors.
 */
final class CallMends {
    private CallMends() {
    }

    private static final Pattern EQUAL = Pattern.compile("equality constraints: (\\w+)\\s+lower bounds: ");
    private static final Pattern BOTH = Pattern.compile("both method \\w+\\(([^()]*)\\) in \\S+ and method \\w+\\(([^()]*)\\) in ");
    private static final java.util.Set<String> PRIMITIVES = java.util.Set.of("boolean", "byte", "char", "short", "int", "long", "float", "double");

    /**
     * @param errors how many errors javac finds in a text
     * @return the mended text, or null when no such cast helps
     */
    static String mended(String text, CompilePool.Outcome outcome, ToIntFunction<String> errors) {
        List<Integer> rejected = new ArrayList<>();
        Map<Integer, String> unequal = new LinkedHashMap<>();
        // Per place, the parameter types of the two methods the call fits.
        Map<Integer, String[][]> ambiguous = new LinkedHashMap<>();
        for (String[] d : outcome.diagnostics) {
            int start = Integer.parseInt(d[1]);
            if (start < 0 || start > text.length() || d.length < 4 || d[3] == null) {
                continue;
            }
            if (d[0].equals("compiler.err.cant.apply.symbol")) {
                rejected.add(start);
            } else if (d[0].equals("compiler.err.ref.ambiguous")) {
                Matcher both = BOTH.matcher(d[3]);
                if (both.find() && !both.group(1).contains("<") && !both.group(2).contains("<")) {
                    ambiguous.put(start, new String[][] {both.group(1).split(","), both.group(2).split(",")});
                }
            } else if (d[0].equals("compiler.err.prob.found.req") && d[3].contains("inference variable")) {
                Matcher constraint = EQUAL.matcher(d[3]);
                if (constraint.find()) {
                    unequal.put(start, constraint.group(1));
                }
            }
        }
        SourceForms.Parsed parsed = rejected.isEmpty() && unequal.isEmpty() && ambiguous.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        // Each a list of {start, end, replacement} to try together, the last one first.
        List<List<Object[]>> candidates = new ArrayList<>();
        new TreePathScanner<Void, Void>() {
            @Override public Void visitMethodInvocation(MethodInvocationTree node, Void unused) {
                int from = parsed.start(node);
                int to = parsed.end(node.getMethodSelect());
                for (int place : rejected) {
                    if (place >= from && place <= to) {
                        for (ExpressionTree argument : node.getArguments()) {
                            Tree type = argument instanceof IdentifierTree name ? declared(getCurrentPath(), name, parsed) : null;
                            if (type instanceof ParameterizedTypeTree generic) {
                                candidates.add(List.<Object[]>of(new Object[] {parsed.start(argument), parsed.start(argument),
                                        "(" + parsed.text(generic.getType()) + ")"}));
                            }
                        }
                    }
                }
                for (Map.Entry<Integer, String> e : unequal.entrySet()) {
                    if (e.getKey() >= from && e.getKey() <= to) {
                        for (ExpressionTree argument : node.getArguments()) {
                            if (argument instanceof LambdaExpressionTree lambda && lambda.getBodyKind() == LambdaExpressionTree.BodyKind.EXPRESSION
                                    && !(lambda.getBody() instanceof TypeCastTree)) {
                                Tree body = lambda.getBody();
                                boolean plain = body instanceof IdentifierTree || body instanceof MemberSelectTree || body instanceof MethodInvocationTree
                                        || body instanceof ParenthesizedTree || body instanceof NewClassTree;
                                candidates.add(List.<Object[]>of(new Object[] {parsed.start(body), parsed.end(body),
                                        "(" + e.getValue() + ")" + (plain ? parsed.text(body) : "(" + parsed.text(body) + ")")}));
                            }
                        }
                    }
                }
                for (Map.Entry<Integer, String[][]> e : ambiguous.entrySet()) {
                    String[] one = e.getValue()[0];
                    String[] other = e.getValue()[1];
                    if (e.getKey() >= from && e.getKey() <= to && one.length == other.length && one.length == node.getArguments().size()) {
                        List<Object[]> casts = new ArrayList<>();
                        for (int i = one.length - 1; i >= 0; i--) {
                            String primitive = PRIMITIVES.contains(one[i].trim()) ? one[i].trim() : other[i].trim();
                            if (PRIMITIVES.contains(primitive) && !one[i].trim().equals(other[i].trim())) {
                                ExpressionTree argument = node.getArguments().get(i);
                                boolean plain = argument instanceof IdentifierTree || argument instanceof MemberSelectTree
                                        || argument instanceof MethodInvocationTree || argument instanceof ParenthesizedTree;
                                casts.add(new Object[] {parsed.start(argument), parsed.end(argument),
                                        "(" + primitive + ")" + (plain ? parsed.text(argument) : "(" + parsed.text(argument) + ")")});
                            }
                        }
                        if (!casts.isEmpty()) {
                            candidates.add(casts);
                        }
                    }
                }
                return super.visitMethodInvocation(node, unused);
            }
        }.scan(parsed.unit, null);
        int count = candidates.isEmpty() ? -1 : errors.applyAsInt(text);
        if (count <= 0) {
            return null;
        }
        // From the last one on, so that the places of the ones still to try stay where they are.
        candidates.sort((a, b) -> Integer.compare((Integer) b.get(0)[0], (Integer) a.get(0)[0]));
        String current = text;
        int limit = Integer.MAX_VALUE;
        for (List<Object[]> edits : candidates) {
            if ((Integer) edits.get(0)[1] > limit) {
                continue;
            }
            String trial = current;
            for (Object[] edit : edits) {
                trial = trial.substring(0, (Integer) edit[0]) + edit[2] + trial.substring((Integer) edit[1]);
            }
            int after = errors.applyAsInt(trial);
            if (after >= 0 && after < count) {
                current = trial;
                count = after;
                limit = (Integer) edits.get(edits.size() - 1)[0];
            }
        }
        return current.equals(text) ? null : current;
    }

    /** The type a local or parameter of the method around {@code path} is declared with in front of its use; null when it is none. */
    private static Tree declared(TreePath path, IdentifierTree name, SourceForms.Parsed parsed) {
        MethodTree method = null;
        for (TreePath at = path; at != null && method == null; at = at.getParentPath()) {
            method = at.getLeaf() instanceof MethodTree found ? found : null;
        }
        if (method == null) {
            return null;
        }
        Tree[] type = new Tree[1];
        int use = parsed.start(name);
        new TreeScanner<Void, Void>() {
            @Override public Void visitVariable(VariableTree node, Void unused) {
                if (node.getName().contentEquals(name.getName()) && parsed.start(node) >= 0 && parsed.start(node) < use) {
                    type[0] = node.getType();
                }
                return super.visitVariable(node, unused);
            }
        }.scan(method, null);
        return type[0];
    }
}
