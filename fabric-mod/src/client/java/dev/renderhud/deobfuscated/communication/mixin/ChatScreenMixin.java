package dev.renderhud.deobfuscated.communication.mixin;
import dev.renderhud.deobfuscated.communication.CommunicationHooks;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;
@Mixin(ChatScreen.class)
abstract class ChatScreenMixin {
    @Inject(method = "render", at = @At("HEAD"))
    private void communication$hover(DrawContext draw, int x, int y, float delta, CallbackInfo ci) { CommunicationHooks.chatHover(x, y); }
    @Inject(method = "render", at = @At("RETURN"))
    private void communication$preview(DrawContext draw, int x, int y, float delta, CallbackInfo ci) { CommunicationHooks.chatPreview(draw, x, y); }
    @Inject(method = "removed", at = @At("HEAD"))
    private void communication$closed(CallbackInfo ci) { CommunicationHooks.chatClosed(); }
    @Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true)
    private void communication$copy(double x, double y, int button, CallbackInfoReturnable<Boolean> cir) { CommunicationHooks.chatHover(x,y); if (CommunicationHooks.chatRightClick(button)) cir.setReturnValue(true); }
}
