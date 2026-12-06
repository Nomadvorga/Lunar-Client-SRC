package dev.renderhud.deobfuscated.postprocessing.world.mixin;

import dev.renderhud.deobfuscated.postprocessing.world.RecoveredWorldModules;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
abstract class DamageTintMixin {
    @Inject(method = "renderMiscOverlays", at = @At("TAIL"))
    private void renderhud$portableVignette(DrawContext context, RenderTickCounter counter, CallbackInfo ci) {
        RecoveredWorldModules.renderDamageTint(context);
    }
}
