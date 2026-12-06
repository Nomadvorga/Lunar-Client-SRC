package dev.lunarmodules.modules.horsestats;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.HudColor;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/** Portable implementation of HorseStats.m_17795 and m_17796. */
public final class HorseStatsModule {
    public static final String ID = "HORSE_STATS";

    public static final class Settings {
        public boolean enabled = true;
        public int textColor = -12566464;
        public int speedColor = -13801265;
        public int jumpColor = -15552755;
        public int healthColor = -3199699;
        public HudColor textColorEffect, speedColorEffect, jumpColorEffect, healthColorEffect;
    }

    /** Converted values are the actual bridge$getJumpHeight / bridge$getSpeed results. */
    public record Horse(float maxHealth, float jumpHeight, double jumpHeightRaw,
                        float speed, double speedRaw, boolean hasChest) {}

    /** horseInventoryScreen is the original instanceof C_00511 gate, not a riding gate. */
    public record Input(boolean horseInventoryScreen, int screenWidth, int screenHeight,
                        Horse horse, Locale locale) {
        public Input { Objects.requireNonNull(locale, "locale"); }
    }

    @FunctionalInterface
    public interface Translations {
        /** Keys health, jump, speed return the original printf format strings. */
        String text(String key);
    }

    public interface Canvas extends HudCanvas {
        /** Implements the draw context's m_01449(...m_01241()) before the stats. */
        void prepareHorseStats();
        /** Full texture, corresponding to C_00396.m_01438, with no fabricated icon. */
        void texture(String resource, int x, int y, int width, int height, int argb);
    }

    public record Stat(String key, float displayValue, float fraction, int x, int y,
                       int width, int fillWidth) {}
    public record Layout(List<Stat> stats, String score, int scoreX, int scoreY,
                         float scorePercent) {
        public Layout { stats = List.copyOf(stats); }
    }

    private final Settings settings;
    public HorseStatsModule() { this(new Settings()); }
    public HorseStatsModule(Settings settings) { this.settings = Objects.requireNonNull(settings); }
    public Settings settings() { return settings; }

    public static float fraction(double raw, double minimum, double maximum) {
        // Preserve the float cast BEFORE the clamp, including the source's NaN behavior.
        return Math.max(Math.min((float) ((raw - minimum) / (maximum - minimum)), 1.0f), 0.0f);
    }

    /** Null means the module is disabled or this is not a horse inventory screen. */
    public Layout render(Canvas canvas, Input input, Translations translations) {
        if (!settings.enabled || !input.horseInventoryScreen()) return null;
        Horse horse = Objects.requireNonNull(input.horse(), "horse inventory bridge horse");
        int left = input.screenWidth() / 2 - 8;
        int top = input.screenHeight() / 2 - 65;
        canvas.prepareHorseStats();
        int[] usedWidth = {0};
        Stat health = drawStat(canvas, input, translations, left, top, 2, "health",
                horse.maxHealth() / 2.0f, horse.maxHealth(), 15.0, 30.0,
                sample(settings.healthColorEffect, settings.healthColor), "health_boost.png", usedWidth);
        Stat jump = drawStat(canvas, input, translations, left, top, 1, "jump",
                horse.jumpHeight(), horse.jumpHeightRaw(), 0.4, 1.0,
                sample(settings.jumpColorEffect, settings.jumpColor), "jump_boost.png", usedWidth);
        Stat speed = drawStat(canvas, input, translations, left, top, 0, "speed",
                horse.speed(), horse.speedRaw(), 0.1125, 0.3375,
                sample(settings.speedColorEffect, settings.speedColor), "speed.png", usedWidth);
        float sum = 0.0f;
        sum += health.fraction();
        sum += jump.fraction();
        sum += speed.fraction();
        float percent = sum / 3.0f * 100.0f;
        String score = String.format(input.locale(), "%.1f%%", percent);
        if (!horse.hasChest()) score = "Score: " + score;
        int textWidth = (int) canvas.textWidth(score);
        float x = left + 88 / 2.0f - textWidth / 2.0f;
        if (horse.hasChest()) x = left + 88 - usedWidth[0] - textWidth;
        int scoreX = (int) x;
        int scoreY = (int) (top - 11.5f);
        canvas.text(score, scoreX, scoreY, sample(settings.textColorEffect, settings.textColor), false);
        return new Layout(List.of(health, jump, speed), score, scoreX, scoreY, percent);
    }

    private Stat drawStat(Canvas canvas, Input input, Translations translations,
                          int left, int top, int index, String key, float display,
                          double raw, double minimum, double maximum, int color,
                          String icon, int[] usedWidth) {
        float value = fraction(raw, minimum, maximum);
        if (input.horse().hasChest()) {
            String text = String.format(input.locale(), "%.1f", display);
            int width = (int) (canvas.textWidth(text) + 8.0f + 4.0f);
            int y = top - 13;
            int x = left + 88 - usedWidth[0] - width;
            int fill = (int) (width * value);
            canvas.fill(x, y + 10, width, 1, -12566464);
            canvas.fill(x, y + 10, fill, 1, color);
            canvas.text(text, x, y, sample(settings.textColorEffect, settings.textColor), false);
            // The source deliberately draws the 12x12 icon at the text's same x.
            canvas.texture("lunar:horse_stats/" + icon, x, y - 2, 12, 12, -1);
            usedWidth[0] += width + 3;
            return new Stat(key, display, value, x, y, width, fill);
        }
        int y = top + 2 + 17 * index;
        int fill = (int) (84 * value);
        canvas.fill(left + 2, y + 10, 84, 2, -1340071904);
        canvas.fill(left + 2, y + 10, fill, 2, color);
        canvas.text(String.format(input.locale(), translations.text(key), display),
                left + 2, y, sample(settings.textColorEffect, settings.textColor), false);
        return new Stat(key, display, value, left + 2, y, 84, fill);
    }

    private static int sample(HudColor effect, int fallback) { return effect == null ? fallback : effect.at(0); }
}
