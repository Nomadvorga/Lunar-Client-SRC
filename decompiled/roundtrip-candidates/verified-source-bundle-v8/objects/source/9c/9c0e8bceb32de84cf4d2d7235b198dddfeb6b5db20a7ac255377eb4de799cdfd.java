/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.pingmarker.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.Uuid;
import com.lunarclient.apollo.common.v1.UuidOrBuilder;

public interface RemovePlayerPingMessageOrBuilder
extends MessageOrBuilder {
    public boolean hasId();

    public Uuid getId();

    public UuidOrBuilder getIdOrBuilder();
}

