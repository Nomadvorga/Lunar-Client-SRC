/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.module.cosmetic.options;

import com.lunarclient.apollo.module.cosmetic.options.CosmeticOptions;
import lombok.Generated;

public final class PetOptions
extends CosmeticOptions {
    boolean flipShoulder;

    @Generated
    private static boolean $default$flipShoulder() {
        return false;
    }

    @Generated
    PetOptions(boolean bl) {
        super();
        this.flipShoulder = bl;
    }

    @Generated
    public static PetOptionsBuilder builder() {
        return new PetOptionsBuilder();
    }

    @Generated
    public boolean isFlipShoulder() {
        return this.flipShoulder;
    }

    @Generated
    public static class PetOptionsBuilder {
        @Generated
        private boolean flipShoulder$set;
        @Generated
        private boolean flipShoulder$value;

        @Generated
        PetOptionsBuilder() {
            super();
        }

        @Generated
        public PetOptionsBuilder flipShoulder(boolean bl) {
            this.flipShoulder$value = bl;
            this.flipShoulder$set = true;
            return this;
        }

        @Generated
        public PetOptions build() {
            boolean bl = this.flipShoulder$value;
            if (!this.flipShoulder$set) {
                bl = PetOptions.$default$flipShoulder();
            }
            return new PetOptions(bl);
        }

        @Generated
        public String toString() {
            return "PetOptions.PetOptionsBuilder(flipShoulder$value=" + this.flipShoulder$value + ")";
        }
    }
}

