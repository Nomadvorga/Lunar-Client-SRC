package dev.renderhud.core;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;

/**
 * Pure render data and local providers for the text HUD modules. {@code overlays} are extra
 * rectangles in the widget's local coordinates, painted after the text.
 */
public record LocalHudRenderData(LocalHudModule module, boolean visible, LocalHudSettings settings,
                                 LocalHudLayout.Layout layout, int textColor, List<Overlay> overlays) {
    private static final DecimalFormat REACH_FORMAT = new DecimalFormat("#.##", DecimalFormatSymbols.getInstance(Locale.ENGLISH));

    public LocalHudRenderData {
        Objects.requireNonNull(module, "module");
        Objects.requireNonNull(settings, "settings");
        Objects.requireNonNull(layout, "layout");
        overlays = List.copyOf(overlays);
    }

    public record Overlay(float x, float y, float width, float height, int color) {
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
        long days = ticks / 24000L;
        String text = LunarTranslations.feature("DAY_COUNTER", days != 1L ? "days" : "day", days);
        return build(state, settings, text, settings.textColor, metrics, screenWidth, screenHeight);
    }

    public static LocalHudRenderData memory(LocalHudState state, MemorySnapshot memory,
                                            LocalHudLayout.TextMetrics metrics,
                                            int screenWidth, int screenHeight) {
        Objects.requireNonNull(memory, "memory");
        LocalHudSettings settings = normalized(state, LocalHudModule.MEMORY);
        long used = memory.usedBytes();
        long maximum = memory.maxBytes();
        int percentage = (int) (used * 100L / maximum);
        String value = switch (settings.memoryDisplayMode) {
            case PERCENTAGE -> percentage + "%";
            case MEGABYTES -> used / 0x100000L + "/" + maximum / 0x100000L + " MB";
            case GIGABYTES -> String.format("%.2f/%.2f GB",
                    (double) used / 1.073741824E9, (double) maximum / 1.073741824E9);
        };
        // Lunar's ids are inverted relative to usage: lowMemColor (red) marks >= 75%.
        int color = settings.colorBasedOnUsage
                ? percentage >= 75 ? settings.lowMemoryColor
                : percentage >= 50 ? settings.mediumMemoryColor : settings.highMemoryColor
                : settings.textColor;
        return build(state, settings, LunarTranslations.feature("MEMORY", "memory", value),
                color, metrics, screenWidth, screenHeight);
    }

    public static LocalHudRenderData playtime(LocalHudState state, long elapsedMillis,
                                              LocalHudLayout.TextMetrics metrics,
                                              int screenWidth, int screenHeight) {
        LocalHudSettings settings = normalized(state, LocalHudModule.PLAYTIME);
        String text = formatPlaytime(Math.max(0L, elapsedMillis), settings.playtimeDisplayOption);
        return build(state, settings, text, settings.textColor, metrics, screenWidth, screenHeight);
    }

    /**
     * CPS text is {@code left[  right][ CPS]}, or {@code [CPS ]left[  right]} reversed. With right
     * clicks shown a 1x9 divider sits after {@code left + " "}, placed from {@code width / 2.04}.
     */
    public static LocalHudRenderData cps(LocalHudState state, int leftCps, int rightCps,
                                         LocalHudLayout.TextMetrics metrics, int screenWidth, int screenHeight) {
        LocalHudSettings settings = normalized(state, LocalHudModule.CPS);
        String label = LunarTranslations.translate("shared_info", "cps");
        String text = cpsText(settings, leftCps, rightCps, label);
        LocalHudRenderData data = build(state, settings, text, settings.textColor, metrics, screenWidth, screenHeight);
        if (!settings.rightClick) return data;
        LocalHudLayout.Layout layout = data.layout();
        float lineX = layout.width() / 2.04f - metrics.width(text) / 2.0f + metrics.width(leftCps + " ");
        if (settings.reverseText && settings.showCpsText) lineX += metrics.width(label + " ");
        float middle = layout.height() / 2.0f;
        List<Overlay> overlays = settings.textShadow
                ? List.of(new Overlay(lineX + 0.25f, middle - 4.0f, 1.0f, 9.0f, 0x6F000000),
                        new Overlay(lineX - 0.5f, middle - 4.5f, 1.0f, 9.0f, settings.lineColor))
                : List.of(new Overlay(lineX - 0.5f, middle - 4.5f, 1.0f, 9.0f, settings.lineColor));
        return new LocalHudRenderData(data.module(), data.visible(), settings, layout, data.textColor(), overlays);
    }

    static String cpsText(LocalHudSettings settings, int leftCps, int rightCps, String label) {
        String gap = settings.rightClick ? "  " : "";
        String space = settings.showCpsText ? " " : "";
        String right = settings.rightClick ? Integer.toString(rightCps) : "";
        String suffix = settings.showCpsText ? label : "";
        return settings.reverseText
                ? suffix + space + leftCps + gap + right
                : leftCps + gap + right + space + suffix;
    }

    public static LocalHudRenderData combo(LocalHudState state, int combo, LocalHudLayout.TextMetrics metrics,
                                           int screenWidth, int screenHeight) {
        LocalHudSettings settings = normalized(state, LocalHudModule.COMBO);
        String text = combo == 0 ? LunarTranslations.feature("COMBO", "noCombo")
                : LunarTranslations.feature("COMBO", "combo", combo);
        return build(state, settings, text, settings.textColor, metrics, screenWidth, screenHeight);
    }

    /** Hidden while {@code hideZero} is set and no reach is recorded. */
    public static LocalHudRenderData reach(LocalHudState state, double reach, LocalHudLayout.TextMetrics metrics,
                                           int screenWidth, int screenHeight) {
        LocalHudSettings settings = normalized(state, LocalHudModule.REACH_DISPLAY);
        String value = REACH_FORMAT.format(reach);
        String blocks = LunarTranslations.translate("shared_info", "blocks");
        String text = settings.reverseOrder ? capitalize(blocks.trim()) + ": " + value : value + blocks;
        LocalHudRenderData data = build(state, settings, text, settings.textColor, metrics, screenWidth, screenHeight);
        if (settings.hideZero && reach == 0.0) {
            return new LocalHudRenderData(data.module(), false, settings, data.layout(), data.textColor(), List.of());
        }
        return data;
    }

    /** {@code address} is null when not on a server; the widget then draws nothing. */
    public static LocalHudRenderData serverAddress(LocalHudState state, String address,
                                                   LocalHudLayout.TextMetrics metrics,
                                                   int screenWidth, int screenHeight) {
        LocalHudSettings settings = normalized(state, LocalHudModule.SERVER_ADDRESS);
        String text = address == null ? "" : address;
        HudWidgetPlacement configured = state.placement();
        HudWidgetPlacement effective = configured.withScale((float) (configured.scale() * settings.scale));
        String measuredText = settings.brackets && !settings.background ? "[" + text + "]" : text;
        LocalHudLayout.Layout layout = LocalHudLayout.measureServerAddress(settings, effective, text,
                metrics.width(measuredText), Math.round(metrics.fontHeight()), screenWidth, screenHeight);
        return new LocalHudRenderData(state.module(), settings.enabled && !text.isEmpty(), settings, layout,
                settings.textColor, List.of());
    }

    private static String capitalize(String value) {
        if (value.isEmpty()) return value;
        return value.substring(0, 1).toUpperCase(Locale.ROOT) + value.substring(1);
    }

    public static String formatClock(Instant instant, ZoneId zone, LocalHudSettings settings) {
        Objects.requireNonNull(settings, "settings");
        String pattern = settings.militaryTime ? "HH:mm" : settings.showAmPm ? "h:mm a" : "h:mm";
        SimpleDateFormat format = new SimpleDateFormat(pattern);
        format.setTimeZone(TimeZone.getTimeZone(zone));
        return format.format(Date.from(instant));
    }

    public static String formatPlaytime(long elapsedMillis, LocalHudSettings.PlaytimeDisplayOption option) {
        Objects.requireNonNull(option, "option");
        long millis = Math.max(0L, elapsedMillis);
        long totalSeconds = millis / 1000L;
        // Clock formats wrap hours at 24 in the original formatter; days are dropped.
        long hours = millis / 3_600_000L % 24L;
        long minutes = millis / 60_000L % 60L;
        long seconds = millis / 1000L % 60L;
        long milliseconds = millis % 1000L;
        return switch (option) {
            case DEFAULT -> String.format("%d:%02d:%02d", hours, minutes, seconds);
            case COMPACT_1 -> String.format("%d:%02d", hours, minutes);
            case COMPACT_2 -> String.format("%d:%02d:%02d.%03d", hours, minutes, seconds, milliseconds);
            case COMPACT_3 -> String.format("%d:%02d:%02d:%03d", hours, minutes, seconds, milliseconds);
            case SPREAD_1 -> String.format("%d : %02d : %02d", hours, minutes, seconds);
            case SPREAD_2 -> String.format("%d : %02d", hours, minutes);
            case SPREAD_3 -> String.format("%d : %02d : %02d . %03d", hours, minutes, seconds, milliseconds);
            case SPREAD_4 -> String.format("%d : %02d : %02d : %03d", hours, minutes, seconds, milliseconds);
            case EASY_1 -> String.format("%2dh %2dm", hours, minutes);
            case EASY_2 -> String.format("%2dh %2dm %02ds", hours, minutes, seconds);
            case EASY_3 -> String.format("%2dh %2dm %2ds %03dms", hours, minutes, seconds, milliseconds);
            case STOPWATCH -> String.format("%d.%03ds", totalSeconds, milliseconds);
            case MILLISECONDS -> String.format("%dms", millis);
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
        double totalSeconds = (double) millis / 1000.0;
        if (totalSeconds < 60.0) return (double) Math.round(totalSeconds * 10.0) / 10.0 + "s";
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
        LocalHudLayout.Layout layout = LocalHudLayout.measure(state.module(), settings, effective, text,
                metrics.width(measuredText), Math.round(metrics.fontHeight()), screenWidth, screenHeight);
        return new LocalHudRenderData(state.module(), settings.enabled, settings, layout, textColor, List.of());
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
