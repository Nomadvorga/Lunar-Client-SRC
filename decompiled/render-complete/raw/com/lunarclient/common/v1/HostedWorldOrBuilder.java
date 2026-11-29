/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.common.v1.UuidAndUsername;
import com.lunarclient.common.v1.UuidAndUsernameOrBuilder;

public interface HostedWorldOrBuilder
extends MessageOrBuilder {
    public boolean hasWorldHost();

    public UuidAndUsername getWorldHost();

    public UuidAndUsernameOrBuilder getWorldHostOrBuilder();
}

