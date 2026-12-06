package dev.renderhud.client;

import dev.renderhud.core.ComboTracker;
import dev.renderhud.core.CpsTracker;
import dev.renderhud.core.LocalHudSettings;
import dev.renderhud.core.PingTracker;
import dev.renderhud.core.ReachTracker;
import dev.renderhud.deobfuscated.legacy.LegacyModules;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.MultiplayerServerListPinger;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.net.UnknownHostException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** Minecraft inputs for CPS, Combo Counter, Reach Display, Server Address and Ping. */
final class LocalHudClientRuntime {
    private static final Logger LOGGER = LoggerFactory.getLogger("renderhud");
    private static final Identifier UNKNOWN_SERVER = Identifier.ofVanilla("textures/misc/unknown_server.png");
    private static final Identifier SERVER_ICON = Identifier.of("renderhud", "dynamic/server-icon-thumbnail");

    private static final ExecutorService PING_EXECUTOR = Executors.newSingleThreadExecutor(runnable -> {
        Thread thread = new Thread(runnable, "renderhud-ping");
        thread.setDaemon(true);
        return thread;
    });

    private final CpsTracker cps = new CpsTracker();
    private final ComboTracker combo = new ComboTracker();
    private final ReachTracker reach = new ReachTracker();
    private final PingTracker ping = new PingTracker();
    private final MultiplayerServerListPinger pinger = new MultiplayerServerListPinger();
    private boolean pingActive;
    private long lastSecondMillis = System.currentTimeMillis();
    private byte[] loadedFavicon;
    private boolean serverIconLoaded;

    void register() {
        AttackEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
            if (world.isClient()) attacked(player, entity);
            return ActionResult.PASS;
        });
        ClientPlayConnectionEvents.JOIN.register((handler, sender, client) -> {
            combo.clear();
            reach.clear();
            ping.clear();
        });
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> {
            ping.clear();
            pinger.cancel();
        });
    }

    void tick(MinecraftClient client, LocalHudSettings pingSettings) {
        boolean oldPing = !LegacyModules.replaces("ping");
        boolean oldCombo = !LegacyModules.replaces("combo");
        boolean oldReach = !LegacyModules.replaces("reach-display");
        long now = System.currentTimeMillis();
        if (!LegacyModules.replaces("cps")) cps.prune(now);
        ServerInfo server = client.getCurrentServerEntry();
        if ((oldPing && pingSettings.enabled) != pingActive) {
            pingActive = oldPing && pingSettings.enabled;
            ping.clear();
            if (!pingActive) pinger.cancel();
        }
        if (pingActive) {
            pinger.tick();
            if (server != null) ping.tickReading((int) server.ping, pingSettings, now);
        }
        if (now - lastSecondMillis >= 1000L) {
            lastSecondMillis = now;
            if (client.player != null) {
                if (oldCombo) combo.second(client.player.age);
                if (oldReach) reach.second(client.player.age);
            }
            if (pingActive && ping.second(pingSettings.updateIntervalSec)) refreshPing(client, server, pingSettings, now);
        }
        if (!LegacyModules.replaces("server-address")) updateServerIcon(client);
    }

    private void refreshPing(MinecraftClient client, ServerInfo server, LocalHudSettings settings, long now) {
        if (server == null) return;
        PING_EXECUTOR.execute(() -> {
            try {
                pinger.add(server, () -> { }, () -> { });
            } catch (UnknownHostException | RuntimeException ignored) {
            }
        });
        int value = (int) server.ping;
        if (value <= 0 && client.player != null && client.getNetworkHandler() != null) {
            PlayerListEntry entry = client.getNetworkHandler().getPlayerListEntry(client.player.getUuid());
            if (entry != null && entry.getLatency() > 0) value = entry.getLatency();
        }
        if (value >= 0) ping.sample(value, settings, now);
    }

    int ping(LocalHudSettings settings) {
        return ping.ping(settings.pingMode);
    }

    int pingSpike() {
        return ping.spike();
    }

    void mouseButton(int button, int action) {
        if (LegacyModules.replaces("cps")) return;
        MinecraftClient client = MinecraftClient.getInstance();
        if (action != GLFW.GLFW_PRESS || client.currentScreen != null) return;
        cps.press(button, client.player != null && client.player.isUsingItem(), System.currentTimeMillis());
    }

    void entityDamaged(Entity entity) {
        MinecraftClient client = MinecraftClient.getInstance();
        PlayerEntity player = client.player;
        if (player == null || entity == null) return;
        if (entity == player) {
            if (!LegacyModules.replaces("combo")) combo.playerHurt();
            return;
        }
        if (!LegacyModules.replaces("combo") && entity instanceof PlayerEntity) combo.entityDamaged(entity.getId(), player.age);
        if (!LegacyModules.replaces("reach-display")) reach.entityDamaged(entity.getId(), player.age, player.getEntityInteractionRange());
    }

    private void attacked(PlayerEntity player, Entity target) {
        if (LegacyModules.replaces("combo") && LegacyModules.replaces("reach-display")) return;
        Vec3d eye = player.getEyePos();
        Vec3d hit = MinecraftClient.getInstance().crosshairTarget instanceof EntityHitResult entityHit
                && entityHit.getEntity() == target ? entityHit.getPos() : closestPoint(target, eye);
        if (!LegacyModules.replaces("combo")) combo.attacked(target.getId(), player.age);
        if (!LegacyModules.replaces("reach-display")) reach.attacked(target.getId(), eye.distanceTo(hit), player.age);
    }

    private static Vec3d closestPoint(Entity target, Vec3d from) {
        var box = target.getBoundingBox();
        return new Vec3d(Math.clamp(from.x, box.minX, box.maxX), Math.clamp(from.y, box.minY, box.maxY),
                Math.clamp(from.z, box.minZ, box.maxZ));
    }

    int leftCps(boolean ignoreCancelledClicks) {
        return cps.left(ignoreCancelledClicks);
    }

    int rightCps() {
        return cps.right();
    }

    void clearRightClicks() {
        cps.clearRight();
    }

    int combo() {
        return combo.combo();
    }

    double reach() {
        return reach.reach();
    }

    /** The current server's address; {@code preview} substitutes Lunar's sample when not on a server. */
    static String serverAddress(MinecraftClient client, boolean preview) {
        ServerInfo server = client.getCurrentServerEntry();
        if (server != null && server.address != null) return server.address;
        return preview ? "na.lunar.gg" : null;
    }

    /** Draws the server favicon, or the vanilla unknown-server icon, as a {@code size} square at 0,0. */
    void drawServerIcon(DrawContext context, int size) {
        Identifier texture = serverIconLoaded ? SERVER_ICON : UNKNOWN_SERVER;
        context.drawTexture(RenderLayer::getGuiTextured, texture, 0, 0, 0.0f, 0.0f, size, size, size, size);
    }

    private void updateServerIcon(MinecraftClient client) {
        ServerInfo server = client.getCurrentServerEntry();
        byte[] favicon = server == null ? null : server.getFavicon();
        if (favicon == loadedFavicon) return;
        loadedFavicon = favicon;
        if (serverIconLoaded) {
            client.getTextureManager().destroyTexture(SERVER_ICON);
            serverIconLoaded = false;
        }
        if (favicon == null) return;
        try {
            NativeImage image = NativeImage.read(favicon);
            client.getTextureManager().registerTexture(SERVER_ICON, new NativeImageBackedTexture(image));
            serverIconLoaded = true;
        } catch (IOException | RuntimeException failure) {
            LOGGER.warn("Cannot decode the server icon; using the unknown server icon", failure);
        }
    }
}
