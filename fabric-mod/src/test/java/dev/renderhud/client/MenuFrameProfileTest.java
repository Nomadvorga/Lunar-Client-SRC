package dev.renderhud.client;

import com.google.gson.JsonObject;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MenuFrameProfileTest {
    @Test void snapshotKeepsTheWholeCaptureAndResetExcludesWarmupIntervals() {
        MenuController.FrameProfile profile = new MenuController.FrameProfile();
        profile.begin(1_000_000_000L);
        profile.begin(1_010_000_000L);
        profile.record(8, 4_000_000L);
        profile.record(8, 6_000_000L);
        JsonObject first = profile.snapshot();
        assertEquals(2, first.get("renderedFrames").getAsLong());
        assertEquals(100, first.get("meanFrameRate").getAsDouble());
        assertEquals(1, stage(first, "frameInterval").get("count").getAsLong());
        assertEquals(2, profile.snapshot().get("renderedFrames").getAsLong(), "Snapshot must not truncate an eight-second capture");
        profile.reset();
        profile.begin(9_000_000_000L);
        profile.begin(9_020_000_000L);
        JsonObject reset = profile.snapshot();
        assertEquals(0, reset.get("renderedFrames").getAsLong());
        assertEquals(1, stage(reset, "frameInterval").get("count").getAsLong(), "Scene setup gap is excluded after reset");
        assertEquals(20, stage(reset, "frameInterval").get("meanMs").getAsDouble());
        assertEquals(50, reset.get("meanFrameRate").getAsDouble());
    }

    @Test void intervalPercentilesAndBudgetCountsDescribeHitches() {
        MenuController.FrameProfile profile = new MenuController.FrameProfile();
        for (int milliseconds = 1; milliseconds <= 100; milliseconds++) profile.record(9, milliseconds * 1_000_000L);
        JsonObject intervals = stage(profile.snapshot(), "frameInterval");
        assertEquals(50.5, intervals.get("meanMs").getAsDouble());
        assertEquals(50, intervals.get("p50Ms").getAsDouble());
        assertEquals(95, intervals.get("p95Ms").getAsDouble());
        assertEquals(99, intervals.get("p99Ms").getAsDouble());
        assertEquals(100, intervals.get("maxMs").getAsDouble());
        assertEquals(84, intervals.get("over16_67Ms").getAsLong());
        assertEquals(67, intervals.get("over33_33Ms").getAsLong());
        assertFalse(intervals.get("percentilesTruncated").getAsBoolean());
    }

    @Test void longCapturesDisclosePercentileLimitAndRetainAggregateStats() {
        MenuController.FrameProfile profile = new MenuController.FrameProfile();
        for (int i = 0; i < 65_536; i++) profile.record(9, 1_000_000L);
        profile.record(9, 100_000_000L);
        JsonObject intervals = stage(profile.snapshot(), "frameInterval");
        assertEquals(65_537, intervals.get("count").getAsLong());
        assertEquals(65_536, intervals.get("percentileSamples").getAsLong());
        assertTrue(intervals.get("percentilesTruncated").getAsBoolean());
        assertEquals(100, intervals.get("maxMs").getAsDouble());
        assertEquals(1, intervals.get("over33_33Ms").getAsLong());
    }

    private static JsonObject stage(JsonObject snapshot, String name) {
        return snapshot.getAsJsonObject("stages").getAsJsonObject(name);
    }
}
