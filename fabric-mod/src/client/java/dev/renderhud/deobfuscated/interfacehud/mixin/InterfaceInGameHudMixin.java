package dev.renderhud.deobfuscated.interfacehud.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.renderhud.deobfuscated.interfacehud.InterfaceHudModules;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
abstract class InterfaceInGameHudMixin {
    @Inject(method = "renderScoreboardSidebar(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V", at = @At("HEAD"), cancellable = true)
    private void interfacehud$scoreboard(DrawContext context, RenderTickCounter counter, CallbackInfo ci) {
        if (InterfaceHudModules.scoreboard().render(context)) ci.cancel();
    }
    @Inject(method = "renderTitleAndSubtitle(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V", at = @At("HEAD"), cancellable = true)
    private void interfacehud$titles(DrawContext context, RenderTickCounter counter, CallbackInfo ci) {
        if (InterfaceHudModules.titles().render(context, counter)) ci.cancel();
    }
    @ModifyExpressionValue(method = "renderPlayerList(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/option/KeyBinding;isPressed()Z"))
    private boolean interfacehud$tabKey(boolean original) { return InterfaceHudModules.installed() ? InterfaceHudModules.tab().keyState(original) : original; }
}
