/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.webosr.config;

import com.moonsworth.webosr.config.EngineConfig;

public final class UltralightConfig
extends EngineConfig {
    public String resourcePath = "resources/";
    public EffectQuality effectQuality = EffectQuality.MEDIUM;
    public FontHinting fontHinting = FontHinting.NORMAL;
    public double fontGamma = 1.8;
    public int sampleSizeGPU = 0;
    public int overrideMemorySize = 0;
    public int bitmapAlignment = 16;
    public double animationTimer = 0.016666666666666666;
    public double scrollTimer = 0.016666666666666666;
    public double recycleTimer = 4.0;

    public static enum EffectQuality {
        LOW,
        MEDIUM,
        HIGH;


        public static EffectQuality fromValue(int n) {
            return EffectQuality.values()[n];
        }

        public int toValue() {
            return this.ordinal();
        }
    }

    public static enum FontHinting {
        SMOOTH,
        NORMAL,
        MONOCHROME,
        NONE;


        public static FontHinting fromValue(int n) {
            return FontHinting.values()[n];
        }

        public int toValue() {
            return this.ordinal();
        }
    }
}

