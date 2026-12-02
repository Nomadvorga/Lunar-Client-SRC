package lunardeobf;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * {@code (Function<Object, Future>)((K)(this::get))} as {@code (Function<K, Future>)(this::get)}: a method
 * reference whose method takes a type variable, handed over as an interface of {@code Object}. javac first
 * says that Object cannot be converted to {@code K}, and of the cast to {@code K} that this brings, that
 * {@code K} is not a functional interface: the variable belongs in the interface's type arguments, where
 * it leaves the erased types as they are.
 */
final class ReferenceCasts {
    private static final Pattern NOT_FUNCTIONAL = Pattern.compile("^incompatible types: (\\w+) is not a functional interface");
    private static final Pattern CASTS = Pattern.compile("(\\(\\s*[\\w.]+<)([^()<>]*)(>\\s*\\)\\s*)\\(\\((\\w+)\\)\\($");

    private ReferenceCasts() {
    }

    /** Rewrites {@code source} in place. False when javac rejected no such cast. */
    static boolean apply(Path source, CompilePool.Outcome outcome) {
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            String mended = retyped(text, outcome);
            if (mended == null) {
                return false;
            }
            Files.writeString(source, mended, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }

    /** The text with the first such reference retyped; null when there is none. */
    static String retyped(String text, CompilePool.Outcome outcome) {
        for (String[] d : outcome.diagnostics) {
            Matcher named = d[0].equals("compiler.err.prob.found.req") && d[3] != null ? NOT_FUNCTIONAL.matcher(d[3]) : null;
            int start = Integer.parseInt(d[1]);
            if (named == null || !named.find() || start < 0 || start > text.length()) {
                continue;
            }
            String cast = "(" + named.group(1) + ")(";
            start += text.startsWith(cast, start) ? cast.length() : text.startsWith("(" + cast, start) ? cast.length() + 1 : 0;
            Matcher casts = CASTS.matcher(text.substring(Math.max(0, start - 300), start));
            int end = SourceRepair.expressionEnd(text, start);
            if (!casts.find() || !casts.group(4).equals(named.group(1)) || !text.startsWith("))", end)) {
                continue;
            }
            String[] arguments = casts.group(2).split(",", -1);
            for (int i = 0; i < arguments.length; i++) {
                if (arguments[i].trim().equals("Object") || arguments[i].trim().equals("java.lang.Object")) {
                    arguments[i] = arguments[i].replace("java.lang.Object", "Object").replace("Object", named.group(1));
                    int from = Math.max(0, start - 300) + casts.start();
                    return text.substring(0, from) + casts.group(1) + String.join(",", arguments) + casts.group(3)
                            + text.substring(start, end) + text.substring(end + 2);
                }
            }
        }
        return null;
    }
}
