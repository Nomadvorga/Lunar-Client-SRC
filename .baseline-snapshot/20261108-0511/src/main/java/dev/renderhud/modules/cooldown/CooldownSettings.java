package dev.renderhud.modules.cooldown;

/** Settings exposed by the recovered cooldown HUD owner. */
public final class CooldownSettings {
    public boolean enabled = true;
    public float scale = 1.0f;
    public CooldownRenderPlan.Mode mode = CooldownRenderPlan.Mode.VERTICAL;
    public CooldownRenderPlan.TextPosition textPosition = CooldownRenderPlan.TextPosition.RIGHT;
    public int circleStartColor = 0x99595959;
    public int circleEndColor = 0xFFE5E5E5;
    public int edgeColor = 0xFF404040;
    public int textColor = 0xFFFFFFFF;

    public CooldownSettings copy() {
        CooldownSettings copy = new CooldownSettings();
        copy.enabled = enabled;
        copy.scale = scale;
        copy.mode = mode;
        copy.textPosition = textPosition;
        copy.circleStartColor = circleStartColor;
        copy.circleEndColor = circleEndColor;
        copy.edgeColor = edgeColor;
        copy.textColor = textColor;
        return copy;
    }

    public void normalize() {
        if (mode == null) mode = CooldownRenderPlan.Mode.VERTICAL;
        if (textPosition == null) textPosition = CooldownRenderPlan.TextPosition.RIGHT;
        scale = Float.isFinite(scale) ? Math.clamp(scale, 0.25f, 5.0f) : 1.0f;
    }
}
