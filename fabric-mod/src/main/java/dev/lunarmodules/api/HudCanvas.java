package dev.lunarmodules.api;

/** Minecraft-independent drawing boundary. Widths, heights and coordinates are floats. */
public interface HudCanvas {
    float textWidth(String text);
    float fontHeight();

    /** Push, scale, then translate by the supplied unscaled coordinates. */
    void push(float x, float y, float scale);
    void pop();
    void fill(float x, float y, float width, float height, int argb);
    void text(String text, float x, float y, int argb, boolean shadow);

    /**
     * End position returned by the original font bridge. Override when the target
     * font rounds coordinates or advances differently. Vanilla's shadow adds one.
     */
    default float drawText(String text, float x, float y, int argb, boolean shadow) {
        text(text, x, y, argb, shadow);
        return x + textWidth(text) + (shadow ? 1.0f : 0.0f);
    }

    /** Corner order is TL, TR, BR, BL. A backend must explicitly support gradients. */
    default void gradient(float x, float y, float width, float height,
                          int topLeft, int topRight, int bottomRight, int bottomLeft) {
        if (topLeft != topRight || topLeft != bottomRight || topLeft != bottomLeft) {
            throw new UnsupportedOperationException("This canvas must implement gradient quads");
        }
        fill(x, y, width, height, topLeft);
    }
}
