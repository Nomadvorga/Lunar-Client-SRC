package lunardeobf;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * {@code box.value = (V)Math.max(a, b)}: a decompiler casts what is stored in a field of a
 * generic class to that class's type variable, a name that means nothing where the store stands.
 * A cast to a type variable checks nothing, so the cast goes.
 */
final class UnknownCasts {
    private static final Pattern MISSING = Pattern.compile("symbol:\\s+class ([\\w$]+)\\s");

    private UnknownCasts() {
    }

    /** Rewrites {@code source} in place. False when javac missed no class that a cast names. */
    static boolean apply(Path source, CompilePool.Outcome outcome) {
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            String mended = without(text, outcome);
            if (mended == null || mended.equals(text)) {
                return false;
            }
            Files.writeString(source, mended, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }

    static String without(String text, CompilePool.Outcome outcome) {
        // start of the cast -> its end
        TreeMap<Integer, Integer> casts = new TreeMap<>();
        for (String[] d : outcome.diagnostics) {
            int start = Integer.parseInt(d[1]);
            Matcher missing = d[0].equals("compiler.err.cant.resolve.location") && d.length > 3 && d[3] != null ? MISSING.matcher(d[3]) : null;
            if (missing != null && missing.find() && start > 0 && text.startsWith(missing.group(1) + ")", start) && text.charAt(start - 1) == '('
                    && start + missing.group(1).length() + 1 < text.length()
                    && (Character.isJavaIdentifierStart(text.charAt(start + missing.group(1).length() + 1))
                            || text.charAt(start + missing.group(1).length() + 1) == '(')) {
                casts.put(start - 1, start + missing.group(1).length() + 1);
            }
        }
        StringBuilder out = new StringBuilder(text);
        for (var cast : casts.descendingMap().entrySet()) {
            out.delete(cast.getKey(), cast.getValue());
        }
        return casts.isEmpty() ? null : out.toString();
    }
}
