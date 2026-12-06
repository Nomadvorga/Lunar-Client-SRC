package dev.lunarmodules.modules.clock;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/** Reference fixtures for C_03309's cached SimpleDateFormat clock and option listener. */
public final class ClockModuleTest {
    private static int checks;

    public static void main(String[] args) {
        defaultsAndInitialCache();
        formattingAndCallbacks();
        replayAndNoRenderRefresh();
        timeZonesAndLocaleCapture();
        System.out.println("ClockModuleTest: " + checks + " checks passed");
    }

    private static ClockModule clock(ClockModule.Settings settings) {
        return new ClockModule(settings, ClockModule.ValueProvider.LIVE, () -> 0L, Locale.US, TimeZone.getTimeZone("UTC"));
    }

    private static long millis(String instant) {
        return Instant.parse(instant).toEpochMilli();
    }

    private static void defaultsAndInitialCache() {
        ClockModule module = clock(new ClockModule.Settings());
        equal("CLOCK", module.getId());
        equal("clock", ClockModule.MODULE_ID);
        equal(List.of("militaryTime", "showAmPm"), ClockModule.OPTION_KEYS);
        equal(false, module.settings().militaryTime());
        equal(true, module.settings().showAmPm());
        equal(false, module.settings().isShowAmPmOptionHidden());
        equal(false, module.settings().hud.enabled);
        equal(-10.0f, module.settings().hud.x);
        equal(10.0f, module.settings().hud.y);
        equal(Anchor.TOP_RIGHT, module.settings().hud.anchor);
        equal(46, ClockModule.SIZE.minWidth());
        equal(56, module.settings().hud.backgroundWidth);
        equal(18, module.settings().hud.backgroundHeight);
        equal("", module.value());
        equal(true, module.lastTimeMillis().isEmpty());
        equal("[09:45 AM]", module.preview());
        RecordingCanvas canvas = new RecordingCanvas();
        equal(null, module.render(canvas, 320, 240));
        equal(0, canvas.fills);
        equal(0, canvas.texts.size());
        module.settings().setShowAmPm(true);
        equal("", module.value()); // Same-value option assignment does not dispatch listeners.
    }

    private static void formattingAndCallbacks() {
        ClockModule module = clock(new ClockModule.Settings());
        module.tick(new ClockModule.Inputs(0));
        equal("12:00 AM", module.value());
        module.tick(new ClockModule.Inputs(millis("2024-01-01T09:45:59Z")));
        equal("9:45 AM", module.value()); // h:mm is deliberately not zero-padded.
        module.settings().setMilitaryTime(true);
        equal("9:45 AM", module.value()); // There is no militaryTime change listener.
        equal(true, module.settings().isShowAmPmOptionHidden());
        module.tick(new ClockModule.Inputs(millis("2024-01-01T09:45:59Z")));
        equal("09:45", module.value());
        module.tick(new ClockModule.Inputs(0));
        equal("00:00", module.value());
        module.settings().setMilitaryTime(false);
        equal("00:00", module.value());
        module.settings().setShowAmPm(false); // Callback refreshes with the injected clock (epoch).
        equal("12:00", module.value());
        module.tick(new ClockModule.Inputs(millis("2024-01-01T12:01:00Z")));
        equal("12:01", module.value());
        module.tick(new ClockModule.Inputs(millis("2024-01-01T23:59:00Z")));
        equal("11:59", module.value());
        module.settings().setShowAmPm(true);
        equal("12:00 AM", module.value());
        module.tick(new ClockModule.Inputs(millis("2024-01-01T12:00:00Z")));
        equal("12:00 PM", module.value());
    }

