/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.common.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;

public interface GlobalPosOrBuilder
extends MessageOrBuilder {
    public String getDimension();

    public ByteString getDimensionBytes();

    public int getX();

    public int getY();

    public int getZ();
}

