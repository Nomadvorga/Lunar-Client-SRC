/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.module.team;

import com.lunarclient.apollo.common.location.ApolloLocation;
import java.awt.Color;
import java.util.UUID;
import lombok.Generated;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.Nullable;

public final class TeamMember {
    UUID playerUuid;
    @Nullable
    Component displayName;
    @Nullable
    Color markerColor;
    @Nullable
    ApolloLocation location;

    @Generated
    TeamMember(UUID uUID, @Nullable Component component, @Nullable Color color, @Nullable ApolloLocation apolloLocation) {
        super();
        this.playerUuid = uUID;
        this.displayName = component;
        this.markerColor = color;
        this.location = apolloLocation;
    }

    @Generated
    public static TeamMemberBuilder builder() {
        return new TeamMemberBuilder();
    }

    @Generated
    public UUID getPlayerUuid() {
        return this.playerUuid;
    }

    @Nullable
    @Generated
    public Component getDisplayName() {
        return this.displayName;
    }

    @Nullable
    @Generated
    public Color getMarkerColor() {
        return this.markerColor;
    }

    @Nullable
    @Generated
    public ApolloLocation getLocation() {
        return this.location;
    }

    @Generated
    public static class TeamMemberBuilder {
        @Generated
        private UUID playerUuid;
        @Generated
        private Component displayName;
        @Generated
        private Color markerColor;
        @Generated
        private ApolloLocation location;

        @Generated
        TeamMemberBuilder() {
            super();
        }

        @Generated
        public TeamMemberBuilder playerUuid(UUID uUID) {
            this.playerUuid = uUID;
            return this;
        }

        @Generated
        public TeamMemberBuilder displayName(@Nullable Component component) {
            this.displayName = component;
            return this;
        }

        @Generated
        public TeamMemberBuilder markerColor(@Nullable Color color) {
            this.markerColor = color;
            return this;
        }

        @Generated
        public TeamMemberBuilder location(@Nullable ApolloLocation apolloLocation) {
            this.location = apolloLocation;
            return this;
        }

        @Generated
        public TeamMember build() {
            return new TeamMember(this.playerUuid, this.displayName, this.markerColor, this.location);
        }

        @Generated
        public String toString() {
            return "TeamMember.TeamMemberBuilder(playerUuid=" + this.playerUuid + ", displayName=" + this.displayName + ", markerColor=" + this.markerColor + ", location=" + this.location + ")";
        }
    }
}

