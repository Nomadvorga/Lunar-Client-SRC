package dev.renderhud.cosmetics.render;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import java.util.ArrayList;
import java.util.List;

/** Source .mcmeta cell sizing, row-major frame selection and timing, independent of GL. */
public record CosmeticTextureFrames(int width, int height, int atlasWidth, int atlasHeight,
                                    List<Frame> frames, long duration, boolean interpolate) {
    public record Frame(int index, int ticks) {}
    public record Sample(int frame, int nextFrame, double blend) {}
    public CosmeticTextureFrames { frames = List.copyOf(frames); }

    public static CosmeticTextureFrames read(JsonObject metadata, int width, int height) {
        try { return decode(metadata, width, height); }
        catch (RuntimeException invalid) { throw new IllegalArgumentException("Invalid texture animation metadata", invalid); }
    }

    private static CosmeticTextureFrames decode(JsonObject metadata, int width, int height) {
        if (width <= 0 || height <= 0) throw new IllegalArgumentException("Invalid atlas dimensions");
        JsonObject animation = metadata == null ? null : metadata.getAsJsonObject("animation");
        if (animation == null) return new CosmeticTextureFrames(width, height, width, height, List.of(new Frame(0, 1)), 1, false);
        int frameWidth = animation.has("width") ? positive(animation.get("width"))
                : animation.has("height") ? width : Math.min(width, height);
        int frameHeight = animation.has("height") ? positive(animation.get("height"))
                : animation.has("width") ? height : Math.min(width, height);
        if (width % frameWidth != 0 || height % frameHeight != 0)
            throw new IllegalArgumentException("Atlas dimensions are not multiples of frame dimensions");
        int count = Math.multiplyExact(width / frameWidth, height / frameHeight);
        int ticks = animation.has("frametime") ? positive(animation.get("frametime")) : 1;
        var frames = new ArrayList<Frame>();
        if (animation.has("frames") && !animation.getAsJsonArray("frames").isEmpty()) {
            for (JsonElement raw : animation.getAsJsonArray("frames")) {
                int index = (raw.isJsonObject() ? raw.getAsJsonObject().get("index") : raw).getAsBigDecimal().intValueExact();
                int time = raw.isJsonObject() && raw.getAsJsonObject().has("time")
                        ? positive(raw.getAsJsonObject().get("time")) : ticks;
                if (index < 0 || index >= count) throw new IllegalArgumentException("Invalid atlas frame index");
                frames.add(new Frame(index, time));
            }
        } else for (int i = 0; i < count; i++) frames.add(new Frame(i, ticks));
        long duration = 0;
        for (Frame frame : frames) duration = Math.addExact(duration, frame.ticks());
        return new CosmeticTextureFrames(frameWidth, frameHeight, width, height, frames, duration,
                animation.has("interpolate") && animation.get("interpolate").getAsBoolean());
    }

    public int frame(double elapsedTicks) {
        return sample(elapsedTicks).frame();
    }
    public int x(int frame) { return frame % (atlasWidth / width) * width; }
    public int y(int frame) { return frame / (atlasWidth / width) * height; }
    public Sample sample(double elapsedTicks) {
        if (!Double.isFinite(elapsedTicks)) throw new IllegalArgumentException("Non-finite texture time");
        double tick = elapsedTicks % duration;
        if (tick < 0) tick += duration;
        for (int i = 0; i < frames.size(); i++) {
            Frame frame = frames.get(i);
            if (tick < frame.ticks()) return new Sample(frame.index(), frames.get((i + 1) % frames.size()).index(),
                    interpolate ? Math.floor(tick) / frame.ticks() : 0);
            tick -= frame.ticks();
        }
        return new Sample(frames.get(frames.size() - 1).index(), frames.get(0).index(), 0);
    }
    private static int positive(JsonElement value) {
        int result = value.getAsBigDecimal().intValueExact();
        if (result <= 0) throw new IllegalArgumentException("Invalid animation timing or frame dimension");
        return result;
    }
}
