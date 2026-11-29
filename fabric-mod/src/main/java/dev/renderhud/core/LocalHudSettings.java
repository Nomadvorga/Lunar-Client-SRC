package dev.renderhud.core;

import java.util.Objects;

/** Minecraft-independent options shared by the local text HUD modules. */
public final class LocalHudSettings {
    public boolean enabled = false;
    public double scale = 1.0;
    public boolean textShadow = true;
    public boolean brackets = true;
    public int bracketColor = 0xFFFFFFFF;
    public boolean background = true;
    public boolean staticBackgroundWidth = true;
    public boolean staticBackgroundHeight = true;
    public int backgroundWidth = 56;
    public int backgroundHeight = 18;
    public boolean border = false;
    public float borderThickness = 0.5f;
    public int borderColor = 0x9F000000;
    public int backgroundColor = 0x6F000000;
    public int textColor = 0xFFFFFFFF;

    // Clock options.
    public boolean militaryTime = false;
    public boolean showAmPm = true;

    // Day Counter options.
    public boolean useWorldType = false;

    // Memory options.
    public MemoryDisplayMode memoryDisplayMode = MemoryDisplayMode.PERCENTAGE;
    public boolean colorBasedOnUsage = false;
    public int lowMemoryColor = 0xFFFF0000;
    public int mediumMemoryColor = 0xFFFFFF00;
    public int highMemoryColor = 0xFF00FF00;

    // Playtime options.
    public PlaytimeDisplayOption playtimeDisplayOption = PlaytimeDisplayOption.DEFAULT;

    // CPS options.
    public boolean rightClick = false;
    public boolean showCpsText = true;
    public boolean reverseText = false;
    public boolean ignoreCancelledClicks = false;
    public int lineColor = 0xFF202020;

    // Reach Display options.
    public boolean reverseOrder = false;
    public boolean hideZero = false;

    // Server Address options.
    public boolean serverIcon = true;

    // Ping options (module, then its HUD widget).
    public int updateIntervalSec = 20;
    public PingMode pingMode = PingMode.LATEST;
    public int averageSamples = 3;
    public boolean pingSpikeDetection = false;
    public int mediumSpikeThreshold = 20;
    public int largeSpikeThreshold = 50;
    public int mediumSpikeColor = 0xFFFF9100;
    public int largeSpikeColor = 0xFFFF0000;
    public boolean pingShowMs = true;
    public boolean showPingPrefix = true;
    public String pingPrefix = "Ping: ";
    public int pingPrefixColor = 0xFFFFFFFF;
    public boolean dynamicPingColor = true;
    public int pingNumberColor = 0xFFFFFF55;
    public int lowPingNumberColor = 0xFF55FF55;
    public int mediumPingNumberColor = 0xFFFFFF55;
    public int highPingNumberColor = 0xFFFF5555;
    public int extremePingNumberColor = 0xFFAA0000;
    public boolean iconMode = false;
    public boolean iconShadow = true;
    public boolean dynamicIconColor = false;
    public int pingIconColor = 0xFF00FF1B;
    public int pingIconBackgroundColor = 0xFF606060;
    public boolean overridePingTextColor = false;
    public int pingTextColor = 0xFFFFFFFF;

    public static LocalHudSettings defaults(LocalHudModule module) {
        Objects.requireNonNull(module, "module");
        LocalHudSettings settings = new LocalHudSettings();
        settings.backgroundWidth = module.defaultBackgroundWidth();
        return settings;
    }

