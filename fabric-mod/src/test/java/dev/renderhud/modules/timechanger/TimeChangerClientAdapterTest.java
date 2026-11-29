package dev.renderhud.modules.timechanger;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZoneOffset;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TimeChangerClientAdapterTest {
    @AfterEach
    void clear() {
        TimeChangerRenderOverride.clear();
    }

    private static TimeChangerSettings enabled() {
        TimeChangerSettings settings = new TimeChangerSettings();
        settings.enabled = true;
        return settings;
    }

    @Test
    void appliesTheOffsetTimeHorizonAndFogOnlyWithAWorld() {
        TimeChangerClientAdapter adapter = new TimeChangerClientAdapter();
        TimeChangerSettings settings = enabled();
        settings.horizonYLevel = 20;
        settings.overworldSky = TimeChangerSettings.OverworldSky.END;
        adapter.updateSettings(settings);
        assertNull(TimeChangerRenderOverride.value());

        adapter.tick(false, false, true);
        assertEquals(6000L, TimeChangerRenderOverride.value());
        assertEquals(20.0, TimeChangerRenderOverride.horizonHeight());
        assertArrayEquals(new float[]{0.627451f, 0.5019608f, 0.627451f}, TimeChangerRenderOverride.fogColor());

        adapter.tick(false, false, false);
        assertNull(TimeChangerRenderOverride.value());
    }

    @Test
    void keysStepByOneHundredWithinBoundsAndPassageWraps() {
        TimeChangerClientAdapter adapter = new TimeChangerClientAdapter();
        TimeChangerSettings settings = enabled();
        settings.timeChangerTime = 23_950;
        adapter.updateSettings(settings);

        assertTrue(adapter.tick(true, false, true));
        assertEquals(24_000, adapter.readback().timeChangerTime);
        settings.timeChangerTime = 50;
        adapter.updateSettings(settings);
        adapter.tick(false, true, true);
        assertEquals(0, adapter.readback().timeChangerTime);

        settings.timeChangerTime = 23_995;
        settings.timePassage = true;
        settings.speed = 5;
        adapter.updateSettings(settings);
        adapter.tick(false, false, true);
        assertEquals(0, adapter.readback().timeChangerTime);
        settings.useRealTime = true;
        adapter.updateSettings(settings);
        assertFalse(adapter.tick(false, false, true));
    }

    @Test
    void realTimeIsCachedForThreeAndAHalfSeconds() {
        ZoneId utc = ZoneOffset.UTC;
        Instant noon = Instant.parse("2026-01-02T12:00:00Z");
        MutableClock clock = new MutableClock(noon, utc);
        TimeChangerClientAdapter adapter = new TimeChangerClientAdapter(clock);
        TimeChangerSettings settings = enabled();
        settings.useRealTime = true;
        adapter.updateSettings(settings);
        adapter.tick(false, false, true);
        assertEquals(6000L, TimeChangerRenderOverride.value());

        clock.now = noon.plusMillis(3_599);
        adapter.tick(false, false, true);
        assertEquals(6000L, TimeChangerRenderOverride.value());
        clock.now = noon.plusSeconds(36);
        adapter.tick(false, false, true);
        assertEquals(6010L, TimeChangerRenderOverride.value());
    }

    private static final class MutableClock extends Clock {
        Instant now;
        private final ZoneId zone;

        MutableClock(Instant now, ZoneId zone) {
            this.now = now;
            this.zone = zone;
        }

        @Override public ZoneId getZone() { return zone; }
        @Override public Clock withZone(ZoneId zone) { return new MutableClock(now, zone); }
        @Override public Instant instant() { return now; }
    }
}
