/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.module.cosmetic;

import com.lunarclient.apollo.common.location.ApolloBlockLocation;
import com.lunarclient.apollo.module.packetenrichment.raytrace.Direction;
import java.time.Duration;
import lombok.Generated;
import org.jetbrains.annotations.Range;

public final class Spray {
    @Range(from=1L, to=0x7FFFFFFFL) int sprayId;
    ApolloBlockLocation location;
    Direction facing;
    float rotation;
    Duration duration;

    @Generated
    private static float $default$rotation() {
        return 0.0f;
    }

    @Generated
    private static Duration $default$duration() {
        return Duration.ofSeconds(30L);
    }

    @Generated
    Spray(int n, ApolloBlockLocation apolloBlockLocation, Direction direction, float f, Duration duration) {
        super();
        this.sprayId = n;
        this.location = apolloBlockLocation;
        this.facing = direction;
        this.rotation = f;
        this.duration = duration;
    }

    @Generated
    public static SprayBuilder builder() {
        return new SprayBuilder();
    }

    @Generated
    public int getSprayId() {
        return this.sprayId;
    }

    @Generated
    public ApolloBlockLocation getLocation() {
        return this.location;
    }

    @Generated
    public Direction getFacing() {
        return this.facing;
    }

    @Generated
    public float getRotation() {
        return this.rotation;
    }

    @Generated
    public Duration getDuration() {
        return this.duration;
    }

    @Generated
    public static class SprayBuilder {
        @Generated
        private int sprayId;
        @Generated
        private ApolloBlockLocation location;
        @Generated
        private Direction facing;
        @Generated
        private boolean rotation$set;
        @Generated
        private float rotation$value;
        @Generated
        private boolean duration$set;
        @Generated
        private Duration duration$value;

        @Generated
        SprayBuilder() {
            super();
        }

        @Generated
        public SprayBuilder sprayId(int n) {
            this.sprayId = n;
            return this;
        }

        @Generated
        public SprayBuilder location(ApolloBlockLocation apolloBlockLocation) {
            this.location = apolloBlockLocation;
            return this;
        }

        @Generated
        public SprayBuilder facing(Direction direction) {
            this.facing = direction;
            return this;
        }

        @Generated
        public SprayBuilder rotation(float f) {
            this.rotation$value = f;
            this.rotation$set = true;
            return this;
        }

        @Generated
        public SprayBuilder duration(Duration duration) {
            this.duration$value = duration;
            this.duration$set = true;
            return this;
        }

        @Generated
        public Spray build() {
            float f = this.rotation$value;
            if (!this.rotation$set) {
                f = Spray.$default$rotation();
            }
            Duration duration = this.duration$value;
            if (!this.duration$set) {
                duration = Spray.$default$duration();
            }
            return new Spray(this.sprayId, this.location, this.facing, f, duration);
        }

        @Generated
        public String toString() {
            return "Spray.SprayBuilder(sprayId=" + this.sprayId + ", location=" + this.location + ", facing=" + (Object)((Object)this.facing) + ", rotation$value=" + this.rotation$value + ", duration$value=" + this.duration$value + ")";
        }
    }
}

