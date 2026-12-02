package lunardeobf;

import com.sun.source.tree.BlockTree;
import com.sun.source.tree.StatementTree;
import com.sun.source.util.TreeScanner;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;

/**
 * A statement javac finds unreachable, {@code continue; throw new AssertionError();}: what a
 * decompiler leaves of an assertion whose failing branch it could not place. Such a statement
 * never runs, so it goes; whether the rest is the original's code the comparison tells.
 */
final class Unreachable {
    private Unreachable() {
    }

    /** Rewrites {@code source} in place. False when javac found every statement reachable. */
    static boolean apply(Path source, CompilePool.Outcome outcome) {
        Set<Integer> starts = new HashSet<>();
        for (String[] diagnostic : outcome.diagnostics) {
            if (diagnostic[0].equals("compiler.err.unreachable.stmt")) {
                starts.add(Integer.parseInt(diagnostic[1]));
            }
        }
        if (starts.isEmpty()) {
            return false;
        }
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            String mended = without(text, starts);
            if (mended == null) {
                return false;
            }
            Files.writeString(source, mended, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }

    /** The source without the statements of a block that start at the given offsets, or null when there are none. */
    static String without(String text, Set<Integer> starts) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitBlock(BlockTree node, Void unused) {
                for (StatementTree statement : node.getStatements()) {
                    if (starts.contains(parsed.start(statement))) {
                        int from = parsed.start(statement);
                        while (from > 0 && Character.isWhitespace(text.charAt(from - 1))) {
                            from--;
                        }
                        parsed.edits.add(new Object[] {from, parsed.end(statement), ""});
                    }
                }
                return super.visitBlock(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }
}
