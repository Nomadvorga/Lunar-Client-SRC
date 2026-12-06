package dev.renderhud.client.mixin;

import dev.renderhud.modules.hitbox.HitboxRenderer;
import dev.renderhud.modules.hitbox.HitboxRuntime;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Replaces only vanilla's owned per-entity debug-box callback while active. */
@Mixin(EntityRenderDispatcher.class)
abstract class HitboxEntityRenderDispatcherMixin {
    @Inject(method = "method_3956", remap = false, at = @At("HEAD"), cancellable = true)
    private static void renderhud$renderConfiguredHitbox(MatrixStack matrices, VertexConsumer vertices,
                                                          Entity entity, float red, float green, float blue,
                                                          float alpha, CallbackInfo callback) {
        if (dev.renderhud.client.RenderHudClient.portableOwns("hitbox") || !HitboxRuntime.isActive()) return;
        // The dispatcher owns the callback and vanilla has already established
        // its matrix state. Always cancel while active, including hidden families,
        // so disabled families never fall through to generic vanilla geometry.
        HitboxRenderer.render(matrices, vertices, entity, 0.0f, red, green, blue, alpha);
        callback.cancel();
    }
}
