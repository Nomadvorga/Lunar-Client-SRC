package dev.renderhud.deobfuscated.communication.mixin;
import dev.renderhud.deobfuscated.communication.CommunicationModules;
import net.minecraft.client.Keyboard;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(Keyboard.class)
abstract class KeyboardMixin {
    @Inject(method = "onKey", at = @At("HEAD"))
    private void communication$key(long window, int key, int scan, int action, int modifiers, CallbackInfo ci) {
        if (window == MinecraftClient.getInstance().getWindow().getHandle()) CommunicationModules.keyboard(key,scan,action,modifiers);
    }
}
