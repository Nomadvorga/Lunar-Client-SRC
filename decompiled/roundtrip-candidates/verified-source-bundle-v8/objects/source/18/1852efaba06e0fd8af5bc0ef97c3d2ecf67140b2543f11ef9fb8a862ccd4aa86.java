/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.common.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;

public interface LocationOrBuilder
extends MessageOrBuilder {
    public String getWorld();

    public ByteString getWorldBytes();

    public double getX();

    public double getY();

    public double getZ();
}

