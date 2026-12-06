package dev.renderhud.deobfuscated.legacy.mixin;

import net.minecraft.client.render.WorldRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(WorldRenderer.class)
public interface LegacyWorldRendererAccess {
    @Accessor("renderedEntitiesCount") int renderhud$legacyRenderedEntities();
}
