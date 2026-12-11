package dev.renderhud.cosmetics.render;

import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderPhase;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.util.Identifier;
import net.minecraft.util.TriState;

import java.util.HashMap;
import java.util.Map;

/** Every preview batch, including an intermediate texture flush, owns its framebuffer target. */
final class CosmeticPreviewBuffers implements VertexConsumerProvider {
    private record Key(Identifier texture, boolean translucent) {}
    private final VertexConsumerProvider.Immediate buffers;
    private final Runnable bindTarget;
    private final Map<Key, RenderLayer> layers = new HashMap<>();

    CosmeticPreviewBuffers(BufferAllocator allocator, Runnable bindTarget) {
        buffers = VertexConsumerProvider.immediate(allocator);
        this.bindTarget = bindTarget;
    }

    /** Ordinary wear keeps the exact vanilla layer; only this preview provider selects a local target. */
    static VertexConsumer cutout(VertexConsumerProvider buffers, Identifier texture) {
        return buffers instanceof CosmeticPreviewBuffers preview
                ? preview.layer(texture, false) : buffers.getBuffer(RenderLayer.getEntityCutoutNoCull(texture));
    }

    /** Cached 1.21.4 PlayerEntityModel uses getEntityTranslucent, including quad sorting. */
    VertexConsumer skin(Identifier texture) { return layer(texture, true); }

    private VertexConsumer layer(Identifier texture, boolean translucent) {
        var key = new Key(texture, translucent);
        return getBuffer(layers.computeIfAbsent(key, ignored -> Layers.create(texture, translucent, bindTarget)));
    }

    @Override public VertexConsumer getBuffer(RenderLayer layer) {
        if (!layers.containsValue(layer))
            throw new IllegalArgumentException("Preview requires a preview-owned render layer");
        return buffers.getBuffer(layer);
    }

    void draw() {
        try { buffers.draw(); }
        finally { layers.clear(); } // Animated frame layers never accumulate across preview frames.
    }

    /** Protected vanilla phases are available to a subclass without a mixin or global mutation. */
    private static final class Layers extends RenderPhase {
        private Layers() { super("renderhud_preview", () -> {}, () -> {}); }

        static RenderLayer create(Identifier texture, boolean translucent, Runnable bindTarget) {
            var phases = RenderLayer.MultiPhaseParameters.builder()
                    .program(translucent ? ENTITY_TRANSLUCENT_PROGRAM : ENTITY_CUTOUT_NONULL_PROGRAM)
                    .texture(new Texture(texture, TriState.FALSE, false))
                    .transparency(translucent ? TRANSLUCENT_TRANSPARENCY : NO_TRANSPARENCY)
                    .cull(DISABLE_CULLING).lightmap(ENABLE_LIGHTMAP).overlay(ENABLE_OVERLAY_COLOR)
                    .target(new Target("renderhud_preview", bindTarget, () -> {}))
                    .build(false); // Preview targets have no outline pass or global outline-cache ownership.
            return RenderLayer.of("renderhud_preview_" + (translucent ? "skin" : "cosmetic"),
                    VertexFormats.POSITION_COLOR_TEXTURE_OVERLAY_LIGHT_NORMAL, VertexFormat.DrawMode.QUADS,
                    1536, true, translucent, phases);
        }
    }
}
