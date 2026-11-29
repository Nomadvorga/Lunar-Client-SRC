/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.common.location;

import lombok.Generated;

public final class ApolloBlockLocation {
    String world;
    int x;
    int y;
    int z;

    @Generated
    ApolloBlockLocation(String string, int n, int n2, int n3) {
        super();
        this.world = string;
        this.x = n;
        this.y = n2;
        this.z = n3;
    }

    @Generated
    public static ApolloBlockLocationBuilder builder() {
        return new ApolloBlockLocationBuilder();
    }

    @Generated
    public String getWorld() {
        return this.world;
    }

    @Generated
    public int getX() {
        return this.x;
    }

    @Generated
    public int getY() {
        return this.y;
    }

    @Generated
    public int getZ() {
        return this.z;
    }

    @Generated
    public static class ApolloBlockLocationBuilder {
        @Generated
        private String world;
        @Generated
        private int x;
        @Generated
        private int y;
        @Generated
        private int z;

        @Generated
        ApolloBlockLocationBuilder() {
            super();
        }

        @Generated
        public ApolloBlockLocationBuilder world(String string) {
            this.world = string;
            return this;
        }

        @Generated
        public ApolloBlockLocationBuilder x(int n) {
            this.x = n;
            return this;
        }

        @Generated
        public ApolloBlockLocationBuilder y(int n) {
            this.y = n;
            return this;
        }

        @Generated
        public ApolloBlockLocationBuilder z(int n) {
            this.z = n;
            return this;
        }

        @Generated
        public ApolloBlockLocation build() {
            return new ApolloBlockLocation(this.world, this.x, this.y, this.z);
        }

        @Generated
        public String toString() {
            return "ApolloBlockLocation.ApolloBlockLocationBuilder(world=" + this.world + ", x=" + this.x + ", y=" + this.y + ", z=" + this.z + ")";
        }
    }
}

