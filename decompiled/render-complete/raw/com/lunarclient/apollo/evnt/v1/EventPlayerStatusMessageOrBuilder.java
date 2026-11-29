/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.evnt.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.Uuid;
import com.lunarclient.apollo.common.v1.UuidOrBuilder;

public interface EventPlayerStatusMessageOrBuilder
extends MessageOrBuilder {
    public boolean hasPlayerUuid();

    public Uuid getPlayerUuid();

    public UuidOrBuilder getPlayerUuidOrBuilder();

    public float getHealth();

    public float getUltimatePercentage();

    public long getRespawnAt();
}