    public LocalHudSettings copy() {
        LocalHudSettings copy = new LocalHudSettings();
        copy.enabled = enabled;
        copy.scale = scale;
        copy.textShadow = textShadow;
        copy.brackets = brackets;
        copy.bracketColor = bracketColor;
        copy.background = background;
        copy.staticBackgroundWidth = staticBackgroundWidth;
        copy.staticBackgroundHeight = staticBackgroundHeight;
        copy.backgroundWidth = backgroundWidth;
        copy.backgroundHeight = backgroundHeight;
        copy.border = border;
        copy.borderThickness = borderThickness;
        copy.borderColor = borderColor;
        copy.backgroundColor = backgroundColor;
        copy.textColor = textColor;
        copy.militaryTime = militaryTime;
        copy.showAmPm = showAmPm;
        copy.useWorldType = useWorldType;
        copy.memoryDisplayMode = memoryDisplayMode;
        copy.colorBasedOnUsage = colorBasedOnUsage;
        copy.lowMemoryColor = lowMemoryColor;
        copy.mediumMemoryColor = mediumMemoryColor;
        copy.highMemoryColor = highMemoryColor;
        copy.playtimeDisplayOption = playtimeDisplayOption;
        copy.rightClick = rightClick;
        copy.showCpsText = showCpsText;
        copy.reverseText = reverseText;
        copy.ignoreCancelledClicks = ignoreCancelledClicks;
        copy.lineColor = lineColor;
        copy.reverseOrder = reverseOrder;
        copy.hideZero = hideZero;
        copy.serverIcon = serverIcon;
        copy.updateIntervalSec = updateIntervalSec;
        copy.pingMode = pingMode;
        copy.averageSamples = averageSamples;
        copy.pingSpikeDetection = pingSpikeDetection;
        copy.mediumSpikeThreshold = mediumSpikeThreshold;
        copy.largeSpikeThreshold = largeSpikeThreshold;
        copy.mediumSpikeColor = mediumSpikeColor;
        copy.largeSpikeColor = largeSpikeColor;
        copy.pingShowMs = pingShowMs;
        copy.showPingPrefix = showPingPrefix;
        copy.pingPrefix = pingPrefix;
        copy.pingPrefixColor = pingPrefixColor;
        copy.dynamicPingColor = dynamicPingColor;
        copy.pingNumberColor = pingNumberColor;
        copy.lowPingNumberColor = lowPingNumberColor;
        copy.mediumPingNumberColor = mediumPingNumberColor;
        copy.highPingNumberColor = highPingNumberColor;
        copy.extremePingNumberColor = extremePingNumberColor;
        copy.iconMode = iconMode;
        copy.iconShadow = iconShadow;
        copy.dynamicIconColor = dynamicIconColor;
        copy.pingIconColor = pingIconColor;
        copy.pingIconBackgroundColor = pingIconBackgroundColor;
        copy.overridePingTextColor = overridePingTextColor;
        copy.pingTextColor = pingTextColor;
        return copy;
    }

    public void normalize(LocalHudModule module) {
        Objects.requireNonNull(module, "module");
        scale = Double.isFinite(scale) ? Math.clamp(scale, 0.25, 5.0) : 1.0;
        backgroundWidth = Math.clamp(backgroundWidth, module.minBackgroundWidth(), module.maxBackgroundWidth());
        backgroundHeight = Math.clamp(backgroundHeight, 10, 22);
        borderThickness = Float.isFinite(borderThickness)
                ? Math.clamp(borderThickness, 0.5f, 3.0f) : 0.5f;
        if (memoryDisplayMode == null) memoryDisplayMode = MemoryDisplayMode.PERCENTAGE;
        if (playtimeDisplayOption == null) playtimeDisplayOption = PlaytimeDisplayOption.DEFAULT;
        updateIntervalSec = Math.clamp(updateIntervalSec, 1, 120);
        if (pingMode == null) pingMode = PingMode.LATEST;
        averageSamples = Math.clamp(averageSamples, 2, 20);
        mediumSpikeThreshold = Math.clamp(mediumSpikeThreshold, 1, 200);
        largeSpikeThreshold = Math.clamp(largeSpikeThreshold, 1, 200);
        if (pingPrefix == null) pingPrefix = "Ping: ";
        if (pingPrefix.length() > 10) pingPrefix = pingPrefix.substring(0, 10);
    }

    public enum PingMode {
        LATEST("latest"),
        AVERAGE("averaged");

        private final String id;

        PingMode(String id) {
            this.id = id;
        }

        public String id() {
            return id;
        }

        public static PingMode fromId(String id) {
            for (PingMode value : values()) {
                if (value.id.equals(id) || value.name().equalsIgnoreCase(id)) return value;
            }
            return null;
        }
    }

    public enum MemoryDisplayMode {
        PERCENTAGE("percentage"),
        MEGABYTES("megabytes"),
        GIGABYTES("gigabytes");

        private final String id;

        MemoryDisplayMode(String id) {
            this.id = id;
        }

        public String id() {
            return id;
        }

        public static MemoryDisplayMode fromId(String id) {
            for (MemoryDisplayMode value : values()) {
                if (value.id.equals(id) || value.name().equalsIgnoreCase(id)) return value;
            }
            return null;
        }
    }

    /** Recovered local duration formats exposed by the Playtime option. */
    public enum PlaytimeDisplayOption {
        DEFAULT("DEFAULT"),
        COMPACT_1("COMPACT_1"),
        COMPACT_2("COMPACT_2"),
        COMPACT_3("COMPACT_3"),
        SPREAD_1("SPREAD_1"),
        SPREAD_2("SPREAD_2"),
        SPREAD_3("SPREAD_3"),
        SPREAD_4("SPREAD_4"),
        EASY_1("EASY_1"),
        EASY_2("EASY_2"),
        EASY_3("EASY_3"),
        STOPWATCH("STOPWATCH"),
        MILLISECONDS("MILLISECONDS"),
        EASY_DYNAMIC_1("EASY_DYNAMIC_1"),
        COMPACT_DYNAMIC("COMPACT_DYNAMIC");

