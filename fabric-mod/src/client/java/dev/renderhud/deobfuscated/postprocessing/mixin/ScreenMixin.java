package dev.renderhud.deobfuscated.postprocessing.mixin;

import dev.renderhud.deobfuscated.postprocessing.PostProcessingModules;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Screen.class)
abstract class ScreenMixin {
    @Inject(method = "renderWithTooltip", at = @At("HEAD"))
    private void renderhud$menuPostEffect(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        PostProcessingModules.beforeScreen((Screen) (Object) this, context, delta);
    }

    @Inject(method = "applyBlur", at = @At("HEAD"), cancellable = true)
    private void renderhud$replaceVanillaBlur(CallbackInfo ci) {
        if (PostProcessingModules.isMenuBackgroundManaged((Screen) (Object) this)) ci.cancel();
    }

    @Inject(method = "renderDarkening(Lnet/minecraft/client/gui/DrawContext;IIII)V", at = @At("HEAD"), cancellable = true)
    private void renderhud$replaceDarkening(DrawContext context, int x, int y, int width, int height, CallbackInfo ci) {
        if (PostProcessingModules.isMenuBackgroundManaged((Screen) (Object) this)) ci.cancel();
    }

    @Inject(method = "renderInGameBackground", at = @At("HEAD"), cancellable = true)
    private void renderhud$replaceGradient(DrawContext context, CallbackInfo ci) {
        if (PostProcessingModules.isMenuBackgroundManaged((Screen) (Object) this)) ci.cancel();
    }
}
