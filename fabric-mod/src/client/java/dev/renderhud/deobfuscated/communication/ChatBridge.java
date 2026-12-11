package dev.renderhud.deobfuscated.communication;

import com.google.gson.JsonObject;
import dev.lunarmodules.modules.chat.*;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.communication.mixin.ChatHudAccess;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.sound.SoundEvent;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import java.io.File;
import java.nio.file.Files;
import java.util.*;
import java.util.concurrent.*;

final class ChatBridge implements ModuleBridge {
    private final NativeImagePreview imageServices = new NativeImagePreview();
    private final Map<Text, Integer> ids = new IdentityHashMap<>();
    private int nextId;
    private Text previousMessage;
    private final Chat.FilterStore files = new Chat.FilterStore() {
        public boolean exists(File file) { return file.isFile(); }
        public boolean createFile(File file) throws java.io.IOException { Files.createDirectories(file.toPath().getParent()); return file.createNewFile(); }
        public List<String> readAllLines(File file) throws java.io.IOException { return Files.readAllLines(file.toPath()); }
    };
    final Chat model = new Chat(System::currentTimeMillis, java.time.Clock.systemDefaultZone(), new Chat.Content() {
        public String nativeTranslatedText(ChatComponent c) { return NativeText.chat(c).getString(); }
        public String compactDebug(ChatComponent c) { return c.toString(); }
    }, new Chat.Effects() {
        public void sound(String resource) { play(resource); }
        public void clipboard(String text) { if (!CommunicationModules.smoke()) CommunicationModules.CLIENT.keyboard.setClipboard(text); }
        public void copiedToast(String key, String preview) { CommunicationModules.message("Copied: " + preview); }
        public boolean openFilterFile(File file) { Util.getOperatingSystem().open(file); return true; }
        public void filterReloaded(String text) { CommunicationModules.message(text); }
        public void deleteHistoryMessage(int id, boolean apollo) { delete(id); }
        public ChatComponent historyMessage(int id) {
            return access().communication$messages().stream().filter(line -> Objects.equals(ids.get(line.content()), id)).findFirst().map(line -> NativeText.chat(line.content())).orElse(null);
        }
        public void error(Exception error, String context) { CommunicationModules.LOG.warn(context, error); }
        public void rebuildAliasOptions() {} public void refreshAliasScreen() {}
        public List<CommandAliases.Panel> visibleAliasPanels() { return List.of(); }
    }, new Chat.FilterCatalog(List.of(), null, List.of(), null), imageServices);
    public String id() { return "chat"; }
    public String sourceId() { return Chat.ID; }
    public Object settings() { return model.settings; }
    public boolean enabled() { return model.enabled; }
    public void enabled(boolean value) { model.enabled = value; }
    public String limitations() { return "MISMATCH retained. Native history/filter/timestamps/stacking/copy/aliases/visibility and recovered hover-image policy with native texture upload. HTTPS transport has 5 s deadlines, an 8 MiB/16 MP limit and rejects redirects. Built-in profanity lists and original version smooth/layout/input compositor remain unresolved. Vanilla network length limits remain."; }
    private ChatHudAccess access() { return (ChatHudAccess)CommunicationModules.CLIENT.inGameHud.getChatHud(); }
    private File root() { return CommunicationModules.directory().toFile(); }
    public JsonObject save() { return CommunicationModules.json(model.save()); }
    public void load(JsonObject data) { var values = CommunicationModules.map(data); values.put("version", 26); model.load(values, root(), "default", files); }
    public void changed() {
        for (String key : ChatSettings.RANGES.keySet()) {
            try { model.settings.setNumber(key, ((Number)ChatSettings.class.getField(key).get(model.settings)).doubleValue()); }
            catch (ReflectiveOperationException e) { throw new IllegalStateException(e); }
        }
        model.optionsChanged();
    }
    Text incoming(Text text) {
        var c = CommunicationModules.CLIENT;
        if (c.player == null) return text;
        var event = new Chat.Event(NativeText.chat(text), text.getString(), text.getString(), ++nextId);
        model.incoming(event, new Chat.IncomingContext(true, CommunicationModules.server().hypixel(), false,
                c.getSession().getUsername(), CommunicationModules.nick.model.lastKnownNick(), false));
        if (event.cancelled) return null;
        if (event.replacePrevious && previousMessage != null) deleteLine(previousMessage);
        Text transformed = CommunicationModules.nick.text(event.changed ? NativeText.chat(event.component) : text);
        ids.put(transformed, event.lunarId); previousMessage = transformed; return transformed;
    }
    private void delete(int id) {
        var matching = access().communication$messages().stream().filter(line -> Objects.equals(ids.get(line.content()), id)).findFirst();
        matching.ifPresent(line -> deleteLine(line.content()));
    }
    private void deleteLine(Text text) {
        access().communication$messages().removeIf(line -> line.content() == text); ids.remove(text); access().communication$refresh();
    }
    void prune() {
        var contents = Collections.newSetFromMap(new IdentityHashMap<Text, Boolean>());
        access().communication$messages().forEach(line -> contents.add(line.content())); ids.keySet().removeIf(key -> !contents.contains(key));
    }
    String outgoing(String message, boolean command) {
        if (command) return model.outgoingAlias("/" + message, false, CommunicationModules.CLIENT.player != null).substring(1);
        var event = new Chat.Event(NativeText.chat(Text.literal(message)), message, message, -1);
        model.outgoingFilter(event, CommunicationModules.CLIENT.player != null, CommunicationModules.CLIENT.getSession().getUsername());
        return event.cancelled ? null : NativeText.chat(event.component).getString();
    }
    void hover(double x, double y) {
        var a = access(); int index = a.communication$index(a.communication$x(x), a.communication$y(y)); int entry = -1;
        if (index >= 0) for (int i = 0; i <= index && i < a.communication$visible().size(); i++) if (a.communication$visible().get(i).endOfEntry()) entry++;
        var lines = a.communication$messages();
        Text hovered = entry >= 0 && entry < lines.size() ? lines.get(entry).content() : null;
        Chat.hoveredMessage(hovered == null ? -1 : ids.getOrDefault(hovered, -1));
        if (!enabled() || hovered == null || !model.settings.hoverImagePreview
                || !model.preview().hover(null, hovered.getString(), true)) resetPreview();
    }
    void renderPreview(net.minecraft.client.gui.DrawContext context, int x, int y) {
        if (!enabled() || !(CommunicationModules.CLIENT.currentScreen instanceof ChatScreen)) { resetPreview(); return; }
        try (var draw = new dev.renderhud.inventorypack.render.PortableDrawContext(context)) {
            draw.push();
            try {
                // The recovered modern pointer is bottom-origin; GLFW chat events are top-origin.
                model.preview().render(new HoverImagePreview.Frame(context.getScaledWindowWidth(), context.getScaledWindowHeight(),
                        new HoverImagePreview.Pointer(x, context.getScaledWindowHeight() - y), null, true,
                        Screen.hasShiftDown(), true), NativeImagePreview.canvas(draw));
            } finally { draw.pop(); }
        }
    }
    void resetPreview() { model.preview().reset(); imageServices.releaseTexture(); }
    boolean imageTextureLoaded() { return imageServices.textureLoaded(); }
    void key(String key) {
        var c = CommunicationModules.CLIENT;
        if (c.currentScreen instanceof ChatScreen) {
            model.preview().key(false, true, key);
            var binding = model.settings.copyChatBind; int modifiers = CommunicationModules.modifiers();
            boolean matches = key.equals(binding.value()) && (!binding.shift() || (modifiers & 1) != 0) && (!binding.control() || (modifiers & 2) != 0) && (!binding.alt() || (modifiers & 4) != 0);
            model.copy(matches, false, true);
        } else if (c.currentScreen == null && key.equals(model.settings.chatVisibilityKeybind)) model.visibilityKey();
    }
    boolean rightClick(int button) { return model.rightClick(button, true, CommunicationModules.CLIENT.currentScreen instanceof ChatScreen, false, true); }
    public void disconnected() { resetPreview(); model.worldChanged(); ids.clear(); nextId = 0; previousMessage = null; Chat.hoveredMessage(-1); NativeText.clear(); }
    public void close() { resetPreview(); model.preview().clearCache(); imageServices.close(); }
    static void play(String resource) { if (!CommunicationModules.smoke()) CommunicationModules.CLIENT.getSoundManager().play(PositionedSoundInstance.master(SoundEvent.of(Identifier.of(resource)), 1)); }
    public List<ModuleBridge.Action> actions() { return List.of(new ModuleBridge.Action("Chat actions / aliases", () -> CommunicationModules.CLIENT.setScreen(screen(CommunicationModules.CLIENT.currentScreen)))); }
    Screen screen(Screen parent) {
        return new CommunicationScreen(parent, "Chat actions") {
            int selected;
            protected void init() {
                begin(); button("Settings", () -> client.setScreen(new SettingsPage(this, ChatBridge.this, settings(), ChatBridge.this::changed)));
                button("Copy binding: " + model.settings.copyChatBind.value(), () -> client.setScreen(new BindingScreen(this, ChatBridge.this,
                        b -> model.settings.copyChatBind = new ChatSettings.Binding(b.value(), b.alt(), b.shift(), b.control()))));
                button("Visibility binding: " + model.settings.chatVisibilityKeybind, () -> client.setScreen(new BindingScreen(this, ChatBridge.this,
                        b -> model.settings.chatVisibilityKeybind = b.value())));
                button("Create / reload custom filter", () -> model.reloadFilterButton(root(), "default", files));
                button("Open custom filter", () -> { model.reloadFilter(root(), "default", files); model.openFilter(root(), "default"); });
                button("Command aliases: " + model.aliases.enabled, () -> { model.aliases.enabled = !model.aliases.enabled; CommunicationModules.persist(ChatBridge.this); clearAndInit(); });
                button("Add alias", () -> { model.aliases.add(); selected = model.aliases.aliases().size()-1; CommunicationModules.persist(ChatBridge.this); clearAndInit(); });
                if (!model.aliases.aliases().isEmpty()) {
                    selected = Math.floorMod(selected, model.aliases.aliases().size()); var alias = model.aliases.aliases().get(selected);
                    button("Alias " + (selected+1) + " · next", () -> { selected++; clearAndInit(); });
                    button("Edit alias fields", () -> client.setScreen(new SettingsPage(this, ChatBridge.this, alias, () -> {})));
                    button("Remove alias", () -> { model.aliases.remove(alias); CommunicationModules.persist(ChatBridge.this); clearAndInit(); });
                }
                notice = "Image previews: hover a supported HTTPS link; Ctrl cycles links, Shift expands"; done();
            }
        };
    }
}
