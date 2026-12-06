package dev.lunarmodules.modules.blockoutline;

import dev.lunarmodules.core.ChromaColor;
import java.awt.Color;
import java.util.Objects;
import java.util.Properties;
import java.util.function.LongSupplier;

/** Exact source keys/defaults; callbacks on mode selection deliberately retain chroma when leaving rainbow. */
public final class BlockOutlineSettings {
    public enum OutlineMode {
        STATIC("outlineModeStatic"), RAINBOW("outlineModeRainbow"), BLEND("outlineModeBlend");
        public final String id; OutlineMode(String id) { this.id = id; }
    }
    public enum OverlayMode {
        STATIC("outlineModeStatic"), RAINBOW("outlineModeRainbow"), BLEND("outlineModeBlend"),
        INVERTED("outlineModeInverted"), DARKEN("outlineModeDarken");
        public final String id; OverlayMode(String id) { this.id = id; }
    }
    public record ColorContext(float scaledWidth, float scaledHeight, LongSupplier sourceNanos) {
        public ColorContext { Objects.requireNonNull(sourceNanos); }
    }
    public static final class ColorSetting {
        private final int defaultArgb;
        public int argb;
        public boolean chroma;
        private int chromaSpeed = 40;
        public ChromaColor.Type chromaType = ChromaColor.Type.WAVE;
        public ColorSetting(int argb) { defaultArgb = this.argb = argb; }
        public int chromaSpeed() { return chromaSpeed; }
        public void chromaSpeed(int value) { chromaSpeed = Math.max(1, Math.min(100, value)); }
        public int sample(float position, ColorContext context) {
            if (!chroma) return argb;
            Objects.requireNonNull(context, "chroma source clock/resolution");
            float r = (argb >> 16 & 255) / 255.0f, g = (argb >> 8 & 255) / 255.0f, b = (argb & 255) / 255.0f;
            float[] hsb = Color.RGBtoHSB((int)(r * 255.0f), (int)(g * 255.0f), (int)(b * 255.0f), null);
            return new ChromaColor(chromaType, chromaSpeed, (argb >>> 24) / 255.0f, hsb[1], hsb[2],
                    context.scaledWidth, context.scaledHeight, context.sourceNanos).at(position);
        }
        public float red(float p, ColorContext c) { return (sample(p, c) >> 16 & 255) / 255.0f; }
        public float green(float p, ColorContext c) { return (sample(p, c) >> 8 & 255) / 255.0f; }
        public float blue(float p, ColorContext c) { return (sample(p, c) & 255) / 255.0f; }
        public float alpha(float p, ColorContext c) { return (sample(p, c) >>> 24) / 255.0f; }
        private void save(Properties p, String key) {
            p.setProperty(key, "" + argb); p.setProperty(key + ".chroma", "" + chroma);
            p.setProperty(key + ".chromaSpeed", "" + chromaSpeed); p.setProperty(key + ".chromaType", chromaType.name());
        }
        private void load(Properties p, String key) {
            if (p.containsKey(key)) argb = Integer.parseInt(p.getProperty(key));
            chroma = bool(p, key + ".chroma", chroma);
            if (p.containsKey(key + ".chromaSpeed")) chromaSpeed(Integer.parseInt(p.getProperty(key + ".chromaSpeed")));
            if (p.containsKey(key + ".chromaType")) chromaType = ChromaColor.Type.valueOf(p.getProperty(key + ".chromaType"));
        }
        public void reset() { argb = defaultArgb; chroma = false; chromaSpeed = 40; chromaType = ChromaColor.Type.WAVE; }
    }

