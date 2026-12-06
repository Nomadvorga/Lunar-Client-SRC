package dev.renderhud.deobfuscated.communication.mixin;

import dev.renderhud.deobfuscated.communication.CommunicationHooks;
import net.minecraft.client.sound.SoundManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SoundManager.class)
abstract class SoundReloadMixin {
    @Inject(method = "reloadSounds", at = @At("RETURN"))
    private void communication$reload(CallbackInfo ci) { CommunicationHooks.soundReloaded(); }
    @Inject(method = "apply(Lnet/minecraft/client/sound/SoundManager$SoundList;Lnet/minecraft/resource/ResourceManager;Lnet/minecraft/util/profiler/Profiler;)V", at = @At("RETURN"))
    private void communication$resourcesReloaded(CallbackInfo ci) { CommunicationHooks.soundReloaded(); }
}
