/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.common.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;

public interface BlockLocationOrBuilder
extends MessageOrBuilder {
    public String getWorld();

    public ByteString getWorldBytes();

    public int getX();

    public int getY();

    public int getZ();
}

