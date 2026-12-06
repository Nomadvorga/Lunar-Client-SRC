package dev.renderhud.deobfuscated.communication.mixin;

import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import java.util.List;

@Mixin(targets = "net.minecraft.client.gui.hud.SubtitlesHud$SubtitleEntry")
public interface SubtitleEntryAccess {
    @Accessor("text") Text communication$text();
    @Accessor("sounds") List<?> communication$sounds();
}
