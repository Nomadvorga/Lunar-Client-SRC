package dev.renderhud.deobfuscated.hud.mixin;

import dev.renderhud.deobfuscated.hud.AdditionalHudModules;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.StatusEffectsDisplay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(StatusEffectsDisplay.class)
abstract class InventoryEffectsMixin {
    @Inject(method = "drawStatusEffects(Lnet/minecraft/client/gui/DrawContext;IIF)V", at = @At("HEAD"), cancellable = true)
    private void portable$inventoryEffects(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        var module = AdditionalHudModules.potions();
        if (module.settings.enabled && !module.showInInventory()) ci.cancel();
    }
}
