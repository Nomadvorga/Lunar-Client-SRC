package dev.renderhud.deobfuscated.movement.mixin;

import dev.renderhud.deobfuscated.movement.MovementModules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.option.Perspective;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
abstract class MovementClientMixin {
    @Inject(method = "setScreen(Lnet/minecraft/client/gui/screen/Screen;)V", at = @At("HEAD"))
    private void movement$beforeScreen(Screen screen, CallbackInfo ci) { MovementModules.beforeScreen(screen); }

    @Inject(method = "setScreen(Lnet/minecraft/client/gui/screen/Screen;)V", at = @At("RETURN"))
    private void movement$afterScreen(Screen screen, CallbackInfo ci) { MovementModules.afterScreen(); }

    @Redirect(method = "handleInputEvents()V", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/option/Perspective;next()Lnet/minecraft/client/option/Perspective;"))
    private Perspective movement$perspective(Perspective current) {
        return MovementModules.cancelPerspectiveCycle() ? current : current.next();
    }
}
