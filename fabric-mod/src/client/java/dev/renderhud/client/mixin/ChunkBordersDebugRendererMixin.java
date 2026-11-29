package dev.renderhud.client.mixin;

import dev.renderhud.modules.chunkborders.ChunkBordersRuntime;
import net.minecraft.client.render.debug.DebugRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** F3+G toggles Lunar's CHUNK_BORDERS module; the vanilla chunk-border renderer stays off. */
@Mixin(DebugRenderer.class)
abstract class ChunkBordersDebugRendererMixin {
    @Shadow private boolean showChunkBorder;

    @Inject(method = "toggleShowChunkBorder", at = @At("HEAD"), cancellable = true)
    private void renderhud$toggleLunarChunkBorders(CallbackInfoReturnable<Boolean> callback) {
        showChunkBorder = false;
        callback.setReturnValue(ChunkBordersRuntime.toggleFromDebugKey());
    }
}
