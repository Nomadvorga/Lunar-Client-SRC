package dev.renderhud.deobfuscated.communication.mixin;
import net.minecraft.client.sound.*;
import net.minecraft.sound.SoundCategory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;
import java.util.Map;
@Mixin(SoundSystem.class)
public interface SoundSystemAccess {
    @Accessor("sources") Map<SoundInstance, Channel.SourceManager> communication$sources();
    @Invoker("getAdjustedVolume") float communication$baseVolume(float volume, SoundCategory category);
}
