package dev.lunarmodules.core;

/** Static HUD dispatch predicates from C_04309.m_24294; providers own actual game state. */
public final class HudRenderGate {
    public record Frame(boolean f3DisplayEnabled, boolean debugShown, boolean showHudInDebug,
                        boolean shiftTabShown, boolean showHudInShiftTab,
                        boolean previewContext, boolean overlayHidesHud,
                        boolean rewindRestrictsHud, boolean phaseFiltering, boolean ordinaryPhase) {}

    private HudRenderGate() {}

    public static boolean frameAllowed(Frame frame) {
        boolean debugBlocks = frame.debugShown() && !frame.showHudInDebug();
        return (frame.f3DisplayEnabled() || !debugBlocks)
                && (!frame.shiftTabShown() || frame.showHudInShiftTab())
                && (!frame.overlayHidesHud() || frame.previewContext());
    }

    public static boolean moduleAllowed(Frame frame, boolean enabled, boolean f3DisplayModule,
                                         boolean rewindOptIn) {
        return frameAllowed(frame) && enabled
                && (!frame.f3DisplayEnabled() || !frame.debugShown() || frame.showHudInDebug() || f3DisplayModule)
                && (!frame.rewindRestrictsHud() || rewindOptIn);
    }

    /** Source compares the event phase to m_15269 only when m_24695 requests filtering. */
    public static boolean rendererAllowed(Frame frame, boolean rendererOrdinaryPhase, boolean valueValid) {
        return valueValid && (!frame.phaseFiltering() || frame.ordinaryPhase() == rendererOrdinaryPhase);
    }
}
