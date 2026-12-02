package lunardeobf;

import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.MemberSelectTree;
import com.sun.source.tree.ParameterizedTypeTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.TypeCastTree;
import com.sun.source.tree.VariableTree;
import com.sun.source.util.TreeScanner;
import java.util.List;

/**
 * {@code Shape s = (Shape)this.map().apply(a, b);} where the original stored the value as it
 * came, with no check: the local had the type javac gave the value, a type variable mostly, and
 * the decompiler named the class it saw the local used as.
 */
final class DeclaredCasts {
    private DeclaredCasts() {
    }

    private static String simple(Tree type) {
        if (type instanceof ParameterizedTypeTree generic) {
            type = generic.getType();
        }
        return type instanceof IdentifierTree named ? named.getName().toString()
                : type instanceof MemberSelectTree member ? member.getIdentifier().toString() : null;
    }

    private static final java.util.regex.Pattern ITERATED = java.util.regex.Pattern.compile(
            " : \\(\\(Iterable<[^()]*>\\)\\(Iterable\\)\\(([\\w$]+)\\)\\)\\) \\{");

    /**
     * {@code for (T x : ((Iterable<T>)(Iterable)(items)))} inside the stretches as {@code for (T x : items)}:
     * the cast a mender put on a local without type arguments makes the loop ask an {@code Iterable} for
     * its iterator, where the original asked the local's own type. Right once the local has its arguments.
     * Null when there is none.
     */
    static String withoutIterableCasts(String text, List<int[]> ranges) {
        StringBuilder out = new StringBuilder();
        java.util.regex.Matcher cast = ITERATED.matcher(text);
        int from = 0;
        while (cast.find()) {
            for (int[] range : ranges) {
                if (cast.start() >= range[0] && cast.end() <= range[1]) {
                    out.append(text, from, cast.start()).append(" : ").append(cast.group(1)).append(") {");
                    from = cast.end();
                    break;
                }
            }
        }
        return from == 0 ? null : out.append(text, from, text.length()).toString();
    }

    /**
     * The source with such a local inside the stretches declared as {@code Object} and set to the
     * value without the cast, for the caller to give it the type javac infers; null when there is none.
     *
     * @param line gets the start and end of the first changed declaration's line in the new text
     */
    static String without(String text, List<int[]> ranges, int[] line) {
        SourceForms.Parsed parsed = ranges.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        int[] first = {Integer.MAX_VALUE};
        new TreeScanner<Void, Void>() {
            @Override public Void visitVariable(VariableTree variable, Void unused) {
                String declared = variable.getType() == null ? null : simple(variable.getType());
                ExpressionTree value = variable.getInitializer() == null ? null : SourceForms.bare(variable.getInitializer());
                if (declared != null && value instanceof TypeCastTree && parsed.within(variable, ranges)) {
                    while (value instanceof TypeCastTree cast && declared.equals(simple(cast.getType()))) {
                        value = SourceForms.bare(cast.getExpression());
                    }
                    if (!(value instanceof TypeCastTree) && !declared.equals("Object")) {
                        parsed.edits.add(new Object[] {parsed.start(variable.getType()), parsed.end(variable.getType()), "Object"});
                        parsed.edits.add(new Object[] {parsed.start(variable.getInitializer()), parsed.end(variable.getInitializer()), parsed.text(value)});
                        first[0] = Math.min(first[0], parsed.start(variable.getType()));
                    }
                }
                return super.visitVariable(variable, unused);
            }
        }.scan(parsed.unit, null);
        String bare = parsed.result();
        if (bare != null) {
            int end = bare.indexOf('\n', first[0]);
            line[0] = bare.lastIndexOf('\n', first[0]) + 1;
            line[1] = end < 0 ? bare.length() : end;
        }
        return bare;
    }
}
