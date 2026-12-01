/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.module.cosmetic.options;

import com.lunarclient.apollo.module.cosmetic.options.CosmeticOptions;
import lombok.Generated;

public final class BodyOptions
extends CosmeticOptions {
    boolean showOverChestplate;
    boolean showOverLeggings;
    boolean showOverBoots;

    @Generated
    private static boolean $default$showOverChestplate() {
        return true;
    }

    @Generated
    private static boolean $default$showOverLeggings() {
        return true;
    }

    @Generated
    private static boolean $default$showOverBoots() {
        return true;
    }

    @Generated
    BodyOptions(boolean bl, boolean bl2, boolean bl3) {
        super();
        this.showOverChestplate = bl;
        this.showOverLeggings = bl2;
        this.showOverBoots = bl3;
    }

    @Generated
    public static BodyOptionsBuilder builder() {
        return new BodyOptionsBuilder();
    }

    @Generated
    public boolean isShowOverChestplate() {
        return this.showOverChestplate;
    }

    @Generated
    public boolean isShowOverLeggings() {
        return this.showOverLeggings;
    }

    @Generated
    public boolean isShowOverBoots() {
        return this.showOverBoots;
    }

    @Generated
    public static class BodyOptionsBuilder {
        @Generated
        private boolean showOverChestplate$set;
        @Generated
        private boolean showOverChestplate$value;
        @Generated
        private boolean showOverLeggings$set;
        @Generated
        private boolean showOverLeggings$value;
        @Generated
        private boolean showOverBoots$set;
        @Generated
        private boolean showOverBoots$value;

        @Generated
        BodyOptionsBuilder() {
            super();
        }

        @Generated
        public BodyOptionsBuilder showOverChestplate(boolean bl) {
            this.showOverChestplate$value = bl;
            this.showOverChestplate$set = true;
            return this;
        }

        @Generated
        public BodyOptionsBuilder showOverLeggings(boolean bl) {
            this.showOverLeggings$value = bl;
            this.showOverLeggings$set = true;
            return this;
        }

        @Generated
        public BodyOptionsBuilder showOverBoots(boolean bl) {
            this.showOverBoots$value = bl;
            this.showOverBoots$set = true;
            return this;
        }

        @Generated
        public BodyOptions build() {
            boolean bl = this.showOverChestplate$value;
            if (!this.showOverChestplate$set) {
                bl = BodyOptions.$default$showOverChestplate();
            }
            boolean bl2 = this.showOverLeggings$value;
            if (!this.showOverLeggings$set) {
                bl2 = BodyOptions.$default$showOverLeggings();
            }
            boolean bl3 = this.showOverBoots$value;
            if (!this.showOverBoots$set) {
                bl3 = BodyOptions.$default$showOverBoots();
            }
            return new BodyOptions(bl, bl2, bl3);
        }

        @Generated
        public String toString() {
            return "BodyOptions.BodyOptionsBuilder(showOverChestplate$value=" + this.showOverChestplate$value + ", showOverLeggings$value=" + this.showOverLeggings$value + ", showOverBoots$value=" + this.showOverBoots$value + ")";
        }
    }
}

