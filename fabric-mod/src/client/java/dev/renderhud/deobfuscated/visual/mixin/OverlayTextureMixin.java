package dev.renderhud.deobfuscated.visual.mixin;

import dev.renderhud.deobfuscated.visual.VisualGlint;
import dev.renderhud.deobfuscated.visual.VisualEvidence;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.texture.NativeImageBackedTexture;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(OverlayTexture.class)
abstract class OverlayTextureMixin {
    @Shadow @Final private NativeImageBackedTexture texture;
    @Unique private int renderhud$lastColor = 0xb2ff0000;
    @Inject(method = "setupOverlayColor", at = @At("HEAD"))
    private void renderhud$damageColor(CallbackInfo ci) {
        int argb = VisualGlint.overlayArgb();
        var image = texture.getImage();
        if (image == null) return;
        if (argb == renderhud$lastColor) { VisualEvidence.overlay(image.getColorArgb(0, 0)); return; }
        for (int y = 0; y < 8; y++) for (int x = 0; x < 16; x++) image.setColorArgb(x, y, argb);
        texture.upload(); renderhud$lastColor = argb;
        VisualEvidence.overlay(image.getColorArgb(0, 0));
    }
}
