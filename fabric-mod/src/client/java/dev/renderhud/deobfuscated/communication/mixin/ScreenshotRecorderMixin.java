package dev.renderhud.deobfuscated.communication.mixin;
import dev.renderhud.deobfuscated.communication.CommunicationHooks;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.util.ScreenshotRecorder;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import java.io.File;
import java.util.function.Consumer;
@Mixin(ScreenshotRecorder.class)
abstract class ScreenshotRecorderMixin {
    @Inject(method = "saveScreenshot(Ljava/io/File;Ljava/lang/String;Lnet/minecraft/client/gl/Framebuffer;Ljava/util/function/Consumer;)V", at = @At("HEAD"), cancellable = true)
    private static void communication$capture(File directory, String fileName, Framebuffer framebuffer, Consumer<Text> consumer, CallbackInfo ci) {
        if (fileName == null && CommunicationHooks.capture(directory, framebuffer)) ci.cancel();
    }
}
