package dev.renderhud.deobfuscated.communication;

import com.google.gson.JsonObject;
import dev.lunarmodules.modules.autotextactions.AutoTextActions;
import dev.renderhud.deobfuscated.ModuleBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.text.Text;

final class TextActionsBridge implements ModuleBridge {
    final AutoTextActions model = new AutoTextActions(new AutoTextActions.Effects() {
        public void pingSound(String resource) { ChatBridge.play(resource); }
        public void desktopInfo(String title, String original) {
            // Desktop notification transport is a separate native service, never silently substituted.
            CommunicationModules.message("Desktop notifications are unavailable: " + original);
        }
        public void ingameInfo(String title, String original) { CommunicationModules.message(title + ": " + original); }
        public void rebuildOptions() {} public void refreshScreen() {}
    });
    public String id() { return "auto-text-actions"; }
    public String sourceId() { return AutoTextActions.ID; }
    public Object settings() { return model; }
    public boolean enabled() { return model.enabled; }
    public void enabled(boolean value) { model.enabled = value; }
    public String limitations() { return "Matching, hide-message cancellation, local titles, ping and in-game notices. Desktop notifications unavailable. Actions never send chat."; }
    public JsonObject save() { return CommunicationModules.json(model.save()); }
    public void load(JsonObject values) { var map = CommunicationModules.map(values); map.put("version", 26); model.load(map); }
    boolean incoming(String original) {
        AutoTextActions.Message event = new AutoTextActions.Message(original);
        model.onChat(event, false, false, key -> key.equals("notificationTitle") ? "Auto Text" : key); return event.cancelled;
    }
    public void tick(MinecraftClient client) { model.tick(client.player != null); }
    public void render(MinecraftClient client, DrawContext draw, RenderTickCounter counter) {
        if (client.player == null || client.options.hudHidden) return;
        model.render(new AutoTextActions.Canvas() {
            public float textWidth(String s) { return client.textRenderer.getWidth(s); }
            public void clearNativeTitle() { client.inGameHud.setTitle(Text.empty()); }
            public void enableBlend() {} public void disableBlend() {}
            public void blendFunction(int a, int b, int c, int d) {}
            public void push() { draw.getMatrices().push(); } public void pop() { draw.getMatrices().pop(); }
            public void translate(double x, double y, double z) { draw.getMatrices().translate(x, y, z); }
            public void scale(float x, float y, float z) { draw.getMatrices().scale(x, y, z); }
            public void text(String s, float x, float y, int color, boolean shadow) { draw.drawText(client.textRenderer, s, (int)x, (int)y, color, shadow); CommunicationEvidence.titleRendered(s); }
        }, draw.getScaledWindowWidth(), draw.getScaledWindowHeight(), counter.getTickDelta(false));
    }
    public void disconnected() { model.tick(false); }
    Screen screen(Screen parent) {
        return new CommunicationScreen(parent, "Auto Text Actions") {
            int selected;
            protected void init() {
                begin();
                button("Module: " + (enabled() ? "ON" : "OFF"), () -> { enabled(!enabled()); CommunicationModules.persist(TextActionsBridge.this); clearAndInit(); });
                button("Add action", () -> { model.add(); selected = model.actions().size()-1; CommunicationModules.persist(TextActionsBridge.this); clearAndInit(); });
                if (!model.actions().isEmpty()) {
                    selected = Math.floorMod(selected, model.actions().size()); var action = model.actions().get(selected);
                    button("Action " + (selected+1) + "/" + model.actions().size() + " (next)", () -> { selected++; clearAndInit(); });
                    var trigger = field("Trigger", action.triggerKey); var title = field("Title", action.titleText);
                    button("Match: " + (action.regex ? "regex" : action.contains ? "contains" : "literal"), () -> {
                        if (action.regex) { action.regex=false; action.contains=false; } else if(action.contains) action.regex=true; else action.contains=true;
                        CommunicationModules.persist(TextActionsBridge.this); clearAndInit();
                    });
                    button("Hide: " + action.hideMessage + " · Title: " + action.showTitleAction, () -> {
                        action.hideMessage=!action.hideMessage; action.showTitleAction=!action.showTitleAction;
                        CommunicationModules.persist(TextActionsBridge.this); clearAndInit();
                    });
                    button("Save trigger/title", () -> { action.triggerKey=trigger.getText(); action.titleText=title.getText(); action.validate(); CommunicationModules.persist(TextActionsBridge.this); notice="Saved"; });
                    button("Remove action", () -> { model.remove(action); CommunicationModules.persist(TextActionsBridge.this); clearAndInit(); });
                    button("All action fields", () -> client.setScreen(new SettingsPage(this, TextActionsBridge.this, action, action::validate)));
                } done();
            }
        };
    }
    public java.util.List<ModuleBridge.Action> actions() { return java.util.List.of(new ModuleBridge.Action("Edit actions", () -> CommunicationModules.CLIENT.setScreen(screen(CommunicationModules.CLIENT.currentScreen)))); }
}
