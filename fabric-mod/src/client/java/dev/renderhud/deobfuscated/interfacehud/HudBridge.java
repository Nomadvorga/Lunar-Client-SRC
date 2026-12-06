package dev.renderhud.deobfuscated.interfacehud;

import dev.renderhud.deobfuscated.ModuleBridge;

abstract class HudBridge implements ModuleBridge {
    private final String id, sourceId;
    HudBridge(String id, String sourceId) { this.id = id; this.sourceId = sourceId; }
    @Override public final String id() { return id; }
    @Override public final String sourceId() { return sourceId; }
    static float scale(float value, float min, float max) {
        if (!Float.isFinite(value)) throw new IllegalArgumentException("Finite scale required");
        return Math.max(min, Math.min(max, value));
    }
}
