package dev.renderhud.deobfuscated.interfacehud;

import com.google.gson.JsonObject;
import dev.lunarmodules.core.HudColor;
import dev.lunarmodules.modules.nametag.Nametag;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.renderhud.deobfuscated.PortableSettings;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.IdentityHashMap;
import java.util.List;
import java.util.UUID;

public final class NametagBridge extends HudBridge {
    public static final class Options {
        public boolean enabled = true;
        public final Nametag.Settings policy = new Nametag.Settings();
        public int ownNametagColor = -1;
    }
    private final Options options = new Options();
    private final Nametag<Text> module = new Nametag<>(options.policy, NativeHudText::replaceColor);
    private final IdentityHashMap<Entity, NativeEntity> identities = new IdentityHashMap<>();
    private Object world;
    NametagBridge() { super("nametag", Nametag.ID); }
    @Override public Object settings() { return options; }
    @Override public boolean enabled() { return options.enabled; }
    @Override public void enabled(boolean value) { options.enabled = value; module.setEnabled(value); }
    @Override public void changed() {
        module.setEnabled(options.enabled); options.policy.setNametagBackgroundOpacity(options.policy.nametagBackgroundOpacity);
        options.policy.ownNametagColor = HudColor.constant(options.ownNametagColor); module.onNameCacheResetEvent();
    }
    @Override public void tick(MinecraftClient client) {
        identities.clear(); // Render-frame identities must not retain despawned entities for an entire connection.
        if (world != client.world) { identities.clear(); module.onNameCacheResetEvent(); world = client.world; }
    }
    @Override public void disconnected() { identities.clear(); module.onNameCacheResetEvent(); world = null; }
    @Override public String limitations() { return "Source primary name-event policy applied to labels vanilla emits. Original cache/compositor and opacity predicate are absent; native GameOptions opacity is multiplied by the setting. Own-name replacement handles literal nodes and preserves other native content."; }
    private NativeEntity entity(Entity entity) { return entity == null ? null : identities.computeIfAbsent(entity, NativeEntity::new); }
    private final class NativeEntity implements Nametag.Entity {
        private final Entity value;
        private NativeEntity(Entity value) { this.value = value; }
        @Override public boolean isNamePlayer() { return value instanceof PlayerEntity; }
        @Override public UUID uniqueId() { return value.getUuid(); }
        @Override public String name() { return value.getName().getString(); }
        @Override public Nametag.Entity vehicle() { return entity(value.getVehicle()); }
    }
    Nametag.NameEvent<Text> apply(Entity entity, double x, double y, double z, List<Text> lines, Text main) {
        var client = MinecraftClient.getInstance();
        var event = new Nametag.NameEvent<Text>(entity(entity), x, y, z, lines, main);
        module.onNameEvent(event, entity(client.player), client.options.hudHidden); return event;
    }
    public boolean shouldRender(Entity entity) { return module.shouldRender(entity(entity), MinecraftClient.getInstance().options.hudHidden); }
    record Visibility(boolean allHidden, boolean playersHidden) {}
    Visibility visibility() { return new Visibility(module.allNamesHidden(), module.playerNamesHidden()); }
    void evidenceVisibility(Visibility value) {
        if (!dev.renderhud.deobfuscated.evidence.ModuleEvidence.enabled()) throw new IllegalStateException("Visibility override is opt-in evidence only");
        if (module.allNamesHidden() != value.allHidden()) module.onToggleAllKeybind(true, ignored -> {});
        if (module.playerNamesHidden() != value.playersHidden()) module.onTogglePlayerKeybind(true, ignored -> {});
    }
    public boolean shadow(boolean original) { return enabled() ? options.policy.nametagShadow : original; }
    public int background(int nativeBackground) {
        if (!enabled()) return nativeBackground;
        return (int)((nativeBackground >>> 24) * options.policy.nametagBackgroundOpacity) << 24 | nativeBackground & 0xffffff;
    }
    @Override public JsonObject save() {
        var json = PortableSettings.save(options);
        json.add("toggleNametagsKeybind", binding(options.policy.toggleNametagsKeybind));
        json.add("togglePlayerNametagsKeybind", binding(options.policy.togglePlayerNametagsKeybind)); return json;
    }
    @Override public void load(JsonObject json) {
        PortableSettings.load(options, json);
        if (json.has("toggleNametagsKeybind")) options.policy.toggleNametagsKeybind = binding(json.getAsJsonObject("toggleNametagsKeybind"));
        if (json.has("togglePlayerNametagsKeybind")) options.policy.togglePlayerNametagsKeybind = binding(json.getAsJsonObject("togglePlayerNametagsKeybind"));
        changed();
    }
    private static JsonObject binding(Nametag.Keybind key) {
        var json = new JsonObject(); json.addProperty("key", key.keyCode()); json.addProperty("shift", key.shift()); json.addProperty("control", key.control()); json.addProperty("alt", key.alt()); return json;
    }
    private static Nametag.Keybind binding(JsonObject json) { return new Nametag.Keybind(json.get("key").getAsInt(), json.get("shift").getAsBoolean(), json.get("control").getAsBoolean(), json.get("alt").getAsBoolean()); }
    private Action bind(String label, boolean players) {
        return new Action(label, () -> {
            var client = MinecraftClient.getInstance(); client.setScreen(new BindingScreen(client.currentScreen, (id, modifiers) -> {
                int code = id.equals("KEY_NONE") ? 0 : id.startsWith("KEY_MOUSE") ? -100 - Integer.parseInt(id.substring(9)) + 1 : net.minecraft.client.util.InputUtil.fromTranslationKey(id).getCode();
                var key = new Nametag.Keybind(code, (modifiers & GLFW.GLFW_MOD_SHIFT) != 0, (modifiers & GLFW.GLFW_MOD_CONTROL) != 0, (modifiers & GLFW.GLFW_MOD_ALT) != 0);
                if (players) options.policy.togglePlayerNametagsKeybind = key; else options.policy.toggleNametagsKeybind = key;
                PortableModuleRegistry.instance().save(this);
            }));
        });
    }
    @Override public List<Action> actions() { return List.of(bind("Bind all nametags toggle", false), bind("Bind player nametags toggle", true), new Action("Toggle all nametags", () -> toggle(false)), new Action("Toggle player nametags", () -> toggle(true))); }
    private void toggle(boolean players) {
        var client = MinecraftClient.getInstance();
        java.util.function.Consumer<String> chat = text -> { if (client.player != null) client.player.sendMessage(Text.literal(text), false); };
        if (players) module.onTogglePlayerKeybind(client.world != null, chat); else module.onToggleAllKeybind(client.world != null, chat);
    }
    void input(int key, int action, int modifiers, boolean mouse) {
        if (!enabled() || action != GLFW.GLFW_PRESS || MinecraftClient.getInstance().currentScreen != null) return;
        int code = mouse ? -100 - key : key;
        if (matches(options.policy.toggleNametagsKeybind, code, modifiers)) toggle(false);
        if (matches(options.policy.togglePlayerNametagsKeybind, code, modifiers)) toggle(true);
    }
    private static boolean matches(Nametag.Keybind binding, int code, int modifiers) {
        return binding.keyCode() != 0 && binding.keyCode() == code && binding.shift() == ((modifiers & GLFW.GLFW_MOD_SHIFT) != 0)
                && binding.control() == ((modifiers & GLFW.GLFW_MOD_CONTROL) != 0) && binding.alt() == ((modifiers & GLFW.GLFW_MOD_ALT) != 0);
    }
}
