package dev.renderhud.client.mixin;

import dev.renderhud.client.MenuController;
import dev.renderhud.client.RenderHudClient;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.option.LanguageOptionsScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/** Lunar DriverRoute.replaces: /home replaces TitleScreen, /language replaces LanguageOptionsScreen. */
@Mixin(MinecraftClient.class)
abstract class TitleScreenMixin {
    @ModifyVariable(method = "setScreen(Lnet/minecraft/client/gui/screen/Screen;)V", at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private Screen renderhud$originalMenu(Screen requested) {
        RenderHudClient mod = RenderHudClient.instance();
        if (mod == null || !MenuController.supported()) return requested;
        if (requested instanceof TitleScreen) return mod.newMainMenu();
        if (requested instanceof LanguageOptionsScreen) return mod.newLanguageMenu();
        return requested;
    }
}
