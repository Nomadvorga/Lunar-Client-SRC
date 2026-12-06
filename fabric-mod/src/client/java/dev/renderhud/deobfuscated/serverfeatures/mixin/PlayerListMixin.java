package dev.renderhud.deobfuscated.serverfeatures.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.renderhud.deobfuscated.serverfeatures.ServerFeatureModules;
import net.minecraft.client.gui.hud.PlayerListHud;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(PlayerListHud.class)
abstract class PlayerListMixin {
    @ModifyReturnValue(method = "getPlayerName(Lnet/minecraft/client/network/PlayerListEntry;)Lnet/minecraft/text/Text;", at = @At("RETURN"))
    private Text renderhud$tabName(Text original, PlayerListEntry entry) {
        return ServerFeatureModules.tabName(original);
    }
}
