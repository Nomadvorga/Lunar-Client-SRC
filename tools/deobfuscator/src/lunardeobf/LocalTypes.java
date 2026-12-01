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

    private static final Pattern UNSET = Pattern.compile("\\b(byte|short|char) (\\w+);");

    private LocalTypes() {
    }

    /**
     * {@code byte x = 0; x = (byte)(a - b);} as {@code int x = 0; x = a - b;}, inside the given
     * ranges. A local that starts as a small constant looks like a byte, and the decompiler then
     * has to narrow what is assigned to it later; the original, an int, narrowed nothing.
     */
    static String unnarrow(String text, List<int[]> ranges) {
        // {start, end, replacement}.
        List<Object[]> edits = new ArrayList<>();
        for (int[] range : ranges) {
            String body = text.substring(range[0], range[1]);
            Matcher declared = DECLARED.matcher(body);
            java.util.Set<String> seen = new java.util.HashSet<>();
            while (declared.find()) {
                String type = declared.group(1);
                String name = declared.group(2);
                if (!seen.add(type + " " + name)) {
                    continue;
                }
                Matcher narrowed = Pattern.compile("(?<![\\w.])" + Pattern.quote(name) + " = (\\(" + type + "\\))").matcher(body);
                List<Object[]> found = new ArrayList<>();
                while (narrowed.find()) {
                    found.add(new Object[] {range[0] + narrowed.start(1), range[0] + narrowed.end(1), ""});
                }
                if (found.isEmpty()) {
                    continue;
                }
                edits.addAll(found);
                Matcher again = Pattern.compile("\\b" + type + " (?=" + Pattern.quote(name) + " = )").matcher(body);
                while (again.find()) {
                    edits.add(new Object[] {range[0] + again.start(), range[0] + again.start() + type.length(), "int"});
                }
            }
        }
        if (edits.isEmpty()) {
            return null;
        }
        edits.sort((a, b) -> Integer.compare((Integer) b[0], (Integer) a[0]));
        StringBuilder out = new StringBuilder(text);
        int limit = Integer.MAX_VALUE;
        for (Object[] edit : edits) {
            if ((Integer) edit[1] <= limit) {
                out.replace((Integer) edit[0], (Integer) edit[1], (String) edit[2]);
                limit = (Integer) edit[0];
            }
        }
        return out.toString();
    }

    /** The source with those locals declared int; null when there are none. */
    static String widen(String text) {
        return widen(text, DECLARED);
    }

    /** The same for locals declared without a value, {@code byte x;}, which get one on every path before they are counted. */
    static String widenUnset(String text) {
        return widen(text, UNSET);
    }

    private static String widen(String text, Pattern declaration) {
        SourceSplicer parsed = SourceSplicer.parse(text);
        if (parsed == null) {
            return null;
        }
        // {start, end} of each type name to replace.
        List<int[]> edits = new ArrayList<>();
        for (SourceSplicer.Method method : parsed.methods) {
            String body = text.substring(method.start, method.end);
            Matcher declared = declaration.matcher(body);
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
