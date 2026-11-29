/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.packetenrichment.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.EntityId;
import com.lunarclient.apollo.common.v1.EntityIdOrBuilder;
import com.lunarclient.apollo.common.v1.Location;
import com.lunarclient.apollo.common.v1.LocationOrBuilder;

public interface EntityHitOrBuilder
extends MessageOrBuilder {
    public boolean hasHitLocation();

    public Location getHitLocation();

    public LocationOrBuilder getHitLocationOrBuilder();

    public boolean hasEntityId();

    public EntityId getEntityId();

    public EntityIdOrBuilder getEntityIdOrBuilder();
}

