/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 *  lombok.Generated
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.io.File;
import lombok.Generated;

@OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=6)
public interface CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    public int bridge$getWidth();

    public int bridge$getHeight();

    public void bridge$checkAllocated();

    public long bridge$getPixels();

    public long bridge$size();

    public void bridge$close();

    public void bridge$writeToFile(File var1);

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$getFormat();

    public static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        RGBA(4, true, true, true, false, true, 0, 8, 16, 255, 24, true),
        RGB(3, true, true, true, false, false, 0, 8, 16, 255, 255, true),
        LUMINANCE_ALPHA(2, false, false, false, true, true, 255, 255, 255, 0, 8, true),
        LUMINANCE(1, false, false, false, true, false, 0, 0, 0, 0, 255, true);

        final private int components;
        final private boolean hasRed;
        final private boolean hasGreen;
        final private boolean hasBlue;
        final private boolean hasLuminance;
        final private boolean hasAlpha;
        final private int redOffset;
        final private int greenOffset;
        final private int blueOffset;
        final private int luminanceOffset;
        final private int alphaOffset;
        final private boolean supportedByStb;

        public boolean hasLuminanceOrRed() {
            return this.hasLuminance || this.hasRed;
        }

        public boolean hasLuminanceOrGreen() {
            return this.hasLuminance || this.hasGreen;
        }

        public boolean hasLuminanceOrBlue() {
            return this.hasLuminance || this.hasBlue;
        }

        public boolean hasLuminanceOrAlpha() {
            return this.hasLuminance || this.hasAlpha;
        }

        public int luminanceOrRedOffset() {
            return this.hasLuminance ? this.luminanceOffset : this.redOffset;
        }

        public int luminanceOrGreenOffset() {
            return this.hasLuminance ? this.luminanceOffset : this.greenOffset;
        }

        public int luminanceOrBlueOffset() {
            return this.hasLuminance ? this.luminanceOffset : this.blueOffset;
        }

        public int luminanceOrAlphaOffset() {
            return this.hasLuminance ? this.luminanceOffset : this.alphaOffset;
        }

        public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC getStbFormat(int n) {
            return switch (n) {
                case 1 -> LUMINANCE;
                case 2 -> LUMINANCE_ALPHA;
                case 3 -> RGB;
                default -> RGBA;
            };
        }

        @Generated
        public int components() {
            return this.components;
        }

        @Generated
        public boolean hasRed() {
            return this.hasRed;
        }

        @Generated
        public boolean hasGreen() {
            return this.hasGreen;
        }

        @Generated
        public boolean hasBlue() {
            return this.hasBlue;
        }

        @Generated
        public boolean hasLuminance() {
            return this.hasLuminance;
        }

        @Generated
        public boolean hasAlpha() {
            return this.hasAlpha;
        }

        @Generated
        public int redOffset() {
            return this.redOffset;
        }

        @Generated
        public int greenOffset() {
            return this.greenOffset;
        }

        @Generated
        public int blueOffset() {
            return this.blueOffset;
        }

        @Generated
        public int luminanceOffset() {
            return this.luminanceOffset;
        }

        @Generated
        public int alphaOffset() {
            return this.alphaOffset;
        }

        @Generated
        public boolean supportedByStb() {
            return this.supportedByStb;
        }

        @Generated
        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n2, boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, int n3, int n4, int n5, int n6, int n7, boolean bl6) {
            this.components = n2;
            this.hasRed = bl;
            this.hasGreen = bl2;
            this.hasBlue = bl3;
            this.hasLuminance = bl4;
            this.hasAlpha = bl5;
            this.redOffset = n3;
            this.greenOffset = n4;
            this.blueOffset = n5;
            this.luminanceOffset = n6;
            this.alphaOffset = n7;
            this.supportedByStb = bl6;
        }

        static {
        }
    }
}

