package dev.renderhud.deobfuscated.model.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.renderhud.deobfuscated.model.NativeItemRendering;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(ItemRenderState.class)
abstract class ItemRenderStateMixin implements NativeItemRendering.State {
    @Unique private NativeItemRendering.Metadata model$metadata;
    public NativeItemRendering.Metadata model$metadata() { return model$metadata; }
    public void model$metadata(NativeItemRendering.Metadata value) { model$metadata = value; }
    @WrapMethod(method = "render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;II)V")
    private void model$render(MatrixStack stack, VertexConsumerProvider buffers, int light, int overlay, Operation<Void> original) {
        var previous = NativeItemRendering.enter((ItemRenderState) (Object) this);
        try { original.call(stack, NativeItemRendering.buffers(buffers), light, overlay); }
        finally { NativeItemRendering.restore(previous); }
    }
}
