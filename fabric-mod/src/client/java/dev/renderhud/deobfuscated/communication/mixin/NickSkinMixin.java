package dev.renderhud.deobfuscated.communication.mixin;
import dev.renderhud.deobfuscated.communication.CommunicationHooks;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.util.SkinTextures;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
@Mixin(PlayerListEntry.class)
abstract class NickSkinMixin {
    @Shadow public abstract com.mojang.authlib.GameProfile getProfile();
    @Inject(method = "getSkinTextures", at = @At("RETURN"), cancellable = true)
    private void communication$skin(CallbackInfoReturnable<SkinTextures> cir) { cir.setReturnValue(CommunicationHooks.skin(getProfile().getId(), cir.getReturnValue())); }
}