    private static void replayAndNoRenderRefresh() {
        AtomicInteger reads = new AtomicInteger();
        AtomicLong wallTime = new AtomicLong(123456789L);
        List<String> calls = new ArrayList<>();
        ClockModule module = new ClockModule(new ClockModule.Settings(), (id, key, live) -> {
            calls.add(id + "/" + key + "=" + live);
            return millis("2024-01-01T13:07:00Z");
        }, () -> { reads.incrementAndGet(); return wallTime.get(); }, Locale.US, TimeZone.getTimeZone("UTC"));
        module.tick();
        equal(List.of("CLOCK/time=123456789"), calls);
        equal("1:07 PM", module.value());
        equal(millis("2024-01-01T13:07:00Z"), module.lastTimeMillis().orElseThrow());
        wallTime.set(999L);
        RecordingCanvas canvas = new RecordingCanvas();
        equal("1:07 PM", module.render(canvas, 320, 240).text());
        equal("1:07 PM", module.value());
        equal(1, reads.get());
        equal(1, calls.size());
        equal(1, canvas.fills);
        equal(0, canvas.depth);
        module.tick(); // No once-per-minute throttle: every event invokes interception.
        equal(2, calls.size());
        module.settings().setMilitaryTime(true);
        equal(2, calls.size());
        module.settings().setShowAmPm(false); // Listener still fires while hidden.
        equal(3, calls.size());
        equal("13:07", module.value());
        module.settings().hud.background = false;
        module.settings().hud.bracketColor = 0xff123456;
        canvas = new RecordingCanvas();
        equal("[13:07]", module.render(canvas, 320, 240).text());
        equal("[13:07]", String.join("", canvas.texts));
        equal(0, canvas.fills);
    }

    private static void timeZonesAndLocaleCapture() {
        TimeZone zone = TimeZone.getTimeZone("America/New_York");
        ClockModule ny = new ClockModule(new ClockModule.Settings(), ClockModule.ValueProvider.LIVE,
                () -> 0, Locale.US, zone);
        ny.tick(new ClockModule.Inputs(millis("2024-03-10T06:59:00Z")));
        equal("1:59 AM", ny.value());
        ny.tick(new ClockModule.Inputs(millis("2024-03-10T07:00:00Z")));
        equal("3:00 AM", ny.value());
        ny.tick(new ClockModule.Inputs(millis("2024-11-03T05:30:00Z")));
        equal("1:30 AM", ny.value());
        ny.tick(new ClockModule.Inputs(millis("2024-11-03T06:30:00Z")));
        equal("1:30 AM", ny.value());

        TimeZone mutableZone = TimeZone.getTimeZone("GMT+05:30");
        ClockModule halfHour = new ClockModule(new ClockModule.Settings(), ClockModule.ValueProvider.LIVE,
                () -> 0, Locale.US, mutableZone);
        mutableZone.setRawOffset(0);
        halfHour.tick();
        equal("5:30 AM", halfHour.value());

        Locale oldLocale = Locale.getDefault(Locale.Category.FORMAT);
        TimeZone oldZone = TimeZone.getDefault();
        try {
            Locale.setDefault(Locale.Category.FORMAT, Locale.US);
            TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
            ClockModule captured = new ClockModule();
            Locale.setDefault(Locale.Category.FORMAT, Locale.CHINA);
            TimeZone.setDefault(TimeZone.getTimeZone("GMT+09:00"));
            captured.tick(new ClockModule.Inputs(millis("2024-01-01T13:07:00Z")));
            equal("1:07 PM", captured.value());
            ClockModule chinese = new ClockModule(new ClockModule.Settings(), ClockModule.ValueProvider.LIVE,
                    () -> 0, Locale.CHINA, TimeZone.getTimeZone("UTC"));
            chinese.tick(new ClockModule.Inputs(millis("2024-01-01T13:07:00Z")));
            equal("1:07 下午", chinese.value());
        } finally {
            Locale.setDefault(Locale.Category.FORMAT, oldLocale);
            TimeZone.setDefault(oldZone);
        }
    }

    private static void equal(Object expected, Object actual) {
        checks++;
        if (!Objects.equals(expected, actual)) throw new AssertionError("Expected " + expected + ", got " + actual);
    }

    private static final class RecordingCanvas implements HudCanvas {
        final List<String> texts = new ArrayList<>();
        int fills;
        int depth;
        public float textWidth(String text) { return text.length() * 6.0f; }
        public float fontHeight() { return 9; }
        public void push(float x, float y, float scale) { depth++; }
        public void pop() { if (--depth < 0) throw new AssertionError("Unbalanced pop"); }
        public void fill(float x, float y, float width, float height, int argb) { fills++; }
        public void text(String text, float x, float y, int argb, boolean shadow) { texts.add(text); }
    }
}
