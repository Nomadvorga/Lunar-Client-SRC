package dev.renderhud.deobfuscated.interfacehud.mixin;

import net.minecraft.client.gui.hud.BossBarHud;
import net.minecraft.client.gui.hud.ClientBossBar;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.Map;
import java.util.UUID;

@Mixin(BossBarHud.class)
public interface BossBarHudAccess {
    @Accessor("bossBars") Map<UUID, ClientBossBar> interfacehud$bosses();
    @Accessor("BACKGROUND_TEXTURES") static Identifier[] interfacehud$backgrounds() { throw new AssertionError(); }
    @Accessor("PROGRESS_TEXTURES") static Identifier[] interfacehud$progress() { throw new AssertionError(); }
    @Accessor("NOTCHED_BACKGROUND_TEXTURES") static Identifier[] interfacehud$notchedBackgrounds() { throw new AssertionError(); }
    @Accessor("NOTCHED_PROGRESS_TEXTURES") static Identifier[] interfacehud$notchedProgress() { throw new AssertionError(); }
}
