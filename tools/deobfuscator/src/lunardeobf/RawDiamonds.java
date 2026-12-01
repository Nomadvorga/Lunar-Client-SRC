package lunardeobf;

import com.sun.source.tree.NewClassTree;
import com.sun.source.tree.ParameterizedTypeTree;
import com.sun.source.util.TreeScanner;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * {@code new Box<>(value)} where javac cannot infer the type arguments: the original passed a
 * value it had cast to another parameterization, {@code new Box<>((Source<K, Future<V>>)source)},
 * and such a cast leaves nothing in the class file for a decompiler to show. Without the diamond
 * the creation takes any arguments of the right classes and compiles into the same instructions.
 */
final class RawDiamonds {
    private RawDiamonds() {
    }

    /** Rewrites {@code source} in place. False when no error is about such a creation. */
    static boolean apply(Path source, CompilePool.Outcome outcome) {
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            String mended = bare(text, outcome);
            if (mended == null) {
                return false;
            }
            Files.writeString(source, mended, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }

    /** The text without the diamond on each creation javac could not infer one for; null when there is none. */
    static String bare(String text, CompilePool.Outcome outcome) {
        // Where javac points for such an error: at the creation, in front of its arguments.
        List<Integer> places = new ArrayList<>();
        for (String[] d : outcome.diagnostics) {
            int start = Integer.parseInt(d[1]);
            if ((d[0].startsWith("compiler.err.cant.apply.diamond") || d[3] != null && d[3].contains("cannot infer type arguments for"))
                    && start >= 0 && start <= text.length()) {
                places.add(start);
            }
        }
        SourceForms.Parsed parsed = places.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitNewClass(NewClassTree node, Void unused) {
                if (node.getIdentifier() instanceof ParameterizedTypeTree type && type.getTypeArguments().isEmpty()
                        && node.getClassBody() == null) {
                    int from = parsed.start(node);
                    int to = parsed.end(type);
                    for (int place : places) {
                        if (from >= 0 && place >= from && place <= to) {
                            parsed.edits.add(new Object[] {parsed.end(type.getType()), to, ""});
                            break;
                        }
                    }
                }
                return super.visitNewClass(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }
}
