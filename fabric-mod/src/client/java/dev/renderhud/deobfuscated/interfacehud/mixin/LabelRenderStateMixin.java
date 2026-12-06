package dev.renderhud.deobfuscated.interfacehud.mixin;

import dev.renderhud.deobfuscated.interfacehud.LabelEntity;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(EntityRenderState.class)
abstract class LabelRenderStateMixin implements LabelEntity {
    @Unique private Entity interfacehud$entity;
    @Override public Entity interfacehud$entity() { return interfacehud$entity; }
    @Override public void interfacehud$entity(Entity entity) { interfacehud$entity = entity; }
}
