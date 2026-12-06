package dev.renderhud.deobfuscated.communication;

import com.google.gson.JsonObject;
import dev.lunarmodules.modules.soundchanger.SoundChanger;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.communication.mixin.SoundManagerAccess;
import dev.renderhud.deobfuscated.communication.mixin.SoundSystemAccess;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

final class SoundChangerBridge implements ModuleBridge {
    final SoundChanger model = new SoundChanger();
    private boolean initialized;
    private JsonObject pending = new JsonObject();
    private final Path path = CommunicationModules.directory().resolve(SoundChanger.FILE_NAME);
    private final SoundChanger.Filesystem files = new SoundChanger.Filesystem() {
        public boolean exists(Path p) { return Files.isRegularFile(p); }
        public void createFile(Path p) throws java.io.IOException { Files.createDirectories(p.getParent()); Files.createFile(p); }
        public String read(Path p) throws java.io.IOException { return Files.readString(p); }
        public void write(Path p, String text) throws java.io.IOException { Files.writeString(p, text); }
    };
    private final SoundChanger.Diagnostics diagnostics = (operation, error) -> CommunicationModules.LOG.warn(operation, error);
    public String id() { return "sound-changer"; }
    public String sourceId() { return SoundChanger.ID; }
    public Object settings() { return model; }
    public boolean enabled() { return model.enabled; }
    public void enabled(boolean value) { model.enabled = value; changed(); }
    public void changed() {
        if (!initialized) return;
        if (enabled()) model.onSoundReload(true, this::live);
        else model.entries().keySet().forEach(location -> live(location, 1));
    }
    public String limitations() { return "MISMATCH retained. Per-sound factors affect new/ticking/current sources. sound_settings.txt is separate. Disabled callbacks retain source runtime-volume behavior."; }
    void initialize() {
        var manager = CommunicationModules.CLIENT.getSoundManager();
        if (manager.getKeys().isEmpty()) return;
        if (!initialized && !enabled()) return;
        var main = Map.<String, Object>of("enabled", enabled());
        var mappings = new SoundChanger.MappingCache().get(true, () -> {
            try (var stream = managerResource()) { return new String(stream.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8); }
        }, diagnostics);
        model.initialize(manager.getKeys().stream().map(id -> SoundChanger.Location.parse(id.toString())).toList(), mappings);
        model.load(main, path, files, true, this::live, diagnostics); initialized = true;
        changed();
    }
    private java.io.InputStream managerResource() throws java.io.IOException {
        return CommunicationModules.CLIENT.getResourceManager().getResourceOrThrow(Identifier.of("lunar:sound_mod/sound_mappings.json")).getInputStream();
    }
    public void tick(MinecraftClient c) { if (!initialized && enabled()) initialize(); }
    float factor(SoundInstance sound) {
        if (!initialized || !enabled()) return 1;
        var entry = model.entries().get(SoundChanger.Location.parse(sound.getId().toString())); return entry == null ? 1 : entry.volume() * .01f;
    }
    void volume(SoundChanger.Location location, int value) { model.volume(location, value, true, this::live); }
    private void live(SoundChanger.Location location, float factor) {
        var manager = CommunicationModules.CLIENT.getSoundManager();
        var system = ((SoundManagerAccess)manager).communication$system();
        var access = (SoundSystemAccess)system;
        access.communication$sources().forEach((sound, source) -> {
            if (sound.getId().toString().equals(location.toString())) {
                // Entry callback runs before its stored volume changes; use this supplied factor.
                float volume = access.communication$baseVolume(sound.getVolume(), sound.getCategory()) * factor;
                source.run(nativeSource -> { nativeSource.setVolume(volume); CommunicationEvidence.liveVolume(sound, factor); });
            }
        });
    }
    public JsonObject save() {
        var main = new java.util.LinkedHashMap<String, Object>(); main.put("enabled", enabled());
        if (initialized) model.save(main, path, files, diagnostics);
        pending = CommunicationModules.json(main); return pending.deepCopy();
    }
    public void load(JsonObject data) { pending = data.deepCopy(); model.enabled = data.has("enabled") && data.get("enabled").getAsBoolean(); if (initialized) model.load(CommunicationModules.map(data), path, files, true, this::live, diagnostics); }
    public List<ModuleBridge.Action> actions() { return List.of(new ModuleBridge.Action("Per-sound volumes", () -> CommunicationModules.CLIENT.setScreen(screen(CommunicationModules.CLIENT.currentScreen)))); }
    Screen screen(Screen parent) {
        return new CommunicationScreen(parent, "Sound Changer") {
            String query = ""; int page;
            protected void init() {
                begin(); if (!initialized && enabled()) initialize();
                button("Module: " + enabled(), () -> { enabled(!enabled()); CommunicationModules.persist(SoundChangerBridge.this); clearAndInit(); });
                var search = field("Sound identifier", query);
                button("Search", () -> { query = search.getText(); page = 0; clearAndInit(); });
                if (initialized) {
                    var entries = model.entries().values().stream().filter(e -> !e.categories().isEmpty() && (e.location + " " + e.prettyName()).toLowerCase(java.util.Locale.ROOT).contains(query.toLowerCase(java.util.Locale.ROOT))).sorted(java.util.Comparator.comparing(e -> e.location.toString())).toList();
                    int pages = Math.max(1, (entries.size()+9)/10); page = Math.floorMod(page, pages);
                    button("Page " + (page+1) + "/" + pages, () -> { page++; clearAndInit(); });
                    for (var entry : entries.subList(page*10, Math.min(entries.size(), page*10+10))) {
                        var value = field(entry.location.toString(), Integer.toString(model.option(entry.location)));
                        button("Apply " + entry.location, () -> { volume(entry.location, Integer.parseInt(value.getText())); CommunicationModules.persist(SoundChangerBridge.this); notice = "Saved " + entry.location; });
                    }
                }
                if (!initialized) notice = "Enable the module to load the native sound registry and settings file";
                button("Open sound_settings.txt", () -> Util.getOperatingSystem().open(path.toFile())); done();
            }
        };
    }
}
