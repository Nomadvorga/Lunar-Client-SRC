package dev.renderhud.deobfuscated.interfacehud.mixin;

import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.Comparator;

@Mixin(InGameHud.class)
public interface InGameHudAccess {
    @Accessor("SCOREBOARD_ENTRY_COMPARATOR") static Comparator<ScoreboardEntry> interfacehud$scoreOrder() { throw new AssertionError(); }
    @Accessor("title") Text interfacehud$title();
    @Accessor("subtitle") Text interfacehud$subtitle();
    @Accessor("titleRemainTicks") int interfacehud$titleTimer();
    @Accessor("titleFadeInTicks") int interfacehud$fadeIn();
    @Accessor("titleStayTicks") int interfacehud$stay();
    @Accessor("titleFadeOutTicks") int interfacehud$fadeOut();
}
