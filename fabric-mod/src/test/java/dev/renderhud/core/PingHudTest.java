package dev.renderhud.core;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PingHudTest {
    private static final LocalHudLayout.TextMetrics METRICS =
            new LocalHudLayout.TextMetrics(text -> text.length() * 6.0, 9.0f);

    @Test
    void pingsOnTheFirstSecondThenEveryInterval() {
        PingTracker tracker = new PingTracker();
        LocalHudSettings settings = LocalHudSettings.defaults(LocalHudModule.PING);
        assertTrue(tracker.second(3));
        tracker.sample(40, settings, 0);
        assertFalse(tracker.second(3));
        assertFalse(tracker.second(3));
        assertFalse(tracker.second(3));
        assertTrue(tracker.second(3));
        assertEquals(40, tracker.ping(LocalHudSettings.PingMode.LATEST));
    }

    @Test
    void averagesEveryConfiguredNumberOfSamples() {
        PingTracker tracker = new PingTracker();
        LocalHudSettings settings = LocalHudSettings.defaults(LocalHudModule.PING);
        settings.mediumSpikeThreshold = 200;
        tracker.sample(30, settings, 0);
        tracker.sample(40, settings, 0);
        assertEquals(40, tracker.ping(LocalHudSettings.PingMode.AVERAGE));
        tracker.sample(51, settings, 0);
        assertEquals(40, tracker.ping(LocalHudSettings.PingMode.AVERAGE));
        assertEquals(51, tracker.ping(LocalHudSettings.PingMode.LATEST));
    }

    @Test
    void spikesAreRelativeAndExpireAfterFiveSeconds() {
        PingTracker tracker = new PingTracker();
        LocalHudSettings settings = LocalHudSettings.defaults(LocalHudModule.PING);
        tracker.sample(100, settings, 0);
        tracker.sample(150, settings, 1000);
        assertEquals(50, tracker.spike());
        tracker.sample(151, settings, 6000);
        assertEquals(-1, tracker.spike());
    }

    @Test
    void textLayoutWithBackgroundAndPrefix() {
        LocalHudSettings settings = LocalHudSettings.defaults(LocalHudModule.PING);
        PingHudLayout.Layout layout = PingHudLayout.measure(settings, LocalHudModule.PING.defaultPlacement(),
                42, -1, METRICS, 320, 180);
        // "Ping: " 36 + "42 ms" 30, 4 padding each side.
        assertEquals(74, layout.width());
        assertEquals(18, layout.height());
        assertEquals(List.of(new PingHudLayout.Segment("Ping: ", 4, 5, -1),
                new PingHudLayout.Segment("42 ms", 40, 5, 0xFF55FF55)), layout.segments());
        assertTrue(layout.bars().isEmpty());
    }

    @Test
    void bracketsWrapPrefixAndValueWithoutBackground() {
        LocalHudSettings settings = LocalHudSettings.defaults(LocalHudModule.PING);
        settings.background = false;
        settings.pingSpikeDetection = true;
        PingHudLayout.Layout layout = PingHudLayout.measure(settings, LocalHudModule.PING.defaultPlacement(),
                300, 60, METRICS, 320, 180);
        assertEquals(List.of("[", "Ping: ", "300 ms", " (+60%)", "]"),
                layout.segments().stream().map(PingHudLayout.Segment::text).toList());
        assertEquals(0xFFFF0000, layout.segments().get(3).color());
        assertEquals(10, layout.height());
        assertEquals(6 + 36 + 36 + 42 + 6 + 4, layout.width());
    }

    @Test
    void iconModeDrawsFiveShadowedBarsAboveTheText() {
        LocalHudSettings settings = LocalHudSettings.defaults(LocalHudModule.PING);
        settings.iconMode = true;
        PingHudLayout.Layout layout = PingHudLayout.measure(settings, LocalHudModule.PING.defaultPlacement(),
                200, -1, METRICS, 320, 180);
        assertEquals(28, layout.height());
        assertEquals(10, layout.bars().size());
        PingHudLayout.Rect first = layout.bars().get(1);
        assertEquals(layout.width() / 2 - 10, first.x());
        assertEquals(10, first.y());
        assertEquals(4, first.height());
        assertEquals(settings.pingIconColor, layout.bars().get(7).color());
        assertEquals(settings.pingIconBackgroundColor, layout.bars().get(9).color());
        assertEquals(PingHudLayout.shadow(settings.pingIconColor), layout.bars().get(0).color());
        assertEquals(18, layout.segments().get(0).y());
    }

    @Test
    void pingRoundTripsIncludingThePrefixText() {
        LocalHudSettings settings = LocalHudSettings.defaults(LocalHudModule.PING);
        settings.pingPrefix = "P ";
        settings.pingMode = LocalHudSettings.PingMode.AVERAGE;
        settings.iconMode = true;
        LocalHudState state = LocalHudState.defaults(LocalHudModule.PING).withSettings(settings);
        assertEquals(settings, LocalHudStateConfig.load(new LocalHudStateConfig(
                LocalHudStateConfig.CURRENT_VERSION, state).save(), LocalHudModule.PING).state().settings());
    }
}
