package dev.renderhud.deobfuscated.legacy;

import com.google.gson.JsonObject;
import dev.lunarmodules.core.HudSettings;
import dev.lunarmodules.modules.clock.ClockModule;
import dev.lunarmodules.modules.combo.ComboModule;
import dev.lunarmodules.modules.cps.ClickCounter;
import dev.lunarmodules.modules.cps.CpsModule;
import dev.lunarmodules.modules.daycounter.DayCounterModule;
import dev.lunarmodules.modules.fps.FpsModule;
import dev.lunarmodules.modules.memory.MemoryModule;
import dev.lunarmodules.modules.momentum.MomentumModule;
import dev.lunarmodules.modules.ping.PingModule;
import dev.lunarmodules.modules.playtime.PlaytimeModule;
import dev.lunarmodules.modules.reachdisplay.ReachDisplayModule;
import dev.lunarmodules.modules.serveraddress.ServerAddressModule;
import dev.renderhud.core.LunarTranslations;
import dev.renderhud.deobfuscated.ModuleBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.MultiplayerServerListPinger;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;
import org.slf4j.LoggerFactory;

import java.util.Base64;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.OptionalInt;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** Native observations only; values, transitions, formatting and layout remain source-owned. */
public final class LegacyHudModules {
    private static final long SESSION_START = System.currentTimeMillis();
    private static final ClickCounter CLICKS = new ClickCounter();
    private static final FpsModule FPS = new FpsModule((id, key, value) -> label("fps", key, value));
    private static final ClockModule CLOCK = new ClockModule();
    private static final MemoryModule MEMORY = new MemoryModule((id, key, value) -> label("memory", key, value));
    private static final DayCounterModule DAYS = new DayCounterModule();
    private static final PlaytimeModule PLAYTIME = new PlaytimeModule();
    private static final CpsModule CPS = new CpsModule(CLICKS, CpsModule.ReplayValues.LIVE, () -> label("shared_info", "cps"));
    private static final ComboModule COMBO = new ComboModule((key, values) -> label("combo", key, values));
    private static final ReachDisplayModule REACH = new ReachDisplayModule();
    private static final MomentumModule MOMENTUM = new MomentumModule();
    private static final PingModule PING = new PingModule();
    private static final ServerAddressModule SERVER = new ServerAddressModule();
    private static final Map<Entity, ComboModule.Entity> ENTITIES = new IdentityHashMap<>();
    private static final MultiplayerServerListPinger PINGER = new MultiplayerServerListPinger();
    private static final ExecutorService PROBES = Executors.newSingleThreadExecutor(task -> {
        Thread thread = new Thread(task, "renderhud-portable-ping");
        thread.setDaemon(true);
        return thread;
    });
    private static final PingModule.QueuedPingRequests REQUESTS = new PingModule.QueuedPingRequests(PROBES, server -> {
        if (server instanceof NativeServer nativeServer) PINGER.add(nativeServer.value, () -> {}, () -> {});
    });
    private static final ServerAddressModule.IconDecoder DECODER = new ServerAddressModule.ImageIoIconDecoder(
            failure -> LoggerFactory.getLogger("renderhud-portable").warn("Cannot decode server icon", failure));
    private static final LegacyTextures TEXTURES = new LegacyTextures();
    private static boolean installed;
    private static long nextTimer;
    private LegacyHudModules() {}

    static String label(String group, String key, Object... values) { return LunarTranslations.feature(group, key, values); }
    public static ClickCounter clicks() { return CLICKS; }
    public static FpsModule fps() { return FPS; }
    public static ComboModule combo() { return COMBO; }
    public static ReachDisplayModule reach() { return REACH; }
    public static PingModule ping() { return PING; }
    public static MomentumModule momentum() { return MOMENTUM; }
    static ClockModule clock() { return CLOCK; }
    static MemoryModule memory() { return MEMORY; }
    static DayCounterModule day() { return DAYS; }
    static PlaytimeModule playtime() { return PLAYTIME; }
    static CpsModule cps() { return CPS; }
    static ServerAddressModule serverAddress() { return SERVER; }

