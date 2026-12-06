package dev.renderhud.deobfuscated.hud.mixin;

import dev.renderhud.deobfuscated.hud.AdditionalHudModules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
abstract class EntityStatusMixin {
    @Inject(method = "onEntityStatus(Lnet/minecraft/network/packet/s2c/play/EntityStatusS2CPacket;)V", at = @At("TAIL"))
    private void portable$entityStatus(EntityStatusS2CPacket packet, CallbackInfo ci) {
        var client = MinecraftClient.getInstance();
        if (client.world != null) AdditionalHudModules.entityStatus(packet.getEntity(client.world), packet.getStatus());
    }
}
