/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.module.waypoint;

import com.lunarclient.apollo.common.location.ApolloBlockLocation;
import java.awt.Color;
import lombok.Generated;

public final class Waypoint {
    String name;
    ApolloBlockLocation location;
    Color color;
    boolean preventRemoval;
    boolean hidden;

    @Generated
    Waypoint(String string, ApolloBlockLocation apolloBlockLocation, Color color, boolean bl, boolean bl2) {
        super();
        this.name = string;
        this.location = apolloBlockLocation;
        this.color = color;
        this.preventRemoval = bl;
        this.hidden = bl2;
    }

    @Generated
    public static WaypointBuilder builder() {
        return new WaypointBuilder();
    }

    @Generated
    public String getName() {
        return this.name;
    }

    @Generated
    public ApolloBlockLocation getLocation() {
        return this.location;
    }

    @Generated
    public Color getColor() {
        return this.color;
    }

    @Generated
    public boolean isPreventRemoval() {
        return this.preventRemoval;
    }

    @Generated
    public boolean isHidden() {
        return this.hidden;
    }

    @Generated
    public static class WaypointBuilder {
        @Generated
        private String name;
        @Generated
        private ApolloBlockLocation location;
        @Generated
        private Color color;
        @Generated
        private boolean preventRemoval;
        @Generated
        private boolean hidden;

        @Generated
        WaypointBuilder() {
            super();
        }

        @Generated
        public WaypointBuilder name(String string) {
            this.name = string;
            return this;
        }

        @Generated
        public WaypointBuilder location(ApolloBlockLocation apolloBlockLocation) {
            this.location = apolloBlockLocation;
            return this;
        }

        @Generated
        public WaypointBuilder color(Color color) {
            this.color = color;
            return this;
        }

        @Generated
        public WaypointBuilder preventRemoval(boolean bl) {
            this.preventRemoval = bl;
            return this;
        }

        @Generated
        public WaypointBuilder hidden(boolean bl) {
            this.hidden = bl;
            return this;
        }

        @Generated
        public Waypoint build() {
            return new Waypoint(this.name, this.location, this.color, this.preventRemoval, this.hidden);
        }

        @Generated
        public String toString() {
            return "Waypoint.WaypointBuilder(name=" + this.name + ", location=" + this.location + ", color=" + this.color + ", preventRemoval=" + this.preventRemoval + ", hidden=" + this.hidden + ")";
        }
    }
}

