package dev.renderhud.deobfuscated.interfacehud;

import dev.lunarmodules.modules.titles.TitlesModule;
import dev.renderhud.deobfuscated.interfacehud.mixin.InGameHudAccess;
import dev.renderhud.deobfuscated.serverfeatures.ServerFeatureModules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.text.Text;

import java.time.Duration;
import java.util.List;

public final class TitlesBridge extends HudBridge {
    private final TitlesModule.Settings settings = new TitlesModule.Settings();
    private final TitlesModule module = new TitlesModule(settings);
    private float nativeScale = 1;
    private final TitlesModule.GuiService gui = new TitlesModule.GuiService() {
        @Override public TitlesModule.GuiState snapshot() {
            InGameHudAccess hud = (InGameHudAccess)MinecraftClient.getInstance().inGameHud;
            Text nativeTitle = hud.interfacehud$title(), subtitle = hud.interfacehud$subtitle();
            if (nativeTitle == null) return new TitlesModule.GuiState(null, hud.interfacehud$titleTimer(), nativeScale);
            var times = new TitlesModule.Times(ticks(hud.interfacehud$fadeIn()), ticks(hud.interfacehud$stay()), ticks(hud.interfacehud$fadeOut()));
            // The recovered painter cancels vanilla's draw calls, including their Bedwars hooks.
            var title = new TitlesModule.Title(new NativeHudText(ServerFeatureModules.titleText(nativeTitle, true)),
                    new NativeHudText(ServerFeatureModules.titleText(subtitle == null ? Text.empty() : subtitle, false)), times);
            return new TitlesModule.GuiState(title, hud.interfacehud$titleTimer(), nativeScale);
        }
        @Override public void display(TitlesModule.Component title, TitlesModule.Component subtitle, TitlesModule.Times times,
                                      float scale, float interpolationScale, float interpolationRate) {
            if (interpolationScale != scale || interpolationRate != 0)
                throw new UnsupportedOperationException("Original title interpolation bridge is absent; native static scale is supported");
            var hud = MinecraftClient.getInstance().inGameHud;
            if (times != null) hud.setTitleTicks(count(times.fadeIn()), count(times.stay()), count(times.fadeOut()));
            if (subtitle != null) hud.setSubtitle(NativeHudText.unwrap(subtitle));
            if (title != null) hud.setTitle(NativeHudText.unwrap(title));
            nativeScale = scale;
        }
        @Override public void clear() { MinecraftClient.getInstance().inGameHud.clearTitle(); nativeScale = 1; }
    };
    TitlesBridge() { super("titles", TitlesModule.ID); }
    public TitlesModule.GuiService gui() { return gui; }
    private static Duration ticks(int value) { return Duration.ofMillis((long)value * 50); }
    private static int count(Duration value) { return (int)(value.toMillis() / 50L); }
    @Override public Object settings() { return settings; }
    @Override public boolean enabled() { return settings.enabled; }
    @Override public void enabled(boolean value) { module.setEnabled(value); }
    @Override public void changed() { settings.scale = scale(settings.scale, .5f, 1.5f); module.refreshPreview(); }
    @Override public void disconnected() { module.acceptGuiState(new TitlesModule.GuiState(null, 0, 1)); nativeScale = 1; }
    @Override public String limitations() { return "Native title/subtitle/timers, server-feature Bedwars title colors and source fade painter. Original GUI scale interpolation, external replay visibility and the Bedwars title replacement gate remain unavailable."; }
    public boolean render(DrawContext context, RenderTickCounter counter) {
        if (!InterfaceHudModules.installed() || !module.replacesVanillaTitle(false)) return false;
        module.synchronize(gui);
        paint(context, counter.getTickDelta(false), false);
        return true;
    }
    private void paint(DrawContext context, float partialTick, boolean editor) {
        var client = MinecraftClient.getInstance();
        float width = settings.useMinecraftGUIScale ? context.getScaledWindowWidth() : client.getWindow().getFramebufferWidth();
        float height = settings.useMinecraftGUIScale ? context.getScaledWindowHeight() : client.getWindow().getFramebufferHeight();
        try (var canvas = new InterfaceCanvas(context)) {
            if (!settings.useMinecraftGUIScale) canvas.physicalCoordinates();
            canvas.scale(settings.scale, settings.scale, 1);
            var frame = new TitlesModule.Frame(editor, true, new TitlesModule.ReplayVisibility(false, false, false, false),
                    TitlesModule.DrawPath.LEGACY_COMPONENT, partialTick,
                    (width / settings.scale - module.width()) / 2 + module.x(),
                    (height / settings.scale - module.height()) / 2 + module.y(),
                    module.width(), module.height(), module.horizontal());
            var result = module.render(canvas, frame);
            if (!editor && result.painted()) InterfaceHudEvidence.titlePainted();
        }
    }
    @Override public List<Action> actions() {
        return List.of(new Action("Preview title (enable showInHudEditor)", () -> {
            var client = MinecraftClient.getInstance(); var parent = client.currentScreen;
            client.setScreen(new Screen(Text.literal("Title preview")) {
                @Override public void render(DrawContext context, int x, int y, float delta) { super.render(context, x, y, delta); paint(context, delta, true); }
                @Override public void close() { client.setScreen(parent); }
            });
        }));
    }
}
