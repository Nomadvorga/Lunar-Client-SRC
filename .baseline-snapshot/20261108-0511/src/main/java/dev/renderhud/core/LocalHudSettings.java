package dev.renderhud.core;

import java.util.Objects;

/** Minecraft-independent options shared by the first local HUD batch. */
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
        return copy;
    }

    public void normalize(LocalHudModule module) {
        Objects.requireNonNull(module, "module");
        scale = Double.isFinite(scale) ? Math.clamp(scale, 0.25, 5.0) : 1.0;
        int minimumWidth = module == LocalHudModule.PLAYTIME ? 60 : 46;
        int maximumWidth = module == LocalHudModule.PLAYTIME ? 120 : 62;
        backgroundWidth = Math.clamp(backgroundWidth, minimumWidth, maximumWidth);
        backgroundHeight = Math.clamp(backgroundHeight, 10, 22);
        borderThickness = Float.isFinite(borderThickness)
                ? Math.clamp(borderThickness, 0.5f, 3.0f) : 0.5f;
        if (memoryDisplayMode == null) memoryDisplayMode = MemoryDisplayMode.PERCENTAGE;
        if (playtimeDisplayOption == null) playtimeDisplayOption = PlaytimeDisplayOption.DEFAULT;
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
                && playtimeDisplayOption == that.playtimeDisplayOption;
    }

    @Override
    public int hashCode() {
        return Objects.hash(enabled, scale, textShadow, brackets, bracketColor, background,
                staticBackgroundWidth, staticBackgroundHeight, backgroundWidth, backgroundHeight,
                border, borderThickness, borderColor, backgroundColor, textColor, militaryTime,
                showAmPm, useWorldType, memoryDisplayMode, colorBasedOnUsage, lowMemoryColor,
                mediumMemoryColor, highMemoryColor, playtimeDisplayOption);
    }
}
