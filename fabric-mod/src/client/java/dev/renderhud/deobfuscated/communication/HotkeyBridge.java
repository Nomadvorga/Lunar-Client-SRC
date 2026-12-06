package dev.renderhud.deobfuscated.communication;

import com.google.gson.JsonObject;
import dev.lunarmodules.modules.autotexthotkey.AutoTextHotkey;
import dev.renderhud.deobfuscated.ModuleBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;

import java.util.List;

final class HotkeyBridge implements ModuleBridge {
    final AutoTextHotkey model = new AutoTextHotkey(System::currentTimeMillis, new AutoTextHotkey.BindingRegistry() {
        public void register(AutoTextHotkey.Entry entry) {} // One native dispatcher iterates the live model entries.
        public void unregister(AutoTextHotkey.Entry entry) {}
    }, new AutoTextHotkey.Ui() {
        public void refresh(List<AutoTextHotkey.Entry> entries, boolean preserve, String removed) {}
        public void resetMinimumRow(String id) {}
        public void blockedPopup(String key) { CommunicationModules.message("Hotkey blocked by server policy"); }
        public void optionError(String id, Exception error) { CommunicationModules.LOG.warn("Invalid hotkey {}", id, error); }
    });
    public String id() { return "auto-text-hotkey"; }
    public String sourceId() { return AutoTextHotkey.ID; }
    public Object settings() { return model; }
    public boolean enabled() { return model.enabled; }
    public void enabled(boolean value) { model.enabled = value; }
    public String limitations() { return "Native keyboard/mouse bindings and chat/command dispatch. Apollo restrictions require the serverContext provider. Commands are suppressed during smoke."; }
    public JsonObject save() { return CommunicationModules.json(model.save()); }
    public void load(JsonObject data) { var map = CommunicationModules.map(data); map.put("version", 26); model.load(map); }
    private AutoTextHotkey.Game game() {
        var c = CommunicationModules.CLIENT; var p = c.player;
        return new AutoTextHotkey.Game(p != null, p != null && p.isUsingItem(), p != null && p.isBlocking(), c.currentScreen != null || c.getOverlay() != null);
    }
    public void tick(MinecraftClient c) { model.tick(game()); }
    void key(String key, boolean down) {
        key(key, down, new AutoTextHotkey.Sender() {
            public void command(String withSlash) { CommunicationModules.sendCommand(withSlash); }
            public void chat(String text) {
                var network = CommunicationModules.CLIENT.getNetworkHandler();
                if (!CommunicationModules.networkSuppressed() && network != null) network.sendChatMessage(text);
            }
        });
    }
    void key(String key, boolean down, AutoTextHotkey.Sender sender) {
        var context = CommunicationModules.server();
        model.keyEvent(key, down, new AutoTextHotkey.Keys(down, CommunicationModules.down(340), CommunicationModules.controlDown(), CommunicationModules.down(342)),
                game(), new AutoTextHotkey.ServerPolicy(context.blockHotkeyChat(), context.blockedHotkeyPrefixes()), sender);
    }
    public List<ModuleBridge.Action> actions() { return List.of(new ModuleBridge.Action("Edit hotkeys", () -> CommunicationModules.CLIENT.setScreen(screen(CommunicationModules.CLIENT.currentScreen)))); }
    Screen screen(Screen parent) {
        return new CommunicationScreen(parent, "Auto Text Hotkeys") {
            int selected; boolean binding;
            protected void init() {
                begin(); binding = false;
                button("Module: " + enabled(), () -> { enabled(!enabled()); CommunicationModules.persist(HotkeyBridge.this); clearAndInit(); });
                selected = Math.floorMod(selected, model.entries().size()); var entry = model.entries().get(selected);
                button("Hotkey " + (selected + 1) + "/" + model.entries().size() + " · next", () -> { selected++; clearAndInit(); });
                var value = field("Chat or /command", entry.text);
                button("Save text", () -> { entry.text = value.getText(); CommunicationModules.persist(HotkeyBridge.this); notice = "Saved"; });
                button("Bind: " + entry.binding + " · click then press a key", () -> { binding = true; notice = "Press a key or mouse button; Escape clears"; });
                button("Add hotkey", () -> { if (model.add()) selected = model.entries().size() - 1; clearAndInit(); CommunicationModules.persist(HotkeyBridge.this); });
                button("Remove / reset selected", () -> { model.remove(entry.id()); CommunicationModules.persist(HotkeyBridge.this); clearAndInit(); });
                done();
            }
            private void assign(String key, int modifiers) {
                model.entries().get(selected).binding = new AutoTextHotkey.Binding(key, (modifiers & 4) != 0, (modifiers & 1) != 0, (modifiers & 2) != 0);
                binding = false; CommunicationModules.persist(HotkeyBridge.this); clearAndInit();
            }
            public boolean keyPressed(int key, int scan, int modifiers) {
                if (binding) { assign(key == 256 ? "KEY_NONE" : CommunicationModules.key(key), key == 256 ? 0 : CommunicationModules.bindingModifiers(modifiers)); return true; }
                return super.keyPressed(key, scan, modifiers);
            }
            public boolean mouseClicked(double x, double y, int button) {
                if (binding) { assign("KEY_MOUSE" + (button + 1), CommunicationModules.modifiers()); return true; }
                return super.mouseClicked(x, y, button);
            }
        };
    }
}
