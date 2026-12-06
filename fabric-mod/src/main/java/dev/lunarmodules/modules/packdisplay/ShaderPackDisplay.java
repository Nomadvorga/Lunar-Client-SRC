package dev.lunarmodules.modules.packdisplay;

import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudSettings;
import java.util.Objects;

/** The source-owned SHADER_PACK_DISPLAY child; renderAt expects parent lifecycle gating. */
public final class ShaderPackDisplay {
    public static final String ID = "SHADER_PACK_DISPLAY";
    public static final class Settings {
        public final HudSettings hud = new HudSettings(0, 0, Anchor.TOP_RIGHT, PackDisplayModule.SIZE);
        public boolean displayPrefix = false, showIfNoShaders = false;
    }
    public record Input(boolean primaryAvailable, String primaryPack, String primaryPackNone,
                        boolean secondaryAvailable, String secondaryPack, boolean preview) {}
    public record Layout(float width, float height, String text, float textX, float textY) {}
    private final Settings settings;
    public ShaderPackDisplay() { this(new Settings()); }
    public ShaderPackDisplay(Settings settings) { this.settings = Objects.requireNonNull(settings); }
    public Settings settings() { return settings; }

    public String shaderPack(Input input) {
        if (input.primaryAvailable()) {
            return Objects.requireNonNull(input.primaryPackNone()).equals(input.primaryPack()) ? null : input.primaryPack();
        }
        if (input.secondaryAvailable()) return "(off)".equals(input.secondaryPack()) ? null : input.secondaryPack();
        return null;
    }

    /** Null corresponds to m_15193=false and mover dimensions 0x0. */
    public Layout renderAt(PackDisplayModule.Canvas canvas, PackDisplayModule.Services services,
                           Input input, float x, float y) {
        String pack = shaderPack(input);
        if (!input.preview() && pack == null && !settings.showIfNoShaders) return null;
        String text = (pack == null ? services.translation("noShaders") : pack).replace('+', ' ').replace(".zip", "");
        if (settings.displayPrefix) text = services.translation("shaderPack") + ": " + text;
        HudSettings hud = settings.hud;
        boolean brackets = !hud.background && hud.brackets;
        if (brackets) text = "[" + text + "]";
        float width = canvas.textWidth(text) + 8;
        float height = Math.max((int) canvas.fontHeight(), hud.backgroundHeight) + 4;
        if (hud.background) PackPainter.background(canvas,x,y,width,height,hud);
        float tx = x + 4, ty = y + (height - (int) canvas.fontHeight()) / 2;
        PackPainter.text(canvas,text,tx,ty,hud.textColor,hud.textColorEffect,hud,brackets);
        return new Layout(width, height, text, tx, ty);
    }
}
