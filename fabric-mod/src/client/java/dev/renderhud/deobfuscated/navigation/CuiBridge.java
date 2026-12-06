package dev.renderhud.deobfuscated.navigation;

import dev.lunarmodules.modules.worldeditcui.ColorOption;
import dev.lunarmodules.modules.worldeditcui.WorldeditCui;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import org.slf4j.LoggerFactory;

import java.util.Set;

final class CuiBridge extends NavigationBridge implements WorldeditCui.Channels {
    private boolean handshake;
    private Object world;
    final WorldeditCui owner = new WorldeditCui(this, selection -> {});
    record Payload(byte[] bytes) implements CustomPayload {
        static final Id<Payload> ID = new Id<>(Identifier.of("worldedit:cui"));
        static final PacketCodec<RegistryByteBuf, Payload> CODEC = PacketCodec.of((value, buf) -> buf.writeBytes(value.bytes), buf -> {
            if (buf.readableBytes() > 8192) throw new IllegalArgumentException("WECUI payload exceeds 8192 bytes");
            byte[] bytes = new byte[buf.readableBytes()]; buf.readBytes(bytes); return new Payload(bytes);
        });
        public Id<Payload> getId() { return ID; }
    }
    CuiBridge() { super("worldedit-cui", WorldeditCui.ID); }
    void installNetworking() {
        PayloadTypeRegistry.playS2C().register(Payload.ID, Payload.CODEC);
        PayloadTypeRegistry.playC2S().register(Payload.ID, Payload.CODEC);
        ClientPlayNetworking.registerGlobalReceiver(Payload.ID, (payload, context) -> {
            // Fabric dispatches this on the render/client thread. Catch malformed external
            // data here; the accepted parser's partial-mutation semantics remain unchanged.
            try { owner.receive(WorldeditCui.CHANNEL, payload.bytes); }
            catch (RuntimeException malformed) { LoggerFactory.getLogger("renderhud-navigation").warn("Invalid WorldEdit CUI update", malformed); }
        });
    }
    public Object settings() { return owner.settings; }
    public boolean enabled() { return owner.settings.enabled; }
    public void enabled(boolean value) { owner.settings.enabled = value; }
    public String limitations() { return "Modern worldedit:cui v3 handshake and portable s/p selection updates; cuboid outline and point boxes. Requires a server advertising WECUI and its WorldEdit permissions. /navigation pos1 and pos2 provide a local preview only. Legacy WECUI channel identifiers and additional shape event opcodes are unavailable."; }
    public void tick(MinecraftClient client) {
        if (world != client.world) { owner.parse("s|cuboid"); world = client.world; }
        if (!handshake && client.getNetworkHandler() != null && ClientPlayNetworking.canSend(Payload.ID)) {
            owner.connected(Set.of(WorldeditCui.CHANNEL), true, false, this); handshake = true;
        }
    }
    public void register(String channel) {
        if (!WorldeditCui.CHANNEL.equals(channel) && !WorldeditCui.LEGACY_CHANNEL.equals(channel))
            throw new IllegalArgumentException(channel);
        // Legacy uppercase identifier cannot be registered on the modern protocol.
        // The modern registration is performed by installNetworking after construction.
    }
    public void enqueue(String channel, byte[] payload) {
        if (!WorldeditCui.CHANNEL.equals(channel)) throw new UnsupportedOperationException("Legacy WECUI channel unavailable on 1.21.4");
        if (ClientPlayNetworking.canSend(Payload.ID)) ClientPlayNetworking.send(new Payload(payload));
    }
    void localPoint(int index, BlockPos pos) {
        if (owner.shape() != WorldeditCui.Shape.CUBOID) owner.parse("s|cuboid");
        owner.parse("p|" + index + "|" + pos.getX() + "|" + pos.getY() + "|" + pos.getZ() + "|0");
    }
    void world(WorldRenderContext context, NavigationWorldCanvas canvas) {
        canvas.evidence(id());
        var client = MinecraftClient.getInstance(); var p = context.camera().getPos();
        owner.render(canvas, new WorldeditCui.Vec3(p.x, p.y, p.z), false,
                new ColorOption.Context(client.getWindow().getScaledWidth(), client.getWindow().getScaledHeight(), System::nanoTime),
                failure -> LoggerFactory.getLogger("renderhud-navigation").error("WorldEdit CUI render", failure));
    }
    public void disconnected() { world = null; handshake = false; owner.parse("s|cuboid"); }
}
