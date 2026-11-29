package dev.renderhud.client.mixin;

import dev.renderhud.client.RenderHudClient;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.EntityDamageS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
abstract class LocalHudDamageMixin {
    @Inject(method = "onEntityDamage", at = @At("TAIL"))
    private void renderhud$entityDamaged(EntityDamageS2CPacket packet, CallbackInfo callback) {
        RenderHudClient mod = RenderHudClient.instance();
        MinecraftClient client = MinecraftClient.getInstance();
        if (mod != null && client.world != null) mod.entityDamaged(client.world.getEntityById(packet.entityId()));
    }
}
