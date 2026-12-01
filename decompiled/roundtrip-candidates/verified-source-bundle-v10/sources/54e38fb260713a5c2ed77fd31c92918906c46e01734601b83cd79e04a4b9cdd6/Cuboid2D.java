/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.common.cuboid;

import lombok.Generated;

public final class Cuboid2D {
    double minX;
    double minZ;
    double maxX;
    double maxZ;

    @Generated
    Cuboid2D(double d, double d2, double d3, double d4) {
        super();
        this.minX = d;
        this.minZ = d2;
        this.maxX = d3;
        this.maxZ = d4;
    }

    @Generated
    public static Cuboid2DBuilder builder() {
        return new Cuboid2DBuilder();
    }

    @Generated
    public double getMinX() {
        return this.minX;
    }

    @Generated
    public double getMinZ() {
        return this.minZ;
    }

    @Generated
    public double getMaxX() {
        return this.maxX;
    }

    @Generated
    public double getMaxZ() {
        return this.maxZ;
    }

    @Generated
    public static class Cuboid2DBuilder {
        @Generated
        private double minX;
        @Generated
        private double minZ;
        @Generated
        private double maxX;
        @Generated
        private double maxZ;

        @Generated
        Cuboid2DBuilder() {
            super();
        }

        @Generated
        public Cuboid2DBuilder minX(double d) {
            this.minX = d;
            return this;
        }

        @Generated
        public Cuboid2DBuilder minZ(double d) {
            this.minZ = d;
            return this;
        }

        @Generated
        public Cuboid2DBuilder maxX(double d) {
            this.maxX = d;
            return this;
        }

        @Generated
        public Cuboid2DBuilder maxZ(double d) {
            this.maxZ = d;
            return this;
        }

        @Generated
        public Cuboid2D build() {
            return new Cuboid2D(this.minX, this.minZ, this.maxX, this.maxZ);
        }

        @Generated
        public String toString() {
            return "Cuboid2D.Cuboid2DBuilder(minX=" + this.minX + ", minZ=" + this.minZ + ", maxX=" + this.maxX + ", maxZ=" + this.maxZ + ")";
        }
    }
}

