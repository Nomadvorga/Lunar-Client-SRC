package dev.renderhud.deobfuscated.communication;

import com.google.gson.JsonObject;
import dev.lunarmodules.modules.nickhider.NickHider;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableSettings;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.SkinTextures;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import java.util.*;

final class NickHiderBridge implements ModuleBridge {
    private final NickHider.Settings editable;
    private Object world;
    private SkinTextures realSkin;
    private int skinTicks;
    private final Map<UUID, String> observed = new HashMap<>();
    private final ThreadLocal<Boolean> readingSkin = ThreadLocal.withInitial(() -> false);
    final NickHider model = new NickHider(new NickHider.Environment() {
        public NickHider.Snapshot snapshot() {
            var c = CommunicationModules.CLIENT; var network = c.getNetworkHandler();
            var policy = CommunicationModules.profiles();
            return new NickHider.Snapshot(c.getSession().getUsername(), c.player == null ? null : c.player.getUuid(), network != null, c.world != null,
                    policy.apolloSelfPresent(), policy.suppressProfileObservation(), network == null ? List.of() : network.getPlayerList().stream().map(p -> new NickHider.Profile(p.getProfile().getId(), p.getProfile().getName())).toList(),
                    c.world == null ? List.of() : c.world.getPlayers().stream().map(p -> new NickHider.Profile(p.getUuid(), p.getGameProfile().getName())).toList(),
                    realSkin == null ? null : realSkin.texture().toString(), realSkin == null || realSkin.model() == SkinTextures.Model.WIDE ? "default" : "slim");
        }
        public List<java.util.regex.Pattern> prohibitedNames() { return List.of(); }
        public void validationError(String text) { CommunicationModules.message(text); }
        public Optional<Runnable> nativeCacheInvalidator() { return Optional.empty(); }
    }, System::currentTimeMillis);
    NickHiderBridge() { editable = model.settings(); }
    public String id() { return "nick-hider"; }
    public String sourceId() { return NickHider.ID; }
    public Object settings() { return editable; }
    public boolean enabled() { return model.enabled(); }
    public void enabled(boolean value) { model.setEnabled(value); }
    public String limitations() { return "Native chat/tab/player-nameplate and skin hooks; own/nick aliases and lobby chat suppression. Other-player aliases require profilePolicy with the original Apollo predicates. Prohibited-name catalog, book/sign observation and original renderer cache hook unavailable."; }
    public JsonObject save() { var data = CommunicationModules.json(model.save()); data.addProperty("enabled", enabled()); return data; }
    public void load(JsonObject data) { model.load(CommunicationModules.map(data)); sync(); enabled(data.has("enabled") && data.get("enabled").getAsBoolean()); }
    private void sync() { PortableSettings.load(editable, PortableSettings.save(model.settings())); }
    public void changed() {
        var before = model.settings();
        if (before.hideName != editable.hideName) model.setHideName(editable.hideName);
        if (before.hideRealName != editable.hideRealName) model.setHideRealName(editable.hideRealName);
        if (before.hideOthersNames != editable.hideOthersNames) model.setHideOthersNames(editable.hideOthersNames);
        if (before.customSuffix != editable.customSuffix) model.setCustomSuffix(editable.customSuffix);
        model.setSkinOptions(editable.hideOwnSkin, editable.useRealSkin, editable.hideOthersSkin);
        model.setHideLobbyID(editable.hideLobbyID);
        if (!before.ownName.equals(editable.ownName)) model.editText(NickHider.TextOption.OWN_NAME, editable.ownName);
        if (!before.hiddenPrefix.equals(editable.hiddenPrefix)) model.editText(NickHider.TextOption.PREFIX, editable.hiddenPrefix);
        if (!before.hiddenSuffix.equals(editable.hiddenSuffix)) model.editText(NickHider.TextOption.SUFFIX, editable.hiddenSuffix);
        sync();
    }
    Text text(Text text) {
        if (!enabled()) return text;
        var original = NativeText.nick(text); var result = model.transform(original);
        return original.equals(result) ? text : NativeText.nick(result);
    }
    boolean chat(Text text) { if (!enabled()) return false; model.observeChat(CommunicationModules.server().hypixel(), text.getString()); return model.cancelLobbyMessage(text.getString()); }
    SkinTextures skin(UUID id, SkinTextures original) {
        if (readingSkin.get()) return original;
        String type = original.model() == SkinTextures.Model.WIDE ? "default" : "slim";
        String texture = model.skin(id, type, original.texture().toString()); String newType = model.skinType(id, type);
        return new SkinTextures(Identifier.of(texture), original.textureUrl(), original.capeTexture(), original.elytraTexture(), "default".equals(newType) ? SkinTextures.Model.WIDE : SkinTextures.Model.SLIM, original.secure());
    }
    public void tick(MinecraftClient c) {
        if (world != c.world) { world = c.world; observed.clear(); model.worldReset(); }
        var policy = CommunicationModules.profiles();
        if (enabled() && policy.apolloSelfPresent() && !policy.suppressProfileObservation() && c.getNetworkHandler() != null) {
            for (var entry : c.getNetworkHandler().getPlayerList()) {
                var p = entry.getProfile();
                if (!Objects.equals(observed.put(p.getId(), p.getName()), p.getName())) model.observe(new NickHider.Profile(p.getId(), p.getName()));
            }
        } else observed.clear();
        if (enabled() && editable.useRealSkin && !CommunicationModules.networkSuppressed() && c.player != null && (realSkin == null || ++skinTicks >= 20)) {
            skinTicks = 0;
            readingSkin.set(true); try { realSkin = c.getSkinProvider().getSkinTextures(c.getGameProfile()); } finally { readingSkin.set(false); }
        }
    }
    public void disconnected() { model.clean(); realSkin = null; observed.clear(); }
    public List<ModuleBridge.Action> actions() { return List.of(new ModuleBridge.Action("Nickname settings", () -> CommunicationModules.CLIENT.setScreen(screen(CommunicationModules.CLIENT.currentScreen)))); }
    Screen screen(Screen parent) { return new SettingsPage(parent, this, editable, this::changed); }
}
