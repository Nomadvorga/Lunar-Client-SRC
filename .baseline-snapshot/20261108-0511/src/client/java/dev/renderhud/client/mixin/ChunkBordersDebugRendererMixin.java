package dev.renderhud.client.mixin;

import dev.renderhud.modules.chunkborders.ChunkBordersRuntime;
import net.minecraft.client.render.debug.DebugRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Keeps vanilla's F3+G chunk-border renderer disabled while Lunar borders are active. */
@Mixin(DebugRenderer.class)
abstract class ChunkBordersDebugRendererMixin {
    @Shadow private boolean showChunkBorder;

    @Inject(method = "toggleShowChunkBorder", at = @At("RETURN"))
    private void renderhud$disableVanillaChunkBorder(CallbackInfoReturnable<Boolean> callback) {
        if (ChunkBordersRuntime.isEnabled()) showChunkBorder = false;
    }
}
