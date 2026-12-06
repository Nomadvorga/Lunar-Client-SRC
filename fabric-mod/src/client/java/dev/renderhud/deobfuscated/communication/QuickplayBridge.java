package dev.renderhud.deobfuscated.communication;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.lunarmodules.modules.quickplay.Quickplay;
import dev.renderhud.deobfuscated.ModuleBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.util.Identifier;
import java.nio.file.*;
import java.util.List;

final class QuickplayBridge implements ModuleBridge {
    private String failure;
    private Screen menuParent;
    private JsonObject retained = new JsonObject();
    final Quickplay model = new Quickplay(new Quickplay.Services() {
        public String read(String relative) throws Exception {
            Path local = CommunicationModules.directory().resolve(relative);
            if (Files.isRegularFile(local)) return Files.readString(local);
            try (var stream = CommunicationModules.CLIENT.getResourceManager().getResourceOrThrow(Identifier.of("lunar", relative)).getInputStream()) {
                return new String(stream.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8);
            }
        }
        public java.util.concurrent.Executor loader() { return Runnable::run; }
        public void failure(String operation, Exception error) { failure = "Missing or invalid hypixel/quickplay.json: " + error.getMessage(); CommunicationModules.LOG.warn(operation, error); }
        public void sendCommand(String command) { if (effective()) { CommunicationModules.CLIENT.setScreen(null); CommunicationModules.sendCommand(command); } else CommunicationModules.message("Quickplay requires the Hypixel server predicate and an enabled module"); }
        public void display(Quickplay.Menu menu) { CommunicationModules.CLIENT.setScreen(new MenuScreen(menuParent, menu)); }
        public String translate(String key) { return key; }
    });
    public String id() { return "quickplay"; }
    public String sourceId() { return Quickplay.ID; }
    public Object settings() { return model; }
    public boolean enabled() { return model.enabled; }
    public void enabled(boolean value) { model.enabled = value; model.onEffectiveEnabled(effective()); }
    private boolean effective() { return enabled() && CommunicationModules.server().hypixel(); }
    public String limitations() { return "Native game/mode/favorite/keybind screens and commands. Requires hypixel/quickplay.json resource or explicit local catalog. Hostname fallback is not Apollo brand proof; serverContext can supply the original predicate. Native widget styling differs."; }
    public JsonObject save() {
        JsonObject data = retained.deepCopy();
        JsonParser.parseString(model.save()).getAsJsonObject().entrySet().forEach(e -> data.add(e.getKey(), e.getValue()));
        data.add("qpFavorites", CommunicationModules.GSON.toJsonTree(model.favorites)); data.addProperty("enabled", enabled());
        data.add("uiBinding", dev.renderhud.deobfuscated.PortableSettings.save(model.quickplayUIKeybind)); return data;
    }
    public void load(JsonObject data) { retained = data.deepCopy(); model.load(data.toString()); model.enabled = data.has("enabled") && data.get("enabled").getAsBoolean(); if (data.has("uiBinding")) dev.renderhud.deobfuscated.PortableSettings.load(model.quickplayUIKeybind, data.getAsJsonObject("uiBinding")); }
    public void tick(MinecraftClient c) { model.onEffectiveEnabled(effective()); }
    void key(String key, int modifiers) {
        menuParent = CommunicationModules.CLIENT.currentScreen;
        if (model.games() == null || model.games().isEmpty()) {
            var b = model.quickplayUIKeybind;
            if (effective() && menuParent == null && CommunicationModules.CLIENT.getOverlay() == null && b.value.equals(key)
                    && (!b.shift || (modifiers & 1) != 0) && (!b.control || (modifiers & 2) != 0) && (!b.alt || (modifiers & 4) != 0))
                CommunicationModules.CLIENT.setScreen(screen(menuParent));
            return;
        }
        model.key(key, modifiers, effective(), menuParent != null, CommunicationModules.CLIENT.getOverlay() != null);
    }
    public List<ModuleBridge.Action> actions() { return List.of(new ModuleBridge.Action("Open Quickplay", () -> CommunicationModules.CLIENT.setScreen(screen(CommunicationModules.CLIENT.currentScreen)))); }
    Screen screen(Screen parent) {
        menuParent = parent;
        return new CommunicationScreen(parent, "Quickplay") {
            protected void init() {
                begin(); button("Module: " + enabled(), () -> { enabled(!enabled()); CommunicationModules.persist(QuickplayBridge.this); clearAndInit(); });
                button("Load once / open game catalog", () -> { model.onEffectiveEnabled(true); if (model.games() == null || model.games().isEmpty()) notice = failure == null ? "No games in the supplied catalog" : failure + " (restart after replacing the file)"; else client.setScreen(new MenuScreen(this, model.root())); });
                button("UI binding: " + model.quickplayUIKeybind.name(), () -> client.setScreen(bindingScreen(this, model.quickplayUIKeybind)));
                notice = "Commands require Hypixel; catalog file: communication/hypixel/quickplay.json"; done();
            }
        };
    }
    private Screen bindingScreen(Screen parent, Quickplay.Binding target) {
        return new BindingScreen(parent, this, b -> { target.value = b.value(); target.alt = b.alt(); target.shift = b.shift(); target.control = b.control(); });
    }
    private final class MenuScreen extends CommunicationScreen {
        private final Quickplay.Menu menu;
        MenuScreen(Screen parent, Quickplay.Menu menu) { super(parent, "Quickplay " + menu.kind); this.menu = menu; }
        protected void init() {
            begin(); menu.init(width, height);
            if (menu.loading) notice = failure == null ? "Game catalog unavailable" : failure;
            else if (menu.kind == Quickplay.Kind.OPTIONS) {
                button("Favorite: " + model.favorites.contains(menu.game.key), () -> { menu.favorite(!model.favorites.contains(menu.game.key)); CommunicationModules.persist(QuickplayBridge.this); clearAndInit(); });
                button("Game binding: " + model.binding(menu.game).name(), () -> client.setScreen(bindingScreen(this, model.binding(menu.game))));
            } else for (var option : menu.buttons) {
                button(option.label, () -> option.click(0));
                if (option.game != null) button("Options: " + option.label, () -> client.setScreen(new MenuScreen(this, model.options(menu, option.game))));
            }
            done();
        }
        public void close() { CommunicationModules.persist(QuickplayBridge.this); super.close(); }
    }
}
