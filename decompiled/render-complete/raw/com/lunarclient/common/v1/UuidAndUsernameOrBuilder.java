/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.common.v1.Uuid;
import com.lunarclient.common.v1.UuidOrBuilder;

public interface UuidAndUsernameOrBuilder
extends MessageOrBuilder {
    public boolean hasUuid();

    public Uuid getUuid();

    public UuidOrBuilder getUuidOrBuilder();

    public String getUsername();

    public ByteString getUsernameBytes();
}

