package dev.lunarmodules.modules.stopwatch;

import java.util.Locale;

/** C_04822.C_04823, in its original declaration order. */
public enum TimeDisplay {
    DEFAULT("12:34:56", "%d:%02d:%02d", true, true, false),
    COMPACT_1("12:34", "%d:%02d", true, false, false),
    COMPACT_2("12:34:56.789", "%d:%02d:%02d.%03d", true, true, true),
    COMPACT_3("12:34:56:789", "%d:%02d:%02d:%03d", true, true, true),
    SPREAD_1("12 : 34 : 56", "%d : %02d : %02d", true, true, false),
    SPREAD_2("12 : 34", "%d : %02d", true, false, false),
    SPREAD_3("12 : 34 : 56 . 789", "%d : %02d : %02d . %03d", true, true, true),
    SPREAD_4("12 : 34 : 56 : 789", "%d : %02d : %02d : %03d", true, true, true),
    EASY_1("12h 34m", "%2dh %2dm", true, false, false),
    EASY_2("12h 34m 56s", "%2dh %2dm %02ds", true, true, false),
    EASY_3("12h 34m 56s 789ms", "%2dh %2dm %2ds %03dms", true, true, true),
    STOPWATCH("123.456s", "%d.%03ds", false, true, true),
    MILLISECONDS("12345ms", "%dms", false, false, true);

    private final String display, pattern;
    private final boolean hours, seconds, milliseconds;
    TimeDisplay(String display, String pattern, boolean hours, boolean seconds, boolean milliseconds) {
        this.display = display; this.pattern = pattern;
        this.hours = hours; this.seconds = seconds; this.milliseconds = milliseconds;
    }
    public String id() { return name(); }
    @Override public String toString() { return display; }
    public String format(long time) { return format(time, Locale.getDefault()); }
    public String format(long time, Locale locale) {
        if (hours) {
            long h = time / 3600000L % 24L, m = time / 60000L % 60L;
            if (!seconds) return String.format(locale, pattern, h, m);
            long s = time / 1000L % 60L;
            return milliseconds ? String.format(locale, pattern, h, m, s, time % 1000L)
                                : String.format(locale, pattern, h, m, s);
        }
        if (!seconds) return String.format(locale, pattern, time);
        return milliseconds ? String.format(locale, pattern, time / 1000L, time % 1000L)
                            : String.format(locale, pattern, time / 1000L);
    }
}
