package dev.renderhud.deobfuscated.communication.mixin;
import dev.renderhud.deobfuscated.communication.CommunicationHooks;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(ClientPlayNetworkHandler.class)
abstract class NetworkSendMixin {
    @Unique private boolean communication$sending;
    @Inject(method = "sendChatMessage", at = @At("HEAD"), cancellable = true)
    private void communication$chat(String text, CallbackInfo ci) { communication$send(text, false, ci); }
    @Inject(method = "sendChatCommand", at = @At("HEAD"), cancellable = true)
    private void communication$command(String text, CallbackInfo ci) { communication$send(text, true, ci); }
    @Unique private void communication$send(String original, boolean command, CallbackInfo ci) {
        if (communication$sending) return;
        String result = CommunicationHooks.outgoing(original, command);
        if (result == null) { ci.cancel(); return; }
        if (!result.equals(original)) {
            communication$sending = true;
            try { var network = (ClientPlayNetworkHandler)(Object)this; if (command) network.sendChatCommand(result); else network.sendChatMessage(result); }
            finally { communication$sending = false; }
            ci.cancel();
        }
    }
}
