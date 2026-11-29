/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.tntcountdown.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.EntityId;
import com.lunarclient.apollo.common.v1.EntityIdOrBuilder;

public interface SetTntCountdownMessageOrBuilder
extends MessageOrBuilder {
    public boolean hasEntityId();

    public EntityId getEntityId();

    public EntityIdOrBuilder getEntityIdOrBuilder();

    public int getDurationTicks();
}

