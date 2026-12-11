package dev.renderhud.cosmetics.cloth;

import com.google.gson.JsonObject;

/** Uniform, sequential .mcmeta atlas cells; no image decoding or texture registration. */
public record UniformCloakAtlas(int width, int height, int frameWidth, int frameHeight, int frameTicks) {
    public UniformCloakAtlas {
        if (width <= 0 || height <= 0 || frameWidth <= 0 || frameHeight <= 0 || frameTicks <= 0
                || width % frameWidth != 0 || height % frameHeight != 0) {
            throw new IllegalArgumentException("Nonintegral or nonpositive cloak atlas layout");
        }
        if ((long) (width / frameWidth) * (height / frameHeight) > Integer.MAX_VALUE) {
            throw new IllegalArgumentException("Too many cloak atlas frames");
        }
    }

    public record Frame(int index, int x, int y, int width, int height, int atlasWidth, int atlasHeight) {
        public float u(float frameU) { return ((float) x + frameU * width) / atlasWidth; }
        public float v(float frameV) { return ((float) y + frameV * height) / atlasHeight; }
    }

    /**
     * Requires explicit width/height/frametime, as supplied by resource 9433.
     * A native animation loader must handle other metadata forms separately.
     */
    public static UniformCloakAtlas fromExplicitMetadata(int width, int height, JsonObject mcmeta) {
        if (mcmeta == null || !mcmeta.has("animation") || !mcmeta.get("animation").isJsonObject()) {
            throw new IllegalArgumentException("Missing cloak animation metadata");
        }
        JsonObject animation = mcmeta.getAsJsonObject("animation");
        if (!animation.has("width") || !animation.has("height") || !animation.has("frametime")
                || animation.has("frames") || animation.has("interpolate") && animation.get("interpolate").getAsBoolean()) {
            throw new IllegalArgumentException("Unsupported cloak animation metadata; use the native animation loader");
        }
        return new UniformCloakAtlas(width, height, integer(animation, "width"),
                integer(animation, "height"), integer(animation, "frametime"));
    }

    public int columns() { return width / frameWidth; }
    public int rows() { return height / frameHeight; }
    public int frameCount() { return columns() * rows(); }

    /** gameTicks uses Minecraft's 20 Hz tick unit, relative to the caller's animation origin. */
    public Frame frameAtTick(long gameTicks) {
        long period = (long) frameCount() * frameTicks;
        return frame((int) (Math.floorMod(gameTicks, period) / frameTicks));
    }

    public Frame frame(int index) {
        if (index < 0 || index >= frameCount()) throw new IndexOutOfBoundsException("Cloak frame " + index);
        return new Frame(index, index % columns() * frameWidth, index / columns() * frameHeight,
                frameWidth, frameHeight, width, height);
    }

    private static int integer(JsonObject object, String key) {
        try {
            return object.get(key).getAsBigDecimal().intValueExact();
        } catch (ArithmeticException | NumberFormatException e) {
            throw new IllegalArgumentException("Cloak animation " + key + " must be an integer", e);
        }
    }
}
