/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.module.richpresence;

import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public class ServerRichPresence {
    @Nullable
    String gameName;
    @Nullable
    String gameVariantName;
    @Nullable
    String gameState;
    @Nullable
    String playerState;
    @Nullable
    String mapName;
    @Nullable
    String subServerName;
    int teamCurrentSize;
    int teamMaxSize;

    @Generated
    ServerRichPresence(@Nullable String string, @Nullable String string2, @Nullable String string3, @Nullable String string4, @Nullable String string5, @Nullable String string6, int n, int n2) {
        super();
        this.gameName = string;
        this.gameVariantName = string2;
        this.gameState = string3;
        this.playerState = string4;
        this.mapName = string5;
        this.subServerName = string6;
        this.teamCurrentSize = n;
        this.teamMaxSize = n2;
    }

    @Generated
    public static ServerRichPresenceBuilder builder() {
        return new ServerRichPresenceBuilder();
    }

    @Nullable
    @Generated
    public String getGameName() {
        return this.gameName;
    }

    @Nullable
    @Generated
    public String getGameVariantName() {
        return this.gameVariantName;
    }

    @Nullable
    @Generated
    public String getGameState() {
        return this.gameState;
    }

    @Nullable
    @Generated
    public String getPlayerState() {
        return this.playerState;
    }

    @Nullable
    @Generated
    public String getMapName() {
        return this.mapName;
    }

    @Nullable
    @Generated
    public String getSubServerName() {
        return this.subServerName;
    }

    @Generated
    public int getTeamCurrentSize() {
        return this.teamCurrentSize;
    }

    @Generated
    public int getTeamMaxSize() {
        return this.teamMaxSize;
    }

    @Generated
    public static class ServerRichPresenceBuilder {
        @Generated
        private String gameName;
        @Generated
        private String gameVariantName;
        @Generated
        private String gameState;
        @Generated
        private String playerState;
        @Generated
        private String mapName;
        @Generated
        private String subServerName;
        @Generated
        private int teamCurrentSize;
        @Generated
        private int teamMaxSize;

        @Generated
        ServerRichPresenceBuilder() {
            super();
        }

        @Generated
        public ServerRichPresenceBuilder gameName(@Nullable String string) {
            this.gameName = string;
            return this;
        }

        @Generated
        public ServerRichPresenceBuilder gameVariantName(@Nullable String string) {
            this.gameVariantName = string;
            return this;
        }

        @Generated
        public ServerRichPresenceBuilder gameState(@Nullable String string) {
            this.gameState = string;
            return this;
        }

        @Generated
        public ServerRichPresenceBuilder playerState(@Nullable String string) {
            this.playerState = string;
            return this;
        }

        @Generated
        public ServerRichPresenceBuilder mapName(@Nullable String string) {
            this.mapName = string;
            return this;
        }

        @Generated
        public ServerRichPresenceBuilder subServerName(@Nullable String string) {
            this.subServerName = string;
            return this;
        }

        @Generated
        public ServerRichPresenceBuilder teamCurrentSize(int n) {
            this.teamCurrentSize = n;
            return this;
        }

        @Generated
        public ServerRichPresenceBuilder teamMaxSize(int n) {
            this.teamMaxSize = n;
            return this;
        }

        @Generated
        public ServerRichPresence build() {
            return new ServerRichPresence(this.gameName, this.gameVariantName, this.gameState, this.playerState, this.mapName, this.subServerName, this.teamCurrentSize, this.teamMaxSize);
        }

        @Generated
        public String toString() {
            return "ServerRichPresence.ServerRichPresenceBuilder(gameName=" + this.gameName + ", gameVariantName=" + this.gameVariantName + ", gameState=" + this.gameState + ", playerState=" + this.playerState + ", mapName=" + this.mapName + ", subServerName=" + this.subServerName + ", teamCurrentSize=" + this.teamCurrentSize + ", teamMaxSize=" + this.teamMaxSize + ")";
        }
    }
}

