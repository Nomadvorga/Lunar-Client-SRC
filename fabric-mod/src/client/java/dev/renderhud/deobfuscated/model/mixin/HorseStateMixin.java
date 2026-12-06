package dev.renderhud.deobfuscated.model.mixin;

import dev.renderhud.deobfuscated.model.HorseObservation;
import net.minecraft.client.render.entity.state.EntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(EntityRenderState.class)
abstract class HorseStateMixin implements HorseObservation {
    @Unique private boolean model$riddenByLocal;
    public boolean model$riddenByLocal() { return model$riddenByLocal; }
    public void model$riddenByLocal(boolean value) { model$riddenByLocal = value; }
}
