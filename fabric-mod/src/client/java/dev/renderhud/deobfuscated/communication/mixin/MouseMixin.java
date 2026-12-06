package dev.renderhud.deobfuscated.communication.mixin;
import dev.renderhud.deobfuscated.communication.CommunicationModules;
import net.minecraft.client.Mouse;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(Mouse.class)
abstract class MouseMixin {
    @Inject(method = "onMouseButton", at = @At("HEAD"), cancellable = true)
    private void communication$button(long window, int button, int action, int modifiers, CallbackInfo ci) { if (window == MinecraftClient.getInstance().getWindow().getHandle() && CommunicationModules.mouse(button,action)) ci.cancel(); }
    @Inject(method = "onMouseScroll", at = @At("HEAD"))
    private void communication$wheel(long window, double horizontal, double vertical, CallbackInfo ci) { if (window == MinecraftClient.getInstance().getWindow().getHandle()) CommunicationModules.wheel(vertical); }
}
