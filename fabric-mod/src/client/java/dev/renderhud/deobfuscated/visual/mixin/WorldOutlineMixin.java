package dev.renderhud.deobfuscated.visual.mixin;

import dev.renderhud.deobfuscated.visual.VisualOutline;
import dev.renderhud.deobfuscated.visual.VisualModules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldRenderer.class)
abstract class WorldOutlineMixin {
    @Inject(method = "renderTargetBlockOutline", at = @At("HEAD"), cancellable = true)
    private void renderhud$selection(Camera camera, VertexConsumerProvider.Immediate consumers, MatrixStack matrices,
                                     boolean translucent, CallbackInfo ci) {
        if (!VisualModules.OUTLINE.settings.enabled) return;
        // Replace the parent selection dispatch once, including native high-contrast dual-outline mode.
        ci.cancel();
        var client = MinecraftClient.getInstance();
        if (client.world == null || !(client.crosshairTarget instanceof BlockHitResult hit)
                || hit.getType() != HitResult.Type.BLOCK) return;
        var pos = hit.getBlockPos();
        var state = client.world.getBlockState(pos);
        if (state.isAir() || !client.world.getWorldBorder().contains(pos)
                || RenderLayers.getBlockLayer(state).isTranslucent() != translucent) return;
        var p = camera.getPos();
        consumers.drawCurrentLayer();
        VisualOutline.render(matrices, camera.getFocusedEntity(), p.x, p.y, p.z, pos, state);
    }
}
