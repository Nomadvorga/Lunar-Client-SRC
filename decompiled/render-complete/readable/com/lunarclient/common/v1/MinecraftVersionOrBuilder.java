/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.common.v1.MinecraftVersion;

public interface MinecraftVersionOrBuilder
extends MessageOrBuilder {
    public String getEnum();

    public ByteString getEnumBytes();

    public int getTypeValue();

    public MinecraftVersion.MinecraftVersionType getType();

    public String getId();

    public ByteString getIdBytes();
}

