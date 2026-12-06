package dev.renderhud.deobfuscated.model;

import dev.lunarmodules.modules.onesevenvisuals.ModernItems;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.ModelTransformationMode;

public final class NativeItemRendering {
    public record Metadata(ItemStack stack, LivingEntity entity, ModelTransformationMode mode) {}
    public interface State {
        Metadata model$metadata();
        void model$metadata(Metadata value);
    }
    private static final ThreadLocal<Metadata> current = new ThreadLocal<>();
    private NativeItemRendering() {}
    public static Metadata enter(ItemRenderState state) { Metadata old = current.get(); current.set(((State) state).model$metadata()); return old; }
    public static void restore(Metadata old) { if (old == null) current.remove(); else current.set(old); }
    public static void transform(MatrixStack stack, ModernItems.Phase phase) {
        var meta = current.get(); if (meta != null) OldVisualsNative.transform(meta.stack(), meta.entity(), meta.mode(), phase, stack);
    }
    public static boolean cancelGlint() { var meta = current.get(); return meta != null && OverlayNative.glint(meta.mode()); }
    public static VertexConsumerProvider buffers(VertexConsumerProvider buffers) {
        var meta = current.get();
        if (meta == null || !meta.stack().isOf(Items.SHIELD) || !(meta.entity() instanceof PlayerEntity p)) return buffers;
        int tint = ShieldNative.tint(p); if (tint == -1) return buffers;
        return layer -> new Tint(buffers.getBuffer(layer), tint);
    }
    private record Tint(VertexConsumer delegate, int tint) implements VertexConsumer {
        public VertexConsumer vertex(float x, float y, float z) { delegate.vertex(x, y, z); return this; }
        public VertexConsumer color(int r, int g, int b, int a) {
            delegate.color(r * (tint >> 16 & 255) / 255, g * (tint >> 8 & 255) / 255, b * (tint & 255) / 255, a);
            ModelEvidence.observe("shield-colored-vertices"); return this;
        }
        public VertexConsumer texture(float u, float v) { delegate.texture(u, v); return this; }
        public VertexConsumer overlay(int u, int v) { delegate.overlay(u, v); return this; }
        public VertexConsumer light(int u, int v) { delegate.light(u, v); return this; }
        public VertexConsumer normal(float x, float y, float z) { delegate.normal(x, y, z); return this; }
    }
}
