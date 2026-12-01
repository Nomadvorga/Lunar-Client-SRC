package lunardeobf;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Local variables a decompiler typed too narrowly. Without a variable table a local that only ever
 * holds small numbers looks like a byte, a short or a char. Such a local cannot have been counted
 * with {@code x++} or {@code x += n} in the original, though: javac compiles those to a single
 * increment instruction for an int only, and to arithmetic followed by a narrowing for the
 * smaller types, which a decompiler shows as {@code x = (byte)(x + n)}.
 */
final class LocalTypes {
    private static final Pattern DECLARED = Pattern.compile("\\b(byte|short|char) (\\w+) = ");

    private LocalTypes() {
    }

    /** The source with those locals declared int; null when there are none. */
    static String widen(String text) {
        SourceSplicer parsed = SourceSplicer.parse(text);
        if (parsed == null) {
            return null;
        }
        // {start, end} of each type name to replace.
        List<int[]> edits = new ArrayList<>();
        for (SourceSplicer.Method method : parsed.methods) {
            String body = text.substring(method.start, method.end);
            Matcher declared = DECLARED.matcher(body);
            while (declared.find()) {
                String name = Pattern.quote(declared.group(2));
                Pattern counted = Pattern.compile("(?<![\\w.])" + name + "\\s*(\\+\\+|--|(?:[-+*/%&|^]|<<|>>>?)=)|(\\+\\+|--)" + name + "\\b");
                if (counted.matcher(body).find(declared.end())) {
                    edits.add(new int[] {method.start + declared.start(1), method.start + declared.end(1)});
                }
            }
        }
        if (edits.isEmpty()) {
            return null;
        }
        edits.sort((a, b) -> Integer.compare(b[0], a[0]));
        StringBuilder out = new StringBuilder(text);
        int limit = Integer.MAX_VALUE;
        for (int[] edit : edits) {
            if (edit[1] <= limit) {
                out.replace(edit[0], edit[1], "int");
                limit = edit[0];
            }
        }
        return out.toString();
    }
}
