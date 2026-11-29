package dev.renderhud.modules.timechanger;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TimeChangerLifecycleTest {
    @Test
    void nativeVersionGatesRenderRegistrationAndReset() {
        assertFalse(TimeChangerLifecycle.renderHookSupported(5));
        assertTrue(TimeChangerLifecycle.renderHookSupported(6));
        assertFalse(TimeChangerLifecycle.resetSupported(35));
        assertTrue(TimeChangerLifecycle.resetSupported(36));
    }

    @Test
    void clientWorldOnlyAppliesThroughAnAvailableRenderHook() {
        TimeChangerLifecycle.Context server = new TimeChangerLifecycle.Context(true, false, 40);
        TimeChangerLifecycle.Context client = new TimeChangerLifecycle.Context(true, true, 40);
        TimeChangerLifecycle.Context nonClient = new TimeChangerLifecycle.Context(false, true, 40);

        assertEquals(TimeChangerLifecycle.Action.NOOP,
                TimeChangerLifecycle.decide(true, false, server).action());
        assertEquals(TimeChangerLifecycle.Action.APPLY_RENDER_TIME,
                TimeChangerLifecycle.decide(true, false, client).action());
        assertEquals(TimeChangerLifecycle.Action.NOOP,
                TimeChangerLifecycle.decide(true, false, nonClient).action());
    }

    @Test
    void disablingActiveModuleRestoresOnlyOnNativeResetVersions() {
        TimeChangerLifecycle.Context oldVersion = new TimeChangerLifecycle.Context(true, true, 35);
        TimeChangerLifecycle.Context resetVersion = new TimeChangerLifecycle.Context(true, true, 36);

        assertEquals(TimeChangerLifecycle.Action.NOOP,
                TimeChangerLifecycle.decide(false, true, oldVersion).action());
        assertEquals(TimeChangerLifecycle.Action.RESTORE_RENDER_TIME,
                TimeChangerLifecycle.decide(false, true, resetVersion).action());
    }
}
