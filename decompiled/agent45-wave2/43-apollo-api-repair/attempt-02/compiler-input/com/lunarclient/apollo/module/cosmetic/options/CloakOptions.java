/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.module.cosmetic.options;

import com.lunarclient.apollo.module.cosmetic.options.CosmeticOptions;
import lombok.Generated;

public final class CloakOptions
extends CosmeticOptions {
    boolean useClothPhysics;

    @Generated
    private static boolean $default$useClothPhysics() {
        return false;
    }

    @Generated
    CloakOptions(boolean bl) {
        super();
        this.useClothPhysics = bl;
    }

    @Generated
    public static CloakOptionsBuilder builder() {
        return new CloakOptionsBuilder();
    }

    @Generated
    public boolean isUseClothPhysics() {
        return this.useClothPhysics;
    }

    @Generated
    public static class CloakOptionsBuilder {
        @Generated
        private boolean useClothPhysics$set;
        @Generated
        private boolean useClothPhysics$value;

        @Generated
        CloakOptionsBuilder() {
            super();
        }

        @Generated
        public CloakOptionsBuilder useClothPhysics(boolean bl) {
            this.useClothPhysics$value = bl;
            this.useClothPhysics$set = true;
            return this;
        }

        @Generated
        public CloakOptions build() {
            boolean bl = this.useClothPhysics$value;
            if (!this.useClothPhysics$set) {
                bl = CloakOptions.$default$useClothPhysics();
            }
            return new CloakOptions(bl);
        }

        @Generated
        public String toString() {
            return "CloakOptions.CloakOptionsBuilder(useClothPhysics$value=" + this.useClothPhysics$value + ")";
        }
    }
}

