package lunardeobf;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * {@code case Kind.WRAPPED:} in a switch over an enum, which a decompiler writes where the
 * constant's class is not the switched value's declared class: before Java 21 javac takes the
 * constant's bare name only, and looks it up in the class of the value.
 */
final class CaseLabels {
    private static final Pattern QUALIFIED = Pattern.compile("(?:[\\w$]+\\s*\\.\\s*)+([\\w$]+)");

    private CaseLabels() {
    }

    /** Rewrites {@code source} in place. False when javac rejected no label for its qualifier. */
    static boolean apply(Path source, CompilePool.Outcome outcome) {
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            String mended = unqualified(text, outcome);
            if (mended == null || mended.equals(text)) {
                return false;
            }
            Files.writeString(source, mended, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }

    static String unqualified(String text, CompilePool.Outcome outcome) {
        // start of the label -> {end, bare name}
        TreeMap<Integer, String[]> labels = new TreeMap<>();
        for (String[] d : outcome.diagnostics) {
            int start = Integer.parseInt(d[1]);
            if (!d[0].equals("compiler.err.enum.label.must.be.unqualified.enum") || start < 0 || start > text.length()) {
                continue;
            }
            Matcher label = QUALIFIED.matcher(text);
            if (label.find(start) && label.start() == start) {
                labels.put(start, new String[] {Integer.toString(label.end()), label.group(1)});
            }
        }
        StringBuilder out = new StringBuilder(text);
        for (var label : labels.descendingMap().entrySet()) {
            out.replace(label.getKey(), Integer.parseInt(label.getValue()[0]), label.getValue()[1]);
        }
        return labels.isEmpty() ? null : out.toString();
    }
}
