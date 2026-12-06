package dev.renderhud.deobfuscated.interfacehud.mixin;

import dev.renderhud.deobfuscated.interfacehud.InterfaceHudModules;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.BossBarHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BossBarHud.class)
abstract class BossBarHudMixin {
    @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;)V", at = @At("HEAD"), cancellable = true)
    private void interfacehud$render(DrawContext context, CallbackInfo ci) {
        if (InterfaceHudModules.bossbar().render((BossBarHud)(Object)this, context)) ci.cancel();
    }
}
