package lunardeobf;

import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.MemberSelectTree;
import com.sun.source.tree.MethodInvocationTree;
import com.sun.source.tree.NewClassTree;
import com.sun.source.util.TreeScanner;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.function.ToIntFunction;

/**
 * {@code call(new Box(), value)} for a generic {@code Box}: a decompiler leaves out the type
 * arguments of a creation, and the raw value then takes from javac everything it would have
 * inferred for the call around it. With a diamond the creation compiles into the same
 * instructions and the call is inferred; kept where javac then finds fewer errors.
 */
final class LostDiamonds {
    private LostDiamonds() {
    }

    /** Rewrites {@code source} in place. False when no error javac could not infer a call for has such an argument. */
    static boolean apply(Path source, CompilePool.Outcome outcome, ToIntFunction<String> errors) {
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            String mended = inferred(text, outcome, errors);
            if (mended == null) {
                return false;
            }
            Files.writeString(source, mended, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }

    /** The text with a diamond on each such creation in a line javac could not infer a call in; null when there is none. */
    static String inferred(String text, CompilePool.Outcome outcome, ToIntFunction<String> errors) {
        SourceForms.Touching lines = new SourceForms.Touching();
        for (String[] d : outcome.diagnostics) {
            int start = Integer.parseInt(d[1]);
            if (d[3] != null && d[3].contains("cannot infer type-variable") && start >= 0 && start <= text.length()) {
                int end = text.indexOf('\n', start);
                lines.add(new int[] {text.lastIndexOf('\n', Math.max(0, start - 1)) + 1, end < 0 ? text.length() : end});
            }
        }
        SourceForms.Parsed parsed = lines.isEmpty() || errors == null ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        // Where the diamond goes: behind the name of the created class.
        List<Integer> places = new ArrayList<>();
        new TreeScanner<Void, Void>() {
            @Override public Void visitMethodInvocation(MethodInvocationTree node, Void unused) {
                for (var argument : node.getArguments()) {
                    if (SourceForms.bare(argument) instanceof NewClassTree made && made.getClassBody() == null
                            && (made.getIdentifier() instanceof IdentifierTree || made.getIdentifier() instanceof MemberSelectTree)
                            && parsed.within(made, lines) && parsed.end(made.getIdentifier()) > 0) {
                        places.add(parsed.end(made.getIdentifier()));
                    }
                }
                return super.visitMethodInvocation(node, unused);
            }
        }.scan(parsed.unit, null);
        if (places.isEmpty() || places.size() > 8) {
            return null;
        }
        places.sort((a, b) -> Integer.compare(b, a));
        int before = errors.applyAsInt(text);
        String current = text;
        for (int place : places) {
            String candidate = current.substring(0, place) + "<>" + current.substring(place);
            int now = before < 0 ? -1 : errors.applyAsInt(candidate);
            if (now >= 0 && now < before) {
                current = candidate;
                before = now;
            }
        }
        return current.equals(text) ? null : current;
    }
}
