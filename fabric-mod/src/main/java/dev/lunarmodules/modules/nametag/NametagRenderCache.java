package dev.lunarmodules.modules.nametag;

import java.util.Objects;

/** Full recovered C_02946 lifecycle; actual cache allocation/rendering is a required native service. */
public final class NametagRenderCache implements AutoCloseable {
    @FunctionalInterface public interface NativeCache { void free(); }
    private final Nametag<?> nametag;
    private final NativeCache cache;
    private final boolean active;
    private boolean set, unicode, shadow, externalOption;
    private float opacity;
    public NametagRenderCache(int sourceVersion, Nametag<?> nametag, NativeCache cache) {
        this.nametag = Objects.requireNonNull(nametag);
        active = sourceVersion == 1;
        this.cache = active ? Objects.requireNonNull(cache, "C_00142.m_00736 native cache is required for version index 1") : null;
    }
    public boolean active() { return active; }
    /** First C_04508 tick initializes snapshots; subsequent changes free once per tick. */
    public void onTick(boolean unicode, boolean sourceFullOpacityPredicate, boolean externalOption) {
        if (!active) return;
        boolean changed = false;
        boolean previousUnicode = this.unicode;
        this.unicode = unicode;
        changed |= previousUnicode != this.unicode;
        boolean previousShadow = shadow;
        shadow = nametag.isEnabled() && nametag.settings().nametagShadow;
        changed |= previousShadow != shadow;
        float previousOpacity = opacity;
        opacity = nametag.backgroundOpacity(sourceFullOpacityPredicate);
        changed |= previousOpacity != opacity;
        boolean previousExternal = this.externalOption;
        this.externalOption = externalOption;
        changed |= previousExternal != this.externalOption;
        if (!set) set = true;
        else if (changed) cache.free();
    }
    public void onResourceReload() { if (active) cache.free(); }
    public void onDisable() { if (active) cache.free(); }
    /** Source close() is intentionally empty; onDisable/reload own invalidation. */
    @Override public void close() {}
}
