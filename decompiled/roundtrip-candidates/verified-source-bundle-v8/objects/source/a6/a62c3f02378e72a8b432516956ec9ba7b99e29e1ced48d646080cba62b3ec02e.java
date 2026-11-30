/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.entity.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.EntityId;
import com.lunarclient.apollo.common.v1.EntityIdOrBuilder;
import java.util.List;

public interface OverrideRainbowSheepMessageOrBuilder
extends MessageOrBuilder {
    public List<EntityId> getEntityIdsList();

    public EntityId getEntityIds(int var1);

    public int getEntityIdsCount();

    public List<? extends EntityIdOrBuilder> getEntityIdsOrBuilderList();

    public EntityIdOrBuilder getEntityIdsOrBuilder(int var1);
}

