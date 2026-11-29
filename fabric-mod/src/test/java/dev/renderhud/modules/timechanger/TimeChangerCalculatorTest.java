package dev.renderhud.modules.timechanger;

import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.ZoneOffset;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TimeChangerCalculatorTest {
    @Test
    void fixedValueUsesNativeOffsetWithDayBoundaries() {
        assertEquals(18_000, TimeChangerCalculator.offsetWorldTime(0));
        assertEquals(6_000, TimeChangerCalculator.offsetWorldTime(12_000));
        assertEquals(18_000, TimeChangerCalculator.offsetWorldTime(24_000));
        assertEquals(0, TimeChangerCalculator.offsetWorldTime(-18_000));
    }

    @Test
    void dayCycleClampsInputAndWrapsAtNativeMaximum() {
        assertEquals(0, TimeChangerCalculator.advanceDayCycle(23_999, 1));
        assertEquals(0, TimeChangerCalculator.advanceDayCycle(24_000, 0));
        assertEquals(2, TimeChangerCalculator.advanceDayCycle(-10, 2));
        assertEquals(23_999, TimeChangerCalculator.advanceDayCycle(23_999, 0));
    }

    @Test
    void realTimePreservesNativeLocalClockFormula() {
        assertEquals(18_000, TimeChangerCalculator.realTimeTicks(
                Instant.parse("2026-01-01T00:00:00Z"), ZoneOffset.UTC));
        assertEquals(23_999, TimeChangerCalculator.realTimeTicks(
                Instant.parse("2026-01-01T05:59:59Z"), ZoneOffset.UTC));
        assertEquals(24_000, TimeChangerCalculator.realTimeTicks(
                Instant.parse("2026-01-01T06:00:00Z"), ZoneOffset.UTC));
    }

    @Test
    void realTimeBranchWinsOverTimePassage() {
        TimeChangerSettings settings = new TimeChangerSettings();
        settings.useRealTime = true;
        settings.timePassage = true;

        assertEquals(TimeChangerMode.REAL_TIME, settings.mode());
        assertEquals(18_000, TimeChangerCalculator.renderTime(settings,
                Instant.parse("2026-01-01T00:00:00Z"), ZoneOffset.UTC));
    }
}
