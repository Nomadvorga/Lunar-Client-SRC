package dev.renderhud.deobfuscated.postprocessing;

import dev.lunarmodules.core.ChromaColor;
import dev.lunarmodules.modules.motionblur.MotionBlur;

import java.util.Locale;
import java.util.Objects;
import java.util.Properties;

/** Editable scalar facades for portable settings whose original fields are private. */
public final class PostProcessingOptions {
    private PostProcessingOptions() {}

    public interface Options { Properties properties(); }

    public static final class Color implements Options {
        public boolean enabled, grayscale;
        public float colorSaturationSaturation = 5, colorSaturationHue;
        public float colorSaturationContrast = 5, colorSaturationBrightness = 5;

        public Properties properties() {
            range("colorSaturationSaturation", colorSaturationSaturation, 0, 10);
            range("colorSaturationHue", colorSaturationHue, 0, 10);
            range("colorSaturationContrast", colorSaturationContrast, 0, 10);
            range("colorSaturationBrightness", colorSaturationBrightness, 0, 10);
            Properties p = new Properties();
            put(p, "enabled", enabled); put(p, "grayscale", grayscale);
            put(p, "colorSaturationSaturation", colorSaturationSaturation); put(p, "colorSaturationHue", colorSaturationHue);
            put(p, "colorSaturationContrast", colorSaturationContrast); put(p, "colorSaturationBrightness", colorSaturationBrightness);
            return p;
        }
    }

    public static final class Motion implements Options {
        public boolean enabled;
        public int value = 5;
        public MotionBlur.Type type = MotionBlur.Type.V3;

        public Properties properties() {
            range("value", value, 1, 10);
            Properties p = new Properties();
            put(p, "enabled", enabled); put(p, "value", value);
            put(p, "type", Objects.requireNonNull(type, "type").configId());
            return p;
        }
    }

    public static final class Menu implements Options {
        public boolean enabled = true;
        public int blurStrength = 4;
        public boolean blurLunarToggle = true, blurInventoryToggle = true, blurPauseToggle = true;
        public int blurLunarBackground, blurInventoryBackground = 1862270976, blurPauseBackground = 1862270976;
        public boolean blurLunarChroma, blurInventoryChroma, blurPauseChroma;
        public int blurLunarChromaSpeed = 40, blurInventoryChromaSpeed = 40, blurPauseChromaSpeed = 40;
        public ChromaColor.Type blurLunarChromaType = ChromaColor.Type.WAVE;
        public ChromaColor.Type blurInventoryChromaType = ChromaColor.Type.WAVE;
        public ChromaColor.Type blurPauseChromaType = ChromaColor.Type.WAVE;

        public Properties properties() {
            range("blurStrength", blurStrength, 0, 20);
            Properties p = new Properties(); put(p, "enabled", enabled); put(p, "blurStrength", blurStrength);
            screen(p, "Lunar", blurLunarToggle, blurLunarBackground, blurLunarChroma, blurLunarChromaSpeed, blurLunarChromaType);
            screen(p, "Inventory", blurInventoryToggle, blurInventoryBackground, blurInventoryChroma, blurInventoryChromaSpeed, blurInventoryChromaType);
            screen(p, "Pause", blurPauseToggle, blurPauseBackground, blurPauseChroma, blurPauseChromaSpeed, blurPauseChromaType);
            return p;
        }

        private static void screen(Properties p, String name, boolean enabled, int color, boolean chroma,
                                   int speed, ChromaColor.Type type) {
            range("blur" + name + "ChromaSpeed", speed, 1, 100);
            String key = "blur" + name;
            put(p, key + "Toggle", enabled); put(p, key + "Background", color);
            put(p, key + "Background.chroma", chroma); put(p, key + "Background.chromaSpeed", speed);
            put(p, key + "Background.chromaType", Objects.requireNonNull(type, key + "ChromaType").name().toLowerCase(Locale.ROOT));
        }
    }

    private static void range(String name, float value, int min, int max) {
        if (!Float.isFinite(value) || value < min || value > max)
            throw new IllegalArgumentException(name + ": " + min + ".." + max);
    }
    private static void put(Properties p, String key, Object value) { p.setProperty(key, String.valueOf(value)); }
}
