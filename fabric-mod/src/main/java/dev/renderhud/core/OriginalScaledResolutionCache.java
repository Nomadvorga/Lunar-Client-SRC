package dev.renderhud.core;

import java.util.Objects;
import java.util.Optional;

/**
 * Minecraft-independent cache/lifecycle boundary for a scaled-resolution
 * snapshot. A future runtime adapter can refresh it after resize or setting
 * changes and invalidate it when its owning client lifecycle ends.
 */
public final class OriginalScaledResolutionCache {
    private Entry entry;
    private long generation;

    /**
     * Reuse the immutable result while the captured runtime inputs are equal;
     * a changed snapshot creates a new result and advances the generation.
     */
    public synchronized OriginalScaledResolution refresh(OriginalScaledResolution.Inputs inputs) {
        Objects.requireNonNull(inputs, "inputs");
        if (entry != null && entry.inputs().equals(inputs)) {
            return entry.resolution();
        }

        OriginalScaledResolution resolution = OriginalScaledResolution.resolve(inputs);
        entry = new Entry(inputs, resolution, ++generation);
        return resolution;
    }

    /** Return the current result, if this lifecycle has been populated. */
    public synchronized Optional<OriginalScaledResolution> current() {
        return entry == null ? Optional.empty() : Optional.of(entry.resolution());
    }

    /**
     * Return one immutable cache snapshot for a render or input consumer.
     * Returning the entry rather than separate fields keeps the inputs and
     * result paired across a lifecycle boundary.
     */
    public synchronized Optional<Snapshot> snapshot() {
        return entry == null ? Optional.empty()
                : Optional.of(new Snapshot(entry.inputs(), entry.resolution(), entry.generation()));
    }

    /** Drop the cached value so the next refresh starts a new lifecycle epoch. */
    public synchronized void invalidate() {
        entry = null;
        generation++;
    }

    public synchronized boolean isValid() {
        return entry != null;
    }

    public synchronized long generation() {
        return generation;
    }

    public record Snapshot(OriginalScaledResolution.Inputs inputs,
                           OriginalScaledResolution resolution, long generation) {
        public Snapshot {
            Objects.requireNonNull(inputs, "inputs");
            Objects.requireNonNull(resolution, "resolution");
            if (generation <= 0) {
                throw new IllegalArgumentException("Snapshot generation must be positive");
            }
        }
    }

    private record Entry(OriginalScaledResolution.Inputs inputs,
                         OriginalScaledResolution resolution, long generation) {
    }
}
