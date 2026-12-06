package dev.renderhud.deobfuscated.serverfeatures.mixin;

import dev.renderhud.deobfuscated.serverfeatures.ServerFeatureModules;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.client.sound.SoundSystem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SoundSystem.class)
abstract class TrapSoundMixin {
    @Inject(method = "play(Lnet/minecraft/client/sound/SoundInstance;)V", at = @At("HEAD"), cancellable = true)
    private void renderhud$mute(SoundInstance sound, CallbackInfo callback) { if (ServerFeatureModules.mute(sound.getId())) callback.cancel(); }
}
