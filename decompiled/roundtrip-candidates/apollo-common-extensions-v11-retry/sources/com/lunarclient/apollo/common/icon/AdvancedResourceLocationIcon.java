/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.common.icon;

import com.lunarclient.apollo.common.icon.Icon;
import lombok.Generated;
import org.jetbrains.annotations.Range;

public final class AdvancedResourceLocationIcon
extends Icon {
    String resourceLocation;
    @Range(from=0L, to=0x7FFFFFFFL) float width;
    @Range(from=0L, to=0x7FFFFFFFL) float height;
    @Range(from=0L, to=1L) float minU;
    @Range(from=0L, to=1L) float maxU;
    @Range(from=0L, to=1L) float minV;
    @Range(from=0L, to=1L) float maxV;

    @Generated
    AdvancedResourceLocationIcon(String string, float f, float f2, float f3, float f4, float f5, float f6) {
        super();
        this.resourceLocation = string;
        this.width = f;
        this.height = f2;
        this.minU = f3;
        this.maxU = f4;
        this.minV = f5;
        this.maxV = f6;
    }

    @Generated
    public static AdvancedResourceLocationIconBuilder builder() {
        return new AdvancedResourceLocationIconBuilder();
    }

    @Generated
    public String getResourceLocation() {
        return this.resourceLocation;
    }

    @Generated
    public float getWidth() {
        return this.width;
    }

    @Generated
    public float getHeight() {
        return this.height;
    }

    @Generated
    public float getMinU() {
        return this.minU;
    }

    @Generated
    public float getMaxU() {
        return this.maxU;
    }

    @Generated
    public float getMinV() {
        return this.minV;
    }

    @Generated
    public float getMaxV() {
        return this.maxV;
    }

    @Generated
    public static class AdvancedResourceLocationIconBuilder {
        @Generated
        private String resourceLocation;
        @Generated
        private float width;
        @Generated
        private float height;
        @Generated
        private float minU;
        @Generated
        private float maxU;
        @Generated
        private float minV;
        @Generated
        private float maxV;

        @Generated
        AdvancedResourceLocationIconBuilder() {
            super();
        }

        @Generated
        public AdvancedResourceLocationIconBuilder resourceLocation(String string) {
            this.resourceLocation = string;
            return this;
        }

        @Generated
        public AdvancedResourceLocationIconBuilder width(float f) {
            this.width = f;
            return this;
        }

        @Generated
        public AdvancedResourceLocationIconBuilder height(float f) {
            this.height = f;
            return this;
        }

        @Generated
        public AdvancedResourceLocationIconBuilder minU(float f) {
            this.minU = f;
            return this;
        }

        @Generated
        public AdvancedResourceLocationIconBuilder maxU(float f) {
            this.maxU = f;
            return this;
        }

        @Generated
        public AdvancedResourceLocationIconBuilder minV(float f) {
            this.minV = f;
            return this;
        }

        @Generated
        public AdvancedResourceLocationIconBuilder maxV(float f) {
            this.maxV = f;
            return this;
        }

        @Generated
        public AdvancedResourceLocationIcon build() {
            return new AdvancedResourceLocationIcon(this.resourceLocation, this.width, this.height, this.minU, this.maxU, this.minV, this.maxV);
        }

        @Generated
        public String toString() {
            return "AdvancedResourceLocationIcon.AdvancedResourceLocationIconBuilder(resourceLocation=" + this.resourceLocation + ", width=" + this.width + ", height=" + this.height + ", minU=" + this.minU + ", maxU=" + this.maxU + ", minV=" + this.minV + ", maxV=" + this.maxV + ")";
        }
    }
}