        private final String id;

        PlaytimeDisplayOption(String id) {
            this.id = id;
        }

        public String id() {
            return id;
        }

        public static PlaytimeDisplayOption fromId(String id) {
            for (PlaytimeDisplayOption value : values()) {
                if (value.id.equals(id) || value.name().equalsIgnoreCase(id)) return value;
            }
            return null;
        }
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof LocalHudSettings that)) return false;
        return enabled == that.enabled && Double.compare(scale, that.scale) == 0
                && textShadow == that.textShadow && brackets == that.brackets
                && bracketColor == that.bracketColor && background == that.background
                && staticBackgroundWidth == that.staticBackgroundWidth
                && staticBackgroundHeight == that.staticBackgroundHeight
                && backgroundWidth == that.backgroundWidth && backgroundHeight == that.backgroundHeight
                && border == that.border && Float.compare(borderThickness, that.borderThickness) == 0
                && borderColor == that.borderColor && backgroundColor == that.backgroundColor
                && textColor == that.textColor && militaryTime == that.militaryTime
                && showAmPm == that.showAmPm && useWorldType == that.useWorldType
                && memoryDisplayMode == that.memoryDisplayMode
                && colorBasedOnUsage == that.colorBasedOnUsage
                && lowMemoryColor == that.lowMemoryColor
                && mediumMemoryColor == that.mediumMemoryColor
                && highMemoryColor == that.highMemoryColor
                && playtimeDisplayOption == that.playtimeDisplayOption
                && rightClick == that.rightClick && showCpsText == that.showCpsText
                && reverseText == that.reverseText && ignoreCancelledClicks == that.ignoreCancelledClicks
                && lineColor == that.lineColor && reverseOrder == that.reverseOrder
                && hideZero == that.hideZero && serverIcon == that.serverIcon
                && updateIntervalSec == that.updateIntervalSec && pingMode == that.pingMode
                && averageSamples == that.averageSamples && pingSpikeDetection == that.pingSpikeDetection
                && mediumSpikeThreshold == that.mediumSpikeThreshold && largeSpikeThreshold == that.largeSpikeThreshold
                && mediumSpikeColor == that.mediumSpikeColor && largeSpikeColor == that.largeSpikeColor
                && pingShowMs == that.pingShowMs && showPingPrefix == that.showPingPrefix
                && Objects.equals(pingPrefix, that.pingPrefix) && pingPrefixColor == that.pingPrefixColor
                && dynamicPingColor == that.dynamicPingColor && pingNumberColor == that.pingNumberColor
                && lowPingNumberColor == that.lowPingNumberColor && mediumPingNumberColor == that.mediumPingNumberColor
                && highPingNumberColor == that.highPingNumberColor
                && extremePingNumberColor == that.extremePingNumberColor && iconMode == that.iconMode
                && iconShadow == that.iconShadow && dynamicIconColor == that.dynamicIconColor
                && pingIconColor == that.pingIconColor && pingIconBackgroundColor == that.pingIconBackgroundColor
                && overridePingTextColor == that.overridePingTextColor && pingTextColor == that.pingTextColor;
    }

    @Override
    public int hashCode() {
        return Objects.hash(enabled, scale, textShadow, brackets, bracketColor, background,
                staticBackgroundWidth, staticBackgroundHeight, backgroundWidth, backgroundHeight,
                border, borderThickness, borderColor, backgroundColor, textColor, militaryTime,
                showAmPm, useWorldType, memoryDisplayMode, colorBasedOnUsage, lowMemoryColor,
                mediumMemoryColor, highMemoryColor, playtimeDisplayOption, rightClick, showCpsText,
                reverseText, ignoreCancelledClicks, lineColor, reverseOrder, hideZero, serverIcon,
                updateIntervalSec, pingMode, averageSamples, pingSpikeDetection, mediumSpikeThreshold,
                largeSpikeThreshold, mediumSpikeColor, largeSpikeColor, pingShowMs, showPingPrefix, pingPrefix,
                pingPrefixColor, dynamicPingColor, pingNumberColor, lowPingNumberColor, mediumPingNumberColor,
                highPingNumberColor, extremePingNumberColor, iconMode, iconShadow, dynamicIconColor,
                pingIconColor, pingIconBackgroundColor, overridePingTextColor, pingTextColor);
    }
}
