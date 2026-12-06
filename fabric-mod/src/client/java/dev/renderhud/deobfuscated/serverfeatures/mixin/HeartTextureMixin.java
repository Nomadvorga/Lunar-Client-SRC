package dev.renderhud.deobfuscated.serverfeatures.mixin;

import dev.renderhud.deobfuscated.serverfeatures.ServerFeatureModules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;

@Mixin(targets = "net.minecraft.client.gui.hud.InGameHud$HeartType")
abstract class HeartTextureMixin {
    @ModifyVariable(method = "getTexture", at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private boolean renderhud$hardcore(boolean hardcore) { return hardcore || ServerFeatureModules.hardcoreHearts(); }
}
