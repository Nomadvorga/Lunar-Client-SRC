package dev.renderhud.deobfuscated.serverfeatures;

import dev.lunarmodules.modules.hypixelmod.HypixelMod;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientEntityEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.s2c.play.EntityDamageS2CPacket;
import net.minecraft.text.Text;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

/** Root calls install once; the shared registry owns tick, HUD and disconnect dispatch. */
public final class ServerFeatureModules {
    static final Logger LOG = LoggerFactory.getLogger("renderhud-serverfeatures");
    private static boolean installed;
    private static final List<ServerFeatureProvider> PROVIDERS = new ArrayList<>();
    static PvpBridge pvp;
    static HypixelBridge hypixel;
    static BedwarsBridge bedwars;
    static TeamViewBridge teams;
    private static Text gameInput, gameOutput;

    private ServerFeatureModules() {}
    public static synchronized void install() {
        if (installed) return;
        installed = true;
        PROVIDERS.addAll(FabricLoader.getInstance().getEntrypoints("renderhud-server-features", ServerFeatureProvider.class));
        pvp = new PvpBridge();
        hypixel = new HypixelBridge();
        bedwars = new BedwarsBridge();
        teams = new TeamViewBridge();
        var registry = PortableModuleRegistry.instance();
        registry.register(pvp);
        pvp.children().forEach(registry::register);
        registry.register(hypixel);
        registry.register(hypixel.tpsBridge());
        registry.register(bedwars);
        bedwars.children().forEach(registry::register);
        registry.register(teams);
        bedwars.module.load();
        bedwars.module.effectiveEnabled(bedwars.enabled());
        TimerPayload.install();
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> pvp.persist());
        ClientPlayConnectionEvents.JOIN.register((handler, sender, client) -> hypixel.joined());
        ClientEntityEvents.ENTITY_UNLOAD.register((entity, world) -> {
            if (entity instanceof PersistentProjectileEntity)
                pvp.events.projectileRemoved(entity.getId(), false, true);
        });
        ClientSendMessageEvents.COMMAND.register(command -> {
            if (hypixel.isHypixel()) hypixel.commandSent(command);
        });
        ClientReceiveMessageEvents.ALLOW_GAME.register((message, overlay) -> {
            gameInput = gameOutput = null;
            if (overlay) return true;
            var event = receive(message);
            if (event.cancelled) return false;
            gameInput = message;
            gameOutput = event.component instanceof Text text ? text : message;
            return true;
        });
        ClientReceiveMessageEvents.MODIFY_GAME.register((message, overlay) -> {
            Text result = !overlay && message == gameInput ? gameOutput : message;
            gameInput = gameOutput = null;
            return result;
        });
        ClientReceiveMessageEvents.ALLOW_CHAT.register((message, signed, sender, parameters, timestamp) -> !receive(message).cancelled);
        WorldRenderEvents.LAST.register(context -> {
            var client = MinecraftClient.getInstance();
            if (client.world == null || client.player == null || client.options.hudHidden || !teams.enabled()) return;
            teams.renderWorld(client, context);
        });
        ServerFeatureEvidence.install();
    }

    /** Register an actual service instance on the client thread, before or after install. */
    public static void registerProvider(ServerFeatureProvider provider) { PROVIDERS.add(java.util.Objects.requireNonNull(provider)); }
    static List<ServerFeatureProvider> providers(MinecraftClient client) {
        List<ServerFeatureProvider> active = new ArrayList<>();
        for (var provider : List.copyOf(PROVIDERS)) try { if (provider.available(client)) active.add(provider); }
        catch (RuntimeException failure) { LOG.warn("Server feature provider {} is unavailable", provider.name(), failure); }
        return active;
    }
    public static List<String> availableProviders() { return providers(MinecraftClient.getInstance()).stream().map(ServerFeatureProvider::name).toList(); }
    public static HypixelMod.Location location() { return hypixel == null ? null : hypixel.location(); }
    public static String locationSource() { return hypixel == null ? "unavailable" : hypixel.locationSource; }
    public static String[] autocomplete(String input) { return hypixel == null ? null : hypixel.complete(input); }
    /** Shared nametag host may invoke this after its cancellation gate, preserving native lines and order. */
    public static List<Text> levelHeadLines(PlayerEntity player, List<Text> lines) {
        if (hypixel == null || !hypixel.enabled() || !hypixel.isHypixel()) return lines;
        List<Object> values = new ArrayList<>(lines);
        hypixel.module.nametag(new HypixelMod.Player(player.getUuid(), player.getGameProfile().getName(),
                player.isSpectator(), player.getDisplayName().getStyle().isObfuscated()), values, false);
        return values.stream().map(Text.class::cast).toList();
    }
    public static dev.lunarmodules.modules.pvpinfo.PvpInfo pvpInfo() { return pvp == null ? null : pvp.module; }
    public static dev.lunarmodules.modules.teamview.TeamView teamView() { return teams == null ? null : teams.module; }
    public static dev.lunarmodules.modules.hypixelbedwars.HypixelBedwars bedwars() { return bedwars == null ? null : bedwars.module; }

    private static HypixelMod.ChatEvent receive(Text message) {
        var event = new HypixelMod.ChatEvent(message, message.getString(), false);
        if (!hypixel.isHypixel()) return event;
        event.cancelled = hypixel.incoming(event.text);
        if (hypixel.enabled()) hypixel.module.chat(event, System.currentTimeMillis(), bedwars.module.inGame());
        if (bedwars.enabled()) bedwars.chat(event.text, event.cancelled);
        return event;
    }
    static boolean smoke() {
        return Boolean.getBoolean("renderhud.moduleEvidence") || Boolean.getBoolean("renderhud.inventoryPackEvidence")
                || Boolean.getBoolean("renderhud.gameSmoke");
    }
    static String data(String path) throws Exception {
        var client = MinecraftClient.getInstance();
        for (var provider : providers(client)) { String value = provider.data(path); if (value != null) return value; }
        var file = FabricLoader.getInstance().getConfigDir().resolve("renderhud-serverfeatures").resolve(path);
        if (java.nio.file.Files.isRegularFile(file)) return java.nio.file.Files.readString(file);
        return resource("lunar:" + path);
    }
    static String resource(String identity) throws Exception {
        var id = net.minecraft.util.Identifier.of(identity);
        var client = MinecraftClient.getInstance();
        // Hypixel's source constructor reads its format table during Fabric's
        // initializer, before Minecraft assigns the resource manager.
        if (client == null || client.getResourceManager() == null) {
            try (var input = ServerFeatureModules.class.getResourceAsStream(
                    "/assets/" + id.getNamespace() + "/" + id.getPath())) {
                return input == null ? null : new String(input.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8);
            }
        }
        var resource = client.getResourceManager().getResource(id);
        if (resource.isEmpty()) return null;
        try (var reader = resource.get().getReader()) {
            StringBuilder result = new StringBuilder(); char[] buffer = new char[4096]; int length;
            while ((length = reader.read(buffer)) >= 0) result.append(buffer, 0, length);
            return result.toString();
        }
    }

    public static void attack() {
        var client = MinecraftClient.getInstance();
        if (pvp != null && client.player != null && client.world != null) pvp.attack(client);
    }
    public static void used(PlayerEntity player, ItemStack stack) {
        if (pvp != null && player == MinecraftClient.getInstance().player) pvp.used(player, stack);
    }
    public static void consumed(LivingEntity player, ItemStack stack) {
        if (pvp != null && player == MinecraftClient.getInstance().player && player.getWorld().isClient) pvp.consumed(stack);
    }
    public static void health(PlayerEntity player, float previous, float next) {
        if (pvp != null && player == MinecraftClient.getInstance().player && Float.isFinite(previous) && Float.isFinite(next)) {
            if (dev.renderhud.deobfuscated.evidence.ModuleEvidence.enabled())
                System.out.println("MODULE_EVIDENCE_HEALTH old=" + previous + " tracked=" + player.getHealth() + " next=" + next
                        + " absorption=" + player.getAbsorptionAmount() + " hurt=" + player.hurtTime);
            pvp.events.health(true, previous, next);
        }
    }
    public static void damage(EntityDamageS2CPacket packet) {
        var client = MinecraftClient.getInstance();
        if (pvp == null || client.world == null || client.player == null) return;
        Entity target = client.world.getEntityById(packet.entityId());
        var source = packet.createDamageSource(client.world);
        pvp.events.damage(target == client.player, source.isOf(DamageTypes.GENERIC) || source.isOf(DamageTypes.PLAYER_ATTACK));
        if (source.getAttacker() == client.player && source.isOf(DamageTypes.PLAYER_ATTACK)) pvp.confirmedAttack(target, client.player);
        if (source.getSource() instanceof PersistentProjectileEntity arrow && isArrow(arrow) && source.getAttacker() == client.player) {
            pvp.events.projectileOwner(arrow.getId(), true, true, arrow.getX(), arrow.getZ(), client.player.getX(), client.player.getZ());
            pvp.events.projectileHit(arrow.getId(), false, true, true);
        }
    }
    static boolean isArrow(PersistentProjectileEntity projectile) {
        return projectile instanceof net.minecraft.entity.projectile.ArrowEntity || projectile instanceof net.minecraft.entity.projectile.SpectralArrowEntity;
    }
    public static void arrowBlock(PersistentProjectileEntity arrow) {
        if (pvp != null && isArrow(arrow) && arrow.getWorld().isClient) pvp.events.projectileHit(arrow.getId(), false, true, false);
    }
    public static void serverTime(long time) {
        if (hypixel != null) hypixel.serverTime(time);
        if (bedwars != null) bedwars.serverTime(time);
    }
    public static void joined() {
        if (hypixel != null) hypixel.joined();
        if (bedwars != null) bedwars.joined();
    }
    public static boolean hideFood() { return bedwars != null && hypixel.isHypixel() && bedwars.module.hideFood(); }
    public static boolean hideArmor() { return bedwars != null && hypixel.isHypixel() && bedwars.module.hideArmor(); }
    public static boolean hardcoreHearts() { return bedwars != null && hypixel.isHypixel() && bedwars.module.hardcore(); }
    public static net.minecraft.util.DyeColor bedColor(net.minecraft.block.entity.BedBlockEntity bed, net.minecraft.util.DyeColor original) {
        if (bedwars == null || !bedwars.module.beds.active || bed.getWorld() == null) return original;
        var position = bed.getPos();
        // Both halves must use the head position; crossing an angular sector must not split a bed's color.
        var state = bed.getCachedState();
        if (state.get(net.minecraft.block.BedBlock.PART) == net.minecraft.block.enums.BedPart.FOOT)
            position = position.offset(state.get(net.minecraft.block.BedBlock.FACING));
        int color = bedwars.module.beds.color(new dev.lunarmodules.modules.hypixelbedwars.Beds.Point(position.getX(), position.getY(), position.getZ()));
        return net.minecraft.util.DyeColor.byName(dev.lunarmodules.modules.hypixelbedwars.Beds.COLORS[color], original);
    }
    public static void titles(Text title, Text subtitle) {
        if (bedwars != null) bedwars.title = new dev.lunarmodules.modules.hypixelbedwars.HypixelBedwars.Title(
                title == null ? "" : title.getString(), subtitle == null ? "" : subtitle.getString());
    }
    public static Text titleText(Text value, boolean primary) {
        if (bedwars == null || !hypixel.isHypixel()) return value;
        Integer color = bedwars.module.trapColor(primary ? value.getString() : null, primary ? null : value.getString());
        if (color == null || color == -1) return value;
        return recolor(value, color);
    }
    private static Text recolor(Text value, int color) {
        var result = net.minecraft.text.MutableText.of(value.getContent()).setStyle(value.getStyle().withColor(color & 0xffffff));
        for (Text child : value.getSiblings()) result.append(recolor(child, color));
        return result;
    }
    public static boolean mute(net.minecraft.util.Identifier id) {
        return bedwars != null && hypixel.isHypixel() && id.getNamespace().equals("minecraft") && bedwars.module.mute(id.getPath(), 28);
    }
    public static Text tabName(Text value) {
        if (hypixel == null || !hypixel.enabled() || !hypixel.isHypixel() || hypixel.location() == null) return value;
        return (Text) hypixel.module.tabComponent(value.getString(), value, hypixel.location(), true);
    }
}
