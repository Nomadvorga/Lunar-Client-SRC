package dev.renderhud.deobfuscated.interfacehud;

import com.google.gson.JsonObject;
import dev.lunarmodules.modules.tab.Tab;
import dev.lunarmodules.modules.totemcounter.TotemCounterModule;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.renderhud.deobfuscated.PortableSettings;
import dev.renderhud.deobfuscated.hud.AdditionalHudModules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public final class TabBridge extends HudBridge {
    private final Tab.Settings settings = new Tab.Settings();
    private final Tab module = new Tab(settings);
    TabBridge() { super("tab", Tab.ID); }
    @Override public Object settings() { return settings; }
    @Override public boolean enabled() { return settings.enabled; }
    @Override public void enabled(boolean value) { settings.enabled = value; if (!value) module.keyReleased(false); }
    @Override public void disconnected() { module.keyReleased(false); }
    @Override public String limitations() { return "Uses Minecraft 1.21.4 list compositor and hearts. Original compositor, NPC/Skyblock predicates, pingRow layout and Lunar cosmetics service are absent. Numeric ping uses vanilla icon space; full-list pixel parity is unverified."; }
    @Override public JsonObject save() { var json = PortableSettings.save(settings); json.addProperty("tabKeybind", settings.tabKeybind.id()); return json; }
    @Override public void load(JsonObject json) {
        var fields = json.deepCopy(); fields.remove("tabKeybind"); PortableSettings.load(settings, fields);
        if (json.has("tabKeybind")) settings.tabKeybind = new Tab.Key(json.get("tabKeybind").getAsString());
    }
    @Override public List<Action> actions() {
        return List.of(new Action("Bind player list", () -> {
            var client = MinecraftClient.getInstance(); client.setScreen(new BindingScreen(client.currentScreen, (id, modifiers) -> {
                settings.tabKeybind = new Tab.Key(id); module.keyReleased(false); PortableModuleRegistry.instance().save(this);
            }));
        }), new Action("Close toggled player list", () -> module.keyReleased(false)));
    }
    void input(int key, int scan, int action, boolean mouse) {
        if (!enabled() || !NativeBindings.matches(settings.tabKeybind.id(), key, scan, mouse)) return;
        if (action == GLFW.GLFW_PRESS) {
            // Native host maps the source timestamp-zero request to a forced release on second toggle press.
            module.keyPressed(MinecraftClient.getInstance().currentScreen != null, timestamp -> module.keyReleased(false));
        } else if (action == GLFW.GLFW_RELEASE) module.keyReleased(true);
    }
    public boolean keyState(boolean vanilla) { return module.playerListKeyState(vanilla); }
    public void nativeRenderCompleted() { InterfaceHudEvidence.tabPainted(); }
    public void nativeNamePainted(Text text) { InterfaceHudEvidence.tabNamePainted(text); }
    public Text playerName(PlayerListEntry entry, Text original) {
        var client = MinecraftClient.getInstance();
        Text result = original;
        if (enabled() && settings.highlightOwnName && client.player != null && entry.getProfile().getId().equals(client.player.getUuid()))
            result = NativeHudText.replaceColor(result, Pattern.compile(entry.getProfile().getName(), Pattern.LITERAL), () -> settings.nameColor & 0xffffff);
        var event = new TotemCounterModule.TabEvent(entry.getProfile().getId(), new NativeHudText(result));
        AdditionalHudModules.totems().decorateTab(event, client.player == null ? null : client.player.getUuid());
        return event.changed ? NativeHudText.unwrap(event.component) : result;
    }
    public List<PlayerListEntry> entries(List<PlayerListEntry> original) {
        var player = MinecraftClient.getInstance().player;
        if (!module.moveSelfToTop() || player == null) return original;
        var result = new ArrayList<>(original);
        for (int i = 0; i < result.size(); i++) if (result.get(i).getProfile().getId().equals(player.getUuid())) { result.add(0, result.remove(i)); break; }
        return result;
    }
    public Text header(Text original) { return enabled() && settings.disableHeader ? null : original; }
    public Text footer(Text original) { return enabled() && settings.disableFooter ? null : original; }
    public boolean nameShadow() { return !enabled() || settings.nameShadow; }
    public boolean displayHeads() { return !enabled() || settings.displayPlayerHead; }
    public int paneColor(int original, int pane) {
        if (!enabled()) return original;
        return switch (pane) { case 0 -> settings.headerColor; case 1 -> settings.backgroundColor; case 2 -> settings.rowsColor; default -> settings.footerColor; };
    }
    public boolean latency(DrawContext context, int width, int x, int y, PlayerListEntry entry) {
        // Preserve m_16047's gates outside enabled; unknown Skyblock predicate is false.
        if (module.hidePing(entry.getLatency(), false)) return true;
        try (var canvas = new InterfaceCanvas(context)) { return module.renderPing(canvas, entry.getLatency(), x + width - 1, y, Tab.STATIC_COLORS); }
    }
}
