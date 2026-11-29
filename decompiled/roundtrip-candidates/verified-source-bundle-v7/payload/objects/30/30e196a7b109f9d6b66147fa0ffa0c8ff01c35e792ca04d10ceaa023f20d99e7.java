/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.api.response;

import com.lunarclient.apollo.api.ApiResponse;
import lombok.Generated;

public final class VersionResponse
implements ApiResponse {
    String version;
    Assets assets;

    public VersionResponse() {
        super();
    }

    @Generated
    public String getVersion() {
        return this.version;
    }

    @Generated
    public Assets getAssets() {
        return this.assets;
    }

    public static final class Assets {
        String bukkit;
        String bungee;
        String velocity;
        String folia;
        String minestom;

        public Assets() {
            super();
        }

        @Generated
        public String getBukkit() {
            return this.bukkit;
        }

        @Generated
        public String getBungee() {
            return this.bungee;
        }

        @Generated
        public String getVelocity() {
            return this.velocity;
        }

        @Generated
        public String getFolia() {
            return this.folia;
        }

        @Generated
        public String getMinestom() {
            return this.minestom;
        }
    }
}

