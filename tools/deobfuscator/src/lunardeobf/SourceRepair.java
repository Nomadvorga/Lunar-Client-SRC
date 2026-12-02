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

    private static final Pattern LOSSY = Pattern.compile("^incompatible types: possible lossy conversion from int to (byte|short|char)$");
    private static final Pattern ASSIGNED = Pattern.compile("(\\w+) = $");
    private static final Pattern FOR_EACH = Pattern.compile("\\s*for \\([^;]*[\\w>\\]] : ");
    private static final java.util.Map<String, String> BOXES = java.util.Map.of("int", "Integer", "long", "Long",
            "boolean", "Boolean", "double", "Double", "float", "Float", "char", "Character", "byte", "Byte", "short", "Short");

    private static final Pattern HALF_CAST = Pattern.compile("\\((?:[\\w$]+\\.)*[\\w$]+<[^();]*, >\\)");

    private SourceRepair() {
    }

    /**
     * The source without the casts a decompiler left a type argument out of, {@code (Function<Object, >)x -> y}:
     * no type can be read from them, and what they stand before, a lambda, gets its type from where it is used.
     * Null when there is none.
     */
    static String withoutHalfCasts(String text) {
        String mended = HALF_CAST.matcher(text).replaceAll("");
        return mended.equals(text) ? null : mended;
    }

    private static final Pattern NUMBERED_CLASS = Pattern.compile("\\bclass\\s+(\\d+)([A-Za-z_$][\\w$]*)");

    /**
     * The source with its local classes under their own names: a decompiler writes a local class
     * {@code Outer$1Name} whose recorded simple name is {@code 1Name} as {@code class 1Name}, which
     * is no name javac reads. Null when there is none.
     */
    static String withoutNumberedNames(String text) {
        String mended = text;
        Matcher declared = NUMBERED_CLASS.matcher(text);
        while (declared.find()) {
            String numbered = Pattern.quote(declared.group(1) + declared.group(2));
            String name = Matcher.quoteReplacement(declared.group(2));
            mended = mended.replaceAll("_" + Pattern.quote(declared.group(2)) + "/\\* \\$VF was: " + numbered + " \\*/", name)
                    .replaceAll("(?<![\\w$.])" + numbered + "(?![\\w$])", name);
        }
        return mended.equals(text) ? null : mended;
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

    /**
     * Where the expression starting at the given place ends: javac gives no end for a complaint
     * about an argument it looked at on a copy of the tree. The expression is taken to reach up to
     * what closes or separates the place it stands in; -1 when the text runs out first.
     */
    static int expressionEnd(String text, int start) {
        int depth = 0;
        for (int at = start; at < text.length(); at++) {
            char c = text.charAt(at);
            if (c == '"' || c == '\'') {
                for (at++; at < text.length() && text.charAt(at) != c; at++) {
                    at += text.charAt(at) == '\\' ? 1 : 0;
                }
            } else if (c == '(' || c == '[' || c == '{') {
                depth++;
            } else if (c == ')' || c == ']' || c == '}') {
                if (depth-- == 0) {
                    return at;
                }
            } else if (c == ':' && at + 1 < text.length() && text.charAt(at + 1) == ':') {
                at++;
            } else if (depth == 0 && (c == ',' || c == ';' || c == '?' || c == ':')) {
                return at;
            }
        }
        return -1;
    }

    private static final Pattern DECLARED = Pattern.compile("(?:^|\\s)((?:[\\w$]+\\.)*[\\w$]+)(?:<[^;=()]*>)?((?:\\[\\])*) [\\w$]+ = $");

    /**
     * The raw type of the local whose initializer starts at the given place, null when no declaration
     * stands in front of it: what a value is cast to when javac's message was cut off inside the type's name.
     */
    static String declared(String text, int start) {
        Matcher m = DECLARED.matcher(text.substring(text.lastIndexOf('\n', Math.max(0, start - 1)) + 1, start));
        return m.find() ? m.group(1) + m.group(2) : null;
    }

    private static final Pattern MISSING = Pattern.compile("symbol:\\s+variable ([\\w$]+)");

    /**
     * {@code if (x instanceof T v) { .. } else { v = ..; }} with {@code v} used behind it, as
     * {@code T v; if (x instanceof T) { v = (T)x; .. } else { v = ..; }}: a decompiler takes the
     * test and the cast for a pattern although the variable lives on after the statement, where
     * javac does not know a pattern's variable. Null when no missing variable is one of a pattern.
     */
    static String withoutEscapingPatterns(String text, CompilePool.Outcome outcome) {
        java.util.TreeMap<Integer, String[]> edits = new java.util.TreeMap<>();
        for (String[] d : outcome.diagnostics) {
            Matcher missing = d[0].equals("compiler.err.cant.resolve.location") && d[3] != null ? MISSING.matcher(d[3]) : null;
            int start = Integer.parseInt(d[1]);
            if (missing == null || !missing.find() || start < 0 || start > text.length()) {
                continue;
            }
            Matcher test = Pattern.compile("(?m)^([ \\t]*)if \\(([\\w$]+) instanceof ([\\w.$]+(?:<[^()]*>)?) "
                    + Pattern.quote(missing.group(1)) + "\\) \\{").matcher(text.substring(0, start));
            String[] edit = null;
            int at = -1;
            while (test.find()) {
                at = test.start();
                edit = new String[] {Integer.toString(test.end()), test.group(1) + test.group(3) + " " + missing.group(1) + ";\n"
                        + test.group(1) + "if (" + test.group(2) + " instanceof " + test.group(3) + ") {\n" + test.group(1) + "   "
                        + missing.group(1) + " = (" + test.group(3) + ")" + test.group(2) + ";"};
            }
            if (edit != null) {
                edits.put(at, edit);
            }
        }
        StringBuilder out = new StringBuilder(text);
        for (java.util.Map.Entry<Integer, String[]> edit : edits.descendingMap().entrySet()) {
            out.replace(edit.getKey(), Integer.parseInt(edit.getValue()[0]), edit.getValue()[1]);
        }
        return edits.isEmpty() ? null : out.toString();
    }

    /**
     * javac's message about a value of the wrong type, as it reads for a plain value: without the
     * line that says the value is one side of a conditional, and without type annotations.
     */
    static String plain(String message) {
        return message.trim().replaceAll("@[\\w.$]+ ", "")
                .replaceFirst("^(incompatible types: )bad type in conditional expression\\s+(?=[^\\n]* cannot be converted to )", "$1");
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
                if (end < 0 && start >= 0 && start < text.length() && d[0].equals("compiler.err.prob.found.req")) {
                    end = expressionEnd(text, start);
                }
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
                } else if (d[0].equals("compiler.err.prob.found.req") && LOSSY.matcher(d[3].trim()).matches()) {
                    // "x = <int expression>" for a local declared byte, short or char: the original never
                    // narrowed here, so the local was an int that only looked small.
                    Matcher lossy = LOSSY.matcher(d[3].trim());
                    Matcher assigned = ASSIGNED.matcher(text.substring(Math.max(0, start - 80), start));
                    if (lossy.matches() && assigned.find()) {
                        Matcher declared = Pattern.compile("\\b" + lossy.group(1) + " (?=" + Pattern.quote(assigned.group(1)) + "\\b)")
                                .matcher(text.substring(0, start));
                        int at = -1;
                        while (declared.find()) {
                            at = declared.start();
                        }
                        if (at >= 0) {
                            edits.add(new Edit(at, at + lossy.group(1).length(), "int"));
                        }
                    }
                } else if (d[0].equals("compiler.err.prob.found.req")) {
                    // What is passed for "? super K" may be a K.
                    Matcher m = CONVERT.matcher(plain(d[3]).replaceFirst("(cannot be converted to )capture#\\d+ of \\? super ", "$1"));
                    // javac's message is cut off at a fixed length; half a type is no type.
                    if (m.matches() && !m.group(2).contains("capture") && !d[3].contains("lambda")
                            && count(m.group(2), '<') == count(m.group(2), '>')) {
                        // The original had a cast here that generics made implicit; they are gone from
                        // the declaration the decompiler saw, so the cast is spelled out.
                        String type = m.group(2).trim();
                        if (type.endsWith(".")) {
                            type = declared(text, start);
                            if (type == null) {
                                continue;
                            }
                        }
                        int lineStart = text.lastIndexOf('\n', start) + 1;
                        if (FOR_EACH.matcher(text.substring(lineStart, start)).matches()) {
                            // In "for (T x : items)" javac complains about the items, but it is their
                            // element type that is missing.
                            type = "Iterable<" + BOXES.getOrDefault(type, type) + ">";
                        }
                        // Through the raw type: List<Object> is no List<String> for javac, and the
                        // raw step costs no instruction.
                        int generic = type.indexOf('<');
                        String cast = "((" + type + ")" + (generic > 0 ? "(" + type.substring(0, generic) + ")" : "");
                        // A primitive becomes a T as its box.
                        String box = BOXES.get(m.group(1).trim());
                        cast += box != null && !BOXES.containsKey(type) && !type.startsWith("java.lang.") ? "(" + box + ")" : "";
                        // A cast that is there already and did not help will not help twice.
                        if (!text.startsWith("((" + type + ")", start)) {
                            edits.add(new Edit(start, end, cast + "(" + text.substring(start, end) + "))"));
                        }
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
