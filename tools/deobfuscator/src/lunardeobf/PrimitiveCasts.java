package lunardeobf;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * {@code put(key, (long)value, time, unit)} for a {@code value} of a type variable: a decompiler
 * that mixes up two parameters of a call writes the primitive cast of one on the other. javac
 * says that the primitive cannot go where a reference is wanted; the cast goes, because the
 * original, which passed a reference there, cannot have had it.
 */
final class PrimitiveCasts {
    private static final Pattern REJECTED = Pattern.compile(
            "^incompatible types: (?:bad type in conditional expression\\s+)?(long|int|short|byte|char|float|double|boolean) cannot be converted to (?!java\\.lang\\.)[\\w.]+");

    private PrimitiveCasts() {
    }

    /** Rewrites {@code source} in place. False when javac rejected no such cast. */
    static boolean apply(Path source, CompilePool.Outcome outcome) {
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            String mended = without(text, outcome);
            if (mended == null) {
                return false;
            }
            Files.writeString(source, mended, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }

    /** The text without the primitive casts javac rejected the value of; null when there is none. */
    static String without(String text, CompilePool.Outcome outcome) {
        // {start, end} of the cast in front of its value
        List<int[]> casts = new ArrayList<>();
        for (String[] d : outcome.diagnostics) {
            int start = Integer.parseInt(d[1]);
            Matcher rejected = d[0].equals("compiler.err.prob.found.req") && d[3] != null ? REJECTED.matcher(d[3]) : null;
            if (rejected != null && rejected.find() && start >= 0 && text.startsWith("(" + rejected.group(1) + ")", start)
                    && casts.stream().noneMatch(cast -> cast[0] == start)) {
                casts.add(new int[] {start, start + rejected.group(1).length() + 2});
            }
        }
        if (casts.isEmpty()) {
            return null;
        }
        casts.sort((a, b) -> Integer.compare(b[0], a[0]));
        StringBuilder out = new StringBuilder(text);
        for (int[] cast : casts) {
            out.delete(cast[0], cast[1]);
        }
        return out.toString();
    }
}
