package dev.renderhud.deobfuscated.visual.mixin;

import dev.renderhud.deobfuscated.visual.ItemEntityObservation;
import net.minecraft.client.render.entity.state.ItemEntityRenderState;
import net.minecraft.entity.ItemEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import java.lang.ref.WeakReference;

@Mixin(ItemEntityRenderState.class)
abstract class ItemEntityStateMixin implements ItemEntityObservation {
    @Unique private WeakReference<ItemEntity> renderhud$entity = new WeakReference<>(null);
    @Unique private float renderhud$delta;
    public ItemEntity renderhud$entity() { return renderhud$entity.get(); }
    public float renderhud$delta() { return renderhud$delta; }
    public void renderhud$observe(ItemEntity entity, float delta) {
        renderhud$entity = new WeakReference<>(entity); renderhud$delta = delta;
    }
}
