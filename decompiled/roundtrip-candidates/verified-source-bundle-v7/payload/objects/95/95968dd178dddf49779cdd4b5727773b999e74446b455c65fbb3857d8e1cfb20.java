/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.common.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.Uuid;
import com.lunarclient.apollo.common.v1.UuidOrBuilder;

public interface EntityIdOrBuilder
extends MessageOrBuilder {
    public int getEntityId();

    public boolean hasEntityUuid();

    public Uuid getEntityUuid();

    public UuidOrBuilder getEntityUuidOrBuilder();
}

