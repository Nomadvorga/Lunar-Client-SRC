/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.client.mod;

import com.lunarclient.apollo.client.mod.LunarClientModType;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public final class LunarClientMod {
    String id;
    @Nullable
    String displayName;
    @Nullable
    String version;
    LunarClientModType type;

    @Generated
    LunarClientMod(String string, @Nullable String string2, @Nullable String string3, LunarClientModType lunarClientModType) {
        super();
        this.id = string;
        this.displayName = string2;
        this.version = string3;
        this.type = lunarClientModType;
    }

    @Generated
    public static LunarClientModBuilder builder() {
        return new LunarClientModBuilder();
    }

    @Generated
    public String getId() {
        return this.id;
    }

    @Nullable
    @Generated
    public String getDisplayName() {
        return this.displayName;
    }

    @Nullable
    @Generated
    public String getVersion() {
        return this.version;
    }

    @Generated
    public LunarClientModType getType() {
        return this.type;
    }

    @Generated
    public static class LunarClientModBuilder {
        @Generated
        private String id;
        @Generated
        private String displayName;
        @Generated
        private String version;
        @Generated
        private LunarClientModType type;

        @Generated
        LunarClientModBuilder() {
            super();
        }

        @Generated
        public LunarClientModBuilder id(String string) {
            this.id = string;
            return this;
        }

        @Generated
        public LunarClientModBuilder displayName(@Nullable String string) {
            this.displayName = string;
            return this;
        }

        @Generated
        public LunarClientModBuilder version(@Nullable String string) {
            this.version = string;
            return this;
        }

        @Generated
        public LunarClientModBuilder type(LunarClientModType lunarClientModType) {
            this.type = lunarClientModType;
            return this;
        }

        @Generated
        public LunarClientMod build() {
            return new LunarClientMod(this.id, this.displayName, this.version, this.type);
        }

        @Generated
        public String toString() {
            return "LunarClientMod.LunarClientModBuilder(id=" + this.id + ", displayName=" + this.displayName + ", version=" + this.version + ", type=" + (Object)((Object)this.type) + ")";
        }
    }
}

