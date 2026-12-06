package dev.renderhud.deobfuscated.communication.mixin;
import dev.renderhud.deobfuscated.communication.CommunicationHooks;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(ClientWorld.class)
abstract class KillWorldMixin {
    @Inject(method = "addEntity", at = @At("RETURN"))
    private void communication$added(Entity entity, CallbackInfo ci) { CommunicationHooks.entityAdded(entity); }
    @Inject(method = "removeEntity", at = @At("HEAD"))
    private void communication$removed(int id, Entity.RemovalReason reason, CallbackInfo ci) { CommunicationHooks.entityRemoved(((ClientWorld)(Object)this).getEntityById(id)); }
}
