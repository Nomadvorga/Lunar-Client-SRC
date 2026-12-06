package dev.renderhud.deobfuscated.legacy.mixin;

import dev.renderhud.deobfuscated.legacy.LegacyHudModules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** TAIL runs after vanilla's main-thread packet dispatch; damage packets are a separate contract. */
@Mixin(ClientPlayNetworkHandler.class)
abstract class LegacyEntityStatusMixin {
    @Inject(method = "onEntityStatus", at = @At("TAIL"))
    private void renderhud$legacyStatus(EntityStatusS2CPacket packet, CallbackInfo ci) {
        var world = MinecraftClient.getInstance().world;
        if (world != null) LegacyHudModules.entityStatus(packet.getEntity(world), packet.getStatus());
    }
}
