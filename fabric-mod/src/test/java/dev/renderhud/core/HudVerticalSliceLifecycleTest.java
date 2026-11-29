package dev.renderhud.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HudVerticalSliceLifecycleTest {
    @Test
    void reducerModelsEnableDisableResetLoadMigrationAndSave() {
        HudLifecycleReducer.State state = HudLifecycleReducer.State.defaults(false, 1);

        state = HudLifecycleReducer.reduce(state, new HudLifecycleReducer.Enable());
        assertTrue(state.enabled());
        assertEquals(HudLifecycleReducer.Phase.ENABLED, state.phase());
        assertTrue(state.dirty());

        state = HudLifecycleReducer.reduce(state, new HudLifecycleReducer.Disable());
        assertFalse(state.enabled());
        assertEquals(HudLifecycleReducer.Phase.DISABLED, state.phase());

        state = HudLifecycleReducer.reduce(state, new HudLifecycleReducer.Save());
        assertEquals(HudLifecycleReducer.Phase.SAVED, state.phase());
        assertFalse(state.dirty());

        state = HudLifecycleReducer.reduce(state, new HudLifecycleReducer.Load(true, 0, 1));
        assertTrue(state.enabled());
        assertEquals(HudLifecycleReducer.Phase.MIGRATED, state.phase());
        assertTrue(state.dirty(), "a migrated config must be eligible for a rewrite");

        state = HudLifecycleReducer.reduce(state, new HudLifecycleReducer.Reset(false, 1));
        assertFalse(state.enabled());
        assertEquals(HudLifecycleReducer.Phase.RESET, state.phase());
    }

    @Test
    void eachModuleStateActionsChangeOnlyCoreState() {
        F3DisplayState f3 = F3DisplayState.defaults().reduce(new HudLifecycleReducer.Enable());
        DirectionHudState direction = DirectionHudState.defaults().reduce(new HudLifecycleReducer.Disable());
        ArmorStatusState armor = ArmorStatusState.defaults().reduce(new HudLifecycleReducer.Disable());

        assertTrue(f3.settings().enabled);
        assertFalse(direction.settings().enabled);
        assertFalse(armor.settings().enabled);
        assertEquals(HudLifecycleReducer.Phase.ENABLED, f3.lifecycle().phase());
        assertEquals(HudLifecycleReducer.Phase.DISABLED, direction.lifecycle().phase());
        assertEquals(HudLifecycleReducer.Phase.DISABLED, armor.lifecycle().phase());
    }
}
