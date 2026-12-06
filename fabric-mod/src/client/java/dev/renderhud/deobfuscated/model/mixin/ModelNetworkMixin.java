package dev.renderhud.deobfuscated.model.mixin;

import dev.renderhud.deobfuscated.model.ModelModules;
import dev.renderhud.deobfuscated.model.ShieldNative;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundFromEntityS2CPacket;
import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;
import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
abstract class ModelNetworkMixin {
    @Inject(method = "onEntityStatus(Lnet/minecraft/network/packet/s2c/play/EntityStatusS2CPacket;)V", at = @At("TAIL"))
    private void model$status(EntityStatusS2CPacket packet, CallbackInfo ci) {
        var c = MinecraftClient.getInstance(); if (c.world != null) ShieldNative.status(packet.getEntity(c.world), packet.getStatus());
    }
    @Inject(method = "onPlaySound(Lnet/minecraft/network/packet/s2c/play/PlaySoundS2CPacket;)V", at = @At("TAIL"))
    private void model$sound(PlaySoundS2CPacket packet, CallbackInfo ci) { ShieldNative.sound(packet.getSound().value().id().toString(), packet.getX(), packet.getY(), packet.getZ()); }
    @Inject(method = "onPlaySoundFromEntity(Lnet/minecraft/network/packet/s2c/play/PlaySoundFromEntityS2CPacket;)V", at = @At("TAIL"))
    private void model$entitySound(PlaySoundFromEntityS2CPacket packet, CallbackInfo ci) {
        var c = MinecraftClient.getInstance(); var e = c.world == null ? null : c.world.getEntityById(packet.getEntityId());
        if (e != null) ShieldNative.sound(packet.getSound().value().id().toString(), e.getX(), e.getY(), e.getZ());
    }
    @Inject(method = "onInventory(Lnet/minecraft/network/packet/s2c/play/InventoryS2CPacket;)V", at = @At("TAIL"))
    private void model$inventory(InventoryS2CPacket packet, CallbackInfo ci) { ModelModules.SHULKERS.onContainerEvent(); }
    @Inject(method = "onScreenHandlerSlotUpdate(Lnet/minecraft/network/packet/s2c/play/ScreenHandlerSlotUpdateS2CPacket;)V", at = @At("TAIL"))
    private void model$slot(ScreenHandlerSlotUpdateS2CPacket packet, CallbackInfo ci) { ModelModules.SHULKERS.onContainerEvent(); }
}
