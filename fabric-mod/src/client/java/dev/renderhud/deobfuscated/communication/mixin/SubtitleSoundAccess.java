package dev.renderhud.deobfuscated.communication.mixin;

import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(targets = "net.minecraft.client.gui.hud.SubtitlesHud$SoundEntry")
public interface SubtitleSoundAccess {
    @Accessor("location") Vec3d communication$location();
    @Accessor("time") long communication$time();
}
