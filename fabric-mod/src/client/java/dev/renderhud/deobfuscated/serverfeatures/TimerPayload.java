package dev.renderhud.deobfuscated.serverfeatures;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

/** Passive protocol receiver; this adapter sends no registration, commands or uploads. */
record TimerPayload(byte[] bytes) implements CustomPayload {
    static final Id<TimerPayload> ID = new Id<>(Identifier.of("badlion", "timers"));
    static final PacketCodec<RegistryByteBuf, TimerPayload> CODEC = PacketCodec.of(
            (value, buffer) -> buffer.writeBytes(value.bytes), buffer -> {
                if (buffer.readableBytes() > 1_048_576) throw new IllegalArgumentException("Timer payload exceeds 1 MiB");
                byte[] data = new byte[buffer.readableBytes()]; buffer.readBytes(data); return new TimerPayload(data);
            });
    public Id<? extends CustomPayload> getId() { return ID; }
    static void install() {
        PayloadTypeRegistry.playS2C().register(ID, CODEC);
        ClientPlayNetworking.registerGlobalReceiver(ID, (payload, context) -> {
            if (ServerFeatureModules.bedwars.enabled() && ServerFeatureModules.hypixel.isHypixel())
                ServerFeatureModules.bedwars.module.timers.packet("badlion:timers", payload.bytes, System::currentTimeMillis, System::nanoTime);
        });
    }
}
