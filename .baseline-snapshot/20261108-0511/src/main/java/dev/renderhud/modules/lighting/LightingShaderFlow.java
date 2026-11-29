package dev.renderhud.modules.lighting;

import java.util.Objects;

/**
 * Pure state machine for the source owner's shader confirmation flow.
 * Rendering and screen creation stay in the client adapter.
 */
public final class LightingShaderFlow {
    public enum EnableAction { APPLY, CONFIRM }
    public enum ConfirmationAction { APPLY, DISABLE }

    private LightingShaderFlow() {
    }

    public static EnableAction enableAction(boolean shadersActive) {
        return shadersActive ? EnableAction.CONFIRM : EnableAction.APPLY;
    }

    public static ConfirmationAction confirmationAction(boolean accepted) {
        return accepted ? ConfirmationAction.APPLY : ConfirmationAction.DISABLE;
    }

    /** A dismissed confirmation is cancellation, and therefore disables the module. */
    public static boolean cancelledEnableResult() {
        return false;
    }

    public record ShaderState(boolean vanillaShadersActive, boolean externalShadersActive) {
        public boolean active() {
            return vanillaShadersActive || externalShadersActive;
        }
    }

    public record Confirmation(boolean accepted, ShaderState state) {
        public Confirmation {
            Objects.requireNonNull(state, "state");
        }
    }
}
