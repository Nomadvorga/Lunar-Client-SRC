package dev.lunarmodules.modules.momentum;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.render.TextHudRenderer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.LongSupplier;

/** Fixtures follow Momentum.m_16368 and C_03187, not an arithmetic moving average. */
public final class MomentumModuleTest {
    private static int checks;

    public static void main(String[] args) {
        MomentumModule module = new MomentumModule();
        check(!module.settings.hud.enabled, "native default disabled");
        equal(70.0, module.settings.hud.x, "default x");
        equal(46.0, module.settings.hud.y, "default y");
        check(module.settings.hud.anchor == Anchor.TOP_LEFT, "default anchor");
        check(!module.settings.useGroundSpeed && !module.settings.useAverageVelocity, "velocity defaults");
        check(module.settings.rounding == MomentumModule.Rounding.DECIMAL_1, "default rounding");
        check(module.settings.averagingPeriod() == 8, "native averaging default");
        check(MomentumModule.SIZE.minWidth() == 50 && MomentumModule.SIZE.maxWidth() == 62, "width range");
        check(MomentumModule.SIZE.minHeight() == 10 && MomentumModule.SIZE.maxHeight() == 22, "height range");
        equal("MOMENTUM", module.getId(), "native ID");
        equal("[0 m/s]", module.displayName(), "menu name");
        equal("0 m/s", module.text(new MomentumModule.Input(null), 0, Locale.US), "missing player");

        MomentumModule.Input oneBlock = new MomentumModule.Input(
                new MomentumModule.PlayerSnapshot(1, 0, 0, 0, 0, 0));
        near(19.99999970197678, module.instantaneousVelocity(oneBlock), "promoted 0.05F divisor");
        MomentumModule.Input five = vector(3, 4, 0);
        equal(5.0, module.instantaneousVelocity(five), "three-dimensional displacement");
        module.settings.useGroundSpeed = true;
        equal(3.0, module.instantaneousVelocity(five), "ground speed omits Y");
        module.settings.useGroundSpeed = false;
        AtomicInteger clockReads = new AtomicInteger();
        equal("5 m/s", module.text(five, () -> { clockReads.incrementAndGet(); return 1; }), "instant text");
        check(clockReads.get() == 0, "instant mode never reads averaging clock");

        module.settings.useAverageVelocity = true;
        MomentumModule.Input eight = vector(8, 0, 0);
        equal("0 m/s", module.text(eight, 124, Locale.US), "before 125ms gate");
        equal("4 m/s", module.text(eight, 125, Locale.US), "first half-weighted sample");
        equal("4 m/s", module.text(eight, 249, Locale.US), "strictly before next gate");
        equal("6 m/s", module.text(eight, 250, Locale.US), "exact next gate");
        equal("7 m/s", module.text(eight, 10_000, Locale.US), "missed periods do not catch up");
        module.settings.useAverageVelocity = false;
        equal("8 m/s", module.text(eight, 20_000, Locale.US), "disable returns instantaneous");
        equal(7.0, module.averageVelocity(), "disable retains stored average");
        check(module.lastAverageMillis() == 10_000, "disable retains last sample time");
        module.settings.useAverageVelocity = true;
        equal("7.5 m/s", module.text(eight, 20_001, Locale.US), "reenable retains arithmetic state");
        equal("3.8 m/s", module.text(new MomentumModule.Input(null), 20_126, Locale.US), "absent player halves average");
        equal("3.8 m/s", module.text(eight, 0, Locale.US), "backwards replay clock retains sample");

        MomentumModule fractional = new MomentumModule();
        fractional.settings.useAverageVelocity = true;
        fractional.settings.setAveragingPeriod(3);
        equal("0 m/s", fractional.text(eight, 333, Locale.US), "333 below fractional gate");
        equal("4 m/s", fractional.text(eight, 334, Locale.US), "334 exceeds fractional gate");
        fractional.settings.setAveragingPeriod(0);
        check(fractional.settings.averagingPeriod() == 1, "minimum clamps");
        fractional.settings.setAveragingPeriod(100);
        check(fractional.settings.averagingPeriod() == 50, "maximum clamps");

        MomentumModule twoReads = new MomentumModule();
        twoReads.settings.useAverageVelocity = true;
        AtomicInteger read = new AtomicInteger();
        equal("4 m/s", twoReads.text(eight, () -> 125 + read.getAndIncrement()), "scripted source clock");
        check(read.get() == 2 && twoReads.lastAverageMillis() == 126, "second clock value stored");
        LongSupplier liveClock = MomentumModule.clock(() -> false, () -> 1234, () -> 9_876_543L);
        check(liveClock.getAsLong() == 9, "live clock truncates nanos");
        LongSupplier replayClock = MomentumModule.clock(() -> true, () -> 1234, () -> 9_876_543L);
        check(replayClock.getAsLong() == 1234, "replay clock reads game system time");

        equal("2", MomentumModule.Rounding.NEAREST.format(2.5, Locale.US), "DecimalFormat HALF_EVEN");
        equal("1.2", MomentumModule.Rounding.DECIMAL_1.format(1.25, Locale.US), "one-decimal tie");
        equal("1.12", MomentumModule.Rounding.DECIMAL_2.format(1.125, Locale.US), "two-decimal tie");
        equal("1.062", MomentumModule.Rounding.DECIMAL_3.format(1.0625, Locale.US), "three-decimal tie");
        equal("1,5", MomentumModule.Rounding.DECIMAL_1.format(1.5, Locale.GERMANY), "decimal locale");
        equal("1Decimal", MomentumModule.Rounding.DECIMAL_1.id(), "original enum ID");

        rendering();
        System.out.println("MomentumModuleTest: " + checks + " checks passed");
    }

