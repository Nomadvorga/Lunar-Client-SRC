/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.module.vignette;

import lombok.Generated;
import org.jetbrains.annotations.Range;

public final class Vignette {
    String resourceLocation;
    @Range(from=0L, to=1L) float opacity;

    @Generated
    Vignette(String string, float f) {
        super();
        this.resourceLocation = string;
        this.opacity = f;
    }

    @Generated
    public static VignetteBuilder builder() {
        return new VignetteBuilder();
    }

    @Generated
    public String getResourceLocation() {
        return this.resourceLocation;
    }

    @Generated
    public float getOpacity() {
        return this.opacity;
    }

    @Generated
    public static class VignetteBuilder {
        @Generated
        private String resourceLocation;
        @Generated
        private float opacity;

        @Generated
        VignetteBuilder() {
            super();
        }

        @Generated
        public VignetteBuilder resourceLocation(String string) {
            this.resourceLocation = string;
            return this;
        }

        @Generated
        public VignetteBuilder opacity(float f) {
            this.opacity = f;
            return this;
        }

        @Generated
        public Vignette build() {
            return new Vignette(this.resourceLocation, this.opacity);
        }

        @Generated
        public String toString() {
            return "Vignette.VignetteBuilder(resourceLocation=" + this.resourceLocation + ", opacity=" + this.opacity + ")";
        }
    }
}

