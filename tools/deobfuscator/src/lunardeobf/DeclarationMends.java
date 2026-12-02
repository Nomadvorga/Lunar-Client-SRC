package lunardeobf;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.function.ToIntFunction;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Three things a decompiler gets wrong in what a source declares, each named by javac. An enum
 * without constants is printed without the {@code ;} that has to stand in front of its members.
 * Two classes of one simple name are both imported: one import goes, that of the class the source
 * also names in full, or else the one javac then has less to say without. And a type argument is written that the type's bound does not allow,
 * {@code (Track<Clip>)x} for {@code Track<V extends Keyed<V>>}: the type is named raw, which is
 * the same class to the compiled code.
 */
final class DeclarationMends {
    private static final Pattern ENUM = Pattern.compile("\\benum\\s+[\\w$]+(?:\\s+implements\\s[\\w$.,<>?\\s]+)?\\s*$");
    private static final Pattern IMPORT = Pattern.compile("(?m)^import ((?:[\\w$]+\\.)+)([\\w$]+);[ \\t]*\\r?\\n");

    private DeclarationMends() {
    }

    /** Rewrites {@code source} in place. False when javac reported none of the three; {@code errors} counts javac's errors in a text. */
    static boolean apply(Path source, CompilePool.Outcome outcome, ToIntFunction<String> errors) {
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            String mended = mended(text, outcome, errors);
            if (mended == null || mended.equals(text)) {
                return false;
            }
            Files.writeString(source, mended, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }

    static String mended(String text, CompilePool.Outcome outcome, ToIntFunction<String> errors) {
        for (String[] d : outcome.diagnostics) {
            int start = Integer.parseInt(d[1]);
            if (start < 0 || start > text.length()) {
                continue;
            }
            String mended = switch (d[0]) {
                case "compiler.err.enum.constant.expected" -> withoutConstants(text, start);
                case "compiler.err.already.defined.single.import" -> errors == null ? null : withOneImport(text, start, errors);
                case "compiler.err.not.within.bounds" -> withRawType(text, start);
                default -> null;
            };
            if (mended != null) {
                return mended;
            }
        }
        return null;
    }

    /** {@code enum X { private int f;} as {@code enum X {; private int f;}, for the member javac expected a constant at. */
    static String withoutConstants(String text, int member) {
        int brace = member - 1;
        while (brace >= 0 && Character.isWhitespace(text.charAt(brace))) {
            brace--;
        }
        if (brace < 0 || text.charAt(brace) != '{' || !ENUM.matcher(text.substring(text.lastIndexOf(';', brace) + 1, brace)).find()) {
            return null;
        }
        return text.substring(0, brace + 1) + ";" + text.substring(brace + 1);
    }

    /** The text without one of the two imports of the simple name imported at the given place. */
    static String withOneImport(String text, int place, ToIntFunction<String> errors) {
        int line = text.lastIndexOf('\n', Math.max(0, place - 1)) + 1;
        Matcher second = IMPORT.matcher(text);
        if (!second.find(line) || second.start() != line) {
            return null;
        }
        String later = text.substring(0, second.start()) + text.substring(second.end());
        Matcher first = IMPORT.matcher(text);
        while (first.find() && first.start() < line) {
            if (first.group(2).equals(second.group(2))) {
                String earlier = text.substring(0, first.start()) + text.substring(first.end());
                // A class the decompiler names in full somewhere is the one the simple name is not for.
                boolean firstFull = named(later, first.group(1) + first.group(2));
                if (firstFull != named(earlier, second.group(1) + second.group(2))) {
                    return firstFull ? earlier : later;
                }
                return errors != null && errors.applyAsInt(earlier) < errors.applyAsInt(later) ? earlier : later;
            }
        }
        return null;
    }

    /** True when the text names the class in full outside its imports. */
    private static boolean named(String text, String name) {
        return Pattern.compile("(?<![\\w$.]|import )" + Pattern.quote(name) + "(?![\\w$])").matcher(text).find();
    }

    /** The text without the type argument list around the given place; null when the place is in none. */
    static String withRawType(String text, int place) {
        int open = -1;
        int depth = 0;
        for (int at = place - 1; at >= 0 && open < 0; at--) {
            char c = text.charAt(at);
            if (c == '>') {
                depth++;
            } else if (c == '<' && depth-- == 0) {
                open = at;
            } else if (!argument(c)) {
                return null;
            }
        }
        depth = 0;
        for (int at = Math.max(open + 1, place); open > 0 && at < text.length(); at++) {
            char c = text.charAt(at);
            if (c == '<') {
                depth++;
            } else if (c == '>' && depth-- == 0) {
                return Character.isJavaIdentifierPart(text.charAt(open - 1)) ? text.substring(0, open) + text.substring(at + 1) : null;
            } else if (!argument(c)) {
                return null;
            }
        }
        return null;
    }

    private static boolean argument(char c) {
        return Character.isJavaIdentifierPart(c) || c == '.' || c == ',' || c == ' ' || c == '?' || c == '[' || c == ']' || c == '&' || c == '@';
    }
}