    public boolean enabled;
    public boolean blockOutline = true, blockOutlineInterpolateAlpha, blockOutlineAccurate = true, blockOutlineTraversal;
    public boolean blockOverlay, blockOverlayInterpolateAlpha, blockOverlayAccurate = true, blockOverlayTraversal;
    public boolean blockOutlineSide, blockOutlineShowHiddenFoliage = true, blockOutlineMultiBlock = true, showInSpectator;
    private float blockOutlineWidth = 2.0f, blockOutlineTraversalSpeed = 1.0f, blockOverlayTraversalSpeed = 1.0f;
    private OutlineMode blockOutlineMode = OutlineMode.STATIC;
    private OverlayMode blockOverlayMode = OverlayMode.STATIC;
    public final ColorSetting blockOutlineColor = new ColorSetting(0x66000000), blockOutlineColorEnd = new ColorSetting(0x66000000);
    public final ColorSetting blockOverlayColor = new ColorSetting(0x1a000000), blockOverlayColorEnd = new ColorSetting(0x1a000000);
    public float blockOutlineWidth() { return blockOutlineWidth; }
    public void blockOutlineWidth(float v) { blockOutlineWidth = clamp(v, 1.0f, 10.0f); }
    public float blockOutlineTraversalSpeed() { return blockOutlineTraversalSpeed; }
    public void blockOutlineTraversalSpeed(float v) { blockOutlineTraversalSpeed = clamp(v, 0.15f, 5.0f); }
    public float blockOverlayTraversalSpeed() { return blockOverlayTraversalSpeed; }
    public void blockOverlayTraversalSpeed(float v) { blockOverlayTraversalSpeed = clamp(v, 0.15f, 5.0f); }
    public OutlineMode blockOutlineMode() { return blockOutlineMode; }
    public void blockOutlineMode(OutlineMode v) { blockOutlineMode = Objects.requireNonNull(v); if (v == OutlineMode.RAINBOW) blockOutlineColor.chroma = true; }
    public OverlayMode blockOverlayMode() { return blockOverlayMode; }
    public void blockOverlayMode(OverlayMode v) { blockOverlayMode = Objects.requireNonNull(v); if (v == OverlayMode.RAINBOW) blockOverlayColor.chroma = true; }
    public boolean outlineTraversalControlHidden() { return blockOutlineMode != OutlineMode.RAINBOW && blockOutlineMode != OutlineMode.BLEND; }
    public boolean overlayTraversalControlHidden() { return blockOverlayMode != OverlayMode.RAINBOW && blockOverlayMode != OverlayMode.BLEND; }
    public boolean overlayColorControlHidden() { return blockOverlayMode == OverlayMode.INVERTED || blockOverlayMode == OverlayMode.DARKEN; }
    public boolean outlineEndColorControlHidden() { return blockOutlineMode != OutlineMode.BLEND; }
    public boolean overlayEndColorAndAlphaControlHidden() { return blockOverlayMode != OverlayMode.BLEND; }
    public boolean outlineChromaControlHidden() { return blockOutlineMode != OutlineMode.RAINBOW; }
    public boolean overlayChromaControlHidden() { return blockOverlayMode != OverlayMode.RAINBOW; }
    private static float clamp(float v, float lo, float hi) { if (Float.compare(v, lo) < 0) v = lo; if (Float.compare(v, hi) > 0) v = hi; return v; }
    private static boolean bool(Properties p, String key, boolean fallback) { return p.containsKey(key) ? Boolean.parseBoolean(p.getProperty(key)) : fallback; }
    public Properties save() {
        Properties p = new Properties();
        p.setProperty("enabled", "" + enabled);
        p.setProperty("blockOutline", "" + blockOutline); p.setProperty("blockOutlineWidth", "" + blockOutlineWidth);
        p.setProperty("blockOutlineMode", blockOutlineMode.name());
        p.setProperty("blockOutlineInterpolateAlpha", "" + blockOutlineInterpolateAlpha); p.setProperty("blockOutlineAccurate", "" + blockOutlineAccurate);
        p.setProperty("blockOutlineTraversal", "" + blockOutlineTraversal); p.setProperty("blockOutlineTraversalSpeed", "" + blockOutlineTraversalSpeed);
        p.setProperty("blockOverlay", "" + blockOverlay); p.setProperty("blockOverlayMode", blockOverlayMode.name());
        p.setProperty("blockOverlayInterpolateAlpha", "" + blockOverlayInterpolateAlpha); p.setProperty("blockOverlayAccurate", "" + blockOverlayAccurate);
        p.setProperty("blockOverlayTraversal", "" + blockOverlayTraversal); p.setProperty("blockOverlayTraversalSpeed", "" + blockOverlayTraversalSpeed);
        p.setProperty("blockOutlineSide", "" + blockOutlineSide); p.setProperty("blockOutlineShowHiddenFoliage", "" + blockOutlineShowHiddenFoliage);
        p.setProperty("blockOutlineMultiBlock", "" + blockOutlineMultiBlock); p.setProperty("showInSpectator", "" + showInSpectator);
        blockOutlineColor.save(p, "blockOutlineColor"); blockOutlineColorEnd.save(p, "blockOutlineColorEnd");
        blockOverlayColor.save(p, "blockOverlayColor"); blockOverlayColorEnd.save(p, "blockOverlayColorEnd"); return p;
    }
    public void load(Properties p) {
        Objects.requireNonNull(p);
        enabled = bool(p, "enabled", enabled); blockOutline = bool(p, "blockOutline", blockOutline); blockOverlay = bool(p, "blockOverlay", blockOverlay);
        blockOutlineInterpolateAlpha = bool(p, "blockOutlineInterpolateAlpha", blockOutlineInterpolateAlpha);
        blockOutlineAccurate = bool(p, "blockOutlineAccurate", blockOutlineAccurate); blockOutlineTraversal = bool(p, "blockOutlineTraversal", blockOutlineTraversal);
        blockOverlayInterpolateAlpha = bool(p, "blockOverlayInterpolateAlpha", blockOverlayInterpolateAlpha);
        blockOverlayAccurate = bool(p, "blockOverlayAccurate", blockOverlayAccurate); blockOverlayTraversal = bool(p, "blockOverlayTraversal", blockOverlayTraversal);
        blockOutlineSide = bool(p, "blockOutlineSide", blockOutlineSide); blockOutlineShowHiddenFoliage = bool(p, "blockOutlineShowHiddenFoliage", blockOutlineShowHiddenFoliage);
        blockOutlineMultiBlock = bool(p, "blockOutlineMultiBlock", blockOutlineMultiBlock); showInSpectator = bool(p, "showInSpectator", showInSpectator);
        if (p.containsKey("blockOutlineWidth")) blockOutlineWidth(Float.parseFloat(p.getProperty("blockOutlineWidth")));
        if (p.containsKey("blockOutlineTraversalSpeed")) blockOutlineTraversalSpeed(Float.parseFloat(p.getProperty("blockOutlineTraversalSpeed")));
        if (p.containsKey("blockOverlayTraversalSpeed")) blockOverlayTraversalSpeed(Float.parseFloat(p.getProperty("blockOverlayTraversalSpeed")));
        if (p.containsKey("blockOutlineMode")) blockOutlineMode(OutlineMode.valueOf(p.getProperty("blockOutlineMode")));
        if (p.containsKey("blockOverlayMode")) blockOverlayMode(OverlayMode.valueOf(p.getProperty("blockOverlayMode")));
        blockOutlineColor.load(p, "blockOutlineColor"); blockOutlineColorEnd.load(p, "blockOutlineColorEnd");
        blockOverlayColor.load(p, "blockOverlayColor"); blockOverlayColorEnd.load(p, "blockOverlayColorEnd");
    }
    public void reset() {
        load(new BlockOutlineSettings().save());
    }
    /** C_02779 migration only: apply exactly once when the external migration framework selects that version. */
    public static int migrateLegacyOverlayValue(int value) {
        int alpha=(int)((value >>> 24)*0.25f);
        alpha=Math.max(0,Math.min(255,alpha));
        return alpha<<24 | value&0x00ffffff;
    }
}
