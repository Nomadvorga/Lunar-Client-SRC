package dev.renderhud.deobfuscated.serverfeatures.mixin;

import dev.renderhud.deobfuscated.serverfeatures.ServerFeatureModules;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerEntity.class)
abstract class HealthMixin {
    @Unique private float renderhud$lastPacketHealth = Float.NaN;

    @Inject(method = "updateHealth", at = @At("HEAD"))
    private void renderhud$health(float health, CallbackInfo callback) {
        if (!Float.isFinite(health)) return;
        var player = (ClientPlayerEntity)(Object)this;
        // EntityTrackerUpdate can update the HEALTH data tracker before this
        // packet arrives. Compare consecutive health packets for this player.
        float previous = Float.isFinite(renderhud$lastPacketHealth) ? renderhud$lastPacketHealth : player.getHealth();
        renderhud$lastPacketHealth = health;
        ServerFeatureModules.health(player, previous, health);
    }
}
