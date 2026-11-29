/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.module.packetenrichment.raytrace;

import com.lunarclient.apollo.common.location.ApolloBlockLocation;
import com.lunarclient.apollo.common.location.ApolloLocation;
import com.lunarclient.apollo.module.packetenrichment.raytrace.Direction;
import com.lunarclient.apollo.module.packetenrichment.raytrace.RayTraceResult;
import lombok.Generated;

public class BlockHitResult
extends RayTraceResult {
    ApolloLocation hitLocation;
    ApolloBlockLocation blockLocation;
    Direction direction;

    @Generated
    BlockHitResult(ApolloLocation apolloLocation, ApolloBlockLocation apolloBlockLocation, Direction direction) {
        super();
        this.hitLocation = apolloLocation;
        this.blockLocation = apolloBlockLocation;
        this.direction = direction;
    }

    @Generated
    public static BlockHitResultBuilder builder() {
        return new BlockHitResultBuilder();
    }

    @Generated
    public ApolloLocation getHitLocation() {
        return this.hitLocation;
    }

    @Generated
    public ApolloBlockLocation getBlockLocation() {
        return this.blockLocation;
    }

    @Generated
    public Direction getDirection() {
        return this.direction;
    }

    @Generated
    public static class BlockHitResultBuilder {
        @Generated
        private ApolloLocation hitLocation;
        @Generated
        private ApolloBlockLocation blockLocation;
        @Generated
        private Direction direction;

        @Generated
        BlockHitResultBuilder() {
            super();
        }

        @Generated
        public BlockHitResultBuilder hitLocation(ApolloLocation apolloLocation) {
            this.hitLocation = apolloLocation;
            return this;
        }

        @Generated
        public BlockHitResultBuilder blockLocation(ApolloBlockLocation apolloBlockLocation) {
            this.blockLocation = apolloBlockLocation;
            return this;
        }

        @Generated
        public BlockHitResultBuilder direction(Direction direction) {
            this.direction = direction;
            return this;
        }

        @Generated
        public BlockHitResult build() {
            return new BlockHitResult(this.hitLocation, this.blockLocation, this.direction);
        }

        @Generated
        public String toString() {
            return "BlockHitResult.BlockHitResultBuilder(hitLocation=" + this.hitLocation + ", blockLocation=" + this.blockLocation + ", direction=" + (Object)((Object)this.direction) + ")";
        }
    }
}