    private static MomentumModule.Input vector(double x, double y, double z) {
        return new MomentumModule.Input(new MomentumModule.PlayerSnapshot(
                x * 0.05000000074505806, y * 0.05000000074505806, z * 0.05000000074505806, 0, 0, 0));
    }

    private static void rendering() {
        MomentumModule module = new MomentumModule();
        Canvas canvas = new Canvas();
        TextHudRenderer.Layout layout = module.render(canvas, vector(5, 0, 0), 0, Locale.US, 320, 240);
        equal("5 m/s", layout.text(), "background suppresses brackets");
        equal(72.0, layout.placement().x(), "source left anchor plus x offset");
        equal(48.0, layout.placement().y(), "source top anchor plus y offset");
        equal(56.0, layout.placement().width(), "static width");
        equal(18.0, layout.placement().height(), "static height");
        equal(13.0, layout.textX(), "centered six-pixel test font");
        near(5.574468, layout.textY(), "source 1.88F vertical divisor");
        check(canvas.fills.size() == 1 && canvas.fills.get(0).color == 1862270976, "real background draw");
        check(canvas.texts.equals(List.of("5 m/s")), "real text draw");
        check(canvas.depth == 0 && canvas.pushes == 1, "balanced matrix scope");

        canvas = new Canvas();
        module.settings.hud.background = false;
        module.settings.hud.bracketColor = 0xFF112233;
        module.settings.hud.textColor = 0xFF445566;
        layout = module.render(canvas, vector(5, 0, 0), 0, Locale.US, 320, 240);
        equal("[5 m/s]", layout.text(), "bracketed HUD");
        check(canvas.texts.equals(List.of("[", "5 m/s", "]")), "separate bracket coloring path");
        check(canvas.fills.isEmpty(), "no background draw");
        equal(42.0, layout.placement().width(), "unbacked text width");
    }

    private record Fill(float x, float y, float width, float height, int color) {}
    private static final class Canvas implements HudCanvas {
        final List<Fill> fills = new ArrayList<>();
        final List<String> texts = new ArrayList<>();
        int depth, pushes;
        public float textWidth(String text) { return text.length() * 6.0F; }
        public float fontHeight() { return 9.0F; }
        public void push(float x, float y, float scale) { depth++; pushes++; }
        public void pop() { depth--; }
        public void fill(float x, float y, float w, float h, int color) { fills.add(new Fill(x, y, w, h, color)); }
        public void text(String text, float x, float y, int color, boolean shadow) { texts.add(text); }
    }

    private static void check(boolean value, String message) { checks++; if (!value) throw new AssertionError(message); }
    private static void equal(String expected, String actual, String message) { check(expected.equals(actual), message + ": " + actual); }
    private static void equal(double expected, double actual, String message) { check(expected == actual, message + ": " + actual); }
    private static void near(double expected, double actual, String message) { check(Math.abs(expected - actual) < 0.00001, message + ": " + actual); }
}
