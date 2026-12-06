package dev.lunarmodules.core;

import java.util.Objects;
import java.util.function.Predicate;

/** Typed scalar-HUD options. Module constructors must supply their own dimensions and defaults. */
public final class HudSettings {
    public boolean enabled;
    public float x, y, scale = 1.0f;
    public Anchor anchor = Anchor.TOP_LEFT;
    public boolean background = true, brackets = true;
    public boolean staticBackgroundWidth = true, staticBackgroundHeight = true;
    public int backgroundWidth = 56, backgroundHeight = 18;
    public boolean border, textShadow = true;
    public int textColor = -1, bracketColor = -1;
    public int backgroundColor = 1862270976, borderColor = -1627389952;
    public float borderThickness = 0.5f;
    public TextAlignment textAlignment = TextAlignment.CENTER;

    /** Source C_04307 policy overrides; null delegates to the corresponding user option. */
    public Boolean backgroundOverride, bracketsOverride, staticBackgroundHeightOverride;
    public Predicate<String> staticBackgroundWidthOverride;
    public HudColor textColorEffect, bracketColorEffect, backgroundColorEffect, borderColorEffect;

    /** Zero leaves alignment to the adapter; positive selects the original grid rounding operation. */
    public double positionGridFactor;
    private long backgroundSizeRevision;

    public HudSettings() {}
    public HudSettings(float x, float y, Anchor anchor, HudSize size) {
        this.x = x;
        this.y = y;
        this.anchor = Objects.requireNonNull(anchor);
        this.backgroundWidth = size.width();
        this.backgroundHeight = size.height();
    }

    public boolean effectiveBackground() { return backgroundOverride == null ? background : backgroundOverride; }
    public boolean effectiveBrackets() {
        return !effectiveBackground() && (bracketsOverride == null ? brackets : bracketsOverride);
    }
    public boolean effectiveStaticWidth(String content) {
        return staticBackgroundWidthOverride == null ? staticBackgroundWidth : staticBackgroundWidthOverride.test(content);
    }
    public boolean effectiveStaticHeight() {
        return staticBackgroundHeightOverride == null ? staticBackgroundHeight : staticBackgroundHeightOverride;
    }

    /** C_04338 backgroundWidth/backgroundHeight option callbacks publish both dimensions immediately. */
    public void setBackgroundSize(int width, int height) {
        backgroundWidth = width;
        backgroundHeight = height;
        backgroundSizeRevision++;
    }

    public long backgroundSizeRevision() { return backgroundSizeRevision; }
}
