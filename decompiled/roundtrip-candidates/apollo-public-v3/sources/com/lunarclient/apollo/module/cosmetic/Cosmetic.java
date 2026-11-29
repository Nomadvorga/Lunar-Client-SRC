/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.module.cosmetic;

import com.lunarclient.apollo.module.cosmetic.options.CosmeticOptions;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Range;

public final class Cosmetic {
    @Range(from=1L, to=0x7FFFFFFFL) int id;
    @Nullable
    CosmeticOptions options;

    @Generated
    Cosmetic(int n, @Nullable CosmeticOptions cosmeticOptions) {
        super();
        this.id = n;
        this.options = cosmeticOptions;
    }

    @Generated
    public static CosmeticBuilder builder() {
        return new CosmeticBuilder();
    }

    @Generated
    public int getId() {
        return this.id;
    }

    @Nullable
    @Generated
    public CosmeticOptions getOptions() {
        return this.options;
    }

    @Generated
    public static class CosmeticBuilder {
        @Generated
        private int id;
        @Generated
        private CosmeticOptions options;

        @Generated
        CosmeticBuilder() {
            super();
        }

        @Generated
        public CosmeticBuilder id(int n) {
            this.id = n;
            return this;
        }

        @Generated
        public CosmeticBuilder options(@Nullable CosmeticOptions cosmeticOptions) {
            this.options = cosmeticOptions;
            return this;
        }

        @Generated
        public Cosmetic build() {
            return new Cosmetic(this.id, this.options);
        }

        @Generated
        public String toString() {
            return "Cosmetic.CosmeticBuilder(id=" + this.id + ", options=" + this.options + ")";
        }
    }
}

