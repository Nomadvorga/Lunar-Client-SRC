package dev.renderhud.deobfuscated.interfacehud;

import dev.renderhud.deobfuscated.PortableModuleRegistry;

/** Startup is owned by the coordinator: call once before client tick/render dispatch. */
public final class InterfaceHudModules {
    private static boolean installed;
    private static final BossbarBridge BOSSBAR = new BossbarBridge();
    private static final ScoreboardBridge SCOREBOARD = new ScoreboardBridge();
    private static final TabBridge TAB = new TabBridge();
    private static final TitlesBridge TITLES = new TitlesBridge();
    private static final NametagBridge NAMETAG = new NametagBridge();
    private static final TierTaggerBridge TIERS = new TierTaggerBridge();
    private InterfaceHudModules() {}
    public static void install() {
        if (installed) return;
        var registry = PortableModuleRegistry.instance();
        for (var bridge : java.util.List.of(BOSSBAR, SCOREBOARD, TAB, TITLES, NAMETAG, TIERS)) registry.register(bridge);
        net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.CLIENT_STOPPING.register(client -> TIERS.close());
        InterfaceHudEvidence.install();
        installed = true;
    }
    public static boolean installed() { return installed; }
    public static BossbarBridge bossbar() { return BOSSBAR; }
    public static ScoreboardBridge scoreboard() { return SCOREBOARD; }
    public static TabBridge tab() { return TAB; }
    public static TitlesBridge titles() { return TITLES; }
    public static NametagBridge nametag() { return NAMETAG; }
    public static TierTaggerBridge tiers() { return TIERS; }
}
