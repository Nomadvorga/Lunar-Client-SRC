/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.module.packetenrichment;

import com.lunarclient.apollo.common.location.ApolloPlayerLocation;
import java.util.UUID;
import lombok.Generated;

public class PlayerInfo {
    UUID playerUuid;
    ApolloPlayerLocation location;
    boolean sneaking;
    boolean sprinting;
    boolean jumping;
    float forwardSpeed;
    float strafeSpeed;

    @Generated
    PlayerInfo(UUID uUID, ApolloPlayerLocation apolloPlayerLocation, boolean bl, boolean bl2, boolean bl3, float f, float f2) {
        super();
        this.playerUuid = uUID;
        this.location = apolloPlayerLocation;
        this.sneaking = bl;
        this.sprinting = bl2;
        this.jumping = bl3;
        this.forwardSpeed = f;
        this.strafeSpeed = f2;
    }

    @Generated
    public static PlayerInfoBuilder builder() {
        return new PlayerInfoBuilder();
    }

    @Generated
    public UUID getPlayerUuid() {
        return this.playerUuid;
    }

    @Generated
    public ApolloPlayerLocation getLocation() {
        return this.location;
    }

    @Generated
    public boolean isSneaking() {
        return this.sneaking;
    }

    @Generated
    public boolean isSprinting() {
        return this.sprinting;
    }

    @Generated
    public boolean isJumping() {
        return this.jumping;
    }

    @Generated
    public float getForwardSpeed() {
        return this.forwardSpeed;
    }

    @Generated
    public float getStrafeSpeed() {
        return this.strafeSpeed;
    }

    @Generated
    public static class PlayerInfoBuilder {
        @Generated
        private UUID playerUuid;
        @Generated
        private ApolloPlayerLocation location;
        @Generated
        private boolean sneaking;
        @Generated
        private boolean sprinting;
        @Generated
        private boolean jumping;
        @Generated
        private float forwardSpeed;
        @Generated
        private float strafeSpeed;

        @Generated
        PlayerInfoBuilder() {
            super();
        }

        @Generated
        public PlayerInfoBuilder playerUuid(UUID uUID) {
            this.playerUuid = uUID;
            return this;
        }

        @Generated
        public PlayerInfoBuilder location(ApolloPlayerLocation apolloPlayerLocation) {
            this.location = apolloPlayerLocation;
            return this;
        }

        @Generated
        public PlayerInfoBuilder sneaking(boolean bl) {
            this.sneaking = bl;
            return this;
        }

        @Generated
        public PlayerInfoBuilder sprinting(boolean bl) {
            this.sprinting = bl;
            return this;
        }

        @Generated
        public PlayerInfoBuilder jumping(boolean bl) {
            this.jumping = bl;
            return this;
        }

        @Generated
        public PlayerInfoBuilder forwardSpeed(float f) {
            this.forwardSpeed = f;
            return this;
        }

        @Generated
        public PlayerInfoBuilder strafeSpeed(float f) {
            this.strafeSpeed = f;
            return this;
        }

        @Generated
        public PlayerInfo build() {
            return new PlayerInfo(this.playerUuid, this.location, this.sneaking, this.sprinting, this.jumping, this.forwardSpeed, this.strafeSpeed);
        }

        @Generated
        public String toString() {
            return "PlayerInfo.PlayerInfoBuilder(playerUuid=" + this.playerUuid + ", location=" + this.location + ", sneaking=" + this.sneaking + ", sprinting=" + this.sprinting + ", jumping=" + this.jumping + ", forwardSpeed=" + this.forwardSpeed + ", strafeSpeed=" + this.strafeSpeed + ")";
        }
    }
}