    static void install() {
        if (installed) return;
        registerHud("fps", FpsModule.ID, FPS.settings(), FPS.settings().hud,
                (client, canvas, w, h) -> FPS.render(canvas, new FpsModule.Inputs(client.getCurrentFps()), w, h));
        LegacyModules.register(new ClockBridge());
        registerHud("memory", MemoryModule.ID, MEMORY.settings(), MEMORY.settings().hud,
                (client, canvas, w, h) -> MEMORY.render(canvas, MemoryModule.Inputs.currentRuntime(), w, h));
        registerHud("day-counter", DayCounterModule.ID, DAYS.settings(), DAYS.settings().hud,
                (client, canvas, w, h) -> DAYS.render(canvas,
                        new DayCounterModule.Input(client.world != null, client.world != null,
                                client.world.getTimeOfDay(), client.world.getTime(), false),
                        (key, days) -> label("day_counter", key, days), w, h));
        registerHud("playtime", PlaytimeModule.ID, PLAYTIME.settings(), PLAYTIME.settings().hud,
                (client, canvas, w, h) -> PLAYTIME.render(canvas,
                        new PlaytimeModule.Input(System.currentTimeMillis(), SESSION_START, Locale.getDefault(), false),
                        PlaytimeModule.LIVE, w, h));
        LegacyModules.register(new CpsBridge());
        registerHud("combo", ComboModule.ID, COMBO.settings, COMBO.settings.hud,
                (client, canvas, w, h) -> COMBO.render(canvas, w, h));
        registerHud("reach-display", ReachDisplayModule.ID, REACH.settings, REACH.settings.hud,
                (client, canvas, w, h) -> REACH.render(canvas, () -> label("shared_info", "blocks"), w, h));
        LegacyModules.register(new MomentumBridge());
        LegacyModules.register(new PingBridge());
        LegacyModules.register(new ServerBridge());
        installed = true;
    }

