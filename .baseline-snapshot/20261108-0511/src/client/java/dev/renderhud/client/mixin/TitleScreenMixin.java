package dev.renderhud.client.mixin;

import dev.renderhud.client.MenuController;
import dev.renderhud.client.RenderHudClient;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(MinecraftClient.class)
abstract class TitleScreenMixin {
    @ModifyVariable(method = "setScreen(Lnet/minecraft/client/gui/screen/Screen;)V", at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private Screen renderhud$originalMenu(Screen requested) {
        RenderHudClient mod = RenderHudClient.instance();
        if (requested instanceof TitleScreen && mod != null && MenuController.supported()) return mod.newMainMenu();
        return requested;
    }
}
