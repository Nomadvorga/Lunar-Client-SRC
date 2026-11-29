package dev.renderhud.modules.timechanger;

/**
 * Narrow parent-supplied render-local hook.  An implementation must override
 * only the render value and restore it; it must not call world time setters or
 * send a packet.  No implementation is registered by this isolated adapter.
 */
public interface TimeChangerRenderHook {
    void applyRenderTime(long ticks);

    void restoreRenderTime();
}
