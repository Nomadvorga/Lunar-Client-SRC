package dev.renderhud.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OriginalScaledResolutionCacheTest {
    private static final OriginalScaledResolution.Inputs INITIAL =
            new OriginalScaledResolution.Inputs(1920, 1080, 3, false, 7, false, 1);

    @Test
    void refreshReusesEqualSnapshotAndPublishesPairedImmutableSnapshot() {
        var cache = new OriginalScaledResolutionCache();

        var first = cache.refresh(INITIAL);
        var second = cache.refresh(INITIAL);
        var snapshot = cache.snapshot().orElseThrow();

        assertSame(first, second);
        assertTrue(cache.isValid());
        assertEquals(1, cache.generation());
        assertEquals(INITIAL, snapshot.inputs());
        assertSame(first, snapshot.resolution());
        assertEquals(1, snapshot.generation());
    }

    @Test
    void changedSnapshotRebuildsAndInvalidationEndsTheCurrentLifecycle() {
        var cache = new OriginalScaledResolutionCache();
        var first = cache.refresh(INITIAL);
        var changed = new OriginalScaledResolution.Inputs(2560, 1440, 0, false, 7, false, 1);

        var second = cache.refresh(changed);
        assertNotSame(first, second);
        assertEquals(2, cache.generation());

        cache.invalidate();

        assertFalse(cache.isValid());
        assertTrue(cache.current().isEmpty());
        assertTrue(cache.snapshot().isEmpty());
        assertEquals(3, cache.generation());

        var afterRestart = cache.refresh(INITIAL);
        assertNotSame(first, afterRestart);
        assertEquals(4, cache.generation());
    }
}
