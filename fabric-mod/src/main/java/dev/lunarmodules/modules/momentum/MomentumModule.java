package dev.lunarmodules.modules.momentum;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudSettings;
import dev.lunarmodules.core.HudSize;
import dev.lunarmodules.render.TextHudRenderer;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.Objects;
import java.util.function.BooleanSupplier;
import java.util.function.LongSupplier;

/** Momentum.m_16368, including the original float-to-double tick duration. */
public final class MomentumModule {
    public static final String ID = "MOMENTUM";
    public static final HudSize SIZE = new HudSize(10, 18, 22, 50, 56, 62);
    public static final double TICK_SECONDS = 0.05F;
    public final Settings settings = new Settings();
    private final TextHudRenderer renderer = new TextHudRenderer();
    private long lastAverageMillis;
    private double averageVelocity;

    public static final class Settings {
        public final HudSettings hud = new HudSettings(70.0F, 46.0F, Anchor.TOP_LEFT, SIZE);
        public boolean useGroundSpeed;
        public Rounding rounding = Rounding.DECIMAL_1;
        public boolean useAverageVelocity;
        private int averagingPeriod = 8;

        public int averagingPeriod() { return averagingPeriod; }

        /** C_02697.m_09785 clamps the native integer option to 1..50. */
        public void setAveragingPeriod(int value) {
            averagingPeriod = Math.max(1, Math.min(50, value));
        }
    }

    public enum Rounding {
        NEAREST("nearest", "#"),
        DECIMAL_1("1Decimal", "#.#"),
        DECIMAL_2("2Decimal", "#.##"),
        DECIMAL_3("3Decimal", "#.###");

        private final String id;
        private final String pattern;
        private final DecimalFormat format;

        Rounding(String id, String pattern) {
            this.id = id;
            this.pattern = pattern;
            this.format = new DecimalFormat(pattern);
        }

        public String id() { return id; }

        /** Default locale is captured at enum initialization, as in C_03187. */
        public synchronized String format(double value) { return format.format(value); }

        public String format(double value, Locale locale) {
            return new DecimalFormat(pattern, DecimalFormatSymbols.getInstance(locale)).format(value);
        }
    }

    public record PlayerSnapshot(double x, double y, double z,
                                 double lastTickX, double lastTickY, double lastTickZ) {}

    /** A null player represents the original absent-player branch. */
    public record Input(PlayerSnapshot player) {}

    /** C_04834.m_26246: replay uses bridge system time, live uses nanoTime / 1e6. */
    public static LongSupplier clock(BooleanSupplier replayPlaying, LongSupplier gameSystemMillis,
                                     LongSupplier nanoTime) {
        Objects.requireNonNull(replayPlaying);
        Objects.requireNonNull(gameSystemMillis);
        Objects.requireNonNull(nanoTime);
        return () -> replayPlaying.getAsBoolean() ? gameSystemMillis.getAsLong()
                : nanoTime.getAsLong() / 1_000_000L;
    }

    public String getId() { return ID; }
    public String displayName() { return "[0 m/s]"; }
    public double averageVelocity() { return averageVelocity; }
    public long lastAverageMillis() { return lastAverageMillis; }

    public double instantaneousVelocity(Input input) {
        PlayerSnapshot player = Objects.requireNonNull(input).player();
        double vx = 0.0;
        double vy = 0.0;
        double vz = 0.0;
        if (player != null) {
            vx = (player.x() - player.lastTickX()) / TICK_SECONDS;
            vy = (player.y() - player.lastTickY()) / TICK_SECONDS;
            vz = (player.z() - player.lastTickZ()) / TICK_SECONDS;
        }
        return settings.useGroundSpeed ? Math.sqrt(vx * vx + vz * vz)
                : Math.sqrt(vx * vx + vy * vy + vz * vz);
    }

    public double velocity(Input input, LongSupplier clock) {
        double current = instantaneousVelocity(input);
        if (!settings.useAverageVelocity) {
            return current;
        }
        double interval = 1.0 / settings.averagingPeriod() * 1000.0;
        if (clock.getAsLong() - lastAverageMillis >= interval) {
            averageVelocity = (averageVelocity + current) / 2.0;
            // The source deliberately reads its clock twice on the update branch.
            lastAverageMillis = clock.getAsLong();
        }
        return averageVelocity;
    }

    public String text(Input input, LongSupplier clock) {
        return settings.rounding.format(velocity(input, clock)) + " m/s";
    }

    public String text(Input input, long nowMillis, Locale locale) {
        return settings.rounding.format(velocity(input, () -> nowMillis), locale) + " m/s";
    }

    public TextHudRenderer.Layout render(HudCanvas canvas, Input input, LongSupplier clock,
                                          int viewportWidth, int viewportHeight) {
        return renderer.render(canvas, settings.hud, text(input, clock), viewportWidth, viewportHeight);
    }

    public TextHudRenderer.Layout render(HudCanvas canvas, Input input, long nowMillis, Locale locale,
                                          int viewportWidth, int viewportHeight) {
        return renderer.render(canvas, settings.hud, text(input, nowMillis, locale),
                viewportWidth, viewportHeight);
    }
}
