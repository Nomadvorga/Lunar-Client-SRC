package dev.renderhud.deobfuscated.serverfeatures.mixin;

import dev.renderhud.deobfuscated.serverfeatures.ServerFeatureModules;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
abstract class BedwarsHudMixin {
    @Shadow private Text title;
    @Shadow private Text subtitle;
    @Inject(method = "renderFood", at = @At("HEAD"), cancellable = true)
    private void renderhud$food(DrawContext context, PlayerEntity player, int top, int right, CallbackInfo callback) {
        if (ServerFeatureModules.hideFood()) callback.cancel();
    }
    @Inject(method = "renderArmor", at = @At("HEAD"), cancellable = true)
    private static void renderhud$armor(DrawContext context, PlayerEntity player, int top, int hearts, int rows, int left, CallbackInfo callback) {
        if (ServerFeatureModules.hideArmor()) callback.cancel();
    }
    @Inject(method = "tick()V", at = @At("HEAD"))
    private void renderhud$titleState(CallbackInfo callback) { ServerFeatureModules.titles(title, subtitle); }
    @ModifyArg(method = "renderTitleAndSubtitle", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawTextWithBackground(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/Text;IIII)I", ordinal = 0), index = 1)
    private Text renderhud$primary(Text value) { return ServerFeatureModules.titleText(value, true); }
    @ModifyArg(method = "renderTitleAndSubtitle", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawTextWithBackground(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/Text;IIII)I", ordinal = 1), index = 1)
    private Text renderhud$secondary(Text value) { return ServerFeatureModules.titleText(value, false); }
}
