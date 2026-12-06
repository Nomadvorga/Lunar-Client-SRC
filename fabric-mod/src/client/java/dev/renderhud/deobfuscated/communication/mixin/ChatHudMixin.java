package dev.renderhud.deobfuscated.communication.mixin;
import dev.renderhud.deobfuscated.communication.CommunicationHooks;
import net.minecraft.client.gui.hud.*;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;
@Mixin(ChatHud.class)
abstract class ChatHudMixin {
    @Unique private boolean communication$reentry;
    @Inject(method = "addMessage(Lnet/minecraft/text/Text;Lnet/minecraft/network/message/MessageSignatureData;Lnet/minecraft/client/gui/hud/MessageIndicator;)V", at = @At("HEAD"), cancellable = true)
    private void communication$incoming(Text original, MessageSignatureData signature, MessageIndicator indicator, CallbackInfo ci) {
        if (communication$reentry) return;
        Text result = CommunicationHooks.incoming(original);
        if (result == null) { ci.cancel(); return; }
        if (result != original) {
            communication$reentry = true;
            try { ((ChatHud)(Object)this).addMessage(result, signature, indicator); } finally { communication$reentry = false; }
            ci.cancel();
        }
    }
    @Inject(method = "addMessage(Lnet/minecraft/client/gui/hud/ChatHudLine;)V", at = @At("RETURN"))
    private void communication$prune(ChatHudLine line, CallbackInfo ci) { CommunicationHooks.pruneChat(); }
    @ModifyConstant(method = {"addMessage(Lnet/minecraft/client/gui/hud/ChatHudLine;)V", "addVisibleMessage"}, constant = @Constant(intValue = 100))
    private int communication$historyLimit(int vanilla) { return CommunicationHooks.chatUnlimited() ? Integer.MAX_VALUE : vanilla; }
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void communication$visibility(DrawContext draw, int tick, int x, int y, boolean focused, CallbackInfo ci) { if (CommunicationHooks.chatHidden()) ci.cancel(); }
}
