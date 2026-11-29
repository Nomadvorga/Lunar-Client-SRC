/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.common.v1.Uuid;
import com.lunarclient.common.v1.UuidOrBuilder;

public interface InboundHostedWorldOrBuilder
extends MessageOrBuilder {
    public boolean hasWorldHost();

    public Uuid getWorldHost();

    public UuidOrBuilder getWorldHostOrBuilder();
}

