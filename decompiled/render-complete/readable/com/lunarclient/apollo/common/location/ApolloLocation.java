/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.common.location;

import lombok.Generated;

public final class ApolloLocation {
    String world;
    double x;
    double y;
    double z;

    @Generated
    ApolloLocation(String string, double d, double d2, double d3) {
        super();
        this.world = string;
        this.x = d;
        this.y = d2;
        this.z = d3;
    }

    @Generated
    public static ApolloLocationBuilder builder() {
        return new ApolloLocationBuilder();
    }

    @Generated
    public String getWorld() {
        return this.world;
    }

    @Generated
    public double getX() {
        return this.x;
    }

    @Generated
    public double getY() {
        return this.y;
    }

    @Generated
    public double getZ() {
        return this.z;
    }

    @Generated
    public static class ApolloLocationBuilder {
        @Generated
        private String world;
        @Generated
        private double x;
        @Generated
        private double y;
        @Generated
        private double z;

        @Generated
        ApolloLocationBuilder() {
            super();
        }

        @Generated
        public ApolloLocationBuilder world(String string) {
            this.world = string;
            return this;
        }

        @Generated
        public ApolloLocationBuilder x(double d) {
            this.x = d;
            return this;
        }

        @Generated
        public ApolloLocationBuilder y(double d) {
            this.y = d;
            return this;
        }

        @Generated
        public ApolloLocationBuilder z(double d) {
            this.z = d;
            return this;
        }

        @Generated
        public ApolloLocation build() {
            return new ApolloLocation(this.world, this.x, this.y, this.z);
        }

        @Generated
        public String toString() {
            return "ApolloLocation.ApolloLocationBuilder(world=" + this.world + ", x=" + this.x + ", y=" + this.y + ", z=" + this.z + ")";
        }
    }
}

