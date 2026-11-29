package dev.renderhud.modules.lighting;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class LightingShaderFlowTest {
    @Test
    void activeShadersRequireConfirmation() {
        assertEquals(LightingShaderFlow.EnableAction.CONFIRM,
                LightingShaderFlow.enableAction(true));
        assertEquals(LightingShaderFlow.EnableAction.APPLY,
                LightingShaderFlow.enableAction(false));
    }

    @Test
    void acceptedConfirmationAppliesAndDismissalDisables() {
        assertEquals(LightingShaderFlow.ConfirmationAction.APPLY,
                LightingShaderFlow.confirmationAction(true));
        assertEquals(LightingShaderFlow.ConfirmationAction.DISABLE,
                LightingShaderFlow.confirmationAction(false));
        assertFalse(LightingShaderFlow.cancelledEnableResult());
    }
}
