package dev.renderhud.deobfuscated.serverfeatures;

import com.google.gson.JsonObject;
import dev.lunarmodules.modules.hypixelmod.HypixelMod;
import dev.lunarmodules.modules.hypixelmod.Locraw;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableSettings;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.text.Text;

import java.util.*;
import java.util.concurrent.CompletableFuture;

final class HypixelBridge implements ModuleBridge {
    final HypixelMod module;
    final Locraw locraw;
    private boolean brand;
    private final LinkedHashSet<String> pendingCommands = new LinkedHashSet<>();
    private long lastServerTime = Long.MIN_VALUE, lastSample;
    private long requestedLocationUntil;
    private Object world;
    String locationSource = "unavailable";
    private HypixelMod.Location providedLocation;
    HypixelBridge() {
        module = new HypixelMod(new HypixelMod.Services() {
            public String resource(String identity) throws Exception { return ServerFeatureModules.resource(identity); }
            public void log(String message, Exception failure) { ServerFeatureModules.LOG.warn(message, failure); }
            public void sendCommand(String command) {
                // Recovered autoGG/tip/friend policies produce suggestions; only the explicit action sends them.
                if (!ServerFeatureModules.smoke() && pendingCommands.size() < 16) pendingCommands.add(command);
            }
            public java.util.concurrent.CompletionStage<String> request(HypixelMod.Request request) {
                var client = MinecraftClient.getInstance();
                if (ServerFeatureModules.smoke()) return CompletableFuture.completedFuture(null);
                for (var provider : ServerFeatureModules.providers(client))
                    if (provider.levelSession(client) != null) return provider.request(request);
                return CompletableFuture.completedFuture(null);
            }
            public String prefix(HypixelMod.Source source) { return source.name() + " Level: "; }
            public HypixelMod.Components components() { return ServerText.COMPONENTS; }
        }, Locale.getDefault());
        locraw = new Locraw(new Locraw.Services() {
            public void command(String command) { /* automatic locraw retries are deliberately not scheduled */ }
            public void enteringSkyblock() {}
            public void leavingSkyblock() {}
            public void locationId(String name) {}
            public void richStatus(Locraw.RichStatus status) { /* no rich-presence transport installed */ }
            public void changed(Locraw.Value previous, Locraw.Value next) {
                if (providedLocation != null) return;
                locationSource = next.location().empty() ? "unavailable" : "native locraw response";
                changedLocation(next.location().empty() ? null : next.location());
            }
        });
    }
    @Override public String id() { return "hypixel-mod"; }
    @Override public String sourceId() { return HypixelMod.ID; }
    @Override public Object settings() { return module.settings; }
    @Override public boolean enabled() { return module.settings.enabled; }
    @Override public void enabled(boolean value) { module.settings.enabled = value; module.onEffectiveEnabled(value, System.currentTimeMillis()); }
    @Override public String limitations() {
        return "Native Hypixel connection/chat/tab policy. Location requires a real provider or /locraw response. "
                + "Automatic command policies queue suggestions for the explicit send action. "
                + "Autocomplete requires actual party data and the source autocomplete resource. Level requests require a real provider; level nametag composition requires the shared host to call levelHeadLines. "
                + "TPS derives observed world-time packet deltas; historical owner remains MISMATCH/code-length; pixel parity is unverified.";
    }
    HypixelMod.Location location() { return providedLocation != null ? providedLocation : locraw.value().location().empty() ? null : locraw.value().location(); }
    boolean isHypixel() { return brand; }
    private void changedLocation(HypixelMod.Location location) {
        if (ServerFeatureModules.bedwars != null) ServerFeatureModules.bedwars.location(location);
        if (enabled() && brand) module.onLocation(location, MinecraftClient.getInstance().player != null);
    }
    @Override public void tick(MinecraftClient client) {
        if (world != client.world) {
            world = client.world; providedLocation = null; locraw.disable(); requestedLocationUntil = 0;
            locationSource = "unavailable"; changedLocation(null);
        }
        String actualBrand = client.getNetworkHandler() == null ? null : client.getNetworkHandler().getBrand();
        String address = client.getCurrentServerEntry() == null ? "" : client.getCurrentServerEntry().address.toLowerCase(Locale.ROOT);
        String host = address.replaceFirst(":\\d+$", "");
        boolean next = client.getNetworkHandler() != null && (actualBrand != null && actualBrand.toLowerCase(Locale.ROOT).contains("hypixel")
                || host.equals("hypixel.net") || host.endsWith(".hypixel.net"));
        if (next != brand) {
            brand = next;
            ServerFeatureModules.bedwars.module.brand(brand, System.currentTimeMillis());
            module.onEffectiveEnabled(enabled() && brand, System.currentTimeMillis());
            if (!brand) { providedLocation = null; locraw.disable(); changedLocation(null); pendingCommands.clear(); locationSource = "unavailable"; }
        }
        if (!brand) return;
        HypixelMod.Location value = null; String source = null;
        for (var provider : ServerFeatureModules.providers(client)) {
            value = provider.location(client);
            if (value != null && !value.empty()) { source = "provider: " + provider.name(); break; }
            value = null;
        }
        if (!Objects.equals(value, providedLocation)) {
            providedLocation = value;
            locationSource = value == null ? (locraw.value().location().empty() ? "unavailable" : "native locraw response") : source;
            changedLocation(location());
        }
    }
    void serverTime(long time) {
        long now = System.currentTimeMillis();
        if (lastServerTime != Long.MIN_VALUE) {
            long delta = time - lastServerTime;
            if (delta > 0 && delta <= 100) for (int i = 0; i < delta; i++) module.tps.tick();
        }
        lastServerTime = time;
        if (now - lastSample >= 1000) { module.tps.interval(now); lastSample = now; }
    }
    void joined() { lastServerTime = Long.MIN_VALUE; lastSample = System.currentTimeMillis(); module.tps.joined(lastSample); }
    @Override public void disconnected() {
        brand = false; providedLocation = null; locraw.disable(); pendingCommands.clear(); module.disconnect(); locationSource = "unavailable";
        requestedLocationUntil = 0; world = null;
        lastServerTime = Long.MIN_VALUE;
    }
    private void send(String command) {
        var client = MinecraftClient.getInstance();
        if (ServerFeatureModules.smoke() || !brand || client.getNetworkHandler() == null) return;
        client.getNetworkHandler().sendChatCommand(command.startsWith("/") ? command.substring(1) : command);
        commandSent(command.startsWith("/") ? command.substring(1) : command);
    }
    void commandSent(String command) {
        boolean location = command.equalsIgnoreCase("locraw");
        long now = System.currentTimeMillis();
        locraw.outgoing(location, now);
        if (location) requestedLocationUntil = now + 5000;
    }
    boolean incoming(String message) {
        long now = System.currentTimeMillis();
        if (now > requestedLocationUntil) return false;
        return locraw.incoming(message, true, now);
    }
    @Override public List<Action> actions() {
        return List.of(new Action("Request location (/locraw)", () -> send("/locraw")),
                new Action("Show provider and queued command status", () -> {
                    var client = MinecraftClient.getInstance();
                    if (client.player != null) client.player.sendMessage(Text.literal("Location: " + locationSource + "; providers: "
                            + ServerFeatureModules.availableProviders() + "; queued: " + pendingCommands), false);
                }), new Action("Send next queued command", () -> {
                    if (!pendingCommands.isEmpty()) { String command = pendingCommands.iterator().next(); send(command); pendingCommands.remove(command); }
                }), new Action("Discard queued commands", pendingCommands::clear),
                new Action("Fetch level data using available provider", this::fetchLevels),
                new Action("Cycle level source", () -> module.source(HypixelMod.Source.values()[(module.settings.source().ordinal() + 1) % HypixelMod.Source.values().length])));
    }
    private void fetchLevels() {
        var client = MinecraftClient.getInstance();
        if (ServerFeatureModules.smoke() || !brand || !enabled()) return;
        // Seed the accepted request queue from the actual tab roster, without fabricating a rendered label.
        for (var entry : ServerSnapshots.players(client)) module.nametag(new HypixelMod.Player(
                entry.getProfile().getId(), entry.getProfile().getName(), false, false), new ArrayList<>(), true);
        for (var provider : ServerFeatureModules.providers(client)) {
            var session = provider.levelSession(client);
            if (session != null) { for (int i = 0; i < 4; i++) module.interval(session, true); break; }
        }
    }
    String[] complete(String input) {
        var client = MinecraftClient.getInstance();
        if (!brand || !enabled() || client.player == null) return null;
        Set<String> party = null;
        for (var provider : ServerFeatureModules.providers(client)) { party = provider.partyNames(client); if (party != null) break; }
        return module.complete(input, party, client.player.getGameProfile().getName(),
                ServerSnapshots.players(client).stream().map(entry -> entry.getProfile().getName()).toList());
    }
    @Override public JsonObject save() {
        var value = PortableSettings.save(module.settings);
        value.addProperty("levelHeadSource", module.settings.source().name());
        value.addProperty("autoGGMessage", module.settings.message());
        return value;
    }
    @Override public void load(JsonObject value) {
        PortableSettings.load(module.settings, value);
        if (value.has("levelHeadSource")) module.source(HypixelMod.Source.valueOf(value.get("levelHeadSource").getAsString()));
        if (value.has("autoGGMessage")) module.settings.message(value.get("autoGGMessage").getAsString());
        module.onEffectiveEnabled(enabled(), System.currentTimeMillis());
    }
    ModuleBridge tpsBridge() {
        return new ModuleBridge() {
            public String id() { return "hypixel-tps"; }
            public String sourceId() { return HypixelMod.Tps.ID; }
            public Object settings() { return module.tps.hud; }
            public boolean enabled() { return module.tps.enabled; }
            public void enabled(boolean value) { module.tps.enabled = value; module.tps.hud.enabled = value; }
            public void changed() { module.tps.enabled = module.tps.hud.enabled; }
            public String limitations() { return HypixelBridge.this.limitations(); }
            public void render(MinecraftClient client, DrawContext context, RenderTickCounter counter) {
                if (!HypixelBridge.this.enabled() || !brand) return;
                try (var canvas = new ServerHudCanvas(context)) {
                    module.tps.render(canvas, context.getScaledWindowWidth(), context.getScaledWindowHeight(), false,
                            location() == null, true);
                }
            }
            public List<Action> actions() { return List.of(new Action("Cycle rolling average (1–30)", () -> module.tps.window(module.tps.window() % 30 + 1))); }
            public JsonObject save() { var value = PortableSettings.save(module.tps.hud); value.addProperty("enabled", module.tps.enabled); value.addProperty("window", module.tps.window()); return value; }
            public void load(JsonObject value) { PortableSettings.load(module.tps.hud, value); module.tps.enabled = module.tps.hud.enabled; if (value.has("window")) module.tps.window(value.get("window").getAsInt()); }
        };
    }
}
