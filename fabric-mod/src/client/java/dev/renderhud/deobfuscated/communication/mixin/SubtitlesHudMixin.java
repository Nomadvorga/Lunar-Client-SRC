package dev.renderhud.deobfuscated.communication.mixin;

import dev.renderhud.deobfuscated.communication.CommunicationHooks;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.SubtitlesHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import java.util.List;

@Mixin(SubtitlesHud.class)
abstract class SubtitlesHudMixin {
    @Shadow @Final private List<?> audibleEntries;
    @Inject(method = "render", at = @At("HEAD"))
    private void communication$clear(DrawContext draw, CallbackInfo ci) { CommunicationHooks.subtitleStart(); }
    @Inject(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;getMatrices()Lnet/minecraft/client/util/math/MatrixStack;", ordinal = 0), cancellable = true)
    private void communication$capture(DrawContext draw, CallbackInfo ci) {
        if (CommunicationHooks.subtitles(audibleEntries)) ci.cancel();
    }
}
