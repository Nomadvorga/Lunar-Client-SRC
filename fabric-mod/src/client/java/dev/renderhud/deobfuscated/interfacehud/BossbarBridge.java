package dev.renderhud.deobfuscated.interfacehud;

import dev.lunarmodules.modules.bossbar.Bossbar;
import dev.renderhud.deobfuscated.interfacehud.mixin.BossBarHudAccess;
import dev.renderhud.deobfuscated.interfacehud.mixin.ClientBossBarAccess;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.BossBarHud;

import java.util.Optional;

public final class BossbarBridge extends HudBridge {
    private final Bossbar.Settings settings = new Bossbar.Settings(28);
    private final Bossbar module = new Bossbar(settings);
    BossbarBridge() { super("bossbar", Bossbar.ID); }
    @Override public Object settings() { return settings; }
    @Override public boolean enabled() { return settings.enabled; }
    @Override public void enabled(boolean value) { settings.enabled = value; }
    @Override public void changed() { settings.scale = scale(settings.scale, .5f, 1.5f); }
    @Override public String limitations() { return "Live native bosses/progress/style. Original replay bridge and pixel equivalence are unverified."; }
    public boolean render(BossBarHud hud, DrawContext context) {
        if (!InterfaceHudModules.installed() || !enabled()) return false;
        var client = MinecraftClient.getInstance();
        var bosses = ((BossBarHudAccess)hud).interfacehud$bosses();
        var values = bosses.values().stream().map(boss -> {
            ClientBossBarAccess access = (ClientBossBarAccess)boss;
            return new Bossbar.Boss(boss.getUuid().toString(), Optional.of(new NativeHudText(boss.getName())), -1,
                    new Bossbar.BarState(boss.getPercent(), access.interfacehud$healthLatest(), access.interfacehud$timeHealthSet(), boss.getColor().name(), boss.getStyle().name()));
        }).toList();
        var input = new Bossbar.Input(values, 28, new Bossbar.ReplayGate(false, false, false, false), -1, 1);
        try (var canvas = new InterfaceCanvas(context, bosses)) {
            if (!settings.useMinecraftGUIScale) canvas.physicalCoordinates();
            int width = settings.useMinecraftGUIScale ? context.getScaledWindowWidth() : client.getWindow().getFramebufferWidth();
            int height = settings.useMinecraftGUIScale ? context.getScaledWindowHeight() : client.getWindow().getFramebufferHeight();
            module.render(canvas, () -> input, false, width, height, Bossbar.STATIC_COLORS);
            if (!module.selected().isEmpty()) InterfaceHudEvidence.bossbarPainted();
        }
        // The source cancels even if both paint options are false, or no bosses were selected.
        final boolean[] cancelled = {false}; module.interceptVanilla(value -> cancelled[0] = value); return cancelled[0];
    }
}
