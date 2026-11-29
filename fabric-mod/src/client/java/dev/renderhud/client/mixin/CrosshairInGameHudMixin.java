package dev.renderhud.client.mixin;

import com.llamalad7.mixinextras.injector.WrapWithCondition;
import dev.renderhud.client.RenderHudClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.Function;

@Mixin(InGameHud.class)
abstract class CrosshairInGameHudMixin {
    @Inject(method = "renderCrosshair", at = @At("HEAD"))
    private void renderhud$renderCrosshair(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        RenderHudClient.instance().renderCrosshair(context, tickCounter.getTickDelta(false));
    }

    @WrapWithCondition(method = "renderCrosshair", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/gui/DrawContext;drawGuiTexture(Ljava/util/function/Function;Lnet/minecraft/util/Identifier;IIII)V",
            ordinal = 0))
    private boolean renderhud$denyVanillaCrosshair(DrawContext context, Function<Identifier, RenderLayer> layer,
                                                   Identifier texture, int x, int y, int width, int height) {
        return !RenderHudClient.instance().crosshairReplacesVanilla();
    }
}
