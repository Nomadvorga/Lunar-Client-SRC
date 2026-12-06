package dev.lunarmodules.modules.particlechanger;

import dev.lunarmodules.core.ChromaColor;
import java.awt.Color;
import java.util.Objects;
import java.util.Properties;
import java.util.function.LongSupplier;

/** C_02748: stored ARGB plus nested chroma options. No wall clock is invented. */
public record ColorOption(int argb, boolean chroma, int chromaSpeed, ChromaColor.Type chromaType) {
    public ColorOption {
        Objects.requireNonNull(chromaType);
        if (chromaSpeed < 1 || chromaSpeed > 100) throw new IllegalArgumentException("chromaSpeed: 1..100");
    }
    public ColorOption(int argb) { this(argb, false, 40, ChromaColor.Type.WAVE); }
    public int at(float position, float width, float height, LongSupplier sourceNanos) {
        if (!chroma) return argb;
        float[] hsb = Color.RGBtoHSB(argb >> 16 & 255, argb >> 8 & 255, argb & 255, null);
        return new ChromaColor(chromaType, chromaSpeed, (argb >>> 24) / 255.0f,
                hsb[1], hsb[2], width, height, Objects.requireNonNull(sourceNanos)).at(position);
    }
    public ColorOption withStoredArgb(int value) { return new ColorOption(value, chroma, chromaSpeed, chromaType); }
    public void save(Properties p, String key) {
        p.setProperty(key + ".hex", String.format("%08x", argb));
        p.setProperty(key + ".chroma", Boolean.toString(chroma));
        p.setProperty(key + ".chromaSpeed", Integer.toString(chromaSpeed));
        p.setProperty(key + ".chromaType", chromaType.name().toLowerCase(java.util.Locale.ROOT));
    }
    public static ColorOption load(Properties p, String key, ColorOption old) {
        return new ColorOption((int) Long.parseLong(p.getProperty(key + ".hex", String.format("%08x", old.argb)), 16),
                Boolean.parseBoolean(p.getProperty(key + ".chroma", Boolean.toString(old.chroma))),
                Integer.parseInt(p.getProperty(key + ".chromaSpeed", Integer.toString(old.chromaSpeed))),
                ChromaColor.Type.valueOf(p.getProperty(key + ".chromaType", old.chromaType.name()).toUpperCase(java.util.Locale.ROOT)));
    }
}
