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
 * Mends decompiler output that javac rejects for reasons with a mechanical cure. Nothing here has
 * to be right: the mended source is compiled and its classes are compared with the originals like
 * any other, so a wrong guess only costs a compile.
 */
final class SourceRepair {
    private static final Pattern CONVERT = Pattern.compile(
            "^incompatible types: (.+?) cannot be converted to ([A-Za-z_$][\\w.$<>,\\[\\]? ]*)$");
    private static final Pattern IMPORT = Pattern.compile("import ((?:[\\w$]+\\.)+)([\\w$]+)\\.([\\w$]+);");

    private static final Pattern FOR_EACH = Pattern.compile("\\s*for \\([^;]*[\\w>\\]] : ");
    private static final java.util.Map<String, String> BOXES = java.util.Map.of("int", "Integer", "long", "Long",
            "boolean", "Boolean", "double", "Double", "float", "Float", "char", "Character", "byte", "Byte", "short", "Short");

    private SourceRepair() {
    }

    private static final class Edit {
        final int start;
        final int end;
        final String text;

        Edit(int start, int end, String text) {
            this.start = start;
            this.end = end;
            this.text = text;
        }
    }

    private static int count(String text, char wanted) {
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            count += text.charAt(i) == wanted ? 1 : 0;
        }
        return count;
    }

    /** Rewrites {@code source} in place. False when none of the errors is one this class can mend. */
    static boolean apply(Path source, CompilePool.Outcome outcome) {
        if (outcome.diagnostics.isEmpty()) {
            return false;
        }
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            List<Edit> edits = new ArrayList<>();
            List<String[]> requalify = new ArrayList<>();
            for (String[] d : outcome.diagnostics) {
                int start = Integer.parseInt(d[1]);
                int end = Integer.parseInt(d[2]);
                if (start < 0 || end <= start || end > text.length()) {
                    continue;
                }
                if (d[0].equals("compiler.err.report.access")) {
                    int lineStart = text.lastIndexOf('\n', start) + 1;
                    int lineEnd = text.indexOf('\n', start);
                    Matcher m = IMPORT.matcher(text.substring(lineStart, lineEnd < 0 ? text.length() : lineEnd).trim());
                    if (m.matches()) {
                        // A nested class that is protected or package-private cannot be imported, only
                        // named through its outer class from where it is accessible.
                        edits.add(new Edit(lineStart, lineEnd < 0 ? text.length() : lineEnd, ""));
                        boolean outerImported = text.contains("import " + m.group(1) + m.group(2) + ";");
                        requalify.add(new String[] {m.group(3),
                                (outerImported ? "" : m.group(1)) + m.group(2) + "." + m.group(3)});
                    }
                } else if (d[0].equals("compiler.err.prob.found.req")) {
                    Matcher m = CONVERT.matcher(d[3].trim());
                    // javac's message is cut off at a fixed length; half a type is no type.
                    if (m.matches() && !m.group(2).contains("capture") && !d[3].contains("lambda")
                            && count(m.group(2), '<') == count(m.group(2), '>')) {
                        // The original had a cast here that generics made implicit; they are gone from
                        // the declaration the decompiler saw, so the cast is spelled out.
                        String type = m.group(2).trim();
                        int lineStart = text.lastIndexOf('\n', start) + 1;
                        if (FOR_EACH.matcher(text.substring(lineStart, start)).matches()) {
                            // In "for (T x : items)" javac complains about the items, but it is their
                            // element type that is missing.
                            type = "Iterable<" + BOXES.getOrDefault(type, type) + ">";
                        }
                        edits.add(new Edit(start, end, "((" + type + ")(" + text.substring(start, end) + "))"));
                    }
                }
            }
            if (edits.isEmpty()) {
                return false;
            }
            edits.sort((a, b) -> Integer.compare(b.start, a.start));
            StringBuilder out = new StringBuilder(text);
            int limit = Integer.MAX_VALUE;
            for (Edit edit : edits) {
                if (edit.end > limit) {
                    continue;
                }
                out.replace(edit.start, edit.end, edit.text);
                limit = edit.start;
            }
            String mended = out.toString();
            for (String[] pair : requalify) {
                mended = Pattern.compile("(?<![\\w.$\"])" + Pattern.quote(pair[0]) + "(?![\\w$\"])")
                        .matcher(mended).replaceAll(Matcher.quoteReplacement(pair[1]));
            }
            if (mended.equals(text)) {
                return false;
            }
            Files.writeString(source, mended, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }
}
