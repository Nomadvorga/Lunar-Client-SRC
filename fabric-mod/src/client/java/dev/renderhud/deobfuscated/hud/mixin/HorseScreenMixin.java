package dev.renderhud.deobfuscated.hud.mixin;

import dev.renderhud.deobfuscated.hud.AdditionalHudModules;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HorseScreen;
import net.minecraft.entity.passive.AbstractHorseEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HorseScreen.class)
abstract class HorseScreenMixin {
    @Shadow @Final private AbstractHorseEntity entity;
    @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;IIF)V", at = @At("TAIL"))
    private void portable$stats(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        AdditionalHudModules.horseScreen(context, entity);
    }
}
