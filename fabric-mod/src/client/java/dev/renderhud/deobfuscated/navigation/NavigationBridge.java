package dev.renderhud.deobfuscated.navigation;

import dev.renderhud.deobfuscated.ModuleBridge;

abstract class NavigationBridge implements ModuleBridge {
    private final String id;
    private final String source;
    NavigationBridge(String id, String source) { this.id = id; this.source = source; }
    @Override public final String id() { return id; }
    @Override public final String sourceId() { return source; }
    @Override public java.util.List<Action> actions() {
        return java.util.List.of(new Action("Open navigation", () -> NavigationModules.open(net.minecraft.client.MinecraftClient.getInstance().currentScreen)));
    }
}
