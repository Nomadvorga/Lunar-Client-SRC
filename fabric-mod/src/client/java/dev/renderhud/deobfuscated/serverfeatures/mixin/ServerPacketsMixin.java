package dev.renderhud.deobfuscated.serverfeatures.mixin;

import dev.renderhud.deobfuscated.serverfeatures.ServerFeatureModules;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** TAIL runs after vanilla forceMainThread, so packets are neither doubled nor handled on Netty. */
@Mixin(ClientPlayNetworkHandler.class)
abstract class ServerPacketsMixin {
    @Inject(method = "onEntityDamage", at = @At("TAIL"))
    private void renderhud$damage(EntityDamageS2CPacket packet, CallbackInfo callback) { ServerFeatureModules.damage(packet); }
    @Inject(method = "onWorldTimeUpdate", at = @At("TAIL"))
    private void renderhud$time(WorldTimeUpdateS2CPacket packet, CallbackInfo callback) { ServerFeatureModules.serverTime(packet.time()); }
}
