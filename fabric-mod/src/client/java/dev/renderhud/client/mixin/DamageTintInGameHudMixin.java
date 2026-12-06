package dev.renderhud.client.mixin;

import dev.renderhud.client.DamageTintClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
abstract class DamageTintInGameHudMixin {
    @Inject(method = "renderMiscOverlays", at = @At("TAIL"))
    private void renderhud$damageTint(DrawContext context, RenderTickCounter tickCounter, CallbackInfo callback) {
        if (!dev.renderhud.client.RenderHudClient.portableOwns("damage-tint")) DamageTintClient.render(context);
    }
}
