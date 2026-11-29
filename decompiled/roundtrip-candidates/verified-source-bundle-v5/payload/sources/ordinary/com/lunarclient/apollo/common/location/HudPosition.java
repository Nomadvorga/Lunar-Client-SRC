/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.common.location;

import lombok.Generated;

public final class HudPosition {
    float x;
    float y;

    @Generated
    HudPosition(float f, float f2) {
        super();
        this.x = f;
        this.y = f2;
    }

    @Generated
    public static HudPositionBuilder builder() {
        return new HudPositionBuilder();
    }

    @Generated
    public float getX() {
        return this.x;
    }

    @Generated
    public float getY() {
        return this.y;
    }

    @Generated
    public static class HudPositionBuilder {
        @Generated
        private float x;
        @Generated
        private float y;

        @Generated
        HudPositionBuilder() {
            super();
        }

        @Generated
        public HudPositionBuilder x(float f) {
            this.x = f;
            return this;
        }

        @Generated
        public HudPositionBuilder y(float f) {
            this.y = f;
            return this;
        }

        @Generated
        public HudPosition build() {
            return new HudPosition(this.x, this.y);
        }

        @Generated
        public String toString() {
            return "HudPosition.HudPositionBuilder(x=" + this.x + ", y=" + this.y + ")";
        }
    }
}

