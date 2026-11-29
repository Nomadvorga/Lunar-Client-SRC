/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.common;

import java.util.UUID;
import lombok.Generated;

public final class ApolloEntity {
    private final int entityId;
    private final UUID entityUuid;

    @Generated
    public ApolloEntity(int n, UUID uUID) {
        super();
        this.entityId = n;
        this.entityUuid = uUID;
    }

    @Generated
    public int getEntityId() {
        return this.entityId;
    }

    @Generated
    public UUID getEntityUuid() {
        return this.entityUuid;
    }

    @Generated
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ApolloEntity)) {
            return false;
        }
        ApolloEntity apolloEntity = (ApolloEntity)object;
        if (this.getEntityId() != apolloEntity.getEntityId()) {
            return false;
        }
        UUID uUID = this.getEntityUuid();
        UUID uUID2 = apolloEntity.getEntityUuid();
        if (uUID == null ? uUID2 != null : !((Object)uUID).equals(uUID2)) {
            return false;
        }
        return true;
    }

    @Generated
    public int hashCode() {
        int n = 59;
        int n2 = 1;
        n2 = n2 * 59 + this.getEntityId();
        UUID uUID = this.getEntityUuid();
        n2 = n2 * 59 + (uUID == null ? 43 : ((Object)uUID).hashCode());
        return n2;
    }

    @Generated
    public String toString() {
        return "ApolloEntity(entityId=" + this.getEntityId() + ", entityUuid=" + this.getEntityUuid() + ")";
    }
}

