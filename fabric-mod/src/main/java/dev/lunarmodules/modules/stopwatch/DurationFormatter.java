package dev.lunarmodules.modules.stopwatch;

import java.util.ArrayList;
import java.util.List;

/** Replaceable boundary for the external Commons Lang DurationFormatUtils dependency. */
@FunctionalInterface
public interface DurationFormatter {
    String format(long milliseconds, String pattern) throws Exception;

    /** Signals a missing external dependency feature, distinct from a formatter's ordinary failure. */
    final class UnresolvedFormatException extends UnsupportedOperationException {
        public UnresolvedFormatException(String message) { super(message); }
    }

    /** Portable Commons-style duration tokens y M d H m s S and quoted literals. */
    DurationFormatter PORTABLE = DurationFormatter::formatPortable;

    private static String formatPortable(long millis, String pattern) {
        if (millis < 0) throw new IllegalArgumentException("Negative duration");
        List<Token> tokens = new ArrayList<>();
        boolean quoted = false;
        StringBuilder literal = null;
        for (int i = 0; i < pattern.length(); i++) {
            char c = pattern.charAt(i);
            // Brackets inside quoted literals have the same meaning in both library generations.
            if (!quoted && (c == '[' || c == ']'))
                throw new UnresolvedFormatException("Optional duration sections require the host formatter");
            if (c == '\'') {
                quoted = !quoted;
                if (quoted) { literal = new StringBuilder(); tokens.add(new Token('\0', literal)); }
                else literal = null;
            } else if (quoted || "yMdHmsS".indexOf(c) < 0) {
                if (literal == null) { literal = new StringBuilder(); tokens.add(new Token('\0', literal)); }
                literal.append(c);
            } else {
                literal = null;
                if (!tokens.isEmpty() && tokens.get(tokens.size() - 1).unit == c) tokens.get(tokens.size() - 1).count++;
                else tokens.add(new Token(c, null));
            }
        }
        if (quoted) throw new IllegalArgumentException("Unmatched quote");
        long days = 0, hours = 0, minutes = 0, seconds = 0;
        if (contains(tokens, 'd')) { days = millis / 86400000L; millis -= days * 86400000L; }
        if (contains(tokens, 'H')) { hours = millis / 3600000L; millis -= hours * 3600000L; }
        if (contains(tokens, 'm')) { minutes = millis / 60000L; millis -= minutes * 60000L; }
        if (contains(tokens, 's')) { seconds = millis / 1000L; millis -= seconds * 1000L; }
        StringBuilder result = new StringBuilder();
        boolean lastWasSeconds = false;
        for (Token t : tokens) {
            if (t.unit == '\0') { result.append(t.literal); continue; }
            long value = switch (t.unit) {
                case 'd' -> days; case 'H' -> hours; case 'm' -> minutes;
                case 's' -> seconds; case 'S' -> millis; default -> 0;
            };
            int padding = t.unit == 'S' && lastWasSeconds ? Math.max(3, t.count) : t.count;
            String number = Long.toString(value);
            result.append("0".repeat(Math.max(0, padding - number.length()))).append(number);
            if (t.unit == 's') lastWasSeconds = true;
            else if (t.unit != 'S') lastWasSeconds = false;
            else lastWasSeconds = false;
        }
        return result.toString();
    }

    private static boolean contains(List<Token> tokens, char unit) {
        return tokens.stream().anyMatch(t -> t.unit == unit);
    }
    final class Token {
        final char unit;
        final StringBuilder literal;
        int count = 1;
        Token(char unit, StringBuilder literal) { this.unit = unit; this.literal = literal; }
    }
}