    @FunctionalInterface private interface Painter { void paint(MinecraftClient client, LegacyCanvas canvas, int width, int height); }
    private static <T> void registerHud(String id, String source, T settings, HudSettings hud, Painter painter) {
        LegacyModules.register(new TextBridge<>(id, source, settings, hud, painter));
    }
    private static class TextBridge<T> extends LegacyBridge<T> {
        private final HudSettings hud;
        private final Painter painter;
        TextBridge(String id, String source, T settings, HudSettings hud, Painter painter) {
            super(id, source, settings); this.hud = hud; this.painter = painter;
        }
        public boolean enabled() { return hud.enabled; }
        public void enabled(boolean value) { hud.enabled = value; }
        public void render(MinecraftClient client, DrawContext context, RenderTickCounter counter) {
            if (!enabled() || client.world == null || client.player == null || client.currentScreen != null) return;
            try (var canvas = new LegacyCanvas(context, id())) {
                painter.paint(client, canvas, context.getScaledWindowWidth(), context.getScaledWindowHeight());
                canvas.painted();
            }
        }
        public void tick(MinecraftClient client) {
            // Exactly one registry entry owns shared input/timer observations.
            if (id().equals("fps")) tickInputs(client);
        }
        public void disconnected() { if (id().equals("fps")) disconnectedInputs(); }
        public String limitations() {
            return switch (id()) {
                case "reach-display" -> "Portable pre-attack/status-2 confirmation/timeout and HUD. Native entity-status and player-model tint mixins are configured; source renderPlayerHighlight selects the actual pointed player. Native RGB tint composition retains model alpha; original GPU/pixel equivalence and live multiplayer behavior are unverified.";
                case "combo" -> "Portable identity-based player status and hurt/timeout policies. Native entity wrappers keep identity until removal/disconnect. Fabric supplies one timer event per second; original dispatcher cadence is unverified.";
                case "clock" -> "Portable event-updated clock with private option callbacks; Fabric supplies one timer event per second. Original dispatcher cadence is unverified.";
                case "server-address" -> "Portable address/icon lifecycle and painter. No Realms hosted-world owner or replay interception service is supplied.";
                default -> "Native live inputs and actual portable value/layout/render policy. Rewind/Apollo and original font/pixel equivalence are unavailable.";
            };
        }
    }
    private static final class ClockBridge extends TextBridge<ClockModule.Settings> {
        ClockBridge() { super("clock", ClockModule.ID, CLOCK.settings(), CLOCK.settings().hud,
                (client, canvas, w, h) -> CLOCK.render(canvas, w, h)); }
        public JsonObject save() {
            JsonObject value = super.save();
            value.addProperty("militaryTime", options.militaryTime());
            value.addProperty("showAmPm", options.showAmPm());
            return value;
        }
        public void load(JsonObject value) {
            super.load(value);
            if (value.has("militaryTime")) options.setMilitaryTime(value.get("militaryTime").getAsBoolean());
            if (value.has("showAmPm")) options.setShowAmPm(value.get("showAmPm").getAsBoolean());
        }
        public List<ModuleBridge.Action> actions() { return List.of(
                new ModuleBridge.Action("Toggle 24-hour clock", () -> options.setMilitaryTime(!options.militaryTime())),
                new ModuleBridge.Action("Toggle AM/PM", () -> options.setShowAmPm(!options.showAmPm()))); }
    }
    private static final class CpsBridge extends TextBridge<CpsModule.Settings> {
        CpsBridge() { super("cps", CpsModule.ID, CPS.settings, CPS.settings.hud,
                (client, canvas, w, h) -> CPS.render(canvas, w, h)); }
        public JsonObject save() { var value = super.save(); value.addProperty("rightClick", options.rightClick()); return value; }
        public void load(JsonObject value) {
            super.load(value);
            if (value.has("rightClick")) options.setRightClick(value.get("rightClick").getAsBoolean());
        }
        public List<ModuleBridge.Action> actions() { return List.of(new ModuleBridge.Action("Toggle right CPS", () -> options.setRightClick(!options.rightClick()))); }
    }
    private static final class MomentumBridge extends TextBridge<MomentumModule.Settings> {
        MomentumBridge() { super("momentum", MomentumModule.ID, MOMENTUM.settings, MOMENTUM.settings.hud,
                (client, canvas, w, h) -> {
                    var p = client.player;
                    MOMENTUM.render(canvas, new MomentumModule.Input(new MomentumModule.PlayerSnapshot(
                            p.getX(), p.getY(), p.getZ(), p.prevX, p.prevY, p.prevZ)),
                            () -> System.nanoTime() / 1_000_000L, w, h);
                }); }
        public JsonObject save() { var value = super.save(); value.addProperty("averagingPeriod", options.averagingPeriod()); return value; }
        public void load(JsonObject value) {
            super.load(value);
            if (value.has("averagingPeriod")) options.setAveragingPeriod(value.get("averagingPeriod").getAsInt());
        }
        public List<ModuleBridge.Action> actions() { return List.of(new ModuleBridge.Action("Next averaging period (1–50)",
                () -> options.setAveragingPeriod(options.averagingPeriod() % 50 + 1))); }
    }
    public static final class PingSettings {
        public final PingModule.Settings owner = PING.settings;
        public final dev.lunarmodules.modules.ping.PingHud.Settings hud = PING.hud.settings;
        public final dev.lunarmodules.modules.ping.PingNametag.Settings nametag = PING.nametag.settings;
    }
    private static final class PingBridge extends LegacyBridge<PingSettings> {
        private boolean effectiveEnabled;
        PingBridge() { super("ping", PingModule.ID, new PingSettings()); }
        public boolean enabled() { return PING.settings.enabled; }
        public void enabled(boolean value) {
            if (effectiveEnabled != value) {
                PING.onEnabledChanged(value);
                if (!value) PINGER.cancel();
                effectiveEnabled = value;
            } else PING.settings.enabled = value;
        }
        public void changed() { enabled(PING.settings.enabled); }
        public void render(MinecraftClient client, DrawContext context, RenderTickCounter counter) {
            if (!enabled() || !PING.hud.settings.hud.enabled || client.player == null || client.currentScreen != null) return;
            try (var canvas = new LegacyCanvas(context, id())) {
                PING.hud.render(canvas, () -> label("shared_info", "ms"), PingModule.ReplayValues.live(),
                        context.getScaledWindowWidth(), context.getScaledWindowHeight());
                canvas.painted();
            }
        }
        public String limitations() { return "Portable sampling, HUD, icon bars and primary-player nametag composition are connected. Populated multiplayer latency/nametag evidence remains unexecuted. Rewind/Apollo are absent."; }
    }
    private static final class ServerBridge extends TextBridge<ServerAddressModule.Settings> {
        ServerBridge() { super("server-address", ServerAddressModule.ID, SERVER.settings, SERVER.settings.hud,
                (client, canvas, w, h) -> SERVER.render(canvas, server(client), () -> label("shared_info", "players_world"),
                        ServerAddressModule.ReplayValues.live(), false, w, h)); }
        public void enabled(boolean value) { SERVER.onEnabledChanged(value, server(MinecraftClient.getInstance()), DECODER); }
    }

