/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.module.packetenrichment.raytrace;

import com.lunarclient.apollo.common.ApolloEntity;
import com.lunarclient.apollo.common.location.ApolloLocation;
import com.lunarclient.apollo.module.packetenrichment.raytrace.RayTraceResult;
import lombok.Generated;

public class EntityHitResult
extends RayTraceResult {
    ApolloLocation hitLocation;
    ApolloEntity entityId;

    @Generated
    EntityHitResult(ApolloLocation apolloLocation, ApolloEntity apolloEntity) {
        super();
        this.hitLocation = apolloLocation;
        this.entityId = apolloEntity;
    }

    @Generated
    public static EntityHitResultBuilder builder() {
        return new EntityHitResultBuilder();
    }

    @Generated
    public ApolloLocation getHitLocation() {
        return this.hitLocation;
    }

    @Generated
    public ApolloEntity getEntityId() {
        return this.entityId;
    }

    @Generated
    public static class EntityHitResultBuilder {
        @Generated
        private ApolloLocation hitLocation;
        @Generated
        private ApolloEntity entityId;

        @Generated
        EntityHitResultBuilder() {
            super();
        }

        @Generated
        public EntityHitResultBuilder hitLocation(ApolloLocation apolloLocation) {
            this.hitLocation = apolloLocation;
            return this;
        }

        @Generated
        public EntityHitResultBuilder entityId(ApolloEntity apolloEntity) {
            this.entityId = apolloEntity;
            return this;
        }

        @Generated
        public EntityHitResult build() {
            return new EntityHitResult(this.hitLocation, this.entityId);
        }

        @Generated
        public String toString() {
            return "EntityHitResult.EntityHitResultBuilder(hitLocation=" + this.hitLocation + ", entityId=" + this.entityId + ")";
        }
    }
}

