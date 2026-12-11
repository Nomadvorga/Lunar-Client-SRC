package dev.renderhud.cosmetics.elytra;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.util.Objects;

/** Original wall-clock animator with an injectable clock; advances at most one sequence slot per call. */
public final class CloakElytraAnimation {
    /** Adapter for the original animation metadata bridge, including its indexed time lookups. */
    public interface Metadata {
        int frameHeight();
        int defaultFrameTicks();
        int sequenceLength();
        int frameIndex(int sequenceSlot);
        boolean hasFrameTime(int index);
        int frameTicks(int index);
    }

    private final Metadata metadata;
    private final int frameCount;
    private final boolean explicitSequence;
    private int sequenceSlot;
    private long lastUpdated;

    public CloakElytraAnimation(Metadata metadata, int originalAtlasHeight) {
        this.metadata = Objects.requireNonNull(metadata, "metadata");
        if (metadata.frameHeight() <= 0 || metadata.defaultFrameTicks() <= 0 || metadata.sequenceLength() < 0)
            throw new IllegalArgumentException("Invalid animation metadata");
        explicitSequence = metadata.sequenceLength() > 0;
        frameCount = explicitSequence ? metadata.sequenceLength() : originalAtlasHeight / metadata.frameHeight();
        if (originalAtlasHeight <= 0 || frameCount <= 0) throw new IllegalArgumentException("No animation frames");
    }

    public int frameCount() { return frameCount; }
    public int sequenceSlot() { return sequenceSlot; }
    public int frame() { return explicitSequence ? metadata.frameIndex(sequenceSlot) : sequenceSlot; }

    public int update(long nowMillis) {
        int currentFrame = frame();
        int ticks = explicitSequence && metadata.hasFrameTime(currentFrame)
                ? metadata.frameTicks(currentFrame) : metadata.defaultFrameTicks();
        if (ticks <= 0) throw new IllegalArgumentException("Nonpositive frame duration");
        if (nowMillis - lastUpdated >= (long)ticks * 50) {
            if (++sequenceSlot >= frameCount) sequenceSlot = 0;
            lastUpdated = nowMillis;
        }
        return frame();
    }

    public static Metadata vertical(int frameHeight, int frameTicks) {
        return new Metadata() {
            public int frameHeight() { return frameHeight; }
            public int defaultFrameTicks() { return frameTicks; }
            public int sequenceLength() { return 0; }
            public int frameIndex(int slot) { return slot; }
            public boolean hasFrameTime(int index) { return false; }
            public int frameTicks(int index) { return frameTicks; }
        };
    }

    /** Explicit vertical metadata only. Native bridge adapters can supply custom frame sequences. */
    public static Metadata decodeVertical(String mcmeta, int sourceWidth) {
        JsonObject animation = JsonParser.parseString(mcmeta).getAsJsonObject().getAsJsonObject("animation");
        if (animation == null || !animation.has("height"))
            throw new IllegalArgumentException("Explicit animation.height is required");
        if (animation.has("frames") && !animation.getAsJsonArray("frames").isEmpty())
            throw new UnsupportedOperationException("Custom frame lists require a metadata bridge adapter");
        if (animation.has("interpolate") && animation.get("interpolate").getAsBoolean())
            throw new UnsupportedOperationException("Interpolated texture frames");
        if (animation.has("width") && animation.get("width").getAsInt() != sourceWidth)
            throw new UnsupportedOperationException("Horizontal texture atlas");
        return vertical(animation.get("height").getAsInt(), animation.has("frametime") ? animation.get("frametime").getAsInt() : 1);
    }
}
