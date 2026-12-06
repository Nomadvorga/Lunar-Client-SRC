package dev.lunarmodules.modules.onesevenvisuals;

import java.util.Objects;

/** C_03149's two real model passes and exact fixed-function restoration sequence. */
public final class GlintAnimation {
    public static final String TEXTURE = "textures/misc/enchanted_item_glint.png";
    public enum Mode { GUI, EQUIPPED_ARMOR, OTHER }
    public enum Overlay { INVENTORY_ONLY, NONE, OTHER }
    public enum Factor { SRC_COLOR, ONE, ZERO, SRC_ALPHA, ONE_MINUS_SRC_ALPHA }
    public enum Depth { EQUAL, LEQUAL }
    public enum MatrixMode { TEXTURE, MODELVIEW }
    public record Input(boolean cancelled, boolean colorizerHandled, Overlay overlay, Mode mode,
                        boolean armorEntityPresent, boolean hitColorEnabled, boolean colorArmor,
                        int hurtTime, float deathTime, boolean sourceM24948, boolean modelPresent) {}
    public interface Backend extends RenderMatrix {
        /** C_03149 sets cancellation before its first native state change or draw. */
        void cancelVanilla();
        long systemTimeMillis();
        void depthMask(boolean value); void depthFunction(Depth value);
        /** Exact unresolved native state calls: C_00471.m_01598 / m_01597 / m_01603. */
        void sourceM01241(); void sourceM01240(); void sourceM01245();
        void blend(Factor source, Factor destination);
        void separateBlend(Factor sourceRgb, Factor destinationRgb, Factor sourceAlpha, Factor destinationAlpha);
        void bindTexture(String resource); void matrixMode(MatrixMode mode);
        void renderModel(int color);
    }
    private GlintAnimation() {}
    /** C_04496.m_24948, including absent optional integration and custom-item policy. */
    public static boolean sourceGlintAllowed(boolean integrationPresent, boolean hasShaders,
                                             boolean shadowPass, boolean customItemsPresent, boolean customItemsUseGlint) {
        return !integrationPresent || (!hasShaders || !shadowPass) && (!customItemsPresent || customItemsUseGlint);
    }
    /** Return value is the resulting cancellation flag; missing backend fails only on a real model draw. */
    public static boolean render(Input i, boolean option, Backend backend) {
        if (i.cancelled() || !option || i.colorizerHandled()) return i.cancelled();
        if (i.overlay() == Overlay.INVENTORY_ONLY && i.mode() != Mode.GUI || i.overlay() == Overlay.NONE) return i.cancelled();
        if (i.mode() == Mode.EQUIPPED_ARMOR)
            return i.armorEntityPresent() && i.hitColorEnabled() && i.colorArmor() && (i.hurtTime() > 0 || i.deathTime() > 0.0F);
        if (!i.sourceM24948() || !i.modelPresent()) return i.cancelled();
        Backend b = Objects.requireNonNull(backend, "native glint model/state backend is required");
        b.cancelVanilla();
        b.depthMask(false); b.depthFunction(Depth.EQUAL); b.sourceM01241(); b.blend(Factor.SRC_COLOR, Factor.ONE);
        b.bindTexture(TEXTURE); b.sourceM01245(); b.separateBlend(Factor.SRC_COLOR, Factor.ONE, Factor.ONE, Factor.ZERO);
        b.matrixMode(MatrixMode.TEXTURE);
        float scale = i.mode() == Mode.GUI ? 8.0F : 4.0F;
        int color = i.mode() == Mode.GUI ? -7309112 : -11062661;
        try {
            float offset = (float) (b.systemTimeMillis() % 3000L) / 3000.0F / scale;
            b.push();
            try { b.scale(scale, scale, scale); b.translate(offset, 0.0, 0.0); b.rotate(-50, 0, 0, 1); b.renderModel(color); }
            finally { b.pop(); }
            offset = (float) (b.systemTimeMillis() % 4873L) / 4873.0F / scale;
            b.push();
            try {
                b.scale(scale, scale, scale);
                if (i.mode() != Mode.GUI) { b.translate(-offset, 0.0, 0.0); b.rotate(10, 0, 0, 1); }
                else { b.translate(offset, 0.0, 0.0); b.rotate(-50, 0, 0, 1); }
                b.renderModel(color);
            } finally { b.pop(); }
        } finally {
            b.matrixMode(MatrixMode.MODELVIEW); b.blend(Factor.SRC_ALPHA, Factor.ONE_MINUS_SRC_ALPHA); b.sourceM01240();
            b.depthFunction(Depth.LEQUAL); b.depthMask(true);
            b.separateBlend(Factor.SRC_ALPHA, Factor.ONE_MINUS_SRC_ALPHA, Factor.ONE, Factor.ZERO);
        }
        return true;
    }
}
