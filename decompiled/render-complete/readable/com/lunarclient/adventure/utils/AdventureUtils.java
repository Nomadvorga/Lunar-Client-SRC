/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.adventure.utils;

import com.lunarclient.adventure.examiner.CompactStringExaminer;
import com.lunarclient.adventure.examiner.TerminalStringExaminer;
import java.util.function.Function;
import net.kyori.examination.Examinable;
import org.jetbrains.annotations.NotNull;

public class AdventureUtils {
    static public final boolean IS_RUNNING_TEST = AdventureUtils.isRunningTest();
    static public final Function<String, String> DEFAULT_ESCAPER = string -> string.replace("\"", "\\\"").replace("\\", "\\\\").replace("\b", "\\b").replace("\f", "\\f").replace("\n", "\\n").replace("\r", "\\r").replace("\t", "\\t");
    static private final CompactStringExaminer COMPACT_STRING_EXAMINER;
    static private final TerminalStringExaminer TERMINAL_STRING_EXAMINER;

    public AdventureUtils() {
        super();
    }

    @NotNull
    public static String toCompactString(@NotNull Examinable examinable) {
        return examinable.examine(COMPACT_STRING_EXAMINER);
    }

    @NotNull
    public static String toTerminalString(@NotNull Examinable examinable) {
        return examinable.examine(TERMINAL_STRING_EXAMINER);
    }

    private static boolean isRunningTest() {
        for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
            if (!stackTraceElement.getClassName().startsWith("org.junit.")) continue;
            return true;
        }
        return false;
    }

    static {
        if (System.getenv("COLORTERM") == null && System.getenv("TERM") == null) {
            System.setProperty("net.kyori.ansi.colorLevel", "truecolor");
        }
        COMPACT_STRING_EXAMINER = new CompactStringExaminer();
        TERMINAL_STRING_EXAMINER = new TerminalStringExaminer();
    }
}