    private record NativeServer(ServerInfo value) implements PingModule.ServerData {
        public long pingToServer() { return value.ping; }
    }
    static PingModule.NetworkProvider network(MinecraftClient client) {
        return new PingModule.NetworkProvider() {
            public PingModule.ServerData currentServer() {
                ServerInfo value = client.getCurrentServerEntry(); return value == null ? null : new NativeServer(value);
            }
            public UUID localPlayerId() { return client.player == null ? null : client.player.getUuid(); }
            public OptionalInt playerLatency(UUID id) {
                var handler = client.getNetworkHandler(); var entry = handler == null ? null : handler.getPlayerListEntry(id);
                return entry == null ? OptionalInt.empty() : OptionalInt.of(entry.getLatency());
            }
        };
    }
    /** Native target-host observation for the source UUID-v1 NPC exception; no Apollo identity is inferred. */
    static boolean hypixel(MinecraftClient client) {
        var server = client.getCurrentServerEntry();
        if (server == null) return false;
        String host = ServerAddress.parse(server.address).getAddress().toLowerCase(Locale.ROOT);
        return host.equals("hypixel.net") || host.endsWith(".hypixel.net");
    }
    static ServerAddressModule.ServerProvider server(MinecraftClient client) {
        return new ServerAddressModule.ServerProvider() {
            public ServerAddressModule.ServerData currentServer() {
                var value = client.getCurrentServerEntry(); if (value == null) return null;
                byte[] icon = value.getFavicon();
                return new ServerAddressModule.ServerData(value.address, icon == null ? null : Base64.getEncoder().encodeToString(icon));
            }
            public String hostedWorldOwner() { return null; } // Vanilla ServerInfo has no Realms owner identity.
        };
    }
    private static ComboModule.Entity entity(Entity nativeEntity) {
        if (nativeEntity == null) return null;
        return ENTITIES.computeIfAbsent(nativeEntity, value -> value instanceof PlayerEntity ? new NativePlayer() : new NativeEntity());
    }
    private static class NativeEntity implements ComboModule.Entity {}
    private static final class NativePlayer extends NativeEntity implements ComboModule.PlayerEntity {}
    private static ComboModule.PlayerSnapshot player(MinecraftClient client) {
        var p = client.player;
        return p == null ? null : new ComboModule.PlayerSnapshot(entity(p.getAttacking()), p.getLastAttackTime(), p.age, p.hurtTime > 0);
    }
    static ReachDisplayModule.LocalPlayer localPlayer(MinecraftClient client) {
        var p = client.player;
        return p == null ? null : new ReachDisplayModule.LocalPlayer(p.getUuid(), p.age, p.getEntityInteractionRange());
    }
    private static void tickInputs(MinecraftClient client) {
        CLICKS.onTick(System::currentTimeMillis);
        ENTITIES.keySet().removeIf(Entity::isRemoved);
        if (COMBO.settings.hud.enabled) COMBO.onTick(player(client));
        if (PING.settings.enabled) { PINGER.tick(); PING.onTick(network(client), System.currentTimeMillis()); }
        SERVER.onTick(TEXTURES);
        long now = System.nanoTime() / 1_000_000L;
        // Fabric has no C_04595 dispatcher. Deliver one wall-time timer event per second, without catch-up bursts.
        if (now < nextTimer) return;
        nextTimer = now + 1000L;
        if (CLOCK.settings().hud.enabled) CLOCK.tick();
        if (COMBO.settings.hud.enabled) COMBO.onTimeoutEvent(player(client));
        if (REACH.settings.hud.enabled) REACH.onTimerEvent(localPlayer(client));
        if (PING.settings.enabled) PING.onTimerEvent(network(client), REQUESTS, PingModule.ReplayValues.live(), System.currentTimeMillis());
    }
    static void joined(MinecraftClient client) {
        ENTITIES.clear(); PING.clear();
        SERVER.onServerChanged(server(client), DECODER);
    }
    private static void disconnectedInputs() {
        ENTITIES.clear(); PING.onDisconnect(); PINGER.cancel(); SERVER.onDisconnect(TEXTURES);
    }
    static void close() { disconnectedInputs(); PROBES.shutdownNow(); TEXTURES.close(); }

    /** Delivered by the new mouse mixin; do not also route the old click counter. */
    public static void mouseButton(int button, int action, int modifiers) {
        if (!LegacyModules.replaces("cps") || action == GLFW.GLFW_REPEAT) return;
        var client = MinecraftClient.getInstance();
        CLICKS.onMouse(new ClickCounter.MouseEvent(button, modifiers,
                        action == GLFW.GLFW_PRESS ? ClickCounter.Action.DOWN : ClickCounter.Action.UP, false),
                new ClickCounter.Input(client.currentScreen != null, client.player != null,
                        client.player != null && client.player.isUsingItem()));
    }
    static void preAttack(PlayerEntity player, Entity target) {
        var client = MinecraftClient.getInstance();
        if (!REACH.settings.hud.enabled || player != client.player) return;
        Vec3d eye = player.getEyePos(); var box = target.getBoundingBox();
        Vec3d hit = client.crosshairTarget instanceof EntityHitResult value && value.getEntity() == target ? value.getPos()
                : new Vec3d(Math.clamp(eye.x, box.minX, box.maxX), Math.clamp(eye.y, box.minY, box.maxY), Math.clamp(eye.z, box.minZ, box.maxZ));
        REACH.onPreAttack(target.getId(), eye.distanceTo(hit), localPlayer(client));
    }
    public static void entityStatus(Entity target, byte status) {
        if (target == null) return;
        var client = MinecraftClient.getInstance(); var local = localPlayer(client);
        if (COMBO.settings.hud.enabled) COMBO.onEntityStatus(new ComboModule.EntityStatus(entity(target), status), player(client));
        if (REACH.settings.hud.enabled && local != null) REACH.onEntityStatus(status, target.getId(), local);
    }
}
