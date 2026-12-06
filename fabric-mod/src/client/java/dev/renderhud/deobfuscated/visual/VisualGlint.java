package dev.renderhud.deobfuscated.visual;

import dev.lunarmodules.modules.glintcolorizer.GlintColorizer;
import dev.lunarmodules.modules.hitcolor.HitColor;
import net.minecraft.client.render.RenderLayer;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import java.util.ArrayDeque;

public final class VisualGlint {
    private static final ThreadLocal<ArrayDeque<LivingEntityRenderState>> ENTITIES = ThreadLocal.withInitial(ArrayDeque::new);
    private VisualGlint() {}
    public static void enter(LivingEntityRenderState state) { ENTITIES.get().push(state); }
    public static void exit() { var stack = ENTITIES.get(); if (!stack.isEmpty()) stack.pop(); }
    public static boolean armorCancelled() {
        var state = ENTITIES.get().peek();
        if (state == null) return hidden(GlintColorizer.Kind.EQUIPPED_ARMOR);
        final boolean[] cancelled = {false};
        VisualModules.HIT_COLOR.onArmorRender(new HitColor.ArmorEvent() {
            public HitColor.RenderKind kind() { return HitColor.RenderKind.EQUIPPED_ARMOR; }
            public HitColor.LivingEntity entity() { return new HitColor.LivingEntity() {
                public int hurtTime() { return state.hurt ? 1 : 0; }
                public float deathTime() { return state.deathTime; }
            }; }
            public void cancel() { cancelled[0] = true; }
        });
        return cancelled[0] || hidden(GlintColorizer.Kind.EQUIPPED_ARMOR);
    }
    public static boolean hidden(GlintColorizer.Kind kind) {
        // showGlint cancellation is a complete recovered branch and requires no unavailable GL backend.
        var event = new GlintColorizer.Event(kind, null, null, null, null, true, 0, false);
        VisualModules.GLINT.onRender(event, frame(), null, null);
        return event.cancelled;
    }
    public static GlintColorizer.Frame frame() {
        return new GlintColorizer.Frame(VisualEnvironment.width(), VisualEnvironment.height(), System::nanoTime, System::currentTimeMillis);
    }
    private record LayerColor(RenderLayer original, int argb) {}
    private static final java.util.Map<LayerColor, RenderLayer> LAYERS = new java.util.LinkedHashMap<>(128, .75f, true) {
        @Override protected boolean removeEldestEntry(java.util.Map.Entry<LayerColor, RenderLayer> entry) { return size() > 128; }
    };
    public static RenderLayer color(RenderLayer original) {
        if (!VisualModules.GLINT.enabled()) return original;
        return tintedLayer(original, VisualModules.GLINT.nativeGlintColor(frame()));
    }
    public static RenderLayer tintedLayer(RenderLayer original, int argb) {
        LayerColor key = new LayerColor(original, argb);
        // The vanilla glint shader has Position/UV0 only: color must be captured in the DRAW state,
        // not written to a vertex Color attribute which that shader never reads.
        return LAYERS.computeIfAbsent(key, k -> {
            float[][] previous = new float[1][];
            return new RenderLayer("renderhud_portable_glint_" + Integer.toHexString(k.argb),
                    original.getVertexFormat(), original.getDrawMode(), original.getExpectedBufferSize(), false, false,
                    () -> {
                        original.startDrawing(); previous[0] = RenderSystem.getShaderColor().clone();
                        RenderSystem.setShaderColor((k.argb >> 16 & 255) / 255f, (k.argb >> 8 & 255) / 255f,
                                (k.argb & 255) / 255f, (k.argb >>> 24) / 255f);
                        VisualEvidence.glintDraw(original, k.argb);
                    }, () -> {
                        original.endDrawing(); float[] color = previous[0];
                        RenderSystem.setShaderColor(color[0], color[1], color[2], color[3]);
                    }) {};
        });
    }
    public static int overlayArgb() {
        HitColor.Registry registry = new HitColor.Registry() {
            public HitColor.OverlayState overlayMod() { return VisualEnvironment.overlayState(); }
            public HitColor hitColor() { return VisualModules.HIT_COLOR; }
        };
        int abgr = HitColor.packedColor(0xb20000ff, () -> registry,
                new HitColor.ColorContext(VisualEnvironment.width(), VisualEnvironment.height(), System::nanoTime));
        return abgr & 0xff00ff00 | (abgr & 255) << 16 | (abgr >> 16 & 255);
    }
}
