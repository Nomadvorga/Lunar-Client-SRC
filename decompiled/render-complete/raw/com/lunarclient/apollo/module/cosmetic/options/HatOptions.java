/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.module.cosmetic.options;

import com.lunarclient.apollo.module.cosmetic.options.CosmeticOptions;
import lombok.Generated;

public final class HatOptions
extends CosmeticOptions {
    boolean showOverHelmet;
    boolean showOverSkinLayer;
    float heightOffset;

    @Generated
    private static boolean $default$showOverHelmet() {
        return true;
    }

    @Generated
    private static boolean $default$showOverSkinLayer() {
        return true;
    }

    @Generated
    private static float $default$heightOffset() {
        return 0.0f;
    }

    @Generated
    HatOptions(boolean bl, boolean bl2, float f) {
        super();
        this.showOverHelmet = bl;
        this.showOverSkinLayer = bl2;
        this.heightOffset = f;
    }

    @Generated
    public static HatOptionsBuilder builder() {
        return new HatOptionsBuilder();
    }

    @Generated
    public boolean isShowOverHelmet() {
        return this.showOverHelmet;
    }

    @Generated
    public boolean isShowOverSkinLayer() {
        return this.showOverSkinLayer;
    }

    @Generated
    public float getHeightOffset() {
        return this.heightOffset;
    }

    @Generated
    public static class HatOptionsBuilder {
        @Generated
        private boolean showOverHelmet$set;
        @Generated
        private boolean showOverHelmet$value;
        @Generated
        private boolean showOverSkinLayer$set;
        @Generated
        private boolean showOverSkinLayer$value;
        @Generated
        private boolean heightOffset$set;
        @Generated
        private float heightOffset$value;

        @Generated
        HatOptionsBuilder() {
            super();
        }

        @Generated
        public HatOptionsBuilder showOverHelmet(boolean bl) {
            this.showOverHelmet$value = bl;
            this.showOverHelmet$set = true;
            return this;
        }

        @Generated
        public HatOptionsBuilder showOverSkinLayer(boolean bl) {
            this.showOverSkinLayer$value = bl;
            this.showOverSkinLayer$set = true;
            return this;
        }

        @Generated
        public HatOptionsBuilder heightOffset(float f) {
            this.heightOffset$value = f;
            this.heightOffset$set = true;
            return this;
        }

        @Generated
        public HatOptions build() {
            boolean bl = this.showOverHelmet$value;
            if (!this.showOverHelmet$set) {
                bl = HatOptions.$default$showOverHelmet();
            }
            boolean bl2 = this.showOverSkinLayer$value;
            if (!this.showOverSkinLayer$set) {
                bl2 = HatOptions.$default$showOverSkinLayer();
            }
            float f = this.heightOffset$value;
            if (!this.heightOffset$set) {
                f = HatOptions.$default$heightOffset();
            }
            return new HatOptions(bl, bl2, f);
        }

        @Generated
        public String toString() {
            return "HatOptions.HatOptionsBuilder(showOverHelmet$value=" + this.showOverHelmet$value + ", showOverSkinLayer$value=" + this.showOverSkinLayer$value + ", heightOffset$value=" + this.heightOffset$value + ")";
        }
    }
}

