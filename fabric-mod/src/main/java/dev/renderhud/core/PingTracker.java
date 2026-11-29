package dev.renderhud.core;

import java.util.ArrayList;
import java.util.List;

/**
 * Lunar's Ping module state. Every one-second tick advances a counter; the server is re-pinged
 * on the first second and then every {@code updateIntervalSec} seconds (every second while the
 * latest ping is 0). Spikes are relative changes of at least the medium threshold and expire
 * after five seconds.
 */
public final class PingTracker {
    private static final long SPIKE_MILLIS = 5000L;

    private int counter;
    private int latest = -1;
    private int average = -1;
    private int spike = -1;
    private long spikeTime = -1L;
    private int lastTickReading = -1;
    private final List<Integer> samples = new ArrayList<>();

    /** True when the caller should ping the server and then record a {@link #sample}. */
    public boolean second(int updateIntervalSec) {
        if (latest == -1 && counter == 0 || counter >= (latest == 0 ? 1 : updateIntervalSec)) {
            counter = 0;
            return true;
        }
        counter++;
        return false;
    }

    public void sample(int ping, LocalHudSettings settings, long nowMillis) {
        checkSpike(latest, ping, settings.mediumSpikeThreshold, nowMillis);
        latest = ping;
        samples.add(ping);
        int size = samples.size();
        if (size >= settings.averageSamples) {
            int sum = 0;
            for (int value : samples) sum += value;
            samples.clear();
            average = sum / size;
        }
    }

    /** The server entry's stored ping, read every client tick. */
    public void tickReading(int ping, LocalHudSettings settings, long nowMillis) {
        checkSpike(lastTickReading, ping, settings.mediumSpikeThreshold, nowMillis);
        lastTickReading = ping;
    }

    private void checkSpike(int previous, int current, int threshold, long nowMillis) {
        if (spikeTime != -1L && nowMillis - spikeTime >= SPIKE_MILLIS) {
            spike = -1;
            spikeTime = -1L;
        }
        if (previous == -1 || current == -1) return;
        int percent = previous <= 0 ? 0 : (int) ((float) (current - previous) / (float) previous * 100.0f);
        if (Math.abs(percent) >= threshold) {
            spike = percent;
            spikeTime = nowMillis;
            latest = current;
        }
    }

    public int ping(LocalHudSettings.PingMode mode) {
        return mode == LocalHudSettings.PingMode.AVERAGE && average != -1 ? average : latest;
    }

    /** The current spike in percent, or -1 for none. */
    public int spike() {
        return spike;
    }

    public void clear() {
        counter = 0;
        latest = -1;
        average = -1;
        spike = -1;
        spikeTime = -1L;
        samples.clear();
    }
}
