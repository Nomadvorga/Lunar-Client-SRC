package dev.renderhud.deobfuscated.interfacehud.mixin;

import net.minecraft.client.gui.hud.ClientBossBar;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ClientBossBar.class)
public interface ClientBossBarAccess {
    @Accessor("healthLatest") float interfacehud$healthLatest();
    @Accessor("timeHealthSet") long interfacehud$timeHealthSet();
}
