package dev.renderhud.deobfuscated.model.mixin;

import dev.renderhud.deobfuscated.model.ModelModules;
import dev.renderhud.deobfuscated.model.OverlayNative;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.util.Identifier;
import net.minecraft.client.render.RenderLayer;
import java.util.function.Function;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
abstract class OverlayHudMixin {
    @ModifyVariable(method = "renderOverlay(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/util/Identifier;F)V", at = @At("HEAD"), argsOnly = true)
    private float model$opacity(float alpha, DrawContext context, Identifier texture, float originalAlpha) { return OverlayNative.overlayAlpha(texture, alpha); }
    @Inject(method = "renderSpyglassOverlay(Lnet/minecraft/client/gui/DrawContext;F)V", at = @At("HEAD"), cancellable = true)
    private void model$spyglass(DrawContext context, float scale, CallbackInfo ci) {
        if (ModelModules.OVERLAY.isEnabled() && ModelModules.OVERLAY.settings.spyglassOverlay.get() == 0) ci.cancel();
    }
    @Redirect(method = "renderSpyglassOverlay(Lnet/minecraft/client/gui/DrawContext;F)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawTexture(Ljava/util/function/Function;Lnet/minecraft/util/Identifier;IIFFIIII)V"))
    private void model$scopeTexture(DrawContext draw, Function<Identifier, RenderLayer> layer, Identifier id, int x, int y, float u, float v, int w, int h, int tw, int th) {
        int alpha = ModelModules.OVERLAY.isEnabled() ? Math.round(255 * ModelModules.OVERLAY.settings.spyglassOverlay.get()) : 255;
        draw.drawTexture(layer, id, x, y, u, v, w, h, tw, th, alpha << 24 | 0xffffff);
    }
    @ModifyArg(method = "renderSpyglassOverlay(Lnet/minecraft/client/gui/DrawContext;F)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;fill(Lnet/minecraft/client/render/RenderLayer;IIIIII)V"), index = 6)
    private int model$scopeMargins(int color) {
        if (!ModelModules.OVERLAY.isEnabled()) return color;
        return Math.round((color >>> 24) * ModelModules.OVERLAY.settings.spyglassOverlay.get()) << 24 | color & 0xffffff;
    }
    @ModifyVariable(method = "drawHeart(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/gui/hud/InGameHud$HeartType;IIZZZ)V", at = @At("HEAD"), argsOnly = true, ordinal = 1)
    private boolean model$healthBlink(boolean blinking) { return ModelModules.VISUALS.healthAnimation(true) ? false : blinking; }
}
