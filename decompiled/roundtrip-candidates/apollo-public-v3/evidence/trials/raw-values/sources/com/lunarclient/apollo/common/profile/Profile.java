/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.common.profile;

import java.util.UUID;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public final class Profile {
    @Nullable
    UUID id;
    String texture;
    String signature;

    @Generated
    Profile(@Nullable UUID uUID, String string, String string2) {
        super();
        this.id = uUID;
        this.texture = string;
        this.signature = string2;
    }

    @Generated
    public static ProfileBuilder builder() {
        return new ProfileBuilder();
    }

    @Nullable
    @Generated
    public UUID getId() {
        return this.id;
    }

    @Generated
    public String getTexture() {
        return this.texture;
    }

    @Generated
    public String getSignature() {
        return this.signature;
    }

    @Generated
    public static class ProfileBuilder {
        @Generated
        private UUID id;
        @Generated
        private String texture;
        @Generated
        private String signature;

        @Generated
        ProfileBuilder() {
            super();
        }

        @Generated
        public ProfileBuilder id(@Nullable UUID uUID) {
            this.id = uUID;
            return this;
        }

        @Generated
        public ProfileBuilder texture(String string) {
            this.texture = string;
            return this;
        }

        @Generated
        public ProfileBuilder signature(String string) {
            this.signature = string;
            return this;
        }

        @Generated
        public Profile build() {
            return new Profile(this.id, this.texture, this.signature);
        }

        @Generated
        public String toString() {
            return "Profile.ProfileBuilder(id=" + this.id + ", texture=" + this.texture + ", signature=" + this.signature + ")";
        }
    }
}

