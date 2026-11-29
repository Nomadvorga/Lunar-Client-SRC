package dev.renderhud.core;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Objects;

/** Pure render data and local providers for Clock, Memory, Day Counter and Playtime. */
public record LocalHudRenderData(LocalHudModule module, boolean visible, LocalHudSettings settings,
                                 LocalHudLayout.Layout layout, int textColor) {
    public LocalHudRenderData {
        Objects.requireNonNull(module, "module");
        Objects.requireNonNull(settings, "settings");
        Objects.requireNonNull(layout, "layout");
    }

    public static LocalHudRenderData clock(LocalHudState state, Instant instant, ZoneId zone,
                                           LocalHudLayout.TextMetrics metrics,
                                           int screenWidth, int screenHeight) {
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(zone, "zone");
        LocalHudSettings settings = normalized(state, LocalHudModule.CLOCK);
        String text = formatClock(instant, zone, settings);
        return build(state, settings, text, settings.textColor, metrics, screenWidth, screenHeight);
    }

    public static LocalHudRenderData dayCounter(LocalHudState state, WorldTimeSnapshot worldTime,
                                                LocalHudLayout.TextMetrics metrics,
                                                int screenWidth, int screenHeight) {
        Objects.requireNonNull(worldTime, "worldTime");
        LocalHudSettings settings = normalized(state, LocalHudModule.DAY_COUNTER);
        long ticks = settings.useWorldType ? worldTime.dayTime() : worldTime.gameTime();
        long days = Math.max(0L, ticks) / 24000L;
        String text = days == 1L ? "1 Day" : days + " Days";
        return build(state, settings, text, settings.textColor, metrics, screenWidth, screenHeight);
    }

    public static LocalHudRenderData memory(LocalHudState state, MemorySnapshot memory,
                                            LocalHudLayout.TextMetrics metrics,
                                            int screenWidth, int screenHeight) {
        Objects.requireNonNull(memory, "memory");
        LocalHudSettings settings = normalized(state, LocalHudModule.MEMORY);
        long used = memory.usedBytes();
        long maximum = memory.maxBytes();
        int percentage = (int) Math.floor((double) used * 100.0 / maximum);
        String value = switch (settings.memoryDisplayMode) {
            case PERCENTAGE -> percentage + "%";
            case MEGABYTES -> used / 0x100000L + "/" + maximum / 0x100000L + " MB";
            case GIGABYTES -> String.format(Locale.ROOT, "%.2f/%.2f GB",
                    (double) used / 1_073_741_824.0, (double) maximum / 1_073_741_824.0);
        };
        int color = settings.colorBasedOnUsage
                ? percentage >= 75 ? settings.highMemoryColor
                : percentage >= 50 ? settings.mediumMemoryColor : settings.lowMemoryColor
                : settings.textColor;
        return build(state, settings, "Mem: " + value, color, metrics, screenWidth, screenHeight);
    }

    public static LocalHudRenderData playtime(LocalHudState state, long elapsedMillis,
                                              LocalHudLayout.TextMetrics metrics,
                                              int screenWidth, int screenHeight) {
        LocalHudSettings settings = normalized(state, LocalHudModule.PLAYTIME);
        String text = formatPlaytime(Math.max(0L, elapsedMillis), settings.playtimeDisplayOption);
        return build(state, settings, text, settings.textColor, metrics, screenWidth, screenHeight);
    }

    public static String formatClock(Instant instant, ZoneId zone, LocalHudSettings settings) {
        Objects.requireNonNull(settings, "settings");
        String pattern = settings.militaryTime ? "HH:mm" : settings.showAmPm ? "h:mm a" : "h:mm";
        return DateTimeFormatter.ofPattern(pattern, Locale.getDefault()).format(instant.atZone(zone));
    }

    public static String formatPlaytime(long elapsedMillis, LocalHudSettings.PlaytimeDisplayOption option) {
        Objects.requireNonNull(option, "option");
        long millis = Math.max(0L, elapsedMillis);
        long totalSeconds = millis / 1000L;
        long hours = totalSeconds / 3600L;
        long minutes = totalSeconds / 60L % 60L;
        long seconds = totalSeconds % 60L;
        long milliseconds = millis % 1000L;
        return switch (option) {
            case DEFAULT -> String.format(Locale.ROOT, "%d:%02d:%02d", hours, minutes, seconds);
            case COMPACT_1 -> String.format(Locale.ROOT, "%d:%02d", hours, minutes);
            case COMPACT_2 -> String.format(Locale.ROOT, "%d:%02d:%02d.%03d",
                    hours, minutes, seconds, milliseconds);
            case COMPACT_3 -> String.format(Locale.ROOT, "%d:%02d:%02d:%03d",
                    hours, minutes, seconds, milliseconds);
            case SPREAD_1 -> String.format(Locale.ROOT, "%d : %02d : %02d",
                    hours, minutes, seconds);
            case SPREAD_2 -> String.format(Locale.ROOT, "%d : %02d", hours, minutes);
            case SPREAD_3 -> String.format(Locale.ROOT, "%d : %02d : %02d . %03d",
                    hours, minutes, seconds, milliseconds);
            case SPREAD_4 -> String.format(Locale.ROOT, "%d : %02d : %02d : %03d",
                    hours, minutes, seconds, milliseconds);
            case EASY_1 -> String.format(Locale.ROOT, "%2dh %2dm", hours, minutes);
            case EASY_2 -> String.format(Locale.ROOT, "%2dh %2dm %02ds", hours, minutes, seconds);
            case EASY_3 -> String.format(Locale.ROOT, "%2dh %2dm %2ds %03dms",
                    hours, minutes, seconds, milliseconds);
            case STOPWATCH -> String.format(Locale.ROOT, "%d.%03ds", totalSeconds, milliseconds);
            case MILLISECONDS -> millis + "ms";
            case EASY_DYNAMIC_1 -> dynamicEasy(millis);
            case COMPACT_DYNAMIC -> dynamicCompact(millis);
        };
    }

    private static String dynamicEasy(long millis) {
        long days = millis / 86_400_000L;
        long hours = millis / 3_600_000L % 24L;
        long minutes = millis / 60_000L % 60L;
        long seconds = millis / 1000L % 60L;
        StringBuilder value = new StringBuilder();
        if (days > 0) value.append(days).append('d').append(' ');
        if (hours > 0 || days > 0) value.append(hours).append('h').append(' ');
        if (minutes > 0 || hours > 0 || days > 0) value.append(minutes).append('m').append(' ');
        return value.append(seconds).append('s').toString();
    }

    private static String dynamicCompact(long millis) {
        long days = millis / 86_400_000L;
        long hours = millis / 3_600_000L % 24L;
        long minutes = millis / 60_000L % 60L;
        long seconds = millis / 1000L % 60L;
        if (days > 0) return days + "d" + hours + "h";
        if (hours > 0) return hours + "h" + minutes + "m";
        return minutes + "m" + seconds + "s";
    }

    private static LocalHudRenderData build(LocalHudState state, LocalHudSettings settings, String text,
                                            int textColor, LocalHudLayout.TextMetrics metrics,
                                            int screenWidth, int screenHeight) {
        HudWidgetPlacement configured = state.placement();
        HudWidgetPlacement effective = configured.withScale(
                (float) (configured.scale() * settings.scale));
        String measuredText = settings.brackets && !settings.background ? "[" + text + "]" : text;
        LocalHudLayout.Layout layout = LocalHudLayout.measure(settings, effective, text,
                metrics.width(measuredText), Math.round(metrics.fontHeight()), screenWidth, screenHeight);
        return new LocalHudRenderData(state.module(), settings.enabled, settings, layout, textColor);
    }

    private static LocalHudSettings normalized(LocalHudState state, LocalHudModule module) {
        Objects.requireNonNull(state, "state");
        if (state.module() != module) {
            throw new IllegalArgumentException("Expected " + module.id() + " state");
        }
        LocalHudSettings settings = state.settings().copy();
        settings.normalize(module);
        return settings;
    }

    public record MemorySnapshot(long usedBytes, long maxBytes) {
        public MemorySnapshot {
            if (usedBytes < 0L || maxBytes <= 0L || usedBytes > maxBytes) {
                throw new IllegalArgumentException("memory values must be non-negative, used must not exceed max, and max must be positive");
            }
        }
    }

    public record WorldTimeSnapshot(long dayTime, long gameTime) {
    }
}
