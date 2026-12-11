package dev.renderhud.cosmetics.render.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Restores exact incoming diffuse light vectors after an offscreen preview. */
@Mixin(RenderSystem.class)
public interface PreviewRenderSystemAccessor {
    @Accessor(value = "shaderLightDirections", remap = false)
    static Vector3f[] renderhud$lightDirections() { throw new AssertionError("Cosmetic rendering mixin is not registered"); }
}
